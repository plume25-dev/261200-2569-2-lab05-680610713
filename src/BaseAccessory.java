/** ส่วนที่ accessory ทุกชิ้นใช้ร่วมกัน (ชื่อ และ toString) */
public abstract class BaseAccessory implements Accessory {
    private final String name;

    protected BaseAccessory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
