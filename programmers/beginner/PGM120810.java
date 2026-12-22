package beginner;

/**
 * 문제 이름(난이도) : 나머지 구하기(LV0)
 * 시간 : 0.01ms
 * 메모리: 85.8MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120810
 */
public class PGM120810 {
	public static void main(String[] args) {
		Solution sol = new Solution();
		System.out.println(sol.solution(3, 2));
	}

	static class Solution {
		public int solution(int num1, int num2) {
			int answer = num1 % num2;
			return answer;
		}
	}
}
