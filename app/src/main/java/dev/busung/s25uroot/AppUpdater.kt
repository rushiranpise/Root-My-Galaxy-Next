package dev.busung.s25uroot

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

data class UpdateInfo(
    val versionName: String,
    val apkUrl: String?,
    val releaseUrl: String,
)

const val ROOT_MY_GALAXY_URL = "https://github.com/rushiranpise/Root-My-Galaxy-Next"

object AppUpdater {

    // This fork's own repository, and the two things here that have to be right.
    //
    // It is this fork's rather than the one it came from, because the update check downloads whatever
    // APK the API answers with and the other install is signed with a key this app does not hold - an
    // update offered from there could never be installed.
    //
    // And it is the repository's current name rather than a redirect to it. GitHub answers a renamed
    // repository with a redirect that still works today, which is exactly why the name matters: this URL
    // decides which APK the app downloads and prompts someone to install, and a name nobody is holding is
    // a name somebody else can. The full name is what the GitHub API reports for the repository's id.
    private const val GITHUB_API = "https://api.github.com/repos/rushiranpise/Root-My-Galaxy-Next"
    private const val RELEASES_API = "$GITHUB_API/releases?per_page=30"
    private const val RELEASES_PAGE = "$ROOT_MY_GALAXY_URL/releases/latest"
    private val STABLE_TAG = Regex("""^v?\d+(?:\.\d+)*$""")

    suspend fun fetchLatestRelease(): UpdateInfo? = withContext(Dispatchers.IO) {
        try {
            // Read the release list rather than `/releases/latest`: a CI build can be
            // published without the prerelease flag (ci-1.0-59 was), and GitHub's
            // "latest" endpoint then points at it. The list lets us skip that entry
            // and fall back to the newest stable `v<number>` release instead of
            // treating an unparseable CI tag as a newer version.
            val connection = URL(RELEASES_API).openConnection() as HttpURLConnection
            try {
                connection.requestMethod = "GET"
                connection.setRequestProperty("User-Agent", "RootMyGalaxyNext/${BuildConfig.VERSION_NAME}")
                connection.setRequestProperty("Accept", "application/vnd.github+json")
                connection.connectTimeout = 10_000
                connection.readTimeout = 10_000
                if (connection.responseCode != HttpURLConnection.HTTP_OK) return@withContext null
                val body = connection.inputStream.bufferedReader().use { it.readText() }

                parseReleaseList(body)
            } finally {
                connection.disconnect()
            }
        } catch (_: Exception) {
            null
        }
    }

    /** A release tag we are willing to offer as an update: `v1.2.3`, not `ci-1.0-59` or `v1.0-rc1`. */
    internal fun isStableReleaseTag(tag: String): Boolean = STABLE_TAG.matches(tag.trim())

    /**
     * The APK a release should hand to the updater.
     *
     * Release assets publish the debug and release APKs side by side, and GitHub returns them in
     * upload order; the debug file sorts first. Choosing the first `.apk` therefore downloaded the
     * ~77 MB debuggable build instead of the ~7 MB release build. Prefer the non-debug asset and
     * leave the URL null when only a debug build exists, so the caller opens the release page
     * rather than installing the wrong build.
     */
    internal fun pickReleaseApkUrl(assets: JSONArray?): String? {
        if (assets == null) return null
        for (index in 0 until assets.length()) {
            val asset = assets.optJSONObject(index) ?: continue
            val name = asset.optString("name")
            val url = asset.optString("browser_download_url")
            if (!name.endsWith(".apk", ignoreCase = true)) continue
            if (name.contains("debug", ignoreCase = true)) continue
            if (url.isNotBlank()) return url
        }
        return null
    }

    /** Parses one release, accepting only stable, non-draft, non-prerelease releases. */
    internal fun parseStableRelease(release: JSONObject): UpdateInfo? {
        if (release.optBoolean("draft", false) || release.optBoolean("prerelease", false)) return null
        val tag = release.optString("tag_name").trim()
        if (!isStableReleaseTag(tag)) return null
        return UpdateInfo(
            versionName = tag.removePrefix("v"),
            apkUrl = pickReleaseApkUrl(release.optJSONArray("assets")),
            releaseUrl = release.optString("html_url").ifBlank { RELEASES_PAGE },
        )
    }

    /**
     * Picks the newest stable release from GitHub's newest-first release list.
     *
     * GitHub can mark a CI release as latest (ci-1.0-59 was published without the prerelease flag),
     * so the tag shape is checked here rather than trusted from the endpoint. A mislabelled CI entry
     * is skipped and the stable release below it is used.
     */
    internal fun parseReleaseList(body: String): UpdateInfo? {
        val releases = runCatching { JSONArray(body) }.getOrNull() ?: return null
        for (index in 0 until releases.length()) {
            val release = releases.optJSONObject(index) ?: continue
            parseStableRelease(release)?.let { return it }
        }
        return null
    }

    /**
     * Whether [latestVersion], a release tag, is newer than the installed build.
     *
     * Builds carry a `+ci.<run>.<sha>` or `+local.<sha>` suffix so two installs of the same version
     * can be told apart, which means a plain string comparison would report the release already
     * installed as an update and offer it forever. The comparison is therefore on the dotted version
     * numbers, and it also gets `0.2.10` versus `0.2.9` right, which string order does not.
     */
    fun isUpdateAvailable(latestVersion: String, currentVersion: String): Boolean {
        if (latestVersion.isEmpty()) return false
        val latest = versionBase(latestVersion)
        val current = versionBase(currentVersion)
        // A tag that is not a dotted version at all cannot be ordered. Do not turn it into
        // "different": a CI tag such as `ci-1.0-59` would then be offered as an update forever.
        if (latest == null || current == null) return false
        return compareVersions(latest, current) > 0
    }

    /** `v0.2.65+ci.42.ab12cd3` becomes `0.2.65`; null when there is no dotted number in it. */
    internal fun versionBase(version: String): String? {
        val stripped = version.trim()
            .removePrefix("v")
            .substringBefore('+')
            .substringBefore('-')
        return stripped.takeIf { candidate ->
            candidate.isNotEmpty() && candidate.all { it.isDigit() || it == '.' }
        }
    }

    /** Component-wise, so a missing part counts as zero and `0.3` beats `0.2.9`. */
    internal fun compareVersions(latest: String, current: String): Int {
        val latestParts = latest.split('.').map { it.toIntOrNull() ?: 0 }
        val currentParts = current.split('.').map { it.toIntOrNull() ?: 0 }
        for (index in 0 until maxOf(latestParts.size, currentParts.size)) {
            val difference =
                (latestParts.getOrNull(index) ?: 0) - (currentParts.getOrNull(index) ?: 0)
            if (difference != 0) return difference
        }
        return 0
    }

    suspend fun downloadApk(
        context: Context,
        url: String,
        onProgress: (Float) -> Unit = {},
    ): File? = withContext(Dispatchers.IO) {
        val dir = File(context.cacheDir, "updates").apply { mkdirs() }
        val target = File(dir, "update.apk")
        try {
            val connection = URL(url).openConnection() as HttpURLConnection
            try {
                connection.requestMethod = "GET"
                connection.setRequestProperty("User-Agent", "RootMyGalaxyNext/${BuildConfig.VERSION_NAME}")
                connection.connectTimeout = 15_000
                connection.readTimeout = 30_000
                if (connection.responseCode != HttpURLConnection.HTTP_OK) return@withContext null
                val total = connection.contentLength
                val buffer = ByteArray(64 * 1024)
                var downloaded = 0L
                connection.inputStream.use { input ->
                    target.outputStream().use { output ->
                        while (true) {
                            val read = input.read(buffer)
                            if (read < 0) break
                            output.write(buffer, 0, read)
                            downloaded += read
                            if (total > 0) {
                                onProgress((downloaded.toFloat() / total).coerceIn(0f, 1f))
                            }
                        }
                    }
                }
                if (target.length() == 0L) return@withContext null
                target
            } finally {
                connection.disconnect()
            }
        } catch (_: Exception) {
            target.delete()
            null
        }
    }

    fun installApk(context: Context, apk: File): Boolean {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", apk)
        return try {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        }
    }

    fun openReleasesPage(context: Context) {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(RELEASES_PAGE)))
    }
}
