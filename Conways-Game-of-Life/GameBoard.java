import java.util.*;
import java.io.*;

public class GameBoard {
    public static Block[][] gameBoard = new Block[20][20];
    public static Block[][] oldGameBoard = new Block[20][20];
    private int cycles;
    
    public GameBoard (String filename){
        //creates arraylists for x and y variables to initialize the board
        ArrayList<Integer> x = new ArrayList<Integer>();
        ArrayList<Integer> y = new ArrayList<Integer>();
        
        File myFile= new File(filename); //file
        
        //adds x and y coordinates from the file to arraylists
        try{
            Scanner reader = new Scanner(myFile);
            while(reader.hasNextLine()){
                x.add(reader.nextInt());
                y.add(reader.nextInt());
            }
        }catch(Exception e){
        }
        
        //creates blocks for all board spaces, sets them all to dead
        for (int i=0; i<gameBoard.length; i++){
            for (int j=0; j<gameBoard[0].length; j++){
                gameBoard[i][j] = new Block(j,i);
                gameBoard[i][j].setStatus(false);
            }
        }
        //makes blocks from file alive
        while (x.size() != 0){
            gameBoard[x.get(0)-1][y.get(0)-1].setStatus(true);
            x.remove(0);
            y.remove(0);
        }
    
        printGame();
        printInfo();
    }
    public void simulate (int cycles){
        for (int k = 0; k < cycles;k++){
            //cloning arrays:
            for (int i = 0;i<20;i++){
                for (int j=0;j<20;j++){
                    oldGameBoard[i][j] = new Block (gameBoard[i][j].getX(),gameBoard[i][j].getY(),gameBoard[i][j].getNumBors(),gameBoard[i][j].getStatus());
                }
            }
            //update each block
            for (int i=0; i<gameBoard.length; i++){
                for (int j=0; j<gameBoard[0].length; j++){
                    gameBoard[i][j].setStatusBors();
                }
            }
            //pause to animate
            try {
                Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            printGame();
            printInfo();
        }
    }
    
    public void printGame (){
        System.out.print("\033[H\033[2J");//clear console
        //print row and column numbers
        System.out.println("     1 2 3 4 5 6 7 8 91011121314151617181920");
        int i = 1;
        for (Block[] row : gameBoard){
            System.out.println();
            System.out.print (i);
            if (i<10){
                System.out.print (" ");   
            }
            System.out.print ("  ");
            i++;
            //print each block
            for (Block value : row){
                if (value.getStatus()){
                    System.out.print("🟨 ");
                }else{
                    System.out.print("⬛ ");
                }
                
            }
        }
    }
    
    public void printInfo(){
        int row10 = 0;
        int col10 = 0;
        int total = 0;
        
        for (int i = 0; i < gameBoard.length; i++){
            if (gameBoard[9][i].getStatus()){
                row10++;
            }
        }
        for (int i = 0; i < gameBoard[9].length; i++){
            if (gameBoard[i][9].getStatus()){
                col10++;
            }
        }
        for (Block[] row : gameBoard){
            for (Block value : row){
                if (value.getStatus()){
                    total++;
                }
            }
        }
        System.out.println();
        System.out.println("Number in row 10: " + row10);
        System.out.println("Number in column 10: " + col10);
        System.out.println("Total living: " + total);
    }
}