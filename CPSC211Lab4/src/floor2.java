
public class floor2 extends states {

	statesModel model;
	public floor2(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "A forked path in front.\nTo the left is a training area with dummies and weapons on the walls.\nTo the right is a room dediccated to trophies of the major villians you have taken down in your time as a crime fighter.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Go to the training area.\n2: Go to the trophie room.\n3: Go back to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		if(num == 1)
		{
			model.setCurrentState(batcaveStates.trainingArea);
			return"";
		}
		else if(num == 2)
		{
			model.setCurrentState(batcaveStates.trophieRoom);
			return "";
		}
		else if(num == 3)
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
