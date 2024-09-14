import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) 
	{
		Main main = new Main();
		main.go();
		
	}
	
	public void go()
	{
		File file = new File("replay.dat");
		PrintWriter replay = null;
		try {
			replay = new PrintWriter(file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("System could not create replay.dat file");
			return;
		}
		int rowSpot = 0;
		int colSpot = 0;
		BoardSpace currentPlayer = BoardSpace.Player1;
		
		
		Scanner scan = new Scanner(System.in);
		IsolaBoard board = new IsolaBoard();
		BoardView view = new BoardView(board);
		BoardPosition boardSpot = new BoardPosition(rowSpot, colSpot);
		BoardPosition playerSpot = null;
		BoardPosition playerSpot2 = null;
		
		while (board.checkWinner() == BoardSpace.Available)
		{
			view.display();
			System.out.println(currentPlayer + " please enter a row");
			rowSpot = scan.nextInt();
			System.out.println(currentPlayer + " please enter a column");
			colSpot = scan.nextInt();
			boardSpot.setRowCol(rowSpot, colSpot);
			playerSpot = board.findPosition(currentPlayer);
			board.movePlayer(currentPlayer, boardSpot);
			playerSpot2 = board.findPosition(currentPlayer);
			if(!(checkIllegal(playerSpot, playerSpot2)))
			{
				view.illegal(currentPlayer);
				
			}
			else
			{
				if (currentPlayer == BoardSpace.Player1)
				{
					currentPlayer = BoardSpace.Player2;
				}
				else
				{
					currentPlayer = BoardSpace.Player1;
				}
				replay.println(rowSpot);
				replay.println(colSpot);
				
			}
		}
		view.display();
		replay.close();
		view.gameOver(currentPlayer);
	}
	public boolean checkIllegal(BoardPosition playerSpot, BoardPosition playerSpot2)
	{
		if(playerSpot.getRow() == playerSpot2.getRow() && playerSpot.getColumn() == playerSpot2.getColumn())
		{
			return false;
			
		}
		return true;
	}

}
