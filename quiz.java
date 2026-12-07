//quiz.java
import java.util.Scanner;
import java.util.ArrayList;
public class quiz implements question{
	public static void main(String args[]){
		Scanner ui = new Scanner(System.in);
		System.out.print("Would you like to make a quiz (1), edit a quiz (2), or take a quiz (3): ");
		int option = ui.nextInt();
		//Array list to hold the questions
		//Array list to hold all the quizzes so we can take and edit them
		ArrayList<ArrayList<question>> quizList = new ArrayList<>();
		if(option == 1){
			//make a quiz
			makeQuiz(quizList);
		}else if(option == 2){
			//edit a quiz
		}else if(option == 3){
			//take a quiz
		}
		
	public void makeQuiz(quizList){
		Scanner ui = new Scanner(System.in);
		System.out.print("How many questions would you like your quiz to have: ");
		int numQuest = ui.nextInt();
		ArrayList<ArrayList<question>>  = new ArrayList<>();
		for(int i = 0;i > numQuest;i++){
			System.out.println("Whats the name of this quiz: ");
			String quizName = ui.nextLine();
			System.out.println();
			System.out.print("What is the question: ");
			String quest = ui.nextLine();
			System.out.println();
			System.out.print("What is a) ");
			String aChoice = ui.nextLine();
			System.out.println();
			System.out.print("What is b)");
			String bChoice = ui.nextLine();
			System.out.println();
			System.out.println("What is c) ");
			String cChoice = ui.nextLine();
			System.out.println();
			System.out.println("What is d) ");
			String dChoice = ui.nextLine();
			System.out.println();
			System.out.println("What is the correct choice (a, b, c, or d): ");
			String correctChoice = ui.nextLine();
			System.out.println();
			Quiz.add(new question(quizName,question,aChoice,bChoice,cChoice,dChoice,correctChoice));
		}
		quizList.add(Quiz);
	}
	public void editQuiz(){
		System.out.println("Quizzes");
		for(int i=0;i>quizList.size();i++){
			String quizName = quizList.get(i).getQuizName(); 
			System.out.println(i+") "+quizName);
			System.out.println("Which quiz would you like to edit: ");
			int editQuiz = ui.nextInt();
		}	
	}
	public void takeQuiz(){
		for(int i=0;i>quizList.size();i++){
			String quizName = quizList.get(i).getQuizName();
			System.out.println(i+") "+quizName);
			System.out.println("Which quiz would you like to take: ");
			int takeQuest = ui.nextInt();
		}
	}

}
