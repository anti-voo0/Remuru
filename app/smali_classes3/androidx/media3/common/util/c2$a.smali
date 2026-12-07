.class final Landroidx/media3/common/util/c2$a;
.super Ljava/lang/Object;
.source "WifiLockManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/c2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Landroid/net/wifi/WifiManager$WifiLock;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/c2$a;->a:Landroid/content/Context;

    .line 6
    return-void
.end method

.method public static synthetic a(Landroidx/media3/common/util/c2$a;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/util/c2$a;->d(Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 4
    return-void
.end method

.method static synthetic b(Landroidx/media3/common/util/c2$a;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/util/c2$a;->c(Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 4
    return-void
.end method

.method private c(Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Ljava/lang/Thread;

    .line 9
    new-instance v1, Landroidx/media3/common/util/b2;

    .line 11
    invoke-direct {v1, p0, p1}, Landroidx/media3/common/util/b2;-><init>(Landroidx/media3/common/util/c2$a;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 14
    const-string p1, "ExoPlayer:WifiLockManager"

    .line 16
    invoke-direct {v0, v1, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 19
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 22
    :cond_0
    return-void
.end method

.method private declared-synchronized d(Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 5
    move-result p1

    .line 6
    if-eqz p1, :cond_0

    .line 8
    iget-object p1, p0, Landroidx/media3/common/util/c2$a;->b:Landroid/net/wifi/WifiManager$WifiLock;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p1}, Landroid/net/wifi/WifiManager$WifiLock;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method


# virtual methods
.method public e(ZZ)V
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    iget-object v0, p0, Landroidx/media3/common/util/c2$a;->b:Landroid/net/wifi/WifiManager$WifiLock;

    .line 5
    if-nez v0, :cond_2

    .line 7
    iget-object v0, p0, Landroidx/media3/common/util/c2$a;->a:Landroid/content/Context;

    .line 9
    const-string v1, "android.permission.WAKE_LOCK"

    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 14
    move-result v0

    .line 15
    const-string v1, "WifiLockManager"

    .line 17
    if-eqz v0, :cond_0

    .line 19
    const-string p1, "WAKE_LOCK permission not granted, can\'t acquire wake lock for playback"

    .line 21
    invoke-static {v1, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/util/c2$a;->a:Landroid/content/Context;

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    move-result-object v0

    .line 31
    const-string v2, "wifi"

    .line 33
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/net/wifi/WifiManager;

    .line 39
    if-nez v0, :cond_1

    .line 41
    const-string p1, "WifiManager is null, therefore not creating the WifiLock."

    .line 43
    invoke-static {v1, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    return-void

    .line 47
    :cond_1
    const/4 v1, 0x3

    .line 48
    const-string v2, "ExoPlayer:WifiLockManager"

    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/net/wifi/WifiManager;->createWifiLock(ILjava/lang/String;)Landroid/net/wifi/WifiManager$WifiLock;

    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Landroidx/media3/common/util/c2$a;->b:Landroid/net/wifi/WifiManager$WifiLock;

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-virtual {v0, v1}, Landroid/net/wifi/WifiManager$WifiLock;->setReferenceCounted(Z)V

    .line 60
    :cond_2
    iget-object v0, p0, Landroidx/media3/common/util/c2$a;->b:Landroid/net/wifi/WifiManager$WifiLock;

    .line 62
    if-nez v0, :cond_3

    .line 64
    return-void

    .line 65
    :cond_3
    invoke-static {p1, p2}, Landroidx/media3/common/util/c2;->d(ZZ)Z

    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_4

    .line 71
    iget-object p1, p0, Landroidx/media3/common/util/c2$a;->b:Landroid/net/wifi/WifiManager$WifiLock;

    .line 73
    invoke-virtual {p1}, Landroid/net/wifi/WifiManager$WifiLock;->acquire()V

    .line 76
    return-void

    .line 77
    :cond_4
    iget-object p1, p0, Landroidx/media3/common/util/c2$a;->b:Landroid/net/wifi/WifiManager$WifiLock;

    .line 79
    invoke-virtual {p1}, Landroid/net/wifi/WifiManager$WifiLock;->release()V

    .line 82
    return-void
.end method
