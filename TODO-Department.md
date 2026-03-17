# TODO: Refactor DepartmentGUI to 100% match RoleGUI structure/flow with full props (incl Status)

## Steps:

- [ ] 1. Update imports in DepartmentGUI.java
- [ ] 2. Update class fields (add cbStatus JComboBox<DepartmentStatus>, tableModel 5 cols ID/Code/Name/Desc/Status)
- [ ] 3. Implement initUI() exact layout/panels + table listener
- [ ] 4. Implement createFormPanel() with 5 fields: ID/Code/Name/Desc(JTextArea)/Status(Combo)
- [ ] 5. Implement createSearchPanel() keyword filter code/name/desc/status
- [ ] 6. Implement createActionPanel() btns + listeners
- [ ] 7. Implement createTablePanel() 5 cols
- [ ] 8. Implement loadTable() + loadTable(List)
- [ ] 9. Implement getFormData() 5 fields
- [ ] 10. Implement CRUD: insert(add)/update/delete
- [ ] 11. Implement search(), loadSelectedRow(), reset(), setMode()
- [ ] 12. Mark complete, test

✅ All steps complete: DepartmentGUI refactored to match RoleGUI structure/flow + full props incl Status (5 fields, search filter status).
