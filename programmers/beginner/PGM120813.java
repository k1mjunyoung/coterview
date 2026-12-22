package beginner;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

/**
 * 문제 이름(난이도) : 짝수는 싫어요(LV0)
 * 시간 : 1.68ms
 * 메모리: 76.5MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120813
 */
public class PGM120813 {
	public static void main(String[] args) {
		Solution sol = new Solution();
		System.out.println(Arrays.toString(sol.solution(10)));
	}

	static class Solution {
		public int[] solution(int n) {
			List<Integer> oddList = new ArrayList<>();

			for (int i = 1; i <= n; i++) {
				if (i % 2 == 1) {
					oddList.add(i);
				}
			}

			int[] answer = oddList.stream()
					.mapToInt(Integer::intValue)
					.toArray();

			return answer;
		}
	}
}
