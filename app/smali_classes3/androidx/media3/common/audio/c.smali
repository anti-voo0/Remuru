.class public final Landroidx/media3/common/audio/c;
.super Ljava/lang/Object;
.source "AudioBecomingNoisyManager.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/audio/c$b;,
        Landroidx/media3/common/audio/c$c;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/common/audio/c$b;

.field private final c:Landroidx/media3/common/util/x;

.field private d:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/audio/c$c;Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/common/audio/c;->a:Landroid/content/Context;

    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-interface {p5, p2, p1}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Landroidx/media3/common/audio/c;->c:Landroidx/media3/common/util/x;

    .line 17
    new-instance p2, Landroidx/media3/common/audio/c$b;

    .line 19
    invoke-interface {p5, p3, p1}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 22
    move-result-object p3

    .line 23
    invoke-direct {p2, p0, p3, p4, p1}, Landroidx/media3/common/audio/c$b;-><init>(Landroidx/media3/common/audio/c;Landroidx/media3/common/util/x;Landroidx/media3/common/audio/c$c;Landroidx/media3/common/audio/c$a;)V

    .line 26
    iput-object p2, p0, Landroidx/media3/common/audio/c;->b:Landroidx/media3/common/audio/c$b;

    .line 28
    return-void
.end method

.method public static synthetic a(Landroidx/media3/common/audio/c;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/c;->a:Landroid/content/Context;

    .line 3
    iget-object p0, p0, Landroidx/media3/common/audio/c;->b:Landroidx/media3/common/audio/c$b;

    .line 5
    new-instance v1, Landroid/content/IntentFilter;

    .line 7
    const-string v2, "android.media.AUDIO_BECOMING_NOISY"

    .line 9
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v0, p0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 15
    return-void
.end method

.method public static synthetic b(Landroidx/media3/common/audio/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/c;->a:Landroid/content/Context;

    .line 3
    iget-object p0, p0, Landroidx/media3/common/audio/c;->b:Landroidx/media3/common/audio/c$b;

    .line 5
    invoke-virtual {v0, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    return-void
.end method

.method static synthetic c(Landroidx/media3/common/audio/c;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/audio/c;->d:Z

    .line 3
    return p0
.end method


# virtual methods
.method public d(Z)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnprotectedReceiver"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/c;->d:Z

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    iget-object p1, p0, Landroidx/media3/common/audio/c;->c:Landroidx/media3/common/util/x;

    .line 10
    new-instance v0, Landroidx/media3/common/audio/a;

    .line 12
    invoke-direct {v0, p0}, Landroidx/media3/common/audio/a;-><init>(Landroidx/media3/common/audio/c;)V

    .line 15
    invoke-interface {p1, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Landroidx/media3/common/audio/c;->d:Z

    .line 21
    return-void

    .line 22
    :cond_1
    iget-object p1, p0, Landroidx/media3/common/audio/c;->c:Landroidx/media3/common/util/x;

    .line 24
    new-instance v0, Landroidx/media3/common/audio/b;

    .line 26
    invoke-direct {v0, p0}, Landroidx/media3/common/audio/b;-><init>(Landroidx/media3/common/audio/c;)V

    .line 29
    invoke-interface {p1, v0}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 32
    const/4 p1, 0x0

    .line 33
    iput-boolean p1, p0, Landroidx/media3/common/audio/c;->d:Z

    .line 35
    return-void
.end method
