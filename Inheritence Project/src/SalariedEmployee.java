
public class SalariedEmployee extends Employee
{
	private double salary;
	
	public void setWeeklySalary(double salary)
	{
		this.salary = salary;
	}
	public double calculatePay()
	{
		return salary;
	}
}
