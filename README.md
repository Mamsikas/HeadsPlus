
![Loading beautiful image ;)](https://i.imgur.com/4DjCHmg.png)

# HeadsPlus Project

[![](https://img.shields.io/github/v/release/Errored-Innovations/HeadsPlus.svg?label=github%20release)](https://github.com/Errored-Innovations/HeadsPlus/releases)

HeadsPlus (referred to as the HeadsPlus Project on Github) is one of Spigot's most ambitious and advanced heads plugins, providing several new and unique features to servers of which have never been seen before. Minecraft's skulls are an important asset to bringing forth incredible amounts of creativity without further intervention by resource packs, mods and data packs, so HeadsPlus makes sure they are used to the best of their ability.

Currently, HeadsPlus has 21,000+ downloads, over 50 reviews (55/60) praising the plugin, 600+ live servers with 600-1200 players, and a committed developer always looking to find ways to improve the plugin even more and make it stand out even more among other plugins.

## Paper 26.3

This fork builds against Paper 26.3 build 278. Use Java 25 to run the server.

1. Download `HeadsPlus-*.jar` from the artifacts of a successful [Build HeadsPlus run](https://github.com/Mamsikas/HeadsPlus/actions/workflows/build.yml).
2. Stop the server and back up `plugins/HeadsPlus/` before upgrading.
3. Replace the previous HeadsPlus JAR in `plugins/` and start the server.

To build locally, use JDK 25 and Maven 3.9 or later. Run `mvn clean verify` and install
`target/HeadsPlus-*.jar`. The `original-` JAR lacks the bundled libraries.

## Using HeadsPlus in Maven
HeadsPlus uses JitPack to host its repository. To use HeadsPlus as a library in your project, add the following in your project:
```xml
    <repositories>
	<repository>
	    <id>jitpack.io</id>
	    <url>https://jitpack.io</url>
	</repository>
    </repositories>
    <dependencies>
        <dependency>
            <groupId>com.github.Thatsmusic99</groupId>
	    <artifactId>HeadsPlus</artifactId>
	    <version>v6.10.5-SNAPSHOT-1</version>
	</dependency>
    </dependencies>
```


## More information
- [Wiki](https://github.com/Errored-Innovations/HeadsPlus/wiki)
- [Spigot Page](https://www.spigotmc.org/resources/headsplus-1-8-x-1-15-x.40265/)
- [Issue Tracker](https://github.com/Errored-Innovations/HeadsPlus/issues)
- [Discord](https://discord.gg/eu8h3BG)

## Important documents
- [Code of Conduct](https://github.com/Errored-Innovations/HeadsPlus/blob/master/CODE_OF_CONDUCT.md)
- [License (GPLv3)](https://github.com/Errored-Innovations/HeadsPlus/blob/master/LICENSE)
