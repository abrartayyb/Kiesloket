# Configuring service accounts

This section covers the creation of service accounts required to deploy your project.

In summary, you will need:

- A Docker App running on your local computer used to create your Docker container images
- A Docker Hub account to publish your Docker container images
- A Render or Oege account to deploy your Docker containers

## Downloading Docker

[Docker](https://www.docker.com/) is a popular open platform for developing, shipping, and running applications. Docker enables you to separate your applications from your infrastructure to deliver software quickly.

We use Docker containers to run both your front-end and back-end applications in a PaaS platform. These containers will be deployed to the [render.com](https://render.com/) or [Oege.ie.hva.nl](https://oege.ie.hva.nl/) platform.

To install Docker into your computer:

- Go to [docker.com](https://www.docker.com/) and click the *Get Started* button
- Download and install Docker into your local computer using the appropriate button that detected your operating system

## Creating a Docker Hub Account

A practical way to deploy your docker containers with Render or Oege is to publish their images on [Docker Hub](https://hub.docker.com/). 

Creating an account is straightforward:

- Go to [hub.docker.com](https://hub.docker.com/) and click the *sign up* link
- You can use your existing *Google*, *GitHub*, or Docker Hub account
- Follow the instructions to complete the sign-up process
> You should choose a unique user name (not your email). Make sure to provide an easy-to-remember name - you'll be using this id very often.

## Creating a Render account
You can skip to [Creating an Oege account](#creating-an-oege-account) to host you application through the free Oege service

[Render](https://render.com/) is a popular PaaS (platform as a service). It has a free starter plan that provides some functionalities to explore its features. The biggest limitation of the free plan is that you have no directory to store your election data. You can start with the free plan and later a a minimal paid plan.


Creating an account is straightforward:

- Go to [render.com](https://render.com/) and click the *Get Started* button
- You can sign-up with your existing *GitHub*, *GitLab*, or *Google* account or with your email
- Follow the instructions to complete the sign-up process

## Creating an Oege account
You can skip this step if you host your app using Render.

[Oege](https://oege.ie.hva.nl/) is a free webhosting service provided by the HvA (as long as you are a student). It provides you space to publish a website, a MySQL database and the ability to host a docker images.


Creating an account is straightforward:

- Go to [Oege.ie.hva.nl](https://oege.ie.hva.nl/) and click the *aanvragen* button
- You can sign-up with your existing HvA Id and password
- Your password will be generated and send to your e-mail

## Navigation

- Next Step: [Preparing the containers](/doc/general/containers/README.md)
- Previous Step: [Preparing your Front-end application](/doc/fe/README.md)

