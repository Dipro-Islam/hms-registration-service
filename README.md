### run with local profile
mvn spring-boot:run -P local

mvn spring-boot:run -Xns:10m -P local
mvn spring-boot:run -Drun.jvmArguments="-Xmx256m" -Drun.profiles=local
mvn spring-boot:run -Drun.jvmArguments="-Xmx256m" -P local

mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xms2048m -Xmx4096m"
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-XX:+UseSerialGC -Xss1024k -XX:MaxRAM=128m"


# deploy
cd /home/somch/somch_dev/registration-service ; \
sudo docker compose -f registration-docker-compose.yml --profile dev down ; \
sudo docker image rm  shaiful365/registration-service-0.0.1 ; \
git pull ; \
mvn clean package ; \
sudo docker build -t shaiful365/registration-service-0.0.1 . ; \
sudo docker compose -f registration-docker-compose.yml --profile dev up -d

### swagger
http://localhost:9014/api/v1/registration/swagger-ui/index.html
