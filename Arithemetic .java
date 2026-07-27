public class Main
{
	public static void main(String[] args) {
	    int arr[]={3,6,9};
	    int diff=arr[1]-arr[0];
	    for(int i=2;i<=arr.length-1;i++)
	    {
	        if(arr[i]-arr[i-1]!=diff)
	        {
	            System.out.println("false");
	        }
	        else{
	            System.out.println("true");
	        }
	    }
	}
}
