public class Board {
    private Piece[][] board;

    public Board() {
        board = new Piece[10][9];  // 棋盘大小：10行9列
    }

    public void initialize() {
        // 初始化棋盘，放置棋子
        // 此处仅示例初始化红方的部分棋子
        board[0][0] = new Rook("red", 0, 0);
        board[0][1] = new Rook("red", 0, 1);
        // 添加其他棋子，如“车”，“马”，“兵”等
    }

    // 检查路径是否清除（用于判断车、炮等棋子的移动路径）
    public boolean isPathClear(int x1, int y1, int x2, int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;

        // 处理横向或纵向的移动，检查路径中是否有其他棋子
        if (dx == 0) {  // 纵向移动
            int step = dy > 0 ? 1 : -1;
            for (int i = y1 + step; i != y2; i += step) {
                if (board[x1][i] != null) {
                    return false;  // 路径上有棋子，不能走
                }
            }
        } else if (dy == 0) {  // 横向移动
            int step = dx > 0 ? 1 : -1;
            for (int i = x1 + step; i != x2; i += step) {
                if (board[i][y1] != null) {
                    return false;  // 路径上有棋子，不能走
                }
            }
        }
        return true;
    }

    // 获取棋盘上的棋子
    public Piece getPiece(int x, int y) {
        return board[x][y];
    }

    // 检查游戏是否结束：即是否有一方的帅被吃掉
    public boolean isGameOver() {
        // 这里只是示例，实际需要检查两方帅的位置
        boolean redKingAlive = false;
        boolean blackKingAlive = false;

        // 遍历棋盘，找出“帅”
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {
                Piece p = board[i][j];
                if (p != null) {
                    if (p instanceof King) {
                        if (p.color.equals("red")) {
                            redKingAlive = true;
                        } else if (p.color.equals("black")) {
                            blackKingAlive = true;
                        }
                    }
                }
            }
        }

        return !(redKingAlive && blackKingAlive);  // 只要有一方的“帅”被吃掉，游戏结束
    }

    // 其他辅助方法，比如判断棋子是否可以吃掉对方的帅等
}