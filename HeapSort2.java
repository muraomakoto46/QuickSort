package sortCollection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class HeapSort2 implements InterfaceSortAlgorism {
	private ArrayList<Integer> myList;
	public HeapSort2() {
		myList = new ArrayList<>();
	}
	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		//やっぱり、配列が１から始まればいいのにな。
		this.myList = new ArrayList<>(list);
		/*ArrayListのリストが０番地からではなくて、１番地から始まるようにしたい*/
		/*0番地にダミーを挿入。元あったものは全て右へ１つずらされている。*/
		myList.add(0, Integer.MIN_VALUE);
		
		LinkedList<Integer> linkedList = new LinkedList<>();
		//この線形の走査が無かったら、全然うまく動かない。
		do{
			for(int i = 1;i<myList.size();i++) {
				this.sortRecursive(myList, i);
			}
			linkedList.addFirst(myList.get(1));
			myList.remove(1);
		}while(myList.size()>1);
		
		return new ArrayList<>(linkedList);
	}
	
	private void sortRecursive(ArrayList<Integer> myList,int position) {
		//左の子
		if(this.hasLeftChild(myList, position)) {
			if(this.leftChildIsBiggerThanParent(myList, position)) {
				this.swap(myList, position, position*2);
				this.sortRecursive(myList, position*2);
			}
		}
		
		//右の子
		if(this.hasRightChild(myList, position)) {
			if(this.rightChildIsBiggerThanParent(myList, position)) {
				this.swap(myList, position, position*2+1);
				this.sortRecursive(myList, position*2+1);
			}
		}
		
		//親
		if(this.hasParent(myList, position)) {
			if(this.parentIsSmallerThanChild(myList, position)) {
				this.swap(myList, position/2, position);
				this.sortRecursive(myList, position/2);
			}
		}
		
	}
	
	/*左の子が親よりも大きい？のかどうかを判定する。
	 * 細かいメソッドをいくつも作って、それぞれの関数ごとにテストして、最後に繋げるんだ。
	 * そうすればバグりにくいよね。*/
	private boolean leftChildIsBiggerThanParent(ArrayList<Integer> list,int parentPosition) {
		boolean result = false;
		if(list.get(parentPosition*2)>list.get(parentPosition) ) {
			result = true;
		}
		return result;
	}
	
	/*右の子が親よりも大きい？のかどうかを判定する*/
	private boolean rightChildIsBiggerThanParent(ArrayList<Integer> list,int parentPosition) {
		boolean result = false;
		if(list.get(parentPosition*2 + 1)>list.get(parentPosition) ) {
			result = true;
		}
		return result;
	}
	
	/**子からみて、親が自分よりも小さいのか？どうかを判定する
	 * Javaでは、int型変数を２で割ったらこうなる。7/2 = 3.5ではなくて、3となる。
	 * 5/2 = 2.5ではなくて２となる。よって、余りや小数点を気にしないでそのまんま２で割るだけで、
	 * 親の所在地が判明する。*/
	private boolean parentIsSmallerThanChild(ArrayList<Integer> list,int position) {
		boolean result = false;
		if(list.get(position/2) < list.get(position)) {
			result = true;
		}
		return result;
	}
	
	/**とあるノードに親がいるのか*/
	private boolean hasParent(ArrayList<Integer> list,int position) {
		boolean result = false;
		if(position/2 >0) {
			result = true;
		}
		return result;
	}
	
	/**とあるノードが左の子を持っているのかどうか*/
	private boolean hasLeftChild(ArrayList<Integer> list,int position) {
		boolean result = false;
		if(position*2<list.size()) {
			result = true;
		}
		return result;
	}
	
	/**とあるノードが右の子を持っているのかどうか*/
	private boolean hasRightChild(ArrayList<Integer> list,int position) {
		boolean result = false;
		if(position*2 + 1 <list.size()) {
			result = true;
		}
		return result;
	}
	
	/**左の値と右の値を入れ替える。
	 * 
	 * バブルソートの場合の左右の値の入れ替え
	 * myList.set(j, (myList.set(j-1, myList.get(j))));
	 * */
	private void swap(ArrayList<Integer> list,int first,int second){
		list.set(first, list.set(second, list.get(first)));
	}
}
