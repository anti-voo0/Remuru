.class final Landroidx/media3/exoplayer/source/j1;
.super Ljava/lang/Object;
.source "ProgressiveMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0;
.implements Landroidx/media3/extractor/u;
.implements Landroidx/media3/exoplayer/upstream/Loader$b;
.implements Landroidx/media3/exoplayer/upstream/Loader$f;
.implements Landroidx/media3/exoplayer/source/p1$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/j1$d;,
        Landroidx/media3/exoplayer/source/j1$f;,
        Landroidx/media3/exoplayer/source/j1$b;,
        Landroidx/media3/exoplayer/source/j1$g;,
        Landroidx/media3/exoplayer/source/j1$e;,
        Landroidx/media3/exoplayer/source/j1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/source/r0;",
        "Landroidx/media3/extractor/u;",
        "Landroidx/media3/exoplayer/upstream/Loader$b<",
        "Landroidx/media3/exoplayer/source/j1$c;",
        ">;",
        "Landroidx/media3/exoplayer/upstream/Loader$f;",
        "Landroidx/media3/exoplayer/source/p1$d;"
    }
.end annotation


# static fields
.field private static final A2:Landroidx/media3/common/m0;

.field private static final x2:Ljava/lang/String;

.field private static final y2:J = 0x2710L

.field private static final z2:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private A:Z

.field private B:Z

.field private C:Z

.field private D:Landroidx/media3/exoplayer/source/j1$g;

.field private E:Landroidx/media3/extractor/s0;

.field private F:J

.field private G:Z

.field private H:I

.field private I:J

.field private L:Z

.field private M:Z

.field private Q:Z

.field private Q1:I

.field private X:I

.field private Y:Z

.field private Z:J

.field private final a:Landroid/net/Uri;

.field private final b:Landroidx/media3/datasource/o;

.field private final c:Landroidx/media3/exoplayer/drm/r;

.field private final d:Landroidx/media3/exoplayer/upstream/m;

.field private final e:Landroidx/media3/exoplayer/source/a1$a;

.field private final f:Landroidx/media3/exoplayer/drm/q$a;

.field private final g:Landroidx/media3/exoplayer/source/j1$d;

.field private final h:Landroidx/media3/exoplayer/upstream/b;

.field private final i:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final j:J

.field private final k:Z

.field private final l:I

.field private final m:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final n:J

.field private final o:Landroidx/media3/exoplayer/upstream/Loader;

.field private final p:Landroidx/media3/exoplayer/source/e1;

.field private p0:J

.field private p1:Z

.field private p2:Z

.field private final q:Landroidx/media3/common/util/p;

.field private final r:Ljava/lang/Runnable;

.field private final s:Ljava/lang/Runnable;

.field private final t:Landroid/os/Handler;

.field private u:Landroidx/media3/exoplayer/source/r0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private v:Landroidx/media3/extractor/metadata/icy/b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private w:[Landroidx/media3/exoplayer/source/j1$b;

.field private w2:Z

.field private x:[Landroidx/media3/exoplayer/source/p1;

.field private y:[Landroidx/media3/exoplayer/source/j1$f;

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "ProgressiveMediaPeriod"

    sput-object v0, Landroidx/media3/exoplayer/source/j1;->x2:Ljava/lang/String;

    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/source/j1;->P()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Landroidx/media3/exoplayer/source/j1;->z2:Ljava/util/Map;

    .line 7
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 9
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 12
    const-string v1, "icy"

    .line 14
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 17
    const-string v1, "application/x-icy"

    .line 19
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 22
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Landroidx/media3/exoplayer/source/j1;->A2:Landroidx/media3/common/m0;

    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/source/e1;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;Landroidx/media3/exoplayer/source/j1$d;Landroidx/media3/exoplayer/upstream/b;Ljava/lang/String;IZILandroidx/media3/common/m0;JLandroidx/media3/exoplayer/util/c;)V
    .locals 1
    .param p10    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p14    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p17    # Landroidx/media3/exoplayer/util/c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p17

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->a:Landroid/net/Uri;

    .line 8
    iput-object p2, p0, Landroidx/media3/exoplayer/source/j1;->b:Landroidx/media3/datasource/o;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/j1;->c:Landroidx/media3/exoplayer/drm/r;

    .line 12
    iput-object p5, p0, Landroidx/media3/exoplayer/source/j1;->f:Landroidx/media3/exoplayer/drm/q$a;

    .line 14
    iput-object p6, p0, Landroidx/media3/exoplayer/source/j1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 16
    iput-object p7, p0, Landroidx/media3/exoplayer/source/j1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 18
    iput-object p8, p0, Landroidx/media3/exoplayer/source/j1;->g:Landroidx/media3/exoplayer/source/j1$d;

    .line 20
    iput-object p9, p0, Landroidx/media3/exoplayer/source/j1;->h:Landroidx/media3/exoplayer/upstream/b;

    .line 22
    iput-object p10, p0, Landroidx/media3/exoplayer/source/j1;->i:Ljava/lang/String;

    .line 24
    int-to-long p1, p11

    .line 25
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->j:J

    .line 27
    iput-boolean p12, p0, Landroidx/media3/exoplayer/source/j1;->k:Z

    .line 29
    iput p13, p0, Landroidx/media3/exoplayer/source/j1;->l:I

    .line 31
    iput-object p14, p0, Landroidx/media3/exoplayer/source/j1;->m:Landroidx/media3/common/m0;

    .line 33
    const-wide/high16 p1, -0x8000000000000000L

    .line 35
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->I:J

    .line 37
    if-eqz v0, :cond_0

    .line 39
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 41
    invoke-direct {p1, v0}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Landroidx/media3/exoplayer/util/c;)V

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 47
    const-string p2, "ProgressiveMediaPeriod"

    .line 49
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 52
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 54
    iput-object p3, p0, Landroidx/media3/exoplayer/source/j1;->p:Landroidx/media3/exoplayer/source/e1;

    .line 56
    move-wide/from16 p1, p15

    .line 58
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->n:J

    .line 60
    new-instance p1, Landroidx/media3/common/util/p;

    .line 62
    invoke-direct {p1}, Landroidx/media3/common/util/p;-><init>()V

    .line 65
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->q:Landroidx/media3/common/util/p;

    .line 67
    new-instance p1, Landroidx/media3/exoplayer/source/g1;

    .line 69
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/source/g1;-><init>(Landroidx/media3/exoplayer/source/j1;)V

    .line 72
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->r:Ljava/lang/Runnable;

    .line 74
    new-instance p1, Landroidx/media3/exoplayer/source/h1;

    .line 76
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/source/h1;-><init>(Landroidx/media3/exoplayer/source/j1;)V

    .line 79
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->s:Ljava/lang/Runnable;

    .line 81
    invoke-static {}, Landroidx/media3/common/util/r1;->J()Landroid/os/Handler;

    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->t:Landroid/os/Handler;

    .line 87
    const/4 p1, 0x0

    .line 88
    new-array p2, p1, [Landroidx/media3/exoplayer/source/j1$f;

    .line 90
    iput-object p2, p0, Landroidx/media3/exoplayer/source/j1;->y:[Landroidx/media3/exoplayer/source/j1$f;

    .line 92
    new-array p2, p1, [Landroidx/media3/exoplayer/source/p1;

    .line 94
    iput-object p2, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 96
    new-array p1, p1, [Landroidx/media3/exoplayer/source/j1$b;

    .line 98
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->w:[Landroidx/media3/exoplayer/source/j1$b;

    .line 100
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 105
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 107
    const/4 p1, 0x1

    .line 108
    iput p1, p0, Landroidx/media3/exoplayer/source/j1;->H:I

    .line 110
    return-void
.end method

.method public static A(Landroidx/media3/exoplayer/source/j1;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->w2:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->u:Landroidx/media3/exoplayer/source/r0$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 13
    :cond_0
    return-void
.end method

.method public static synthetic B(Landroidx/media3/exoplayer/source/j1;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->Y:Z

    .line 4
    return-void
.end method

.method static synthetic C(Landroidx/media3/exoplayer/source/j1;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->j:J

    .line 3
    return-wide v0
.end method

.method static synthetic D(Landroidx/media3/exoplayer/source/j1;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/j1;->s:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method static synthetic E(Landroidx/media3/exoplayer/source/j1;)Landroid/os/Handler;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/j1;->t:Landroid/os/Handler;

    .line 3
    return-object p0
.end method

.method static synthetic F(Landroidx/media3/exoplayer/source/j1;Z)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/j1;->R(Z)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method static synthetic G()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/source/j1;->z2:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method static synthetic H(Landroidx/media3/exoplayer/source/j1;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/j1;->i:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic I(Landroidx/media3/exoplayer/source/j1;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 3
    return-wide v0
.end method

.method static synthetic J(Landroidx/media3/exoplayer/source/j1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->c0()V

    .line 4
    return-void
.end method

.method static synthetic K(Landroidx/media3/exoplayer/source/j1;)Landroidx/media3/extractor/metadata/icy/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/j1;->v:Landroidx/media3/extractor/metadata/icy/b;

    .line 3
    return-object p0
.end method

.method static synthetic L(Landroidx/media3/exoplayer/source/j1;Landroidx/media3/extractor/metadata/icy/b;)Landroidx/media3/extractor/metadata/icy/b;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->v:Landroidx/media3/extractor/metadata/icy/b;

    .line 3
    return-object p1
.end method

.method static synthetic M()Landroidx/media3/common/m0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/source/j1;->A2:Landroidx/media3/common/m0;

    .line 3
    return-object v0
.end method

.method private N()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "trackState",
            "seekMap"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    return-void
.end method

.method private O(Landroidx/media3/exoplayer/source/j1$c;I)Z
    .locals 7

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->Y:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_3

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0}, Landroidx/media3/extractor/s0;->k()J

    .line 13
    move-result-wide v2

    .line 14
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    cmp-long v0, v2, v4

    .line 21
    if-eqz v0, :cond_0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 26
    const/4 v0, 0x0

    .line 27
    if-eqz p2, :cond_1

    .line 29
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->o0()Z

    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_1

    .line 35
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->p1:Z

    .line 37
    return v0

    .line 38
    :cond_1
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 40
    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/j1;->M:Z

    .line 42
    const-wide/16 v2, 0x0

    .line 44
    iput-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 46
    iput v0, p0, Landroidx/media3/exoplayer/source/j1;->Q1:I

    .line 48
    iget-object p2, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 50
    array-length v4, p2

    .line 51
    move v5, v0

    .line 52
    :goto_0
    if-ge v5, v4, :cond_2

    .line 54
    aget-object v6, p2, v5

    .line 56
    invoke-virtual {v6, v0}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 59
    add-int/lit8 v5, v5, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-static {p1, v2, v3, v2, v3}, Landroidx/media3/exoplayer/source/j1$c;->h(Landroidx/media3/exoplayer/source/j1$c;JJ)V

    .line 65
    return v1

    .line 66
    :cond_3
    :goto_1
    iput p2, p0, Landroidx/media3/exoplayer/source/j1;->Q1:I

    .line 68
    return v1
.end method

.method private static P()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    const-string v1, "Icy-MetaData"

    .line 8
    const-string v2, "1"

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method private Q()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_0

    .line 8
    aget-object v4, v0, v2

    .line 10
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/p1;->L()I

    .line 13
    move-result v4

    .line 14
    add-int/2addr v3, v4

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return v3
.end method

.method private R(Z)J
    .locals 5

    .prologue
    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 6
    array-length v3, v3

    .line 7
    if-ge v2, v3, :cond_2

    .line 9
    if-nez p1, :cond_0

    .line 11
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    iget-object v3, v3, Landroidx/media3/exoplayer/source/j1$g;->c:[Z

    .line 18
    aget-boolean v3, v3, v2

    .line 20
    if-eqz v3, :cond_1

    .line 22
    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 24
    aget-object v3, v3, v2

    .line 26
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/p1;->E()J

    .line 29
    move-result-wide v3

    .line 30
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 33
    move-result-wide v0

    .line 34
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    return-wide v0
.end method

.method private static S(I)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p0, v1, :cond_3

    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x2

    .line 7
    if-eq p0, v3, :cond_2

    .line 9
    if-eq p0, v0, :cond_1

    .line 11
    if-eq p0, v2, :cond_0

    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    return v3

    .line 16
    :cond_1
    return v1

    .line 17
    :cond_2
    return v2

    .line 18
    :cond_3
    return v0
.end method

.method private T()Z
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->I:J

    .line 3
    const-wide/high16 v2, -0x8000000000000000L

    .line 5
    cmp-long v0, v0, v2

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 14
    const/4 v0, 0x1

    .line 15
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 17
    array-length v3, v2

    .line 18
    if-ge v1, v3, :cond_3

    .line 20
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 22
    iget-object v4, v3, Landroidx/media3/exoplayer/source/j1$g;->c:[Z

    .line 24
    aget-boolean v4, v4, v1

    .line 26
    if-eqz v4, :cond_2

    .line 28
    iget-object v3, v3, Landroidx/media3/exoplayer/source/j1$g;->b:[Z

    .line 30
    aget-boolean v3, v3, v1

    .line 32
    if-nez v3, :cond_1

    .line 34
    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/j1;->B:Z

    .line 36
    if-nez v3, :cond_2

    .line 38
    :cond_1
    aget-object v2, v2, v1

    .line 40
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/p1;->N()Z

    .line 43
    move-result v2

    .line 44
    and-int/2addr v0, v2

    .line 45
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    return v0
.end method

.method private V()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method private X()V
    .locals 15

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/j1;->w2:Z

    .line 5
    if-nez v2, :cond_f

    .line 7
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 9
    if-nez v2, :cond_f

    .line 11
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/j1;->z:Z

    .line 13
    if-eqz v2, :cond_f

    .line 15
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 17
    if-nez v2, :cond_0

    .line 19
    goto/16 :goto_7

    .line 21
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 23
    array-length v3, v2

    .line 24
    move v4, v0

    .line 25
    :goto_0
    if-ge v4, v3, :cond_2

    .line 27
    aget-object v5, v2, v4

    .line 29
    invoke-virtual {v5}, Landroidx/media3/exoplayer/source/p1;->K()Landroidx/media3/common/m0;

    .line 32
    move-result-object v5

    .line 33
    if-nez v5, :cond_1

    .line 35
    goto/16 :goto_7

    .line 37
    :cond_1
    add-int/2addr v4, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->q:Landroidx/media3/common/util/p;

    .line 41
    invoke-virtual {v2}, Landroidx/media3/common/util/p;->e()Z

    .line 44
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 46
    array-length v2, v2

    .line 47
    const/4 v3, -0x1

    .line 48
    move v4, v0

    .line 49
    move v6, v4

    .line 50
    move v5, v3

    .line 51
    :goto_1
    if-ge v4, v2, :cond_4

    .line 53
    iget-object v7, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 55
    aget-object v7, v7, v4

    .line 57
    invoke-virtual {v7}, Landroidx/media3/exoplayer/source/p1;->K()Landroidx/media3/common/m0;

    .line 60
    move-result-object v7

    .line 61
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    iget-object v7, v7, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 66
    invoke-static {v7}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 69
    move-result v7

    .line 70
    invoke-static {v7}, Landroidx/media3/exoplayer/source/j1;->S(I)I

    .line 73
    move-result v8

    .line 74
    invoke-static {v5}, Landroidx/media3/exoplayer/source/j1;->S(I)I

    .line 77
    move-result v9

    .line 78
    if-le v8, v9, :cond_3

    .line 80
    move v6, v4

    .line 81
    move v5, v7

    .line 82
    :cond_3
    add-int/2addr v4, v1

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    new-array v4, v2, [Landroidx/media3/common/q4;

    .line 86
    new-array v5, v2, [Z

    .line 88
    move v7, v0

    .line 89
    :goto_2
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 94
    if-ge v7, v2, :cond_d

    .line 96
    iget-object v10, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 98
    aget-object v10, v10, v7

    .line 100
    invoke-virtual {v10}, Landroidx/media3/exoplayer/source/p1;->K()Landroidx/media3/common/m0;

    .line 103
    move-result-object v10

    .line 104
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    iget-object v11, v10, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 109
    invoke-static {v11}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 112
    move-result v12

    .line 113
    if-nez v12, :cond_6

    .line 115
    invoke-static {v11}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 118
    move-result v13

    .line 119
    if-eqz v13, :cond_5

    .line 121
    goto :goto_3

    .line 122
    :cond_5
    move v13, v0

    .line 123
    goto :goto_4

    .line 124
    :cond_6
    :goto_3
    move v13, v1

    .line 125
    :goto_4
    aput-boolean v13, v5, v7

    .line 127
    iget-boolean v14, p0, Landroidx/media3/exoplayer/source/j1;->B:Z

    .line 129
    or-int/2addr v13, v14

    .line 130
    iput-boolean v13, p0, Landroidx/media3/exoplayer/source/j1;->B:Z

    .line 132
    invoke-static {v11}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 135
    move-result v11

    .line 136
    iget-wide v13, p0, Landroidx/media3/exoplayer/source/j1;->n:J

    .line 138
    cmp-long v8, v13, v8

    .line 140
    if-eqz v8, :cond_7

    .line 142
    if-ne v2, v1, :cond_7

    .line 144
    if-eqz v11, :cond_7

    .line 146
    move v8, v1

    .line 147
    goto :goto_5

    .line 148
    :cond_7
    move v8, v0

    .line 149
    :goto_5
    iput-boolean v8, p0, Landroidx/media3/exoplayer/source/j1;->C:Z

    .line 151
    iget-object v8, p0, Landroidx/media3/exoplayer/source/j1;->v:Landroidx/media3/extractor/metadata/icy/b;

    .line 153
    if-eqz v8, :cond_b

    .line 155
    if-nez v12, :cond_8

    .line 157
    iget-object v9, p0, Landroidx/media3/exoplayer/source/j1;->y:[Landroidx/media3/exoplayer/source/j1$f;

    .line 159
    aget-object v9, v9, v7

    .line 161
    iget-boolean v9, v9, Landroidx/media3/exoplayer/source/j1$f;->b:Z

    .line 163
    if-eqz v9, :cond_a

    .line 165
    :cond_8
    iget-object v9, v10, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 167
    if-nez v9, :cond_9

    .line 169
    new-instance v9, Landroidx/media3/common/g1;

    .line 171
    new-array v11, v1, [Landroidx/media3/common/g1$a;

    .line 173
    aput-object v8, v11, v0

    .line 175
    invoke-direct {v9, v11}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 178
    goto :goto_6

    .line 179
    :cond_9
    new-array v11, v1, [Landroidx/media3/common/g1$a;

    .line 181
    aput-object v8, v11, v0

    .line 183
    invoke-virtual {v9, v11}, Landroidx/media3/common/g1;->a([Landroidx/media3/common/g1$a;)Landroidx/media3/common/g1;

    .line 186
    move-result-object v9

    .line 187
    :goto_6
    invoke-virtual {v10}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 190
    move-result-object v10

    .line 191
    invoke-virtual {v10, v9}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 194
    invoke-virtual {v10}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 197
    move-result-object v10

    .line 198
    :cond_a
    if-eqz v12, :cond_b

    .line 200
    iget v9, v10, Landroidx/media3/common/m0;->h:I

    .line 202
    if-ne v9, v3, :cond_b

    .line 204
    iget v9, v10, Landroidx/media3/common/m0;->i:I

    .line 206
    if-ne v9, v3, :cond_b

    .line 208
    iget v9, v8, Landroidx/media3/extractor/metadata/icy/b;->a:I

    .line 210
    if-eq v9, v3, :cond_b

    .line 212
    invoke-virtual {v10}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 215
    move-result-object v9

    .line 216
    iget v8, v8, Landroidx/media3/extractor/metadata/icy/b;->a:I

    .line 218
    invoke-virtual {v9, v8}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 221
    invoke-virtual {v9}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 224
    move-result-object v10

    .line 225
    :cond_b
    iget-object v8, p0, Landroidx/media3/exoplayer/source/j1;->c:Landroidx/media3/exoplayer/drm/r;

    .line 227
    invoke-interface {v8, v10}, Landroidx/media3/exoplayer/drm/r;->a(Landroidx/media3/common/m0;)I

    .line 230
    move-result v8

    .line 231
    invoke-virtual {v10, v8}, Landroidx/media3/common/m0;->c(I)Landroidx/media3/common/m0;

    .line 234
    move-result-object v8

    .line 235
    if-eq v7, v6, :cond_c

    .line 237
    invoke-virtual {v8}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 240
    move-result-object v8

    .line 241
    invoke-static {v6}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 244
    move-result-object v9

    .line 245
    invoke-virtual {v8, v9}, Landroidx/media3/common/m0$b;->w0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 248
    invoke-virtual {v8}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 251
    move-result-object v8

    .line 252
    :cond_c
    new-instance v9, Landroidx/media3/common/q4;

    .line 254
    invoke-static {v7}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 257
    move-result-object v10

    .line 258
    filled-new-array {v8}, [Landroidx/media3/common/m0;

    .line 261
    move-result-object v11

    .line 262
    invoke-direct {v9, v10, v11}, Landroidx/media3/common/q4;-><init>(Ljava/lang/String;[Landroidx/media3/common/m0;)V

    .line 265
    aput-object v9, v4, v7

    .line 267
    iget-boolean v9, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 269
    iget-boolean v8, v8, Landroidx/media3/common/m0;->v:Z

    .line 271
    or-int/2addr v8, v9

    .line 272
    iput-boolean v8, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 274
    iget-object v8, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 276
    aget-object v8, v8, v7

    .line 278
    iget-wide v9, p0, Landroidx/media3/exoplayer/source/j1;->I:J

    .line 280
    invoke-virtual {v8, v9, v10}, Landroidx/media3/exoplayer/source/p1;->f0(J)V

    .line 283
    add-int/2addr v7, v1

    .line 284
    goto/16 :goto_2

    .line 286
    :cond_d
    new-instance v0, Landroidx/media3/exoplayer/source/j1$g;

    .line 288
    new-instance v2, Landroidx/media3/exoplayer/source/f2;

    .line 290
    invoke-direct {v2, v4}, Landroidx/media3/exoplayer/source/f2;-><init>([Landroidx/media3/common/q4;)V

    .line 293
    invoke-direct {v0, v2, v5}, Landroidx/media3/exoplayer/source/j1$g;-><init>(Landroidx/media3/exoplayer/source/f2;[Z)V

    .line 296
    iput-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 298
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->C:Z

    .line 300
    if-eqz v0, :cond_e

    .line 302
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 304
    cmp-long v0, v2, v8

    .line 306
    if-nez v0, :cond_e

    .line 308
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->n:J

    .line 310
    iput-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 312
    new-instance v0, Landroidx/media3/exoplayer/source/j1$a;

    .line 314
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 316
    invoke-direct {v0, p0, v2}, Landroidx/media3/exoplayer/source/j1$a;-><init>(Landroidx/media3/exoplayer/source/j1;Landroidx/media3/extractor/s0;)V

    .line 319
    iput-object v0, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 321
    :cond_e
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->g:Landroidx/media3/exoplayer/source/j1$d;

    .line 323
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 325
    iget-object v4, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 327
    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/j1;->G:Z

    .line 329
    invoke-interface {v0, v2, v3, v4, v5}, Landroidx/media3/exoplayer/source/j1$d;->J(JLandroidx/media3/extractor/s0;Z)V

    .line 332
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 334
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->u:Landroidx/media3/exoplayer/source/r0$a;

    .line 336
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 339
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 342
    :cond_f
    :goto_7
    return-void
.end method

.method private Y(I)V
    .locals 10

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 6
    iget-object v1, v0, Landroidx/media3/exoplayer/source/j1$g;->d:[Z

    .line 8
    aget-boolean v2, v1, p1

    .line 10
    if-nez v2, :cond_0

    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/source/j1$g;->a:Landroidx/media3/exoplayer/source/f2;

    .line 14
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 17
    move-result-object v0

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v0, v2}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 22
    move-result-object v5

    .line 23
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 25
    iget-object v0, v5, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 27
    invoke-static {v0}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 30
    move-result v4

    .line 31
    const/4 v7, 0x0

    .line 32
    iget-wide v8, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 34
    const/4 v6, 0x0

    .line 35
    invoke-virtual/range {v3 .. v9}, Landroidx/media3/exoplayer/source/a1$a;->j(ILandroidx/media3/common/m0;ILjava/lang/Object;J)V

    .line 38
    const/4 v0, 0x1

    .line 39
    aput-boolean v0, v1, p1

    .line 41
    :cond_0
    return-void
.end method

.method private Z(I)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->p1:Z

    .line 6
    if-eqz v0, :cond_3

    .line 8
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->B:Z

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 14
    iget-object v0, v0, Landroidx/media3/exoplayer/source/j1$g;->b:[Z

    .line 16
    aget-boolean v0, v0, p1

    .line 18
    if-eqz v0, :cond_3

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 22
    aget-object p1, v0, p1

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/p1;->Q(Z)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const-wide/16 v1, 0x0

    .line 34
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 36
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->p1:Z

    .line 38
    const/4 p1, 0x1

    .line 39
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/j1;->M:Z

    .line 41
    iput-wide v1, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 43
    iput v0, p0, Landroidx/media3/exoplayer/source/j1;->Q1:I

    .line 45
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 47
    array-length v1, p1

    .line 48
    move v2, v0

    .line 49
    :goto_0
    if-ge v2, v1, :cond_2

    .line 51
    aget-object v3, p1, v2

    .line 53
    invoke-virtual {v3, v0}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->u:Landroidx/media3/exoplayer/source/r0$a;

    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 67
    :cond_3
    :goto_1
    return-void
.end method

.method private c0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->t:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/f1;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/f1;-><init>(Landroidx/media3/exoplayer/source/j1;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method private h0(Landroidx/media3/exoplayer/source/j1$f;)Landroidx/media3/extractor/a1;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->y:[Landroidx/media3/exoplayer/source/j1$f;

    .line 9
    aget-object v2, v2, v1

    .line 11
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/source/j1$f;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 19
    aget-object p1, p1, v1

    .line 21
    return-object p1

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->z:Z

    .line 27
    if-eqz v1, :cond_2

    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    const-string v1, "Extractor added new track (id="

    .line 33
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    iget p1, p1, Landroidx/media3/exoplayer/source/j1$f;->a:I

    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    const-string p1, ") after finishing tracks."

    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    const-string v0, "ProgressiveMediaPeriod"

    .line 52
    invoke-static {v0, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    new-instance p1, Landroidx/media3/extractor/o;

    .line 57
    invoke-direct {p1}, Landroidx/media3/extractor/o;-><init>()V

    .line 60
    return-object p1

    .line 61
    :cond_2
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->h:Landroidx/media3/exoplayer/upstream/b;

    .line 63
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->c:Landroidx/media3/exoplayer/drm/r;

    .line 65
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->f:Landroidx/media3/exoplayer/drm/q$a;

    .line 67
    invoke-static {v1, v2, v3}, Landroidx/media3/exoplayer/source/p1;->n(Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;)Landroidx/media3/exoplayer/source/p1;

    .line 70
    move-result-object v1

    .line 71
    new-instance v2, Landroidx/media3/exoplayer/source/j1$b;

    .line 73
    invoke-direct {v2, v1}, Landroidx/media3/exoplayer/source/j1$b;-><init>(Landroidx/media3/exoplayer/source/p1;)V

    .line 76
    invoke-virtual {v1, p0}, Landroidx/media3/exoplayer/source/p1;->j0(Landroidx/media3/exoplayer/source/p1$d;)V

    .line 79
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->y:[Landroidx/media3/exoplayer/source/j1$f;

    .line 81
    add-int/lit8 v4, v0, 0x1

    .line 83
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 86
    move-result-object v3

    .line 87
    check-cast v3, [Landroidx/media3/exoplayer/source/j1$f;

    .line 89
    aput-object p1, v3, v0

    .line 91
    iput-object v3, p0, Landroidx/media3/exoplayer/source/j1;->y:[Landroidx/media3/exoplayer/source/j1$f;

    .line 93
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 95
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 98
    move-result-object p1

    .line 99
    check-cast p1, [Landroidx/media3/exoplayer/source/p1;

    .line 101
    aput-object v1, p1, v0

    .line 103
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 105
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->w:[Landroidx/media3/exoplayer/source/j1$b;

    .line 107
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 110
    move-result-object p1

    .line 111
    check-cast p1, [Landroidx/media3/exoplayer/source/j1$b;

    .line 113
    aput-object v2, p1, v0

    .line 115
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->w:[Landroidx/media3/exoplayer/source/j1$b;

    .line 117
    return-object v2
.end method

.method private k0([ZJZ)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_5

    .line 8
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 10
    aget-object v3, v3, v2

    .line 12
    iget-object v4, p0, Landroidx/media3/exoplayer/source/j1;->w:[Landroidx/media3/exoplayer/source/j1$b;

    .line 14
    aget-object v4, v4, v2

    .line 16
    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/j1$b;->i()Z

    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_0

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_1

    .line 29
    if-eqz p4, :cond_1

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    iget-boolean v4, p0, Landroidx/media3/exoplayer/source/j1;->C:Z

    .line 34
    if-eqz v4, :cond_2

    .line 36
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/p1;->C()I

    .line 39
    move-result v4

    .line 40
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/source/p1;->d0(I)Z

    .line 43
    move-result v3

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    iget-boolean v4, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 47
    invoke-virtual {v3, p2, p3, v4}, Landroidx/media3/exoplayer/source/p1;->e0(JZ)Z

    .line 50
    move-result v3

    .line 51
    :goto_1
    if-nez v3, :cond_4

    .line 53
    aget-boolean v3, p1, v2

    .line 55
    if-nez v3, :cond_3

    .line 57
    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/j1;->B:Z

    .line 59
    if-nez v3, :cond_4

    .line 61
    :cond_3
    return v1

    .line 62
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_5
    const/4 p1, 0x1

    .line 66
    return p1
.end method

.method private l0(Landroidx/media3/extractor/s0;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->v:Landroidx/media3/extractor/metadata/icy/b;

    .line 3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    if-nez v0, :cond_0

    .line 10
    move-object v0, p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Landroidx/media3/extractor/s0$b;

    .line 14
    invoke-direct {v0, v1, v2}, Landroidx/media3/extractor/s0$b;-><init>(J)V

    .line 17
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 19
    invoke-interface {p1}, Landroidx/media3/extractor/s0;->k()J

    .line 22
    move-result-wide v3

    .line 23
    iput-wide v3, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 25
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->Y:Z

    .line 27
    const/4 v3, 0x1

    .line 28
    if-nez v0, :cond_1

    .line 30
    invoke-interface {p1}, Landroidx/media3/extractor/s0;->k()J

    .line 33
    move-result-wide v4

    .line 34
    cmp-long v0, v4, v1

    .line 36
    if-nez v0, :cond_1

    .line 38
    move v0, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    :goto_1
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->G:Z

    .line 43
    if-eqz v0, :cond_2

    .line 45
    const/4 v3, 0x7

    .line 46
    :cond_2
    iput v3, p0, Landroidx/media3/exoplayer/source/j1;->H:I

    .line 48
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 50
    if-eqz v1, :cond_3

    .line 52
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->g:Landroidx/media3/exoplayer/source/j1$d;

    .line 54
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 56
    invoke-interface {v1, v2, v3, p1, v0}, Landroidx/media3/exoplayer/source/j1$d;->J(JLandroidx/media3/extractor/s0;Z)V

    .line 59
    return-void

    .line 60
    :cond_3
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->X()V

    .line 63
    return-void
.end method

.method private n0()V
    .locals 10

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/j1$c;

    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->a:Landroid/net/Uri;

    .line 5
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->b:Landroidx/media3/datasource/o;

    .line 7
    iget-object v4, p0, Landroidx/media3/exoplayer/source/j1;->p:Landroidx/media3/exoplayer/source/e1;

    .line 9
    iget-object v6, p0, Landroidx/media3/exoplayer/source/j1;->q:Landroidx/media3/common/util/p;

    .line 11
    move-object v5, p0

    .line 12
    move-object v1, p0

    .line 13
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/source/j1$c;-><init>(Landroidx/media3/exoplayer/source/j1;Landroid/net/Uri;Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/source/e1;Landroidx/media3/extractor/u;Landroidx/media3/common/util/p;)V

    .line 16
    iget-boolean v2, v1, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 18
    if-eqz v2, :cond_3

    .line 20
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->V()Z

    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 27
    iget-wide v2, v1, Landroidx/media3/exoplayer/source/j1;->I:J

    .line 29
    const-wide/high16 v4, -0x8000000000000000L

    .line 31
    cmp-long v4, v2, v4

    .line 33
    if-eqz v4, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-wide v2, v1, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 38
    :goto_0
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    cmp-long v6, v2, v4

    .line 45
    if-eqz v6, :cond_1

    .line 47
    iget-wide v6, v1, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 49
    cmp-long v2, v6, v2

    .line 51
    if-lez v2, :cond_1

    .line 53
    const/4 v0, 0x1

    .line 54
    iput-boolean v0, v1, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 56
    iput-wide v4, v1, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 58
    return-void

    .line 59
    :cond_1
    iget-object v2, v1, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 61
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    iget-wide v6, v1, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 66
    invoke-interface {v2, v6, v7}, Landroidx/media3/extractor/s0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 69
    move-result-object v2

    .line 70
    iget-object v2, v2, Landroidx/media3/extractor/s0$a;->a:Landroidx/media3/extractor/t0;

    .line 72
    iget-wide v2, v2, Landroidx/media3/extractor/t0;->b:J

    .line 74
    iget-wide v6, v1, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 76
    invoke-static {v0, v2, v3, v6, v7}, Landroidx/media3/exoplayer/source/j1$c;->h(Landroidx/media3/exoplayer/source/j1$c;JJ)V

    .line 79
    iget-object v2, v1, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 81
    array-length v3, v2

    .line 82
    const/4 v6, 0x0

    .line 83
    :goto_1
    if-ge v6, v3, :cond_2

    .line 85
    aget-object v7, v2, v6

    .line 87
    iget-wide v8, v1, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 89
    invoke-virtual {v7, v8, v9}, Landroidx/media3/exoplayer/source/p1;->h0(J)V

    .line 92
    add-int/lit8 v6, v6, 0x1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    iput-wide v4, v1, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 97
    :cond_3
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->Q()I

    .line 100
    move-result v2

    .line 101
    iput v2, v1, Landroidx/media3/exoplayer/source/j1;->Q1:I

    .line 103
    iget-object v2, v1, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 105
    iget-object v3, v1, Landroidx/media3/exoplayer/source/j1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 107
    iget v4, v1, Landroidx/media3/exoplayer/source/j1;->H:I

    .line 109
    invoke-interface {v3, v4}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 112
    move-result v3

    .line 113
    invoke-virtual {v2, v0, p0, v3}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    .line 116
    return-void
.end method

.method private o0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->M:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->V()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public static synthetic y(Landroidx/media3/exoplayer/source/j1;Landroidx/media3/extractor/s0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/j1;->l0(Landroidx/media3/extractor/s0;)V

    .line 4
    return-void
.end method

.method public static synthetic z(Landroidx/media3/exoplayer/source/j1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->X()V

    .line 4
    return-void
.end method


# virtual methods
.method U()Landroidx/media3/extractor/a1;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/j1$f;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/source/j1$f;-><init>(IZ)V

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/j1;->h0(Landroidx/media3/exoplayer/source/j1$f;)Landroidx/media3/extractor/a1;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method W(I)Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->o0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 9
    aget-object p1, v0, p1

    .line 11
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 13
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/p1;->Q(Z)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->q:Landroidx/media3/common/util/p;

    .line 15
    invoke-virtual {v0}, Landroidx/media3/common/util/p;->f()Z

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

.method a0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/source/j1;->H:I

    .line 7
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/upstream/Loader;->a(I)V

    .line 14
    return-void
.end method

.method public b(II)Landroidx/media3/extractor/a1;
    .locals 1

    .prologue
    .line 1
    new-instance p2, Landroidx/media3/exoplayer/source/j1$f;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p2, p1, v0}, Landroidx/media3/exoplayer/source/j1$f;-><init>(IZ)V

    .line 7
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/j1;->h0(Landroidx/media3/exoplayer/source/j1$f;)Landroidx/media3/extractor/a1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method b0(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 3
    aget-object p1, v0, p1

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/p1;->S()V

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/j1;->a0()V

    .line 11
    return-void
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 9

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 6
    invoke-interface {v0}, Landroidx/media3/extractor/s0;->d()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    const-wide/16 p1, 0x0

    .line 14
    return-wide p1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 17
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/s0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 20
    move-result-object v0

    .line 21
    iget-object v1, v0, Landroidx/media3/extractor/s0$a;->a:Landroidx/media3/extractor/t0;

    .line 23
    iget-wide v5, v1, Landroidx/media3/extractor/t0;->a:J

    .line 25
    iget-object v0, v0, Landroidx/media3/extractor/s0$a;->b:Landroidx/media3/extractor/t0;

    .line 27
    iget-wide v7, v0, Landroidx/media3/extractor/t0;->a:J

    .line 29
    move-wide v3, p1

    .line 30
    move-object v2, p3

    .line 31
    invoke-virtual/range {v2 .. v8}, Landroidx/media3/exoplayer/o5;->a(JJJ)J

    .line 34
    move-result-wide p1

    .line 35
    return-wide p1
.end method

.method public d()J
    .locals 11

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 6
    const-wide/high16 v1, -0x8000000000000000L

    .line 8
    if-nez v0, :cond_7

    .line 10
    iget v0, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 12
    if-nez v0, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->V()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 23
    return-wide v0

    .line 24
    :cond_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->B:Z

    .line 26
    const/4 v3, 0x0

    .line 27
    const-wide v4, 0x7fffffffffffffffL

    .line 32
    if-eqz v0, :cond_3

    .line 34
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 36
    array-length v0, v0

    .line 37
    move v6, v3

    .line 38
    move-wide v7, v4

    .line 39
    :goto_0
    if-ge v6, v0, :cond_4

    .line 41
    iget-object v9, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 43
    iget-object v10, v9, Landroidx/media3/exoplayer/source/j1$g;->b:[Z

    .line 45
    aget-boolean v10, v10, v6

    .line 47
    if-eqz v10, :cond_2

    .line 49
    iget-object v9, v9, Landroidx/media3/exoplayer/source/j1$g;->c:[Z

    .line 51
    aget-boolean v9, v9, v6

    .line 53
    if-eqz v9, :cond_2

    .line 55
    iget-object v9, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 57
    aget-object v9, v9, v6

    .line 59
    invoke-virtual {v9}, Landroidx/media3/exoplayer/source/p1;->P()Z

    .line 62
    move-result v9

    .line 63
    if-nez v9, :cond_2

    .line 65
    iget-object v9, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 67
    aget-object v9, v9, v6

    .line 69
    invoke-virtual {v9}, Landroidx/media3/exoplayer/source/p1;->E()J

    .line 72
    move-result-wide v9

    .line 73
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->min(JJ)J

    .line 76
    move-result-wide v7

    .line 77
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move-wide v7, v4

    .line 81
    :cond_4
    cmp-long v0, v7, v4

    .line 83
    if-nez v0, :cond_5

    .line 85
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/source/j1;->R(Z)J

    .line 88
    move-result-wide v7

    .line 89
    :cond_5
    cmp-long v0, v7, v1

    .line 91
    if-nez v0, :cond_6

    .line 93
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 95
    return-wide v0

    .line 96
    :cond_6
    return-wide v7

    .line 97
    :cond_7
    :goto_1
    return-wide v1
.end method

.method public d0(Landroidx/media3/exoplayer/source/j1$c;JJZ)V
    .locals 13

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->d(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/k1;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 10
    move-result-wide v2

    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->f(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/v;

    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->u()J

    .line 26
    move-result-wide v11

    .line 27
    move-wide v7, p2

    .line 28
    move-wide/from16 v9, p4

    .line 30
    invoke-direct/range {v1 .. v12}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 35
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    move-object v2, v1

    .line 42
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 44
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->g(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 47
    move-result-wide v8

    .line 48
    iget-wide v10, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    const/4 v3, 0x1

    .line 53
    const/4 v4, -0x1

    .line 54
    const/4 v5, 0x0

    .line 55
    invoke-virtual/range {v1 .. v11}, Landroidx/media3/exoplayer/source/a1$a;->m(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 58
    if-nez p6, :cond_1

    .line 60
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 62
    array-length v0, p1

    .line 63
    const/4 v1, 0x0

    .line 64
    move v2, v1

    .line 65
    :goto_0
    if-ge v2, v0, :cond_0

    .line 67
    aget-object v3, p1, v2

    .line 69
    invoke-virtual {v3, v1}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 72
    add-int/lit8 v2, v2, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    iget p1, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 77
    if-lez p1, :cond_1

    .line 79
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->u:Landroidx/media3/exoplayer/source/r0$a;

    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 87
    :cond_1
    return-void
.end method

.method public e(J)V
    .locals 0

    .prologue
    .line 1
    iget p1, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 3
    if-lez p1, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->V()Z

    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 11
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->T()Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 20
    :cond_0
    return-void
.end method

.method public e0(Landroidx/media3/exoplayer/source/j1$c;JJ)V
    .locals 14

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    const/4 v1, 0x1

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/source/j1;->R(Z)J

    .line 20
    move-result-wide v2

    .line 21
    const-wide/high16 v4, -0x8000000000000000L

    .line 23
    cmp-long v0, v2, v4

    .line 25
    if-nez v0, :cond_0

    .line 27
    const-wide/16 v2, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-wide/16 v4, 0x2710

    .line 32
    add-long/2addr v2, v4

    .line 33
    :goto_0
    iput-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->g:Landroidx/media3/exoplayer/source/j1$d;

    .line 37
    iget-object v4, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 39
    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/j1;->G:Z

    .line 41
    invoke-interface {v0, v2, v3, v4, v5}, Landroidx/media3/exoplayer/source/j1$d;->J(JLandroidx/media3/extractor/s0;Z)V

    .line 44
    :cond_1
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->d(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/k1;

    .line 47
    move-result-object v0

    .line 48
    new-instance v2, Landroidx/media3/exoplayer/source/c0;

    .line 50
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 53
    move-result-wide v3

    .line 54
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->f(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/v;

    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 65
    move-result-object v7

    .line 66
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->u()J

    .line 69
    move-result-wide v12

    .line 70
    move-wide/from16 v8, p2

    .line 72
    move-wide/from16 v10, p4

    .line 74
    invoke-direct/range {v2 .. v13}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 77
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 79
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 82
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    move-object v3, v2

    .line 86
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 88
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1$c;->g(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 91
    move-result-wide v9

    .line 92
    iget-wide v11, p0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 94
    const/4 v7, 0x0

    .line 95
    const/4 v8, 0x0

    .line 96
    const/4 v4, 0x1

    .line 97
    const/4 v5, -0x1

    .line 98
    const/4 v6, 0x0

    .line 99
    invoke-virtual/range {v2 .. v12}, Landroidx/media3/exoplayer/source/a1$a;->p(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 102
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 104
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->u:Landroidx/media3/exoplayer/source/r0$a;

    .line 106
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r1$a;->m(Landroidx/media3/exoplayer/source/r1;)V

    .line 112
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 3
    if-nez p1, :cond_3

    .line 5
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 7
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_3

    .line 13
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/j1;->p1:Z

    .line 15
    if-nez p1, :cond_3

    .line 17
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 19
    if-nez p1, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->m:Landroidx/media3/common/m0;

    .line 23
    if-eqz p1, :cond_1

    .line 25
    :cond_0
    iget p1, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 27
    if-nez p1, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->q:Landroidx/media3/common/util/p;

    .line 32
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z

    .line 35
    move-result p1

    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 38
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 44
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->n0()V

    .line 47
    const/4 p1, 0x1

    .line 48
    :cond_2
    return p1

    .line 49
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 50
    return p1
.end method

.method public f0(Landroidx/media3/exoplayer/source/j1$c;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->d(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/k1;

    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Landroidx/media3/exoplayer/source/c0;

    .line 9
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 12
    move-result-wide v3

    .line 13
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->f(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/v;

    .line 16
    move-result-object v5

    .line 17
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 20
    move-result-object v6

    .line 21
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 24
    move-result-object v7

    .line 25
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->u()J

    .line 28
    move-result-wide v12

    .line 29
    move-wide/from16 v8, p2

    .line 31
    move-wide/from16 v10, p4

    .line 33
    invoke-direct/range {v2 .. v13}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 36
    new-instance v3, Landroidx/media3/exoplayer/source/g0;

    .line 38
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->g(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 41
    move-result-wide v4

    .line 42
    invoke-static {v4, v5}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 45
    move-result-wide v9

    .line 46
    iget-wide v4, v0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 48
    invoke-static {v4, v5}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 51
    move-result-wide v11

    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    const/4 v4, 0x1

    .line 55
    const/4 v5, -0x1

    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-direct/range {v3 .. v12}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 60
    iget-object v1, v0, Landroidx/media3/exoplayer/source/j1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 62
    new-instance v4, Landroidx/media3/exoplayer/upstream/m$d;

    .line 64
    move-object/from16 v13, p6

    .line 66
    move/from16 v5, p7

    .line 68
    invoke-direct {v4, v2, v3, v13, v5}, Landroidx/media3/exoplayer/upstream/m$d;-><init>(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;I)V

    .line 71
    invoke-interface {v1, v4}, Landroidx/media3/exoplayer/upstream/m;->c(Landroidx/media3/exoplayer/upstream/m$d;)J

    .line 74
    move-result-wide v3

    .line 75
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 80
    cmp-long v1, v3, v5

    .line 82
    if-nez v1, :cond_0

    .line 84
    sget-object v1, Landroidx/media3/exoplayer/upstream/Loader;->l:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 86
    move-object/from16 v15, p1

    .line 88
    goto :goto_2

    .line 89
    :cond_0
    invoke-direct {v0}, Landroidx/media3/exoplayer/source/j1;->Q()I

    .line 92
    move-result v1

    .line 93
    iget v5, v0, Landroidx/media3/exoplayer/source/j1;->Q1:I

    .line 95
    if-le v1, v5, :cond_1

    .line 97
    const/4 v5, 0x1

    .line 98
    :goto_0
    move-object/from16 v15, p1

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    const/4 v5, 0x0

    .line 102
    goto :goto_0

    .line 103
    :goto_1
    invoke-direct {v0, v15, v1}, Landroidx/media3/exoplayer/source/j1;->O(Landroidx/media3/exoplayer/source/j1$c;I)Z

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_2

    .line 109
    invoke-static {v5, v3, v4}, Landroidx/media3/exoplayer/upstream/Loader;->i(ZJ)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 112
    move-result-object v1

    .line 113
    goto :goto_2

    .line 114
    :cond_2
    sget-object v1, Landroidx/media3/exoplayer/upstream/Loader;->k:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 116
    :goto_2
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/Loader$c;->c()Z

    .line 119
    move-result v16

    .line 120
    xor-int/lit8 v14, v16, 0x1

    .line 122
    move-object v3, v2

    .line 123
    iget-object v2, v0, Landroidx/media3/exoplayer/source/j1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 125
    invoke-static {v15}, Landroidx/media3/exoplayer/source/j1$c;->g(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 128
    move-result-wide v9

    .line 129
    iget-wide v11, v0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 131
    const/4 v7, 0x0

    .line 132
    const/4 v8, 0x0

    .line 133
    const/4 v4, 0x1

    .line 134
    const/4 v5, -0x1

    .line 135
    const/4 v6, 0x0

    .line 136
    invoke-virtual/range {v2 .. v14}, Landroidx/media3/exoplayer/source/a1$a;->r(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 139
    if-nez v16, :cond_3

    .line 141
    iget-object v2, v0, Landroidx/media3/exoplayer/source/j1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 143
    invoke-static {v15}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 146
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    :cond_3
    return-object v1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/j1;->d()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public g0(Landroidx/media3/exoplayer/source/j1$c;JJI)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->d(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/k1;

    .line 6
    move-result-object v1

    .line 7
    if-nez p6, :cond_0

    .line 9
    new-instance v2, Landroidx/media3/exoplayer/source/c0;

    .line 11
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 14
    move-result-wide v3

    .line 15
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->f(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/v;

    .line 18
    move-result-object v5

    .line 19
    move-wide/from16 v6, p2

    .line 21
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;J)V

    .line 24
    move-object v5, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Landroidx/media3/exoplayer/source/c0;

    .line 28
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->e(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 31
    move-result-wide v4

    .line 32
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->f(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/v;

    .line 35
    move-result-object v6

    .line 36
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 39
    move-result-object v7

    .line 40
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 43
    move-result-object v8

    .line 44
    invoke-virtual {v1}, Landroidx/media3/datasource/k1;->u()J

    .line 47
    move-result-wide v13

    .line 48
    move-wide/from16 v9, p2

    .line 50
    move-wide/from16 v11, p4

    .line 52
    invoke-direct/range {v3 .. v14}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 55
    move-object v5, v3

    .line 56
    :goto_0
    iget-object v4, v0, Landroidx/media3/exoplayer/source/j1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 58
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/j1$c;->g(Landroidx/media3/exoplayer/source/j1$c;)J

    .line 61
    move-result-wide v11

    .line 62
    iget-wide v13, v0, Landroidx/media3/exoplayer/source/j1;->F:J

    .line 64
    const/4 v6, 0x1

    .line 65
    const/4 v7, -0x1

    .line 66
    const/4 v8, 0x0

    .line 67
    const/4 v9, 0x0

    .line 68
    const/4 v10, 0x0

    .line 69
    move/from16 v15, p6

    .line 71
    invoke-virtual/range {v4 .. v15}, Landroidx/media3/exoplayer/source/a1$a;->x(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJI)V

    .line 74
    return-void
.end method

.method public bridge synthetic h(Landroidx/media3/exoplayer/upstream/Loader$e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/j1$c;

    .line 3
    invoke-virtual/range {p0 .. p7}, Landroidx/media3/exoplayer/source/j1;->f0(Landroidx/media3/exoplayer/source/j1$c;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method i0(ILandroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->o0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x3

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/j1;->Y(I)V

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 14
    aget-object v0, v0, p1

    .line 16
    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 18
    invoke-virtual {v0, p2, p3, p4, v2}, Landroidx/media3/exoplayer/source/p1;->X(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    .line 21
    move-result p2

    .line 22
    if-ne p2, v1, :cond_1

    .line 24
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/j1;->Z(I)V

    .line 27
    :cond_1
    return p2
.end method

.method public j(J)J
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 6
    iget-object v0, v0, Landroidx/media3/exoplayer/source/j1$g;->b:[Z

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->E:Landroidx/media3/extractor/s0;

    .line 10
    invoke-interface {v1}, Landroidx/media3/extractor/s0;->d()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/16 p1, 0x0

    .line 19
    :goto_0
    const/4 v1, 0x0

    .line 20
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->M:Z

    .line 22
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 24
    cmp-long v2, v2, p1

    .line 26
    if-nez v2, :cond_1

    .line 28
    const/4 v2, 0x1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v2, v1

    .line 31
    :goto_1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 33
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->V()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 39
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 41
    return-wide p1

    .line 42
    :cond_2
    iget v3, p0, Landroidx/media3/exoplayer/source/j1;->H:I

    .line 44
    const/4 v4, 0x7

    .line 45
    if-eq v3, v4, :cond_4

    .line 47
    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 49
    if-nez v3, :cond_3

    .line 51
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 53
    invoke-virtual {v3}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_4

    .line 59
    :cond_3
    invoke-direct {p0, v0, p1, p2, v2}, Landroidx/media3/exoplayer/source/j1;->k0([ZJZ)Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4

    .line 65
    goto :goto_4

    .line 66
    :cond_4
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->p1:Z

    .line 68
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 70
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 72
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 74
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 76
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_6

    .line 82
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 84
    array-length v2, v0

    .line 85
    :goto_2
    if-ge v1, v2, :cond_5

    .line 87
    aget-object v3, v0, v1

    .line 89
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/p1;->u()V

    .line 92
    add-int/lit8 v1, v1, 0x1

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 97
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->g()V

    .line 100
    return-wide p1

    .line 101
    :cond_6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 103
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->h()V

    .line 106
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 108
    array-length v2, v0

    .line 109
    move v3, v1

    .line 110
    :goto_3
    if-ge v3, v2, :cond_7

    .line 112
    aget-object v4, v0, v3

    .line 114
    invoke-virtual {v4, v1}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 117
    add-int/lit8 v3, v3, 0x1

    .line 119
    goto :goto_3

    .line 120
    :cond_7
    :goto_4
    return-wide p1
.end method

.method public j0()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    aget-object v3, v0, v2

    .line 13
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/p1;->W()V

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 21
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->t:Landroid/os/Handler;

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 30
    iput-object v1, p0, Landroidx/media3/exoplayer/source/j1;->u:Landroidx/media3/exoplayer/source/r0$a;

    .line 32
    const/4 v0, 0x1

    .line 33
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->w2:Z

    .line 35
    return-void
.end method

.method public k()J
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 8
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 10
    return-wide v0

    .line 11
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->M:Z

    .line 13
    if-eqz v0, :cond_2

    .line 15
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 17
    if-nez v0, :cond_1

    .line 19
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->Q()I

    .line 22
    move-result v0

    .line 23
    iget v2, p0, Landroidx/media3/exoplayer/source/j1;->Q1:I

    .line 25
    if-le v0, v2, :cond_2

    .line 27
    :cond_1
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->M:Z

    .line 29
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1;->Z:J

    .line 31
    return-wide v0

    .line 32
    :cond_2
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    return-wide v0
.end method

.method public l(J)J
    .locals 4

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1;->I:J

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    aget-object v3, v0, v2

    .line 11
    invoke-virtual {v3, p1, p2}, Landroidx/media3/exoplayer/source/p1;->f0(J)V

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-wide p1
.end method

.method public m()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/p1;->Y()V

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->p:Landroidx/media3/exoplayer/source/e1;

    .line 17
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/e1;->release()V

    .line 20
    return-void
.end method

.method m0(IJ)I
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->o0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/j1;->Y(I)V

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 14
    aget-object v0, v0, p1

    .line 16
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 18
    invoke-virtual {v0, p2, p3, v1}, Landroidx/media3/exoplayer/source/p1;->J(JZ)I

    .line 21
    move-result p2

    .line 22
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/p1;->k0(I)V

    .line 25
    if-nez p2, :cond_1

    .line 27
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/j1;->Z(I)V

    .line 30
    :cond_1
    return p2
.end method

.method public bridge synthetic n(Landroidx/media3/exoplayer/upstream/Loader$e;JJI)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/j1$c;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/j1;->g0(Landroidx/media3/exoplayer/source/j1$c;JJI)V

    .line 6
    return-void
.end method

.method public o()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->z:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->t:Landroid/os/Handler;

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->r:Ljava/lang/Runnable;

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method public p()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 6
    iget-object v0, v0, Landroidx/media3/exoplayer/source/j1$g;->a:Landroidx/media3/exoplayer/source/f2;

    .line 8
    return-object v0
.end method

.method public bridge synthetic q(Landroidx/media3/exoplayer/upstream/Loader$e;JJZ)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/j1$c;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/j1;->d0(Landroidx/media3/exoplayer/source/j1$c;JJZ)V

    .line 6
    return-void
.end method

.method public r(Landroidx/media3/common/m0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->t:Landroid/os/Handler;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->r:Ljava/lang/Runnable;

    .line 5
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 8
    return-void
.end method

.method public s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 6
    iget-object v1, v0, Landroidx/media3/exoplayer/source/j1$g;->a:Landroidx/media3/exoplayer/source/f2;

    .line 8
    iget-object v0, v0, Landroidx/media3/exoplayer/source/j1$g;->c:[Z

    .line 10
    iget v2, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    array-length v5, p1

    .line 15
    const/4 v6, 0x1

    .line 16
    if-ge v4, v5, :cond_2

    .line 18
    aget-object v5, p3, v4

    .line 20
    if-eqz v5, :cond_1

    .line 22
    aget-object v7, p1, v4

    .line 24
    if-eqz v7, :cond_0

    .line 26
    aget-boolean v7, p2, v4

    .line 28
    if-nez v7, :cond_1

    .line 30
    :cond_0
    check-cast v5, Landroidx/media3/exoplayer/source/j1$e;

    .line 32
    invoke-static {v5}, Landroidx/media3/exoplayer/source/j1$e;->a(Landroidx/media3/exoplayer/source/j1$e;)I

    .line 35
    move-result v5

    .line 36
    aget-boolean v7, v0, v5

    .line 38
    invoke-static {v7}, Lcom/google/common/base/j0;->g0(Z)V

    .line 41
    iget v7, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 43
    sub-int/2addr v7, v6

    .line 44
    iput v7, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 46
    aput-boolean v3, v0, v5

    .line 48
    const/4 v5, 0x0

    .line 49
    aput-object v5, p3, v4

    .line 51
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/j1;->L:Z

    .line 56
    if-eqz p2, :cond_4

    .line 58
    if-nez v2, :cond_3

    .line 60
    :goto_1
    move p2, v6

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move p2, v3

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    const-wide/16 v4, 0x0

    .line 66
    cmp-long p2, p5, v4

    .line 68
    if-eqz p2, :cond_3

    .line 70
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/j1;->C:Z

    .line 72
    if-nez p2, :cond_3

    .line 74
    goto :goto_1

    .line 75
    :goto_2
    move v2, v3

    .line 76
    :goto_3
    array-length v4, p1

    .line 77
    if-ge v2, v4, :cond_a

    .line 79
    aget-object v4, p3, v2

    .line 81
    if-nez v4, :cond_9

    .line 83
    aget-object v4, p1, v2

    .line 85
    if-eqz v4, :cond_9

    .line 87
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 90
    move-result v5

    .line 91
    if-ne v5, v6, :cond_5

    .line 93
    move v5, v6

    .line 94
    goto :goto_4

    .line 95
    :cond_5
    move v5, v3

    .line 96
    :goto_4
    invoke-static {v5}, Lcom/google/common/base/j0;->g0(Z)V

    .line 99
    invoke-interface {v4, v3}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 102
    move-result v5

    .line 103
    if-nez v5, :cond_6

    .line 105
    move v5, v6

    .line 106
    goto :goto_5

    .line 107
    :cond_6
    move v5, v3

    .line 108
    :goto_5
    invoke-static {v5}, Lcom/google/common/base/j0;->g0(Z)V

    .line 111
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {v1, v5}, Landroidx/media3/exoplayer/source/f2;->e(Landroidx/media3/common/q4;)I

    .line 118
    move-result v5

    .line 119
    aget-boolean v7, v0, v5

    .line 121
    xor-int/2addr v7, v6

    .line 122
    invoke-static {v7}, Lcom/google/common/base/j0;->g0(Z)V

    .line 125
    iget v7, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 127
    add-int/2addr v7, v6

    .line 128
    iput v7, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 130
    aput-boolean v6, v0, v5

    .line 132
    iget-boolean v7, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 134
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 137
    move-result-object v4

    .line 138
    iget-boolean v4, v4, Landroidx/media3/common/m0;->v:Z

    .line 140
    or-int/2addr v4, v7

    .line 141
    iput-boolean v4, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 143
    new-instance v4, Landroidx/media3/exoplayer/source/j1$e;

    .line 145
    invoke-direct {v4, p0, v5}, Landroidx/media3/exoplayer/source/j1$e;-><init>(Landroidx/media3/exoplayer/source/j1;I)V

    .line 148
    aput-object v4, p3, v2

    .line 150
    aput-boolean v6, p4, v2

    .line 152
    iget-boolean v4, p0, Landroidx/media3/exoplayer/source/j1;->k:Z

    .line 154
    if-eqz v4, :cond_7

    .line 156
    iget-boolean v4, p0, Landroidx/media3/exoplayer/source/j1;->L:Z

    .line 158
    or-int/2addr p2, v4

    .line 159
    goto :goto_6

    .line 160
    :cond_7
    if-nez p2, :cond_9

    .line 162
    iget-object p2, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 164
    aget-object p2, p2, v5

    .line 166
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/p1;->H()I

    .line 169
    move-result v4

    .line 170
    if-eqz v4, :cond_8

    .line 172
    invoke-virtual {p2, p5, p6, v6}, Landroidx/media3/exoplayer/source/p1;->e0(JZ)Z

    .line 175
    move-result p2

    .line 176
    if-nez p2, :cond_8

    .line 178
    move p2, v6

    .line 179
    goto :goto_6

    .line 180
    :cond_8
    move p2, v3

    .line 181
    :cond_9
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 183
    goto :goto_3

    .line 184
    :cond_a
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/j1;->k:Z

    .line 186
    if-eqz p1, :cond_b

    .line 188
    move p1, v3

    .line 189
    :goto_7
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->w:[Landroidx/media3/exoplayer/source/j1$b;

    .line 191
    array-length v2, v1

    .line 192
    if-ge p1, v2, :cond_b

    .line 194
    aget-object v1, v1, p1

    .line 196
    aget-boolean v2, v0, p1

    .line 198
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/j1$b;->j(Z)V

    .line 201
    add-int/lit8 p1, p1, 0x1

    .line 203
    goto :goto_7

    .line 204
    :cond_b
    iget p1, p0, Landroidx/media3/exoplayer/source/j1;->X:I

    .line 206
    if-nez p1, :cond_e

    .line 208
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/j1;->p1:Z

    .line 210
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/j1;->M:Z

    .line 212
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/j1;->Q:Z

    .line 214
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 216
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_d

    .line 222
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 224
    array-length p2, p1

    .line 225
    :goto_8
    if-ge v3, p2, :cond_c

    .line 227
    aget-object p3, p1, v3

    .line 229
    invoke-virtual {p3}, Landroidx/media3/exoplayer/source/p1;->u()V

    .line 232
    add-int/lit8 v3, v3, 0x1

    .line 234
    goto :goto_8

    .line 235
    :cond_c
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->o:Landroidx/media3/exoplayer/upstream/Loader;

    .line 237
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->g()V

    .line 240
    goto :goto_b

    .line 241
    :cond_d
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 243
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 245
    array-length p2, p1

    .line 246
    move p3, v3

    .line 247
    :goto_9
    if-ge p3, p2, :cond_10

    .line 249
    aget-object p4, p1, p3

    .line 251
    invoke-virtual {p4, v3}, Landroidx/media3/exoplayer/source/p1;->b0(Z)V

    .line 254
    add-int/lit8 p3, p3, 0x1

    .line 256
    goto :goto_9

    .line 257
    :cond_e
    if-eqz p2, :cond_10

    .line 259
    invoke-virtual {p0, p5, p6}, Landroidx/media3/exoplayer/source/j1;->j(J)J

    .line 262
    move-result-wide p5

    .line 263
    :goto_a
    array-length p1, p3

    .line 264
    if-ge v3, p1, :cond_10

    .line 266
    aget-object p1, p3, v3

    .line 268
    if-eqz p1, :cond_f

    .line 270
    aput-boolean v6, p4, v3

    .line 272
    :cond_f
    add-int/lit8 v3, v3, 0x1

    .line 274
    goto :goto_a

    .line 275
    :cond_10
    :goto_b
    iput-boolean v6, p0, Landroidx/media3/exoplayer/source/j1;->L:Z

    .line 277
    return-wide p5
.end method

.method public t(Landroidx/media3/extractor/s0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->t:Landroid/os/Handler;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/i1;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/i1;-><init>(Landroidx/media3/exoplayer/source/j1;Landroidx/media3/extractor/s0;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method public u()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/j1;->a0()V

    .line 4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->p2:Z

    .line 6
    if-eqz v0, :cond_1

    .line 8
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->A:Z

    .line 10
    if-eqz v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "Loading finished before preparation is complete."

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 19
    move-result-object v0

    .line 20
    throw v0

    .line 21
    :cond_1
    :goto_0
    return-void
.end method

.method public v(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1;->u:Landroidx/media3/exoplayer/source/r0$a;

    .line 5
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->m:Landroidx/media3/common/m0;

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget p1, p0, Landroidx/media3/exoplayer/source/j1;->l:I

    .line 11
    const/4 v2, 0x3

    .line 12
    invoke-virtual {p0, p1, v2}, Landroidx/media3/exoplayer/source/j1;->b(II)Landroidx/media3/extractor/a1;

    .line 15
    move-result-object p1

    .line 16
    iget-object v2, p0, Landroidx/media3/exoplayer/source/j1;->m:Landroidx/media3/common/m0;

    .line 18
    invoke-interface {p1, v2}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 21
    new-instance p1, Landroidx/media3/extractor/n0;

    .line 23
    const-wide/16 v2, 0x0

    .line 25
    new-array v4, v1, [J

    .line 27
    aput-wide v2, v4, v0

    .line 29
    new-array v1, v1, [J

    .line 31
    aput-wide v2, v1, v0

    .line 33
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 38
    invoke-direct {p1, v4, v1, v2, v3}, Landroidx/media3/extractor/n0;-><init>([J[JJ)V

    .line 41
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/j1;->l0(Landroidx/media3/extractor/s0;)V

    .line 44
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/j1;->o()V

    .line 47
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/j1;->p0:J

    .line 49
    return-void

    .line 50
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1;->q:Landroidx/media3/common/util/p;

    .line 52
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z

    .line 55
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->n0()V

    .line 58
    return-void
.end method

.method public bridge synthetic w(Landroidx/media3/exoplayer/upstream/Loader$e;JJ)V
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
    check-cast p1, Landroidx/media3/exoplayer/source/j1$c;

    .line 3
    invoke-virtual/range {p0 .. p5}, Landroidx/media3/exoplayer/source/j1;->e0(Landroidx/media3/exoplayer/source/j1$c;JJ)V

    .line 6
    return-void
.end method

.method public x(JZ)V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1;->C:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->N()V

    .line 9
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/j1;->V()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1;->D:Landroidx/media3/exoplayer/source/j1$g;

    .line 18
    iget-object v0, v0, Landroidx/media3/exoplayer/source/j1$g;->c:[Z

    .line 20
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 22
    array-length v1, v1

    .line 23
    const/4 v2, 0x0

    .line 24
    :goto_0
    if-ge v2, v1, :cond_2

    .line 26
    iget-object v3, p0, Landroidx/media3/exoplayer/source/j1;->x:[Landroidx/media3/exoplayer/source/p1;

    .line 28
    aget-object v3, v3, v2

    .line 30
    aget-boolean v4, v0, v2

    .line 32
    invoke-virtual {v3, p1, p2, p3, v4}, Landroidx/media3/exoplayer/source/p1;->t(JZZ)V

    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    return-void
.end method
