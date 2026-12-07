.class public final Landroidx/media3/exoplayer/audio/e1;
.super Ljava/lang/Object;
.source "AudioTrackAudioOutputProvider.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioOutputProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/e1$b;,
        Landroidx/media3/exoplayer/audio/e1$c;
    }
.end annotation


# static fields
.field private static final q:Ljava/lang/String;

.field public static r:Z
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field


# instance fields
.field private final d:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final e:Landroidx/media3/exoplayer/audio/o1$f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final f:Ljava/util/function/BiConsumer;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/BiConsumer<",
            "Landroid/media/AudioTrack$Builder;",
            "Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Landroidx/media3/exoplayer/audio/o1$e;

.field private final h:Landroidx/media3/exoplayer/audio/o1$b;

.field private final i:Landroidx/media3/exoplayer/audio/e1$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final j:F

.field private k:Landroidx/media3/common/util/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b0<",
            "Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;",
            ">;"
        }
    .end annotation
.end field

.field private l:Landroidx/media3/common/util/k;

.field private m:Landroidx/media3/exoplayer/audio/e;

.field private n:Landroidx/media3/exoplayer/audio/j;

.field private o:Landroid/os/Looper;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "ATAudioOutputProvider"

    sput-object v0, Landroidx/media3/exoplayer/audio/e1;->q:Ljava/lang/String;

    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/audio/e1$b;)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->a(Landroidx/media3/exoplayer/audio/e1$b;)Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->d:Landroid/content/Context;

    .line 4
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->b(Landroidx/media3/exoplayer/audio/e1$b;)Ljava/util/function/BiConsumer;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->f:Ljava/util/function/BiConsumer;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->c(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/o1$b;

    move-result-object v0

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->h:Landroidx/media3/exoplayer/audio/o1$b;

    .line 8
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->d(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/o1$e;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->g:Landroidx/media3/exoplayer/audio/o1$e;

    .line 9
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->e(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/e;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 10
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->f(Landroidx/media3/exoplayer/audio/e1$b;)Landroidx/media3/exoplayer/audio/o1$f;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->e:Landroidx/media3/exoplayer/audio/o1$f;

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->a(Landroidx/media3/exoplayer/audio/e1$b;)Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/audio/e1$c;

    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/audio/e1$c;-><init>(Landroidx/media3/exoplayer/audio/e1;Landroidx/media3/exoplayer/audio/e1$a;)V

    move-object v1, v0

    :goto_0
    iput-object v1, p0, Landroidx/media3/exoplayer/audio/e1;->i:Landroidx/media3/exoplayer/audio/e1$c;

    .line 12
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/e1$b;->g(Landroidx/media3/exoplayer/audio/e1$b;)F

    move-result p1

    iput p1, p0, Landroidx/media3/exoplayer/audio/e1;->j:F

    .line 13
    sget-object p1, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1;->l:Landroidx/media3/common/util/k;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/e1$b;Landroidx/media3/exoplayer/audio/e1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e1;-><init>(Landroidx/media3/exoplayer/audio/e1$b;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/audio/e1;Landroidx/media3/exoplayer/audio/e;)Landroidx/media3/exoplayer/audio/e;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 3
    return-object p1
.end method

.method static synthetic b(Landroidx/media3/exoplayer/audio/e1;)Landroidx/media3/exoplayer/audio/j;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/e1;->n:Landroidx/media3/exoplayer/audio/j;

    .line 3
    return-object p0
.end method

.method private e(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->e:Landroidx/media3/exoplayer/audio/o1$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/o1$f;->a(I)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-static {p1}, Landroidx/media3/common/util/r1;->d0(I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method private f(Landroidx/media3/common/h;Z)Landroid/media/AudioAttributes;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/e1;->o()Landroid/media/AudioAttributes;

    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private g(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioSink$a;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioSink$a;

    .line 3
    iget v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 5
    iget v2, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 7
    iget v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 9
    iget-boolean v4, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 11
    iget-boolean v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 13
    iget v6, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/audio/AudioSink$a;-><init>(IIIZZI)V

    .line 18
    return-object v0
.end method

.method private n(III)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2, p3}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 4
    move-result p1

    .line 5
    const/4 p2, -0x2

    .line 6
    if-eq p1, p2, :cond_0

    .line 8
    const/4 p2, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    invoke-static {p2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 14
    return p1
.end method

.method private o()Landroid/media/AudioAttributes;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/media/AudioAttributes$Builder;

    .line 3
    invoke-direct {v0}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x10

    .line 13
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setFlags(I)Landroid/media/AudioAttributes$Builder;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method private p(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)I
    .locals 4
    .annotation runtime Lxc/m;
        value = {
            "audioCapabilities"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->a:Landroidx/media3/common/m0;

    .line 3
    iget-object v1, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 5
    const-string v2, "audio/raw"

    .line 7
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x2

    .line 13
    if-eqz v1, :cond_4

    .line 15
    iget v1, v0, Landroidx/media3/common/m0;->J:I

    .line 17
    if-ne v1, v3, :cond_0

    .line 19
    return v3

    .line 20
    :cond_0
    iget-boolean p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->d:Z

    .line 22
    if-nez p1, :cond_1

    .line 24
    return v2

    .line 25
    :cond_1
    invoke-static {v1}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_2

    .line 31
    new-instance p1, Ljava/lang/StringBuilder;

    .line 33
    const-string v1, "Invalid PCM encoding: "

    .line 35
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    iget v0, v0, Landroidx/media3/common/m0;->J:I

    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object p1

    .line 47
    const-string v0, "ATAudioOutputProvider"

    .line 49
    invoke-static {v0, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    return v2

    .line 53
    :cond_2
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    iget v0, v0, Landroidx/media3/common/m0;->J:I

    .line 57
    invoke-static {v0}, Landroidx/media3/common/util/r1;->a0(I)I

    .line 60
    move-result v0

    .line 61
    if-ge p1, v0, :cond_3

    .line 63
    return v2

    .line 64
    :cond_3
    return v3

    .line 65
    :cond_4
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 67
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 69
    invoke-virtual {v1, v0, p1}, Landroidx/media3/exoplayer/audio/e;->l(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroid/util/Pair;

    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_5

    .line 75
    return v3

    .line 76
    :cond_5
    return v2
.end method

.method private static q(Landroid/os/Looper;)Ljava/lang/String;
    .locals 0
    .param p0    # Landroid/os/Looper;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-string p0, "null"

    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private s(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)V
    .locals 4
    .annotation runtime Lxc/d;
        value = {
            "audioCapabilities"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/e1;->t()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->n:Landroidx/media3/exoplayer/audio/j;

    .line 6
    if-nez v0, :cond_0

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e1;->d:Landroid/content/Context;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    new-instance v0, Landroidx/media3/exoplayer/audio/j;

    .line 14
    new-instance v2, Landroidx/media3/exoplayer/audio/c1;

    .line 16
    invoke-direct {v2, p0}, Landroidx/media3/exoplayer/audio/c1;-><init>(Landroidx/media3/exoplayer/audio/e1;)V

    .line 19
    iget-object v3, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 21
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->c:Landroid/media/AudioDeviceInfo;

    .line 23
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/media3/exoplayer/audio/j;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/audio/j$e;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;)V

    .line 26
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->n:Landroidx/media3/exoplayer/audio/j;

    .line 28
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/j;->k()Landroidx/media3/exoplayer/audio/e;

    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    if-eqz v0, :cond_2

    .line 37
    iget-object v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->c:Landroid/media/AudioDeviceInfo;

    .line 39
    if-eqz v1, :cond_1

    .line 41
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/j;->m(Landroid/media/AudioDeviceInfo;)V

    .line 44
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->n:Landroidx/media3/exoplayer/audio/j;

    .line 46
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 48
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/j;->l(Landroidx/media3/common/h;)V

    .line 51
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    return-void
.end method

.method private t()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->d:Landroid/content/Context;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e1;->o:Landroid/os/Looper;

    .line 12
    if-eqz v1, :cond_2

    .line 14
    if-ne v1, v0, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v2, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 20
    :goto_1
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/e1;->q(Landroid/os/Looper;)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/e1;->q(Landroid/os/Looper;)Ljava/lang/String;

    .line 27
    move-result-object v3

    .line 28
    const-string v4, "AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s"

    .line 30
    invoke-static {v2, v4, v1, v3}, Lcom/google/common/base/j0;->B0(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->o:Landroid/os/Looper;

    .line 35
    return-void
.end method


# virtual methods
.method public c()Landroidx/media3/exoplayer/audio/e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 3
    return-object v0
.end method

.method public d(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutputProvider$InitializationException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget v0, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->h:I

    .line 3
    iget v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->i:I

    .line 5
    const/4 v2, -0x1

    .line 6
    const/16 v3, 0x22

    .line 8
    if-eq v1, v2, :cond_2

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e1;->d:Landroid/content/Context;

    .line 12
    if-eqz v1, :cond_2

    .line 14
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    if-lt v1, v3, :cond_2

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->p:Landroid/content/Context;

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/y0;->a(Landroid/content/Context;)I

    .line 25
    move-result v0

    .line 26
    iget v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->i:I

    .line 28
    if-eq v0, v1, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :catch_0
    move-exception v0

    .line 32
    :goto_0
    move-object p1, v0

    .line 33
    goto/16 :goto_5

    .line 35
    :catch_1
    move-exception v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    :goto_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->d:Landroid/content/Context;

    .line 39
    iget v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->i:I

    .line 41
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/z0;->a(Landroid/content/Context;I)Landroid/content/Context;

    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->p:Landroid/content/Context;

    .line 47
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->p:Landroid/content/Context;

    .line 49
    const/4 v1, 0x0

    .line 50
    move v11, v1

    .line 51
    move-object v1, v0

    .line 52
    move v0, v11

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/4 v1, 0x0

    .line 55
    :goto_2
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/e1;->e:Landroidx/media3/exoplayer/audio/o1$f;

    .line 57
    const/4 v4, 0x1

    .line 58
    if-eqz v2, :cond_3

    .line 60
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e1;->g(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioSink$a;

    .line 63
    move-result-object v2

    .line 64
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/e1;->e:Landroidx/media3/exoplayer/audio/o1$f;

    .line 66
    iget-object v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->g:Landroidx/media3/common/h;

    .line 68
    invoke-interface {v3, v2, v5, v0, v1}, Landroidx/media3/exoplayer/audio/o1$f;->b(Landroidx/media3/exoplayer/audio/AudioSink$a;Landroidx/media3/common/h;ILandroid/content/Context;)Landroid/media/AudioTrack;

    .line 71
    move-result-object v0

    .line 72
    :goto_3
    move-object v6, v0

    .line 73
    goto :goto_4

    .line 74
    :cond_3
    new-instance v2, Landroid/media/AudioFormat$Builder;

    .line 76
    invoke-direct {v2}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 79
    iget v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 81
    invoke-virtual {v2, v5}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 84
    move-result-object v2

    .line 85
    iget v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 87
    invoke-virtual {v2, v5}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 90
    move-result-object v2

    .line 91
    iget v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 93
    invoke-virtual {v2, v5}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v2}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 100
    move-result-object v2

    .line 101
    iget-object v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->g:Landroidx/media3/common/h;

    .line 103
    iget-boolean v6, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 105
    invoke-direct {p0, v5, v6}, Landroidx/media3/exoplayer/audio/e1;->f(Landroidx/media3/common/h;Z)Landroid/media/AudioAttributes;

    .line 108
    move-result-object v5

    .line 109
    new-instance v6, Landroid/media/AudioTrack$Builder;

    .line 111
    invoke-direct {v6}, Landroid/media/AudioTrack$Builder;-><init>()V

    .line 114
    invoke-virtual {v6, v5}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v5, v2}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v2, v4}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 125
    move-result-object v2

    .line 126
    iget v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 128
    invoke-virtual {v2, v5}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v2, v0}, Landroid/media/AudioTrack$Builder;->setSessionId(I)Landroid/media/AudioTrack$Builder;

    .line 135
    move-result-object v0

    .line 136
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 138
    const/16 v5, 0x1d

    .line 140
    if-lt v2, v5, :cond_4

    .line 142
    iget-boolean v5, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 144
    invoke-static {v0, v5}, Landroidx/media3/exoplayer/audio/a1;->a(Landroid/media/AudioTrack$Builder;Z)Landroid/media/AudioTrack$Builder;

    .line 147
    :cond_4
    if-lt v2, v3, :cond_5

    .line 149
    if-eqz v1, :cond_5

    .line 151
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/b1;->a(Landroid/media/AudioTrack$Builder;Landroid/content/Context;)Landroid/media/AudioTrack$Builder;

    .line 154
    :cond_5
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e1;->f:Ljava/util/function/BiConsumer;

    .line 156
    if-eqz v1, :cond_6

    .line 158
    invoke-interface {v1, v0, p1}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 161
    :cond_6
    invoke-virtual {v0}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 164
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 165
    goto :goto_3

    .line 166
    :goto_4
    invoke-virtual {v6}, Landroid/media/AudioTrack;->getState()I

    .line 169
    move-result v0

    .line 170
    if-ne v0, v4, :cond_7

    .line 172
    new-instance v5, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 174
    iget-object v8, p0, Landroidx/media3/exoplayer/audio/e1;->i:Landroidx/media3/exoplayer/audio/e1$c;

    .line 176
    iget v9, p0, Landroidx/media3/exoplayer/audio/e1;->j:F

    .line 178
    iget-object v10, p0, Landroidx/media3/exoplayer/audio/e1;->l:Landroidx/media3/common/util/k;

    .line 180
    move-object v7, p1

    .line 181
    invoke-direct/range {v5 .. v10}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;-><init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;FLandroidx/media3/common/util/k;)V

    .line 184
    return-object v5

    .line 185
    :cond_7
    :try_start_1
    invoke-virtual {v6}, Landroid/media/AudioTrack;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 188
    :catch_2
    new-instance p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$InitializationException;

    .line 190
    invoke-direct {p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$InitializationException;-><init>()V

    .line 193
    throw p1

    .line 194
    :goto_5
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$InitializationException;

    .line 196
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 199
    throw v0
.end method

.method public h(Landroidx/media3/common/util/k;)V
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1;->l:Landroidx/media3/common/util/k;

    .line 3
    return-void
.end method

.method public i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e1;->s(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->h:Landroidx/media3/exoplayer/audio/o1$b;

    .line 6
    iget-object v1, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->a:Landroidx/media3/common/m0;

    .line 8
    iget-object v2, p1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 10
    invoke-interface {v0, v1, v2}, Landroidx/media3/exoplayer/audio/o1$b;->a(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroidx/media3/exoplayer/audio/q;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;

    .line 16
    invoke-direct {v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;-><init>()V

    .line 19
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e1;->p(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)I

    .line 22
    move-result p1

    .line 23
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->f(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;

    .line 26
    iget-boolean p1, v0, Landroidx/media3/exoplayer/audio/q;->a:Z

    .line 28
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->g(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;

    .line 31
    iget-boolean p1, v0, Landroidx/media3/exoplayer/audio/q;->b:Z

    .line 33
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->h(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;

    .line 36
    iget-boolean p1, v0, Landroidx/media3/exoplayer/audio/q;->c:Z

    .line 38
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->i(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;

    .line 41
    invoke-virtual {v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$c$a;->e()Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;

    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public j(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->k:Landroidx/media3/common/util/b0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->o(Ljava/lang/Object;)V

    .line 8
    :cond_0
    return-void
.end method

.method public bridge synthetic k(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioOutput;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutputProvider$InitializationException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/audio/e1;->d(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutputProvider$ConfigurationException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->a:Landroidx/media3/common/m0;

    .line 7
    invoke-direct/range {p0 .. p1}, Landroidx/media3/exoplayer/audio/e1;->s(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)V

    .line 10
    iget-object v3, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 12
    const-string v4, "audio/raw"

    .line 14
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    move-result v3

    .line 18
    const/4 v4, -0x1

    .line 19
    const/4 v5, 0x1

    .line 20
    if-eqz v3, :cond_0

    .line 22
    iget v3, v2, Landroidx/media3/common/m0;->J:I

    .line 24
    invoke-static {v3}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 27
    move-result v3

    .line 28
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 31
    iget v3, v2, Landroidx/media3/common/m0;->J:I

    .line 33
    iget v7, v2, Landroidx/media3/common/m0;->I:I

    .line 35
    iget v8, v2, Landroidx/media3/common/m0;->H:I

    .line 37
    invoke-direct {v0, v8}, Landroidx/media3/exoplayer/audio/e1;->e(I)I

    .line 40
    move-result v8

    .line 41
    iget v9, v2, Landroidx/media3/common/m0;->H:I

    .line 43
    invoke-static {v3}, Landroidx/media3/common/util/r1;->j0(I)I

    .line 46
    move-result v10

    .line 47
    mul-int/2addr v10, v9

    .line 48
    iget-boolean v9, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->e:Z

    .line 50
    move v13, v3

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v14, 0x0

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    iget v7, v2, Landroidx/media3/common/m0;->I:I

    .line 56
    iget-boolean v3, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->f:Z

    .line 58
    if-eqz v3, :cond_1

    .line 60
    iget-object v3, v0, Landroidx/media3/exoplayer/audio/e1;->h:Landroidx/media3/exoplayer/audio/o1$b;

    .line 62
    iget-object v8, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 64
    invoke-interface {v3, v2, v8}, Landroidx/media3/exoplayer/audio/o1$b;->a(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroidx/media3/exoplayer/audio/q;

    .line 67
    move-result-object v3

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    sget-object v3, Landroidx/media3/exoplayer/audio/q;->d:Landroidx/media3/exoplayer/audio/q;

    .line 71
    :goto_0
    iget-boolean v8, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->f:Z

    .line 73
    if-eqz v8, :cond_2

    .line 75
    iget-boolean v8, v3, Landroidx/media3/exoplayer/audio/q;->a:Z

    .line 77
    if-eqz v8, :cond_2

    .line 79
    iget-object v8, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 81
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    iget-object v9, v2, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 86
    invoke-static {v8, v9}, Landroidx/media3/common/h1;->g(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    move-result v8

    .line 90
    iget v9, v2, Landroidx/media3/common/m0;->H:I

    .line 92
    invoke-direct {v0, v9}, Landroidx/media3/exoplayer/audio/e1;->e(I)I

    .line 95
    move-result v9

    .line 96
    iget-boolean v3, v3, Landroidx/media3/exoplayer/audio/q;->b:Z

    .line 98
    move v10, v4

    .line 99
    move v14, v5

    .line 100
    move v13, v8

    .line 101
    move v8, v9

    .line 102
    move v9, v14

    .line 103
    goto :goto_1

    .line 104
    :cond_2
    iget-object v3, v0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 106
    iget-object v8, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 108
    invoke-virtual {v3, v2, v8}, Landroidx/media3/exoplayer/audio/e;->l(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroid/util/Pair;

    .line 111
    move-result-object v3

    .line 112
    if-eqz v3, :cond_8

    .line 114
    iget-object v8, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 116
    check-cast v8, Ljava/lang/Integer;

    .line 118
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 121
    move-result v8

    .line 122
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 124
    check-cast v3, Ljava/lang/Integer;

    .line 126
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 129
    move-result v3

    .line 130
    iget-boolean v9, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->e:Z

    .line 132
    const/4 v10, 0x2

    .line 133
    move v13, v8

    .line 134
    move v14, v10

    .line 135
    move v8, v3

    .line 136
    move v10, v4

    .line 137
    const/4 v3, 0x0

    .line 138
    :goto_1
    iget v11, v2, Landroidx/media3/common/m0;->j:I

    .line 140
    iget-object v2, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 142
    const-string v12, "audio/vnd.dts.hd;profile=lbr"

    .line 144
    invoke-static {v2, v12}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_3

    .line 150
    if-ne v11, v4, :cond_3

    .line 152
    const v11, 0xbb800

    .line 155
    :cond_3
    move/from16 v17, v11

    .line 157
    iget v2, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->j:I

    .line 159
    if-eq v2, v4, :cond_4

    .line 161
    goto :goto_5

    .line 162
    :cond_4
    iget-object v11, v0, Landroidx/media3/exoplayer/audio/e1;->g:Landroidx/media3/exoplayer/audio/o1$e;

    .line 164
    invoke-direct {v0, v7, v8, v13}, Landroidx/media3/exoplayer/audio/e1;->n(III)I

    .line 167
    move-result v12

    .line 168
    if-eq v10, v4, :cond_5

    .line 170
    move v15, v10

    .line 171
    goto :goto_2

    .line 172
    :cond_5
    move v15, v5

    .line 173
    :goto_2
    if-eqz v9, :cond_6

    .line 175
    iget v2, v0, Landroidx/media3/exoplayer/audio/e1;->j:F

    .line 177
    move/from16 v16, v7

    .line 179
    float-to-double v6, v2

    .line 180
    :goto_3
    move-wide/from16 v18, v6

    .line 182
    goto :goto_4

    .line 183
    :cond_6
    move/from16 v16, v7

    .line 185
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 187
    goto :goto_3

    .line 188
    :goto_4
    invoke-interface/range {v11 .. v19}, Landroidx/media3/exoplayer/audio/o1$e;->a(IIIIIID)I

    .line 191
    move-result v2

    .line 192
    move/from16 v7, v16

    .line 194
    :goto_5
    new-instance v6, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 196
    invoke-direct {v6}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;-><init>()V

    .line 199
    invoke-virtual {v6, v7}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->t(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 202
    invoke-virtual {v6, v8}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->p(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 205
    invoke-virtual {v6, v13}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->q(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 208
    invoke-virtual {v6, v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->o(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 211
    iget v2, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->g:I

    .line 213
    invoke-virtual {v6, v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->n(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 216
    iget-object v2, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->b:Landroidx/media3/common/h;

    .line 218
    invoke-virtual {v6, v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->m(Landroidx/media3/common/h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 221
    if-ne v14, v5, :cond_7

    .line 223
    goto :goto_6

    .line 224
    :cond_7
    const/4 v5, 0x0

    .line 225
    :goto_6
    invoke-virtual {v6, v5}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->r(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 228
    iget-boolean v2, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->i:Z

    .line 230
    invoke-virtual {v6, v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->s(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 233
    invoke-virtual {v6, v9}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->v(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 236
    invoke-virtual {v6, v3}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->u(Z)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 239
    iget v1, v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;->h:I

    .line 241
    invoke-virtual {v6, v1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->w(I)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;

    .line 244
    invoke-virtual {v6}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e$a;->l()Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 247
    move-result-object v1

    .line 248
    return-object v1

    .line 249
    :cond_8
    new-instance v1, Landroidx/media3/exoplayer/audio/AudioOutputProvider$ConfigurationException;

    .line 251
    new-instance v3, Ljava/lang/StringBuilder;

    .line 253
    const-string v4, "Unable to configure passthrough for: "

    .line 255
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 258
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 261
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    move-result-object v2

    .line 265
    invoke-direct {v1, v2}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$ConfigurationException;-><init>(Ljava/lang/String;)V

    .line 268
    throw v1
.end method

.method public m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/e1;->t()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->k:Landroidx/media3/common/util/b0;

    .line 6
    if-nez v0, :cond_0

    .line 8
    new-instance v0, Landroidx/media3/common/util/b0;

    .line 10
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1}, Landroidx/media3/common/util/b0;-><init>(Ljava/lang/Thread;)V

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->k:Landroidx/media3/common/util/b0;

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->k:Landroidx/media3/common/util/b0;

    .line 21
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/b0;->c(Ljava/lang/Object;)V

    .line 24
    return-void
.end method

.method r(Landroidx/media3/exoplayer/audio/e;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/e1;->t()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/audio/e;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1;->m:Landroidx/media3/exoplayer/audio/e;

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/e1;->k:Landroidx/media3/common/util/b0;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    new-instance v0, Landroidx/media3/exoplayer/audio/d1;

    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    const/4 v1, -0x1

    .line 26
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 29
    :cond_0
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->k:Landroidx/media3/common/util/b0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/util/b0;->n()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1;->n:Landroidx/media3/exoplayer/audio/j;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/j;->n()V

    .line 15
    :cond_1
    return-void
.end method
