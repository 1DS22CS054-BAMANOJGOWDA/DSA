class Solution {
    public String minWindow(String s, String t) {
        if(s.length() == 0 || t.length() == 0){
            return "";
        }

        Map<Character,Integer> needmap = new HashMap<>();
        for(char c : t.toCharArray()){
            needmap.put(c,needmap.getOrDefault(c,0)+1);
        }

        int required = needmap.size();
        int formed = 0;

        Map<Character,Integer> windowmap = new HashMap<>();

        int left = 0;
        int minlen = Integer.MAX_VALUE;
        int minleft = 0;

        for(int right = 0;right < s.length();right++){
            char c = s.charAt(right);
            windowmap.put(c,windowmap.getOrDefault(c,0)+1);

            if(needmap.containsKey(c) && windowmap.get(c).equals(needmap.get(c))){
                formed++;
            }

            while(formed == required){
                if(right - left + 1 < minlen){
                    minlen = right - left + 1;
                    minleft = left;
                }
                char leftchar = s.charAt(left);
                windowmap.put(leftchar,windowmap.get(leftchar) - 1);

                if (needmap.containsKey(leftchar) &&
                    windowmap.get(leftchar) < needmap.get(leftchar)) {
                    formed--;
                }
                left++;     
            }
            
        }
        return minlen == Integer.MAX_VALUE ? "" : s.substring(minleft, minleft + minlen);
    }
}

/*
# 🔴 Minimum Window Substring (Sliding Window)

## 🧠 Problem Statement

Given two strings `s` and `t`, find the **smallest substring in `s`** that contains all characters of `t` (including frequency).

If no such substring exists, return "".

---

## 🔍 How to Identify the Approach

### Key Observations:

* We are asked for a **substring** → contiguous → think **Sliding Window**
* We need to:

  * **Include all characters of `t`**
  * **Minimize window size**

### Pattern Recognition:

👉 This is a classic **Sliding Window + HashMap** problem

---

## 🧠 Intuition

1. Expand the window until it becomes **valid** (contains all required characters)
2. Once valid → **shrink the window** to make it as small as possible
3. Keep track of the **minimum window**

👉 Repeat this process for entire string

---

## ⚙️ Approach (Step-by-Step)

### Step 1: Build Frequency Map

Create `needMap` to store characters of `t`

Example:

```
t = "AABC"
needMap = {A=2, B=1, C=1}
```

---

### Step 2: Initialize Variables

* `required` → number of unique characters needed
* `formed` → number of characters currently satisfied
* `windowMap` → frequency of characters in current window
* `left` → start of window
* `right` → end of window

---

### Step 3: Expand Window

* Move `right` pointer
* Add character to `windowMap`
* If frequency matches `needMap`, increment `formed`

---

### Step 4: Check Valid Window

👉 Window is valid when:

```
formed == required
```

---

### Step 5: Shrink Window

While window is valid:

1. Update minimum window
2. Remove `left` character
3. If removal breaks requirement:

   ```
   windowMap[leftChar] < needMap[leftChar]
   ```

   → decrement `formed`
4. Move `left`

---

### Step 6: Return Result

If no valid window:

```
return ""
```

Else:

```
return s.substring(minLeft, minLeft + minLen)
```

---

## 🔑 Key Concepts

* `needMap` → what we need
* `windowMap` → what we have
* `formed == required` → window is valid
* `minLeft` → start index of best window

---

## 🧠 Sliding Window Pattern

```
Expand → until valid
Shrink → to minimize
Repeat
```

---

## ⏱ Time Complexity

```
O(n)
```

* Each character is visited at most **twice**
  (once by right pointer, once by left pointer)

---

## 🧠 Space Complexity

```
O(k)
```

* k = number of unique characters in `t`

---

## ⚠️ Common Mistakes

1. ❌ Forgetting to shrink window
2. ❌ Infinite loop (not updating left inside while)
3. ❌ Incorrect `formed--` condition
4. ❌ Using substring inside loop (inefficient)

---

## 🔥 Interview Tips

* Always explain:

  * Why sliding window?
  * What makes window valid?
* Clearly mention:

  ```
  formed == required
  ```
* Explain both expand and shrink phases

---

## 💡 Key Takeaway

👉 This problem teaches:

* Sliding Window optimization
* Frequency tracking using HashMap
* Two-pointer technique

---

## 🚀 Final Thought

Whenever you see:

* "smallest substring"
* "contains all characters"

👉 Think:

```
Sliding Window + HashMap
```


*/
