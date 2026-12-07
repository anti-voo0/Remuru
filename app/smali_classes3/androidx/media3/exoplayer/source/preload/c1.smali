.class public final Landroidx/media3/exoplayer/source/preload/c1;
.super Landroidx/media3/exoplayer/source/g2;
.source "PreloadMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/preload/c1$d;,
        Landroidx/media3/exoplayer/source/preload/c1$c;,
        Landroidx/media3/exoplayer/source/preload/c1$e;,
        Landroidx/media3/exoplayer/source/preload/c1$b;
    }
.end annotation


# static fields
.field private static final D:Ljava/lang/String;

.field private static final E:J = 0x64L

.field private static final F:I = 0xa

.field private static final G:J = 0x64L


# instance fields
.field private A:Landroid/util/Pair;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/source/preload/w0;",
            "Landroidx/media3/exoplayer/source/s0$b;",
            ">;"
        }
    .end annotation
.end field

.field private B:Z

.field private C:Z

.field private final m:Landroidx/media3/exoplayer/source/preload/c1$d;

.field private final n:Landroidx/media3/exoplayer/trackselection/e0;

.field private final o:Landroidx/media3/exoplayer/upstream/d;

.field private final p:[Landroidx/media3/exoplayer/i5;

.field private final q:Landroidx/media3/exoplayer/v3;

.field private final r:Landroidx/media3/exoplayer/upstream/b;

.field private final s:Landroidx/media3/common/util/x;

.field private final t:Landroidx/media3/common/util/x;

.field private u:Z

.field private v:Z

.field private w:Z

.field private x:J

.field private y:Landroidx/media3/common/o4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private z:Landroid/util/Pair;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/source/preload/w0;",
            "Landroidx/media3/exoplayer/source/preload/c1$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "PreloadMediaSource"

    sput-object v0, Landroidx/media3/exoplayer/source/preload/c1;->D:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/preload/c1$d;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/upstream/d;[Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/v3;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/g2;-><init>(Landroidx/media3/exoplayer/source/s0;)V

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/c1;->m:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 4
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/c1;->n:Landroidx/media3/exoplayer/trackselection/e0;

    .line 5
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/c1;->o:Landroidx/media3/exoplayer/upstream/d;

    .line 6
    iput-object p5, p0, Landroidx/media3/exoplayer/source/preload/c1;->p:[Landroidx/media3/exoplayer/i5;

    .line 7
    iput-object p6, p0, Landroidx/media3/exoplayer/source/preload/c1;->q:Landroidx/media3/exoplayer/v3;

    .line 8
    sget-object p1, Landroidx/media3/exoplayer/analytics/j4;->d:Landroidx/media3/exoplayer/analytics/j4;

    invoke-interface {p6, p1}, Landroidx/media3/exoplayer/v3;->u(Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/upstream/b;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->r:Landroidx/media3/exoplayer/upstream/b;

    const/4 p1, 0x0

    .line 9
    invoke-interface {p8, p7, p1}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    move-result-object p2

    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 10
    invoke-interface {p8, p7, p1}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->t:Landroidx/media3/common/util/x;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->x:J

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/preload/c1$d;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/upstream/d;[Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/v3;Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/exoplayer/source/preload/c1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/media3/exoplayer/source/preload/c1;-><init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/preload/c1$d;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/upstream/d;[Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/v3;Landroid/os/Looper;Landroidx/media3/common/util/k;)V

    return-void
.end method

.method public static synthetic R0(Landroidx/media3/exoplayer/source/preload/c1;)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->u:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->q:Landroidx/media3/exoplayer/v3;

    .line 7
    sget-object v1, Landroidx/media3/exoplayer/analytics/j4;->d:Landroidx/media3/exoplayer/analytics/j4;

    .line 9
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/v3;->r(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->w:Z

    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->u:Z

    .line 18
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->x:J

    .line 25
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->B:Z

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget-object v2, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 34
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 36
    check-cast v0, Landroidx/media3/exoplayer/source/preload/w0;

    .line 38
    iget-object v0, v0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 40
    invoke-interface {v2, v0}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 43
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 45
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/c1;->q0()V

    .line 48
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 50
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 53
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->t:Landroidx/media3/common/util/x;

    .line 55
    invoke-interface {p0, v1}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 58
    return-void
.end method

.method public static synthetic S0(Landroidx/media3/exoplayer/source/preload/c1;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 7
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 9
    check-cast v0, Landroidx/media3/exoplayer/source/preload/w0;

    .line 11
    iget-object v0, v0, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 13
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 19
    :cond_0
    return-void
.end method

.method public static synthetic T0(Landroidx/media3/exoplayer/source/preload/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->i1()V

    .line 4
    return-void
.end method

.method public static U0(Landroidx/media3/exoplayer/source/preload/c1;J)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->B:Z

    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->o1()V

    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->u:Z

    .line 17
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->x:J

    .line 19
    sget-object p1, Landroidx/media3/exoplayer/analytics/j4;->d:Landroidx/media3/exoplayer/analytics/j4;

    .line 21
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->r0(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 24
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/c1;->q:Landroidx/media3/exoplayer/v3;

    .line 26
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/v3;->f(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 29
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->o:Landroidx/media3/exoplayer/upstream/d;

    .line 31
    invoke-interface {p1}, Landroidx/media3/exoplayer/upstream/d;->g()Landroidx/media3/datasource/m1;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/g2;->o0(Landroidx/media3/datasource/m1;)V

    .line 38
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->i1()V

    .line 41
    return-void
.end method

.method public static V0(Landroidx/media3/exoplayer/source/preload/c1;Landroidx/media3/common/o4;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 7
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->B:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->B:Z

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->m:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 17
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/preload/c1$d;->g(Landroidx/media3/exoplayer/source/preload/c1;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->r1()V

    .line 26
    return-void

    .line 27
    :cond_1
    new-instance v2, Landroidx/media3/common/o4$d;

    .line 29
    invoke-direct {v2}, Landroidx/media3/common/o4$d;-><init>()V

    .line 32
    new-instance v3, Landroidx/media3/common/o4$b;

    .line 34
    invoke-direct {v3}, Landroidx/media3/common/o4$b;-><init>()V

    .line 37
    const/4 v4, 0x0

    .line 38
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/preload/c1;->x:J

    .line 40
    move-object v1, p1

    .line 41
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/common/o4;->s(Landroidx/media3/common/o4$d;Landroidx/media3/common/o4$b;IJ)Landroid/util/Pair;

    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Landroidx/media3/exoplayer/source/s0$b;

    .line 47
    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 49
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/source/s0$b;-><init>(Ljava/lang/Object;)V

    .line 52
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->r:Landroidx/media3/exoplayer/upstream/b;

    .line 54
    iget-object v2, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 56
    check-cast v2, Ljava/lang/Long;

    .line 58
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 61
    move-result-wide v2

    .line 62
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/media3/exoplayer/source/preload/c1;->k1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/preload/w0;

    .line 65
    move-result-object v0

    .line 66
    new-instance v1, Landroidx/media3/exoplayer/source/preload/c1$e;

    .line 68
    iget-object v2, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 70
    check-cast v2, Ljava/lang/Long;

    .line 72
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 75
    move-result-wide v2

    .line 76
    invoke-direct {v1, p0, v2, v3}, Landroidx/media3/exoplayer/source/preload/c1$e;-><init>(Landroidx/media3/exoplayer/source/preload/c1;J)V

    .line 79
    iget-object p0, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 81
    check-cast p0, Ljava/lang/Long;

    .line 83
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 86
    move-result-wide p0

    .line 87
    invoke-virtual {v0, v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/w0;->o(Landroidx/media3/exoplayer/source/r0$a;J)V

    .line 90
    :cond_2
    :goto_0
    return-void
.end method

.method static synthetic W0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/util/x;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 3
    return-object p0
.end method

.method static synthetic X0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/trackselection/e0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->n:Landroidx/media3/exoplayer/trackselection/e0;

    .line 3
    return-object p0
.end method

.method static synthetic Y0(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/analytics/j4;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->f0()Landroidx/media3/exoplayer/analytics/j4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic Z0(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0$b;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/source/preload/c1;->n1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0$b;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic a1(Landroidx/media3/exoplayer/source/preload/c1;)Landroid/util/Pair;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 3
    return-object p0
.end method

.method static synthetic b1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/analytics/j4;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->f0()Landroidx/media3/exoplayer/analytics/j4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/common/o4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->y:Landroidx/media3/common/o4;

    .line 3
    return-object p0
.end method

.method static synthetic d1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/v3;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->q:Landroidx/media3/exoplayer/v3;

    .line 3
    return-object p0
.end method

.method static synthetic e1(Landroidx/media3/exoplayer/source/preload/c1;)Landroidx/media3/exoplayer/source/preload/c1$d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->m:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 3
    return-object p0
.end method

.method static synthetic f1(Landroidx/media3/exoplayer/source/preload/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->r1()V

    .line 4
    return-void
.end method

.method static g1(Landroidx/media3/exoplayer/source/preload/c1;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic h1(Landroidx/media3/exoplayer/source/preload/c1;)[Landroidx/media3/exoplayer/i5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/preload/c1;->p:[Landroidx/media3/exoplayer/i5;

    .line 3
    return-object p0
.end method

.method private i1()V
    .locals 5

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/f;->v()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 10
    check-cast v0, Landroidx/media3/exoplayer/source/preload/w0;

    .line 12
    iget-boolean v1, v0, Landroidx/media3/exoplayer/source/preload/w0;->b:Z

    .line 14
    if-nez v1, :cond_0

    .line 16
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/w0;->u()V

    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/w0;->m()V

    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 27
    new-instance v1, Landroidx/media3/exoplayer/source/preload/z0;

    .line 29
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/z0;-><init>(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 32
    const-wide/16 v2, 0x64

    .line 34
    invoke-interface {v0, v1, v2, v3}, Landroidx/media3/common/util/x;->m(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    return-void

    .line 38
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->m:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 40
    new-instance v2, Landroidx/media3/exoplayer/source/preload/PreloadException;

    .line 42
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/g2;->b()Landroidx/media3/common/z0;

    .line 45
    move-result-object v3

    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-direct {v2, v3, v4, v0}, Landroidx/media3/exoplayer/source/preload/PreloadException;-><init>(Landroidx/media3/common/z0;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    invoke-interface {v1, v2, p0}, Landroidx/media3/exoplayer/source/preload/c1$d;->d(Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 53
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->r1()V

    .line 56
    return-void
.end method

.method private l1()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private m1()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->r:Landroidx/media3/exoplayer/upstream/b;

    .line 3
    instance-of v1, v0, Landroidx/media3/exoplayer/upstream/q;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/upstream/q;

    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->f0()Landroidx/media3/exoplayer/analytics/j4;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/upstream/q;->e(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 16
    :cond_0
    return-void
.end method

.method private static n1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0$b;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 3
    iget-object v1, p1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget v0, p0, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 13
    iget v1, p1, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    iget v0, p0, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 19
    iget v1, p1, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 21
    if-ne v0, v1, :cond_0

    .line 23
    iget p0, p0, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 25
    iget p1, p1, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 27
    if-ne p0, p1, :cond_0

    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method private o1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->m:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 3
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/preload/c1$d;->e(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 6
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->r1()V

    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->C:Z

    .line 12
    return-void
.end method

.method private r1()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/preload/c1;->k1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/preload/w0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected G0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/s0$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->A:Landroid/util/Pair;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 10
    check-cast v0, Landroidx/media3/exoplayer/source/s0$b;

    .line 12
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/source/preload/c1;->n1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/source/s0$b;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->A:Landroid/util/Pair;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 25
    check-cast p1, Landroidx/media3/exoplayer/source/s0$b;

    .line 27
    :cond_0
    return-object p1
.end method

.method protected M0(Landroidx/media3/common/o4;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->y:Landroidx/media3/common/o4;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 8
    new-instance v1, Landroidx/media3/exoplayer/source/preload/b1;

    .line 10
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/preload/b1;-><init>(Landroidx/media3/exoplayer/source/preload/c1;Landroidx/media3/common/o4;)V

    .line 13
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 16
    return-void
.end method

.method protected P0()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 7
    invoke-interface {v1}, Landroidx/media3/common/util/x;->k()Landroid/os/Looper;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    move v0, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 20
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->C:Z

    .line 28
    if-nez v0, :cond_1

    .line 30
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->o1()V

    .line 33
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->m1()V

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->y:Landroidx/media3/common/o4;

    .line 38
    if-eqz v0, :cond_2

    .line 40
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/preload/c1;->M0(Landroidx/media3/common/o4;)V

    .line 43
    return-void

    .line 44
    :cond_2
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->v:Z

    .line 46
    if-nez v0, :cond_3

    .line 48
    iput-boolean v2, p0, Landroidx/media3/exoplayer/source/preload/c1;->v:Z

    .line 50
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/g2;->O0()V

    .line 53
    :cond_3
    return-void
.end method

.method public j1()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/y0;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/y0;-><init>(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 8
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->b2(Landroidx/media3/common/util/x;Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method public k1(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/preload/w0;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/c1$c;

    .line 3
    invoke-direct {v0, p1, p3, p4}, Landroidx/media3/exoplayer/source/preload/c1$c;-><init>(Landroidx/media3/exoplayer/source/s0$b;J)V

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 11
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/preload/c1$c;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-object p2, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 21
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    iget-object p2, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 26
    check-cast p2, Landroidx/media3/exoplayer/source/preload/w0;

    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 31
    move-result p3

    .line 32
    if-eqz p3, :cond_0

    .line 34
    iput-object v2, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 36
    new-instance p3, Landroid/util/Pair;

    .line 38
    invoke-direct {p3, p2, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/c1;->A:Landroid/util/Pair;

    .line 43
    :cond_0
    return-object p2

    .line 44
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 46
    if-eqz v1, :cond_2

    .line 48
    iget-object v3, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 55
    check-cast v1, Landroidx/media3/exoplayer/source/preload/w0;

    .line 57
    iget-object v1, v1, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 59
    invoke-interface {v3, v1}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 62
    iput-object v2, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 64
    :cond_2
    new-instance v1, Landroidx/media3/exoplayer/source/preload/w0;

    .line 66
    iget-object v2, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 68
    invoke-interface {v2, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/s0;->D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;

    .line 71
    move-result-object p1

    .line 72
    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/source/preload/w0;-><init>(Landroidx/media3/exoplayer/source/r0;)V

    .line 75
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_3

    .line 81
    new-instance p1, Landroid/util/Pair;

    .line 83
    invoke-direct {p1, v1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 86
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 88
    :cond_3
    return-object v1
.end method

.method public p1(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->s:Landroidx/media3/common/util/x;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/a1;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/a1;-><init>(Landroidx/media3/exoplayer/source/preload/c1;J)V

    .line 8
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method protected q0()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->l0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->C:Z

    .line 10
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->u:Z

    .line 12
    if-eqz v1, :cond_0

    .line 14
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->w:Z

    .line 16
    if-nez v1, :cond_0

    .line 18
    sget-object v0, Landroidx/media3/exoplayer/analytics/j4;->d:Landroidx/media3/exoplayer/analytics/j4;

    .line 20
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/a;->r0(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 23
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/preload/c1;->m1()V

    .line 26
    return-void

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->y:Landroidx/media3/common/o4;

    .line 30
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->v:Z

    .line 32
    invoke-super {p0}, Landroidx/media3/exoplayer/source/f;->q0()V

    .line 35
    :cond_1
    return-void
.end method

.method public q1()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->t:Landroidx/media3/common/util/x;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/preload/x0;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/preload/x0;-><init>(Landroidx/media3/exoplayer/source/preload/c1;)V

    .line 8
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->l(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 2

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/preload/w0;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 13
    if-ne p1, v0, :cond_0

    .line 15
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->z:Landroid/util/Pair;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1;->A:Landroid/util/Pair;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 27
    if-ne p1, v0, :cond_1

    .line 29
    iput-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1;->A:Landroid/util/Pair;

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/g2;->k:Landroidx/media3/exoplayer/source/s0;

    .line 33
    iget-object p1, p1, Landroidx/media3/exoplayer/source/preload/w0;->a:Landroidx/media3/exoplayer/source/r0;

    .line 35
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0;->r(Landroidx/media3/exoplayer/source/r0;)V

    .line 38
    return-void
.end method
