
public class floor3 extends states {

	statesModel model;
	public floor3(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "A floor dedicated towards your prison cells for those you need to hold before you can send them to Arkham.\nThere are three different cells in front of you.\nThe first one is locked while the other two are open.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		if(model.getKey() == false)
		{
			return "1: Go to cell 2\n2: Go to cell 3\n3: Go to elevator";
		}
		else
		{
			return "1: Go to cell 1\n2: Go to cell 2\n3: Go to cell 3\n4: Go to elevator";
		}
	}

	@Override
	public String enterCommand(int num) {
		if(model.getKey() == false)
		{
			if(num == 1)
			{
				model.setCurrentState(batcaveStates.cell2);
				return"";
			}
			else if(num == 2)
			{
				model.setCurrentState(batcaveStates.cell3);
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
		else
		{
			if(num == 1)
			{
				model.setCurrentState(batcaveStates.cell1);
				return"";
			}
			else if(num == 2)
			{
				model.setCurrentState(batcaveStates.cell2);
				return "";
			}
			else if(num == 3)
			{
				model.setCurrentState(batcaveStates.cell3);
				return"";
			}
			else if(num == 4)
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

}
