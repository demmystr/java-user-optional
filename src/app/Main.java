package app;

public class Main {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository();

        // Find and print users using Optional methods
        int searchId = 334;
        String searchEmail = "alice@example.com";

        // find by ID
        repository.findUserById(searchId)
                .ifPresentOrElse(
                        user -> System.out.println("Found by ID: " + user),
                        () -> System.out.println("No user found with ID = " + searchId)
                );

        // find by Email
        repository.findUserByEmail(searchEmail)
                .ifPresentOrElse(
                        user -> System.out.println("Found by Email: " + user),
                        () -> System.out.println("No user found with Email = " + searchEmail)
                );

        // find all users
        repository.findAllUsers()
                .ifPresentOrElse(
                        list -> System.out.println("Total users: " + list.size()),
                        () -> System.out.println("User list is empty")
                );
    }
}
