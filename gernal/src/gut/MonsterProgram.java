package gut;

import java.util.Arrays;
import java.util.Scanner;

public class MonsterProgram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int number_of_monster=sc.nextInt();
		int experience=sc.nextInt();
		int[]power=new int[number_of_monster];
		int[]bonus=new int[number_of_monster];
		for(int i=0;i<number_of_monster;i++) {
			power[i]=sc.nextInt();
		}
		for(int i=0;i<number_of_monster;i++) {
			bonus[i]=sc.nextInt();
		}
		int[][]monsters=new int[number_of_monster][2];
		for(int i=0;i<number_of_monster;i++) {
			monsters[i][0]=power[i];
			monsters[i][1]=bonus[i];
		}
		Arrays.sort(monsters,(a,b)->
		Integer.compare(a[0],b[0]));
		int count=0;
		for(int i=0;i<number_of_monster;i++) {
			if(experience>=monsters[i][0]) {
				experience+=monsters[i][1];
				count++;
			}else {
				break;
			}
		}
		
System.out.println(count);
	}

}
