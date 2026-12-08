.class public Lcom/sand/airdroidkids/ProtectedSandApp;
.super Landroid/app/Application;
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# static fields
.field private static a:Ljava/lang/Object;

.field private static diagInstalled:Z

.field private static previousHandler:Ljava/lang/Thread$UncaughtExceptionHandler;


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
    .locals 3

    invoke-super {p0, p1}, Landroid/app/Application;->attachBaseContext(Landroid/content/Context;)V

    invoke-static {}, Lcom/sand/airdroidkids/ProtectedSandApp;->install()V

    invoke-direct {p0}, Lcom/sand/airdroidkids/ProtectedSandApp;->b()V

    const-string v0, "attach"

    const-string v1, "pin-bypassed; loading dexprotector"

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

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

    const-string v0, "onCreate"

    const-string v1, "done"

    invoke-static {v0, v1}, Lcom/sand/airdroidkids/ProtectedSandApp;->writeDiag(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

# static void writeDiag(String stage, String detail)
# Mirrors one line to logcat (tag RemuruDiag) AND appends it to
# getFilesDir()/remuru-diag.txt. Never throws.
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

    if-nez v0, :do_install

    return-void

    :do_install
    const/4 v0, 0x1

    sput-boolean v0, Lcom/sand/airdroidkids/ProtectedSandApp;->diagInstalled:Z

    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    sput-object v0, Lcom/sand/airdroidkids/ProtectedSandApp;->previousHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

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
