#include <stdio.h>
#include <stdlib.h>

struct Edge { int src, dest, weight; };
struct Graph { int V, E; struct Edge* edge; };
struct Subset { int parent; int rank; };

// Function to find set of an element (Path Compression)
int find(struct Subset subsets[], int i) {
    if (subsets[i].parent != i)
        subsets[i].parent = find(subsets, subsets[i].parent);
    return subsets[i].parent;
}

// Function to perform union of two sets (Union by Rank)
void Union(struct Subset subsets[], int x, int y) {
    if (subsets[x].rank < subsets[y].rank) subsets[x].parent = y;
    else if (subsets[x].rank > subsets[y].rank) subsets[y].parent = x;
    else { subsets[y].parent = x; subsets[x].rank++; }
}

// Compare edges based on weight
int compareEdges(const void* a, const void* b) {
    return ((struct Edge*)a)->weight - ((struct Edge*)b)->weight;
}

void KruskalMST(struct Graph* graph) {
    int V = graph->V;
    struct Edge result[V];
    qsort(graph->edge, graph->E, sizeof(graph->edge[0]), compareEdges); // Sort edges

    struct Subset* subsets = (struct Subset*)malloc(V * sizeof(struct Subset));
    for (int v = 0; v < V; ++v) { subsets[v].parent = v; subsets[v].rank = 0; }

    int e = 0, i = 0;
    while (e < V - 1 && i < graph->E) {
        struct Edge next_edge = graph->edge[i++];
        int x = find(subsets, next_edge.src);
        int y = find(subsets, next_edge.dest);
        if (x != y) { // Check for cycle
            result[e++] = next_edge;
            Union(subsets, x, y); // Union-Find operations
        }
    }
    printf("Edges in MST: \n");
    for (i = 0; i < e; ++i) printf("%d -- %d == %d\n", result[i].src, result[i].dest, result[i].weight);
    free(subsets);
}

int main() {
    int V = 4, E = 5;
    struct Graph* graph = (struct Graph*)malloc(sizeof(struct Graph));
    graph->V = V; graph->E = E;
    graph->edge = (struct Edge*)malloc(E * sizeof(struct Edge));
    // Example Graph Input
    graph->edge[0] = (struct Edge){0, 1, 10};
    graph->edge[1] = (struct Edge){0, 2, 6};
    graph->edge[2] = (struct Edge){0, 3, 5};
    graph->edge[3] = (struct Edge){1, 3, 15};
    graph->edge[4] = (struct Edge){2, 3, 4};
    KruskalMST(graph);
    return 0;
}
