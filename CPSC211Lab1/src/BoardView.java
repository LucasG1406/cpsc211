
public class BoardView 
{
	IsolaBoard board = null;
	int count = 1;
		
	public BoardView(IsolaBoard board)
	{
		this.board = board;
	}
	public void display()
	{
		
		 for (int row = 0; row < board.getHeight(); row++)
		 {
			 System.out.print(row + " ");
			 for (int column = 0; column < board.getWidth(); column++)
			 {
				 if (board.get(row, column) == BoardSpace.Available)
				 {
					 System.out.print("-");
				 }
				 else if (board.get(row, column) == BoardSpace.Player1)
				 {
					 System.out.print("1");
				 }
				 else if (board.get(row, column) == BoardSpace.Player2)
				 {
					 System.out.print("2");
				 }
				 else
				 {
					 System.out.print(" ");
				 }
				 if (column == 6)
				 {
					 System.out.println();
				 }
				 
			 }
		 }
		 System.out.println("  0123456");
	}
	public void gameOver(BoardSpace currentPlayer)
	{
		System.out.println("Game Over!");
		if(currentPlayer == BoardSpace.Player1)
		{
			System.out.println("Player 2 Wins!");
		}
		else
		{
			System.out.println("Player 1 Wins!");
		}
	}
	public void illegal(BoardSpace currentPlayer)
	{
		System.out.println(currentPlayer + " made an illegal move.");
	}

}
