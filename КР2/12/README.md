# Практическая работа №12 · Вариант 6
Коровкин Егор Николаевич, ЭФБО-08-25

В PowerShell из каталога проекта, JDK 17 или новее
```powershell
javac -encoding UTF-8 -d out src/ru/edu/pr09/*.java
java -D"file.encoding=UTF-8" -cp out ru.edu.pr09.SelfCheck
java -D"file.encoding=UTF-8" -cp out ru.edu.pr09.Main data/sample.csv
```
Можно заменить data/sample.csv путём к своему файлу с тем же заголовком. Формат UTF-8, разделитель полей «;», десятичная точка. Кавычки и разделители внутри значений не поддерживаются.
