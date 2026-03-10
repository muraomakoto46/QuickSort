package sortCollection;

import java.util.ArrayList;
import java.util.List;
/**選択ソート　Selection Sort*/
public class SelectionSort implements InterfaceSortAlgorism {

	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		ArrayList<Integer> myList = new ArrayList<>(list);
		
		for(int i=0;i<myList.size();i++) {
			//最小値を見つける。
			Integer candidate = myList.get(i);//値
			int position = i;//位置
			for(int j=i;j<myList.size();j++) {
				if(myList.get(position)>myList.get(j)) {
					candidate = myList.get(j);
					position = j;
				}else {
					;
				}
			}
			myList.remove(position);
			myList.add(i,candidate);
		}
		
		return new ArrayList<>(myList);
	}

}
