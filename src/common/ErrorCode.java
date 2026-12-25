package common;

/**
 * Ma loi dung chung cho ca Hub, Client va Device.
 *
 * @author Ho ten: Vo Ngoc Duc Manh
 *         MSSV: 2380601321
 *         Lop: 23DTHE5
 */
public final class ErrorCode {

    private ErrorCode() {
    }

    public static final String BAD_JSON          = "BAD_JSON";          // ban tin khong phai JSON hop le
    public static final String UNKNOWN_TYPE      = "UNKNOWN_TYPE";      // loai ban tin khong ho tro
    public static final String NOT_AUTHENTICATED = "NOT_AUTHENTICATED"; // chua dang nhap / chua dang ky
    public static final String AUTH_FAILED       = "AUTH_FAILED";       // sai tai khoan / ma bi mat
    public static final String PARSE_FAILED      = "PARSE_FAILED";      // khong hieu cau lenh
    public static final String DEVICE_NOT_FOUND  = "DEVICE_NOT_FOUND";  // khong co thiet bi phu hop
    public static final String DEVICE_OFFLINE    = "DEVICE_OFFLINE";    // thiet bi dang offline
    public static final String INVALID_VALUE     = "INVALID_VALUE";     // gia tri ngoai pham vi
    public static final String TIMEOUT           = "TIMEOUT";           // qua han cho ACK
    public static final String INTERNAL_ERROR    = "INTERNAL_ERROR";    // loi khong xac dinh o Hub

    /** Mo ta ngan gon de hien thi cho nguoi dung. */
    public static String describe(String code) {
        if (code == null) {
            return "Loi khong xac dinh";
        }
        switch (code) {
            case BAD_JSON:          return "Ban tin khong dung dinh dang JSON";
            case UNKNOWN_TYPE:      return "Loai ban tin khong duoc ho tro";
            case NOT_AUTHENTICATED: return "Chua dang nhap hoac chua dang ky";
            case AUTH_FAILED:       return "Sai ten dang nhap hoac ma bi mat";
            case PARSE_FAILED:      return "Khong hieu cau lenh";
            case DEVICE_NOT_FOUND:  return "Khong tim thay thiet bi";
            case DEVICE_OFFLINE:    return "Thiet bi dang offline";
            case INVALID_VALUE:     return "Gia tri khong hop le";
            case TIMEOUT:           return "Thiet bi khong phan hoi (qua thoi gian cho)";
            default:                return "Loi he thong";
        }
    }
}