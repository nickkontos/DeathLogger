# DeathLogger

Writes player deaths to the server log for the stats tools
Each line includes the player name, UUID, world, cause and vanilla death message

Build with Java 21 or later and Maven:

```sh
mvn package
```

Copy `target/DeathLogger.jar` into `plugins/`
There are no commands or config files

The log prefix is `[PLAN-DEATH]`
