/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedlist;
// co 3 loai LinkedList
//1. SinglyLinkedList
//2. DoublyLinkedList
//3.CricularLinkedList

public class SinglyLinkedList {
    
    ListNode head;
    ListNode tail;
    
    int size;
    
    public SinglyLinkedList(){
        head = tail = null;
        size = 0;
    }
    
    
    
    public void addFirst(int data){
        ListNode newNode = new ListNode(data);
        

        //TH1: LL null
        if(head==null){
            head = tail = newNode;
        } else{
            newNode.next = head;
            head = newNode;
        }
        size++; 
         
     }
    
    public void addLast(int data){
        ListNode newNode = new ListNode(data);
        
        if(tail==null){
            head=tail= newNode;
        } else {
            tail.next=newNode;
            tail = newNode;
        }
        size++;
        
    }
    
}
    

