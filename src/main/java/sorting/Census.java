
package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of Person instances.
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    public int countPeople() {
        return people.size();
    }

    public int countMales() {
        int count = 0;

        for (Person person : people) {
            if (person.isMale()) {
                count++;
            }
        }

        return count;
    }

    public int countFemales() {
        return countPeople() - countMales();
    }
    public void sortOnAge() {
        people.sort(Comparator.comparingInt(Person::getAge));
    }

    public void sortOnHeight() {
        people.sort((p1, p2) ->
                Integer.compare(p1.getHeight(), p2.getHeight()));
    }

    public void sortOnGender() {
        people.sort((p1, p2) ->
                Boolean.compare(p1.isMale(), p2.isMale()));
    }

    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();
        buffer.append("People in census\n----------------\n");
        for (Person person : people) {
            buffer.append(person).append("\n");
        }
        buffer.append("----------------\n");
        return buffer.toString();
    }
}
