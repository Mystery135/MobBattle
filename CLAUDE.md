# MobBattle

Minecraft server plugin (Java, Maven) that makes mobs fight each other, 1v1 or in teams.

## Target
- Paper 26.3 (stable), Java 25. Dependency: `paper-api`, pinned in `pom.xml`.
- `api-version` in `plugin.yml` must match the oldest server version we support.
- Look up Paper API names at https://jd.papermc.io/paper/26.3/ instead of guessing.

## Build and test
- Build: `mvn package`. The jar is `target/MobBattle.jar`.
- Build straight into a server: `mvn package "-Dplugin.output.dir=<server>\plugins"`.
- There are no unit tests. After a change, build, start a Paper 26.3 test server, and check the
  log for errors from MobBattle. In-game checks need a person: say exactly what to click.
- Keep test servers outside this repo, or in `run/` (ignored by git).

## Layout
- `MobBattle.java`: startup. `ItemManager.java`: the four wand items. `Keys.java`: item tags.
- `events/`: what each wand does. `instance/TeamBattleInstance.java`: a running team battle.
- `helpers/ConfigManager.java`: reads and repairs `config.yml`.
- `bstats/Metrics.java`: third-party file. Don't edit it.

## Rules
- Work on a branch, never directly on `master`. Ask before pushing or releasing.
- Keep changes small. Don't reformat files you aren't changing.
- Don't change item keys in `Keys.java`: wands players already have would stop working.
