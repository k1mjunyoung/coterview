package beginner;

import java.util.Arrays;

/**
 * [난이도]문제 이름 : [LV0]분수의 덧셈
 * 시간 : 0.01ms
 * 메모리: 81.7MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120808
 */
public class PGM120808 {
	public static void main(String[] args) {
		Solution sol = new Solution();
		// 1/2, 3/4 = 2/4 + 3/4 = 5/4
		System.out.println(Arrays.toString(sol.solution(1, 2, 3, 4)));
	}
}

class Solution {
	public int[] solution(int numer1, int denom1, int numer2, int denom2) {
		// 분모 최소공배수 구하기 = 두 수의 곱 / 최대공약수
		int commonDenum = denom1 * denom2 / gcd(denom1, denom2);

		// 분자 더하기
		int multiple = 0;

		multiple = commonDenum / denom1;
		int multiNumer1 = multiple * numer1;

		multiple = commonDenum / denom2;
		int multiNumer2 = multiple * numer2;

		int multiNumerSum = multiNumer1 + multiNumer2;

		// 약분하기
		int resultGcd = gcd(commonDenum, multiNumerSum);
		int resultNumer = multiNumerSum / resultGcd;
		int resultDenum = commonDenum / resultGcd;

		int[] answer = { resultNumer, resultDenum };
		return answer;
	}

	// 유클리드 호제법으로 최대공약수 구하기
	public static int gcd(int a, int b) {
		while (b != 0) {
			int temp = a % b;
			a = b;
			b = temp;
		}

		return a;
	}
}