<h1 align="center">Online Wallet API</h1>

<p align="center">
A Spring Boot REST API coding assessment
</p>

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.16-brightgreen)
![H2](https://img.shields.io/badge/Database-H2-blue)

# 📖 Documentation

How to run using Docker

```text
mvn clean package
```
```text
docker compose up --build
```


## Design Choices

### Architecture

The application follows a layered architecture to separate responsibilities and improve maintainability.

```text
Controller
    │
    ▼
Service
    │
    ▼
Repository
    │
    ▼
H2 Database
```

### Authentication & Authorization

Authentication is assumed to be handled by an upstream API Gateway.

The gateway forwards the authenticated user's identifier through the `X-User-Id` HTTP header.

The application validates that:

- The `X-User-Id` header is present.
- The user exists in the local database.
- Users can only access their own wallet balance and transaction history.

### Persistence

The application uses an embedded H2 database for simplicity and portability.

Two primary entities are maintained:

- **User** – stores wallet information.
- **Transaction** – stores transfer history between users.

Friends are **not stored locally**. They are retrieved from an external API as required by the assessment.

### Exception Handling

A centralized `@RestControllerAdvice` handles all exceptions and returns a consistent error response.

Example:

```json
{
  "timestamp": "2026-07-20T20:10:15",
  "status": 404,
  "error": "Not Found",
  "message": "User not found.",
  "path": "/wallet/balance"
}
```

---

# API Specification

## Base URL

```
http://localhost:8080/api/v1/online-bank/wallet
```

---

## 1. Get Wallet Balance

Returns the authenticated user's current wallet balance.

### Endpoint

```http
GET /balance
```

### Headers

| Header | Required |
|---------|----------|
| X-User-Id | Yes |

### Response

```json
{
    "userFullName": "John Doe",
    "balance": 10000.00
}
```

---

## 2. Get Friend List

Retrieves the available friends from the external service.

### Endpoint

```http
GET /friends-list
```

### Headers

| Header | Required |
|---------|----------|
| X-User-Id | Yes |

### Response

```json
{
    "externalUserList": [
        {
            "id": 1,
            "name": "Leanne Graham",
            "username": "Bret",
            "email": "Sincere@april.biz",
            "address": {
                "street": "Kulas Light",
                "suite": "Apt. 556",
                "city": "Gwenborough",
                "zipcode": "92998-3874",
                "geo": {
                    "lat": "-37.3159",
                    "lng": "81.1496"
                }
            },
            "phone": "1-770-736-8031 x56442",
            "website": "hildegard.org",
            "company": {
                "name": "Romaguera-Crona",
                "catchPhrase": "Multi-layered client-server neural-net",
                "bs": "harness real-time e-markets"
            }
        },
        {
            "id": 2,
            "name": "Ervin Howell",
            "username": "Antonette",
            "email": "Shanna@melissa.tv",
            "address": {
                "street": "Victor Plains",
                "suite": "Suite 879",
                "city": "Wisokyburgh",
                "zipcode": "90566-7771",
                "geo": {
                    "lat": "-43.9509",
                    "lng": "-34.4618"
                }
            },
            "phone": "010-692-6593 x09125",
            "website": "anastasia.net",
            "company": {
                "name": "Deckow-Crist",
                "catchPhrase": "Proactive didactic contingency",
                "bs": "synergize scalable supply-chains"
            }
        },
        {
            "id": 3,
            "name": "Clementine Bauch",
            "username": "Samantha",
            "email": "Nathan@yesenia.net",
            "address": {
                "street": "Douglas Extension",
                "suite": "Suite 847",
                "city": "McKenziehaven",
                "zipcode": "59590-4157",
                "geo": {
                    "lat": "-68.6102",
                    "lng": "-47.0653"
                }
            },
            "phone": "1-463-123-4447",
            "website": "ramiro.info",
            "company": {
                "name": "Romaguera-Jacobson",
                "catchPhrase": "Face to face bifurcated interface",
                "bs": "e-enable strategic applications"
            }
        },
        {
            "id": 4,
            "name": "Patricia Lebsack",
            "username": "Karianne",
            "email": "Julianne.OConner@kory.org",
            "address": {
                "street": "Hoeger Mall",
                "suite": "Apt. 692",
                "city": "South Elvis",
                "zipcode": "53919-4257",
                "geo": {
                    "lat": "29.4572",
                    "lng": "-164.2990"
                }
            },
            "phone": "493-170-9623 x156",
            "website": "kale.biz",
            "company": {
                "name": "Robel-Corkery",
                "catchPhrase": "Multi-tiered zero tolerance productivity",
                "bs": "transition cutting-edge web services"
            }
        },
        {
            "id": 5,
            "name": "Chelsey Dietrich",
            "username": "Kamren",
            "email": "Lucio_Hettinger@annie.ca",
            "address": {
                "street": "Skiles Walks",
                "suite": "Suite 351",
                "city": "Roscoeview",
                "zipcode": "33263",
                "geo": {
                    "lat": "-31.8129",
                    "lng": "62.5342"
                }
            },
            "phone": "(254)954-1289",
            "website": "demarco.info",
            "company": {
                "name": "Keebler LLC",
                "catchPhrase": "User-centric fault-tolerant solution",
                "bs": "revolutionize end-to-end systems"
            }
        },
        {
            "id": 6,
            "name": "Mrs. Dennis Schulist",
            "username": "Leopoldo_Corkery",
            "email": "Karley_Dach@jasper.info",
            "address": {
                "street": "Norberto Crossing",
                "suite": "Apt. 950",
                "city": "South Christy",
                "zipcode": "23505-1337",
                "geo": {
                    "lat": "-71.4197",
                    "lng": "71.7478"
                }
            },
            "phone": "1-477-935-8478 x6430",
            "website": "ola.org",
            "company": {
                "name": "Considine-Lockman",
                "catchPhrase": "Synchronised bottom-line interface",
                "bs": "e-enable innovative applications"
            }
        },
        {
            "id": 7,
            "name": "Kurtis Weissnat",
            "username": "Elwyn.Skiles",
            "email": "Telly.Hoeger@billy.biz",
            "address": {
                "street": "Rex Trail",
                "suite": "Suite 280",
                "city": "Howemouth",
                "zipcode": "58804-1099",
                "geo": {
                    "lat": "24.8918",
                    "lng": "21.8984"
                }
            },
            "phone": "210.067.6132",
            "website": "elvis.io",
            "company": {
                "name": "Johns Group",
                "catchPhrase": "Configurable multimedia task-force",
                "bs": "generate enterprise e-tailers"
            }
        },
        {
            "id": 8,
            "name": "Nicholas Runolfsdottir V",
            "username": "Maxime_Nienow",
            "email": "Sherwood@rosamond.me",
            "address": {
                "street": "Ellsworth Summit",
                "suite": "Suite 729",
                "city": "Aliyaview",
                "zipcode": "45169",
                "geo": {
                    "lat": "-14.3990",
                    "lng": "-120.7677"
                }
            },
            "phone": "586.493.6943 x140",
            "website": "jacynthe.com",
            "company": {
                "name": "Abernathy Group",
                "catchPhrase": "Implemented secondary concept",
                "bs": "e-enable extensible e-tailers"
            }
        },
        {
            "id": 9,
            "name": "Glenna Reichert",
            "username": "Delphine",
            "email": "Chaim_McDermott@dana.io",
            "address": {
                "street": "Dayna Park",
                "suite": "Suite 449",
                "city": "Bartholomebury",
                "zipcode": "76495-3109",
                "geo": {
                    "lat": "24.6463",
                    "lng": "-168.8889"
                }
            },
            "phone": "(775)976-6794 x41206",
            "website": "conrad.com",
            "company": {
                "name": "Yost and Sons",
                "catchPhrase": "Switchable contextually-based project",
                "bs": "aggregate real-time technologies"
            }
        },
        {
            "id": 10,
            "name": "Clementina DuBuque",
            "username": "Moriah.Stanton",
            "email": "Rey.Padberg@karina.biz",
            "address": {
                "street": "Kattie Turnpike",
                "suite": "Suite 198",
                "city": "Lebsackbury",
                "zipcode": "31428-2261",
                "geo": {
                    "lat": "-38.2386",
                    "lng": "57.2232"
                }
            },
            "phone": "024-648-3804",
            "website": "ambrose.net",
            "company": {
                "name": "Hoeger LLC",
                "catchPhrase": "Centralized empowering task-force",
                "bs": "target end-to-end models"
            }
        }
    ]
}
```

---

## 3. Send Money

Transfers money from the authenticated user to another user.

### Endpoint

```http
POST /transfer
```

### Headers

| Header | Required |
|---------|----------|
| X-User-Id | Yes |

### Request Body

```json
{   
  "recipientUserId": 2,
  "amount": 21,
  "remarks": "Dinner split"
}
```

### Success Response

```json
{
    "recipientUserId": "2",
    "recipientName": "Ervin Howell",
    "referenceNumber": "TXN-B70835DF",
    "amount": 550,
    "remarks": "Dinner split",
    "status": "SUCCESS"
}
```

---

## 4. Transaction History

Returns all transactions of the authenticated user.

### Endpoint

```http
GET /wallet/transactions
```

### Headers

| Header | Required |
|---------|----------|
| X-User-Id | Yes |

### Response

```json
[
    {
        "id": 1,
        "recipientName": "Jane Smith",
        "amount": 500.00,
        "referenceNumber": "TXN-202607200001",
        "status": "SUCCESS",
        "remarks": "Lunch",
        "createdAt": "2026-07-20T18:45:21"
    }
]
```

---

## 5. Transaction Details

Returns the details of a specific transaction.

### Endpoint

```http
GET /wallet/transactions/{referenceNumber}
```

### Headers

| Header | Required |
|---------|----------|
| X-User-Id | Yes |

### Response

```json
{
    "id": 1,
    "sender": {
        "id": 1,
        "firstName": "JJ",
        "lastName": "Rojo",
        "email": "jj.rojo@email.com",
        "balance": 9979.00,
        "createdAt": "2026-07-21T17:50:13.76615",
        "fullName": "JJ Rojo"
    },
    "recipientExternalId": "2",
    "recipientName": "Ervin Howell",
    "amount": 21.00,
    "referenceNumber": "TXN-0AB92CD3",
    "remarks": "Dinner split",
    "status": "SUCCESS",
    "createdAt": "2026-07-21T17:50:18.39"
}
```

---

# Class Diagram



---

# Sequence Diagram


---

## Assumptions

- Authentication is handled by an upstream gateway.
- The gateway always forwards the authenticated user's identifier using the `X-User-Id` header.
- Friend information is retrieved from an external service and is not persisted locally.
- The application seeds a default user on startup for demonstration purposes.
- H2 is used as an in-memory database for simplicity during development and testing.


