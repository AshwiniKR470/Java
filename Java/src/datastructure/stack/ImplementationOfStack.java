package datastructure.stack;
import java.util.Stack;
public class ImplementationOfStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> stack=new Stack<>();
		//Push Elements
		stack.push(10);
		stack.push(20);
		stack.push(30);
		//Display Stack
		System.out.println("Stack:"+stack);
		//Peek Operation
		System.out.println("Top Element:"+stack.peek());
		//Pop Operation
		System.out.println("Popped Element:"+stack.pop());
		//Display Stack
		System.out.println("Stack:"+stack);
		//Check Size
		System.out.println("Size:"+stack.size());
		//Check Empty
		System.out.println("Is Stack Empty?"+stack.isEmpty());
	}

}
