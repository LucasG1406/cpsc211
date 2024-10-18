
public class LascaBoard 
{
	private QueueImplementation<String>[][] board = new QueueImplementation[7][7];
	
	public LascaBoard()
	{
		createBoard();
	}
	
	public void createBoard()
	{
		for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				QueueImplementation<String> queue = new QueueImplementation<String>();
				board[i][j] = queue;
			}
		}
		placeRedPieces();
		placeBlackPieces();	
	}
	public int getWidth()
    {
        return board[0].length;
    }
    
    public int getHeight()
    {
        return board.length;
    }
    public QueueImplementation get(int i, int j)
    {
    	return board[i][j];
    }
    public String peek(int i, int j)
    {
    	return "Top:" + board[i][j].elements() + ":Bottom";
    }
    public void push(int i, int j, String str)
    {
    	board[i][j].push(str);
    }
    public String checkWinner()
    {
    	int redP = 0;
    	int blackP = 0;
    	for(int i = 0; i < board.length; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				if(board[i][j].top() == ("R"))
				{
					redP++;
				}
				if(board[i][j].top() == ("B"))
				{
					blackP++;
				}
			}
		}
    	if(redP == 0)
    	{
    		return "R";
    	}
    	else if(blackP == 0)
    	{
    		return "B";
    	}
    	else
    	{
    		return "X";
    	}
    }
    public void move(int curRow, int curCol, int newRow, int newCol, String curPlay)
    {
    	if(checkMoveIllegal(curRow, curCol, newRow, newCol))
    	{
    		if(board[newRow][newCol].isEmpty())
        	{
    			QueueImplementation<String> temp = board[curRow][curCol];
    			board[curRow][curCol] = board[newRow][newCol];
    			board[newRow][newCol] = temp;
        	}
        	else
        	{
        		if(board[newRow][newCol].top().equals(curPlay))
        		{
        			return;
        		}
        		else
        		{
        			
        		}
        	}
    	}
    	else
    	{
    		return;
    	}
    }
    public boolean checkPieceIllegal(int i, int j, String curPlay)
    {
    	if(board[i][j].top() != curPlay)
    	{
    		return false;
    	}
    	return true;
    }
    public boolean checkMoveIllegal(int curRow, int curCol, int newRow, int newCol)
    {
    	if(newRow == curRow + 1 || newRow == curRow - 1 && newRow <= 6 || newRow >= 0)
    	{
    		if(newCol == curCol + 1 || newCol == curCol - 1 && newCol <= 6 || newCol >= 0)
    		{
    			return true;
    		}
    	}
    	return false;
    }
    private void placeBlackPieces()
    {
    	for(int i = 4; i < 7; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				if(i % 2 == 0)
				{
					if(j % 2 == 0)
					{
						board[i][j].push("B");
					}
				}
				else
				{
					if(j % 2 == 1)
					{
						board[i][j].push("B");
					}
				}
			}
		}
    }
    private void placeRedPieces()
    {
    	for(int i = 0; i < 3; i++)
		{
			for(int j = 0; j < board[i].length; j++)
			{
				if(i % 2 == 0)
				{
					if(j % 2 == 0)
					{
						board[i][j].push("R");
					}
				}
				else
				{
					if(j % 2 == 1)
					{
						board[i][j].push("R");
					}
				}
			}
		}
    }

}
