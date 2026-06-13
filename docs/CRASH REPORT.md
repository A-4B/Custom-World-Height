\---- Minecraft Crash Report ----

// Why did you do that?



Time: 2026-06-11 08:03:25

Description: Unexpected error



java.lang.ArrayIndexOutOfBoundsException: Index 48 out of bounds for length 32

&#x09;at knot//net.minecraft.class\_1922$Anonymous$b8cf0743f18c361ab1c3839a14be0047.getBlock(BlockGetterMixin.java:104)

&#x09;at knot//net.minecraft.class\_1922$Anonymous$b8cf0743f18c361ab1c3839a14be0047.apply(BlockGetterMixin.java:63)

&#x09;at knot//net.minecraft.class\_1922$Anonymous$b8cf0743f18c361ab1c3839a14be0047.apply(BlockGetterMixin.java:55)

&#x09;at knot//net.minecraft.class\_1922.method\_17744(class\_1922.java:153)

&#x09;at knot//net.minecraft.class\_1922.method\_17742(class\_1922.java:1050)

&#x09;at knot//net.minecraft.class\_1297.method\_5745(class\_1297.java:2072)

&#x09;at knot//net.minecraft.class\_757.redirect$zkb000$cameratweaks$raycast(class\_757.java:1462)

&#x09;at knot//net.minecraft.class\_757.method\_56153(class\_757.java:324)

&#x09;at knot//net.minecraft.class\_757.method\_3190(class\_757.java:310)

&#x09;at knot//net.minecraft.class\_310.method\_1574(class\_310.java:1842)

&#x09;at knot//net.minecraft.class\_310.method\_1523(class\_310.java:1324)

&#x09;at knot//net.minecraft.class\_310.method\_1514(class\_310.java:947)

&#x09;at knot//net.minecraft.client.main.Main.main(Main.java:265)

&#x09;at net.fabricmc.loader.impl.game.minecraft.MinecraftGameProvider.launch(MinecraftGameProvider.java:514)

&#x09;at net.fabricmc.loader.impl.launch.knot.Knot.launch(Knot.java:72)

&#x09;at net.fabricmc.loader.impl.launch.knot.KnotClient.main(KnotClient.java:23)





A detailed walkthrough of the error, its code path and all known details is as follows:

\---------------------------------------------------------------------------------------



\-- Head --

Thread: Render thread

Stacktrace:

&#x09;at knot//net.minecraft.class\_1922$Anonymous$b8cf0743f18c361ab1c3839a14be0047.getBlock(BlockGetterMixin.java:104)

&#x09;at knot//net.minecraft.class\_1922$Anonymous$b8cf0743f18c361ab1c3839a14be0047.apply(BlockGetterMixin.java:63)

&#x09;at knot//net.minecraft.class\_1922$Anonymous$b8cf0743f18c361ab1c3839a14be0047.apply(BlockGetterMixin.java:55)

&#x09;at knot//net.minecraft.class\_1922.method\_17744(class\_1922.java:153)

&#x09;at knot//net.minecraft.class\_1922.method\_17742(class\_1922.java:1050)

&#x09;at knot//net.minecraft.class\_1297.method\_5745(class\_1297.java:2072)

&#x09;at knot//net.minecraft.class\_757.redirect$zkb000$cameratweaks$raycast(class\_757.java:1462)

&#x09;at knot//net.minecraft.class\_757.method\_56153(class\_757.java:324)

&#x09;at knot//net.minecraft.class\_757.method\_3190(class\_757.java:310)



\-- Uptime --

Details:

&#x09;JVM uptime: 356.170s

&#x09;Wall uptime: 294.171s

&#x09;High-res time: 277.298s

&#x09;Client ticks: 4207 ticks / 210.350s

Stacktrace:

&#x09;at knot//net.minecraft.class\_310.method\_1587(class\_310.java:2411)

&#x09;at knot//net.minecraft.class\_310.method\_54580(class\_310.java:1016)

&#x09;at knot//net.minecraft.class\_310.method\_1514(class\_310.java:971)

&#x09;at knot//net.minecraft.client.main.Main.main(Main.java:265)

&#x09;at net.fabricmc.loader.impl.game.minecraft.MinecraftGameProvider.launch(MinecraftGameProvider.java:514)

&#x09;at net.fabricmc.loader.impl.launch.knot.Knot.launch(Knot.java:72)

&#x09;at net.fabricmc.loader.impl.launch.knot.KnotClient.main(KnotClient.java:23)



\-- Affected level --

Details:

&#x09;All players: 1 total; class\_746{name=gamer\_fardin, id=11, pos=(100.60513841717137, 256.0, 304.6514431302876), mode=CREATIVE, permission=4}

&#x09;Chunk stats: 529, 329

&#x09;Level dimension: minecraft:overworld

&#x09;Level spawn location: World: (0,-60,0), Section: (at 0,4,0 in 0,-4,0; chunk contains blocks 0,-512,0 to 15,511,15), Region: (0,0; contains chunks 0,0 to 31,31, blocks 0,-512,0 to 511,511,511)

&#x09;Level time: 86868 game time, 44248 day time

&#x09;Server brand: fabric

&#x09;Server type: Integrated singleplayer server

&#x09;Tracked entity count: 93



\-- Last reload --

Details:

&#x09;Reload number: 1

&#x09;Reload reason: initial

&#x09;Finished: Yes

&#x09;Packs: vanilla, fabric, alternate-current, anvil-swapper, appleskin, axiom, badoptimizations, bettergrass, betterstats, bettertrims-unofficial, cameratweaks, carpet, chat-copy, chunky, clean-debug, cloth-config, conditional-mixin, connectiblechains, continuity, custom-world-height, custommusicplus, dynamic\_fps, easy-safe, elytratrims, entityculling, exordium, fabric-api, fabric-api-base, fabric-api-lookup-api-v1, fabric-biome-api-v1, fabric-block-api-v1, fabric-block-view-api-v2, fabric-command-api-v2, fabric-content-registries-v0, fabric-convention-tags-v1, fabric-convention-tags-v2, fabric-crash-report-info-v1, fabric-data-attachment-api-v1, fabric-data-generation-api-v1, fabric-dimensions-v1, fabric-entity-events-v1, fabric-events-interaction-v0, fabric-game-rule-api-v1, fabric-item-api-v1, fabric-item-group-api-v1, fabric-key-binding-api-v1, fabric-language-kotlin, fabric-lifecycle-events-v1, fabric-loot-api-v2, fabric-loot-api-v3, fabric-message-api-v1, fabric-model-loading-api-v1, fabric-networking-api-v1, fabric-object-builder-api-v1, fabric-particles-v1, fabric-recipe-api-v1, fabric-registry-sync-v0, fabric-renderer-api-v1, fabric-renderer-indigo, fabric-rendering-fluids-v1, fabric-rendering-v1, fabric-resource-conditions-api-v1, fabric-resource-loader-v0, fabric-screen-api-v1, fabric-screen-handler-api-v1, fabric-sound-api-v1, fabric-tag-api-v1, fabric-transfer-api-v1, fabric-transitive-access-wideners-v1, fabricloader, fasttrading, flashback, forgeconfigapiport, gammautils, gpu\_tape, ig-calculator, immediatelyfast, inventoryprofilesnext, iris, iteminteractions, krypton, languagereload, lattice, lazy-language-loader, libipn, litematica, lithium, malilib, midnightlib, minihud, modmenu, moreculling, noisium, offline-skins, paginatedadvancements, placeholder-api, puzzleslib, reeses-sodium-options, replaymod, scalablelux, sg-wandering-trades, shulker-in-bundle, shulker-in-shulker, shulkerboxtooltip, smoothscroll, sodium, sodium-extra, tcdcommons, trade\_cycling, trender, xaeroworldmap, yet\_another\_config\_lib\_v3, continuity:default, continuity:glass\_pane\_culling\_fix, replaymod\_lang



\-- System Details --

Details:

&#x09;Minecraft Version: 1.21.6

&#x09;Minecraft Version ID: 1.21.6

&#x09;Operating System: Windows 11 (amd64) version 10.0

&#x09;Java Version: 21.0.7, Microsoft

&#x09;Java VM Version: OpenJDK 64-Bit Server VM (mixed mode), Microsoft

&#x09;Memory: 445687536 bytes (425 MiB) / 1241513984 bytes (1184 MiB) up to 4261412864 bytes (4064 MiB)

&#x09;CPUs: 4

&#x09;Processor Vendor: GenuineIntel

&#x09;Processor Name: Intel(R) Core(TM) i3-7020U CPU @ 2.30GHz

&#x09;Identifier: Intel64 Family 6 Model 142 Stepping 9

&#x09;Microarchitecture: Amber Lake

&#x09;Frequency (GHz): 2.30

&#x09;Number of physical packages: 1

&#x09;Number of physical CPUs: 2

&#x09;Number of logical CPUs: 4

&#x09;Graphics card #0 name: Intel(R) HD Graphics 620

&#x09;Graphics card #0 vendor: Intel Corporation

&#x09;Graphics card #0 VRAM (MiB): 1024.00

&#x09;Graphics card #0 deviceId: VideoController1

&#x09;Graphics card #0 versionInfo: 31.0.101.2111

&#x09;Memory slot #0 capacity (MiB): 8192.00

&#x09;Memory slot #0 clockSpeed (GHz): 2.13

&#x09;Memory slot #0 type: DDR4

&#x09;Virtual memory max (MiB): 12199.10

&#x09;Virtual memory used (MiB): 9947.50

&#x09;Swap memory total (MiB): 4096.00

&#x09;Swap memory used (MiB): 915.71

&#x09;Space in storage for jna.tmpdir (MiB): available: 843639.13, total: 953121.00

&#x09;Space in storage for org.lwjgl.system.SharedLibraryExtractPath (MiB): available: 843639.13, total: 953121.00

&#x09;Space in storage for io.netty.native.workdir (MiB): available: 843639.13, total: 953121.00

&#x09;Space in storage for java.io.tmpdir (MiB): available: 843639.13, total: 953121.00

&#x09;Space in storage for workdir (MiB): available: 843639.13, total: 953121.00

&#x09;JVM Flags: 8 total; -XX:+UnlockExperimentalVMOptions -XX:+UseG1GC -XX:G1NewSizePercent=20 -XX:G1ReservePercent=20 -XX:MaxGCPauseMillis=50 -XX:G1HeapRegionSize=16M -Xmx4051m -XX:HeapDumpPath=MojangTricksIntelDriversForPerformance\_javaw.exe\_minecraft.exe.heapdump

&#x09;Fabric Mods: 

&#x09;	alternate-current: Alternate Current 1.9.0

&#x09;	anvil-swapper: Anvil Swapper 1.4.0

&#x09;	appleskin: AppleSkin 3.0.6+mc1.21.6

&#x09;	architectury: Architectury 17.0.6

&#x09;	axiom: Axiom 5.3.0

&#x09;		com\_moulberry\_axiomclientapi: axiomclientapi 1.0.19

&#x09;		com\_moulberry\_mixinconstraints: mixinconstraints 1.0.9

&#x09;		lattice: Lattice 1.3.0

&#x09;	badoptimizations: BadOptimizations 2.2.3

&#x09;	bettergrass: BetterGrassify 1.7.0+fabric.1.21.6

&#x09;		blue\_endless\_jankson: jankson 1.2.3

&#x09;	betterstats: Better Statistics Screen 3.13.9-beta.1+fabric-1.21.6

&#x09;	bettertrims-unofficial: BetterTrims Unofficial 1.0.0

&#x09;	cameratweaks: Camera Tweaks 1.9.2

&#x09;	carpet: Carpet Mod 1.4.176+v250617

&#x09;	chat-copy: Chat Copy 1.0.0

&#x09;	chunky: Chunky 1.4.40

&#x09;	clean-debug: Clean F3 0.4.9

&#x09;	clearwaterlava: ClearWaterLava 1.0

&#x09;	cloth-config: Cloth Config v19 19.0.146

&#x09;		cloth-basic-math: cloth-basic-math 0.6.1

&#x09;	collective: Collective 8.4

&#x09;	connectiblechains: Connectible Chains 2.5.4+1.21.8

&#x09;	continuity: Continuity 3.0.1-beta.1+1.21.6

&#x09;	custom-world-height: Custom world height 1.0.0

&#x09;	custommusicplus: CustomMusic+ 1.0.0

&#x09;	cutthrough: Cut Through 21.6.0

&#x09;	dynamic\_fps: Dynamic FPS 3.9.5

&#x09;		net\_lostluma\_battery: battery 1.3.0

&#x09;	easy-safe: Easy Safe 1.0.0

&#x09;	easyshulkerboxes: Easy Shulker Boxes 21.6.1

&#x09;		iteminteractions: Item Interactions 21.6.2

&#x09;	elytratrims: Elytra Trims 4.1.0

&#x09;	entityculling: EntityCulling 1.8.0

&#x09;	exordium: Exordium 2.0.1

&#x09;		transition: TRansition 1.0.4

&#x09;		trender: TRender 1.0.6

&#x09;	fabric-api: Fabric API 0.128.2+1.21.6

&#x09;		fabric-api-base: Fabric API Base 0.4.64+9ec45cd896

&#x09;		fabric-api-lookup-api-v1: Fabric API Lookup API (v1) 1.6.100+946bf4c396

&#x09;		fabric-biome-api-v1: Fabric Biome API (v1) 16.0.11+946bf4c396

&#x09;		fabric-block-api-v1: Fabric Block API (v1) 1.1.3+946bf4c396

&#x09;		fabric-block-view-api-v2: Fabric BlockView API (v2) 1.0.31+946bf4c396

&#x09;		fabric-command-api-v2: Fabric Command API (v2) 2.2.53+946bf4c396

&#x09;		fabric-content-registries-v0: Fabric Content Registries (v0) 10.0.18+946bf4c396

&#x09;		fabric-convention-tags-v1: Fabric Convention Tags 2.1.38+7f945d5b96

&#x09;		fabric-convention-tags-v2: Fabric Convention Tags (v2) 2.15.3+946bf4c396

&#x09;		fabric-crash-report-info-v1: Fabric Crash Report Info (v1) 0.3.15+946bf4c396

&#x09;		fabric-data-attachment-api-v1: Fabric Data Attachment API (v1) 1.8.10+946bf4c396

&#x09;		fabric-data-generation-api-v1: Fabric Data Generation API (v1) 23.2.3+c265f73696

&#x09;		fabric-dimensions-v1: Fabric Dimensions API (v1) 4.0.19+946bf4c396

&#x09;		fabric-entity-events-v1: Fabric Entity Events (v1) 2.1.1+c9e4727396

&#x09;		fabric-events-interaction-v0: Fabric Events Interaction (v0) 4.0.23+946bf4c396

&#x09;		fabric-game-rule-api-v1: Fabric Game Rule API (v1) 1.0.73+12a186f696

&#x09;		fabric-item-api-v1: Fabric Item API (v1) 11.4.3+946bf4c396

&#x09;		fabric-item-group-api-v1: Fabric Item Group API (v1) 4.2.13+946bf4c396

&#x09;		fabric-key-binding-api-v1: Fabric Key Binding API (v1) 1.0.65+946bf4c396

&#x09;		fabric-lifecycle-events-v1: Fabric Lifecycle Events (v1) 2.6.3+db4dfd8596

&#x09;		fabric-loot-api-v2: Fabric Loot API (v2) 3.0.55+3f89f5a596

&#x09;		fabric-loot-api-v3: Fabric Loot API (v3) 2.0.2+946bf4c396

&#x09;		fabric-message-api-v1: Fabric Message API (v1) 6.1.1+946bf4c396

&#x09;		fabric-model-loading-api-v1: Fabric Model Loading API (v1) 5.2.5+946bf4c396

&#x09;		fabric-networking-api-v1: Fabric Networking API (v1) 5.0.1+946bf4c396

&#x09;		fabric-object-builder-api-v1: Fabric Object Builder API (v1) 21.1.7+946bf4c396

&#x09;		fabric-particles-v1: Fabric Particles (v1) 4.1.7+946bf4c396

&#x09;		fabric-recipe-api-v1: Fabric Recipe API (v1) 8.1.14+946bf4c396

&#x09;		fabric-registry-sync-v0: Fabric Registry Sync (v0) 6.1.27+946bf4c396

&#x09;		fabric-renderer-api-v1: Fabric Renderer API (v1) 7.0.2+946bf4c396

&#x09;		fabric-renderer-indigo: Fabric Renderer - Indigo 4.0.2+946bf4c396

&#x09;		fabric-rendering-fluids-v1: Fabric Rendering Fluids (v1) 3.1.30+fa6cb72b96

&#x09;		fabric-rendering-v1: Fabric Rendering (v1) 12.4.0+e8d43c7696

&#x09;		fabric-resource-conditions-api-v1: Fabric Resource Conditions API (v1) 5.0.24+946bf4c396

&#x09;		fabric-resource-loader-v0: Fabric Resource Loader (v0) 3.1.11+946bf4c396

&#x09;		fabric-screen-api-v1: Fabric Screen API (v1) 2.0.51+946bf4c396

&#x09;		fabric-screen-handler-api-v1: Fabric Screen Handler API (v1) 1.3.136+946bf4c396

&#x09;		fabric-sound-api-v1: Fabric Sound API (v1) 1.0.42+946bf4c396

&#x09;		fabric-tag-api-v1: Fabric Tag API (v1) 1.2.1+946bf4c396

&#x09;		fabric-transfer-api-v1: Fabric Transfer API (v1) 6.0.5+946bf4c396

&#x09;		fabric-transitive-access-wideners-v1: Fabric Transitive Access Wideners (v1) 6.4.1+ac3e15d196

&#x09;	fabric-language-kotlin: Fabric Language Kotlin 1.13.3+kotlin.2.1.21

&#x09;		org\_jetbrains\_kotlin\_kotlin-reflect: kotlin-reflect 2.1.21

&#x09;		org\_jetbrains\_kotlin\_kotlin-stdlib: kotlin-stdlib 2.1.21

&#x09;		org\_jetbrains\_kotlin\_kotlin-stdlib-jdk7: kotlin-stdlib-jdk7 2.1.21

&#x09;		org\_jetbrains\_kotlin\_kotlin-stdlib-jdk8: kotlin-stdlib-jdk8 2.1.21

&#x09;		org\_jetbrains\_kotlinx\_atomicfu-jvm: atomicfu-jvm 0.27.0

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-coroutines-core-jvm: kotlinx-coroutines-core-jvm 1.10.2

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-coroutines-jdk8: kotlinx-coroutines-jdk8 1.10.2

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-datetime-jvm: kotlinx-datetime-jvm 0.6.2

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-io-bytestring-jvm: kotlinx-io-bytestring-jvm 0.7.0

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-io-core-jvm: kotlinx-io-core-jvm 0.7.0

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-serialization-cbor-jvm: kotlinx-serialization-cbor-jvm 1.8.1

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-serialization-core-jvm: kotlinx-serialization-core-jvm 1.8.1

&#x09;		org\_jetbrains\_kotlinx\_kotlinx-serialization-json-jvm: kotlinx-serialization-json-jvm 1.8.1

&#x09;	fabricloader: Fabric Loader 0.19.3

&#x09;		mixinextras: MixinExtras 0.5.4

&#x09;	fasttrading: Fast Trading 0.2.3+1.21.6

&#x09;	ferritecore: FerriteCore 8.0.0

&#x09;	flashback: Flashback 0.36.0

&#x09;	forgeconfigapiport: Forge Config API Port 21.6.2

&#x09;		com\_electronwill\_night-config\_core: core 3.8.2

&#x09;		com\_electronwill\_night-config\_toml: toml 3.8.2

&#x09;	gammautils: Gamma Utils 2.3.5

&#x09;	gpu\_tape: GPU Tape 1.0.6

&#x09;	ig-calculator: IG calculator 1.0.0

&#x09;	immediatelyfast: ImmediatelyFast 1.10.0+1.21.6

&#x09;		net\_lenni0451\_reflect: Reflect 1.3.4

&#x09;	infinitetrading: Infinite Trading 4.6

&#x09;	inventoryprofilesnext: Inventory Profiles Next 2.1.9

&#x09;	iris: Iris 1.9.0+mc1.21.6

&#x09;		io\_github\_douira\_glsl-transformer: glsl-transformer 2.0.1

&#x09;		org\_anarres\_jcpp: jcpp 1.4.14

&#x09;		org\_antlr\_antlr4-runtime: antlr4-runtime 4.13.1

&#x09;	java: OpenJDK 64-Bit Server VM 21

&#x09;	krypton: Krypton 0.2.9

&#x09;		com\_velocitypowered\_velocity-native: velocity-native 3.4.0-SNAPSHOT

&#x09;	languagereload: Language Reload 1.7.4+1.21.6

&#x09;	lazy-language-loader: lazy-language-loader 0.3.8

&#x09;	leavesbegone: Leaves Be Gone 21.6.0

&#x09;	libipn: libIPN 6.5.0

&#x09;	litematica: Litematica 0.23.0

&#x09;	lithium: Lithium 0.17.0+mc1.21.6

&#x09;	malilib: MaLiLib 0.25.0

&#x09;	midnightlib: MidnightLib 1.7.5

&#x09;	minecraft: Minecraft 1.21.6

&#x09;	minihud: MiniHUD 0.36.0

&#x09;	modmenu: Mod Menu 15.0.0-beta.2

&#x09;		placeholder-api: Placeholder API 2.7.0+1.21.6

&#x09;	moreculling: More Culling 1.4.0-beta.1

&#x09;		conditional-mixin: conditional mixin 0.6.3

&#x09;		mixinsquared: MixinSquared 0.2.0

&#x09;	mousetweaks: Mouse Tweaks 2.28

&#x09;	mr\_infinity\_mending: Infinity and Mending 4

&#x09;	mr\_ly\_clumps: Clumps 1-v1.0.3

&#x09;	noisium: Noisium 2.7.0+mc1.21.6

&#x09;	offline-skins: Offline Skins 1.0.0

&#x09;	paginatedadvancements: Paginated Advancements 2.7.0+1.21.7

&#x09;	puzzleslib: Puzzles Lib 21.6.6

&#x09;	quickrightclick: Quick Right-Click 1.7

&#x09;	reeses-sodium-options: Reese's Sodium Options 1.8.4+mc1.21.6

&#x09;	replaymod: Replay Mod 1.21.7-2.6.23

&#x09;	scalablelux: ScalableLux 0.1.4+fabric.b88b7b4

&#x09;	servercore: ServerCore 1.5.13+1.21.6

&#x09;		fabric-permissions-api-v0: fabric-permissions-api 0.4.0-SNAPSHOT

&#x09;		org\_yaml\_snakeyaml: snakeyaml 2.4

&#x09;		space\_arim\_dazzleconf\_dazzleconf-core: dazzleconf-core 1.3.0-M2

&#x09;		space\_arim\_dazzleconf\_dazzleconf-ext-snakeyaml: dazzleconf-ext-snakeyaml 1.3.0-M2

&#x09;	sg-wandering-trades: SG Wandering Trades 1.21.6

&#x09;	shulker-in-bundle: shulker in bundle 1.0.0

&#x09;	shulker-in-shulker: Shulker in shulker 1.0.0

&#x09;	shulkerboxtooltip: Shulker Box Tooltip 5.2.7+1.21.6

&#x09;	shulkerdropstwo: Shulker Drops Two 3.6

&#x09;	smoothscroll: Smooth Scroll 2.2.4

&#x09;	sodium: Sodium 0.6.13+mc1.21.6

&#x09;	sodium-extra: Sodium Extra 0.6.6+mc1.21.6

&#x09;	tcdcommons: TCD Commons API 3.12.8-beta.1+fabric-1.21.6

&#x09;	threatengl: ThreatenGL 2.0.4-release.9

&#x09;	trade\_cycling: Trade Cycling 1.21.6-1.0.18

&#x09;	xaeroworldmap: Xaero's World Map 1.39.10

&#x09;	yet\_another\_config\_lib\_v3: YetAnotherConfigLib 3.7.1+1.21.6-fabric

&#x09;		com\_twelvemonkeys\_common\_common-image: common-image 3.12.0

&#x09;		com\_twelvemonkeys\_common\_common-io: common-io 3.12.0

&#x09;		com\_twelvemonkeys\_common\_common-lang: common-lang 3.12.0

&#x09;		com\_twelvemonkeys\_imageio\_imageio-core: imageio-core 3.12.0

&#x09;		com\_twelvemonkeys\_imageio\_imageio-metadata: imageio-metadata 3.12.0

&#x09;		com\_twelvemonkeys\_imageio\_imageio-webp: imageio-webp 3.12.0

&#x09;		org\_quiltmc\_parsers\_gson: gson 0.2.1

&#x09;		org\_quiltmc\_parsers\_json: json 0.2.1

&#x09;Loaded Shaderpack: (off)

&#x09;Launched Version: fabric-loader-0.19.3-1.21.6

&#x09;Launcher name: java-minecraft-launcher

&#x09;Backend library: LWJGL version 3.3.3-snapshot

&#x09;Backend API: Intel(R) HD Graphics 620 GL version 4.6.0 - Build 31.0.101.2111, Intel

&#x09;Window size: 854x480

&#x09;GFLW Platform: win32

&#x09;Render Extensions: GL\_ARB\_buffer\_storage, GL\_KHR\_debug, GL\_ARB\_vertex\_attrib\_binding, GL\_ARB\_direct\_state\_access

&#x09;GL debug messages: 

&#x09;Is Modded: Definitely; Client brand changed to 'fabric'; Server brand changed to 'fabric'

&#x09;Universe: 400921fb54442d18

&#x09;Type: Integrated Server (map\_client.txt)

&#x09;Graphics mode: fast

&#x09;Render Distance: 8/8 chunks

&#x09;Resource Packs: vanilla, fabric, alternate-current, anvil-swapper, appleskin (incompatible), axiom, badoptimizations (incompatible), bettergrass, betterstats (incompatible), bettertrims-unofficial, cameratweaks, carpet, chat-copy, chunky, clean-debug, cloth-config, conditional-mixin, connectiblechains, continuity, custom-world-height, custommusicplus, dynamic\_fps, easy-safe, elytratrims, entityculling, exordium, fabric-api, fabric-api-base, fabric-api-lookup-api-v1, fabric-biome-api-v1, fabric-block-api-v1, fabric-block-view-api-v2, fabric-command-api-v2, fabric-content-registries-v0, fabric-convention-tags-v1, fabric-convention-tags-v2, fabric-crash-report-info-v1, fabric-data-attachment-api-v1, fabric-data-generation-api-v1, fabric-dimensions-v1, fabric-entity-events-v1, fabric-events-interaction-v0, fabric-game-rule-api-v1, fabric-item-api-v1, fabric-item-group-api-v1, fabric-key-binding-api-v1, fabric-language-kotlin, fabric-lifecycle-events-v1, fabric-loot-api-v2, fabric-loot-api-v3, fabric-message-api-v1, fabric-model-loading-api-v1, fabric-networking-api-v1, fabric-object-builder-api-v1, fabric-particles-v1, fabric-recipe-api-v1, fabric-registry-sync-v0, fabric-renderer-api-v1, fabric-renderer-indigo, fabric-rendering-fluids-v1, fabric-rendering-v1, fabric-resource-conditions-api-v1, fabric-resource-loader-v0, fabric-screen-api-v1, fabric-screen-handler-api-v1, fabric-sound-api-v1, fabric-tag-api-v1, fabric-transfer-api-v1, fabric-transitive-access-wideners-v1, fabricloader, fasttrading, flashback, forgeconfigapiport, gammautils, gpu\_tape, ig-calculator, immediatelyfast, inventoryprofilesnext, iris, iteminteractions, krypton, languagereload, lattice, lazy-language-loader, libipn, litematica, lithium, malilib, midnightlib, minihud, modmenu, moreculling, noisium, offline-skins, paginatedadvancements, placeholder-api, puzzleslib, reeses-sodium-options, replaymod (incompatible), scalablelux, sg-wandering-trades, shulker-in-bundle, shulker-in-shulker, shulkerboxtooltip, smoothscroll, sodium, sodium-extra, tcdcommons (incompatible), trade\_cycling, trender, xaeroworldmap (incompatible), yet\_another\_config\_lib\_v3 (incompatible), continuity:default, continuity:glass\_pane\_culling\_fix

&#x09;Current Language: en\_us

&#x09;Locale: en\_US

&#x09;System encoding: Cp1252

&#x09;File encoding: UTF-8

&#x09;CPU: 4x Intel(R) Core(TM) i3-7020U CPU @ 2.30GHz

&#x09;Server Running: true

&#x09;Player Count: 1 / 8; \[class\_3222\['gamer\_fardin'/11, l='ServerLevel\[New World]', x=100.61, y=256.00, z=304.65]]

&#x09;Active Data Packs: vanilla, fabric, axiom, collective, connectiblechains, easyshulkerboxes (incompatible), elytratrims, fabric-convention-tags-v2, leavesbegone (incompatible), malilib, mr\_infinity\_mending (incompatible), mr\_ly\_clumps

&#x09;Available Data Packs: axiom, collective, connectiblechains, easyshulkerboxes (incompatible), elytratrims, fabric, fabric-convention-tags-v2, leavesbegone (incompatible), malilib, minecart\_improvements, mr\_infinity\_mending (incompatible), mr\_ly\_clumps, redstone\_experiments, trade\_rebalance, vanilla

&#x09;Enabled Feature Flags: minecraft:vanilla

&#x09;World Generation: Stable

&#x09;World Seed: 5972779625203727482

&#x09;Suppressed Exceptions: \~\~NONE\~\~

