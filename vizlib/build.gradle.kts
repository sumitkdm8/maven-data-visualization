plugins {
    id("com.android.library")
    id("maven-publish")
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "io.github.sumitkdm8.datavisualization"
    compileSdk = 35

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    
    kotlinOptions {
        jvmTarget = "11"
    }
    
    buildFeatures {
        compose = true
    }
    
    publishing {
        singleVariant("release") {
            withSourcesJar()
            withJavadocJar()
        }
    }
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                
                groupId =  project.findProperty("LIBRARY_GROUP_ID") as String
                artifactId = project.findProperty("LIBRARY_ARTIFACT_ID") as String
                version = project.findProperty("LIBRARY_VERSION") as String

                pom {
                    name.set(project.findProperty("LIBRARY_NAME") as String)
                    description.set(project.findProperty("LIBRARY_DESCRIPTION") as String)
                    url.set(project.findProperty("POM_URL") as String)

                    licenses {
                        license {
                            name.set(project.findProperty("POM_LICENCE_NAME") as String)
                            url.set(project.findProperty("POM_LICENCE_URL") as String)
                        }
                    }
                    
                    developers {
                        developer {
                            id.set(project.findProperty("POM_DEVELOPER_ID") as String)
                            name.set(project.findProperty("POM_DEVELOPER_NAME") as String)
                        }
                    }
                    
                    scm {
                        connection.set(project.findProperty("POM_SCM_CONNECTION") as String)
                        developerConnection.set(project.findProperty("POM_SCM_DEV_CONNECTION") as String)
                        url.set(project.findProperty("POM_SCM_URL") as String)
                    }
                }
            }
        }
    }
}

dependencies {
    // Core Android
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    
    // Jetpack Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    
    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    
    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
