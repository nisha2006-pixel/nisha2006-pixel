public class bill{
    public static void main(String[] args){
        int discount=20;
        double totalPrice=1800000;
        double priceAfterDiscount=totalPrice *(1-((double)discount/100));
        System.out.println("Customer has paid a bill of amount: "+priceAfterDiscount);
    }
}
