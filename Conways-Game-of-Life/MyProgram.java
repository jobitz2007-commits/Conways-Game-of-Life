import java.util.*;
import java.io.*;


public class MyProgram
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner (System.in);
        
        GameBoard board = new GameBoard("life100.txt");
        System.out.println("How many cycles do you want? ");
        
        board.simulate(scanner.nextInt());
    }
}