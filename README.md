# Bedwars-Plus
a professional bedwars plugin for spigot 1.16.5
<br>
<br>
<h2>Preview</h2>
I created this plugin to give the community a professional and opensource bedwars plugin that has nothing to envy to the paid ones.
The plugin is developed on spigot 1.16.5, at the moment I don't think to implement it on more versions, in the future who knows. 
<br>
<br>
<h2>Major Features</h2>
<img src="https://user-images.githubusercontent.com/80055679/121052955-26480d00-c7bb-11eb-8fc2-5f77836e429e.gif" width="75%">
<ul>
  <li>Advanced mapvoting system</li>
  <li>Clans</li>
  <li>Map reset</li>
  <li>Join teams with entites (armorstand)</li>
  <li>Fully automatic</li>
  <li>Ranking</li>
  <li>Hologram</li>
  <li>Stats</li>
</ul>
The page with all the features can be found <a href="https://www.spigotmc.org/resources/bedwarsplus-mapvoting-clans-ranking.93099/">here</a>.
<br>
<br>
<h2>Contributing</h2>
See Issues tab to find good starting issues to work on. If you have an addition you would like to make, please do not hesitate to make a pull request!


## Paper 1.21.1 port (Lakuna-2901 fork, 0.1-lakuna.1)

Ported to Paper 1.21.1 / Java 21 (api-version '1.21'), Maven build.
The v1_16_R3 NMS fake-player NPCs (with skins) and Netty packet reader were
replaced with real invulnerable Villager entities tagged in PDC, clicked via
PlayerInteractEntityEvent; NPC skins are not supported. Enchantment/potion
renames applied. License (Apache-2.0) unchanged, bundled in the jar.
