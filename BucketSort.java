package sortCollection;

import java.util.ArrayList;
import java.util.List;
/**バケツソート
 * 高速だがメモリ容量を贅沢に使う*/
public class BucketSort implements InterfaceSortAlgorism {
	private ArrayList<Integer> myList;
	public BucketSort() {
		;
	}
	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		this.myList = new ArrayList<>(list);
		
		//集計します。
		Integer maxValue=Integer.MIN_VALUE;
		for(int i : myList) {
			if(maxValue < i) {
				maxValue = i;
			}
		}
		int[] scoreBoard = new int[maxValue+1];
		
		for(int i : myList) {
			scoreBoard[i]++;
		}
		
		//回答作成の準備
		myList.clear();
		
		/*回答を作成します*/
		for(int i=0;i<scoreBoard.length;i++) {
			if(scoreBoard[i]>0) {
				for(int j=0;j<scoreBoard[i];j++) {
					myList.add(i);
				}
			}
		}
		
		return new ArrayList<>(myList);
	}

}
