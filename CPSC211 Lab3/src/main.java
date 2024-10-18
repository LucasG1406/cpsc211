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
		int peekRow;
		int peekCol;
		boolean isGameOver = false;
		while(board.checkWinner() == ("X"))
		{
			view.display();
			System.out.println(currentPlayer + " player, do you wish to move(M), peek(P), or conceed(C)?");
			String ans = scan.nextLine();
			System.out.println(ans);
			if(ans.equals("M") || ans.equals("m"))
			{
				
			}
			else if(ans.equals("P") || ans.equals("p"))
			{
				System.out.println("Enter peek row:");
				peekRow = scan.nextInt();
				System.out.println("Enter peek col:");
				peekCol = scan.nextInt();
				view.peek(peekRow, peekCol);
			}
			else if(ans.equals("C") || ans.equals("c"))
			{
				view.gameOver(currentPlayer);
				isGameOver = true;
				break;
			}
			else
			{
				System.out.println("Not a correct input.");
			}
		}
		if(isGameOver == false)
		{
			if(board.checkWinner().equals("Black"))
			{
				view.gameOver(board.checkWinner());
			}
			else if(board.checkWinner().equals("Red"))
			{
				view.gameOver(board.checkWinner());
			}
		}
		
		
	}

}
