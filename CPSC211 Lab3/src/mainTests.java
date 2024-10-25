import static org.junit.Assert.*;

import org.junit.Test;

public class mainTests {

	@Test
	public void checkIllegalYours() 
	{
		main m = new main();
		LascaBoard board = new LascaBoard();
		if(m.checkIllegal(0, 0, "R", board) == false)
		{
			fail("Did not correctly check if the piece you tried to move was your own piece.");
		}
	}
	@Test
	public void checkIllegalNotYours() 
	{
		main m = new main();
		LascaBoard board = new LascaBoard();
		if(m.checkIllegal(4, 0, "R", board) == true)
		{
			fail("It allowed you to move a piece that was not yours.");
		}
	}

}
