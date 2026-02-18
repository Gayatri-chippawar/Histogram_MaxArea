# 📊 Maximum Area in Histogram
## 📌 Problem Statement

Given an array representing the heights of bars in a histogram, find the maximum rectangular area that can be formed within the histogram.

Each bar has:

Width = 1

Height = heights[i]

## 🧠 Approach Used

This solution uses the Stack Data Structure to efficiently compute:

Next Smaller Element to Left (NSL)

Next Smaller Element to Right (NSR)

These help determine the maximum width for each bar.

💡 Core Idea

For each bar:

Width = NSR[i] - NSL[i] - 1
Area = height[i] × width


We compute area for every bar and return the maximum.

## ⚙️ Algorithm Steps

Compute Next Smaller to Left (NSL) using stack.

Compute Next Smaller to Right (NSR) using stack.

For each index:

Calculate width.

Compute area.

Track and return maximum area.

## ⏱ Time & Space Complexity
Complexity Type	Value
Time Complexity	O(n)
Space Complexity	O(n)

Each element is pushed and popped at most once.

## 🧱 Example

Input:

[2, 1, 5, 6, 2, 3]


Output:

10


Explanation:
Maximum rectangle is formed between heights 5 and 6 → Area = 5 × 2 = 10

## 🛠 Concepts Used

Stack (Monotonic Stack Pattern)

Next Smaller Element

Array Traversal

Greedy Width Calculation

## 📚 Why Stack?

A stack helps maintain indices of increasing heights, allowing efficient:

Left boundary detection

Right boundary detection

Without stack, brute force would take O(n²).

## 🎯 Learning Outcome

After implementing this, you understand:

Monotonic stack technique

Histogram-based rectangle problems

Optimizing brute force using stacks

Pattern used in many DSA problems
