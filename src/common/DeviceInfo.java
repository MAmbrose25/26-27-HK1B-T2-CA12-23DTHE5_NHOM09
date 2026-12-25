package common;

/**
 * Thong tin va trang thai cua mot thiet bi. Cac truong dung volatile vi nhieu luong cung doc/ghi.
 *
 * @author Ho ten: Vo Ngoc Duc Manh
 *         MSSV: 2380601321
 *         Lop: 23DTHE5
 */
public class DeviceInfo {

    private String id;     // vi du: light_living_room
    private String name;   // vi du: Den phong khach
    private String room;   // vi du: living_room
    private String type;   // light / fan / ac
    private volatile boolean on;
    private volatile int value;      // nhiet do (ac) hoac toc do (fan); den thi bo qua
    private volatile boolean online;

    /** Gson can constructor khong tham so. */
    public DeviceInfo() {
    }

    public DeviceInfo(String id, String name, String room, String type) {
        this.id = id;
        this.name = name;
        this.room = room;
        this.type = type;
    }

    /** Tao id theo quy uoc loai_phong, vi du makeId("light","living_room") -> light_living_room. */
    public static String makeId(String type, String room) {
        return type + "_" + room;
    }

    /** Ban sao de gui di (tranh luong khac sua trong luc dang chuyen thanh JSON). */
    public DeviceInfo copy() {
        DeviceInfo d = new DeviceInfo(id, name, room, type);
        d.on = this.on;
        d.value = this.value;
        d.online = this.online;
        return d;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public boolean isOn() { return on; }
    public void setOn(boolean on) { this.on = on; }

    public int getValue() { return value; }
    public void setValue(int value) { this.value = value; }

    public boolean isOnline() { return online; }
    public void setOnline(boolean online) { this.online = online; }

    @Override
    public String toString() {
        return name + " [" + id + "] " + (online ? "online" : "offline")
                + ", " + (on ? "ON" : "OFF") + ", value=" + value;
    }
}