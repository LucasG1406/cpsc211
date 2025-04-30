import java.util.ArrayList;

public class addThread extends Thread
{
	private int upperBound;
	private int lowerBound;
	ArrayList<Integer> nums;
	private int comNum;
	public addThread(int lowerBound, int upperBound, ArrayList<Integer> nums)
	{
		this.upperBound = upperBound;
		this.lowerBound = lowerBound;
		this.nums = nums;
	}
	public void run()
	{
		 for(int i = lowerBound; i < upperBound; i++)
		 {
			 comNum = comNum + nums.get(i);
		 }
		 
	}
	public int get()
	{
		return comNum;
	}
}
