package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);

        userService.add(new User("Valera", "Kan", "valerakan@mail.ru", new Car("BMW", 5)));
        userService.add(new User("Oleg", "Kim", "olegkim@mail.ru", new Car("NISSAN", 3)));
        userService.add(new User("Misha", "Reeva", "mishareeva@mail.ru", new Car("HONDA", 4)));
        userService.add(new User("Nukrii", "Bobua", "nikriibobua@mail.ru", new Car("KIA", 2)));

        List<User> users = userService.listUsers();
        for (User user : users) {
            System.out.println("Id = " + user.getId());
            System.out.println("First Name = " + user.getFirstName());
            System.out.println("Last Name = " + user.getLastName());
            System.out.println("Email = " + user.getEmail());
            System.out.println("Car = " + user.getCar().getModel() + " :" + user.getCar().getSeries());
            System.out.println();
        }

        User user = userService.getUserByCar("BMW", 5);
        System.out.println("Владелец BMW: " + user.getFirstName() + " " + user.getLastName());
//        userService.cleanUsersTable();
        context.close();
    }
}
