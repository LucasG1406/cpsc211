import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MainTests {

	@Test
	public void checkIllegal() 
	{
		IsolaBoard board = new IsolaBoard();
		Main main = new Main();
		BoardPosition playerSpot = board.findPosition(BoardSpace.Player1);
		board.movePlayer(BoardSpace.Player1, new BoardPosition(0, -2));
		BoardPosition playerSpot2 = board.findPosition(BoardSpace.Player1);
		if(main.checkIllegal(playerSpot, playerSpot2) != false)
		{
			fail("failed to determine correctly that an illegal move was entered.");
		}
	}

}
