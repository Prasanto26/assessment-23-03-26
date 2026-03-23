package com.libraryx.config;

import com.libraryx.entity.*;
import com.libraryx.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository,
                      BookRepository bookRepository,
                      AuthorRepository authorRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository   = userRepository;
        this.bookRepository   = bookRepository;
        this.authorRepository = authorRepository;
        this.passwordEncoder  = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedBooks();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) return;

        User sa = new User();
        sa.setName("Som Satwik");
        sa.setEmail("superadmin@libraryx.com");
        sa.setPassword(passwordEncoder.encode("admin123"));
        sa.setRole(Role.SUPER_ADMIN);
        sa.setEnabled(true);
        userRepository.save(sa);

        User admin = new User();
        admin.setName("Ritesh Kumar");
        admin.setEmail("admin@libraryx.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ADMIN);
        admin.setEnabled(true);
        userRepository.save(admin);

        User student = new User();
        student.setName("Ananya Patra");
        student.setEmail("student@libraryx.com");
        student.setPassword(passwordEncoder.encode("student123"));
        student.setRole(Role.USER);
        student.setPhone("9876543210");
        student.setEnabled(true);
        userRepository.save(student);

        System.out.println("[LibraryX] Default users seeded.");
    }

    private void seedBooks() {
        if (bookRepository.count() > 0) return;

        String[][] data = {
            {"Clean Code",                "Robert C. Martin",   "978-0132350884", "Engineering", "5",  "A handbook of agile software craftsmanship."},
            {"Introduction to Algorithms","Thomas H. Cormen",   "978-0262033848", "CS Theory",   "3",  "The definitive guide to algorithms."},
            {"Hibernate in Action",       "Christian Bauer",    "978-1932394887", "Java/ORM",    "4",  "In-depth coverage of Hibernate ORM."},
            {"Operating System Concepts", "Abraham Silberschatz","978-1119800361","Systems",     "6",  "Classic OS textbook."},
            {"Domain-Driven Design",      "Eric Evans",         "978-0321125217", "Architecture","2",  "Tackling complexity in the heart of software."},
            {"The Pragmatic Programmer",  "David Thomas",       "978-0201616224", "Engineering", "4",  "Your journey to mastery."},
            {"Design Patterns",           "Gang of Four",       "978-0201633610", "Architecture","3",  "23 classic design patterns."},
            {"You Don't Know JS",         "Kyle Simpson",       "978-1491924464", "Web Dev",     "5",  "A deep dive into JavaScript core mechanisms."},
            {"Spring in Action",          "Craig Walls",        "978-1617294945", "Java/Spring", "4",  "The definitive guide to Spring Framework."},
            {"Effective Java",            "Joshua Bloch",       "978-0134685991", "Engineering", "3",  "Best practices for the Java platform."}
        };

        for (String[] d : data) {
            String authorName = d[1];
            Author author = authorRepository.findByNameIgnoreCase(authorName).orElseGet(() -> {
                Author a = new Author();
                a.setName(authorName);
                return authorRepository.save(a);
            });

            Book book = new Book();
            book.setTitle(d[0]);
            book.setIsbn(d[2]);
            book.setGenre(d[3]);
            book.setTotalCopies(Integer.parseInt(d[4]));
            book.setAvailableCopies(Integer.parseInt(d[4]));
            book.setDescription(d[5]);
            book.setAuthor(author);
            bookRepository.save(book);
        }

        System.out.println("[LibraryX] Default books seeded.");
    }
}
