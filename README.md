MST Edge Removal Project
This project implements a solution for the MST (Minimum Spanning Tree) edge removal bonus task.
Description
The program demonstrates:

Building a Minimum Spanning Tree using Kruskal's algorithm
Removing an edge from the MST
Finding connected components after removal
Finding a replacement edge to reconnect the components
Displaying the new MST


Algorithm Explanation

MST Construction: Uses Kruskal's algorithm with Union-Find data structure
Edge Removal: Removes a selected edge from the MST
Component Detection: Uses DFS to find disconnected components
Edge Replacement: Finds minimum weight edge connecting the two components