package Algorithm;

public class FindMaxxx
{
	public static int findmax(int[] arr)
	{
		if(arr == null || arr.length == 0)
		{
			throw new IllegalArgumentException("Array must not be Empty");
		}
		int max = arr[0]; // Assume the first element is the larger
		
		for (int i = 1; i < arr.length; i++)
		{
			if (arr[i] > max)
			{
				max = arr[i]; // Update max if a larger element is found
			}
		}
		return max;
	}
	public static void main(String args [])
	{
		int[] arr = {12, 45, 70, 77, 88, 97};
		
		int maxElement = findmax(arr);
		System.out.println("Maximum element in the array:- " + maxElement);
	}
}