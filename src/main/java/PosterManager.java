public class PosterManager {
    private String[] posters = new String[0]; //создание массива для хранения какого-то количества постеров, сначала там 0, т.к. мы не знам, сколько их будет всего
    private int limit; //вводим переменную лимита постеров

    public PosterManager() { //задаем конструктор с указанием лимита в 5 постеров
        this.limit = 5;
    }

    public PosterManager(int limit) { //конструктор с лимитом
        this.limit = limit;
    }

    public void addPoster(String poster) { //метод добавления постеров
        String[] tmp = new String[this.posters.length + 1]; //создаем временный массив tmp, в котором на единицу больше, чем в старом
        for (int i = 0; i < posters.length; i++) { //пробегаем по старому массиву
            tmp[i] = posters[i]; //копируем в i-ячейку нового массива из i-ячейки старого массива то, что лежало в старом массиве, при этом одна последняя ячейка останется незаполненной
        }
        tmp[tmp.length - 1] = poster; //заполняем оставшуюся пустую ячейку в новом массиве новым постером
        this.posters = tmp;
    }


    public String[] findAll() { //метод показа всех постеров
        return this.posters; //возвращаем все постеры
    }

    public String[] findLast() { //метод показа последних постеров
        int resultLength; //вводим переменную для количества постеров
        if (this.posters.length < this.limit) { //если постеров меньше пяти, то выводим их количество
            resultLength = this.posters.length;
        } else { // в противном случае их число равно пять
            resultLength = this.limit;
        }

        String[] tmp = new String[resultLength]; //создаем временный массив и кладем в неё нужное число ячеек
        for (int i = 0; i < tmp.length; i++) { //пробегаем по старому массиву в обратном порядке и записываем результат о временный массив
            tmp[i] = posters[posters.length - 1 - i];
        }
        return tmp; //выводим временный массив

    }

}
