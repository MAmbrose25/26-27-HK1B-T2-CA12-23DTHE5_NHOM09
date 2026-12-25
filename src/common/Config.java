package common;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * Cau hinh chung. Moi so lien quan toi mang deu dat o day de khong viet cung rai rac.
 *
 * @author Ho ten: Vo Ngoc Duc Manh
 *         MSSV: 2380601321
 *         Lop: 23DTHE5
 */
public final class Config {

    private Config() {
    }

    /** Dia chi Hub mac dinh; Client/Device cho phep nhap IP khac khi chay tren nhieu may. */
    public static final String DEFAULT_HUB_HOST = "localhost";
    public static final int HUB_PORT = 9090;

    /** Bang ma dung cho moi BufferedReader / PrintWriter (tranh loi tieng Viet). */
    public static final Charset CHARSET = StandardCharsets.UTF_8;

    /** Thoi gian toi da cho thiet bi tra ACK sau khi Hub gui SET. */
    public static final int ACK_TIMEOUT_MS = 5000;

    /** Chu ky Hub gui PING. */
    public static final int HEARTBEAT_INTERVAL_MS = 5000;

    /** Qua thoi gian nay ma khong nhan duoc gi tu thiet bi thi coi la offline. */
    public static final int HEARTBEAT_TIMEOUT_MS = 15000;

    /** Thoi gian cho ket noi Socket toi Hub. */
    public static final int CONNECT_TIMEOUT_MS = 3000;

    /** Khoang gia tri hop le. */
    public static final int AC_MIN_TEMP = 16;
    public static final int AC_MAX_TEMP = 30;
    public static final int FAN_MIN_SPEED = 1;
    public static final int FAN_MAX_SPEED = 3;
}