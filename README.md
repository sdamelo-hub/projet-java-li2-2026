# projet-java-li2-2026 (UNIV-SCHEDULER)

Application desktop Java Swing + Hibernate + MySQL pour la gestion des salles, créneaux, réservations et emplois du temps universitaires.

## Prérequis

- Java JDK 17+ (`javac`, `java`)
- MySQL 8+ avec une base de données `univ_scheduler` (voir `resources/hibernate.cfg.xml` / `src/main/resources/hibernate.cfg.xml`)

## Compilation

```powershell
mkdir out -Force
$files = Get-ChildItem -Path ".\src\main\java" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -cp ".\lib\*" -d ".\out" $files
```

## Lancement

```powershell
java -cp ".\out;.\lib\*;.\src\main\resources" ProjetUniv_scheduler.Mesclasses.LoginFrame
```
