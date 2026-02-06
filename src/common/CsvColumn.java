package common;

public enum CsvColumn {
    MARKET_VALUE("market_value"),
    TOTAL_LIVABLE_AREA("total_livable_area"),
    ZIP_CODE("zip_code");
    
    private final String columnName;
    
    CsvColumn(String columnName) {
        this.columnName = columnName;
    }
    
    public String getColumnName() {
        return columnName;
    }
}

