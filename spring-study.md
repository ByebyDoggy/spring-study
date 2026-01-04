# 学习Spring框架
## Bean配置
### 实例bean.xml编写
build bean by id
```xml
<bean id="examplePerson" class="org.byebydoggy.pojo.Person">
<property name="name" value="Example"/>
<property name="age" value="30"/>
</bean>
```
build bean by type
```xml
<bean class="org.byebydoggy.pojo.Person">
<property name="name" value="Example"/>
<property name="age" value="30"/>
</bean>
```
build bean by constructor
```xml
<!--constructor-arg-->
<bean class="org.byebydoggy.pojo.Person">
<constructor-arg name="name" value="Example"/>
<constructor-arg name="age" value="30"/>
</bean>
<!-- c namespace-->
<!-- c namespace constructor-arg-->
<bean class="org.byebydoggy.pojo.Person" c:name="Example" c:age="30"/>
```
build bean by property
```xml
<!-- p namespace-->
<!-- p namespace property-->
<bean class="org.byebydoggy.pojo.Person" p:name="Example" p:age="30"/>
```
### import bean to application context
```xml
<import resource="beans.xml"/>
```

### bean scope
singleton scope
```xml
<bean id="examplePerson" class="org.byebydoggy.pojo.Person" scope="singleton">
<property name="name" value="Example"/>
<property name="age" value="30"/>
</bean>
```

prototype scope
```xml
<bean id="examplePerson" class="org.byebydoggy.pojo.Person" scope="prototype">
<property name="name" value="Example"/>
<property name="age" value="30"/>
</bean>
```
others scope
```xml
<bean id="examplePerson" class="org.byebydoggy.pojo.Person" scope="request">
<property name="name" value="Example"/>
<property name="age" value="30"/>
</bean>
```

### auto wire
no auto wire
```xml
<!-- no auto wire-->
<bean id="examplePerson" class="org.byebydoggy.pojo.Person">
<property name="name" value="Example"/>
<property name="age" value="30"/>
<property name="address" ref="exampleAddress"/>
</bean>
```
By name
```xml
<bean id="examplePerson" class="org.byebydoggy.pojo.Person" autowire="byName">
<property name="name" value="Example"/>
<property name="age" value="30"/>
</bean>
```
By type
```xml
<bean id="examplePerson" class="org.byebydoggy.pojo.Person" autowire="byType">
<property name="name" value="Example"/>
<property name="age" value="30"/>
</bean>
```

### annotation auto wire
```java
@Autowired
private Address address;
@Resource(name="exampleAddress")
```
区别: @Autowired 是根据类型自动装配的.
而 @Resource 是根据名称自动装配的。若byname没找到再按bytype装配。


Component
```java
@Component
public class Person {
    private String name;
    private int age;
    private Address address;
}
```
表示@Component注解的类会被Spring容器扫描到, 并自动装配到应用上下文中。
Component衍生注解: Controller, Service, Repository 用于Spring MVC中


Configuration
```java
@Configuration
public class AppConfig {
    @Bean
    public Person person() {
        return new Person();
    }
}
```
表示@Configuration注解的类是一个配置类, 用于定义Bean的创建和配置。
@Bean注解的方法会被Spring容器调用, 并返回一个Bean实例。

## AOP
### 动态代理
    动态代理是指在运行时动态创建一个代理对象, 并将方法调用委托给目标对象。
    动态代理可以在不修改目标对象的情况下, 为其添加额外的功能。

### AOP 模块
1. 使用aspectj 实现AOP 
2. 使用spring aop 实现AOP

详细配置看spring-aop模块
