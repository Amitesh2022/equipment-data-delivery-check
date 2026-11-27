# Equipment Data Delivery Check

Check whether requested machine data arrived with the fields and dates a maintenance team needs.

## Live demo

[Watch the recorded walkthrough](docs/demo.webm), or run both services below to try the app.

## Screenshots

![Deliveries](docs/screenshot.png)
![Record editor](docs/editor.png)

## Main features

- Search by title, owner, reference or notes. Filter by equipment family and sort by title or due date.
- Create and edit records with a checked value for expected fields.
- Review completed evidence and download a CSV of closed records.

## Technology used

Angular, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. In the project root, run `npm ci` and `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Maintenance teams and supplier reviewers need to compare an export with the agreed fields, time range and units. [Official background](https://digital-strategy.ec.europa.eu/en/factpages/data-act-explained).

## Key workflows

Log a request, find it in the queue, edit the stage and attach the evidence. Record the checks and any limitations before accepting a delivery. The workspace does not connect to equipment.

## Framework highlights

Angular uses signals, computed views and a standalone OnPush component.

## Java backend highlights

Spring Boot separates the API, service and JDBC repository. It supports list, search, create and update with input validation, clear errors and a health endpoint. H2 stores records locally.

## Architecture and state flow

The frontend reads and writes `/api/records` through its development proxy. The backend validates writes and returns the stored record. The queue, editor, guide and completed evidence have separate hash routes. CSV uses the saved records on screen.

## Accessibility and responsive behaviour

Fields have labels and visible keyboard focus. Status messages announce save results and errors. Forms and lists stack on narrow screens.

## Verification commands

- `npm test` and `npm run build`.
- `cd backend && mvn verify`.

## Structure

- `src/`: interface, state and tests.
- `backend/`: Java API, validation, data access and tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

This is a local workspace with fictional records. There is no sign-in, audit history or production integration.

## Roadmap

Add a sample-export inspector and checks for coverage gaps.
