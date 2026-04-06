package com.datastructure.ListImp;

public class LinkedListImp {
	
	int size = 0;
	Node first;
	Node last;
	
	class Node{
		int data;
		Node next;
		Node prev;
		public Node(Node prev, int data, Node next) {
			this.data = data;
			this.next = next;
			this.prev = prev;
		}
	}
	
	public void add(int data) {
		Node l = last;
		Node newNode = new Node(l, data, null);
		last = newNode;
		if(l == null) {
			first = newNode;
		} else {
			l.next = newNode;
		}
		size++;
	}
	
	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("[");
		Node data = first;
		for (int i=0;i<size;i++) {
			sb.append(data.data+",");
			data = data.next;
		}
		String s = sb.subSequence(0, sb.length()-1).toString();
		return s+"]";
	}

}
