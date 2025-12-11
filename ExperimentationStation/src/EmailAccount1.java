import java.util.Map;

/**
 * Implementation of {@code EmailAccount}.
 *
 * @author Put your name here
 *
 */
public final class EmailAccount1 implements EmailAccount {

    /*
     * Private members --------------------------------------------------------
     */

    // TODO - declare static and instance data members

    private Map<String, Integer> email;
    private String firstN;
    private String lastN;
    private String emailAddy;
    /*
     * Constructor ------------------------------------------------------------
     */

    /**
     * Constructor.
     *
     * @param firstName
     *            the first name
     * @param lastName
     *            the last name
     */
    public EmailAccount1(String firstName, String lastName) {

        // TODO - fill in body
        this.firstN = firstName;
        this.lastN = lastName;
        this.email = new java.util.HashMap<>();
        if (this.email.containsKey(lastName)) {
            int ent = this.email.get(lastName);
            ent++;
            this.email.put(lastName, ent);
            this.emailAddy = this.lastN.toLowerCase() + "." + ent + "@osu.edu";
        } else {
            int ent = 1;
            this.email.put(lastName, ent);
            this.emailAddy = this.lastN.toLowerCase() + "." + ent + "@osu.edu";
        }
    }

    /*
     * Methods ----------------------------------------------------------------
     */

    @Override
    public String name() {

        // TODO - fill in body
        return this.firstN + " " + this.lastN;

    }

    @Override
    public String emailAddress() {

        // TODO - fill in body
        return this.emailAddy;

    }

    @Override
    public String toString() {

        // TODO - fill in body
        return "Name: " + this.firstN + " " + this.lastN + ", Email: " + this.emailAddy;

    }

}
