package examly.service;

import java.util.List;
import examly.entity.Equipment;

public interface EquipmentDAO {

    boolean addEquipment(Equipment eq);

    List<Equipment> getAllEquipment();

    Equipment getEquipmentById(int equipmentId);

    boolean updateEquipment(Equipment eq);

    boolean deleteEquipment(int equipmentId);

}
