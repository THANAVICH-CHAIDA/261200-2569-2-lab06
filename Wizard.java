// สายอาชีพใช้เวทมนตร์
class Wizard extends BaseCharacter implements Mage {
    private int mana = 100;

    /**
     *
     * Preconditions: name != null
     *
     * Postconditions: คืนค่าอ็อบเจกต์ Wizard ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ของตัวละคร (hp = 100, attack = 10, defense = 5, speed = 6.0, mana = 100)
     */
    public Wizard(String name) {
        super(name, 100, 10, 5, 6.0);
    }

    /**
     *
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า int ซึ่งเป็นค่ามานาปัจจุบันของตัวละคร (mana)
     *
     * Side Effects: ไม่มี
     */
    @Override
    public int getMana() { return mana; }

    /**
     * Preconditions: target != null
     *
     * Postconditions: ไม่มีเพราะเป็น void
     *
     * Side Effects: หาก mana >= 25 จะลดค่าฟิลด์ mana ลง 25, เรียกใช้ target.takeDamage(attack * 3) และแสดงผลข้อความทางหน้าจอ
     */
    @Override
    public void castSpell(Character target) {
        if (mana >= 25) {
            mana = mana - 25;
            System.out.println(name + " ร่ายเวทใส่ " + target.getName() + " (MP เหลือ: " + mana + ")");
            target.takeDamage(attack * 3);
        } else {
            System.out.println(name + " MP ไม่พอ!");
        }
    }

    /**
     * Preconditions: ไม่มี
     *
     * Postconditions: ไม่มีเพราะเป็น void
     *
     * Side Effects: เพิ่มค่าฟิลด์ hp ขึ้น 30, เพิ่มค่าฟิลด์ mana ขึ้น 20 และแสดงผลข้อความทางหน้าจอ
     */
    @Override
    public void heal() {
        hp = hp + 30;
        mana = mana + 20;
        System.out.println(name + " ใช้เวทฮีล! (HP: " + hp + ", MP: " + mana + ")");
    }
}
