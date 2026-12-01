//quiz.java
import java.util.Scanner;
import java.util.ArrayList;
public class quiz{
	public static void main(String args[]){
		Scanner ui = new Scanner(System.in);
		System.out.print("Would you like to make a quiz (1), edit a quiz (2), or take a quiz (3): ");
		int option = ui.nextInt();
		if(option == 1){
			//make a quiz
		}else if(option == 2){
			//edit a quiz
		}else if(option == 3){
			//take a quiz
		}
		ArrayList<question> quizList  = new ArrayList<question>();
	public void makeQuiz(quizList){
		Scanner ui = new Scanner(System.in);
		System.out.print("How many questions would you like your quiz to have: ")
		int numQuest = ui.nextInt();
		for(int i = 0;i > numQuest;i++){
			
		}
	}
	public void editQuiz(){
	
	}
	public void takeQuiz(){
	
	}

}
