package beginner;

import java.util.Arrays;

/**
 * 문제 이름(난이도) : 배열 두 배 만들기(LV0)
 * 시간 : 0.02ms
 * 메모리: 87.6MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120809
 */
public class PGM120809 {
	public static void main(String[] args) {
		int[] numbers = { 1, 2, 3, 4, 5 };

		Solution sol = new Solution();
		System.out.println(Arrays.toString(sol.solution(numbers)));
	}

	static class Solution {
		public int[] solution(int[] numbers) {
			for (int i = 0; i < numbers.length; i++) {
				numbers[i] = numbers[i] * 2;
			}

			int[] answer = numbers;
			return answer;
		}
	}
}
