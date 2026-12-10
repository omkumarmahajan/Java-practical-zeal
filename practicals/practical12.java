
import java.util.*;

class Question {
    String text;

    Question(String text) {
        this.text = text;
    }

    void display() {
        System.out.println(text);
    }

    boolean checkAns(String answer) {
        return false;
    }
}

class MCQ extends Question {
    String options[];
    String ans;

    MCQ(String que, String options[], String ans) {
        super(que);
        this.options = options;
        this.ans = ans;
    }

    void display() {
        super.display();
        for (String option : options) {
            System.out.println(option);
        }
    }

    @Override
    boolean checkAns(String answer) {
        return answer.equalsIgnoreCase(ans);
    }
}

class TrueFalse extends Question {
    String options[];
    String ans;

    TrueFalse(String que, String options[], String ans) {
        super(que);
        this.options = options;
        this.ans = ans;
    }

    void display() {
        super.display();
        for (String option : options) {
            System.out.println(option);
        }
    }

    @Override
    boolean checkAns(String answer) {
        return answer.equalsIgnoreCase(ans);
    }
}

public class practical12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Question> question = new ArrayList<>();

        question.add(new MCQ("What is National Bird?",
                new String[]{"Peacock", "Dog", "Elephant", "Cat"}, "Peacock"));

        question.add(new MCQ("What is National Animal?",
                new String[]{"Tiger", "Dog", "Elephant", "Cat"}, "Tiger"));

        question.add(new TrueFalse("Java supports OOP?",
                new String[]{"True", "False"}, "True"));

        int count = 0;

        for (int i = 0; i < question.size(); i++) {

            boolean correct = false;

            while (!correct) {

                System.out.println("\nQuestion " + (i + 1));
                question.get(i).display();

                try {
                    System.out.print("Enter answer: ");
                    String answer = sc.nextLine();

                    if (question.get(i).checkAns(answer)) {
                        System.out.println("Correct Answer!");
                        count++;
                        correct = true;
                    } else {
                        System.out.println("Wrong Answer! Try Again.");
                    }
                }
                catch (Exception e) {
                    System.out.println("Invalid Input!");
                }
            }
        }

        System.out.println("\nTotal Score: " + count);

        sc.close();
    }
}
