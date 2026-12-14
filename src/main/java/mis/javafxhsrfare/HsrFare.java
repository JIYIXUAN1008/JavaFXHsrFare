package mis.javafxhsrfare;

public class HsrFare {

    // 4 個車站名稱
    private String[] stations = {"台北", "台中", "嘉義", "左營"};

    // 票價表：price[起點][終點]
    private int[][] price = {
        {0, 700, 1350, 1490},
        {700, 0, 650, 790},
        {1350, 650, 0, 140},
        {1490, 790, 140, 0}
    };

    private int fromIndex = 0;
    private int toIndex = 0;

    // 傳回車站陣列
    public String[] getStations() {
        return stations;
    }

    // 設定起點和終點在陣列裡的編號
    public void setTrip(int from, int to) {
        this.fromIndex = from;
        this.toIndex = to;
    }

    // 傳回一張票的票價（孩童票半價）
    public int getFare(boolean child) {
        int basePrice = price[fromIndex][toIndex];
        if (child) {
            return basePrice / 2;
        }
        return basePrice;
    }
}
