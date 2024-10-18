import java.util.Scanner;

public class main {

	public static void main(String[] args) 
	{
		main m = new main();
		m.go();

	}
	public void go()
	{
		String currentPlayer = "R";
		Scanner scan = new Scanner(System.in);
		LascaBoard board = new LascaBoard();
		boardView view = new boardView(board);
		int peekRow;
		int peekCol;
		int curRow;
		int curCol;
		int newRow;
		int newCol;
		String ans;
		boolean isGameOver = false;
		while(board.checkWinner() == ("X"))
		{
			view.display();
			System.out.println(currentPlayer + " player, do you wish to move(M), peek(P), or conceed(C)?");
			ans = scan.nextLine();
			if(ans.equals("M") || ans.equals("m"))
			{
				System.out.println("Enter row of piece you want to move: ");
				curRow = scan.nextInt();
				System.out.println("Enter col of piece you want to move: ");
				curCol = scan.nextInt();
				if(board.checkPieceIllegal(curRow, curCol, currentPlayer))
				{
					System.out.println("Enter row of where you want to move: ");
					newRow = scan.nextInt();
					System.out.println("Enter col of where you want to move: ");
					newCol = scan.nextInt();
					scan.nextLine();
					if(board.checkMoveIllegal(curRow, curCol, newRow, newCol))
					{
						board.move(curRow, curCol, newRow, newCol, currentPlayer);
					}
				}
				else
				{
					view.illegal();
					scan.nextLine();
				}
			}
			else if(ans.equals("P") || ans.equals("p"))
			{
				System.out.println("Enter peek row:");
				peekRow = scan.nextInt();
				System.out.println("Enter peek col:");
				peekCol = scan.nextInt();
				scan.nextLine();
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
			if(board.checkWinner().equals("B"))
			{
				view.gameOver(board.checkWinner());
			}
			else if(board.checkWinner().equals("R"))
			{
				view.gameOver(board.checkWinner());
			}
		}
		
		
	}

}
