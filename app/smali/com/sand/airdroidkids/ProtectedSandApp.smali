.class public Lcom/sand/airdroidkids/ProtectedSandApp;
.super Landroid/app/Application;
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# static fields
.field private static a:Ljava/lang/Object;

.field private static diagInstalled:Z

.field private static previousHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

.field private static spoofProxy:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    sput-object p0, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    return-void
.end method

.method public static native a(Ljava/lang/Object;Ljava/lang/String;)Ljava/io/InputStream;
.end method

.method public static a([B)[B
    .locals 6

    .prologue
    const/16 v0, 0x100

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    const/16 v2, 0x20

    new-array v3, v2, [B

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_0

    aget-byte v5, p0, v4

    and-int/lit16 v5, v5, 0xff

    aget-byte v5, v0, v5

    and-int/lit16 v5, v5, 0xff

    aget-byte v5, v1, v5

    aput-byte v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    return-object v3

    nop

    :array_0
    .array-data 1
        -0x35t
        -0x22t
        -0x71t
        -0x65t
        -0x6dt
        -0x72t
        -0x26t
        -0x21t
        0xft
        0x69t
        -0x4t
        -0x4dt
        -0x29t
        0x74t
        0x3et
        0x2t
        0x7et
        -0x48t
        -0x63t
        0x77t
        -0x53t
        0xat
        0x3ct
        0x4dt
        -0xat
        0x1at
        0x13t
        -0x37t
        -0x7at
        0x34t
        -0x4dt
        0x44t
        -0x52t
        -0x50t
        -0xct
        0xat
        -0x70t
        -0x20t
        0x33t
        0x73t
        0x7ft
        0x42t
        -0x33t
        -0x39t
        0x38t
        0x28t
        -0x75t
        0x30t
        -0x59t
        0x6et
        -0x14t
        -0x3bt
        0x32t
        0x49t
        -0x31t
        0x24t
        0x44t
        0x7bt
        0x40t
        0x2ct
        -0xbt
        0xet
        0x64t
        -0x8t
        0x4et
        -0x2ct
        0x59t
        0x2ct
        0xat
        -0x1et
        -0x50t
        0x15t
        0x4ct
        0x7t
        0x3t
        0x24t
        -0x1ct
        -0x7ct
        0x28t
        -0x9t
        0x55t
        -0x65t
        -0x73t
        0x55t
        0x54t
        -0x33t
        -0x6t
        0x1et
        -0x5ft
        0x5at
        0x5at
        -0x33t
        0x73t
        -0x18t
        -0x73t
        -0x24t
        -0x58t
        -0x7bt
        -0x42t
        0x7at
        -0x45t
        0x50t
        -0x4t
        0x26t
        0x3t
        0x66t
        0x7bt
        0x2dt
        -0x4t
        0x7t
        0x44t
        -0x7bt
        -0x7et
        -0x69t
        -0x65t
        0x67t
        0x1at
        -0x34t
        0x1at
        -0x5t
        0x7bt
        0x65t
        -0x76t
        0x51t
        0x61t
        0x41t
        -0x3et
        -0x62t
        0xet
        0x3dt
        -0x11t
        -0x22t
        -0x75t
        -0x35t
        0x4bt
        0x43t
        -0x4t
        0x19t
        -0x2dt
        0x12t
        -0x74t
        0x1bt
        -0x68t
        -0x1et
        -0x1t
        0x3at
        -0x64t
        0x3ft
        -0x4bt
        0x11t
        -0x31t
        -0x70t
        0x17t
        -0x63t
        -0x7ft
        -0x4et
        -0x33t
        0x1et
        0x78t
        0x53t
        -0x3at
        -0x73t
        0x6dt
        -0x7et
        -0x73t
        0x3ct
        -0x35t
        0x37t
        0x44t
        -0x15t
        -0x74t
        0x6ft
        -0x23t
        0xft
        -0x37t
        -0x15t
        0x50t
        0x4ft
        0x7ft
        -0x31t
        0x73t
        0x38t
        -0x35t
        -0x25t
        -0xdt
        -0x43t
        0x3ct
        0x65t
        -0x32t
        -0x2bt
        0x2dt
        0x0t
        0x4at
        -0x50t
        -0x5at
        -0xat
        0x75t
        0x1at
        -0x7at
        -0x23t
        -0x2bt
        0x64t
        0x5at
        -0x9t
        -0x57t
        0x64t
        0x75t
        0x75t
        -0x57t
        -0x4ft
        -0x36t
        0x47t
        -0x33t
        0x53t
        0x2ct
        0x6ct
        0x68t
        -0x19t
        -0x71t
        -0x49t
        0x76t
        -0x79t
        0x68t
        -0x18t
        -0x4et
        0x3et
        -0x6at
        0x10t
        0x4t
        0x3et
        0x52t
        -0x24t
        -0x3ft
        0x66t
        0x25t
        -0x13t
        -0x6et
        0x51t
        -0x11t
        0x49t
        -0x66t
        -0x69t
        0x31t
        0x38t
        0x3ft
        0x77t
        0x17t
        0x75t
        -0x2t
        0x31t
        -0x20t
        -0x4bt
        -0x7at
        -0x7ct
        -0x18t
        0x77t
    .end array-data

    :array_1
    .array-data 1
        -0x3bt
        0xdt
        -0x70t
        0x7et
        -0x3t
        -0x6ft
        -0xet
        0x78t
        -0x2ct
        -0x1et
        0x7ft
        -0x6et
        0x45t
        0x62t
        -0x15t
        0x3et
        0x5bt
        0xct
        -0x6bt
        -0x65t
        -0x12t
        -0xft
        -0x3at
        -0x68t
        -0x2at
        -0x7t
        -0x23t
        -0x71t
        -0x56t
        0x23t
        -0x71t
        0x29t
        0xbt
        0x45t
        -0x68t
        -0x35t
        -0x59t
        -0x6et
        0x34t
        -0x4bt
        0xct
        0xct
        0x3ct
        -0x3at
        -0x3dt
        0x14t
        -0x2et
        -0x6t
        0x17t
        0x71t
        0x57t
        -0x4ft
        -0x1at
        0x78t
        -0x68t
        0x20t
        0x1ct
        -0x7ft
        0x40t
        0x3bt
        -0x21t
        0xdt
        0xct
        -0x62t
        0x48t
        0x28t
        -0xbt
        0x7at
        0x78t
        0x66t
        -0x2ft
        0x67t
        -0x2dt
        -0x75t
        0x25t
        -0x2dt
        0x63t
        0x22t
        -0x2ft
        0x74t
        0x42t
        -0x3ct
        0x6bt
        -0x73t
        -0x77t
        -0x3et
        -0x44t
        -0x33t
        0x3ft
        -0x5ft
        -0x50t
        0x1t
        -0x76t
        0x38t
        0x38t
        0x34t
        0x55t
        -0x2ft
        -0x17t
        -0x52t
        -0x4et
        -0x12t
        0x5at
        -0x3dt
        -0x47t
        0x8t
        -0x7et
        0x1at
        -0x7et
        -0x6dt
        0xct
        -0x25t
        0x4t
        -0x44t
        0x67t
        -0x21t
        0x5bt
        0x34t
        -0xat
        -0x3ct
        -0x29t
        0x9t
        -0x16t
        -0x72t
        -0x1ft
        -0xet
        0x53t
        0x43t
        0xct
        -0x71t
        0x5ct
        -0x22t
        -0x5bt
        -0x2ft
        0x3dt
        -0x6at
        0x4at
        0x15t
        -0x53t
        0xbt
        0x24t
        -0x3at
        0x69t
        0x6t
        0x2ft
        0x56t
        -0x43t
        0x32t
        -0x54t
        -0x4t
        -0x29t
        0x53t
        0x33t
        0x10t
        0x51t
        0x6bt
        -0x22t
        -0x1t
        -0x58t
        0xft
        -0x73t
        0x33t
        -0xdt
        0x68t
        0x2ct
        0x43t
        0x3ft
        -0x9t
        0x5ct
        -0x6at
        0x7et
        0x4et
        -0x80t
        -0xat
        0x51t
        -0x63t
        0x3et
        0x4t
        -0x3t
        -0x2bt
        -0x56t
        0x7at
        -0x61t
        -0x24t
        0x8t
        -0x75t
        -0x35t
        0x7et
        -0x1dt
        0x36t
        0x33t
        -0x61t
        0x6bt
        -0x33t
        -0x59t
        -0x29t
        0x67t
        0x7t
        0x1at
        -0x39t
        -0x31t
        0x2t
        0x25t
        -0x3at
        0x17t
        0x6bt
        0x5at
        0x5dt
        0x45t
        0x55t
        0x42t
        0x23t
        -0x74t
        0x36t
        -0x33t
        -0x36t
        -0x3bt
        -0x1t
        0x30t
        0x5at
        0x4ft
        0x62t
        0x44t
        0xet
        -0x77t
        -0x1bt
        0x48t
        -0x7at
        0x5dt
        -0x2dt
        0x6bt
        0x4at
        -0x2dt
        -0x54t
        0x7ct
        0x34t
        -0xft
        0x48t
        -0x65t
        0x13t
        0x73t
        -0x54t
        0x45t
        -0x22t
        0x2ft
        0x6ft
        0x36t
        0x2t
        0x6t
        0x4t
        0x12t
        0x14t
        -0xft
        -0x2at
        -0x5dt
        -0x7bt
    .end array-data
.end method

# RE: this method SHA-256-pinned the vendor signing certificate and threw
# "Certificate mismatch. Expecting sha256[5f718936...]" for any re-signed
# build, killing the app in attachBaseContext before it could open.
# Single caller: attachBaseContext. Bypassed - original body in git history.
.method private b()V
    .locals 0

    return-void
.end method

.method private static native c()V
.end method

.method public static native s(Ljava/lang/String;)Ljava/lang/String;
.end method


# virtual methods
# protected void attachBaseContext(Context)
# RE-diag: record pin bypass, install crash handler, guard loadLibrary.
.method protected attachBaseContext(Landroid/content/Context;)V
    .locals 8

    invoke-super {p0, p1}, Landroid/app/Application;->attachBaseContext(Landroid/content/Context;)V

    # --- fresh-identity: wipe the device-GUID stores once per install ---
    # The stock app persists its device uuid to Settings.System("GUID_uuid"),
    # /sdcard/Android/.GUID_uuid and SharedPreferences("GUID"/"uuid") so a
    # reinstall recovers the old identity (and the old server session).
    # First run after install: clear all three, so every install behaves
    # like a brand-new phone. Marker lives in its own prefs file so it dies
    # with the install (uninstall/clear-data -> fresh again).
    :try_start_fi
    const-string v0, "remuru"
    const/4 v1, 0x0
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    move-result-object v2
    const-string v0, "fresh_done"
    invoke-interface {v2, v0}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z
    move-result v3
    if-nez v3, :fi_after
    invoke-static {p1}, Landroid/provider/Settings$System;->canWrite(Landroid/content/Context;)Z
    move-result v3
    if-eqz v3, :fi_file
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;
    move-result-object v3
    const-string v4, "GUID_uuid"
    const-string v5, ""
    invoke-static {v3, v4, v5}, Landroid/provider/Settings$System;->putString(Landroid/content/ContentResolver;Ljava/lang/String;Ljava/lang/String;)Z
    :fi_file
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;
    move-result-object v3
    new-instance v4, Ljava/io/File;
    const-string v5, "Android/.GUID_uuid"
    invoke-direct {v4, v3, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    invoke-virtual {v4}, Ljava/io/File;->exists()Z
    move-result v3
    if-eqz v3, :fi_prefs
    invoke-virtual {v4}, Ljava/io/File;->delete()Z
    :fi_prefs
    const-string v0, "GUID"
    const/4 v1, 0x0
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    move-result-object v4
    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;
    move-result-object v4
    const-string v0, "uuid"
    invoke-interface {v4, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->apply()V
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;
    move-result-object v4
    const-string v0, "fresh_done"
    const/4 v3, 0x1
    invoke-interface {v4, v0, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;
    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->apply()V
    const-string v0, "fresh-identity"
    const-string v1, "wiped (new device id active)"
    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V
    goto :fi_after
    :try_end_fi
    .catch Ljava/lang/Throwable; {:try_start_fi .. :try_end_fi} :fi_catch
    goto :fi_after
    :fi_catch
    move-exception v6
    const-string v0, "fresh-identity"
    invoke-static {v6}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;
    move-result-object v1
    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V
    :fi_after

    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->install()V

    invoke-direct {p0}, Lcom/sand/airdroidkids/ProtectedSandApp;->b()V

    const-string v0, "attach"

    const-string v1, "pin-bypassed; loading dexprotector"

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    # --- stage1: materialise the pristine original APK (assets -> filesDir) ---
    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->ensureOrig()Ljava/lang/String;

    move-result-object v0

    const-string v1, "orig"

    invoke-static {v1, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    # --- stage2: spoof ApplicationInfo path + PackageManager results ---
    const-string v1, "ERR:"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :skip_spoof

    invoke-static {v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->doSpoof(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :spoof_done

    :skip_spoof
    const-string v0, "skipped (no pristine path)"

    :spoof_done
    const-string v1, "spoof"

    invoke-static {v1, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    # --- stage3: who owns the uncaught-exception handler? ---
    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->handlerName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "handler-before-loadlib"

    invoke-static {v1, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_load
    const-string v0, "dexprotector"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_load
    .catch Ljava/lang/Throwable; {:try_start_load .. :try_end_load} :catch_load

    const-string v0, "attach"

    const-string v1, "loadLibrary OK"

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    goto :probe

    :catch_load
    move-exception v2

    const-string v0, "attach: loadLibrary THREW"

    invoke-static {v2}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    :probe
    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->handlerName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "handler-after-loadlib"

    invoke-static {v1, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "probe-after-loadlib"

    const-string v1, "com.sand.airdroidkids.KidSplashActivity"

    invoke-static {v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->probe(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    :done
    return-void
.end method

# public void onCreate()
# RE-diag: probes whether the hidden KidSplashActivity class can load,
# runs native c() under a catch, records every stage to remuru-diag.txt.
.method public onCreate()V
    .locals 4

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->install()V

    const-string v0, "onCreate"

    const-string v1, "begin"

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "probe-before-c"

    const-string v1, "com.sand.airdroidkids.KidSplashActivity"

    invoke-static {v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->probe(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_c
    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->c()V
    :try_end_c
    .catch Ljava/lang/Throwable; {:try_start_c .. :try_end_c} :catch_c

    const-string v0, "native-c"

    const-string v1, "returned OK"

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    goto :after_c

    :catch_c
    move-exception v2

    const-string v0, "native-c THREW"

    invoke-static {v2}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    :after_c
    const-string v0, "probe-after-c"

    const-string v1, "com.sand.airdroidkids.KidSplashActivity"

    invoke-static {v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->probe(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    # --- register lifecycle logger: records which activity/intent opens us ---
    :try_start_lc
    new-instance v0, Lremuru/diag/LifecycleLog;

    invoke-direct {v0}, Lremuru/diag/LifecycleLog;-><init>()V

    invoke-virtual {p0, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V
    :try_end_lc
    .catch Ljava/lang/Throwable; {:try_start_lc .. :try_end_lc} :catch_lc

    goto :lc_done

    :catch_lc

    :lc_done
    const-string v0, "onCreate"

    const-string v1, "done"

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    # DRE may replace our uncaught-handler during loadLibrary/c(); re-assert ours
    # so the guard exception gets logged with its REAL class name.
    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->install()V

    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->handlerName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "handler-after-onCreate"

    invoke-static {v1, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

# static void writeDiag(String stage, String detail)
# Mirrors one line to logcat (tag RemuruDiag) AND appends it to
# getFilesDir()/remuru-diag.txt. Never throws.
.method private static ensureOrig()Ljava/lang/String;
    .locals 8

    :try_start
    sget-object v0, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    check-cast v0, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->getFilesDir()Ljava/io/File;

    move-result-object v1

    new-instance v2, Ljava/io/File;

    const-string v3, "orig.apk"

    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :extract

    invoke-virtual {v2}, Ljava/io/File;->length()J

    move-result-wide v4

    const-wide v6, 0x53a5fe8L

    cmp-long v1, v4, v6

    if-nez v1, :extract

    goto :done

    :extract
    sget-object v0, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    check-cast v0, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const-string v1, "orig.apk"

    invoke-virtual {v0, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    const/16 v3, 0x2000

    new-array v3, v3, [B

    :copy_loop
    invoke-virtual {v0, v3}, Ljava/io/InputStream;->read([B)I

    move-result v4

    if-lez v4, :copy_done

    const/4 v5, 0x0

    invoke-virtual {v1, v3, v5, v4}, Ljava/io/OutputStream;->write([BII)V

    goto :copy_loop

    :copy_done
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    :done
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    return-object v0
    :try_end
    .catch Ljava/lang/Throwable; {:try_start .. :try_end} :err

    :err
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ERR:"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    return-object v1
.end method


.method private static doSpoof(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    # ---------- ApplicationInfo.sourceDir spoof ----------
    :try_start_ai
    const-string v1, "android.app.ActivityThread"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "currentActivityThread"

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v2, v3, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "mPackages"

    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v3, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    sget-object v3, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    check-cast v3, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v3}, Lcom/sand/airdroidkids/ProtectedSandApp;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v4, v2, Ljava/lang/ref/Reference;

    if-eqz v4, :ai_direct

    check-cast v2, Ljava/lang/ref/Reference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    :ai_direct
    if-eqz v2, :ai_null

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "mApplicationInfo"

    invoke-virtual {v3, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v3, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/pm/ApplicationInfo;

    iput-object p0, v3, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    iput-object p0, v3, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    const-string v3, "ai=OK; "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :ai_done

    :ai_null
    const-string v3, "ai=null; "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :ai_done
    :try_end_ai
    .catch Ljava/lang/Throwable; {:try_start_ai .. :try_end_ai} :ai_catch

    goto :dex_start

    :ai_catch
    move-exception v3

    const-string v4, "ai=FAIL:"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "; "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    # ---------- classloader dex-path spoof (Element.path + DexFile.mFileName) ----------
    :dex_start
    :try_start_dex
    sget-object v1, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    check-cast v1, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const-string v2, "dalvik.system.BaseDexClassLoader"

    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v3, "pathList"

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v3, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :dex_null

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "dexElements"

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v3, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/Object;

    array-length v2, v1

    const/4 v3, 0x0

    :dex_loop
    if-ge v3, v2, :dex_done

    aget-object v4, v1, v3

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-string v6, "path"

    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v5, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :dex_file

    if-nez v3, :patch_path

    const-string v7, " dex0="

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :patch_path
    new-instance v7, Ljava/io/File;

    invoke-direct {v7, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4, v7}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :dex_file
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-string v6, "dexFile"

    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v5, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :dex_next

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    const-string v8, "mFileName"

    invoke-virtual {v7, v8}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    const/4 v8, 0x1

    invoke-virtual {v7, v8}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v7, v6, p0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :dex_next
    add-int/lit8 v3, v3, 0x1

    goto :dex_loop

    :dex_done
    const-string v1, " dex=patched;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :dex_end

    :dex_null
    const-string v1, " dex=null;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :dex_end
    :try_end_dex
    .catch Ljava/lang/Throwable; {:try_start_dex .. :try_end_dex} :dex_catch

    goto :pm_start

    :dex_catch
    move-exception v1

    const-string v2, " dex=FAIL:"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    # ---------- PackageManager proxy ----------
    :pm_start
    :try_start_pm
    const-string v1, "android.app.ActivityThread"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "getPackageManager"

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v2, v3, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :pm_null

    const-string v3, "android.content.pm.IPackageManager"

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    new-instance v4, Lremuru/spoof/PMSpoof;

    sget-object v5, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    check-cast v5, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v5}, Lcom/sand/airdroidkids/ProtectedSandApp;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v2, p0, v5}, Lremuru/spoof/PMSpoof;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5

    const/4 v6, 0x1

    new-array v6, v6, [Ljava/lang/Class;

    const/4 v7, 0x0

    aput-object v3, v6, v7

    invoke-static {v5, v6, v4}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v4

    sput-object v4, Lcom/sand/airdroidkids/ProtectedSandApp;->spoofProxy:Ljava/lang/Object;

    const-string v5, "sPackageManager"

    invoke-virtual {v1, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 v6, 0x0

    invoke-virtual {v5, v6, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v5, "proxy=OK; "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :pm_done

    :pm_null
    const-string v5, "pm=null; "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :pm_done
    :try_end_pm
    .catch Ljava/lang/Throwable; {:try_start_pm .. :try_end_pm} :pm_catch

    goto :cached_start

    :pm_catch
    move-exception v5

    const-string v6, "proxy=FAIL:"

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "; "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    # ---------- cached ApplicationPackageManager.mPM ----------
    :cached_start
    :try_start_cached
    sget-object v4, Lcom/sand/airdroidkids/ProtectedSandApp;->spoofProxy:Ljava/lang/Object;

    if-eqz v4, :cached_skip

    const-string v1, "android.content.ContextWrapper"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "mBase"

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    sget-object v3, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cached_none

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v3, "mPackageManager"

    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    const/4 v5, 0x1

    invoke-virtual {v3, v5}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v3, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cached_none

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-string v6, "mPM"

    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    sget-object v6, Lcom/sand/airdroidkids/ProtectedSandApp;->spoofProxy:Ljava/lang/Object;

    invoke-virtual {v5, v1, v6}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v5, "cachedPM=patched; "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :cached_done

    :cached_none
    const-string v5, "cachedPM=none; "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :cached_done

    :cached_skip
    const-string v5, "cachedPM=no-proxy; "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cached_done
    :try_end_cached
    .catch Ljava/lang/Throwable; {:try_start_cached .. :try_end_cached} :cached_catch

    goto :verify_start

    :cached_catch
    move-exception v5

    const-string v6, "cachedPM=FAIL:"

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    # ---------- end-to-end self-test: what do PM queries return NOW? ----------
    :verify_start
    :try_start_verify
    sget-object v2, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    check-cast v2, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v2}, Landroid/content/ContextWrapper;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    invoke-virtual {v2}, Lcom/sand/airdroidkids/ProtectedSandApp;->getPackageName()Ljava/lang/String;

    move-result-object v4

    # --- GET_SIGNATURES (0x40) -> signatures[0] ---
    const/16 v5, 0x40

    invoke-virtual {v3, v4, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v5

    iget-object v6, v5, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    if-eqz v6, :v1_none

    array-length v7, v6

    if-eqz v7, :v1_none

    const/4 v7, 0x0

    aget-object v6, v6, v7

    invoke-virtual {v6}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object v6

    const-string v7, "SHA-256"

    invoke-static {v7}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v7

    invoke-virtual {v7, v6}, Ljava/security/MessageDigest;->update([B)V

    invoke-virtual {v7}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v6

    new-instance v7, Ljava/math/BigInteger;

    const/4 v8, 0x1

    invoke-direct {v7, v8, v6}, Ljava/math/BigInteger;-><init>(I[B)V

    const/16 v8, 0x10

    invoke-virtual {v7, v8}, Ljava/math/BigInteger;->toString(I)Ljava/lang/String;

    move-result-object v6

    const-string v7, " sig="

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :v1_done

    :v1_none
    const-string v6, " sig=none"

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :v1_done
    :verify_done
    :try_end_verify
    .catch Ljava/lang/Throwable; {:try_start_verify .. :try_end_verify} :verify_catch

    goto :done_spoof

    :verify_catch
    move-exception v6

    const-string v7, "verify=FAIL:"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :done_spoof
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    return-object v1
.end method


.method private static handlerName()Ljava/lang/String;
    .locals 2

    :try_start
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    if-eqz v0, :none

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    return-object v1

    :none
    const-string v1, "null"

    return-object v1
    :try_end
    .catch Ljava/lang/Throwable; {:try_start .. :try_end} :err

    :err
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ERR:"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    return-object v1
.end method


.method public static writeDiag(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    :try_start_w
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "RemuruDiag"

    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    if-eqz v0, :end_w

    check-cast v0, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->getFilesDir()Ljava/io/File;

    move-result-object v1

    if-eqz v1, :end_w

    new-instance v2, Ljava/io/File;

    const-string v3, "remuru-diag.txt"

    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v3, Ljava/io/FileWriter;

    const/4 v4, 0x1

    invoke-direct {v3, v2, v4}, Ljava/io/FileWriter;-><init>(Ljava/io/File;Z)V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, " ["

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "] "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\n"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/io/FileWriter;->write(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/FileWriter;->close()V
    :try_end_w
    .catch Ljava/lang/Throwable; {:try_start_w .. :try_end_w} :catch_w

    goto :end_w

    :catch_w
    move-exception v0

    :end_w
    return-void
.end method

# static String probe(String className)
# Class.forName WITHOUT initialising the class; reports load result.
.method public static probe(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    :try_start_p
    const-class v0, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {p0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "LOADED "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " via "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    if-eqz v0, :boot

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :cat

    :boot
    const-string v0, "<boot>"

    :cat
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
    :try_end_p
    .catch Ljava/lang/Throwable; {:try_start_p .. :try_end_p} :catch_p

    :catch_p
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "FAILED "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

# static void install() - register ProtectedSandApp as the default
# uncaught-exception handler (records every Java crash to logcat+file).
.method public static declared-synchronized install()V
    .locals 3

    sget-boolean v0, Lcom/sand/airdroidkids/ProtectedSandApp;->diagInstalled:Z

    if-nez v0, :reapply

    const/4 v0, 0x1

    sput-boolean v0, Lcom/sand/airdroidkids/ProtectedSandApp;->diagInstalled:Z

    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    sput-object v0, Lcom/sand/airdroidkids/ProtectedSandApp;->previousHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    :reapply
    sget-object v0, Lcom/sand/airdroidkids/ProtectedSandApp;->a:Ljava/lang/Object;

    if-eqz v0, :skip

    check-cast v0, Lcom/sand/airdroidkids/ProtectedSandApp;

    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    :skip
    return-void
.end method

# void uncaughtException(Thread, Throwable) - log full trace, persist it,
# then delegate to the original handler so system behaviour is unchanged.
.method public uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 3

    :try_start_u
    const-string v0, "RemuruDiag"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "CRASH class="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " msg="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "RemuruDiag"

    const-string v1, "FATAL EXCEPTION captured"

    invoke-static {v0, v1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "CRASH on thread "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CRASH"

    invoke-static {v1, v0}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_u
    .catch Ljava/lang/Throwable; {:try_start_u .. :try_end_u} :catch_u

    goto :delegate

    :catch_u
    move-exception v0

    :delegate
    sget-object v0, Lcom/sand/airdroidkids/ProtectedSandApp;->previousHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    if-eqz v0, :no_prev

    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void

    :no_prev
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    const/16 v0, 0xa

    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    return-void
.end method
