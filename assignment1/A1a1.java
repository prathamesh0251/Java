package assignment1;
import java.io.*;

public class A1a1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		BufferedReader  br = new BufferedReader( new InputStreamReader(System.in));
		
		System.out.print("enter no : ");
		String noStr = br.readLine();
		int no = Integer.parseInt(noStr);
		System.out.println("no is :"+no);

	}

}
