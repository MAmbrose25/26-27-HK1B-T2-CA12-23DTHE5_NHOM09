package common;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Chuyen doi Message / DeviceInfo <-> JSON. Gson an toan khi dung chung giua nhieu luong.
 * toJson tra ve dung 1 dong (khong xuong dong), nen dung voi readLine().
 *
 * @author Ho ten: Vo Ngoc Duc Manh
 *         MSSV: 2380601321
 *         Lop: 23DTHE5
 */
public final class JsonHelper {

    // Khong goi setPrettyPrinting() de ban tin luon nam tren 1 dong.
    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    private static final Type DEVICE_LIST_TYPE = new TypeToken<List<DeviceInfo>>() { }.getType();

    private JsonHelper() {
    }

    /** Message -> chuoi JSON 1 dong. */
    public static String toJson(Message m) {
        return GSON.toJson(m);
    }

    /**
     * Chuoi JSON -> Message. Tra ve null neu dong rong, sai JSON hoac thieu "type".
     * Nguoi goi nen kiem tra null va tra ve ERROR(BAD_JSON) hoac ghi log.
     */
    public static Message fromJson(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }
        try {
            Message m = GSON.fromJson(line, Message.class);
            if (m == null || m.getType() == null || m.getType().isEmpty()) {
                return null;
            }
            return m;
        } catch (JsonParseException ex) {
            return null;
        }
    }

    // ===== Ho tro payload =====

    public static JsonElement toTree(Object value) {
        return GSON.toJsonTree(value);
    }

    public static <T> T fromTree(JsonElement element, Class<T> clazz) {
        try {
            return GSON.fromJson(element, clazz);
        } catch (JsonParseException ex) {
            return null;
        }
    }

    /** Doc danh sach thiet bi tu payload cua STATE_SYNC. Khong bao gio tra null. */
    public static List<DeviceInfo> getDeviceList(Message m) {
        if (m == null || !m.has(ProtocolConstants.KEY_DEVICES)) {
            return new ArrayList<>();
        }
        try {
            List<DeviceInfo> list = GSON.fromJson(
                    m.getPayload().get(ProtocolConstants.KEY_DEVICES), DEVICE_LIST_TYPE);
            return list != null ? list : new ArrayList<DeviceInfo>();
        } catch (JsonParseException ex) {
            return new ArrayList<>();
        }
    }
}