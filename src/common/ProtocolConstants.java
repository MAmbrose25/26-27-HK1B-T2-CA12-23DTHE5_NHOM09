package common;

/**
 * Cac hang so cua giao thuc: loai ban tin, vai tro, hanh dong, khoa payload.
 *
 * @author Ho ten: Vo Ngoc Duc Manh
 *         MSSV: 2380601321
 *         Lop: 23DTHE5
 */
public final class ProtocolConstants {

    private ProtocolConstants() {
    }

    // ===== Loai ban tin (Message.type) =====
    public static final String TYPE_REGISTER   = "REGISTER";   // thiet bi / client dang ky voi Hub
    public static final String TYPE_LOGIN      = "LOGIN";      // client dang nhap
    public static final String TYPE_CMD        = "CMD";        // Client -> Hub: lenh dieu khien (van ban)
    public static final String TYPE_SET        = "SET";        // Hub -> Device: lenh da phan tich
    public static final String TYPE_ACK        = "ACK";        // xac nhan thanh cong (cung id voi yeu cau)
    public static final String TYPE_ERROR      = "ERROR";      // phan hoi loi (cung id voi yeu cau neu co)
    public static final String TYPE_UPDATE     = "UPDATE";     // Hub -> Client: trang thai 1 thiet bi thay doi
    public static final String TYPE_STATE_SYNC = "STATE_SYNC"; // Hub -> Client: toan bo thiet bi (khi moi ket noi)
    public static final String TYPE_PING       = "PING";
    public static final String TYPE_PONG       = "PONG";

    // ===== Vai tro khi ket noi =====
    public static final String ROLE_HUB    = "HUB";
    public static final String ROLE_CLIENT = "CLIENT";
    public static final String ROLE_DEVICE = "DEVICE";

    // ===== Trang thai phan hoi (Message.status) =====
    public static final String STATUS_OK    = "OK";
    public static final String STATUS_ERROR = "ERROR";

    // ===== Hanh dong (Message.action) =====
    public static final String ACTION_ON        = "ON";
    public static final String ACTION_OFF       = "OFF";
    public static final String ACTION_SET_VALUE = "SET_VALUE"; // dat nhiet do / toc do quat
    public static final String ACTION_QUERY     = "QUERY";     // xem trang thai

    // ===== Loai thiet bi (DeviceInfo.type) =====
    public static final String DEVICE_LIGHT = "light";
    public static final String DEVICE_FAN   = "fan";
    public static final String DEVICE_AC    = "ac";

    // ===== Khoa trong payload =====
    public static final String KEY_TEXT      = "text";       // cau lenh goc cua nguoi dung
    public static final String KEY_MESSAGE   = "message";    // thong bao hien thi cho nguoi dung
    public static final String KEY_ROLE      = "role";
    public static final String KEY_USER      = "user";
    public static final String KEY_PASSWORD  = "password";
    public static final String KEY_SECRET    = "secret";     // ma bi mat khi thiet bi REGISTER
    public static final String KEY_DEVICE    = "device";     // 1 DeviceInfo
    public static final String KEY_DEVICES   = "devices";    // danh sach DeviceInfo
    public static final String KEY_DEVICE_ID = "deviceId";
    public static final String KEY_VALUE     = "value";
}