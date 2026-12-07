.class public Landroidx/media3/exoplayer/util/n;
.super Ljava/lang/Object;
.source "SpatializerWrapper.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x20
.end annotation

.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroid/media/Spatializer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:Z

.field private final c:Landroid/os/Handler;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:Landroid/media/Spatializer$OnSpatializerStateChangedListener;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/Runnable;Ljava/lang/Boolean;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Boolean;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    if-nez p1, :cond_0

    .line 7
    move-object p1, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p1}, Landroidx/media3/common/audio/m;->c(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 12
    move-result-object p1

    .line 13
    :goto_0
    const/4 v1, 0x0

    .line 14
    if-eqz p1, :cond_4

    .line 16
    if-eqz p3, :cond_1

    .line 18
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    move-result p3

    .line 22
    if-eqz p3, :cond_1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-static {p1}, Landroidx/media3/exoplayer/util/g;->a(Landroid/media/AudioManager;)Landroid/media/Spatializer;

    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 31
    invoke-static {p1}, Landroidx/media3/exoplayer/util/h;->a(Landroid/media/Spatializer;)I

    .line 34
    move-result p3

    .line 35
    if-eqz p3, :cond_2

    .line 37
    const/4 v1, 0x1

    .line 38
    :cond_2
    iput-boolean v1, p0, Landroidx/media3/exoplayer/util/n;->b:Z

    .line 40
    if-nez p2, :cond_3

    .line 42
    iput-object v0, p0, Landroidx/media3/exoplayer/util/n;->c:Landroid/os/Handler;

    .line 44
    iput-object v0, p0, Landroidx/media3/exoplayer/util/n;->d:Landroid/media/Spatializer$OnSpatializerStateChangedListener;

    .line 46
    return-void

    .line 47
    :cond_3
    new-instance p3, Landroid/os/Handler;

    .line 49
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 59
    iput-object p3, p0, Landroidx/media3/exoplayer/util/n;->c:Landroid/os/Handler;

    .line 61
    new-instance v0, Landroidx/media3/exoplayer/util/n$a;

    .line 63
    invoke-direct {v0, p0, p2}, Landroidx/media3/exoplayer/util/n$a;-><init>(Landroidx/media3/exoplayer/util/n;Ljava/lang/Runnable;)V

    .line 66
    iput-object v0, p0, Landroidx/media3/exoplayer/util/n;->d:Landroid/media/Spatializer$OnSpatializerStateChangedListener;

    .line 68
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    new-instance p2, Landroidx/emoji2/text/a;

    .line 73
    invoke-direct {p2, p3}, Landroidx/emoji2/text/a;-><init>(Landroid/os/Handler;)V

    .line 76
    invoke-static {p1, p2, v0}, Landroidx/media3/exoplayer/util/i;->a(Landroid/media/Spatializer;Ljava/util/concurrent/Executor;Landroid/media/Spatializer$OnSpatializerStateChangedListener;)V

    .line 79
    return-void

    .line 80
    :cond_4
    :goto_1
    iput-object v0, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 82
    iput-boolean v1, p0, Landroidx/media3/exoplayer/util/n;->b:Z

    .line 84
    iput-object v0, p0, Landroidx/media3/exoplayer/util/n;->c:Landroid/os/Handler;

    .line 86
    iput-object v0, p0, Landroidx/media3/exoplayer/util/n;->d:Landroid/media/Spatializer$OnSpatializerStateChangedListener;

    .line 88
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/h;Landroidx/media3/common/m0;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/util/n;->f()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 11
    const-string v2, "audio/eac3-joc"

    .line 13
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    const/4 v2, -0x1

    .line 18
    if-eqz v0, :cond_1

    .line 20
    iget v0, p2, Landroidx/media3/common/m0;->H:I

    .line 22
    const/16 v3, 0x10

    .line 24
    if-ne v0, v3, :cond_5

    .line 26
    const/16 v0, 0xc

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 31
    const-string v3, "audio/iamf"

    .line 33
    invoke-static {v0, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 39
    iget v0, p2, Landroidx/media3/common/m0;->H:I

    .line 41
    if-ne v0, v2, :cond_5

    .line 43
    const/4 v0, 0x6

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 47
    const-string v3, "audio/ac4"

    .line 49
    invoke-static {v0, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 55
    iget v0, p2, Landroidx/media3/common/m0;->H:I

    .line 57
    const/16 v3, 0x12

    .line 59
    if-eq v0, v3, :cond_3

    .line 61
    const/16 v3, 0x15

    .line 63
    if-ne v0, v3, :cond_5

    .line 65
    :cond_3
    const/16 v0, 0x18

    .line 67
    goto :goto_0

    .line 68
    :cond_4
    iget v0, p2, Landroidx/media3/common/m0;->H:I

    .line 70
    :cond_5
    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/r1;->d0(I)I

    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_6

    .line 76
    return v1

    .line 77
    :cond_6
    new-instance v1, Landroid/media/AudioFormat$Builder;

    .line 79
    invoke-direct {v1}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 82
    const/4 v3, 0x2

    .line 83
    invoke-virtual {v1, v3}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1, v0}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 90
    move-result-object v0

    .line 91
    iget p2, p2, Landroidx/media3/common/m0;->I:I

    .line 93
    if-eq p2, v2, :cond_7

    .line 95
    invoke-virtual {v0, p2}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 98
    :cond_7
    iget-object p2, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 100
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {p2}, Landroidx/media3/exoplayer/util/e;->a(Ljava/lang/Object;)Landroid/media/Spatializer;

    .line 106
    move-result-object p2

    .line 107
    invoke-virtual {p1}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {v0}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 114
    move-result-object v0

    .line 115
    invoke-static {p2, p1, v0}, Landroidx/media3/exoplayer/util/f;->a(Landroid/media/Spatializer;Landroid/media/AudioAttributes;Landroid/media/AudioFormat;)Z

    .line 118
    move-result p1

    .line 119
    return p1
.end method

.method public b()Ljava/util/List;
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
    invoke-virtual {p0}, Landroidx/media3/exoplayer/util/n;->f()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    const/16 v1, 0x24

    .line 16
    if-lt v0, v1, :cond_1

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {v0}, Landroidx/media3/exoplayer/util/e;->a(Ljava/lang/Object;)Landroid/media/Spatializer;

    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Landroidx/media3/exoplayer/util/j;->a(Landroid/media/Spatializer;)Ljava/util/List;

    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_1
    const/16 v0, 0xfc

    .line 34
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/media3/exoplayer/util/k;->a(Landroid/media/Spatializer;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/media3/exoplayer/util/l;->a(Landroid/media/Spatializer;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/util/n;->b:Z

    .line 3
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/util/n;->b:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/util/n;->c()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroidx/media3/exoplayer/util/n;->d()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public g()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/util/n;->a:Landroid/media/Spatializer;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/util/n;->d:Landroid/media/Spatializer$OnSpatializerStateChangedListener;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/util/n;->c:Landroid/os/Handler;

    .line 11
    if-nez v2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/util/m;->a(Landroid/media/Spatializer;Landroid/media/Spatializer$OnSpatializerStateChangedListener;)V

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/util/n;->c:Landroid/os/Handler;

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 23
    :cond_1
    :goto_0
    return-void
.end method
