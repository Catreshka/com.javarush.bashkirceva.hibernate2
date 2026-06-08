## 1. `film_text` без foreign key на `film`
Таблица `film_text` хранит дублирующиеся данные из `film`. При этом у `film_text.film_id` нет внешнего ключа на `film.film_id`, поэтому на уровне БД не гарантируется целостность ссылок.
## 2. `rental` не хранит `store_id` (БД не может сама гарантировать, что `customer`, `inventory` и `staff` относятся к одному `store`)
