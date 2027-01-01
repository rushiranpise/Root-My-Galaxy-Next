package dev.busung.s25uroot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AppUpdaterTest {

    @Test
    fun aBuildSuffixIsNotAnUpdateOverItsOwnVersion() {
        // Every build carries this suffix so two installs of a version can be told apart; treating
        // it as a difference offered the release already installed as an update, forever.
        assertFalse(
            AppUpdater.isUpdateAvailable(
                latestVersion = "0.2.65",
                currentVersion = "0.2.65+local.4f9a2c1",
            ),
        )
        assertFalse(
            AppUpdater.isUpdateAvailable(
                latestVersion = "0.2.65",
                currentVersion = "0.2.65+ci.42.4f9a2c1",
            ),
        )
    }

    @Test
    fun aNewerReleaseIsAnUpdate() {
        assertTrue(
            AppUpdater.isUpdateAvailable(
                latestVersion = "0.2.66",
                currentVersion = "0.2.65+ci.42.4f9a2c1",
            ),
        )
        assertTrue(
            AppUpdater.isUpdateAvailable(
                latestVersion = "v0.3.0",
                currentVersion = "0.2.65+local.4f9a2c1",
            ),
        )
    }

    @Test
    fun anOlderOrEqualReleaseIsNotAnUpdate() {
        assertFalse(AppUpdater.isUpdateAvailable("0.2.64", "0.2.65+local"))
        assertFalse(AppUpdater.isUpdateAvailable("0.2.65", "0.2.65"))
        assertFalse(AppUpdater.isUpdateAvailable("", "0.2.65"))
    }

    @Test
    fun versionPartsAreComparedAsNumbersNotText() {
        assertTrue(AppUpdater.isUpdateAvailable("0.2.10", "0.2.9"))
        assertTrue(AppUpdater.isUpdateAvailable("0.3", "0.2.9"))
        assertTrue(AppUpdater.compareVersions("1.0.0", "0.9.9") > 0)
        assertEquals(0, AppUpdater.compareVersions("0.2.65", "0.2.65.0"))
        assertTrue(AppUpdater.compareVersions("0.2.64", "0.2.65") < 0)
    }

    @Test
    fun aTagThatIsNotADottedVersionIsNotOfferedAsAnUpdate() {
        assertNull(AppUpdater.versionBase("nightly"))
        assertFalse(AppUpdater.isUpdateAvailable("nightly", "0.2.65+local"))
        assertFalse(AppUpdater.isUpdateAvailable("nightly", "nightly"))
    }

    @Test
    fun aCiTagIsNeverTreatedAsANewerRelease() {
        // ci-1.0-59 is a real release that GitHub returned as latest without the prerelease flag.
        assertFalse(AppUpdater.isUpdateAvailable("ci-1.0-59", "0.13+local.4f9a2c1"))
        assertFalse(AppUpdater.isUpdateAvailable("ci-1.0-59", "1.0+ci.59.4f9a2c1"))
        assertFalse(AppUpdater.isUpdateAvailable("ci-1.0-61", "1.0+ci.61.4f9a2c1"))
    }

    @Test
    fun versionBaseStripsTheDecoration() {
        assertEquals("0.2.65", AppUpdater.versionBase("0.2.65"))
        assertEquals("0.2.65", AppUpdater.versionBase("v0.2.65"))
        assertEquals("0.2.65", AppUpdater.versionBase("0.2.65+ci.42.4f9a2c1"))
        assertEquals("0.2.65", AppUpdater.versionBase("0.2.65-rc1"))
        assertNull(AppUpdater.versionBase(""))
    }

    @Test
    fun stableReleaseTagsOnlyAcceptDottedVersions() {
        assertTrue(AppUpdater.isStableReleaseTag("v0.13"))
        assertTrue(AppUpdater.isStableReleaseTag("0.13"))
        assertTrue(AppUpdater.isStableReleaseTag("v1.2.3"))
        assertFalse(AppUpdater.isStableReleaseTag("ci-1.0-59"))
        assertFalse(AppUpdater.isStableReleaseTag("v1.0-rc1"))
        assertFalse(AppUpdater.isStableReleaseTag("nightly"))
        assertFalse(AppUpdater.isStableReleaseTag(""))
    }

    @Test
    fun releaseListSkipsMislabelledCiReleaseAndPicksStableReleaseApk() {
        val body = """
            [
              {
                "tag_name": "ci-1.0-59",
                "draft": false,
                "prerelease": false,
                "html_url": "https://example.test/ci-1.0-59",
                "assets": [
                  {"name": "RootMyGalaxyNext-1.0-ci59-debug.apk", "browser_download_url": "https://example.test/ci-debug.apk"},
                  {"name": "RootMyGalaxyNext-1.0-ci59.apk", "browser_download_url": "https://example.test/ci.apk"}
                ]
              },
              {
                "tag_name": "v0.13",
                "draft": false,
                "prerelease": false,
                "html_url": "https://example.test/v0.13",
                "assets": [
                  {"name": "RootMyGalaxyNext-0.13-debug.apk", "browser_download_url": "https://example.test/0.13-debug.apk"},
                  {"name": "RootMyGalaxyNext-0.13.apk", "browser_download_url": "https://example.test/0.13.apk"}
                ]
              }
            ]
        """.trimIndent()

        val info = AppUpdater.parseReleaseList(body)
        assertEquals("0.13", info?.versionName)
        assertEquals("https://example.test/0.13.apk", info?.apkUrl)
        assertEquals("https://example.test/v0.13", info?.releaseUrl)
    }

    @Test
    fun releaseListIgnoresDraftAndPrereleaseEntries() {
        val body = """
            [
              {"tag_name": "v2.0", "draft": false, "prerelease": true, "assets": []},
              {"tag_name": "v1.5", "draft": true, "prerelease": false, "assets": []},
              {"tag_name": "v1.4", "draft": false, "prerelease": false, "html_url": "https://example.test/v1.4",
               "assets": [{"name": "RootMyGalaxyNext-1.4.apk", "browser_download_url": "https://example.test/1.4.apk"}]}
            ]
        """.trimIndent()

        val info = AppUpdater.parseReleaseList(body)
        assertEquals("1.4", info?.versionName)
        assertEquals("https://example.test/1.4.apk", info?.apkUrl)
    }

    @Test
    fun aDebugOnlyReleaseDoesNotOfferAnApkToInstall() {
        val body = """
            [
              {"tag_name": "v0.13", "draft": false, "prerelease": false, "html_url": "https://example.test/v0.13",
               "assets": [{"name": "RootMyGalaxyNext-0.13-debug.apk", "browser_download_url": "https://example.test/0.13-debug.apk"}]}
            ]
        """.trimIndent()

        val info = AppUpdater.parseReleaseList(body)
        assertEquals("0.13", info?.versionName)
        assertNull(info?.apkUrl)
        assertEquals("https://example.test/v0.13", info?.releaseUrl)
    }

    @Test
    fun aReleaseListWithOnlyCiBuildsHasNoUpdate() {
        val body = """
            [
              {"tag_name": "ci-1.0-61", "draft": false, "prerelease": false, "assets": []}
            ]
        """.trimIndent()
        assertNull(AppUpdater.parseReleaseList(body))
    }
}
