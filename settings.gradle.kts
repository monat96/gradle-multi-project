rootProject.name = "gradle-multi-project"

pluginManagement {
    includeBuild("build-logic")
}

include(
    ":common",
    ":domain",
    ":api",
)
