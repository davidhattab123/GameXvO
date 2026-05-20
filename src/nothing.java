import javax.swing.plaf.TableHeaderUI;
import java.lang.reflect.Array;
import java.util.Arrays;

public class nothing {
    public  static  void main (String [] args){
        int [] array = new int[]{ 2 , 10 ,12 ,3 ,7 ,4 ,1};
        int num = 9;
        System.out.println("The index is " +putInPlace(array,9));
        moveToFront(array ,4);
    }
    public static int putInPlace( int [] q , int num){
        int biggerThanNum = 0;
        for (int i = 0; i <q.length ; i++) {
            if(num < q[i])
                biggerThanNum ++;
        }
        return  q.length -biggerThanNum +1;
    }
    public  static  void moveToFront ( int [] q , int k){
        int [] newArray =new int[q.length];
        for (int i = 0,j=0,w =0; i <q.length ; i++) {
            if (i < k){
                newArray[q.length-k+j]= q[i];
                j++;
            }
            else{
                newArray[w] =q[i];
                w++;
            }
        }
        System.out.println(Arrays.toString(newArray));

    }
    }
