
public class trophieRoom extends states {

	statesModel model;
	public trophieRoom(statesModel model)
	{
		this.model = model;
	}
	@Override
	public String description() {
		// TODO Auto-generated method stub
		return "You enter a room with several large glass containers containing many souvenires from your adventures agains the criminals of gotham.\nTo the left is a green cane with the handle looking like a question mark.\nTo the right is a large gun with ice forming around the blue tube used as ammo.\nIn front is a card from a stand deck of playing cards.\nIt has a sinister grin of jester on it with a stain of blood on corner.\nBehind that case is a large penny and a robotic dinosaur.";
	}

	@Override
	public String optionsPrint() {
		// TODO Auto-generated method stub
		return "1: Check the first case\n2: Check the second case\n3: Check the third case\n4: Check the penny\n5: Check the dinosaur\n6: Go to the elevator";
	}

	@Override
	public String enterCommand(int num) {
		// TODO Auto-generated method stub
		if(num == 1)
		{
			return "You found nothing.";
		}
		else if(num == 2)
		{
			return "You found nothing.";
		}
		else if(num == 3)
		{
			return "You found nothing.";
		}
		else if(num == 4)
		{
			return "You found nothing behind the penny";
		}
		else if(num == 5)
		{
			return "You found nothing behind the dinosaur.";
		}
		else if(num == 6)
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
