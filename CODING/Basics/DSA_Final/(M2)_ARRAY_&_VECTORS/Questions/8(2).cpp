// Trapping rain problem

// Optimised method (TC-O(n), SC-O(n))
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

int main() {
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    if (n < 3) {
        cout << "Water unit is: 0";
        return 0;
    }

    vector<int> v(n);
    cout << "Enter elements: ";
    for (int i = 0; i < n; i++) {
        cin >> v[i];
    }

    vector<int>left_hmax(n);
    vector<int>right_hmax(n);

    left_hmax[0] = v[0];
    for (int i = 1; i < n; i++) {
        left_hmax[i] = max(left_hmax[i - 1], v[i]);
    }

    right_hmax[n - 1] = v[n - 1];
    for (int i = n - 2; i >= 0; i--) {
        right_hmax[i] = max(right_hmax[i + 1], v[i]);
    }

    int water = 0;
    for (int i = 1; i < n - 1; i++) {
        int store = min(left_hmax[i], right_hmax[i]) - v[i];
        if (store > 0) water += store;
    }

    cout << "Water unit is: " << water;
}

// ⭐️⭐️Complete concept⭐️⭐️

// ======================
// TRAPPING RAIN WATER — SHORT NOTES
// ======================

// CORE PROBLEM IDEA
// -----------------
// • Water can be trapped at index i only if there is a wall on BOTH sides.
// • Water level is decided by the SHORTER wall (water leaks from the shorter side).
// • Bar itself does NOT store water → it occupies space.

// --------------------------------
// BASIC WATER LOGIC (PER INDEX)
// --------------------------------
// water[i] = (water level at i) − height[i]

// Water level at i = min(left boundary, right boundary)

// If result is negative → water = 0

// --------------------------------
// WHAT ARE LEFT & RIGHT BOUNDARIES?
// --------------------------------
// • Left boundary  = tallest bar on the LEFT side
// • Right boundary = tallest bar on the RIGHT side

// Tallest = MAX height, not smallest.

// --------------------------------
// WHY WE USE MAX (VERY IMPORTANT)
// --------------------------------
// We use MAX to find boundaries because:
// • Only tall walls can block water
// • Short walls cannot hold water

// Prefix logic:
// leftMax[i] = max(leftMax[i-1], height[i])
// rightMax[i] = max(rightMax[i+1], height[i])

// Meaning:
// "Tallest wall seen so far"

// --------------------------------
// WHY height[i] IS INCLUDED IN PREFIX MAX
// --------------------------------
// Including index i is SAFE because:
// • If height[i] is tall → water = min(boundary, boundary) − height[i] = 0
// • If height[i] is small → boundaries dominate

// Bars do NOT hold water because subtraction enforces it.

// Including i simplifies code and removes edge cases.

// --------------------------------
// YOUR OLD METHOD VS PREFIX MAX
// --------------------------------
// Old brute-force:
// • Excluded index i
// • Got negative water
// • Clamped negative to 0

// Prefix-max:
// • Includes index i
// • Subtraction auto-cancels water
// • No explicit negative handling needed

// BOTH ARE LOGICALLY CORRECT.

// --------------------------------
// WHY YOUR BRUTE-FORCE WAS O(n²)
// --------------------------------
// For every index i:
// • Scan left side  → O(n)
// • Scan right side → O(n)

// Total = n × n = O(n²)

// --------------------------------
// WHY PREFIX MAX IS O(n)
// --------------------------------
// • leftMax built in ONE loop
// • rightMax built in ONE loop
// • water computed in ONE loop

// Total work = O(n)

// NO repeated scanning.

// --------------------------------
// CORRECT PREFIX MAX IMPLEMENTATION
// --------------------------------
// leftMax[0] = height[0]
// for i = 1 → n-1:
//     leftMax[i] = max(leftMax[i-1], height[i])

// rightMax[n-1] = height[n-1]
// for i = n-2 → 0:
//     rightMax[i] = max(rightMax[i+1], height[i])

// --------------------------------
// WATER CALCULATION
// --------------------------------
// for i = 1 → n-2:
//     water += max(0, min(leftMax[i], rightMax[i]) - height[i])

// --------------------------------
// IMPORTANT TRUTHS (LOCK THESE)
// --------------------------------
// • MAX is used to FIND boundaries
// • MIN is used to LIMIT water
// • height[i] never stores water
// • Negative water means "no water here"
// • Including index i is for simplicity, not correctness
// • You CANNOT remove MAX — ever

// --------------------------------
// MENTAL ONE-LINERS (REVISION)
// --------------------------------
// • "Boundaries are tall walls, not small ones"
// • "Water depends on the shorter boundary"
// • "Bars occupy space, water sits above them"
// • "Prefix max = tallest wall seen so far"
// • "Optimization = removing repeated work"

// --------------------------------
// FINAL STATUS
// --------------------------------
// ✔ You understand brute force
// ✔ You understand prefix max
// ✔ You understand why MAX is needed
// ✔ You understand why height[i] is included
// ✔ You understand why subtraction/clamping exists

// Problem fully mastered.
// ======================