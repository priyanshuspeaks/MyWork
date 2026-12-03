// ⭐️⭐️⭐️DATE
// ✨Here the date create is Object.
// ✨In JS Months starts from 0 to 11 - Jan to Dec
// ✨Day starts from 0-6 - Sun to Sat
// ✨UTC time is same everywhere in the world. IST is 5hr 30min Ahead of UTC time.
// Its Browser that convert time in local by adding or sub time from UTC (UTC+05:30)
// Everything on the internet works on UTC time. In respective country it get converted.

// 🔥🔥1. Creates a Date object for right now.

const now = new Date();

console.log(now); // 2025-10-07T04:47:38.872Z 
// Imp. Points:
// ⭐️This time in GSM (Universal Time) and not in IST.
// This is the default ISO 8601 format.
// The Z at the end means UTC (Coordinated Universal Time), sometimes called GMT.

console.log(now.toString()); // Tue Oct 07 2025 10:17:38 GMT+0530 (India Standard Time)
// Imp. Points:
// ⭐️Time in Local, IST (India Standard Time) .
// Converts the date into a human-readable string in your local timezone.
// ⭐️you see GMT+0530, which means India is 5 hours 30 minutes ahead of UTC.

console.log(now.toISOString()); // 2025-10-07T04:47:38.872Z 
// Imp. Points:
// ⭐️Time in GSM (Universal Time)
// Gives the standardized UTC format (ISO 8601) — same as what’s stored internally.
// Used when sending data to APIs or storing in databases bcz it’s timezone-independent.

console.log(now.toLocaleString()); // 10/7/2025, 10:17:38 AM
// Imp. Points :
// ✨Local time (IST)
// Converts the date into a localized format based on your system language and region.



// 🔥🔥2. Create a Specific Date (The Recommended Way) - Most reliable
// You provide the components as numbers in this order: 
// ⭐️new Date(year, month, day, hours, minutes, seconds, ms)
const now2 = new Date(2025,9,7,12,38,55,245); // 9 - Oct not Sep as start from 0

console.log(now2); // 2025-10-07T07:08:55.245Z // ⭐️In Universal Time
console.log(now2.toString()); // Tue Oct 07 2025 12:38:55 GMT+0530 (India Standard Time)


// 🔥🔥3. Create a Date from a Timestamp - DEsigned to understand by computer easily.
// ⭐️Time created will be in millisec in UTC (universal Time) format by default
// It create a date from that big "milliseconds" number, used in servers and databases
// Date.now() is a quick way to get the CURRENT timestamp as a number.

const now3 = Date.now();

console.log(now3); // 1759811720586 // Time in millisec

// ⭐️Now, let's create a Date object from that number. Decoding of that millisec time :
console.log(new Date(1759811720586)); // 2025-10-07T04:35:20.586Z

// 🌟⭐️ NOTE: A Date object is not a calendar; it's a single, massive number. 
// This number represents the total milliseconds that have passed since a universal 
// starting point: the Unix Epoch, which is midnight on January 1st, 1970, UTC.

// To Get a proof of from where it started:
const start_date = new Date(0); // 1970-01-01T00:00:00.000Z
console.log(start_date.toString()); // Thu Jan 01 1970 05:30:00 GMT+0530 (IST)



// 🔥🔥4. Getting Information from a Date Object (Getters)

// const now = new Date(); // It's currently Oct 7, 2025, a Tuesday

// ⭐️⭐️These been calculated automatically on the basis of local Time (GMT+0530)
console.log(now.getFullYear()); // 2025 (The full 4-digit year)
console.log(now.getMonth());    // 9 (Remember, 0-indexed, so 8 is September)
console.log(now.getDate());     // 7 (The day of the month, 1-31)
console.log(now.getDay());      // 2 (The day of the week: 0=Sunday, 1=Monday...)
console.log(now.getHours());    // 10 (The hour, 0-23)
console.log(now.getMinutes());  // 17 (The minute, 0-59)
console.log(now.getSeconds());  // 39 (The Sec, 0-59)





