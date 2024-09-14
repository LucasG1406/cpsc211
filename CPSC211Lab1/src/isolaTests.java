import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class isolaTests {
	@Test
	public void GetHeightForNorm() 
	{
		IsolaBoard board = new IsolaBoard();
		
		if(board.getHeight() != 7)
		{
			fail("Did not return the correct height for the board for the default constructor.");
		}
	}
	@Test
	public void GetHeightForGreatNorm() 
	{
		IsolaBoard board = new IsolaBoard(7, 8);
		
		if(board.getHeight() != 8)
		{
			fail("Did not return the correct height for the board with a height greater than 7.");
		}
	}
	@Test
	public void GetHeightForLessNorm() 
	{
		IsolaBoard board = new IsolaBoard(7, 6);
		
		if(board.getHeight() != 6)
		{
			fail("Did not return the correct height for the board with a height less than 7.");
		}
	}
	@Test
	public void GetWidthForNorm() 
	{
		IsolaBoard board = new IsolaBoard();
		
		if(board.getWidth() != 7)
		{
			fail("Did not return the correct width for the board for the default constructor.");
		}
	}
	@Test
	public void GetWidthForGreatNorm() 
	{
		IsolaBoard board = new IsolaBoard(8, 7);
		
		if(board.getWidth() != 8)
		{
			fail("Did not return the correct width for the board with a width greator than 7.");
		}
	}
	@Test
	public void GetWidthForLessNorm() 
	{
		IsolaBoard board = new IsolaBoard(6, 7);
		
		if(board.getWidth() != 6)
		{
			fail("Did not return the correct width for the board with a width less than 7.");
		}
	}
	@Test
	public void getAvailable()
	{
		IsolaBoard board = new IsolaBoard();
		if(board.get(0, 2) != BoardSpace.Available)
		{
			fail("Didnt not return an available space on the board.");
		}
		
	}
	@Test
	public void getMissing()
	{
		IsolaBoard board = new IsolaBoard();
		board.movePlayer(BoardSpace.Player1, new BoardPosition(0, 2));
		if(board.get(0, 3) != BoardSpace.Missing)
		{
			fail("Didnt not return an available space on the board.");
		}
		
	}
	@Test
	public void getPlayer()
	{
		IsolaBoard board = new IsolaBoard();
		if(board.get(0, 3) != BoardSpace.Player1)
		{
			fail("Didnt not return a space with a player on the board.");
		}
		
	}
	@Test
	public void findPositionPlayer()
	{
		IsolaBoard board = new IsolaBoard();
		BoardPosition pos = board.findPosition(BoardSpace.Player1);
		if(pos.getRow() != 0 || pos.getColumn() != 3)
		{
			fail("Failed to return correct position of player1.");
		}
	}
	@Test
	public void findPositionAvailable()
	{
		IsolaBoard board = new IsolaBoard();
		BoardPosition pos = board.findPosition(BoardSpace.Available);
		if(pos.getRow() != 0 || pos.getColumn() != 0)
		{
			fail("Failed to return the nearest possible available space.");
		}
	}
	@Test
	public void findPositionMissing()
	{
		IsolaBoard board = new IsolaBoard();
		board.movePlayer(BoardSpace.Player1, new BoardPosition(0, 2));
		BoardPosition pos = board.findPosition(BoardSpace.Missing);
		if(pos.getRow() != 0 || pos.getColumn() != 3)
		{
			fail("Failed to return nearest possible missing space.");
		}
	}
	@Test
	public void movePlayer1()
	{
		IsolaBoard board = new IsolaBoard();
		board.movePlayer(BoardSpace.Player1, new BoardPosition(0, 2));
		BoardPosition pos = board.findPosition(BoardSpace.Player1);
		if(pos.getRow() != 0 || pos.getColumn() != 2)
		{
			fail("Failed to move player 1 to new spot.");
		}
	}
	@Test
	public void movePlayer1Illegal()
	{
		IsolaBoard board = new IsolaBoard();
		board.movePlayer(BoardSpace.Player1, new BoardPosition(0, -2));
		BoardPosition pos = board.findPosition(BoardSpace.Player1);
		if(pos.getRow() != 0 || pos.getColumn() != 3)
		{
			fail("Failed to keep player 1 in the same spot after an illegal move was entered.");
		}
	}
	@Test
	public void movePlayer2()
	{
		IsolaBoard board = new IsolaBoard();
		board.movePlayer(BoardSpace.Player2, new BoardPosition(6, 2));
		BoardPosition pos = board.findPosition(BoardSpace.Player2);
		if(pos.getRow() != 6 || pos.getColumn() != 2)
		{
			fail("Failed to move player 2 to new spot.");
		}
	}
	@Test
	public void movePlayer2Illegal()
	{
		IsolaBoard board = new IsolaBoard();
		board.movePlayer(BoardSpace.Player2, new BoardPosition(6, -2));
		BoardPosition pos = board.findPosition(BoardSpace.Player2);
		if(pos.getRow() != 6 || pos.getColumn() != 3)
		{
			fail("Failed to keep player 2 in the same spot after an illegal move was entered.");
		}
	}

}
