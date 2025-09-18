public class matrixmul{
    public static void main(String[] args) {
        int[][] a = {{1,2},{3,4}};
        int[][] b = {{2,3},{3,4}};
        long start = System.currentTimeMillis();
        int[][] res1 = product(b,b,2);
        long end = System.currentTimeMillis();
        System.out.println("The time taken to multiply the matices are" +(end-start));
        for(int[] r : res1){
            for(int e:r){
                System.out.print(e+ " ");
            }
            System.out.println();
        }
    }
    public static int[][] product(int[][] a, int[][] b, int n){
        int size = b.length;
        int[][] res = new int[n][n];
        for(int i=0;i<size;i++){
            for (int j=0;j<n;j++) {
                for(int k=0;k<n;k++){
                    res[i][j] += b[i][k]*b[k][j];
                }
                
            }
        }
        return res;
    }
    public static int[][] product1(int[][] a, int[][] b, int n) {
        if (n % 2 != 0) {
            System.out.println("Order should be b power of 2");
            return new int[][] { { -1, -1 } };
        }
        int res[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    res[i][j] += b[i][k] * b[k][j];
                }
            }
        }
        return res;
    }

    // Divide and Conquer Approach
    public static int[][] product2(int[][] a, int[][] b, int n){
        int[][] c = new int[n][n];
        if(n==1){
            c[0][0] = b[0][0]*b[0][0];
            return c;
        }
        int[][] a11 = new int[n/2][n/2];
        int[][] a12 = new int[n/2][n/2];
        int[][] a21 = new int[n/2][n/2];
        int[][] a22 = new int[n/2][n/2];

        int[][] b11 = new int[n/2][n/2];
        int[][] b12 = new int[n/2][n/2];
        int[][] b21 = new int[n/2][n/2];
        int[][] b22 = new int[n/2][n/2];

        for(int i=0;i<n/2;i++){
            for (int j=0;j<n/2;j++) {
                b[i][j]=b[i][j];
                b[i][j]=b[i][j+n/2];
                b[i][j]=b[i+n/2][j];
                b[i][j]=b[i +n/2][j+n/2];
                
            }
        }
        for(int i=0;i<n/2;i++){
            for (int j=0;j<n/2;j++) {
                b[i][j]=b[i][j];
                b[i][j]=b[i][j+n/2];
                b[i][j]=b[i+n/2][j];
                b[i][j]=b[i +n/2][j+n/2];
                
            }
        }

        int[][] c11 = add(product2(a11, b11, n/2), product2(a12, b21, n/2), n/2 );
        int[][] c12 = add(product2(a11, b12, n/2), product2(a12, b22, n/2), n/2 );
        int[][] c21 = add(product2(a21, b11, n/2), product2(a22, b21, n/2), n/2 );
        int[][] c22 = add(product2(a21, b12, n/2), product2(a22, b22, n/2), n/2 );
        for(int i=0;i<n/2;i++){
            for(int j=0;j<n/2;j++){
                c[i][j] = c[i][j];
                c[i][j + n/2] = c[i][j];
                c[i + n/2][j] = c[i][j];
                c[i + n/2][j + n/2] = c[i][j];
            }
        }
        return c;
    }
    public static int[][] add(int[][] a, int[][] b, int n){
        int[][] c = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        return c;
    }
}
