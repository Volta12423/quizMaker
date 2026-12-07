//question.java
import java.util.Scanner;
public class question {
	String quizName;
	String quest;
	String a;
	String b;
	String c;
	String d;
	String correct;
	public Student(String quizName, String quest, String a, String b, String c, String d, String correct){
		this.quizName = quizName;
		this.quest = quest;
		this.a = a;
		this.b = b;
		this.c = c;
		this.d = d;
		String.correct = correct;
	}
	public boolean ask(){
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
	public String getQuizName() {
        	return this.name;
    	}
}
