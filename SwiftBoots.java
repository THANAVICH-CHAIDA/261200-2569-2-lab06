// อุปกรณ์ช่วยการเคลื่อนที่
class SwiftBoots extends BaseAccessory implements MobilityAccessory {
    private double speedBonus;

    /**
     *
     * Preconditions: name != null , speedBonus >=0
     *
     * Postconditions: คืนค่าอ็อบเจกต์ SwiftBoots ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ name และ speedBonus
     */
    public SwiftBoots(String name, double speedBonus) {
        super(name);
        this.speedBonus = speedBonus;
    }

    /**
     *
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า double ซึ่งเป็นโบนัสความเร็ว (speedBonus)
     *
     * Side Effects: ไม่มี
     */
    @Override
    public double getSpeedBonus() { return speedBonus; }

    /**
     *
     * Preconditions: wearer != null
     *
     * Postconditions: ไม่มีเพราะเป็น void
     *
     * Side Effects: เพิ่มค่า speed ของ wearer ตามค่า speedbonus
     */
    @Override
    public void applyEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.speed += speedBonus;
    }

    /**
     * Preconditions: wearer != null
     *
     * Postconditions: ไม่มีเพราะเป็น void
     *
     * Side Effects: ลดค่า speed ของ wearer ตามค่า speedbonus
     */
    @Override
    public void removeEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.speed -= speedBonus;
    }
}
