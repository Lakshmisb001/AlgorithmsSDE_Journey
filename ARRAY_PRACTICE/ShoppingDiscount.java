
public class ShoppingDiscount {

    static int shoppingDiscount(int[] arr) {

        int sum = 0;

        // Traverse the array and calculate the total
        for (int price : arr) {
            sum += price;
        }

        int  amount = sum;

        // Check whether the total is above 1000
        if (sum > 1000) {

            // Calculate the 10% discount
            int discount = (sum * 10) / 100;

            // Subtract the discount from the total
           amount = sum - discount;
        }

        return amount;
    }
}
