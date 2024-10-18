import java.util.ArrayList;

class QueueImplementation<T>
{
	ArrayList<T> queue = new ArrayList<T>();
	public void push(T item) 
	{
		queue.add(item);
		
	}

	public T pop() 
	{
		T removed = null;
		if(queue.size() == 0)
		{
			return null;
		}
		else
		{
			removed = queue.get(0);
			queue.remove(0);
			return removed;
		}
	}
	public boolean isEmpty() 
	{
		if(queue.size() == 0)
		{
			return true;
		}
		return false;
	}
	public T top()
	{
		if(isEmpty() != true)
		{
			return queue.get(0);
		}
		else
		{
			return null;
		}
	}
	public T elements()
	{
		return (T) queue.toString();
	}
	public int getLength()
	{
		return queue.size();
	}

}
