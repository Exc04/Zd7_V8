package com.example.zd7_v8.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface AppDao {

    // ---------- Типы мебели ----------

    @Query("SELECT * FROM furniture_types ORDER BY category, name")
    fun furnitureTypes(): LiveData<List<FurnitureType>>

    @Query("SELECT * FROM furniture_types WHERE id = :id")
    fun furnitureTypeById(id: Int): FurnitureType?

    @Query("SELECT COUNT(*) FROM furniture_types")
    fun countFurnitureTypes(): Int

    @Insert
    fun insertFurnitureType(type: FurnitureType): Long

    @Update
    fun updateFurnitureType(type: FurnitureType)

    @Query("DELETE FROM furniture_types WHERE id = :id")
    fun deleteFurnitureType(id: Int)

    // ---------- Модели мебели ----------

    @Query("SELECT * FROM furniture_items WHERE typeId = :typeId ORDER BY model")
    fun furnitureItems(typeId: Int): LiveData<List<FurnitureItem>>

    @Query("SELECT * FROM furniture_items WHERE id = :id")
    fun furnitureItemById(id: Int): FurnitureItem?

    @Insert
    fun insertFurnitureItem(item: FurnitureItem): Long

    @Update
    fun updateFurnitureItem(item: FurnitureItem)

    @Query("DELETE FROM furniture_items WHERE id = :id")
    fun deleteFurnitureItem(id: Int)

    @Query(
        "SELECT DISTINCT p.* FROM parts p " +
            "JOIN furniture_parts fp ON fp.partId = p.id " +
            "JOIN furniture_items fi ON fi.id = fp.itemId " +
            "WHERE fi.typeId = :typeId ORDER BY p.name"
    )
    fun partsForFurnitureType(typeId: Int): LiveData<List<Part>>

    // ---------- Поставщики ----------

    @Query(
        "SELECT s.*, (SELECT COUNT(*) FROM supplier_parts sp WHERE sp.supplierId = s.id) AS partsCount " +
            "FROM suppliers s WHERE s.name LIKE '%' || :query || '%' ORDER BY s.name"
    )
    fun searchSuppliers(query: String): LiveData<List<SupplierWithCount>>

    @Query(
        "SELECT s.*, (SELECT COUNT(*) FROM supplier_parts sp WHERE sp.supplierId = s.id) AS partsCount " +
            "FROM suppliers s ORDER BY s.name"
    )
    fun suppliersWithCounts(): LiveData<List<SupplierWithCount>>

    @Query("SELECT * FROM suppliers ORDER BY name")
    fun suppliers(): LiveData<List<Supplier>>

    @Query("SELECT * FROM suppliers WHERE id = :id")
    fun supplierById(id: Int): Supplier?

    @Query("SELECT COUNT(*) FROM suppliers")
    fun countSuppliers(): Int

    @Insert
    fun insertSupplier(supplier: Supplier): Long

    @Update
    fun updateSupplier(supplier: Supplier)

    @Query("DELETE FROM suppliers WHERE id = :id")
    fun deleteSupplier(id: Int)

    // ---------- Детали ----------

    @Query(
        "SELECT p.id AS id, p.name AS name, p.material AS material, " +
            "p.weight AS weight, p.diameter AS diameter, p.price AS price, " +
            "pt.name AS typeName, GROUP_CONCAT(DISTINCT s.name) AS supplierNames " +
            "FROM parts p JOIN part_types pt ON pt.id = p.partTypeId " +
            "LEFT JOIN supplier_parts sp ON sp.partId = p.id " +
            "LEFT JOIN suppliers s ON s.id = sp.supplierId " +
            "GROUP BY p.id ORDER BY pt.name, p.name"
    )
    fun partRows(): LiveData<List<PartRow>>

    @Query(
        "SELECT p.id AS id, p.name AS name, p.material AS material, " +
            "p.weight AS weight, p.diameter AS diameter, p.price AS price, " +
            "pt.name AS typeName, s.name AS supplierNames " +
            "FROM parts p JOIN part_types pt ON pt.id = p.partTypeId " +
            "JOIN supplier_parts sp ON sp.partId = p.id " +
            "JOIN suppliers s ON s.id = sp.supplierId " +
            "WHERE sp.supplierId = :supplierId ORDER BY pt.name, p.name"
    )
    fun partsBySupplier(supplierId: Int): LiveData<List<PartRow>>

    @Query("SELECT COUNT(*) FROM parts")
    fun countParts(): Int

    @Insert
    fun insertPartType(type: PartType): Long

    @Insert
    fun insertPart(part: Part): Long

    @Insert
    fun insertSupplierPart(supplierPart: SupplierPart)

    @Insert
    fun insertFurniturePart(furniturePart: FurniturePart)

    // ---------- Клиенты ----------

    @Query("SELECT * FROM clients ORDER BY fullName")
    fun clients(): LiveData<List<Client>>

    @Query("SELECT * FROM clients WHERE id = :id")
    fun clientById(id: Int): Client?

    @Query("SELECT COUNT(*) FROM clients")
    fun countClients(): Int

    @Insert
    fun insertClient(client: Client): Long

    @Update
    fun updateClient(client: Client)

    @Query("DELETE FROM clients WHERE id = :id")
    fun deleteClient(id: Int)

    // ---------- Заказы ----------

    @Query("SELECT * FROM orders ORDER BY id DESC")
    fun orders(): LiveData<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE clientEmail = :email ORDER BY id DESC")
    fun ordersForClient(email: String): LiveData<List<OrderEntity>>

    @Query("SELECT COUNT(*) FROM orders")
    fun countOrders(): Int

    @Insert
    fun insertOrder(order: OrderEntity): Long
}
