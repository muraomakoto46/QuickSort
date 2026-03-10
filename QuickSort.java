package sortCollection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**クイックソート*/
public class QuickSort implements InterfaceSortAlgorism {

	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		ArrayList<Integer> myList = new ArrayList<>(list);
		int median = myList.get(0);//中央値を決める。何でもいい。
		ArrayList<Integer> lowerList = new ArrayList<>();
		ArrayList<Integer> equivalentList = new ArrayList<>();
		ArrayList<Integer> higherList = new ArrayList<>();
		LinkedList<Integer> resultList = new LinkedList<>();
		//中央値を決める
		//３分割する。中央値と同じ値のグループ、中央値よりも少ないグループ、中央値よりも多いグループ
		Iterator<Integer> iterator = myList.iterator();
		while(iterator.hasNext()) {
			Integer value = iterator.next();
			if(value<median) {
				lowerList.add(value);
			}
			if(value==median) {
				equivalentList.add(value);
			}
			if(value>median) {
				higherList.add(value);
			}
		}
		//小さいグループと大きいグループを下位の関数に渡す。
		ArrayList<Integer> lowerResult;
		if(lowerList.size()>1) {
			lowerResult = new ArrayList<>(sort(lowerList));
		}else {
			lowerResult = lowerList;
		}
		ArrayList<Integer> higherResult;
		if(higherList.size()>1) {
			higherResult = new ArrayList<>(sort(higherList));
		}else {
			higherResult = higherList;
		}
		//戻ってきたやつを併合
		resultList.addAll(lowerResult);
		resultList.addAll(equivalentList);
		resultList.addAll(higherResult);
		//併合したものをreturnする。
		return new ArrayList<>(resultList);
	}

}
