public class Main4 {
    public static void main(String[]args){
        int totalamount = 5000;
        int quantity = 0;
        try {
            System.out.println("Order Process Started");
            try {
                int priceperitem = totalamount / quantity ;
                System.out.println("Price Per Item :" + priceperitem);
            } 
            
            catch (ArithmeticException e) {
                System.out.println("Quantity Cannot Be Zero");
            }
            System.out.println("Order Details Checked");
            int[] orderids = {1,2,3,4};
            System.out.println("Order ID :" + orderids[3]);
        }
        catch(Exception e){
            System.out.println("Error : Unable To Process The Order");
        } 
        System.out.println("Application Completed");
    }
}
