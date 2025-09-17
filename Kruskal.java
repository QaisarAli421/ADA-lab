import java.util.Scanner;

public class  kruskal{
    static class DisjointSet{
        int[] u;
        int n;

        public DisjointSet(int n) {
            this.n = n;
            this.u = new int[n];
            for(int i=0;i<n;i++){
                u[i]=i;
            }
        }

        public DisjointSet(DisjointSet s) {
            this.n = s.n;
            this.u = new int[n];
            for(int i=0;i<n;i++){
                u[i]=s.u[i];
            }
        }
        public int find(int i){
            int j=i;
            while(u[i]!=j){
                j=u[i];
            }
            return j;
        }
        public void merge(int i, int j){
            if(i<j){
                u[j]=i;
            }
            else{
                u[i]=j;
            }
        }
        public boolean isEqual(int i, int j){
            return i==j;
        }
        public String toString(){
            String s = "u =[";
            for(int i=0;i<n-1;i++){
                s = s+u[i] + " , ";
            }
            s=s+u[n-1] + "]";
            return s;
        }  
    }
    static class Edge{
        int s,d,w;
        public void read(){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter an edge in (source, desitination, weight)");
            this.s = sc.nextInt();
            this.d = sc.nextInt();
            this.w = sc.nextInt();
        }
        public String toString(){
            String s = "( " + this.s + " , " +this.d+ ") = " + this.w;
            return s;
        }
    }
    public static int getWeight(Edge e[]){
        int w=0;
        for(int i=0;i<e.length;i++){
            w+=e[i].w;
        }
        return w;
    }
     //kruskal's algo to find minimum spanning tree
    public static int kruskal(Edge e[], int n){
        int m = e.length;
        Edge[] F = new Edge[n-1];
        DisjointSet ds = new DisjointSet(n);
        int k =0;
        for(int i=0;i<m;i++){
            Edge edge = e[i];
            int s = edge.s;
            int d = edge.d;
            int p = ds.find(s);
            int q = ds.find(d);
            if(p!=q){
                F[k++] = edge;
                ds.merge(p, q);
            }
        }
        System.out.println("Edges of minimum spanning tree ");
        print(F);
        return getWeight(F);
    }
    public static void read(Edge E[]){
        System.out.println("Enter " +E.length + " edges in non-decreasing order of their weights");
        for(int i=0;i<E.length;i++){
            E[i].read();
        }
    }
    public static void print(Edge E[]){
        System.out.println("E =[");
        for(int i=0;i<E.length-1;i++){
            System.out.println(E[i]+ " , ");
        }
        System.out.println(E[E.length-1]+ "]\n");
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("How many vertices? ");
        int n = in.nextInt();
        System.out.println("How many edges? ");
        int m = in.nextInt();
        Edge E[] = new Edge[m];
        for(int i=0;i<E.length;i++){
            E[i] = new Edge();
        }
        read(E);
        print(E);
        int w = kruskal(E,n);
        System.out.println("Total weight of the spanning tree +" +w);
    }
}
