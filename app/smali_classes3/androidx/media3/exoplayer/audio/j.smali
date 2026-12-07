.class public final Landroidx/media3/exoplayer/audio/j;
.super Ljava/lang/Object;
.source "AudioCapabilitiesReceiver.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/j$e;,
        Landroidx/media3/exoplayer/audio/j$b;,
        Landroidx/media3/exoplayer/audio/j$d;,
        Landroidx/media3/exoplayer/audio/j$c;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/exoplayer/audio/j$e;

.field private final c:Landroid/os/Handler;

.field private final d:Landroidx/media3/exoplayer/audio/j$b;

.field private final e:Landroid/content/BroadcastReceiver;

.field private final f:Landroidx/media3/exoplayer/audio/j$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Landroidx/media3/exoplayer/util/n;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Landroidx/media3/exoplayer/audio/e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Landroid/media/AudioDeviceInfo;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Landroidx/media3/common/h;

.field private k:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/audio/j$e;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    const/4 v1, 0x0

    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/media3/exoplayer/audio/j;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/audio/j$e;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/audio/j$e;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;)V
    .locals 0
    .param p4    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/j;->b:Landroidx/media3/exoplayer/audio/j$e;

    .line 7
    iput-object p3, p0, Landroidx/media3/exoplayer/audio/j;->j:Landroidx/media3/common/h;

    .line 8
    iput-object p4, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 9
    invoke-static {}, Landroidx/media3/common/util/r1;->L()Landroid/os/Handler;

    move-result-object p2

    iput-object p2, p0, Landroidx/media3/exoplayer/audio/j;->c:Landroid/os/Handler;

    .line 10
    new-instance p3, Landroidx/media3/exoplayer/audio/j$b;

    const/4 p4, 0x0

    invoke-direct {p3, p0, p4}, Landroidx/media3/exoplayer/audio/j$b;-><init>(Landroidx/media3/exoplayer/audio/j;Landroidx/media3/exoplayer/audio/j$a;)V

    iput-object p3, p0, Landroidx/media3/exoplayer/audio/j;->d:Landroidx/media3/exoplayer/audio/j$b;

    .line 11
    new-instance p3, Landroidx/media3/exoplayer/audio/j$d;

    invoke-direct {p3, p0, p4}, Landroidx/media3/exoplayer/audio/j$d;-><init>(Landroidx/media3/exoplayer/audio/j;Landroidx/media3/exoplayer/audio/j$a;)V

    iput-object p3, p0, Landroidx/media3/exoplayer/audio/j;->e:Landroid/content/BroadcastReceiver;

    .line 12
    invoke-static {}, Landroidx/media3/exoplayer/audio/e;->m()Landroid/net/Uri;

    move-result-object p3

    if-eqz p3, :cond_0

    .line 13
    new-instance p4, Landroidx/media3/exoplayer/audio/j$c;

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-direct {p4, p0, p2, p1, p3}, Landroidx/media3/exoplayer/audio/j$c;-><init>(Landroidx/media3/exoplayer/audio/j;Landroid/os/Handler;Landroid/content/ContentResolver;Landroid/net/Uri;)V

    .line 15
    :cond_0
    iput-object p4, p0, Landroidx/media3/exoplayer/audio/j;->f:Landroidx/media3/exoplayer/audio/j$c;

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/audio/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/j;->o()V

    .line 4
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/audio/j;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/j;->h()Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/audio/j;)Landroidx/media3/common/h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/j;->j:Landroidx/media3/common/h;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/audio/j;)Landroid/media/AudioDeviceInfo;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/audio/j;Landroid/media/AudioDeviceInfo;)Landroid/media/AudioDeviceInfo;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 3
    return-object p1
.end method

.method static synthetic f(Landroidx/media3/exoplayer/audio/j;Landroidx/media3/exoplayer/audio/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/j;->i(Landroidx/media3/exoplayer/audio/e;)V

    .line 4
    return-void
.end method

.method static synthetic g(Landroidx/media3/exoplayer/audio/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/j;->o()V

    .line 4
    return-void
.end method

.method private h()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x20

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->g:Landroidx/media3/exoplayer/util/n;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/util/n;->b()Ljava/util/List;

    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method private i(Landroidx/media3/exoplayer/audio/e;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/j;->k:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->h:Landroidx/media3/exoplayer/audio/e;

    .line 7
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/audio/e;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/j;->h:Landroidx/media3/exoplayer/audio/e;

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->b:Landroidx/media3/exoplayer/audio/j$e;

    .line 17
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/j$e;->a(Landroidx/media3/exoplayer/audio/e;)V

    .line 20
    :cond_0
    return-void
.end method

.method private o()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/j;->h()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/j;->j:Landroidx/media3/common/h;

    .line 9
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 11
    invoke-static {v1, v2, v3, v0}, Landroidx/media3/exoplayer/audio/e;->i(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/audio/j;->i(Landroidx/media3/exoplayer/audio/e;)V

    .line 18
    return-void
.end method


# virtual methods
.method public j(Landroidx/media3/exoplayer/audio/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/j;->i(Landroidx/media3/exoplayer/audio/e;)V

    .line 4
    return-void
.end method

.method public k()Landroidx/media3/exoplayer/audio/e;
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/j;->k:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->h:Landroidx/media3/exoplayer/audio/e;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    return-object v0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/j;->k:Z

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->f:Landroidx/media3/exoplayer/audio/j$c;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/j$c;->a()V

    .line 21
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 23
    invoke-static {v0}, Landroidx/media3/common/audio/m;->c(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->d:Landroidx/media3/exoplayer/audio/j$b;

    .line 29
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/j;->c:Landroid/os/Handler;

    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/media/AudioManager;->registerAudioDeviceCallback(Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    .line 34
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    const/16 v1, 0x20

    .line 38
    if-lt v0, v1, :cond_2

    .line 40
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->g:Landroidx/media3/exoplayer/util/n;

    .line 42
    if-nez v0, :cond_2

    .line 44
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 46
    invoke-static {v0}, Landroidx/media3/common/util/r1;->y1(Landroid/content/Context;)Z

    .line 49
    move-result v0

    .line 50
    new-instance v1, Landroidx/media3/exoplayer/util/n;

    .line 52
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 54
    new-instance v3, Landroidx/media3/exoplayer/audio/i;

    .line 56
    invoke-direct {v3, p0}, Landroidx/media3/exoplayer/audio/i;-><init>(Landroidx/media3/exoplayer/audio/j;)V

    .line 59
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 62
    move-result-object v0

    .line 63
    invoke-direct {v1, v2, v3, v0}, Landroidx/media3/exoplayer/util/n;-><init>(Landroid/content/Context;Ljava/lang/Runnable;Ljava/lang/Boolean;)V

    .line 66
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/j;->g:Landroidx/media3/exoplayer/util/n;

    .line 68
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 70
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->e:Landroid/content/BroadcastReceiver;

    .line 72
    new-instance v2, Landroid/content/IntentFilter;

    .line 74
    const-string v3, "android.media.action.HDMI_AUDIO_PLUG"

    .line 76
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 79
    const/4 v3, 0x0

    .line 80
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/j;->c:Landroid/os/Handler;

    .line 82
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 85
    move-result-object v0

    .line 86
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/j;->h()Ljava/util/List;

    .line 89
    move-result-object v1

    .line 90
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 92
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/j;->j:Landroidx/media3/common/h;

    .line 94
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 96
    invoke-static {v2, v0, v3, v4, v1}, Landroidx/media3/exoplayer/audio/e;->h(Landroid/content/Context;Landroid/content/Intent;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/j;->h:Landroidx/media3/exoplayer/audio/e;

    .line 102
    return-object v0
.end method

.method public l(Landroidx/media3/common/h;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->j:Landroidx/media3/common/h;

    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/j;->j:Landroidx/media3/common/h;

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 16
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/j;->h()Ljava/util/List;

    .line 19
    move-result-object v2

    .line 20
    invoke-static {v0, p1, v1, v2}, Landroidx/media3/exoplayer/audio/e;->i(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/j;->i(Landroidx/media3/exoplayer/audio/e;)V

    .line 27
    return-void
.end method

.method public m(Landroid/media/AudioDeviceInfo;)V
    .locals 3
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/j;->i:Landroid/media/AudioDeviceInfo;

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->j:Landroidx/media3/common/h;

    .line 16
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/j;->h()Ljava/util/List;

    .line 19
    move-result-object v2

    .line 20
    invoke-static {v0, v1, p1, v2}, Landroidx/media3/exoplayer/audio/e;->i(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/j;->i(Landroidx/media3/exoplayer/audio/e;)V

    .line 27
    return-void
.end method

.method public n()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/j;->k:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/j;->h:Landroidx/media3/exoplayer/audio/e;

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 11
    invoke-static {v1}, Landroidx/media3/common/audio/m;->c(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/j;->d:Landroidx/media3/exoplayer/audio/j$b;

    .line 17
    invoke-virtual {v1, v2}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V

    .line 20
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    const/16 v2, 0x20

    .line 24
    if-lt v1, v2, :cond_1

    .line 26
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->g:Landroidx/media3/exoplayer/util/n;

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-virtual {v1}, Landroidx/media3/exoplayer/util/n;->g()V

    .line 33
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/j;->g:Landroidx/media3/exoplayer/util/n;

    .line 35
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->a:Landroid/content/Context;

    .line 37
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j;->e:Landroid/content/BroadcastReceiver;

    .line 39
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 42
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j;->f:Landroidx/media3/exoplayer/audio/j$c;

    .line 44
    if-eqz v0, :cond_2

    .line 46
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/j$c;->b()V

    .line 49
    :cond_2
    const/4 v0, 0x0

    .line 50
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/j;->k:Z

    .line 52
    return-void
.end method
