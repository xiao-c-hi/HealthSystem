package com.example.entity;

public class DailyNutrientStandards {

    /**记录ID */
    private Integer id;
    /**用户ID */
    private Integer userId;
    /**记录日期 */
    private String date;
    /**年龄范围（如 0.0~0.5、1~3） */
    private String ageRange;
    /**性别：1-男，2-女，3-孕妇，4-哺乳期 */
    private Integer gender;
    /**体重（千克） */
    private Integer weight;
    /**身高（厘米） */
    private Integer height;
    /**热能（千卡） */
    private Integer energy;
    /**蛋白质（毫克） */
    private Integer protein;
    /**维生素A（国际单位） */
    private Integer vitaminA;
    /**维生素D（国际单位） */
    private Integer vitaminD;
    /**维生素E（国际单位） */
    private Integer vitaminE;
    /**维生素C（毫克） */
    private Integer vitaminC;
    /**叶酸（微克） */
    private Integer folicAcid;
    /**烟酸（毫克） */
    private Integer niacin;
    /**维生素B1（毫克） */
    private Integer vitaminB1;
    /**维生素B2（毫克） */
    private Integer vitaminB2;
    /**维生素B12（微克） */
    private Integer vitaminB12;
    /**钙（毫克） */
    private Integer calcium;
    /**磷（毫克） */
    private Integer phosphorus;
    /**碘（微克） */
    private Integer iodine;
    /**铁（毫克） */
    private Integer iron;
    /**镁（毫克） */
    private Integer magnesium;
    /**锌（毫克） */
    private Integer zinc;
    /**用户名*/
    String userName;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getAgeRange() {
        return ageRange;
    }

    public void setAgeRange(String ageRange) {
        this.ageRange = ageRange;
    }

    // 修改为Integer类型
    public Integer getGender() {
        return gender;
    }

    // 修改为Integer类型
    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public Integer getEnergy() {
        return energy;
    }

    public void setEnergy(Integer energy) {
        this.energy = energy;
    }

    public Integer getProtein() {
        return protein;
    }

    public void setProtein(Integer protein) {
        this.protein = protein;
    }

    public Integer getVitaminA() {
        return vitaminA;
    }

    public void setVitaminA(Integer vitaminA) {
        this.vitaminA = vitaminA;
    }

    public Integer getVitaminD() {
        return vitaminD;
    }

    public void setVitaminD(Integer vitaminD) {
        this.vitaminD = vitaminD;
    }

    public Integer getVitaminE() {
        return vitaminE;
    }

    public void setVitaminE(Integer vitaminE) {
        this.vitaminE = vitaminE;
    }

    public Integer getVitaminC() {
        return vitaminC;
    }

    public void setVitaminC(Integer vitaminC) {
        this.vitaminC = vitaminC;
    }

    public Integer getFolicAcid() {
        return folicAcid;
    }

    public void setFolicAcid(Integer folicAcid) {
        this.folicAcid = folicAcid;
    }

    public Integer getNiacin() {
        return niacin;
    }

    public void setNiacin(Integer niacin) {
        this.niacin = niacin;
    }

    public Integer getVitaminB1() {
        return vitaminB1;
    }

    public void setVitaminB1(Integer vitaminB1) {
        this.vitaminB1 = vitaminB1;
    }

    public Integer getVitaminB2() {
        return vitaminB2;
    }

    public void setVitaminB2(Integer vitaminB2) {
        this.vitaminB2 = vitaminB2;
    }

    public Integer getVitaminB12() {
        return vitaminB12;
    }

    public void setVitaminB12(Integer vitaminB12) {
        this.vitaminB12 = vitaminB12;
    }

    public Integer getCalcium() {
        return calcium;
    }

    public void setCalcium(Integer calcium) {
        this.calcium = calcium;
    }

    public Integer getPhosphorus() {
        return phosphorus;
    }

    public void setPhosphorus(Integer phosphorus) {
        this.phosphorus = phosphorus;
    }

    public Integer getIodine() {
        return iodine;
    }

    public void setIodine(Integer iodine) {
        this.iodine = iodine;
    }

    public Integer getIron() {
        return iron;
    }

    public void setIron(Integer iron) {
        this.iron = iron;
    }

    public Integer getMagnesium() {
        return magnesium;
    }

    public void setMagnesium(Integer magnesium) {
        this.magnesium = magnesium;
    }

    public Integer getZinc() {
        return zinc;
    }

    public void setZinc(Integer zinc) {
        this.zinc = zinc;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}