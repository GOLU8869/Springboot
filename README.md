# DevConnect Group B API

## Run locally

Requires Java 17+, Maven, and PostgreSQL. Create a local database and user, then set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` (or edit `src/main/resources/application.properties`). Do not commit credentials. Run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`). The API listens on port 8080.

## Endpoints

All routes use `/api/v1`. Developers: `POST/GET /developers`, `GET /developers/{id}`, `PUT/PATCH /developers/{id}`, `GET /developers/search?skill=Java`. Projects: `POST/GET /projects`, `GET /projects/{id}`, `PUT/PATCH /projects/{id}`, `GET /projects/by-developer/{developerId}`, and `GET /projects/search?skill=Java`.

Create developer accepts name, email, phoneNumber, bio, yearsOfExperience, gitHubUrl and linkedInUrl. Updates additionally support city and skillIds. Developer responses include id, profile fields, skill names, and server timestamps. Project requests accept title, description, status (`OPEN`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`), ownerId, and skillIds; responses include project ID, owner ID, skill names, and server timestamps. PATCH omits unchanged properties; explicit null is treated as unchanged. PUT fully replaces editable fields; IDs and timestamps are server controlled. Related developers are represented by ID.

## API verification checklist

- [ ] Create developer/project, then retrieve each by ID and list all.
- [ ] PUT each record and verify all editable fields are replaced.
- [ ] PATCH one field and confirm all omitted fields remain unchanged; check explicit null behavior.
- [ ] Search developers using a matching and nonmatching skill.
- [ ] Retrieve projects by owner/member developer ID; confirm duplicate projects are returned once.
- [ ] Check unknown IDs and duplicate developer email/phone conflicts.
- [ ] Restart the application and confirm records persist in PostgreSQL.
- [ ] Confirm JSON contains DTO fields only and no recursive entity relationships.

No live database/API checks have been run in this environment.
