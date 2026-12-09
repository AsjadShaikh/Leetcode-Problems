class Solution {

    public List<List<String>> solveNQueens(int chessBoardSize) {
        boolean[][] board = new boolean[chessBoardSize][chessBoardSize];
        return placeQueens(board, 0);
    }

    private List<List<String>> placeQueens(boolean[][] board, int row) {
        if(row == board.length){
            List<String> answer = new ArrayList<>();
            for(boolean[] array : board){
                String chessRow = "";
                for (boolean item : array){
                    if (item)
                        chessRow += "Q";
                    else
                        chessRow += ".";
                }
                answer.add(chessRow);
            }
            List<List<String>> answers = new ArrayList<>();
            answers.add(answer);
            return answers;
        }
        List<List<String>> finalAnswer = new ArrayList<>();
        for(int i = 0;i<board[row].length;i++){
            if(canPlaceQueen(board, row, i)){
                board[row][i] = true;
                List<List<String>> answer = placeQueens(board, row + 1);
                if(!answer.isEmpty()){
                    finalAnswer.addAll(answer);
                }
                board[row][i] = false;
            }
        }
        
        return finalAnswer;

    }

    private void display(boolean[][] board) {
        for(boolean[] array : board){
            for (boolean item : array){
                if (item)
                    System.out.print("[Q] ");
                else
                    System.out.print("[ ] ");
            }
            System.out.println();
        }
    }

    private boolean canPlaceQueen (boolean[][] board, int row, int col){
        //checking if any queen is placed in the same column above
        for(int i = 0;i<row;i++){
            if(board[i][col]){
                return false;
            }
        }

        int left = Math.min(row, col);
        int right = Math.min(row, board.length - col - 1);

        for(int i = 1;i<=left;i++){
            if(board[row - i][col - i]){
                return false;
            }
        }

        for(int i = 1;i<=right;i++){
            if(board[row - i][col + i]){
                return false;
            }
        }

        return true;

    }
}