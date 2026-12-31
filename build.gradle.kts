import me.modmuss50.mpp.ReleaseType

plugins {
    alias(libs.plugins.multimod)
}

group = providers.gradleProperty("maven_group").get()
version = providers.gradleProperty("version").get()

multimod {
    id = providers.gradleProperty("mod_id")
    name = providers.gradleProperty("mod_name")
    description = providers.gradleProperty("mod_description")

    archivesBaseName = providers.gradleProperty("archives_base_name")

    settings {
        repositories {
            maven {
                name = "eclipseisoffline"
                url = uri("https://maven.eclipseisoffline.xyz/releases")
            }
        }
    }

    minecraft {
        minecraft = libs.minecraft
    }

    resourceConfiguration.defaults()

    fabricApi = libs.fabric.api
    neoForgeVersion = libs.versions.neoforge

    sharedDependencies {
        multiModInclude(multiModImplementation(libs.commonpermissionsapi))
    }

    modPublishing {
        base {
            changelog = file("CHANGELOG.md").readText()
            type = ReleaseType.of(properties["release_type"] as String)
        }

        modrinth {
            accessToken = providers.gradleProperty("MODRINTH_API_TOKEN")
            projectId = properties["modrinth_project_id"] as String
            minecraftVersions.addAll(libs.versions.minecraft.release.get().split(","))
        }

        github {
            accessToken = providers.gradleProperty("GITHUB_API_PUBLISH_TOKEN")
            repository = properties["github_repository"] as String
            commitish = properties["git_branch"] as String
        }
    }

    publishing {
        maven {
            name = "eclipseisoffline"
            url = uri("https://maven.eclipseisoffline.xyz/releases")
            credentials(PasswordCredentials::class)
        }
    }
}
