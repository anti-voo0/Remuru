.class public final Landroidx/media3/exoplayer/source/t1;
.super Landroidx/media3/exoplayer/source/a;
.source "SilenceMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/t1$c;,
        Landroidx/media3/exoplayer/source/t1$d;,
        Landroidx/media3/exoplayer/source/t1$b;
    }
.end annotation


# static fields
.field public static final j:Ljava/lang/String;

.field private static final k:I = 0xac44

.field private static final l:I = 0x2

.field private static final m:I = 0x2

.field private static final n:Landroidx/media3/common/m0;

.field private static final o:Landroidx/media3/common/z0;

.field private static final p:[B


# instance fields
.field private final h:J

.field private i:Landroidx/media3/common/z0;
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const-string v0, "SilenceMediaSource"

    sput-object v0, Landroidx/media3/exoplayer/source/t1;->j:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 6
    const-string v1, "audio/raw"

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 15
    const v2, 0xac44

    .line 18
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 21
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 24
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 27
    move-result-object v0

    .line 28
    sput-object v0, Landroidx/media3/exoplayer/source/t1;->n:Landroidx/media3/common/m0;

    .line 30
    new-instance v2, Landroidx/media3/common/z0$c;

    .line 32
    invoke-direct {v2}, Landroidx/media3/common/z0$c;-><init>()V

    .line 35
    const-string v3, "SilenceMediaSource"

    .line 37
    invoke-virtual {v2, v3}, Landroidx/media3/common/z0$c;->E(Ljava/lang/String;)Landroidx/media3/common/z0$c;

    .line 40
    sget-object v3, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 42
    invoke-virtual {v2, v3}, Landroidx/media3/common/z0$c;->M(Landroid/net/Uri;)Landroidx/media3/common/z0$c;

    .line 45
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 47
    invoke-virtual {v2, v0}, Landroidx/media3/common/z0$c;->G(Ljava/lang/String;)Landroidx/media3/common/z0$c;

    .line 50
    invoke-virtual {v2}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Landroidx/media3/exoplayer/source/t1;->o:Landroidx/media3/common/z0;

    .line 56
    invoke-static {v1}, Landroidx/media3/common/util/r1;->j0(I)I

    .line 59
    move-result v0

    .line 60
    mul-int/lit16 v0, v0, 0x800

    .line 62
    new-array v0, v0, [B

    .line 64
    sput-object v0, Landroidx/media3/exoplayer/source/t1;->p:[B

    .line 66
    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    .prologue
    .line 2
    sget-object v0, Landroidx/media3/exoplayer/source/t1;->o:Landroidx/media3/common/z0;

    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/source/t1;-><init>(JLandroidx/media3/common/z0;)V

    return-void
.end method

.method private constructor <init>(JLandroidx/media3/common/z0;)V
    .locals 2

    .prologue
    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 5
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/t1;->h:J

    .line 6
    iput-object p3, p0, Landroidx/media3/exoplayer/source/t1;->i:Landroidx/media3/common/z0;

    return-void
.end method

.method synthetic constructor <init>(JLandroidx/media3/common/z0;Landroidx/media3/exoplayer/source/t1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/t1;-><init>(JLandroidx/media3/common/z0;)V

    return-void
.end method

.method private static A0(J)J
    .locals 2

    .prologue
    .line 1
    const v0, 0xac44

    .line 4
    invoke-static {p0, p1, v0}, Landroidx/media3/common/util/r1;->R(JI)J

    .line 7
    move-result-wide p0

    .line 8
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Landroidx/media3/common/util/r1;->j0(I)I

    .line 12
    move-result v1

    .line 13
    mul-int/2addr v1, v0

    .line 14
    int-to-long v0, v1

    .line 15
    mul-long/2addr v0, p0

    .line 16
    return-wide v0
.end method

.method private static B0(J)J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0, v0}, Landroidx/media3/common/util/r1;->L0(II)I

    .line 5
    move-result v0

    .line 6
    int-to-long v0, v0

    .line 7
    div-long/2addr p0, v0

    .line 8
    const v0, 0xac44

    .line 11
    invoke-static {p0, p1, v0}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method static synthetic v0()Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/source/t1;->o:Landroidx/media3/common/z0;

    .line 3
    return-object v0
.end method

.method static synthetic w0()Landroidx/media3/common/m0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/source/t1;->n:Landroidx/media3/common/m0;

    .line 3
    return-object v0
.end method

.method static synthetic x0(J)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/source/t1;->A0(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method static synthetic y0(J)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/source/t1;->B0(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method static synthetic z0()[B
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/source/t1;->p:[B

    .line 3
    return-object v0
.end method


# virtual methods
.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/exoplayer/source/t1$c;

    .line 3
    iget-wide p2, p0, Landroidx/media3/exoplayer/source/t1;->h:J

    .line 5
    invoke-direct {p1, p2, p3}, Landroidx/media3/exoplayer/source/t1$c;-><init>(J)V

    .line 8
    return-object p1
.end method

.method public declared-synchronized M(Landroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/t1;->i:Landroidx/media3/common/z0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public declared-synchronized b()Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/t1;->i:Landroidx/media3/common/z0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method protected o0(Landroidx/media3/datasource/m1;)V
    .locals 8
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/u1;

    .line 3
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/t1;->h:J

    .line 5
    const/4 v6, 0x0

    .line 6
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/t1;->b()Landroidx/media3/common/z0;

    .line 9
    move-result-object v7

    .line 10
    const/4 v3, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/source/u1;-><init>(JZZZLjava/lang/Object;Landroidx/media3/common/z0;)V

    .line 16
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 19
    return-void
.end method

.method protected q0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public v()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
