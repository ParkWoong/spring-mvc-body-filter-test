# Servlet body filters / Servlet 본문 필터

[ENG](#eng) | [KR](#kr)

## ENG

### Project structure

```text
pom.xml
src/main/java/io/github/parkwoong/example/Application.java
src/main/java/io/github/parkwoong/example/EchoController.java
src/main/java/io/github/parkwoong/example/filter/TransactionIdFilter.java
src/main/java/io/github/parkwoong/example/filter/RequestHistoryLogger.java
src/main/java/io/github/parkwoong/example/filter/ResponseHistoryLogger.java
src/main/resources/application.properties
src/test/java/io/github/parkwoong/example/BodyFilterTest.java
```

### Code explanation

`TransactionIdFilter` keeps the `transaction_id` header or generates a UUID when absent and stores
it as a request attribute. `RequestHistoryLogger` wraps the request and replays its bytes so the controller can still read
the body. `ResponseHistoryLogger` wraps the response and copies its body back to the client.
`EchoController` gives a small endpoint for the test. The example does not store or print body
contents.

### Run and test

Use JDK 8 and Maven 3.6.3+. Run from the repository root:

```sh
java -version
mvn clean verify
mvn spring-boot:run
```

Send `POST /echo` with a text body. The tests confirm transaction ID generation/propagation
and that the same body reaches the controller and client.

#### Postman API

##### Echo a request body

**Request**

- Method: POST
- URL: http://localhost:8080/echo
- Content-Type: text/plain
- transaction_id: client-123 (optional; generated if absent)

~~~text
hello
~~~

**Response**

- Status: 200 OK

~~~text
hello
~~~

## KR

### 프로젝트 구조

```text
pom.xml
src/main/java/io/github/parkwoong/example/Application.java
src/main/java/io/github/parkwoong/example/EchoController.java
src/main/java/io/github/parkwoong/example/filter/TransactionIdFilter.java
src/main/java/io/github/parkwoong/example/filter/RequestHistoryLogger.java
src/main/java/io/github/parkwoong/example/filter/ResponseHistoryLogger.java
src/main/resources/application.properties
src/test/java/io/github/parkwoong/example/BodyFilterTest.java
```

### 코드 설명

`TransactionIdFilter`가 `transaction_id` 요청 헤더를 유지하거나 없으면 UUID를 생성해 요청 속성으로 저장한다.
`RequestHistoryLogger`가 요청을 감싸고 바이트를 다시 전달해 컨트롤러도 본문을 읽을 수 있게 한다.
`ResponseHistoryLogger`는 응답을 감싸고 본문을 클라이언트에 복사한다. `EchoController`는
테스트용 엔드포인트이다. 본문을 저장하거나 출력하지 않는다.

### 실행과 테스트

JDK 8, Maven 3.6.3 이상 사용. 저장소 루트에서 실행.

```sh
java -version
mvn clean verify
mvn spring-boot:run
```

`POST /echo`에 텍스트 본문 전송. 테스트는 거래 ID 생성·전달과 같은 본문이 컨트롤러와 클라이언트에 전달되는지 확인한다.

#### Postman API

##### 요청 본문 반환

**요청**

- 메서드: POST
- URL: http://localhost:8080/echo
- Content-Type: text/plain
- transaction_id: client-123 (선택; 없으면 생성)

~~~text
hello
~~~

**응답**

- 상태: 200 OK

~~~text
hello
~~~
