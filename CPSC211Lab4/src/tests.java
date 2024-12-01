import static org.junit.Assert.*;

import org.junit.Test;

public class tests {

	@Test
	public void changeStates() 
	{
		statesModel model = new statesModel();
		model.setCurrentState(batcaveStates.floor1);
		if(model.getCurrentState() != batcaveStates.floor1)
		{
			fail("Did not correctly set the state.");
		}
	}
	@Test
	public void testFoundCowel() 
	{
		statesModel model = new statesModel();
		model.foundCowel();
		if(model.getCowel() != true)
		{
			fail("Did not find the cowel.");
		}
	}
	@Test
	public void testFoundPants() 
	{
		statesModel model = new statesModel();
		model.foundPants();
		if(model.getPants() != true)
		{
			fail("Did not find the pants.");
		}
	}
	@Test
	public void testFoundChest() 
	{
		statesModel model = new statesModel();
		model.foundChest();
		if(model.getChestPiece() != true)
		{
			fail("Did not find the chest piece.");
		}
	}
	@Test
	public void testFoundBatarang() 
	{
		statesModel model = new statesModel();
		model.foundBatarang();
		if(model.getBatarang() != true)
		{
			fail("Did not find the batarang.");
		}
	}
	@Test
	public void testFoundBelt() 
	{
		statesModel model = new statesModel();
		model.foundBelt();
		if(model.getBelt() != true)
		{
			fail("Did not find the belt.");
		}
	}
	@Test
	public void testFoundKey() 
	{
		statesModel model = new statesModel();
		model.foundKey();
		if(model.getKey() != true)
		{
			fail("Did not find the key.");
		}
	}
	@Test
	public void testCheckWin() 
	{
		statesModel model = new statesModel();
		model.foundCowel();
		model.foundChest();
		model.foundPants();
		model.foundBelt();
		model.foundBatarang();
		if(model.checkIfWin() != true)
		{
			fail("The game cannot be won.");
		}
	}
	

}
