# TODO: Rebuild Supplier DAO/BUS/GUI like Role (100% match)

## Plan Steps:

1. [x] Update SupplierDAO.java → exact RoleDAO structure (mapResultSet, findBySupplierName, addNotDeletedCondition, remove DTO)
2. [x] Update SupplierBUS.java → exact RoleBUS (getBySupplierName, validation unique supplierName)
3. [x] Update SupplierGUI.java → exact RoleGUI (form supplierName/phone/address, EDIT lock supplierName, no status, search supplierName/phone)
4. [x] Test: mvn clean compile → BUILD SUCCESS
5. [x] [Complete]

**Supplier DAO/BUS/GUI rebuilt exactly like Role pattern. Test in app to verify CRUD flow works.**
