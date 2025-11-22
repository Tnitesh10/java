

public class Graph23 {
    public void helper(int[][] image, int sr, int sc, int color, boolean[][] vis, int orgCol) {
        // Boundary checks
        if (sr < 0 || sr >= image.length || sc < 0 || sc >= image[0].length || vis[sr][sc] || image[sr][sc] != orgCol) {
            return;
        }

        // Mark the current cell as visited and apply the new color
        vis[sr][sc] = true;
        image[sr][sc] = color;

        // Recursive calls in all four directions
        helper(image, sr, sc - 1, color, vis, orgCol); // left
        helper(image, sr, sc + 1, color, vis, orgCol); // right
        helper(image, sr - 1, sc, color, vis, orgCol); // up
        helper(image, sr + 1, sc, color, vis, orgCol); // down
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image == null || image.length == 0 || image[sr][sc] == color) {
            return image;
        }

        int orgCol = image[sr][sc];
        boolean[][] vis = new boolean[image.length][image[0].length];
        helper(image, sr, sc, color, vis, orgCol);
        return image;
    }

    public static void main(String[] args) {
        Graph23 graph = new Graph23();

        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };
        int sr = 1, sc = 1, color = 2;

        int[][] result = graph.floodFill(image, sr, sc, color);

        // Print the result
        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}
