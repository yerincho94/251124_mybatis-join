# Spring MVC & MyBatis 연동 프로젝트 (Join & Dynamic SQL)

## 1. 프로젝트 개요

본 프로젝트는 Spring MVC와 MyBatis 프레임워크를 사용하여 사용자 로그인 및 게시글 기능을 구현한 웹 애플리케이션입니다. 특히 MyBatis의 `join` 쿼리와 `resultMap`을 활용하여 여러 테이블의 데이터를 효율적으로 조회하고, Java `record` 타입 DTO에 매핑하는 방법을 학습합니다. 또한, 동적 SQL을 사용하여 다양한 조건의 쿼리를 작성하는 방법을 다룹니다.

## 2. 핵심 학습 내용

### 가. MyBatis `join` 쿼리 및 `resultMap` 활용

- **1:1 관계 매핑 (`<association>`)**:
  - `user_login` 테이블과 `user_info` 테이블처럼 1:1 관계에 있는 데이터를 한 번의 쿼리로 조회하기 위해 `JOIN`을 사용했습니다.
  - `resultMap`의 `<association>` 태그를 사용하여, 조인된 결과를 메인 DTO(`UserLoginWithInfoDTO`)에 포함된 다른 DTO(`UserInfoDTO`)에 매핑했습니다.
  - 이를 통해 객체 지향적인 방식으로 데이터를 관리할 수 있습니다. (`PostMapper.xml`, `UserLoginMapper.xml` 참고)

- **Java `record` 타입 DTO와 MyBatis 연동**:
  - 불변(immutable) 데이터를 간결하게 표현하기 위해 Java 16부터 도입된 `record` 타입을 DTO로 사용했습니다. (`UserLoginWithInfoDTO.java`, `UserInfoDTO.java`)
  - `record`는 필드 전체를 인자로 받는 생성자를 가지므로, MyBatis `resultMap`에서 `<constructor>` 태그를 사용하여 생성자 기반의 의존성 주입을 명시적으로 설정해야 합니다.
  - `<constructor>` 내의 `<arg>` 태그를 사용하여 각 생성자 인자에 해당하는 컬럼이나 `resultMap`을 지정합니다.

### 나. 동적 SQL (Dynamic SQL)

- **조건부 쿼리 (`<if>`)**:
  - 사용자의 입력값 유무에 따라 쿼리 조건을 동적으로 추가하기 위해 `<if>` 태그를 사용했습니다.
  - 예를 들어, 검색어가 있을 때만 `WHERE` 절에 `title LIKE ...` 조건을 추가할 수 있습니다. (`PostMapper.xml`의 `dynamicForeach` 쿼리 참고)

- **반복 처리 (`<foreach>`)**:
  - 여러 개의 ID 값을 받아 `IN` 절을 동적으로 생성하기 위해 `<foreach>` 태그를 사용했습니다.
  - `collection` 속성에는 파라미터로 전달된 `List` 또는 `Array`를 지정하고, `item` 속성으로 각 항목에 접근합니다.

## 3. 프로젝트 구조

```
/src/main
├── java/kr/java/join
│   ├── config/
│   │   ├── WebConfig.java       # Spring MVC 설정 (ViewResolver 등)
│   │   └── MyBatisConfig.java   # DataSource, SqlSessionFactory 등 MyBatis 연동 설정
│   ├── controller/
│   │   ├── LoginController.java   # 로그인, 사용자 정보 조회 처리
│   │   ├── PostController.java    # 게시글 조회 처리
│   │   └── DynamicController.java # 동적 SQL 예제 처리
│   └── model/
│       ├── dto/                 # 데이터 전송 객체 (record 타입 활용)
│       ├── mapper/              # MyBatis Mapper 인터페이스
│       └── ...
├── resources/
│   └── mapper/
│       ├── UserLoginMapper.xml  # 사용자 관련 SQL (JOIN, <association>)
│       └── PostMapper.xml       # 게시글 관련 SQL (JOIN, 동적 SQL)
└── webapp/
    └── WEB-INF/views/
        ├── index.jsp            # 메인 페이지 (로그인)
        ├── info.jsp             # 로그인 후 사용자 정보 표시 페이지
        ├── post.jsp             # 게시글 목록 표시 페이지
        └── dynamic.jsp          # 동적 SQL 결과 표시 페이지
```

## 4. 주요 기능 및 흐름

1.  **사용자 로그인 및 정보 조회**:
    - 사용자가 `index.jsp`에서 로그인하면 `LoginController`가 요청을 처리합니다.
    - `UserLoginMapper.findByUsernameWithInfo` 메소드가 호출됩니다.
    - `UserLoginMapper.xml`에서는 `user_login`과 `user_info` 테이블을 `JOIN`하여 사용자 이름, 닉네임, 이메일을 조회합니다.
    - `loginWithInfoResultMap`과 `<constructor>`를 통해 조회 결과를 `UserLoginWithInfoDTO`와 `UserInfoDTO` 레코드 객체에 매핑합니다.
    - 컨트롤러는 조회된 정보를 `info.jsp`에 전달하여 사용자에게 보여줍니다.

2.  **게시글 및 작성자 정보 조회**:
    - `PostController`는 `PostMapper`를 사용하여 게시글 목록을 조회합니다.
    - `PostMapper.xml`의 `findAllWithNickname` 쿼리는 `post` 테이블과 `user_info` 테이블을 `JOIN`하여 각 게시글의 작성자 닉네임을 함께 가져옵니다.
    - 조회 결과는 `PostWithNicknameDTO`에 매핑되어 `post.jsp`에 표시됩니다.
