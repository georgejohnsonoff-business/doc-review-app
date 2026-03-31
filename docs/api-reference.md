# API Reference

This document describes the available REST API endpoints.

## Health Check

**GET** `/api/v1/health`

Returns the service health status.

**Response:**
```json
{ "status": "ok" }
```

---

## Members

### Enrol Member

**POST** `/api/v1/members/enroll`

Enrols a new loyalty member.

**Request Body:**
```json
{
  "mobile": "91XXXXXXXXXX",
  "firstName": "John",
  "lastName": "Doe"
}
```

**Response:**
```json
{
  "memberId": "MEM123",
  "status": "enrolled"
}
```

---

## Transactions

### Add Transaction

**POST** `/api/v1/transactions/add`

Adds a purchase transaction and awards loyalty points.

**Request Body:**
```json
{
  "memberId": "MEM123",
  "amount": 500.0,
  "storeCode": "STORE01"
}
```

**Response:**
```json
{
  "transactionId": "TXN456",
  "pointsAwarded": 50
}
```
