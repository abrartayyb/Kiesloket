# Preparing your Front-end application

A Vue.js application is a SPA (Single-Page Application) that runs on the client side in your browser. To make it available, you should host it in an HTTP server (e.g. NGINX, Apache HTTP Server). 

In this workshop, we use the [NPX HTTP Server](https://www.npmjs.com/package/http-server) to host the Vue.js App, a lightweight alternative to help us serve our app.

## Installing NPX

From this point, we assume that you already have a Vue.js application.

This step adds the *npx http-server* as a dependency of your application into your *package.json* file. To install it, use your terminal, go to the root folder of your app and type:

```
npm install http-server
```

## Creating a command to start the server

*Nodejs-like* applications always have a *package.json* descriptor with dependencies and commands. 

You should configure the *npm start* command to be used by the cloud provider to start your server. This command is specified in the *package.json* descriptor.

Open your *package.json* file and add the "start" command inside the "scripts" section:

```
{
  ...
  "scripts": {
    ...
    "start": "npx http-server -p ${PORT} ./dist"
    ...
  }
}
```

This command starts the NPX server using the port specified in the *$PORT* environment variable and exposes the content of the *dist* folder.

Let's make a simple test to check if everything is working fine.

## Test if the app runs locally

Open the terminal in the root folder of your project and run the following command:

```
npm run build
```

This command compiles and builds your *Vue.js* app, and creates a *dist* folder with the runnable/deployable app. This folder contains the static content that the HTTP server must expose.

Run the following command to assign a port number to the PORT environment variable. Make sure that the number is not used by other processes running on your computer:

```
export PORT=8081
```

>In Windows computers, use the set command instead: *set PORT=8081* from the command-line interface.

Now, run the command to start your server locally:

```
npm start
```

Next, we can go to [http://localhost:8081](http://localhost:8081) and see the application served from the *dist* folder.

## Environment variables

Vue has a handy solution allowing developers to create variables for different environments. The advantage is avoiding hardcoding information that would be configurable in compilation time. One example of configurable data is the REST-API addresses used by the application to communicate with the back-end server. A hardcoded address like *http://localhost:8080/rest/banks* in your source code is a sign of bad programming practice since it should be changed and recompiled when distributed to different environments.

Vue.js applications have three modes: 

* **development** is used by vue-cli-service serve
* **test** is used by vue-cli-service test:unit
* **production** is used by vue-cli-service build and vue-cli-service test:e2e

> To know more about modes and environment variables, refer to the [Vue.js documentation](https://cli.vuejs.org/guide/mode-and-env.html)

This tutorial assumes you are adding a *production* environment so your client can access your app anytime. In other words, you have distinct environments: development to run your app locally and production to run on the cloud.

> For the sake of simplicity, the test environment configuration is not covered in this tutorial. The steps to create this environment are almost identical, and you can adapt your workflow to include it if needed.

Let's first address the problem of hardcoded addresses pointing to your REST API. To do so, create two .env files: one for *development* and the other for *production*. 

**.env.development**
```
VUE_APP_API_URL=http://localhost:8080
```

The variable VUE_APP_API_URL assumes that the back-end that hosts the REST API is running in the *localhost* address. 

Oh the other hand, the VUE_APP_API_URL variable has a different value, pointing the address to another host. Here is an example with the variable pointing to a specific URL.

**.env.production**
```
VUE_APP_API_URL=https://ewa-be-app-production-production.server.app
```

> To know more about modes and environment variables, refer to the [Vue.js documentation](https://cli.vuejs.org/guide/mode-and-env.html)

### Preparing your Application to use environment variables

Now, you should refactor your application, removing all hardcoded data that could be different for each environment.

For example, the following snippet of an arbitrary service uses the *VUE_APP_API_URL* variable in an HTTP call.
Note there are two version of the sample, depending on whether you are using create-vue or vue-cli

**an arbitrary service**
```

    constructor() {
        //When using create-vue
        this.url = import.meta.env.VITE_MS_PARTY_URL + '/rest';
        //When using vue-cli
        this.url = process.env.VUE_APP_API_URL + '/rest';
    }

}
```

To finish up, you can build your application for the desired environment by adding a build script to your package.json.
When using  create-vue
```
{
  ...
  "scripts": {
    ...
    "build-production": "vite build --mode=production",
    "build-development": "vite build --mode=development",
    ...
  }
}
```
When using vue-cli
```
{
  ...
  "scripts": {
    ...
    "build-production": "vue-cli-service build --mode=production",
    "build-development": "vue-cli-service build --mode=development",
    ...
  }
}
```

The command above ca be run by

```
npm run build-development
```
```
npm run build-production
```

### Final remarks

This section shows how to prepare your Vue.js application to be deployed to the cloud. First, we covered how to start the HTTP server that will expose the files in the *dist* folder. Then, we covered the steps to adapt your application, configuring variables with different values according to the desired environment.

## Navigation

- Next Step: [Configuring service accounts](/doc/general/service-accounts/README.md)
- Previous Step: [Preparing your Back-end application](/doc/be/README.md)
- [Home](/README.md)
