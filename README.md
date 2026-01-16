# DeathLogger

Logs player death events to the server log in a structured format so other tooling can consume it later.

## What it does
- Listens to `PlayerDeathEvent`.
- Writes a single log line with player name, UUID, world, damage cause, and the vanilla death message.

## Log format
Example:
```
[PLAN-DEATH] player=Steve uuid=... world=world cause=ENTITY_ATTACK msg="Steve was slain by Zombie"
```

## Config
None.

## Commands
None.

## Build
- Java 21 (class file version 65)
- Paper 1.21.x

## Related
- Plan (Player Analytics): https://www.spigotmc.org/resources/plan-player-analytics.32536/
- StatsSync: https://github.com/nickkontos/StatsSync
