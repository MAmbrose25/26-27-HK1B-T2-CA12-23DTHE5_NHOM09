package common;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.UUID;

/**
 * Khung ban tin JSON dung chung. Moi ban tin la 1 dong JSON.
 * <p>
 * Quy tac ID: CMD, SET co id moi; ACK/ERROR tra loi lai dung id cua yeu cau tuong ung.
 * Hub tu tao id rieng khi gui SET xuong thiet bi (id cua Client co the trung nhau giua cac Client).
 *
 * @author Ho ten: Vo Ngoc Duc Manh
 *         MSSV: 2380601321
 *         Lop: 23DTHE5
 */
public class Message {

    private String id;
    private String type;
    private String sender;
    private String target;
    private String action;
    private JsonObject payload;
    private String status;     // OK / ERROR (dung cho ACK va ERROR)
    private String errorCode;  // xem ErrorCode
    private long timestamp;

    /** Gson can constructor khong tham so. */
    public Message() {
        this.timestamp = System.currentTimeMillis();
    }

    // ================= Phuong thuc tao ban tin =================

    /** Sinh ma yeu cau ngan, du khac nhau trong pham vi do an. */
    public static String newId() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    /** Ban tin moi voi id tu sinh. */
    public static Message create(String type, String sender) {
        Message m = new Message();
        m.id = newId();
        m.type = type;
        m.sender = sender;
        return m;
    }

    /** Ban tin dung cho PING / PONG, khong can id duy nhat. */
    public static Message ping(String sender) {
        return create(ProtocolConstants.TYPE_PING, sender);
    }

    public static Message pong(String sender) {
        return create(ProtocolConstants.TYPE_PONG, sender);
    }

    /** Client gui cau lenh van ban den Hub. */
    public static Message cmd(String sender, String text) {
        Message m = create(ProtocolConstants.TYPE_CMD, sender);
        m.target = ProtocolConstants.ROLE_HUB;
        m.put(ProtocolConstants.KEY_TEXT, text);
        return m;
    }

    /** ACK thanh cong, tra loi lai cho nguoi gui yeu cau, cung id voi yeu cau. */
    public static Message ack(Message request, String sender) {
        Message m = new Message();
        m.id = (request != null) ? request.id : null;
        m.type = ProtocolConstants.TYPE_ACK;
        m.sender = sender;
        m.target = (request != null) ? request.sender : null;
        m.action = (request != null) ? request.action : null;
        m.status = ProtocolConstants.STATUS_OK;
        return m;
    }

    /** Phan hoi loi, cung id voi yeu cau (request co the null neu khong doc duoc ban tin). */
    public static Message error(Message request, String sender, String errorCode, String text) {
        Message m = new Message();
        m.id = (request != null) ? request.id : null;
        m.type = ProtocolConstants.TYPE_ERROR;
        m.sender = sender;
        m.target = (request != null) ? request.sender : null;
        m.status = ProtocolConstants.STATUS_ERROR;
        m.errorCode = errorCode;
        m.put(ProtocolConstants.KEY_MESSAGE, text != null ? text : ErrorCode.describe(errorCode));
        return m;
    }

    // ================= Payload =================

    private JsonObject payloadOrCreate() {
        if (payload == null) {
            payload = new JsonObject();
        }
        return payload;
    }

    public Message put(String key, String value) {
        payloadOrCreate().addProperty(key, value);
        return this;
    }

    public Message put(String key, int value) {
        payloadOrCreate().addProperty(key, value);
        return this;
    }

    public Message put(String key, boolean value) {
        payloadOrCreate().addProperty(key, value);
        return this;
    }

    /** Dat doi tuong bat ky (DeviceInfo, List&lt;DeviceInfo&gt;...) vao payload. */
    public Message putObject(String key, Object value) {
        payloadOrCreate().add(key, JsonHelper.toTree(value));
        return this;
    }

    public boolean has(String key) {
        return payload != null && payload.has(key) && !payload.get(key).isJsonNull();
    }

    public String getString(String key) {
        return getString(key, null);
    }

    public String getString(String key, String defaultValue) {
        if (!has(key)) {
            return defaultValue;
        }
        JsonElement e = payload.get(key);
        return e.isJsonPrimitive() ? e.getAsString() : defaultValue;
    }

    public int getInt(String key, int defaultValue) {
        if (!has(key)) {
            return defaultValue;
        }
        try {
            return payload.get(key).getAsInt();
        } catch (RuntimeException ex) {
            return defaultValue;
        }
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        if (!has(key)) {
            return defaultValue;
        }
        try {
            return payload.get(key).getAsBoolean();
        } catch (RuntimeException ex) {
            return defaultValue;
        }
    }

    /** Doc 1 doi tuong trong payload, tra null neu thieu hoac sai dinh dang. */
    public <T> T getObject(String key, Class<T> clazz) {
        if (!has(key)) {
            return null;
        }
        return JsonHelper.fromTree(payload.get(key), clazz);
    }

    // ================= Getter / Setter =================

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getTarget() { return target; }
    public void setTarget(String target) { this.target = target; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public JsonObject getPayload() { return payload; }
    public void setPayload(JsonObject payload) { this.payload = payload; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getErrorCode() { return errorCode; }
    public void setErrorCode(String errorCode) { this.errorCode = errorCode; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public boolean isType(String t) {
        return t != null && t.equals(type);
    }

    @Override
    public String toString() {
        return JsonHelper.toJson(this);
    }
}