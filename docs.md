--Spring Framework Basics--
-------------------------------------------------------
 ClassPathXmlApplicationContext is a container which will load the beans defined in the XML file
ApplicationContext context  is an interface which is implemented by ClassPathXmlApplicationContext.
Beans are the objects that are managed by the Spring(Framework) IoC container.
````
ApplicationContext context  = new ClassPathXmlApplicationContext("spring.xml");
````
Retrieving the bean from the container
How many beans are defined in the spring.xml file, those many beans will be created by the container and we can retrieve those beans using getBean() method.

````

Scopes
1. Singleton: Only one instance of the bean will be created and shared across the entire application. This is the default scope in Spring.
2. Prototype: A new instance of the bean will be created every time it is requested from
    the container.
