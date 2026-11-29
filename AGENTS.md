# AGENTS.md — BE_livable_server (오피스너 백엔드) 리팩토링 가이드

이 파일은 코딩 에이전트(Codex 등)가 이 저장소에서 일할 때 따르는 규칙이다.

## 프로젝트
- Spring Boot 2.7.15 / Java 11 / Gradle / JPA + QueryDSL / Quartz / AWS S3 / JWT / Swagger(springfox)
- 운영 DB는 MySQL, 테스트는 H2(테스트 시간대 Asia/Seoul)
- 패키지: `com.livable.server.<도메인>/{controller,service,repository,domain,dto}`
  - 도메인: admin, home, invitation, member, menu, point, reservation, restaurant, review, visitation
  - 공통: `core/{config,exception,response,util}`, 엔티티: `entity/`
- 빌드와 테스트: `./gradlew clean build` (Windows PowerShell: `.\gradlew.bat clean build`)

## 작업 규칙 (가장 중요)
1. 한 번에 한 종류의 변경만 한다. 종류는 (a) 버그 수정 (b) 구조 리팩토링 (c) 쿼리 전환 (d) 빌드/배포 (e) 버전 업그레이드이고, 섞지 않는다.
2. 코드를 바꾸기 전에 계획(바꿀 파일, 영향 범위, 테스트 계획)을 먼저 보여주고 승인을 받는다.
3. 구조 리팩토링(b)에서는 동작을 바꾸지 않는다. 기존 테스트는 수정 없이 통과해야 한다. 테스트를 고쳐야만 통과한다면 멈추고 이유를 보고한다.
4. 버그 수정(a)은 실패하는 테스트를 먼저 작성하고, 실패하는 것을 확인한 뒤 수정한다.
5. 작업이 끝나면 `./gradlew clean build` 결과를 그대로 보고한다. 실행하지 못했다면 못 했다고 말한다.
6. 결과 요약은 비전공자도 이해할 수 있게 쓴다: 무엇을, 왜 바꿨고, 위험은 무엇인지.
7. 커밋과 푸시는 요청받았을 때만 한다. 브랜치 이름은 `fix/<주제>`, `refactor/<주제>`.
8. 리팩토링 중 새 문제를 발견하면 그 PR에서 고치지 말고 보고만 한다.

## 건드리지 않는 것 (별도 요청이 있을 때만)
- `src/main/resources/application-*.yml`, 비밀값
- `.github/workflows/deploy.yml`
- Spring Boot, Java, 의존성 버전
- DB 스키마(엔티티 컬럼, 제약 조건)

## 코드 규칙 (새로 쓰거나 수정하는 코드 기준)
- 들여쓰기는 4칸 스페이스. 탭을 쓰지 않는다. 수정하는 파일만 정리한다.
- 예외는 `GlobalRuntimeException`과 도메인별 `*ErrorCode`를 쓰고, 응답은 `ApiResponse`로 감싼다.
- 서비스는 `ResponseEntity` 같은 HTTP 타입을 반환하지 않는다.
- 현재 시각이 필요하면 `Clock`을 주입한다. `now()` 직접 호출을 새로 추가하지 않는다.
- 컨트롤러는 얇게 유지하고, 비즈니스 규칙은 서비스나 도메인에 둔다.
- 엔티티가 `dto` 패키지를 import하지 않는다.
- 새 네이티브 쿼리를 추가하지 않는다. JPQL이나 QueryDSL을 쓴다.

## 최소 코드 원칙
- 새 코드를 쓰기 전에 순서대로 확인한다: 정말 필요한가 → 이미 있는 코드를 재사용할 수 있는가 → 표준 라이브러리나 Spring 기능으로 되는가.
- 쓰이지 않는 코드와 중복은 삭제를 제안한다. 단, 입력 검증, 예외 처리, 보안 검사는 절대 제거하지 않는다.
- 구조 변경 PR에서 새 기능이나 불필요한 추상화(구현체가 하나뿐인 인터페이스, 팩토리 등)를 추가하지 않는다.

## 코드 그래프 (code-review-graph MCP가 연결된 경우에만)
- 클래스나 메서드를 바꾸기 전에 영향 범위를 조회한다 (`get_impact_radius_tool`, 필요하면 `query_graph_tool`).
- 작업 후 `detect_changes_tool` 또는 `get_review_context_tool`로 변경 영향을 확인하고 결과를 보고한다.
- 그래프가 오래됐다고 판단되면 `code-review-graph build`로 갱신한 뒤 조회한다.
- MCP가 없으면 이 절은 무시한다.

## 알려진 문제 (맥락 제공용, 요청 없이 고치지 말고 보고만 한다)
- 리뷰 캘린더 조회(`ReviewProjectionRepository.findCalendarListByYearAndMonth`)에 회원 조건이 없다.
- `GlobalExceptionHandler`의 `RuntimeException` 핸들러가 `e.getCause().getCause()`를 호출해 NPE가 난다.
- `PointService`와 `ReviewService`의 `paidPoints`는 같은 클래스에서 호출되어 `@Transactional` 설정이 적용되지 않는다.
- `MenuChoiceQuartzService`가 기동할 때마다 랜덤 이름으로 잡을 등록한다.
- 일간, 주간 메뉴 집계의 기준 날짜와 건수 제한 로직이 의도대로인지 검증이 필요하다.
- `allowedOriginPatterns("*")`와 `allowCredentials(true)`를 함께 쓰는 CORS 설정.

## 안전망 실행 명령
- JDK 11에서 `./gradlew clean build`: 기본 테스트(H2 포함), MySQL 태그 제외.
- Docker 실행 후 `./gradlew mysqlTest`: Testcontainers MySQL 8.0.34 통합 테스트.
- 배포 전 `./gradlew clean build mysqlTest`로 두 경로를 모두 검증한다.
- Docker가 없으면 MySQL 테스트를 통과했다고 보고하지 않는다.
- 테스트 설정은 `src/test/resources/application-test.yml`에 테스트 전용 값으로 관리하며 개인 `test.properties`에 의존하지 않는다.
- `application-example.yml`에는 환경변수 자리표시자만 둔다. 운영 설정과 실제 비밀값은 추가하지 않는다.
