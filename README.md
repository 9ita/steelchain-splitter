# steelchain-splitter

# 📊 Fixed-Length Message Parser (전문 분석기)

이 프로젝트는 **Spring Boot 3**와 **Thymeleaf**를 기반으로 구축된 웹 애플리케이션입니다.
복잡한 고정 길이 전문(Fixed-Length String/SAM File)을 레이아웃 스펙에 맞춰 자르고, 데이터를 시각화하여 개발자가 전문 밀림 현상이나 패딩 오류를 쉽게 디버깅할 수 있도록 돕습니다.

## 🚀 주요 기능 (Key Features)

1.  **간편한 접근성**: 별도의 로그인/인증 절차 없이 즉시 사용 가능.
2.  **동적 레이아웃 파싱**: 사용자가 입력한 '필드명'과 '길이' 정보를 기반으로 전문을 실시간으로 분석.
3.  **전문 디버깅 최적화**:
    * **순번, 항목, 길이, 데이터**를 표(Table) 형태로 출력.
    * 데이터가 예상보다 길거나 짧아 밀리는 현상을 직관적으로 확인 가능.
4.  **대용량 텍스트 처리**: Text Area를 통해 긴 전문 문자열을 입력받아 처리.

## 🛠 기술 스택 (Tech Stack)

* **Java**: 17+
* **Framework**: Spring Boot 3.x
* **Template Engine**: Thymeleaf
* **Build Tool**: Gradle (or Maven)
* **Styling**: Bootstrap 5 (권장, 빠른 UI 구성을 위함)

## 📖 사용 가이드 (User Guide)

### 1. 입력 화면 구성
화면은 크게 두 개의 입력 영역과 하나의 실행 버튼으로 구성됩니다.

* **A. 레이아웃 스펙 영역 (Layout Spec Input)**
    * 전문 정의서를 입력합니다.
    * 형식: `항목명, 길이` (줄바꿈으로 구분)
    * *예시:*
        ```text
        전문ID, 10
        전송일자, 8
        고객명, 20
        응답코드, 4
        ```
* **B. 전문 데이터 영역 (Raw Data Input)**
    * 분석할 원본 통 전문(String)을 붙여넣습니다.

### 2. 결과 화면 (Output)
'분석하기(Parse)' 버튼 클릭 시, 아래와 같은 테이블이 렌더링됩니다.

| 순번 (No) | 항목명 (Field) | 길이 (Length) | 데이터 (Value) | 비고 |
| :---: | :--- | :---: | :--- | :--- |
| 1 | 전문ID | 10 | `TX00012345` | |
| 2 | 전송일자 | 8 | `20231118` | |
| 3 | 고객명 | 20 | `HONG GIL DONG       ` | |
| 4 | 응답코드 | 4 | `0000` | |

> **Note:** 데이터 컬럼은 공백(Padding)을 포함하여 시각적으로 명확히 구분될 수 있도록 스타일링(예: Monospace font, 배경색 등) 됩니다.

## ⚙️ 설치 및 실행 (Installation)

1. **Clone the repository**
   ```bash
   git clone [repository-url]
   ```

2.  **Build the project**
    ```bash
    ./gradlew build
    ```
3.  **Run the application**
    ```bash
    java -jar build/libs/app.jar
    ```
4.  **Access via Browser**
      * `http://localhost:8080`

## ⚠️ 개발 시 고려사항 (Spec for AI)

이 코드를 생성하는 AI는 다음 로직을 준수해야 합니다:

1.  **Controller**: `@GetMapping("/")`에서 메인 폼을 보여주고, `@PostMapping("/parse")`에서 데이터를 처리하여 결과를 반환합니다.
2.  **Service Logic**:
      * 레이아웃 스펙 문자열을 라인별로 읽어 `Field(name, length)` 객체 리스트로 변환합니다.
      * Raw Data 문자열을 `substring` (또는 바이트 기반 잘라내기)을 이용해 순차적으로 파싱합니다.
      * **예외 처리**: 남은 문자열 길이가 정의된 필드 길이보다 짧을 경우, 가능한 만큼만 자르고 오류 메시지나 플래그를 결과에 포함해야 합니다.
3.  **UI**: 결과 테이블의 '데이터' 셀은 반드시 고정폭 글꼴(`font-family: courier, monospace;`)을 사용하여 띄어쓰기(Space) 갯수가 정확히 보이도록 해야 합니다.

-----
