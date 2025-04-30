
import java.util.ArrayList;
import java.util.Random;

public class main {

	public static void main(String[] args) 
	{
		int N = 10;
		int cons;
		int threadTotals = 10;
		int numTotal = 0;
		int upperBound;
		int lowerBound = 0;
		long timeStart;
		long timeEnd;
		ArrayList<Integer> nums = new ArrayList<Integer>();
		ArrayList<addThread> threads = new ArrayList<addThread>();
		for (int i = 0; i < N; i++)
		{
			Random random = new Random();
			int randInt = random.nextInt(10) + 1;
			nums.add(randInt);
		}
		System.out.println(nums);
		upperBound = N / threadTotals;
		cons = upperBound;
		for(int i = 0; i < threadTotals; i++)
		{
			if(i != 0)
			{
				upperBound = upperBound + cons;
			}
			if (i == threadTotals - 1 && N % 2 == 1 && N != 1)
			{
				upperBound++;
			}
			if (i == threadTotals - 1 && N % 2 == 0)
			{
				upperBound = N;
			}
			addThread thread = new addThread(lowerBound, upperBound, nums);
			threads.add(thread);
			lowerBound = upperBound;
		}
		timeStart = System.nanoTime();
		for(int i = 0; i < threads.size(); i++)
		{
			threads.get(i).start();
		}
		for(int i = 0; i < threads.size(); i++)
		{
			try {
				threads.get(i).join();
			} catch (InterruptedException e) {
			}
		}
		for(int i = 0; i < threads.size(); i++)
		{
			numTotal = numTotal + threads.get(i).get();
		}
		timeEnd = System.nanoTime();
		System.out.println("Total Number: " + numTotal);
		System.out.println("Time in nano seconds: " + (timeEnd - timeStart));

	}

}
