import java.util.Scanner;

public class Circle_xGame {
    public  static  void main (String[] args){
        char [][] gameBoard = theBoard();
        xOro(gameBoard);
    }
    public static  void printsTheBoard( char [] [] theBoard){

        for (int i = 0; i < theBoard.length ; i++) {

           for (int j = 0; j < theBoard[i].length ; j++) {
                System.out.print(" " + theBoard[i] [j] + " ");
                if(j < 2) System.out.print("|");
            }
            System.out.println(" ");
           if(i <2) System.out.println("-----------");
        }
    }
    public static void insertValues ( char [][] board ,char symbol){
        Scanner in = new Scanner(System.in);
        int line;
        int column;
        do{
            System.out.println("Please enter the line number (1-3): ");
            while (!in.hasNextInt()){
                System.out.println("Error!! , please enter a whole number only");
                in.next();
            }
            line= in.nextInt();
            System.out.println("Please enter the column number ( 1-3): ");
            while (!in.hasNextInt()){
                System.out.println("Error!! , please enter a whole number only");
                in.next();
            }
            column = in .nextInt();
            if(line > 3 || line <1 || column >3 || column <1 ||  board[line-1][column-1] != ' ')
                System.out.println("Error , try again , make sure that the spot is valid and empty!!");

        }while (line > 3 || line <1 || column >3 || column <1 ||  board[line-1][column-1] != ' ');
        board [line-1][column-1] = symbol;

    }
    public static void xOro( char [] [] board  ){
        char turn = 'x';
        for (int i = 0; i <9 ; i++) {
            printsTheBoard(board);
            System.out.println(" it's the player " + turn +" turn");
            insertValues(board, turn);
            if(checkWin(board)){
                printsTheBoard(board);
                System.out.println("The winner is "+ turn +" player");
                return;
            }
            if(i==8){
                printsTheBoard(board);
                System.out.println("it's a DRAW , no more moves left!!");
                return;
            }
            if (turn == 'x')
                turn = 'o';
            else
                turn = 'x';
        }}
    public  static  boolean checkWin (char [][] board){
        for (int i = 0; i < 3 ; i++) {
            if(board[i][0] !=' ' && board[i][0]==board[i][1] && board[i][1]==board[i][2]) return true;
            }
        for (int i = 0; i <3 ; i++) {
            if(board[0][i] !=' ' && board[0][i]==board[1][i] && board[1][i]==board[2][i]) return true;
        }
        if(board[0][0] !=' ' && board[0][0]==board[1][1] &&board[1][1]==board[2][2]) return true;
        if(board[2][0] !=' ' && board[2][0] ==board[1][1] && board[1][1]==board[0][2]) return true;
        return false;

    }
    public static char [] [] theBoard(){
        int boardSize =3;
        char [] [] theBoard = new char[boardSize][boardSize];
        for (int i = 0; i < boardSize ; i++) {
            for (int j = 0; j <boardSize ; j++) {
                theBoard[i][j] =' ';

            }
        }
        return theBoard;
    }



}
