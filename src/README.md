# TripSerialization — сериализация в Java

Модель данных: `Destination`, `User`, `Trip` — все реализуют `Serializable`,
у каждого указан `serialVersionUID`. `Trip` хранит вложенные объекты
`Destination` и `User`, а также поле `creationTime`, помеченное `transient`
(для обычной сериализации) и `@JsonIgnore` (для Jackson).

## TripStorage
Методы для сохранения/восстановления списка `Trip`:
- `saveBinary()` / `loadBinary()` — стандартная Java-сериализация через
  `ObjectOutputStream`/`ObjectInputStream`, сохраняет в `.ser`-файл
- `saveJson()` / `loadJson()` — сериализация в JSON через Jackson
  (`ObjectMapper` + `JavaTimeModule` для поддержки `LocalDateTime`)

## Контроль сериализации
В `Trip` переопределены `writeObject()`/`readObject()`: при десериализации
`creationTime` (не сохранённое поле) восстанавливается вручную —
присваивается текущее время.

## Результат эксперимента
- После бинарной десериализации `creationTime` получает новое значение
  (заданное в `readObject()`), отличное от исходного
- После JSON-десериализации `creationTime` равен `null` — поле полностью
  исключено аннотацией `@JsonIgnore` и никак не восстанавливается

Это показывает разницу подходов: бинарная сериализация даёт полный контроль
над восстановлением transient-полей через кастомный `readObject()`, а Jackson
с `@JsonIgnore` просто не сохраняет и не знает о таких полях вовсе.