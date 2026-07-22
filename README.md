   # Weighted Random Picker

A Java implementation of a weighted random picker that selects an item based on its weight probability.

The solution uses an injectable `Random` instance so that results can be reproduced during testing.

---

## Problem Statement

Given multiple items with different weights, select one item randomly where the probability of selection is proportional to its weight.

Example:

| Item | Weight |
|------|--------|
| Apple | 1 |
| Banana | 3 |
| Orange | 6 |

Total Weight = 10

Selection Probability:

- Apple → 10%
- Banana → 30%
- Orange → 60%

---

## Features

- Weighted random selection
- Injectable random source
- Deterministic testing support
- Supports generic data types
- Handles zero-weight items
- Handles invalid inputs
- Efficient selection using binary search

---

## Approach

The implementation uses the **Prefix Sum (Cumulative Weight)** approach.

Example:

Weights:
 
 Apple =1
 banana= 3
 Orange= 6

 
Cumulative weights:
Apple =1
Banana= 4
orange=10

A random value is generated between:


The corresponding range is found using binary search.

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| Initialization | O(n) |
| Pick Item | O(log n) |
| Space | O(n) |

---

## Edge Cases Handled

The implementation handles:

- Empty item list
- Null input
- Null random source
- Negative weights
- Zero-weight items
- All weights equal to zero
- Single item selection

---

## Project Structure

---

## How to Run

### Compile

```bash
javac src/WeightedRandomPicker.java

java -cp src WeightedRandomPicker

sample output 

Orange
Orange
Banana
Orange
Apple


---

Save the file.

Now your final project looks like:

```text
Weighted-Random-Picker
│
├── .gitignore
├── README.md
│
└── src
    └── WeightedRandomPicker.java

