public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    public void setBirthYear(int birthYear) {
        if (birthYear <= 0) {
            System.out.println("BirthYear can't be zero or negative");
            this.birthYear = 0;
        } else {
            this.birthYear = birthYear;
        }
    }

    public void setHeight(double height){
        if (height <= 0.0) {
            System.out.println("Height can't be zero or negative");
            this.height = 0;
        } else {
            this.height = height;
        }
    }
    public void setWeight(double weight){
        if (weight <= 0.0) {
            System.out.println("Weight can't be zero or negative");
            this.weight = 0;
        } else {
            this.weight = weight;
        }
    }
    public void setBloodGroup(String bloodGroup){
        if (bloodGroup.isEmpty()) {
            System.out.println("BloodGroup is Not found");
            this.bloodGroup = "-";
        } else {
            this.bloodGroup = bloodGroup;
        }
    }

    public void setPhoneNumber(String phoneNumber){
        if (phoneNumber.isEmpty()) {
            System.out.println("PhoneNumber is Not found");
            this.phoneNumber = "-";
        } else {
            this.phoneNumber = phoneNumber;
        }
    }

    public Patient(int id,String name,int birthYear,double height,double weight,String bloodGroup,String phoneNumber){
        this.id = id;
        this.name = name;
        setBirthYear(birthYear);
        setHeight(height);
        setWeight(weight);
        setBloodGroup(bloodGroup);
        setPhoneNumber(phoneNumber);

    }
    public int getAge(int currentYear){
        return currentYear - birthYear;
    }
    public double getBMI() {
        if (height > 0 && weight > 0) {
            double heightInMeter = height / 100;
            return weight / (heightInMeter * heightInMeter);
        }
        return 0.0;
    }

    public void displayDetails(int currentYear) {
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (cm): " + height);
        System.out.println("Patient Weight (kg): " + weight);
        System.out.println("Patient BloodGroup : " + bloodGroup);
        System.out.println("Patient PhoneNumber: " + phoneNumber);
        System.out.println("Patient BMI: " + getBMI());
        System.out.println("--------------------------");
    }
}
