package sortCollection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import broken.InterfaceMerge;
import broken.MergeSelective;

public class HelloSort {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		System.out.println("hello sort.");
		HelloSort hs = new HelloSort();
		//int errorCount =0;
			ArrayList<Integer> myList = hs.getInstanceRandomList(100);
			System.out.print("before sorting: ");
			hs.viewList(myList);
			InterfaceSortAlgorism isa = new BucketSort();
			ArrayList<Integer> resultList = isa.sort(myList);
			
			System.out.print("after sorting: ");
			hs.viewList(resultList);
			//HeapTest heapTest = new HeapTest();
			//errorCount+=heapTest.test(resultList);
		//System.out.println("errorCount = : "+errorCount);
	}
	
	/**ArrayListのメソッドである、.set(int i,E value)についての仕様を確かめたい。
	 * 戻り値がEだ。*/
	public void testMethodSetOfArrayList() {
		ArrayList<Integer> testList = new HelloSort().getInstanceRandomList(8);
		System.out.println("before:");
		new HelloSort().viewList(testList);
		Integer returnee = testList.set(4, testList.get(5));
		System.out.println("after:");
		new HelloSort().viewList(testList);
		System.out.println("returnee: "+returnee);
		/*
		 * before:
		 * 9,19,78,35,18,89,85,51
		 * after:
		 * 9,19,78,35,89,89,85,51
		 * returnee: 18
		 * となる。
		 * */
	}
	
	
	/**２つのArrayListに要素を振り分ける*/
	public void giveOutTest(List<Integer> list) {
		ArrayList<Integer> leftList = new ArrayList<>();
		ArrayList<Integer> rightList = new ArrayList<>();
		boolean direction = true;
		Iterator<Integer> it = list.iterator();
		while(it.hasNext()) {
			Integer value = it.next();
			if(direction) {
				leftList.add(value);
				direction = false;
			}else {
				rightList.add(value);
				direction = true;
			}
		}
		System.out.println("leftList: ");
		this.viewList(leftList);
		System.out.println("rightList: ");
		this.viewList(rightList);
		
	}
	
	public ArrayList<Integer> getInstanceRandomList(int length){
		ArrayList<Integer> sampleList = new ArrayList<Integer>();
		Random random = new Random();
		for(int i=0;i<length;i++) {
			sampleList.add(random.nextInt(100)+1);
		}
		return new ArrayList<>(sampleList);
	}
	public void viewList(List<Integer> list) {
		Iterator<Integer> iterator = list.iterator();
		while(iterator.hasNext()) {
			System.out.print(iterator.next());
			System.out.print(",");
		}
		System.out.println();
	}
	public void mergeTest() {
		InterfaceMerge im = new MergeSelective();
		ArrayList<Integer> left = new ArrayList<>();
		ArrayList<Integer> right = new ArrayList<>();
		Random random = new Random();
		//int answer = random.nextInt(100) + 1;
		int memoLeft=0;
		int memoRight=0;
		for(int i=0;i<20;i++) {
			memoLeft +=random.nextInt(100);
			memoRight +=random.nextInt(100);
			left.add(memoLeft);
			right.add(memoRight);
		}		
		System.out.print("Left list :");
		Iterator<Integer> iteratorLeft = left.iterator();
		while(iteratorLeft.hasNext()) {
			System.out.print(iteratorLeft.next());
			System.out.print(",");
		}
		System.out.println();
		
		System.out.print("Right List :");
		Iterator<Integer> iteratorRight = right.iterator();
		while(iteratorRight.hasNext()) {
			System.out.print(iteratorRight.next());
			System.out.print(",");
		}
		
		System.out.println();
		System.out.print("List after merged :");
		ArrayList<Integer> mergedList = im.merge(left, right);
		Iterator<Integer> IteratorMerged = mergedList.iterator();
		while(IteratorMerged.hasNext()) {
			System.out.print(IteratorMerged.next());
			System.out.print(",");
		}
	}

}
