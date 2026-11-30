//question.java
import java.util.Scanner;
public boolean question(String question, char a, char b, char c, char d, String correct){
	System.out.println(question);
	System.out.println("a) "+a);
	System.out.println("b) "+b);
	System.out.println("c) "+c);
	System.out.println("d) "+d);
	Scanner ui = new Scanner(System.in);
	String response = ui.nextLine();
	if(response.equals(correct)){
		return true;
	}else{
		return false;
	}
}
