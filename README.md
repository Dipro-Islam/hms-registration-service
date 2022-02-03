### run with local profile
mvn spring-boot:run -P local

### swagger
http://localhost:9014/api/v1/registration/swagger-ui/index.html

### Run instruction
1 clone somch-common , then checkout to dev branch, then run: mvn clean install
2 clone gateway-service, registry-service, registration-service and opd-service. then checkout to dev branch.
    then run: mvn spring-boot:run -P local
3 clone somch-portal , then checkout to dev branch, then run: npm start

