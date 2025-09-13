import java.util.*;

public class WeatherSystemAssignment {

    // Weather Record ADT
    static class WeatherRecord {
        private String date;
        private String city;
        private double temperature;

        public WeatherRecord(String date, String city, double temperature) {
            this.date = date;
            this.city = city;
            this.temperature = temperature;
        }

        public String getDate() { return date; }
        public String getCity() { return city; }
        public double getTemperature() { return temperature; }
    }

    // Data Storage Class
    static class WeatherDataStorage {
        private String[] years;
        private String[] cities;
        private Double[][] data; // Use Double for possible null (sparse data)

        public WeatherDataStorage(String[] years, String[] cities) {
            this.years = years;
            this.cities = cities;
            data = new Double[years.length][cities.length];
            for(int i = 0; i < years.length; i++)
                Arrays.fill(data[i], null); // null - sentinel value
        }

        // Insert temperature for city/year
        public void insert(String year, String city, double temperature) {
            int i = indexOf(year, years);
            int j = indexOf(city, cities);
            if(i >= 0 && j >= 0) data[i][j] = temperature;
        }

        // Delete temperature for city/year
        public void delete(String year, String city) {
            int i = indexOf(year, years);
            int j = indexOf(city, cities);
            if(i >= 0 && j >= 0) data[i][j] = null;
        }

        // Retrieve temperature for city/year
        public Double retrieve(String year, String city) {
            int i = indexOf(year, years);
            int j = indexOf(city, cities);
            if(i >= 0 && j >= 0) return data[i][j];
            return null;
        }

        // Populate 2D array from WeatherRecord list
        public void populateArray(List<WeatherRecord> records) {
            for(WeatherRecord r : records) {
                String[] split = r.getDate().split("/");
                String yr = split[7];
                insert(yr, r.getCity(), r.getTemperature());
            }
        }

        // Row-major access: print all entries row-wise
        public void rowMajorAccess() {
            System.out.println("Row-major Order:");
            for(int i = 0; i < data.length; i++)
                for(int j = 0; j < data.length; j++)
                    System.out.println("Year: " + years[i] + ", City: " + cities[j] + ", Temp: " + data[i][j]);
        }

        // Column-major access: print all entries column-wise
        public void columnMajorAccess() {
            System.out.println("Column-major Order:");
            for(int j = 0; j < data.length; j++)
                for(int i = 0; i < data.length; i++)
                    System.out.println("Year: " + years[i] + ", City: " + cities[j] + ", Temp: " + data[i][j]);
        }

        // Handle sparse data: return Map with only non-null records
        public Map<String, Double> handleSparseData() {
            Map<String, Double> map = new HashMap<>();
            for(int i = 0; i < data.length; i++)
                for(int j = 0; j < data.length; j++)
                    if(data[i][j] != null)
                        map.put(years[i] + "-" + cities[j], data[i][j]);
            return map;
        }

        // Complexity analysis for main operations
        public String analyzeComplexity(String op) {
            if(op.equalsIgnoreCase("insert") || op.equalsIgnoreCase("delete") || op.equalsIgnoreCase("retrieve"))
                return "Time: O(1), Space: O(n*m)";
            else if(op.equalsIgnoreCase("rowMajorAccess") || op.equalsIgnoreCase("columnMajorAccess"))
                return "Time: O(n*m), Space: O(n*m)";
            else if(op.equalsIgnoreCase("handleSparseData"))
                return "Time: O(n*m), Space: O(k) where k = number of non-sparse records";
            return "Not defined";
        }

        // Utility for array index lookup
        private int indexOf(String key, String[] arr) {
            for(int i = 0; i < arr.length; i++)
                if(arr[i].equalsIgnoreCase(key)) return i;
            return -1;
        }
    }

    // Demo Main
    public static void main(String[] args) {
        String[] years = {"2024", "2025"};
        String[] cities = {"Chandigarh", "Amritsar", "Ludhiana"};

        List<WeatherRecord> records = new ArrayList<>();
        records.add(new WeatherRecord("01/09/2024", "Chandigarh", 34.2));
        records.add(new WeatherRecord("01/09/2024", "Amritsar", 33.1));
        records.add(new WeatherRecord("01/09/2024", "Ludhiana", 32.5));
        records.add(new WeatherRecord("01/09/2025", "Amritsar", 31.6));

        WeatherDataStorage db = new WeatherDataStorage(years, cities);
        db.populateArray(records);

        // Demonstrate all required operations
        db.rowMajorAccess();
        db.columnMajorAccess();

        System.out.println("Retrieve Chandigarh 2024: " + db.retrieve("2024", "Chandigarh"));
        db.delete("2024", "Chandigarh");
        System.out.println("After delete Chandigarh 2024: " + db.retrieve("2024", "Chandigarh"));

        System.out.println("Sparse Records: " + db.handleSparseData());

        System.out.println("Complexity insert: " + db.analyzeComplexity("insert"));
        System.out.println("Complexity rowMajorAccess: " + db.analyzeComplexity("rowMajorAccess"));
        System.out.println("Complexity handleSparseData: " + db.analyzeComplexity("handleSparseData"));
    }
}