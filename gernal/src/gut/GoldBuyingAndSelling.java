package gut;

public class GoldBuyingAndSelling {

	public static void main(String[] args) {
		int[]n= {10,12,15,20,25};
		int delay=0;
		int maxprofit=0;
		for(int i=0;i<n.length;i++) {
			delay=(n[i]%5)+1;
			int sellday=i+delay;
			for(int j=sellday;j<n.length;j++) {
				int profit=n[j]-n[i];
				if(profit>maxprofit) {
					maxprofit=profit;
				}
			}
		}
		System.out.println(maxprofit);
	}

}
