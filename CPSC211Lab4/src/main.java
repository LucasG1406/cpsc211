import java.util.HashMap;
import java.util.Scanner;

public class main {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		main m = new main();
		m.go();
	}
	public void go()
	{
		Scanner scan = new Scanner(System.in);
		HashMap<batcaveStates, states> map = new HashMap<batcaveStates, states>();
		statesModel mainModel = new statesModel();
		saveGame save = new saveGame(mainModel);
		states elv = new elevator(mainModel);
		states comp = new batcomputer(mainModel);
		states mobile = new batmobile(mainModel);
		states cell1 = new cell1(mainModel);
		states cell2 = new cell2(mainModel);
		states cell3 = new cell3(mainModel);
		states rack = new costumeRack(mainModel);
		states floor1 = new floor1(mainModel);
		states floor2 = new floor2(mainModel);
		states floor3 = new floor3(mainModel);
		states train = new trainingArea(mainModel);
		states troph = new trophieRoom(mainModel);
		map.put(batcaveStates.Elevator, elv);
		map.put(batcaveStates.batcomputer, comp);
		map.put(batcaveStates.batmobile, mobile);
		map.put(batcaveStates.cell1, cell1);
		map.put(batcaveStates.cell2, cell2);
		map.put(batcaveStates.cell3, cell3);
		map.put(batcaveStates.costumeRack, rack);
		map.put(batcaveStates.floor1, floor1);
		map.put(batcaveStates.floor2, floor2);
		map.put(batcaveStates.floor3, floor3);
		map.put(batcaveStates.trainingArea, train);
		map.put(batcaveStates.trophieRoom, troph);
		System.out.println("Do you want to load a save? Y or N");
		String ans = scan.nextLine();
		if(ans.equals("Y") || ans.equals("y"))
		{
			save.loadGame();
		}
		while(mainModel.checkIfWin() == false)
		{
			System.out.println(map.get(mainModel.getCurrentState()).description());
			System.out.println("Please enter a number that corresponds to an option present.");
			System.out.println(map.get(mainModel.getCurrentState()).optionsPrint());
			System.out.println("If you wish to save your progress enter 10.");
			int num = scan.nextInt();
			if(num == 10)
			{
				save.save();
				break;
			}
			else
			{
				System.out.println(map.get(mainModel.getCurrentState()).enterCommand(num));
			}
		}
		if(mainModel.checkIfWin() == true)
		{
			System.out.println("You win!");
		}
		
	}

}
