package examly.entity;

public class Equipment {
    private int equipmentId;
    private String name;
    private String type;
    private int quantity;
    private String status;  // e.g., Working / Under Maintenance

    public Equipment() {}

    public Equipment(int equipmentId, String name, String type, int quantity, String status) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.status = status;
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    @Override
    public String toString(){
         return equipmentId + " | " + name + " | " + type + " | " + quantity + "|"+status;
    }
}
