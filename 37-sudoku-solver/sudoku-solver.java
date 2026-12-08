class Solution {
    public void solveSudoku(char[][] board) {
        boolean emptyFound = false;
        int row = -1;
        int col = -1;

        //checking if already solved, if not stopping at empty cell

        for(int i = 0;i<9;i++){
            for(int j = 0;j<9;j++){
                if(board[i][j] == '.'){
                    emptyFound = true;
                    row = i;
                    col = j;
                    break;
                }
            }
            
            if(emptyFound){
                break;
            }

        }

        //check for the solution

        if(!emptyFound){
            return;
        }

        for(int answer = 1;answer<=9;answer++){
            if(validAnswer(board, row, col, answer)){
                board[row][col] = (char) (answer + '0');
                solveSudoku(board);
                
                //We will have to create a fucntion to check if the board is solved, as we only want to backtrack when the board is not solved and our answer 
                //could not lead to a possible solution
                if(isSolved(board)){
                    return;
                }else{
                    board[row][col] = '.';
                }
            }
        }



    }

    public boolean validAnswer(char[][] board, int row, int col, int answer){
        //check row
        char answerChar = (char) (answer + '0');
        for(int i = 0;i<9;i++){
            if(board[row][i] == answerChar){
                return false;
            }
        }

        //check column
        for(int i = 0;i<9;i++){
            if(board[i][col] == answerChar){
                return false;
            }
        }

        //check the corresponding 3X3 box
        int rowStart = row - (row % 3);
        int colStart = col - (col % 3);

        for(int i = rowStart;i<rowStart + 3;i++){
            for(int j = colStart;j<colStart + 3;j++){
                if(board[i][j] == answerChar){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isSolved(char[][] board){
         for(int i = 0;i<9;i++){
            for(int j = 0;j<9;j++){
                if(board[i][j] == '.'){
                   return false;
                }
            }
         }
         return true;
    }
}