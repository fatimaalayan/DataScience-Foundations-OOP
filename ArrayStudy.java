
public class ArrayStudy {
	public static void main(String[] args) {

		final int NB_OF_ELEMENT = 7;
		double[] num = new double[NB_OF_ELEMENT];
		 double sum = 0;
		 
		 java.util.Scanner input = new java.util.Scanner(System.in);
		 for(int i = 0; i < NB_OF_ELEMENT; i++)
		 {
	      System.out.println("Enter a new nb?");
		 num[i] = input.nextDouble();
		 sum = sum + num[i];
		 }
		 
		 double avg = sum/NB_OF_ELEMENT;
		 int count = 0;
		 for(int i = 0; i< NB_OF_ELEMENT; i++)
		 {
		 if (num[i]>avg)
		 count++;
		 }	 
		  System.out.println("avg = " + avg );
		  System.out.println("nb of element, above the avg : " + count);
		 
		
		 }
		

	}


