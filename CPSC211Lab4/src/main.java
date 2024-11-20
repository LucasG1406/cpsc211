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
		elevator elv;
		map.put(batcaveStates.Elevator, elv = new elevator(mainModel));
		while(mainModel.checkIfWin() == false)
		{
			System.out.println(map.get(mainModel.getCurrentState()).description());
			System.out.println("Please enter a number that corresponds to an option present.");
			System.out.println(map.get(mainModel.getCurrentState()).optionsPrint());
			int num = scan.nextInt();
			System.out.println(map.get(mainModel.getCurrentState()).enterCommand(num));
		}
		System.out.println("You win!");
		
	}

}
