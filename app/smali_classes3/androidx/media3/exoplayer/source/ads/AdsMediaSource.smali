.class public final Landroidx/media3/exoplayer/source/ads/AdsMediaSource;
.super Landroidx/media3/exoplayer/source/f;
.source "AdsMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;,
        Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;,
        Landroidx/media3/exoplayer/source/ads/AdsMediaSource$c;,
        Landroidx/media3/exoplayer/source/ads/AdsMediaSource$AdLoadException;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/source/f<",
        "Landroidx/media3/exoplayer/source/s0$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final B:Landroidx/media3/exoplayer/source/s0$b;


# instance fields
.field private A:Landroid/os/Handler;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final k:Landroidx/media3/exoplayer/source/f0;

.field final l:Landroidx/media3/common/z0$f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final m:Landroidx/media3/exoplayer/source/s0$a;

.field private final n:Landroidx/media3/exoplayer/source/ads/a;

.field private final o:Landroidx/media3/common/c;

.field private final p:Landroidx/media3/datasource/v;

.field private final q:Ljava/lang/Object;

.field private final r:Landroid/os/Handler;

.field private final s:Landroidx/media3/common/o4$b;

.field private final t:Z

.field private final u:Z

.field private final v:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;",
            ">;"
        }
    .end annotation
.end field

.field private w:Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x:Landroidx/media3/common/o4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private y:Landroidx/media3/common/b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    new-instance v1, Ljava/lang/Object;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;)V

    .line 11
    sput-object v0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->B:Landroidx/media3/exoplayer/source/s0$b;

    .line 13
    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/datasource/v;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/source/ads/a;Landroidx/media3/common/c;)V
    .locals 9

    .prologue
    const/4 v7, 0x1

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 1
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;-><init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/datasource/v;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/source/ads/a;Landroidx/media3/common/c;ZZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/datasource/v;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/source/ads/a;Landroidx/media3/common/c;ZZ)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/f;-><init>()V

    .line 3
    new-instance v0, Landroidx/media3/exoplayer/source/f0;

    invoke-direct {v0, p1, p7}, Landroidx/media3/exoplayer/source/f0;-><init>(Landroidx/media3/exoplayer/source/s0;Z)V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 4
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/s0;->b()Landroidx/media3/common/z0;

    move-result-object p1

    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object p1, p1, Landroidx/media3/common/z0$h;->c:Landroidx/media3/common/z0$f;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->l:Landroidx/media3/common/z0$f;

    .line 7
    iput-object p4, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->m:Landroidx/media3/exoplayer/source/s0$a;

    .line 8
    iput-object p5, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->n:Landroidx/media3/exoplayer/source/ads/a;

    .line 9
    iput-object p6, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->o:Landroidx/media3/common/c;

    .line 10
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->p:Landroidx/media3/datasource/v;

    .line 11
    iput-object p3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->q:Ljava/lang/Object;

    .line 12
    iput-boolean p7, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->t:Z

    .line 13
    iput-boolean p8, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->u:Z

    .line 14
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->r:Landroid/os/Handler;

    .line 15
    new-instance p1, Landroidx/media3/common/o4$b;

    invoke-direct {p1}, Landroidx/media3/common/o4$b;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->s:Landroidx/media3/common/o4$b;

    const/4 p1, 0x0

    .line 16
    new-array p1, p1, [[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 17
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->v:Ljava/util/List;

    .line 18
    invoke-interface {p4}, Landroidx/media3/exoplayer/source/s0$a;->e()[I

    move-result-object p1

    invoke-interface {p5, p1}, Landroidx/media3/exoplayer/source/ads/a;->c([I)V

    return-void
.end method

.method public static synthetic E0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->n:Landroidx/media3/exoplayer/source/ads/a;

    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->p:Landroidx/media3/datasource/v;

    .line 5
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->q:Ljava/lang/Object;

    .line 7
    iget-object v4, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->o:Landroidx/media3/common/c;

    .line 9
    move-object v1, p0

    .line 10
    move-object v5, p1

    .line 11
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/source/ads/a;->a(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/datasource/v;Ljava/lang/Object;Landroidx/media3/common/c;Landroidx/media3/exoplayer/source/ads/a$a;)V

    .line 14
    return-void
.end method

.method public static F0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/common/o4;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->n:Landroidx/media3/exoplayer/source/ads/a;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->t:Z

    .line 8
    if-nez p1, :cond_0

    .line 10
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->A:Landroid/os/Handler;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    new-instance v0, Landroidx/media3/exoplayer/source/ads/c;

    .line 17
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/source/ads/c;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)V

    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    :cond_0
    return-void
.end method

.method public static synthetic G0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->Y0()V

    .line 4
    return-void
.end method

.method public static synthetic H0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->n:Landroidx/media3/exoplayer/source/ads/a;

    .line 3
    invoke-interface {v0, p0, p1}, Landroidx/media3/exoplayer/source/ads/a;->b(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/ads/a$a;)V

    .line 6
    return-void
.end method

.method static synthetic I0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->a0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic J0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/common/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->Z0(Landroidx/media3/common/b;)V

    .line 4
    return-void
.end method

.method static synthetic K0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroid/os/Handler;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->r:Landroid/os/Handler;

    .line 3
    return-object p0
.end method

.method static synthetic L0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->a0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic M0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroidx/media3/exoplayer/source/ads/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->n:Landroidx/media3/exoplayer/source/ads/a;

    .line 3
    return-object p0
.end method

.method static synthetic N0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/source/f;->C0(Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;)V

    .line 4
    return-void
.end method

.method static synthetic O0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->u:Z

    .line 3
    return p0
.end method

.method static synthetic P0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)Landroidx/media3/common/o4$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->s:Landroidx/media3/common/o4$b;

    .line 3
    return-object p0
.end method

.method static synthetic Q0(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/f;->D0(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method private static R0(Landroidx/media3/common/b;Landroidx/media3/common/b;)I
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/b;->c()Z

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/media3/common/b;->c()Z

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    move v0, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v2

    .line 16
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 19
    iget v0, p1, Landroidx/media3/common/b;->b:I

    .line 21
    iget v1, p0, Landroidx/media3/common/b;->b:I

    .line 23
    sub-int/2addr v0, v1

    .line 24
    if-ltz v0, :cond_1

    .line 26
    move v1, v3

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v1, v2

    .line 29
    :goto_1
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 32
    iget v1, p1, Landroidx/media3/common/b;->e:I

    .line 34
    :goto_2
    iget v4, p0, Landroidx/media3/common/b;->b:I

    .line 36
    if-ge v1, v4, :cond_8

    .line 38
    invoke-virtual {p0, v1}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Landroidx/media3/common/b$b;->p()Z

    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_3

    .line 48
    iget p0, p0, Landroidx/media3/common/b;->b:I

    .line 50
    sub-int/2addr p0, v3

    .line 51
    if-ne v1, p0, :cond_2

    .line 53
    move v2, v3

    .line 54
    :cond_2
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 57
    return v0

    .line 58
    :cond_3
    invoke-virtual {p1, v1}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 61
    move-result-object v5

    .line 62
    iget v6, v4, Landroidx/media3/common/b$b;->b:I

    .line 64
    iget v7, v5, Landroidx/media3/common/b$b;->b:I

    .line 66
    if-gt v6, v7, :cond_4

    .line 68
    move v6, v3

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    move v6, v2

    .line 71
    :goto_3
    invoke-static {v6}, Lcom/google/common/base/j0;->g0(Z)V

    .line 74
    iget-wide v6, v4, Landroidx/media3/common/b$b;->a:J

    .line 76
    iget-wide v8, v5, Landroidx/media3/common/b$b;->a:J

    .line 78
    cmp-long v6, v6, v8

    .line 80
    if-nez v6, :cond_5

    .line 82
    move v6, v3

    .line 83
    goto :goto_4

    .line 84
    :cond_5
    move v6, v2

    .line 85
    :goto_4
    invoke-static {v6}, Lcom/google/common/base/j0;->g0(Z)V

    .line 88
    move v6, v2

    .line 89
    :goto_5
    iget v7, v4, Landroidx/media3/common/b$b;->b:I

    .line 91
    if-ge v6, v7, :cond_7

    .line 93
    iget-object v7, v4, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 95
    aget-object v7, v7, v6

    .line 97
    if-eqz v7, :cond_6

    .line 99
    iget-object v8, v5, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 101
    aget-object v8, v8, v6

    .line 103
    invoke-virtual {v7, v8}, Landroidx/media3/common/z0;->equals(Ljava/lang/Object;)Z

    .line 106
    move-result v7

    .line 107
    invoke-static {v7}, Lcom/google/common/base/j0;->g0(Z)V

    .line 110
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 112
    goto :goto_5

    .line 113
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 115
    goto :goto_2

    .line 116
    :cond_8
    return v0
.end method

.method private S0()[[J
    .locals 13
    .annotation runtime Lxc/m;
        value = {
            "adPlaybackState"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/common/b;->c()Z

    .line 9
    move-result v1

    .line 10
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 12
    array-length v2, v2

    .line 13
    add-int/2addr v2, v1

    .line 14
    new-array v3, v2, [[J

    .line 16
    const/4 v4, 0x0

    .line 17
    move v5, v4

    .line 18
    :goto_0
    iget-object v6, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 20
    array-length v7, v6

    .line 21
    if-ge v5, v7, :cond_5

    .line 23
    iget-boolean v7, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->u:Z

    .line 25
    if-eqz v7, :cond_0

    .line 27
    invoke-virtual {v0, v5}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 30
    move-result-object v6

    .line 31
    iget v6, v6, Landroidx/media3/common/b$b;->b:I

    .line 33
    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    .line 36
    move-result v6

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    aget-object v6, v6, v5

    .line 40
    array-length v6, v6

    .line 41
    :goto_1
    new-array v7, v6, [J

    .line 43
    aput-object v7, v3, v5

    .line 45
    move v7, v4

    .line 46
    :goto_2
    if-ge v7, v6, :cond_4

    .line 48
    invoke-virtual {v0, v5}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 51
    move-result-object v8

    .line 52
    iget-object v8, v8, Landroidx/media3/common/b$b;->g:[J

    .line 54
    array-length v8, v8

    .line 55
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    if-le v8, v7, :cond_1

    .line 62
    invoke-virtual {v0, v5}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 65
    move-result-object v8

    .line 66
    iget-object v8, v8, Landroidx/media3/common/b$b;->g:[J

    .line 68
    aget-wide v11, v8, v7

    .line 70
    goto :goto_3

    .line 71
    :cond_1
    move-wide v11, v9

    .line 72
    :goto_3
    cmp-long v8, v11, v9

    .line 74
    if-eqz v8, :cond_2

    .line 76
    iget-boolean v8, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->u:Z

    .line 78
    if-eqz v8, :cond_2

    .line 80
    aget-object v8, v3, v5

    .line 82
    aput-wide v11, v8, v7

    .line 84
    goto :goto_4

    .line 85
    :cond_2
    iget-object v8, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 87
    aget-object v8, v8, v5

    .line 89
    array-length v11, v8

    .line 90
    if-le v11, v7, :cond_3

    .line 92
    aget-object v8, v8, v7

    .line 94
    if-eqz v8, :cond_3

    .line 96
    aget-object v9, v3, v5

    .line 98
    invoke-static {v8}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->b(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)J

    .line 101
    move-result-wide v10

    .line 102
    aput-wide v10, v9, v7

    .line 104
    goto :goto_4

    .line 105
    :cond_3
    aget-object v8, v3, v5

    .line 107
    aput-wide v9, v8, v7

    .line 109
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 111
    goto :goto_2

    .line 112
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_5
    if-eqz v1, :cond_6

    .line 117
    add-int/lit8 v2, v2, -0x1

    .line 119
    new-array v0, v4, [J

    .line 121
    aput-object v0, v3, v2

    .line 123
    :cond_6
    return-object v3
.end method

.method private static T0(Landroidx/media3/common/z0;)Landroidx/media3/common/z0$b;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    if-nez p0, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    iget-object p0, p0, Landroidx/media3/common/z0$h;->d:Landroidx/media3/common/z0$b;

    .line 9
    return-object p0
.end method

.method private static W0([[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;I)[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;
    .locals 3

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    add-int/2addr v0, p1

    .line 3
    new-array p1, v0, [[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 5
    array-length v1, p0

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p0, v2, p1, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 10
    array-length p0, p0

    .line 11
    :goto_0
    if-ge p0, v0, :cond_0

    .line 13
    new-array v1, v2, [Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 15
    aput-object v1, p1, p0

    .line 17
    add-int/lit8 p0, p0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p1
.end method

.method private X0()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 10
    array-length v3, v3

    .line 11
    if-ge v2, v3, :cond_4

    .line 13
    move v3, v1

    .line 14
    :goto_1
    iget-object v4, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 16
    aget-object v4, v4, v2

    .line 18
    array-length v5, v4

    .line 19
    if-ge v3, v5, :cond_3

    .line 21
    aget-object v4, v4, v3

    .line 23
    invoke-virtual {v0, v2}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 26
    move-result-object v5

    .line 27
    if-eqz v4, :cond_2

    .line 29
    invoke-static {v4}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->i(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)Z

    .line 32
    move-result v6

    .line 33
    if-nez v6, :cond_2

    .line 35
    iget-object v5, v5, Landroidx/media3/common/b$b;->e:[Landroidx/media3/common/z0;

    .line 37
    array-length v6, v5

    .line 38
    if-ge v3, v6, :cond_2

    .line 40
    aget-object v5, v5, v3

    .line 42
    if-eqz v5, :cond_2

    .line 44
    iget-object v6, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->l:Landroidx/media3/common/z0$f;

    .line 46
    if-eqz v6, :cond_1

    .line 48
    invoke-virtual {v5}, Landroidx/media3/common/z0;->a()Landroidx/media3/common/z0$c;

    .line 51
    move-result-object v5

    .line 52
    iget-object v6, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->l:Landroidx/media3/common/z0$f;

    .line 54
    invoke-virtual {v5, v6}, Landroidx/media3/common/z0$c;->m(Landroidx/media3/common/z0$f;)Landroidx/media3/common/z0$c;

    .line 57
    invoke-virtual {v5}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    .line 60
    move-result-object v5

    .line 61
    :cond_1
    iget-object v6, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->m:Landroidx/media3/exoplayer/source/s0$a;

    .line 63
    invoke-interface {v6, v5}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 66
    move-result-object v6

    .line 67
    invoke-static {v4, v6, v5}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->j(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/z0;)V

    .line 70
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_4
    :goto_2
    return-void
.end method

.method private Y0()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->x:Landroidx/media3/common/o4;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 5
    if-eqz v1, :cond_1

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget v2, v1, Landroidx/media3/common/b;->b:I

    .line 11
    if-nez v2, :cond_0

    .line 13
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 16
    return-void

    .line 17
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->S0()[[J

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Landroidx/media3/common/b;->t([[J)Landroidx/media3/common/b;

    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 27
    new-instance v1, Landroidx/media3/exoplayer/source/ads/l;

    .line 29
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 31
    invoke-direct {v1, v0, v2}, Landroidx/media3/exoplayer/source/ads/l;-><init>(Landroidx/media3/common/o4;Landroidx/media3/common/b;)V

    .line 34
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 37
    :cond_1
    return-void
.end method

.method private Z0(Landroidx/media3/common/b;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget v0, p1, Landroidx/media3/common/b;->b:I

    .line 8
    invoke-virtual {p1}, Landroidx/media3/common/b;->c()Z

    .line 11
    move-result v2

    .line 12
    sub-int/2addr v0, v2

    .line 13
    new-array v0, v0, [[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 15
    iput-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 17
    new-array v1, v1, [Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 19
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->R0(Landroidx/media3/common/b;Landroidx/media3/common/b;)I

    .line 26
    move-result v0

    .line 27
    if-lez v0, :cond_1

    .line 29
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 31
    invoke-static {v2, v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->W0([[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;I)[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 37
    :cond_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->u:Z

    .line 39
    if-eqz v0, :cond_3

    .line 41
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->v:Ljava/util/List;

    .line 43
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 46
    move-result v0

    .line 47
    if-ge v1, v0, :cond_3

    .line 49
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->v:Ljava/util/List;

    .line 51
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 57
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->g(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 60
    move-result-object v2

    .line 61
    iget v3, v2, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 63
    invoke-virtual {p1, v3}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 66
    move-result-object v3

    .line 67
    iget-object v3, v3, Landroidx/media3/common/b$b;->g:[J

    .line 69
    iget v2, v2, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 71
    aget-wide v2, v3, v2

    .line 73
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 78
    cmp-long v4, v2, v4

    .line 80
    if-eqz v4, :cond_2

    .line 82
    invoke-static {v0, v2, v3}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->h(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;J)V

    .line 85
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    :goto_1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 90
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->X0()V

    .line 93
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->Y0()V

    .line 96
    return-void
.end method


# virtual methods
.method protected bridge synthetic B0(Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->a1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V

    .line 6
    return-void
.end method

.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget v3, v0, Landroidx/media3/common/b;->b:I

    .line 8
    if-lez v3, :cond_3

    .line 10
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_3

    .line 16
    iget v6, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 18
    iget v7, p1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 20
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 22
    aget-object v4, v3, v6

    .line 24
    array-length v5, v4

    .line 25
    if-gt v5, v7, :cond_0

    .line 27
    add-int/lit8 v5, v7, 0x1

    .line 29
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 32
    move-result-object v4

    .line 33
    check-cast v4, [Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 35
    aput-object v4, v3, v6

    .line 37
    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 39
    aget-object v3, v3, v6

    .line 41
    aget-object v3, v3, v7

    .line 43
    if-nez v3, :cond_2

    .line 45
    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->u:Z

    .line 47
    if-eqz v3, :cond_1

    .line 49
    iget v3, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 51
    invoke-virtual {v0, v3}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    iget-object v0, v0, Landroidx/media3/common/b$b;->g:[J

    .line 60
    array-length v3, v0

    .line 61
    if-le v3, v7, :cond_1

    .line 63
    aget-wide v3, v0, v7

    .line 65
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 70
    cmp-long v0, v3, v8

    .line 72
    if-eqz v0, :cond_1

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const-wide/high16 v3, -0x8000000000000000L

    .line 77
    :goto_0
    new-instance v0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 79
    const/4 v5, 0x0

    .line 80
    move-object v1, p0

    .line 81
    move-object v2, p1

    .line 82
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/s0$b;JLandroidx/media3/exoplayer/source/ads/AdsMediaSource$a;)V

    .line 85
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 87
    aget-object v1, v1, v6

    .line 89
    aput-object v0, v1, v7

    .line 91
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->v:Ljava/util/List;

    .line 93
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->X0()V

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    move-object v0, v3

    .line 101
    :goto_1
    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->u:Z

    .line 103
    move-object v1, p1

    .line 104
    move-object v2, p2

    .line 105
    move-wide v3, p3

    .line 106
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->a(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;JZ)Landroidx/media3/exoplayer/source/r0;

    .line 109
    move-result-object v0

    .line 110
    return-object v0

    .line 111
    :cond_3
    new-instance v0, Landroidx/media3/exoplayer/source/e0;

    .line 113
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/e0;-><init>(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)V

    .line 116
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 118
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/e0;->y(Landroidx/media3/exoplayer/source/s0;)V

    .line 121
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/e0;->b(Landroidx/media3/exoplayer/source/s0$b;)V

    .line 124
    return-object v0
.end method

.method public M(Landroidx/media3/common/z0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/f0;->M(Landroidx/media3/common/z0;)V

    .line 6
    return-void
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/g2;->b()Landroidx/media3/common/z0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->T0(Landroidx/media3/common/z0;)Landroidx/media3/common/z0$b;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->T0(Landroidx/media3/common/z0;)Landroidx/media3/common/z0$b;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 23
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/f0;->R(Landroidx/media3/common/z0;)Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method public U0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->q:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method protected V0(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object p1

    .line 8
    :cond_0
    return-object p2
.end method

.method protected a1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0;Landroidx/media3/common/o4;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 7
    iget p2, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 9
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 13
    aget-object p2, v0, p2

    .line 15
    aget-object p1, p2, p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {p1, p3}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->f(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/common/o4;)V

    .line 23
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->Y0()V

    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p3}, Landroidx/media3/common/o4;->p()I

    .line 30
    move-result p1

    .line 31
    const/4 p2, 0x1

    .line 32
    if-ne p1, p2, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p2, 0x0

    .line 36
    :goto_0
    invoke-static {p2}, Lcom/google/common/base/j0;->d(Z)V

    .line 39
    iput-object p3, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->x:Landroidx/media3/common/o4;

    .line 41
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->r:Landroid/os/Handler;

    .line 43
    new-instance p2, Landroidx/media3/exoplayer/source/ads/d;

    .line 45
    invoke-direct {p2, p0, p3}, Landroidx/media3/exoplayer/source/ads/d;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/common/o4;)V

    .line 48
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 51
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->t:Z

    .line 53
    if-eqz p1, :cond_2

    .line 55
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->Y0()V

    .line 58
    :cond_2
    return-void
.end method

.method public b()Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/g2;->b()Landroidx/media3/common/z0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected o0(Landroidx/media3/datasource/m1;)V
    .locals 2
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/source/f;->o0(Landroidx/media3/datasource/m1;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-static {p1}, Landroidx/media3/common/util/r1;->K(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->A:Landroid/os/Handler;

    .line 11
    new-instance v0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;

    .line 13
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroid/os/Handler;)V

    .line 16
    iput-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->w:Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 20
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/f0;->U0()Landroidx/media3/common/o4;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->x:Landroidx/media3/common/o4;

    .line 26
    sget-object p1, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->B:Landroidx/media3/exoplayer/source/s0$b;

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->k:Landroidx/media3/exoplayer/source/f0;

    .line 30
    invoke-virtual {p0, p1, v1}, Landroidx/media3/exoplayer/source/f;->C0(Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;)V

    .line 33
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->r:Landroid/os/Handler;

    .line 35
    new-instance v1, Landroidx/media3/exoplayer/source/ads/b;

    .line 37
    invoke-direct {v1, p0, v0}, Landroidx/media3/exoplayer/source/ads/b;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;)V

    .line 40
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 43
    return-void
.end method

.method protected q0()V
    .locals 3

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/source/f;->q0()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->w:Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    const/4 v1, 0x0

    .line 10
    iput-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->w:Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;

    .line 12
    iput-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->A:Landroid/os/Handler;

    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;->f()V

    .line 17
    iput-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->x:Landroidx/media3/common/o4;

    .line 19
    iput-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->y:Landroidx/media3/common/b;

    .line 21
    const/4 v1, 0x0

    .line 22
    new-array v1, v1, [[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 24
    iput-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 26
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->r:Landroid/os/Handler;

    .line 28
    new-instance v2, Landroidx/media3/exoplayer/source/ads/e;

    .line 30
    invoke-direct {v2, p0, v0}, Landroidx/media3/exoplayer/source/ads/e;-><init>(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Landroidx/media3/exoplayer/source/ads/AdsMediaSource$d;)V

    .line 33
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 36
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/media3/exoplayer/source/d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/d;

    .line 8
    iget-object v0, v0, Landroidx/media3/exoplayer/source/d;->a:Landroidx/media3/exoplayer/source/r0;

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, p1

    .line 12
    :goto_0
    check-cast v0, Landroidx/media3/exoplayer/source/e0;

    .line 14
    iget-object v1, v0, Landroidx/media3/exoplayer/source/e0;->a:Landroidx/media3/exoplayer/source/s0$b;

    .line 16
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 24
    iget v2, v1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 26
    aget-object v0, v0, v2

    .line 28
    iget v2, v1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 30
    aget-object v0, v0, v2

    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->c(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;Landroidx/media3/exoplayer/source/r0;)V

    .line 38
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->d(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)Z

    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 44
    invoke-static {v0}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;->e(Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;)V

    .line 47
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->z:[[Landroidx/media3/exoplayer/source/ads/AdsMediaSource$b;

    .line 49
    iget v2, v1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 51
    aget-object p1, p1, v2

    .line 53
    iget v1, v1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 55
    const/4 v2, 0x0

    .line 56
    aput-object v2, p1, v1

    .line 58
    iget-object p1, p0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->v:Ljava/util/List;

    .line 60
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 63
    :cond_1
    return-void

    .line 64
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->w()V

    .line 67
    return-void
.end method

.method protected bridge synthetic y0(Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->V0(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
