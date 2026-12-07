.class final Lcom/bumptech/glide/load/engine/executor/b;
.super Ljava/lang/Object;
.source "RuntimeCompat.java"


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Ljava/lang/String;

.field private static final c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "GlideRuntimeCompat"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/b;->a:Ljava/lang/String;

    const-string v0, "cpu[0-9]+"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/b;->b:Ljava/lang/String;

    const-string v0, "/sys/devices/system/cpu/"

    sput-object v0, Lcom/bumptech/glide/load/engine/executor/b;->c:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a()I
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private static b()I
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    new-instance v1, Ljava/io/File;

    .line 7
    const-string v2, "/sys/devices/system/cpu/"

    .line 9
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    const-string v2, "cpu[0-9]+"

    .line 14
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 17
    move-result-object v2

    .line 18
    new-instance v3, Lcom/bumptech/glide/load/engine/executor/b$a;

    .line 20
    invoke-direct {v3, v2}, Lcom/bumptech/glide/load/engine/executor/b$a;-><init>(Ljava/util/regex/Pattern;)V

    .line 23
    invoke-virtual {v1, v3}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 26
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    :try_start_1
    const-string v1, "GlideRuntimeCompat"

    .line 33
    const/4 v2, 0x6

    .line 34
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 40
    const/4 v1, 0x0

    .line 41
    :goto_0
    if-eqz v1, :cond_0

    .line 43
    array-length v0, v1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    :goto_1
    const/4 v1, 0x1

    .line 47
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 50
    move-result v0

    .line 51
    return v0

    .line 52
    :catchall_1
    move-exception v1

    .line 53
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 56
    throw v1
.end method
