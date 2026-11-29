<img alt="image" src="https://github.com/khsrla9806/livable-server/assets/70641477/0908643b-f0d0-4dac-8b29-a8a6f308aca6">


<div align=center><h1> 🏢 오피스 혁신을 위한 통합 플랫폼, 오피스너</h1></div>

> **개발 기간** : 2023.09.11(월) ~ 2023.10.06(목) <br>
> **배포 주소** : [오피스너](https://officener.vercel.app)<br>
> **백엔드 레포지토리** : [백엔드](https://github.com/livable-final/server) <br>
> **프론트 유저 레포지토리** : [프론트](https://github.com/livable-final/client) <br>


<br><br><br><br>

<div align=center><h2>프로젝트 목적</h2></div>

- 기존 오피스너 서비스는 관리자, 관리 멤버 이외의 일반 유저의 가입과 이용 동기가 부족
- 이용자가 매일 사용해야 할 만한 컨텐츠와 기능의 부재
- "유저 가입자 수"와 "WAU" 상승을 목적으로 시작된 기업 연계 프로젝트

<br><br><br><br>

<div align=center><h2>사용한 기술스택</h2></div>

<p align=center>
  <img src="https://img.shields.io/badge/Java (JDK 11)-C70D2C?style=flat&logo=openjdk&logoColor=white">
  <img src="https://img.shields.io/badge/SpringBoot (2.7.15)-6DB33F?style=flat&logo=springboot&logoColor=white">
  <img src="https://img.shields.io/badge/Spring Data JPA-6DB33F?style=flat&logo=spring&logoColor=white">
  <img src="https://img.shields.io/badge/QueryDSL-00529B?style=flat&logo=querydsl&logoColor=white">
  <img src="https://img.shields.io/badge/MySQL (8.0.34)-4479A1?style=flat&logo=mysql&logoColor=white">
</p>

<p align=center>
  <img src="https://img.shields.io/badge/JUnit5-25A162?style=flat&logo=junit5&logoColor=white">
  <img src="https://img.shields.io/badge/jacoco-BD081C?style=flat&logo=jacoco&logoColor=white">
  <img src="https://img.shields.io/badge/Gradle-02303A?style=flat&logo=gradle&logoColor=white">
</p>

<p align=center>
  <img src="https://img.shields.io/badge/Github Actions-2088FF?style=flat&logo=github actions&logoColor=white">
  <img src="https://img.shields.io/badge/Amazon AWS EC2-41454A?style=flat&logo=amazonaws&logoColor=white">
  <img src="https://img.shields.io/badge/Amazon AWS S3-569A31?style=flat&logo=amazon s3&logoColor=white">
</p>

<p align=center>
  <img src="https://img.shields.io/badge/github-181717?style=flat&logo=github&logoColor=white">
  <img src="https://img.shields.io/badge/IntelliJ IDEA-000000?style=flat&logo=IntelliJ IDEA&logoColor=white">
  <img src="https://img.shields.io/badge/notion-000000?style=flat&logo=notion&logoColor=white">
  <img src="https://img.shields.io/badge/slack-4A154B?style=flat&logo=slack&logoColor=white">
  <img src="https://img.shields.io/badge/Postman-FF6C37?style=flat&logo=postman&logoColor=white">
</p>


<br><br><br><br>


<div align=center><h2>백엔드 아키텍처</h2></div>

![image](https://github.com/khsrla9806/livable-server/assets/70641477/383dee4a-7032-4ef0-b147-d315a4bb5672)


<br><br><br><br>


<div align=center><h2>ERD</h2></div>

![image](https://github.com/khsrla9806/livable-server/assets/70641477/4ae505f2-139f-406c-b358-b1f11d1982f6)


<br><br><br><br>


<div align=center><h2>Jacoco 테스트 커버리지</h2></div>

> 백엔드팀 테스트 커버리지 목표 40% 이상 달성

![image](https://github.com/khsrla9806/livable-server/assets/70641477/cf7ea67a-e881-4a0a-a26c-4db876acb0ea)



<br><br><br><br>


<div align=center><h2>프로젝트 실행하기</h2></div>

### application.yml
``` yaml
# Spring, DB propertiesg setting
spring:
  datasource:
    url: #DB Address
    driver-class-name: #DB Driver
    username: #DB Username
    password: #DB Password

  jpa:
    hibernate:
      ddl-auto: update
    properties:
      hibernate:
        default_batch_fetch_size: 100

  quartz:
  auto-startup: true
  job-store-type: jdbc
  jdbc:
    initialize-schema: never
  overwrite-existing-jobs: false

# S3 propertiesg setting
cloud:
  aws:
    s3:
      bucket: #S3 bucketName
    credentials:
      accessKey: #S3 accessKey
      secretKey: #S3 secretKey
    region:
      static: ap-northeast-2
    stack:
      auto: false

# JWT properties setting
jwt:
  secret: #JWT key

#
```

### build and test
```bash
$ ./gradlew clean build
```

### run
```bash
$ java -jar ./build/libs/server-0.0.1-SNAPSHOT.jar
```


<br><br><br><br>


<div align=center><h2>백엔드 팀원</h2></div>
<table>
  <tbody>
    <tr>
      <td align="center"><a href="https://github.com/hyunsb">
        <img src="https://avatars.githubusercontent.com/u/96504592?v=4" width="200px;" alt=""/><br /><sub><b>정현수</b></sub></a><br />
      </td>
      <td align="center"><a href="https://github.com/khsrla9806">
        <img src="https://avatars.githubusercontent.com/u/70641477?v=4" width="200px;" alt=""/><br /><sub><b>김훈섭</b></sub></a><br />
      </td>
      <td align="center"><a href="https://github.com/cxxxtxxyxx">
        <img src="https://avatars.githubusercontent.com/u/109710879?v=4" width="200px;" alt=""/><br /><sub><b>최태윤</b></sub></a><br />
      </td>
      <td align="center"><a href="https://github.com/james-taeil">
        <img src="https://avatars.githubusercontent.com/u/71359732?v=4" width="200px;" alt=""/><br /><sub><b>김태일</b></sub></a><br />
      </td>
      <td align="center"><a href="https://github.com/jy-b">
        <img src="https://avatars.githubusercontent.com/u/61049995?v=4" width="200px;" alt=""/><br /><sub><b>배종윤</b></sub></a><br />
      </td>
    </tr>
  </tbody>
</table>

<br><br><br><br>

<div align=center><h2>팀원 역할</h2></div>

<div align=center>
  
  | 이름 | 역할 |
  | :-----------------: | -------------------------------- |
  | 정현수<br>`팀장`            | - 데이터베이스 설계<br>- API 명세서 설계<br>- S3 업로드 환경 구성<br>- 포인트 API 구현<br>- 식당 리뷰 API 구현<br>- 다중 이미지 처리 구현<br>   |
  | 김훈섭            | - 데이터베이스 설계<br>- API 명세서 설계<br>- EC2 서버환경 구성<br>- 자동화 배포환경 구성<br>- SSL 적용 (HTTPS)<br>- 초대장 CRUD 구현<br>- Kakao 알림톡 적용<br>   |
  | 최태윤            | - 데이터베이스 설계<br>- API 명세서 설계<br>- 자동화 배포환경 구성<br>- 방문증 API 구현<br>   |
  | 김태일            | - 데이터 베이스 설계<br>- API 명세서 설계<br>- 식당 리뷰 API 구현<br>   |
  | 배종윤            |  - 데이터 베이스 설계<br>- API 명세서 설계<br>- 홈 화면 API 구현<br>- 오늘 점심 뭐먹지 룰렛 API 구현<br>- Spring Quartz 스케쥴러를 이용한 집계 기능 구현<br>  |

</div>



## 리팩토링 개발 환경과 테스트

JDK 11로 실행합니다. Windows에서는 `./gradlew` 대신 `.\gradlew.bat`을 사용합니다.

### 기본 검증 (Docker 불필요)

```bash
./gradlew clean build
```

기존 단위·컨트롤러·H2 저장소 테스트와 전체 애플리케이션 시작 테스트를 실행합니다.
Gradle에서 `test` 프로필을 지정하고 `src/test/resources/application-test.yml`의 테스트 전용 값을 사용하므로,
개인 `test.properties`, 운영 JWT 비밀값 또는 AWS 키를 준비하지 않아도 됩니다.
공통 `src/main/resources/application.yml`은 그대로 읽고, 테스트 프로필이 필요한 값만 덮어씁니다.
테스트 중 Quartz 작업은 시작하지 않습니다. H2 테스트는 MySQL 네이티브 쿼리의 검증을 대신하지 않습니다.

### MySQL 통합 테스트 (Docker 필요)

Docker Desktop 등 Docker 호환 엔진을 먼저 실행합니다. 처음에는 MySQL 이미지를 내려받을 네트워크 연결도 필요합니다.

```bash
./gradlew mysqlTest
# 배포 전 전체 검증
./gradlew clean build mysqlTest
```

Testcontainers가 프로젝트 문서에 명시된 MySQL 8.0.34를 임시 포트·DB로 실행하고 종료 후 정리합니다.
운영 DB에는 연결하지 않습니다. 스키마 생성과 엔티티 저장·조회, 감사 날짜, MySQL 날짜 함수,
기존 리뷰 캘린더 네이티브 쿼리 실행을 확인합니다. 회원별 조회 분리는 후속 버그 수정 테스트에서 검증합니다.
`mysql` 태그는 기본 `test`에서 제외하고 `mysqlTest`에서 실행합니다.
Docker가 없으면 `mysqlTest`는 실패합니다. 건너뛴 테스트를 성공으로 표시하지 않습니다.
결과는 `build/reports/tests/test/`와 `build/reports/tests/mysqlTest/`에서 각각 확인합니다.

### 로컬 실행 설정 예제

`src/main/resources/application-example.yml`은 명시적으로 `example` 프로필을 선택할 때만 적용됩니다.
DB 스키마가 준비된 개발 전용 MySQL과 아래 환경변수를 설정한 뒤 실행합니다.

- `DB_URL` (기본: `jdbc:mysql://localhost:3306/livable?serverTimezone=Asia/Seoul&characterEncoding=UTF-8`)
- `DB_USERNAME` (기본: `livable`), `DB_PASSWORD`
- `JWT_SECRET` (최소 32바이트 이상의 개발 전용 키)
- `AWS_ACCESS_KEY_ID`, `AWS_SECRET_ACCESS_KEY`, `AWS_S3_BUCKET`, `AWS_REGION` (기본: `ap-northeast-2`)

```bash
./gradlew bootRun --args='--spring.profiles.active=example'
```

이 예제는 DB 구조를 자동 변경하지 않으며(`ddl-auto: validate`), Quartz 실행을 중지합니다.
S3를 사용하는 API에는 실제 개발용 S3 권한·버킷이 필요합니다.
예제 파일에 실제 비밀값을 적지 마세요. 운영 `dev`·`prod` 설정과 배포 워크플로는 변경하지 않습니다.
