# Flatwise / Gatepass Demo MVP

A Delhi NCR stay-booking demo built with React + TypeScript, Java 21 + Spring Boot, and PostgreSQL.

## Demo safety
Payments are simulated only. No money is collected and the illustrative QR is not a UPI payment QR. Do not expose demo payment endpoints as a production payment system.

## Local setup
1. Install Java 21, Node.js 20+, and Docker Desktop.
2. Copy `.env.example` to `.env`.
3. Run `docker compose up -d db`.
4. Start backend from `backend`: `mvn spring-boot:run`.
5. Start frontend from `frontend`: `npm install && npm run dev`.
6. Open http://localhost:5173.

Backend API: `/api/properties`, `/api/bookings`, `/api/payments/demo-success`, `/api/payments/demo-failure`. The demo payment endpoints must be disabled for any production deployment and replaced with verified provider orders, signatures, webhooks, idempotency, and reconciliation.

## MVP stages
This repository starts with a property catalogue, booking creation and lookup, PostgreSQL persistence, and demo payment simulation. Authentication, host/admin access control, Cloudinary uploads, cancellation/refunds, and real payments are follow-up work.
