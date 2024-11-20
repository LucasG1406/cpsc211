
public class batcomputer extends states {

	statesModel model;
	
	public batcomputer(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "Large computer screen with a Bat symbol at its center.\nThere is a small gap behind the computer itself, it seems you could fit behind it.\nOn top of the desk is a set of smoke bombs and a used canister of batshark repellant.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Look behind computer\n2: Check computer contents\n3: Go to the Batmobile\n4: Go to the costume rack\n5: Go to the elevator";
	}

	@Override
	public String enterCommand(int num) 
	{
		if(num == 1)
		{
			if(model.getBelt() == true)
			{
				return "You already found this item.";
			}
			else
			{
				model.foundBelt();
				return "You found the Utility Belt!";
			}
		}
		else if(num == 2)
		{
			return "You should delete your search history.";
		}
		else if(num == 3)
		{
			model.setCurrentState(batcaveStates.batmobile);
			return "";
		}
		else if(num == 4)
		{
			model.setCurrentState(batcaveStates.costumeRack);
			return "";
		}
		else if(num == 5)
		{
			model.setCurrentState(batcaveStates.Elevator);
			return "";
		}
		else
		{
			return "Not a valid choice.";
		}
		
	}

}
