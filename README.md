# REST API

## API Docs

- Swagger UI: `/swagger-ui.html`
- OpenAPI spec: `/openapi.yaml`
- API base path: `/api`

If you deploy with the current Tomcat Maven plugin path, the full URLs are:

- `http://localhost:9090/restServices/swagger-ui.html`
- `http://localhost:9090/restServices/openapi.yaml`

## Request Body Examples

Notes:

- `GET` and `DELETE` do not need request bodies.
- `POST` usually should not include `id`.
- `PUT /resource/{id}` uses the path id.
- Related entities are sent as `...Id`.
- `lastUpdate` and `createDate` are server-managed. Do not send them.

### Actors

]`POST /api/actors`

```json
{
  "firstName": "PENELOPE",
  "lastName": "GUINESS"
}
```

`PUT /api/actors/1`

```json
{
  "firstName": "NICK",
  "lastName": "WAHLBERG"
}
```

### Addresses

`POST /api/addresses`

```json
{
  "address": "123 Main St",
  "address2": "Apt 4",
  "district": "Cairo",
  "cityId": 1,
  "postalCode": "12345",
  "phone": "01000000000",
  "location": "POINT (31.2357 30.0444)"
}
```

`PUT /api/addresses/1`

```json
{
  "address": "456 Updated St",
  "address2": "Floor 2",
  "district": "Giza",
  "cityId": 1,
  "postalCode": "12511",
  "phone": "01011111111",
  "location": "POINT (31.2100 30.0100)"
}
```

### Categories

`POST /api/categories`

```json
{
  "name": "Action"
}
```

`PUT /api/categories/1`

```json
{
  "name": "Drama"
}
```

### Cities

`POST /api/cities`

```json
{
  "name": "Alexandria",
  "countryId": 1
}
```

`PUT /api/cities/1`

```json
{
  "name": "Cairo",
  "countryId": 1
}
```

### Countries

`POST /api/countries`

```json
{
  "name": "Egypt"
}
```

`PUT /api/countries/1`

```json
{
  "name": "United Arab Emirates"
}
```

### Customers

`POST /api/customers`

```json
{
  "storeId": 1,
  "firstName": "Ahmed",
  "lastName": "Ali",
  "email": "ahmed@example.com",
  "addressId": 1,
  "active": true
}
```

`PUT /api/customers/1`

```json
{
  "storeId": 1,
  "firstName": "Mona",
  "lastName": "Samy",
  "email": "mona@example.com",
  "addressId": 2,
  "active": true
}
```

### Films

`POST /api/films`

```json
{
  "title": "My Film",
  "description": "Sample film",
  "releaseYear": 2024,
  "languageId": 1,
  "originalLanguageId": 1,
  "rentalDuration": 5,
  "rentalRate": 4.99,
  "length": 120,
  "replacementCost": 19.99,
  "rating": "PG",
  "specialFeatures": "Trailers"
}
```

`PUT /api/films/10`

```json
{
  "title": "Updated Film",
  "description": "Updated description",
  "releaseYear": 2025,
  "languageId": 1,
  "originalLanguageId": 1,
  "rentalDuration": 7,
  "rentalRate": 5.99,
  "length": 130,
  "replacementCost": 21.99,
  "rating": "PG-13",
  "specialFeatures": "Trailers,Deleted Scenes"
}
```

### Film Actors

`POST /api/film-actors`

```json
{
  "actorId": 1,
  "filmId": 10
}
```

`PUT /api/film-actors/1/10`

```json
{
  "actorId": 1,
  "filmId": 10
}
```

### Film Categories

`POST /api/film-categories`

```json
{
  "filmId": 10,
  "categoryId": 2
}
```

`PUT /api/film-categories/10/2`

```json
{
  "filmId": 10,
  "categoryId": 2
}
```

### Inventories

`POST /api/inventories`

```json
{
  "filmId": 10,
  "storeId": 1
}
```

`PUT /api/inventories/1`

```json
{
  "filmId": 11,
  "storeId": 1
}
```

### Languages

`POST /api/languages`

```json
{
  "name": "English"
}
```

`PUT /api/languages/1`

```json
{
  "name": "Arabic"
}
```

### Payments

`POST /api/payments`

```json
{
  "customerId": 1,
  "staffId": 1,
  "rentalId": 1,
  "amount": 7.99,
  "paymentDate": "2026-04-20T12:00:00Z"
}
```

`PUT /api/payments/1`

```json
{
  "customerId": 1,
  "staffId": 1,
  "rentalId": 1,
  "amount": 9.99,
  "paymentDate": "2026-04-20T13:00:00Z"
}
```

### Rentals

`POST /api/rentals`

```json
{
  "rentalDate": "2026-04-20T12:00:00Z",
  "inventoryId": 1,
  "customerId": 1,
  "returnDate": "2026-04-22T12:00:00Z",
  "staffId": 1
}
```

`PUT /api/rentals/1`

```json
{
  "rentalDate": "2026-04-20T12:00:00Z",
  "inventoryId": 1,
  "customerId": 1,
  "returnDate": "2026-04-23T12:00:00Z",
  "staffId": 1
}
```

### Staff

`POST /api/staff`

```json
{
  "firstName": "Mona",
  "lastName": "Samy",
  "addressId": 1,
  "picture": null,
  "email": "mona@example.com",
  "storeId": 1,
  "active": true,
  "username": "mona",
  "password": "secret"
}
```

`PUT /api/staff/1`

```json
{
  "firstName": "Nora",
  "lastName": "Adel",
  "addressId": 1,
  "picture": null,
  "email": "nora@example.com",
  "storeId": 1,
  "active": true,
  "username": "nora",
  "password": "secret2"
}
```

### Stores

`POST /api/stores`

```json
{
  "managerStaffId": 1,
  "addressId": 1
}
```

`PUT /api/stores/1`

```json
{
  "managerStaffId": 2,
  "addressId": 1
}
```
