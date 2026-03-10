package sortCollection;

import java.util.ArrayList;
import java.util.List;
/**Gemini大先生が考えたシェルソートです。
 * 問題なく動作するよ。*/
public class GeminiShellSort implements InterfaceSortAlgorism{

	@Override
	public ArrayList<Integer> sort(List<Integer> list) {
		// TODO 自動生成されたメソッド・スタブ
		ArrayList<Integer> cludeList = new ArrayList<>(list);
        int n = cludeList.size();

        // 1. 間隔(h)を決定する（size/2から始めて、1になるまで半減させる）
        for (int h = n / 2; h > 0; h /= 2) {
            
            // 2. 間隔hで「挿入ソート」を行う
            // i番目の要素を、それより前の(i-h, i-2h...)要素と比較して適切な位置に差し込む
            for (int i = h; i < n; i++) {
                int temp = cludeList.get(i);
                int j;
                
                // ここがポイント：適切な位置が見つかるまで、要素を後ろにずらしていく
                for (j = i; j >= h && cludeList.get(j - h) > temp; j -= h) {
                    cludeList.set(j, cludeList.get(j - h));
                }
                
                // 見つけた位置に現在の値を挿入
                cludeList.set(j, temp);
            }
        }
        
        return new ArrayList<>(cludeList);
	}

}
