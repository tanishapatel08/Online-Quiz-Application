public class Main {
    public static void main(String[] args) {
        Question[] questions = {
            new Question("Which language is used for Android development?",
                    new String[]{"Java", "Python", "C++", "Ruby"}, 0),
            new Question("Which company developed Java?",
                    new String[]{"Microsoft", "Sun Microsystems", "Google", "Apple"}, 1),
            new Question("Which keyword is used to inherit a class in Java?",
                    new String[]{"extends", "implements", "inherits", "super"}, 0),
            new Question("Which of these is not an OOP concept?",
                    new String[]{"Encapsulation", "Polymorphism", "Abstraction", "Compilation"}, 3)
        };

        Quiz quiz = new Quiz(questions);
        quiz.start();
    }
}
