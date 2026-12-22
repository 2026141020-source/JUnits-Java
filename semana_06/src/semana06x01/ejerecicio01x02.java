package semana06x01;
import java.util.Arrays;
import java.util.Random;
public class ejerecicio01x02 {
	public static void main(String[] args) {
		Random rdn=new Random();
		int[][] xB=new int[4][4];
		for(int i=0;i<4;i++)
			for(int j=0;j<4;j++)
				xB[i][j]=rdn.nextInt(20);
		for(int i=0;i<4;i++) {
			for(int j=0;j<4;j++)
				System.out.printf(" %d |", xB[i][j]);
			System.out.println();
		}
		System.out.println(Arrays.toString(xB[0]));
		System.out.println(Arrays.toString(xB[1]));
		System.out.println(Arrays.toString(xB[2]));
		System.out.println(Arrays.toString(xB[3]));
	}
}