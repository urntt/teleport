# teleport

## English

English | [中文](#中文)

A client-side Fabric mod for Minecraft: Java Edition that lets the player teleport without asking the server.

`/tp @c …` and `/teleport @c …` take the same arguments as vanilla `/tp`, but they only change your own position on your client, whatever your permissions are. Click TP teleports you to the block you right-click. Quick destinations take you back to where you were, to your home, to your respawn point and more.

## Warning

**This mod is disabled in multiplayer by default. To use it in multiplayer, change the settings on its configuration screen. In OneConfig mode, the mod is off everywhere until you turn it on, and then works on every server.**

A client teleport is not a server teleport. The mod moves your player on your client, and the movement packets your client sends anyway tell the server about the new position. The server, including the integrated server of a singleplayer world, checks that movement like any other. This mod does not try to bypass any check or anti-cheat.

### Multiplayer

- Vanilla servers set you back when a single move is longer than about 10 blocks, or when you pass through blocks in survival or adventure mode.
- Servers that run anti-cheat systems may detect client teleports, which can get you set back, kicked, or banned. Using the mod may also break a server's rules. Check each server's rules before you enable it there. Use it in multiplayer at your own risk.
- If you run the server yourself, [nomovementcheck](https://github.com/urntt/nomovementcheck) is a server-side mod that makes the server accept every position the client reports for the players you trust, so client teleports always work for them.

### Singleplayer

- The integrated server sets you back when a teleport passes through blocks in survival or adventure mode.
- The server counts every block a client teleport takes you down as falling, even when you land on a block. In survival, teleporting 15 blocks down costs as much health as falling 15 blocks.
- Nothing checks the destination. A teleport can put you inside blocks, into lava, or above the void. In a Hardcore world, a careless teleport can end the world.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api).
2. Download the jar from this repository's [Releases](https://github.com/urntt/teleport/releases) page. Each release supports a single Minecraft version, shown after the `+` in its version number. For example, `1.0.0+26.3` is for Minecraft 26.3.
3. Put the jar into your `.minecraft/mods` folder.

Optional:

- [Mod Menu](https://modrinth.com/mod/modmenu) opens the mod's configuration screen from its mod list.
- [OneConfig](https://modrinth.com/mod/oneconfig) can manage the mod instead (see [Settings](#settings)).

## Usage

Without OneConfig, the mod is on by default in singleplayer and disabled on multiplayer servers. To turn it off, pick the **Disabled** mode on the configuration screen. While it is off, commands that would move you only report that teleporting is turned off, and Click TP does nothing. `get`, the menu, `sethome` and `settemp` do not move you and keep working.

### Commands

`@c` stands for "client": the command runs on your client and never reaches the server. Every other `/tp` and `/teleport` command, such as `/tp @s ~ ~10 ~`, is sent to the server as usual.

| Command | Effect |
| --- | --- |
| `/tp @c <x> <y> <z>` | Teleports you to the position. Absolute (`10`), relative (`~5`) and local (`^ ^ ^3`) coordinates work like in vanilla `/tp`. |
| `/tp @c <x> <y> <z> <yaw> <pitch>` | Also sets your rotation, absolute or relative. |
| `/tp @c <x> <y> <z> facing <x> <y> <z>` | Also turns you toward a position. |
| `/tp @c <x> <y> <z> facing entity <entity> [eyes\|feet]` | Also turns you toward an entity. |
| `/tp @c <entity>` | Teleports you to an entity: a player name, a UUID, or a target selector such as `@n[type=minecraft:pig]`. You take its rotation, like in vanilla. |
| `/tp @c back [client\|server\|death]` | Takes you back to a previous position. See below. |
| `/tp @c spawn` | Takes you to your respawn point, once the mod knows it. |
| `/tp @c worldspawn` | Takes you to the world spawn. |
| `/tp @c home` / `/tp @c temp` | Takes you to your saved home or temp location. |
| `/tp @c sethome` / `/tp @c settemp` | Saves your current position as home or temp. |
| `/tp @c entities` | Lists every entity you can teleport to, nearest first (at most 100). |
| `/tp @c` | Shows a menu of destinations. |

Add `get` to the end of any command that leads somewhere, for example `/tp @c home get` or `/tp @c ^ ^ ^10 get`, to see the destination without teleporting. Clicking the coordinates puts a matching `/tp @c` command into the chat box.

Client teleports never change dimension. A destination in another dimension, such as a home saved in the Nether, is shown by `get` but cannot be reached.

The words `back`, `spawn`, `worldspawn`, `home`, `temp`, `sethome`, `settemp` and `entities` take precedence over player names. To teleport to a player with one of those names, use their UUID or a selector such as `@a[name=home,limit=1]`.

### The menu

`/tp @c` shows clickable destinations. Hover over an entry to see where it leads and how far away it is, and click it to teleport:

- **Players**: players and other player-like entities, such as mannequins, that you can teleport to. **All entities** lists every entity instead.
- **Places**: the middle of the block you stand in (facing south), your previous position, your respawn point, the world spawn, home and temp. Home and temp offer to save your position when they are not set.

### Entities the client has not loaded

Your client only knows the entities near you. Selectors only match those. For a player name or UUID it has not loaded, the mod tries, in this order:

1. If you are a spectator, it asks the server to teleport you there with vanilla's spectator teleport, which works at any distance and in any dimension.
2. If the locator bar knows the exact block of that player or entity, the mod teleports you there.
3. Otherwise you get an error with whatever the locator bar knows: the chunk, or only the direction.

Selector arguments that need data only the server has, such as `tag`, `scores`, `advancements`, `predicate`, `gamemode` and `level`, do not match anything on the client.

### Back

The mod remembers where you were before each of these, up to 32 positions in this world:

- **client**: a client teleport, including Click TP and `back` itself. Using `back` twice returns you to where you started.
- **server**: a teleport by the server, such as vanilla `/tp`, an ender pearl or a spectator teleport. When the server moves you back right after a client teleport because it rejected it, that is not recorded.
- **death**: where you died. Before you die in this session, the mod uses the death position vanilla keeps for the recovery compass.

`/tp @c back` goes to the most recent of these in your current dimension that is at least one block away. `/tp @c back <kind>` only considers that kind. The list is cleared when you leave the world.

### Respawn point, home and temp

The respawn point is known after you set it with a bed or respawn anchor ("Respawn point set") or after you respawn. For a bed or respawn anchor in a loaded chunk, `spawn` takes you to where vanilla would respawn you next to it. If the server reports that your bed is missing or obstructed, the mod forgets the bed.

Respawn points, home and temp are saved separately for each singleplayer world, server and Realm in `config/teleport/locations.json`.

### Click TP

Click TP is off by default and only works while the mod is on. When it is on, right-clicking a block within the Click TP reach (64 blocks by default) teleports you there instead of using the block or the item in your hand:

- On the top face of a block, you land on the block.
- On a side face, you land next to the block, at its height.
- On the bottom face, you land right below the block.

The destination is not checked, so you can end up inside blocks. Holding the right mouse button keeps teleporting at vanilla's use pace. While you sneak, Click TP is off and right-clicking works as usual. An entity under your crosshair, such as a villager, is used as usual too. A translucent copy of you shows where you will land.

### Key bindings

The key bindings are under **teleport** in **Options → Controls → Key Binds** and unbound by default:

- **Toggle Click TP** turns Click TP on or off and shows the new state on the action bar. In OneConfig mode, it changes the setting in OneConfig. Where teleporting is turned off or disabled, it only shows why.
- **Open teleport Settings** opens the configuration screen. With Mod Menu installed, you can also open it from the mod list, and with OneConfig, from the mod's OneConfig page.

### Settings

Open the settings screen from Mod Menu, or bind the **Open teleport Settings** key. The button at the top of the screen selects the mode:

| Mode | Effect |
| --- | --- |
| Disabled | The mod is turned off everywhere: `/tp @c` and Click TP do not move you. |
| Custom (default without OneConfig) | The settings on this screen apply. |
| OneConfig (default with OneConfig) | OneConfig manages the mod. Only offered when OneConfig is installed. |

Until you pick a mode, OneConfig mode applies while OneConfig is installed, and Custom mode otherwise. If you pick OneConfig mode and later remove OneConfig, the custom settings apply until you pick another mode.

In Custom mode, these settings apply:

| Setting | Default | Meaning |
| --- | --- | --- |
| Click TP | Off | Whether right-clicking a block teleports you, the same state the **Toggle Click TP** key switches. |
| Click TP Reach | 64 | How far away, in blocks, Click TP finds the block you look at (0 to 32767). |
| Destination Preview | On | Shows a translucent copy of you where Click TP would put you. |
| Multiplayer Mode | Disabled | **Disabled**: never teleports on servers. **Whitelist**: teleports only on servers in the server list. **Blacklist**: teleports on all servers except those in the server list. |
| Server List | Empty | The addresses the whitelist and blacklist modes use. |

In OneConfig mode, the mod's card in OneConfig turns the mod on and off; it is **off by default**. The mod's page in OneConfig holds **Click TP**, **Click TP Reach** and **Destination Preview**, with the same defaults as above; while the card is off, they are locked. There is no multiplayer mode or server list: once the card is on, the mod teleports in singleplayer and on **every server**. To use different settings on some servers, keep them in different OneConfig profiles and switch profiles. This screen shows OneConfig's values greyed out and links to them with **Open in OneConfig**.

The custom settings are saved to `config/teleport.json` as soon as you change them; OneConfig keeps its own (`teleport-oneconfig.json`) with each profile. A configuration file from version 1.1.0, which had an on/off state, defaults and reset rules instead of modes, keeps its other settings and starts in Disabled mode if the mod was off.

The multiplayer mode is a hard limit: on a server it rules out, the mod stays off, and every command that would move you only reports that teleporting is disabled there. `get`, the menu, `sethome` and `settemp` do not move you and work everywhere. Joining another player's LAN world or a Realm counts as multiplayer.

Server list entries are compared with the address you connect to, ignoring upper and lower case. An entry without a port, such as `mc.example.com`, matches the server on any port, while an entry with a port, such as `mc.example.com:25566`, matches only that port. The server list screen marks invalid addresses in red and does not save until they are fixed or removed.

## Development

Building requires the JDK version set by `java_version` in `gradle.properties`.

Build the mod:

```bash
./gradlew build
```

The jar is written to `build/libs/`.

Run the client game tests, which start Minecraft and check the commands against vanilla's own results, the command suggestions in the chat, the destinations, the menus, Click TP, the key bindings, the configuration screen and modes, that every tooltip of the configuration screen fits in the smallest window, and the multiplayer rules and destination sources on a local dedicated server:

```bash
./gradlew runClientGameTest
```

The game tests need a display. On a headless Linux machine, run them under Xvfb. Xvfb offers no sRGB-capable OpenGL visuals, so install Mesa's Vulkan driver (`mesa-vulkan-drivers` on Ubuntu). It renders on the CPU, which the game only accepts when the system property `renderpearl.vulkan.allowcpudevice` is set; `build.gradle` sets it for the game test run only:

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

Screenshots taken by the tests are saved to `build/run/clientGameTest/screenshots/`.

By default, the development client and the tests run without OneConfig. Add `-PoneConfigRuntime=true` to run them with OneConfig installed, which offers the OneConfig mode. In that run, the tests also check that OneConfig mode is the default and starts turned off, that its settings apply on a server no list names once it is on, that the screen opens OneConfig, and that the **Toggle Click TP** key changes and saves OneConfig's setting and updates OneConfig's page:

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

The multiplayer tests start a local dedicated server, so the test setup in `build.gradle` accepts the [Minecraft EULA](https://aka.ms/MinecraftEULA) for that test server.

## License

[MIT](LICENSE)

## 中文

[English](#english) | 中文

一个让玩家无需询问服务器就能传送的 Fabric 客户端模组，适用于 Minecraft: Java Edition。

`/tp @c …` 和 `/teleport @c …` 接受与原版 `/tp` 相同的参数，但无论你有什么权限，它们都只会在你的客户端上修改你自己的位置。Click TP 会把你传送到你右键的方块。快捷目的地可以把你带回之前的位置、你的 home、你的重生点等地方。

## 警告

**该模组在多人游戏下默认禁用。如需在多人游戏中使用，请在配置界面中修改设置。在 OneConfig 模式下，模组在所有地方都保持关闭，直到你手动开启，开启后会在每个服务器上生效。**

客户端传送并不是服务器传送。该模组会在你的客户端上移动你的玩家，而你的客户端本来就会发送的移动数据包会把新的位置告诉服务器。服务器（包括单人世界的内置服务器）会像检查其他移动一样检查这次移动。此模组不会尝试绕过任何检查或反作弊系统。

### 多人游戏

- 当单次移动超过约 10 格，或者在生存模式、冒险模式下穿过方块时，原版服务器会把你拉回。
- 运行反作弊系统的服务器可能会检测到客户端传送，从而导致你被拉回、踢出或封禁。使用该模组也可能违反服务器规则。请在某个服务器上开启它之前查看该服务器的规则，并自行承担在多人游戏中使用的风险。
- 如果服务器是你自己运行的，可以使用 [nomovementcheck](https://github.com/urntt/nomovementcheck)。它是一个服务端模组，可以让服务器接受你所信任的玩家的客户端报告的每一个位置，这样这些玩家的客户端传送就总能成功。

### 单人游戏

- 在生存模式或冒险模式下，如果传送穿过了方块，内置服务器会把你拉回。
- 客户端传送让你向下移动的每一格，服务器都会算作摔落，即使你落在了方块上。在生存模式下，向下传送 15 格造成的伤害与摔落 15 格相同。
- 目的地不会经过任何检查。传送可能会把你送进方块里、岩浆里，或者虚空上方。在极限模式的世界中，一次不小心的传送就可能让这个世界结束。

## 安装

1. 安装 [Fabric Loader](https://fabricmc.net/use/) 和 [Fabric API](https://modrinth.com/mod/fabric-api)。
2. 从仓库的[发布页](https://github.com/urntt/teleport/releases)下载模组。每个模组版本都支持一个特定的 Minecraft 版本（模组版本号中加号后面那部分就对应这个版本的模组支持的 Minecraft 版本，比如模组版本 `1.0.0+26.3` 对应 Minecraft 26.3）。
3. 将下载的模组 jar 放进 `.minecraft/mods` 文件夹。

可选安装：

- [Mod Menu](https://modrinth.com/mod/modmenu)：可以从它的模组列表中打开该模组的配置界面。
- [OneConfig](https://modrinth.com/mod/oneconfig)：可以代替模组自身来管理该模组（详见[设置](#设置)）。

## 使用

在未安装 OneConfig 时，该模组在单人游戏中默认开启，在多人服务器上默认禁用。如需关闭模组，请在配置界面中选择**禁用**模式。模组关闭时，会移动你的命令只会提示传送已关闭，Click TP 也不会有任何作用。`get`、菜单、`sethome` 和 `settemp` 不会移动你，因此仍然可以正常使用。

### 命令

`@c` 代表“client”（客户端）：命令会在你的客户端上运行，永远不会发送到服务器。其他所有 `/tp` 和 `/teleport` 命令（例如 `/tp @s ~ ~10 ~`）都会照常发送到服务器。

| 命令 | 效果 |
| --- | --- |
| `/tp @c <x> <y> <z>` | 把你传送到该位置。绝对坐标（`10`）、相对坐标（`~5`）和局部坐标（`^ ^ ^3`）的用法与原版 `/tp` 相同。 |
| `/tp @c <x> <y> <z> <yaw> <pitch>` | 同时设置你的朝向，可以是绝对值或相对值。 |
| `/tp @c <x> <y> <z> facing <x> <y> <z>` | 同时让你面朝一个位置。 |
| `/tp @c <x> <y> <z> facing entity <entity> [eyes\|feet]` | 同时让你面朝一个实体。 |
| `/tp @c <entity>` | 把你传送到一个实体：可以是玩家名、UUID 或目标选择器，例如 `@n[type=minecraft:pig]`。与原版一样，你会采用该实体的朝向。 |
| `/tp @c back [client\|server\|death]` | 把你带回之前的位置。详见下文。 |
| `/tp @c spawn` | 在模组得知你的重生点后，把你带到重生点。 |
| `/tp @c worldspawn` | 把你带到世界出生点。 |
| `/tp @c home` / `/tp @c temp` | 把你带到已保存的 home 或 temp 位置。 |
| `/tp @c sethome` / `/tp @c settemp` | 把当前位置保存为 home 或 temp。 |
| `/tp @c entities` | 列出所有可以传送到的实体，从近到远排列（最多 100 个）。 |
| `/tp @c` | 显示目的地菜单。 |

在任何指向某个目的地的命令末尾加上 `get`，例如 `/tp @c home get` 或 `/tp @c ^ ^ ^10 get`，即可只查看目的地而不传送。点击坐标会把对应的 `/tp @c` 命令填入聊天框。

客户端传送永远不会切换维度。位于其他维度的目的地（例如保存在下界的 home）可以通过 `get` 查看，但无法到达。

`back`、`spawn`、`worldspawn`、`home`、`temp`、`sethome`、`settemp` 和 `entities` 这些词优先于玩家名。如需传送到使用这些名字的玩家，请使用该玩家的 UUID 或选择器，例如 `@a[name=home,limit=1]`。

### 菜单

`/tp @c` 会显示可点击的目的地。将鼠标悬停在条目上可以查看它指向哪里以及距离有多远，点击即可传送：

- **玩家**：你可以传送到的玩家和其他类似玩家的实体，例如人体模型。**全部实体**会改为列出所有实体。
- **地点**：你所站方块的中心（面朝南）、你之前的位置、你的重生点、世界出生点、home 和 temp。home 和 temp 未设置时，会提供保存当前位置的选项。

### 客户端未加载的实体

你的客户端只知道你附近的实体，选择器也只会匹配这些实体。对于客户端尚未加载的玩家名或 UUID，模组会按以下顺序尝试：

1. 如果你处于旁观模式，模组会请求服务器使用原版的旁观传送把你传送过去，这种传送不受距离和维度限制。
2. 如果定位栏知道该玩家或实体所在的确切方块，模组会把你传送到那里。
3. 否则，你会收到一条错误信息，其中包含定位栏所知道的信息：所在区块，或者只有方向。

需要只有服务器才有的数据的选择器参数，例如 `tag`、`scores`、`advancements`、`predicate`、`gamemode` 和 `level`，在客户端上不会匹配任何实体。

### 返回

模组会记住你在以下每种情况发生前所在的位置，在当前世界中最多记录 32 个位置：

- **client**：客户端传送，包括 Click TP 和 `back` 本身。连续使用两次 `back` 会让你回到出发的位置。
- **server**：服务器进行的传送，例如原版 `/tp`、末影珍珠或旁观传送。如果服务器在客户端传送后立刻因拒绝这次传送而把你拉回，这种情况不会被记录。
- **death**：你死亡的位置。在本次游戏中死亡之前，模组会使用原版为追溯指针保存的死亡位置。

`/tp @c back` 会前往当前维度中最近一次记录的、距离你至少一格的位置。`/tp @c back <kind>` 只考虑指定的类型。离开世界时，该列表会被清空。

### 重生点、home 和 temp

在你使用床或重生锚设置重生点（出现“已设置重生点”提示）之后，或者在你重生之后，模组就会知道你的重生点。如果床或重生锚位于已加载的区块中，`spawn` 会把你带到原版在它旁边让你重生的位置。如果服务器提示你的床已丢失或被阻挡，模组会忘记这张床。

重生点、home 和 temp 会按每个单人世界、服务器和 Realm 分别保存在 `config/teleport/locations.json` 中。

### Click TP

Click TP 默认关闭，并且只在模组开启时生效。开启后，右键 Click TP 触及距离（默认 64 格）内的方块会把你传送到那里，而不是使用该方块或手中的物品：

- 右键方块的顶面，你会落在方块上。
- 右键侧面，你会落在方块旁边，与方块同高。
- 右键底面，你会落在方块正下方。

目的地不会经过检查，因此你可能会进入方块内部。按住鼠标右键会以原版的使用频率持续传送。潜行时 Click TP 不生效，右键照常使用。准星对准的实体（例如村民）也会照常交互。一个半透明的你会显示你将要落地的位置。

### 按键绑定

按键绑定位于**选项 → 按键控制 → 按键绑定**中的 **teleport** 分类下，默认均未绑定：

- **切换 Click TP**会开启或关闭 Click TP 并在动作栏中显示新的状态。在 OneConfig 模式下，它会修改 OneConfig 中的设置。在传送已关闭或被禁用的地方，它只会提示原因。
- **打开 teleport 设置**会打开配置界面。若安装了 Mod Menu，可以从模组列表打开配置界面；若安装了 OneConfig，可以从该模组的 OneConfig 页面打开配置界面。

### 设置

可以从 Mod Menu 打开设置界面，也可以为**打开 teleport 设置**绑定按键。界面顶部的按钮用于选择模式：

| 模式 | 效果 |
| --- | --- |
| 禁用 | 模组在所有地方都关闭：`/tp @c` 和 Click TP 都不会移动你。 |
| 自定义（未安装 OneConfig 时的默认模式） | 使用此界面上的设置。 |
| OneConfig（安装 OneConfig 时的默认模式） | 由 OneConfig 管理模组。只有安装了 OneConfig 后才能选择此模式。 |

在手动选择模式之前，如果安装了 OneConfig，会使用 OneConfig 模式，否则使用自定义模式。如果选择了 OneConfig 模式，但随后卸载了 OneConfig，那么模组会使用自定义设置，直到你选择其他模式。

在自定义模式下，以下设置生效：

| 设置 | 默认值 | 说明 |
| --- | --- | --- |
| Click TP | 关闭 | 右键方块时是否传送，和**切换 Click TP**快捷键控制的是同一个状态。 |
| Click TP 触及距离 | 64 | Click TP 能选中多远的方块，单位为格（0 到 32767）。 |
| 落点预览 | 开启 | 在 Click TP 会把你传送到的位置显示一个半透明的你。 |
| 多人模式 | 全部禁用 | **全部禁用**：在所有服务器上都不传送。**白名单**：只在服务器列表中的服务器上传送。**黑名单**：在服务器列表以外的服务器上传送。 |
| 服务器列表 | 空 | 白名单和黑名单模式使用的服务器地址。 |

在 OneConfig 模式下，OneConfig 中的模组卡片控制模组的开启和关闭，**默认关闭**。该模组在 OneConfig 中的页面包含 **Click TP**、**Click TP 触及距离**和**落点预览**，默认值与上表相同；卡片关闭时，这些设置会被锁定。该模式下没有多人模式和服务器列表：卡片开启后，模组会在单人游戏和**所有服务器**上传送。如需在某些服务器上使用不同的设置，请把它们保存在不同的 OneConfig profile 中并切换 profile。此界面会以灰色显示 OneConfig 中的值，并通过**在 OneConfig 中打开**链接到这些设置。

自定义设置每次修改时都会立即保存到 `config/teleport.json`；OneConfig 会为每个 profile 保存自己的配置文件（`teleport-oneconfig.json`）。1.1.0 版本的配置文件使用开关状态、默认值和恢复默认规则，而不是模式。读取这类配置文件时，其他设置会被保留；如果当时模组处于关闭状态，则会以禁用模式启动。

多人模式限制是一个强限制。如果当前服务器被多人模式排除，模组会保持关闭，所有会移动你的命令都只会提示该服务器已禁用传送。`get`、菜单、`sethome` 和 `settemp` 不会移动你，在任何地方都可以使用。加入其他玩家开放的局域网世界或 Realm 也视为多人游戏。

服务器列表中的条目会与实际连接的服务器地址进行比较，不区分大小写。不带端口的条目（例如 `mc.example.com`）会匹配该服务器的所有端口，而带端口的条目（例如 `mc.example.com:25566`）只会匹配指定端口。服务器列表界面会以红色标记无效地址，在修正或删除这些地址之前无法保存。

## 开发

构建模组需要使用 `gradle.properties` 中 `java_version` 指定的 JDK 版本。

构建模组：

```bash
./gradlew build
```

生成的 jar 文件位于 `build/libs/`。

运行会启动 Minecraft，对照原版自身的结果检查命令，并检查聊天中的命令建议、目的地、菜单、Click TP、快捷键绑定、配置界面和配置模式、配置界面的每个提示框是否都能在最小的窗口中完整显示，以及本地专用服务器上的多人游戏规则和目的地来源的客户端游戏测试：

```bash
./gradlew runClientGameTest
```

游戏测试需要图形显示环境。在无图形界面的 Linux 机器上，需要通过 Xvfb 运行测试。由于 Xvfb 不提供支持 sRGB 的 OpenGL 图形配置，因此需要安装 Mesa 的 Vulkan 驱动（Ubuntu 上的软件包为 `mesa-vulkan-drivers`）。它使用 CPU 进行渲染，而游戏只有在设置了系统属性 `renderpearl.vulkan.allowcpudevice` 时才会接受这种渲染方式，`build.gradle` 只会为游戏测试设置该属性：

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

测试生成的截图保存在 `build/run/clientGameTest/screenshots/`。

默认情况下，开发客户端和测试都不加载 OneConfig。添加 `-PoneConfigRuntime=true` 可以在安装了 OneConfig 的情况下运行，此时可以选择 OneConfig 模式。在这次运行中，测试还会检查 OneConfig 模式是否为默认模式且初始为关闭状态、开启后其设置是否会在任何列表都未列出的服务器上生效、配置界面能否打开 OneConfig，以及**切换 Click TP**快捷键是否会修改并保存 OneConfig 中的设置并更新 OneConfig 的页面：

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

多人游戏测试会启动本地专用服务器，因此 `build.gradle` 中的测试配置会为该测试服务器接受 [Minecraft EULA](https://aka.ms/MinecraftEULA)。

## 许可证

[MIT](LICENSE)
