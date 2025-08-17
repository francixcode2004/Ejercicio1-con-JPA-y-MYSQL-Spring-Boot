package com.example01.francix;

import com.example01.francix.models.Users;
import com.example01.francix.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.SecurityProperties;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class FrancixApplication implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;
	public static void main(String[] args) {
		SpringApplication.run(FrancixApplication.class, args);


	}
    @Override
    public void run(String... args) {

        Users user1 = new Users(1, "usuario", "contraseña", "2000-01-01");
        System.out.println("Hola desde Spring");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese id: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        System.out.print("Ingrese username: ");
        String username = scanner.nextLine();

        System.out.print("Ingrese password: ");
        String password = scanner.nextLine();

        System.out.print("Ingrese fecha de nacimiento (YYYY-MM-DD): ");
        String dateOfBirth = scanner.nextLine();

        var user = new Users(id, username, password, dateOfBirth);
        userRepository.save(user);
        System.out.println("✅ Persona guardada en la BD");

        Iterable<Users> users = userRepository.findAll();

        System.out.println("=== Lista de usuarios ===");
        System.out.printf("%-5s %-15s %-15s %-12s%n", "ID", "Username", "Password", "Date of Birth");
        System.out.println("-----------------------------------------------------------");

        for (Users u : users) {
            System.out.printf("%-5d %-15s %-15s %-12s%n",
                    u.getId(),
                    u.getUsername(),
                    u.getPassword(),
                    u.getDateOfBirth());
        }

    }

}
