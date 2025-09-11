import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		
		List<Integer> num=new ArrayList<>();
		while(num.size()!=5){
		    int d1=r.nextInt(10);
		    if(!num.contains(d1)){
		        num.add(d1);
		    }
		}
		
		System.out.println("                Welcome to the Guess the Number Game");
		System.out.println("        >>>>>>>>>>................................<<<<<<<<<<");
		System.out.println();
		System.out.println("Enter the player1 name: ");
		String name1=sc.nextLine();
		System.out.println("Enter the player2 name: ");
		String name2=sc.nextLine();
		System.out.println();
		System.out.println("                          START THE GAME!");
		System.out.println("        >>>>>>>>>>................................<<<<<<<<<<");
		System.out.println();
		
		List<Integer> n1=new ArrayList<>();
		List<Integer> n2=new ArrayList<>();
		int s1=0,s2=0;
		for(int i=0;i<3;i++){
		    System.out.println("Turn "+(i+1)+":");
		    System.out.println("Enter the number player1");
		    int ch1=sc.nextInt();
		    while(n2.contains(ch1) || n1.contains(ch1)){
		        System.out.println("The number is already taken to choose different number:");
		        ch1=sc.nextInt();
		    }
		    n1.add(ch1);
		    if(num.contains(ch1)){
		        System.out.println("CORRECT");
		        System.out.println();
		        s1++;
		    }
		    else{
		        System.out.println("WRONG");
		        System.out.println();
		    }
		    
		    System.out.println("Enter the number player2");
		    int ch2=sc.nextInt();
		    while(n2.contains(ch2) || n1.contains(ch2)){
		        System.out.println("The number is already taken to choose different number:");
		        ch2=sc.nextInt();
		    }
		    n2.add(ch2);
		    if(num.contains(ch2)){
		        System.out.println("CORRECT");
		        System.out.println();
		        s2++;
		    }
		    else{
		        System.out.println("WRONG");
		        System.out.println();
		    }
		}
		System.out.println("        >>>>>>>>>>................................<<<<<<<<<<");
		System.out.println();
		System.out.println("The Guess the Number By Computer:");
		System.out.println(num);
		System.out.println("The Number Guess By Player1:");
		System.out.println(n1);
		System.out.println("Score for Player1:");
		System.out.println(s1);
		System.out.println("The Number Guess By Player2:");
		System.out.println(n2);
		System.out.println("Score for Player2:");
		System.out.println(s2);
		
		System.out.println("                           Match Win By!");
		System.out.println("        >>>>>>>>>>................................<<<<<<<<<<");
		System.out.println();
		if(s1<s2)
		System.out.println("                        "+name2+" is Win");
		else if(s1>s2)
		System.out.println("                        "+name1+" is Win");
		else
		System.out.println("                        "+name1+" & "+name2+" - It is Draw");
	}
}
