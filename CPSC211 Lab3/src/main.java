
public class main {

	public static void main(String[] args) 
	{
		main m = new main();
		m.go();

	}
	public void go()
	{
		LascaBoard board = new LascaBoard();
		boardView view = new boardView(board);
		view.display();
		
	}

}
