package common;

public class PopulationInsert {
    private String zipCode;
    private int population;

    public PopulationInsert(String zipCode, int population){
        this.zipCode = zipCode;
        this.population = population;
    }
    public String getZipCode(){
        return zipCode;
    }
    public int getPopulation(){
        return population;
    }
}