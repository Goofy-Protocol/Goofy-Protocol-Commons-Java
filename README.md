# Goofy Protocol Commons Java
Common Tools and Classes for the Goofy Protocol, designed for Spring Backends.

## Add as dependency
To add the core lib as a dependency, you need to firstly add the Github Repository to your pom.xml:
```xml
<repositories>
    <repository>
        <id>github</id>
        <name>goofy-protocol</name>
        <url>https://maven.pkg.github.com/goofy-protocol/goofy-protocol-commons-java</url>
    </repository>
</repositories>
```
Then you can add the dependency:
```xml
<dependency>
    <groupId>com.masl</groupId>
    <artifactId>goofy-protocol-commons</artifactId>
    <version>[0.1.0,)</version>
</dependency>
```
