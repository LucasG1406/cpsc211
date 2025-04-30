import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReplayEngine {

	public static void main(String[] args) 
	{
		ReplayEngine m = new ReplayEngine();
		m.go();

	}
	public void go()
	{
		File file = new File("replay.dat");
		Scanner input = null;
		try 
		{
			input = new Scanner(file);
		} 
		catch (FileNotFoundException e) 
		{
			// TODO Auto-generated catch block
			System.out.println("System could not read replay.dat file");
			return;
		}
		int rowSpot = 0;
		int colSpot = 0;
		BoardSpace currentPlayer = BoardSpace.Player1;
		
		IsolaBoard board = new IsolaBoard();
		BoardView view = new BoardView(board);
		BoardPosition boardSpot = new BoardPosition(rowSpot, colSpot);
		
		while (board.checkWinner() == BoardSpace.Available)
		{
			view.display();
			try
			 {
			 // Sleep time is in milliseconds
			 Thread.sleep(1000);
			 } catch (Exception e)
			 {
			 // This should never happen
			 }

			rowSpot = input.nextInt();
			colSpot = input.nextInt();
			boardSpot.setRowCol(rowSpot, colSpot);
			board.movePlayer(currentPlayer, boardSpot);
			if (currentPlayer == BoardSpace.Player1)
			{
				currentPlayer = BoardSpace.Player2;
			}
			else
			{
				currentPlayer = BoardSpace.Player1;
			}
		}
		view.display();
		input.close();
		view.gameOver(currentPlayer);
	}

}
