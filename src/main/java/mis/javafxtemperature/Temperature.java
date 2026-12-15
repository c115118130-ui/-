
package mis.javafxtemperature;

public class Temperature {
    private double celsius;

    public void setCelsius(double c) {
        this.celsius = c;
    }

    public double toFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public String suggest() {
        if (celsius < 15) {
            return "冷";
        } else if (celsius <= 27) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}


