import static org.junit.Assert.*;

import org.junit.Test;

public class lascaTests {

	@Test
	public void getHeight() 
	{
		LascaBoard board = new LascaBoard();
		if(board.getHeight() != 7)
		{
			fail("Did not correctly create the right height for the board.");
		}
	}
	@Test
	public void getWidth() 
	{
		LascaBoard board = new LascaBoard();
		if(board.getWidth() != 7)
		{
			fail("Did not correctly create the right width for the board.");
		}
	}
	@Test
	public void getRed() 
	{
		LascaBoard board = new LascaBoard();
		if(!(board.get(0, 0).top().equals("R")))
		{
			fail("Did not find red piece.");
		}
	}
	@Test
	public void getBlack() 
	{
		LascaBoard board = new LascaBoard();
		if(!(board.get(6, 0).top().equals("B")))
		{
			fail("Did not find black piece.");
		}
	}
	@Test
	public void moveRed() 
	{
		LascaBoard board = new LascaBoard();
		board.move(2, 0, 3, 1, "R");
		if(!(board.get(3, 1).top().equals("R")))
		{
			fail("Did not correctly move the red piece.");
		}
	}
	@Test
	public void moveRedIllegal() 
	{
		LascaBoard board = new LascaBoard();
		board.move(2, 0, 3, 0, "R");
		if(!(board.get(3, 0).top() == null))
		{
			fail("Moved the red piece illegaly.");
		}
	}
	@Test
	public void moveBlack() 
	{
		LascaBoard board = new LascaBoard();
		board.move(4, 0, 3, 1, "B");
		if(!(board.get(3, 1).top().equals("B")))
		{
			fail("Did not correctly move the black piece.");
		}
	}
	@Test
	public void moveBlackIllegal() 
	{
		LascaBoard board = new LascaBoard();
		board.move(4, 0, 3, 0, "B");
		if(!(board.get(3, 0).top() == null))
		{
			fail("Moved the black piece illegaly.");
		}
	}

}
