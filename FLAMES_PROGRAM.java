import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String n1=sc.nextLine();
        String n2=sc.nextLine();
        List<Character> l1= new ArrayList<>();
        List<Character> l2= new ArrayList<>();
        for(char ch:n1.toCharArray())
        l1.add(ch);
        for(char ch:n2.toCharArray())
        l2.add(ch);
        for(int i=0;i<l1.size();i++){
            for(int j=0;j<l2.size();j++){
                if(l1.get(i).equals(l2.get(j))){
                    l1.set(i,'2');
                    l2.set(j,'2');
                }
            }
        }
        int c=0;
        for(char ch:l1){
            if(ch!='2')
            c++;
        }
        for(char ch:l2){
            if(ch!='2')
            c++;
        }
        List<Character> a=new ArrayList<>(Arrays.asList('F','L','A','M','E','S'));
        int i=0;
        int j=0;
        while(j<5){
            i=(i+(c-1))%a.size();
            a.remove(i);
            j++;
        }
        System.out.print(a.get(0));
    }
}
