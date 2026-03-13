class UserRegistration {

    void registerUser(String username, String usercountry) 
            throws InvalidCountryException {

        if (!usercountry.equals("INDIA")) {
            throw new InvalidCountryException(
                "User Outside India Cannot Be Registered"
            );
        } else {
            System.out.println("User Registration Done Successfully");
        }
    }

    public static void main(String[] args) {
        UserRegistration user = new UserRegistration();

        try {
            user.registerUser("Sufiyan", "India"); 
        } catch (InvalidCountryException e) {
            System.out.println(e.getMessage());
        }
   }
}



