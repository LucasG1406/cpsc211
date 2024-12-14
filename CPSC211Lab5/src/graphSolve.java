import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class graphSolve 
{
	private File file;
	private int total;
	private ArrayList<Integer> visited = new ArrayList<Integer>(); 
	private Scanner input = null;
	private QueueImplementation<Integer> queue = new QueueImplementation<Integer>();
	public graphSolve(File file)
	{
		this.file = file;
		try 
		{
			input = new Scanner(file);
		} catch (FileNotFoundException e) 
		{
			// TODO Auto-generated catch block
			System.out.println("Could not find file.");
		}
		total = input.nextInt();
		System.out.println(input.next());
		
	}
	public void search()
	{
		queue.add(0);
		while(queue.isEmpty() == false)
		{
			int current = queue.front();
			System.out.println(current);
			queue.remove();
			String line = input.nextLine();
			for(int i = 0; i < line.length(); i++)
			{
				if(!(line.substring(i, i + 1).equals(" ")))
				{
					int foo;
					try
					{
						foo = Integer.parseInt(line.substring(i, i + 1));
					}
					catch (NumberFormatException e)
					{
						foo = 0;
					}
					if(searchVisited(foo) == false)
					{
						queue.add(foo);
					}
				}
			}
			if(searchVisited(current) == false)
			{
				visited.add(current);
			}
		}
	}
	private boolean searchVisited(int num)
	{
		for(int i = 0; i < visited.size(); i++)
		{
			if (visited.get(i) == num)
			{
				return true;
			}
		}
		return false;
	}
	public String finish()
	{
		if(visited.size() == total)
		{
			return "Solved";
		}
		return "Impossible";
	}
}
