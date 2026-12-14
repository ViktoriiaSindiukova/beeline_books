package data;

public class FormData {
    public final String recommendationPrompt = System.getProperty("prompt", "Книги в стиле Бегущего по лезвию");
    public final String book = System.getProperty("book", "Дюна");
    public final String author = System.getProperty("author", "Фрэнк Герберт");
}
