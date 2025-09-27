package com.bparashar.learningtime.dsa;

,public class Oops {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.setColor("Blue");
        p1.setTip(5);
        System.out.println("The color is : " + p1.getColor() + " and tip of the pen is : "  + p1.getTip());
        p1.setColor("Yellow");
        p1.setTip(7);
        System.out.println("In second time, the color is : " + p1.getColor() + " and tip of the pen is : "  + p1.getTip());

        BankAccount myAccount = new BankAccount();
        myAccount.userName = "B_Parashar";
        myAccount.setPassword("abcdefghi");
        //myAccount.password - not accessbile.
    }
}
//for understanding access modifiers
class BankAccount {
    public String userName;
    private String password;
    public void setPassword(String pwd) {
        password = pwd;
    }

}
class Pen {
    private String color;
    private  int tip;

    String getColor() {
        return this.color;
    }
    int getTip(){
        return this.tip;
    }
    //this holds the current object means the reference of the object by which the method has been called.
    //this is preferably used when the object on which the method is called and the method's parameter are of
    //same name.
    void setColor(String newColor) {
        this.color = newColor;
    }
    void setTip(int newTip) {
        this.tip = newTip;
    }
}
