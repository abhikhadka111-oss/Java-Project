//Parent class:GymMember;
public abstract class GymMember{
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender; // Will be initialized
    protected String DOB;    // Will be initialized
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;

    //Constructor for GymMember class;
    public GymMember (int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate){
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender; 
        this.DOB = DOB;       
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.activeStatus = false;
    }

   // Accessor methods(getters)
    public int getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public String getLocation()
    {
        return this.location;
    }

    public String getPhone() // CORRECTED: Naming convention
    {
        return this.phone;
    }

    public String getEmail() // CORRECTED: Naming convention
    {
        return this.email;
    }

    public String getGender()
    {
        return this.gender;
    }

    public String getDOB()
    {
        return this.DOB;
    }

    public String getMembershipStartDate()
    {
        return this.membershipStartDate;
    }

    public int getAttendance()
    {
        return this.attendance;
    }

    public double getLoyaltyPoints()
    {
        return this.loyaltyPoints;
    }

    public boolean getActiveStatus()
    {
        return this.activeStatus;
    }

   //  Method to Membership activation
    public void activeMembership()
    {
        if(this.activeStatus == false)
        {
            this.activeStatus = true;
            System.out.println("The member " + this.id + " is successfully activated."); // CORRECTED: Println and spacing/typo
        }
        else
        {
            System.out.println("The member " + this.id + " is already activated."); // CORRECTED: Println
        }
    }

    //Method to Membership deactivation
    public void deactivateMembership()
    {
        if(activeStatus == true)
        {
            this.activeStatus = false;
            System.out.println("The member " + this.id + " is successfully deactivated."); // CORRECTED: Added success message
        }
        else
        {
            System.out.println("Membership for member " + this.id + " is already deactive."); // Improved message
        }
    }

    //Method for Reset member
    public void resetMember()
    {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0;
    }

    // Display the member's details
    public void display()
    {
        System.out.println("id: " + id); // Added colon for readability
        System.out.println("Full Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("DOB: " + DOB);
        System.out.println("Membership Start Date: " + membershipStartDate);
        System.out.println("Attendance: " + attendance);
        System.out.println("Loyalty Points: " + loyaltyPoints);
        System.out.println("Active Status: " + activeStatus);
    }
}