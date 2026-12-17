import net.minecrell.pluginyml.bukkit.BukkitPluginDescription

// Specify what plugins to use
plugins {
    kotlin("jvm") version "2.3.0"
    // used to package needed dependencies into the jar
    id("com.gradleup.shadow") version "9.2.2"
    // used to generate plugin.yml
    id("de.eldoria.plugin-yml.bukkit") version "0.6.0"
    // used to run a test server locally
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

// Specify the 'group' (eg: io.github.pylonmc.myaddon)
group = project.properties["group"]!!

// Add repositories from which to download dependencies
repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
    maven("https://jitpack.io") {
        name = "JitPack"
    }
    maven("https://repo.xenondevs.xyz/releases")
}

val userProfile: String = System.getenv("USERPROFILE")
val minecraftVersion = "26.3"

// Download dependencies
dependencies {
    compileOnly(kotlin("stdlib"))
    compileOnly("io.github.pylonmc:rebar:0.47.0-26.3")
    compileOnly("io.papermc.paper:paper-api:$minecraftVersion.build.+")
}

kotlin {
    jvmToolchain(25)
}

// Configuration for the output JAR
tasks.shadowJar {
    archiveClassifier = ""
}

// Generate the plugin.yml file using the bukkit gradle plugin
bukkit {
    name = project.name
    main = project.properties["main-class"] as String
    version = project.version.toString()
    apiVersion = "1.21"
    depend = listOf("Rebar")
    load = BukkitPluginDescription.PluginLoadOrder.STARTUP
}

// Run a server using the run server gradle plugin
tasks.runServer {
    doFirst {
        // Remove the plugins folder. This is so any changes to language files etc are propagated.
        val runFolder = project.projectDir.resolve("run")
        runFolder.mkdirs()
        val eula = runFolder.resolve("eula.txt")
        eula.createNewFile()
        eula.writeText("eula=true")
        val pluginsDir = runFolder.resolve("plugins")
        if (!System.getProperty("io.github.pylonmc.pylon.disableConfigReset").toBoolean()) {
            pluginsDir.deleteRecursively()
        }

        pluginsDir.mkdirs()
        copy {
            from("$userProfile/IdeaProjects/parallel-dev-repo/rebar/rebar/build/libs/") {
                include("*.jar")
            }
            into(pluginsDir)
        }
    }

    maxHeapSize = "8G"
    minecraftVersion(minecraftVersion)
}