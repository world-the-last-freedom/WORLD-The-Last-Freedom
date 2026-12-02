# WORLD: The Last Freedom — облачная Windows-сборка

В репозитории есть автоматическая сборка Windows EXE через GitHub Actions.

## Как получить EXE
1. Загрузить содержимое этого проекта в новый GitHub-репозиторий с именем `WORLD-The-Last-Freedom`.
2. Открыть вкладку **Actions**.
3. Выбрать **Build Windows EXE**.
4. Нажать **Run workflow** и подтвердить запуск.
5. Дождаться зелёного статуса сборки.
6. Открыть завершённый запуск и скачать артефакт `WORLD-The-Last-Freedom-Windows-EXE`.

Внутри будет установщик `.exe`. Сборка выполняется на Windows runner GitHub Actions.

## Редактирование кода
Для работы в браузере открой репозиторий и выбери **Code → Codespaces → Create codespace**. Файлы Java находятся в `core/src/main/java` и `lwjgl3/src/main/java`.

Проект основан на LibGDX 1.13.1 и Java. Исходная игровая сцена сохранена из последнего предоставленного файла `WORLD_The_Last_Freedom_REPAIRED.caproj`.
