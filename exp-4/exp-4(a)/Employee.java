class Employee extends Person{
  double annualSalary;
  int yearOfJoining;
  String nationalInsuranceNumber;
  Employee(String name,int age,double annualSalary,int yearOfJoining,String nationalInsuranceNumber) {
  super(name,age);
  this.annualSalary=annualSalary;
  this.yearOfJoining=yearOfJoining;
  this.nationalInsuranceNumber=nationalInsuranceNumber;
  }
  void displayEmployeeDetails(){
  displayPersonDetails();
  System.out.println("Annualsalary is:" +annualSalary);
  System.out.println("Yearofjoining is:" +yearOfJoining);
  System.out.println("Nationalinsurance is:" +nationalInsuranceNumber);
}
}
