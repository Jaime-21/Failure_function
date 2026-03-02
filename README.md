# Failure Function

## Environment

- Operating System: Windows 11
- programming language: Java
- IDE: IntelliJ IDEA Ultimate

## How to Run

1. Copy the failureFunction code and paste it into your preferred IDE.

2. If you want to change or add more strings to test the code, then go to the main part of the code, specifically to the TestCases function, and change the strings there or add more with “ ”.

## Description

This program implements the failure function algorithm described in Figure 3.19 of the book *Compilers: Principles, Techniques, & Tools*.

The failure function is computed for a given pattern and stored in an array.

## Algorithm Explanation

The algorithm processes the pattern from left to right and builds an array f[].  

For each position in the pattern, it calculates the length of the longest proper prefix that is also also a suffix of the substring ending at that position.

When a mismatch occurs, the algorithm does not restart from the beginning. Instead, it uses previously computed values of the failure function to determine how much of the pattern can still match.

## What is the failure function and what does it do?

The failure function is a table that is built from a given pattern before performing pattern matching. For each position in the pattern, it stores the length of the longest proper prefix that is also a suffix of the substring ending at that position. In other words, it measures how much of the beginning of the pattern repeats within itself up to that point.

The failure function is used in pattern matching algorithms, such as the Knuth-Morris-Pratt (KMP) algorithm. Its purpose is to avoid unnecessary comparisons when a mismatch occurs while searching for the pattern in a text. Instead of restarting the comparison from the beginning, the algorithm uses the information stored in the failure function to determine how far it can safely shift the pattern.
