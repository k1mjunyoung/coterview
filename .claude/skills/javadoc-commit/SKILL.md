---
name: javadoc-commit
description: 통과한 프로그래머스(PGM) 풀이에 Javadoc 헤더를 추가하고 커밋한다. "javadoc 추가하고 커밋", "자바독 추가해줘", "120811 통과, 커밋해" 처럼 Javadoc이나 커밋을 요청할 때 사용. "통과"라고만 하면 커밋하지 말고 먼저 물어본다.
---

# PGM Javadoc 추가 후 커밋

대상은 `programmers/` 아래의 `PGM<번호>.java` 하나입니다. 명령은 저장소 루트에서 Bash 도구로 실행합니다.

## 입력

| 항목 | 출처 |
|---|---|
| 문제 번호 | 사용자 메시지. 없으면 `git status`의 새 `PGM*.java` |
| 시간, 메모리 | 사용자가 보낸 채점 화면의 **마지막 테스트**. 효율성 테스트가 있으면 효율성의 마지막 테스트 |

채점 화면이나 수치가 없으면 값을 지어내지 말고 물어보세요.

## 절차

### 1. 파일 확인

```bash
git status --short
```

`programmers/*/PGM<번호>.java`를 읽습니다.

### 2. 제목과 레벨 확인

```bash
curl -s -m 20 https://school.programmers.co.kr/learn/courses/30/lessons/120811 | grep -oE 'data-(lesson-title|challenge-level)="[^"]*"'
```

`data-lesson-title`이 문제 이름, `data-challenge-level`이 `LV` 뒤의 숫자입니다. 제목에 `&#39;` 같은 HTML 엔티티가 있으면 원래 문자로 바꿉니다.

### 3. Javadoc 추가

Edit 도구로 `import` 아래, `class PGM<번호>` 선언 바로 위에 넣습니다.

```java
/**
 * 문제 이름(난이도) : 중앙값 구하기(LV0)
 * 시간 : 1.03ms
 * 메모리: 82.3MB
 * 링크 : https://school.programmers.co.kr/learn/courses/30/lessons/120811
 */
```

- `문제 이름(난이도) :` 는 고정 라벨입니다. 콜론 뒤에만 실제 값을 씁니다.
- `메모리:` 는 콜론 앞에 공백이 없습니다.
- Javadoc이 이미 있으면 새로 넣지 말고 값만 갱신합니다.
- `// https://...` 링크 주석이 있으면 Javadoc과 겹치므로 지웁니다.
- **풀이 코드는 고치지 않습니다.** 문제가 보이면 채팅으로만 알려주세요(CLAUDE.md).

### 4. 컴파일과 실행

패키지명은 디렉토리명(`beginner`, `training`)입니다.

```bash
out=$(mktemp -d) && javac -encoding UTF-8 -d "$out" programmers/beginner/PGM120811.java && java -cp "$out" beginner.PGM120811; rc=$?; rm -rf "$out"; echo "exit=$rc"
```

`exit=0`이 아니면 커밋하지 말고 에러를 알려주세요. 입력을 읽는 파일(`Scanner` 등)은 `java` 앞에 `echo "<입력>" |` 를 붙입니다.

### 5. 커밋

해당 파일 하나만 스테이징합니다. `git add .`은 쓰지 않습니다(`.vscode/`가 섞입니다).

```bash
git add programmers/beginner/PGM120811.java && git commit -m "프로그래머스 입문 중앙값 구하기 풀이 추가" && git status -sb
```

| 상황 | 커밋 메시지 |
|---|---|
| 새 파일, `beginner/` | `프로그래머스 입문 <제목> 풀이 추가` |
| 새 파일, `training/` | `프로그래머스 기초 <제목> 풀이 추가` |
| 이미 커밋된 파일에 Javadoc만 | 위 접두어 + `<제목> Javadoc 추가` |

- `commit-message-convention` 스킬을 따릅니다. `Co-Authored-By` 같은 자동 서명은 붙이지 않습니다.
- push는 요청받았을 때만 합니다.

## 보고

커밋 해시와 메시지, 적은 시간·메모리 값, `origin/main`보다 몇 개 앞서 있는지를 짧게 알려줍니다.

## 주의

- 파일 하나만 임시 디렉토리에 컴파일하세요. 같은 패키지의 다른 파일(`PGM120808`)이 바깥에 `class Solution`을 선언하고 있어, 함께 컴파일하면 `.class`가 덮어써져 `NoSuchMethodError`가 날 수 있습니다.
