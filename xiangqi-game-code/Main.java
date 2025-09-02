import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        // Create a JFrame object for the frame
        JFrame frame = new JFrame("Board Panel");
        JLabel hei = new JLabel("Hei");
        
        // Create an instance of StdDrawPlus (assuming StdDrawPlus is a custom class)
        StdDrawPlus boardPanel = new StdDrawPlus(hei);

        // Add the boardPanel to the frame
        frame.add(boardPanel);

        // Set frame size, close operation, and visibility
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Call showGameRules() after making the frame visible
        showGameRules();
    }

    private static void showGameRules() {
    String rules = "简化版中国象棋规则：\n\n" +
            "1. 将 (General): 可以向上下左右以及四个斜方向移动，每次移动一格。\n" +
            "2. 兵 (Soldier): 和将一样，可以向八个方向移动一格。\n" +
            "3. 炮 (Cannon): 可以像车一样沿直线移动（上下左右），吃子时必须隔一个棋子跳过去吃。\n\n" +
            "胜利条件：\n" +
            "吃掉对方的将，即可获得胜利。\n\n" +
            "点击任意一个棋子即可开始游戏！";

    // 确保对话框显示在最前面
    JOptionPane.showMessageDialog(null, rules, "游戏规则", JOptionPane.INFORMATION_MESSAGE);
}
}