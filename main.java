import java.util.Arrays;

class DataSet {
    private double[] data;
    private int DataSize;
    private double sum;

    public DataSet() {
        data = new double[100];
        DataSize = 0;
        sum = 0;
    }

    public void add(double value) {
        if (DataSize == data.length) {
            System.out.println("DataSet is full.");
            return;
        }
        data[DataSize] = value;
        DataSize++;
        sum+=value;
    }
    
    public double getAverage() {
        return (DataSize == 0 ? 0 : sum/ DataSize);
    }

    public double getStandardDeviation() {
        if (DataSize == 0) return 0;

        double mean = getAverage();
        double sumofsquares = 0.0;

        for(int i = 0 ; i < DataSize ; i++) {
            double diff = data[i] - mean;
            sumofsquares += diff * diff;
        }
        
        return Math.sqrt(sumofsquares/ DataSize);
    }

    public static double calculateAverage(DataSet[] dataSets) {
        double total = 0.0;
        for (DataSet ds : dataSets) {
            total += ds.getAverage();
        }
        return total / dataSets.length;
    }

    @Override
    public String toString() {
        return "DataSet{" + "data=" + Arrays.toString(data) + ", DataSize=" + DataSize + ", sum=" + sum + '}';
    }
}

public class main {
    public static void main(String[] args) {

    DataSet dataset = new DataSet();
    dataset.add(10.0);
    dataset.add(3.7);
    dataset.add(9.6);
    System.out.println("The Standard Deviation: " + dataset.getStandardDeviation());

    DataSet d1 = new DataSet();
    d1.add(20.0);
    d1.add(30.0);
    d1.add(40.0);

    DataSet d2 = new DataSet();
    d2.add(10.0);
    d2.add(20.0);
    d2.add(30.0);

    DataSet d3 = new DataSet();
    d3.add(50.0);
    d3.add(60.0);
    d3.add(70.0);

    DataSet[] datasets = {d1, d2, d3};
    System.out.println("Average of averages: " + DataSet.calculateAverage(datasets));
        
    }
}
    