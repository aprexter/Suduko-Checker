package ValidSuduko;

import java.util.HashSet;

public class SudukoChecker {
    public static boolean row(char[][] board,int i){
        HashSet<Character> hs=new HashSet<>();
        for(int j=0;j<board[0].length;j++){
            char co=board[i][j];
            if(co!='.'){
                if(!hs.add(co)) return false;
            }
        }
        return true;
    }
    public  static boolean cow(char[][] board,int i){
        HashSet<Character> hs=new HashSet<>();
        for(int j=0;j<board[0].length;j++){
            char co=board[j][i];
            if(co!='.'){
                if(!hs.add(co)) return false;
            }
        }
        return true;
    }
    public static boolean box(char[][] board,int i,int j){
        HashSet<Character> hs=new HashSet<>();
        for(int p=i;p<i+3;p++){

            for(int q=j;q<j+3;q++){
                char co=board[p][q];

                if(co!='.'){
                    if(!hs.add(co)) return false;
                }
            }

        }
        return true;
    }

    public static boolean isValid(char[][] suduko){
        // to validate all rows and coloumn
        for(int i=0;i<suduko[0].length;i++){
            if(!row(suduko,i)) return false;
            if(!cow(suduko,i)) return false;
        }

        //To validate all the 3x3 boxes
        for(int i=0;i<suduko[0].length;i+=3){
            for(int j=0;j<suduko[0].length;j+=3){
                if(!box(suduko,i,j)) return false;
            }
        }
        return true;
    }

    public static boolean isValid2(char[][] suduko){
        HashSet<String> hs=new HashSet<>();
        for(int i=0;i<suduko.length;i++){
            for(int j=0;j< suduko.length;j++){
                char co=suduko[i][j];
                if(co!='.'){
                    if(!hs.add(co+"row"+i) || !hs.add(co+"col"+j) || !hs.add(co+"in box" + i/3+"-"+j/3)) return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        char[][] invalidBoard1 = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '5'}, // Invalid: Two 5s in this row
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        char[][] validBoard = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        if(isValid(validBoard)){
            System.out.println("It's a Valid Suduko");
        } else
            System.out.println("It's  not  Valid Suduko");

        if(isValid2(invalidBoard1)){
            System.out.println("It's a Valid Suduko");
        } else
            System.out.println("It's  not  Valid Suduko");

    }
}
