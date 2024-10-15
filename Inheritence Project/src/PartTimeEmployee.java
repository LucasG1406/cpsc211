
public class PartTimeEmployee extends HourlyEmployee
{
	private int hourLimit;
	
	public void setHourLimit(int hourLimit)
	{
		this.hourLimit = hourLimit;
	}
	
	public void addHours(int add)
	{
		if(add > hourLimit)
		{
			super.addHours(hourLimit);
		}
		else
		{
			super.addHours(add);
		}
	}
}
