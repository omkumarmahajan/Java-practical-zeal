import java.util.Scanner;


public class practical3{
  public static void main(String [] args)
  {
    Scanner sc = new Scanner(System.in);
    int rows,cols;
    System.out.println("Enter the no of Rows");
    rows = sc.nextInt();
    System.out.println("Enter the no of Columns");
    cols = sc.nextInt();
    int A[][]= new int[rows][cols];
    int B[][]= new int[rows][cols];
    int ADD[][]= new int[rows][cols];
    int MUL[][] = new int [rows][cols];

    for (int i=0;i<rows;i++)
    {
      for (int j=0;j<cols;j++)
      {
        System.out.println("Enter element ["+i+"]["+j+"] of Matrix A");
        A[i][j] = sc.nextInt();
      }
    }

    for (int i=0;i<rows;i++)
    {
      for (int j=0;j<cols;j++)
      {
        System.out.println("Enter element ["+i+"]["+j+"] of Matrix B");
        B[i][j] = sc.nextInt();
      }
    }

    for (int i=0;i<rows;i++)
    {
      for (int j=0;j<cols;j++)
      {
        //System.out.println("Enter element ["+i+"]["+j+"] of Matrix B");
        ADD[i][j] = A[i][j] + B[i][j];
      }
    }

     for (int i=0;i<rows;i++)
    {
      for (int j=0;j<cols;j++)
      {
        MUL[i][j] = 0;
      }
    }

    for(int i =0; i<rows;i++)
    {
      for(int j=0; j<cols;j++)
      {
        for(int k=0;k<rows;k++)
        {
          MUL[i][j] = (MUL[i][j] + A[i][k])*(B[k][j]);
        }
      }
    }

System.out.println("Addition Matrix : ");
    for (int i=0;i<rows;i++)
    {
      for (int j=0;j<cols;j++)
      {
        System.out.print(ADD[i][j] + " " );
      }
      System.out.println();
    }

System.out.println("Multiplication Matrix : ");
     for (int i=0;i<rows;i++)
    {
      for (int j=0;j<cols;j++)
      {
        System.out.print(MUL[i][j] + " " );
      }
      System.out.println();
    }



    sc.close();
  }
  
}