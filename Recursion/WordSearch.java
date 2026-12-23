public class WordSearch {
    static char[][] grid = {
        {'C', 'A', 'T', 'S'},
        {'O', 'R', 'E', 'A'},
        {'D', 'E', 'A', 'M'},
        {'E', 'L', 'L', 'S'}
    };

    static String word = "DREAM";
    static boolean[][] visited = new boolean[4][4];
    static int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

    static boolean search(int r, int c, int index) {
        if (index == word.length()) {
            return true;
        }

        if (r < 0 || r >= 4 || c < 0 || c >= 4) {
            return false;
        }
        if (visited[r][c] || grid[r][c] != word.charAt(index)) {
            return false;
        }

        visited[r][c] = true;

        for (int i = 0; i < 8; i++) {
            if (search(r + dr[i], c + dc[i], index + 1)) {
                return true;
            }
        }

        visited[r][c] = false;
        return false;
    }

    public static void main(String[] args) {
        boolean found = false;

        for (int r = 0; r < 4 && !found; r++) {
            for (int c = 0; c < 4 && !found; c++) {
                if (grid[r][c] == word.charAt(0)) {
                    found = search(r, c, 0);
                }
            }
        }

        System.out.println("Word found: " + found);
    }
}
