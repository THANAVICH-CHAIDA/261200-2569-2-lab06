// สายอาชีพโจมตี
class Warrior extends BaseCharacter implements Attacker {

    /**
     *
     * Preconditions: name != null
     *
     * Postconditions: คืนค่าอ็อบเจกต์ Warrior ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ของตัวละคร (hp = 150, attack = 25, defense = 10, speed = 5.0)
     */
    public Warrior(String name) {
        super(name, 150, 25, 10, 5.0); // ส่งค่าเริ่มต้นไปให้ BaseCharacter
    }

    /**
     * Preconditions: target != null
     *
     * Postconditions: ไม่มีเพราะเป็น void
     *
     * Side Effects: เรียกใช้ target.takeDamage(attack) เพื่อลดพลังชีวิตของเป้าหมาย และแสดงผลข้อความทางหน้าจอ
     */
    @Override
    public void attack(Character target) {
        System.out.println(name + " ฟันดาบใส่ " + target.getName());
        target.takeDamage(attack);
    }

    /**
     * Preconditions: ไม่มี
     *
     * Postconditions: ไม่มีเพราะเป็น void
     *
     * Side Effects: เปลี่ยนค่าฟิลด์ isGuarding = true และแสดงผลข้อความทางหน้าจอ
     */
    @Override
    public void guard() {
        isGuarding = true;
        System.out.println(name + " ยกโล่ตั้งการ์ด!");
    }
}
