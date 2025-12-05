
public class Hellow{

    private int[] arr;
    private int capacity;
    private int top;
    public Hellow(int cap){
        capacity=cap;
        arr=new int[capacity];
        top=-1;
    }
    public void push(int x){
        if(top==capacity-1){
            System.out.println("stack overflow");
            return;
        }
        arr[++top]=x;
    }
    public int pop(){
        if(top==-1){
            System.out.println("stack underflow");
            return -1;
        }
        return arr[top--];
    }
boolean isEmpty(){
    return top==-1;
  
}
    public static void main (String[] args){
       Hellow st=new Hellow(4);
       st.push(8);
        st.push(6);
         st.push(5);
         System.out.println("the stack elements are "+ st.pop());
    }
}
