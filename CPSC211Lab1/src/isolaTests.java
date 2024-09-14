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
	public void get()
	{
		IsolaBoard board = new IsolaBoard();
	}

}
