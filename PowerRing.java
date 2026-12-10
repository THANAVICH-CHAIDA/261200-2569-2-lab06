class PowerRing extends BaseAccessory implements StatBoostAccessory {
    private int atkBonus;
    private int defBonus;

    /**
     *
     * Preconditions: name != null , atkBonus >= 0, defBonus >= 0
     *
     * Postconditions: คืนค่าอ็อบเจกต์ PowerRing ที่สร้างขึ้นใหม่
     *
     * Side Effects: กำหนดค่าเริ่มต้นให้ name, atkBonus และ defBonus
     */
    public PowerRing(String name, int atkBonus, int defBonus) {
        super(name);
        this.atkBonus = atkBonus;
        this.defBonus = defBonus;
    }

    /**
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า int ซึ่งเป็นโบนัสพลังโจมตี (atkBonus)
     *
     * Side Effects: ไม่มี
     */
    @Override
    public int getAttackBonus() { return atkBonus; }


    /**
     *
     * Preconditions: ไม่มี
     *
     * Postconditions: คืนค่า int ซึ่งเป็นโบนัสพลังป้องกัน (defBonus)
     *
     * Side Effects: ไม่มี
     */
    @Override
    public int getDefenseBonus() { return defBonus; }

    /**
     *
     * Preconditions: wearer != null
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: เพิ่มค่าพลังโจมตีและพลังป้องกันของ wearer ตามค่า atkBonus และ defBonus
     */
    @Override
    public void applyEffect(Character wearer) { //wearer ถูกรับเข้ามาในฐานะที่เป็นชนิดข้อมูล Character (Interface) ซึ่งใน Interface Character มีประกาศไว้แค่ getName(), getHP()มันไม่มีตัวแปร attack กับ defense
        BaseCharacter c = (BaseCharacter) wearer; //เราจึงต้องแปลงwearer จากชนิด Character ให้กลับไปเป็น BaseCharacter ก่อน ด้วยคำสั่ง (BaseCharacter) wearer
        c.attack += atkBonus;
        c.defense += defBonus;
    }

    /**
     * Preconditions: wearer != null
     *
     * Postconditions: ไม่มี (เป็นเมธอด void)
     *
     * Side Effects: ลดค่าพลังโจมตีและพลังป้องกันของ wearer ตามค่า atkBonus และ defBonus
     */
    @Override
    public void removeEffect(Character wearer) {
        BaseCharacter c = (BaseCharacter) wearer;
        c.attack -= atkBonus;
        c.defense -= defBonus;
    }
}
