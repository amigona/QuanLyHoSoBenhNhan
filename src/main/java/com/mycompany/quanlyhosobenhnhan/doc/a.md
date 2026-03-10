Trong SQL

Cột status lưu INT

Ví dụ bảng users

status INT

Dữ liệu trong DB sẽ như:

id	username	status
1	admin	1
2	doctor1	1
3	user1	0

DB chỉ biết số.

2️⃣ Trong Java Entity

Bạn dùng Enum

private UserStatus status;

Ví dụ:

public class User {

    private Long id;

    private String username;

    private UserStatus status;

}
3️⃣ Enum
public enum UserStatus {

    ACTIVE(1),
    INACTIVE(0),
    BLOCKED(2);

    private final int value;

    UserStatus(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }
}
4️⃣ Mapping khi lưu vào DB

Khi bạn lưu:

user.setStatus(UserStatus.ACTIVE);

DB sẽ lưu:

status = 1
5️⃣ Khi đọc từ DB

DB trả về:

status = 1

Java sẽ convert thành:

UserStatus.ACTIVE
6️⃣ Ví dụ nhiều bảng đều có status
users
status INT
appointments
status INT
billing_records
status INT

Trong code:

UserStatus
AppointmentStatus
BillingStatus

Nhưng field vẫn là:

status

➡ Đây là thiết kế backend chuẩn.