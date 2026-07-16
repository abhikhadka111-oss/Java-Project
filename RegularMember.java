//Child class"RegularMember" inheriting from GymMember
public class RegularMember extends GymMember{
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    // Constructor for RegularMember class;
    public RegularMember (int id, String name, String location, String phone, String email, String gender, String DOB, 
    String membershipStartDate, String referralSource){
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);//call super constructor;

        //Initilizing the attributes;
        this.isEligibleForUpgrade = false;
        this.attendanceLimit = 30; // CORRECTED: was hardcoded to 1, comment always said 30
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = "";
        this.gender=gender;
        this.DOB=DOB;

    }

    // Accessor methods(getter) for each attribute
    public int getAttendanceLimit() 
    { 
        return this.attendanceLimit; 
    }

    public boolean getisEligibleForUpgrade() 
    { 
        return this.isEligibleForUpgrade; 
    }

    public String getRemovalReason() 
    { 
        return this.removalReason; 
    }

    public String getReferralSource() 
    { 
        return this.referralSource; 
    }

    public String getPlan() 
    { 
        return this.plan; 
    }

    public double getPrice() 
    { 
        return this.price; 
    }

    //Method to markAttendance;
    public void markAttendance()
    {
        if(activeStatus == true)
        {
            super.attendance ++;
            super.loyaltyPoints +=5;
            if(attendance == attendanceLimit)
            {
                isEligibleForUpgrade = true; //When attendance reaches limit (30), eligibility is true;
            }
        }
        else
        {
            System.out.println("Membership is inactive");
        }
    }

    //Method to get the price of plan;
    public double getPlanPrice(String plan)
    {
        //To check the cases for the value of plan;
        switch(plan.toLowerCase())
        {
            case "basic":
                return 6500;

            case "standard":
                return 12500;

            case "deluxe":
                return 18500;

            default:
                System.out.println("Invalid plan input");
                return -1;
        }
    }

    //Method to upgrade plan
    public String upgradePlan(String plan)
    {
        if (isEligibleForUpgrade != true)
        {
            return "You're not eligible to upgrade.";
        }
        else if (this.plan.equalsIgnoreCase(plan)) // CORRECTED: added same-plan check
        {
            return "You are already on the " + this.plan + " plan.";
        }
        else  
        {
            this.plan = plan.toLowerCase();
            this.price = getPlanPrice(plan);
            return "plan upgraded";
        }
    }

    //Method to revert regular member;
    public void revertRegularMember(String removalReason)
    {
        this.removalReason = removalReason;
        super.resetMember();
        isEligibleForUpgrade = false;
        plan = "basic";
        price = 6500;
    }

    // Display the member's details;
    public void display()
    {
        super.display();// Calling the parent class 
        System.out.println("plan : " + plan);
        System.out.println("price : " + price);
        if (removalReason != "")
        {
            System.out.println(removalReason);
        }
    }
}

