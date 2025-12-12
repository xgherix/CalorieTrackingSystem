Calorie Tracking System

Përshkrimi
Ky projekt është një aplikacion Java + MySQL për menaxhimin e kalorive ditore dhe raportimin e shëndetit. Funksionalitetet kryesore:

-Regjistrimi dhe autentikimi i përdoruesve

-Shtimi i ushqimeve dhe aktiviteteve fizike

-Monitorimi i kufirit ditor të kalorive

-Gjenerimi i raporteve mujore për kaloritë dhe shpenzimet

-Menaxhimi i roleve dhe detyrave

Struktura e projektit:
src/
 └── main/java/com/ct/
      ├── config/              → DBConnection.java
      ├── domain/              → User.java, FoodEntry.java, Exercise.java, ...
      ├── repository/          → UserRepository.java, FoodEntryRepository.java, ...
      ├── service/             → AuthService.java, FoodService.java, ReportService.java, ...
 └── test/java/com/ct/servicetest/
      ├── AuthServiceTest.java
      ├── FoodServiceTest.java
      └── ReportServiceTest.java

Instalimi dhe ekzekutimi:

Kërkesat
-Java 17+

-Eclipse IDE ose IntelliJ

-MySQL Server

-JUnit 5 (për testim)

-EclEmma (JaCoCo) plugin në Eclipse (për coverage)

Hapat
1. Klono projektin nga GitHub:

git clone <repo-url>

2. Importo projektin në Eclipse si Maven Project ose Java Project.

3. Krijo databazën në MySQL duke ekzekutuar skriptin schema.sql.

4. Konfiguro DBConnection.java me kredencialet e tua (username, password, database).

5. Run aplikacionin nga klasa kryesore ose testet.

Unit Testing
Testet janë vendosur në paketën com.ct.servicetest. Për të ekzekutuar:

Right-click mbi klasën e testit → Run As → JUnit Test.

Rezultatet shfaqen në panelin JUnit.

Testet e implementuara
AuthServiceTest → verifikon regjistrimin dhe login e përdoruesit.

ReportServiceTest → gjeneron raportin mujor për kaloritë dhe shpenzimet.

Code Coverage
Përdoret EclEmma (JaCoCo) për të matur mbulimin e kodit nga testet.

Hapat
Right-click mbi klasën e testit → Coverage As → JUnit Test.

Paneli Coverage shfaq përqindjen e mbulimit:

Jeshile = rreshtat e testuar

Kuqe = rreshtat e pa testuar


Dorëzimi

Repo përmban:

Kodin burimor (src/main/java)

Testet (src/test/java)

Skriptin SQL (schema.sql)

README.md (ky dokument)

Kontributet e grupit

Algert → diagramet UML, testet JUnit, dokumentimi.

Adioli → implementimi i shërbimeve kryesore (AuthService, FoodService, ReportService) dhe integrimi me repository.

Ervni → krijimi i skripteve SQL (schema.sql), konfigurimi i DBConnection.java dhe testimi i databazës.