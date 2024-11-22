
public class cell2 extends states {

	statesModel model;
	public cell2(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "The cell is almost completly empty except for a dingy bed and some dust on everything.\nThere is a small sink and toilet.\nThose might have something in it.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Check the bed\n2: Check toilet\n3: Check sink\n4: Go back to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		// TODO Auto-generated method stub
		if(num == 1)
		{
			return "There was nothing but some gross stains on the bed.";
		}
		else if(num == 2)
		{
			return "You got your hand wet.";
		}
		else if(num == 3)
		{
			return "You fund nothing in the sink except for a dead rat.";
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
