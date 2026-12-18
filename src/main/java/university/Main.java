package university;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		University university = new University("ВГУ");
		Faculty faculty = new Faculty("Факультет компьютерных наук");
		Institute institute = new Institute("Кафедра цифровых технологий", "Воронеж, Университетская площадь, 1");
		university.addFaculty(faculty);
		faculty.addInstitute(institute);

		Lecturer lecturer = new Lecturer(101, "Александр Крыловецкий", "krylovetsky@example.org", "Теоретическая физика", institute);
		ResearchAssociate researcher = new ResearchAssociate(102, "Сергей Кургалин", "kurgalin@example.org", "Дискретная математика", institute);
		university.registerEmployee(lecturer);
		university.registerEmployee(researcher);
		faculty.appointDean(lecturer);
		lecturer.addCourse(new Course(1, "Дискретная математика", 4));

		LocalDate today = LocalDate.now();
		Project project = new Project("Анализ открытых данных", today, today.plusMonths(6));

		System.out.println(university.getName() + " — " + faculty.getName());
		System.out.println("Декан: " + faculty.dean.getName());
		System.out.println("Сотрудников: " + university.getEmployeeCount());
		for (Employee employee : university.employees) {
			System.out.println(employee.getSsNo() + " — " + employee.getName());
		}
		System.out.println("Проект: " + project.getName());

		Scanner input = new Scanner(System.in);
		while (true) {
			System.out.print("Код сотрудника (0 — выход): ");
			if (!input.hasNextLine()) return;
			try {
				int code = Integer.parseInt(input.nextLine().trim());
				if (code == 0) return;

				Employee employee = university.findEmployee(code);
				if (!(employee instanceof ResearchAssociate member)) {
					System.out.println("Научный сотрудник не найден");
					continue;
				}

				System.out.print("Часы на проект: ");
				if (!input.hasNextLine()) return;
				int hours = Integer.parseInt(input.nextLine().trim());
				member.assignProject(project, hours);
				System.out.println(member.getName() + " — " + project.getName() + ": " + hours + " ч.");
				System.out.println("Всего часов на проектах: " + member.getTotalProjectHours());
				if (member instanceof Lecturer teacher) {
					System.out.println("Учебных часов в неделю: " + teacher.getWeeklyHours());
				}
			} catch (NumberFormatException e) {
				System.out.println("Введите целое число");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}
}
