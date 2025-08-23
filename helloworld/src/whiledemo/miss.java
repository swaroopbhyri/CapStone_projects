package whiledemo;

public class miss {
	public static void main(String[]args) {
	int[] a= {1,2,3,6,5,7,8,9,10};
	int sumofn=55;
	int sumofa=0;
	for(int i:a) {
		sumofa+=i;
	}
	int missingnumber=sumofn-sumofa;
	System.out.println(missingnumber);
	}
}
