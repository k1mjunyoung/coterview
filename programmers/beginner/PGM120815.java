package beginner;

/**
 * 문제 이름(난이도) : 피자 나눠 먹기 (2)(LV0)
 * 시간 : 0.01ms
 * 메모리: 75.2MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120815
 */
public class PGM120815 {
	public static void main(String[] args) {
		Solution sol = new Solution();
		System.out.println(sol.solution(10));
	}

	static class Solution {
		public int solution(int n) {
			final int FIXED_PIECE = 6;
			int gcd = getLcm(n, FIXED_PIECE);

			int answer = gcd / FIXED_PIECE;
			return answer;
		}

		int getLcm(int a, int b) {
			return (a / getGcd(a, b)) * b;
		}

		int getGcd(int a, int b) {
			while (b != 0) {
				int temp = a % b;
				a = b;
				b = temp;
			}

			return a;
		}
	}
}
