// Compilación con Gradle (alternativa a NetBeans/Ant). `gradle jar` deja un .jar ejecutable
// con todas las librerías dentro en build/libs/Clippings.jar.
plugins {
    java
    application
}

java {
    toolchain { languageVersion.set(JavaLanguageVersion.of(21)) }
}

sourceSets {
    main {
        java { setSrcDirs(listOf("src")); exclude("Lib/**") }
        resources { setSrcDirs(listOf("src")); exclude("**/*.java", "**/*.form", "Lib/**") }
    }
}

dependencies {
    implementation(fileTree("src/Lib") { include("*.jar") })
}

application {
    mainClass.set("Vista.Clipping")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.jar {
    archiveFileName.set("Clippings.jar")
    manifest { attributes["Main-Class"] = "Vista.Clipping" }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) }) {
        exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA")
    }
}
