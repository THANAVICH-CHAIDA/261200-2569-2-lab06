// คลาสแม่ของอุปกรณ์เสริม
abstract class BaseAccessory implements Accessory {
    protected String name;

    public BaseAccessory(String name) {
        this.name = name;
    }

    /**
     *
     * Preconditions: name
     *
     * Postconditions: คืนค่าอ็อบเจกต์ BaseAccessory ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ name
     */

    @Override
    public String getItemName() {
        return name;
    }
    /**
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า String ซึ่งเป็นชื่อของอุปกรณ์เสริม (name)
     *
     * Side Effects: ไม่มี
     */
}
