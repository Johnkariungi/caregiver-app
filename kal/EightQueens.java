import java.util.List;

class EightQueens {
    /** runtime depends on the # of bracktracking with non-determinate, no general solution to the answer */
    /** Dynamic programing problem with iteration and recursion */
    static int Grid_Size = 8;
    static void placeQueen(int row, int[] colunms, List<int[]> results) {
        if (row == Grid_Size) {
            results.add((int[])colunms.clone());
        } else {
            for (int col = 0; col < Grid_Size; col++) {
                if (checkValid(row, col, colunms)) {
                    colunms[row] = col;
                    placeQueen(row + 1, colunms, results);
                }
            }
        }
    }
    /** evaluate the placement of the queen */
    private static boolean checkValid(int row1, int col1, int[] columns) {
        for (int row2 = 0; row2 < row1; row2++) {
            /** row where you first place the queen */
            var col2 = columns[row2];
            if (col1 == col2) {
                return false; /** once place cannot be replaced */
            }
            /** how to identify diagonal, if there parallel they'll never colide 
             * distance of every queen between the rise over run
            */
            var colDistance = Math.abs(col1 - col2);
            var rowDistance = Math.abs(row1 - row2);
            if (colDistance == rowDistance) {
                return false;
            }
        }
        return true;
    }

    static void main(String[] args) {
        /** actual grid */
        int[] cols = new int[Grid_Size];
        /** 1d array to store the results to print*/
        List<int[]> results = new List<int[]>();
    /*     results.add(cols); */
    }

    
}