import org.gradle.api.Project
import org.gradle.api.artifacts.Configuration
import org.gradle.api.artifacts.component.ModuleComponentSelector
import org.gradle.api.artifacts.result.ResolvedComponentResult
import org.gradle.api.artifacts.result.ResolvedDependencyResult
import org.gradle.api.attributes.Usage
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.project

/**
 * The runtime classpath of a Maven application that declares [modules] in this order. Of a
 * library's versions, Maven picks the one declared nearest to the application, and Gradle the
 * newest.
 */
fun Project.mavenClasspath(modules: List<String>): Configuration {
    var versions = emptyMap<String, String>()
    while (true) {
        val classpath =
            configurations.detachedConfiguration(
                *modules.map { dependencies.project(it) }.toTypedArray()
            )
        classpath.attributes.attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_RUNTIME))
        classpath.resolutionStrategy.force(versions.map { (module, version) -> "$module:$version" })

        // A forced version can have other dependencies, so repeat until the versions stay the same.
        val nearest = nearestVersions(classpath.incoming.resolutionResult.root)
        if (nearest == versions) return classpath
        versions = nearest
    }
}

private fun nearestVersions(root: ResolvedComponentResult): Map<String, String> {
    val versions = mutableMapOf<String, String>()
    val seen = mutableSetOf<String>()
    val queue = ArrayDeque(listOf(root))
    while (queue.isNotEmpty()) {
        for (dependency in queue.removeFirst().dependencies) {
            if (dependency !is ResolvedDependencyResult || dependency.isConstraint) continue
            val module = dependency.selected.moduleVersion!!.module.toString()
            if (!seen.add(module)) continue
            val version = (dependency.requested as? ModuleComponentSelector)?.version.orEmpty()
            if (version.isNotEmpty()) versions[module] = version
            queue.add(dependency.selected)
        }
    }
    return versions
}
