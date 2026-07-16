//Child clas"PremiumMember" inheriting from GymMember;
public class PremiumMember extends GymMember{
   private final double premiumCharge;
   private String personalTrainer;
   private boolean isFullPayment;
   private double paidAmount;
   private double discountAmount;
//Construtor for PremiumMember class;
    public PremiumMember(int id, String name, String location, String phone, String email,
    String gender, String DOB, String membershipStartDate, String personalTrainer)
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.premiumCharge = 50000;
        this.paidAmount = 0;
        this.isFullPayment = false;
        this.discountAmount = 0;
        this.personalTrainer = personalTrainer;
    }
// Accessor methods(getter) to access private attributes
    public double getPremiumCharge()
    {
        return this.premiumCharge;
    }

    public String getPersonalTrainer()
    {
        return this.personalTrainer;
    }

    public boolean getIsFullPayment()
    {
        return this.isFullPayment;
    }

    public double getPaidAmount()
    {
        return this.paidAmount;
    }

    public double getDiscountAmount()
    {
        return this.discountAmount;
    }
//Method to mark attendance---
    public void markAttendance()
    {
        if(this.activeStatus == true)
        {
            this.attendance ++; //Attendance is increased by 1.
            this.loyaltyPoints += 10;//Loyalty point is increas
        }
        else
        {
            System.out.println("Your account is deactive");
        }
    }

    public String payDueAmount(double paymentMadeNow)
    //Method to calculate due amount. 
    {
        if(this.isFullPayment == true)
        {
            return "Full payment";
        }

        if (paymentMadeNow <= 0) {
            return "Payment amount must be positive.";
        }

        this.paidAmount += paymentMadeNow;

        if(this.paidAmount >= this.premiumCharge)
        {
            this.isFullPayment = true;
            this.paidAmount = this.premiumCharge;
            // CORRECTED: discount is no longer set here; calculateDiscount() now owns this,
            // so the "Calculate Discount" button actually does something instead of being a no-op
            return "You have successfully paid full amount";
        }
        else
        {
            return "You have paid amount: " + paymentMadeNow + ". Total paid so far: " + this.paidAmount;
        }
    }
//Method to calculate discount;
    public void calculateDiscount()
    {
        if(this.isFullPayment == true)
        {
            this.discountAmount = this.premiumCharge * 0.1;
            System.out.println("Your discount amount is " + this.discountAmount);
        }
        else
        {
            this.discountAmount = 0;
            System.out.println("Not eligible for discount. Please pay full amount.");
        }
    }
//Method to reset premium member;
    public void revertPremiumMember()
    {
        super.resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0;
        discountAmount = 0;
    }
//Display the details
    public void display()
    {
        super.display();
        System.out.println("Personal Trainer : " + personalTrainer);
        System.out.println("Paid Amount : " + paidAmount);
        System.out.println("Full Payment : " + isFullPayment);

        double remainingToDisplay;
        if (this.isFullPayment) {
            remainingToDisplay = 0.0;
        } else {
            remainingToDisplay = this.premiumCharge - this.paidAmount;
            if (remainingToDisplay < 0) remainingToDisplay = 0;
        }
        System.out.println("Remaining Amount : " + remainingToDisplay);

        if(this.isFullPayment == true)
        {
            System.out.println("Discount Amount : " + discountAmount);
        }
    }
}