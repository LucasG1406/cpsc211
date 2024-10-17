import java.util.Scanner;

public class main {

	public static void main(String[] args) 
	{
		main m = new main();
		m.go();

	}
	public void go()
	{
		String currentPlayer = "Red";
		Scanner scan = new Scanner(System.in);
		LascaBoard board = new LascaBoard();
		boardView view = new boardView(board);
		while(board.checkWinner().equals("X"))
		{
			view.display();
			System.out.println(currentPlayer + " player, do you wish to move, peek, or conceed?");
		}
		
	}

}
