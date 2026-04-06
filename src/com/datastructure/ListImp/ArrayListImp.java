package com.datastructure.ListImp;

public class ArrayListImp {
	
	int[] arr;
	int capactity = 10;
	int head = -1;
	
	public ArrayListImp() {
		arr = new int[capactity];
	}
	
	public ArrayListImp(int capactity) {
		this.capactity = capactity;
		arr = new int[capactity];
	}
	
	public boolean isEmpty() {
		return head == -1;
	}
	
	public boolean isFull() {
		return head == capactity-1;
	}
	
	public void add(int data) {
		if(isFull()) {
			grow();
		}
		arr[++head] = data;
	}
	
	public void add(int index, int data) {
		if(isFull()) {
			grow();
		}
		int temp = 0;
		for(int i=head;i>=index;i--){
			temp = arr[i];
			arr[i+1] = temp;
		}
		arr[index] = data;
		head++;
	}
	
	public int get(int index) {
		if(isEmpty()) {
			throw new NullPointerException("List is Empty");
		}
		return arr[index];
	}
	
	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("[");
		for (int i=0;i<=head;i++) {
			sb.append(arr[i]+",");
		}
		String s = sb.subSequence(0, sb.length()-1).toString();
		return s+"]";
	}

	public void grow() {
		System.out.println("Array size increase");
		capactity = (capactity*2)-1;
		copy();
	}
	
	public void remove() {
		remove(0);
	}
	
	public void remove(int index) {
		checkIndex(index);
		for(int i=index;i<=head-1;i++){
			arr[i] = arr[i+1];
		}
		head--;
	}
	
	public void checkIndex(int index) {
		if(index > head) {
			throw new IndexOutOfBoundsException();
		}
	}
	
	public void copy() {
		int[] newArray = new int[capactity];
		int num = 0;
		for(int i :arr) {
			newArray[num++] = i;
		}
		arr = newArray;
	}

}
