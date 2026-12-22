package org.example;

public class PathBuilder {
    private final int gridSize;

    public PathBuilder(int gridSize) {
        this.gridSize = gridSize;
    }

    public int[][] build(int[] start, String path) {
        int[][] tiles = new int[path.length() + 1][];
        tiles[0] = new int[]{(start[0] + 2) * gridSize, (start[1] + 2) * gridSize};
        for (int i = 0; i < path.length(); i++) {
            tiles[i + 1] = nextTile(tiles[i], path.charAt(i));
        }
        return tiles;
    }

    private int[] nextTile(int[] tile, char direction) {
        int x = tile[0];
        int y = tile[1];
        return switch (direction) {
            case 'l' -> new int[]{x - gridSize, y};
            case 'r' -> new int[]{x + gridSize, y};
            case 'u' -> new int[]{x, y - gridSize};
            case 'd' -> new int[]{x, y + gridSize};
            default -> new int[]{x, y};
        };
    }
}