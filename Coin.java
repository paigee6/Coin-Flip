public class Coin
{
  private final int HEADS = 0;
  private final int TAILS = 1;
  private int face;

  public Coin()
  {
    flip();
  }

  public String CountFlips()
  {
    int heads=0;
    int tails=0;
    for(int i=0; i<100; i++)
      {
        flip();
        if(face==HEADS)
        {
          heads++;
        }
        if(face==TAILS)
        {
          tails++;
        }
      }

    System.out.println("Heads: "+heads+ " Tails: "+tails);
    return " ";
    
  }

  public void flip()
  {
    face = (int)(Math.random()*2);
  }

  public boolean isHeads()
  {
    return (face == HEADS);
  }

  public String toString()
  {
    if(isHeads())
      return "Heads";
    else 
      return "Tails";
  }

}