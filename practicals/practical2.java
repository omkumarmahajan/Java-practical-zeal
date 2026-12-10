import java.util.*;


public class practical2 {
	public static void main(String[] args) {
	int n=5;
	Scanner sc = new Scanner(System.in);

int EvenCounter = 0;
int OddCounter = 0;
int arr[] = new int [n];


System.out.println("Enter the elements: ");
for(int i=0; i<n; i++)
{
    arr[i] = sc.nextInt();
}

for(int i =0; i<n;i++)
{
    if((arr[i] % 2) == 0){
    EvenCounter++;
    }
    else{ 
    OddCounter++;
    }
}

System.out.println("OddCounter :" + OddCounter);
System.out.println("EvenCounter : "+ EvenCounter);

sc.close();
}
	
}
