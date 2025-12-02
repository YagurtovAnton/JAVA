public class BankAccount {
    private String owner;
    private  double balance;

    public BankAccount(String owner,double balance){
        if (owner ==null){
            throw new IllegalArgumentException("Ошибка, ведите пожалуйста свое имя");
        }
        else {
            this.owner=owner;
        }
        if(balance < 0 ) {
            throw new IllegalArgumentException("Ошибка,  не корректный баланс!");
        }
        else{
            this.balance=balance;
        }
    }

    void deposit(double amount){
        if (amount>0){
            balance+=amount;
        }
        else{
            System.out.println("Введите корректную сумму пополнения");
        }
    }
    void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
            } else {
                System.out.println("Недостаточно средств");
            }
        }
    }

    void  printInfo(){
        System.out.println("Владелец " + owner + " - На счете " + balance + " Монет");
    }
}

