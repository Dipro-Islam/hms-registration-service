# registration-service

Patient registration service for SOMCH project

## Docker Configuration

#### Build docker image
sudo docker build -f Dockerfile -t registration-service .

#### Run docker image in dev server
sudo docker run --name reg1-service -d -p 9710:9710 registration-service

#### Tagging docker image
sudo docker tag registration-service:latest egen2021/registration-service:21v11.1

#### Uploading docker image to docker hub
sudo docker push egen2021/registration-service:21v11.1

#### Running docker image in production
sudo docker run --name registration-service-v1 -e 'spring.profiles.active=prod' -d -p 9710:9710 egen2021/registration-service:21v11.1


#### Running Redis Container
sudo docker run --name redis-container-name -d -p 6379:6379  redis



