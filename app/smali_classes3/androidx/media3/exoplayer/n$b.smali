.class final Landroidx/media3/exoplayer/n$b;
.super Ljava/lang/Object;
.source "DefaultSuitableOutputChecker.java"

# interfaces
.implements Landroidx/media3/exoplayer/h6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private a:Landroid/media/AudioManager;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Landroid/media/AudioDeviceCallback;

.field private c:Landroidx/media3/common/util/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/media3/exoplayer/n$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/h6$a;Ljava/lang/Boolean;Ljava/lang/Boolean;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/h6$a;->a(Z)V

    .line 8
    return-void
.end method

.method public static d(Landroidx/media3/exoplayer/n$b;Landroid/content/Context;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$b;->c:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {p1}, Landroidx/media3/common/util/r1;->z1(Landroid/content/Context;)Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "audio"

    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/media/AudioManager;

    .line 21
    if-nez p1, :cond_1

    .line 23
    :goto_0
    return-void

    .line 24
    :cond_1
    iput-object p1, p0, Landroidx/media3/exoplayer/n$b;->a:Landroid/media/AudioManager;

    .line 26
    new-instance v0, Landroidx/media3/exoplayer/n$b$a;

    .line 28
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/n$b$a;-><init>(Landroidx/media3/exoplayer/n$b;)V

    .line 31
    iput-object v0, p0, Landroidx/media3/exoplayer/n$b;->b:Landroid/media/AudioDeviceCallback;

    .line 33
    new-instance v1, Landroid/os/Handler;

    .line 35
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 45
    invoke-virtual {p1, v0, v1}, Landroid/media/AudioManager;->registerAudioDeviceCallback(Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    .line 48
    iget-object p1, p0, Landroidx/media3/exoplayer/n$b;->c:Landroidx/media3/common/util/g;

    .line 50
    invoke-direct {p0}, Landroidx/media3/exoplayer/n$b;->i()Z

    .line 53
    move-result p0

    .line 54
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p1, p0}, Landroidx/media3/common/util/g;->g(Ljava/lang/Object;)V

    .line 61
    return-void
.end method

.method public static f(Landroidx/media3/exoplayer/n$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$b;->a:Landroid/media/AudioManager;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object p0, p0, Landroidx/media3/exoplayer/n$b;->b:Landroid/media/AudioDeviceCallback;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-virtual {v0, p0}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V

    .line 13
    :cond_0
    return-void
.end method

.method static synthetic g(Landroidx/media3/exoplayer/n$b;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/n$b;->i()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/n$b;)Landroidx/media3/common/util/g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/n$b;->c:Landroidx/media3/common/util/g;

    .line 3
    return-object p0
.end method

.method private i()Z
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$b;->a:Landroid/media/AudioManager;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 10
    move-result-object v0

    .line 11
    array-length v1, v0

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    if-ge v3, v1, :cond_7

    .line 16
    aget-object v4, v0, v3

    .line 18
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 21
    move-result v5

    .line 22
    const/16 v6, 0x8

    .line 24
    const/4 v7, 0x1

    .line 25
    if-eq v5, v6, :cond_6

    .line 27
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 30
    move-result v5

    .line 31
    const/4 v6, 0x5

    .line 32
    if-eq v5, v6, :cond_6

    .line 34
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 37
    move-result v5

    .line 38
    const/4 v6, 0x6

    .line 39
    if-eq v5, v6, :cond_6

    .line 41
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 44
    move-result v5

    .line 45
    const/16 v6, 0xb

    .line 47
    if-eq v5, v6, :cond_6

    .line 49
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 52
    move-result v5

    .line 53
    const/4 v6, 0x4

    .line 54
    if-eq v5, v6, :cond_6

    .line 56
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 59
    move-result v5

    .line 60
    const/4 v6, 0x3

    .line 61
    if-ne v5, v6, :cond_0

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 66
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 69
    move-result v6

    .line 70
    const/16 v8, 0x16

    .line 72
    if-ne v6, v8, :cond_1

    .line 74
    return v7

    .line 75
    :cond_1
    const/16 v6, 0x1c

    .line 77
    if-lt v5, v6, :cond_2

    .line 79
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 82
    move-result v6

    .line 83
    const/16 v8, 0x17

    .line 85
    if-ne v6, v8, :cond_2

    .line 87
    return v7

    .line 88
    :cond_2
    const/16 v6, 0x1f

    .line 90
    if-lt v5, v6, :cond_4

    .line 92
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 95
    move-result v6

    .line 96
    const/16 v8, 0x1a

    .line 98
    if-eq v6, v8, :cond_3

    .line 100
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 103
    move-result v6

    .line 104
    const/16 v8, 0x1b

    .line 106
    if-ne v6, v8, :cond_4

    .line 108
    :cond_3
    return v7

    .line 109
    :cond_4
    const/16 v6, 0x21

    .line 111
    if-lt v5, v6, :cond_5

    .line 113
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 116
    move-result v4

    .line 117
    const/16 v5, 0x1e

    .line 119
    if-ne v4, v5, :cond_5

    .line 121
    return v7

    .line 122
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 124
    goto :goto_0

    .line 125
    :cond_6
    :goto_1
    return v7

    .line 126
    :cond_7
    return v2
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$b;->c:Landroidx/media3/common/util/g;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/util/g;->d()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public b(Landroidx/media3/exoplayer/h6$a;Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/g;

    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 5
    new-instance v5, Landroidx/media3/exoplayer/p;

    .line 7
    invoke-direct {v5, p1}, Landroidx/media3/exoplayer/p;-><init>(Landroidx/media3/exoplayer/h6$a;)V

    .line 10
    move-object v3, p3

    .line 11
    move-object v2, p4

    .line 12
    move-object v4, p5

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/media3/common/util/g;-><init>(Ljava/lang/Object;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/common/util/g$a;)V

    .line 16
    iput-object v0, p0, Landroidx/media3/exoplayer/n$b;->c:Landroidx/media3/common/util/g;

    .line 18
    new-instance p1, Landroidx/media3/exoplayer/q;

    .line 20
    invoke-direct {p1, p0, p2}, Landroidx/media3/exoplayer/q;-><init>(Landroidx/media3/exoplayer/n$b;Landroid/content/Context;)V

    .line 23
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/g;->e(Ljava/lang/Runnable;)V

    .line 26
    return-void
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/n$b;->c:Landroidx/media3/common/util/g;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/o;

    .line 8
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/o;-><init>(Landroidx/media3/exoplayer/n$b;)V

    .line 11
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/g;->e(Ljava/lang/Runnable;)V

    .line 14
    return-void
.end method
