
// ⭐️⭐️⭐️ DATE in JavaScript — Complete Notes

// ✨ BASICS
// Date in JS is an OBJECT used for working with time & date.
// Internally, JS stores date as milliseconds since the UNIX EPOCH:
//    Epoch = Jan 1, 1970, 00:00:00 UTC
//
// ⚡ Key Points:
// - Months → 0–11 (Jan = 0, Dec = 11)
// - Days → 0–6 (Sun = 0, Sat = 6)
// - UTC → Universal Time (same globally)
// - IST = UTC + 5 hours 30 minutes
// - JS stores time in UTC internally and converts to local based on system/browser.
// - Everything on the internet (servers, APIs, DBs) uses UTC.


// ------------------------------------------------------------
// 🔥 1️⃣ Create Current Date & Time
// ------------------------------------------------------------
const now = new Date(); // Current date & time

console.log(now); 
// ➡️ 2025-10-07T04:47:38.872Z
// ⭐ Default ISO 8601 format (Universal)
// ⭐ 'Z' → Zero offset (UTC)
// ⭐ Machine-friendly, not local time.

console.log(now.toString()); 
// ➡️ Tue Oct 07 2025 10:17:38 GMT+0530 (India Standard Time)
// ⭐ Human-readable LOCAL time (IST)
// ⭐ Includes timezone offset.

console.log(now.toISOString()); 
// ➡️ 2025-10-07T04:47:38.872Z
// ⭐ ISO format (UTC) → used for APIs & DB (timezone-independent).

console.log(now.toLocaleString()); 
// ➡️ 10/7/2025, 10:17:38 AM
// ⭐ Localized format (depends on system region/language).
// ⭐ Best for UI display.

// 🧠 Summary:
// - toString()       → Readable Local (user view)
// - toISOString()    → Universal UTC (backend, APIs)
// - toLocaleString() → Localized display (system format)


// ------------------------------------------------------------
// 🔥 2️⃣ Create a Specific Date (Most Reliable)
// ------------------------------------------------------------

// Syntax: new Date(year, month, day, hour, min, sec, ms)
const now2 = new Date(2025, 9, 7, 12, 38, 55, 245); // (9 → October)
console.log(now2);         // 2025-10-07T07:08:55.245Z (UTC)
console.log(now2.toString()); // Tue Oct 07 2025 12:38:55 GMT+0530 (IST)


// ------------------------------------------------------------
// 🔥 3️⃣ Create Date from Timestamp
// ------------------------------------------------------------
const now3 = Date.now();
console.log(now3); // ➡️ 1759811720586 → milliseconds since Jan 1, 1970 (UTC)

console.log(new Date(1759811720586));
// ➡️ 2025-10-07T04:35:20.586Z

const start_date = new Date(0);
console.log(start_date.toString()); 
// ➡️ Thu Jan 01 1970 05:30:00 GMT+0530 (IST)


// ------------------------------------------------------------
// 🔥 4️⃣ Getting Information from a Date Object (Getters)
// ------------------------------------------------------------
console.log(now.getFullYear()); // 2025
console.log(now.getMonth());    // 9 → October
console.log(now.getDate());     // 7 → Day of month
console.log(now.getDay());      // 2 → Tuesday
console.log(now.getHours());    // 10
console.log(now.getMinutes());  // 17
console.log(now.getSeconds());  // 39
console.log(now.getMilliseconds()); // e.g., 872
console.log(now.getTime());     // Timestamp (ms since 1970)

// 🧠 Use getUTC*() versions to extract UTC values instead of local.


// ------------------------------------------------------------
// 🔥 5️⃣ Changing a Date: Setters and Mutability
// ------------------------------------------------------------
const da = new Date(1759262295036);
console.log("Before:", da);

// Change the month to May (index 4)
da.setMonth(4);

console.log("After:", da);
// ⭐ Date objects are MUTABLE → the original object is modified.
// This is different from primitives like strings or numbers.


// ------------------------------------------------------------
// 🔥 6️⃣ Date Auto-Correction (Rollover)
// ------------------------------------------------------------
// JS auto-corrects invalid dates automatically.
const a = new Date(2025, 1, 30); // Feb 30, 2025 doesn’t exist
console.log(a); 
// ➡️ Sun Mar 02 2025 (auto-corrected!)
// Useful for adding days but can hide bugs if unexpected.


// ------------------------------------------------------------
// 🔥 7️⃣ Setting / Updating Date Values (Setters)
// ------------------------------------------------------------
const date = new Date();

date.setFullYear(2030);
date.setMonth(5); // June
date.setDate(15);
date.setHours(8);
date.setMinutes(45);
date.setSeconds(20);

console.log(date.toString());
// ➡️ Sat Jun 15 2030 08:45:20 GMT+0530 (IST)

// 🧠 JS auto-adjusts overflow → e.g., month=12 moves to next year.


// ------------------------------------------------------------
// 🔥 8️⃣ Formatting Dates for Display
// ------------------------------------------------------------
const now4 = new Date();

console.log(now4.toString());       // Full date/time string (local)
console.log(now4.toDateString());   // Just date → e.g., "Tue Oct 07 2025"
console.log(now4.toISOString());    // UTC ISO → "2025-10-07T04:47:38.872Z"
console.log(now4.toLocaleString()); // Region-based format → e.g., "10/7/2025, 10:17:38 AM"

console.log(now4.toLocaleString('en-IN', {
  weekday: 'long',
  year: 'numeric',
  month: 'long',
  day: 'numeric',
  hour: '2-digit',
  minute: '2-digit'
}));
// ➡️ "Tuesday, October 7, 2025 at 10:17 AM"


// ------------------------------------------------------------
// 🔥 9️⃣ Common Gotchas & Pitfalls
// ------------------------------------------------------------

// 1️⃣ Months are 0-indexed → Jan=0, Dec=11
new Date(2025, 0, 1);  // ✅ Jan 1, 2025
new Date(2025, 11, 25); // ✅ Dec 25, 2025

// 2️⃣ Mutable → Date can be changed accidentally
const d = new Date(2025, 9, 1);
d.setMonth(10); // Oops! changed to Nov
console.log(d); // Modified original date

// 3️⃣ Weird quirks
console.log(new Date(2025, 1, 30)); // Auto-corrects Feb 30 → Mar 2
console.log(new Date('2025-02-30')); // Invalid Date
console.log(new Date(2025, 0));      // Jan 1, 2025
console.log(new Date(2025));         // 😱 Jan 1, 1970 + 2025 ms!

// 4️⃣ String parsing is unreliable → avoid "new Date('some-date-string')"
// 5️⃣ Timezones are tricky → always know if you're in local or UTC.


// ------------------------------------------------------------
// 🔥 🔟 Why JS Date is Criticized
// ------------------------------------------------------------
// - Months start at 0, but days start at 1 🤦
// - Mutable → accidental changes
// - Inconsistent parsing of date strings
// - Auto-corrections can hide bugs
// - Handling timezones is painful


// ------------------------------------------------------------
// 🧩 11️⃣ Modern Solutions (Libraries)
// ------------------------------------------------------------
// ✅ Popular libraries that fix JS Date issues:
   // - Day.js  → Lightweight & easy (2KB)
   // - date-fns → Functional, tree-shakeable
   // - Luxon   → Powerful & modern replacement for Moment.js

// Example using Day.js:
// const dayjs = require('dayjs');
// console.log(dayjs().format('YYYY-MM-DD HH:mm:ss'));


// ------------------------------------------------------------
// ⏰ 12️⃣ The Future: Temporal API (Next-Gen JS Date)
// ------------------------------------------------------------
// Temporal is a new, modern API to handle dates/times properly.
// Immutable, clean, and timezone-safe.


// Example:
const dateT = Temporal.PlainDate.from('2025-10-01');
console.log(dateT.toString());  // '2025-10-01'
console.log(dateT.add({ days: 3 })); // '2025-10-04'
// ⭐ Immutable — returns a NEW date, doesn’t modify the old one.

// Temporal is in Stage 3 — coming soon to browsers & Node.js!


// ------------------------------------------------------------
// ⚡ Quick Recap
// ------------------------------------------------------------
//
// new Date()                     → Current date object
// new Date(y,m,d,h,mi,s,ms)      → Specific date
// new Date(ms)                   → Convert timestamp → Date
// Date.now()                     → Current time in ms (since 1970)
// toString()                     → Local readable format
// toISOString()                  → UTC standard (backend)
// toLocaleString()               → Localized format
// getFullYear(), getMonth()      → Extract parts
// setFullYear(), setMonth()      → Update parts (mutates)
// getTime()                      → Milliseconds since Epoch
// Date auto-corrects invalid dates automatically
// Temporal API → Next-gen Date handling (immutable, precise)
//
// ⭐ Always prefer UTC/ISO when working across systems!
// ------------------------------------------------------------



