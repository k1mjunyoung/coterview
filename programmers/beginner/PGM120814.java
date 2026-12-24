package beginner;

/**
 * 문제 이름(난이도) : 피자 나눠 먹기 (1)(LV0)
 * 시간 : 0.01ms
 * 메모리: 85.5MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120814
 */
public class PGM120814 {
	public static void main(String[] args) {
		Solution sol = new Solution();
		System.out.println(sol.solution(36));
	}

	static class Solution {
		public int solution(int n) {
			// 조각 수
			final int PIECE = 7;

			// 필요한 피자의 수
			int answer = 0;

			// n / 7
			int quo = n / PIECE;

			int rem = 0;
			if (n % PIECE > 0) {
				rem = 1;
			}

			answer = quo + rem;
			return answer;
		}
	}
}
