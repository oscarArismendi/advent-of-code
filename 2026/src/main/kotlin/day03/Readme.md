## Thought process part 1

- Just want to mirror the positions of trees to see if they form a square

## Thought process part 2

.#...
....#
.....
#....
...#.

Its corners are (row 0, col 1), (1, 4), (4, 3) and (3, 0). Going from (0, 1) to (1, 4)
is (dr,dc) aka (1,3) -> (dc,-dr) -> (-dr,-dc) -> (-dc,dr)    

The rotation was the most important part, just remember take small step when working with geometry puzzles