# Preparing your Back-end application

At this point, we assume that you already have your Spring-Boot application.

## Double checking your *pom.xml* file

Now, we should ensure that a jar executable file is generated at the end of the build process of your project. Most of the necessary information is in the *pom.xml* file in the project's root folder. 

> One recurrent error when deploying Spring-Boot web apps is informing that the packaging results in a war file. A war file is generally used to be deployed to a running app server. It is not the case for our app. A Spring-Boot application is a self-contained *jar* file started from the command line. 

Thus, If you have a `<packaging>war</packaging>` config, please change it to *jar* or remove the config to assume *jar* as default.

## H2 database configuration

We assume you are using H2, the lightweight database used for testing purposes in Spring Boot applications. If this is the case, add the below lines in your application.properties of your Spring Boot app.
Pay special attention to the following two properties:
spring.datasource.username=[enter your user name here]
spring.datasource.password=[enter your password here]
If you keep the default springboot value here (sa en empty), your database can be accessed by anyone with sprint boot knowledge.

```
# setting the database - fixed URL (otherwise spring will choose an arbitrary one)
# note: dialects are auto-detected by hibernate
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=[enter your user name here]
spring.datasource.password=[enter your password here]

# drop n create table again, good for testing, comment this in production
spring.jpa.hibernate.ddl-auto=create-drop

# used to initialise the db with data (remove this section of you don't have it)
spring.sql.init.mode=always
spring.jpa.defer-datasource-initialization=true

# turn statistics on
spring.jpa.properties.hibernate.generate_statistics=true
logging.level.org.hibernate.stat=debug

# show all queries for debugging purposes
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.org.hibernate.type=trace

# enabling h2 console
spring.h2.console.enabled=true

# allow others to connect to h2 database
spring.h2.console.settings.web-allow-others=true
```

## Navigation

- Next Step: [Preparing your Front-end application](/doc/fe/README.md)
- Previous Step: [The basics of the deployment process of web apps](/doc/general/basics/README.md)
- [Home](/README.md)
