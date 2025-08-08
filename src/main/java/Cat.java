import java.util.Objects;

public class Cat {
    private String name;
    private int age;
    private String color;
    private double weight;

    // Конструктор по умолчанию
    public Cat() {
    }

    // Конструктор с параметрами
    public Cat(String name, int age, String color, double weight) {
        this.name = name;
        this.age = age;
        this.color = color;
        this.weight = weight;
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Переопределение equals() для сравнения объектов
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cat cat = (Cat) o;
        return age == cat.age &&
                Double.compare(cat.weight, weight) == 0 &&
                Objects.equals(name, cat.name) &&
                Objects.equals(color, cat.color);
    }

    // Переопределение hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(name, age, color, weight);
    }

    // Переопределение toString() для удобного вывода
    @Override
    public String toString() {
        return "Cat{" +
                "name = '" + name + '\'' +
                ", age = " + age +
                ", color = '" + color + '\'' +
                ", weight = " + weight +
                '}';
    }
}
