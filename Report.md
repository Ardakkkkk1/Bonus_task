# String Algorithm Implementation Report

## Algorithm Selection

I chose the Knuth-Morris-Pratt (KMP) algorithm because it's good for finding patterns in text. KMP is faster than basic string matching because it doesn't go back in the text when there's a mismatch.

## How It Works

The algorithm has two parts:

1. **Build prefix table**: This creates a table that stores the longest proper prefix which is also a suffix for each position in the pattern. This helps us know how much to shift the pattern when we find a mismatch.

2. **Search**: We go through the text once and use the table to skip unnecessary comparisons.

## Implementation Details

The code has two main methods:
- `buildTable()` - creates the prefix table for the pattern
- `search()` - finds all occurrences of pattern in text

## Test Results

**Test 1 - Short String**
- Text: "mama_myla_ramu"
- Pattern: "ma"
- Found at positions: 0, 2
- Total matches: 2

**Test 2 - Medium String**
- Text: "abracadabrabrabracadabra"
- Pattern: "abra"
- Found at positions: 0, 7, 10, 13, 20
- Total matches: 5

**Test 3 - Longer String**
- Text: "inthisprojectweimplementastringsearchalgorithmtofindpatternsinslightlylongertextswherepatternsmayrepeatmultipletimes"
- Pattern: "pattern"
- Found at positions: 52, 86
- Total matches: 2

**Test 4 - No Match**
- Text: "hello world"
- Pattern: "xyz"
- Result: Pattern not found

## Complexity Analysis

**Time Complexity:**
- Building the table: O(m) where m is pattern length
- Searching: O(n) where n is text length
- Total: O(n + m)

This is better than the naive approach which is O(n * m).

**Space Complexity:**
- O(m) for the prefix table

The algorithm only needs extra space for the table, which depends on pattern length.

## Observations

The algorithm works well on all test cases. It finds multiple occurrences correctly and handles cases where the pattern doesn't exist. The longer text didn't cause any problems, showing that the algorithm scales well.

One thing I noticed is that the algorithm keeps searching after finding a match, which is why it can find multiple occurrences in one pass through the text.

## Conclusion

KMP is a practical algorithm for pattern matching. It's more complex than the basic approach but the performance improvement is worth it for longer texts or when you need to search many times.