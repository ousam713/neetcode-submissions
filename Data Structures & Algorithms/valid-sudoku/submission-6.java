class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            Set<Integer> row = new HashSet<>();
            Set<Integer> col = new HashSet<>();
            Set<Integer> box = new HashSet<>();

            for(int j=0;j<9;j++){
                int r = board[i][j];
                if(r != '.'){
                    if(row.contains(r)){
                        System.out.print(i+" r "+j);
                        return false;
                    }
                    row.add(r);
                }

                int c = board[j][i];
                if(c != '.'){
                    if(col.contains(c)) {
                        System.out.print(i+" c "+j);
                        return false;
                    }
                    col.add(c);
                }

                int rowIndex = 3*(i/3) + j/3;
                int colIndex = 3*(i%3) + j%3;

                int b = board[rowIndex][colIndex];
                if(b != '.'){
                    if(box.contains(b)) {
                        System.out.print(i+" b "+j);
                        return false;
                    }
                    box.add(b);
                }                
            }
        }

        return true;
    }
}
