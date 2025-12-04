The Minimalist Edge Cover 
Reporter: Deputat Anton
Variant: 3
Style: None

Ok you know what it is teh last report for the algo course why not go wild with it. Good luck reading this piece of disaster i made just for your and mine fun

This project implements the algorithm to find the Minimum Edge Cover C_min in a general undirected graph.

1. Theoretical Background

Why bother finding C_min directly when we can just find its cooler, more famous cousin?

The entire existence of the Minimum Edge Cover is determined by the Maximum Matching M_max, according to this sacred (and probably non-christianic) formula:

C_min = V - M_max

Our Strategy was Simple:

Find M_max. (Where the wheels came off(probably mine))

Calculate C_min using the size of M_max.

Build C_min by starting with M_max and throwing in extra edges until every single vertex feels covered.

2. Matching Algorithm

The Inconvenient Truth: General Graphs

The problem requires a solution for general graphs. This means graphs can contain odd cycles (like C_5, the pentagon).

Finding the true M_max in a general graph demands the terrifyingly complex Edmonds' Blossom Algorithm . This algorithm is famous for being incredibly hard to implement correctly, as it involves dynamically "shrinking" these odd cycles into single vertices to continue the search. I do not really know how to do that and i tried and failed miserably so i did everything i could.

Our Solution

Since nobody has time for O(VE^2) and dynamic blossom management in a simple homework assignment, we decided to use the classic DFS-based Augmenting Path Algorithm (the one that works perfectly for our sweet, innocent bipartite graphs).

Result: It's fast, it's elegant, and it's mathematically incorrect for general graphs. It only finds M'_max, a local maximum, whenever a nasty odd cycle blocks the path. But hey, we tried!

3. Custom Java Results

We ran the custom Java implementation against three test cases. Note how our implementation is lightning fast for small inputs (because it skips the hard math).

Example 1: Simple Bipartite Graph (Success Story)

V = 6. Edges: (0, 3), (0, 4), (1, 3), (1, 4), (2, 4), (2, 5).

Why it worked: Bipartite graphs have no odd cycles, so our simplistic DFS found the true M_max.

M'_max Edges (1, 3), (0, 4), (2, 5)

Time (ns) 8,755,600 (Slow due to JVM startup for the first example run)


Example 2: Graph with Odd Cycle C_5 (The Tragic Flop)

V = 5. Edges: (0, 1), (1, 2), (2, 3), (3, 4), (4, 0).

The Problem: The true M_max is 2. Our algorithm encountered the C_5 cycle, panicked, and got stuck.

M'_max Edges (0, 4)

Time (ns) 197,900 (Look how fast we are when we skip the hard part!)

Example 3: Graph with Isolated Vertex

V = 4. Edges: (0, 1).

Result: Correctly detected the isolation. Good to know we can handle the absolute basics functions.

4. Speed vs. Sanity

We checked the runtime to see if being wrong was at least fast:

Analysis

Ex 1 (Bipartite) Java: 8,755,600 Netx: around 1,000,000

NetworkX (highly optimized C/Python) is significantly faster, even with complex code overhead.

Ex 2 (C_5) Java: 197,900 Netx: 900,000

Our code is faster here because it’s so small and optimized for simple recursion. We are faster when we fail.

Conclusion: The custom implementation is a fantastic educational tool for understanding the relationship C_min = V - M_max.However, for professional use or for any general graph containing an odd cycle, you absolutely must use the Edmonds' Blossom Algorithm (or, you know, a library that already implemented it, like NetworkX). So that's it folks. Good bye!