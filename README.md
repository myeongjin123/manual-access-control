# 권한 기반 메뉴얼 조회 API

실무에서 직접 개발한 기능을 Spring Boot REST API로 구현한 포트폴리오 프로젝트입니다.

---

## 만든 이유

가덕도 프로젝트에서 메뉴얼 관리 화면을 개선한 경험을 기반으로 만들었습니다.

기존에는 로그인한 사용자와 관계없이 모든 메뉴얼이 목록에 표시됐습니다.  
사용자가 보유한 권한에 해당하는 메뉴얼만 보여주도록 쿼리를 수정했고,  
이 프로젝트는 그 핵심 로직을 REST API 형태로 재구현한 것입니다.

---

## 기술 스택

| | |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Build | Maven |
| Database | H2 (인메모리) |
| ORM | Spring Data JPA |
| API 문서 | Swagger UI |

---

## 핵심 로직

사용자 ID를 받아 해당 사용자의 권한 목록과 메뉴얼 테이블을 조인하여, **접근 가능한 메뉴얼만 반환**합니다.

```
[user_permission 테이블]         [manual 테이블]
user_id | menu_code         id | title          | menu_code
--------|----------         ---|----------------|----------
1       | SAFETY            1  | 방사선 안전관리  | SAFETY
1       | GENERAL           2  | 설비 점검 절차  | MAINTENANCE
2       | MAINTENANCE       3  | 공통 업무 가이드 | GENERAL

userId=1 조회 시 → SAFETY, GENERAL 메뉴얼만 반환 (MAINTENANCE 제외)
```

---

## API 목록

**메뉴얼**

| 메서드 | URL | 설명 |
|--------|-----|------|
| GET | `/api/manuals?userId={id}` | 내 권한에 해당하는 메뉴얼만 조회 |
| GET | `/api/manuals/{id}?userId={userId}` | 단건 조회 (권한 없으면 403) |

**사용자**

| 메서드 | URL | 설명 |
|--------|-----|------|
| GET | `/api/users` | 사용자 목록 조회 |
| GET | `/api/users/{id}/permissions` | 사용자 권한 목록 조회 |

---

## 실행 방법

```bash
# 빌드
mvn clean package

# 실행
java -jar target/manual-access-control-0.0.1-SNAPSHOT.jar
```

실행 후 접속:
- Swagger UI: http://localhost:8081/swagger-ui.html
- H2 DB 콘솔: http://localhost:8081/h2-console

---

## 테스트용 초기 데이터

앱 실행 시 아래 사용자와 권한이 자동 생성됩니다.

| userId | 이름 | 접근 가능한 메뉴 |
|--------|------|----------------|
| 1 | 홍길동 | 안전관리(SAFETY), 일반(GENERAL) |
| 2 | 김철수 | 설비점검(MAINTENANCE), 구매조달(PROCUREMENT), 일반(GENERAL) |
| 3 | 이영희 | 전체 |

```bash
# 홍길동 권한 확인
curl http://localhost:8081/api/users/1/permissions

# 홍길동 기준 메뉴얼 조회 → SAFETY, GENERAL 메뉴얼만 반환
curl "http://localhost:8081/api/manuals?userId=1"

# 홍길동이 권한 없는 메뉴얼 접근 시도 → 403 반환
curl "http://localhost:8081/api/manuals/3?userId=1"

# 이영희 기준 메뉴얼 조회 → 전체 반환
curl "http://localhost:8081/api/manuals?userId=3"
```
