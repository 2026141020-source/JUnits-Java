package semana07x01;
import java.util.Arrays;
import java.util.ArrayList;
public class Ejericicio07x01 {

	public static void main(String[] args) {
		
		ArrayList<Integer> xB =new ArrayList<>();
		
		int [] xA = new int [10];
		xA [0] = 5;
		xA [1] = 8;
		xA [2] = -3;
		xA [5] = -4;
		
		
		
		System.out.println(Arrays.toString(xA));
		
		xB.add(7);
		xB.add(9);
		xB.add(-8);
		xB.add(10);
		xB.add(2,15);
			System.out.println(xB);
			
			//xB.removeLast();
			
			//xB.remove(1);
			
			System.out.println(xB);

	}

}
