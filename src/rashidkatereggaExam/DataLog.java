
package rashidkatereggaExam;


public class DataLog {

    private String TotalSales;
    private String AverageSales;
    private String SaleOverlimit;
    private String SalesUnderLimit;
    
    public DataLog(){
        this.TotalSales = "";
        this.AverageSales = "";
        this.SaleOverlimit = "";
        this.SalesUnderLimit = "";
       
        
    }
       public DataLog(String TotalSales, String AverageSales, String SaleOverlimit, String SalesUnderLimit){
        this.TotalSales = TotalSales;
        this.AverageSales = AverageSales;
        this.SaleOverlimit = SaleOverlimit;
        this.SalesUnderLimit= SalesUnderLimit;
}

    public String getTotalSales() {
        return TotalSales;
    }

    public String getAverageSales() {
        return AverageSales;
    }

    public String getSaleOverlimit() {
        return SaleOverlimit;
    }

    public String getSalesUnderLimit() {
        return SalesUnderLimit;
    }
       
}

