javac -cp "lib/mysql-connector-j-9.6.0.jar" -d out src/main/java/com/parking/*.java src/main/java/com/parking/model/*.java src/main/java/com/parking/service/*.java src/main/java/com/parking/util/*.java

java -cp "out;lib/mysql-connector-j-9.6.0.jar" com.parking.ParkingGUI