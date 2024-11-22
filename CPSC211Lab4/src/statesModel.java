
public class statesModel 
{
	private boolean hasCowel = false;
	private boolean hasChestPiece = false;
	private boolean hasPants = false;
	private boolean hasBatarang = false;
	private boolean hasBelt = false;
	private boolean hasCell1Key = false;
	private batcaveStates currentState;
	public statesModel()
	{
		currentState = batcaveStates.Elevator;
	}
	
	public void setCurrentState(batcaveStates newState)
	{
		currentState = newState;
	}
	
	public batcaveStates getCurrentState()
	{
		return currentState;
	}
	
	public void foundKey()
	{
		hasCell1Key = true;
	}
	
	public boolean getKey()
	{
		return hasCell1Key;
	}
	
	public void foundCowel()
	{
		hasCowel = true;
	}
	
	public void foundPants()
	{
		hasPants = true;
	}
	
	public void foundChest()
	{
		hasChestPiece = true;
	}
	
	public void foundBelt()
	{
		hasBelt = true;
	}
	
	public void foundBatarang()
	{
		hasBatarang = true;
	}

	public boolean getCowel() 
	{
		return hasCowel;
	}

	public boolean getChestPiece() 
	{
		return hasChestPiece;
	}

	public boolean getPants() 
	{
		return hasPants;
	}

	public boolean getBatarang() 
	{
		return hasBatarang;
	}

	public boolean getBelt() 
	{
		return hasBelt;
	}
	
	public boolean checkIfWin()
	{
		if(hasCowel && hasChestPiece && hasPants && hasBatarang && hasBelt)
		{
			return true;
		}
		return false;
	}
}