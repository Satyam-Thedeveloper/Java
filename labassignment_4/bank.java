package labassignment_4;
class bank_account{
    int acc_no;
    double bal;
    bank_account(int acc_no){
        this.acc_no=acc_no;
        bal=0;
    }
    bank_account(int acc_no,double bal){
        this.acc_no=acc_no;
        this.bal=bal;
    }
    void deposit(int amount){
        bal+=amount;
    }
    void deposit(double amount){
        bal+=amount;
    }
    void transfer(bank_account reciever,double amount){
        if(bal>amount){
            bal-=amount;
            reciever.bal+=amount;
            System.out.println("amount transfered");
        }
        else{
            System.out.println("insufficient balance");
        }
    }
    void display(){
        System.out.println("acc_no="+acc_no);
        System.out.println("bal="+bal);
    }
}
public class bank {
    public static void main(String[] args){
        bank_account b1=new bank_account(125110039,10000);
        bank_account b2=new bank_account(125110034);
        b2.deposit(5000);
        b2.display();
        b1.transfer(b2, 2000);
        b1.display();
        b2.display();
    }
}
