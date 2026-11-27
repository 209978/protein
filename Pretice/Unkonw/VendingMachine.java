package Pretice.Unkonw;

public class VendingMachine {
    int price=80;
    int blance;
    int total;
    VendingMachine(){     //构造函数
        total=0;
    }
    VendingMachine(int price){   //重载，根据你传入的值来匹配那个函数
        this.price=price;
    }
    void showPrompt(){
        System.out.println("welcom");
    }
    void insertMoney(int amount){
        blance+=amount;
    }
    void showBlance(){
        System.out.println(blance);
    }
    void getFood(){
        if(blance>=price){
            System.out.println("Here you are");
            blance=blance-price;
            total=total+price;
        }
    }

    public static void main(String[] args) {
        VendingMachine vm=new VendingMachine();
        vm.showPrompt();
        vm.showBlance();
        vm.insertMoney(100);
        vm.getFood();
        vm.showBlance();
    }
}
