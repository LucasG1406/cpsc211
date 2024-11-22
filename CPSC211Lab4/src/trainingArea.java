
public class trainingArea extends states {

	statesModel model;
	public trainingArea(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "You enter a room with a training dummy with many batarangs sticking out of it.\nYou also notice many weights strune about the ground and small computer labeled 'Fighting Sim'.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Grab a batarang\n2: Try fight sim\n3: Go back to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		// TODO Auto-generated method stub
		if(num == 1)
		{
			if(model.getBatarang() == false)
			{
				model.foundBatarang();
				return "You found a batarang!";
			}
			else
			{
				return "You already found this item.";
			}
		}
		else if(num == 2)
		{
			return "You tried the fight sim and got a perfect score!";
		}
		else if(num == 3)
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
