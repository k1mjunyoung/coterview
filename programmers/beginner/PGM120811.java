package beginner;

import java.util.Arrays;

/**
 * 문제 이름(난이도) : 중앙값 구하기(LV0)
 * 시간 : 1.03ms
 * 메모리: 82.3MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120811
 */
public class PGM120811 {
	public static void main(String[] args) {
		Solution sol = new Solution();
		System.out.println(sol.solution(new int[] { 1, 7, 2, 10, 11 }));
	}

	static class Solution {
		public int solution(int[] array) {
			Arrays.sort(array);
			int midIndex = array.length / 2;
			int answer = array[midIndex];
			return answer;
		}
	}
}
