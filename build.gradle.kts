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

// Helper for security floors on the checkstyle tool. Declaring on `checkstyle` itself would
// drop the plugin's default checkstyle tool, so the floors live here and `checkstyle` extends them.
val securityFloors by configurations.creating {
    isCanBeResolved = false
    isCanBeConsumed = false
}

configurations.named("checkstyle") {
    extendsFrom(securityFloors)
}

dependencies {
    securityFloors("com.google.guava:guava:33.7.2-jre") {
        because("GHSA-xxph-c9ww-hj94: uncontrolled memory allocation on deserialization; fixed in 33.7.2-jre")
    }
    securityFloors("org.codehaus.plexus:plexus-utils:3.6.1") {
        because("GHSA-6fmv-xxpf-w3cw: directory traversal in extractFile; fixed in 3.6.1")
    }
    securityFloors("org.apache.commons:commons-lang3:3.18.0") {
        because("GHSA-j288-q9x7-2f5v: uncontrolled recursion on long inputs; fixed in 3.18.0")
    }

    annotationProcessor("com.google.guava:guava:33.7.2-jre") {
        because("GHSA-xxph-c9ww-hj94: uncontrolled memory allocation on deserialization; fixed in 33.7.2-jre")
    }
    testAnnotationProcessor("com.google.guava:guava:33.7.2-jre") {
        because("GHSA-xxph-c9ww-hj94: uncontrolled memory allocation on deserialization; fixed in 33.7.2-jre")
    }
}
