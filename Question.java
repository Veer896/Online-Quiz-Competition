public class Question {

    int id;
    String question;
    String option1;
    String option2;
    String option3;
    String option4;
    int answer;

    public Question(int id, String question, String option1,
                    String option2, String option3,
                    String option4, int answer) {

        this.id = id;
        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.answer = answer;
    }
}