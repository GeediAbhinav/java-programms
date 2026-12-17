package gut;

import java.util.Arrays;
import java.util.Scanner;

public class MaximumProductOfStrictlyIncreasingAbsoluteSegment {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int a=sc.nextInt();
		System.out.println("Enter array elements:");
		int[]arr=new int[a];
		long product=arr[0];
		long maxproduct=Long.MIN_VALUE;
		for(int i=0;i<a;i++) {
			arr[i]=sc.nextInt();
		}for(int i=0;i<arr.length;i++) {
			arr[i]=Math.absExact(arr[i]);
			if(i>0&&arr[i]>arr[i-1]) {
				product*=arr[i];
			}else {
				maxproduct=Math.max(maxproduct,product);
				product=arr[i];
			}
		}
		System.out.println("Maximum product:"+maxproduct);
		
	}

}
