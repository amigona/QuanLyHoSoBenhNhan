# TODO: Implement DB-Driven Menu System

**Goal**: Menu tự sinh từ permissions DB (name as title, code prefix as key), group duplicate modules.

**Steps**:

1. [x] Edit SessionContext.java: Change to List<Permission>, load full objects in loadPermissions() - Added getPermissions() List<Permission>, getPermissionCodes() legacy, hasPermission(code).
2. [ ] Edit AdminDashboard.java: loadUserPermissions() group by module = code.split("\_")[0], use Permission.name as title
3. [ ] Remove FunctionKey dependency (import, logic)
4. [ ] Test compilation/runtime.

**Current progress**: Step 1 ✅ - Next Step 2
