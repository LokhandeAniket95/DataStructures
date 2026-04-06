package com.datastructure.LinkedListDs;

public class DoublyLinkedList {
	
	public LinkedNode head;
	public LinkedNode tail;
	public int length;
	
	
	
	public DoublyLinkedList() {
		this.head = null;
		this.tail = null;
		this.length = 0;
	}
	
	public boolean isEmpty() {
		return length ==0;
	}

	private static class LinkedNode{
		public int data;
		private LinkedNode previous;
		private LinkedNode next;
		
		
	public LinkedNode(int data) {
			this.data = data;
			this.previous = null;
			this.next = null;
		}

	}
	
	public void displayForward() {
		if(head == null) {
			System.out.println("list is empty");
		} else {
			LinkedNode ln = head;
			while(ln != null) {
				System.out.print(ln.data+",");
				ln = ln.next;
			}
			System.out.print("null");
		}
		System.out.println();
	}
	
	public void displayBackward() {
		if(head == null) {
			System.out.println("list is empty");
		} else {
			LinkedNode ln = tail;
			while(ln != null) {
				System.out.print(ln.data+",");
				ln = ln.previous;
			}
			System.out.print("null");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		DoublyLinkedList dll = new DoublyLinkedList();
		LinkedNode linkedNode1 = new LinkedNode(20);
		LinkedNode linkedNode2 = new LinkedNode(30);
		LinkedNode linkedNode3 = new LinkedNode(40);
		dll.head = linkedNode1;
		linkedNode1.next = linkedNode2;
		linkedNode2.previous = linkedNode1;
		linkedNode2.next = linkedNode3;
		linkedNode3.previous = linkedNode2;
		dll.tail = linkedNode3;
		dll.displayForward();
		dll.displayBackward();
	}

}
