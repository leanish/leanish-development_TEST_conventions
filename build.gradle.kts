plugins {
    `java-library`
    id("io.github.leanish.java-conventions")
}

group = "io.github.leanish.tests"
version = "1.0.0"
description = "Synthetic convention consumer for supply-chain end-to-end runs."

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

// Security floors for transitive dependencies (recorded in .github/dependency-floors.json).
// The checkstyle floors live in a helper configuration that checkstyle extends: declaring on
// checkstyle itself would stop the checkstyle plugin from supplying its default tool.
val checkstyleSecurityFloors by configurations.creating {
    isCanBeResolved = false
    isCanBeConsumed = false
}

configurations.named("checkstyle") {
    extendsFrom(checkstyleSecurityFloors)
}

dependencies {
    annotationProcessor("com.google.guava:guava:33.7.2-jre") {
        because("GHSA-xxph-c9ww-hj94: floors guava 33.5.0, pulled in by nullaway, google-java-format and auto-common, to the fixed release")
    }
    testAnnotationProcessor("com.google.guava:guava:33.7.2-jre") {
        because("GHSA-xxph-c9ww-hj94: floors guava 33.5.0, pulled in by nullaway, google-java-format and auto-common, to the fixed release")
    }
    checkstyleSecurityFloors("com.google.guava:guava:33.7.2-jre") {
        because("GHSA-xxph-c9ww-hj94: floors guava to the fixed release for the checkstyle tool classpath")
    }
    checkstyleSecurityFloors("org.codehaus.plexus:plexus-utils:3.6.1") {
        because("GHSA-6fmv-xxpf-w3cw: floors plexus-utils 3.3.0 to the fixed 3.x release for the checkstyle tool classpath")
    }
    checkstyleSecurityFloors("org.apache.commons:commons-lang3:3.18.0") {
        because("GHSA-j288-q9x7-2f5v: floors commons-lang3 3.8.1 to the fixed release for the checkstyle tool classpath")
    }
}
