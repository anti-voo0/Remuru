.class public final Landroidx/media3/common/audio/m;
.super Ljava/lang/Object;
.source "AudioManagerCompat.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/audio/m$a;
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field public static final b:I = 0x0

.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:I = 0x3

.field public static final f:I = 0x4

.field private static g:Landroid/media/AudioManager;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private static h:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "AudioManagerCompat"

    sput-object v0, Landroidx/media3/common/audio/m;->a:Ljava/lang/String;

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

.method public static synthetic a(Landroid/content/Context;Landroidx/media3/common/util/p;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "audio"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/media/AudioManager;

    .line 9
    sput-object p0, Landroidx/media3/common/audio/m;->g:Landroid/media/AudioManager;

    .line 11
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z

    .line 14
    return-void
.end method

.method public static b(Landroid/media/AudioManager;Landroidx/media3/common/audio/i;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/audio/i;->d()Landroid/media/AudioFocusRequest;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static declared-synchronized c(Landroid/content/Context;)Landroid/media/AudioManager;
    .locals 4

    .prologue
    .line 1
    const-class v0, Landroidx/media3/common/audio/m;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p0

    .line 8
    sget-object v1, Landroidx/media3/common/audio/m;->h:Landroid/content/Context;

    .line 10
    if-eq v1, p0, :cond_0

    .line 12
    const/4 v1, 0x0

    .line 13
    sput-object v1, Landroidx/media3/common/audio/m;->g:Landroid/media/AudioManager;

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    :goto_0
    sget-object v1, Landroidx/media3/common/audio/m;->g:Landroid/media/AudioManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-eqz v1, :cond_1

    .line 22
    monitor-exit v0

    .line 23
    return-object v1

    .line 24
    :cond_1
    :try_start_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_3

    .line 30
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 33
    move-result-object v2

    .line 34
    if-ne v1, v2, :cond_2

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    new-instance v1, Landroidx/media3/common/util/p;

    .line 39
    invoke-direct {v1}, Landroidx/media3/common/util/p;-><init>()V

    .line 42
    invoke-static {}, Landroidx/media3/common/util/c;->a()Ljava/util/concurrent/Executor;

    .line 45
    move-result-object v2

    .line 46
    new-instance v3, Landroidx/media3/common/audio/l;

    .line 48
    invoke-direct {v3, p0, v1}, Landroidx/media3/common/audio/l;-><init>(Landroid/content/Context;Landroidx/media3/common/util/p;)V

    .line 51
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 54
    invoke-virtual {v1}, Landroidx/media3/common/util/p;->c()V

    .line 57
    sget-object p0, Landroidx/media3/common/audio/m;->g:Landroid/media/AudioManager;

    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    monitor-exit v0

    .line 63
    return-object p0

    .line 64
    :cond_3
    :goto_1
    :try_start_2
    const-string v1, "audio"

    .line 66
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Landroid/media/AudioManager;

    .line 72
    sput-object p0, Landroidx/media3/common/audio/m;->g:Landroid/media/AudioManager;

    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 77
    monitor-exit v0

    .line 78
    return-object p0

    .line 79
    :goto_2
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 80
    throw p0
.end method

.method public static d(Landroid/media/AudioManager;I)I
    .locals 0
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static e(Landroid/media/AudioManager;I)I
    .locals 2
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0, p1}, Landroidx/media3/common/audio/k;->a(Landroid/media/AudioManager;I)I

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public static f(Landroid/media/AudioManager;I)I
    .locals 3

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 4
    move-result p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    const-string v2, "Could not retrieve stream volume for stream type "

    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    const-string v2, "AudioManagerCompat"

    .line 23
    invoke-static {v2, v1, v0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    invoke-virtual {p0, p1}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method public static g(Landroid/media/AudioManager;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/media/AudioManager;->isStreamMute(I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static h(Landroid/media/AudioManager;Landroidx/media3/common/audio/i;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/audio/i;->d()Landroid/media/AudioFocusRequest;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioFocusRequest;)I

    .line 8
    move-result p0

    .line 9
    return p0
.end method
