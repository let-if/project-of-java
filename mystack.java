class node{
    int data;
    node next;
    node(int x){
    data=x;
    next=null;
    }
}
public class mystack {
node top;
mystack(){
    top=null;
}
void push(int x){
    node temp=new node(x);
    temp.next=top;
    top=temp;
    System.out.println("it pushed");
}
int pop(){
    if(top==null){
        System.out.println("stack is underflow");
        return -1;
    }
    node temp=top;
    top=top.next;
    int val=temp.data;
    temp=null;
    return val;
}
public static void main(String[] args) {
    mystack st=new mystack();
    st.push(5);
     st.push(4);
     System.out.println("stack elemtes are "+ st.pop());
}
    
} 