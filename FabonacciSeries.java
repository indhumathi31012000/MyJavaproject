public class FabonacciSeries{
	public static void main(String args[]){
		int a=0;
		int b=1;
	    int sum=0;
		System.out.print(a+" ");
        System.out.print(b+" ");
		
		
		for(int i=1;i<=10;i++){
		
		     a=b;
			b=sum;
			sum=a+b;
			System.out.print(sum+" ");
		}
		System.out.println(" ");
		System.out.println("========================== ");
		int a1=0;
		int b1=1;
		int sum1=0;
		
		int j=1;
		while(j<=10){
	
			a1=b1;
			b1=sum1;
			sum1=a1+b1;
			System.out.print(sum1+" ");
			j++;
		}
		System.out.println(" ");
		System.out.println("=========================== ");
		
		 int k=1;
		 int a2=0;
		 int b2=1;
		 int sum2=0;
		do{
			a2=b2;
			b2=sum2;
			sum2=a2+b2;
			System.out.print(sum2+" ");
			k++;
			
		}while(k<=10);
		System.out.println(" ");
		System.out.println("=========================== ");
		//Another method for find FabonacciSeries
		
		int f=0;
		int s=1;
		int n=10;
		
		
		for(int i=1;i<n;i++){
			System.out.print(f+" ");//0 1 1 2 3 5 8 13 21
			int t=f+s;//1 2 3 5 8 13 21 34
			
			f=s;//1 1 2 3 5 8 13 21
			s=t;//1 2 3 5 8 13 21 34
			
		}
		
			
		
			
			
	}
}
		