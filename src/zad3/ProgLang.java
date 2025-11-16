package zad3;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.function.Predicate;

public class ProgLang {

    private List<String[]> data;
    public ProgLang(String nazwaPliku){
        data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(nazwaPliku))){
            String line;
            while((line = br.readLine()) != null){
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] columns = line.split("\t");
                    data.add(columns);
                }
            }
        } catch (IOException E){
            throw new RuntimeException("Błąd przy wczytywaniu pliku: " + nazwaPliku);
        }
    }
    public List<String[]> getData(){
        return data;
    }
    public Map<String, List<String>> getLangsMap(){
        Map<String,List<String>> map = new LinkedHashMap<>();

        for(String[] row : data){
            if (row.length < 2){
                continue;
            }

            String lang = row[0];

            List<String> developers = new ArrayList<>();
            for (int i=1;i<row.length;i++){
                String developer = row[i];
                if(!developers.contains(developer)){
                    developers.add(developer);
                }
            }
            map.put(lang,developers);
        }
        return map;
    }

    public Map<String, List<String>> getProgsMap(){
        Map<String,List<String>> map = new LinkedHashMap<>();

        for(String[] row : data){
            if(row.length < 2){
                continue;
            }
            String lang = row[0];
            for (int i=1; i<row.length; i++){
                String developer = row[i];

                List<String> langs = map.computeIfAbsent(developer, k -> new ArrayList<>());
                if(!langs.contains(lang)) {
                    langs.add(lang);
                }
            }
        }
        return map;
    }



    public Map<String, List<String>> getLangsMapSortedByNumOfProgs() {
        Map<String, List<String>> map = getLangsMap();

        return sorted(map, new Comparator<Map.Entry<String, List<String>>>() {
            @Override
            public int compare(Map.Entry<String, List<String>> e1,
                               Map.Entry<String, List<String>> e2) {

                int sizeCompare = Integer.compare(e2.getValue().size(), e1.getValue().size());
                if (sizeCompare != 0) {
                    return sizeCompare;
                }
                return e1.getKey().compareTo(e2.getKey());
            }
        });
    }

    public Map<String,List<String>> getProgsMapSortedByNumOfLangs(){
        Map<String, List<String>> map = getProgsMap();

        return sorted(map, new Comparator<Map.Entry<String, List<String>>>() {
            @Override
            public int compare(Map.Entry<String, List<String>> o1, Map.Entry<String, List<String>> o2) {
                int knownLanguages = Integer.compare(o2.getValue().size(),o1.getValue().size());
                if (knownLanguages != 0){
                    return knownLanguages;
                }
                return o1.getKey().compareTo(o2.getKey());
            }
        });
    }

    public Map<String,List<String>> getProgsMapForNumOfLangsGreaterThan(int n) {
        Map<String, List<String>> map = getProgsMap();

        return filtered(map, new Predicate<Map.Entry<String, List<String>>>() {
            @Override
            public boolean test(Map.Entry<String, List<String>> entry) {
                return entry.getValue().size() > n;
            }
        });
    }
    public <K,V> Map <K,V> sorted(Map<K,V> map, Comparator<Map.Entry<K,V>> comparator){
        List<Map.Entry<K,V>> entries = new ArrayList<>(map.entrySet());
        entries.sort(comparator);

        Map<K,V> result = new LinkedHashMap<>();
        for (Map.Entry<K,V> entry : entries){
            result.put(entry.getKey(), entry.getValue());
        }
        return result;
    }

    public <K,V> Map<K,V> filtered(Map<K,V> map, Predicate<Map.Entry<K,V>> predicate){

        Map<K,V> result = new LinkedHashMap<>();
        for (Map.Entry<K,V> entry : map.entrySet()){
            if (predicate.test(entry)){
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }
}
