import java.util.Random;

public class main {

	public static void main(String[] args) 
	{
		int length = 10000;
		int width = 10000;
		int total1 = 0;
		int total2 = 0;
		long timeStartRow;
		long timeEndRow;
		long timeStartCol;
		long timeEndCol;
		int[][] arr = new int[length][width];
		for(int i = 0; i < length; i++)
		{
			for(int j = 0; j < width; j++)
			{
				Random random = new Random();
				int randInt = random.nextInt(10) + 1;
				arr[i][j] = randInt;
				System.out.print(arr[i][j] + ", ");
			}
			System.out.println();
		}
		timeStartRow = System.nanoTime();
		for(int i = 0; i < length; i++)
		{
			for(int j = 0; j < width; j++)
			{
				total1 = total1 + arr[i][j];
			}
		}
		timeEndRow = System.nanoTime();
		timeStartCol = System.nanoTime();
		for(int i = 0; i < width; i++)
		{
			for(int j = 0; j < length; j++)
			{
				total2 = total2 + arr[j][i];
			}
		}
		timeEndCol = System.nanoTime();
		System.out.println(total1);
		System.out.println(total2);
		System.out.println("Total time for Rows: " + (timeEndRow - timeStartRow));
		System.out.println("Total time for Cols: " + (timeEndCol - timeStartCol));
		

	}

}
