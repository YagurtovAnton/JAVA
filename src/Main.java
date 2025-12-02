
void main() {
    // TASK Point
    /*
    Point point = new Point(10,20);
    point.print();
   */
    // TASK Rectangle
    /*
      Rectangle rectangle = new Rectangle(5, 10);
    Rectangle rectangle_def = new Rectangle();

    System.out.println("rectangle area = " + rectangle.area() + " rectangle perimeter = " + rectangle.perimeter());
    System.out.println("rectangle_def area = " + rectangle_def.area() + " rectangle_def perimeter = " + rectangle_def.perimeter());
     */
    // TASK BankAccount
    BankAccount MyBankAccount = new BankAccount("ANTON", 50);MyBankAccount.printInfo();

    /* TEST ERROR
     try {
        BankAccount MyBankAccount = new BankAccount(null, 50);MyBankAccount.printInfo();
    }catch (IllegalArgumentException e){
        System.out.println(e.getMessage());
    } try {
        BankAccount MyBankAccount = new BankAccount("ANTON", -50);MyBankAccount.printInfo();
    }catch (IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
     */


    MyBankAccount.deposit(100);MyBankAccount.printInfo();
    MyBankAccount.withdraw(14.3);MyBankAccount.printInfo();

}