public class BubbleSort {
    public static int[] swap(int[]z, int x) {//swaps the integers in the inputed location
        int b=z[x];
        z[x]=z[x+1];
        z[x+1]=b;
        return z;
    }
    public static void main (String[] args) {
        System.out.println("start test");
        int[]z=new int[5];//creates an array 'z'. This program can handle arrays of any length theoretically
        z[0] = 3;
        z[1] = 4;
        z[2] = 1;
        z[3] = 5;
        z[4] = 2;        
        for (int c = 0; c<1;) {
            c++;//increments the loop
            for (int y=0; y<=(z.length-2); y++){//lists locations in z
                if(z[y]>z[y+1]) {//checks for a swap
                    int x = y;
                    c = 0;//resets the loop
                    z = swap(z , x);//calls function with z and x
                }
            }
        }
        for (int y=1; y<=5; y++){//prints z
            int a=z[y-1];
            System.out.println(a);
        }
        System.out.println("end test");
        //I decided just for fun to copy the code but with a randomized array
        System.out.println("start random");
        z[0] = (int)(Math.random()*4);
        z[1] = (int)(Math.random()*4);
        z[2] = (int)(Math.random()*4);
        z[3] = (int)(Math.random()*4);
        z[4] = (int)(Math.random()*4);
        for (int c = 0; c<1;) {
            c++;//increments the loop
            for (int y=0; y<=(z.length-2); y++){//lists locations in z
                if(z[y]>z[y+1]) {//checks for a swap
                    int x = y;
                    c = 0;//resets the loop
                    z = swap(z , x);//calls function with z and x
                }
            }
        }
        for (int y=1; y<=5; y++){//prints z
            int a=z[y-1];
            System.out.println(a);
        }
        System.out.println("end random");
    }
}