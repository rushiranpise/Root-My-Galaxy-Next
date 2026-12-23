package dev.busung.s25uroot

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.os.SystemClock
import android.provider.Settings
import android.view.View
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Autorenew
import androidx.compose.material.icons.rounded.BatterySaver
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.BrightnessAuto
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.DownloadForOffline
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Difference
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.QuestionAnswer
import androidx.compose.material.icons.rounded.SelectAll
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.HourglassEmpty
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import rikka.shizuku.Shizuku
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import dev.busung.s25uroot.dfr.DfrInstall
import dev.busung.s25uroot.dfr.DfrStageArming
import dev.busung.s25uroot.dfr.DfrStageReading
import dev.busung.s25uroot.ui.theme.RootMyGalaxyTheme
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.text.DateFormat
import java.util.Collections
import java.util.Date
import java.util.Locale
import java.util.UUID

class MainActivity : ComponentActivity() {
    private val installViewModel by viewModels<InstallViewModel>()
    private var resumedOnce = false
    private var accentColor by mutableStateOf(AccentColor.Dynamic)
    private var themeMode by mutableStateOf(AppThemeMode.System)
	private var disableKsuModules by mutableStateOf(false)
    private var loadKernelSu by mutableStateOf(true)
    private var kernelsuFlavor by mutableStateOf(KernelSuFlavor.Default)
    private var shizukuMode by mutableStateOf(false)
    private var payloadSources by mutableStateOf<List<PayloadSource>>(emptyList())
    private var bootRootMode by mutableStateOf(false)
    private var rerootAtBoot by mutableStateOf(false)
    private var universalBootRoot by mutableStateOf(false)
    private var timerBootRoot by mutableStateOf(false)
    private var dmcFix by mutableStateOf(false)
    private var armedRetry by mutableStateOf<ArmedRetry?>(null)

    /**
     * The settings card another screen asked this one to open on, or null.
     *
     * Held here rather than in the composition because it arrives with an intent - the run screen's
     * failure card hands one over - and an intent outlives the composition it landed in.
     */
    private var settingsTarget by mutableStateOf<String?>(null)

    /**
     * The run a notification asked this app to show, by its history entry, or null.
     *
     * Read from the intent for the same reason the target above is. It is a run rather than a screen because
     * that is what the notification knows: the boot gate's run is in another process and a run whose process
     * is gone has only its record left, so the record - the entry, written as the run goes - is the one thing
     * every notification about a run can open.
     */
    private var openedRunId by mutableStateOf<String?>(null)

    /**
     * What this launch is, when it is one of the launcher's restart shortcuts rather than a tap on the icon.
     *
     * Read here for the same reason the target above is: it arrives with an intent, and an intent outlives the
     * composition it landed in. Two shortcuts, and only one of them picks a target - the sheet's asks which way
     * out, so a long press cannot reboot a phone into Download mode by accident; the soft restart's asks for
     * the one target that leaves the kernel alone, and falls back to the sheet when this phone has no root.
     */
    private var restartShortcut by mutableStateOf<RestartShortcut?>(null)

    /**
     * The payload an armed retry would run, read from the attempt that armed it.
     *
     * On screen because a retry runs the attempt that failed rather than whatever the app would pick on
     * its own, and that difference is invisible until after the reboot otherwise - by which point the
     * phone has already been rooted with something the user did not choose. Null when nothing was
     * recorded, which is a state worth naming too: the restart then falls back to the cached payload.
     */
    private var retryPayload by mutableStateOf<CachedPayload?>(null)
    private var restartAfterRoot by mutableStateOf(true)
    private var shizukuBootMode by mutableStateOf(false)
    private var bootSettleSeconds by mutableStateOf(BootSettle.DEFAULT_SECONDS)
    private var bootGateSettleSeconds by mutableStateOf(BootSettle.GATE_DEFAULT_SECONDS)
    private var runLimits by mutableStateOf(
        RunLimitsSettings(
            totalSeconds = RunLimits.DEFAULT_TOTAL_SECONDS,
            stallSeconds = RunLimits.DEFAULT_STALL_SECONDS,
            helperSeconds = RunLimits.DEFAULT_HELPER_SECONDS,
        ),
    )

    /** Off until a user turns it on, which is the whole point of it being opt-in. */
    private var exploitOverride by mutableStateOf(ExploitOverride.defaults())
    private var shizukuToken by mutableStateOf("")
    private var partitionReadOnly by mutableStateOf(false)
    private var screenOffDuringRun by mutableStateOf(false)
    private var payloadMode by mutableStateOf(PayloadMode.Online)
    private var notificationPermissionAsked = false
    private var batteryUnrestricted by mutableStateOf(false)
    private var batteryPromptAsked = false
    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    private fun isBatteryUnrestricted(): Boolean =
        getSystemService(PowerManager::class.java)
            ?.isIgnoringBatteryOptimizations(packageName)
            ?: true

    /**
     * Battery optimisation is the restriction that can quietly sink a run nobody is watching: in
     * Doze an unattended install loses its network and its process priority, which is exactly when
     * the boot service needs them. Asked once per install; the settings card that mirrors the same
     * state stays available if the prompt is declined or dismissed.
     */
    private fun maybeRequestBatteryExemption() {
        if (batteryPromptAsked) return
        batteryPromptAsked = true
        if (batteryUnrestricted || AppPreferences.batteryPromptShown(this)) return
        AppPreferences.setBatteryPromptShown(this, true)
        requestBatteryExemption()
    }

    /**
     * Lint's BatteryLife check keeps apps out of Play's battery-whitelist flow; this build ships
     * from GitHub releases, and the exemption is what lets an unattended run reach the network
     * with the screen off.
     */
    @SuppressLint("BatteryLife")
    private fun requestBatteryExemption() {
        if (isBatteryUnrestricted()) {
            // Nothing left to ask for the system dialog would no-op so show where it can be
            // undone instead of leaving the card unresponsive.
            runCatching {
                startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
            }
            return
        }
        val requested = runCatching {
            startActivity(
                Intent(
                    Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                    Uri.parse("package:$packageName"),
                ),
            )
        }.isSuccess
        if (!requested) {
            // Vendor builds without the direct dialog still have the settings list.
            runCatching {
                startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
            }
        }
    }

    /**
     * Asks for POST_NOTIFICATIONS once, when the boot option is switched on, so the foreground
     * service's progress notification is visible. Asking at launch instead would prompt people
     * who never enable the feature.
     */
    private fun maybeRequestNotificationPermission() {
        if (notificationPermissionAsked) return
        notificationPermissionAsked = true
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED
        ) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    /**
     * The Shizuku grant, asked for once as the app opens - see [ShizukuLaunch] for the rule.
     *
     * Called from `onCreate` rather than from a screen, because the grant is not about a screen: it is what
     * every run and every boot launch needs, and asking here is what keeps it out of the way of a run. The flag
     * is the once half of the rule: the activity is recreated for a rotation or a theme change, and a dialog
     * raised again on each of those would be a dialog nobody asked for.
     */
    private fun maybeRequestShizukuPermission() {
        // Once per process, not per activity: see [ShizukuLaunch.takeFirstAsk].
        if (!ShizukuLaunch.takeFirstAsk()) return
        val running = ShizukuController.isRunning()
        if (ShizukuLaunch.shouldAsk(shizukuMode, running, ShizukuController.isGranted())) {
            // Nothing is logged *here*: [ShizukuController.requestPermission] already writes both the ask and
            // the answer it gets, and saying the same sentence beside it put two identical lines in the log
            // for one dialog - which read as two asks. Off the main thread, the same way a run asks: the
            // dialog is Shizuku's to raise and the answer arrives through its listener, and nothing here
            // holds the first frame waiting for it.
            lifecycleScope.launch(Dispatchers.IO) { ShizukuController.requestPermission() }
        } else {
            AppLog.info(AppLogTags.SHIZUKU, ShizukuLaunch.nothingToAskLine(shizukuMode, running))
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.isNavigationBarContrastEnforced = false
        accentColor = AppPreferences.accentColor(this)
        themeMode = AppPreferences.themeMode(this)
		disableKsuModules = AppPreferences.disableKsuModules(this)
        loadKernelSu = AppPreferences.loadKernelSu(this)
        kernelsuFlavor = AppPreferences.kernelsuFlavor(this)
        shizukuMode = AppPreferences.shizukuMode(this)
        payloadSources = AppPreferences.payloadSources(this)
        refreshRootGates()
        dmcFix = AppPreferences.dmcFix(this)
        armedRetry = readArmedRetry()
        retryPayload = readArmedRetryPayload()
        restartAfterRoot = AppPreferences.restartAfterRoot(this)
        shizukuBootMode = AppPreferences.shizukuBootMode(this)
        bootSettleSeconds = AppPreferences.bootSettleSeconds(this)
        bootGateSettleSeconds = AppPreferences.bootGateSettleSeconds(this)
        runLimits = AppPreferences.runLimits(this)
        exploitOverride = AppPreferences.exploitOverride(this)
        shizukuToken = AppPreferences.shizukuAutomationToken(this)
        partitionReadOnly = AppPreferences.partitionReadOnlyMode(this)
        screenOffDuringRun = AppPreferences.screenOffDuringRun(this)
        payloadMode = AppPreferences.payloadMode(this)
        settingsTarget = SettingsTarget.named(intent?.getStringExtra(SettingsTarget.EXTRA))
        openedRunId = intent?.getStringExtra(EXTRA_RUN_ID)
        restartShortcut = restartShortcutOf(intent?.action)
        maybeRestartAfterTheHelper(intent)
        maybeRequestShizukuPermission()
        batteryUnrestricted = isBatteryUnrestricted()
        setContent {
            RootMyGalaxyTheme(accentColor = accentColor, themeMode = themeMode) {
                RootApp(
                    installViewModel = installViewModel,
                    accentColor = accentColor,
                    themeMode = themeMode,
					disableKsuModules = disableKsuModules,
                    loadKernelSu = loadKernelSu,
                    kernelsuFlavor = kernelsuFlavor,
                    shizukuMode = shizukuMode,
                    payloadSources = payloadSources,
                    bootRootMode = bootRootMode,
                    rerootAtBoot = rerootAtBoot,
                    universalBootRoot = universalBootRoot,
                    timerBootRoot = timerBootRoot,
                    dmcFix = dmcFix,
                    armedRetry = armedRetry,
                    retryPayload = retryPayload,
                    restartAfterRoot = restartAfterRoot,
                    shizukuBootMode = shizukuBootMode,
                    bootSettleSeconds = bootSettleSeconds,
                    bootGateSettleSeconds = bootGateSettleSeconds,
                    runLimits = runLimits,
                    exploitOverride = exploitOverride,
                    shizukuToken = shizukuToken,
                    partitionReadOnly = partitionReadOnly,
                    screenOffDuringRun = screenOffDuringRun,
                    payloadMode = payloadMode,
                    batteryUnrestricted = batteryUnrestricted,
                    onStartArmedRetry = ::startArmedRetry,
                    onCancelArmedRetry = ::cancelArmedRetry,
                    requestNotificationPermission = ::maybeRequestNotificationPermission,
                    onRequestBatteryExemption = ::requestBatteryExemption,
                    onAccentColorChanged = { color ->
                        AppPreferences.setAccentColor(this, color)
                        accentColor = color
                    },
                    onThemeModeChanged = { mode ->
                        AppPreferences.setThemeMode(this, mode)
                        themeMode = mode
                    },
					onDisableKsuModulesChanged = { enabled ->
						AppPreferences.setDisableKsuModules(this, enabled)
						disableKsuModules = enabled
					},
                    onLoadKernelSuChanged = { enabled ->
                        AppPreferences.setLoadKernelSu(this, enabled)
                        loadKernelSu = enabled
                    },
                    // Not a preference any more: the payload decides the flavour and
                    // [rememberResolvedPayload] writes it, so this only moves the copy the screens are
                    // drawn from - otherwise the rows would keep showing the previous flavour until the
                    // app was opened again.
                    onPayloadFlavorResolved = { flavor -> kernelsuFlavor = flavor },
                    // Stored per flavour, so naming one for KernelSU does not name one for
                    // KernelSU-Next as well - they are different projects with different versions.
                    onManagerVersionChanged = { version ->
                        AppPreferences.setManagerVersion(this, kernelsuFlavor, version)
                    },
                    onShizukuModeChanged = { enabled ->
                        AppPreferences.setShizukuMode(this, enabled)
                        shizukuMode = enabled
                    },
                    onPayloadSourcesChanged = { sources ->
                        AppPreferences.setPayloadSources(this, sources)
                        payloadSources = sources
                    },
                    onRootGatesChanged = ::refreshRootGates,
                    onBootRootModeChanged = { enabled ->
                        AppPreferences.setBootRootMode(this, enabled)
                        bootRootMode = enabled
                        // The preference turns the other three gates off with this one, so their rows have to
                        // move with it rather than keep showing what the phone no longer holds.
                        if (enabled) {
                            rerootAtBoot = false
                            universalBootRoot = false
                            timerBootRoot = false
                        }
                        // Either way a gate that is already waiting has to be reached, not just the next
                        // boot: a foreground service left running would install - or start the helper -
                        // anyway. Turning this one on stops the helper's gate, which is the alternative it
                        // just replaced; turning it off stops this gate.
                        if (enabled) DfrBootService.stop(this) else AutoRootService.stop(this)
                    },
                    onRestartAfterRootChanged = { enabled ->
                        AppPreferences.setRestartAfterRoot(this, enabled)
                        restartAfterRoot = enabled
                    },
                    onRerootAtBootChanged = { enabled ->
                        AppPreferences.setRerootAtBoot(this, enabled)
                        rerootAtBoot = enabled
                        // Same as the install gate's own toggle: the preference turns the other three gates
                        // off, so their rows move too.
                        if (enabled) {
                            bootRootMode = false
                            universalBootRoot = false
                            timerBootRoot = false
                        }
                        // The same reach the install gate's own toggle has, for the same reason: a gate
                        // that is already waiting on a shell would otherwise start the helper minutes
                        // after the user turned the setting that asked for it off - and turning this one
                        // on stops the install gate, which is the alternative it just replaced.
                        if (enabled) AutoRootService.stop(this) else DfrBootService.stop(this)
                    },
                    onUniversalBootRootChanged = { enabled ->
                        AppPreferences.setUniversalBootRoot(this, enabled)
                        universalBootRoot = enabled
                        // Same as the other three toggles, in both directions: the preference turns the other
                        // three gates off, so their rows move with this one.
                        if (enabled) {
                            bootRootMode = false
                            rerootAtBoot = false
                            timerBootRoot = false
                        }
                        // And the same reach: a gate that is already waiting has to be reached, not just the
                        // next boot. Turning this one on stops the helper's gate as well, because that is one
                        // of the two alternatives it just replaced - and the install gate's service is the one
                        // the chain's own branch runs in, so it is stopped either way.
                        if (enabled) DfrBootService.stop(this)
                        AutoRootService.stop(this)
                    },
                    onTimerBootRootChanged = { enabled ->
                        AppPreferences.setTimerBootRoot(this, enabled)
                        timerBootRoot = enabled
                        // A boot has one gate. Turning this one on turns the other three off, so their
                        // rows move with this one rather than keep showing a choice the phone no longer has.
                        if (enabled) {
                            bootRootMode = false
                            rerootAtBoot = false
                            universalBootRoot = false
                        }
                        // The timer gate runs through the payload service, so that is the one to reach in
                        // both directions: on, to stop a payload gate that is already waiting; off, to stop
                        // this gate's own wait.
                        if (enabled) DfrBootService.stop(this)
                        AutoRootService.stop(this)
                    },
                    // Nothing else moves with the D2 fix's switch: it is not a boot gate, so it neither
                    // takes the other gate's place nor stops a service. What it becomes is the value the
                    // helper reads at the next boot - which is why it is passed on every launch that can
                    // carry it rather than acted on here.
                    onDmcFixChanged = { enabled ->
                        AppPreferences.setDmcFix(this, enabled)
                        dmcFix = enabled
                    },
                    onBootSettleChanged = { seconds ->
                        AppPreferences.setBootSettleSeconds(this, seconds)
                        bootSettleSeconds = seconds
                    },
                    onBootGateSettleChanged = { seconds ->
                        AppPreferences.setBootGateSettleSeconds(this, seconds)
                        bootGateSettleSeconds = seconds
                    },
                    onRunLimitChanged = { limit, seconds ->
                        AppPreferences.setRunLimit(this, limit, seconds)
                        // Read back rather than patched in place, so a stored value that was normalized
                        // on the way in is what the row shows.
                        runLimits = AppPreferences.runLimits(this)
                    },
                    onExploitOverrideChanged = { override ->
                        AppPreferences.setExploitOverride(this, override)
                        exploitOverride = AppPreferences.exploitOverride(this)
                    },
                    onShizukuTokenChanged = { token ->
                        AppPreferences.setShizukuAutomationToken(this, token)
                        shizukuToken = token
                    },
                    onPartitionReadOnlyChanged = { enabled ->
                        AppPreferences.setPartitionReadOnlyMode(this, enabled)
                        partitionReadOnly = enabled
                    },
                    onScreenOffDuringRunChanged = { enabled ->
                        AppPreferences.setScreenOffDuringRun(this, enabled)
                        screenOffDuringRun = enabled
                    },
                    onPayloadModeChanged = { mode ->
                        AppPreferences.setPayloadMode(this, mode)
                        payloadMode = mode
                    },
                    onForgetCachedPayload = {
                        // Says nothing on success: the row it was pressed from already shows
                        // "Nothing cached yet" once this returns.
                        KnownGoodPayloadStore.clear(this)
                    },
                    onShizukuBootModeChanged = { enabled ->
                        AppPreferences.setShizukuBootMode(this, enabled)
                        shizukuBootMode = enabled
                    },
                    openInstaller = ::openInstaller,
                    openUniversalRun = ::openUniversalRun,
                    settingsTarget = settingsTarget,
                    onSettingsTargetHandled = { settingsTarget = null },
                    openedRunEntry = openedRunId,
                    onOpenedRunEntryHandled = { openedRunId = null },
                    restartShortcut = restartShortcut,
                    onRestartShortcutHandled = { restartShortcut = null },
                )
            }
        }
        maybeRequestBatteryExemption()
    }

    /**
     * A target that arrives while this activity is already open.
     *
     * The run screen's failure card is the one caller that does this, and it asks for the existing
     * window rather than a second one: the settings page it wants is in the activity that is already
     * in the back stack, and a fresh instance would put the app's own screens on top of each other.
     */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        settingsTarget = SettingsTarget.named(intent.getStringExtra(SettingsTarget.EXTRA))
        openedRunId = intent.getStringExtra(EXTRA_RUN_ID)
        // The shortcut's own second case: the app is already in the back stack, so the restart is asked for in
        // the window that exists rather than in a second one.
        restartShortcut = restartShortcutOf(intent.action)
        maybeRestartAfterTheHelper(intent)
    }

    /**
     * The restart a helper run leaves owing, asked for by the helper as it finishes.
     *
     * What a run through the helper loads is KernelSU, and a loaded KernelSU does nothing until the Android
     * userspace is built again - which is KernelSU's own soft reboot. The helper cannot ask for it: that is
     * the installed `ksud` run as root, and the helper is the system uid inside `system_server`, which the
     * daemon hands no shell to. This app can, with a grant the user already gave it, and the restart has its
     * own script and its own lock here so two of them cannot start at once. So the helper's whole message is
     * "root is live" and the decision is this side's.
     *
     * Two guards, and neither is a formality. The caller has to be the helper, because this extra names a
     * reboot and any app on the phone can start an exported activity: a screen that accepted one from
     * whatever sent it would be a reboot any app could ask for. And the setting has to be on, because that is
     * exactly what *Auto soft reboot* means - and a restart is the one action here that cannot be offered and
     * then taken back.
     */
    private fun maybeRestartAfterTheHelper(intent: Intent?) {
        if (intent?.getBooleanExtra(DfrInstall.STAGE_TWO_AFTER_ROOT_EXTRA, false) != true) return
        // Two facts can show that the helper is the one asking, and both are needed.
        //
        // The launch's own identity is the precise one, and it is the one that works when the helper opens a
        // window that did not exist. It is *not* enough on its own: the helper's ask to a window that is
        // already up is delivered to that window (the intent arrives at `onNewIntent`, not `onCreate`), and the
        // identity the platform exposes still describes whatever started the window first - the launcher, or
        // this app's own earlier start. That is what made a rooted phone's restart look like a stranger's
        // request, and it is what the two ignored lines in the log were.
        val byLaunch = launchedByTheHelper()
        // The second is the exploit's own mutex, `/dev/df`: the shellcode creates it as root with `O_CREAT|O_EXCL`
        // before any of its work, it is mode 0000, and no app can create or alter it. Present means a chain has
        // armed itself in this boot - which is the only state in which this request means anything.
        val armed = UniversalRootRun.alreadyArmed()
        if (!byLaunch && !armed) {
            AppLog.warn(
                AppLogTags.RESTART,
                "The restart-after-root extra arrived from something other than the helper and " +
                    "${UniversalRootRun.ARMED_MARKER} is absent (from=${launchFrom()}), so it was ignored",
            )
            return
        }
        if (!byLaunch) {
            AppLog.info(
                AppLogTags.RESTART,
                "The helper's restart request arrived at a window that was already open (from=${launchFrom()}), " +
                    "and ${UniversalRootRun.ARMED_MARKER} says this boot was hooked - taking it",
            )
        }
        if (!AppPreferences.restartAfterRoot(this)) {
            AppLog.info(
                AppLogTags.RESTART,
                "The helper loaded KernelSU; Auto soft reboot is off, so the restart is the user's to make",
            )
            return
        }
        AppLog.info(AppLogTags.RESTART, "The helper loaded KernelSU; restarting the userspace to apply it")
        lifecycleScope.launch {
            val outcome = runRecoveryAction(this@MainActivity, RecoveryTool.SoftReboot)
            AppLog.info(
                AppLogTags.RESTART,
                if (outcome.accepted) {
                    "KernelSU accepted the soft reboot the helper's run asked for"
                } else {
                    "The soft reboot the helper's run asked for was refused: ${outcome.detail}"
                },
            )
        }
    }

    /**
     * Whether the helper started this window, which is the only caller allowed to ask for the restart.
     *
     * `getLaunchedFromPackage()` is the accurate accessor and the one this prefers; `callingPackage` answers
     * the same question on the versions before it and is the only one of the two that exists there.
     * Two accessors rather than one because the older one is documented not to be the launching app in every
     * case, and this is a decision about a reboot.
     */
    private fun launchedByTheHelper(): Boolean = launchFrom() == DfrInstall.STAGE_TWO_PACKAGE

    /**
     * The package the platform recorded for this window's launch, when it recorded one.
     *
     * Null is a real answer - the platform records it only for a launch that came through the activity manager
     * as a launch, and a window that was reused keeps the identity of whatever started it first.
     */
    private fun launchFrom(): String? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        launchedFromPackage
    } else {
        callingPackage
    }

    private fun openInstaller(selectionId: String? = null) {
        val installer = Intent(this, InstallActivity::class.java)
            .putExtra(InstallActivity.EXTRA_INSTALL_REQUEST_ID, UUID.randomUUID().toString())
        if (selectionId != null) {
            installer.putExtra(InstallActivity.EXTRA_PROFILE_ID, selectionId)
        }
        startActivity(installer)
    }

    /**
     * Starts the universal root, which is a run of the install screen rather than a screen of its own.
     *
     * The whole of the request is the two answers the picked row carried - which KernelSU and which payload
     * tier - and the install request id is deliberately not among them: that token exists so a *payload* run
     * cannot be started twice by the same intent, and this flow has nothing to resolve before it starts, so it
     * is told to run from the extras alone and refuses on its own terms if this boot cannot take it.
     */
    private fun openUniversalRun(flavor: KernelSuFlavor, tier: PayloadTier) {
        startActivity(
            Intent(this, InstallActivity::class.java)
                .putExtra(InstallActivity.EXTRA_UNIVERSAL, true)
                .putExtra(InstallActivity.EXTRA_UNIVERSAL_FLAVOR, flavor.id)
                .putExtra(InstallActivity.EXTRA_UNIVERSAL_TIER, tier.name),
        )
    }

    /**
     * Re-reads the four root gates into the screen's own copies of them.
     *
     * Each gate is a preference with a switch drawn over it, and two things write those preferences without
     * going through the switch: each setter turns the other three off, and reboot-and-unroot turns all four off
     * before a reboot it is about to perform. So there is one place that reads them - this one, used by the
     * screens that have just moved one and by the launch - rather than each caller keeping its own idea of the
     * gates it did not touch.
     */
    private fun refreshRootGates() {
        bootRootMode = AppPreferences.bootRootMode(this)
        rerootAtBoot = AppPreferences.rerootAtBoot(this)
        universalBootRoot = AppPreferences.universalBootRoot(this)
        timerBootRoot = AppPreferences.timerBootRoot(this)
    }

    /** The retry this device has armed, read together with the boot it would run in. */
    private fun readArmedRetry(): ArmedRetry? =
        ArmedRetry.of(AppPreferences.retryArmedInBoot(this), kernelBootToken())

    /**
     * The payload the armed retry would run, or null when there is no retry or nothing was recorded.
     *
     * Read only while a retry is armed: the record outlives the retry it was made for, and showing a
     * payload on a screen with no retry on it would imply the next boot was about to run something.
     */
    private fun readArmedRetryPayload(): CachedPayload? =
        if (AppPreferences.retryArmed(this)) AttemptedPayloadStore.describe(this) else null

    /**
     * Starts the install a retry was armed for.
     *
     * Offered on Home rather than taken on the way in, which is what it used to be: the app started the
     * run itself the first time it was opened after the boot the retry was armed for, so a phone could
     * begin installing because its owner opened the app to look at something else. The retry is still
     * theirs to take - it is just a tap now, and the screen says what it is for.
     *
     * Consumed before the install starts, so a process death mid-run cannot leave an armed retry that
     * would start another one on the next launch.
     */
    private fun startArmedRetry() {
        AppPreferences.setRetryAfterReboot(this, null)
        armedRetry = null
        retryPayload = null
        openInstaller()
    }

    /** Takes the retry back, which is the only way to stop it running at the next boot. */
    private fun cancelArmedRetry() {
        AppPreferences.setRetryAfterReboot(this, null)
        armedRetry = null
        retryPayload = null
    }

    override fun onResume() {
        super.onResume()
        // Battery optimisation is a system setting, so it can change while the app is backgrounded.
        batteryUnrestricted = isBatteryUnrestricted()
        // A retry is armed on the run screen and consumed by a boot, so coming back from either is
        // exactly when this screen can be wrong about it.
        armedRetry = readArmedRetry()
        retryPayload = readArmedRetryPayload()
        if (resumedOnce) installViewModel.refresh() else resumedOnce = true
    }
}

private enum class AppPage(@StringRes val label: Int, val icon: ImageVector) {
    Overview(R.string.nav_overview, Icons.Rounded.Home),
    History(R.string.nav_history, Icons.Rounded.History),
    Logs(R.string.nav_logs, Icons.Rounded.Terminal),
    Settings(R.string.nav_settings, Icons.Rounded.Settings),
}

private data class LanguageOption(@StringRes val label: Int, val tag: String)

private enum class CompatibilityWarning {
    Device,
    KernelVersion,
}

private val languageOptions = listOf(
    LanguageOption(R.string.language_system, ""),
    LanguageOption(R.string.language_korean, "ko"),
    LanguageOption(R.string.language_english, "en"),
    LanguageOption(R.string.language_german, "de"),
    LanguageOption(R.string.language_japanese, "ja"),
    LanguageOption(R.string.language_chinese, "zh-CN"),
    LanguageOption(R.string.language_chinese_traditional, "zh-TW"),
    LanguageOption(R.string.language_turkish, "tr"),
    LanguageOption(R.string.language_brazillian_portuguese, "pt-BR"),
    LanguageOption(R.string.language_russian, "ru"),
    LanguageOption(R.string.language_vietnamese, "vi"),
    LanguageOption(R.string.language_uzbek, "uz"),
)

/**
 * The KernelSU project's own documentation, which is about KernelSU rather than one flavour.
 *
 * What the app installs is per flavour and lives in [KernelSuFlavor]; this is only the link offered
 * beside the general explanation, and it stays the upstream project's page for both.
 */
private const val KERNEL_SU_HOME_URL = "https://kernelsu.org/"
private const val SHIZUKU_MANAGER_PACKAGE = "moe.shizuku.manager"
private const val SHIZUKU_MANAGER_URL = "https://github.com/thedjchi/Shizuku/releases/"

private fun openShizukuManager(context: Context) {
    val launch = context.packageManager.getLaunchIntentForPackage(SHIZUKU_MANAGER_PACKAGE)
    if (launch != null) {
        context.startActivity(launch)
    } else {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(SHIZUKU_MANAGER_URL)))
    }
}

@Composable
private fun RootApp(
    installViewModel: InstallViewModel,
    accentColor: AccentColor,
    themeMode: AppThemeMode,
	disableKsuModules: Boolean,
    loadKernelSu: Boolean,
    kernelsuFlavor: KernelSuFlavor,
    shizukuMode: Boolean,
    payloadSources: List<PayloadSource>,
    bootRootMode: Boolean,
    rerootAtBoot: Boolean,
    universalBootRoot: Boolean,
    timerBootRoot: Boolean,
    dmcFix: Boolean,
    armedRetry: ArmedRetry?,
    retryPayload: CachedPayload?,
    restartAfterRoot: Boolean,
    shizukuBootMode: Boolean,
    bootSettleSeconds: Int,
    bootGateSettleSeconds: Int,
    runLimits: RunLimitsSettings,
    exploitOverride: ExploitOverrideSettings,
    shizukuToken: String,
    partitionReadOnly: Boolean,
    screenOffDuringRun: Boolean,
    payloadMode: PayloadMode,
    batteryUnrestricted: Boolean,
    onStartArmedRetry: () -> Unit,
    onCancelArmedRetry: () -> Unit,
    onAccentColorChanged: (AccentColor) -> Unit,
    onThemeModeChanged: (AppThemeMode) -> Unit,
	onDisableKsuModulesChanged: (Boolean) -> Unit,
    onLoadKernelSuChanged: (Boolean) -> Unit,
    onRerootAtBootChanged: (Boolean) -> Unit,
    onDmcFixChanged: (Boolean) -> Unit,
    onManagerVersionChanged: (String) -> Unit,
    onShizukuModeChanged: (Boolean) -> Unit,
    onPayloadSourcesChanged: (List<PayloadSource>) -> Unit,
    onBootRootModeChanged: (Boolean) -> Unit,
    /**
     * Asks the shell to re-read all four root gates, for the one action that moves more than one of them:
     * reboot-and-unroot clears the payload, helper, chain, and timer gates together.
     */
    onRootGatesChanged: () -> Unit,
    onUniversalBootRootChanged: (Boolean) -> Unit,
    onTimerBootRootChanged: (Boolean) -> Unit,
    onRestartAfterRootChanged: (Boolean) -> Unit,
    onShizukuBootModeChanged: (Boolean) -> Unit,
    onBootSettleChanged: (Int) -> Unit,
    onBootGateSettleChanged: (Int) -> Unit,
    onRunLimitChanged: (RunLimit, Int) -> Unit,
    onExploitOverrideChanged: (ExploitOverrideSettings) -> Unit,
    onShizukuTokenChanged: (String) -> Unit,
    onPartitionReadOnlyChanged: (Boolean) -> Unit,
    onScreenOffDuringRunChanged: (Boolean) -> Unit,
    onPayloadModeChanged: (PayloadMode) -> Unit,
    onForgetCachedPayload: () -> Unit,
    /** The flavour of the payload that has just become the one a run would use. */
    onPayloadFlavorResolved: (KernelSuFlavor) -> Unit,
    requestNotificationPermission: () -> Unit,
    onRequestBatteryExemption: () -> Unit,
    openInstaller: (String?) -> Unit,
    /**
     * Starts the universal root with one row's two answers.
     *
     * Beside [openInstaller] rather than folded into it because the two requests are not the same request: a
     * payload run is named by a profile this process resolved, and this one is named by a flavour and a tier
     * that no profile describes. It is a callback for the same reason that one is - the sheet is drawn by a
     * function that has no activity to start one from.
     */
    openUniversalRun: (KernelSuFlavor, PayloadTier) -> Unit,
    /** A settings card another screen asked this one to open on, or null. */
    settingsTarget: String?,
    onSettingsTargetHandled: () -> Unit,
    /** The run a notification was about, by its history entry, or null. */
    openedRunEntry: String?,
    onOpenedRunEntryHandled: () -> Unit,
    /** The launcher's restart shortcut was used, or null when this launch did not come from one. */
    restartShortcut: RestartShortcut?,
    onRestartShortcutHandled: () -> Unit,
) {
    val installState by installViewModel.state.collectAsStateWithLifecycle()
    val history by installViewModel.history.collectAsStateWithLifecycle()
    val targetCatalog by installViewModel.targetCatalog.collectAsStateWithLifecycle()
    var selectedPage by remember { mutableStateOf(AppPage.Overview) }
    // A card to open on is only reachable from the settings page, so the page comes first and the jump
    // is left to the page itself: it is the only thing that knows where its own rows are.
    LaunchedEffect(settingsTarget) {
        if (settingsTarget != null) selectedPage = AppPage.Settings
    }
    // The same shape for a run: the record lives on the History page, so the page comes first and the entry
    // itself is opened by the page, which is the only thing that knows when its list has arrived.
    LaunchedEffect(openedRunEntry) {
        if (openedRunEntry != null) selectedPage = AppPage.History
    }
    // The choice the sheet's Next settled, waiting for the one confirmation both kinds of run get. A nullable
    // choice rather than a flag plus the selection it refers to: that shape is a dialog that can be drawn about
    // one run while starting another, and this one cannot be, because the subject and the trigger are the same
    // value.
    var confirming by remember { mutableStateOf<PayloadChoice?>(null) }
    var showTargetPicker by remember { mutableStateOf(false) }
    var showRebootSheet by remember { mutableStateOf(false) }
    // The app's one undo surface. Held here rather than per page, so a deletion on History and a deletion in
    // the residue dialog use the same one - and so neither has to know where it is drawn.
    val snackbarHostState = remember { SnackbarHostState() }
    // What the sheet is opened with when a shortcut's own attempt was refused, so the sheet can show the
    // device's words instead of the same rows that were already tried. Cleared with the sheet.
    var rebootNotice by remember { mutableStateOf<RecoveryOutcome?>(null) }
    var selectedProfile by remember { mutableStateOf<TargetProfile?>(null) }
    var compatibilityWarning by remember { mutableStateOf<CompatibilityWarning?>(null) }
    val device = remember { DeviceSnapshot.current() }
    val context = LocalContext.current
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    // One Shizuku start for the whole app, because two screens offer the button: Home's checklist when
    // Shizuku is not running, and the Shizuku rows in Settings. The request, what the attempt said and the
    // result are the same three things wherever it was pressed, and a second implementation would be a
    // second set of routes and a second place for them to disagree with the screen that reports them.
    var shizukuStarting by remember { mutableStateOf(false) }
    var shizukuStartResult by remember { mutableStateOf<String?>(null) }
    // What the attempt said as it went. The result line alone was not enough to act on: "Shizuku could
    // not be started" over three routes with different fixes reads as nothing having happened, which is
    // exactly how it read.
    var shizukuStartLog by remember { mutableStateOf<List<String>>(emptyList()) }
    val startShizuku: () -> Unit = {
        if (!shizukuStarting) {
            shizukuStarting = true
            scope.launch {
                // Written from the start attempt's own thread (it runs on IO) and read here once it is
                // done, so the list is the attempt's, not the screen's.
                val lines = Collections.synchronizedList(mutableListOf<String>())
                val outcome = ShizukuStarter.start(
                    context = context,
                    shell = { command ->
                        KernelSuRuntime.rootShell(command) ?: ShizukuController.ShellResult(
                            NO_ROOT_SHELL_EXIT,
                            context.getString(R.string.error_shizuku_start_no_root),
                        )
                    },
                    onLog = { line -> lines += line },
                )
                shizukuStarting = false
                shizukuStartLog = lines.toList()
                shizukuStartResult =
                    if (outcome.started) context.getString(R.string.status_shizuku_started)
                    else outcome.detail.ifBlank { context.getString(R.string.error_shizuku_start_no_root) }
            }
        }
    }
    // The grant this app can ask for and Shizuku sends no callback about, in the one shape both screens
    // need: whether it landed, so the caller can decide what its own switch or row should say now.
    val requestShizukuPermission: suspend () -> Boolean = { ShizukuController.requestPermission() }

    shizukuStartResult?.let { result ->
        AlertDialog(
            onDismissRequest = { shizukuStartResult = null },
            icon = { Icon(Icons.Rounded.PowerSettingsNew, contentDescription = null) },
            title = {
                DialogDimAmount(0.34f)
                Text(stringResource(R.string.settings_shizuku_start))
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(result)
                    if (shizukuStartLog.isNotEmpty()) {
                        Text(
                            stringResource(R.string.shizuku_start_attempt_log),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = shizukuStartLog.takeLast(SHIZUKU_START_LOG_LINES).joinToString("\n"),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = SHIZUKU_START_LOG_MAX_HEIGHT)
                                .verticalScroll(rememberScrollState()),
                            fontFamily = FontFamily.Monospace,
                            fontSize = 12.sp,
                            lineHeight = 17.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            },
            confirmButton = {
                // A report, not a question: one answer, and it wears the filled fill because there is
                // nothing here to choose between and a lone quiet button under a log reads as disabled.
                AppDialogActions(
                    listOf(
                        AppAction(R.string.action_close, AppActionRole.Priority) {
                            clickHaptic(view)
                            shizukuStartResult = null
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    // The shortcut's ask, acted on rather than initialised from, so the same path serves a cold start and an
    // app already in the back stack: it arrives either way, is acted on, and is cleared.
    LaunchedEffect(restartShortcut) {
        when (val asked = restartShortcut) {
            null -> Unit
            RestartShortcut.Options -> {
                onRestartShortcutHandled()
                showRebootSheet = true
            }
            // In its own coroutine, because this one is keyed on the ask and the ask is cleared the moment it
            // is read: the probe and the restart outlive the effect that starts them, and a coroutine
            // cancelled for the state change it caused would drop the restart on the floor.
            RestartShortcut.SoftRestart -> scope.launch {
                onRestartShortcutHandled()
                when (val outcome = runSoftRestartShortcut(context)) {
                    // Nothing to show: the userspace it restarted is going away, and a message about it would
                    // be drawn by a process that no longer exists.
                    SoftRestartShortcutOutcome.Requested -> Unit
                    is SoftRestartShortcutOutcome.OpenSheet -> {
                        rebootNotice = outcome.report
                        showRebootSheet = true
                    }
                }
            }
        }
    }
    var updateStatus by remember { mutableStateOf<UpdateStatus>(UpdateStatus.Idle) }
    var updateCardDismissed by remember { mutableStateOf(false) }
    // What the framework came back with after the last restart, read once here because here is the one
    // screen every launch goes through: the restart ends the process that asked for it, so its result
    // has no other place to be read from. Read away as it is read - a result is news, and the app runs
    // in several processes.
    var frameworkRestart by remember { mutableStateOf<FrameworkRestartReport?>(null) }
    var frameworkRestartDismissed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        val report = withContext(Dispatchers.IO) {
            ZygoteRestartReport
                .consume(ZygoteRestartReport.file(context), kernelBootToken())
                ?.also { AppLog.info(AppLogTags.KERNEL_SU, ZygoteRestartReport.logLine(context, it)) }
        }
        frameworkRestart = report
    }
    // The updater stands down while a run is in flight, and says so when it is asked.
    //
    // A run's delicate part is the payload's own timing, and an update check or a download beside it is
    // network, CPU and - if it succeeds - a package install prompt, none of which the run asked for. The
    // validated baseline this app's runtime is measured against keeps its own updater inert for exactly
    // this reason; keeping the feature and refusing to use it during a run is the narrower version of
    // that, and the honest one for an app that does ship update notifications.
    val runInFlight = installState.busy
    var updateRefusedDuringRun by remember { mutableStateOf(false) }
    val checkForUpdate: () -> Unit = {
        if (runInFlight) {
            updateRefusedDuringRun = true
        } else if (!updateStatus.busy) {
            updateStatus = UpdateStatus.Checking
            scope.launch {
                val info = AppUpdater.fetchLatestRelease()
                updateStatus = when {
                    info == null -> UpdateStatus.Failed
                    AppUpdater.isUpdateAvailable(info.versionName, BuildConfig.VERSION_NAME) ->
                        UpdateStatus.Available(info)
                    else -> UpdateStatus.UpToDate
                }
            }
        }
    }
    // What the cache holds, kept here because the plan needs it and the plan is built synchronously.
    // Reloaded whenever a run's phase changes, since a finished run is what publishes a cache entry.
    var cachedPayload by remember { mutableStateOf<CachedPayload?>(null) }
    LaunchedEffect(installState.phase) {
        cachedPayload = withContext(Dispatchers.IO) { KnownGoodPayloadStore.describe(context) }
    }
    // Built on demand rather than on every recomposition: only the run-plan dialog needs it.
    val runPlan: () -> RunPlanDisplay = {
        // Offline mode resolves nothing: the run it is about to start is the cached payload, so the
        // plan describes that one. Reading the catalog here would describe a run the mode exists to
        // avoid, and an offline plan that named some other target's source would be a plan about
        // another app's run.
        val resolved = if (payloadMode == PayloadMode.Offline) {
            cachedPayload?.profile()
        } else {
            targetCatalog.profiles.resolveFor(device)
        }
        // No profile can ask for a fresh session any more: the flag is no longer read from a feed entry, so
        // every target is run the way the official app runs it - one policy, with its own numbers.
        val freshSession = false
        val cachedOffset = installViewModel.cachedOffsetForThisBoot()
        RunPlanDisplay(
            deviceLabel = "${device.model} \u00b7 ${device.kernelRelease}",
            targetLabel = resolved?.let { "${it.displayName} (${it.profileId})" },
            // The revision is named when the catalog resolved one, because "which branch" and "which
            // revision of it" are different answers and only the second one is reproducible.
            sourceLabel = resolved?.sourceLabel?.takeIf(String::isNotBlank)?.let { label ->
                resolved.sourceCommit.takeIf(String::isNotBlank)
                    ?.let { "$label @ ${it.take(7)}" }
                    ?: label
            },
            unresolvedNote = if (resolved != null) {
                null
            } else when {
                payloadMode == PayloadMode.Offline ->
                    context.getString(R.string.run_plan_offline_no_cache)
                targetCatalog.loading -> context.getString(R.string.run_plan_catalog_loading)
                targetCatalog.error != null -> targetCatalog.error
                targetCatalog.profiles.isEmpty() -> context.getString(R.string.run_plan_catalog_empty)
                else -> context.getString(R.string.run_plan_no_target)
            },
            freshSession = freshSession,
            shizuku = shizukuMode,
            payloadMode = payloadMode,
            partitionReadOnly = partitionReadOnly,
            cachedOffset = cachedOffset,
            // The policy a run would actually use, resolved here from the same stored override a run
            // reads - so the preview shows the environment the run will get and names the side that
            // chose each of the three numbers a user can move.
            plan = InstallViewModel.exploitPlan(
                freshSession,
                cachedOffset,
                shizukuMode,
                ExploitOverride.resolve(ExploitRoutePolicy.LEGACY),
                AppPreferences.bootSettleSeconds(context),
                // The same resolution a run performs, from the same stored values: a plan that showed
                // the defaults while the run enforced the user's choices would be a plan about another
                // app's run.
                RunLimits.resolve(AppPreferences.runLimits(context), freshSession),
            ),
        )
    }
    val startDownload: (UpdateInfo) -> Unit = { info ->
        val apkUrl = info.apkUrl
        if (runInFlight) {
            updateRefusedDuringRun = true
        } else if (apkUrl == null) {
            AppUpdater.openReleasesPage(context)
        } else {
            updateStatus = UpdateStatus.Downloading(info, 0f)
            scope.launch {
                val apk = AppUpdater.downloadApk(context, apkUrl) { progress ->
                    updateStatus = UpdateStatus.Downloading(info, progress)
                }
                if (apk == null || !AppUpdater.installApk(context, apk)) {
                    Toast.makeText(context, context.getString(R.string.updater_download_failed), Toast.LENGTH_SHORT).show()
                    AppUpdater.openReleasesPage(context)
                }
                updateStatus = UpdateStatus.Available(info)
            }
        }
    }
    // Not asked for at all while a run is in flight: an automatic check the user did not request is the
    // last thing that should reach the network next to an exploit, and the card can wait for the run.
    LaunchedEffect(Unit) { if (!installState.busy) checkForUpdate() }

    if (updateRefusedDuringRun) {
        AlertDialog(
            onDismissRequest = { updateRefusedDuringRun = false },
            icon = { Icon(Icons.Rounded.SystemUpdate, contentDescription = null) },
            title = {
                DialogDimAmount(0.34f)
                Text(stringResource(R.string.updater_run_in_progress_title))
            },
            text = { Text(stringResource(R.string.updater_run_in_progress)) },
            confirmButton = {
                AppDialogActions(
                    listOf(
                        AppAction(R.string.action_close, AppActionRole.Priority) {
                            clickHaptic(view)
                            updateRefusedDuringRun = false
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    if (showRebootSheet) {
        RebootSheet(
            notice = rebootNotice,
            onDismiss = {
                showRebootSheet = false
                rebootNotice = null
            },
        )
    }

    if (showTargetPicker) {
        TargetSelectionSheet(
            device = device,
            catalog = targetCatalog,
            onDismiss = { showTargetPicker = false },
            onRetry = installViewModel::loadTargetCatalog,
            // Two kinds of row, two ways on from here, and the difference is real rather than a
            // screen's preference: one runs the payload flow through the helper, and the other runs
            // the chain that needs no helper, no temporary root and no Shizuku at all.
            onNext = { choice ->
                showTargetPicker = false
                when (choice) {
                    is PayloadChoice.Device -> {
                        val profile = choice.profile
                        selectedProfile = profile
                        // A payload picked by hand is a decision about which KernelSU this phone will
                        // load, so the flavour follows it from here - before the run that proves it
                        // works, because the manager is installed to drive the load that run performs.
                        // The state is updated with the preference: the rows that read it are on other
                        // screens and are drawn from this one's value.
                        rememberResolvedPayload(context, profile)
                        onPayloadFlavorResolved(profile.flavor)
                        compatibilityWarning = when {
                            !profile.matchesDevice(device) -> CompatibilityWarning.Device
                            !profile.matchesKernelVersion(device) -> CompatibilityWarning.KernelVersion
                            else -> null
                        }
                        if (compatibilityWarning == null) confirming = choice
                    }
                    is PayloadChoice.Universal -> {
                        // Nothing is written here, and that is the one thing this branch does have to
                        // get right: which KernelSU this run loads is decided by the payload it
                        // *resolves*, so the run writes the flavour itself, once, after resolving -
                        // the single writer this project allows. A flavour written from a row would be
                        // a second writer, and it would be writing the one that was *asked* for.
                        selectedProfile = null
                        compatibilityWarning = null
                        // The same confirmation a payload run gets, and it is not a formality here either:
                        // this is the last screen before the kernel is patched, and the two facts it states -
                        // which KernelSU and which build of it - are the two the row was picked by.
                        confirming = choice
                    }
                }
            },
        )
    }

    compatibilityWarning?.let { warning ->
        val profile = selectedProfile ?: return@let
        AlertDialog(
            onDismissRequest = {
                compatibilityWarning = null
                showTargetPicker = true
            },
            icon = { Icon(Icons.Rounded.Warning, contentDescription = null) },
            title = {
                DialogDimAmount(0.34f)
                Text(
                    stringResource(when (warning) {
                        CompatibilityWarning.Device -> R.string.device_mismatch_title
                        CompatibilityWarning.KernelVersion -> R.string.kernel_version_mismatch_title
                    }),
                )
            },
            text = {
                Text(
                    when (warning) {
                        CompatibilityWarning.Device -> stringResource(
                            R.string.device_mismatch_body,
                            device.model,
                            profile.supportedModels,
                        )
                        CompatibilityWarning.KernelVersion -> stringResource(
                            R.string.kernel_version_mismatch_body,
                            device.kernelVersion,
                            profile.supportedKernelVersions,
                        )
                    },
                )
            },
            confirmButton = {
                // Continue is the recommended answer and Back is the safe one, which is the shape this
                // pair had already chosen when it was a tonal button beside a text button - so the tones
                // move to the set rather than the judgement changing. Back is quiet rather than
                // destructive: it undoes a choice, it does not take anything away.
                AppDialogActions(
                    listOf(
                        AppAction(R.string.action_continue, AppActionRole.Priority) {
                            clickHaptic(view)
                            compatibilityWarning = when (warning) {
                                CompatibilityWarning.Device -> if (!profile.matchesKernelVersion(device)) {
                                    CompatibilityWarning.KernelVersion
                                } else {
                                    null
                                }
                                CompatibilityWarning.KernelVersion -> null
                            }
                            if (compatibilityWarning == null) {
                                confirming = PayloadChoice.Device(profile)
                            }
                        },
                        AppAction(R.string.action_back) {
                            clickHaptic(view)
                            compatibilityWarning = null
                            showTargetPicker = true
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    // Declared by the shell rather than by a page, because two pages read the phone's state and both
    // go stale on the same event: coming back to the foreground. A manager is installed by another
    // app's installer, a Shizuku grant is made in another app, and each page that kept its own counter
    // would be a second place to remember the same thing.
    //
    // Declared above the sheet below rather than beside the pages that read it, because that sheet reads it
    // too: the manager this app would install for the payload's flavour is another app's business, and the
    // sheet that offers to install it has to be right about it when the app comes back from the installer.
    var resumeTick by remember { mutableStateOf(0) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            // A tick rather than a read here, so the work still happens off the main thread.
            if (event == Lifecycle.Event.ON_RESUME) resumeTick++
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Whether the payload this phone was rooted with has been replaced by the sources since - the one thing
    // that tells somebody already rooted that there is a newer exploit and daemon for their phone. Rooted is
    // part of the condition rather than a detail: an update matters to the person running the old one now, and
    // on a phone with no root the sheet already offers this payload as the thing to run.
    //
    // Read on the same triggers as the cache above, plus a return to the foreground, because the sources are
    // read when the app is opened and a run is what writes the cache. [RootStatusProbe.isActive] can start a
    // process, which is why this is on IO.
    var payloadUpdate by remember { mutableStateOf<PayloadUpdate?>(null) }
    var payloadUpdateDismissed by remember { mutableStateOf(false) }
    LaunchedEffect(installState.phase, resumeTick) {
        payloadUpdate = withContext(Dispatchers.IO) {
            if (!RootStatusProbe.isActive()) {
                null
            } else {
                PayloadUpdate.of(
                    KnownGoodPayloadStore.describe(context),
                    targetCatalog.profiles.resolveFor(device),
                )
            }
        }
    }

    // One confirmation for both kinds of run, because it is one question - start now? - asked at the same
    // point in both flows: after the choice, and before the run's first step. What differs is what there is to
    // say about the choice, and that is the body: a payload run's subject is the profile, which the sheet and
    // the compatibility warning have already named, while this chain has no profile at all - so its two facts
    // are stated here, in the row shape the run plan uses for the same kind of fact.
    //
    // The `when` over [PayloadChoice] is exhaustive, which is the point: a third kind of row would fail to
    // compile here and in the sheet's own dispatch, so a new way to root a phone cannot be added and quietly
    // start without being confirmed.
    confirming?.let { pending ->
        val universal = pending as? PayloadChoice.Universal
        AlertDialog(
            onDismissRequest = { confirming = null },
            icon = { Icon(Icons.Rounded.Security, contentDescription = null) },
            title = {
                DialogDimAmount(0.34f)
                Text(stringResource(R.string.install_confirm_title))
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        when (pending) {
                            is PayloadChoice.Device -> stringResource(R.string.install_confirm_body)
                            is PayloadChoice.Universal -> stringResource(
                                R.string.universal_confirm_body,
                                UniversalRootRun.EXPLOIT_NAME,
                            )
                        },
                    )
                    // Nothing is said about the manager for a payload run, which is the sentence that used to
                    // be the whole of this body. The run installs the flavour's manager itself when the phone
                    // has none, so that dialog could only state it twice: once as an offer, which is the run's
                    // step and not the dialog's, and once as a reading, which the home card already carries
                    // for the payload the person just picked.
                    //
                    // The chain's run is the one case where which manager gets installed is not already
                    // somewhere on the screen the confirmation was opened from, because its rows are a
                    // flavour and a tier rather than a profile: the flavour is the manager, and the tier is
                    // the module that kernel has to accept.
                    if (universal != null) {
                        RunPlanRow(
                            label = stringResource(R.string.universal_confirm_kernelsu),
                            value = universal.flavor.label,
                            first = true,
                        )
                        RunPlanRow(
                            label = stringResource(R.string.universal_confirm_payload),
                            value = stringResource(
                                when (universal.tier) {
                                    PayloadTier.Device -> R.string.universal_choice_device
                                    PayloadTier.Generic -> R.string.universal_choice_generic
                                    PayloadTier.Susfs -> R.string.universal_choice_susfs
                                },
                            ),
                        )
                    }
                }
            },
            confirmButton = {
                // Confirm is the recommended answer and Cancel is the quiet one. Confirm is not
                // destructive even though a run replaces the kernel: what this dialog asks is whether to
                // start, and everything a run can report comes after it.
                AppDialogActions(
                    listOf(
                        AppAction(R.string.action_confirm, AppActionRole.Priority) {
                            clickHaptic(view)
                            confirming = null
                            when (pending) {
                                is PayloadChoice.Device -> {
                                    openInstaller(pending.profile.selectionId)
                                    selectedProfile = null
                                }
                                is PayloadChoice.Universal ->
                                    openUniversalRun(pending.flavor, pending.tier)
                            }
                        },
                        AppAction(R.string.action_cancel) {
                            clickHaptic(view)
                            confirming = null
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    // The bar's own two states, both decided here because both are the shell's: whether it is away, and how
    // far it travels to get there - which is its own height, known only once it has been laid out.
    //
    // Away has two causes and they are kept apart, because only one of them is a scroll's to undo: a page has
    // been scrolled past the point where the bar is in the way, or a step inside a page has taken the whole
    // window, where there is no page under the bar to come back to.
    var navBarScrolledAway by remember { mutableStateOf(false) }
    var stepOwnsWindow by remember { mutableStateOf(false) }
    val navBarHidden = stepOwnsWindow || navBarScrolledAway
    var navBarHeight by remember { mutableStateOf(0.dp) }
    val navBarShift by animateDpAsState(
        targetValue = if (navBarHidden) navBarHeight else 0.dp,
        label = "navBarShift",
    )
    // One lambda for the life of the shell, so that offering it does not recompose the pages under it.
    val claimWindow = remember { { owned: Boolean -> stepOwnsWindow = owned } }
    // A page change brings it back: the pages keep their own scroll states and are rebuilt at the top when
    // one is switched to, so a bar that stayed away would be away over a list that has nowhere to go. A step
    // opening or closing is that same event for the same reason - the scroll that put the bar away belonged
    // to the screen that just left, and the one arriving has not been scrolled at all.
    LaunchedEffect(selectedPage, stepOwnsWindow) { navBarScrolledAway = false }
    val density = LocalDensity.current

    // The other half of what that tick is for: an app that has root is an app that can put the daemon back
    // where the next boot's late-load will look for it. That file is *consumed* by every late-load - a run's
    // and the system-uid helper's - so a phone that has root now and is restarted later can find nothing
    // left to arm the exploit with, and what the helper says when it finds nothing is that the exploit
    // failed. Nothing is asked of a phone without root, and an app that already armed this boot copies
    // nothing: see [DfrInstall.armStageForNextBoot] for the check that makes that true.
    LaunchedEffect(resumeTick) {
        withContext(Dispatchers.IO) {
            if (DfrInstall.armStageForNextBoot(context) == DfrStageArming.Failed) {
                // Said, because it is the one outcome here that the next boot cannot recover from on its
                // own: silently, the phone would simply be unrerootable after a restart.
                AppLog.warn(
                    AppLogTags.KERNEL_SU,
                    "The KernelSU daemon is not staged for the next boot: a reboot without root would " +
                        "have nothing to late-load",
                )
            }
        }
    }

    // The bar floats over the pages rather than being handed a strip of its own. A pill that reserved its
    // row left the bottom of every screen empty - the page stopped above it and the last card sat in the
    // middle of the screen with an empty band below - while the pill itself covered nothing that could not
    // be scrolled past. As a sibling it costs no layout at all: the pages run to the navigation inset and
    // the bar is drawn last, over whatever is under it.
    //
    // The claim is offered from here rather than from a page, because any step in any page is the screen this
    // is about - a step is composed inside the page it was opened from, and the page has no way to reach the
    // shell that draws over it.
    CompositionLocalProvider(LocalFullScreenStep provides claimWindow) {
        Box(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                // One undo surface for the whole app, because the two deletions that can be undone are on
                // different pages and both want the same shape: a message that says what went, and a button that
                // puts it back.
                snackbarHost = { SnackbarHost(snackbarHostState) },
            ) { padding ->
                AnimatedContent(
                    targetState = selectedPage,
                    label = "page",
                    // The pages only. The sheets and dialogs are drawn outside this one, and scrolling a list
                    // inside one of them is not a page moving under the bar.
                    modifier = Modifier.nestedScroll(
                        remember { navBarScrollConnection { hidden -> navBarScrolledAway = hidden } },
                    ),
                ) { page ->
                    when (page) {
                        AppPage.Overview -> OverviewPage(
                            padding = padding,
                            device = device,
                            kernelsuFlavor = kernelsuFlavor,
                            installState = installState,
                            armedRetry = armedRetry,
                            retryPayload = retryPayload,
                            updateStatus = updateStatus,
                            updateCardDismissed = updateCardDismissed,
                            onDismissUpdateCard = { updateCardDismissed = true },
                            payloadUpdate = payloadUpdate.takeIf { !payloadUpdateDismissed },
                            onDismissPayloadUpdate = { payloadUpdateDismissed = true },
                            frameworkRestart = frameworkRestart.takeIf { !frameworkRestartDismissed },
                            onDismissFrameworkRestart = { frameworkRestartDismissed = true },
                            onStartDownload = startDownload,
                            onCheckForUpdate = checkForUpdate,
                            onStartArmedRetry = onStartArmedRetry,
                            onCancelArmedRetry = onCancelArmedRetry,
                            onOpenSettings = { selectedPage = AppPage.Settings },
                            // Opened from the button rather than from a shortcut, so there is no attempt
                            // behind it to report on.
                            onOpenReboot = {
                                rebootNotice = null
                                showRebootSheet = true
                            },
                            resumeTick = resumeTick,
                            // One press, one question: which payload this run spends. The picker is the
                            // only way into a run, because the payload is the one thing about it a person
                            // can still get wrong - and the confirmation that follows states the choice
                            // rather than asking for it a second time.
                            onInstall = {
                                selectedProfile = null
                                showTargetPicker = true
                                installViewModel.loadTargetCatalog()
                            },
                        )
                        AppPage.History -> HistoryPage(
                            padding = padding,
                            history = history,
                            snackbarHostState = snackbarHostState,
                            onDeleteEntries = installViewModel::deleteHistoryEntries,
                            onRestoreEntries = installViewModel::restoreHistoryEntries,
                            onOpenHome = { selectedPage = AppPage.Overview },
                            openEntryId = openedRunEntry,
                            onEntryOpened = onOpenedRunEntryHandled,
                            onReloadHistory = installViewModel::reloadHistory,
                        )
                        AppPage.Logs -> LogsPage(padding)
                        AppPage.Settings -> SettingsPage(
                            padding = padding,
                            device = device,
                            accentColor = accentColor,
                            themeMode = themeMode,
                            disableKsuModules = disableKsuModules,
                            loadKernelSu = loadKernelSu,
                            kernelsuFlavor = kernelsuFlavor,
                            shizukuMode = shizukuMode,
                            payloadSources = payloadSources,
                            bootRootMode = bootRootMode,
                            rerootAtBoot = rerootAtBoot,
                            universalBootRoot = universalBootRoot,
                            timerBootRoot = timerBootRoot,
                            dmcFix = dmcFix,
                            restartAfterRoot = restartAfterRoot,
                            shizukuBootMode = shizukuBootMode,
                            bootSettleSeconds = bootSettleSeconds,
                            bootGateSettleSeconds = bootGateSettleSeconds,
                            runLimits = runLimits,
                            exploitOverride = exploitOverride,
                            shizukuToken = shizukuToken,
                            partitionReadOnly = partitionReadOnly,
                            screenOffDuringRun = screenOffDuringRun,
                            payloadMode = payloadMode,
                            batteryUnrestricted = batteryUnrestricted,
                            resumeTick = resumeTick,
                            onAccentColorChanged = onAccentColorChanged,
                            onThemeModeChanged = onThemeModeChanged,
                            onDisableKsuModulesChanged = onDisableKsuModulesChanged,
                            onLoadKernelSuChanged = onLoadKernelSuChanged,
                            onRerootAtBootChanged = onRerootAtBootChanged,
                            onDmcFixChanged = onDmcFixChanged,
                            onManagerVersionChanged = onManagerVersionChanged,
                            onShizukuModeChanged = onShizukuModeChanged,
                            onPayloadSourcesChanged = onPayloadSourcesChanged,
                            onBootRootModeChanged = onBootRootModeChanged,
                            onRootGatesChanged = onRootGatesChanged,
                            onUniversalBootRootChanged = onUniversalBootRootChanged,
                            onTimerBootRootChanged = onTimerBootRootChanged,
                            onRestartAfterRootChanged = onRestartAfterRootChanged,
                            onShizukuBootModeChanged = onShizukuBootModeChanged,
                            onBootSettleChanged = onBootSettleChanged,
                            onBootGateSettleChanged = onBootGateSettleChanged,
                            onRunLimitChanged = onRunLimitChanged,
                            onExploitOverrideChanged = onExploitOverrideChanged,
                            onShizukuTokenChanged = onShizukuTokenChanged,
                            onPartitionReadOnlyChanged = onPartitionReadOnlyChanged,
                            onScreenOffDuringRunChanged = onScreenOffDuringRunChanged,
                            onPayloadModeChanged = onPayloadModeChanged,
                            onForgetCachedPayload = onForgetCachedPayload,
                            onRequestNotificationPermission = requestNotificationPermission,
                            onRequestBatteryExemption = onRequestBatteryExemption,
                            shizukuStarting = shizukuStarting,
                            startShizuku = startShizuku,
                            requestShizukuPermission = requestShizukuPermission,
                            runPlan = runPlan,
                            openTarget = settingsTarget,
                            onOpenTargetHandled = onSettingsTargetHandled,
                        )
                    }
                }
            }

            AppNavBar(
                selected = selectedPage,
                onSelect = { page ->
                    clickHaptic(view)
                    selectedPage = page
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    // Measured rather than assumed: the bar carries the navigation inset, and this has no idea
                    // how tall that is. Its own height is also exactly how far it has to travel to be out of the
                    // way, so the pill ends below the screen edge rather than peeking at the bottom of it.
                    .onGloballyPositioned { coordinates ->
                        navBarHeight = with(density) { coordinates.size.height.toDp() }
                    }
                    .offset(y = navBarShift),
            )
        }
    }
}

@Composable
private fun AppVersionText(
    style: TextStyle,
    color: Color,
) {
    Text(
        text = stringResource(
            R.string.version_format,
            BuildConfig.VERSION_NAME,
            BuildConfig.VERSION_CODE,
        ),
        style = style,
        color = color,
        // One line wherever it is used: this is a build label, and the place it is longest - the home
        // header, where it shares a row with the app's name and a button - is the place a wrapped label
        // would push something off the edge.
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

/**
 * The bottom navigation, as a bar that sits clear of the screen edges rather than as a strip across
 * the whole width.
 *
 * The bar carries its own fade, and that is the fade the pages run into: the gradient is drawn on the box the
 * pill sits in, so it covers the bar's band and slides out of the way with it. It is not a page's business
 * and it is not conditional on a page having scrolled - a long page at its top still has rows under the pill,
 * which is exactly the case a scrim that waited for a scroll would leave with a hard edge.
 *
 * The page you are on is the only one that spells its name; the others are icons. Four labelled
 * items on a phone means four narrow columns of wrapped text, and this way the name that matters is
 * wide enough to read while the bar stays one calm piece under whatever the page is showing.
 */
/**
 * What the floating bar takes of the bottom of a page.
 *
 * The bar is drawn over the pages rather than given a strip of its own, so a page's own padding stops at the
 * system navigation inset and this is added back where it matters: under the last row of a list, and under
 * whatever a page keeps in its bottom corner. One value for both, because the two have to clear the same
 * pill - and a list left out of the count is a last row you can only read by scrolling it under the bar.
 *
 * The sum: the pill is 64dp tall (48dp items inside 8dp of padding), it stands 10dp off the navigation
 * inset, and this leaves another 10dp of air above it.
 */
internal val NAV_BAR_HEIGHT = 84.dp

@Composable
private fun AppNavBar(
    selected: AppPage,
    onSelect: (AppPage) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            // Before the insets are added, so the fade reaches the bottom of the screen rather than stopping
            // at the top of the gesture area - below the pill is page that the pill is floating over too.
            .background(
                Brush.verticalGradient(
                    0f to Color.Transparent,
                    1f to MaterialTheme.colorScheme.surfaceContainer,
                ),
            )
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            tonalElevation = 0.dp,
            shadowElevation = 6.dp,
        ) {
            Row(
                modifier = Modifier
                    .selectableGroup()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AppPage.entries.forEach { page ->
                    AppNavBarItem(
                        page = page,
                        selected = page == selected,
                        onClick = { onSelect(page) },
                    )
                }
            }
        }
    }
}

@Composable
private fun AppNavBarItem(page: AppPage, selected: Boolean, onClick: () -> Unit) {
    val label = stringResource(page.label)
    val container by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            Color.Transparent
        },
        label = "navItemContainer",
    )
    val content by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        label = "navItemContent",
    )
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(container)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            page.icon,
            contentDescription = if (selected) null else label,
            tint = content,
            modifier = Modifier.size(22.dp),
        )
        AnimatedVisibility(
            visible = selected,
            enter = expandHorizontally() + fadeIn(),
            exit = shrinkHorizontally() + fadeOut(),
        ) {
            Text(
                label,
                color = content,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                modifier = Modifier.padding(start = 8.dp),
            )
        }
    }
}

/** Shared with the reboot sheet, which is a dialog of its own. */
@Composable
internal fun DialogDimAmount(amount: Float) {
    val window = (LocalView.current.parent as DialogWindowProvider).window
    SideEffect { window.setDimAmount(amount) }
}

@Composable
private fun OverviewPage(
    padding: PaddingValues,
    device: DeviceSnapshot,
    installState: InstallUiState,
    armedRetry: ArmedRetry?,
    retryPayload: CachedPayload?,
    updateStatus: UpdateStatus,
    updateCardDismissed: Boolean,
    /**
     * The flavour this device's payload loads, which is the only manager this page reports on.
     *
     * Handed in rather than read again here, because it is the same value the Settings screen's flavour
     * row shows and the same one the run's transport uses: one reading of a fact about the payload, so a
     * page cannot report on a manager the next run would never open.
     */
    kernelsuFlavor: KernelSuFlavor,
    onDismissUpdateCard: () -> Unit,
    /**
     * A payload this phone was rooted with that the sources have replaced, or null.
     *
     * Resolved by the shell rather than here, because the two readings it is made of - the cache and the
     * catalog - are both the shell's already, and re-reading either on this page would be a second read of
     * the same fact with its own chance of disagreeing with the first.
     */
    payloadUpdate: PayloadUpdate?,
    onDismissPayloadUpdate: () -> Unit,
    /** What the last framework restart came back with, until it is dismissed. */
    frameworkRestart: FrameworkRestartReport?,
    onDismissFrameworkRestart: () -> Unit,
    onStartDownload: (UpdateInfo) -> Unit,
    onCheckForUpdate: () -> Unit,
    onStartArmedRetry: () -> Unit,
    onCancelArmedRetry: () -> Unit,
    onInstall: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenReboot: () -> Unit,
    /**
     * Bumped by every return to the foreground, and owned by the shell rather than by this page.
     *
     * Two screens read the phone's state and both go stale the same way - the package list after a
     * manager is installed, and a Shizuku grant made in another app - so the event is counted once, by
     * the shell, instead of each page keeping a counter of the same thing.
     */
    resumeTick: Int,
) {
    val context = LocalContext.current
    val view = LocalView.current
    // Read live, because these change without this screen doing anything: Shizuku hands out its binder
    // after it starts, a grant can be made or revoked in the Shizuku app, KernelSU is loaded per boot,
    // and a manager app can be installed or removed - and the one thing that changes all of them at
    // once is a run finishing, which is why the phase is a key below. Started from the cheap readings
    // so the card is never blank, then refined.
    var readiness by remember {
        mutableStateOf(
            Readiness(
                kernelSu = if (RootStatusProbe.isActiveQuick()) {
                    KernelSuStatus.Active
                } else {
                    KernelSuStatus.Unreadable
                },
                shizuku = ShizukuController.availability(),
                // The package walk is the one reading that is not cheap, so the card opens saying
                // "nothing found" and is corrected a moment later rather than holding up the screen.
                managers = ManagerPresence(),
            ),
        )
    }
    // Reachable from here as well as from Settings: the version and the links are what a reader wants
    // after a run, which is the one thing this screen is about.
    var showAbout by remember { mutableStateOf(false) }
    var showFaq by remember { mutableStateOf(false) }
    // Read once, at the first composition of this page, because that is the moment a launch begins: the
    // guide is for the phone that has never been through it, and it is stored rather than derived so a
    // re-read from Home cannot bring it back on its own.
    var showGuide by remember { mutableStateOf(!AppPreferences.guideAccepted(context)) }
    // The helper on the phone, when it is a different build from the one this app carries. This is the
    // one mismatch nothing else on the phone reports: Package Manager replaces a system app only when
    // something installs over it, so an app update leaves the older helper running the exploit until
    // somebody re-installs it - and the flow refuses to start that older copy, so the state reads as
    // "root at boot stopped working" with nothing on any screen saying why.
    var helperUpdate by remember { mutableStateOf<HelperUpdate?>(null) }
    var helperUpdateDismissed by remember { mutableStateOf(false) }
    var helperUpdating by remember { mutableStateOf(false) }
    var helperUpdateOutcome by remember { mutableStateOf<String?>(null) }
    val helperUpdateScope = rememberCoroutineScope()
    LaunchedEffect(installState.phase, resumeTick) {
        // Both keys are the same one the readiness reading above uses: a run can install a helper, and a
        // return to the foreground is when an app update that replaced this build's own helper is seen.
        // Off the main thread because it unpacks the bundled APK and asks Package Manager about two
        // version codes.
        helperUpdate = withContext(Dispatchers.IO) { HelperUpdate.read(context) }
    }
    // A report is two dozen readings and a log file, so the row says it is working rather than looking
    // like a tap that did nothing.
    LaunchedEffect(installState.phase, resumeTick) {
        // Off the main thread: the KernelSU reading may start `su`, and finding the manager apps walks
        // the package list - neither is worth a frozen frame.
        readiness = withContext(Dispatchers.IO) {
            Readiness(
                kernelSu = KernelSuRuntime.status(),
                shizuku = ShizukuController.availability(),
                // A run can install a manager's daemon without the manager app being present, and coming
                // back from one is when that changes - which is why the phase is a key above.
                managers = ManagerPresence.of(KernelSuManager.installedManagers(context)),
            )
        }
    }
    DisposableEffect(Unit) {
        val received = Shizuku.OnBinderReceivedListener {
            readiness = readiness.copy(shizuku = ShizukuController.availability())
        }
        val dead = Shizuku.OnBinderDeadListener {
            readiness = readiness.copy(shizuku = ShizukuController.availability())
        }
        Shizuku.addBinderReceivedListenerSticky(received)
        Shizuku.addBinderDeadListener(dead)
        onDispose {
            Shizuku.removeBinderReceivedListener(received)
            Shizuku.removeBinderDeadListener(dead)
        }
    }
    PageList(
        padding = padding,
        listState = rememberPageListState(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 54.dp, bottom = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_app_logo),
                    contentDescription = null,
                    modifier = Modifier.size(36.dp),
                )
                // The name and the build are one column that gives up room rather than takes it. Side by
                // side with the button they were wider than a phone: the title is 32sp and the version is
                // a whole build label, and a Row hands its unweighted children the width they ask for - so
                // the button was pushed past the right edge and clipped by the list. It was there on a
                // tablet and gone on a phone, which is the shape of a bug this header had no room to show.
                //
                // Medium rather than large since the fork's own name: "Root My Galaxy Next" is a third
                // longer than the name this header was laid out for, and at 32sp it ended in an ellipsis on
                // a phone - the app's own name, unreadable on the screen that shows it. 28sp is the largest
                // step that fits all of it beside the power button.
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    AppVersionText(
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f),
                    )
                }
                // Where the KernelSU manager keeps its own power menu, and for the same reason: a way out
                // of the running Android is not a setting, it is the thing you reach for while looking at
                // the phone. What this device can actually do is decided inside.
                IconButton(
                    onClick = {
                        clickHaptic(view)
                        onOpenReboot()
                    },
                ) {
                    Icon(
                        Icons.Rounded.PowerSettingsNew,
                        contentDescription = stringResource(R.string.reboot_sheet_title),
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
        }
        if (
            !updateCardDismissed &&
            updateStatus.info != null &&
            // While a run is in flight the card is off the screen rather than unresponsive: an offer to
            // update is not something to weigh next to a run, and a dimmed button would only invite a tap
            // that cannot be honoured.
            !installState.busy
        ) {
            item {
                UpdateCard(
                    status = updateStatus,
                    onDismiss = onDismissUpdateCard,
                    onStartDownload = onStartDownload,
                )
            }
        }
        item { InstallStatusCard(installState, onInstall) }
        // Below the run's own card and above the readings, because it is a decision rather than a
        // reading - and one about the thing that does the rooting, which the phone's own numbers cannot
        // show. Off the screen while a run is in flight on the update card's own rule: installing a
        // package beside a run is CPU and a Package Manager turn that the run's timing did not ask for.
        val pendingHelper = helperUpdate?.takeIf { !helperUpdateDismissed }
        if (pendingHelper != null && !installState.busy) {
            item {
                HelperUpdateCard(
                    update = pendingHelper,
                    busy = helperUpdating,
                    outcome = helperUpdateOutcome,
                    onDismiss = { helperUpdateDismissed = true },
                    onUpdate = {
                        if (!helperUpdating) {
                            helperUpdating = true
                            helperUpdateScope.launch {
                                val lines = withContext(Dispatchers.IO) { pendingHelper.install(context) }
                                helperUpdateOutcome = lines
                                helperUpdating = false
                                // Asked of Package Manager again rather than assumed from the install's
                                // own output: whether the phone now has this build is the card's whole
                                // subject, and the copy of it in this page is a reading, not a state
                                // this press is allowed to declare.
                                helperUpdate = withContext(Dispatchers.IO) { HelperUpdate.read(context) }
                            }
                        }
                    },
                )
            }
        }
        // Above the readiness card, because it is about something that already happened rather than
        // something to check, and it is the only account of a restart the user asked for: the dialog
        // that started it could only say the request was made.
        // Above the restart report and the readiness card, because it is the one card here that asks for
        // something to be done to the phone rather than read off it - and what it asks for is a re-root, which
        // is the whole reason it is worth interrupting the screen for.
        if (payloadUpdate != null && !installState.busy) {
            item {
                PayloadUpdateCard(
                    update = payloadUpdate,
                    onDismiss = onDismissPayloadUpdate,
                    onRebootAndUnroot = onOpenReboot,
                )
            }
        }
        if (frameworkRestart != null) {
            item {
                FrameworkRestartCard(
                    report = frameworkRestart,
                    onDismiss = onDismissFrameworkRestart,
                )
            }
        }
        // Above the readiness card, and above everything else that is only information: this one is
        // waiting on a decision, and it changes what the next boot does.
        if (armedRetry != null && !installState.busy) {
            item {
                ArmedRetryCard(
                    retry = armedRetry,
                    payload = retryPayload,
                    onStart = onStartArmedRetry,
                    onCancel = onCancelArmedRetry,
                )
            }
        }
        item { ReadinessCard(readiness, kernelsuFlavor, onOpenSettings) }
        item { DeviceCard(device) }
        // After the phone's own readings, and last of the cards for that reason: everything above says what
        // this phone is doing, and this is the one thing here for a phone the catalog does not cover yet.
        //
        // Hidden while this phone is rooted, because the question it asks has already been answered: the test
        // exists to tell a phone that no payload covers yet whether its kernel still has the bug, and a phone
        // running KernelSU this boot has proved it does. Two readings rather than one because they answer at
        // different speeds and either is enough - the phase, which knows a run just finished, and the
        // readiness card's own KernelSU status, which is what a phone rooted before this launch looks like.
        val rootedThisBoot = installState.phase == InstallPhase.Installed ||
            readiness.kernelSu == KernelSuStatus.Active
        if (!rootedThisBoot) {
            item { KernelCheckCard(device) }
            item { TimerCheckCard(device) }
        }
        // The rows that do something rather than report something, and they come last for that
        // reason: everything above answers "what is this phone doing", these answer "what else is
        // there to do". Logs is not repeated here - the bar at the bottom already goes there.
        //
        // Check for updates lives here rather than in Settings because this is the screen it is about:
        // the version and the build label were already here, the update banner already appears here, and
        // the check was the one piece of it behind a section that had to be opened first. One group, so
        // the last thing on the page is not the one list made of two floating cards.
        item {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                HomeLinkRow(
                    icon = Icons.Rounded.SystemUpdate,
                    title = stringResource(R.string.updater_check),
                    position = SettingsCardPosition.Top,
                    value = updateRowValue(updateStatus),
                    busy = updateStatus.busy,
                    onClick = {
                        // The settings card's own rule: a check is what this row is for, and once there
                        // is something to install, a tap installs rather than checking again.
                        val status = updateStatus
                        if (status is UpdateStatus.Available) onStartDownload(status.info)
                        else if (!status.busy) onCheckForUpdate()
                    },
                )
                HomeLinkRow(
                    icon = Icons.Rounded.MenuBook,
                    title = stringResource(R.string.guide_reread),
                    position = SettingsCardPosition.Middle,
                    onClick = { showGuide = true },
                )
                HomeLinkRow(
                    icon = Icons.Rounded.QuestionAnswer,
                    title = stringResource(R.string.faq_title),
                    position = SettingsCardPosition.Middle,
                    onClick = { showFaq = true },
                )
                HomeLinkRow(
                    icon = Icons.Rounded.Info,
                    title = stringResource(R.string.about),
                    position = SettingsCardPosition.Bottom,
                    onClick = { showAbout = true },
                )
            }
        }
    }
    if (showAbout) {
        AboutDialog(onDismiss = { showAbout = false })
    }
    if (showFaq) {
        FaqDialog(onDismiss = { showFaq = false })
    }
    if (showGuide) {
        GuideDialog(
            onFinish = {
                AppPreferences.setGuideAccepted(context, true)
                showGuide = false
            },
            // A guide opened from Home is not a first launch: it already happened, and the notification
            // is asked for by the step it has rather than again here.
            alreadyAccepted = AppPreferences.guideAccepted(context),
        )
    }
}

private sealed interface UpdateStatus {
    data object Idle : UpdateStatus
    data object Checking : UpdateStatus
    data class Available(val info: UpdateInfo) : UpdateStatus
    data class Downloading(val info: UpdateInfo, val progress: Float) : UpdateStatus
    data object UpToDate : UpdateStatus
    data object Failed : UpdateStatus
}

private val UpdateStatus.busy: Boolean
    get() = this is UpdateStatus.Checking || this is UpdateStatus.Downloading

private val UpdateStatus.info: UpdateInfo?
    get() = when (this) {
        is UpdateStatus.Available -> this.info
        is UpdateStatus.Downloading -> this.info
        else -> null
    }

/**
 * What the last framework restart came back with.
 *
 * The dialog that starts the restart can only say the request was made: the framework it would report a
 * result in is the one being replaced. So the result is this, on the screen the app opens on - which is
 * the first place anyone looks once the phone has come back - and it is here rather than only in
 * Settings because the action that produced it can be started from either one.
 *
 * The account comes from [ZygoteRestartReport.describe], the same words the app log gets, so the card
 * and the log cannot end up saying different things about one restart. It is dismissible and does not
 * come back: the record is read away as it is read, because a result read twice is reported twice.
 */
@Composable
private fun FrameworkRestartCard(report: FrameworkRestartReport, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val view = LocalView.current
    val attention = report.needsAttention
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (attention) {
                MaterialTheme.colorScheme.errorContainer
            } else {
                MaterialTheme.colorScheme.surfaceContainerHighest
            },
            contentColor = if (attention) {
                MaterialTheme.colorScheme.onErrorContainer
            } else {
                MaterialTheme.colorScheme.onSurface
            },
        ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    if (attention) Icons.Rounded.Warning else Icons.Rounded.RestartAlt,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = stringResource(R.string.framework_restart_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                IconButton(
                    onClick = {
                        clickHaptic(view)
                        onDismiss()
                    },
                    modifier = Modifier.size(24.dp),
                ) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.action_close),
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
            ZygoteRestartReport.describe(context, report).forEach { line ->
                Text(text = line, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

/**
 * The payload this phone was rooted with has been replaced by the sources, and this is the way to it.
 *
 * A card on Home rather than a row in the payload sheet, because the sheet is where somebody goes to *choose* a
 * payload and the person this is for is not choosing anything - they already rooted, and the only way they
 * would find out that the exploit and daemon have moved on is by comparing two rows by eye.
 *
 * The action is the app's own reboot-and-unroot, and it is the whole instruction: root lasts one boot, so
 * unloading the payload that is live is a restart, and the run that follows takes the new one. Deliberately
 * not a *Root now* button pressed from here - a run started from a card would skip the sheet's own resolution
 * and the confirmation that states which payload it is about to spend, which between them are what keep a
 * rooted phone from being re-rooted with the wrong thing.
 *
 * Colours and shape are the update banner's, because that is what this is: a newer build of something the
 * phone is running. Nothing here is broken, and a card that wore the error colours would say otherwise.
 */
@Composable
private fun PayloadUpdateCard(
    update: PayloadUpdate,
    onDismiss: () -> Unit,
    onRebootAndUnroot: () -> Unit,
) {
    val view = LocalView.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
        ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    Icons.Rounded.SystemUpdate,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = stringResource(R.string.payload_update_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                IconButton(
                    onClick = {
                        clickHaptic(view)
                        onDismiss()
                    },
                    modifier = Modifier.size(24.dp),
                ) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.action_close),
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
            Text(
                text = stringResource(R.string.payload_update_body, update.offeredName),
                style = MaterialTheme.typography.bodyMedium,
            )
            // The version pair, when the feed declares both: what is on the phone against what is published.
            // Quiet under the sentence, because which payload it is matters more than which KernelSU it is -
            // and it is absent rather than guessed when either side declares no version.
            val held = update.heldVersion
            val offered = update.offeredVersion
            if (held != null && offered != null && held != offered) {
                Text(
                    text = stringResource(R.string.payload_update_versions, held, offered),
                    style = MaterialTheme.typography.bodySmall,
                    color = LocalContentColor.current.copy(alpha = 0.78f),
                )
            }
            AppActionButton(
                AppAction(
                    label = R.string.payload_update_action,
                    role = AppActionRole.Priority,
                    onClick = {
                        clickHaptic(view)
                        onRebootAndUnroot()
                    },
                ),
            )
        }
    }
}

/**
 * The helper on this phone is a different build from the one this app carries, and this is the way out.
 *
 * A card on Home rather than a row in the helper's own flow, because the flow is not where somebody looks
 * when root stops coming back after a restart: the phone reboots, no root, and the only screen that
 * notices is the one that just opened. The update it offers is the same install the flow's own step runs
 * - `pm install -r` over the copy that is there, which keeps the shared-user uid - so pressing it is one
 * tap rather than a certificate, a reboot and a step list that has to be walked again.
 *
 * Dismissible on the update banner's own terms - this session and no longer - and it comes back by itself
 * if it is still true, because the state it reports does not go away by being dismissed. It leaves the
 * screen by the other route: the reading after the install is what decides, so the card goes when the
 * phone really does have this build, and stays with the reason on it when it does not.
 */
@Composable
private fun HelperUpdateCard(
    update: HelperUpdate,
    busy: Boolean,
    outcome: String?,
    onDismiss: () -> Unit,
    onUpdate: () -> Unit,
) {
    val view = LocalView.current
    // The attention palette, not the update banner's: this is not an offer to make a phone newer, it is a
    // phone whose root at boot has stopped working. It is the same pair of colours [FrameworkRestartCard]
    // wears when it needs attention, so the app has one face for "something is wrong" rather than a
    // second one here - and the card is the surface the action answers to, which is what the fill below is
    // chosen against.
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer,
            contentColor = MaterialTheme.colorScheme.onErrorContainer,
        ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                // The warning sign, on [FrameworkRestartCard]'s own rule for the same state: an icon that
                // says what kind of card this is before the title is read.
                Icon(
                    Icons.Rounded.Warning,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = stringResource(R.string.helper_update_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                IconButton(
                    onClick = {
                        clickHaptic(view)
                        onDismiss()
                    },
                    modifier = Modifier.size(24.dp),
                ) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.action_close),
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
            Text(
                text = stringResource(R.string.helper_update_body),
                style = MaterialTheme.typography.bodyMedium,
            )
            // Both codes, under the sentence rather than in it: the card's claim is a comparison, and
            // "a different build" is not something a person can check, while which build is on the phone
            // and which one is in this app is. Quiet, because the summary is what is read first.
            Text(
                text = stringResource(R.string.helper_update_codes, update.onPhone, update.inThisBuild),
                style = MaterialTheme.typography.bodySmall,
                color = LocalContentColor.current.copy(alpha = 0.78f),
            )
            if (busy) {
                // Indeterminate, unlike the app download: `pm install` reports nothing until it is done,
                // so a bar that pretended to know how far along it was would be inventing the number.
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = LocalContentColor.current,
                    trackColor = LocalContentColor.current.copy(alpha = 0.2f),
                )
                Text(
                    text = stringResource(R.string.helper_update_installing),
                    style = MaterialTheme.typography.bodyMedium,
                    color = LocalContentColor.current.copy(alpha = 0.78f),
                )
            } else {
                AppActionButton(
                    AppAction(
                        label = R.string.helper_update_action,
                        // [AppActionRole.Attention] and not [AppActionRole.Priority]: this answer sits on
                        // the card's own error container, where the loud fill is the error one. Read out of
                        // the shared roles rather than spelled here, which is the app's rule for every
                        // answer - and the reason that rule exists is this card, where a fill chosen by
                        // hand would be the shade nobody re-reads when the palette moves.
                        role = AppActionRole.Attention,
                        onClick = {
                            clickHaptic(view)
                            onUpdate()
                        },
                    ),
                )
            }
            // What the press printed, in the dialog's own monospace: the one line in it that matters is
            // Package Manager's verdict, and it is a line inside a report rather than a report of its
            // own. Bounded, because a card is not a panel - the whole of it is in the app log.
            outcome?.takeIf(String::isNotBlank)?.let { lines ->
                Text(
                    text = lines,
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = FontFamily.Monospace,
                    maxLines = 6,
                    overflow = TextOverflow.Ellipsis,
                    color = LocalContentColor.current.copy(alpha = 0.78f),
                )
            }
        }
    }
}

@Composable
private fun UpdateCard(
    status: UpdateStatus,
    onDismiss: () -> Unit,
    onStartDownload: (UpdateInfo) -> Unit,
) {
    val view = LocalView.current
    val info = status.info
    if (info == null) return
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
        ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    Icons.Rounded.SystemUpdate,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = stringResource(R.string.updater_available_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                IconButton(
                    onClick = {
                        clickHaptic(view)
                        onDismiss()
                    },
                    modifier = Modifier.size(24.dp),
                ) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.action_close),
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
            Text(
                text = stringResource(R.string.updater_available_body, info.versionName),
                style = MaterialTheme.typography.bodyMedium,
            )
            when (status) {
                is UpdateStatus.Downloading -> {
                    LinearProgressIndicator(
                        progress = { status.progress },
                        modifier = Modifier.fillMaxWidth(),
                        color = LocalContentColor.current,
                        trackColor = LocalContentColor.current.copy(alpha = 0.2f),
                        drawStopIndicator = {},
                    )
                    Text(
                        text = stringResource(R.string.updater_downloading),
                        style = MaterialTheme.typography.bodyMedium,
                        color = LocalContentColor.current.copy(alpha = 0.78f),
                    )
                }
                else -> {
                    // The banner's one action, so it is the loud one.
                    AppActionButton(
                        AppAction(
                            label = R.string.updater_button_download,
                            role = AppActionRole.Priority,
                        ) {
                            clickHaptic(view)
                            onStartDownload(info)
                        },
                    )
                }
            }
        }
    }
}

/**
 * A row on the home screen that does something, rather than one that reports a state.
 *
 * What separates it from the settings cards it otherwise sits with is that there is no description: the
 * icon, the name and the state are the whole row, so a row that has no state to report is just its name.
 * That is deliberate - this app's settings cards carry chevrons because they open something, and a row
 * whose tap does what its own label already says has nothing left to promise.
 *
 * [busy] dims the row and takes its tap, because a row that is already working has nothing to offer a
 * second tap, and a spinner where the icon was says which row is doing the work.
 */
@Composable
private fun HomeLinkRow(
    icon: ImageVector,
    title: String,
    position: SettingsCardPosition = SettingsCardPosition.Single,
    /** What this row reports, if anything. Blank draws nothing. */
    value: String = "",
    busy: Boolean = false,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val view = LocalView.current
    Card(
        enabled = !busy,
        onClick = {
            clickHaptic(view)
            onClick()
        },
        modifier = Modifier.fillMaxWidth(),
        shape = expressiveClickableCardShape(interactionSource, position),
        interactionSource = interactionSource,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (busy) {
                LoadingIndicator(modifier = Modifier.size(28.dp))
            } else {
                Icon(icon, contentDescription = null, modifier = Modifier.size(28.dp))
            }
            Text(
                title,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f),
            )
            if (value.isNotBlank()) {
                Text(
                    value,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    // Capped like a settings card's value: an unweighted Row child is measured before
                    // the weighted one beside it, so a long one would leave the title a character per
                    // line. One line here, because a row this height has no second line to give.
                    modifier = Modifier.widthIn(max = SETTINGS_VALUE_MAX_WIDTH),
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

/** What the updates row says it is doing, in the one line a home row has room for. */
@Composable
private fun updateRowValue(status: UpdateStatus): String = when (status) {
    is UpdateStatus.Available ->
        stringResource(R.string.updater_available_body_short, status.info.versionName)
    is UpdateStatus.Downloading -> stringResource(R.string.updater_downloading)
    is UpdateStatus.Checking -> stringResource(R.string.updater_checking)
    is UpdateStatus.UpToDate -> stringResource(R.string.updater_up_to_date)
    is UpdateStatus.Failed -> stringResource(R.string.updater_failed)
    UpdateStatus.Idle -> ""
}

/**
 * The one-shot retry, on screen from the moment it is armed until it is used or cancelled.
 *
 * This card is the whole answer to "root on boot was off, and the phone installed anyway". An armed
 * retry overrides that setting by design - the gate's rule is that either way of asking gets the boot's
 * single attempt - and while it was invisible the only conclusion left was that the setting had been
 * ignored. It is not a new promise: the retry ran before and runs now. It can just be seen, taken, and
 * taken back.
 *
 * The two states differ in what it is honest to offer. Before the reboot, only cancelling: the run was
 * armed *because* the user chose a restart over an immediate retry, so offering to start it now would
 * be offering the attempt they turned down. After the reboot, starting it is the one thing left - the
 * boot gate runs it by itself only where a cached payload exists to run from, and the device whose last
 * run failed is the device with no cache.
 */
@Composable
private fun ArmedRetryCard(
    retry: ArmedRetry,
    payload: CachedPayload?,
    onStart: () -> Unit,
    onCancel: () -> Unit,
) {
    val view = LocalView.current
    // Where the payload came from, when the record says. The commit is shown short, the way the history
    // shows it: what a pinned source means is "these bytes", and seven characters are enough to answer
    // "is this the revision I pinned?".
    val payloadSource = payload?.takeIf { it.sourceLabel.isNotBlank() }?.let { attempted ->
        if (attempted.sourceCommit.isBlank()) {
            stringResource(R.string.retry_armed_payload_from, attempted.sourceLabel)
        } else {
            stringResource(
                R.string.retry_armed_payload_from_at,
                attempted.sourceLabel,
                attempted.sourceCommit.take(7),
            )
        }
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Icon(
                    Icons.Rounded.History,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        stringResource(
                            if (retry.afterReboot) {
                                R.string.retry_armed_pending_title
                            } else {
                                R.string.retry_armed_next_boot_title
                            },
                        ),
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Text(
                        stringResource(
                            if (retry.afterReboot) {
                                R.string.retry_armed_pending_body
                            } else {
                                R.string.retry_armed_next_boot_body
                            },
                        ),
                        style = MaterialTheme.typography.bodySmall,
                    )
                    // Named before the restart, not only in the log afterwards: what a retry runs is the
                    // attempt that failed, which is not necessarily the payload the app would choose by
                    // itself - and on a device somebody is testing payloads on, that is the whole point.
                    if (payload != null) {
                        Text(
                            stringResource(
                                R.string.retry_armed_payload,
                                payload.displayName.ifBlank { payload.profileId },
                            ),
                            style = MaterialTheme.typography.bodySmall,
                        )
                        payloadSource?.let { source ->
                            Text(source, style = MaterialTheme.typography.labelSmall)
                        }
                    } else {
                        Text(
                            stringResource(R.string.retry_armed_payload_none),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            }
            // A set of answers rather than two buttons pushed to one end, so this card's pair is laid out
            // by the same rule every dialog's is - see [AppDialogActions]. Starting is offered only for an
            // attempt that is waiting for the next boot; there is nothing to start otherwise, and a card
            // that is only reporting an armed retry has one answer.
            AppDialogActions(
                buildList {
                    add(
                        AppAction(R.string.retry_armed_cancel) {
                            clickHaptic(view)
                            onCancel()
                        },
                    )
                    if (retry.afterReboot) {
                        add(
                            AppAction(
                                label = R.string.retry_armed_start,
                                role = AppActionRole.Priority,
                            ) {
                                clickHaptic(view)
                                onStart()
                            },
                        )
                    }
                },
            )
        }
    }
}

/**
 * One version in the manager chooser.
 *
 * The default is marked rather than given a row of its own, because it is a version like any other: what
 * makes it the default is that it is what the app installs when nothing is named, and a user picking it
 * is asking for that same thing.
 */
@Composable
private fun ManagerVersionRow(
    version: String,
    isDefault: Boolean,
    selected: Boolean,
    onPick: () -> Unit,
) {
    val view = LocalView.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable {
                clickHaptic(view)
                onPick()
            }
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        RadioButton(selected = selected, onClick = null)
        Text(
            version,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
        )
        if (isDefault) {
            Text(
                stringResource(R.string.settings_manager_versions_default),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** How tall the version list may grow before it scrolls, so the dialog still fits a short screen. */
private val MANAGER_VERSION_LIST_MAX = 220.dp

/** How tall the staged-file list may grow before it scrolls inside the dialog. */
private val RESIDUE_LIST_MAX = 300.dp

@Composable
private fun InstallStatusCard(installState: InstallUiState, onInstall: () -> Unit) {
    val verdict = verdictColors(runVerdict(installState.phase, installState.busy))
    val context = LocalContext.current
    val view = LocalView.current
    val interactionSource = remember { MutableInteractionSource() }
    val uriHandler = LocalUriHandler.current
    // Read here rather than passed in, because the card has to name whichever KernelSU the app is set
    // to: the two managers are different apps with different packages and only one of them is the one
    // a finished run leaves needing to be opened.
    val managerFlavor = remember(installState) { AppPreferences.kernelsuFlavor(context) }
    val managerInstalled = remember(installState, managerFlavor) {
        KernelSuManager.isInstalled(context, managerFlavor)
    }
    Card(
        onClick = {
            clickHaptic(view)
            when {
                installState.busy -> Unit
                installState.phase == InstallPhase.Installed -> {
                    // A named version that is not the default has to be looked up before there is a
                    // download to offer, so the card says what it is doing rather than appearing to
                    // ignore the tap.
                    KernelSuManager.open(context, managerFlavor) { message ->
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }
                else -> onInstall()
            }
        },
        modifier = Modifier.fillMaxWidth().animateContentSize(),
        shape = expressiveClickableCardShape(interactionSource),
        interactionSource = interactionSource,
        // The run's own verdict, not the accent: this card said "fine" about a failed run, on the screen a
        // phone opens on.
        colors = CardDefaults.cardColors(
            containerColor = verdict.container,
            contentColor = verdict.content,
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            when {
                installState.busy -> LoadingIndicator(
                    modifier = Modifier.size(44.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                installState.phase == InstallPhase.Installed -> Icon(
                    Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(44.dp),
                )
                installState.phase == InstallPhase.RootOnly -> Icon(
                    Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(44.dp),
                )
                installState.phase == InstallPhase.Failed -> Icon(
                    Icons.Rounded.Warning, contentDescription = null, modifier = Modifier.size(44.dp),
                )
                else -> Icon(
                    Icons.Rounded.Warning, contentDescription = null, modifier = Modifier.size(44.dp),
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                if (installState.phase == InstallPhase.Installed) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_kernelsu),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                        Text(
                            text = stringResource(R.string.status_ksu_active),
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }
                } else {
                    Text(
                        text = when (installState.phase) {
                            InstallPhase.Ready -> stringResource(R.string.status_not_installed)
                            else -> installState.message
                        },
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                Text(
                    text = when (installState.phase) {
                        InstallPhase.Installed -> stringResource(
                            if (managerInstalled) {
                                R.string.install_tap_open_manager
                            } else {
                                R.string.install_tap_manager
                            },
                        )
                        InstallPhase.Failed -> stringResource(R.string.install_tap_retry)
                        else -> stringResource(R.string.install_tap_start)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.86f),
                    maxLines = 1,
                )
            }
        }
    }
}

/**
 * The two things a run needs, on the screen the app opens on.
 *
 * Both are facts about the device rather than about this app's settings, which is exactly why they
 * belong here: *is KernelSU loaded this boot* and *can this app use Shizuku* decide what a run can even
 * attempt, and answering them by opening Settings and reading two rows about preferences is the long way
 * round. The rows lead there anyway, because a state that is wrong is something the user will want to
 * fix rather than merely know.
 *
 * KernelSU is loaded **per boot**, so this is a statement about the current boot and not about the
 * device's history - a phone that was rooted yesterday reads as not loaded, which is the reason root on
 * boot exists.
 */
@Composable
private fun ReadinessCard(
    readiness: Readiness,
    kernelsuFlavor: KernelSuFlavor,
    onOpenSettings: () -> Unit,
) {
    val view = LocalView.current
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(stringResource(R.string.readiness), style = MaterialTheme.typography.titleMedium)
            InfoRow(
                icon = Icons.Rounded.Security,
                label = stringResource(R.string.readiness_kernelsu),
                value = stringResource(
                    when (readiness.kernelSu) {
                        KernelSuStatus.Active -> R.string.readiness_ksu_active
                        KernelSuStatus.NotLoaded -> R.string.readiness_ksu_not_loaded
                        KernelSuStatus.Unreadable -> R.string.readiness_ksu_unreadable
                    },
                ),
                onClick = {
                    clickHaptic(view)
                    onOpenSettings()
                },
            )
            InfoRow(
                icon = Icons.Rounded.Terminal,
                label = stringResource(R.string.readiness_shizuku),
                value = stringResource(
                    when (readiness.shizuku) {
                        ShizukuAvailability.Ready -> R.string.settings_shizuku_state_running
                        ShizukuAvailability.WithoutPermission ->
                            R.string.settings_shizuku_state_needs_permission
                        ShizukuAvailability.NotRunning -> R.string.readiness_shizuku_not_running
                    },
                ),
                onClick = {
                    clickHaptic(view)
                    onOpenSettings()
                },
            )
            // One row, for the flavour the payload set - see [kernelsuFlavor] - and not one per project.
            // The other two are managers this phone will never open and this app will never look for, so
            // listing them was a choice nobody has: the flavour is not a setting to compare against any
            // more, it is what the resolved payload loads, and its row is the only one that can be acted
            // on. What is still worth a line is whether *this* one is installed: root with no manager is a
            // phone that cannot be managed without installing one, and a manager with no root is a phone
            // whose install has not been run yet.
            ManagerRow(
                label = stringResource(R.string.readiness_manager_row, kernelsuFlavor.label),
                installed = readiness.managers.installed(kernelsuFlavor),
                onClick = onOpenSettings,
            )
        }
    }
}

/**
 * Whether a manager app is on the phone, which is not the same question as whether root is loaded.
 *
 * Both are worth a line because the states they describe need different things done about them: root
 * with no manager is a phone that cannot be managed without installing one, and a manager with no root
 * is a phone whose install has not been run yet - or whose manager is simply the other flavour's.
 */
@Composable
private fun ManagerRow(label: String, installed: Boolean, onClick: () -> Unit) {
    val view = LocalView.current
    InfoRow(
        icon = Icons.Rounded.SystemUpdate,
        label = label,
        value = stringResource(
            if (installed) R.string.readiness_installed else R.string.readiness_not_installed,
        ),
        onClick = {
            clickHaptic(view)
            onClick()
        },
    )
}

@Composable
private fun DeviceCard(device: DeviceSnapshot) {
    val view = LocalView.current
    var kernelExpanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            InfoRow(Icons.Rounded.Memory, stringResource(R.string.device), "${device.manufacturer} ${device.model} (${device.device})")
            InfoRow(Icons.Rounded.Code, stringResource(R.string.firmware), device.buildId)
            InfoRow(Icons.Rounded.Info, stringResource(R.string.system), "Android ${device.androidRelease} (API ${device.sdk})")
            InfoRow(
                icon = Icons.Rounded.Info,
                label = stringResource(R.string.kernel),
                value = if (kernelExpanded) device.kernelVersionFull else device.kernelRelease,
                onClick = {
                    clickHaptic(view)
                    kernelExpanded = !kernelExpanded
                },
            )
            InfoRow(Icons.Rounded.Security, stringResource(R.string.system_abi), "${device.abi} (${device.pageSize / 1024}K)")
        }
    }
}

/**
 * What the last kernel check left behind, if it left anything.
 *
 * Called once, as this screen is first composed, because that is the moment a launch begins and the record is
 * about the launch before it. Two readings are possible and they mean different things: a check that was
 * running in one boot and is read in another stopped because the phone restarted, which is the bug doing what
 * only it can do to a kernel it is in; and the same record read in the same boot says the app went away while
 * the phone did not, which says nothing about the kernel at all.
 *
 * The record is closed as it is read, so the answer it produces is shown once rather than reappearing at every
 * launch - which is also what stops a restart from being reported twice.
 */
private fun leftoverCheck(context: Context): KernelCheckState {
    val pending = KernelCheckRecord.pending(context) ?: return KernelCheckState.Idle
    KernelCheckRecord.finish(context)
    val restarted = restartedSince(pending.bootToken, AutoRootSupport.currentBootToken())
    AppLog.info(
        AppLogTags.KERNEL_CHECK,
        "Kernel check was left unfinished by the check started at ${pending.startedAtMillis}: the phone " +
            (if (restarted) "restarted under it." else "did not restart."),
    )
    return KernelCheckState.Interrupted(restarted)
}

/**
 * The kernel check, on the screen somebody with an unsupported phone opens.
 *
 * This exists for one user in particular: the one whose model and kernel are not in any catalog, who today
 * is told only that nothing matches and cannot tell whether that is a gap this project will close or a phone
 * it will never cover. Those two are different answers and the phone can give both: a kernel carrying the
 * fix is one no payload of ours will ever load into, while a kernel still vulnerable is one a payload could
 * cover as soon as somebody ports it. So the card asks the phone - see [VulnerabilityProbe] - and says which
 * of the two this is.
 *
 * Three things are deliberately true of it. It is never automatic: the test is offered and run only when
 * pressed, because on a phone with the bug it can leave a task nothing but a restart clears, and a diagnostic
 * nobody asked for must not be able to do that. It never reports a table's answer as a measured one - the
 * verdict carries where it came from and the card says so. And it is not a run: it installs nothing, needs no
 * payload, takes no privilege, and a phone that has just been tested is exactly as it was.
 *
 * When the version alone already answers it - at or above the fixed release on a branch this app knows - the
 * card says so without starting anything. That is the one case where asking the kernel could add nothing, and
 * a kernel above the fix is not one to wedge for confirmation.
 */
@Composable
private fun TimerCheckCard(device: DeviceSnapshot) {
    val table = remember(device.kernelVersion) { TimerVulnerability.read(device.kernelVersion) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(R.string.timer_check_title),
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = stringResource(R.string.timer_check_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = stringResource(
                    when (table.verdict) {
                        KernelVulnerability.Verdict.Vulnerable -> R.string.timer_check_vulnerable
                        KernelVulnerability.Verdict.Patched -> R.string.timer_check_patched
                        KernelVulnerability.Verdict.Undecided -> R.string.timer_check_undecided
                    },
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = if (table.verdict == KernelVulnerability.Verdict.Vulnerable) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
            )
            table.fixedIn?.let { fixed ->
                Text(
                    text = stringResource(
                        R.string.timer_check_from_version,
                        fixed.toString(),
                        device.kernelVersion,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun KernelCheckCard(device: DeviceSnapshot) {
    val context = LocalContext.current
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    // Written by the Stop answer and read between attempts by the probe, which is why it is not a snapshot
    // state: the reader is a background thread that must not be handed a composition value.
    val stopped = remember { AtomicBoolean(false) }
    // Read once, because it is about the last time this screen was open rather than about now: a check that
    // was running when this app went away is the one case where the answer arrived while nobody was here to
    // write it down - see [KernelCheckRecord].
    var state by remember { mutableStateOf(leftoverCheck(context)) }
    var confirming by remember { mutableStateOf(false) }
    var explaining by remember { mutableStateOf(false) }
    // The version's own answer, pure and free, read once per kernel: it decides whether the test runs at
    // all, and it is shown before the test so that a measured answer either confirms it or departs from it.
    val table = remember(device.kernelVersion) { KernelVulnerability.read(device.kernelVersion) }
    val binary = remember(context) {
        VulnerabilityProbe.binaryUnder(context.applicationInfo.nativeLibraryDir.orEmpty())
    }

    // Typed, because the branches of the `when` below end in different things - a launch returns a job - and
    // what the card wants from all of them is that the press was handled.
    val start: () -> Unit = {
        confirming = false
        stopped.set(false)
        when {
            table.verdict == KernelVulnerability.Verdict.Patched -> {
                state = KernelCheckState.Done(
                    verdict = VulnerabilityProbe.Verdict.Patched,
                    byVersion = true,
                    fixedIn = table.fixedIn?.toString(),
                )
                AppLog.info(
                    AppLogTags.KERNEL_CHECK,
                    "Kernel check answered by version alone: ${device.kernelRelease} is at or above " +
                        "${table.fixedIn} on its branch.",
                )
            }

            !binary.isFile -> {
                state = KernelCheckState.NotPossible
                AppLog.warn(
                    AppLogTags.KERNEL_CHECK,
                    "Kernel check cannot run: no test at ${binary.absolutePath}.",
                )
            }

            else -> {
                state = KernelCheckState.Running(1)
                AppLog.info(
                    AppLogTags.KERNEL_CHECK,
                    "Kernel check started on ${device.model} kernel ${device.kernelRelease}, which the " +
                        "version alone reads as ${table.verdict}.",
                )
                // Written before the first attempt, because the failure this record exists for takes the app
                // with it: a note made afterwards would only ever be written for the tests that did not need
                // one.
                KernelCheckRecord.begin(
                    context = context,
                    bootToken = AutoRootSupport.currentBootToken(),
                    startedAtMillis = System.currentTimeMillis(),
                    attempts = VulnerabilityProbe.ATTEMPTS,
                )
                scope.launch {
                    val outcome = withContext(Dispatchers.IO) {
                        VulnerabilityProbe.run(
                            binary = binary,
                            attemptStarted = { number ->
                                scope.launch { state = KernelCheckState.Running(number) }
                            },
                            say = { line -> AppLog.info(AppLogTags.KERNEL_CHECK, line) },
                            isStopped = { stopped.get() },
                        )
                    }
                    KernelCheckRecord.finish(context)
                    if (stopped.get()) {
                        // Not an answer, and must not be drawn as one: a test the user stopped has the same
                        // verdict as one that never ran.
                        state = KernelCheckState.Idle
                        AppLog.info(
                            AppLogTags.KERNEL_CHECK,
                            "Kernel check stopped after ${outcome.attempts.size} of " +
                                "${VulnerabilityProbe.ATTEMPTS} attempts.",
                        )
                    } else {
                        state = KernelCheckState.Done(
                            verdict = outcome.verdict,
                            byVersion = false,
                            fixedIn = table.fixedIn?.toString(),
                        )
                        AppLog.info(
                            AppLogTags.KERNEL_CHECK,
                            "Kernel check finished: ${outcome.verdict} after ${outcome.attempts.size} of " +
                                "${VulnerabilityProbe.ATTEMPTS} attempts.",
                        )
                    }
                }
            }
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(stringResource(R.string.kernel_check), style = MaterialTheme.typography.titleMedium)

            when (val current = state) {
                KernelCheckState.Idle -> {
                    Text(stringResource(R.string.kernel_check_body), style = MaterialTheme.typography.bodyMedium)
                    Text(
                        text = stringResource(R.string.kernel_check_why),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                // Nothing above the steps while the test runs: the spinner that says which step is working
                // belongs to the step it is working in, and a second one up here would be two accounts of
                // the same minute.
                is KernelCheckState.Running -> Unit

                // Both answers land here: the one the test reached, and the one it found by being restarted
                // mid-attempt. They are different findings with the same consequence, so what they must not
                // do is diverge in what the card says about whether this phone can be rooted.
                is KernelCheckState.Done, is KernelCheckState.Interrupted -> {
                    val verdict = kernelVerdictOf(current)
                    val restarted = current is KernelCheckState.Interrupted && current.restarted
                    val headline = when {
                        restarted -> R.string.kernel_check_restarted
                        verdict == VulnerabilityProbe.Verdict.Vulnerable -> R.string.kernel_check_vulnerable
                        verdict == VulnerabilityProbe.Verdict.Patched -> R.string.kernel_check_patched
                        // The record that shows a check was running in the same boot says the app went away and
                        // the phone did not, which is not an answer about the kernel either way.
                        current is KernelCheckState.Interrupted -> R.string.kernel_check_unfinished
                        else -> R.string.kernel_check_undecided
                    }
                    val lines = buildList {
                        when {
                            restarted -> {
                                add(R.string.kernel_check_restarted_body)
                                add(R.string.kernel_check_vulnerable_support)
                            }

                            verdict == VulnerabilityProbe.Verdict.Vulnerable -> {
                                add(R.string.kernel_check_vulnerable_body)
                                // Only a measured answer gets the support line and the restart advice: the
                                // table's answer wedged nothing, and a phone that was not tested needs no
                                // restart.
                                if (current is KernelCheckState.Done && !current.byVersion) {
                                    add(R.string.kernel_check_vulnerable_support)
                                    add(R.string.kernel_check_needs_restart)
                                }
                            }

                            verdict == VulnerabilityProbe.Verdict.Patched ->
                                add(R.string.kernel_check_patched_body)

                            else -> add(R.string.kernel_check_undecided_body)
                        }
                    }
                    val icon = when {
                        restarted || verdict == VulnerabilityProbe.Verdict.Vulnerable ->
                            Icons.Rounded.LockOpen
                        verdict == VulnerabilityProbe.Verdict.Patched -> Icons.Rounded.CheckCircle
                        else -> Icons.Rounded.Warning
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Icon(
                            icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(26.dp),
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(stringResource(headline), style = MaterialTheme.typography.titleSmall)
                            lines.forEach { line ->
                                Text(
                                    text = stringResource(line),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }

                KernelCheckState.NotPossible -> Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Icon(
                        Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(26.dp),
                    )
                    Text(
                        text = stringResource(R.string.kernel_check_failed),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            // What the version alone says, before and after the test - so a measured answer reads as either
            // a confirmation of it or a departure from it, and last of the readings because the steps below
            // are what the press acts on.
            table.fixedIn?.let { fixed ->
                Text(
                    text = stringResource(
                        R.string.kernel_check_from_version,
                        fixed.toString(),
                        device.kernelVersion,
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            KernelCheckSteps(
                state = state,
                versionRead = table.verdict != KernelVulnerability.Verdict.Undecided,
                onExplain = { explaining = true },
            )

            // One press, and which press it is follows from where the steps are: a check that has finished
            // or has not started offers the test, and one in progress offers the way out of it.
            if (state is KernelCheckState.Running) {
                AppActionButton(
                    action = AppAction(R.string.kernel_check_stop) {
                        clickHaptic(view)
                        stopped.set(true)
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            } else {
                AppActionButton(
                    action = AppAction(
                        label = if (state is KernelCheckState.Idle) {
                            R.string.kernel_check_start
                        } else {
                            R.string.kernel_check_again
                        },
                        role = AppActionRole.Priority,
                    ) {
                        clickHaptic(view)
                        confirming = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }

    if (confirming) {
        KernelCheckDialog(onConfirm = start, onDismiss = { confirming = false })
    }
    if (explaining) {
        StepGuideDialog(onDismiss = { explaining = false })
    }
}

/**
 * The one question the check asks before it runs, which the version table cannot answer for it.
 *
 * The warning is a real one and belongs before the press rather than after it: on a phone that still has the
 * bug the test succeeds by making a task impossible to stop, and the only thing that clears it is a restart.
 * Saying that up front is what makes the press informed, and it is why this is not the kind of confirmation
 * that is dismissed without reading.
 */
@Composable
private fun KernelCheckDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val view = LocalView.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogDimAmount(0.34f)
            Text(stringResource(R.string.kernel_check_warning_title))
        },
        text = { Text(stringResource(R.string.kernel_check_warning_body)) },
        confirmButton = {
            AppDialogActions(
                listOf(
                    AppAction(R.string.kernel_check_warning_continue, AppActionRole.Priority) {
                        clickHaptic(view)
                        onConfirm()
                    },
                    AppAction(R.string.action_cancel, AppActionRole.Standard) {
                        clickHaptic(view)
                        onDismiss()
                    },
                ),
            )
        },
    )
}

@Composable
private fun InfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    onClick: (() -> Unit)? = null,
) {
    Row(
        modifier = if (onClick != null) {
            Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .clickable(onClick = onClick)
        } else {
            Modifier
        },
        horizontalArrangement = Arrangement.spacedBy(13.dp),
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Column {
            Text(label, style = MaterialTheme.typography.titleSmall)
            Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

/**
 * How often a run's record is re-read while it is still being written.
 *
 * A second, because the entry is a small file saved once per log line and the screen is showing a run that
 * is happening now: a longer tick reads as a stalled log, and a shorter one is a file read per frame for no
 * more information than the file has.
 */
private const val HISTORY_LIVE_TICK_MILLIS = 1000L

/**
 * How long the page waits between looking for a run it was asked to open but cannot find yet.
 *
 * Short, because the entry is already on disk when the notification that named it was posted - what the
 * wait is for is this process's copy of the history being older than that run, not the entry arriving.
 */
private const val RUN_LOOKUP_TICK_MILLIS = 400L

/**
 * How many times it looks before deciding the device does not have that run.
 *
 * Bounded for the same reason the live tick is: a request that can never be answered must not leave the page
 * reloading a file forever, and eight looks over three seconds is longer than a file read needs.
 */
private const val RUN_LOOKUP_ATTEMPTS = 8

/**
 * The result of the entry this page is showing, from the whole history rather than the filtered list.
 *
 * Read from the full list because it is asked about a run in flight: a filter that hides the entry would
 * otherwise stop the record from being re-read, which is exactly the run whose log is still moving.
 */
private fun selectedEntryResult(
    history: List<InstallHistoryEntry>,
    id: String?,
): InstallRunResult? = history.firstOrNull { it.id == id }?.result

@Composable
private fun HistoryPage(
    padding: PaddingValues,
    history: List<InstallHistoryEntry>,
    snackbarHostState: SnackbarHostState,
    onDeleteEntries: (Set<String>) -> Unit,
    onRestoreEntries: (List<InstallHistoryEntry>) -> Unit,
    onOpenHome: () -> Unit,
    /** A run something outside this page asked to see, by its entry id, or null. */
    openEntryId: String?,
    onEntryOpened: () -> Unit,
    /** Re-read the history from disk, for a run another process is still writing. */
    onReloadHistory: () -> Unit,
) {
    val view = LocalView.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var selectedHistoryId by remember { mutableStateOf<String?>(null) }
    var selectionIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    /**
     * Deletes now and offers the undo, rather than asking first.
     *
     * A dialog is the right shape for something that cannot be taken back and the wrong one for something that
     * can: it charges every delete a second tap to protect against the rare mistaken one, where the log is on
     * this phone and the undo costs nothing. The entries are captured before they go, because the store is the
     * only copy and an undo cannot re-read what it just removed.
     */
    val deleteWithUndo: (Set<String>) -> Unit = { ids ->
        val doomed = history.filter { it.id in ids }
        if (doomed.isNotEmpty()) {
            onDeleteEntries(ids)
            selectionIds = emptySet()
            scope.launch {
                val answer = snackbarHostState.showSnackbar(
                    message = context.resources.getQuantityString(
                        R.plurals.history_deleted,
                        doomed.size,
                        doomed.size,
                    ),
                    actionLabel = context.getString(R.string.action_undo),
                    withDismissAction = true,
                    duration = SnackbarDuration.Short,
                )
                if (answer == SnackbarResult.ActionPerformed) onRestoreEntries(doomed)
            }
        }
    }
    // saveable: picking a destination starts another activity, which can recreate this one while the
    // picker is up, and the ids are the only record of what the export was for.
    var pendingExportIds by rememberSaveable { mutableStateOf(arrayListOf<String>()) }
    val exportLogsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        val ids = pendingExportIds.toSet()
        pendingExportIds = arrayListOf()
        result.data?.data?.let { uri ->
            val entries = history.filter { it.id in ids && it.result != InstallRunResult.Running }
            if (entries.isNotEmpty()) HistoryLogExporter.saveArchive(context, uri, entries)
        }
    }
    val launchExport: (Set<String>) -> Unit = { ids ->
        // A run that is still going has no finished log to archive, so it cannot be part of one.
        val entries = history.filter { it.id in ids && it.result != InstallRunResult.Running }
        if (entries.isNotEmpty()) {
            pendingExportIds = ArrayList(entries.map { it.id })
            exportLogsLauncher.launch(
                Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "application/zip"
                    putExtra(Intent.EXTRA_TITLE, HistoryLogExporter.archiveFileName(entries))
                },
            )
        }
    }
    // saveable for the same reason the export ids are: another activity can recreate this screen, and a
    // filter that quietly resets itself while the user is reading a filtered list is worse than none.
    var resultFilter by rememberSaveable { mutableStateOf(HistoryFilter.All) }
    val resultChoices = historyResultFilters(history, resultFilter)
    val filtered = filterHistory(history, resultFilter)
    val filtersActive = resultFilter != HistoryFilter.All
    // Picking a filter drops the selection: the stand-down is the safe direction, since a selection the
    // new filter hides would otherwise sit there counting itself on a button nobody can see it under.
    val onResultFilter: (HistoryFilter) -> Unit = { choice ->
        resultFilter = choice
        selectionIds = emptySet()
    }
    /** Back to the whole history. Used by the chip and by the card an emptied list shows. */
    val clearFilters: () -> Unit = {
        resultFilter = HistoryFilter.All
        selectionIds = emptySet()
    }
    // Opened once the entry is in the list: it arrives with an intent, and this page's copy of the history
    // was read when the app started - which can be before the run the intent names began, since a boot run
    // writes its entry from another process. So a miss is looked for again rather than believed, and the
    // look is what turns "the tap did nothing" into the run it asked for.
    //
    // Bounded, because an entry that never turns up is one this device does not have - a record deleted
    // since. That case says so and drops the request, which is the part that matters: the page used to do
    // nothing at all, leaving whatever run was already on screen looking like the one that was asked for.
    // The caller is told either way, so a return to this page does not reopen it.
    var looksForRun by remember(openEntryId) { mutableStateOf(0) }
    LaunchedEffect(openEntryId, history) {
        val wanted = openEntryId ?: return@LaunchedEffect
        if (history.any { it.id == wanted }) {
            // A filter left over from earlier must not stand in the way of the run something asked to see:
            // the request names one run, and a list that hides it would open nothing at all.
            if (filtered.none { it.id == wanted }) resultFilter = HistoryFilter.All
            selectedHistoryId = wanted
            onEntryOpened()
            return@LaunchedEffect
        }
        if (looksForRun >= RUN_LOOKUP_ATTEMPTS) {
            onEntryOpened()
            scope.launch { snackbarHostState.showSnackbar(context.getString(R.string.history_run_not_here)) }
            return@LaunchedEffect
        }
        looksForRun++
        delay(RUN_LOOKUP_TICK_MILLIS)
        onReloadHistory()
    }
    // A run another process is on - the boot gate's, above all - writes its entry as it goes, so the record
    // is live and re-reading it is what makes this screen show that run rather than a snapshot of it.
    //
    // Two things say a run is still going and either is enough. The stored verdict is the usual one. The
    // shared record is the other, and it is not redundant: an app that opens while a boot run is in flight
    // closes every unfinished entry it thinks was interrupted, so a record can read failed while the process
    // that owns it is still writing it - and a screen that stopped following on the verdict alone would stop
    // on a run that is happening. The follow ends when neither says so, and the reload that shows the run's
    // own next line is what puts the verdict back.
    LaunchedEffect(selectedHistoryId, selectedEntryResult(history, selectedHistoryId)) {
        while (true) {
            val claim = RunInFlight.holder(context)?.entryId
            if (selectedEntryResult(history, selectedHistoryId) != InstallRunResult.Running &&
                claim != selectedHistoryId
            ) {
                return@LaunchedEffect
            }
            delay(HISTORY_LIVE_TICK_MILLIS)
            onReloadHistory()
        }
    }
    val selectedEntry = filtered.firstOrNull { it.id == selectedHistoryId }
    val selectableIds = filtered
        .filter { it.result != InstallRunResult.Running }
        .map { it.id }
        .toSet()
    val selecting = selectionIds.isNotEmpty()
    BackHandler(enabled = selectedEntry != null || selecting) {
        if (selecting) {
            selectionIds = emptySet()
        } else {
            selectedHistoryId = null
        }
    }

    AnimatedContent(
        targetState = selectedEntry,
        contentKey = { it?.id ?: "history-list" },
        label = "history-detail",
    ) { entry ->
        if (entry == null) {
            HistoryList(
                padding = padding,
                history = filtered,
                totalRuns = history.size,
                filtersActive = filtersActive,
                resultFilter = resultFilter,
                resultChoices = resultChoices,
                onResultFilter = onResultFilter,
                onClearFilters = clearFilters,
                onOpenHome = onOpenHome,
                selectionIds = selectionIds,
                selectableIds = selectableIds,
                onToggleSelection = { id ->
                    selectionIds = if (id in selectionIds) {
                        selectionIds - id
                    } else {
                        selectionIds + id
                    }
                },
                onSelectAll = {
                    selectionIds = if (selectionIds.size == selectableIds.size) {
                        emptySet()
                    } else {
                        selectableIds
                    }
                },
                onClearSelection = { selectionIds = emptySet() },
                onEntryClick = { selectedHistoryId = it.id },
                onDeleteSelected = { deleteWithUndo(selectionIds) },
                onExportSelected = { launchExport(selectionIds) },
                // Every run, not the filtered ones: the button says the *history* is being cleared, and a
                // filter is a way of reading a list rather than a smaller list. It goes through the same
                // delete as a single row, so it is held before it goes and offers the same undo - and the
                // message it shows counts what actually went, which is how a clear taken under a filter
                // still says forty rather than two.
                //
                // What it cannot remove is the run writing its own record: the store's delete refuses the
                // entry in flight, so a clear tapped from a run's own history row does not take the row's
                // account away while the run is still making it.
                onClearAll = { deleteWithUndo(history.map { it.id }.toSet()) },
            )
        } else {
            HistoryDetail(
                padding = padding,
                entry = entry,
                onBack = { selectedHistoryId = null },
            )
        }
    }
}

@Composable
private fun HistoryList(
    padding: PaddingValues,
    history: List<InstallHistoryEntry>,
    totalRuns: Int,
    filtersActive: Boolean,
    resultFilter: HistoryFilter,
    resultChoices: List<HistoryFilter>,
    onResultFilter: (HistoryFilter) -> Unit,
    onClearFilters: () -> Unit,
    onOpenHome: () -> Unit,
    selectionIds: Set<String>,
    selectableIds: Set<String>,
    onToggleSelection: (String) -> Unit,
    onSelectAll: () -> Unit,
    onClearSelection: () -> Unit,
    onEntryClick: (InstallHistoryEntry) -> Unit,
    onDeleteSelected: () -> Unit,
    onExportSelected: () -> Unit,
    /** Removes every run this history holds, whatever the filters are showing. */
    onClearAll: () -> Unit,
) {
    val view = LocalView.current
    val selecting = selectionIds.isNotEmpty()
    // Its own state rather than PageList's, because this screen already owns the space the button sits in:
    // the export and delete buttons are stacked there while a selection is live.
    val listState = rememberPageListState()
    Box(modifier = Modifier.fillMaxSize().padding(padding)) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            state = listState,
            contentPadding = PaddingValues(
                start = 20.dp,
                top = 20.dp,
                end = 20.dp,
                // The selection buttons and, above them, the bar the whole app draws over its pages - the
                // last run has to be readable with both stacked over the bottom corner.
                bottom = 96.dp + NAV_BAR_HEIGHT,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 20.dp, bottom = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.history_title),
                            style = MaterialTheme.typography.headlineLarge,
                        )
                        // What the filter is leaving out, said before the list rather than after it: a
                        // short list and a filtered list look the same otherwise.
                        if (totalRuns > 0) {
                            Text(
                                text = if (filtersActive) {
                                    stringResource(R.string.history_filter_count, history.size, totalRuns)
                                } else {
                                    pluralStringResource(R.plurals.history_run_count, totalRuns, totalRuns)
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    // The whole list, when nothing is selected. It sits where the selection's own controls sit
                    // and never beside them: the two answer the same question about the same list, and a
                    // screen that offered "select some" and "remove all" at once would be inviting the second
                    // to be tapped while the first is being answered.
                    AnimatedVisibility(
                        visible = !selecting && totalRuns > 0,
                        enter = fadeIn() + scaleIn(initialScale = 0.9f),
                        exit = fadeOut() + scaleOut(targetScale = 0.9f),
                    ) {
                        IconButton(onClick = {
                            clickHaptic(view)
                            onClearAll()
                        }) {
                            Icon(
                                Icons.Rounded.DeleteSweep,
                                // The count is in the description because that is the one thing this button
                                // cannot show: a filter can leave two rows on screen over forty runs, and the
                                // tap removes forty.
                                contentDescription = stringResource(R.string.history_clear_all),
                            )
                        }
                    }
                    AnimatedVisibility(
                        visible = selecting,
                        enter = fadeIn() + scaleIn(initialScale = 0.9f),
                        exit = fadeOut() + scaleOut(targetScale = 0.9f),
                    ) {
                        Row {
                            IconButton(onClick = {
                                clickHaptic(view)
                                onSelectAll()
                            }) {
                                Icon(
                                    Icons.Rounded.SelectAll,
                                    contentDescription = stringResource(R.string.history_select_all),
                                )
                            }
                            IconButton(onClick = {
                                clickHaptic(view)
                                onClearSelection()
                            }) {
                                Icon(
                                    Icons.Rounded.Close,
                                    contentDescription = stringResource(R.string.history_clear_selection),
                                )
                            }
                        }
                    }
                }
            }
            // One chip per kind of run this history holds, so a filter cannot be offered that would
            // only ever empty the list. Hidden entirely with nothing to filter.
            if (totalRuns > 0) {
                item {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        resultChoices.forEach { choice ->
                            HistoryFilterChip(
                                label = stringResource(historyFilterLabel(choice)),
                                selected = choice == resultFilter,
                                onClick = { onResultFilter(choice) },
                            )
                        }
                    }
                }
            }
            if (history.isEmpty()) {
                item {
                    if (filtersActive && totalRuns > 0) {
                        EmptyHistoryFilterCard(onClearFilters)
                    } else {
                        EmptyHistoryCard(onOpenHome)
                    }
                }
            } else {
                itemsIndexed(history, key = { _, entry -> entry.id }) { _, entry ->
                    HistoryEntryCard(
                        entry = entry,
                        selectionMode = selecting,
                        isSelected = entry.id in selectionIds,
                        selectable = entry.id in selectableIds,
                        onClick = {
                            if (selecting) {
                                onToggleSelection(entry.id)
                            } else {
                                onEntryClick(entry)
                            }
                        },
                        onLongClick = {
                            if (entry.id in selectableIds) onToggleSelection(entry.id)
                        },
                    )
                }
            }
        }
        Column(
            // Lifted by the bar's height, because the bar is drawn over this page: the stack's own 20dp of
            // air, then the pill, or the export and delete buttons would sit behind it.
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .padding(bottom = NAV_BAR_HEIGHT),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            BackToTopFab(listState)
            AnimatedVisibility(
                visible = selecting,
                enter = fadeIn() + scaleIn(initialScale = 0.85f),
                exit = fadeOut() + scaleOut(targetScale = 0.85f),
            ) {
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    ExtendedFloatingActionButton(
                        onClick = {
                            clickHaptic(view)
                            onExportSelected()
                        },
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        icon = { Icon(Icons.Rounded.Save, contentDescription = null) },
                        text = { Text(stringResource(R.string.history_export_selected, selectionIds.size)) },
                    )
                    ExtendedFloatingActionButton(
                        onClick = {
                            clickHaptic(view)
                            onDeleteSelected()
                        },
                        icon = { Icon(Icons.Rounded.Delete, contentDescription = null) },
                        text = { Text(stringResource(R.string.history_delete_selected, selectionIds.size)) },
                    )
                }
            }
        }
    }
}

/** The label a result chip wears: the same words the card for that result uses. */
private fun historyFilterLabel(filter: HistoryFilter): Int = when (filter) {
    HistoryFilter.All -> R.string.history_filter_all
    HistoryFilter.Succeeded -> R.string.history_succeeded
    HistoryFilter.RootOnly -> R.string.history_root_only
    HistoryFilter.Failed -> R.string.history_failed
    HistoryFilter.Stopped -> R.string.history_stopped
    HistoryFilter.Running -> R.string.history_running
}

@Composable
private fun FlavorFilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val view = LocalView.current
    FilterChip(
        selected = selected,
        onClick = {
            clickHaptic(view)
            onClick()
        },
        label = { Text(label) },
    )
}

@Composable
private fun HistoryFilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val view = LocalView.current
    FilterChip(
        selected = selected,
        onClick = {
            clickHaptic(view)
            onClick()
        },
        label = { Text(label) },
    )
}

/**
 * Shown when a filter emptied the list.
 *
 * It says which of the two empty states this is and offers the way out, because "no runs yet" on a phone
 * with runs in it reads as a bug - and the chips that would explain it are above the fold in a list that
 * is now empty.
 */
@Composable
private fun EmptyHistoryFilterCard(onClearFilters: () -> Unit) {
    val view = LocalView.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                stringResource(R.string.history_empty_filtered_title),
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                stringResource(R.string.history_empty_filtered_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            // An empty list that is empty because of a filter has one thing to do about it, so it is the
            // loud one.
            AppActionButton(
                AppAction(
                    label = R.string.history_filter_clear,
                    role = AppActionRole.Priority,
                ) {
                    clickHaptic(view)
                    onClearFilters()
                },
            )
        }
    }
}

/**
 * An empty history says what would fill it and offers the way there.
 *
 * The list is empty for one reason only - nothing has run yet - so a card that only described the page
 * left the one thing it should say unsaid. Home is where a run is started, and the button is that:
 * the same place the navigation bar goes, reached from the page that has nothing on it.
 */
@Composable
private fun EmptyHistoryCard(onOpenHome: () -> Unit) {
    val view = LocalView.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Icon(Icons.Rounded.History, contentDescription = null, modifier = Modifier.size(32.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(stringResource(R.string.history_empty_title), style = MaterialTheme.typography.titleMedium)
                Text(
                    stringResource(R.string.history_empty_description),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                AppActionButton(
                    AppAction(
                        label = R.string.history_empty_action,
                        role = AppActionRole.Priority,
                    ) {
                        clickHaptic(view)
                        onOpenHome()
                    },
                )
            }
        }
    }
}

@Composable
private fun HistoryEntryCard(
    entry: InstallHistoryEntry,
    selectionMode: Boolean,
    isSelected: Boolean,
    selectable: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
) {
    val view = LocalView.current
    val interactionSource = remember { MutableInteractionSource() }
    val shape = expressiveClickableCardShape(interactionSource)
    val containerColor = historyResultContainerColor(entry.result)
    val contentColor = historyResultContentColor(entry.result)
    val borderWidth by animateDpAsState(
        targetValue = if (selectionMode && isSelected) 2.dp else 0.dp,
        label = "history-card-border",
    )
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .combinedClickable(
                interactionSource = interactionSource,
                onClick = {
                    clickHaptic(view)
                    onClick()
                },
                onLongClick = {
                    clickHaptic(view)
                    onLongClick()
                },
            ),
        shape = shape,
        border = if (borderWidth > 0.dp) {
            BorderStroke(borderWidth, MaterialTheme.colorScheme.secondary)
        } else {
            null
        },
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor,
        ),
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 15.dp)
                .animateContentSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(13.dp),
        ) {
            Crossfade(
                targetState = selectionMode,
                label = "history-leading",
                modifier = Modifier.size(48.dp),
            ) { selecting ->
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    if (selecting) {
                        Checkbox(
                            checked = isSelected,
                            onCheckedChange = null,
                            enabled = selectable,
                        )
                    } else {
                        Icon(historyResultIcon(entry.result), contentDescription = null, modifier = Modifier.size(30.dp))
                    }
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                // The verdict and how long it took on one line, so the durations form a column that can be read
                // down the list. Under the verdict they would be a fourth line on every successful row, and
                // comparing two runs - the only reason to know any of this - would mean opening them one at a
                // time.
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = historyResultLabel(entry.result),
                        style = MaterialTheme.typography.titleMedium,
                        // Weighted, so the duration beside it keeps its own width and the verdict wraps instead.
                        // A verdict that runs short is read fine; a duration with its end cut off is not.
                        modifier = Modifier.weight(1f),
                    )
                    // Absent for a run that rooted nothing, which leaves those rows exactly as they were.
                    entry.rootedInMillis?.let { rooted ->
                        Text(
                            text = stringResource(R.string.history_rooted_in, formatRootDuration(rooted)),
                            style = MaterialTheme.typography.bodyMedium,
                            color = contentColor.copy(alpha = 0.78f),
                        )
                    }
                }
                Text(
                    formatHistoryTime(entry.startedAtMillis),
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor.copy(alpha = 0.78f),
                )
                // Which exploit the run spent its time on: drawn on every row whose record says, rather than
                // only on the flow that used to be the exception. The old rule was that a payload run needed no
                // mark because it is what this app does by default - which stopped being true once the name was
                // the exploit, since two runs of one phone, one through the helper and one from this app alone,
                // are otherwise the same row.
                //
                // A record that does not say gets no name, and this is the one case where saying nothing is the
                // honest answer: those are the entries written before the flow joined the record, and one of the
                // runs among them is a DirtyFrag run - so naming the payload flow over it would be a fact this
                // app invented about a run that happened.
                entry.kind?.let {
                    Text(
                        entry.flowName,
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor.copy(alpha = 0.78f),
                    )
                }
            }
            if (!selectionMode) {
                Icon(Icons.Rounded.ChevronRight, contentDescription = null)
            }
        }
    }
}

@Composable
private fun HistoryDetail(
    padding: PaddingValues,
    entry: InstallHistoryEntry,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val view = LocalView.current
    val exportLogLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        result.data?.data?.let { uri -> HistoryLogExporter.saveLog(context, uri, entry) }
    }
    PageList(
        padding = padding,
        listState = rememberPageListState(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Row(
                modifier = Modifier.padding(top = 12.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                IconButton(onClick = {
                    clickHaptic(view)
                    onBack()
                }) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.action_back))
                }
                Text(
                    stringResource(R.string.history_detail_title),
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.weight(1f),
                )
                IconButton(onClick = {
                    clickHaptic(view)
                    copyLogToClipboard(context, entry.log)
                }) {
                    Icon(Icons.Rounded.ContentCopy, contentDescription = stringResource(R.string.action_copy_log))
                }
                IconButton(onClick = {
                    clickHaptic(view)
                    exportLogLauncher.launch(
                        Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                            addCategory(Intent.CATEGORY_OPENABLE)
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TITLE, HistoryLogExporter.entryFileName(entry))
                        },
                    )
                }) {
                    Icon(Icons.Rounded.Save, contentDescription = stringResource(R.string.export_log))
                }
            }
        }
        item { HistoryResultCard(entry) }
        item {
            // The same pass the run screen makes, so a log does not change shape when it stops being a run and
            // becomes a record. The stored text stays raw, and so does what the copy button above it copies.
            val display = remember(entry.log) { formatLogForDisplay(entry.log) }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                ),
            ) {
                Text(
                    text = display ?: stringResource(R.string.history_log_empty),
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = FontFamily.Monospace,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun HistoryResultCard(entry: InstallHistoryEntry) {
    val containerColor = historyResultContainerColor(entry.result)
    val contentColor = historyResultContentColor(entry.result)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor, contentColor = contentColor),
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Icon(historyResultIcon(entry.result), contentDescription = null, modifier = Modifier.size(38.dp))
            Column {
                Text(historyResultLabel(entry.result), style = MaterialTheme.typography.titleLarge)
                Text(
                    stringResource(R.string.history_started, formatHistoryTime(entry.startedAtMillis)),
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor.copy(alpha = 0.78f),
                )
                entry.completedAtMillis?.let { completedAt ->
                    Text(
                        stringResource(R.string.history_completed, formatHistoryTime(completedAt)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor.copy(alpha = 0.78f),
                    )
                }
                // How long it took to root the phone, which is the one fact in this card that is a measurement
                // rather than a clock reading - the two lines above say when the run happened, and this says
                // which of two runs was quicker. Absent for a run that got nowhere, and for every record
                // written before it was measured.
                entry.rootedInMillis?.let { rooted ->
                    Text(
                        stringResource(R.string.history_rooted_in, formatRootDuration(rooted)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor.copy(alpha = 0.78f),
                    )
                }
                entry.profileId?.let { profileId ->
                    Text(
                        stringResource(R.string.history_payload, profileId),
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor.copy(alpha = 0.78f),
                    )
                }
                // Names the catalog, and the revision of it, that this run's payload came from:
                // two sources can offer the same payload id, so the id alone does not say which
                // catalog defined the payload that ran.
                entry.sourceLabel?.let { label ->
                    val commit = entry.sourceCommit
                    Text(
                        if (commit.isNullOrBlank()) {
                            stringResource(R.string.history_source, label)
                        } else {
                            stringResource(R.string.history_source_commit, label, commit.take(7))
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor.copy(alpha = 0.78f),
                    )
                }
                entry.failureStage?.let { stage ->
                    Text(
                        stringResource(
                            R.string.history_failure,
                            stringResource(stage.label),
                            entry.failureReason.orEmpty(),
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor.copy(alpha = 0.78f),
                    )
                }
                // How the run got what it needed, which is a different fact on each flow: a payload run went
                // through Shizuku or through the helper, and the chain that needs no helper used neither. It is
                // said with the flow, because "Shizuku: not used" about a run that has no helper either reads
                // as a payload run that chose the helper - the one thing this run was not.
                Text(
                    text = when {
                        entry.kind == RunKind.Universal -> stringResource(
                            R.string.history_kind_universal_detail,
                            RunKind.Universal.flowName,
                        )
                        entry.usedShizuku -> stringResource(R.string.history_shizuku_used)
                        else -> stringResource(R.string.history_shizuku_not_used)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor.copy(alpha = 0.78f),
                )
            }
        }
    }
}

@Composable
private fun historyResultLabel(result: InstallRunResult): String = stringResource(
    when (result) {
        InstallRunResult.Running -> R.string.history_running
        InstallRunResult.Succeeded -> R.string.history_succeeded
        InstallRunResult.RootOnly -> R.string.history_root_only
        InstallRunResult.Failed -> R.string.history_failed
        InstallRunResult.Stopped -> R.string.history_stopped
    },
)

private fun historyResultIcon(result: InstallRunResult): ImageVector = verdictIcon(runVerdict(result))

/**
 * A stored run's colours, from the one verdict palette every surface shares.
 *
 * The two wrappers are kept because the history rows are drawn from a result and not from a phase, and the
 * mapping between the two is exactly the thing that used to exist in four places.
 */
@Composable
private fun historyResultContainerColor(result: InstallRunResult): Color =
    verdictColors(runVerdict(result)).container

@Composable
private fun historyResultContentColor(result: InstallRunResult): Color =
    verdictColors(runVerdict(result)).content

@Composable
private fun formatHistoryTime(timestamp: Long): String {
    val locale = LocalConfiguration.current.locales[0]
    return remember(timestamp, locale) {
        DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.MEDIUM, locale)
            .format(Date(timestamp))
    }
}

/**
 * The app's own log, as a tab.
 *
 * Separate from History on purpose, because the two answer different questions. History is what a run
 * did - one entry per run, with the payload's whole output, kept because a result is worth keeping.
 * This is what the app did, line by line and in order, across runs and between them: which transport
 * was chosen, why a boot install stood down, what a download was refused for. It is the thing to read
 * first when something did not work, which is why it is a tab rather than a file.
 */
@Composable
private fun LogsPage(padding: PaddingValues) {
    val view = LocalView.current
    val context = LocalContext.current
    val entries by AppLog.log.collectAsStateWithLifecycle()
    var minLevel by remember { mutableStateOf(AppLogLevel.Debug) }
    var query by rememberSaveable { mutableStateOf("") }
    var confirmClear by remember { mutableStateOf(false) }
    val filter = LogFilter(minLevel = minLevel, query = query)

    // The file is the record and this process is not the only one that writes to it: a boot install,
    // and everything logged before this screen existed, is in there and nowhere else. Read on opening
    // the tab and off the main thread, since it can be half a megabyte.
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) { AppLog.reload() }
    }

    val shown = remember(entries, filter) {
        entries
            .filter(filter::matches)
            .takeLast(MAX_LOG_ROWS)
    }
    val hiddenRows = remember(entries, filter) {
        (entries.count(filter::matches) - shown.size).coerceAtLeast(0)
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            icon = { Icon(Icons.Rounded.Delete, contentDescription = null) },
            title = {
                DialogDimAmount(0.34f)
                Text(stringResource(R.string.logs_clear_title))
            },
            text = { Text(stringResource(R.string.logs_clear_body)) },
            confirmButton = {
                // Destructive even though the dialog exists for it: this is the line a log is kept
                // for and it is the only copy. The rule the shared set is built on says as much - a
                // recommendation to delete something is still a deletion - so this set has no filled
                // answer, and the red is the meaning rather than an emphasis.
                AppDialogActions(
                    listOf(
                        AppAction(R.string.logs_clear, AppActionRole.Destructive) {
                            clickHaptic(view)
                            AppLog.clear()
                            query = ""
                            minLevel = AppLogLevel.Debug
                            confirmClear = false
                        },
                        AppAction(R.string.action_cancel) {
                            clickHaptic(view)
                            confirmClear = false
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    PageList(
        padding = padding,
        listState = rememberPageListState(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.logs_title),
                        style = MaterialTheme.typography.headlineLarge,
                    )
                    Text(
                        text = if (hiddenRows > 0) {
                            stringResource(R.string.logs_count_window, shown.size, hiddenRows)
                        } else {
                            pluralStringResource(R.plurals.logs_count, shown.size, shown.size)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(
                    enabled = shown.isNotEmpty(),
                    onClick = {
                        clickHaptic(view)
                        copyLogToClipboard(context, AppLog.asText(shown))
                    },
                ) {
                    Icon(
                        Icons.Rounded.ContentCopy,
                        contentDescription = stringResource(R.string.logs_copy),
                        modifier = Modifier.size(20.dp),
                    )
                }
                IconButton(
                    enabled = entries.isNotEmpty(),
                    onClick = {
                        clickHaptic(view)
                        confirmClear = true
                    },
                ) {
                    Icon(
                        Icons.Rounded.Delete,
                        contentDescription = stringResource(R.string.logs_clear),
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // A floor rather than a match: a warning is what makes someone open this tab, and the
                // reason for it is in the lines below it. Errors is that same floor under the name of the
                // thing people come here to find - one chip, not two, because an error is only the loudest
                // warning and a second chip at that level showed a subset of this one.
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    LogFilterChip(
                        label = R.string.logs_filter_all,
                        selected = filter.minLevel == AppLogLevel.Debug,
                    ) { minLevel = AppLogLevel.Debug }
                    LogFilterChip(
                        label = R.string.logs_filter_info,
                        selected = filter.minLevel == AppLogLevel.Info,
                    ) { minLevel = AppLogLevel.Info }
                    LogFilterChip(
                        label = R.string.logs_filter_error,
                        selected = filter.errorsOnly,
                    ) { minLevel = filter.withErrorsOnly(!filter.errorsOnly).minLevel }
                }
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text(stringResource(R.string.logs_search)) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = if (query.isEmpty()) {
                        null
                    } else {
                        {
                            IconButton(onClick = {
                                clickHaptic(view)
                                query = ""
                            }) {
                                Icon(Icons.Rounded.Close, contentDescription = null)
                            }
                        }
                    },
                )
            }
        }
        if (shown.isEmpty()) {
            item {
                EmptyLogsCard(
                    filtered = entries.isNotEmpty(),
                    // The same one tap the history's filtered card has, and the same reason: the body
                    // names the three controls that emptied the list, and a list of three things to go
                    // and undo by hand is a worse answer than a button that undoes all of them.
                    onClearFilters = {
                        minLevel = AppLogLevel.Debug
                        query = ""
                    },
                )
            }
        } else {
            // Newest first: the line someone is looking for is almost always the last thing that
            // happened, and a log that opens at the top of a scroll is a log nobody reads to the end.
            item { LogSectionLabel(stringResource(R.string.logs_newest_first)) }
            items(shown.asReversed()) { entry -> LogEntryRow(entry) }
        }
    }
}

/**
 * How many lines the tab keeps for the screen.
 *
 * The log itself holds more; what this bounds is what one filter pass and one list have to carry while
 * a run is printing. The count beside the title says when it is hiding some, so a missing line is
 * stated rather than silent.
 */
private const val MAX_LOG_ROWS = 1000

@Composable
private fun LogFilterChip(
    label: Int,
    selected: Boolean,
    onSelected: () -> Unit,
) {
    val view = LocalView.current
    FilterChip(
        selected = selected,
        onClick = {
            clickHaptic(view)
            onSelected()
        },
        label = { Text(stringResource(label)) },
    )
}

@Composable
private fun LogSectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 6.dp),
    )
}

/**
 * One line of the log: when, how loud, who - then what.
 *
 * Two rows rather than one, because a message is the thing being read and a tag is only how it is
 * found; side by side, the tag's width would decide how much of the message fits. Monospace for the
 * same reason a terminal uses it: a stack trace or a path lines up with the one above it.
 */
@Composable
private fun LogEntryRow(entry: AppLogEntry) {
    val color = logLevelColor(entry.level)
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = AppLogFormat.stamp(entry.atMillis),
                style = MaterialTheme.typography.labelSmall,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = entry.level.mark.toString(),
                style = MaterialTheme.typography.labelSmall,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = color,
            )
            Text(
                text = entry.tag,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
        }
        Text(
            text = entry.message,
            style = MaterialTheme.typography.bodySmall,
            fontFamily = FontFamily.Monospace,
            color = if (entry.level == AppLogLevel.Warn || entry.level == AppLogLevel.Error) {
                color
            } else {
                MaterialTheme.colorScheme.onSurface
            },
        )
    }
}

@Composable
private fun logLevelColor(level: AppLogLevel): Color = when (level) {
    AppLogLevel.Debug -> MaterialTheme.colorScheme.onSurfaceVariant
    AppLogLevel.Info -> MaterialTheme.colorScheme.primary
    AppLogLevel.Warn -> MaterialTheme.colorScheme.tertiary
    AppLogLevel.Error -> MaterialTheme.colorScheme.error
}

@Composable
private fun EmptyLogsCard(filtered: Boolean, onClearFilters: () -> Unit) {
    val view = LocalView.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(
                    if (filtered) R.string.logs_empty_filtered_title else R.string.logs_empty_title,
                ),
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = stringResource(
                    if (filtered) R.string.logs_empty_filtered_body else R.string.logs_empty_body,
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            // Only when there is a filter to clear: an unfiltered empty log has nothing to undo, and the
            // body above says what will fill it instead.
            if (filtered) {
                AppActionButton(
                    AppAction(
                        label = R.string.logs_filter_clear,
                        role = AppActionRole.Priority,
                    ) {
                        clickHaptic(view)
                        onClearFilters()
                    },
                )
            }
        }
    }
}

@Composable
private fun SettingsPage(
    padding: PaddingValues,
    device: DeviceSnapshot,
    accentColor: AccentColor,
    themeMode: AppThemeMode,
	disableKsuModules: Boolean,
    loadKernelSu: Boolean,
    kernelsuFlavor: KernelSuFlavor,
    shizukuMode: Boolean,
    payloadSources: List<PayloadSource>,
    bootRootMode: Boolean,
    rerootAtBoot: Boolean,
    universalBootRoot: Boolean,
    timerBootRoot: Boolean,
    dmcFix: Boolean,
    restartAfterRoot: Boolean,
    shizukuBootMode: Boolean,
    bootSettleSeconds: Int,
    bootGateSettleSeconds: Int,
    runLimits: RunLimitsSettings,
    exploitOverride: ExploitOverrideSettings,
    shizukuToken: String,
    partitionReadOnly: Boolean,
    screenOffDuringRun: Boolean,
    payloadMode: PayloadMode,
    batteryUnrestricted: Boolean,
    /**
     * Bumped by every return to the foreground, because installing a manager leaves this screen.
     *
     * The manager rows are read from the package list, and the way a manager gets installed is a
     * hand-off to another app's installer: the user comes back to a screen whose package walk was made
     * before the package existed. Keying the read on this is what makes the row say "installed" when it
     * is, instead of waiting for the app to be restarted or the flavour to be changed.
     */
    resumeTick: Int,
    onAccentColorChanged: (AccentColor) -> Unit,
    onThemeModeChanged: (AppThemeMode) -> Unit,
	onDisableKsuModulesChanged: (Boolean) -> Unit,
    onLoadKernelSuChanged: (Boolean) -> Unit,
    onRerootAtBootChanged: (Boolean) -> Unit,
    onDmcFixChanged: (Boolean) -> Unit,
    onManagerVersionChanged: (String) -> Unit,
    onShizukuModeChanged: (Boolean) -> Unit,
    onPayloadSourcesChanged: (List<PayloadSource>) -> Unit,
    onBootRootModeChanged: (Boolean) -> Unit,
    /**
     * Asks the shell to re-read all four root gates, for the one action that moves more than one of them:
     * reboot-and-unroot clears the payload, helper, chain, and timer gates together.
     */
    onRootGatesChanged: () -> Unit,
    onUniversalBootRootChanged: (Boolean) -> Unit,
    onTimerBootRootChanged: (Boolean) -> Unit,
    onRestartAfterRootChanged: (Boolean) -> Unit,
    onShizukuBootModeChanged: (Boolean) -> Unit,
    onBootSettleChanged: (Int) -> Unit,
    onBootGateSettleChanged: (Int) -> Unit,
    onRunLimitChanged: (RunLimit, Int) -> Unit,
    onExploitOverrideChanged: (ExploitOverrideSettings) -> Unit,
    onShizukuTokenChanged: (String) -> Unit,
    onPartitionReadOnlyChanged: (Boolean) -> Unit,
    onScreenOffDuringRunChanged: (Boolean) -> Unit,
    onPayloadModeChanged: (PayloadMode) -> Unit,
    onForgetCachedPayload: () -> Unit,
    onRequestNotificationPermission: () -> Unit,
    onRequestBatteryExemption: () -> Unit,
    /** True while an attempt to start Shizuku is in flight, which the rows report as a state. */
    shizukuStarting: Boolean,
    /** Runs Shizuku's starter through the root shell. One implementation, shared with Home. */
    startShizuku: () -> Unit,
    /** Asks for this app's Shizuku grant, and answers whether it landed. */
    requestShizukuPermission: suspend () -> Boolean,
    runPlan: () -> RunPlanDisplay,
    /** A card to open on, handed over by a screen that was told to open it, or null. */
    openTarget: String? = null,
    /** Called once the jump has been started, so nothing replays it. */
    onOpenTargetHandled: () -> Unit = {},
) {
    val context = LocalContext.current
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showManagerVersionDialog by remember { mutableStateOf(false) }
    var managerVersionDraft by remember { mutableStateOf("") }
    var showColorDialog by remember { mutableStateOf(false) }
    // What this app has left on the device, read once when the screen is opened rather than on every
    // pass: the residue changes during a run, not while a settings list is on screen, and the reading is
    // a stat per catalogued path plus two shell listings. Null is "not read yet" and is shown as such,
    // because a check that has not answered must not look like a check that found nothing.
    var residue by remember { mutableStateOf<ResidueSurvey?>(null) }
    var showResidueDialog by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        val survey = withContext(Dispatchers.IO) { StagedResidue.survey(context) }
        residue = survey
        // Filed where the reading can be copied out of, because the list is worth having outside the
        // app for exactly one reason: to compare it against what something else reports seeing. One
        // line per place with something in it - see [ResidueSurvey.logLines].
        survey.logLines(context).forEach { line -> AppLog.info(AppLogTags.STAGING, line) }
    }
    var showShizukuMissingDialog by remember { mutableStateOf(false) }
    // Read live, not once at composition: Shizuku hands out its binder asynchronously after the
    // service starts, so a snapshot taken while the screen is being built can say "not running" about
    // a service that is already up - which is how this row came to offer a start that had nothing to
    // do. The sticky listener below fires immediately with the current state and again whenever the
    // binder arrives or goes away, so the row follows the service instead of a frame in time.
    var shizukuAvailability by remember { mutableStateOf(ShizukuController.availability()) }
    DisposableEffect(Unit) {
        val received = Shizuku.OnBinderReceivedListener {
            shizukuAvailability = ShizukuController.availability()
        }
        val dead = Shizuku.OnBinderDeadListener {
            shizukuAvailability = ShizukuController.availability()
        }
        Shizuku.addBinderReceivedListenerSticky(received)
        Shizuku.addBinderDeadListener(dead)
        onDispose {
            Shizuku.removeBinderReceivedListener(received)
            Shizuku.removeBinderDeadListener(dead)
        }
    }
    // The third way the answer changes, and the only one Shizuku will not tell us about: a grant or a
    // revocation made in the Shizuku app itself, which sends this app no callback and does not kill the
    // binder. Reading the state again whenever this screen comes back is what keeps the rows below
    // describing the device rather than a snapshot from the last time the app was in front.
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                shizukuAvailability = ShizukuController.availability()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    var showPayloadSourcesSheet by remember { mutableStateOf(false) }
    var showLocalPayloadDialog by remember { mutableStateOf(false) }
    var showDfrInstall by remember { mutableStateOf(false) }
    var showRunPlanDialog by remember { mutableStateOf(false) }
    var localPayloadName by remember { mutableStateOf(LocalPayload.displayName(context)) }
    var languageMenuTop by remember { mutableStateOf(32.dp) }
    var colorMenuTop by remember { mutableStateOf(32.dp) }
    var bootSettleMenuTop by remember { mutableStateOf(32.dp) }
    var showBootSettleDialog by remember { mutableStateOf(false) }
    var showRunLimitsDialog by remember { mutableStateOf(false) }
    var bootGateSettleMenuTop by remember { mutableStateOf(32.dp) }
    var showBootGateSettleDialog by remember { mutableStateOf(false) }
    var showShizukuTokenDialog by remember { mutableStateOf(false) }
    var tokenDraft by remember { mutableStateOf("") }
    var showWirelessAdbDialog by remember { mutableStateOf(false) }
    var wirelessSnapshot by remember { mutableStateOf<WirelessAdbSnapshot?>(null) }
    var wirelessBusy by remember { mutableStateOf(false) }
    var payloadModeMenuTop by remember { mutableStateOf(32.dp) }
    var showPayloadModeDialog by remember { mutableStateOf(false) }
    val density = LocalDensity.current
    val currentLanguageTag = AppPreferences.languageTag(context)

    if (showShizukuMissingDialog) {
        AlertDialog(
            onDismissRequest = { showShizukuMissingDialog = false },
            icon = { Icon(Icons.Rounded.Info, contentDescription = null) },
            title = {
                DialogDimAmount(0.34f)
                Text(stringResource(R.string.shizuku_not_running_title))
            },
            text = { Text(stringResource(R.string.shizuku_not_running_body)) },
            confirmButton = {
                // The recommended answer is the one that fixes what the dialog is about - the run asked
                // for Shizuku and there is no manager to talk to - and getting it is not a deletion of
                // anything, so it is the filled one.
                AppDialogActions(
                    listOf(
                        AppAction(R.string.action_download_shizuku, AppActionRole.Priority) {
                            clickHaptic(view)
                            showShizukuMissingDialog = false
                            openShizukuManager(context)
                        },
                        AppAction(R.string.action_cancel) {
                            clickHaptic(view)
                            showShizukuMissingDialog = false
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    if (showRunPlanDialog) {
        RunPlanDialog(display = runPlan(), onDismiss = { showRunPlanDialog = false })
    }

    if (showRunLimitsDialog) {
        RunLimitsDialog(
            limits = runLimits,
            override = exploitOverride,
            onChanged = onRunLimitChanged,
            onOverrideChanged = onExploitOverrideChanged,
            // Put through the same callback the menu uses, once per ceiling: a reset is three ordinary
            // changes, and going around the path that persists and re-reads them would be a second way
            // for the stored values to be written. The override goes back with them: this dialog is one
            // screen of "how a run is paced", and a reset that left half of it where it was would be
            // the wrong half of a promise.
            onReset = {
                RunLimit.entries.forEach { limit ->
                    onRunLimitChanged(limit, RunLimits.defaultSeconds(limit))
                }
                onExploitOverrideChanged(ExploitOverride.defaults())
                Toast.makeText(
                    context,
                    context.getString(R.string.run_limits_reset_done),
                    Toast.LENGTH_SHORT,
                ).show()
            },
            onDismiss = { showRunLimitsDialog = false },
        )
    }

    if (showLocalPayloadDialog) {
        LocalPayloadDialog(
            initialName = localPayloadName,
            onDismiss = { showLocalPayloadDialog = false },
            onNameChanged = { name -> localPayloadName = name },
        )
    }

    if (showDfrInstall) {
        DfrInstallDialog(onDismiss = { showDfrInstall = false })
    }

    if (showLanguageDialog) {
        SideChoiceMenu(
            choices = languageOptions.map { stringResource(it.label) },
            selectedIndex = languageOptions.indexOfFirst { languageMatches(it, currentLanguageTag) }
                .coerceAtLeast(0),
            topOffset = languageMenuTop,
            onSelected = { index ->
                showLanguageDialog = false
                AppPreferences.setLanguage(context, languageOptions[index].tag)
            },
            onDismiss = { showLanguageDialog = false },
        )
    }

    if (showColorDialog) {
        val colors = AccentColor.entries
        SideChoiceMenu(
            choices = colors.map { accentLabel(it) },
            selectedIndex = colors.indexOf(accentColor),
            topOffset = colorMenuTop,
            onSelected = { index ->
                showColorDialog = false
                onAccentColorChanged(colors[index])
            },
            onDismiss = { showColorDialog = false },
        )
    }

    if (showResidueDialog) {
        StagedResidueDialog(
            initial = residue,
            onDismiss = { showResidueDialog = false },
            onRead = { report -> residue = report },
        )
    }

    if (showPayloadModeDialog) {
        SideChoiceMenu(
            // Online first, because it is the default and the one that follows the configured sources.
            choices = listOf(
                stringResource(R.string.settings_payload_mode_online),
                stringResource(R.string.settings_payload_mode_offline),
            ),
            selectedIndex = if (payloadMode == PayloadMode.Offline) 1 else 0,
            topOffset = payloadModeMenuTop,
            onSelected = { index ->
                showPayloadModeDialog = false
                onPayloadModeChanged(if (index == 1) PayloadMode.Offline else PayloadMode.Online)
            },
            onDismiss = { showPayloadModeDialog = false },
        )
    }

    if (showManagerVersionDialog) {
        // What this app offers when nothing is named: the KernelSU the payload for this device loads,
        // or the flavour's own release when no payload has declared one. Read here rather than passed
        // in, so the dialog cannot offer a version the row that opened it disagrees with.
        val offer = offeredManager(context, kernelsuFlavor)
        val offeredVersion = offer.version
        // What the phone is running, read when the dialog opens rather than passed in: this is the
        // version a manager has to match, and the picker beside it is where that gets acted on.
        var runningVersion by remember { mutableStateOf<String?>(null) }
        LaunchedEffect(kernelsuFlavor) {
            runningVersion = withContext(Dispatchers.IO) {
                KernelSuVersionProbe.read(context).daemon
            }
        }
        // Asked for while the dialog is open and forgotten with it, because a version list is about the
        // releases that exist right now: keeping one would offer a version the user has already seen.
        var available by remember { mutableStateOf<Result<List<String>>?>(null) }
        LaunchedEffect(kernelsuFlavor) {
            available = withContext(Dispatchers.IO) {
                KernelSuManager.availableVersions(kernelsuFlavor)
            }
        }
        // What a download would take now: the name in the field, or the offer above when it is empty.
        val selectedVersion = managerVersionDraft.trim().ifBlank { offeredVersion }
        val published = available
        AlertDialog(
            onDismissRequest = { showManagerVersionDialog = false },
            title = { Text(stringResource(R.string.settings_manager_dialog_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = stringResource(
                            R.string.settings_manager_dialog_help,
                            kernelsuFlavor.label,
                            offeredVersion,
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    // The row's flag, repeated where the choice is actually made: this is the one screen
                    // that can still install a release the phone has moved past, so it says so here
                    // rather than only on the row that opened it.
                    payloadDriftNotice(
                        payloadKernelReading(
                            declared = AppPreferences.payloadKernelSuVersion(context, kernelsuFlavor),
                            running = runningVersion,
                        ),
                    )?.let { notice ->
                        Text(
                            text = notice,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                    // The reading the picker exists for, next to the picker: it is the one version
                    // that is certainly right, and naming it is what turns "which do I install" into
                    // one tap. Offered only when it is not the version already offered, because that
                    // one is the row the list below leads with.
                    runningVersion?.let { running ->
                        if (running != offeredVersion) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = stringResource(
                                        R.string.settings_manager_running_version,
                                        kernelsuFlavor.label,
                                        running,
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f),
                                )
                                // A link rather than a filled answer: it sits in the row naming the
                                // running version, and the card's own answers are further down. Its label
                                // carries the version it would name, which is why the action takes
                                // arguments at all.
                                AppTextAction(
                                    AppAction(
                                        label = R.string.settings_manager_running_use,
                                        labelArgs = listOf(running),
                                    ) { managerVersionDraft = running },
                                )
                            }
                        }
                    }
                    Text(
                        stringResource(R.string.settings_manager_versions_heading),
                        style = MaterialTheme.typography.labelLarge,
                    )
                    when {
                        published == null -> Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            LoadingIndicator(modifier = Modifier.size(18.dp))
                            Text(
                                stringResource(R.string.settings_manager_versions_loading),
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }

                        published.isFailure -> Text(
                            // With the reason: "could not read" alone is the same sentence for a rate
                            // limit, a refused answer and a wrong URL, and they need different things
                            // from the person reading it.
                            stringResource(
                                R.string.settings_manager_versions_failed,
                                published.exceptionOrNull()?.message
                                    ?: published.exceptionOrNull()?.javaClass?.simpleName.orEmpty(),
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )

                        else -> {
                            // The app's own offer leads, and is listed even when the listing no longer
                            // carries it: it is the version this app installs when nothing is named, so
                            // it has to be selectable whether or not the network answered.
                            val versions = (
                                listOf(offeredVersion) +
                                    published.getOrDefault(emptyList())
                                ).distinct()
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = MANAGER_VERSION_LIST_MAX),
                            ) {
                                items(versions, key = { it }) { version ->
                                    ManagerVersionRow(
                                        version = version,
                                        isDefault = version == offeredVersion,
                                        selected = version == selectedVersion,
                                        onPick = {
                                            // Picking the offered version stores no name at all, which is
                                            // what "the offer" already means everywhere else - so a
                                            // payload that changes its KernelSU moves this with it rather
                                            // than pinning the number it happened to be at.
                                            managerVersionDraft = if (version == offeredVersion) {
                                                ""
                                            } else {
                                                version
                                            }
                                        },
                                    )
                                }
                            }
                        }
                    }
                    OutlinedTextField(
                        value = managerVersionDraft,
                        onValueChange = { managerVersionDraft = it },
                        label = { Text(stringResource(R.string.settings_manager_version_hint)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            // Save and Reset are both answers, so both are answers here: each one ends the dialog and
            // writes the preference, which is what separates an answer from the field's own controls -
            // the "use the running version" affordance in the body stays a text button where it is,
            // because it edits the draft and leaves the question open. Save leads because it is the
            // recommended one; Reset is named with the version it resets to, so it cannot be mistaken
            // for a second save.
            confirmButton = {
                AppDialogActions(
                    listOfNotNull(
                        AppAction(R.string.action_save, AppActionRole.Priority) {
                            showManagerVersionDialog = false
                            onManagerVersionChanged(managerVersionDraft)
                        },
                        AppAction(R.string.action_cancel) {
                            showManagerVersionDialog = false
                        },
                        if (managerVersionDraft.isNotBlank()) {
                            AppAction(
                                label = R.string.settings_manager_version_reset,
                                // Named with the version it resets to, which is the whole reason this
                                // answer is not a second, quieter "save".
                                labelArgs = listOf(offeredVersion),
                            ) {
                                showManagerVersionDialog = false
                                onManagerVersionChanged("")
                            }
                        } else {
                            null
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    if (showBootSettleDialog) {
        val settled = BootSettle.allowedSeconds
        SideChoiceMenu(
            choices = settled.map { BootSettle.label(it) },
            selectedIndex = settled.indexOf(bootSettleSeconds).coerceAtLeast(0),
            topOffset = bootSettleMenuTop,
            onSelected = { index ->
                showBootSettleDialog = false
                onBootSettleChanged(settled[index])
            },
            onDismiss = { showBootSettleDialog = false },
        )
    }

    if (showBootGateSettleDialog) {
        val settled = BootSettle.allowedSeconds
        SideChoiceMenu(
            choices = settled.map { BootSettle.label(it) },
            selectedIndex = settled.indexOf(bootGateSettleSeconds).coerceAtLeast(0),
            topOffset = bootGateSettleMenuTop,
            onSelected = { index ->
                showBootGateSettleDialog = false
                onBootGateSettleChanged(settled[index])
            },
            onDismiss = { showBootGateSettleDialog = false },
        )
    }

    if (showShizukuTokenDialog) {
        AlertDialog(
            onDismissRequest = { showShizukuTokenDialog = false },
            title = { Text(stringResource(R.string.shizuku_token_dialog_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = stringResource(R.string.shizuku_token_dialog_help),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    OutlinedTextField(
                        value = tokenDraft,
                        onValueChange = { tokenDraft = it },
                        label = { Text(stringResource(R.string.shizuku_token_dialog_label)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            // Save leads, Cancel follows, and Delete ends the row in the error colours: all three end
            // the dialog and write something, so all three are answers - and the one that throws away a
            // stored credential is the one that must not be the loud one.
            confirmButton = {
                AppDialogActions(
                    listOfNotNull(
                        AppAction(R.string.action_save, AppActionRole.Priority) {
                            showShizukuTokenDialog = false
                            onShizukuTokenChanged(tokenDraft)
                        },
                        AppAction(R.string.action_cancel) {
                            showShizukuTokenDialog = false
                        },
                        if (shizukuToken.isNotBlank()) {
                            AppAction(R.string.history_delete, AppActionRole.Destructive) {
                                showShizukuTokenDialog = false
                                onShizukuTokenChanged("")
                            }
                        } else {
                            null
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    // The payload-sources editor takes this page over rather than opening a dialog or a bottom sheet.
    // Both of those are a second window, and typing into this form tore that window down and rebuilt
    // it, which closed the keyboard after every character; as content in this window there is nothing
    // to tear down. The list below is skipped while it is open, so its scroll state is remembered out
    // here, where it survives the editor.
    val settingsList = rememberLazyListState()
    // Where a jump is headed: the link the run screen handed in, or one from this page's own repair
    // section. One state for both, because to the list they are the same jump.
    var jumpTarget by remember { mutableStateOf<String?>(null) }
    var cardHighlighted by remember { mutableStateOf(false) }
    // How tall a pinned heading is, measured as one is laid out rather than assumed from the theme: a jump
    // has to leave that much room above the card it lands on, or the card arrives behind the heading the
    // jump itself pinned - the one place on the page where a card cannot be read. Read here and passed into
    // the jump, because the page cannot know the type scale, and the heading cannot know who is asking.
    var pinnedHeadingHeight by remember { mutableStateOf(0) }
    // Which sections the user has collapsed, read from the store this page writes to. Seeded from it rather
    // than kept beside it: leaving the tab and coming back rebuilds this composable, and what the sections
    // were is the one thing about the page that has to survive that. The collapsed set is the one stored, so
    // an empty preference is the whole page open - which is what a section list has to start as.
    var closedSections by remember { mutableStateOf(AppPreferences.closedSettingsSections(context)) }
    val openSections = SettingsSection.open(closedSections)
    // Which card each heading belongs to, recomputed when what is open changes: a heading only knows where its
    // own corners go by looking at its neighbours, so the list cannot be laid out one row at a time.
    val indexRows = remember(openSections) { SettingsSection.indexRows(openSections) }
    /** Opens or closes one section, and stores it so the page comes back the way it was left. */
    val setSectionOpen: (SettingsSection, Boolean) -> Unit = { section, open ->
        val next = if (open) closedSections - section else closedSections + section
        if (next != closedSections) {
            closedSections = next
            AppPreferences.setClosedSettingsSections(context, next)
        }
    }
    val toggleSection: (SettingsSection) -> Unit = { section ->
        setSectionOpen(section, section !in openSections)
    }
    LaunchedEffect(openTarget) {
        if (openTarget != null) {
            jumpTarget = openTarget
            onOpenTargetHandled()
        }
    }
    LaunchedEffect(jumpTarget) {
        val wanted = jumpTarget ?: return@LaunchedEffect
        // The card this jump is for has to exist before the search below can find it, and a closed section
        // has no rows at all - so its section is opened first. Opening it is not a side effect of the jump
        // either: the card was asked for, and a card inside a closed section is a card that cannot be shown.
        SettingsSection.holding(wanted)?.let { holder ->
            if (holder in closedSections) {
                val rowsBefore = settingsList.layoutInfo.totalItemsCount
                setSectionOpen(holder, true)
                // Waiting for the rows rather than for a frame: the search asks the list what it has, and a
                // list that has not been rebuilt yet answers "not here" for a card that is about to be
                // there. Bounded, because a jump that never lands should not hold the highlight open.
                withTimeoutOrNull(JUMP_OPEN_WAIT_MILLIS) {
                    snapshotFlow { settingsList.layoutInfo.totalItemsCount }
                        .first { it > rowsBefore }
                }
            }
        }
        jumpToSettingCard(settingsList, wanted, pinnedHeadingHeight)
        cardHighlighted = true
        delay(SETTINGS_HIGHLIGHT_MILLIS)
        cardHighlighted = false
        jumpTarget = null
    }
    if (showPayloadSourcesSheet) {
        PayloadSourcesEditor(
            padding = padding,
            device = device,
            initialSources = payloadSources,
            onDismiss = { showPayloadSourcesSheet = false },
            onSave = { sources ->
                showPayloadSourcesSheet = false
                onPayloadSourcesChanged(sources)
            },
        )
        return
    }

    PageList(
        padding = padding,
        listState = settingsList,
        // No top room: a sticky heading is placed at the top of the padded area, so padding there is a band
        // above the pinned card that the rows below it scroll through on their way past. The title's own top
        // padding carries the space instead, where it scrolls away with the title.
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 20.dp),
        // The seam between two rows of the same card, rather than the gap between two cards: consecutive
        // headings are one card of flush rows, so what the page's own arrangement has to be is the seam. Every
        // gap that used to come from here is paid by the item that wants it, which is what keeps the index
        // dense while an open section keeps its room.
        verticalArrangement = Arrangement.spacedBy(SETTINGS_CARD_SEAM),
    ) {
        item {
            // The page's top space is the title's own, and the list is given none - see [SETTINGS_TOP_SPACE],
            // which is the one number here that is about the sticky heading rather than about spacing.
            Column(modifier = Modifier.padding(top = SETTINGS_TOP_SPACE, bottom = 18.dp)) {
                Text(stringResource(R.string.settings), style = MaterialTheme.typography.headlineLarge)
                AppVersionText(
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        settingsSectionHeading(
            SettingsSection.Appearance,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )
        if (SettingsSection.Appearance in openSections) item {
            SettingsSectionBody {
                ThemeModeSelector(themeMode, onThemeModeChanged)
            }
        }
        if (SettingsSection.Appearance in openSections) item {
            SettingsSectionBody {
                SettingsCard(
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        colorMenuTop = with(density) { coordinates.positionInWindow().y.toDp() }
                    },
                    icon = Icons.Rounded.Palette,
                    title = stringResource(R.string.material_color),
                    description = stringResource(R.string.material_color_description),
                    value = accentLabel(accentColor),
                    position = SettingsCardPosition.Top,
                    onClick = {
                        clickHaptic(view)
                        showColorDialog = true
                    },
                )
                SettingsCard(
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        languageMenuTop = with(density) { coordinates.positionInWindow().y.toDp() }
                    },
                    icon = Icons.Rounded.Language,
                    title = stringResource(R.string.language),
                    description = stringResource(R.string.language_description),
                    value = languageLabel(currentLanguageTag),
                    position = SettingsCardPosition.Bottom,
                    onClick = {
                        clickHaptic(view)
                        showLanguageDialog = true
                    },
                )
            }
        }

        settingsSectionHeading(
            SettingsSection.Payloads,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )
        if (SettingsSection.Payloads in openSections) item {
            SettingsSectionBody {
                SettingsCard(
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        payloadModeMenuTop = with(density) { coordinates.positionInWindow().y.toDp() }
                    },
                    // A cloud rather than the crossed-out one it had: this row is about *where* a payload
                    // comes from, and its value already says which of the two it is - so the crossed-out
                    // cloud said "offline" on a row whose value often reads "Online".
                    icon = Icons.Rounded.Cloud,
                    title = stringResource(R.string.settings_payload_mode),
                    description = stringResource(
                        if (payloadMode == PayloadMode.Offline) {
                            R.string.settings_payload_mode_summary_offline
                        } else {
                            R.string.settings_payload_mode_summary_online
                        },
                    ),
                    value = stringResource(
                        if (payloadMode == PayloadMode.Offline) {
                            R.string.settings_payload_mode_offline
                        } else {
                            R.string.settings_payload_mode_online
                        },
                    ),
                    position = SettingsCardPosition.Top,
                    onClick = {
                        clickHaptic(view)
                        showPayloadModeDialog = true
                    },
                )
                // Read when the section is opened rather than on every recomposition: it is a file
                // read, and what it describes changes only when a run finishes.
                var cached by remember { mutableStateOf<CachedPayload?>(null) }
                var showCachedDialog by remember { mutableStateOf(false) }
                LaunchedEffect(Unit) {
                    cached = withContext(Dispatchers.IO) { KnownGoodPayloadStore.describe(context) }
                }
                SettingsCard(
                    // The arrow-into-a-box is the "downloaded and kept" mark, which is what this row is;
                    // the crossed-out cloud only said "not in the cloud", which is not the interesting
                    // half and is also true of every payload on the device.
                    icon = Icons.Rounded.DownloadForOffline,
                    title = stringResource(R.string.settings_cached_payload),
                    description = stringResource(R.string.settings_cached_payload_summary),
                    // The profile's *name*, not its id. An id like
                    // "galaxy-s25-series-2026-06-07" is an identifier - it has no spaces to wrap at,
                    // so it took both lines the value is allowed and left the description a column
                    // two words wide. The name says which device this is cached for, and the id is
                    // still stated in full in the dialog, which is where a precise string belongs.
                    value = cached?.displayName?.takeIf { it.isNotBlank() }
                        ?: cached?.profileId
                        ?: stringResource(R.string.settings_cached_payload_none),
                    position = SettingsCardPosition.Middle,
                    onClick = {
                        clickHaptic(view)
                        showCachedDialog = true
                    },
                )
                if (showCachedDialog) {
                    CachedPayloadDialog(
                        cached = cached,
                        onForget = {
                            showCachedDialog = false
                            cached = null
                            onForgetCachedPayload()
                        },
                        onDismiss = { showCachedDialog = false },
                    )
                }
                SettingsCard(
                    // A tree of catalogs. A chain link said "linking", which is the pairing row's meaning
                    // three sections down, and this row is a list of repositories payloads are read from.
                    icon = Icons.Rounded.AccountTree,
                    title = stringResource(R.string.payload_sources),
                    description = stringResource(R.string.payload_sources_description),
                    // Flat on top: this card sits between two others in the payloads group, and a
                    // second group top there drew it as the start of another list.
                    position = SettingsCardPosition.Middle,
                    onClick = {
                        clickHaptic(view)
                        showPayloadSourcesSheet = true
                    },
                )
                SettingsCard(
                    icon = Icons.Rounded.UploadFile,
                    title = stringResource(R.string.local_payload),
                    description = stringResource(
                        if (localPayloadName == null) {
                            R.string.local_payload_description
                        } else {
                            R.string.local_payload_description_set
                        },
                    ),
                    value = localPayloadName ?: stringResource(R.string.local_payload_none),
                    position = SettingsCardPosition.Bottom,
                    onClick = {
                        clickHaptic(view)
                        showLocalPayloadDialog = true
                    },
                )
            }
        }

        settingsSectionHeading(
            SettingsSection.Run,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )

        // Keyed by the card something else in the app may ask for: the run screen's read-only failure
        // names this setting and hands its key over, and a key is what lets the page find the row without
        // an index that a new card above it would silently invalidate.
        if (SettingsSection.Run in openSections) item(key = SettingsTarget.PartitionReadOnly) {
            SettingsSectionBody {
                SettingsSwitchCard(
                    // Security, which is what the row is about: the module set is the one thing about a
                    // load that can be moved aside, and the card says so rather than wearing the kernel
                    // chip the KernelSU row below already has.
                    icon = Icons.Rounded.Security,
                    title = stringResource(R.string.disable_ksu_modules),
                    // Moving the modules aside is something a run does *around the load*, so with no
                    // load there is nothing for them to sit out and the setting would quietly do
                    // nothing. Said here rather than left to be discovered.
                    description = stringResource(
                        if (loadKernelSu) {
                            R.string.disable_ksu_modules_description
                        } else {
                            R.string.disable_ksu_modules_needs_load
                        },
                    ),
                    checked = disableKsuModules,
                    position = SettingsCardPosition.Top,
                    enabled = loadKernelSu,
                    onCheckedChange = {
                        clickHaptic(view)
                        onDisableKsuModulesChanged(it)
                    },
                )
                // Outlined, not marked in some other way, because what a jump has to answer is "which
                // of these rows is it" - and the outline sits exactly on the card's own edge, at its own
                // corner radius, so it reads as the row being pointed at rather than as a new control.
                //
                // Drawn rather than added as a border modifier: a border is laid out with the content it
                // wraps, so a transparent one held open for the outline to appear in would leave this row
                // a few pixels narrower than the two cards stacked with it, on every frame. This changes
                // nothing but the pixels.
                val highlightColor = MaterialTheme.colorScheme.primary
                Box(
                    modifier = Modifier.drawWithContent {
                        drawContent()
                        if (cardHighlighted) {
                            drawOutline(
                                outline = settingsCardRestingShape(SettingsCardPosition.Middle)
                                    .createOutline(size, layoutDirection, this),
                                color = highlightColor,
                                style = Stroke(width = SETTINGS_HIGHLIGHT_WIDTH.toPx()),
                            )
                        }
                    },
                ) {
                    SettingsSwitchCard(
                        icon = Icons.Rounded.Lock,
                        title = stringResource(R.string.partition_read_only),
                        description = stringResource(R.string.partition_read_only_description),
                        checked = partitionReadOnly,
                        position = SettingsCardPosition.Middle,
                        onCheckedChange = {
                            clickHaptic(view)
                            onPartitionReadOnlyChanged(it)
                        },
                    )
                }
                SettingsSwitchCard(
                    // A moon, which is what the row is about rather than a picture of the setting: the
                    // screen is out for the run and the result arrives somewhere else.
                    icon = Icons.Rounded.DarkMode,
                    title = stringResource(R.string.settings_screen_off_during_run),
                    description = stringResource(R.string.settings_screen_off_during_run_summary),
                    checked = screenOffDuringRun,
                    position = SettingsCardPosition.Middle,
                    onCheckedChange = {
                        clickHaptic(view)
                        onScreenOffDuringRunChanged(it)
                    },
                )
                SettingsCard(
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        bootSettleMenuTop = with(density) { coordinates.positionInWindow().y.toDp() }
                    },
                    icon = Icons.Rounded.HourglassEmpty,
                    title = stringResource(R.string.settings_boot_settle),
                    description = stringResource(R.string.settings_boot_settle_summary),
                    value = BootSettle.label(bootSettleSeconds),
                    position = SettingsCardPosition.Middle,
                    onClick = {
                        clickHaptic(view)
                        showBootSettleDialog = true
                    },
                )
                SettingsCard(
                    icon = Icons.Rounded.Timer,
                    title = stringResource(R.string.settings_run_limits),
                    description = stringResource(R.string.settings_run_limits_summary),
                    // No value. Three ceilings listed as numbers beside a row are three numbers to
                    // read on every pass through Settings, and they answer a question the dialog
                    // answers properly - which ceiling is which, and what it decides. The row's job
                    // is to say the settings exist and to open them, and the run plan states the
                    // ceilings that are actually in force where a run is about to be started.
                    position = SettingsCardPosition.Middle,
                    onClick = {
                        clickHaptic(view)
                        showRunLimitsDialog = true
                    },
                )
                SettingsCard(
                    icon = Icons.Rounded.Schedule,
                    title = stringResource(R.string.run_plan),
                    description = stringResource(R.string.run_plan_description),
                    value = "",
                    position = SettingsCardPosition.Bottom,
                    onClick = {
                        clickHaptic(view)
                        showRunPlanDialog = true
                    },
                )
            }
        }
        settingsSectionHeading(
            SettingsSection.Shizuku,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )
        if (SettingsSection.Shizuku in openSections) item {
            SettingsSectionBody {
                SettingsSwitchCard(
                    // The transport a run is handed to, which is why it sits with the other two
                    // Shizuku decisions rather than under appearance.
                    // A shell, matching the section heading and the app this row is about. It wore the
                    // shield-with-a-tick, which is the Manager row's mark - the app that owns root - and
                    // read as a second root row sitting in the Shizuku section.
                    icon = Icons.Rounded.Terminal,
                    title = stringResource(R.string.shizuku_mode),
                    // The preference is the user's intent and is left alone when Shizuku cannot honour
                    // it; what changes here is that the row stops describing an unusable preference as
                    // if it were working. Read live, so a permission revoked in the Shizuku app - which
                    // this app gets no callback for - shows up here rather than at the next run.
                    description = stringResource(
                        when {
                            !shizukuMode -> R.string.shizuku_mode_description
                            shizukuAvailability == ShizukuAvailability.WithoutPermission ->
                                R.string.shizuku_mode_without_permission
                            shizukuAvailability == ShizukuAvailability.NotRunning ->
                                R.string.shizuku_mode_not_running
                            else -> R.string.shizuku_mode_description
                        },
                    ),
                    checked = shizukuMode,
                    position = SettingsCardPosition.Top,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        if (!enabled) {
                            onShizukuModeChanged(false)
                        } else {
                            // Read at the moment of the tap, not from what was drawn: between the two
                            // the user may have just come back from the Shizuku app.
                            when (shizukuModeEnableRoute(ShizukuController.availability())) {
                                ShizukuModeEnable.Enable -> onShizukuModeChanged(true)
                                ShizukuModeEnable.RequestPermission -> scope.launch {
                                    // Stored only once the grant lands. Turning the preference on first
                                    // and asking afterwards leaves the app preferring a transport it is
                                    // not allowed to use - and leaves this switch saying it is.
                                    if (requestShizukuPermission()) {
                                        onShizukuModeChanged(true)
                                    }
                                    shizukuAvailability = ShizukuController.availability()
                                }
                                ShizukuModeEnable.ExplainMissing -> showShizukuMissingDialog = true
                            }
                        }
                    },
                )
                // The row says which state Shizuku is in and offers the one action that is still
                // useful, because a card whose title is a command has to be a command that will do
                // something: start it when it is not running, ask for the grant when it is running
                // without one, and nothing at all when it is running and allowed - where a start
                // attempt would only report, in a dialog, what this row should have said on the
                // screen.
                SettingsCard(
                    icon = Icons.Rounded.PowerSettingsNew,
                    title = stringResource(
                        when (shizukuAvailability) {
                            ShizukuAvailability.NotRunning -> R.string.settings_shizuku_start
                            ShizukuAvailability.WithoutPermission -> R.string.settings_shizuku_allow
                            ShizukuAvailability.Ready -> R.string.settings_shizuku_running
                        },
                    ),
                    description = stringResource(
                        when (shizukuAvailability) {
                            ShizukuAvailability.NotRunning -> R.string.settings_shizuku_start_summary
                            ShizukuAvailability.WithoutPermission -> R.string.settings_shizuku_allow_summary
                            ShizukuAvailability.Ready -> R.string.settings_shizuku_running_summary
                        },
                    ),
                    value = when {
                        shizukuStarting -> stringResource(R.string.status_shizuku_starting)
                        shizukuAvailability == ShizukuAvailability.Ready ->
                            stringResource(R.string.settings_shizuku_state_running)
                        shizukuAvailability == ShizukuAvailability.WithoutPermission ->
                            stringResource(R.string.settings_shizuku_state_needs_permission)
                        else -> ""
                    },
                    position = SettingsCardPosition.Middle,
                    enabled = shizukuAvailability != ShizukuAvailability.Ready,
                    onClick = {
                        // Asked again here rather than trusting what was drawn: permission can be
                        // granted from the Shizuku app while this screen sits in the background, and
                        // Shizuku offers no callback for a grant this app did not request.
                        shizukuAvailability = ShizukuController.availability()
                        when (shizukuAvailability) {
                            ShizukuAvailability.NotRunning -> startShizuku()
                            ShizukuAvailability.WithoutPermission -> scope.launch {
                                requestShizukuPermission()
                                shizukuAvailability = ShizukuController.availability()
                            }
                            ShizukuAvailability.Ready -> Unit
                        }
                    },
                )
                SettingsCard(                        // A key, because the row is a credential and not a lock: an unlocked padlock said
                    // "this is open", where the value is a token the user pastes in.
                    icon = Icons.Rounded.Key,
                    title = stringResource(R.string.settings_shizuku_token),
                    description = stringResource(R.string.settings_shizuku_token_summary),
                    value = if (shizukuToken.isBlank()) {
                        stringResource(R.string.settings_shizuku_token_value_unset)
                    } else {
                        stringResource(R.string.settings_shizuku_token_value_set)
                    },
                    position = SettingsCardPosition.Middle,
                    onClick = {
                        clickHaptic(view)
                        tokenDraft = shizukuToken
                        showShizukuTokenDialog = true
                    },
                )
                SettingsSwitchCard(
                    icon = Icons.Rounded.Bolt,
                    title = stringResource(R.string.settings_shizuku_boot),
                    description = stringResource(R.string.settings_shizuku_boot_summary),
                    checked = shizukuBootMode,
                    position = SettingsCardPosition.Bottom,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        if (enabled) onRequestNotificationPermission()
                        onShizukuBootModeChanged(enabled)
                        // The setting is only worth having if it works on this device, so switching
                        // it on proves it there and then instead of at the next reboot.
                        if (enabled) startShizuku()
                    },
                )
            }
        }

        settingsSectionHeading(
            SettingsSection.WirelessAdb,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )
        if (SettingsSection.WirelessAdb in openSections) item {
            SettingsSectionBody {
                // Read when the screen is built rather than on every recomposition: it is a file read
                // plus a settings lookup, and what it describes changes only when something is done
                // to it.
                LaunchedEffect(Unit) {
                    wirelessSnapshot = WirelessAdbDiagnostics.passiveSnapshot(context)
                }
                val snapshot = wirelessSnapshot
                SettingsCard(
                    icon = Icons.Rounded.Link,
                    title = stringResource(R.string.settings_wireless_adb),
                    description = stringResource(R.string.settings_wireless_adb_summary),
                    value = if (snapshot == null) {
                        ""
                    } else {
                        wirelessAdbStateLabel(snapshot.authState)
                    },
                    position = SettingsCardPosition.GroupedSingle,
                    onClick = {
                        clickHaptic(view)
                        wirelessSnapshot = WirelessAdbDiagnostics.passiveSnapshot(context)
                        showWirelessAdbDialog = true
                    },
                )
                if (showWirelessAdbDialog) {
                    WirelessAdbDialog(
                        snapshot = wirelessSnapshot,
                        busy = wirelessBusy,
                        writeSecureSettingsMissing = !PermissionGrant.hasPermission(context),
                        onGrantPermission = {
                            wirelessBusy = true
                            scope.launch {
                                val outcome = PermissionGrant.writeSecureSettings(context)
                                // Re-read rather than assume: the transport that worked is worth naming,
                                // and a grant that did not take has to leave the screen saying so.
                                wirelessSnapshot = WirelessAdbDiagnostics.passiveSnapshot(context)
                                wirelessBusy = false
                                Toast.makeText(
                                    context,
                                    outcome.message(context),
                                    Toast.LENGTH_LONG,
                                ).show()
                            }
                        },
                        onPair = { forceRepair ->
                            // The code field lives in a notification, so pairing is started by an
                            // activity that asks for the permission first and clears a stale pairing
                            // when asked for a fresh one.
                            context.startActivity(
                                AdbPairingSetupActivity.pairingIntent(context, forceRepair),
                            )
                            showWirelessAdbDialog = false
                        },
                        onOpenDeveloperOptions = {
                            // Closed first: the screen this opens is where the user has to be next, and
                            // a dialog left behind it would be in the way on the way back.
                            showWirelessAdbDialog = false
                            if (!DeveloperOptions.open(context)) {
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.developer_options_unavailable),
                                    Toast.LENGTH_LONG,
                                ).show()
                            }
                        },
                        onTest = {
                            wirelessBusy = true
                            scope.launch {
                                wirelessSnapshot = WirelessAdbDiagnostics.testConnection(context)
                                wirelessBusy = false
                            }
                        },
                        onForget = {
                            AdbCredentialStore.forgetLocalCredential(context)
                            wirelessSnapshot = WirelessAdbDiagnostics.passiveSnapshot(context)
                        },
                        onDismiss = { showWirelessAdbDialog = false },
                    )
                }
            }
        }

        settingsSectionHeading(
            SettingsSection.Root,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )
        if (SettingsSection.Root in openSections) item {
            SettingsSectionBody {
                // The flavour is first because everything below it is about this flavour's module:
                // which daemon a run stages, which manager opens afterwards, and which module root
                // on boot puts back.
                //
                // A readout and not a picker. It is the flavour of the payload this device resolves to,
                // written by [rememberResolvedPayload] whenever a payload becomes the one a run would
                // use - so it cannot disagree with the kernel that is about to be loaded, which is the
                // state a separate switch used to be able to reach: official KernelSU's manager offered
                // for a KernelSU-Next kernel. The override is the payload sheet, where the rows say
                // which KernelSU each candidate stages.
                // Re-read when the flavour changes, because the marker below is exactly the state a
                // change produces.
                val loadedFlavor = remember(kernelsuFlavor) { AppPreferences.loadedFlavor(context) }
                SettingsCard(
                    icon = Icons.Rounded.Security,
                    title = stringResource(R.string.settings_ksu_flavor),
                    description = stringResource(R.string.settings_ksu_flavor_from_payload),
                    // The flavour sits in the band every other row puts its setting in, so it lands on
                    // their centre line instead of riding up beside the title. That band is measured
                    // before the text column next to it, which is why these two descriptions are one
                    // line long: anything longer wraps into a second line at half the card's width, and
                    // reads as a row that overflowed rather than one that fits.
                    value = kernelsuFlavor.label,
                    // The pending marker is the only warning this screen can give: the two flavours
                    // cannot both be in the kernel, so a payload that differs from what this boot
                    // loaded only takes effect after a restart. It says which flavour this boot is
                    // holding, because "after a restart" on its own leaves the reason to be guessed.
                    notice = loadedFlavor
                        ?.takeIf { it != kernelsuFlavor }
                        ?.let { stringResource(R.string.settings_ksu_flavor_pending, it.label) },
                    position = SettingsCardPosition.Top,
                    // It is a readout, so it takes no tap. The only thing one could do here is open the
                    // sheet where a payload is picked, and that is a choice about the *next* run: it is
                    // made where that run is started rather than under the value it would change.
                )
                // The other half of what the flavour decides, next to it because it is the same subject:
                // which daemon the next boot's late-load will find. That file is *consumed* by every run -
                // a payload's late-load and the system-uid helper's both rename it away - so a phone that
                // has just run something has nothing armed until the next thing holding root writes it
                // back, and the reboot that follows is the boot this row is about. Read through a shell
                // and off the main thread, on the same terms as the readings card above.
                var daemonStage by remember { mutableStateOf<DfrStageReading?>(null) }
                LaunchedEffect(kernelsuFlavor, resumeTick) {
                    daemonStage = withContext(Dispatchers.IO) { DfrInstall.readDaemonStage(context) }
                }
                SettingsCard(
                    icon = Icons.Rounded.Autorenew,
                    title = stringResource(R.string.settings_dfr_stage),
                    description = stringResource(R.string.settings_dfr_stage_summary),
                    value = daemonStage?.let { stringResource(it.label) }
                        ?: stringResource(R.string.settings_dfr_stage_reading),
                    // The reason it is not armed, in the one shape this screen has for a line of state
                    // rather than a paragraph. Armed is the quiet answer and adds nothing.
                    notice = daemonStage
                        ?.takeIf { it != DfrStageReading.Armed }
                        ?.let { stringResource(it.detail) },
                    position = SettingsCardPosition.Middle,
                    // A readout, like the flavour above it: what writes this file is a run, and a row here
                    // that armed it would be a second place for that write to happen - one that no run's
                    // own transport is holding.
                )
                // The version this app offers, which is the KernelSU the payload for this device loads
                // when the user has named nothing - so a manager installed from this row is the one
                // built against the daemon the next run stages.
                val managerOffer = offeredManager(context, kernelsuFlavor)
                val offeredManagerVersion = managerOffer.version
                // Re-read on the way back from anywhere, because the usual way a manager arrives is
                // another app's installer - see [resumeTick].
                val installedManager = remember(kernelsuFlavor, offeredManagerVersion, resumeTick) {
                    KernelSuManager.installedFor(context, kernelsuFlavor)
                }
                // Read here, where the rows that say what it means are, and off the main thread: the
                // read is a root shell, which on a device that has not answered its grant prompt is a
                // wait rather than a failure - and a settings list is not worth a frozen frame.
                var runningKernelSu by remember { mutableStateOf<KernelSuVersionReading?>(null) }
                LaunchedEffect(kernelsuFlavor) {
                    runningKernelSu = withContext(Dispatchers.IO) {
                        KernelSuVersionProbe.read(context)
                    }
                }
                val managerVersion = installedManager?.versionName
                // The pair, from the two readings the comparison itself uses, so what this card prints
                // and what it claims cannot come apart.
                val versionPair = remember(managerVersion, runningKernelSu) {
                    versionPairDisplay(managerVersion, runningKernelSu?.daemon)
                }
                // The KernelSU the resolved payload declares, against the one this boot is running.
                // The offer below takes its number from the payload, which is right for the *next* run
                // - so where the phone has already moved past it, the row has to say so rather than
                // present a release that mismatches the boot the moment it is installed.
                val payloadKernel = payloadKernelReading(
                    declared = AppPreferences.payloadKernelSuVersion(context, kernelsuFlavor),
                    running = runningKernelSu?.daemon,
                )
                SettingsCard(
                    icon = Icons.Rounded.VerifiedUser,
                    title = stringResource(R.string.settings_manager),
                    // The version is the row's own value, so the description does not repeat it - it
                    // says what that number is. The one thing it adds is the name of a manager whose own
                    // name is not this flavour's: a spoofed build rewrites its package to words that
                    // change on every release, and its label is then the only thing on the phone that
                    // says which manager this is. Showing it where it says nothing would be the same
                    // duplication the version used to be.
                    description = when {
                        installedManager == null ->
                            stringResource(R.string.settings_manager_summary, offeredManagerVersion)
                        managerNameWorthShowing(installedManager, kernelsuFlavor) ->
                            stringResource(R.string.settings_manager_summary_named, installedManager.label)
                        // The value band is empty here, so the description cannot be one that promises a
                        // number is on the row - which is the state a package that would not answer for
                        // its own version leaves: installed, and unreadable about it.
                        managerVersion == null ->
                            stringResource(R.string.settings_manager_summary_unreadable)
                        else -> stringResource(R.string.settings_manager_summary_installed)
                    },
                    // What is on the phone, not what the app would install: the offered version is
                    // the row below this one, and the two were the same number in the same place
                    // until a manager from another line could be installed without the app noticing.
                    // Nothing installed is nothing to show - filling the band with the offered version
                    // put a number on this row that the phone did not have, and put it there twice with
                    // the description above it.
                    value = managerRowValue(installedManager),
                    position = SettingsCardPosition.Middle,
                    // Opens whatever manager is on the phone, of whatever version; the download is
                    // only offered when there is none. Nothing here rejects a version the user
                    // installed themselves, which is the point of not pinning this.
                    onClick = {
                        clickHaptic(view)
                        KernelSuManager.open(context, kernelsuFlavor) { message ->
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                        }
                    },
                )
                // The pair as two readings rather than as a sentence. A mismatch is the one thing this
                // screen could never see: any manager talks to the loaded module over KernelSU's
                // socket, so a manager from one line against a kernel from another installs and runs
                // exactly like a matching one. Both numbers are printed for that reason - and the
                // reading that could not be made is printed as the absence it is, instead of leaving a
                // row that looks like a comparison nobody made.
                SettingsReadingsCard(
                    icon = Icons.Rounded.Difference,
                    title = stringResource(R.string.settings_versions),
                    description = stringResource(
                        if (versionPair.mismatched) {
                            R.string.settings_versions_summary_mismatch
                        } else {
                            R.string.settings_versions_summary
                        },
                    ),
                    readings = listOf(
                        SettingsReading(
                            label = stringResource(R.string.settings_versions_manager),
                            value = versionPair.manager
                                ?: stringResource(R.string.settings_versions_absent),
                            // The mark goes on the manager, which is the reading the action below
                            // replaces: the running KernelSU is the one of the two that is not a
                            // choice, and a mark on both would say nothing about which one to act on.
                            mark = if (versionPair.mismatched) {
                                stringResource(R.string.settings_versions_mismatch_mark)
                            } else {
                                null
                            },
                        ),
                        SettingsReading(
                            label = stringResource(R.string.settings_versions_kernel),
                            value = versionPair.kernel
                                ?: stringResource(R.string.settings_versions_unread),
                        ),
                    ),
                    // The fix, under the reading that is marked: the one version that is certainly
                    // right is the one the kernel is already running. It also becomes the offered
                    // version, because "install this" is a statement about which one is wanted - so
                    // the app's own default stops disagreeing with the phone the moment it is asked.
                    action = managerMismatchTarget(versionPair.state, runningKernelSu?.daemon)?.let { target ->
                        AppAction(
                            label = R.string.settings_manager_install_running,
                            labelArgs = listOf(target),
                        ) {
                            clickHaptic(view)
                            onManagerVersionChanged(target)
                            KernelSuManager.downloadVersion(
                                context = context,
                                flavor = kernelsuFlavor,
                                version = target,
                                onMessage = { message ->
                                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                },
                            )
                        }
                    },
                    position = SettingsCardPosition.Middle,
                )
                SettingsCard(
                    icon = Icons.Rounded.SystemUpdate,
                    title = stringResource(R.string.settings_manager_version),
                    // Where the number comes from when the user did not type one: naming the payload
                    // turns "3.4.0" from a number the app chose into the release the phone is about to
                    // load, which is the only reason to prefer it over the version already installed.
                    description = stringResource(
                        when (managerOffer.origin) {
                            ManagerOfferOrigin.Payload ->
                                R.string.settings_manager_version_summary_payload
                            else -> R.string.settings_manager_version_summary
                        },
                    ),
                    value = offeredManagerVersion,
                    // Where the two disagree the offer is still the payload's version - that is what the
                    // next run will load - but it is not presented as unremarkable, and a phone that has
                    // moved past the payload gets the one tap that stops the offer pointing back at it.
                    notice = payloadDriftNotice(payloadKernel),
                    noticeIcon = if (payloadKernel.state == PayloadKernelState.Behind) {
                        Icons.Rounded.History
                    } else {
                        Icons.Rounded.RestartAlt
                    },
                    noticeAction = payloadBehindTarget(payloadKernel)?.let { running ->
                        AppAction(
                            label = R.string.settings_manager_version_keep_boot,
                            labelArgs = listOf(running),
                        ) {
                            clickHaptic(view)
                            onManagerVersionChanged(running)
                        }
                    },
                    position = SettingsCardPosition.Middle,
                    onClick = {
                        clickHaptic(view)
                        managerVersionDraft = AppPreferences.managerVersion(context, kernelsuFlavor).orEmpty()
                        showManagerVersionDialog = true
                    },
                )
                // Only for the module that can be told. The other two decide which APK is their
                // manager with a signature table compiled into the kernel, so a row here would be a
                // control that cannot do anything on them - and worse, one whose failure would read
                // as a problem with the phone rather than with the request.
                if (kernelsuFlavor.supportsDynamicManager) {
                    DynamicManagerCard(
                        installedManager = installedManager,
                        kernelsuFlavor = kernelsuFlavor,
                        context = context,
                        view = view,
                        scope = scope,
                        resumeTick = resumeTick,
                        position = SettingsCardPosition.Middle,
                    )
                }
                // The load decision follows the flavour because the rest of the group depends on it:
                // root on boot exists to put KernelSU back after a reboot, and a boot run with
                // nothing to load is not a boot run at all.
                SettingsSwitchCard(
                    icon = Icons.Rounded.Memory,
                    title = stringResource(R.string.settings_ksu_load),
                    description = stringResource(R.string.settings_ksu_load_summary),
                    checked = loadKernelSu,
                    position = SettingsCardPosition.Middle,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        onLoadKernelSuChanged(enabled)
                    },
                )
                SettingsSwitchCard(
                    // The same bolt the Shizuku-at-boot row uses, because the two rows mean the same
                    // thing by it: this happens by itself, on a boot, without anyone asking. It wore the
                    // restart arrow, which is the row directly below it - the one that *does* restart.
                    icon = Icons.Rounded.Bolt,
                    title = stringResource(R.string.settings_boot_root),
                    // Disabled rather than turned off: the stored choice is kept, so turning loading
                    // back on restores it exactly - and the reason is on the row either way.
                    description = stringResource(
                        if (loadKernelSu) {
                            R.string.settings_boot_root_summary
                        } else {
                            R.string.settings_boot_root_needs_load
                        },
                    ),
                    checked = bootRootMode,
                    position = SettingsCardPosition.Middle,
                    enabled = loadKernelSu,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        if (enabled) onRequestNotificationPermission()
                        onBootRootModeChanged(enabled)
                    },
                )
                // The timer payload's own gate, under the general payload gate because it asks the same
                // question about one specific bug. It keeps the 98260 payload separate from the legacy
                // 43499 one instead of making the boot run whichever was cached last.
                SettingsSwitchCard(
                    icon = Icons.Rounded.Timer,
                    title = stringResource(R.string.settings_timer_boot_root),
                    // Disabled rather than turned off, on the same terms as the payload gate: the stored
                    // choice survives, and the row says why it cannot act while KernelSU loading is off.
                    description = stringResource(
                        if (loadKernelSu) {
                            R.string.settings_timer_boot_root_summary
                        } else {
                            R.string.settings_timer_boot_root_needs_load
                        },
                    ),
                    checked = timerBootRoot,
                    position = SettingsCardPosition.Middle,
                    enabled = loadKernelSu,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        if (enabled) onRequestNotificationPermission()
                        onTimerBootRootChanged(enabled)
                    },
                )
                // The chain's boot gate, below the payload and timer gates because the four answer the same
                // question and only one of them may be on: turning either one on turns the others off, which
                // is why the rows sit together rather than in the flows' own sections.
                //
                // It borrows the helper's arrows rather than the payload gates' bolt, because what it does is
                // the same thing the helper's row does - run the chain again after a restart - and the two
                // differ in what starts it, not in what happens. Deliberately not disabled with KernelSU
                // loading off, unlike the payload and timer gates above: this flow does not load KernelSU as a
                // step, loading it is the whole of what it does.
                SettingsSwitchCard(
                    icon = Icons.Rounded.Autorenew,
                    title = stringResource(R.string.settings_universal_boot_root),
                    description = stringResource(R.string.settings_universal_boot_root_summary),
                    checked = universalBootRoot,
                    position = SettingsCardPosition.Middle,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        // Its account is its notification too - a boot run has no screen, which is the point -
                        // so the permission is asked for at the moment the setting is turned on, on both of
                        // the other gates' terms.
                        if (enabled) onRequestNotificationPermission()
                        onUniversalBootRootChanged(enabled)
                    },
                )
                // Follows the load decision for the same reason root on boot does: what it applies its
                // modules to is the KernelSU a run loaded, and with loading off there is nothing to
                // apply. It is not tied to root on boot - a manual run can load KernelSU with that off.
                SettingsSwitchCard(
                    icon = Icons.Rounded.RestartAlt,
                    title = stringResource(R.string.settings_restart_after_root),
                    description = stringResource(R.string.settings_restart_after_root_summary),
                    checked = restartAfterRoot,
                    position = SettingsCardPosition.Middle,
                    enabled = loadKernelSu,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        onRestartAfterRootChanged(enabled)
                    },
                )
                // The one record an install can leave behind that is not a setting at all: a system-uid
                // APK accepted by Package Manager. It is a one-off action with its own screen, which is
                // why it sits here rather than anywhere a run reads its configuration from.
                SettingsCard(
                    icon = Icons.Rounded.VerifiedUser,
                    title = stringResource(R.string.dfr_title),
                    description = stringResource(R.string.dfr_description),
                    position = SettingsCardPosition.Middle,
                    onClick = {
                        clickHaptic(view)
                        showDfrInstall = true
                    },
                )
                // Under the flow rather than next to root on boot, because what it starts *is* the
                // flow's helper: the two rows above are about installing it, and this is the only thing
                // that ever starts it with nobody watching. Its icon is the circle of arrows rather
                // than root on boot's bolt - the bolt row means "this app loads KernelSU by itself",
                // and two rows meaning that would read as one setting drawn twice.
                SettingsSwitchCard(
                    icon = Icons.Rounded.Autorenew,
                    title = stringResource(R.string.dfr_reroot_at_boot),
                    description = stringResource(R.string.dfr_reroot_at_boot_detail),
                    checked = rerootAtBoot,
                    position = SettingsCardPosition.Middle,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        // The reroot's whole account is its notification - there is no screen in the
                        // loop, because the point of it is that nobody is there - so the permission is
                        // asked for at the moment the setting is turned on, on root on boot's terms.
                        if (enabled) onRequestNotificationPermission()
                        onRerootAtBootChanged(enabled)
                    },
                )
                // Below both toggles rather than beside either, because it is one value behind both of
                // them: Root on boot and Reroot at boot wait the same clock from the same boot, and a row
                // drawn twice would be the same setting pretending to be two.
                SettingsCard(
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        bootGateSettleMenuTop =
                            with(density) { coordinates.positionInWindow().y.toDp() }
                    },
                    icon = Icons.Rounded.HourglassEmpty,
                    title = stringResource(R.string.settings_boot_gate_settle),
                    description = stringResource(R.string.settings_boot_gate_settle_summary),
                    value = BootSettle.label(bootGateSettleSeconds),
                    position = SettingsCardPosition.Middle,
                    enabled = loadKernelSu,
                    onClick = {
                        clickHaptic(view)
                        showBootGateSettleDialog = true
                    },
                )
                // Under the two boot gates, and not beside either: this one is not a way of getting root,
                // it is what keeps Odin reachable afterwards on the firmware that locks it behind a lock
                // screen. Off until it is turned on - the write is a byte in a Samsung store whose layout
                // was confirmed on one chip, so it is a decision rather than a default - and it is handed
                // to the helper on every launch that can carry it, because only the helper may write it.
                SettingsSwitchCard(
                    icon = Icons.Rounded.LockOpen,
                    title = stringResource(R.string.dfr_dmc_fix),
                    description = stringResource(R.string.dfr_dmc_fix_detail),
                    checked = dmcFix,
                    position = SettingsCardPosition.Bottom,
                    onCheckedChange = { enabled ->
                        clickHaptic(view)
                        onDmcFixChanged(enabled)
                    },
                )
            }
        }

        settingsSectionHeading(
            SettingsSection.Recovery,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )
        if (SettingsSection.Recovery in openSections) item {
            SettingsSectionBody {
                RootRecoverySection(
                    // The gates are what would bring root back, so they are all turned off before the reboot
                    // is asked for and this screen has to follow whatever ends up stored - which is the three
                    // of them, through the one place that reads them.
                    onRootGatesChanged = onRootGatesChanged,
                    // Every action here consumes the root a verified load installed, so with loading
                    // switched off they are not offered as things that will work.
                    kernelSuLoadingEnabled = loadKernelSu,
                    // The card a refusal points at is in this same list, so the jump is a scroll rather
                    // than a new window.
                    onOpenSetting = { target -> jumpTarget = target },
                )
            }
        }

        settingsSectionHeading(
            SettingsSection.System,
            openSections,
            indexRows,
            toggleSection,
            onPinnedHeight = { pinnedHeadingHeight = it },
        )
        if (SettingsSection.System in openSections) item {
            SettingsSectionBody {
                SettingsCard(
                    icon = Icons.Rounded.BatterySaver,
                    title = stringResource(R.string.settings_battery),
                    description = stringResource(
                        if (batteryUnrestricted) {
                            R.string.settings_battery_summary_allowed
                        } else {
                            R.string.settings_battery_summary_restricted
                        },
                    ),
                    value = stringResource(
                        if (batteryUnrestricted) {
                            R.string.settings_battery_allowed
                        } else {
                            R.string.settings_battery_allow
                        },
                    ),
                    // One group, like every other section of the page: the two cards here are separate
                    // settings but they are read as one part of the app, and two single cards with a gap
                    // between them made this the one section that looked like a different screen.
                    position = SettingsCardPosition.Top,
                    onClick = onRequestBatteryExemption,
                )
                SettingsCard(
                    icon = Icons.Rounded.Folder,
                    title = stringResource(R.string.residue_card_title),
                    description = stringResource(R.string.residue_card_summary),
                    value = residue?.summaryLine(context)
                        ?: stringResource(R.string.residue_reading),
                    position = SettingsCardPosition.Bottom,
                    onClick = {
                        clickHaptic(view)
                        showResidueDialog = true
                    },
                )
            }
        }

    }
}

/**
 * What this app has left behind, in the three places it can leave anything.
 *
 * Read again here rather than handed the reading the card took: the card's reading was taken when
 * Settings was opened, and a run could have happened since - the list this is for is the one that is
 * true now. The fresh reading is passed back so the card's own line follows it, which is what keeps
 * the two from disagreeing about the same device.
 *
 * Three sections rather than one list, because the three directories are read differently and mean
 * different things to whoever is looking: `/data/local/tmp` is what any other app can see by name,
 * `/data/system` is what only root can see, and `/data/adb` is the root implementation's own. [ResidueScope]
 * says why the third has no delete button on any row.
 */
@Composable
private fun StagedResidueDialog(
    initial: ResidueSurvey?,
    onDismiss: () -> Unit,
    onRead: (ResidueSurvey) -> Unit,
) {
    val context = LocalContext.current
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    var report by remember { mutableStateOf(initial) }
    LaunchedEffect(Unit) {
        val fresh = withContext(Dispatchers.IO) { StagedResidue.survey(context) }
        report = fresh
        onRead(fresh)
    }
    // Deleting the whole list is a second step and a wider claim than any one row: it takes the names this
    // app cannot account for as well, so it is asked for, confirmed, and only then attempted - and what
    // came of it is said where the button was.
    var confirmingClear by remember { mutableStateOf(false) }
    var clearOutcome by remember { mutableStateOf<SweepOutcome?>(null) }
    // A row's own delete, waiting for its confirmation. Only two kinds of row get here: an entry this app
    // did not stage, and a file in `/data/system`, where being root-only is the reason to read the name
    // twice before removing it.
    var pendingDelete by remember { mutableStateOf<PendingDelete?>(null) }
    var deleteOutcome by remember { mutableStateOf<Pair<PendingDelete, SweepOutcome>?>(null) }
    var clearing by remember { mutableStateOf(false) }
    // What came of clearing the p0 offset cache: true if it went, false if a run was in flight and it was
    // left alone. Null before the button has been pressed, which is the difference between "nothing to
    // report" and "nothing was done".
    var cacheCleared by remember { mutableStateOf<Boolean?>(null) }
    // Which directories are open, by path, and empty to start with. Closed is the right default here
    // because each heading carries what its folder holds: the list that opens itself is the one where a
    // directory a detector found something in sits below two that are clean, and the reason somebody
    // opened this screen is usually one name they were told about.
    var openFolders by remember { mutableStateOf(emptySet<String>()) }
    // A folder's own delete, waiting for its confirmation. One per folder rather than one per row: a
    // detector's report names a directory, and clearing that directory is the action somebody wants
    // after reading it - the rows are for the one file worth keeping and the rest are for the folder.
    var pendingFolderClear by remember { mutableStateOf<PendingFolderClear?>(null) }
    /** Opens the folder that was tapped, or closes it again. */
    val toggleFolder: (String) -> Unit = { path ->
        openFolders = if (path in openFolders) openFolders - path else openFolders + path
    }
    /**
     * Removes one entry and reports what came of it.
     *
     * A named function rather than a body inside the confirmation, because two kinds of row reach it: one
     * that confirms first and one that does not.
     */
    val deleteNow: (PendingDelete) -> Unit = { pending ->
        clearing = true
        clearOutcome = null
        scope.launch {
            val outcome = withContext(Dispatchers.IO) {
                StagingSweep.removeWhenQuiet(context, listOf(pending.path))
            }
            // The list is read again here for the same reason it is after a delete-all: a row's absence is
            // the receipt, and a name that survived the delete has to come back.
            val fresh = withContext(Dispatchers.IO) { StagedResidue.survey(context) }
            report = fresh
            onRead(fresh)
            AppLog.info(
                AppLogTags.STAGING,
                context.getString(R.string.residue_log_delete, pending.label, pending.path),
            )
            if (outcome !is SweepOutcome.Done || outcome.left.isNotEmpty() ||
                outcome.complaint.isNotEmpty()
            ) {
                AppLog.info(AppLogTags.STAGING, outcome.clearLogLine(context))
            }
            deleteOutcome = pending to outcome
            clearing = false
        }
    }
    /**
     * Deletes everything the three sections found.
     *
     * Two commands, because the temp directory goes by glob and the catalogs go by name: emptying it is
     * the wider claim - it takes the entry this app cannot account for too - and the named delete is what
     * clears `/data/system`. The second only runs when the first did, so a device where nobody answered
     * the first shell is not asked for a second one that will not answer either.
     */
    val deleteAll: () -> Unit = {
        clearing = true
        clearOutcome = null
        scope.launch {
            val outcome = withContext(Dispatchers.IO) {
                val emptied = StagingSweep.clearWhenQuiet(context)
                if (emptied !is SweepOutcome.Done || emptied.left.isNotEmpty()) {
                    emptied
                } else {
                    val named = report?.deletablePaths.orEmpty()
                    combine(emptied, if (named.isEmpty()) null else StagingSweep.removeWhenQuiet(context, named))
                }
            }
            val fresh = withContext(Dispatchers.IO) { StagedResidue.survey(context) }
            report = fresh
            onRead(fresh)
            AppLog.info(AppLogTags.STAGING, outcome.clearLogLine(context))
            clearOutcome = outcome
            clearing = false
        }
    }
    /**
     * Deletes one folder's contents, and only that folder's.
     *
     * Two routes, because the two folders are read differently and so are emptied differently: the temp
     * directory goes by glob - it is the one place with names this app cannot account for - and
     * `/data/system` by naming the paths the catalogue lists, which leaves every other file in a
     * platform directory alone. This is the narrower action of the two the screen offers: everything in
     * one directory, rather than everything the whole reading found.
     */
    val clearFolder: (PendingFolderClear) -> Unit = { pending ->
        clearing = true
        clearOutcome = null
        scope.launch {
            val outcome = withContext(Dispatchers.IO) {
                if (pending.byGlob) {
                    StagingSweep.clearWhenQuiet(context)
                } else {
                    StagingSweep.removeWhenQuiet(context, pending.paths)
                }
            }
            val fresh = withContext(Dispatchers.IO) { StagedResidue.survey(context) }
            report = fresh
            onRead(fresh)
            AppLog.info(AppLogTags.STAGING, outcome.clearLogLine(context))
            clearOutcome = outcome
            clearing = false
        }
    }
    /**
     * Clears the cached p0 offset, which is the one delete here that needs no shell.
     *
     * The file is the app's own, in its own storage, so this is a `deleteSharedPreferences` rather than
     * a command - and it is also the only action on this screen that a device with no root and no
     * Shizuku can complete. It still stands down while a run is in flight, for the reason [P0Cache.clear]
     * gives: a run writes its own offset back when it ends, so a clear in the middle of one is a clear
     * that would not have happened.
     */
    val clearP0Cache: () -> Unit = {
        clearing = true
        cacheCleared = null
        scope.launch {
            val cleared = withContext(Dispatchers.IO) { P0Cache.clear(context) }
            val fresh = withContext(Dispatchers.IO) { StagedResidue.survey(context) }
            report = fresh
            onRead(fresh)
            AppLog.info(
                AppLogTags.STAGING,
                context.getString(
                    if (cleared) {
                        R.string.residue_log_p0_cleared
                    } else {
                        R.string.residue_log_p0_clear_skipped
                    },
                ),
            )
            cacheCleared = cleared
            clearing = false
        }
    }
    val reading = report
    val present = reading?.temp?.present.orEmpty()
    // The half a catalog cannot produce: names the app does not write, listed through a shell. Shown
    // rather than counted, because what makes them worth knowing is which names they are.
    val extras = reading?.temp?.extras.orEmpty()
    val tempOpen = ResidueScope.TempDirectory.path in openFolders
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.residue_dialog_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    stringResource(R.string.residue_dialog_help),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                when {
                    reading == null -> Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        LoadingIndicator(modifier = Modifier.size(18.dp))
                        Text(
                            stringResource(R.string.residue_reading),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }

                    reading.temp.blind -> Text(
                        stringResource(R.string.residue_blind_body),
                        style = MaterialTheme.typography.bodyMedium,
                    )

                    // Two clean sentences, because there are two clean readings of the temp directory:
                    // an empty one, and one that could not be listed and holds none of the known names.
                    // The second is only reached when the other two directories are empty as well, so a
                    // clean claim here is about everything on the screen - which is why the cached offset
                    // is part of the test: a device whose only entry is a cached p0 offset is not a device
                    // with nothing to show, and the sentence here is the one that would hide it.
                    present.isEmpty() && extras.isEmpty() && reading.p0Cache == null &&
                        reading.sections.none { it.anything } -> Text(
                        stringResource(
                            if (reading.temp.directoryListed) {
                                R.string.residue_clean_listed_body
                            } else {
                                R.string.residue_clean_by_name_body
                            },
                            reading.temp.findings.size,
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                    )

                    else -> LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = RESIDUE_LIST_MAX),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        item(key = "temp") {
                            ResidueFolderHeading(
                                folder = ResidueScope.TempDirectory,
                                summary = reading.temp.folderSummary(),
                                open = tempOpen,
                                // Nothing to open when it holds nothing: an arrow over an empty folder
                                // is an invitation to a list that is not there.
                                expandable = present.isNotEmpty() || extras.isNotEmpty(),
                                onToggle = { toggleFolder(ResidueScope.TempDirectory.path) },
                                // The one delete on this screen that takes names this app cannot account
                                // for, so it is offered only when there is something to take.
                                delete = if (present.isNotEmpty() || extras.isNotEmpty()) {
                                    {
                                        pendingFolderClear = PendingFolderClear(
                                            folder = ResidueScope.TempDirectory,
                                            byGlob = ResidueScope.TempDirectory.emptiedByGlob,
                                            paths = emptyList(),
                                            body = ResidueFolderSummary(
                                                R.string.residue_folder_clear_glob,
                                                listOf(ResidueScope.TempDirectory.path, extras.size),
                                            ),
                                        )
                                    }
                                } else {
                                    null
                                },
                                deleteEnabled = !clearing,
                            )
                        }
                        if (tempOpen && present.isNotEmpty()) {
                            item(key = "staged") {
                                ResidueSectionLabel(stringResource(R.string.residue_section_staged))
                            }
                            items(present, key = { it.staged.path }) { finding ->
                                // A name both installs write is the one case in this directory where the file
                                // may not be this app's at all: with the other install present, deleting it
                                // could be taking the payload another app's run is about to load. Everything
                                // else here is removed on one tap - the app holds its own copy of what it
                                // staged and a finished run does not need it back, so asking first charged
                                // every cleanup a confirmation to protect against nothing.
                                val pending = PendingDelete(
                                    label = finding.staged.name,
                                    path = finding.staged.path,
                                    warning = R.string.residue_delete_shared,
                                )
                                val ambiguous = reading.siblingPresent &&
                                    finding.staged.name in StagedResidue.sharedWithTheOtherInstall
                                // A file a run reads is not offered for deletion at all - not even confirmed
                                // first: the answer to "may I remove this" is no, and a confirmation would
                                // make it a question about this device's state. [ResidueRow] draws no button
                                // for one, and says why in the row instead.
                                ResidueRow(
                                    finding = finding,
                                    deleteEnabled = !clearing,
                                    onDelete = { if (ambiguous) pendingDelete = pending else deleteNow(pending) },
                                )
                            }
                        }
                        if (tempOpen && extras.isNotEmpty()) {
                            item(key = "others") {
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    ResidueSectionLabel(
                                        stringResource(R.string.residue_section_others),
                                    )
                                    Text(
                                        stringResource(R.string.residue_others_body),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                            items(extras, key = { "extra:${it.name}" }) { entry ->
                                TempEntryRow(
                                    entry = entry,
                                    deleteEnabled = !clearing,
                                    onDelete = {
                                        pendingDelete = PendingDelete(
                                            label = entry.name,
                                            path = entry.path,
                                            warning = R.string.residue_delete_other,
                                        )
                                    },
                                )
                            }
                        }
                        // The other two directories, each with its own heading and its own rule about
                        // deleting. Every heading is rendered whether or not its folder holds anything -
                        // a section that appears only when it has something is a section nobody knows to
                        // look for, and "nothing here" is the answer that makes the three worth reading -
                        // but the body under it only exists when there is something to see.
                        reading.sections.forEach { section ->
                            val sectionOpen = section.scope.path in openFolders
                            item(key = "scope:${section.scope.path}") {
                                ResidueFolderHeading(
                                    folder = section.scope,
                                    summary = section.folderSummary(),
                                    open = sectionOpen,
                                    expandable = section.anything,
                                    onToggle = { toggleFolder(section.scope.path) },
                                    // No delete on the root implementation's own directory, which is the
                                    // rule this scope carries: everything in it belongs to the root.
                                    delete = if (section.anything && section.scope.deletable) {
                                        {
                                            pendingFolderClear = PendingFolderClear(
                                                folder = section.scope,
                                                byGlob = section.scope.emptiedByGlob,
                                                paths = section.deletablePaths,
                                                body = ResidueFolderSummary(
                                                    R.string.residue_folder_clear_named,
                                                    listOf(
                                                        section.deletablePaths.size,
                                                        section.scope.path,
                                                    ),
                                                ),
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                    deleteEnabled = !clearing,
                                )
                            }
                            // Inside the folder rather than in its heading, because it is a warning about
                            // the list under it: a directory that could not be listed may be holding
                            // names that were never looked at.
                            if (sectionOpen && section.anything && !section.listed) {
                                item(key = "unlisted:${section.scope.path}") {
                                    Text(
                                        stringResource(R.string.residue_scope_unlisted, section.scope.path),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                            items(
                                if (sectionOpen) section.visibleNamed else emptyList(),
                                key = { it.staged.path },
                            ) { finding ->
                                ResidueRow(
                                    finding = finding,
                                    deletable = section.scope.deletable,
                                    deleteEnabled = !clearing,
                                    // Confirmed, unlike the temp directory's own rows: what is in here is a
                                    // copy of packages.xml the phone boots from, or another install's
                                    // daemon, and neither is a file this app holds a spare of.
                                    onDelete = {
                                        pendingDelete = PendingDelete(
                                            label = finding.staged.name,
                                            path = finding.staged.path,
                                            warning = R.string.residue_delete_system,
                                        )
                                    },
                                )
                            }
                            items(
                                if (sectionOpen) section.visibleEntries else emptyList(),
                                key = { "entry:${section.scope.path}:${it.name}" },
                            ) { entry ->
                                TempEntryRow(
                                    entry = entry,
                                    deletable = section.scope.deletable,
                                    // Named as whose it is: a name in the temp directory is a file this app
                                    // cannot account for, and one inside KernelSU's own directory is a file
                                    // whose owner is known - the two want different sentences.
                                    roleRes = section.scope.roleRes,
                                    deleteEnabled = !clearing,
                                    onDelete = {
                                        pendingDelete = PendingDelete(
                                            label = entry.name,
                                            path = entry.path,
                                            warning = R.string.residue_delete_other,
                                        )
                                    },
                                )
                            }
                        }
                        // The fourth entry, and the odd one out: not a directory, not on the device, and
                        // not deleted through a shell. It is last because it is the one nothing outside
                        // this app can see, and it is in this list at all because what it holds changes
                        // what the next run does - see [P0Cache].
                        item(key = "p0cache") {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                P0CacheHeading(
                                    entry = reading.p0Cache,
                                    deleteEnabled = !clearing,
                                    onDelete = clearP0Cache,
                                )
                                // Said where the button was, which for this row is the only place it can
                                // be: the block at the bottom of the screen reports the deletes that went
                                // through a shell, and a device with nothing but a cached offset has no
                                // such delete to report.
                                cacheCleared?.let { cleared ->
                                    Text(
                                        text = stringResource(
                                            if (cleared) {
                                                R.string.residue_p0_cleared
                                            } else {
                                                R.string.residue_p0_clear_skipped
                                            },
                                        ),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
                // What the check looked at, said out loud, because the count of what it found means
                // nothing without the count of what it asked about - and because a path that could not
                // be read is not a path that is not there.
                if (reading != null && !reading.temp.blind) {
                    Text(
                        text = stringResource(
                            R.string.residue_dialog_checked,
                            // Every path the screen asked about, across all three directories: a count of
                            // what was looked for is the only thing that gives the count of what was found
                            // its meaning.
                            reading.temp.findings.size +
                                reading.sections.sumOf { it.named.size + it.entries.size },
                            reading.temp.findings.count { it.reading is ResidueReading.Unreadable } +
                                reading.sections.sumOf { it.unreadableNamed.size + it.unreadableEntries.size },
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    // Said where the names are, not in the help text at the top: what it changes is how
                    // much this particular list is worth.
                    if (!reading.temp.directoryListed) {
                        Text(
                            text = stringResource(R.string.residue_unlisted_body),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                // The one action that changes the device rather than describing it, and the only one
                // here that can take something that is not this app's - so it is offered last, in the
                // error colour, and only when there is something to remove.
                if (reading != null && !reading.temp.blind && reading.anything) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        // The app's own answer button rather than a tonal one of this screen's: it is the
                        // one press here that can take something that is not this app's, so it wears the
                        // error colours whatever else the screen is recommending. The spinner it used to
                        // draw *instead of* its label is now [AppAction.progress], beside the label - which
                        // is also what keeps the button the same size at the moment it is pressed.
                        AppActionButton(
                            AppAction(
                                label = R.string.residue_clear,
                                role = AppActionRole.Destructive,
                                enabled = !clearing,
                                progress = clearing,
                            ) {
                                clickHaptic(view)
                                confirmingClear = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                        clearOutcome?.let { outcome ->
                            Text(
                                text = clearOutcomeLine(context, outcome),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        deleteOutcome?.let { (deleted, outcome) ->
                            Text(
                                text = deleteOutcomeLine(context, deleted.label, outcome),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        },
        // Two answers, in the order they are useful: Copy while the list is in front of you, Close once
        // it is not. Close is the filled one because it is the answer that ends the screen - Copy is an
        // affordance on the reading, which is why it is the quiet one here even though it is the first.
        confirmButton = {
            AppDialogActions(
                listOf(
                    AppAction(
                        label = R.string.residue_copy,
                        enabled = reading != null && (present.isNotEmpty() || extras.isNotEmpty()),
                    ) {
                        clickHaptic(view)
                        val lines = present.map { finding ->
                            val at = finding.reading as ResidueReading.Present
                            "${finding.staged.name}\t${StagedResidue.sizeLabel(at.sizeBytes)}\t" +
                                StagedResidue.ageLabelOf(at.modifiedAtMillis)
                        } + extras.map { entry -> tempEntryLine(context, entry) }
                        copyLogToClipboard(context, lines.joinToString("\n"))
                    },
                    AppAction(R.string.action_close, AppActionRole.Priority) { onDismiss() },
                ),
            )
        },
        dismissButton = null,
    )

    if (confirmingClear) {
        AlertDialog(
            onDismissRequest = { confirmingClear = false },
            title = { Text(stringResource(R.string.residue_clear_title)) },
            // The confirmation names both halves, and the count of what it cannot account for: emptying
            // the temp directory takes other apps' files too, which is the one claim on this screen that
            // is wider than this app's own residue - so it is said in the sentence that is agreed to.
            text = { Text(stringResource(R.string.residue_clear_body, extras.size, reading?.deletablePaths?.size ?: 0)) },
            confirmButton = {
                // The widest deletion this app performs - it takes files it cannot account for, which
                // may belong to another install - so it is the error colour and not the recommendation,
                // however deliberately it was arrived at.
                AppDialogActions(
                    listOf(
                        AppAction(R.string.residue_clear_confirm, AppActionRole.Destructive) {
                            clickHaptic(view)
                            confirmingClear = false
                            deleteOutcome = null
                            deleteAll()
                        },
                        AppAction(R.string.action_cancel) {
                            clickHaptic(view)
                            confirmingClear = false
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    pendingFolderClear?.let { pending ->
        AlertDialog(
            onDismissRequest = { pendingFolderClear = null },
            // Two titles, because the two routes are not the same promise: the temp directory is emptied
            // whole, while a named list is only the paths this app wrote. One title for both read as
            // "delete everything in /data/system", which is the one thing this button must never be
            // taken to mean.
            title = {
                Text(
                    stringResource(
                        if (pending.byGlob) {
                            R.string.residue_folder_clear
                        } else {
                            R.string.residue_folder_clear_named_title
                        },
                        pending.folder.path,
                    ),
                )
            },
            // What it removes and what it does not. This button sits in a heading beside two other
            // headings, and the one thing to know before pressing it is that the other two directories
            // are not part of it - the two routes say it in their own words, because one of them takes
            // names this app cannot account for and the other names paths it can.
            text = { Text(stringResource(pending.body.res, *pending.body.args.toTypedArray())) },
            confirmButton = {
                AppDialogActions(
                    listOf(
                        AppAction(R.string.residue_clear_confirm, AppActionRole.Destructive) {
                            clickHaptic(view)
                            pendingFolderClear = null
                            clearFolder(pending)
                        },
                        AppAction(R.string.action_cancel) {
                            clickHaptic(view)
                            pendingFolderClear = null
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }

    pendingDelete?.let { pending ->
        AlertDialog(
            onDismissRequest = { pendingDelete = null },
            title = { Text(stringResource(R.string.residue_delete_title, pending.label)) },
            // Which of the two warnings this is depends on the path, not on the row: what the dialog has
            // to say is whether the file is one this app wrote, and `/data/system` and the shared
            // directory both hold files from elsewhere.
            text = { Text(stringResource(pending.warning)) },
            confirmButton = {
                // Destructive rather than dominant: this is the confirmation that exists because the
                // file may not be this app's - either a copy of the packages.xml the phone boots from,
                // or another install's daemon - and a deletion that needs a confirmation is not one a
                // screen should recommend.
                AppDialogActions(
                    listOf(
                        AppAction(R.string.residue_clear_confirm, AppActionRole.Destructive) {
                            clickHaptic(view)
                            pendingDelete = null
                            deleteNow(pending)
                        },
                        AppAction(R.string.action_cancel) {
                            clickHaptic(view)
                            pendingDelete = null
                        },
                    ),
                )
            },
            dismissButton = null,
        )
    }
}

/**
 * A row's delete, held between the button that asked and the confirmation that agrees to it.
 *
 * Only rows where a mistake would be hard to undo ever get here: one of this app's own files goes on a
 * single tap, because the app holds its own copy of everything it staged and a finished run does not need
 * it back - while a file in `/data/system`, or a name in the shared directory that the app did not write,
 * is something to read twice before removing.
 */
private data class PendingDelete(
    val label: String,
    val path: String,
    /** What the confirmation warns about, which is a fact about where the file is. */
    @StringRes val warning: Int,
)

/**
 * A folder's delete, held between the button that asked and the confirmation that agrees to it.
 *
 * A whole folder always asks first, where a row in the temp directory does not: a row names one file whose
 * name and age the user has just read, and this names everything in a directory - in the temp case
 * including entries this app cannot account for, and in `/data/system` a copy of `packages.xml` that a
 * phone boots from.
 */
private data class PendingFolderClear(
    val folder: ResidueScope,
    /**
     * Whether the folder is emptied by glob rather than by naming paths.
     *
     * The temp directory goes by glob because it is the one place holding names this app did not write, and
     * `/data/system` goes by name because every other file in it belongs to the platform or to another
     * app. [paths] is therefore empty for the glob route, and [body] is what tells the two apart on screen.
     */
    val byGlob: Boolean,
    val paths: List<String>,
    val body: ResidueFolderSummary,
)

/** What one row's delete came to, said under the list rather than beside a row that may be gone. */
private fun deleteOutcomeLine(context: Context, label: String, outcome: SweepOutcome): String =
    when (outcome) {
        SweepOutcome.NoShell -> context.getString(R.string.residue_clear_no_shell)
        SweepOutcome.SkippedRun -> context.getString(R.string.residue_clear_skipped)
        is SweepOutcome.Done -> when {
            outcome.complaint.isNotEmpty() ->
                context.getString(R.string.residue_delete_refused, label, outcome.complaint)
            outcome.left.isNotEmpty() -> context.getString(R.string.residue_delete_left, label)
            else -> context.getString(R.string.residue_delete_done, label)
        }
    }

/** What a clear came to, said where the button that asked for it was. */
private fun clearOutcomeLine(context: Context, outcome: SweepOutcome): String = when (outcome) {
    SweepOutcome.NoShell -> context.getString(R.string.residue_clear_no_shell)
    SweepOutcome.SkippedRun -> context.getString(R.string.residue_clear_skipped)
    is SweepOutcome.Done -> when {
        outcome.complaint.isNotEmpty() ->
            context.getString(R.string.residue_clear_refused, outcome.complaint)
        // A refusal and a leftover come before the kept files, because both are news about the device and
        // the kept files are not: keeping them is the answer this app chose, on every clear.
        outcome.left.isNotEmpty() ->
            context.getString(R.string.residue_clear_left, outcome.left.size)
        outcome.kept.isNotEmpty() ->
            context.getString(R.string.residue_clear_done_kept, outcome.removed, outcome.kept.size)
        else -> context.getString(R.string.residue_clear_done, outcome.removed)
    }
}

/**
 * One staged file: the name a detector matches on, then what it is and how long it has been there.
 *
 * [deletable] is the scope's answer, not the row's: `/data/adb` is listed and never deleted from - the
 * daemon and the modules in it are the root this app just obtained - so those rows carry no button at all
 * rather than a disabled one, which would read as "not right now". The run's own two files are hidden the
 * same way and for the same reason, and they are the one case where the absence of a button needs a
 * sentence: a person who has just been told their phone has a detector's favourite names in it will look
 * for the delete, and what they need to know is that this app will not remove these at all.
 */
@Composable
private fun ResidueRow(
    finding: ResidueFinding,
    deletable: Boolean = true,
    deleteEnabled: Boolean,
    onDelete: () -> Unit,
) {
    val reading = finding.reading as? ResidueReading.Present ?: return
    val keptForTheRun = finding.staged.heldForTheRun
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = finding.staged.name,
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = FontFamily.Monospace,
            )
            Text(
                text = stringResource(
                    R.string.residue_row_detail,
                    stringResource(finding.staged.role.labelRes),
                    StagedResidue.sizeLabel(reading.sizeBytes),
                    StagedResidue.ageLabelOf(reading.modifiedAtMillis),
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (keptForTheRun) {
                Text(
                    text = stringResource(R.string.residue_row_kept),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = stringResource(R.string.residue_row_kept_detail),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        // The run's files are not given a button whatever the caller passed: the guard is in the sweep as
        // well, and this is the same rule said where the row is drawn.
        if (deletable && !keptForTheRun) {
            ResidueDeleteButton(
                description = stringResource(R.string.residue_delete_row, finding.staged.name),
                enabled = deleteEnabled,
                onDelete = onDelete,
            )
        }
    }
}

/**
 * The delete at the end of a row, which is the only thing in this list that changes the device.
 *
 * One per row rather than a selection mode with a shared action, because a residue list is read one
 * name at a time - the name is what makes somebody want it gone - and a mode would be a second thing
 * to explain before anything could be deleted at all.
 */
@Composable
private fun ResidueDeleteButton(description: String, enabled: Boolean, onDelete: () -> Unit) {
    val view = LocalView.current
    IconButton(
        enabled = enabled,
        onClick = {
            clickHaptic(view)
            onDelete()
        },
    ) {
        Icon(
            imageVector = Icons.Rounded.Delete,
            // The caller's sentence, because this button is on two kinds of thing: a row, where the name
            // is what identifies it, and a folder's heading, where what is being removed is everything
            // inside a directory.
            contentDescription = description,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.error,
        )
    }
}

/** A heading inside the residue list, which has two halves worth telling apart. */
@Composable
private fun ResidueSectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 6.dp),
    )
}

/**
 * One of the three directories, closed until it is asked for.
 *
 * The heading carries what the folder holds, and that is what makes closed the right default: three
 * folders that each answer "what is in here" in one line let the one a detector found something in stand
 * out, where a list drawn in full buries it under the two that are clean.
 *
 * The body sentence - why this directory matters at all - is drawn only while the folder is open, so it
 * sits with the list it explains instead of three times over in a list nobody has read down to yet.
 *
 * [delete] is null when there is nothing to remove, and for `/data/adb` it is null always: everything in
 * that directory belongs to the root implementation, so an app offering to delete from it would be
 * offering to break the root it just obtained.
 */
@Composable
private fun ResidueFolderHeading(
    folder: ResidueScope,
    summary: ResidueFolderSummary,
    open: Boolean,
    expandable: Boolean,
    onToggle: () -> Unit,
    delete: (() -> Unit)?,
    deleteEnabled: Boolean,
) {
    val view = LocalView.current
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clickable(enabled = expandable) {
                        clickHaptic(view)
                        onToggle()
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                // The arrow is absent rather than disabled over a folder with nothing in it: an
                // invitation to a list that is not there is worse than no arrow at all.
                if (expandable) {
                    Icon(
                        imageVector = if (open) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Text(
                    text = stringResource(folder.titleRes),
                    style = MaterialTheme.typography.titleSmall,
                    fontFamily = FontFamily.Monospace,
                )
            }
            delete?.let { onDelete ->
                ResidueDeleteButton(
                    description = stringResource(
                        if (folder.emptiedByGlob) {
                            R.string.residue_folder_clear_desc
                        } else {
                            R.string.residue_folder_clear_named_desc
                        },
                        folder.path,
                    ),
                    enabled = deleteEnabled,
                    onDelete = onDelete,
                )
            }
        }
        // What the folder holds, in the folder's own words for it: "empty", "none of the paths this app
        // writes is there", and "could not be listed" are three different claims about one directory, and
        // a heading that reduced them to one word would be the reading this screen exists to avoid.
        Text(
            text = stringResource(summary.res, *summary.args.toTypedArray()),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (open) {
            Text(
                text = stringResource(folder.bodyRes),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/**
 * The cached p0 offset, which is the one heading on this screen that is not a folder.
 *
 * Shaped like the folders around it and deliberately not one of them. There is no directory to open and
 * nothing to list: one number, what it means, and the button that takes it away. What it keeps from the
 * folders is the part that matters to a reader - the heading always renders, and it always says what it
 * holds, so "nothing cached" is an answer somebody can find rather than a section that was not there.
 *
 * [entry] is the whole of the state, and the body is drawn open rather than behind an arrow: it is two
 * sentences about the only entry in the list that a person cannot find on the device themselves, and an
 * explanation of an invisible thing behind a tap is an explanation nobody reads.
 */
@Composable
private fun P0CacheHeading(
    entry: P0CacheEntry?,
    deleteEnabled: Boolean,
    onDelete: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.residue_scope_p0),
                style = MaterialTheme.typography.titleSmall,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.weight(1f),
            )
            // Like a folder's heading, and unlike a row: the button is there only when there is
            // something to take. A delete over an empty cache is a press that would do nothing and
            // report that it had.
            if (entry != null) {
                ResidueDeleteButton(
                    description = stringResource(R.string.residue_p0_delete),
                    enabled = deleteEnabled,
                    onDelete = onDelete,
                )
            }
        }
        val summary = entry?.summary() ?: ResidueFolderSummary(R.string.residue_p0_summary_none)
        Text(
            text = stringResource(summary.res, *summary.args.toTypedArray()),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = stringResource(R.string.residue_scope_p0_body),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/**
 * What a delete-all came to, from its two halves.
 *
 * The temp directory is emptied by glob and everything else by name, and the screen has one line for one
 * button - so the two are added up. A second command that never ran, or that no shell answered, is the
 * stronger answer and replaces the first: reporting "deleted 6 entries" over a half that was refused
 * would be the one lie this screen cannot afford.
 */
private fun combine(first: SweepOutcome, second: SweepOutcome?): SweepOutcome = when {
    second == null -> first
    second !is SweepOutcome.Done -> second
    first !is SweepOutcome.Done -> first
    else -> SweepOutcome.Done(
        found = first.found + second.found,
        left = first.left + second.left,
        complaint = listOf(first.complaint, second.complaint)
            .filter { it.isNotEmpty() }
            .joinToString(", "),
    )
}

/**
 * One entry that this app did not stage: its name, then everything that can honestly be said about it.
 *
 * Which is less than a staged row says, and deliberately so: the role is unknown by definition, and a
 * name whose stat was denied is reported as unreadable rather than left out of the list. What is worth
 * knowing here is the name, because the name is the whole of what a detector matches on.
 */
@Composable
private fun TempEntryRow(
    entry: TempEntry,
    deletable: Boolean = true,
    @StringRes roleRes: Int = R.string.residue_role_other,
    deleteEnabled: Boolean,
    onDelete: () -> Unit,
) {
    val context = LocalContext.current
    val at = entry.reading as? ResidueReading.Present
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = entry.name,
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = FontFamily.Monospace,
            )
            Text(
                text = stringResource(
                    R.string.residue_row_detail,
                    stringResource(roleRes),
                    tempEntrySizeLabel(context, entry),
                    StagedResidue.ageLabelOf(at?.modifiedAtMillis),
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (deletable) {
            ResidueDeleteButton(
                description = stringResource(R.string.residue_delete_row, entry.name),
                enabled = deleteEnabled,
                onDelete = onDelete,
            )
        }
    }
}

/** The size line for an entry, which for a folder or a denied stat is not a number at all. */
private fun tempEntrySizeLabel(context: Context, entry: TempEntry): String = when {
    entry.reading !is ResidueReading.Present -> context.getString(R.string.residue_size_unreadable)
    entry.isDirectory -> context.getString(R.string.residue_size_folder)
    else -> StagedResidue.sizeLabel(entry.reading.sizeBytes)
}

/** One such entry as a line of the copied list, which is pasted next to a report rather than read. */
private fun tempEntryLine(context: Context, entry: TempEntry): String {
    val at = entry.reading as? ResidueReading.Present
    return "${entry.name}\t${tempEntrySizeLabel(context, entry)}\t" +
        StagedResidue.ageLabelOf(at?.modifiedAtMillis) + "\t" +
        context.getString(R.string.residue_role_other)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TargetSelectionSheet(
    device: DeviceSnapshot,
    catalog: TargetCatalogUiState,
    onDismiss: () -> Unit,
    onRetry: () -> Unit,
    onNext: (PayloadChoice) -> Unit,
) {
    val context = LocalContext.current
    // Read once and written on every change: the answer is a standing preference, not a question for
    // this visit, and a sheet that forgot it would have to be corrected at every run - which is how
    // the wrong target gets picked.
    var showOnlyMyDevice by remember { mutableStateOf(AppPreferences.targetFitsDeviceOnly(context)) }
    var query by rememberSaveable { mutableStateOf("") }
    // Not remembered across visits and not stored: it is a way to find a payload of a kind, not a
    // setting, and a sheet that reopened filtered would hide the entries somebody came back for. Which
    // KernelSU this app will use is decided by the payload that gets picked, below - see
    // [rememberResolvedPayload].
    var flavorFilter by remember { mutableStateOf<KernelSuFlavor?>(null) }
    // The picked row, by [PayloadChoice.key]. One selection for both groups, because the sheet is one list to
    // the person reading it: a payload a source published and the chain that needs no payload are two ways to
    // root this phone, and the Next below starts whichever one is picked.
    var selectedKey by remember { mutableStateOf<String?>(null) }
    val view = LocalView.current
    // What a device-tier row would stage, resolved from the catalog this sheet already holds by the same call
    // the run makes ([resolveFor]) - so the row cannot name a payload the run would not use. Resolving fetches
    // nothing; the run's resolution is the one that downloads, and it is the one that refuses.
    // DirtyFrag keeps its own device tier. Timer entries are a different exploit family and must not
    // be resolved here, or the sheet says DirtyFrag stages the timer payload and the two CVEs become
    // one choice on screen. The timer entries are still listed as normal device payloads below.
    val dirtyFragProfiles = remember(catalog.profiles) {
        catalog.profiles.filterNot { it.isTimerPayload() || it.isUarPayload() }
    }
    val catalogEntries = remember(dirtyFragProfiles, device) {
        KernelSuFlavor.entries.associateWith { dirtyFragProfiles.resolveFor(device, it) }
    }
    // Whether that resolution is an answer at all. An empty profile list means "no entry for this phone" only
    // when the sources were read: a sheet opened while they are still being read, or after a read that failed,
    // has the same empty list, and calling that a fact about the phone is the kind of wrong answer this app
    // spends its comments refusing.
    val catalogRead = !catalog.loading && catalog.error == null
    // The flavours the chain's device tier has an entry for, and null while that is not known. This is what
    // takes a device-tier row off the sheet rather than drawing it over a sentence saying it stages nothing:
    // a row with no payload behind it can only lead to the run's own refusal, and the generic row under it is
    // what covers this phone instead. Null keeps both rows listed - see [visibleUniversalChoices].
    val deviceCoverage = if (catalogRead) {
        catalogEntries.filterValues { it != null }.keys
    } else {
        null
    }
    // The hiding tier's own version of that, and it comes down with the catalog read rather than from a
    // resolution here: its feed is a second file the sources publish, and the read that answers for it is
    // the ViewModel's. Null is "not read" as above, and the rows are listed on it - see
    // [visibleUniversalChoices].
    val susfsCoverage = if (catalogRead) catalog.susfsCoverage else null
    val rows = remember(
        catalog.profiles,
        showOnlyMyDevice,
        device,
        query,
        flavorFilter,
        deviceCoverage,
        susfsCoverage,
    ) {
        payloadRows(
            profiles = catalog.profiles,
            device = device,
            fitsDeviceOnly = showOnlyMyDevice,
            query = query,
            flavor = flavorFilter,
            deviceCoverage = deviceCoverage,
            susfsCoverage = susfsCoverage,
        )
    }
    val selected = rows.all.firstOrNull { it.key == selectedKey }

    // Preselect what the catalog prefers, so a device whose feed lists an exact kernel release
    // starts on that profile instead of an arbitrary three-part sibling. Only fills an empty
    // selection: a profile the user picked is never replaced by a catalog reload.
    LaunchedEffect(catalog.profiles) {
        if (selectedKey == null) {
            selectedKey = catalog.profiles.resolveFor(device)?.selectionId
        }
    }

    ModalBottomSheet(
        // Fully expanded, not peeking: the payloads above the fold are the ones a device actually
        // fits, and opening half-height hid them behind a swipe that looked like the list ending.
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        onDismissRequest = onDismiss,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    stringResource(R.string.select_device_title),
                    style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                    stringResource(R.string.select_device_description),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = showOnlyMyDevice,
                        role = Role.Checkbox,
                        onValueChange = { enabled ->
                            clickHaptic(view)
                            showOnlyMyDevice = enabled
                            AppPreferences.setTargetFitsDeviceOnly(context, enabled)
                            // Only a device row can be filtered away by this toggle, so only a device row is
                            // dropped from the selection: the universal rows are shown either way, and
                            // clearing the pick when it stays on the screen would be an answer to a
                            // question nobody asked.
                            if (enabled && (selected as? PayloadChoice.Device)?.profile?.matches(device) == false) {
                                selectedKey = null
                            }
                        },
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Checkbox(checked = showOnlyMyDevice, onCheckedChange = null)
                Text(stringResource(R.string.show_my_device_only), style = MaterialTheme.typography.titleMedium)
            }

            // The flavour, beside the other two ways of narrowing: what a candidate stages decides which
            // manager is built against it and which module root on boot puts back, so "show me the
            // KernelSU-Next payloads" is the question somebody arrives with. Any is the default so the
            // sheet opens on everything the sources carry.
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                FlavorFilterChip(
                    label = stringResource(R.string.target_flavor_any),
                    selected = flavorFilter == null,
                    onClick = { flavorFilter = null },
                )
                KernelSuFlavor.entries.forEach { flavor ->
                    FlavorFilterChip(
                        label = flavor.label,
                        selected = flavorFilter == flavor,
                        onClick = { flavorFilter = flavor },
                    )
                }
            }
            // What the name means, for whichever one is selected. The three are forks of one project
            // with the same three-letter abbreviation in all of them, and a chip row alone asks the
            // reader to already know which is which - which is how somebody installs the manager of a
            // kernel they are not running. Shown only under a selection, because "Any" is not a flavour
            // and has nothing to describe.
            flavorFilter?.let { flavor ->
                Text(
                    text = stringResource(flavor.summaryRes),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            // Beside the toggle rather than over the list: with a dozen sources configured the sheet
            // can hold every device its catalogs know, and the row being looked for is found by name
            // long before it is found by scrolling.
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text(stringResource(R.string.target_search)) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = if (query.isEmpty()) {
                    null
                } else {
                    {
                        IconButton(onClick = {
                            clickHaptic(view)
                            query = ""
                        }) {
                            Icon(Icons.Rounded.Close, contentDescription = null)
                        }
                    }
                },
            )

            if (catalog.sourceFailures.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        stringResource(R.string.payload_sources_failed),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.error,
                    )
                    catalog.sourceFailures.forEach { failure ->
                        Text(
                            failure,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                }
            }

            LazyColumn(
                // The remaining height, not a fixed 480 dp: the controls above this list and the
                // actions below it can want more than the sheet has, and when they do it is the
                // list that has to give - it is the one part of the sheet that scrolls, and the
                // row that must stay reachable is the one at the bottom. `fill = false` keeps a
                // short list short, so a tab with two entries still opens to a sheet that ends
                // where its content does rather than to one full of empty space.
                //
                // One list for both groups rather than one list per group: they are one list to the
                // person reading them, and two scrollables in a sheet are two places to look for a
                // row. The payloads come first and the universal rows after them, which is the order
                // they were in when this was two screens - the ordinary run at the top and the one
                // that needs nothing installed below it - and it is also the order a long catalog
                // wants: six universal rows above the list would push every payload a person came
                // for off the fold, while below them they are one short scroll away.
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .selectableGroup(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                when {
                    catalog.loading -> item(key = SHEET_STATE_KEY) {
                        Box(
                            modifier = Modifier.fillMaxWidth().height(220.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            LoadingIndicator(color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                    catalog.error != null -> item(key = SHEET_STATE_KEY) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(catalog.error, color = MaterialTheme.colorScheme.error)
                            // This is the whole of what the read failed to give the sheet, which is why
                            // the universal rows are drawn above it: that path reads no catalog, so a
                            // failed read is not a reason to hide the one flow that still works on this
                            // phone.
                            AppActionButton(
                                AppAction(
                                    label = R.string.action_retry,
                                    role = AppActionRole.Priority,
                                ) { onRetry() },
                            )
                        }
                    }
                    // Which of the controls emptied the device group, said rather than left to be worked
                    // out - and with the way out of it under the sentence, since a search that matches
                    // nothing is one tap from a list that does.
                    rows.device.isEmpty() -> item(key = SHEET_STATE_KEY) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            // The most specific cause, named: a flavour with no payload for this phone is a
                            // different answer from a search that matches nothing, and the two want
                            // different next steps from the person reading.
                            Text(
                                text = if (rows.isEmpty) {
                                    when {
                                        query.isNotBlank() ->
                                            stringResource(R.string.no_matching_devices_query, query.trim())
                                        flavorFilter != null -> stringResource(
                                            R.string.no_matching_devices_flavor,
                                            flavorFilter!!.label,
                                        )
                                        else -> stringResource(R.string.no_matching_devices)
                                    }
                                } else {
                                    // Only the device group is empty, which is the ordinary state on a phone
                                    // no source has an entry for. The rows above are the answer to it, so
                                    // this says what is missing rather than that nothing matches.
                                    stringResource(R.string.payload_no_device_rows)
                                },
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            AppActionButton(
                                AppAction(
                                    label = R.string.target_show_everything,
                                    role = AppActionRole.Priority,
                                ) {
                                    clickHaptic(view)
                                    query = ""
                                    flavorFilter = null
                                    showOnlyMyDevice = false
                                    AppPreferences.setTargetFitsDeviceOnly(context, false)
                                },
                            )
                        }
                    }
                    else -> {
                        val uarRows = rows.device.filter { it.profile.isUarPayload() }
                        val timerRows = rows.device.filter { it.profile.isTimerPayload() }
                        val payloadRows = rows.device.filterNot {
                            it.profile.isTimerPayload() || it.profile.isUarPayload()
                        }
                        if (uarRows.isNotEmpty()) {
                            item(key = SHEET_UAR_GROUP_KEY) {
                                PayloadGroupHeader(
                                    title = UarVulnerability.CVE,
                                    detail = stringResource(R.string.payload_group_uar),
                                )
                            }
                            items(uarRows, key = { it.key }) { choice ->
                                DevicePayloadRow(
                                    profile = choice.profile,
                                    selected = selectedKey == choice.key,
                                    device = device,
                                    onSelect = {
                                        clickHaptic(view)
                                        selectedKey = choice.key
                                    },
                                )
                            }
                        }
                        if (timerRows.isNotEmpty()) {
                            item(key = SHEET_TIMER_GROUP_KEY) {
                                PayloadGroupHeader(
                                    title = TimerVulnerability.CVE,
                                    detail = stringResource(R.string.payload_group_timer),
                                )
                            }
                            items(timerRows, key = { it.key }) { choice ->
                                DevicePayloadRow(
                                    profile = choice.profile,
                                    selected = selectedKey == choice.key,
                                    device = device,
                                    onSelect = {
                                        clickHaptic(view)
                                        selectedKey = choice.key
                                    },
                                )
                            }
                        }
                        if (payloadRows.isNotEmpty()) {
                            item(key = SHEET_DEVICE_GROUP_KEY) {
                                PayloadGroupHeader(
                                    // The flow's own name, which is the same name the run this row starts writes
                                    // into its record - the sheet and the history agree because there is one name
                                    // rather than two that have to be kept in step by hand.
                                    title = RunKind.Payload.flowName,
                                    detail = stringResource(R.string.payload_group_device),
                                )
                            }
                            items(payloadRows, key = { it.key }) { choice ->
                                DevicePayloadRow(
                                    profile = choice.profile,
                                    selected = selectedKey == choice.key,
                                    device = device,
                                    onSelect = {
                                        clickHaptic(view)
                                        selectedKey = choice.key
                                    },
                                )
                            }
                        }
                    }
                }

                // Always listed, whatever the device toggle says and whatever a catalog read did: this
                // group is not published by a source, so nothing above it has a claim on it. That is
                // the whole of the "always shown" rule, and it is the reason a phone whose catalog
                // matched nothing - or failed to load at all - can still be rooted from this sheet.
                if (rows.universal.isNotEmpty()) {
                    item(key = SHEET_UNIVERSAL_GROUP_KEY) {
                        PayloadGroupHeader(
                            // The exploit and its CVE, not "universal root" - that name claimed something
                            // about the phone, and this chain needs a payload like every other row here; what
                            // it does not need is a helper, a temporary root or Shizuku. The name comes off
                            // the flow, so the header here, the record this run writes and the shade it posts
                            // are one string rather than three copies of it.
                            title = RunKind.Universal.flowName,
                            detail = stringResource(R.string.payload_group_universal_detail),
                        )
                    }
                    items(rows.universal, key = { it.key }) { choice ->
                        UniversalPayloadRow(
                            choice = choice,
                            selected = selectedKey == choice.key,
                            // What the device tier would stage, resolved from the catalog this sheet holds -
                            // and never null for a device row that is listed: the row is only on the sheet
                            // when that resolution found something.
                            entry = catalogEntries[choice.flavor],
                            onSelect = {
                                clickHaptic(view)
                                selectedKey = choice.key
                            },
                        )
                    }
                }
            }

            HorizontalDivider()
            AppDialogActions(
                listOf(
                    AppAction(R.string.action_cancel) {
                        clickHaptic(view)
                        onDismiss()
                    },
                    AppAction(
                        label = R.string.action_next,
                        role = AppActionRole.Priority,
                        enabled = selected != null,
                    ) {
                        clickHaptic(view)
                        // Whichever kind is picked, this screen's part is over here: a device payload goes to
                        // the run-plan confirmation, and a universal row to the run itself, which resolves
                        // its own payload and refuses before it downloads if it cannot have it.
                        selected?.let(onNext)
                    },
                ),
            )
        }
    }
}

/**
 * Keys for the list's own items the two group labels and the one state that stands in for the device rows.
 *
 * The three states share a key because only one of them is ever composed: they are the branches of one
 * `when`, and a list can no more hold two of them than it can hold two device groups.
 */
private const val SHEET_UNIVERSAL_GROUP_KEY = "sheet:universal-group"
private const val SHEET_UAR_GROUP_KEY = "sheet:uar-group"
private const val SHEET_TIMER_GROUP_KEY = "sheet:timer-group"
private const val SHEET_DEVICE_GROUP_KEY = "sheet:device-group"
private const val SHEET_STATE_KEY = "sheet:state"

/**
 * A label over one of the list's two groups, with a line of its own when the group needs introducing.
 *
 * The sheet's title says "choose a payload", and this list holds two kinds of thing that answer it: what the
 * sources published for a device, and the chain that needs nothing installed. A reader who cannot see which
 * rows are which cannot use the choice - the two produce runs that look alike on the next screen - so each
 * group says what it is before its first row.
 */
@Composable
private fun PayloadGroupHeader(title: String, detail: String? = null) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(title, style = MaterialTheme.typography.titleSmall)
        detail?.let {
            Text(
                it,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/**
 * One device payload: its own name, what it matches on this phone, the KernelSU it stages and where it came
 * from.
 *
 * The markup is the row this sheet has always drawn, moved out of the list and given a name. It moved because
 * that list now holds two kinds of row and a `when` over the two inside it would have buried a body this size
 * two levels deeper than the choice it belongs to.
 */
@Composable
private fun DevicePayloadRow(
    profile: TargetProfile,
    selected: Boolean,
    device: DeviceSnapshot,
    onSelect: () -> Unit,
) {
    val matchingModel = profile.models.firstOrNull {
        it.equals(device.model, ignoreCase = true)
    }
    val modelLabel = matchingModel ?: profile.models.take(3).joinToString().let {
        if (profile.models.size > 3) "$it +${profile.models.size - 3}" else it
    }
    // Regional siblings share a model and a three-part kernel version, so the
    // only thing telling them apart in this list is whether the feed ties the
    // profile to this build's full release.
    val kernelMatch = profile.kernelMatch(device)
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = if (selected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectable(
                    selected = selected,
                    role = Role.RadioButton,
                    onClick = onSelect,
                )
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RadioButton(selected = selected, onClick = null)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    profile.displayName,
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    modelLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    when (kernelMatch) {
                        KernelMatch.Exact ->
                            stringResource(R.string.kernel_match_exact)
                        KernelMatch.Version -> stringResource(
                            R.string.kernel_match_version,
                            device.kernelVersion,
                        )
                        KernelMatch.None ->
                            stringResource(R.string.kernel_match_none)
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = when (kernelMatch) {
                        KernelMatch.Exact -> MaterialTheme.colorScheme.primary
                        KernelMatch.Version -> MaterialTheme.colorScheme.onSurfaceVariant
                        KernelMatch.None -> MaterialTheme.colorScheme.error
                    },
                )
                // What the run this candidate would start stages - the KernelSU
                // whose manager is the one built against it. It is the fact the
                // manager offer is derived from, so it belongs where the choice is
                // made rather than in Settings after the fact, and a sibling that
                // declares nothing says so instead of leaving the gap unexplained.
                Text(
                    text = profile.kernelSuVersion?.let { version ->
                        stringResource(
                            R.string.target_loads_kernelsu,
                            profile.flavor.label,
                            version,
                        )
                    } ?: stringResource(
                        R.string.target_loads_kernelsu_unknown,
                        profile.flavor.label,
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (profile.sourceLabel.isNotEmpty()) {
                    Text(
                        profile.sourceLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

/**
 * One universal row: which KernelSU, which payload, and for the device tier what it would stage.
 *
 * The group header above already said the rest, so the row leads with the flavour: three rows a person picks
 * between by which KernelSU they want, and a row that repeated the exploit's name three times would be noise
 * in the one place the difference between the rows matters.
 *
 * [entry] is the device tier's whole story: the row names the payload the run would stage, and a flavour the
 * read sources have no entry for is not listed at all - the sheet drops that row rather than drawing it over a
 * sentence saying it stages nothing, because a row whose only outcome is the run's own refusal is a tap and a
 * run's first steps spent to be told what the sheet could have said by leaving it out. Before the sources were
 * read the row says nothing about the entry at all: the absent entry is then the app's own missing data, and
 * naming it as the phone's would be the app blaming the device for a network it never made.
 */
@Composable
private fun UniversalPayloadRow(
    choice: PayloadChoice.Universal,
    selected: Boolean,
    entry: TargetProfile?,
    onSelect: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = if (selected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest
        },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectable(
                    selected = selected,
                    role = Role.RadioButton,
                    onClick = onSelect,
                )
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RadioButton(selected = selected, onClick = null)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    choice.flavor.label,
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = stringResource(
                        when (choice.tier) {
                            PayloadTier.Device -> R.string.universal_choice_device
                            PayloadTier.Generic -> R.string.universal_choice_generic
                            PayloadTier.Susfs -> R.string.universal_choice_susfs
                        },
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                // The hiding row says what it is instead of only where it comes from, because the two rows
                // above and below it are the same flavour and the same daemon - the suffix is the only thing
                // on the screen that distinguishes them, and "SUSFS" is not a word the sheet has used before.
                if (choice.tier == PayloadTier.Susfs) {
                    Text(
                        stringResource(R.string.universal_choice_susfs_note),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (choice.tier == PayloadTier.Device && entry != null) {
                    Text(
                        stringResource(R.string.universal_choice_stages, entry.displayName),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

/**
 * Everything the run-plan dialog reports: which target the app would pick, which transport it
 * would use, and the environment and ceilings that go with them.
 */
private data class RunPlanDisplay(
    val deviceLabel: String,
    val targetLabel: String?,
    val sourceLabel: String?,
    val unresolvedNote: String?,
    val freshSession: Boolean,
    val shizuku: Boolean,
    val payloadMode: PayloadMode,
    val partitionReadOnly: Boolean,
    val cachedOffset: String?,
    val plan: ExploitPlan,
)

/**
 * What is cached for offline use, and the way to get rid of it.
 *
 * The digests are shown because they are the reason to trust the cache at all: every one of them is
 * checked again before a run uses the files, so what is displayed here is what will be enforced.
 */
@Composable
private fun CachedPayloadDialog(
    cached: CachedPayload?,
    onForget: () -> Unit,
    onDismiss: () -> Unit,
) {
    val view = LocalView.current
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Rounded.DownloadForOffline, contentDescription = null) },
        title = {
            DialogDimAmount(0.34f)
            Text(stringResource(R.string.cached_payload_title))
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (cached == null) {
                    Text(stringResource(R.string.settings_cached_payload_none))
                } else {
                    // The name first and the id under it, which together are what the settings row
                    // used to carry on one line of value - and the id is here in full, in the place
                    // where a long precise string costs nothing.
                    RunPlanRow(
                        stringResource(R.string.cached_payload_device),
                        cached.displayName,
                        first = true,
                    )
                    RunPlanRow(stringResource(R.string.cached_payload_profile), cached.profileId)
                    RunPlanRow(
                        stringResource(R.string.cached_payload_exploit_sha),
                        cached.exploit.sha256 ?: stringResource(R.string.cached_payload_no_digest),
                    )
                    RunPlanRow(
                        stringResource(R.string.cached_payload_kernelsu_sha),
                        cached.kernelSu.sha256 ?: stringResource(R.string.cached_payload_no_digest),
                    )
                    Text(
                        stringResource(R.string.cached_payload_note),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        },
        // Close is filled because it is the way out of a dialog that exists to be read; Forget is the
        // one answer here that discards something the app is holding, so it wears the error colours and
        // is offered only when there is something to discard.
        confirmButton = {
            AppDialogActions(
                listOfNotNull(
                    AppAction(R.string.action_close, AppActionRole.Priority) {
                        clickHaptic(view)
                        onDismiss()
                    },
                    if (cached != null) {
                        AppAction(R.string.cached_payload_forget, AppActionRole.Destructive) {
                            clickHaptic(view)
                            onForget()
                        }
                    } else {
                        null
                    },
                ),
            )
        },
        dismissButton = null,
    )
}

/**
 * Shows what a run will be handed before it is started, so a run that ends at a ceiling says so
 * here first. Every value comes from the same constants the run uses.
 */
@Composable
private fun RunPlanDialog(
    display: RunPlanDisplay,
    onDismiss: () -> Unit,
) {
    val view = LocalView.current
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Rounded.Schedule, contentDescription = null) },
        title = {
            DialogDimAmount(0.34f)
            Text(stringResource(R.string.run_plan_title))
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                RunPlanRow(stringResource(R.string.run_plan_device), display.deviceLabel, first = true)
                RunPlanRow(
                    stringResource(R.string.run_plan_target),
                    display.targetLabel ?: display.unresolvedNote.orEmpty(),
                )
                // Always shown, even with nothing to put in it. It used to be dropped when the profile
                // had no source, which made a cached run look like a target from nowhere - and the
                // question "which catalog is this from" is exactly the one the row is for.
                RunPlanRow(
                    stringResource(R.string.run_plan_source),
                    display.sourceLabel
                        ?: stringResource(R.string.run_plan_source_none),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_transport),
                    stringResource(
                        if (display.shizuku) R.string.run_plan_transport_shizuku
                        else R.string.run_plan_transport_direct,
                    ),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_boot_settle),
                    BootSettle.label(display.plan.bootSettleSeconds),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_payload_mode),
                    stringResource(
                        if (display.payloadMode == PayloadMode.Offline) {
                            R.string.settings_payload_mode_offline
                        } else {
                            R.string.settings_payload_mode_online
                        },
                    ),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_partition_read_only),
                    stringResource(
                        if (display.partitionReadOnly) R.string.run_plan_partition_read_only_on
                        else R.string.run_plan_partition_read_only_off,
                    ),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_session),
                    stringResource(
                        if (display.freshSession) R.string.run_plan_fresh_yes
                        else R.string.run_plan_fresh_no,
                    ),
                )
                RunPlanSection(stringResource(R.string.run_plan_variables))
                // Where these come from, said where they are shown. The second wording is the one this
                // feature exists for: once the app supplies any of them, "set by the payload profile, not
                // by this app" would be a lie about the run in front of the reader.
                Text(
                    stringResource(
                        if (display.plan.routePolicy.anyFromApp) {
                            R.string.run_plan_variables_note_overridden
                        } else {
                            R.string.run_plan_variables_note
                        },
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                // The values a user can move, as rows carrying the side that chose them - the half of the
                // answer the raw variables below cannot give. Their values still come from the
                // environment the run is handed, so a row cannot show a number the payload never gets.
                val policy = display.plan.routePolicy
                RunPlanRow(
                    stringResource(R.string.run_plan_attempts),
                    display.plan.environment["EXPLOIT_ATTEMPTS"]
                        ?: policy.policy.attempts.toString(),
                    note = originNote(policy.attemptsOrigin),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_attempt_timeout),
                    display.plan.environment["EXPLOIT_ATTEMPT_TIMEOUT_SEC"]
                        ?: stringResource(R.string.run_plan_value_not_applied),
                    note = originNote(policy.attemptTimeoutOrigin),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_slide_route),
                    display.plan.environment["SLIDE_SOURCE"]
                        ?: stringResource(R.string.run_plan_value_payload_default),
                    note = originNote(policy.slideRouteOrigin),
                )
                // Read out of the environment rather than out of the policy like the attempts row is,
                // because "the payload's own" has no number to print: the row's two states are a base in
                // milliseconds and the absence of a base, and the environment is where that absence is.
                val windowUsec = display.plan.environment[ExploitRoutePolicy.P0_WINDOW_DELAY_ENV]
                    ?.toIntOrNull()
                RunPlanRow(
                    stringResource(R.string.run_plan_p0_window),
                    windowUsec?.let { stringResource(R.string.run_plan_p0_window_value, it / 1000) }
                        ?: stringResource(R.string.run_plan_value_payload_default),
                    note = originNote(policy.p0WindowOrigin),
                )
                val otherVariables = display.plan.environment
                    .filterKeys { it !in ExploitRoutePolicy.OVERRIDABLE_ENV_NAMES }
                if (otherVariables.isEmpty()) {
                    // Reachable only for a fresh session, whose environment is its one attempt: the
                    // wording used to promise "the payload uses its own defaults", which is the opposite
                    // of what that case does.
                    RunPlanMonospace(stringResource(R.string.run_plan_variables_none))
                } else {
                    otherVariables.forEach { (name, value) ->
                        RunPlanMonospace("$name=$value")
                    }
                }
                if (display.plan.shizukuArguments.isNotEmpty()) {
                    RunPlanSection(stringResource(R.string.run_plan_shizuku_arguments))
                    display.plan.shizukuArguments.forEach { (name, value) ->
                        RunPlanMonospace("$name=$value")
                    }
                }
                RunPlanRow(
                    stringResource(R.string.run_plan_cached_offset),
                    display.cachedOffset
                        ?: stringResource(R.string.run_plan_cached_offset_none),
                )
                RunPlanSection(stringResource(R.string.run_plan_limits))
                Text(
                    stringResource(R.string.run_plan_limits_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_stall),
                    display.plan.stallLimitMillis
                        ?.let(::formatDuration)
                        ?: stringResource(R.string.run_plan_stall_none),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_total),
                    formatDuration(display.plan.totalLimitMillis),
                )
                RunPlanRow(
                    stringResource(R.string.run_plan_helper),
                    formatDuration(display.plan.helperLimitMillis),
                )
                Text(
                    stringResource(R.string.run_plan_footnote),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            AppDialogActions(
                listOf(
                    AppAction(R.string.action_close, AppActionRole.Priority) {
                        clickHaptic(view)
                        onDismiss()
                    },
                ),
            )
        },
        dismissButton = null,
    )
}

/**
 * The three ceilings, all in one dialog.
 *
 * One dialog rather than a menu per row: they are three answers to one question - how long this app lets
 * a run go on - and a value only makes sense beside the other two. Each group says what it does and, for
 * the two that have one, the rule that can override the choice: a fresh session keeps the app's own hour
 * whatever the whole-run setting says, and a stall limit is never applied to one.
 */
@Composable
private fun RunLimitsDialog(
    limits: RunLimitsSettings,
    override: ExploitOverrideSettings,
    onChanged: (RunLimit, Int) -> Unit,
    onOverrideChanged: (ExploitOverrideSettings) -> Unit,
    onReset: () -> Unit,
    onDismiss: () -> Unit,
) {
    val view = LocalView.current
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Rounded.Timer, contentDescription = null) },
        title = {
            DialogDimAmount(0.34f)
            Text(stringResource(R.string.run_limits_title))
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                RunLimitGroup(
                    title = stringResource(R.string.run_limits_total),
                    note = stringResource(R.string.run_limits_total_note),
                    limit = RunLimit.Total,
                    selected = limits.totalSeconds,
                    onChanged = onChanged,
                )
                RunLimitGroup(
                    title = stringResource(R.string.run_limits_stall),
                    note = stringResource(R.string.run_limits_stall_note),
                    limit = RunLimit.Stall,
                    selected = limits.stallSeconds,
                    onChanged = onChanged,
                )
                RunLimitGroup(
                    title = stringResource(R.string.run_limits_helper),
                    note = stringResource(R.string.run_limits_helper_note),
                    limit = RunLimit.Helper,
                    selected = limits.helperSeconds,
                    onChanged = onChanged,
                )
                // The other half of the answer: the payload's numbers, handed over as its own variables.
                //
                // The switch that used to sit here - and the four pickers behind it, for the attempt
                // budget, the attempt timeout, the slide route and the p0 window - is gone. Those are the
                // payload's numbers and nothing this app may move: the official app hands over three fixed
                // values and a cached offset, and a value we invent is one the payload was never validated
                // with, on the one path where being wrong is a run that dies instead of rooting. See
                // [ExploitEnvironmentTest] for the rule and [ExploitOverride.resolve] for its other half.
                Text(
                    stringResource(R.string.run_limits_payload_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
        },
        // Close leads and Reset follows it. Reset is the "other" action - not the way out of the
        // dialog, and the one thing here that changes more than the value just tapped - but it is not
        // destructive: it puts the three ceilings back to their defaults, and every one of them is a tap
        // away from being moved again.
        confirmButton = {
            AppDialogActions(
                listOf(
                    AppAction(R.string.action_close, AppActionRole.Priority) {
                        clickHaptic(view)
                        onDismiss()
                    },
                    AppAction(R.string.run_limits_reset) {
                        clickHaptic(view)
                        onReset()
                    },
                ),
            )
        },
        dismissButton = null,
    )
}

@Composable
private fun RunLimitGroup(
    title: String,
    note: String,
    limit: RunLimit,
    selected: Int,
    onChanged: (RunLimit, Int) -> Unit,
) {
    val view = LocalView.current
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 8.dp))
        Text(
            note,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        // A wrapped row of choices rather than a menu: three values fit on one line, six do not, and a
        // scrollable list of six per group would bury the value in use.
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            RunLimits.options(limit).forEach { seconds ->
                FilterChip(
                    selected = seconds == selected,
                    onClick = {
                        clickHaptic(view)
                        onChanged(limit, seconds)
                    },
                    label = { Text(RunLimits.label(seconds)) },
                )
            }
        }
    }
}

/**
 * The opt-in half of this dialog: the app's own numbers for the payload's exploit.
 *
 * A switch and then nothing until it is on, because the off state is not a choice among values - it is
 * the payload's numbers, which is what every shipped target was validated with, and putting three more
 * pickers in front of someone who does not want them is how a settings screen turns into a wall. The
 * note says what turning it on actually does, including the case where it does not apply at all.
 */
@Composable
private fun ExploitOverrideGroup(
    override: ExploitOverrideSettings,
    onChanged: (ExploitOverrideSettings) -> Unit,
) {
    val view = LocalView.current
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        HorizontalDivider(
            modifier = Modifier.padding(top = 10.dp, bottom = 6.dp),
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                stringResource(R.string.run_limits_override),
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
            )
            Switch(
                checked = override.enabled,
                onCheckedChange = { enabled ->
                    clickHaptic(view)
                    onChanged(override.copy(enabled = enabled))
                },
            )
        }
        Text(
            stringResource(R.string.run_limits_override_note),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (!override.enabled) return
        OverrideChoiceGroup(
            title = stringResource(R.string.run_limits_override_attempts),
            options = ExploitOverride.allowedAttempts,
            selected = override.attempts,
            label = { it.toString() },
            onSelected = { onChanged(override.copy(attempts = it)) },
        )
        OverrideChoiceGroup(
            title = stringResource(R.string.run_limits_override_timeout),
            options = ExploitOverride.allowedTimeouts,
            selected = override.attemptTimeoutSec,
            label = { RunLimits.label(it) },
            onSelected = { onChanged(override.copy(attemptTimeoutSec = it)) },
        )
        OverrideChoiceGroup(
            title = stringResource(R.string.run_limits_override_route),
            options = ExploitOverride.allowedRoutes,
            selected = override.slideRoute,
            label = { stringResource(routeLabelRes(it)) },
            onSelected = { onChanged(override.copy(slideRoute = it)) },
        )
        OverrideChoiceGroup(
            title = stringResource(R.string.run_limits_override_window),
            options = ExploitOverride.p0WindowDelayChoices,
            selected = override.p0WindowDelayUsec,
            label = { p0WindowDelayLabel(it) },
            onSelected = { onChanged(override.copy(p0WindowDelayUsec = it)) },
        )
    }
}

/** One value of the override, as a wrapped row of chips joined by a single label. */
@Composable
private fun <T> OverrideChoiceGroup(
    title: String,
    options: List<T>,
    selected: T,
    label: @Composable (T) -> String,
    onSelected: (T) -> Unit,
) {
    val view = LocalView.current
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 6.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            options.forEach { option ->
                FilterChip(
                    selected = option == selected,
                    onClick = {
                        clickHaptic(view)
                        onSelected(option)
                    },
                    label = { Text(label(option)) },
                )
            }
        }
    }
}

/** Who chose one of the three overridable values, as the plan's note line words it. */
@Composable
private fun originNote(origin: PolicyOrigin): String = stringResource(
    when (origin) {
        PolicyOrigin.Payload -> R.string.run_plan_from_payload
        PolicyOrigin.App -> R.string.run_plan_from_app
        PolicyOrigin.FreshSession -> R.string.run_plan_from_fresh_session
    },
)

/**
 * The settings label for a p0 window base: the payload's own, or the base in milliseconds.
 *
 * Milliseconds rather than the microseconds the payload takes, because 50000 is a number nobody reads
 * and 50 ms is the pacing everyone already talks about. The value handed over is still the microsecond
 * one - this is the label, and the plan prints the number the run actually gets.
 */
@Composable
private fun p0WindowDelayLabel(usec: Int?): String = if (usec == null) {
    stringResource(R.string.run_limits_window_default)
} else {
    stringResource(R.string.run_limits_window_value, usec / 1000)
}

/** The settings label for a route: the two raw tokens stay as the payload spells them. */
private fun routeLabelRes(route: SlideRoute): Int = when (route) {
    SlideRoute.Default -> R.string.run_limits_route_default
    SlideRoute.Auto -> R.string.run_limits_route_auto
    SlideRoute.Tracefs -> R.string.run_limits_route_tracefs
    SlideRoute.Legacy -> R.string.run_limits_route_legacy
}

/**
 * One row of the plan: its name, its value, and the hairline that separates it from the next.
 *
 * The line is what makes this a list rather than a paragraph. Fourteen label-and-value pairs stacked
 * with nothing between them read as one block, and the pair a reader is looking for is the one they
 * have to hunt through; a rule per row is what lets the eye run down the names instead.
 */
@Composable
private fun RunPlanRow(
    label: String,
    value: String,
    note: String? = null,
    first: Boolean = false,
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        if (!first) {
            HorizontalDivider(
                modifier = Modifier.padding(bottom = 6.dp),
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
            )
        }
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(value, style = MaterialTheme.typography.bodyMedium)
        // Under the value rather than beside it: the value is the thing being read, and the note is the
        // answer to the question it raises.
        if (note != null) {
            Text(
                note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RunPlanSection(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleSmall,
        modifier = Modifier.padding(top = 4.dp),
    )
}

@Composable
private fun RunPlanMonospace(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.bodySmall,
        fontFamily = FontFamily.Monospace,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

private fun formatDuration(millis: Long): String {
    val seconds = millis / 1000
    return when {
        seconds % 3600 == 0L -> "${seconds / 3600} h"
        seconds % 60 == 0L -> "${seconds / 60} min"
        else -> "$seconds s"
    }
}

/**
 * Import, replace, or drop the payload used in place of the downloaded exploit. The file is copied
 * into app storage here rather than referenced by URI, so an unattended run at boot can use it.
 */
@Composable
private fun LocalPayloadDialog(
    initialName: String?,
    onDismiss: () -> Unit,
    onNameChanged: (String?) -> Unit,
) {
    val context = LocalContext.current
    val view = LocalView.current
    var name by remember(initialName) { mutableStateOf(initialName) }
    var error by remember { mutableStateOf<String?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        runCatching { LocalPayload.import(context, uri) }
            .onSuccess { imported ->
                name = imported
                error = null
                onNameChanged(imported)
            }
            .onFailure { failure ->
                // The previously imported payload is still in place; only the message changes.
                error = failure.message ?: failure.javaClass.simpleName
            }
    }
    val current = name
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Rounded.UploadFile, contentDescription = null) },
        title = {
            DialogDimAmount(0.34f)
            Text(stringResource(R.string.local_payload_title))
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    if (current == null) {
                        stringResource(R.string.local_payload_summary_none)
                    } else {
                        stringResource(R.string.local_payload_summary_set, current)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (error != null) {
                    Text(
                        error.orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
        },
        // Choosing is the recommended answer even though it does not close the dialog - the picker is
        // launched and the result comes back here - because the question this dialog asks is which file
        // to use, and picking one is the answer to it. Remove is the one answer that discards something
        // this app holds, so it wears the error colours and is offered only when there is a file to
        // remove.
        confirmButton = {
            AppDialogActions(
                listOfNotNull(
                    AppAction(
                        label = if (current == null) {
                            R.string.local_payload_choose
                        } else {
                            R.string.local_payload_replace
                        },
                        role = AppActionRole.Priority,
                    ) {
                        clickHaptic(view)
                        // Some providers report .so files as octet-stream and others as nothing usable, so
                        // the picker is left unfiltered and the import validates what comes back.
                        picker.launch(
                            arrayOf("application/octet-stream", "application/x-sharedlib", "*/*"),
                        )
                    },
                    AppAction(R.string.action_cancel) {
                        clickHaptic(view)
                        onDismiss()
                    },
                    if (current != null) {
                        AppAction(R.string.local_payload_remove, AppActionRole.Destructive) {
                            clickHaptic(view)
                            LocalPayload.clear(context)
                            name = null
                            error = null
                            onNameChanged(null)
                        }
                    } else {
                        null
                    },
                ),
            )
        },
        dismissButton = null,
    )
}

@Composable
private fun PayloadSourcesEditor(
    padding: PaddingValues,
    device: DeviceSnapshot,
    initialSources: List<PayloadSource>,
    onDismiss: () -> Unit,
    onSave: (List<PayloadSource>) -> Unit,
) {
    val context = LocalContext.current
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    var sources by remember(initialSources) { mutableStateOf(initialSources) }
    var showAddSource by remember { mutableStateOf(false) }
    var pinError by remember { mutableStateOf<String?>(null) }
    // The pin is a choice of revision, so the lock opens a picker around one source rather than
    // pinning to whatever the branch happens to point at the moment it is tapped.
    var revisionTarget by remember { mutableStateOf<PayloadSource?>(null) }
    // What each source was found to read, keyed by source id and kept for the life of the sheet.
    // Keying by id is what makes the add form work: a repository that failed to read leaves its
    // failure under that candidate id, so editing the field clears the message without any extra
    // state, and the entry a successful check stored is the one the added row then shows.
    var checks by remember { mutableStateOf<Map<String, Result<SourceCoverage>>>(emptyMap()) }
    var checking by remember { mutableStateOf<String?>(null) }
    var repository by remember { mutableStateOf("") }
    var branch by remember { mutableStateOf(PayloadSource.DEFAULT_BRANCH) }
    var duplicate by remember { mutableStateOf(false) }

    // Reading a source is also how it is validated: an unreachable repository, a missing manifest,
    // or a schema this app cannot read must not reach the saved list, where it would sit failing on
    // every later load. Shared with the row action, since both ask what a source actually covers.
    fun checkSource(source: PayloadSource, onCovered: () -> Unit = {}) {
        scope.launch {
            checking = source.id
            // Cancellable: the row this check belongs to can be removed, or the sheet closed, while
            // the read is out - and the failure branch of the result is what the row then shows.
            val outcome = runCatchingCancellable {
                withContext(Dispatchers.IO) { PayloadRepository(context).inspect(source, device) }
            }
            checks = checks + (source.id to outcome)
            checking = null
            if (outcome.isSuccess) onCovered()
        }
    }
    // No rule about the shape of what is typed here on purpose. A pattern cannot tell a repository that
    // exists from one that does not, so a half-typed owner only means the app argues with a form the
    // user has not finished; the read that adding a source performs is the thing that can tell, and it
    // reports what it found. The fields show examples instead of enforcing a format.
    val candidate = remember(repository, branch) { PayloadSource.create(repository, branch) }
    val candidateCheck = candidate?.let { checks[it.id] }
    val addError = candidateCheck?.exceptionOrNull()?.let {
        stringResource(
            R.string.payload_source_check_failed,
            it.message ?: it.javaClass.simpleName,
        )
    } ?: if (duplicate) {
        stringResource(R.string.payload_source_duplicate)
    } else {
        null
    }
    val enabledCount = sources.count { it.enabled }
    // The picker takes the whole screen rather than sitting above the list, so the one scroll this
    // content needs moves with it: the picker is taller than the space above a keyboard and scrolls as
    // a whole, while the list scrolls inside a fixed frame and leaves the form above it alone.
    val revisionPickerOpen = revisionTarget != null
    // Content in this app's own window, and deliberately neither a dialog nor a bottom sheet: both of
    // those are a second window, and a second window here was torn down and rebuilt as soon as the
    // form was typed into - the keyboard went with it, once per character. Nothing below can tear a
    // window down, so the cursor keeps its input connection however often this recomposes.
    //
    // Back leaves the editor, or steps out of the revision picker inside it first: the picker is a
    // step within this screen, and back must not skip both.
    BackHandler {
        if (revisionPickerOpen) revisionTarget = null else onDismiss()
    }
    // The bar goes with it, because this is a step and not a page: it takes the window, and the pill sat on
    // the footer - Cancel and Save were both behind it, on a screen whose list is short enough to have
    // nothing to scroll the bar away with. Claimed for as long as this is composed, so however the screen is
    // left - saved, cancelled, or back - the bar that comes back is the one the page underneath wants.
    FullScreenStep()
    Surface(
        modifier = Modifier.fillMaxSize().padding(padding),
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                // The keyboard is the one inset this screen has to answer for itself: it takes the
                // space the footer needs, and the list above gives it up rather than scrolling under
                // the keys.
                .imePadding()
                .then(
                    if (revisionPickerOpen) {
                        Modifier.verticalScroll(rememberScrollState())
                    } else {
                        Modifier
                    },
                )
                .padding(horizontal = 20.dp)
                .padding(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Inside the same dialog rather than a second one: two of them would fight over the same
            // dismiss and back handling, and this one is the host the add form above needs anyway.
            revisionTarget?.let { target ->
                RevisionPicker(
                    source = target,
                    device = device,
                    onBack = { revisionTarget = null },
                    onPick = { commit ->
                        clickHaptic(view)
                        revisionTarget = null
                        val updated = if (commit == null) {
                            sources.withSourceUnpinned(target.id)
                        } else {
                            sources.withSourcePinned(target.id, commit)
                        }
                        sources = updated
                        pinError = null
                        // What a revision serves is the question a pin raises, so the picked source
                        // is read again and its coverage replaces the previous one.
                        updated.firstOrNull { it.id == target.id }?.let { checkSource(it) }
                    },
                )
                return@Column
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(Icons.Rounded.Link, contentDescription = null)
                Text(
                    stringResource(R.string.payload_sources_title),
                    style = MaterialTheme.typography.headlineSmall,
                )
            }
            Text(
                stringResource(R.string.payload_sources_summary, enabledCount, sources.size),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            // Above the list and collapsed by default: a long list of added sources can then
            // never push it out of reach.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        clickHaptic(view)
                        showAddSource = !showAddSource
                    }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    stringResource(R.string.payload_source_add),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    if (showAddSource) {
                        Icons.Rounded.ExpandLess
                    } else {
                        Icons.Rounded.ExpandMore
                    },
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
            }

            if (showAddSource) {
                OutlinedTextField(
                    value = repository,
                    onValueChange = {
                        repository = it
                        duplicate = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = duplicate,
                    label = { Text(stringResource(R.string.payload_repository_label)) },
                    placeholder = { Text(PayloadSource.DEFAULT_REPOSITORY) },
                )
                OutlinedTextField(
                    value = branch,
                    onValueChange = {
                        branch = it
                        duplicate = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = false,
                    label = { Text(stringResource(R.string.payload_branch)) },
                    placeholder = { Text(PayloadSource.DEFAULT_BRANCH) },
                    supportingText = { Text(stringResource(R.string.payload_branch_hint)) },
                )
                addError?.let {
                    Text(
                        it,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                val candidateChecking = candidate != null && checking == candidate.id
                // The shared answer button, because this press has a slow half: the check runs before
                // anything is added, and the screen used to answer "is it working" by replacing this
                // button's icon with a spinner - which is [AppAction.progress], and is now drawn beside
                // the label rather than in place of the icon. The label carries the other half of it,
                // since checking and adding are the same press.
                AppActionButton(
                    AppAction(
                        label = if (candidateChecking) {
                            R.string.payload_source_checking
                        } else {
                            R.string.payload_source_add_action
                        },
                        role = AppActionRole.Priority,
                        enabled = candidate != null && !candidateChecking,
                        progress = candidateChecking,
                    ) {
                        clickHaptic(view)
                        candidate?.let { source ->
                            if (sources.any { it.id == source.id }) {
                                duplicate = true
                            } else {
                                // Added only once the source has been read, so the list never holds a
                                // repository nobody has confirmed serves a catalog.
                                checkSource(source) {
                                    sources = sources.withSourceAdded(source)
                                    repository = ""
                                    branch = PayloadSource.DEFAULT_BRANCH
                                    duplicate = false
                                }
                            }
                        }
                    },
                )
            }

            HorizontalDivider()

            if (sources.isEmpty()) {
                Text(
                    stringResource(R.string.payload_sources_empty),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                LazyColumn(
                    // The only part that scrolls, and it takes the space the form above leaves: the
                    // dialog's height depends on the screen rather than on what the list holds, so
                    // adding a source cannot move the fields out from under the cursor.
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(sources, key = { it.id }) { source ->
                        PayloadSourceRow(
                            source = source,
                            device = device,
                            coverage = checks[source.id]?.getOrNull(),
                            checkFailure = checks[source.id]?.exceptionOrNull()?.let {
                                it.message ?: it.javaClass.simpleName
                            },
                            checking = checking == source.id,
                            onCheck = { checkSource(source) },
                            onEnabledChange = { checked ->
                                clickHaptic(view)
                                sources = sources.withSourceEnabled(source.id, checked)
                            },
                            onPinChange = {
                                clickHaptic(view)
                                pinError = null
                                revisionTarget = source
                            },
                            onRemove = {
                                clickHaptic(view)
                                sources = sources.withSourceRemoved(source.id)
                            },
                        )
                    }
                }
            }

            pinError?.let { message ->
                Text(
                    stringResource(R.string.payload_source_pin_failed, message),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                )
            }

            val missingDefaults = PayloadSource.DEFAULTS.filter { default ->
                sources.none { it.id == default.id }
            }
            if (missingDefaults.isNotEmpty()) {
                // A link, and a quiet one: it puts back the sources every build ships with, which is a
                // convenience inside this list rather than one of the screen's answers. Offered while any
                // of them is missing, and it adds the ones that are - a list that kept this fork's feed and
                // dropped the official catalog is the state this is for as much as an emptied list is.
                AppTextAction(
                    AppAction(R.string.payload_source_default) {
                        clickHaptic(view)
                        sources = sources.withSourcesAdded(missingDefaults)
                    },
                )
            }

            HorizontalDivider()
            AppDialogActions(
                listOf(
                    AppAction(R.string.action_cancel) {
                        clickHaptic(view)
                        onDismiss()
                    },
                    AppAction(
                        label = R.string.action_save,
                        role = AppActionRole.Priority,
                        // Nothing to save until something is enabled: a list with every source off is a
                        // list the app could not read a payload from.
                        enabled = enabledCount > 0,
                    ) {
                        clickHaptic(view)
                        onSave(sources)
                    },
                ),
            )
        }
    }
}

/**
 * Choosing the revision a source is pinned to.
 *
 * The lock used to pin whatever the branch pointed at the moment it was tapped, which left the
 * actual revision - the thing a pin is - out of the user's hands. This lists what there is to pin:
 * the ref itself (no pin), the repository's tags, and its most recent commits, each with the date
 * and the first line of its message. Naming a branch, tag, or commit by hand covers the revision
 * that is not in either list, and naming a tag resolves it to the commit it points at now, because
 * a tag can be moved onto another commit.
 */
@Composable
private fun RevisionPicker(
    source: PayloadSource,
    device: DeviceSnapshot,
    onBack: () -> Unit,
    onPick: (String?) -> Unit,
) {
    val context = LocalContext.current
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    var loading by remember(source.id) { mutableStateOf(true) }
    var revisions by remember(source.id) { mutableStateOf<List<SourceRevision>>(emptyList()) }
    var listFailure by remember(source.id) { mutableStateOf<String?>(null) }
    var manual by remember(source.id) { mutableStateOf("") }
    var applying by remember(source.id) { mutableStateOf(false) }
    var applyFailure by remember(source.id) { mutableStateOf<String?>(null) }
    // What is being considered, which is not yet what is pinned: the revision is chosen first, then
    // read, and only then stored. Tapping used to store the pin and describe it afterwards, which is
    // the wrong order for the one decision a catalog cannot take back.
    // Opening the picker already has a subject: what the source is on now, so the first thing shown is
    // what the pin currently means rather than an empty panel.
    var choice by remember(source.id) {
        mutableStateOf<RevisionChoice?>(
            if (source.isPinned) RevisionChoice.Commit(source.pinnedCommit) else RevisionChoice.Branch,
        )
    }
    var coverage by remember(source.id) { mutableStateOf<SourceCoverage?>(null) }
    var coverageFailure by remember(source.id) { mutableStateOf<String?>(null) }
    var reading by remember(source.id) { mutableStateOf(false) }

    LaunchedEffect(source.id) {
        loading = true
        // Cancellable, and here it is the effect's own key that changes: this is keyed on the source,
        // so leaving the picker cancels the read, and a cancellation reported as a read that failed
        // would put an error under a list that has nothing to do with it.
        runCatchingCancellable {
            withContext(Dispatchers.IO) { PayloadRepository(context).revisions(source) }
        }.onSuccess { listed ->
            revisions = listed
        }.onFailure { failure ->
            listFailure = failure.message ?: failure.javaClass.simpleName
        }
        loading = false
    }

    LaunchedEffect(source.id, choice) {
        val chosen = choice ?: return@LaunchedEffect
        reading = true
        coverage = null
        coverageFailure = null
        // Cancellable, and this one is keyed on the *choice* as well as the source: picking a different
        // revision cancels the read of the previous one, whose cancellation would otherwise arrive as
        // "this revision could not be read" under the revision now selected.
        runCatchingCancellable {
            withContext(Dispatchers.IO) {
                val repository = PayloadRepository(context)
                when (chosen) {
                    // Following the branch has an answer too, and it is the one a branch's coverage has
                    // to be read at: the branch's head, with no pin in the way.
                    RevisionChoice.Branch ->
                        repository.inspect(source.copy(pinnedCommit = ""), device)
                    is RevisionChoice.Commit -> repository.inspectAt(source, device, chosen.commit)
                }
            }
        }.onSuccess { read ->
            coverage = read
        }.onFailure { failure ->
            coverageFailure = failure.message ?: failure.javaClass.simpleName
        }
        reading = false
    }

    // A ref's head is the newest commit that is not a tag, which is the first one listed.
    val head = revisions.firstOrNull { it.tag == null }?.commit

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            IconButton(onClick = {
                clickHaptic(view)
                onBack()
            }) {
                Icon(
                    Icons.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.action_back),
                    modifier = Modifier.size(20.dp),
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    stringResource(R.string.payload_pin_title, source.repository),
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    if (source.isPinned) {
                        stringResource(R.string.payload_pin_pinned_at, source.pinnedCommit.take(7))
                    } else {
                        stringResource(R.string.payload_pin_follow_summary)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        RevisionRow(
            title = stringResource(R.string.payload_source_unpin),
            subtitle = source.branch,
            detail = null,
            selected = choice == RevisionChoice.Branch,
            icon = Icons.Rounded.LockOpen,
            pinned = !source.isPinned,
            onClick = { choice = RevisionChoice.Branch },
        )

        HorizontalDivider()

        OutlinedTextField(
            value = manual,
            onValueChange = {
                manual = it
                applyFailure = null
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text(stringResource(R.string.payload_pin_manual)) },
            supportingText = { Text(stringResource(R.string.payload_pin_manual_hint)) },
        )
        applyFailure?.let { reason ->
            Text(
                stringResource(R.string.payload_source_pin_failed, reason),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
        }
        // Resolving a ref is a network read, so this press is the slow one on the screen - and it is the
        // shared answer button that answers "is it working", rather than a spinner of this screen's own
        // standing where the search icon used to be. The guard the press had is a condition on the work
        // instead of a return out of the button, because the body it returns from is not a builder here.
        AppActionButton(
            AppAction(
                label = R.string.payload_pin_resolve,
                enabled = manual.isNotBlank() && !applying,
                progress = applying,
            ) {
                clickHaptic(view)
                val ref = manual.trim()
                if (ref.isNotEmpty() && !applying) {
                    scope.launch {
                        applying = true
                        applyFailure = null
                        runCatchingCancellable {
                            withContext(Dispatchers.IO) {
                                PayloadRepository(context).resolveNamedRevision(source.repository, ref)
                            }
                        }.onSuccess { commit -> choice = RevisionChoice.Commit(commit) }
                            .onFailure { failure ->
                                applyFailure = failure.message ?: failure.javaClass.simpleName
                            }
                        applying = false
                    }
                }
            },
        )

        // What the chosen revision serves, stated before it is what the source is pinned to. The
        // lists are the whole catalog's, because a pin is a decision about the catalog and not only
        // about this phone, and the last line of the block answers the phone's half of it.
        choice?.let { chosen ->
            Text(
                if (chosen is RevisionChoice.Commit) {
                    stringResource(R.string.payload_pin_serves_at, chosen.commit.take(7))
                } else {
                    stringResource(R.string.payload_pin_serves_branch, source.branch)
                },
                style = MaterialTheme.typography.titleSmall,
            )
            val read = coverage
            val failure = coverageFailure
            when {
                reading -> Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    LoadingIndicator(modifier = Modifier.size(18.dp))
                    Text(
                        stringResource(R.string.payload_pin_reading),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                read != null -> SourceCoverageBlock(read, device, inset = 0.dp)
                failure != null -> Text(
                    stringResource(R.string.payload_pin_read_failed, failure),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }

        AppActionButton(
            AppAction(
                label = if (choice is RevisionChoice.Commit) {
                    R.string.payload_pin_apply
                } else {
                    R.string.payload_pin_follow_action
                },
                role = AppActionRole.Priority,
                // The one pair of actions in the app that are each other's opposite, and the icon is what
                // tells them apart before the label is read.
                icon = if (choice is RevisionChoice.Commit) Icons.Rounded.Lock else Icons.Rounded.LockOpen,
                // Deliberately not gated on the read having succeeded: a pin is a decision about a
                // revision, and a network refusal while summarising it is not a reason to leave the user
                // unable to pin or to stop following a branch at all.
                enabled = choice != null && !reading && !applying,
            ) {
                clickHaptic(view)
                onPick((choice as? RevisionChoice.Commit)?.commit)
            },
        )

        // The revision list sits below the decision, not above it. It is the longest thing on this
        // screen and the only one that is a browse rather than a choice, so putting it first pushed
        // the branch field and the action past the fold on a phone - the two controls a user who
        // already knows the ref they want came here for.
        if (loading) {
            LoadingIndicator(modifier = Modifier.size(24.dp))
        } else {
            listFailure?.let { reason ->
                Text(
                    stringResource(R.string.payload_pin_list_failed, reason),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            if (revisions.isNotEmpty()) {
                Text(
                    stringResource(R.string.payload_pin_recent),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 300.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    items(revisions, key = { "${it.tag ?: ""}:${it.commit}" }) { revision ->
                        RevisionRow(
                            title = revision.tag ?: revision.label.ifBlank { revision.commit.take(7) },
                            // A tag names the row, and the commit under it is what a pin stores, so
                            // pinning by tag is still visibly a decision about a commit.
                            subtitle = revision.commit.take(7),
                            detail = revision.date.ifBlank { null },
                            selected = choice == RevisionChoice.Commit(revision.commit),
                            current = revision.commit == head,
                            pinned = source.pinnedCommit == revision.commit,
                            icon = if (revision.tag == null) Icons.Rounded.Lock else Icons.Rounded.Link,
                            onClick = { choice = RevisionChoice.Commit(revision.commit) },
                        )
                    }
                }
            }
        }
    }
}

/** Which revision is being considered: the branch as it stands, or one commit of it. */
private sealed interface RevisionChoice {
    data object Branch : RevisionChoice

    data class Commit(val commit: String) : RevisionChoice
}

/** One revision as a selectable line: what it is, the commit, and when. */
@Composable
private fun RevisionRow(
    title: String,
    subtitle: String,
    detail: String?,
    selected: Boolean,
    icon: ImageVector,
    current: Boolean = false,
    pinned: Boolean = false,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Icon(
            if (selected) Icons.Rounded.CheckCircle else icon,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = if (selected) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        detail?.let {
            Text(
                it,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        // Exactly one label, because the two states are alternatives rather than degrees: `current`
        // is where the branch points now, `pinned` is what the source is frozen at.
        if (!selected) {
            val label = when {
                current -> R.string.payload_pin_current
                pinned -> R.string.payload_pin_pinned
                else -> null
            }
            label?.let {
                Text(
                    stringResource(it),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

@Composable
private fun PayloadSourceRow(
    source: PayloadSource,
    device: DeviceSnapshot,
    coverage: SourceCoverage?,
    checkFailure: String?,
    checking: Boolean,
    onCheck: () -> Unit,
    onEnabledChange: (Boolean) -> Unit,
    onPinChange: () -> Unit,
    onRemove: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Checkbox(checked = source.enabled, onCheckedChange = onEnabledChange)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    source.repository,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    source.refLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (source.isPinned) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            if (checking) {
                LoadingIndicator(modifier = Modifier.size(20.dp))
            } else {
                IconButton(onClick = onCheck) {
                    Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = stringResource(R.string.payload_source_check),
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            IconButton(onClick = onPinChange) {
                Icon(
                    if (source.isPinned) Icons.Rounded.Lock else Icons.Rounded.LockOpen,
                    contentDescription = stringResource(
                        if (source.isPinned) {
                            R.string.payload_source_unpin
                        } else {
                            R.string.payload_source_pin
                        },
                    ),
                    modifier = Modifier.size(20.dp),
                )
            }
            IconButton(onClick = onRemove) {
                Icon(
                    Icons.Rounded.Delete,
                    contentDescription = stringResource(R.string.payload_source_remove),
                    modifier = Modifier.size(20.dp),
                )
            }
        }
        checkFailure?.let { message ->
            Text(
                stringResource(R.string.payload_source_check_failed, message),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = SOURCE_ROW_INSET, top = 2.dp),
            )
        }
        coverage?.let { SourceCoverageBlock(it, device) }
    }
}

/** Lines up a row's detail with the text column, past the checkbox and the row spacing. */
private val SOURCE_ROW_INSET = 52.dp

/**
 * What a checked source covers, as the sheet reports it.
 *
 * The models and kernel versions are the whole catalog's, not this device's, because the point of
 * reading a source before saving it is to see what it is for. The last line answers the other half
 * of the question, which the lists alone cannot: whether any of it fits this phone.
 */
@Composable
private fun SourceCoverageBlock(
    coverage: SourceCoverage,
    device: DeviceSnapshot,
    // The sheet's rows align their detail past a checkbox; the picker's panel has none to clear.
    inset: Dp = SOURCE_ROW_INSET,
) {
    val models = coverage.models.joinToString()
    val kernels = coverage.kernelVersions.joinToString()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = inset, top = 4.dp, end = 4.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            stringResource(R.string.payload_source_verified, coverage.commit.take(7)),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            stringResource(R.string.payload_source_coverage_payloads, coverage.payloadCount),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (models.isNotEmpty()) {
            Text(
                stringResource(R.string.payload_source_coverage_models, models),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
            )
        }
        if (kernels.isNotEmpty()) {
            Text(
                stringResource(R.string.payload_source_coverage_kernels, kernels),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
            )
        }
        val deviceProfileId = coverage.deviceProfileId
        if (deviceProfileId != null) {
            // A catalog usually has one payload per device, but a regional sibling makes two; the
            // count is how a user learns the other one is there without opening the picker.
            Text(
                if (coverage.deviceProfileCount > 1) {
                    stringResource(
                        R.string.payload_source_device_match_more,
                        deviceProfileId,
                        coverage.deviceProfileCount - 1,
                    )
                } else {
                    stringResource(R.string.payload_source_device_match, deviceProfileId)
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        } else {
            Text(
                stringResource(R.string.payload_source_device_none, device.model),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

/**
 * Draws one section's heading, pinned at the top of the page while its own rows scroll under it.
 *
 * A section with room for more than a screen is the case this exists for: once its heading has scrolled away,
 * nothing on the screen says whose cards these are - and on this page every section is made of the same kind
 * of card, so the answer cannot be read off the rows themselves. An **open** section's heading is therefore a
 * sticky header: it stays put while its own cards pass beneath it, and the next section's heading pushes it
 * away as that one arrives.
 *
 * A **closed** section's heading is an ordinary row of the index card, and deliberately so. A sticky header
 * pins whatever is at the top of the list, and the index card's rows have no content under them at all - so a
 * closed heading would be held over the rows of the section *below* it, claiming authorship of somebody
 * else's content, which is the opposite of what the pin is for.
 *
 * [onPinnedHeight] reports this heading's height as it is laid out. Who needs it is the jump: a card scrolled
 * to the top of the viewport arrives *behind* a heading that is pinned there, so the height is what says how
 * much room the jump has to leave above it.
 */
@OptIn(ExperimentalFoundationApi::class)
private fun LazyListScope.settingsSectionHeading(
    section: SettingsSection,
    openSections: Set<SettingsSection>,
    indexRows: Map<SettingsSection, SettingsIndexRow>,
    onToggle: (SettingsSection) -> Unit,
    onPinnedHeight: (Int) -> Unit,
) {
    if (section in openSections) {
        stickyHeader {
            // The pinned heading has to be opaque *around* itself and not only on itself. It is drawn over the
            // rows of its own section, which are its own width, so without this they show through its rounded
            // top corners - the one part of a card that cannot cover what is behind it.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainer)
                    .onGloballyPositioned { coordinates -> onPinnedHeight(coordinates.size.height) },
            ) {
                SettingsSectionHeader(section, openSections, indexRows, onToggle)
            }
        }
    } else {
        item { SettingsSectionHeader(section, openSections, indexRows, onToggle) }
    }
}

/**
 * One row of the settings index: the section's glyph, its name, and the way in.
 *
 * A card rather than a bare line of text, because this is the page's table of contents and it is read as a
 * list: headings of collapsed sections sit flush against each other as one card - [SettingsIndexRow] cuts
 * their corners for it - and each heading is the same material as the cards it opens, at the same height, so
 * a row that opens a section and a row that sets something are recognisably the same kind of thing.
 *
 * A heading whose section is **open** is a card of its own instead, with its content directly under it: full
 * width, standing apart at a group's gap. Nesting the content inside the heading's card is what would show a
 * step - a full-width bar over narrower cards over a full-width bar - and unlike the inset it replaced, there
 * is nothing here that has to be read as a deliberate indent to be tolerated.
 *
 * The row says what the section is called and nothing else. Its state was here for a while - the accent, the
 * payload mode, the manager's flavour - and it was the wrong job for the row: half the sections have no single
 * word for what they hold, so the index read as though some sections were in a state and others were not,
 * while the cards below state themselves properly and in full.
 */
@Composable
private fun SettingsSectionHeader(
    section: SettingsSection,
    openSections: Set<SettingsSection>,
    indexRows: Map<SettingsSection, SettingsIndexRow>,
    onToggle: (SettingsSection) -> Unit,
) {
    val view = LocalView.current
    val open = section in openSections
    val row = indexRows.getValue(section)
    val interactionSource = remember { MutableInteractionSource() }
    Card(
        onClick = {
            clickHaptic(view)
            onToggle(section)
        },
        modifier = Modifier
            .fillMaxWidth()
            // The gap belongs to the row above the card, and the seam to the rows inside one - which is why
            // this is a bottom padding and not a top one: a heading that is stuck to the top of the list has
            // nothing above it to have paid, and a gap it paid for itself would be page above the pinned
            // card every time it pinned.
            .padding(bottom = if (row.endsBlock) SETTINGS_BLOCK_GAP else 0.dp),
        shape = expressiveClickableCardShape(interactionSource, row.position),
        interactionSource = interactionSource,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                // Dense on purpose: eight of these are the page's first screen, and a row that grows taller
                // to breathe turns the index into something that has to be scrolled before anything is
                // found in it.
                .heightIn(min = 56.dp)
                .padding(start = 16.dp, end = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Icon(
                imageVector = section.icon,
                // Decorative: the row's own text names the section, and the glyph is only how it is found
                // faster. Six of these are also a card's icon further down the page.
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp),
            )
            Text(
                text = stringResource(section.title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = if (open) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                // The chevron carries the label rather than the row: the row is a tapping target with a name
                // and a state already, and what a reader cannot tell from those is which way the tap goes.
                contentDescription = stringResource(
                    if (open) R.string.settings_section_collapse else R.string.settings_section_expand,
                ),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

/**
 * The cards of one section that is open, drawn as the group they are.
 *
 * Full width and directly under the heading that opened it, which is what makes it that heading's content:
 * the pair read as one accordion - a heading card, then the cards - where an inset would say the same thing
 * with a step in the card's silhouette.
 *
 * The gap above is deliberately **smaller** than the one below. Both are between rounded cards and nothing
 * else distinguishes them, so at equal gaps the page would read as a column of unrelated cards: the near pair
 * is the heading and what it opened, and the far pair is the start of the next section.
 *
 * Both gaps are paid here rather than by the rows they separate, because this item scrolls away with its own
 * content: the gap below it is gone by the time the heading after it pins, which is what lets that heading sit
 * flush against the top of the screen.
 */
@Composable
private fun SettingsSectionBody(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier.padding(top = SETTINGS_BODY_GAP, bottom = SETTINGS_BLOCK_GAP),
        verticalArrangement = Arrangement.spacedBy(SETTINGS_CARD_SEAM),
        content = content,
    )
}

/**
 * Where a card sits in the list it is drawn in.
 *
 * The corners are the whole difference between one group and several: a card that names the wrong
 * one starts a new container on screen or leaves a group of one. Internal, because the Recovery
 * actions are a group too and belong to the same list as everything else on the screen.
 */
internal enum class SettingsCardPosition {
    Single,
    GroupedSingle,
    Top,
    Middle,
    Bottom,
}

/**
 * The corner radius a card of this position rests at, given which end of it is being asked about.
 *
 * One rule, read by the card's own shape and by anything drawn *on* a card. The outline a settings jump
 * draws is the reason it is not inlined into the shape: an outline that guessed the radius would sit
 * off the card's own curve wherever it guessed wrong, and the row would look like it had grown a second
 * border rather than like it was being pointed at.
 */
internal fun settingsCardRestingRadius(position: SettingsCardPosition, top: Boolean): Dp = when {
    position == SettingsCardPosition.Single -> 16.dp
    position in setOf(SettingsCardPosition.GroupedSingle, SettingsCardPosition.Top) && top -> 24.dp
    position in setOf(SettingsCardPosition.GroupedSingle, SettingsCardPosition.Bottom) && !top -> 24.dp
    else -> 6.dp
}

/** The shape a card rests at, for something that has to be drawn around one. */
internal fun settingsCardRestingShape(position: SettingsCardPosition): RoundedCornerShape =
    RoundedCornerShape(
        topStart = settingsCardRestingRadius(position, top = true),
        topEnd = settingsCardRestingRadius(position, top = true),
        bottomStart = settingsCardRestingRadius(position, top = false),
        bottomEnd = settingsCardRestingRadius(position, top = false),
    )

/**
 * How much of a card a trailing value may take.
 *
 * Every band here is short - a state, a count, a mode - so a value that wants more than this is
 * either a sentence that belongs below the description or one that needs shortening. The cap exists
 * because the value is measured before the text column beside it, so an uncapped one silently
 * claimed the row.
 */
private val SETTINGS_VALUE_MAX_WIDTH = 140.dp

/**
 * Where a card's own header starts its text, which is where any row below it has to start too.
 *
 * A card's title and description begin past its icon - 28 dp of icon and the 12 dp gap beside it - so a
 * row that began at the card's own padding instead would sit further left than everything above it, and
 * read as belonging to the card's edge rather than to the text it continues. Measured from the two
 * numbers the header is built from, so changing either one carries here as well.
 */
private val SETTINGS_CARD_TEXT_INDENT = 40.dp

/** How thick the outline a settings jump draws is. Thin enough to read as a pointer, not a control. */
private val SETTINGS_HIGHLIGHT_WIDTH = 2.dp

/**
 * The seam between two rows of one card.
 *
 * Two places read it: the page's own arrangement, because consecutive headings are one card of flush rows,
 * and the body of an open section, whose cards are one group. It is the same number the app's groups have
 * always been built with - what changed is who pays for the gaps around them.
 */
private val SETTINGS_CARD_SEAM = 2.dp

/**
 * The gap between two cards, which is what a card's first row is padded by.
 *
 * Together with the seam this is the 14dp the app has always left between one group and the next; the page's
 * arrangement is the seam, so a gap is paid by whichever row starts a card.
 */
private val SETTINGS_BLOCK_GAP = 12.dp

/**
 * The space above the page's title, which is the settings page's whole top margin.
 *
 * It lives on the title rather than in the list's content padding because of the sticky heading: a sticky
 * heading is placed at the top of the list's *padded* area, so a top content padding is a band the rows below
 * the pinned card scroll through on their way past it - content appearing above a heading that is supposed to
 * be at the top. On the title, the same space scrolls away with the title and a pinned heading meets the top
 * of the screen with nothing above it but the page.
 */
private val SETTINGS_TOP_SPACE = 40.dp

/**
 * The gap between a heading and the content it opened, which is shorter than [SETTINGS_BLOCK_GAP] on purpose.
 *
 * Both separate two cards and neither can say anything else by itself, so the difference in distance is the
 * whole of what pairs a heading with its own rows.
 */
private val SETTINGS_BODY_GAP = 6.dp

/**
 * How much of a failed Shizuku start is worth showing.
 *
 * The tail, because the lines that matter are the last route's: an attempt tries the routes in order and
 * says what each one found, so the end of the list is the reason the whole thing stopped. Bounded on
 * both axes for the same reason the run log is - a dialog is not a log viewer.
 */
private const val SHIZUKU_START_LOG_LINES = 14
private val SHIZUKU_START_LOG_MAX_HEIGHT = 220.dp

/** An action offered beside a card's notice: what it says it does, and what it does. */
/**
 * The flag for a payload's KernelSU standing beside the boot's, or null when they agree or nothing is
 * known.
 *
 * One wording for both places it appears, so the row and the dialog cannot describe the same pair of
 * numbers differently - and so the two states keep their different sentences rather than collapsing
 * into a generic warning: a payload ahead of the boot lands on the next run, while one behind it is the
 * app offering a release this phone has already passed.
 */
@Composable
private fun payloadDriftNotice(reading: PayloadKernelReading): String? = when (reading.state) {
    PayloadKernelState.Ahead -> stringResource(
        R.string.settings_manager_version_drift_ahead,
        reading.running.orEmpty(),
        reading.declared.orEmpty(),
    )

    PayloadKernelState.Behind -> stringResource(
        R.string.settings_manager_version_drift_behind,
        reading.running.orEmpty(),
        reading.declared.orEmpty(),
    )

    else -> null
}

/**
 * One row of the settings list: an icon, a title, a description, and an optional trailing value.
 *
 * [busy] is for a row that starts something the app has to wait on. It keeps the row in place and
 * stops it being tapped again while the work runs, instead of the row changing shape or a second
 * tap starting the same thing twice.
 */
@Composable
internal fun SettingsCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    title: String,
    description: String,
    value: String = "",
    /**
     * One short line of state that is not a setting: why this card is not doing what it says.
     *
     * Kept to a single line on purpose. It used to be a sentence written like body copy - the same
     * size and colour as the description above it - which made a row that carried one into a paragraph
     * six lines tall, and made state read as more description. A small icon and a line beside it is
     * what tells the two apart at a glance, and what keeps this row the height of its neighbours.
     * Centred, because it belongs to the whole row rather than to the text column it would otherwise
     * hang off, aligned under an icon it has nothing to do with.
     */
    notice: String? = null,
    noticeIcon: ImageVector = Icons.Rounded.RestartAlt,
    /**
     * The fix for what [notice] just said, offered where the notice is.
     *
     * A warning that only says what is wrong makes the reader go and find the control that fixes it,
     * and on this screen that control may be a sheet, a field and a remembered number away. This puts
     * the one action that resolves the state directly under the line naming it, and it is deliberately
     * a *separate* control from the row: the row's own tap does what the row is for, and a warning that
     * hijacked it would make the card do something different depending on a state nobody can see.
     *
     * An [AppAction] like every other action in the app, drawn as the link shape - see [AppTextAction] -
     * because a filled answer inside a card would be the card's own colour.
     */
    noticeAction: AppAction? = null,
    position: SettingsCardPosition = SettingsCardPosition.Single,
    busy: Boolean = false,
    /**
     * False when the row's action cannot do anything right now, so the card dims and takes no tap.
     *
     * It is for actions that are *already done* rather than merely likely to fail: a row whose only
     * remaining outcome is a dialog saying "this was already the case" reads as a button that does
     * not work, where a dimmed row reads as a state.
     */
    enabled: Boolean = true,
    /**
     * What a tap on the row does, or null for a row that is a readout.
     *
     * A readout is a value this screen does not decide - the KernelSU flavour, which comes from the payload
     * - and it takes no tap rather than a tap that does nothing: an empty handler is the same card with a
     * ripple, a press and a touch target, which reads as a control that is broken.
     */
    onClick: (() -> Unit)? = null,
) {
    val view = LocalView.current
    val colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
    )
    // The card's contents, written once and hung off whichever card this row turns out to be: the two
    // differ in nothing but the tap, so a second copy of the body is a second place to keep them alike.
    val content: @Composable () -> Unit = {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(28.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    // Wraps like SettingsSwitchCard rather than ellipsising: a description that
                    // needs a second line is still worth reading.
                    Text(
                        description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (value.isNotBlank()) {
                    Text(
                        value,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        // Capped, because an unweighted Row child is measured before the weighted one
                        // beside it: a long value took the whole row and left the title and the
                        // description one character per line. Two lines and end alignment keeps the
                        // text column readable without cutting the value off at one line.
                        modifier = Modifier.widthIn(max = SETTINGS_VALUE_MAX_WIDTH),
                        textAlign = TextAlign.End,
                        maxLines = 2,
                    )
                }
            }
            if (notice != null) {
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        noticeIcon,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        notice,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                // Under the notice and centred with it, because it answers that line rather than the
                // row: it takes its own tap without the card's, so the two do not both fire.
                noticeAction?.let { action ->
                    // The link shape rather than a filled answer: it is drawn inside the card, where a
                    // filled button would be the card's own colour, and the card's own tap is what the row
                    // is for - this is only the fix for the line just above it.
                    AppTextAction(action, Modifier.align(Alignment.CenterHorizontally))
                }
            }
            if (busy) {
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp),
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
    if (onClick == null) {
        Card(
            modifier = modifier.fillMaxWidth(),
            // The shape every clickable row rests at, without the animation that only a press needs.
            shape = settingsCardRestingShape(position),
            colors = colors,
        ) { content() }
    } else {
        val interactionSource = remember { MutableInteractionSource() }
        Card(
            enabled = enabled && !busy,
            onClick = {
                clickHaptic(view)
                onClick()
            },
            modifier = modifier.fillMaxWidth(),
            shape = expressiveClickableCardShape(interactionSource, position),
            interactionSource = interactionSource,
            colors = colors,
        ) { content() }
    }
}

@Composable
private fun SettingsSwitchCard(
    icon: ImageVector,
    title: String,
    description: String,
    checked: Boolean,
    position: SettingsCardPosition = SettingsCardPosition.Single,
    /**
     * False when the setting cannot take effect right now, so the switch dims and refuses to move.
     *
     * The stored value is left alone: a setting that is inert because something it depends on is off
     * comes back as it was when that is turned back on, and silently clearing it would lose a choice
     * the user made deliberately.
     */
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val view = LocalView.current
    Card(
        enabled = enabled,
        onClick = {
            clickHaptic(view)
            onCheckedChange(!checked)
        },
        modifier = Modifier.fillMaxWidth(),
        shape = expressiveClickableCardShape(interactionSource, position),
        interactionSource = interactionSource,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(28.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(
                    description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            // `onCheckedChange = null` already, so the switch is a reading of the card rather than a
            // second control; a disabled card simply stops the whole row taking a tap.
            Switch(checked = checked, enabled = enabled, onCheckedChange = null)
        }
    }
}

/**
 * One line of a [SettingsReadingsCard]: what was read, what it said, and any mark it carries.
 *
 * [mark] is a word rather than a colour, and it is deliberately not the whole message: a mark that was
 * only a colour would say nothing to a reader who cannot see the difference, and a mark that was a
 * sentence would be the notice this card exists to replace.
 */
/**
 * The card that gives a kernel the signing key of the manager it has not been built to accept.
 *
 * Shown only for a flavour whose module carries the runtime path, because the row's whole meaning is
 * that a key can be handed to this kernel afterwards - and on a kernel where that is not true, the
 * most useful thing the row could do is not exist.
 *
 * Three things are on it and each answers a different question: what the kernel holds now (the value
 * band, and empty when it holds nothing), whether there is anything to register (the notice, when no
 * manager is installed), and the tap, which re-reads the installed manager's own key, gives it to the
 * kernel and then asks the kernel what it holds. The last step is the one that makes the tap honest:
 * the write's exit code says an ioctl finished, not that the setting is the one intended.
 */
@Composable
private fun DynamicManagerCard(
    installedManager: InstalledManager?,
    kernelsuFlavor: KernelSuFlavor,
    context: Context,
    view: View,
    scope: CoroutineScope,
    /** Bumped by every return to the foreground, so the reading follows a kernel that was changed. */
    resumeTick: Int,
    /**
     * Where the card sits in the group, which belongs to the caller rather than to this.
     *
     * A helper in this file decides nothing about its own place in a list: the group it is drawn in is
     * the caller's, and a position written here would be a second card claiming a shape outside the
     * group that owns it.
     */
    position: SettingsCardPosition,
) {
    var reading by remember { mutableStateOf<DynamicManagerReading?>(null) }
    var registering by remember { mutableStateOf(false) }
    // Bumped by a finished attempt, so the reading is made again rather than kept: the row's whole
    // job is to say what the kernel holds, and a registration changes exactly that.
    var reads by remember { mutableStateOf(0) }
    // The resume is in the key for the same reason: a run, or `ksud` itself, can change what the
    // kernel holds while this screen is in the background.
    LaunchedEffect(kernelsuFlavor, reads, resumeTick) {
        reading = withContext(Dispatchers.IO) { DynamicManager.read(context) }
    }
    val held = reading
    SettingsCard(
        icon = Icons.Rounded.VerifiedUser,
        title = stringResource(R.string.settings_manager_registration),
        description = stringResource(R.string.settings_manager_registration_summary),
        // The key in the band, and nothing when the kernel holds none: an empty band is the state,
        // and filling it with the key the app would register would put a claim on the row that the
        // kernel has not made.
        value = held?.signature?.shortLabel().orEmpty(),
        notice = when {
            installedManager == null ->
                stringResource(R.string.settings_manager_registration_no_manager)
            held == null -> null
            held.state == DynamicManagerState.Unreadable ->
                stringResource(R.string.settings_manager_registration_unreadable)
            held.state == DynamicManagerState.Unset ->
                stringResource(R.string.settings_manager_registration_unset)
            else -> null
        },
        noticeIcon = Icons.Rounded.Key,
        position = position,
        busy = registering,
        // Dimmed rather than removed when there is no manager: the row still has to say that the
        // kernel holds no key, and a card that vanished would take that reading with it.
        enabled = installedManager != null,
        onClick = {
            clickHaptic(view)
            registering = true
            scope.launch {
                val report = withContext(Dispatchers.IO) {
                    DynamicManager.register(context, kernelsuFlavor)
                }
                registering = false
                reads++
                Toast.makeText(
                    context,
                    managerRegistrationMessage(context, report),
                    Toast.LENGTH_LONG,
                ).show()
            }
        },
    )
}

/**
 * What a finished attempt says, in the outcome's own words.
 *
 * A refusal carries the daemon's line rather than a sentence written here, because the daemon is the
 * thing that knows: it distinguishes an APK with no v2 signature from a kernel that would not take
 * the command, and a message of this app's would collapse those into one.
 */
private fun managerRegistrationMessage(context: Context, report: RegistrationReport): String =
    when (report.outcome) {
        RegistrationOutcome.Registered -> context.getString(
            R.string.settings_manager_registration_done,
            report.signature?.shortLabel().orEmpty(),
        )

        RegistrationOutcome.AlreadyRegistered -> context.getString(
            R.string.settings_manager_registration_already,
            report.signature?.shortLabel().orEmpty(),
        )

        RegistrationOutcome.NoManager ->
            context.getString(R.string.settings_manager_registration_no_manager)

        RegistrationOutcome.NoShell ->
            context.getString(R.string.settings_manager_registration_no_shell)

        RegistrationOutcome.Refused -> context.getString(
            R.string.settings_manager_registration_refused,
            report.detail.ifBlank { context.getString(R.string.settings_manager_registration_unreadable) },
        )

        RegistrationOutcome.NotHeld ->
            context.getString(R.string.settings_manager_registration_not_held)
    }

internal data class SettingsReading(
    val label: String,
    val value: String,
    val mark: String? = null,
)

/**
 * A card that reports readings instead of offering a setting: what it says it read, and one line each.
 *
 * Non-clickable, and that is the whole reason it is not a [SettingsCard]: a row that takes a tap is a
 * control, and a card whose content is three answers from the device has nothing to do when it is
 * tapped. Giving it a tap anyway would teach the reader that these rows are buttons, which is exactly
 * the lesson the fix button below them has to unteach.
 *
 * Values are laid out one per line with their labels, rather than as the trailing band a [SettingsCard]
 * puts its single value in: two versions in one band read as one sentence about one thing, and the
 * point of this card is that they are two answers that may or may not agree.
 */
@Composable
private fun SettingsReadingsCard(
    icon: ImageVector,
    title: String,
    description: String,
    readings: List<SettingsReading>,
    position: SettingsCardPosition = SettingsCardPosition.Single,
    /**
     * The fix for what the readings just said, offered under them.
     *
     * Unlike a [SettingsCard]'s, it does not wait for a notice: the readings above *are* the notice here,
     * and a card that restated them in a sentence before offering the button would be the same facts
     * twice in one card. An [AppAction], and drawn as the link shape, for the same reason.
     */
    action: AppAction? = null,
) {
    val view = LocalView.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = settingsCardRestingShape(position),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        ),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(28.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            readings.forEach { reading ->
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = SETTINGS_CARD_TEXT_INDENT),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        reading.label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        reading.value,
                        style = MaterialTheme.typography.labelLarge,
                        // A marked value is the one the action below replaces, so it is the one that
                        // takes the warning colour; an unmarked one stays in the band every other
                        // value on this screen sits in.
                        color = if (reading.mark != null) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.primary
                        },
                        textAlign = TextAlign.End,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    reading.mark?.let { mark ->
                        Text(
                            mark,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                }
            }
            action?.let { offered ->
                Spacer(Modifier.height(4.dp))
                AppTextAction(offered, Modifier.align(Alignment.CenterHorizontally))
            }
        }
    }
}

@Composable
private fun ThemeModeSelector(
    themeMode: AppThemeMode,
    onThemeModeChanged: (AppThemeMode) -> Unit,
) {
    val view = LocalView.current
    val themeModes = AppThemeMode.entries
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
    ) {
        themeModes.forEachIndexed { index, mode ->
            ToggleButton(
                checked = themeMode == mode,
                onCheckedChange = {
                    clickHaptic(view)
                    onThemeModeChanged(mode)
                },
                modifier = Modifier.weight(1f).semantics { role = Role.RadioButton },
                colors = ToggleButtonDefaults.toggleButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                ),
                shapes = when (index) {
                    0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                    themeModes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                    else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                },
                contentPadding = PaddingValues(horizontal = 10.dp),
            ) {
                Icon(
                    imageVector = when (mode) {
                        AppThemeMode.System -> Icons.Rounded.BrightnessAuto
                        AppThemeMode.Light -> Icons.Rounded.LightMode
                        AppThemeMode.Dark -> Icons.Rounded.DarkMode
                    },
                    contentDescription = null,
                )
                Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
                Text(themeModeLabel(mode), maxLines = 1)
            }
        }
    }
}

/** One question and its answer, in the order they are read. */
private data class FaqEntry(@StringRes val question: Int, @StringRes val answer: Int)

/**
 * The questions this app is asked, and the answers, in the order a reader meets them.
 *
 * Pairs rather than a page of prose, because somebody opens this holding one of them and the answer to
 * that one is the whole of what they need - and because a FAQ written as paragraphs is one nobody reads
 * to the end of.
 */
private val faqEntries = listOf(
    FaqEntry(R.string.faq_keep_q, R.string.faq_keep_a),
    FaqEntry(R.string.faq_again_q, R.string.faq_again_a),
    FaqEntry(R.string.faq_fails_q, R.string.faq_fails_a),
    FaqEntry(R.string.faq_screen_q, R.string.faq_screen_a),
    FaqEntry(R.string.faq_helper_q, R.string.faq_helper_a),
    FaqEntry(R.string.faq_after_q, R.string.faq_after_a),
    FaqEntry(R.string.faq_undo_q, R.string.faq_undo_a),
    FaqEntry(R.string.faq_which_q, R.string.faq_which_a),
    FaqEntry(R.string.faq_shell_q, R.string.faq_shell_a),
)

/**
 * The questions, in the shade, over whatever screen asked for them.
 *
 * Scrolled rather than shortened: the list is short on purpose and the answers are sentences, but a
 * dialog whose content can outgrow it would push its own Close button off the screen - and the answers
 * are worth more than the button is.
 */
@Composable
private fun FaqDialog(onDismiss: () -> Unit) {
    val view = LocalView.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogDimAmount(0.34f)
            Text(stringResource(R.string.faq_title))
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                faqEntries.forEach { entry ->
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(stringResource(entry.question), style = MaterialTheme.typography.titleSmall)
                        Text(
                            stringResource(entry.answer),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        },
        confirmButton = {
            AppDialogActions(
                listOf(
                    AppAction(R.string.action_close, AppActionRole.Priority) {
                        clickHaptic(view)
                        onDismiss()
                    },
                ),
            )
        },
    )
}

/**
 * The guide, and the one thing it asks for after saying what the app does.
 *
 * Two steps in one dialog rather than a flow of its own: what it is for is a first launch that cannot
 * follow the app's steps until it has been read, and a page of a flow would need the flow - a position, a
 * back behaviour, a way back into it - for text that is read once. The second step is the notification,
 * and it is second because the first is what says why the notification matters: a run turns the screen
 * off, so how it went arrives there rather than on a screen nobody is looking at.
 *
 * Not dismissable from outside or by Back on a first launch, where [alreadyAccepted] is false: the flow
 * behind it is a sequence with two restarts in it, and somebody who skipped the one thing that says so
 * would be following it blind. Opened again from Home it is a page of prose, and closes like one.
 */
@Composable
private fun GuideDialog(onFinish: () -> Unit, alreadyAccepted: Boolean) {
    val context = LocalContext.current
    val view = LocalView.current
    val needsNotification = Build.VERSION.SDK_INT >= 33 &&
        context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) !=
        PackageManager.PERMISSION_GRANTED
    var step by remember { mutableStateOf(0) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { onFinish() }
    AlertDialog(
        onDismissRequest = { if (alreadyAccepted) onFinish() },
        properties = DialogProperties(
            dismissOnBackPress = alreadyAccepted,
            dismissOnClickOutside = alreadyAccepted,
        ),
        title = {
            DialogDimAmount(0.34f)
            Text(
                stringResource(
                    if (step == 0) R.string.guide_title else R.string.guide_notifications_title,
                ),
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (step == 0) {
                    listOf(
                        R.string.guide_what,
                        R.string.guide_helper,
                        R.string.guide_permanent,
                        R.string.guide_boot,
                        R.string.guide_screen,
                        R.string.guide_manager,
                    ).forEach { line -> Text(stringResource(line)) }
                } else {
                    Text(stringResource(R.string.guide_notifications_body))
                }
            }
        },
        confirmButton = {
            if (step == 0) {
                AppDialogActions(
                    listOf(
                        AppAction(
                            if (alreadyAccepted) R.string.action_close else R.string.guide_accept,
                            AppActionRole.Priority,
                        ) {
                            clickHaptic(view)
                            when {
                                // A re-read is not a first launch: it closes, and does not push the
                                // notification step at somebody who has already answered for it.
                                alreadyAccepted -> onFinish()
                                needsNotification -> step = 1
                                else -> onFinish()
                            }
                        },
                    ),
                )
            } else {
                AppDialogActions(
                    listOf(
                        AppAction(R.string.guide_notifications_allow, AppActionRole.Priority) {
                            clickHaptic(view)
                            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        },
                        AppAction(R.string.guide_notifications_later, AppActionRole.Standard) {
                            clickHaptic(view)
                            onFinish()
                        },
                    ),
                )
            }
        },
    )
}

@Composable
private fun AboutDialog(onDismiss: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    val view = LocalView.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            DialogDimAmount(0.34f)
            Text(stringResource(R.string.about_title))
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(stringResource(R.string.about_body))
                AppVersionText(
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                HorizontalDivider()
                Surface(
                    onClick = {
                        clickHaptic(view)
                        uriHandler.openUri(KERNEL_SU_HOME_URL)
                    },
                    color = Color.Transparent,
                    shape = MaterialTheme.shapes.medium,
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(painterResource(R.drawable.ic_kernelsu), contentDescription = null)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                stringResource(R.string.kernelsu_card_title),
                                style = MaterialTheme.typography.titleSmall,
                            )
                            Text(
                                stringResource(R.string.kernelsu_card_description),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(Icons.Rounded.Link, contentDescription = stringResource(R.string.open_github))
                    }
                }
                Surface(
                    onClick = {
                        clickHaptic(view)
                        uriHandler.openUri(ROOT_MY_GALAXY_URL)
                    },
                    color = Color.Transparent,
                    shape = MaterialTheme.shapes.medium,
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(painterResource(R.drawable.ic_github), contentDescription = null)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                stringResource(R.string.github_card_title),
                                style = MaterialTheme.typography.titleSmall,
                            )
                            Text(
                                stringResource(R.string.github_card_description),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(Icons.Rounded.Link, contentDescription = stringResource(R.string.open_github))
                    }
                }
            }
        },
        confirmButton = {
            AppDialogActions(
                listOf(
                    AppAction(R.string.action_close, AppActionRole.Priority) {
                        clickHaptic(view)
                        onDismiss()
                    },
                ),
            )
        },
        dismissButton = null,
    )
}

@Composable
internal fun expressiveClickableCardShape(
    interactionSource: MutableInteractionSource,
    position: SettingsCardPosition = SettingsCardPosition.Single,
): RoundedCornerShape {
    val pressed by interactionSource.collectIsPressedAsState()
    val topRadius by animateDpAsState(
        // Pressed is the one radius that is not a resting one: the card swells to show it took the tap.
        targetValue = if (pressed) 28.dp else settingsCardRestingRadius(position, top = true),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "clickable-card-top-corner",
    )
    val bottomRadius by animateDpAsState(
        targetValue = if (pressed) 28.dp else settingsCardRestingRadius(position, top = false),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "clickable-card-bottom-corner",
    )
    return RoundedCornerShape(
        topStart = topRadius,
        topEnd = topRadius,
        bottomStart = bottomRadius,
        bottomEnd = bottomRadius,
    )
}

@Composable
private fun SideChoiceMenu(
    choices: List<String>,
    selectedIndex: Int,
    topOffset: Dp,
    onSelected: (Int) -> Unit,
    onDismiss: () -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    var closing by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val view = LocalView.current
    val scrimAlpha by animateFloatAsState(
        targetValue = if (visible) 0.34f else 0f,
        animationSpec = tween(durationMillis = if (visible) 160 else 180),
        label = "menu-scrim",
    )

    fun closeMenu(afterAnimation: () -> Unit) {
        if (closing) return
        closing = true
        visible = false
        coroutineScope.launch {
            delay(MENU_EXIT_WAIT_MILLIS)
            afterAnimation()
        }
    }

    LaunchedEffect(Unit) {
        visible = true
    }

    Popup(
        onDismissRequest = { closeMenu(onDismiss) },
        properties = PopupProperties(
            focusable = true,
            dismissOnBackPress = true,
            dismissOnClickOutside = false,
            clippingEnabled = false,
        ),
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val estimatedHeight = 16.dp + 56.dp * choices.size
            val constrainedTop = minOf(
                topOffset,
                maxHeight - estimatedHeight - 24.dp,
            ).coerceAtLeast(16.dp)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = scrimAlpha))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { closeMenu(onDismiss) },
                    ),
            )
            AnimatedVisibility(
                visible = visible,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = constrainedTop, end = 18.dp),
                enter = scaleIn(
                    animationSpec = keyframes {
                        durationMillis = 200
                        1.025f at 95
                        0.995f at 155
                    },
                    initialScale = 0.94f,
                    transformOrigin = TransformOrigin(1f, 0f),
                ),
                exit = scaleOut(
                    animationSpec = tween(durationMillis = MENU_EXIT_ANIMATION_MILLIS),
                    targetScale = 0.86f,
                    transformOrigin = TransformOrigin(1f, 0.5f),
                ) + fadeOut(
                    animationSpec = tween(
                        durationMillis = 160,
                        delayMillis = 20,
                    ),
                ),
            ) {
                Surface(
                    modifier = Modifier
                        .width(196.dp)
                        .heightIn(max = 620.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {},
                        ),
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                    tonalElevation = 0.dp,
                    shadowElevation = 0.dp,
                ) {
                    LazyColumn(
                        contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        itemsIndexed(choices) { index, choice ->
                            val selected = index == selectedIndex
                            Surface(
                                onClick = {
                                    clickHaptic(view)
                                    closeMenu { onSelected(index) }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = if (selected) {
                                    MaterialTheme.shapes.extraLarge
                                } else {
                                    MaterialTheme.shapes.medium
                                },
                                color = if (selected) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    Color.Transparent
                                },
                                contentColor = if (selected) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    if (selected) {
                                        Icon(
                                            Icons.Rounded.Check,
                                            contentDescription = null,
                                            modifier = Modifier.size(22.dp),
                                        )
                                    }
                                    Text(
                                        text = choice,
                                        modifier = Modifier.weight(1f),
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 1,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private const val MENU_EXIT_ANIMATION_MILLIS = 180
private const val MENU_EXIT_WAIT_MILLIS = 200L

@Composable
private fun languageLabel(tag: String): String =
    languageOptions.firstOrNull { languageMatches(it, tag) }
        ?.let { stringResource(it.label) }
        ?: stringResource(R.string.language_system)

private fun languageMatches(option: LanguageOption, currentTag: String): Boolean {
    if (option.tag.isEmpty()) return currentTag.isEmpty()
    return currentTag == option.tag || currentTag.startsWith("$option.tag-")
}

@Composable
private fun accentLabel(color: AccentColor): String = when (color) {
    AccentColor.Dynamic -> stringResource(R.string.color_dynamic)
    AccentColor.Blue -> stringResource(R.string.color_blue)
    AccentColor.Violet -> stringResource(R.string.color_violet)
    AccentColor.Green -> stringResource(R.string.color_green)
    AccentColor.Orange -> stringResource(R.string.color_orange)
}

@Composable
private fun themeModeLabel(themeMode: AppThemeMode): String = when (themeMode) {
    AppThemeMode.System -> stringResource(R.string.theme_system)
    AppThemeMode.Light -> stringResource(R.string.theme_light)
    AppThemeMode.Dark -> stringResource(R.string.theme_dark)
}
