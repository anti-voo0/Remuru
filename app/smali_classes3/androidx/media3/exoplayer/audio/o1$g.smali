.class public final Landroidx/media3/exoplayer/audio/o1$g;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Landroidx/media3/exoplayer/audio/e;

.field private c:Landroidx/media3/common/audio/p;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:Landroidx/media3/exoplayer/audio/o1$e;

.field private h:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

.field private i:Landroidx/media3/exoplayer/audio/o1$f;

.field private j:Landroidx/media3/exoplayer/audio/o1$b;

.field private k:Landroidx/media3/exoplayer/ExoPlayer$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->a:Landroid/content/Context;

    .line 3
    sget-object v0, Landroidx/media3/exoplayer/audio/e;->i:Landroidx/media3/exoplayer/audio/e;

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->b:Landroidx/media3/exoplayer/audio/e;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->a:Landroid/content/Context;

    .line 6
    sget-object p1, Landroidx/media3/exoplayer/audio/e;->i:Landroidx/media3/exoplayer/audio/e;

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->b:Landroidx/media3/exoplayer/audio/e;

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/audio/o1$g;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$g;->a:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/audio/o1$g;)Landroidx/media3/common/audio/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$g;->c:Landroidx/media3/common/audio/p;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/audio/o1$g;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/o1$g;->d:Z

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/audio/o1$g;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/audio/o1$g;->e:Z

    .line 3
    return p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/audio/o1$g;)Landroidx/media3/exoplayer/audio/AudioOutputProvider;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$g;->h:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/audio/o1$g;)Landroidx/media3/exoplayer/ExoPlayer$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/o1$g;->k:Landroidx/media3/exoplayer/ExoPlayer$a;

    .line 3
    return-object p0
.end method


# virtual methods
.method public g()Landroidx/media3/exoplayer/audio/o1;
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->f:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->f:Z

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->c:Landroidx/media3/common/audio/p;

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 15
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$i;

    .line 17
    new-array v3, v2, [Landroidx/media3/common/audio/AudioProcessor;

    .line 19
    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/audio/o1$i;-><init>([Landroidx/media3/common/audio/AudioProcessor;)V

    .line 22
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->c:Landroidx/media3/common/audio/p;

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->h:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 26
    const/4 v3, 0x0

    .line 27
    if-nez v0, :cond_4

    .line 29
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->j:Landroidx/media3/exoplayer/audio/o1$b;

    .line 31
    if-nez v0, :cond_1

    .line 33
    new-instance v0, Landroidx/media3/exoplayer/audio/l1;

    .line 35
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->a:Landroid/content/Context;

    .line 37
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/audio/l1;-><init>(Landroid/content/Context;)V

    .line 40
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->j:Landroidx/media3/exoplayer/audio/o1$b;

    .line 42
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->g:Landroidx/media3/exoplayer/audio/o1$e;

    .line 44
    if-nez v0, :cond_2

    .line 46
    sget-object v0, Landroidx/media3/exoplayer/audio/o1$e;->a:Landroidx/media3/exoplayer/audio/o1$e;

    .line 48
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->g:Landroidx/media3/exoplayer/audio/o1$e;

    .line 50
    :cond_2
    new-instance v0, Landroidx/media3/exoplayer/audio/e1$b;

    .line 52
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->a:Landroid/content/Context;

    .line 54
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/audio/e1$b;-><init>(Landroid/content/Context;)V

    .line 57
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->a:Landroid/content/Context;

    .line 59
    if-eqz v1, :cond_3

    .line 61
    move-object v1, v3

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->b:Landroidx/media3/exoplayer/audio/e;

    .line 65
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/e1$b;->i(Landroidx/media3/exoplayer/audio/e;)Landroidx/media3/exoplayer/audio/e1$b;

    .line 68
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->j:Landroidx/media3/exoplayer/audio/o1$b;

    .line 70
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/e1$b;->j(Landroidx/media3/exoplayer/audio/o1$b;)Landroidx/media3/exoplayer/audio/e1$b;

    .line 73
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->g:Landroidx/media3/exoplayer/audio/o1$e;

    .line 75
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/e1$b;->k(Landroidx/media3/exoplayer/audio/o1$e;)Landroidx/media3/exoplayer/audio/e1$b;

    .line 78
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o1$g;->i:Landroidx/media3/exoplayer/audio/o1$f;

    .line 80
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/e1$b;->m(Landroidx/media3/exoplayer/audio/o1$f;)Landroidx/media3/exoplayer/audio/e1$b;

    .line 83
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/e1$b;->h()Landroidx/media3/exoplayer/audio/e1;

    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->h:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 89
    goto :goto_4

    .line 90
    :cond_4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->j:Landroidx/media3/exoplayer/audio/o1$b;

    .line 92
    if-nez v0, :cond_5

    .line 94
    move v0, v1

    .line 95
    goto :goto_1

    .line 96
    :cond_5
    move v0, v2

    .line 97
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 100
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->g:Landroidx/media3/exoplayer/audio/o1$e;

    .line 102
    if-nez v0, :cond_6

    .line 104
    move v0, v1

    .line 105
    goto :goto_2

    .line 106
    :cond_6
    move v0, v2

    .line 107
    :goto_2
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 110
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->i:Landroidx/media3/exoplayer/audio/o1$f;

    .line 112
    if-nez v0, :cond_7

    .line 114
    goto :goto_3

    .line 115
    :cond_7
    move v1, v2

    .line 116
    :goto_3
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 119
    :goto_4
    new-instance v0, Landroidx/media3/exoplayer/audio/o1;

    .line 121
    invoke-direct {v0, p0, v3}, Landroidx/media3/exoplayer/audio/o1;-><init>(Landroidx/media3/exoplayer/audio/o1$g;Landroidx/media3/exoplayer/audio/o1$a;)V

    .line 124
    return-object v0
.end method

.method public h(Landroidx/media3/exoplayer/audio/e;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->b:Landroidx/media3/exoplayer/audio/e;

    .line 6
    return-object p0
.end method

.method public i(Landroidx/media3/exoplayer/audio/o1$b;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->j:Landroidx/media3/exoplayer/audio/o1$b;

    .line 3
    return-object p0
.end method

.method public j(Landroidx/media3/exoplayer/audio/AudioOutputProvider;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 2
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->a:Landroid/content/Context;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    const-string v1, "Cannot set AudioOutputProvider without a Context"

    .line 10
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->h:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 15
    return-object p0
.end method

.method public k(Landroidx/media3/common/audio/p;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->c:Landroidx/media3/common/audio/p;

    .line 6
    return-object p0
.end method

.method public l([Landroidx/media3/common/audio/AudioProcessor;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$i;

    .line 6
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/audio/o1$i;-><init>([Landroidx/media3/common/audio/AudioProcessor;)V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/o1$g;->c:Landroidx/media3/common/audio/p;

    .line 11
    return-object p0
.end method

.method public m(Landroidx/media3/exoplayer/audio/o1$e;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->g:Landroidx/media3/exoplayer/audio/o1$e;

    .line 3
    return-object p0
.end method

.method public n(Landroidx/media3/exoplayer/audio/o1$f;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->i:Landroidx/media3/exoplayer/audio/o1$f;

    .line 3
    return-object p0
.end method

.method public o(Z)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->e:Z

    .line 3
    return-object p0
.end method

.method public p(Z)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->e:Z

    .line 3
    return-object p0
.end method

.method public q(Z)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->d:Z

    .line 3
    return-object p0
.end method

.method public r(Landroidx/media3/exoplayer/ExoPlayer$a;)Landroidx/media3/exoplayer/audio/o1$g;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/ExoPlayer$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o1$g;->k:Landroidx/media3/exoplayer/ExoPlayer$a;

    .line 3
    return-object p0
.end method
