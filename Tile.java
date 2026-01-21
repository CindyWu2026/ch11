public class Tile
{
    private char letter;
    private int value;
    
    public Tile(char letter, int value)
    {
        this.letter=letter;
        this.value=value;
    }
    public void printTile()
    {
        System.out.println("Letter: "+letter);
        System.out.println("Value: "+value);
    }
    public char getLetter()
    {
        return letter;
    }
    public int getValue()
    {
        return value;
    }
    public void setLetter(char letter)
    {
        this.letter=letter;
    }
    public void setValue(int value)
    {
        this.value=value;
    }
    public String toString()
    {
        return "Letter: "+letter+", Value: "+value;
    }
    public boolean equals(Tile tile1)
    {
        boolean flag=true;
        if(this.value!=tile1.getValue())
        {
            flag=false;
        }
        if(this.letter!=tile1.getLetter())
        {
            flag=false;
        }
        return flag;
    }
    public static void main(String[] args)
    {
        Tile tile1=new Tile('z',10);
        tile1.printTile();
    }
}