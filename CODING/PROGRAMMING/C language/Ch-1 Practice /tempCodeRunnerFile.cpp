#include <iostream>
#include <vector>
#include <cstdlib>
#include <ctime>

using namespace std;

const int SIZE = 5; // Grid size (5x5)
const int CANDY_TYPES = 5; // Number of different candies
char candies[CANDY_TYPES] = {'A', 'B', 'C', 'D', 'E'}; // Candy types

vector<vector<char>> grid(SIZE, vector<char>(SIZE)); // 2D grid

// Function to generate a random candy grid
void generateGrid() {
    srand(time(0));
    for (int i = 0; i < SIZE; i++) {
        for (int j = 0; j < SIZE; j++) {
            grid[i][j] = candies[rand() % CANDY_TYPES]; // Assign random candy
        }
    }
}

// Function to print the grid
void printGrid() {
    cout << "\nCandy Grid:\n";
    for (int i = 0; i < SIZE; i++) {
        for (int j = 0; j < SIZE; j++) {
            cout << grid[i][j] << " ";
        }
        cout << endl;
    }
}

// Function to swap two candies
void swapCandies(int x1, int y1, int x2, int y2) {
    swap(grid[x1][y1], grid[x2][y2]);
}

// Function to check for matches of 3 or more
bool checkMatches() {
    vector<vector<bool>> marked(SIZE, vector<bool>(SIZE, false));
    bool foundMatch = false;

    // Check for horizontal matches
    for (int i = 0; i < SIZE; i++) {
        for (int j = 0; j < SIZE - 2; j++) {
            if (grid[i][j] == grid[i][j + 1] && grid[i][j] == grid[i][j + 2]) {
                marked[i][j] = marked[i][j + 1] = marked[i][j + 2] = true;
                foundMatch = true;
            }
        }
    }

    // Check for vertical matches
    for (int j = 0; j < SIZE; j++) {
        for (int i = 0; i < SIZE - 2; i++) {
            if (grid[i][j] == grid[i + 1][j] && grid[i][j] == grid[i + 2][j]) {
                marked[i][j] = marked[i + 1][j] = marked[i + 2][j] = true;
                foundMatch = true;
            }
        }
    }

    // Remove matched candies and shift down
    if (foundMatch) {
        for (int j = 0; j < SIZE; j++) {
            for (int i = SIZE - 1; i >= 0; i--) {
                if (marked[i][j]) {
                    for (int k = i; k > 0; k--) {
                        grid[k][j] = grid[k - 1][j]; // Shift down
                    }
                    grid[0][j] = candies[rand() % CANDY_TYPES]; // New random candy at the top
                }
            }
        }
    }
    return foundMatch;
}

// Main game loop
void playGame() {
    int x1, y1, x2, y2;
    while (true) {
        printGrid();
        cout << "\nEnter row1 col1 row2 col2 to swap (-1 to exit): ";
        cin >> x1;
        if (x1 == -1) break; // Exit game
        cin >> y1 >> x2 >> y2;

        // Swap candies and check for matches
        swapCandies(x1, y1, x2, y2);
        if (!checkMatches()) {
            // If no match, swap back
            swapCandies(x1, y1, x2, y2);
            cout << "Invalid move! No match found.\n";
        }
    }
}

int main() {
    generateGrid();
    playGame();
    cout << "Game Over!\n";
    return 0;
}