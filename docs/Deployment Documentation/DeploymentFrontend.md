# Frontend Deployment

## 1. Introduction
In this document, the deployment of the frontend part of the application on the **Oege** will be described.
---

## 2. Requirements
To deploying the frontend, you will need to have the following:
- Docker
- Docker Hub Account
- Oege account
---

## 3. Deployment Environment
The frontend side will be hosted on **Oege** with the following configuration:

- Host: `oege.ie.hva.nl

- Connecting method: SSH
- Port: 22
- SSH Client: PuTTY
- Containerization platform: Docker (rootless)
---

### 4 Establishing an SSH Connection
An SSH connection
For the deployment of the frontend, there needs to be an SSH connection to Oege.
Steps:
1. Open Putty
2. Configure
- Host Name: `oege.ie.hva.nl
- Port: 22
- Connection type: SSH 
3. Click Open 
4. Log in with your HvA login information 
---

## 5 installing Docker on Oege
Download Docker and make an account.

To ensure Docker continues running after logout or reboot, the following commands are executed:
`loginctl enable-linger $(whoami)`
`systemctl --user enable docker`
This allows Docker containers to restart automatically.

---

## 6 Build configuration
The frontend is built locally using npm
The build command is defined in Package.json:
`npm run build`
If this step has not been completed yet, the preparation documentation should be followed first:
(Preparing the Front-end application)[Preparing you Front-end application.md]

---


## 7 Docker image creating
A Docker image is created locally for the frontend application using a Dockerfile
The image contains:

The production build of the frontend
The Node.js server configuration
The startup command (npm start)

The Docker image is built locally using:
`docker build --tag <your-docker-hub-user>/<your-be-app-name(electionsfrontend for example)>`

---

## 8 Testing the docker container locally
Before deployin the image to Oege, teat the container locally:
`docker run --env PORT=8082 -p 8082:8082 abraraltayyb/electionsfrontend`

if the container runs succesfully, the frontend can be accessed via:
`http://localhost:8082`

## 9 Pushing the image to Docker hub
After succesful locl testin, the Docker image is pushed to Docker Hub
`docker push abraraltayyb/electionsfrontend`
or go to the Docker app and push your image.
To do that:
1. Click on the image
2. The click on the dropdown next to `run`
3. Click on `puck to Docker hub`

## 10 Running the frontend on Oege
After the image has been published to Docker Hub, the frontend is deployed on Oege.
First, log in with the following user:
username: bosm29
password: ++47E0GMDgOlIX 

then, the frontend image is downloaded from Docker Hub to the Oege server:
`docker pull <your-docker-hub-user><your-fe-app-name>`

To ensure that Docker contains keep running after logout, the following commands are executed:
`loginctl enable-linger $(whoami)`
`systemctl --user enable docker`

The frontend container is started using the following command:
`docker run -d --restart=always --name <myContainerName> -p 0.0.0.0:<Oege port>:<exposed port> <your-docker-hub-user><your-fe-app-name>`
