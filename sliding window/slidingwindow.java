🧠 Two Pointers vs Sliding Window

Two Pointers → pointers move TOWARDS each other
←————————→
[  l          r  ]

Sliding Window → window expands/shrinks from ONE direction
————————→
[  l    r  ]→→→→

🪟 Two Types of Sliding Window

Type 1 — Fixed Size Window

[1, 3, 5, 2, 8, 4]  k=3
 |-----|              window slides →
    |-----|
       |-----|

Type 2 — Dynamic Size Window

[a, b, c, a, b]
 |--|              expand right until invalid
 |-----|           
    |--|           shrink left to make valid again

🎯 Trigger Words to Identify Sliding Window

"subarray"         → think sliding window
"substring"        → think sliding window
"contiguous"       → think sliding window
"longest/shortest" → think dynamic window
"exactly k / size k" → think fixed window
"maximum/minimum sum" → think fixed window

🧠 Core Insight to Remember

Dynamic Sliding Window Template:

for (right = 0; right < n; right++) {
    // 1. ADD nums[right] to window

    // 2. SHRINK from left while window is INVALID
    while (window is invalid) {
        remove nums[left]
        left++
    }

    // 3. UPDATE answer (window is always valid here)
    answer = Math.max(answer, right - left + 1)
}

Window size at any point = right - left + 1

