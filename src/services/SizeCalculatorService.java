package services;

public class SizeCalculatorService {

    public String calculateUpperSize(double bust, double shoulder) {
        String size = null;

        if (bust < 90 && shoulder < 40) {
            size = "S";
        } else if (bust < 98 && shoulder < 44) {
            size = "M";
        } else if (bust < 108 && shoulder < 48) {
            size = "L";
        } else {
            size = "XL";
        }

        return size;
    }

    public String calculateLowerSize(double waist, double hip) {
        String size;

        if (hip < 95 && waist < 70) {
            size = "S";
        } else if (hip < 102 && waist < 78) {
            size = "M";
        } else if (hip < 112 && waist < 88) {
            size = "L";
        } else {
            size = "XL";
        }

        return size;
    }
}
