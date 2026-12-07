import java.util.Scanner;
class ShoppingCart{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double price,subtotal=0,gst,discount=0,finalbill;
        int quantity;
        for(int i=1;i<=5;i++){
            System.out.println("Enter price of a product:" +i+ ":");
            price=sc.nextDouble();
            System.out.println("Enter a quantity");
            quantity=sc.nextInt();
            subtotal=subtotal+(price*quantity);
        }
            gst=subtotal*18/100;
            if(subtotal>3000){
                discount=subtotal*5/100;
            }
            
                finalbill=subtotal+gst-discount;
                System.out.println("Subtotal:" +subtotal);
                System.out.println("GST(18%:" +gst);
                System.out.println("Discount:" +discount);
                System.out.println("Final bill:" +finalbill);
                sc.close();
            }


        }
    