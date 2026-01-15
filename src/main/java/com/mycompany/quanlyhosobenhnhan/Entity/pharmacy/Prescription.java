package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;

public class Prescription extends BaseEntity {

    private int recordId;
    private String note;

    public Prescription() {
        super();
    }

    public Prescription(int recordId) {
        super();
        this.recordId = recordId;
    }

    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
