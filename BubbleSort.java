package sortCollection;

import java.util.ArrayList;
import java.util.List;
/**バブルソートです。昇順に並べ替えます。*/
public class BubbleSort implements InterfaceSortAlgorism {

	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		ArrayList<Integer> myList = new ArrayList<>(list);
		for(int i=myList.size()-1;i>0;i--) {
			for(int j=myList.size()-1;j>myList.size()-i-1;j--) {
				if(myList.get(j-1)>myList.get(j)) {
					//System.out.print("["+(j-1) +"]の要素と["+ j + "]の要素の入れ替え: ");
					//ArrayListのsetメソッドには戻り値があります。
					//setメソッドによって上書き消去された値が帰ってくる。
					//その戻り値を引数として用いています。
					myList.set(j, (myList.set(j-1, myList.get(j))));
				}
			}
		}
		
		return new ArrayList<>(myList);
	}
	
}
