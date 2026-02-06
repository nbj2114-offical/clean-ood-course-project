package common;

public class Property {

    private Double marketValue;
    private Double totalLivableArea;
    private String zipCode;
    
    public Property(Double marketValue, Double totalLivableArea, String zipCode) {
        this.marketValue = marketValue;
        this.totalLivableArea = totalLivableArea;
        this.zipCode = zipCode;
    }
    
    public Double getMarketValue() {
        return marketValue;
    }
    
    public Double getTotalLivableArea() {
        return totalLivableArea;
    }
    
    public String getZipCode() {
        return zipCode;
    }
    


    
    @Override
    public String toString() {
        return "Property{" +
                "zipCode='" + zipCode + '\'' +
                ", marketValue=" + marketValue +
                ", totalLivableArea=" + totalLivableArea +
                '}';
    }
}

