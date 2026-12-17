public class b1 {
    public int tinthtong(int[] arr){
        if(arr== null || arr.length == 0){
           throw  new IllegalArgumentException("mang 0 hop le");
        }
        int tong = 0;
        for (int x:arr) {
            if(x < 1 || x > 1000 ){
                throw  new IllegalArgumentException("mang 0 hop le");
            }
            tong+= x;
        }
        return tong;
    }
}
