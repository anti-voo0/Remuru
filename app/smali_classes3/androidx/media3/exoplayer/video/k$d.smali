.class public final Landroidx/media3/exoplayer/video/k$d;
.super Ljava/lang/Object;
.source "MediaCodecVideoRenderer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Z

.field private c:Landroidx/media3/exoplayer/mediacodec/h0;

.field private d:Landroidx/media3/exoplayer/mediacodec/u$b;

.field private e:J

.field private f:Z

.field private g:Landroid/os/Handler;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Landroidx/media3/exoplayer/video/r0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:I

.field private j:F

.field private k:Landroidx/media3/exoplayer/video/VideoSink;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Z

.field private m:J

.field private n:Z

.field private o:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$d;->a:Landroid/content/Context;

    .line 6
    sget-object v0, Landroidx/media3/exoplayer/mediacodec/h0;->a:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 8
    iput-object v0, p0, Landroidx/media3/exoplayer/video/k$d;->c:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 10
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/u$b;->b(Landroid/content/Context;)Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$d;->d:Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 16
    const/high16 p1, 0x41f00000    # 30.0f

    .line 18
    iput p1, p0, Landroidx/media3/exoplayer/video/k$d;->j:F

    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k$d;->l:Z

    .line 23
    const-wide/16 v0, 0x3a98

    .line 25
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/k$d;->m:J

    .line 27
    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/video/k$d;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/k$d;->a:Landroid/content/Context;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/mediacodec/u$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/k$d;->d:Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/exoplayer/video/k$d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/video/k$d;->l:Z

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/exoplayer/video/k$d;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/k$d;->m:J

    .line 3
    return-wide v0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/video/k$d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/video/k$d;->n:Z

    .line 3
    return p0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/video/k$d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/video/k$d;->o:Z

    .line 3
    return p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/mediacodec/h0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/k$d;->c:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/video/k$d;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/video/k$d;->f:Z

    .line 3
    return p0
.end method

.method static synthetic i(Landroidx/media3/exoplayer/video/k$d;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/video/k$d;->j:F

    .line 3
    return p0
.end method

.method static synthetic j(Landroidx/media3/exoplayer/video/k$d;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/video/k$d;->i:I

    .line 3
    return p0
.end method

.method static synthetic k(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/video/VideoSink;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/k$d;->k:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    return-object p0
.end method

.method static synthetic l(Landroidx/media3/exoplayer/video/k$d;)Landroid/os/Handler;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/k$d;->g:Landroid/os/Handler;

    .line 3
    return-object p0
.end method

.method static synthetic m(Landroidx/media3/exoplayer/video/k$d;)Landroidx/media3/exoplayer/video/r0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/video/k$d;->h:Landroidx/media3/exoplayer/video/r0;

    .line 3
    return-object p0
.end method

.method static synthetic n(Landroidx/media3/exoplayer/video/k$d;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/k$d;->e:J

    .line 3
    return-wide v0
.end method


# virtual methods
.method public A(Landroidx/media3/exoplayer/mediacodec/h0;)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$d;->c:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 3
    return-object p0
.end method

.method public B(Landroidx/media3/exoplayer/video/VideoSink;)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/video/VideoSink;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$d;->k:Landroidx/media3/exoplayer/video/VideoSink;

    .line 3
    return-object p0
.end method

.method public o()Landroidx/media3/exoplayer/video/k;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/k$d;->b:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$d;->g:Landroid/os/Handler;

    .line 10
    if-nez v0, :cond_0

    .line 12
    iget-object v2, p0, Landroidx/media3/exoplayer/video/k$d;->h:Landroidx/media3/exoplayer/video/r0;

    .line 14
    if-eqz v2, :cond_1

    .line 16
    :cond_0
    if-eqz v0, :cond_2

    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$d;->h:Landroidx/media3/exoplayer/video/r0;

    .line 20
    if-eqz v0, :cond_2

    .line 22
    :cond_1
    move v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v0, 0x0

    .line 25
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 28
    iput-boolean v1, p0, Landroidx/media3/exoplayer/video/k$d;->b:Z

    .line 30
    new-instance v0, Landroidx/media3/exoplayer/video/k;

    .line 32
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/video/k;-><init>(Landroidx/media3/exoplayer/video/k$d;)V

    .line 35
    return-object v0
.end method

.method public p(Z)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k$d;->n:Z

    .line 3
    return-object p0
.end method

.method public q(J)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/k$d;->m:J

    .line 3
    return-object p0
.end method

.method public r(Z)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k$d;->l:Z

    .line 3
    return-object p0
.end method

.method public s(J)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/k$d;->e:J

    .line 3
    return-object p0
.end method

.method public t(F)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/video/k$d;->j:F

    .line 3
    return-object p0
.end method

.method public u(Landroidx/media3/exoplayer/mediacodec/u$b;)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$d;->d:Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 3
    return-object p0
.end method

.method public v(Z)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k$d;->f:Z

    .line 3
    return-object p0
.end method

.method public w(Z)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/k$d;->o:Z

    .line 3
    return-object p0
.end method

.method public x(Landroid/os/Handler;)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .param p1    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$d;->g:Landroid/os/Handler;

    .line 3
    return-object p0
.end method

.method public y(Landroidx/media3/exoplayer/video/r0;)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/video/r0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$d;->h:Landroidx/media3/exoplayer/video/r0;

    .line 3
    return-object p0
.end method

.method public z(I)Landroidx/media3/exoplayer/video/k$d;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/video/k$d;->i:I

    .line 3
    return-object p0
.end method
