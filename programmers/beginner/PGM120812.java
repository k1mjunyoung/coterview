package beginner;

/**
 * 문제 이름(난이도) : 최빈값 구하기(LV0)
 * 시간 : 0.04ms
 * 메모리: 84MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120812
 */
public class PGM120812 {
	public static void main(String[] args) {
		Solution sol = new Solution();
		System.out.println(sol.solution(new int[] { 1, 2, 3, 3, 3, 4 }));
	}

	static class Solution {
		public int solution(int[] array) {
			int[] count = new int[1000];

			for (int i = 0; i < array.length; i++) {
				int num = array[i];
				count[num]++;
			}

			int counter = 0;
			int answer = 0;

			// j = 0, count[j] = 0
			// j = 1, count[j] = 1
			// j = 2, count[j] = 1
			// j = 3, count[j] = 3
			// j = 4, count[j] = 1
			for (int j = 0; j < count.length; j++) {
				if (count[j] == counter) {
					answer = -1;
					continue;
				}
				if (count[j] > counter) {
					answer = j;
					counter = count[j];
				}
			}

			return answer;
		}
	}
}
