.class final Landroidx/media3/exoplayer/audio/o1$c;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioOutput$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

.field final synthetic b:Landroidx/media3/exoplayer/audio/o1;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/o1;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 2
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/o1$c;->a:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/o1;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/o1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/o1$c;-><init>(Landroidx/media3/exoplayer/audio/o1;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)V

    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->I(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 24
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink$b;->a(J)V

    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public b()V
    .locals 8

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/audio/o1;->Q()Ljava/util/concurrent/atomic/AtomicInteger;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndDecrement()I

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 10
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 18
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Landroidx/media3/exoplayer/audio/AudioSink$a;

    .line 24
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1$c;->a:Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 26
    move-object v3, v2

    .line 27
    iget v2, v3, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->a:I

    .line 29
    move-object v4, v3

    .line 30
    iget v3, v4, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->b:I

    .line 32
    move-object v5, v4

    .line 33
    iget v4, v5, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->c:I

    .line 35
    move-object v6, v5

    .line 36
    iget-boolean v5, v6, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->d:Z

    .line 38
    move-object v7, v6

    .line 39
    iget-boolean v6, v7, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->e:Z

    .line 41
    iget v7, v7, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 43
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/audio/AudioSink$a;-><init>(IIIZZI)V

    .line 46
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/audio/AudioSink$b;->d(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 49
    :cond_0
    return-void
.end method

.method public c()V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->I(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 24
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->N(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->i(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 31
    move-result v0

    .line 32
    const/4 v1, -0x1

    .line 33
    if-eq v0, v1, :cond_1

    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 37
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->N(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 44
    move-result-object v0

    .line 45
    iget v0, v0, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 47
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 49
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/o1;->N(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/o1$h;->i(Landroidx/media3/exoplayer/audio/o1$h;)I

    .line 56
    move-result v1

    .line 57
    div-int/2addr v0, v1

    .line 58
    int-to-long v0, v0

    .line 59
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 61
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1;->O(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    invoke-interface {v2}, Landroidx/media3/exoplayer/audio/AudioOutput;->t()I

    .line 71
    move-result v2

    .line 72
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 75
    move-result-wide v0

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 82
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 85
    move-result-wide v2

    .line 86
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 88
    invoke-static {v4}, Landroidx/media3/exoplayer/audio/o1;->P(Landroidx/media3/exoplayer/audio/o1;)J

    .line 91
    move-result-wide v4

    .line 92
    sub-long v10, v2, v4

    .line 94
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 96
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 99
    move-result-object v6

    .line 100
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 102
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1;->N(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$h;

    .line 105
    move-result-object v2

    .line 106
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/o1$h;->b(Landroidx/media3/exoplayer/audio/o1$h;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 109
    move-result-object v2

    .line 110
    iget v7, v2, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->f:I

    .line 112
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 115
    move-result-wide v8

    .line 116
    invoke-interface/range {v6 .. v11}, Landroidx/media3/exoplayer/audio/AudioSink$b;->h(IJJ)V

    .line 119
    :cond_2
    :goto_1
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->I(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 24
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->K(Landroidx/media3/exoplayer/audio/o1;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 32
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->J(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/AudioSink$b;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink$b;->l()V

    .line 39
    :cond_1
    :goto_0
    return-void
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->I(Landroidx/media3/exoplayer/audio/o1;)Landroidx/media3/exoplayer/audio/o1$c;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/o1;->L(Landroidx/media3/exoplayer/audio/o1;)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$c;->b:Landroidx/media3/exoplayer/audio/o1;

    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/o1;->M(Landroidx/media3/exoplayer/audio/o1;Z)Z

    .line 28
    :cond_1
    :goto_0
    return-void
.end method
