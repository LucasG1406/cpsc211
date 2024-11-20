
public class elevator extends states
{	
	statesModel model;
	
	public elevator(statesModel model)
	{
		this.model = model;
	}
	
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "A dark elevator with a blue overhead light in the shape of a bat.\nNext to the door is a panel with three distinct buttons.\nOne for the first, second, and third floor respectively.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Floor 1\n2: Floor 2\n3: Floor 3";
	}
	@Override
	public String enterCommand(int num) {
		if(num == 1)
		{
			model.setCurrentState(batcaveStates.floor1);
			return"";
		}
		else if(num == 2)
		{
			model.setCurrentState(batcaveStates.floor2);
			return"";
		}
		else if(num == 3)
		{
			model.setCurrentState(batcaveStates.floor3);
			return"";
		}
		else
		{
			return "Not a valid choice.";
		}
	}

}
