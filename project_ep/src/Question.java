public class Question {
    int id;
    String question;
    String a, b, c, d;
    String correct;

    public Question(int id, String question, String a, String b, String c, String d, String correct) {
        this.id = id;
        this.question = question;
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.correct = correct;
    }
}