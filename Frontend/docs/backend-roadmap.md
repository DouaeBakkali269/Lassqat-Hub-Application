# Backend & Database Roadmap

This document outlines the plan to evolve the current frontend into a full Java Spring Boot + database stack.

## 1. Objectives
- Persist academic periods (admin managed)
- Persist sessions (create, subscribe, expire logic)
- Persist module & element catalog per academic year
- Prepare for future: resources (PDF/video/flashcards/QCM), auth, roles

## 2. Core Entities
AcademicPeriod, Module, Element, Session, SessionSubscriber, Resource, User (stub now), AuditLog (later)

## 3. Schema Highlights (PostgreSQL)
academic_periods(id, year_label, semester, period_order, start_date, end_date, label, created_at, updated_at)
modules(id, name, level, year_label, created_at)
elements(id, module_id, name)
sessions(id, title, organizer_user_id, academic_period_id, module_id, element_id, start_time, end_time, platform, link, description, status, max_attendees, created_at, updated_at)
session_subscribers(session_id, user_id, subscribed_at)
resources(id, element_id, type, title, url, meta, created_at)
users(id, name, level, major, roles)
audit_logs(id, actor_user_id, action, entity_type, entity_id, diff, created_at)

## 4. API v1 (Planned)
GET /api/periods
PUT /api/periods/bulk
GET /api/periods/current
GET /api/modules?year=&level=
GET /api/modules/{id}/elements
POST /api/sessions
GET /api/sessions?level=&periodId=&moduleId=&elementId=&after=&before=
GET /api/sessions/{id}
PATCH /api/sessions/{id}
POST /api/sessions/{id}/subscribe
DELETE /api/sessions/{id}/subscribe
GET /api/elements/{elementId}/resources
POST /api/resources
DELETE /api/resources/{id}

## 5. Validation Rules
- Periods: no overlaps, start <= end, unique (year_label, period_order)
- Sessions: start_time inside period (optional), element belongs to module, capacity respected
- Subscription: unique per (session,user), not allowed after expiry

## 6. Architecture (Spring Boot)
Layers: Controller -> Service (transactional) -> Repository -> Entity
Support: DTO mappers, validation, error handling, security placeholder

## 7. Tech Stack
Spring Boot 3.x, PostgreSQL, Flyway, Spring Data JPA, Bean Validation, (MapStruct optional), Spring Security (later), Testcontainers, JUnit 5, Micrometer

## 8. Incremental Phases
1. Periods API + Flyway migration
2. Modules & Elements endpoints + replace frontend static catalog
3. Sessions (CRUD + subscription)
4. Resources (metadata only first)
5. Auth & Roles (ADMIN for periods)
6. Observability (metrics + structured logs)

## 9. Concurrency & Consistency
- session_subscribers PK(session_id,user_id) prevents duplicate subscription
- Optional attendees_count column with optimistic locking
- Bulk period update wrapped in single transaction

## 10. Indexing
sessions(start_time), sessions(module_id,element_id), session_subscribers(session_id), academic_periods(start_date,end_date)

## 11. Coverage Query Concept
SELECT element_id, COUNT(*) FROM sessions WHERE start_time > now() - interval '30 minutes' GROUP BY element_id;

## 12. Security Staging
Phase 1: none
Phase 2: JWT (roles USER/ADMIN)
Phase 3: Session ownership enforcement
Phase 4: Rate limiting

## 13. Testing Strategy
- Unit: overlap validator
- Integration: session create + subscribe (Testcontainers)
- Contract: OpenAPI snapshot
- E2E later (Playwright)

## 14. Migration Files (Example Flyway V1)
Create tables: academic_periods, modules, elements
Seed initial periods + core modules

## 15. DTO Shapes (Example)
PeriodDTO { id, yearLabel, semester, order, startDate, endDate, label }
SessionCreateRequest { title, moduleId, elementId, startTime, platform, link?, description?, maxAttendees }
SessionResponse { id, title, startTime, status, moduleName, elementName, subscribersCount }

## 16. Observability
- Log JSON (action + entity id)
- Metrics: sessions.created, sessions.active, subscriptions.total
- Tracing (OpenTelemetry) optional later

## 17. Future Enhancements
WebSocket live updates, ICS export, scheduled status updater, audit trail, AI generation pipeline.

## 18. Immediate Action List
- Initialize Spring Boot project
- Add Flyway + V1 migration (academic_periods)
- Implement PeriodController + tests
- Wire frontend periodService to real API via env var
- Continue with modules/elements migration + endpoints

## 19. Interview Justification Angles
- Normalized schema ensures referential integrity
- Fallback strategy maintains frontend continuity
- Layered architecture isolates business logic
- DB constraints (PK/unique) enforce invariants more cheaply than code

## 20. Next Step
Implement Phase 1 (Periods API) and integrate; then iterate.

-- End of roadmap
