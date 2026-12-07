.class Lcom/google/firebase/messaging/f1;
.super Ljava/lang/Object;
.source "SyncTask.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/messaging/f1$a;
    }
.end annotation


# instance fields
.field private final a:J

.field private final b:Landroid/os/PowerManager$WakeLock;

.field private final c:Lcom/google/firebase/messaging/FirebaseMessaging;

.field d:Ljava/util/concurrent/ExecutorService;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ThreadPoolCreation"
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/firebase/messaging/FirebaseMessaging;J)V
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InvalidWakeLockTag"
        }
    .end annotation

    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 6
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 8
    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 10
    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 13
    new-instance v7, Lcom/google/android/gms/common/util/concurrent/NamedThreadFactory;

    .line 15
    const-string v1, "firebase-iid-executor"

    .line 17
    invoke-direct {v7, v1}, Lcom/google/android/gms/common/util/concurrent/NamedThreadFactory;-><init>(Ljava/lang/String;)V

    .line 20
    const/4 v2, 0x1

    .line 21
    const-wide/16 v3, 0x1e

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 27
    iput-object v0, p0, Lcom/google/firebase/messaging/f1;->d:Ljava/util/concurrent/ExecutorService;

    .line 29
    iput-object p1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 31
    iput-wide p2, p0, Lcom/google/firebase/messaging/f1;->a:J

    .line 33
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 36
    move-result-object p1

    .line 37
    const-string p2, "power"

    .line 39
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroid/os/PowerManager;

    .line 45
    const/4 p2, 0x1

    .line 46
    const-string p3, "fiid-sync"

    .line 48
    invoke-virtual {p1, p2, p3}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lcom/google/firebase/messaging/f1;->b:Landroid/os/PowerManager$WakeLock;

    .line 54
    const/4 p2, 0x0

    .line 55
    invoke-virtual {p1, p2}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V

    .line 58
    return-void
.end method

.method static synthetic a(Lcom/google/firebase/messaging/f1;)Lcom/google/firebase/messaging/FirebaseMessaging;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 3
    return-object p0
.end method

.method static c()Z
    .locals 2

    .prologue
    .line 1
    const-string v0, "FirebaseMessaging"

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method


# virtual methods
.method b()Landroid/content/Context;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->x()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method d()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "connectivity"

    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 23
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method e()Z
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 4
    invoke-virtual {v1}, Lcom/google/firebase/messaging/FirebaseMessaging;->r()Ljava/lang/String;

    .line 7
    move-result-object v1

    .line 8
    if-nez v1, :cond_0

    .line 10
    return v0

    .line 11
    :cond_0
    const-string v1, "FirebaseMessaging"

    .line 13
    const/4 v2, 0x3

    .line 14
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :catch_0
    move-exception v1

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    return v0

    .line 22
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2}, Lcom/google/firebase/messaging/i0;->i(Ljava/lang/String;)Z

    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 32
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    return v0

    .line 36
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    if-nez v2, :cond_2

    .line 42
    return v0

    .line 43
    :cond_2
    throw v1
.end method

.method public run()V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WakelockTimeout"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/messaging/b1;->b()Lcom/google/firebase/messaging/b1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/firebase/messaging/b1;->e(Landroid/content/Context;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Lcom/google/firebase/messaging/f1;->b:Landroid/os/PowerManager$WakeLock;

    .line 17
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :try_start_0
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/firebase/messaging/FirebaseMessaging;->R(Z)V

    .line 27
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 29
    invoke-virtual {v1}, Lcom/google/firebase/messaging/FirebaseMessaging;->J()Z

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 35
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 37
    invoke-virtual {v1, v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->R(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    invoke-static {}, Lcom/google/firebase/messaging/b1;->b()Lcom/google/firebase/messaging/b1;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/google/firebase/messaging/b1;->e(Landroid/content/Context;)Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_4

    .line 54
    :goto_0
    iget-object v0, p0, Lcom/google/firebase/messaging/f1;->b:Landroid/os/PowerManager$WakeLock;

    .line 56
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_3

    .line 62
    :catch_0
    move-exception v1

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    :try_start_1
    invoke-static {}, Lcom/google/firebase/messaging/b1;->b()Lcom/google/firebase/messaging/b1;

    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1, v2}, Lcom/google/firebase/messaging/b1;->d(Landroid/content/Context;)Z

    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_2

    .line 78
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->d()Z

    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_2

    .line 84
    new-instance v1, Lcom/google/firebase/messaging/f1$a;

    .line 86
    invoke-direct {v1, p0}, Lcom/google/firebase/messaging/f1$a;-><init>(Lcom/google/firebase/messaging/f1;)V

    .line 89
    invoke-virtual {v1}, Lcom/google/firebase/messaging/f1$a;->a()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    invoke-static {}, Lcom/google/firebase/messaging/b1;->b()Lcom/google/firebase/messaging/b1;

    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Lcom/google/firebase/messaging/b1;->e(Landroid/content/Context;)Z

    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_4

    .line 106
    goto :goto_0

    .line 107
    :cond_2
    :try_start_2
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->e()Z

    .line 110
    move-result v1

    .line 111
    if-eqz v1, :cond_3

    .line 113
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 115
    invoke-virtual {v1, v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->R(Z)V

    .line 118
    goto :goto_1

    .line 119
    :cond_3
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 121
    iget-wide v2, p0, Lcom/google/firebase/messaging/f1;->a:J

    .line 123
    invoke-virtual {v1, v2, v3}, Lcom/google/firebase/messaging/FirebaseMessaging;->W(J)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 126
    :goto_1
    invoke-static {}, Lcom/google/firebase/messaging/b1;->b()Lcom/google/firebase/messaging/b1;

    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v0, v1}, Lcom/google/firebase/messaging/b1;->e(Landroid/content/Context;)Z

    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_4

    .line 140
    goto :goto_0

    .line 141
    :goto_2
    :try_start_3
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 144
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->c:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 146
    invoke-virtual {v1, v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->R(Z)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 149
    invoke-static {}, Lcom/google/firebase/messaging/b1;->b()Lcom/google/firebase/messaging/b1;

    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v0, v1}, Lcom/google/firebase/messaging/b1;->e(Landroid/content/Context;)Z

    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_4

    .line 163
    iget-object v0, p0, Lcom/google/firebase/messaging/f1;->b:Landroid/os/PowerManager$WakeLock;

    .line 165
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 168
    :cond_4
    return-void

    .line 169
    :goto_3
    invoke-static {}, Lcom/google/firebase/messaging/b1;->b()Lcom/google/firebase/messaging/b1;

    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {p0}, Lcom/google/firebase/messaging/f1;->b()Landroid/content/Context;

    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v1, v2}, Lcom/google/firebase/messaging/b1;->e(Landroid/content/Context;)Z

    .line 180
    move-result v1

    .line 181
    if-eqz v1, :cond_5

    .line 183
    iget-object v1, p0, Lcom/google/firebase/messaging/f1;->b:Landroid/os/PowerManager$WakeLock;

    .line 185
    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 188
    :cond_5
    throw v0
.end method
