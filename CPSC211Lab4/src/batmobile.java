
public class batmobile extends states{

	statesModel model;
	public batmobile(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "A large black car with a red outlined Bat-symbol on the door.\nThe door is unlocked as well as the trunk.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Check the inside\n2: Check the trunk\n3: Go to the Batcomputer\n4: Go to the costume rack\n5: Go to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		// TODO Auto-generated method stub
		if(num == 1)
		{
			return "Nothing was found inside the car.";
		}
		else if(num == 2)
		{
			if(model.getPants() == true)
			{
				return "You have already found this item.";
			}
			else
			{
				model.foundPants();
				return "You found your pants!";
			}
		}
		else if(num == 3)
		{
			model.setCurrentState(batcaveStates.batcomputer);
			return"";
		}
		else if(num == 4)
		{
			model.setCurrentState(batcaveStates.costumeRack);
			return"";
		}
		else if(num == 5)
		{
			model.setCurrentState(batcaveStates.Elevator);
			return"";
		}
		else
		{
			return "Not a valid choice.";
		}
	}

}
