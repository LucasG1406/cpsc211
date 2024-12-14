import java.util.ArrayList;

class QueueImplementation<T> implements Queue<T>
{
	ArrayList<T> queue = new ArrayList<T>();
	@Override
	public void add(T item) {
		queue.add(item);
		
	}

	@Override
	public T remove() {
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

	@Override
	public boolean isEmpty() 
	{
		if(queue.size() == 0)
		{
			return true;
		}
		return false;
	}
	public T front()
	{
		return queue.get(0);
	}
	public int length()
	{
		return queue.size();
	}

}
