package se.iths.qvist99.labb3jpa.cli;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.iths.qvist99.labb3jpa.entity.Person;
import se.iths.qvist99.labb3jpa.entity.Task;
import se.iths.qvist99.labb3jpa.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class ConsoleMenu implements CommandLineRunner {
    private final PersonRepository personRepository;
    private final OutInputHandler consoleInputHandler;

    public ConsoleMenu(PersonRepository personRepository, OutInputHandler consoleInputHandler) {
        this.personRepository = personRepository;
        this.consoleInputHandler = consoleInputHandler;
    }

    @Override
    public void run(String... args) {
        boolean isRunning = true;

        while (isRunning) {
            String choice = consoleInputHandler.menu();

            switch (choice) {
                case "1" -> addPerson();
                case "2" -> listPersons();
                case "3" -> addTask();
                case "4" -> getPersonById();
                case "5" -> deletePersonById();
                case "6" -> isRunning = false;
                default -> consoleInputHandler.info("Invalid choice, please select a number between 1-6");
            }
        }

        consoleInputHandler.info("Exiting application");

    }

    private void listPersons() {
        personRepository.findAll().forEach(person -> consoleInputHandler.info(person.toString()));
    }

    private void addPerson() {
        String firstName = consoleInputHandler.promptString("Enter first name: ");
        String lastName = consoleInputHandler.promptString("Enter last name: ");
        LocalDate dob = consoleInputHandler.promptLocalDate("Enter dob ");
        Double income = consoleInputHandler.promptDouble("Enter income: ");

        Person person = new Person(firstName, lastName, dob, income);

        personRepository.save(person);

        consoleInputHandler.info("Person created");
    }

    private void addTask() {
        selectPerson().ifPresent(person -> {
            String taskTitle = consoleInputHandler.promptString("Title of task: ");

            Task task = new Task(taskTitle);
            person.addTask(task);

            personRepository.save(person);

            consoleInputHandler.info("Task created");
        });
    }

    private void getPersonById() {
        selectPerson().ifPresent(person -> {
            consoleInputHandler.info("Selected person: " + person);

            List<Task> tasks = person.getTasks();

            if (tasks.isEmpty()) {
                consoleInputHandler.info("This person has no tasks");
            } else {
                consoleInputHandler.info("Tasks: ");

                for (Task task : tasks) {
                    consoleInputHandler.info(task.getTitle());
                }

            }
        });
    }

    private void deletePersonById() {
        selectPerson().ifPresent(person -> {
            personRepository.delete(person);

            consoleInputHandler.info("Person deleted");
        });
    }

    private Optional<Person> selectPerson() {
        while (true) {
            listPersons();
            int personId = consoleInputHandler.promptInt("Select a personId (0 to cancel): ");

            if (personId == 0) {
                return Optional.empty();
            }

            Optional<Person> person = personRepository.findByIdWithTasks(personId);
            if (person.isPresent()) {
                return person;
            }
            consoleInputHandler.info("No person with that id, try again.");
        }
    }

}


