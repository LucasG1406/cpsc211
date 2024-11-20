
public class costumeRack extends states {

	statesModel model;
	public costumeRack(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "A five suit costume rack. In the first is an almost completely empty rack except for just your cowel.\nThe second has Nightwings suit.\n The third is robins costume.\n The fourth is Batgirls.\n The last has Red Robin suit.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Take cowel\n2: Inspect the rack\n3: Got to the Batcomputer\n4: Go to the Batmobile\n5: Go to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		if(num == 1)
		{
			if(model.getCowel() == true)
			{
				return "You already found this item.";
			}
			else
			{
				model.foundCowel();
				return "You found the Cowel!";
			}
		}
		else if(num == 2)
		{
			return "You consider throwing away the Red Robin costume but you decide against it.";
		}
		else if(num == 3)
		{
			model.setCurrentState(batcaveStates.batcomputer);
			return "";
		}
		else if(num == 4)
		{
			model.setCurrentState(batcaveStates.batmobile);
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
