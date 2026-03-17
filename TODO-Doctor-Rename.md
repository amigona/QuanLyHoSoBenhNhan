# TODO-Doctor: Rename fullName to departmentName (Approved Plan)

## Status: In Progress

**Information Gathered:** See previous analysis. Plan: DTO rename, DAO add dept JOIN/populate, GUI add dept col to table+form+combos.

**Breakdown Steps:**

- [x] 1. Create this TODO.md
- [x] 2. Edit DoctorDTO.java (rename fullName → departmentName)
- [x] 3. Edit DoctorDAO.java (add JOIN departments, SELECT de.name AS department_name, setDepartmentName in mapToDTO)
- [x] 3.5. Added DepartmentDTO/DAO.findAllDTO/BUS.getAllDTO
- [x] 4. Edit DoctorGUI.java (add Department JComboBox to form, load from DepartmentBUS.getAllDTO(), table cols add \"Department\" at index 2, loadTable use d.getDepartmentName() at col 2, update loadSelectedRow col indices)
- [ ] 5. Test compile & run
- [ ] 6. Complete
- [ ] 5. Update TODO progress

- [ ] 4. Edit DoctorGUI.java (add Department JComboBox to form, load from DepartmentBUS.getAllDTO(), table cols add \"Department\", loadTable use d.getDepartmentName(), update getFormData/loadSelectedRow col indices/actions)
- [ ] 5. Update TODO progress
- [ ] 6. Test compile: mvn clean compile
- [ ] 7. Test run: Check DoctorGUI table shows Username/Department/Specialization/License/Status, form allows select Dept, search works
- [ ] 8. Complete task

**Notes:** Department via spec.department_id. Add DepartmentBUS.getAllDTO()/DAO if missing. Proceed step-by-step confirming each edit success.
