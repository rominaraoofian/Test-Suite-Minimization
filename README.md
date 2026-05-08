# Test Suite Minimization

## Overview
This project focuses on optimizing regression testing by reducing the number of executed test cases while maintaining high software coverage. The problem is treated as a multi-objective optimization task where both test suite size and coverage quality must be balanced.

Two approaches are implemented and compared:

- **NSGA-II** (Non-dominated Sorting Genetic Algorithm II)
- **Random Search**

## Objectives
- Minimize the size of the test suite
- Maximize test coverage

Since these objectives conflict with each other, the project aims to generate efficient trade-off solutions instead of a single optimal result.

## Solution Approach

### NSGA-II
NSGA-II uses evolutionary operations such as:
- Selection
- Crossover
- Mutation

Each chromosome represents a subset of test cases, and solutions are evaluated based on coverage and suite size. The algorithm produces a Pareto Front of non-dominated solutions.

### Random Search
Random Search generates random candidate solutions and is used as a baseline to compare against NSGA-II performance.
