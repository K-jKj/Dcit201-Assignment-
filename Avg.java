public class Avg {
    public double calculateClassAverage(double num1, double num2){
        return (double) (num1+num2)/2;
    }
    public double calculateClassAverage(double num1, double num2, double num3){
        return (double) (num1+num2+num3)/3;
    }
    public double calculateClassAverage(double [] scores){
        double total = 0;
        for(double score : scores){
            total+=score;
        }
        return (double) (total/scores.length);
    }
}
