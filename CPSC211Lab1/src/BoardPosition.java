
public class BoardPosition
{
    private int row;
    private int column;
    
    public BoardPosition (int row, int column)
    {
        this.row = row;
        this.column = column;
    }

    public int getRow()
    {
        return row;
    }

    public int getColumn()
    {
        return column;
    }
    public void setRowCol(int row, int col)
    {
    	this.row = row;
    	this.column = col;
    }

    @Override
    public String toString()
    {
        return "BoardPosition [row=" + row + ", column=" + column + "]";
    }
}