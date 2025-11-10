package rashidkatereggaExam;

public abstract class ProductSales implements IProductSales {

    // Sales data: [product][year]
    private int[][] productSales = {
        {300, 350},  // Microphone
        {150, 200},  // Speakers
        {700, 600}   // Mixing Desk
    };

    private final int SALES_LIMIT = 500;

    @Override
    public int[][] GetProductSales() {
        return productSales;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] product : productSales) {
            for (int sale : product) {
                total += sale;
            }
        }
        return total;
    }

    @Override
    public double GetAverageSales() {
        int total = GetTotalSales();
        int count = 0;
        for (int[] product : productSales) {
            count += product.length;
        }
        return (double) total / count;
    }

    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int[] product : productSales) {
            for (int sale : product) {
                if (sale >= SALES_LIMIT) count++;
            }
        }
        return count;
    }

    public int GetSalesUnderLimit() {
        int count = 0;
        for (int[] product : productSales) {
            for (int sale : product) {
                if (sale < SALES_LIMIT) count++;
            }
        }
        return count;
    }

    @Override
    public int GetProductsProcessed() {
        return productSales.length; // 3 products: mic, speakers, mixing desk
    }
}
