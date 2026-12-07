question.class: question.java
	javac -g question.java

clean:
	rm *.class

run: quiz.Class
	java quiz

