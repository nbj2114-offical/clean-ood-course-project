package processing;

import common.PopulationInsert;

import java.util.Map;

public class TotalPopZipCodesProcessor {

    private Map<String, PopulationInsert> populationInsertMap;
    public TotalPopZipCodesProcessor(Map<String, PopulationInsert> populationInsertMap){
        this.populationInsertMap = populationInsertMap;
    }
    public int getTotalPopulation(){
        return populationInsertMap.values()
                .stream()
                .map(p -> p.getPopulation())
                .reduce(0, (result, val) -> result + val);
    }

}
