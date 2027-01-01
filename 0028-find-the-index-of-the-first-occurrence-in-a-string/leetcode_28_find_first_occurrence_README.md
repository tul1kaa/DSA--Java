# LeetCode 28 --- Find the Index of the First Occurrence in a String

**Problem:** Given two strings, `haystack` and `needle`, return the
index of the first occurrence of `needle` in `haystack`. Return `-1` if
`needle` does not occur.

For example:

``` java
haystack = "sadbutsad";
needle = "sad";
```

Output:

``` java
0
```

The substring `"sad"` occurs first at index `0`.

------------------------------------------------------------------------

# 1. My initial approach: Using nested loops

My first thought was to iterate through the entire `haystack` and
compare its characters with the characters of `needle`.

I decided to use two loops:

-   An outer loop to iterate through `haystack`.
-   An inner loop to iterate through `needle`.

My initial code structure was:

``` java
for (int i = 0; i < haystack.length(); i++) {

    for (int j = 0; j < needle.length(); j++) {

        // Compare characters

    }
}
```

### What was I trying to accomplish?

I wanted to check whether the current character of `haystack` matched
the first character of `needle`.

If it did, I wanted to check whether the next character of `haystack`
also matched the next character of `needle`.

I would continue doing this until either:

1.  All characters of `needle` matched consecutive characters in
    `haystack`.
2.  A mismatch occurred.

If all characters matched, I would return the starting index.

If a mismatch occurred, I would break out of the inner loop and let the
outer loop try another starting position.

**This is the correct fundamental approach.** It is called the
brute-force substring search approach.

------------------------------------------------------------------------

# 2. My first implementation: Incrementing `i` inside the inner loop

My initial idea was that whenever a character matched, I would increment
`i` so that I could compare the next character of `haystack` with the
next character of `needle`.

My code looked like this:

``` java
class Solution {
    public int strStr(String haystack, String needle) {

        for (int i = 0; i < haystack.length(); i++) {

            for (int j = 0; j < needle.length(); j++) {

                if (haystack.charAt(i) == needle.charAt(j)) {

                    i++;

                    if (j == needle.length() - 1) {
                        return i - needle.length() - 1;
                    }
                }

                else {
                    break;
                }
            }
        }

        return -1;
    }
}
```

### Why did I increment `i`?

Consider:

``` java
haystack = "hello";
needle = "ll";
```

I wanted the following comparisons:

  Comparison                   Haystack index   Needle index
  -------------------------- ---------------- --------------
  First `l` vs first `l`                    2              0
  Second `l` vs second `l`                  3              1

Therefore, I incremented `i` after every successful comparison.

### What was wrong with this?

The problem was that `i` was already being controlled by the outer loop.

Remember:

``` java
for (int i = 0; i < haystack.length(); i++)
```

The outer loop automatically increments `i` after every iteration.

By incrementing `i` inside the inner loop, I was modifying the same
variable from two different places.

This created a problem when a partial match failed.

### Understanding the problem through a dry run

Consider:

``` java
haystack = "abxabc";
needle = "abc";
```

The correct answer is `3`.

Initially:

``` java
i = 0;
j = 0;
```

  Step     `i`   `j` Comparison   Result
  ------ ----- ----- ------------ ----------
  1          0     0 a == a       Match
  2          1     1 b == b       Match
  3          2     2 x == c       Mismatch

After the first two matches, I had incremented `i` twice.

When the mismatch occurred, I executed:

``` java
break;
```

This only terminated the inner loop.

The outer loop then executed its own increment:

``` java
i++;
```

Consequently, `i` became `3`.

In this particular example, that happens to be the correct starting
position. But the approach is not generally correct.

Consider:

``` java
haystack = "aab";
needle = "ab";
```

The correct answer is `1`.

At `i = 0`:

-   `a` matches `a`.
-   I increment `i` to `1`.
-   Next, I compare `haystack[1]` with `needle[1]`.
-   `a != b`, so I break.
-   The outer loop increments `i` to `2`.

I have skipped index `1`, which was actually the correct starting
position!

**My mistake:** I was using the outer loop's starting-position variable
to traverse the characters inside a matching attempt.

------------------------------------------------------------------------

# 3. My attempt to fix it: Using `i--`

I then suggested that I could simply write:

``` java
else {
    i--;
    break;
}
```

My reasoning was that if I had incremented `i` inside the inner loop, I
could decrement it when a mismatch occurred.

This was a reasonable attempt to repair the problem.

However, it wasn't sufficient.

Consider:

``` java
haystack = "abxabc";
needle = "abc";
```

At index `0`:

-   `a` matches.
-   `b` matches.
-   `x` does not match.

I have incremented `i` twice.

One `i--` would only undo one increment.

I would need to know exactly how many times I had incremented `i` during
that attempt.

At this point, I realised that trying to reverse the increments was
unnecessarily complicated.

There was a better way to structure the code.

------------------------------------------------------------------------

# 4. My improved approach: Introducing a temporary variable `k`

Instead of modifying `i`, I introduced another variable:

``` java
int k = i;
```

This was the most important improvement in my approach.

I now had three variables, each with a distinct responsibility.

  Variable   Responsibility
  ---------- -----------------------------------------------------
  `i`        Starting index of the current attempt in `haystack`
  `j`        Current index in `needle`
  `k`        Current index in `haystack` being compared

This separation solved the problem of losing the original starting
index.

### Why does this work?

At the beginning of every outer loop iteration:

``` java
int k = i;
```

This makes `k` start from the current position of `i`.

Whenever a character matches, I increment `k`:

``` java
k++;
```

But I never modify `i` inside the inner loop.

Therefore, if a mismatch occurs, I can simply break out of the inner
loop.

The outer loop will increment `i` normally and start another attempt.

### Example

``` java
haystack = "aab";
needle = "ab";
```

Initially:

``` java
i = 0;
k = 0;
j = 0;
```

  Step     `i`   `k`   `j` Comparison
  ------ ----- ----- ----- ------------
  1          0     0     0 a == a
  2          0     1     1 a != b

The inner loop breaks.

Notice something important:

**`i` is still 0.**

It hasn't been modified.

The outer loop increments `i` to `1`.

A new inner-loop attempt begins:

``` java
k = i;
```

Therefore:

``` java
i = 1;
k = 1;
j = 0;
```

Now:

  Step     `i`   `k`   `j` Comparison
  ------ ----- ----- ----- ------------
  1          1     1     0 a == a
  2          1     2     1 b == b

All characters match!

The answer is `1`.

This is exactly what I wanted my original approach to accomplish.

------------------------------------------------------------------------

# 5. Understanding the success condition

In my updated code, I had:

``` java
if (k == needle.length() - 1) {
    return i - needle.length() - 1;
}
```

There were two problems here.

### Problem A: Comparing indices from different strings

`k` represents an index in `haystack`.

But:

``` java
needle.length() - 1
```

represents the last index of `needle`.

These are different coordinate systems.

I shouldn't compare them to determine whether the needle has been
completely traversed.

Instead, I should use `j`.

Remember, `j` represents my current position in `needle`.

The last index of `needle` is:

``` java
needle.length() - 1
```

Therefore, if:

``` java
j == needle.length() - 1
```

I have successfully matched the last character of `needle`.

That means the entire needle has been matched.

### Problem B: My return statement

I wrote:

``` java
return i - needle.length() - 1;
```

But now that I'm using `k`, `i` never changes inside the inner loop.

It always preserves the starting index.

Therefore, I don't need to calculate backwards.

I can simply return:

``` java
return i;
```

------------------------------------------------------------------------

# 6. Understanding the boundary check

This was the part that initially confused me the most.

I understood that `k` was moving through `haystack`, but I wasn't
immediately seeing why it could cause an error.

Let's understand it properly.

### What are valid indices?

Consider:

``` java
haystack = "abc";
```

The string has a length of `3`.

Its valid indices are:

  Character     a   b   c
  ----------- --- --- ---
  Index         0   1   2

There is no index `3`.

The last valid index is always:

``` java
haystack.length() - 1
```

### How can `k` go out of bounds?

Consider:

``` java
haystack = "abc";
needle = "cd";
```

Suppose the outer loop reaches:

``` java
i = 2;
```

At the beginning of the attempt:

``` java
k = 2;
j = 0;
```

Now the comparison:

``` java
haystack.charAt(k) == needle.charAt(j)
```

becomes:

``` java
haystack.charAt(2) == needle.charAt(0)
```

Both characters are `c`.

The comparison succeeds.

I increment:

``` java
k++;
```

Now:

``` java
k = 3;
```

I also move to the next iteration of the inner loop:

``` java
j = 1;
```

Now Java attempts:

``` java
haystack.charAt(3)
```

But index `3` doesn't exist!

This causes:

``` java
StringIndexOutOfBoundsException
```

### My proposed solution

I suggested:

``` java
if (k > haystack.length() - 1) {
    break;
}
```

This is correct.

An equivalent and slightly cleaner expression is:

``` java
if (k >= haystack.length()) {
    break;
}
```

Why?

Because the length of the string is `3`, and valid indices are `0`, `1`,
and `2`.

Therefore, if `k` becomes `3` or greater, it is no longer a valid index.

### Where should I put this check?

Before accessing:

``` java
haystack.charAt(k)
```

For example:

``` java
if (k >= haystack.length()) {
    break;
}

if (haystack.charAt(k) == needle.charAt(j)) {
    k++;
}
else {
    break;
}
```

The order matters.

If I try to access `haystack.charAt(k)` first and only check the
boundary afterwards, the exception has already occurred.

### Another optimisation I discovered

Instead of allowing the outer loop to test every index, I can restrict
its range:

``` java
for (int i = 0; i <= haystack.length() - needle.length(); i++)
```

Why does this work?

Suppose:

``` java
haystack = "abcde";
needle = "cd";
```

The length of `haystack` is `5`.

The length of `needle` is `2`.

The last possible starting index is:

``` java
5 - 2 = 3
```

Therefore, I only need to test starting indices:

``` text
0, 1, 2, 3
```

Starting at index `4` would be pointless because there is only one
character remaining, whereas I need two.

This restriction guarantees that there are enough characters remaining
for the entire needle to fit.

Consequently, I don't need a separate `k` boundary check if I use this
outer-loop condition and keep the inner loop within `needle.length()`.

------------------------------------------------------------------------

# 7. My final implementation

Here is the complete version using the temporary `k` variable and the
improved outer-loop boundary.

``` java
class Solution {
    public int strStr(String haystack, String needle) {

        for (int i = 0; i <= haystack.length() - needle.length(); i++) {

            int k = i;

            for (int j = 0; j < needle.length(); j++) {

                if (haystack.charAt(k) == needle.charAt(j)) {

                    k++;

                    if (j == needle.length() - 1) {
                        return i;
                    }
                }

                else {
                    break;
                }
            }
        }

        return -1;
    }
}
```

This is a valid brute-force solution for LeetCode 28.

One small observation: the inner `if (j == needle.length() - 1)` can be
replaced with a check after the inner loop, but your current structure
is perfectly understandable and works.

------------------------------------------------------------------------

# 8. Complexity analysis

Let:

-   `n` = length of `haystack`
-   `m` = length of `needle`

### Time complexity: O(n × m)

In the worst case, for each possible starting position in `haystack`, I
might compare up to `m` characters.

For example:

``` java
haystack = "aaaaaaaaab";
needle = "aaaab";
```

Many starting positions will result in several successful comparisons
before a mismatch.

Therefore, the worst-case time complexity is:

\[ O(n `\times `{=tex}m) \]

### Space complexity: O(1)

I am only using three integer variables:

-   `i`
-   `j`
-   `k`

I am not creating another array, string, or collection.

Therefore:

\[ O(1) \]

------------------------------------------------------------------------

# 9. What I actually learned from this problem

This problem taught me several things beyond substring searching.

  -----------------------------------------------------------------------
  Concept                             What I learned
  ----------------------------------- -----------------------------------
  Nested loops                        The inner loop can terminate
                                      independently using `break`.

  Loop variables                      Modifying an outer loop variable
                                      inside an inner loop can interfere
                                      with iteration.

  Temporary variables                 A separate variable can traverse
                                      data without losing the original
                                      starting position.

  Indexing                            The index of one string should not
                                      be confused with the index of
                                      another string.

  String methods                      `charAt()` requires a valid index.

  Boundary conditions                 I must ensure that an index is
                                      valid before accessing an element.

  Loop optimisation                   I can restrict the outer loop to
                                      positions where a complete match is
                                      possible.

  Return values                       Preserving the original starting
                                      index makes returning the answer
                                      much simpler.
  -----------------------------------------------------------------------

------------------------------------------------------------------------

# 10. My problem-solving progression

1.  **Initial idea: Nested loops**\
    Iterate through both strings and compare their characters.\
    **Result:** Correct fundamental approach.

2.  **First implementation: Increment `i`**\
    Move through `haystack` by modifying the outer loop variable.\
    **Result:** Incorrect implementation.

3.  **First attempted fix: `i--`**\
    Try to reverse increments when a mismatch occurs.\
    **Result:** Incomplete fix.

4.  **Second implementation: Introduce `k`**\
    Preserve `i` as the starting index and use `k` to traverse
    `haystack`.\
    **Result:** Correct improvement.

5.  **Success condition**\
    Use `j` to determine whether the entire needle has matched, then
    return `i`.\
    **Result:** Corrected.

6.  **Boundary check**\
    Understand why `k` can exceed the valid indices of `haystack`.\
    **Result:** Understood.

7.  **Outer-loop optimisation**\
    Stop testing starting positions where the entire needle cannot fit.\
    **Result:** Optimised.

------------------------------------------------------------------------

## Final takeaway

A particularly important principle from this exercise is:

**A variable should have a clearly defined responsibility.**

In this problem:

-   `i` remembers where a matching attempt began.
-   `j` remembers how far I've progressed through the needle.
-   `k` remembers where I am currently looking in the haystack.

When I tried to make `i` perform two jobs, I created a problem. When I
separated those responsibilities, the solution became much easier to
reason about.

That's a useful programming habit that will come up repeatedly in
arrays, two pointers, sliding windows, recursion and backtracking.

**Practice suggestion:** Save this as your reference, understand the
code, close it, and try writing the solution from memory tomorrow.
That's how you'll know whether you've actually learned it.
