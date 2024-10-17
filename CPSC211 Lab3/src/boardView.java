
public class boardView 
{
	LascaBoard board = null;
	
	public boardView(LascaBoard board)
	{
		this.board = board;
	}
	
	public void display()
	{
		for(int i = 0; i < board.getHeight(); i++)
		{
			System.out.print(i + " ");
			for(int j = 0; j < board.getWidth(); j++)
			{
				if(board.get(i, j).isEmpty() == true)
				{
					System.out.print("-");
				}
				else
				{
					System.out.print(board.get(i, j).top());
				}
			}
			System.out.println();
		}
		System.out.println("  0123456");
	}

}
