.class public Lcom/sand/airdroidkids/ProtectedSandApp;
.super Landroid/app/Application;


# static fields
.field private static a:Ljava/lang/Object;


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
    const-string v0, "RemuruDiag"
    const-string v1, "fresh-identity: wiped (new device id active)"
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    goto :fi_after
    :try_end_fi
    .catch Ljava/lang/Throwable; {:try_start_fi .. :try_end_fi} :fi_catch
    goto :fi_after
    :fi_catch
    move-exception v6
    const-string v0, "RemuruDiag"
    invoke-static {v6}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;
    move-result-object v1
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :fi_after

    invoke-direct {p0}, Lcom/sand/airdroidkids/ProtectedSandApp;->b()V

    const-string v0, "dexprotector"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public onCreate()V
    .locals 0

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->c()V

    return-void
.end method
