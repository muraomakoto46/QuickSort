package sortCollection;

import java.util.ArrayList;
import java.util.List;
/*挿入ソート　Insertion Sort*/
public class InsertionSort implements InterfaceSortAlgorism {

	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		ArrayList<Integer> myList = new ArrayList<Integer>(list);
		
		for(int i=1;i<myList.size();i++) {
			if(myList.get(i-1)>myList.get(i)) {
				int j=i;
				Integer temp = myList.get(i);
				do {
					myList.set(j, myList.get(j-1));
					j--;
				}while(j>0 && myList.get(j-1)>temp);
				myList.set(j, temp);
			}
			
		}
		
		return new ArrayList<>(myList);
	}

}
