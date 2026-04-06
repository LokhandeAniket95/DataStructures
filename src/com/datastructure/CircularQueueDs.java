package com.datastructure;

public class CircularQueueDs {
	/**
	Circular Queue works by the process of circular increment i.e.
	when we try to increment the pointer and we reach the end of the queue, we start from the beginning of the queue.

	Here, the circular increment is performed by modulo division with the queue size. That is,
	if REAR + 1 == 5 (overflow!), REAR = (REAR + 1)%5 = 0 (start of queue)

	The circular queue work as follows:
		1.two pointers FRONT and REAR
		2.FRONT track the first element of the queue
		3.REAR track the last elements of the queue
		4.initially, set value of FRONT and REAR to -1
	1. Enqueue Operation
		1.check if the queue is full
		2.for the first element, set value of FRONT to 0
		3.circularly increase the REAR index by 1 (i.e. if the rear reaches the end, next it would be at the start of the queue)
		4.add the new element in the position pointed to by REAR
	2. Dequeue Operation
		1.check if the queue is empty
		2.return the value pointed by FRONT
		3.circularly increase the FRONT index by 1
		4.for the last element, reset the values of FRONT and REAR to -1


	However, the check for full queue has a new additional case:

		Case 1: FRONT = 0 && REAR == SIZE - 1
		Case 2: FRONT = REAR + 1
	The second case happens when REAR starts from 0 due to circular increment and when its value is just 1 less than FRONT,
	the queue is full.

	 **/

	int SIZE = 5; // Size of Circular Queue
	int front, rear;
	int items[] = new int[SIZE];

	CircularQueueDs() {
		front = -1;
		rear = -1;
	}

	// Check if the queue is full
	boolean isFull() {
		if (front == 0 && rear == SIZE - 1) {
			return true;
		}
		if (front == rear + 1) {
			return true;
		}
		return false;
	}

	// Check if the queue is empty
	boolean isEmpty() {
		if (front == -1)
			return true;
		else
			return false;
	}

	// Adding an element
	void enQueue(int element) {
		if (isFull()) {
			System.out.println("Queue is full");
		} else {
			if (front == -1)
				front = 0;
			rear = (rear + 1) % SIZE;
			items[rear] = element;
			System.out.println("Inserted " + element);
		}
	}

	// Removing an element
	int deQueue() {
		int element;
		if (isEmpty()) {
			System.out.println("Queue is empty");
			return (-1);
		} else {
			element = items[front];
			if (front == rear) {
				front = -1;
				rear = -1;
			} /* Q has only one element, so we reset the queue after deleting it. */
			else {
				front = (front + 1) % SIZE;
			}
			return (element);
		}
	}

	void display() {
		/* Function to display status of Circular Queue */
		int i;
		if (isEmpty()) {
			System.out.println("Empty Queue");
		} else {
			System.out.println("Front -> " + front);
			System.out.println("Items -> ");
			for (i = front; i != rear; i = (i + 1) % SIZE)
				System.out.print(items[i] + " ");
			System.out.println(items[i]);
			System.out.println("Rear -> " + rear);
		}
	}

	public static void main(String[] args) {
		CircularQueueDs q = new CircularQueueDs();

		// Fails because front = -1
		q.deQueue();

		q.enQueue(1);
		q.enQueue(2);
		q.enQueue(3);
		q.enQueue(4);
		q.enQueue(5);

		// Fails to enqueue because front == 0 && rear == SIZE - 1
		q.enQueue(6);

		q.display();

		int elem = q.deQueue();

		if (elem != -1) {
			System.out.println("Deleted Element is " + elem);
		}
		q.display();

		q.enQueue(7);

		q.display();

		// Fails to enqueue because front == rear + 1
		q.enQueue(8);
	}

}
