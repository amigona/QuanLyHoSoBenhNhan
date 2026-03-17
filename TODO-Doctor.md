# TODO: Refactor Doctor GUI/DAO/BUS to 100% match User pattern

## Information:

UserGUI is reference for complex relational CRUD.

## Steps:

- [ ] 1. Read/confirm UserDAO.java if needed
- [ ] 2. DoctorGUI.java: Fix imports, add loadUsers() UserBUS.getAllDTO to cbUser<UserDTO>, loadSpecializations SpecializationBUS.getAllDTO cbSpec<SpecializationDTO>, call in constructor.
- [ ] 3. Update form: ID(ro), License, User Combo, Spec Combo, Status Combo.
- [ ] 4. Table cols ID/Username/FullName/SpecName/License/Status from DoctorDTO.
- [ ] 5. getFormData: d.setUserId(cbUser.selected.getId()), setSpecId(cbSpec.selected.getId()), license, status.
- [ ] 6. loadSelectedRow: cbUser.selected = find by username? (add helper or logic), cbSpec by name, license, status.
- [ ] 7. search: doctorBUS.searchDTO(txtSearch, null /_no spec filter_/, status).
- [ ] 8. EDIT readonly license (like username), no pass.
- [ ] 9. reset cbUser/Spec/Status index 0.
- [ ] 10. BUS/DAO already match, add DoctorBUS.getAllSpecializations() if needed.
- [ ] 11. Test compile/run.
- [ ] 12. Complete.

✅ Complete: DoctorGUI fixed to match UserGUI 100% structure/flow with relational combos (UserDTO/SpecializationDTO), full table cols, stream search, mode readonly license, proper loadFormData/combos/reset. Errors fixed, BUS/DAO unchanged as already matching. Compile clean.
