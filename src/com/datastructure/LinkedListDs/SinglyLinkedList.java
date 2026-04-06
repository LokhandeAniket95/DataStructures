package com.datastructure.LinkedListDs;

public class SinglyLinkedList {
	
	private ListNode head;
	
	private static class ListNode{
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	public void display() {
		ListNode current = head;
		while(current != null) {
			System.out.print(current.data+",");
			current = current.next;
		}
		System.out.print("null");
		System.out.println();
	}
	
	public int length() {
		if(head == null) {
			return 0;
		}
		int count = 0;
		ListNode current = head;
		while(current != null) {
			count++;
			current = current.next;
		}
		return count;
	}
	
	public void insert(int data) {
		ListNode ln = new ListNode(data);
		if(head == null) {
			head = ln;
		} else {
			ListNode current = head;
			while(current.next != null) {
				current = current.next;
			}
			current.next = ln;
		}
	}
	public void insertFirst(int data) {
		ListNode ln = new ListNode(data);
		if(head == null) {
			head = ln;
		} else {
			ln.next = head;
			head = ln;
		}
	}
	public void insertAt(int index,int data) {
		ListNode ln = new ListNode(data);
		if(head == null) {
			head = ln;
		} else {
			ListNode current = head;
			int count = 1;
			while(current.next != null) {
				current = current.next;
				count++;
				if(count == index) {
					ln.next = current.next;
					current.next = ln;
					break;
				}
			}
		}
	}
	
	public void deleteFirst() {
		if(head == null) {
			System.out.println("list is empty");
		} else {
			ListNode temp = head;
			head = head.next;
			temp.next = null;
		}
	}
	
	public void deleteLast() {
		if(head == null) {
			System.out.println("list is empty");
		} else {
			ListNode current = head;
			ListNode previous = null;
			while(current.next != null) {
				previous = current;
				current = current.next;
			}
			previous.next = null;
		}
	}
	public void deleteAt(int index) {
		if(head == null) {
			System.out.println("list is empty");
		} else {
			ListNode current = head;
			ListNode previous = null;
			int count = 0;
			while(current.next != null) {
				previous = current;
				current = current.next;
				count++;
				if(count == index) {
					previous.next = current.next;
					break;
				}
			}
		}
	}
	
	public boolean search(int data) {
		if(head == null) {
			System.out.println("list is empty");
		} else {
			ListNode current = head;
			while(current.next != null) {
				if(current.data == data) {
					return true;
				}
				current = current.next;
			}
		}
		return false;
	}
	
	public static void main(String[] args) {
		SinglyLinkedList sll = new SinglyLinkedList();
		sll.insert(10);
		sll.insert(20);
		sll.insert(30);
		sll.insert(40);
		sll.insert(40);
		sll.insert(41);
		sll.insert(42);
		sll.insert(43);
		sll.insert(44);
		sll.insertAt(3, 60);
		sll.display();
		System.out.println("add first");
		//insert first	
		sll.insertFirst(5);
		sll.display();
		//delete first
		sll.deleteFirst();
		System.out.println("after deleting first element");
		sll.display();
		sll.deleteLast();
		System.out.println("after deleting last element");
		sll.display();
		sll.deleteAt(3);
		System.out.println("after deleting at element");
		sll.display();
		System.out.println("lenght"+sll.length());
		System.out.println("number exist or not");
		System.out.println(sll.search(41));
	}

}
