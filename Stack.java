/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoopp;

/**
 *
 * @author hp
 */
public class Stack {
    int []arr;
    int top;
    int size;

    public Stack(int size) {
        this.size=size;
        arr=new int [size];
        this.top=-1;
    }
    
    boolean isFull(){
        return top==size;
    }
    boolean isEmpty(){
        return top==-1;
    }
    public void push(int data){
        if(isFull()){
            System.out.println("Stack is full");
            return;
        }else{
            arr[++top]=data;
        }    
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }else{
            int popped=arr[--top];
            return popped;
        }
    }
    public void display(){
        if(isEmpty()) System.out.println("Stack is Empty");
        for(int i=0;i<=top;i++){
            System.out.print(arr[i]+" ");
        }
    }
   
    
    public void peak(){
        System.out.println(arr[top]);
    }
    public int sizeOfStack(){
        return top+1;
    }
    public void clear(){
        top=-1;
        System.out.println("Stack is clear!!");
    }
    public boolean contains(int element){
        boolean state=false;
        for(int ar:arr){
            if(ar==element){
                state=true;
            }
        }
        return state;
    }
    public int search(int element){
        for (int i = top; i >= 0; i--) {
            if(arr[i]==element){
                return top-i+1;
            }
        }
        return -1;
    }
    public int getMin(){
        int min=arr[0];
        for (int i = 1; i <= top; i++) {
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    public int getMax(){
        int max=arr[0];
        for (int i = 1; i <= top; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public void reverse(){
        for (int i = 0; i <= top/2; i++) {
            int  temp =arr[i];     
            arr[i]=arr[top-i];    
            arr[top-i]=temp;
        }
    }
}
