import javax.swing.*;

public class del1 {
    public static void main(String[] args) {

        String width = JOptionPane.showInputDialog("Please insert your windows width in meters:");
        String height = JOptionPane.showInputDialog(("Please insert your windows height in meters:"));
        String price = JOptionPane.showInputDialog(("Please insert price per square meter:"));

        float widthInMeters = Float.parseFloat(width);
        float heightInMeters = Float.parseFloat(height);
        float priceInMeters = Float.parseFloat(price);

        double orginalPrice = priceInMeters * widthInMeters * heightInMeters;

        double discount=0;
        String discountText="0%";

        if (orginalPrice>=5000){
            discount=0.25;
            discountText="25%";
        }else if (orginalPrice>=2500){
            discount=0.1;
            discountText="10%";
        }else if (orginalPrice>=1500){
            discount=0.05;
            discountText="5%";
        }

        double discountPrice = orginalPrice - (orginalPrice * discount);

        JOptionPane.showMessageDialog(null, "Width: " + widthInMeters + " meters" +
                "\nHeight: " + heightInMeters + " meters" +
                "\nPrice per sqm: " + priceInMeters + " kr" +
                "\n Original cost: " + orginalPrice + " kr" +
                "\n Discount: " + discountText +
                "\n Price after discount: " + discountPrice + " kr");


    }
}
