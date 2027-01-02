![Available for MC 1.12.2](https://img.shields.io/badge/Available%20for-MC%201.12.2-3498db.svg?labelColor=34495e&style=for-the-badge)
![License LGPL-3.0](https://img.shields.io/github/license/ACGaming/UniversalTweaks?labelColor=34495e&color=3498db&style=for-the-badge)
[![Stars](https://img.shields.io/github/stars/ACGaming/UniversalTweaks?labelColor=34495e&color=3498db&style=for-the-badge)](https://github.com/ACGaming/UniversalTweaks/stargazers)

# UNIVERSAL TWEAKS

### A one-stop-shop for all bugfixing and tweaking needs

Universal Tweaks consolidates various bugfixes and tweaks into a single solution for Minecraft 1.12.2.

All changes are toggleable via config files.

[![Requires MixinBooter](https://img.shields.io/badge/Requires-MixinBooter-3498db.svg?labelColor=34495e&style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/mixin-booter)
[![Requires ConfigAnytime](https://img.shields.io/badge/Requires-ConfigAnytime-3498db.svg?labelColor=34495e&style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/configanytime)

![](https://i.imgur.com/1EmHZlb.png)

### **✨ Interested in best practices for your modpack? PackCompanion got you covered!**

[**PackCompanion**](https://github.com/AnasDevO/PackTemplateCompanion/releases) is the ultimate sentinel mod for 1.12.2 designed to perform a runtime check for modpack stability. It automatically identifies mods that are outdated, problematic, or superseded by modern alternatives.

### **📦 Want a premade modpack that does the boring work for you? Check out BareBones Template!**

**BareBones** is a template modpack for Minecraft 1.12.2 that aims to create a minimalistic standardized mod list that can be used as a base for new modpacks or a means of updating old modpacks to the new standards.

Available in flavors [**Cleanroom**](https://www.curseforge.com/minecraft/modpacks/barebones-template-cleanroom) and [**Forge**](https://www.curseforge.com/minecraft/modpacks/barebones-template-forge).

![](https://i.imgur.com/1EmHZlb.png)

### **⚙️ GENERAL**

* **Master Switches**
    * **Bugfixes:** Turns the whole bugfixes module on or off. When off, none of its mixins are loaded and all of its options are ignored. Needs a restart
    * **Mod Integration:** Turns the whole mod integration module on or off. When off, none of its mixins are loaded and all of its options are ignored. Needs a restart
    * **Tweaks:** Turns the whole tweaks module on or off. When off, none of its mixins are loaded and all of its options are ignored. Needs a restart
* **Debug**
    * **Bypass Incompatibility Warnings:** Skips the screen that lists installed mods made obsolete by Universal Tweaks
    * **Debug Logging:** Logs extra information from Universal Tweaks' own fixes and tweaks to help find issues with them
    * **Show Loading Time:** Prints how long the game took to launch to the log

![](https://i.imgur.com/1EmHZlb.png)

### **🐞 BUGFIXES**

* **Accurate Smooth Lighting:** Improves the accuracy of smooth lighting by checking for suffocation and light opacity
* **Anvil Repairable Check:** Fixes anvils allowing to repair irreparable items
* **Attack Radius:** Improves the attack radius of hostile mobs by checking the line of sight with raytracing
* **Banner Bounding Box:** Fixes rendering issues with banners by correctly sizing their render bounding boxes
* **Block Break Progress:** Fixes incorrect destroy stage sprites of block damage overlays
* **Block Fire:** Prevents fire projectiles burning entities when blocking with shields
* **Block Overlay:** Fixes x-ray when standing in non-suffocating blocks
* **Block Selection Box Offset:** Fixes the offset of mouseover selection boxes for blocks
* **Boat Breaking Fall Height:** Sets the required fall height in blocks for boats to break
* **Boat Riding Offset:** Fixes entities glitching through the bottom of boats
* **Chunk Saving:** Fixes loading of outdated chunks to prevent duplications, deletions and data corruption
* **Comparator Timing:** Fixes inconsistent delays of comparators to prevent redstone timing issues
* **Concurrent Entity AI Tasks:** Replaces linked entity AI task sets with concurrent sets to avoid mod exception concerning entity AI
* **Crafted Item Statistics:** Fixes crafted item statistics not increasing correctly when items are crafted with shift-click or drop methods
* **Death Time:** Fixes corrupted entities exceeding the allowed death time
* **Depth Mask:** Fixes entity and particle rendering issues by enabling depth buffer writing
* **Destroy Entity Packets:** Fixes lag caused by dead entities by sending additional packets when the player is not alive
* **Difficulty Consistency:** Fixes mismatching difficulty settings if a mod loads new dimensions before the world is loaded on client side
* **Dimension Change Player States:** Fixes missing player states when changing dimensions by sending additional packets
* **Disconnect Dupe:** Fixes item dupes when players are dropping items and disconnecting
* **Double Food Consumption:** Fixes consuming a food item having a chance of also consuming a second item without any animation
* **Donkey/Mule Dupe:** Fixes a duplication exploit connected to the inventories of donkeys and mules
* **Elytra Deployment & Landing:** Relocate elytra deployment and landing to client side to prevent issues with high latencies
* **Enchantability Fix:** Fixes errors and crashes that occur when enchanting tables have negative enchanting power
* **Enchantment Level Visibility:** Fixes enchantments displaying unlocalized levels
* **End Podium Effects:** Fixes potion effects getting removed when using the End podium
* **Entity Bounding Boxes:** Saves entity bounding boxes to tags to prevent breakouts and suffocation
* **Entity Desync:** Fixes entity motion desyncs most notable with arrows and thrown items
* **Entity ID:** Fixes non-functional elytra firework boosting and guardian targeting if the entity ID is 0
* **Entity Lists**
    * **Chunk Updates:** Fixes chunk entity lists often not getting updated correctly
    * **World Additions:** Fixes client-side memory leak where some entity ids are not set before being added to the world's entity list
* **Entity NaN:** Prevents corruption of entities caused by invalid health or damage values
* **Entity Suffocation:** Pushes entities out of blocks when growing up to prevent suffocation
* **Entity Tracker:** Fixes entity tracker to prevent client-sided desyncs when teleporting or changing dimensions
* **Entity UUID:** Changes UUIDs of loaded entities in case their UUIDs are already assigned (and removes log spam)
* **Exhaustion:** Fixes saturation depleting in peaceful mode
* **Extend Item Durability Range:** Changes the durability storing to use ints instead of shorts, eliminating many issues with high-durability items (I.E. TiC tools)
* **Falling Block End Portal Dupe:** Prevents duplication of falling blocks through end portals
* **Falling Block Entity Damage:** Only damage living entities hit by falling blocks, prevents killing items and XP
* **Faster Background Startup:** Fixes slow background startup edge case caused by checking tooltips during the loading process
* **Fixes Invisible Player when Flying with Elytra:** Fixes the player model occasionally disappearing when flying with elytra in a straight line in third-person mode
* **Frustum Culling:** Fixes invisible chunks in edge cases (small enclosed rooms at chunk borders)
* **Help:** Replaces the help command, sorts and reports broken commands
* **Hopper Bounding Box:** Slims down the hopper bounding box for easier access of nearby blocks
* **Hopper Insert Safety Check:** Prevents crashes when the destination tile entity becomes unavailable during the item insert process
* **Horse Falling:** Modifies falling logic of horses, listening to LivingFallEvent and taking jump boost into account
* **Item Frame Void:** Prevents voiding held items when right + left-clicking on an item frame simultaneously
* **Ladder Flying Slowdown:** Disables climbing movement when flying
* **Locale:** Prevents various crashes with Turkish locale
* **Max Health:** Corrects maximum player health on joining by setting the last saved health value
* **Minecart AI:** Fixes non-player entities being able to control minecarts
* **Mining Fatigue III:** Fixes the mining speed multiplier for Mining Fatigue III (MC-279819)
* **Mining Glitch:** Prevents ghost blocks by sending an additional block change packet
* **Mobs Crossing Rails:** Fixes mobs being unable to cross rails during pathfinding
* **Mount Desync:** Fixes mounts and boats sometimes disappearing after dismounting
* **Mouse Keybind Fix:** Fixes keybinds not triggering when bound to a mouse button
* **Occlusion Culling Threshold:** Determines the required amount of opaque blocks in the chunk to enable occlusion culling
* **Ocelot Biome Spawn List:** Fixes ocelots being incorrectly included in biome monster spawn lists
* **Overlay Message Fade Out:** Fixes Forge's overlay message (action bar) fade out regression
* **Packet Size:** Increases the packet size limit to account for large packets in modded environments
* **Particle Spawning:** Fixes various particle types not showing up on the client
* **Piston Progress:** Properly saves the last state of pistons to tags
* **Piston Retraction:** Improves retraction behavior on double piston extenders
* **Portal Location Link:** Lets Nether portals link to the player's overworld entry portal if within the configured search distance
* **Portal Traveling Dupe:** Fixes duplication issues that can occur when entities travel through portals
* **Potion Amplifier Visibility:** Fixes potion effects not displaying their level above 'IV'
* **Shear Mooshroom Dupe:** Fixes a duplication exploit connected to shearing mooshrooms
* **Skeleton Aim:** Fixes skeletons not looking at their targets when strafing
* **Sleep Resets Weather:** Fixes sleeping always resetting rain and thunder times
* **Slot Click Crash:** Fixes a crash that occurred when an item's slot was changed at the same time the inventory was closed
* **Spectator Menu:** Fixes the spectator menu not showing player skins
* **Third Person Camera Orientation:** Fixes a raytracing bug which causes third person camera tilting to be slightly asymmetric
* **TickNextTick List Sync:** Fixes "TickNextTick list out of synch" crashes by using an open-addressing set for pending block ticks
* **Tile Entity Map:** Replaces the chunk position data table to prevent tile entity related issues
* **Untipped Arrow Particles:** Fixes untipped arrows emitting blue tipped arrow particles upon reloading a world
* **Village Component Parts:** Always builds village structures with biome-specific blocks, improves compatibility with mods such as BiomeTweaker
* **Villager Mantle:** Returns missing hoods to villager mantles
* **Witch Huts:** Fixes witch hut structure data not accounting for the height it is generated at

![](https://i.imgur.com/1EmHZlb.png)

### **🔧 TWEAKS**

* **Accurate Potion Duration:** Always displays the actual potion duration instead of `**:**`
* **Advancement Screenshot:** Silently takes a screenshot every time an advancement is achieved
* **Advancement GUI**
    * Allows increasing the Advancement GUI to scale with the screen size
    * Moves the page buttons to in-line with the rest of the GUI instead of hovering significantly
    * Hides page switching buttons when at the maximum/minimum page count
    * Disables the background fading when hovering over an advancement
    * Adds Advancement Page Title text to the Advancement GUI header
* **Adaptive XP Drops:** Scales dropped experience from entities based on their health
* **Always Eat:** Allows the consumption of food at any time, regardless of the hunger bar
* **Always Return to Main Menu:** Always returns the player to the main menu when quitting the game
* **Anvil XP Level Cap:** Sets the experience level cap for anvil recipes
* **Armed Armor Stands:** Enables arms for armor stands by default
* **Armor Curve:** Adjusts the armor scaling and degradation formulae for mobs and players
* **Armor Swap:** Enable the ability to swap equipped armor when right-clicking armor, instead of only being able to equip armor when the slot is empty. Also applies to Elytra
* **Arrow Layers:** Reintroduces rendering of hit arrows on mobs from Beta versions of Minecraft
* **Attributes:** Sets custom ranges for entity attributes
* **Attribute Keeper:** Specify attributes that will persist through player death
* **Auto Jump Replacement:** Replaces auto jump with an increased step height (singleplayer only)
* **Auto Save Interval:** Configurable interval in ticks between world auto saves
* **Auto Switch Tools:** Switches the selected hotbar slot to a proper tool if required
* **Baby Parent Search Interval:** Lets baby animals search for a nearby parent less often to improve performance with many animals
* **Bed Obstruction Replacement:** Replaces bed obstruction checks with an improved version
* **Better Burning**
    * Fixes some edge cases where fire damage sources won't cause mobs to drop their cooked items
    * Allows skeletons to shoot flaming arrows when on fire (30% chance * regional difficulty)
    * If entities have fire resistance, they get extinguished right away when on fire
    * Allows fire to spread from entity to entity (30% chance * regional difficulty)
    * Prevents the fire animation overlay from being displayed when the player is immune to fire
* **Better Harvest:** Prevents breaking lower parts of sugar cane and cacti as well as unripe crops, unless sneaking
* **Better Ignition:** Enables ignition of entities by right-clicking instead of awkwardly lighting the block under them
* **Better Ping Display:** Displays the ping in milliseconds of players when viewing the server list
* **Better Placement:** Removes the delay between placing blocks
* **Better Rail Placement:** Implements an improved system that makes rails face the player when placed
* **Block Dispenser:** Allows dispensers to place blocks
* **Block Hit Delay:** Sets the delay in ticks between breaking blocks
* **Boat Speed:** Sets the acceleration value for controlling boats
* **Infinity:**
    * **Bow Infinity Remedy:** Bows enchanted with Infinity no longer require arrows
    * **Mending and Infinity:** Allows the Infinity Enchantment to be combined with Mending
    * **Infinity Affects All Arrows:** Allows the Infinity Enchantment to apply to all arrows (e.g. Tipped Arrows)
* **Breakable Bedrock:** Allows customizable mining of bedrock
* **Broadcast Sounds:** Controls broadcasting of Ender Dragon, End portal creation and Wither sounds
* **Burning Baby Zombies:** Lets baby zombies burn in daylight as in Minecraft 1.13+
* **Burning Skeletons:** Prevents skeletons burning in daylight
* **Burning Zombies:** Prevents zombies burning in daylight
* **Cache Enum Values:** Avoids array allocations in hot loops of entity ticking, redstone wire and pistons to improve performance
* **Cache Generator Settings:** Reuses the parsed world generator settings instead of parsing them for every decorated chunk to improve world generation performance
* **Cache Path Node Types:** Caches walking path node types and invalidates them on block changes to improve mob pathfinding performance
* **Cape Angle Clamp:** Limits player cape rotation to modern behavior at high movement speeds
* **Cascading Worldgen Stack Traces:** Logs a stack trace with every Forge cascading worldgen warning, showing which generator loaded the extra chunk
* **Cave Generation:** Sets custom values for the vanilla cave generation
* **Charged Creeper Spawning:** Sets the chance for creepers to spawn charged
* **Chat:**
    * **Chat Lines:** Sets the maximum number of chat lines to display
    * **Compact Messages:** Removes duplicate messages and instead put a number behind the message how often it was repeated
    * **Keep Sent Messages:** Don't clear sent message history on leaving the world
    * **Keep Chat Active on waking:** When waking up from bed, if the chat had text keep the chat window open
* **Check Animated Models:** Improves model load times by checking if an animated model exists before trying to load it
* **Chicken Shedding:** Allows chickens to have a chance to shed feathers (similarly to laying eggs)
* **Chunk Gen Limit:** Limits maximum chunk generation per tick for improved server performance
* **Cobweb Slowness:** Modifies the applied slowness factor when entities are moving in cobwebs
* **Connection Timeouts:** Allows configuring read/login timeouts
    * Helps slow clients log into a server of a large modpack
* **Copy World Seed:** Enables clicking of `/seed` world seed in chat to copy to clipboard
* **Locate Click to Teleport:** Enables clicking of `/locate` coordinates in chat to teleport to that location
* **Coyote Time Jumping:** Lets the player jump a couple frames after stepping off a ledge, similar to jumping in many platformers
* **Crafting Cache:** Adds an IRecipe cache to improve recipe performance in large modpacks
* **Creeper Confetti:** Replaces deadly creeper explosions with delightful confetti (with a configurable chance)
* **Critical Arrow Damage:** Sets the additional damage that critical arrows deal
* **Custom Rarity:** Sets custom rarities for items, affecting tooltip colors
* **Custom Use Duration:** Sets custom use durations for items like shields, affecting the maximum block time
* **Damage Tilt:** Restores feature to tilt the camera when damaged
* **Damage Velocity:** Enables the modification of damage sources that change the entity's velocity
* **Default Difficulty:** Sets the default difficulty for newly generated worlds
* **Default GUI Button Color:** Sets the default GUI button text color (HEX RGB code) which can improve readability in dark mode resource packs
* **Default GUI Text Color:** Sets the default GUI text color (HEX RGB code) which can improve readability in dark mode resource packs
* **Dimension Unload:** Unloads dimensions not in use to free up resources
* **Dirt To Path:** Dirt can be shoveled into grass paths and grass paths can be shoveled into dirt
* **Disable Advancements:** Prevents the advancement system from loading entirely
* **Disable Audio Debug:** Improves loading times by removing debug code for missing sounds and subtitles
* **Disable Creeper Music Discs:** Disables creepers dropping music discs when slain by skeletons
* **Disable Fancy Missing Model:** Improves rendering performance by removing the resource location text on missing models
* **Disable FOV:** Disables FOV changes caused by sprinting, potions, or armor attributes
* **Disable Hotbar Scroll Wrapping:** Disables using the scroll wheel to change hotbar slots wrapping
* **Disable Mob Spawner Entity Render:** Disables rendering an entity inside of Mob Spawners
* **Disable Narrator:** Disables the narrator functionality entirely
* **Disable Rain Particles:** Prevents Rain and Snow Particles from rendering when Raining or Thundering
* **Disable Glint Overlay on Enchantment Books:** Disables the glint overlay on enchantment books
* **Disable Glint Overlay on Potions:** Disables the glint overlay on potions
* **Disable Sleeping:** Disables skipping night by using a bed while making it still able to set spawn
* **Disable Sleeping Setting Spawn:** Disables setting the spawn point by using a bed while making it still able to sleep
* **Disable Text Shadowing:** Disables all text shadowing, where text has a darker version of itself rendered behind the normal text, changing the appearance and can improve fps on some screens
* **Disable Villager Trade Leveling:** Disables leveling of villager careers, only allowing base level trades
* **Disable Villager Trade Restock:** Disables restocking of villager trades, only allowing one trade per offer
* **Disable Wither Targeting AI:** Disables withers targeting animals
* **Display Title:** Determines the title of the game window
* **Dragon Kill:** Allows setting dragon kill experience drops and egg spawn after first kill
* **Easy Breeding:** Enables easy breeding of animals by tossing food on the ground
* **End Crystal Placement:** Allows placing end crystals on more blocks than obsidian or bedrock below
* **End Portal Parallax:** Re-implements parallax rendering of the end portal from 1.11 and older
* **Entity Push Search Interval:** Lets mobs search for nearby entities to push less often while still pushing every tick to improve performance with many mobs
* **Entity Radius Check**
    * These tweaks are only effective if you have mod(s) that increase `World.MAX_ENTITY_RADIUS`! (Lycanites Mobs, Advanced Rocketry, Immersive Railroading, etc.)
    * Reduces the search size of various AABB functions for specified entity types to improve performance
    * Reduces size of collision checks for most vanilla and specified entity types to improve performance
* **Explosion Block Drop Chance:** Determines the numerator of the block drop formula on explosions
* **Falling Block Lifespan:** Determines how long falling blocks remain in ticks until they are dropped under normal circumstances
* **Fast Block Collisions:** Speeds up block collision checks of moving entities by skipping empty chunk sections to improve performance
* **Fast Chunk Primer Copy:** Speeds up converting newly generated terrain into chunks to improve world generation performance
* **Fast Dye Blending:** Replaces color lookup for sheep to check a predefined table rather than querying the recipe registry
* **Fast Entity Data Access:** Replaces the locked map lookup of synced entity data with a lock-free array lookup to improve performance
* **Fast Explosion Rays:** Reuses block positions, block states and explosion resistances while an explosion ray stays within the same block to improve performance
* **Fast Fly Block Breaking:** Allows breaking blocks with normal speed while flying
* **Fast Hopper Inventory Search:** Skips the search for inventory entities like chest minecarts that hoppers and droppers run every tick when none are nearby to improve performance
* **Fast Ladder Climbing:** Allows customization of up and down speeds when climbing ladders
* **Fast Leaf Decay:** Makes leaves decay faster when trees are chopped
* **Fast Prefix Checking:** Optimizes Forge's ID prefix checking and removes prefix warnings impacting load time
* **Fast Scheduled Tick Hashing:** Spreads hash codes of scheduled block ticks to avoid hash collisions of nearby positions to improve performance
* **Fast World Loading:** Skips garbage collection to speed up world loading
* **Faster Advancement Trigger Checking:** Optimizes triggering advancements when obtaining items
* **Fence Gate Placing:** Allows placing Fence Gates without a supporting block
* **Fence/Wall Jump:** Allows the player to jump over fences and walls
* **Finite Water:** Prevents creation of infinite water sources outside of ocean and river biomes
* **First Person Burning Overlay:** Sets the offset for the fire overlay in first person when the player is burning
* **Flat Bedrock:** Allows height control over bedrock layer generation
* **Forge Mod List Improvements:** Improves the Forge mod list GUI by remembering last searches and supporting pipes `|` to look up multiple mods
* **Glass Bottle Consumes Water Source:** Causes Glass Bottles to consume the source block of water
* **Glass Bottle Returns:** Respects stack sizes of water bottles when returning glass bottles on cauldron interactions
* **Growth Size:** Configurable growth height/length for sugar cane, cacti and vines
* **Hardcore Buckets:** Prevents placing of liquid source blocks in the world
* **Hide Personal Effect Particles:** Disables potion effect particles emitting from yourself
* **Hoe Anvil Repairing:** Allows Hoes to be repaired by Anvils
* **Hunger Threshold to Sprint:** Sets the limit of required hunger to be able to sprint
* **Husk & Stray Spawning:** Lets husks and strays spawn underground like regular zombies and skeletons
* **Improve Barrier Particle Display:** Causes Barrier Particles to always be displayed to players in Creative mode
* **Improve Language Switching Speed:** Improves the speed of switching languages in the Language GUI
* **Improve Server Connection Speed:** Improves the speed of connecting to servers by setting the InetAddress host name to the IP in situations where it can be represented as the IP address, preventing getHostFromNameService from being to be run
* **Incremental Time Command:** Lets `/time set day` and `/time set night` commands skip to the actual next day/night instead of resetting total world time
* **Incurable Potions:** Excludes potion effects from being curable with curative items like buckets of milk
* **Infinite Music:** Lets background music play continuously without delays
* **Inhospitable Nether Roof:** Effectively limits the Nether to its actual height and applies void damage to entities
* **Interrupt Eating:** Interrupts consumption of food and drinks upon taking damage
* **Item Entities:** Enables the modification of item entity properties
* **LAN Server Properties:** Enhance the vanilla 'Open to LAN' GUI for listening port customization, removal of enforced authentication and more
* **Lenient Paths:** Allows the creation of grass paths everywhere (beneath fence gates, trapdoors, ...)
* **Lightning**
    * **Lightning Damage:** Sets the damage lightning bolts deal to entities
    * **Lightning Fire Ticks:** Sets the duration in ticks lightning bolts set entities on fire
    * **No Lightning Fire:** Disables the creation of fire around lightning strikes
    * **No Lightning Flash:** Disables the flashing of skybox and ground brightness on lightning strikes
    * **No Lightning Item Destruction:** Prevents lightning bolts from destroying items
* **Limit Spawning Radius:** Restricts natural mob spawning to a configurable radius around players, avoiding wasted spawns
* **Linear XP Amount:** Sets the amount of XP needed for each level, effectively removing the increasing level scaling
* **Load Sounds:** Plays sounds when the game or the world are loaded
* **Mending Overpowered:** If mending fix is enabled, repairs entire damaged inventory with XP
* **Mending:** Only repairs damaged equipment with XP
* **Minecart Drops Itself:** Replaces vanilla Minecarts dropping a Minecart and the contained item, and instead drop the combined item
* **Mob Despawning Improvement:** Mobs carrying picked up items will despawn properly (and optionally drop their equipment)
* **Mob Griefing:** Controls mob griefing through customizable lists
* **Mob Spawning Light Level:** Sets the maximum light level for hostile mobs to spawn
* **Modern Debug Render:** Aligns the chunk border (F3+G) and hitbox (F3+B) overlays with Minecraft 1.21.1+
* **Modern Knockback:** Backports 1.16+ knockback to 1.12: Knockback resistance is now a scale instead of a probability
* **More Banner Layers:** Sets the amount of applicable pattern layers for banners
* **Music Control:** Enables various music playback control tweaks
* **Mute Advancement Errors:** Silences advancement errors
* **Mute Texture Map Errors:** Silences texture map errors
* **No Attack Cooldown:** Disables the 1.9 combat update attack cooldown
* **No Crafting Repair:** Disables crafting recipes for repairing tools
* **No Enchantment Table Obstruction:** Allows blocks between enchantment tables and bookshelves
* **No Golems:** Disables the manual creation of golems and withers
* **No Leftover Breath Bottles:** Disables dragon's breath from leaving off empty bottles when a stack is brewed with
* **No Night Vision Flash:** Disables the flashing effect when the night vision potion effect is about to run out
* **No Pathfinding Chunk Loading:** Disables mob pathfinding from loading new/unloaded chunks when building chunk caches to improve performance
* **No Potion Shift:** Disables the inventory shift when potion effects are active
* **No Portal Spawning:** Prevents zombie pigmen spawning from nether portals
* **No Redstone Lighting:** Disables lighting of active redstone, repeaters, and comparators to improve performance
* **No Saddled Wandering:** Stops horses wandering around when saddled
* **No Skeleton Trap Spawning:** Prevents skeleton traps spawning during thunderstorms
* **No Smelting XP:** Disables the experience reward when smelting items in furnaces
* **Offhand Improvement:** Prevents placing offhand blocks when blocks or food are held in the mainhand
* **Overhaul Beacon:** Change how beacon construct and range apply per level
* **Overlay Message Height:** Sets the Y value of the overlay message (action bar), displayed for playing records etc.
* **Particle Limit:** Limits particles to a set amount. Should not be set too low, as it will cause particles to appear for a single tick before vanishing
* **Pickup Notification:** Displays highly configurable notifications when the player obtains or loses items
* **Piston Block Blacklist:** Integrates a blacklist of blocks which are not allowed to be pushed by pistons
* **Player Speed:** Enables the modification of base and maximum player speeds along with fixing 'Player moved too quickly' messages
* **Player XP Drop Percentage:** Sets the percentage of experience players can drop upon death instead of the capped ~7 levels
* **Prevent Mob Eggs from Changing Spawners:** Prevents using Mob Spawner Eggs to change what a Spawner is spawning
* **Prevent Observer Activating on Placement:** Controls if the observer activates itself on the first tick when it is placed
* **Prevent Placing Buckets in Portals:** Prevents placing of liquid source blocks overriding portal blocks
* **Projectiles Bounce Off Slime Blocks:** Lets projectiles like arrows bounce off slime blocks
* **Pumpkin Placing:** Allows placing Pumpkins and Jack'O'Lanterns without a supporting block
* **Rabbit Killer Spawning:** Configurable chance for rabbits to spawn as the killer bunny variant
* **Rabbit Toast Spawning:** Configurable chance for rabbits to spawn as the Toast variant
* **Rally Health:** Adds Bloodborne's Rally system to Minecraft, regain lost health when attacking back within the risk time
* **Regen Exhaustion:** Sets the maximum exhaustion value when healing
* **Remove 3D Anaglyph Button:** Removes the 3D Anaglyph button from the video settings menu
* **Remove Realms Button:** Removes the redundant Minecraft Realms button from the main menu and silences notifications
* **Remove Recipe Book:** Removes the recipe book button from GUIs
* **Remove Snooper:** Forcefully turns off the snooper and hides the snooper settings button from the options menu
* **Render End Portal Bottom:** Controls if the End Portal renders its texture on the bottom face
* **Repairable Anvils:** Allows repairing damaged anvils by right-clicking with items like iron ingots
* **Riding Exhaustion:** Enables depleting saturation when riding mounts
* **Sapling Behavior:** Allows customization of sapling behavior while utilizing an optimized method
* **Sea Level:** Sets the default height of the overworld's sea level
* **Selected Item Tooltip Height:** Sets the Y value of the selected item tooltip, displayed when held items are changed
* **Shield Parry:** Allows parrying of projectiles with shields
* **Skip Credits:** Skips the credits screen after the player goes through the end podium portal
* **Skip Missing Registry Entries Screen:** Automatically confirms the 'Missing Registry Entries' screen on world load
* **Skip Entity Collision Search:** Skips searching nearby entities for collision boxes if no solid entity is in the surrounding chunks to improve performance
* **Skip Idle Navigation Updates:** Only notifies mob navigations that currently follow a path about block changes to improve performance
* **Sleeping Time:** Determines at which time of day sleeping is allowed in ticks (0 - 24000)
* **Smart Eat:** Requires the hunger bar to be missing food points equal to or more than the amount restored by the food
* **Smooth Scrolling:** Adds smooth scrolling to every in-game list
* **Soulbound Vexes:** Summoned vexes will also die when their summoner is killed
* **Sound Channels:** Configures the amount of normal and streaming channels to be used by the sound engine
* **Soup Bowl Returns:** Respects stack sizes of soups when returning bowls
* **Spawn Caps:** Sets maximum spawning limits for different entity types
* **Spawn Chunks Generation:** Determines if overworld spawn chunks are generated during world creation
* **Spawn Chunks Loading:** Determines if overworld spawn chunks are always kept loaded
* **Super Hot Torch:** Enables one-time ignition of entities by hitting them with a torch
* **Stronghold Enforcement:** Enforces stronghold generation to generate all blocks, regardless of air
* **Swing Through Grass:** Allows hitting entities through grass instead of breaking it
* **Text Field Border Color:** Colors the border of focused text fields white
* **Texture Atlas Size:** Increases the size of the texture atlas as large as the GPU actually supports, has no effect when [Valkyrie](https://www.curseforge.com/minecraft/mc-mods/valkyrie) is installed
* **Third Person Ignores Non-solid Blocks:** When viewing in third person, don't stop the camera on non-solid blocks
* **Tidy Chunk:** Tidies newly generated chunks by removing scattered item entities
* **Toast Control:** Enables the control of toasts (pop-up text boxes)
* **Toggle Cheats Button:** Adds a button to the pause menu to toggle cheats
* **Totem Inventory Activation:** Allows the Totem of Undying to activating from inside the player's inventory
* **Trample Control:** Controls how and when farmland is trampled
* **Uncap FPS:** Removes the hardcoded 30 FPS limit in screens like the main menu
* **Undead Horses**
    * **Burning:** Lets untamed undead horses burn in daylight
    * **Despawning:** Lets untamed undead horses despawn
    * **Taming:** Allows taming of undead horses
* **Unsafe Sleeping**
    * **Highlight Unsafe Mobs:** Apply the Glowing potion effect for a configurable length of time to nearby mobs preventing sleeping
    * **Ignore Unsafe Sleeping:** Allow sleeping even if mobs are nearby
    * **Ignore Named Mobs:** When checking nearby hostile mobs, skip named mobs1
* **Unlimited Block Model Rotations:** Removes the artificial -45/-22.5/0/22.5/45 degree restriction for block models
* **Unlimited Sound Pitch Range:** Removes the hardcoded range for sound pitches (0.5-2.0)
* **Unsafe FluidStack Constructor:** Skips the registration check for fluid in FluidStack constructors
* **Use Separate Dismount Key:** Makes the dismount keybind separate from LSHIFT, allowing it to be rebound independently
* **Use Separate Narrator Key:** Allows using a custom Narrator key, instead of being stuck with CTRL+B
* **Useful Hoes:** Backports faster Hoe block harvesting for hay bales and sponges, includes configurable whitelist
* **Village Distance:** Sets the village generation distance in chunks
* **Villager Harvesting:** Fixes Villagers being unable to replant modded crops and allows villagers to breed using modded foods.
* **Villager Profession Biome Restriction:** Controls villager professions in specified biomes
* **Void Fog:** Re-implements pre-1.8 void fog and void particles
* **Water Fall Damage:** Re-implements an improved version of pre-1.4 fall damage in water
* **Weaken Golem Structure Requirements:** Allows creating Golem with non-air blocks in the bottom corners of the structure
* **Weaken Wither Structure Requirements:** Allows creating Withers with non-air blocks in the bottom corners of the structure
* **XP Bottle Amount:** Sets the amount of experience spawned by bottles o' enchanting
* **XP Level Cap:** Sets the maximum experience level players can reach
* **View Bobbing Mode:** Sets the view bobbing mode (Default: Bobs both hand and camera (vanilla default); Hand only: Bobs only hand; Camera only: Bobs only camera)
* **Void Teleport:**
    * Options allow toggling the setting globally, controlling to what Y-level the entity is teleported, if blindness is applied, maximum number of consecutive times, and how much and in what way fall damage is taken
    * **Configure Entities:** Configures what entities can be teleported, and if the player is teleported
    * **Configure Dimensions:** Configures what dimensions the effect can take place in
* **Watching AI Removal:** Removes watching/looking entity AI for improved server performance
* **Watching AI Replacement:** Replaces watching/looking entity AI for improved server performance
* **Window Icon:** Sets the relative path to the 16x16, 32x32 and 256x256 Minecraft window icons

![](https://i.imgur.com/1EmHZlb.png)

### **⚙️ MOD INTEGRATION**

* **AbyssalCraft**
    * **Disable Plague Potion Clouds:** Disables AbyssalCraft's Plague-type mobs spawning lingering potion effects on death
* **Actually Additions**
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Laser Upgrade Voiding:** Fixes Laser Upgrades voiding instead of applying if there is only one item in the stack
    * **Item Laser Particles Graphics:** Sets what level of Graphic Setting is required to disable the Item Particles generated by Item Lasers transferring items
* **Aether Legacy**
    * **Capture Accessory Drops:** When dropping equipped Accessories, add the drops to the event instead of dropping them directly, allowing compatibility with various grave mods
* **Agricraft**
    * **Ender IO Integration Fix:** Fixes crash when Ender IO's Farming Station attempts to harvest Agricraft crops
* **Applied Energistics 2 Unofficial Extended Life**
    * **Mitigate Storage Bus Crashes:** Mitigates crashes caused by misbehaving IItemHandlers
* **Astral Sorcery**
    * **Missing Player Log Level:** Downgrades the message when completing a recipe without an initializing player from a warning to a debug
    * **Sooty Marble Rendering:** Fixes Sooty Marble Pillar blocking the proper rendering of adjacent fluids due to inverted logic
    * **Clear Particle Effects:** Fixes a bug where particle effects would continue to render after changing dimensions
    * **Fix Division By Zero Crystal Tool:** Fixes a bug where merging Crystal Tool Properties could result in a division by zero
    * **Fix Fluid Vein Overflow:** Fixes a bug where the fluid veins could overflow, resulting in empty veins (just water)
    * **Allow Unlimited Fluid Veins:** Make it so max size fluid veins never run out
    * **Allow to change the Neromantic Prime Extraction Quantity:** Allows configuring the amount extracted from the fluid vein per Neromantic Prime operation
    * **Allow to specify dimensions for fluid veins:** Extends the fluid vein configuration to allow specifying in which dimensions a fluid can generate
* **Advent of Ascension**
    * **Improved Player Tick:** Improves AoA player ticking by only sending inventory changes when necessary
* **Arcane Archives**
    * **Duplication Fixes:** Fixes various duplication exploits
* **Avaritiaddons**
    * **Fix Container Held Stack Bug:** Fix the Infinity Chest not properly handling the held itemstack when closing the container
* **Backpacks**
    * **No Offhand Interaction:** Prevents unintended offhand right-click behavior when opening backpacks
* **Bewitchment**
    * **Fix Altar IBlockState Check:** Fix the Witches Altar checking blocks causing crashes when scanning blocks that do not have the expected properties, primarily TerraFirmaCraft leaves
    * **Witches' Oven Fix:** Fixes Witches' Oven consuming container fuel items
* **Bibliocraft**
    * **Allow Any Black Dye for Printing Press:** Allow the Printing Press to properly work with any itemstack with the dyeBlack oredict, instead of only processing with Ink Sacs
    * **Disable Version Check:** Fixes client-side memory leak by disabling version check
    * **Fix Armor Stand Binding:** Fix BiblioCraft's custom Armor Stand not respecting the Curse of Binding
    * **Fix Armor Stand Slots:** Fix BiblioCraft's custom Armor Stand using the incorrect slots for items or not recognizing the items as valid
    * **Fix Fancy Sign Rotation:** Fix Fancy Signs rendering items and blocks in different ways between the GUI and in-world
    * **Fix IItemHandler Method Not Existing:** Fix IItemHandler#getStackInSlot method not existing due to being obfuscated by IInventory, preventing countless errors
    * **Fix Item Transfer:** Make BiblioCraft actually use simulate properly when inserting and extracting items, fixing many item transfer methods
    * **Fix ItemStack Copying:** Fixes removing an ItemStack not copying all data correctly, particularly for backpacks
    * **Fix Left Handed Rendering:** Fixes the Antique Atlas and Clipboard rendering incorrect when the Main Hand is set to Left
    * **Fix Using Incorrect Hand:** Fix the Clipboard and the Stockroom Catalogue behaving incorrectly when used in the offhand
    * **Multiplayer Sound Fix:** Register all sounds, fixing bugs when attempting to play them on servers
* **Binnie's Mods**
    * **Gather Windfall:** Allows Forestry farms to pick up ExtraTrees fruit
* **Biomes O' Plenty**
    * **BiomeTweaker Height Compatibility:** Allows BiomeTweaker to modify height properties of BOP biomes
    * **Farmland Stuck Fix:** Fixes entities getting stuck when BOP farmland converts to dirt (MC-104259)
    * **Hot Spring Water:** Fixes rapid inflection of regeneration effects in hot spring water
    * **Plant Soil Compatibility:** Makes BOP flowers, plants, saplings, and bamboo accept soils via Block#canSustainPlant
* **Blood Magic**
    * **Bound Tool Harvest Tweak:** Improves performance when harvesting blocks with Bound Tool's right-click and exposes block drops to HarvestDropsEvent
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Fluid Routing Fix:** Fixes Routing Node fluid routing unable to support multiple liquids and soft-locking when encountering a full fluid tank
    * **Memory Leak Fix:** Fixes memory leak when unloading worlds/switching dimensions
    * **Optimized Hellfire Forge:** Optimizes the Hellfire/Soul Forge to reduce tick time
    * **Ritual Fix:** Fixes ritual resetting on chunk/world unload
* **Botania**
    * **Fancy Skybox:** Enables the Botania Garden of Glass skybox for custom dimensions
* **Better with Mods**
    * **Beacon NBT Loading Fix:** Fixes BWM beacons reading null tags from vanilla beacons
* **Calculator**
    * **Fix Reinforced Chest Voiding:** Fixes Reinforced Chests voiding its contents when broken
* **Cave Generator**
    * **Pond Coordinate Fix:** Fixes the pond coordinate bug at chunk borders
* **CB Multipart**
    * **Memory Leak Fix:** Fixes a memory leak associated with EntityPlayer
* **Chisel**
    * **Duplication Fixes:** Fixes various duplication exploits
* **Chocolate Quest Repoured**
    * **Legacy Golden Feather:** Restores the golden feather behavior from the original Better Dungeons mod
* **CodeChicken Lib**
    * **Packet Leak Fix:** Fixes network ByteBuf leaks from PacketCustom
* **CoFH Core**
    * **Multishot Enchantment For Any Bow:** Applies the Multishot enchantment to most bows instead of vanilla and CoFH only
    * **Vorpal Enchantment Damage:** Sets the damage multiplier of the Vorpal enchantment
* **CoFH World**
    * **Prevent Superflat Generation:** Prevents CoFH World features from generating in superflat world types
* **Collective**
    * **Memory Leak Fix:** Fixes memory leak when unloading worlds/switching dimensions
* **Compact Machines**
    * **Allowed Spawns Improvement:** Improves server performance by properly controlling spawn checks (effectiveness depends on CM's config)
    * **Invisible Wall Render Fix:** Fixes some compact machine walls being invisible if [Nothirium](https://www.curseforge.com/minecraft/mc-mods/nothirium) 0.2.x (and up) or [Vintagium](https://github.com/Asek3/sodium-1.12) is installed
    * **Memory Leak Fix:** Fixes client-side memory leak associated with miniaturization recipes
* **Cooking For Blockheads**
    * **Oven Fix:** Fixes CFB Oven consuming container fuel items
* **Corpse**
    * **Opening GUIs Off-thread Fix:** Fixes opening up GUIs on a non-client thread
* **Cyclic**
    * **Ender Book Pagination:** Adds pages to Cyclic's Ender Book waypoint GUI to prevent large waypoint lists rendering off-screen
    * **Ender Book Waypoints Per Page:** How many saved waypoints to show on each Ender Book page
    * **Memory Leak Fix:** Fixes memory leak associated with advancements when creating FakePlayers
* **Divine RPG**
    * **Change Water Mob Creature Type:** Changes the creature type for DivineRPG Water Mobs to be WATER_CREATURE, fixing issues with hostile mob spawn caps and infinite water mob spawning
    * **Fix Aquamarine Stack Size:** Aquamarine has durability, yet doesn't have a max stack size of 1
    * **Fix Armor Set Effect Cleanup:** Fixes issues with armor set effects being cleaned up under the wrong conditions that caused crashes
    * **Fix Consuming Incorrect Hand:** Fix various DivineRPG items consuming the item in the main hand regardless of the hand actually used
    * **Fix Nightmare Bed Drop:** Fix the Nightmare Bed not dropping when being broken
* **Dank Storage**
    * **Max Int stack voiding:** Fixes Max Int (2.1B) stacks being voided when right clicking on them in a Dank
* **Effortless Building**
    * **Block Transmutation Fix:** Fixes Effortless Building ignoring Metadata when checking for items in inventory
* **Electroblob's Wizardry**
    * **Construct's Armory Armor Fix:** Fixes crash when wearing armors from Construct's Armory
* **Elementary Staffs**
    * **Electric Staff Port:** Reintroduces the 1.5 electric staff behavior along with some subtle particles
    * **Health Staff Player Healing:** Lets the health staff also heal other players (and potentially more living entities)
* **Elenai Dodge 2**
    * **Extinguishing Dodges:** Chance per dodge to extinguish the player when burning
    * **Feathers Helper API Fix:** Fixes server-sided crashes when the Feathers Helper API is utilized
    * **Sprinting Integration:** Configurable consumption of feathers when the player is sprinting
* **Ender IO**
    * **Clear Outdated Redstone Conduit:** When changing colors in the Redstone Conduit GUI, remove the signal from the old color
    * **Fix Chorus Farming StackOverflow:** Fixes the Farming Station Chorus Walker being able to loop though and check the same positions endlessly, causing a StackOverflow
    * **Fix Impulse Hopper NBT Inputs:** Makes inserting into the Impulse Hopper filter by NBT of the relevant ghost item, which is required for actually moving the item
    * **Fix Soul Binder JEI Appearance:** Fixes the Soul Binder having empty ingredients or displaying filled soul vials in the output slot incorrectly
    * **Replace Obelisk Renderer:** Fixes client-side memory leak by replacing obelisk renderer with a simpler one
    * **Save Filter Cycle Buttons Properly:** Fixes an issue where Cycle Buttons for Damage do not report being clicked when in the Picker Overlay, preventing changing Damage values until clicked again
* **Ender Storage**
    * **Fix Frequency Tracking:** Fixes storage frequencies being tracked multiple times
* **Ender Utilities**
    * **Fix GUI Close Slot Crash:** Prevents crashes from processing slot hotkeys after closing Ender Utilities GUIs (e.g. handybag hotkey 1-9 crash)
    * **Show FTB Utilities Buttons in Handy Bag:** Shows the configured FTB Utilities and FTB Library sidebar buttons in Handy Bags
* **Epic Siege Mod**
    * **Disable Digger AI Debug:** Disables leftover debug logging inside the digger AI of the beta builds
* **ExtraBotany**
    * **Livingrock Pedestal Sync Fix:** Prevents Livingrock Pedestal conversion from running independently on the client
* **Extra Utilities 2**
    * **Catch Radar Exception:** Fixes the Radar feature (find in nearby inventories) entirely breaking when near some inventories
    * **Make Radar skip ungenerated chests:** Makes the Radar skip inventories when the loottable for it has not yet been generated
    * **Cursed Earth Mob Persistence:** Prevents Cursed Earth mobs from despawning immediately when the player is far enough. This does not remove the despawn timer (which exists to prevent mob spawn runaway)
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Worldgen Bounds Fix:** Prevents Extra Utilities world generation from placing blocks outside the valid build height.
    * **Fix Deep Dark Stats:** Fixes Mob Attack and Health Statistics being repeatedly doubled
    * **Mutable Machine Block Drops:** Fixes Machine Block drops being immutable, causing a crash on attempting to remove entries from the list.
    * **Creative Mill Harvestability:** Fixes the Creative Mill Generator not respecting the Creative Block Breaking config
    * **Downgrade Potion Recipes Log Level:** Downgrades the message when creating a potion recipe from info to a debug
    * **Unstable Ingots Inventory Scanning:** Prevents CME crashes when iterating over inventory slots in special containers
    * **Fix Kikoku on Dedicated Server:** Fixes issues with the Kikoku weapon not draining max health of the target on dedicated servers
    * **Overloaded Grid bypass:** Allows machines that do not currently use GP (e.g, not using any upgrades) to bypass the overloaded grid check and still operate normally
* **Extreme Reactors**
    * **Mitigate Steam Reactor Crash:** Mitigates NPE in updateServer by no-oping fluid transfers when the direction is null
* **Forestry**
    * **Arborist Villager Trades:** Adds custom emerald to germling trades to the arborist villager
* **FPS Reducer**
    * **Correct FPS Display:** Fixes incorrect FPS number being displayed on the HUD
* **Gaia Dimension**
    * **Fix Restructurer Crash:** Safely access a nullable value when checking recipes in the Restructurer
* **HammerLib**
    * **Optimized ItemColorHelper Rendering:**  Optimizes HammerLib's item color rendering performance, increasing FPS when rendering ItemStacks
    * **Skip Checking URL:** Prevent checking the stopmodreposts api, as it is blocked in some regions and can cause timeouts or significant delays in starting
* **HWYLA**
    * **Keybindings Fix:** Fixes crashes in all menus when changing HWYLA keybindings to unsupported values
* **Immersive Engineering**
    * **Crusher Process Queue Sync Fix:** Prevents Crushers from repeatedly synchronizing and reconstructing their full process queue on clients
    * **Tool Break Fire Event:** Fires the PlayerDestroyItemEvent when an Immersive Engineering tool breaks, fixing a number of cross-compatibility issues
    * **Tool Break Hand Replacement:** Fixes the tool breaking setting the main hand to empty regardless of what hand the tool is in
* **In Control!**
    * **Fix ForgeEventHandler Crash:** Prevents the client thread from modifying a server-only static field
    * **Spawn Rule Stats Fix:** Fixes onJoin spawn rules repeatedly modifying mob attack/health/speed
* **IndustrialCraft 2**
    * **Duplication Fixes:** Fixes various duplication exploits
* **Industrial Foregoing**
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Fix Black Hole Tank Bucket Voiding:** Fix the Black Hole Tank voiding buckets if the player inventory is full by dropping the buckets on the ground
    * **Machines Max Range Off-By-One Fix:** Fixes an off-by-one error where IF Machines would display the max tier of range addon as one less than the actual maximum
* **Infernal Mobs**
    * **Better Entity Names:** Gets the actual display names of entities for improved naming
    * **Particle Pause Fix:** Fixes particles from Infernal Mobs still attempting to emit even when the game is paused
    * **Sticky Recall Compatibility:** Enables compatibility between Infernal Mobs' Sticky effect and Capsule's Recall enchantment
    * **Sticky Pedestal Compatibility:** Enables compatibility between Infernal Mobs' Sticky effect and Reliquary's Pedestal
* **Iron Backpacks**
    * **Duplication Fixes:** Fixes various duplication exploits
* **Iron Chests**
    * **Fix Chest Opening Animation Sync:** Fixes chest opening and closing animations not being synchronized between players
    * **Replace Crystal Chest/Shulker Renderer:** Fixes client-side memory leak by replacing the crystal chest/shulker box renderer with a simpler one (Note: Disables stack size rendering)
* **Item Favorites**
    * **Linux Saving/Loading**: Fixes saving and loading of favorite items on Unix systems
* **Item Stages**
    * **Ingredient Matching:** Changes item matching code to CraftTweaker's ingredient matching system, fixes item NBT issues
* **Jurassic Reborn**
    * **Geneticist Villager House Generation:** Toggles the generation of geneticist houses in villages
* **Key Binding Patch**
    * **Active Key Priority:** Prevents key bindings from activating if another higher-priority key binding is active
* **Mekanism**
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Fluid Tank Extraction:** Fixes a logic error allowing extracting fluids from fluid tanks regardless of requested fluid
* **MmmMmmMmmMmm**
    * **Copy Armor Stacks to Dummy:** Instead of deleting the original itemstack being equipped, use a copy of it and do not drop armor
* **Moar Tinkers**
    * **Baubles Compatibility:** Enables Energy Eater/Repair to pull from baubles
* **Mob Stages**
    * **Spawning Rules Fixes:** Fixes mob replacement ignoring entity spawning rules
* **Modular Magic**
    * **Fix Null Ingredient:** Fix a Null Pointer Exception in a few places caused by not checking if the ingredient is null before attempting to rendering it
* **Modular Routers**
    * **Particle Thread Fix:** Fixes particles being added from the wrong thread which corrupted the particle manager
* **MrTJPCore**
    * **Memory Leak Fix:** Fixes a memory leak associated with EntityPlayer
* **Nether Chest**
    * **Duplication Fixes:** Fixes various duplication exploits
* **Netherrocks**
    * **Right Click Harvesting Fix:** Prevents crashing with mods implementing right click crop harvesting
* **OpenBlocks**
    * **Last Stand Trigger Fix:** Fixes the Last Stand enchantment triggering too early on pre-mitigation damage (before enchants, potions, etc), instead of on post-mitigation damage.
* **Open Glasses 2**
    * **Exception getting Glasses Stack:** Fix a NPE when getting the glasses stack when Baubles or Techguns is installed
* **ProjectRed**
    * **Duplication Fixes:** Fixes various duplication exploits
* **Proper Pumpkins**
    * **Facing Crash Fix:** Fixes a bug where converting a pumpkin from a non-horizontal face would crash
* **Quark**
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Fix Untranslated Link Items:** When using the Link Items feature, if playing on a server, items that are not localized serverside will display the lang code in chat. This only impacts servers.
* **Random Things**
    * **Anvil Crafting Fix:** Fixes a bug where crafting the output of an Anvil recipe would modify the recipe, preventing crafts until restart
    * **Fix Spectre Dimension Teleport Stall:** Fix a bug where teleporting to the Spectre dimension on servers can leave the player stalled out in the void
    * **Item Collector Dupe:** Fixes a duplication exploit connected to the Advanced Item Collector
* **Railcraft**
    * **No Beta Warning:** Disables the beta message warning on world join
* **Recurrent Complex**
    * **Faster Structure Reading:** Structures load faster at startup
* **Redstone Control**
    * **Fix Gate Icons:** Keeps the circuit gate icons working when another mod changes how sprites are loaded (e.g. VintageFix)
* **Requious Frakto**
    * **Particle Fixes:** Fixes server world being leaked to various particles
* **RFTools**
    * **Fully Unregister Dimensions:** Fixes a bug where joining a world or server with any RFTools Dimension registered would disallow entering another world without that dimension until restarting
    * **Fix XNet Channel Crash:** Fixes sporadic crashes when using RFTools Storage XNet channels
* **Roost**
    * **Early Register CT Chickens:** Improves load time by registering ContentTweaker chickens early for Roost to detect them
* **Roots**
    * **Creative Pouch GUI Crash:** Disable opening the Creative Pouch GUI as it immediately crashes
    * **Modifier GUI Voiding:** Fix an issue where disabled modifiers would still consume their material, voiding the 
    * **Icicle Type Saving:** Save the Icicle entity type as NBT, fixing a crash where the type was null
    * **Mortar Spell Dust Fix:** Make the Mortar Spell Dust crafting output a copy of the ItemStack, avoiding issues where the recipe is inadvertently modified
    * **Check Spirit Drop Oredict:** Check if the oredict is registered before adding an entry to the list, preventing a bug when copper or silver ingots or nuggets are disabled
    * **Summon Creatures Ritual Infinite loop:** Make the Summon Creatures Ritual stop when checking if blocks out of world are air, preventing an infinite loop when running the ritual above the void
    * **Prevent Shatter Spell Breaking Unbreakable:** Check if the target block is unbreakable for the Shatter Spell
    * **Disable Element Soil Growth Acceleration:** Disable Elemental Soils triggering updates on redstone updates
* **SimpleDifficulty**
    * **Iron Canteen Interaction Fix:** Fixes the interaction of iron canteens with rain collectors
    * **Altitude Modifier:** Sets additional variables for altitude modifier calculations
    * **Always Drink:** Allows the consumption of drinks at any time, regardless of the thirst bar
    * **Drinking Consumes Water Source:** Causes canteens and manual drinking to consume the source block or a cauldron level of water
    * **Full Canteen Fix:** Prevents canteens from adding water when already full
* **Simply Jetpacks**
    * **Memory Leak Fix:** Fixes a client-side memory leak associated with EntityPlayer
* **Spice Of Life**
    * **Duplication Fixes:** Fixes various duplication exploits
* **SteamWorld**
    * **Sky of Old Dimension Fix:** Fixes a Stack Overflow crash when entering the Sky of Old Dimension
* **Storage Drawers**
    * **Item Voiding Fix:** Prevents voiding of items when near capacity limits
    * **Remove Position from Drops:** Removes position data from drawers that keep their contents when broken, allowing them to stack with each other
    * **Render Range:** Approximate range in blocks at which drawers render contained items
* **Techguns**
    * **Projectile Trail Fix:** Prevents Techguns projectiles from spawning trail particles that never expire
* **Tardis**
    * **Memory Leak Fix:** Fixes a client-side memory leak associated with EntityPlayer
* **Tech Reborn**
    * **Optimized Rolling Machine:** Optimizes the Rolling Machine to reduce tick time
* **The Erebus**
    * **Disable Death Compass:** Disables granting a death compass upon demise without disabling Block o' Bones
    * **Fix Cabbage Drop:** Fixes Cabbage not dropping the correct items in some situations
    * **Fix Quake Hammer Texture:** Fixes the Quake Hammer using the incorrect config option to control its size
    * **Preserved Blocks Fix:** Prevents HWYLA/TOP crashes with preserved blocks
* **EvilCraft**
    * **Vengeance Spirit Regex Cache:** Cache the result of Vengeance Spirit checks against the config, which may attempt to build and check against hundreds of Regex Patterns every tick
    * **Vengeance Spirit Random Performance:** Avoid repeatedly running intensive calculations involving spawning a random Vengeance Spirit
* **The Farlanders**
    * **Duplication Fixes:** Fixes various duplication exploits
* **Thermal Expansion**
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Fluid Transposer Stuck Fix:** Fixes the Fluid Transposer rarely getting stuck while auto-processing fluid containers by ejecting spent/unusable containers from the center slot so crafting can resume
    * **Insolator Custom Monoculture:** Adds Monoculture Cycle integration to desired phytogenic insolator recipes added by ModTweaker
* **Tinkers' Construct**
    * **Disable Rendering Items in Smeltery:** Disables rendering items in the world when they are inside the Smeltery to prevent lag while rendering
    * **Duplication Fixes:** Fixes various duplication exploits
    * **Gaseous Fluids:** Excludes gaseous fluids from being transferable via faucets
    * **JEI Bounds:** Allows JEI to wrap the tinkers' GUIs instead of leaving large empty spaces
    * **Material Blacklist:** Hides tool/bow materials in the 'Materials and You' book
    * **Offhand Shuriken:** Suppresses special abilities of long swords and rapiers when shurikens are wielded in the offhand
    * **Ore Dictionary Cache:** Caches all ore dictionary smelting recipes to speed up game loading
    * **Particle Fixes:** Fixes server world being leaked to various particles
    * **Projectile Despawning:** Despawns unbreakable projectiles faster to improve framerates
    * **Tool Customization:** Sets the attack damage cutoff at which diminishing returns start for any Tinkers' tool and sets the rate at which a tool's attack damage incrementally decays depending on its damage cutoff
* **Tiny Progressions**
    * **Duplication Fixes:** Fixes various duplication exploits
* **TombManyGraves2**
    * **Add Compat Aether Legacy Accessories:** If **Aether Legacy: Capture Accessory Drops** is enabled, allow TombManyGraves2 to have compat with Aether Legacy Accessories
    * **Change Timestamp:** Change the timestamp used from 'MM_dd_YYYY_HH_mm_ss' to an ISO 8601 based format of 'YYYY-MM-dd'T'HH:mm:ss'
    * **Proper World Size Check:** Fix TombManyGraves not spawning the grave due to incorrectly checking world height
* **Void Island Control**
    * **Fix Spawn Island Creation:** Fixes islands not being able to be created if the dimension is not the overworld when visiting the dimension for the first time due to the spawn island not being created
* **Woot**
    * **Cleanup Simulated Kills:** Remove any leftover entities spawned on simulated mob's death
* **XNet**
    * **Fix Various Controller Crashes:** Patches several ArrayIndexOutOfBoundsExceptions in the controller logic
