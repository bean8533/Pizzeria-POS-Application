## SWE 3313: Sprint 2

### Team B.A.S.E.

### How to run
Run the prebuilt self-contained JAR from anywhere:
```bash
java -jar dist/Sprint2.jar
```
(Or double-click `Sprint2.jar` if Java is associated with `.jar` files.)

### How to build from source
Requires JDK 17+ (`javac` and `jar`):
```powershell
New-Item -ItemType Directory -Force -Path out\build, dist | Out-Null
javac -encoding UTF-8 -d out\build src\*.java
Copy-Item -Recurse -Force fonts out\build\fonts
New-Item -ItemType Directory -Force -Path out\build\images, out\build\database | Out-Null
Copy-Item -Recurse -Force "Images\base menu images" "out\build\images\base menu images"
Copy-Item -Force "Images\logo.png" "out\build\images\logo.png"
Copy-Item -Force "database\accounts.txt" "out\build\database\accounts.txt"
jar cfm dist\Sprint2.jar META-INF\MANIFEST.MF -C out\build .
```

### Example accounts
```
User: 1111111111 Pass: 123Absle#
User: 123 Pass: Aa1111$$ 
User: 222 Pass: aA1111$$ 
User: 134 Pass: Aa2222%% 
User: 124 Pass: Aa11222$
```