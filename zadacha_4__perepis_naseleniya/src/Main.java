import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");
        Collection<Person> persons = new ArrayList<>();
        for (int i = 0; i < 100; i++) { // 10_000_000
            persons.add(new Person(
                    names.get(new Random().nextInt(names.size())),
                    families.get(new Random().nextInt(families.size())),
                    new Random().nextInt(100),
                    Sex.values()[new Random().nextInt(Sex.values().length)],
                    Education.values()[new Random().nextInt(Education.values().length)])
            );
        }

        // 1. Найти количество несовершеннолетних (т.е. людей младше 18 лет).
        long numMinors = persons.stream().
                filter(person -> person.getAge() < 18)
                .count();
        System.out.println("Несовершеннолетних: " + numMinors);

        // 2. Получить список фамилий призывников (т.е. мужчин от 18 и до 27 лет).
        List<String> menConscription = persons.stream()
                .filter(person -> person.getSex().equals(Sex.MAN))
                .filter(person -> person.getAge() > 18 && person.getAge() < 27)
                .map(Person::getFamily)
                .toList();
        System.out.println("Призывников: " + menConscription);

        // 3. Получить отсортированный по фамилии список потенциально работоспособных людей с высшим образованием в выборке (т.е. людей с высшим образованием от 18 до 60 лет для женщин и до 65 лет для мужчин).
        List<String> workingPeople = persons.stream()
                .filter(person -> person.getEducation().equals(Education.HIGHER))
                .filter(person -> {
                    if (person.getSex().equals(Sex.MAN)) {
                        return person.getAge() > 18 && person.getAge() < 60;
                    } else {
                        return person.getAge() > 18 && person.getAge() < 65;
                    }
                })
                .map(Person::getFamily)
                .sorted(Comparator.naturalOrder())
                .toList();
        System.out.println("Работоспособных: " + workingPeople);
    }
}