package sortCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import broken.InterfaceMerge;
import broken.MergeSelective;

public class MergeSort implements InterfaceSortAlgorism {
	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		ArrayList<Integer> resultList = new ArrayList<>();
		ArrayList<Integer> leftList = new ArrayList<>();
		ArrayList<Integer> rightList = new ArrayList<>();
		ArrayList<Integer> leftComeBack = new ArrayList<>();
		ArrayList<Integer> rightComeBack = new ArrayList<>();
		//このメソッドの引数であるlistの要素数が２つ以上ある場合のみ、振り分けと下の階層の関数へ送る作業をする。
		if(list.size()<=1) {
			return new ArrayList<Integer>(list);
		}
		if(list.size()>1) {
			//分割します。交互に振り分けるよ。
			//配列を半分に割ってもいい。しかしその場合、配列が奇数だった場合どうするかも書くので面倒臭い。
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
		}
		//下階層の関数へ送る
		if(leftList.size()>=2) {
			leftComeBack = sort(leftList);
		}else {
			leftComeBack = leftList;
		}
		if(rightList.size()>=2) {
			rightComeBack = sort(rightList);
		}else {
			rightComeBack = rightList;
		}
		//戻ってきた２つの配列を整列しながら１つの配列にまとめる
		InterfaceMerge im = new MergeSelective();
		resultList = im.merge(leftComeBack,rightComeBack);
		//まとめ上げたものをreturn
		return resultList;
	}
}
