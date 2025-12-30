# Deployment Workshop

## Creating Docker containers for your back-end and front-end applications

We need to configure the containers that will host the apps. Docker can build images automatically by reading the instructions from a Dockerfile. A Dockerfile is a text document that contains all the commands a user could call on the command line to assemble an image. 

You should have a Dockerfile for each app: One for the front-end and one for the back-end.

### Authenticating to Docker Hub

To publish container images to Docker Hub through the command line you should have a valid user and an access token. 

Let's first create an access token through the [Docker Hub](https://hub.docker.com/settings/security). Go to your user menu and select *Account Settings*. Then, in security, create a new access token. Provide a description to the access token (e.g. my credentials) and grant all rights to the token. 

Then, follow the on-screen instructions to log in in with the command line. Do not forget to copy the password for further usage on the terminal screen.

### Creating, Testing and Deploying a Back-end Container Image

1. Create a *Dockerfile* in the root folder of your Spring Boot application. This file should be in the same folder as your *pom.xml* file. 

This is how your Dockerfile should look like:

```
FROM openjdk:17-oracle
COPY target/*.jar my-app.jar
ENTRYPOINT ["java","-jar","my-app.jar"]
```

Here an explanation line by line:

- In the first line, we specify the base image. The command `FROM openjdk:17-oracle
` is using a base container image that contains the packages necessary to run a Java application.
- The second line copies the target jar file from the local computer to the container with a uniform name: `COPY target/*.jar my-app.jar`
- The third line tells which command should be executed after all preparations: `ENTRYPOINT ["java","-jar","my-app.jar"]`

This configuration should be enough for the majority of back-end apps. But if you need extra steps, feel free to adapt the file.

2. To build the container, you should run the build command in the root folder of your app.

```
docker build --tag <your-docker-hub-user>/<your-be-app-name>
```
Where *your-docker-hub-user* is the name of the user configured for your account, and *your-fe-app-name* is the name of your Docker image. For example, `docker build --tag mfknr/ewa-back-end .` is a valid command.

Note that if you are on one of latest macs and you want to deploy the container to Render or Oege should tell docker it should not build for the lates mac chip but for linux. This can be done by adding --platform=linux/amd64
The command should look like the below section. \-Note that you can not run the container locally any more.\- 
```
docker build --platform=linux/amd64 --tag <your-docker-hub-user>/<your-be-app-name>
```


3. Test the container locally.

If your build runs successfully, you should be able to test it locally. To run your back-end locally from a docker container, run the following command in the root folder of your app, using the terminal:

```
docker run -p 8080:8080 <your-docker-hub-user>/<your-be-app-name>
```

Where the argument `-p 8080:8080` is making a mapping of ports, meaning that port 8080 running in the container is also mapped to port 8080 of your local computer.
 
> In some cases, you want to check the folder structure of your docker container, or perform specific steps instead of running it. The command `docker run -it --entrypoint /bin/bash <your-docker-hub-user>/<your-app-name>` is telling docker to run interatively, overriding the entrypoint command and run the bash prompt instead. From this point on, you can execute shell commands inside the container. 

Here, we assume that your spring boot app is running on port 8080. For example, `docker run -p 8080:8080 mfknr/ewa-back-end` is a valid command.

If your container runs with success, you should be able to access your app from the browser: e.g. http://localhost:8080

4. Publish your image to Docker Hub. 

To publish a public image of your container, you should run:

```
docker push <your-docker-hub-user><your-be-app-name>
```

For example, `docker push mfknr/ewa-back-end` is a valid command.

If the deployment was successful, you can visualise it from the Docker Hub dashboard:

![](img/docker-hub.png)

### Creating, Testing and Deploying a Front-end Container Image

1. Create a *Dockerfile* in the root folder of your Vue application. This file should be in the same folder as your *package.json* file. 

This is how your Dockerfile should look like:

```
FROM node:alpine
RUN mkdir -p /opt/app/dist
WORKDIR /opt/app
COPY ./dist ./dist
ENTRYPOINT npx http-server -p ${PORT} ./dist
```

This file is following the *Dockerfile* syntax convention. To know more, you can refer to the [official documentation](https://docs.docker.com/engine/reference/builder/).

Here is an explanation line by line:

- In the first line, we specify the base image. The command `FROM node:alpine` is using a base container image that contains all the packages necessary to run a node application.
- The second line creates a folder to store the app files for the sake of organisation: `RUN mkdir -p /opt/app/dist`
- The third line is specifying the app folder as the working directory: `WORKDIR /opt/app`
- The fourth line is copying all content of the *dist* folder of your local app to the *dist* folder of the docker container
- The fifth line is telling which command should be executed after all preparations: `ENTRYPOINT npx http-server -p ${PORT} ./dist`. This example is using the *npx* HTTP server to expose the web application. Note that a *PORT* variable should be specified to npx when running the container. 

This configuration should be enough for the majority of front-end apps. But if you need to perform extra steps, feel free to adapt the file.

2. To build the container, you should run the following command in the root folder of your app, using the terminal, similarly to the step executed for the back-end:

```
docker build --tag <your-docker-hub-user>/<your-fe-app-name> .
```
For example, `docker build --tag mfknr/ewa-front-end .` is a valid command.

Note that if you are on one of latest macs and you want to deploy the container to Render or Oege should tell docker it should not build for the lates mac chip but for linux. This can be done by adding --platform=linux/amd64
The command should look like the below section. \_Note that you can not run the container locally any more.\_

If your build runs with success, you should be able to test it locally.

3. Test the container locally.

To run your front-end locally from a docker container, execute the following command in the root folder of your app, using the terminal:

```
docker run --env PORT=3000 -p 3000:3000 <your-docker-hub-user>/<your-fe-app-name>
```
For example, `docker run --env PORT=3000 -p 3000:3000 mfknr/ewa-front-end` is a valid command.

Where the argument `--env PORT=3000` command is setting up an environment variable needed to run the `npx` server.

If your container runs with success, you should be able to access your app from the browser: e.g. http://localhost:3000

4. Publish your image to Docker Hub. 

To publish a public image of your container, you should run:

```
docker push <your-docker-hub-user><your-fe-app-name>
```

For example, `docker push mfknr/ewa-front-end` is a valid command.