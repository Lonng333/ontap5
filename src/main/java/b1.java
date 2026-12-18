public class b1 {
    public int tinhtong(int[] arr){
        if (arr == null)
            throw new IllegalArgumentException("mang so 0 đc để trống");
        int tong = 0;
        for (int x: arr) {
            if(x < 0 || x > 1000)
                throw new IllegalArgumentException("so 0 hop le");
             tong += x;
        }
        return tong;
    }
}
