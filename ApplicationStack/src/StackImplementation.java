import java.util.ArrayList;

class StackImplementation<T> implements Stack<T>
{
	ArrayList<T> stack = new ArrayList<T>();
	@Override
	public void push(T item) {
		stack.add(0, item);
		
	}

	@Override
	public T pop() {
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

	@Override
	public boolean isEmpty() {
		if(stack.size() == 0)
		{
			return true;
		}
		return false;
	}

}
