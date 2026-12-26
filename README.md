## Disclaimer I know it's spelled Breadth First
- It was a joke

## (6/6/2024) ways to make graph generation better
- run traverse on point that is being connected to all found nodes so that any nodes connected to it will be recognized as connected as well
- make anchor point for initial checking random

## (6/7/2024) update on better graph generation
- anchor point is now random
- for some reason if traverse is run on point it can result in a node with no connections, further inspection is required and relevant code has been commented out on line 125 to maintain functionality.

## (6/10/2024) implemented depth first search algorithm
- comma on the end of print needs to be removed
- perhaps implement something to add the total weight of the path
- implement breadth first search next

## (6/12/2024) breadth first search algorithm fully implemented
- for some reason depth first search will break at runtime sometimes (rare)
