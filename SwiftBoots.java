// อุปกรณ์ช่วยการเคลื่อนที่
class SwiftBoots extends BaseAccessory implements MobilityAccessory {
    private double speedBonus;

    public SwiftBoots(String name, double speedBonus) {
        super(name);
        this.speedBonus = speedBonus;
    }
    /**
     *
     * Preconditions: name , speedBonus
     *
     * Postconditions: คืนค่าอ็อบเจกต์ SwiftBoots ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ name และ speedBonus
     */

    @Override
    public double getSpeedBonus() { return speedBonus; }

    /**
     *
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า double ซึ่งเป็นโบนัสความเร็ว (speedBonus)
     *
     * Side Effects: ไม่มี
     */

    @Override
    public void applyEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.speed += speedBonus;
    }
    /**
     *
     * Preconditions: wearer ต้องไม่เป็น null
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: แปลงชนิดของ wearer เป็น BaseCharacter แล้วเพิ่มค่า speed ของ wearer ตามค่า speedBonus
     */

    @Override
    public void removeEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.speed -= speedBonus;
    }
    /**
     * Preconditions: wearer ต้องไม่เป็น null
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: แปลงชนิดของ wearer เป็น BaseCharacter แล้วลดค่า speed ของ wearer ตามค่า speedBonus
     */
}
