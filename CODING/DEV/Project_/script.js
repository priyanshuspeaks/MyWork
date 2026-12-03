let lastQuery = '';
let citySelected = false;

async function fetchWeather(lat, lon, cityNameDisplay = '') {
    const API_URL = `https://api.open-meteo.com/v1/forecast?latitude=${lat}&longitude=${lon}&hourly=temperature_2m,apparent_temperature,precipitation,weathercode,windspeed_10m&daily=temperature_2m_max,temperature_2m_min,apparent_temperature_max,apparent_temperature_min,precipitation_sum,weathercode,windspeed_10m_max&current_weather=true&timezone=auto`;
    const resp = await fetch(API_URL);
    const data = await resp.json();
    renderWeather(data, cityNameDisplay);
}

function weatherIcon(code) {
    if (code === 0) return "☀️";
    if ([1,2,3].includes(code)) return "⛅";
    if ([45,48].includes(code)) return "🌫️";
    if ([51,53,55,61,63,65,80,81,82].includes(code)) return "🌧️";
    if ([71,73,75,77,85,86].includes(code)) return "❄️";
    if ([95,96,99].includes(code)) return "⛈️";
    return "❓";
}

function formatLocation(place) {
    const parts = [];
    if (place.name) parts.push(place.name);
    if (place.admin1) parts.push(place.admin1);
    const cityRegion = parts.join(', ');
    const country = place.country ? ` - ${place.country}` : '';
    return cityRegion + country;
}

function renderWeather(data, cityName) {
    document.getElementById('main-temp').textContent = `${Math.round(data.current_weather.temperature)}°`;
    document.getElementById('main-icon').textContent = weatherIcon(data.current_weather.weathercode);
    document.getElementById('city-display').textContent = cityName ? cityName : '';
    document.getElementById('high').textContent = `${Math.round(data.daily.temperature_2m_max[0])}°`;
    document.getElementById('low').textContent = `${Math.round(data.daily.temperature_2m_min[0])}°`;
    document.getElementById('fl-high').textContent = `${Math.round(data.daily.apparent_temperature_max[0])}°`;
    document.getElementById('fl-low').textContent = `${Math.round(data.daily.apparent_temperature_min[0])}°`;
    document.getElementById('wind').textContent = `${Math.round(data.daily.windspeed_10m_max[0])} mph`;
    document.getElementById('precip').textContent = `${data.daily.precipitation_sum[0].toFixed(2)} in`;

    const forecast = document.getElementById('daily-forecast');
    forecast.innerHTML = '';
    for(let i=0; i<7; i++) {
        const date = new Date(data.daily.time[i]);
        const card = document.createElement('div');
        card.className = 'daily-card';
        card.innerHTML = `
            <div class="icon">${weatherIcon(data.daily.weathercode[i])}</div>
            <div>${date.toLocaleDateString('en-US', {weekday:'short'})}</div>
            <div>${Math.round(data.daily.temperature_2m_max[i])}°</div>
        `;
        forecast.appendChild(card);
    }

    const table = document.getElementById('hourly-table');
    table.innerHTML = '';
    for(let i=0; i<24; i++) {
        const d = new Date(data.hourly.time[i]);
        const hours = d.getHours();
        const displayHour = hours === 0 ? "12 AM" : hours < 12 ? `${hours} AM` : (hours === 12 ? "12 PM" : `${hours-12} PM`);
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${displayHour}</td>
            <td>${weatherIcon(data.hourly.weathercode[i])}</td>
            <td>${Math.round(data.hourly.temperature_2m[i])}°</td>
            <td>${Math.round(data.hourly.apparent_temperature[i])}°</td>
            <td>${Math.round(data.hourly.windspeed_10m[i])}mph</td>
            <td>${data.hourly.precipitation[i].toFixed(2)}in</td>
        `;
        table.appendChild(tr);
    }
}

const cityInput = document.getElementById('city-input');
const suggestionsList = document.getElementById('suggestions');

cityInput.addEventListener('input', async function() {
    const query = cityInput.value.trim();
    citySelected = false;
    suggestionsList.innerHTML = '';
    suggestionsList.classList.remove('visible');

    if (query.length < 2 || query === lastQuery) return;
    lastQuery = query;

    const res = await fetch(`https://geocoding-api.open-meteo.com/v1/search?name=${encodeURIComponent(query)}&count=5&language=en`);
    const data = await res.json();
    if (!data.results) return;

    data.results.forEach((place) => {
        const item = document.createElement('li');
        item.textContent = formatLocation(place);
        item.tabIndex = 0;
        item.addEventListener('mousedown', e => {
            e.preventDefault();
            cityInput.value = item.textContent;
            cityInput.dataset.lat = place.latitude;
            cityInput.dataset.lon = place.longitude;
            citySelected = true;
            suggestionsList.innerHTML = '';
            suggestionsList.classList.remove('visible');
        });
        suggestionsList.appendChild(item);
    });
    if(data.results.length > 0) suggestionsList.classList.add('visible');
});

cityInput.addEventListener('keydown', e => {
    const items = Array.from(suggestionsList.children);
    let active = suggestionsList.querySelector('li.active');
    if (e.key === "ArrowDown") {
        e.preventDefault();
        if (!active || !items.length) {
            items[0] && items[0].classList.add('active');
        } else {
            let idx = items.indexOf(active);
            active.classList.remove('active');
            if (items[idx+1]) items[idx+1].classList.add('active');
            else items[0].classList.add('active');
        }
    }
    if (e.key === "ArrowUp") {
        e.preventDefault();
        if (!active || !items.length) {
            items[items.length - 1] && items[items.length - 1].classList.add('active');
        } else {
            let idx = items.indexOf(active);
            active.classList.remove('active');
            if (items[idx-1]) items[idx-1].classList.add('active');
            else items[items.length-1].classList.add('active');
        }
    }
    if (e.key === "Enter" && active) {
        e.preventDefault();
        active.dispatchEvent(new MouseEvent('mousedown'));
    }
    if (e.key === "Escape") {
        suggestionsList.innerHTML = '';
        suggestionsList.classList.remove('visible');
    }
});

document.getElementById('search-form').addEventListener('submit', async function(e) {
    e.preventDefault();
    let lat, lon, displayCity = cityInput.value.trim();
    suggestionsList.innerHTML = '';
    suggestionsList.classList.remove('visible');

    if (citySelected && cityInput.dataset.lat && cityInput.dataset.lon) {
        lat = cityInput.dataset.lat;
        lon = cityInput.dataset.lon;
    } else {
        const geo = await fetch(`https://geocoding-api.open-meteo.com/v1/search?name=${encodeURIComponent(displayCity)}`);
        const geoData = await geo.json();
        if (!geoData.results || geoData.results.length === 0) {
            alert("City not found.");
            return;
        }
        const place = geoData.results[0];
        lat = place.latitude;
        lon = place.longitude;
        displayCity = formatLocation(place);
    }
    fetchWeather(lat, lon, displayCity);
    cityInput.dataset.lat = '';
    cityInput.dataset.lon = '';
    citySelected = false;
});

window.addEventListener('DOMContentLoaded', () => {
    fetchWeather(40.7128, -74.0060, 'New York, USA');
});
