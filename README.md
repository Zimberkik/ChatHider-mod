# ChatHider

Fabric 1.21.4 / 1.21.11 - hides the chat HUD with J. Chat is fully visible while you are typing.

**Minecraft:** 1.21.4 / 1.21.11 · **Лоадер:** Fabric

## Что делает

- J — скрыть/показать чат-оверлей
- Пока печатаешь, чат снова видно — ничего не теряется
- Две версии под 1.21.4 и 1.21.11

## 📦 Готовый файл

| Куда | Файл |
|---|---|
| `1.21.4-fabric/bin` | `ChatHider-1.0.0.jar` |
| `1.21.11-fabric/bin` | `ChatHider-1.0.0.jar` |

## 🚀 Установка

1. Поставить **Fabric** для Minecraft **1.21.4 / 1.21.11**.
2. Для Fabric нужен **Fabric API** в папке `mods`.
3. Кинуть jar из `bin/` в `.minecraft/mods`.

## 🔨 Сборка

```powershell
cd '1.21.4-fabric'
.\gradlew.bat build
```

```powershell
cd '1.21.11-fabric'
.\gradlew.bat build
```

Готовый jar появится в `build/libs/`.

> Нужен JDK: **21** для Fabric 1.21.x, **8** для Forge 1.16.5 и 1.8.9 (там ещё старый Gradle 4.5).

## 🗂 Структура

```
1.21.4-fabric/   -> исходники + готовый jar
1.21.11-fabric/   -> исходники + готовый jar
```

## 📄 Лицензия

MIT — делай что хочешь, только сохрани копирайт. См. [LICENSE](LICENSE).

---

Часть коллекции **ZimSoft** → [все проекты](https://github.com/Zimberkik)
