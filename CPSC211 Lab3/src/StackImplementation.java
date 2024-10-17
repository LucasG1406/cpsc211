import java.util.ArrayList;

class StackImplementation<T> implements Stack<T>
{
	ArrayList<T> stack = new ArrayList<T>();
	public void push(T item) 
	{
		stack.add(0, item);
		
	}

	public T pop() 
	{
		T removed = null;
		if(stack.size() == 0)
		{
			return null;
		}
		else
		{
			removed = stack.get(0);
			stack.remove(0);
			return removed;
		}
	}
	public boolean isEmpty() 
	{
		if(stack.size() == 0)
		{
			return true;
		}
		return false;
	}
	public T top()
	{
		if(isEmpty() != true)
		{
			return stack.get(0);
		}
		else
		{
			return null;
		}
	}
	public T elements()
	{
		return (T) stack.toString();
	}

}
