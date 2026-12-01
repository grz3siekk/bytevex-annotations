plugins {
    `java-library`
    `maven-publish`
}

java {
    withSourcesJar()
    withJavadocJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(8)
    options.compilerArgs.add("-Xlint:-options")
}

tasks.withType<Javadoc>().configureEach {
    options.encoding = "UTF-8"
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            pom {
                name.set("Bytevex Annotations")
                description.set("Zero-dependency compile-time annotations for the Bytevex Java/Kotlin obfuscator.")
                url.set("https://github.com/grz3siekk/bytevex-annotations")
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                scm {
                    url.set("https://github.com/grz3siekk/bytevex-annotations")
                    connection.set("scm:git:git://github.com/grz3siekk/bytevex-annotations.git")
                    developerConnection.set("scm:git:ssh://github.com/grz3siekk/bytevex-annotations.git")
                }
            }
        }
    }
}
