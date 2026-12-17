package gut;
import java.util.Arrays;
import java.util.Scanner;

public class MachineCoolingAndTaskScheduling {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int a=sc.nextInt();
		int[]arr=new int[a];
		System.out.println("Enter array elements:");
		for(int i=0;i<a;i++) {
			arr[i]=sc.nextInt();
		}
			
		Arrays.sort(arr);
		int count=0;
		int tasks=0;
		int lasttime=-1;
		for(int i=0;i<a;i++) {
		if(i>0&& arr[i]==arr[i-1]) {
			continue;
		}
		if(arr[i]>lasttime+1) {
			count=0;
		}
		if(count==2) {
			count=0;
			lasttime=arr[i];
			continue;
		}
		tasks++;
		count++;
		lasttime=arr[i];
	}
System.out.println(tasks);
	}
}
