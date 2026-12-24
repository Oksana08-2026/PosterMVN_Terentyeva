import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PosterManagerTest {

    @Test //тестируем добавление одного постера

    public void shouldAddOnePoster() {
        PosterManager manager = new PosterManager();

        manager.addPoster("Film 1");

        String[] expected = {"Film 1"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test //тестируем добавление нескольких постеров и вывод в порядке добавления

    public void testFindAll() {
        PosterManager manager = new PosterManager();

        manager.addPoster("Film 1");
        manager.addPoster("Film 2");
        manager.addPoster("Film 3");

        String[] expected = {"Film 1", "Film 2", "Film 3"};
        String[] actual = manager.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test //тестируем добавленных постеров в количестве меньше лимита и вывод их в обратном от добавления порядке

    public void shouldFindLastLessThanLimit() {
        PosterManager manager = new PosterManager();

        manager.addPoster("Film 1");
        manager.addPoster("Film 2");
        manager.addPoster("Film 3");

        String[] expected = {"Film 3", "Film 2", "Film 1"};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test //тестируем добавление постеров числом равным по умолчанию лимиту (5) и вывод начиная с последнего

    public void shouldFindLastWithDefaultLimit() {
        PosterManager manager = new PosterManager();

        for (int i = 1; i <= 5; i++) {
            manager.addPoster("Film " + i);
        }

        String[] expected = {"Film 5", "Film 4", "Film 3", "Film 2", "Film 1"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test // тестируем добавление постеров больше лимита — возвращаются последние 5
    public void shouldFindLastMoreThanLimit() {
        PosterManager manager = new PosterManager();

        for (int i = 1; i <= 7; i++) {
            manager.addPoster("Film " + i);
        }

        String[] expected = {"Film 7", "Film 6", "Film 5", "Film 4", "Film 3"};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test // проверяем конструктор с заданным числом, должно вернуться это число
    public void shouldUseCustomLimit() {
        PosterManager manager = new PosterManager(3);

        for (int i = 1; i <= 7; i++) {
            manager.addPoster("Film " + i);
        }

        String[] expected = {"Film 7", "Film 6", "Film 5"};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test //проверяем граничное значение лимита=1, выводиться должно одно последнее из добавленных значение
    public void shouldUseLimitOne() { // граничный случай: лимит 1
        PosterManager manager = new PosterManager(1);

        manager.addPoster("Film 1");
        manager.addPoster("Film 2");
        manager.addPoster("Film 3");

        String[] expected = {"Film 3"};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test //проверяем значение лимита=0, ничего не должно возвращаться
    public void shouldFindLastLimitZero() { // граничный случай: лимит 0
        PosterManager manager = new PosterManager(0);

        manager.addPoster("Film 1");
        manager.addPoster("Film 2");
        manager.addPoster("Film 3");

        String[] expected = {};
        String[] actual = manager.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }


}
