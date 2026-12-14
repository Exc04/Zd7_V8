package com.example.zd7_v8.data

/**
 * Начальное заполнение базы данных.
 * Фотографии мебели лежат в res/drawable и загружаются через Picasso.
 */
object SeedData {

    fun ensureSeeded(db: AppDatabase) {
        val dao = db.dao()
        if (dao.countFurnitureTypes() > 0) return

        // ---------- Типы мебели ----------
        val types = listOf(
            FurnitureType(
                name = "Кровать «Annibale Colombo»",
                category = "Кровати",
                imageUrl = "res:furniture_1",
                description = "Двуспальная кровать из массива дерева с мягким изголовьем.",
                price = 171000.0
            ),
            FurnitureType(
                name = "Диван «Annibale Colombo»",
                category = "Диваны",
                imageUrl = "res:furniture_2",
                description = "Трёхместный диван с премиальной обивкой.",
                price = 225000.0
            ),
            FurnitureType(
                name = "Столик «African Cherry»",
                category = "Столы",
                imageUrl = "res:furniture_3",
                description = "Прикроватный столик из вишнёвого дерева.",
                price = 27000.0
            ),
            FurnitureType(
                name = "Кресло «Knoll Saarinen»",
                category = "Кресла",
                imageUrl = "res:furniture_4",
                description = "Офисное кресло с эргономичной спинкой.",
                price = 45000.0
            ),
            FurnitureType(
                name = "Стол с зеркалом",
                category = "Столы",
                imageUrl = "res:furniture_5",
                description = "Стол из дерева с зеркалом для ванной комнаты.",
                price = 72000.0
            ),
            FurnitureType(
                name = "Шкаф «Классик»",
                category = "Шкафы",
                imageUrl = "res:furniture_6",
                description = "Двухдверный шкаф с полками и штангой для одежды.",
                price = 41900.0
            ),
            FurnitureType(
                name = "Стул «Вена»",
                category = "Стулья",
                imageUrl = "res:furniture_7",
                description = "Лёгкий стул с деревянным каркасом.",
                price = 6900.0
            )
        )
        types.forEachIndexed { index, type ->
            type.id = index + 1
            dao.insertFurnitureType(type)
        }

        // ---------- Модели мебели ----------
        val items = listOf(
            FurnitureItem(typeId = 1, model = "Осло 160×200", price = 171000.0, description = "Двуспальная кровать, массив бука"),
            FurnitureItem(typeId = 1, model = "Осло 180×200", price = 189000.0, description = "Двуспальная кровать увеличенного размера"),
            FurnitureItem(typeId = 2, model = "Комфорт 3-местный", price = 225000.0, description = "Диван с механизмом «еврокнижка»"),
            FurnitureItem(typeId = 2, model = "Комфорт 2-местный", price = 179000.0, description = "Компактный диван для гостиной"),
            FurnitureItem(typeId = 3, model = "Дуб 60×60", price = 27000.0, description = "Столик с одной полкой"),
            FurnitureItem(typeId = 4, model = "Офисное", price = 45000.0, description = "Кресло с регулировкой высоты"),
            FurnitureItem(typeId = 6, model = "Классик 2-дверный", price = 41900.0, description = "Шкаф с двумя дверцами"),
            FurnitureItem(typeId = 7, model = "Вена", price = 6900.0, description = "Стул для кухни")
        )
        items.forEachIndexed { index, item ->
            item.id = index + 1
            dao.insertFurnitureItem(item)
        }

        // ---------- Типы деталей ----------
        val partTypeNames = listOf("Гайки", "Шайбы", "Болты", "Винты")
        partTypeNames.forEachIndexed { index, name ->
            dao.insertPartType(PartType(id = index + 1, name = name))
        }

        // ---------- Детали с характеристиками ----------
        val parts = listOf(
            Part(id = 1, partTypeId = 1, name = "Гайка М8", material = "Сталь", weight = 12.0, diameter = 8.0, price = 12.0),
            Part(id = 2, partTypeId = 1, name = "Гайка М10", material = "Сталь", weight = 18.0, diameter = 10.0, price = 16.0),
            Part(id = 3, partTypeId = 2, name = "Шайба 8", material = "Сталь", weight = 5.0, diameter = 8.0, price = 3.0),
            Part(id = 4, partTypeId = 2, name = "Шайба 10", material = "Сталь", weight = 7.0, diameter = 10.0, price = 5.0),
            Part(id = 5, partTypeId = 3, name = "Болт М8×40", material = "Сталь", weight = 28.0, diameter = 8.0, price = 22.0),
            Part(id = 6, partTypeId = 3, name = "Болт М10×60", material = "Сталь", weight = 45.0, diameter = 10.0, price = 34.0),
            Part(id = 7, partTypeId = 4, name = "Винт 4×40", material = "Латунь", weight = 9.0, diameter = 4.0, price = 7.0)
        )
        parts.forEach { dao.insertPart(it) }

        // ---------- Поставщики ----------
        val suppliers = listOf(
            Supplier(
                id = 1,
                name = "ООО «МетизТорг»",
                contact = "Иванов Сергей",
                phone = "+7 912 000-11-22",
                email = "metiz@mail.ru",
                address = "Екатеринбург, ул. Заводская, 5"
            ),
            Supplier(
                id = 2,
                name = "ИП «Фурнитура Плюс»",
                contact = "Петрова Анна",
                phone = "+7 902 333-44-55",
                email = "supplier@mebel.ru",
                address = "Екатеринбург, ул. Ленина, 10"
            ),
            Supplier(
                id = 3,
                name = "ООО «ДревПром»",
                contact = "Сидоров Павел",
                phone = "+7 922 777-88-99",
                email = "drevo@mail.ru",
                address = "Нижний Тагил, ул. Лесная, 7"
            )
        )
        suppliers.forEach { dao.insertSupplier(it) }

        // ---------- Какие поставщики какие детали поставляют ----------
        // Одна и та же деталь может поставляться разными поставщиками.
        dao.insertSupplierPart(SupplierPart(1, 1, 12.0))
        dao.insertSupplierPart(SupplierPart(2, 1, 13.0))
        dao.insertSupplierPart(SupplierPart(1, 3, 3.0))
        dao.insertSupplierPart(SupplierPart(2, 3, 4.0))
        dao.insertSupplierPart(SupplierPart(1, 5, 22.0))
        dao.insertSupplierPart(SupplierPart(2, 5, 25.0))
        dao.insertSupplierPart(SupplierPart(2, 7, 7.0))
        dao.insertSupplierPart(SupplierPart(1, 2, 16.0))
        dao.insertSupplierPart(SupplierPart(1, 4, 5.0))
        dao.insertSupplierPart(SupplierPart(1, 6, 34.0))

        // ---------- Из каких деталей состоит мебель ----------
        dao.insertFurniturePart(FurniturePart(1, 5, 8))
        dao.insertFurniturePart(FurniturePart(1, 1, 16))
        dao.insertFurniturePart(FurniturePart(1, 3, 16))
        dao.insertFurniturePart(FurniturePart(2, 5, 8))
        dao.insertFurniturePart(FurniturePart(2, 1, 16))
        dao.insertFurniturePart(FurniturePart(3, 6, 12))
        dao.insertFurniturePart(FurniturePart(3, 2, 12))
        dao.insertFurniturePart(FurniturePart(4, 6, 8))
        dao.insertFurniturePart(FurniturePart(4, 2, 8))
        dao.insertFurniturePart(FurniturePart(5, 7, 4))
        dao.insertFurniturePart(FurniturePart(6, 5, 6))
        dao.insertFurniturePart(FurniturePart(6, 3, 6))
        dao.insertFurniturePart(FurniturePart(7, 5, 10))
        dao.insertFurniturePart(FurniturePart(7, 1, 20))
        dao.insertFurniturePart(FurniturePart(8, 5, 4))
        dao.insertFurniturePart(FurniturePart(8, 3, 4))

        // ---------- Клиенты и расчёт скидок ----------
        val clients = listOf(
            Client(fullName = "Иванов Иван Иванович", email = "ivan@mail.ru", phone = "+7 912 111-22-33", totalPurchases = 120000.0),
            Client(fullName = "Петрова Анна Сергеевна", email = "anna@mail.ru", phone = "+7 902 222-33-44", totalPurchases = 320000.0),
            Client(fullName = "Сидоров Пётр Петрович", email = "petr@mail.ru", phone = "+7 922 333-44-55", totalPurchases = 25000.0),
            Client(fullName = "Демо Клиент", email = "2@mebel.ru", phone = "+7 900 000-00-00", totalPurchases = 60000.0)
        )
        clients.forEachIndexed { index, client ->
            client.id = index + 1
            dao.insertClient(client)
        }

        // ---------- Заказы (номер заказа — первичный ключ) ----------
        dao.insertOrder(
            OrderEntity(
                clientId = 1, clientName = clients[0].fullName, clientEmail = clients[0].email,
                furnitureName = "Диван «Annibale Colombo»", quantity = 1, discount = 5,
                total = 213750.0, date = "20.11.2026", status = "Выполнен"
            )
        )
        dao.insertOrder(
            OrderEntity(
                clientId = 2, clientName = clients[1].fullName, clientEmail = clients[1].email,
                furnitureName = "Шкаф «Классик»", quantity = 2, discount = 15,
                total = 71230.0, date = "01.12.2026", status = "В производстве"
            )
        )
        dao.insertOrder(
            OrderEntity(
                clientId = 1, clientName = clients[0].fullName, clientEmail = clients[0].email,
                furnitureName = "Стул «Вена»", quantity = 4, discount = 5,
                total = 26220.0, date = "05.12.2026", status = "Готов к выдаче"
            )
        )
        dao.insertOrder(
            OrderEntity(
                clientId = 3, clientName = clients[2].fullName, clientEmail = clients[2].email,
                furnitureName = "Столик «African Cherry»", quantity = 1, discount = 0,
                total = 27000.0, date = "08.12.2026", status = "Новый"
            )
        )
        dao.insertOrder(
            OrderEntity(
                clientId = 2, clientName = clients[1].fullName, clientEmail = clients[1].email,
                furnitureName = "Кровать «Annibale Colombo»", quantity = 1, discount = 15,
                total = 145350.0, date = "10.12.2026", status = "В производстве"
            )
        )
        dao.insertOrder(
            OrderEntity(
                clientId = 4, clientName = clients[3].fullName, clientEmail = clients[3].email,
                furnitureName = "Стул «Вена»", quantity = 1, discount = 5,
                total = 6555.0, date = "11.12.2026", status = "Новый"
            )
        )
        dao.insertOrder(
            OrderEntity(
                clientId = 4, clientName = clients[3].fullName, clientEmail = clients[3].email,
                furnitureName = "Шкаф «Классик»", quantity = 1, discount = 5,
                total = 39805.0, date = "12.12.2026", status = "Готов к выдаче"
            )
        )
    }
}
