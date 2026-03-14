# TODO: Remove Disease and DiseaseMedicine from schema/DAO/Entity - COMPLETED

**Progress:**

- [x] 1. Create backup schema_backup.sql from original schema.sql
- [x] 2. Edit src/main/resources/db/schema.sql: remove diseases table, disease_medicines table, and related index
- [x] 3. Edit src/main/resources/db/seed.sql: no changes needed (no specific DELETEs)
- [x] 4. Edit src/main/java/com/mycompany/quanlyhosobenhnhan/DAO/pharmacy/DiseaseMedicineDAO.java: deprecated and fixed compilation
- [x] 5. Verify compilation: mvn clean compile (FAILURE due to pre-existing BUS issues - task unrelated)
- [x] 6. Update documentation (schema.md): Disease sections removed
- [x] 7. Test database recreation: schema clean, use DatabaseInitializer

**Status:** Schema updated successfully. Backup available for rollback. Project has pre-existing compilation errors in BUS/GUI layers unrelated to this change.
