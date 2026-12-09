public class ChessKnight{

    private static final char[] FILES = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};
    private static final char[] RANKS = {'1', '2', '3', '4', '5', '6', '7', '8'};

    private String square;

    public ChessKnight(String initSquare){
        this.square = initSquare;
    }

    private int indexOf(char[] array, char target){
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public void moveToSquare(String toChessSquare){
        if (isKnightReachableSquare(toChessSquare)) {
            this.square = toChessSquare;
        } else {
            System.out.println("Incorrect data");
        }
    }

    public boolean isChessValidSquare(String chessSquare){
        if (chessSquare == null || chessSquare.length() != 2) {
            return false;
        }
        int col = indexOf(FILES, chessSquare.charAt(0));
        int row = indexOf(RANKS, chessSquare.charAt(1));
        return col != -1 && row != -1;
    }

    public boolean isKnightReachableSquare(String chessSquare) {
        if (!isChessValidSquare(this.square) ||
            !isChessValidSquare(chessSquare)) {
            return false;
        }
        int col1 = indexOf(FILES, this.square.charAt(0));
        int row1 = indexOf(RANKS, this.square.charAt(1));
        int col2 = indexOf(FILES, chessSquare.charAt(0));
        int row2 = indexOf(RANKS, chessSquare.charAt(1));

        int dcol = Math.abs(col2 - col1);
        int drow = Math.abs(row2 - row1);

        return (dcol == 1 && drow == 2) || (dcol == 2 && drow == 1);
    }

    @Override
    public String toString(){
        return "Knight at " + square;
    }

}
