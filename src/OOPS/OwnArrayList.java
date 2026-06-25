package OOPS;

class ArrayList{ // user defined data structure
    int[] arr = new int[10];
    int idx = 0;
    int size = 0;
    ArrayList(int capacity){
        arr = new int[capacity];
    }
    void add(int ele){
        if(idx == arr.length){ // arr is full
             capacityIncrease();
        }
         arr[idx++] = ele;
         size++;
    }
    void capacityIncrease(){
        int[] newArr = new int[arr.length*2];
        for( int i = 0; i < arr.length; i++){
            newArr[i] = arr[i];
        }
        arr = newArr;
    }
    int capacity(){
        return arr.length;
    }
    int get(int index){
        return arr[index];
    }
    void set(int index, int value){
        arr[index] = value;
    }
    void removeFromEnd(){
          idx--;
          size--;
    }
// Hw
    void remove(int index){
       int[] arr2 = new int[size--];
       int i = 0;
       int j = 0;
      while(j<arr2.length) {
          if (i == index) i++;
          arr2[j++] = arr[i++];
      }
       arr = arr2;
    }
    // Hw
    void insert(int index, int value){
        int[] arr2 = new int[++size];
        int j = 0;
       int i = 0;
       while(j<arr2.length){
            if(j == index){ arr2[j++] = value; i++;}
             else
                 arr2[j++] = arr[i++];
        }
        arr = arr2;
    }
    void display(){
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

}
public class OwnArrayList {
    static void main() {
        ArrayList arr = new ArrayList(10);
        System.out.println(arr.capacity());
        arr.add(10); arr.add(11); arr.add(12);
        System.out.println(arr.size);
        arr.display();
        System.out.println(arr.get(0));
        arr.add(40); arr.display();
        arr.insert(4,49); arr.display();
    }
}
