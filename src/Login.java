// AI Tool Usage:
// The regular expression used in this method was generated using OpenAI's ChatGPT (Sept 16 version).
// Reference: OpenAI. (2024). ChatGPT [Large language model]. https://chat.openai.com


public class Login {
    private String username;
    private String password;
    private String cellNumber;
    private String firstName;
    private String lastName;
    private String registeredUsername;
    private String registeredPassword;

    // Constructor
    public Login(String firstName, String lastName, String username, String password, String cellNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
    }

    // Check if username contains "_" and is no more than 5 characters
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // Check if password is complex enough
    public boolean checkPasswordComplexity() {
        return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+=|<>?{}\\[\\]~-]).{8,}$");
    }

    // Check if phone number starts with + and has exactly 10 digits
    public boolean checkCellPhoneNumber() {
        return cellNumber.matches("^\\+27[0-9]{9}$");
    }

    // Register the user and return appropriate message
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // Store the registered user details for login verification later
        registeredUsername = username;
        registeredPassword = password;
        return "User successfully registered.";
    }

    // Check if login credentials match
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return enteredUsername.equals(registeredUsername) && enteredPassword.equals(registeredPassword);
    }

    // Return message based on login success
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}

References:

OpenAI. (2024). *ChatGPT* (Sept 16 version) [Large language model]. https://chat.openai.com/chat
