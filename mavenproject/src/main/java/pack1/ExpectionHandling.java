package pack1;

public class ExpectionHandling {


		public static void main(String[] args) {
			System.out.println("Before Exeception");
			try {
				int data =80/0;
				System.out.println("testouput");
			}
			catch(ArithmeticException ae) {
				ae.printStackTrace();
				System.out.println(ae.getMessage());
				
			}
			
			/*
			System.out.println("before exception");
			try {
			int data = 80/0;
			System.out.println("jjhjhjhnjhn");
			}catch(ArithmeticException ae) {
			//	ae.printStackTrace();
				System.out.println(ae.getMessage());
			}
			System.out.println("rest of the code");*/

		}

	}


	


