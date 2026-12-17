public class Stocks {
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        int max_profit=0;
        int buy_price=prices[0];
        for(int i=0;i<prices.length;i++){
            int sell_price=prices[i];
            if(buy_price<sell_price){
                int profit=sell_price-buy_price;
                if(profit>max_profit){
                    max_profit=profit;
                }
            }
            else{
                buy_price=sell_price;

            }
        }
        System.out.print(max_profit);
    }
}
