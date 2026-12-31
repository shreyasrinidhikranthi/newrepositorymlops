public class fk {

    static double knapsack(int[] profit, int[] weight,
                           int capacity, int i) {

        if (capacity == 0 || i == profit.length)
            return 0;

        if (weight[i] <= capacity) {
            System.out.println("Weight: " + weight[i]
                    + " Profit: " + profit[i]);

            return profit[i] + knapsack(
                    profit, weight, capacity - weight[i], i + 1);
        } 
        else {
            double fraction = (double) capacity / weight[i];

            System.out.println("Weight: " + capacity
                    + " Profit: " + profit[i] * fraction);

            return profit[i] * fraction;
        }
    }

    public static void main(String[] args) {

        int[] profit = {25, 24, 15};
        int[] weight = {18, 15, 10};
        int capacity = 20;

        double[] ratio = new double[profit.length];

        for (int i = 0; i < profit.length; i++) {
            ratio[i] = (double) profit[i] / weight[i];
        }

        for (int i = 0; i < ratio.length - 1; i++) {
            for (int j = i + 1; j < ratio.length; j++) {
                if (ratio[i] < ratio[j]) {
                    double temp = ratio[i];
                    ratio[i] = ratio[j];
                    ratio[j] = temp;

                    int t = profit[i];
                    profit[i] = profit[j];
                    profit[j] = t;

                    t = weight[i];
                    weight[i] = weight[j];
                    weight[j] = t;
                }
            }
        }

        System.out.println("Selected Packages:");
		double totalprofit=knapsack(profit,weight,capacity,0);

		System.out.println("Max profit:"+totalprofit);
    }
}
