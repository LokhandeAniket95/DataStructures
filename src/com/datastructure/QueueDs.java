package com.datastructure;

public class QueueDs {

	/**
	Working of Queue
	Queue operations work as follows:
		1.two pointers FRONT and REAR
		2.FRONT track the first element of the queue
		3.REAR track the last element of the queue
		4.initially, set value of FRONT and REAR to -1

	Enqueue Operation
		1.check if the queue is full
		2.for the first element, set the value of FRONT to 0
		3.increase the REAR index by 1
		4.add the new element in the position pointed to by REAR
	Dequeue Operation
		1.check if the queue is empty
		2.return the value pointed by FRONT
		3.increase the FRONT index by 1
		4.for the last element, reset the values of FRONT and REAR to -1
	 **/

	int SIZE = 5;
	int items[] = new int[SIZE];
	int front, rear;

	QueueDs() {
		front = -1;
		rear = -1;
	}

	boolean isFull() {
		if (front == 0 && rear == SIZE - 1) {
			return true;
		}
		return false;
	}

	boolean isEmpty() {
		if (front == -1)
			return true;
		else
			return false;
	}

	void enQueue(int element) {
		if (isFull()) {
			System.out.println("Queue is full");
		} else {
			if (front == -1) {
				front = 0;
			}
			rear++;
			items[rear] = element;
			System.out.println("Inserted " + element);
		}
	}

	int deQueue() {
		int element;
		if (isEmpty()) {
			System.out.println("Queue is empty");
			return (-1);
		} else {
			element = items[front];
			if (front >= rear) {
				front = -1;
				rear = -1;
			} /* Q has only one element, so we reset the queue after deleting it. */
			else {
				front++;
			}
			System.out.println("Deleted -> " + element);
			return (element);
		}
	}

	void display() {
		/* Function to display elements of Queue */
		int i;
		if (isEmpty()) {
			System.out.println("Empty Queue");
		} else {
			System.out.println("\nFront index-> " + front);
			System.out.println("Items -> ");
			for (i = front; i <= rear; i++)
				System.out.print(items[i] + "  ");

			System.out.println("\nRear index-> " + rear);
		}
	}
	public static void main(String[] args) {
		QueueDs q = new QueueDs();

		// deQueue is not possible on empty queue
		q.deQueue();

		// enQueue 5 elements
		q.enQueue(1);
		q.enQueue(2);
		q.enQueue(3);
		q.enQueue(4);
		q.enQueue(5);

		// 6th element can't be added to because the queue is full
		q.enQueue(6);

		q.display();

		// deQueue removes element entered first i.e. 1
		q.deQueue();

		// Now we have just 4 elements
		q.display();
		
		//The complexity of enqueue and dequeue operations in a queue using an array is O(1). If you use pop(N) in python code,
		//then the complexity might be O(n) depending on the position of the item to be popped.
	}

}
