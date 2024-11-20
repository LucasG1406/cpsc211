
public class cell2 extends states {

	statesModel model;
	public cell2(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "This cell was originialy locked.\nYou notice your chest piece on the best.\nThere is a small sink and toilet.\nThose might have something in it.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Grab chest piece\n2: Check toilet\n3: Check sink\n4: Go back to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		// TODO Auto-generated method stub
		if(num == 1)
		{
			if(model.getChestPiece() == true)
			{
				return "You already found this item.";
			}
			else
			{
				model.foundChest();
				return "You found the chest piece!";
			}
		}
		else if(num == 2)
		{
			return "You got your hand wet.";
		}
		else if(num == 3)
		{
			return "Theres nothing in it.";
		}
		else if(num == 4)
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
