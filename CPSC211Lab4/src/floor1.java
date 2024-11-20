
public class floor1 extends states {

	statesModel model;
	public floor1(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "A large open floor plan with a large computer straight ahead.\nTo the right of you is a slick looking black car with a waterfall in front.\nPresumably to drive through.\nTo the left is a costume rack to hang your suits.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Go to the Batcomputer\n2: Go to the Batmobile\n3: Go to the costume rack\n4: Go back to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		if(num == 1)
		{
			model.setCurrentState(batcaveStates.batcomputer);
			return"";
		}
		else if(num == 2)
		{
			model.setCurrentState(batcaveStates.batmobile);
			return "";
		}
		else if(num == 3)
		{
			model.setCurrentState(batcaveStates.costumeRack);
			return"";
		}
		else if(num == 4)
		{
			model.setCurrentState(batcaveStates.Elevator);
			return ".";
		}
		else
		{
			return "Not a valid choice.";
		}
		
	}

}
