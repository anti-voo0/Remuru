.class public final Landroidx/media3/exoplayer/dash/DashMediaSource;
.super Landroidx/media3/exoplayer/source/a;
.source "DashMediaSource.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/dash/DashMediaSource$c;,
        Landroidx/media3/exoplayer/dash/DashMediaSource$e;,
        Landroidx/media3/exoplayer/dash/DashMediaSource$f;,
        Landroidx/media3/exoplayer/dash/DashMediaSource$d;,
        Landroidx/media3/exoplayer/dash/DashMediaSource$h;,
        Landroidx/media3/exoplayer/dash/DashMediaSource$g;,
        Landroidx/media3/exoplayer/dash/DashMediaSource$b;,
        Landroidx/media3/exoplayer/dash/DashMediaSource$Factory;
    }
.end annotation


# static fields
.field public static final p2:J = 0x7530L

.field public static final w2:Ljava/lang/String;

.field public static final x2:J = 0x4c4b40L

.field private static final y2:J = 0x4c4b40L

.field private static final z2:Ljava/lang/String;


# instance fields
.field private final A:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;"
        }
    .end annotation
.end field

.field private B:Landroidx/media3/datasource/o;

.field private C:Landroidx/media3/exoplayer/upstream/Loader;

.field private D:Landroidx/media3/datasource/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:Ljava/io/IOException;

.field private F:Landroid/os/Handler;

.field private G:Landroid/net/Uri;

.field private H:Landroid/net/Uri;

.field private I:Landroidx/media3/exoplayer/dash/manifest/c;

.field private L:Z

.field private M:J

.field private Q:J

.field private Q1:Landroidx/media3/common/z0$g;
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation
.end field

.field private X:J

.field private Y:I

.field private Z:J

.field private final h:Z

.field private final i:Landroidx/media3/datasource/o$a;

.field private final j:Landroidx/media3/exoplayer/dash/c$a;

.field private final k:Landroidx/media3/exoplayer/source/h;

.field private final l:Landroidx/media3/exoplayer/upstream/f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final m:Landroidx/media3/exoplayer/drm/r;

.field private final n:Landroidx/media3/exoplayer/upstream/m;

.field private final o:Landroidx/media3/exoplayer/dash/b;

.field private final p:J

.field private p0:I

.field private p1:Landroidx/media3/common/z0;
    .annotation build Landroidx/annotation/b0;
        value = "this"
    .end annotation
.end field

.field private final q:J

.field private final r:Landroidx/media3/exoplayer/source/a1$a;

.field private final s:Landroidx/media3/exoplayer/upstream/p$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "+",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            ">;"
        }
    .end annotation
.end field

.field private final t:Landroidx/media3/exoplayer/dash/DashMediaSource$e;

.field private final u:Ljava/lang/Object;

.field private final v:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/exoplayer/dash/e;",
            ">;"
        }
    .end annotation
.end field

.field private final w:Ljava/lang/Runnable;

.field private final x:Ljava/lang/Runnable;

.field private final y:Landroidx/media3/exoplayer/dash/m$b;

.field private final z:Landroidx/media3/exoplayer/upstream/o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "DashMediaSource"

    sput-object v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->z2:Ljava/lang/String;

    const-string v0, "DashMediaSource"

    sput-object v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->w2:Ljava/lang/String;

    .line 1
    const-string v0, "media3.exoplayer.dash"

    .line 3
    invoke-static {v0}, Landroidx/media3/common/e1;->a(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/exoplayer/dash/c$a;Landroidx/media3/exoplayer/source/h;Landroidx/media3/exoplayer/upstream/f;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/upstream/m;JJLcom/google/common/base/s0;)V
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/dash/manifest/c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/datasource/o$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/upstream/p$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/exoplayer/upstream/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p14    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            "Landroidx/media3/datasource/o$a;",
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "+",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            ">;",
            "Landroidx/media3/exoplayer/dash/c$a;",
            "Landroidx/media3/exoplayer/source/h;",
            "Landroidx/media3/exoplayer/upstream/f;",
            "Landroidx/media3/exoplayer/drm/r;",
            "Landroidx/media3/exoplayer/upstream/m;",
            "JJ",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p1:Landroidx/media3/common/z0;

    .line 4
    iget-object v0, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    iput-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Q1:Landroidx/media3/common/z0$g;

    .line 5
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget-object v0, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    iput-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->G:Landroid/net/Uri;

    .line 8
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    iget-object p1, p1, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->H:Landroid/net/Uri;

    .line 9
    iput-object p2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 10
    iput-object p3, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->i:Landroidx/media3/datasource/o$a;

    .line 11
    iput-object p4, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->s:Landroidx/media3/exoplayer/upstream/p$a;

    .line 12
    iput-object p5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->j:Landroidx/media3/exoplayer/dash/c$a;

    .line 13
    iput-object p7, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->l:Landroidx/media3/exoplayer/upstream/f;

    .line 14
    iput-object p8, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->m:Landroidx/media3/exoplayer/drm/r;

    .line 15
    iput-object p9, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 16
    iput-wide p10, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p:J

    .line 17
    iput-wide p12, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->q:J

    .line 18
    iput-object p6, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->k:Landroidx/media3/exoplayer/source/h;

    .line 19
    iput-object p14, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->A:Lcom/google/common/base/s0;

    .line 20
    new-instance p1, Landroidx/media3/exoplayer/dash/b;

    invoke-direct {p1}, Landroidx/media3/exoplayer/dash/b;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->o:Landroidx/media3/exoplayer/dash/b;

    const/4 p1, 0x1

    if-eqz p2, :cond_0

    move p3, p1

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    .line 21
    :goto_0
    iput-boolean p3, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->h:Z

    const/4 p4, 0x0

    .line 22
    invoke-virtual {p0, p4}, Landroidx/media3/exoplayer/source/a;->a0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    move-result-object p5

    iput-object p5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->r:Landroidx/media3/exoplayer/source/a1$a;

    .line 23
    new-instance p5, Ljava/lang/Object;

    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    iput-object p5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->u:Ljava/lang/Object;

    .line 24
    new-instance p5, Landroid/util/SparseArray;

    invoke-direct {p5}, Landroid/util/SparseArray;-><init>()V

    iput-object p5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->v:Landroid/util/SparseArray;

    .line 25
    new-instance p5, Landroidx/media3/exoplayer/dash/DashMediaSource$c;

    invoke-direct {p5, p0, p4}, Landroidx/media3/exoplayer/dash/DashMediaSource$c;-><init>(Landroidx/media3/exoplayer/dash/DashMediaSource;Landroidx/media3/exoplayer/dash/DashMediaSource$a;)V

    iput-object p5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->y:Landroidx/media3/exoplayer/dash/m$b;

    const-wide p5, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    iput-wide p5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z:J

    .line 27
    iput-wide p5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    if-eqz p3, :cond_1

    .line 28
    iget-boolean p2, p2, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    xor-int/2addr p1, p2

    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 29
    iput-object p4, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->t:Landroidx/media3/exoplayer/dash/DashMediaSource$e;

    .line 30
    iput-object p4, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->w:Ljava/lang/Runnable;

    .line 31
    iput-object p4, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->x:Ljava/lang/Runnable;

    .line 32
    new-instance p1, Landroidx/media3/exoplayer/upstream/o$a;

    .line 33
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 34
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->z:Landroidx/media3/exoplayer/upstream/o;

    return-void

    .line 35
    :cond_1
    new-instance p1, Landroidx/media3/exoplayer/dash/DashMediaSource$e;

    invoke-direct {p1, p0, p4}, Landroidx/media3/exoplayer/dash/DashMediaSource$e;-><init>(Landroidx/media3/exoplayer/dash/DashMediaSource;Landroidx/media3/exoplayer/dash/DashMediaSource$a;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->t:Landroidx/media3/exoplayer/dash/DashMediaSource$e;

    .line 36
    new-instance p1, Landroidx/media3/exoplayer/dash/DashMediaSource$f;

    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/dash/DashMediaSource$f;-><init>(Landroidx/media3/exoplayer/dash/DashMediaSource;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->z:Landroidx/media3/exoplayer/upstream/o;

    .line 37
    new-instance p1, Landroidx/media3/exoplayer/dash/f;

    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/dash/f;-><init>(Landroidx/media3/exoplayer/dash/DashMediaSource;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->w:Ljava/lang/Runnable;

    .line 38
    new-instance p1, Landroidx/media3/exoplayer/dash/g;

    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/dash/g;-><init>(Landroidx/media3/exoplayer/dash/DashMediaSource;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->x:Ljava/lang/Runnable;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/exoplayer/dash/c$a;Landroidx/media3/exoplayer/source/h;Landroidx/media3/exoplayer/upstream/f;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/upstream/m;JJLcom/google/common/base/s0;Landroidx/media3/exoplayer/dash/DashMediaSource$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p14}, Landroidx/media3/exoplayer/dash/DashMediaSource;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/datasource/o$a;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/exoplayer/dash/c$a;Landroidx/media3/exoplayer/source/h;Landroidx/media3/exoplayer/upstream/f;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/upstream/m;JJLcom/google/common/base/s0;)V

    return-void
.end method

.method static synthetic A0(Landroidx/media3/exoplayer/dash/DashMediaSource;)Ljava/io/IOException;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->E:Ljava/io/IOException;

    .line 3
    return-object p0
.end method

.method private static B0(Landroidx/media3/exoplayer/dash/manifest/g;JJ)J
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-wide/from16 v3, p3

    .line 7
    iget-wide v5, v0, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 9
    invoke-static {v5, v6}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 12
    move-result-wide v5

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->G0(Landroidx/media3/exoplayer/dash/manifest/g;)Z

    .line 16
    move-result v7

    .line 17
    const-wide v8, 0x7fffffffffffffffL

    .line 22
    const/4 v10, 0x0

    .line 23
    move v11, v10

    .line 24
    :goto_0
    iget-object v12, v0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 26
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 29
    move-result v12

    .line 30
    if-ge v11, v12, :cond_6

    .line 32
    iget-object v12, v0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 34
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v12

    .line 38
    check-cast v12, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 40
    iget-object v13, v12, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 42
    iget v12, v12, Landroidx/media3/exoplayer/dash/manifest/a;->b:I

    .line 44
    const/4 v14, 0x1

    .line 45
    if-eq v12, v14, :cond_0

    .line 47
    const/4 v15, 0x2

    .line 48
    if-eq v12, v15, :cond_0

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    move v14, v10

    .line 52
    :goto_1
    if-eqz v7, :cond_1

    .line 54
    if-nez v14, :cond_5

    .line 56
    :cond_1
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 59
    move-result v12

    .line 60
    if-eqz v12, :cond_2

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    invoke-interface {v13, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    move-result-object v12

    .line 67
    check-cast v12, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 69
    invoke-virtual {v12}, Landroidx/media3/exoplayer/dash/manifest/j;->l()Landroidx/media3/exoplayer/dash/h;

    .line 72
    move-result-object v12

    .line 73
    if-nez v12, :cond_3

    .line 75
    add-long/2addr v5, v1

    .line 76
    return-wide v5

    .line 77
    :cond_3
    invoke-interface {v12, v1, v2, v3, v4}, Landroidx/media3/exoplayer/dash/h;->j(JJ)J

    .line 80
    move-result-wide v13

    .line 81
    const-wide/16 v15, 0x0

    .line 83
    cmp-long v15, v13, v15

    .line 85
    if-nez v15, :cond_4

    .line 87
    return-wide v5

    .line 88
    :cond_4
    invoke-interface {v12, v1, v2, v3, v4}, Landroidx/media3/exoplayer/dash/h;->c(JJ)J

    .line 91
    move-result-wide v15

    .line 92
    add-long/2addr v15, v13

    .line 93
    const-wide/16 v13, 0x1

    .line 95
    sub-long v13, v15, v13

    .line 97
    invoke-interface {v12, v13, v14}, Landroidx/media3/exoplayer/dash/h;->a(J)J

    .line 100
    move-result-wide v15

    .line 101
    add-long/2addr v15, v5

    .line 102
    invoke-interface {v12, v13, v14, v1, v2}, Landroidx/media3/exoplayer/dash/h;->b(JJ)J

    .line 105
    move-result-wide v12

    .line 106
    add-long/2addr v12, v15

    .line 107
    invoke-static {v8, v9, v12, v13}, Ljava/lang/Math;->min(JJ)J

    .line 110
    move-result-wide v8

    .line 111
    :cond_5
    :goto_2
    add-int/lit8 v11, v11, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_6
    return-wide v8
.end method

.method private static C0(Landroidx/media3/exoplayer/dash/manifest/g;JJ)J
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-wide/from16 v3, p3

    .line 7
    iget-wide v5, v0, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 9
    invoke-static {v5, v6}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 12
    move-result-wide v5

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->G0(Landroidx/media3/exoplayer/dash/manifest/g;)Z

    .line 16
    move-result v7

    .line 17
    const/4 v8, 0x0

    .line 18
    move-wide v10, v5

    .line 19
    move v9, v8

    .line 20
    :goto_0
    iget-object v12, v0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 22
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 25
    move-result v12

    .line 26
    if-ge v9, v12, :cond_6

    .line 28
    iget-object v12, v0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 30
    invoke-interface {v12, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v12

    .line 34
    check-cast v12, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 36
    iget-object v13, v12, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 38
    iget v12, v12, Landroidx/media3/exoplayer/dash/manifest/a;->b:I

    .line 40
    const/4 v14, 0x1

    .line 41
    if-eq v12, v14, :cond_0

    .line 43
    const/4 v15, 0x2

    .line 44
    if-eq v12, v15, :cond_0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    move v14, v8

    .line 48
    :goto_1
    if-eqz v7, :cond_1

    .line 50
    if-nez v14, :cond_5

    .line 52
    :cond_1
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 55
    move-result v12

    .line 56
    if-eqz v12, :cond_2

    .line 58
    goto :goto_3

    .line 59
    :cond_2
    invoke-interface {v13, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object v12

    .line 63
    check-cast v12, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 65
    invoke-virtual {v12}, Landroidx/media3/exoplayer/dash/manifest/j;->l()Landroidx/media3/exoplayer/dash/h;

    .line 68
    move-result-object v12

    .line 69
    if-nez v12, :cond_3

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-interface {v12, v1, v2, v3, v4}, Landroidx/media3/exoplayer/dash/h;->j(JJ)J

    .line 75
    move-result-wide v13

    .line 76
    const-wide/16 v15, 0x0

    .line 78
    cmp-long v13, v13, v15

    .line 80
    if-nez v13, :cond_4

    .line 82
    :goto_2
    return-wide v5

    .line 83
    :cond_4
    invoke-interface {v12, v1, v2, v3, v4}, Landroidx/media3/exoplayer/dash/h;->c(JJ)J

    .line 86
    move-result-wide v13

    .line 87
    invoke-interface {v12, v13, v14}, Landroidx/media3/exoplayer/dash/h;->a(J)J

    .line 90
    move-result-wide v12

    .line 91
    add-long/2addr v12, v5

    .line 92
    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 95
    move-result-wide v10

    .line 96
    :cond_5
    :goto_3
    add-int/lit8 v9, v9, 0x1

    .line 98
    goto :goto_0

    .line 99
    :cond_6
    return-wide v10
.end method

.method private static D0(Landroidx/media3/exoplayer/dash/manifest/c;J)J
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/dash/manifest/c;->e()I

    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 9
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 12
    move-result-object v2

    .line 13
    iget-wide v3, v2, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 15
    invoke-static {v3, v4}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 18
    move-result-wide v3

    .line 19
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 22
    move-result-wide v5

    .line 23
    invoke-static/range {p1 .. p2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 26
    move-result-wide v7

    .line 27
    iget-wide v9, v0, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 29
    invoke-static {v9, v10}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 32
    move-result-wide v9

    .line 33
    iget-wide v0, v0, Landroidx/media3/exoplayer/dash/manifest/c;->e:J

    .line 35
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 38
    move-result-wide v0

    .line 39
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    cmp-long v11, v0, v11

    .line 46
    const-wide/32 v12, 0x4c4b40

    .line 49
    if-eqz v11, :cond_0

    .line 51
    cmp-long v11, v0, v12

    .line 53
    if-gez v11, :cond_0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-wide v0, v12

    .line 57
    :goto_0
    const/4 v11, 0x0

    .line 58
    move v12, v11

    .line 59
    :goto_1
    iget-object v13, v2, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 61
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 64
    move-result v13

    .line 65
    if-ge v12, v13, :cond_5

    .line 67
    iget-object v13, v2, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 69
    invoke-interface {v13, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v13

    .line 73
    check-cast v13, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 75
    iget-object v13, v13, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 77
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 80
    move-result v14

    .line 81
    if-eqz v14, :cond_1

    .line 83
    goto :goto_2

    .line 84
    :cond_1
    invoke-interface {v13, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    move-result-object v13

    .line 88
    check-cast v13, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 90
    invoke-virtual {v13}, Landroidx/media3/exoplayer/dash/manifest/j;->l()Landroidx/media3/exoplayer/dash/h;

    .line 93
    move-result-object v13

    .line 94
    if-eqz v13, :cond_4

    .line 96
    add-long v14, v9, v3

    .line 98
    invoke-interface {v13, v5, v6, v7, v8}, Landroidx/media3/exoplayer/dash/h;->d(JJ)J

    .line 101
    move-result-wide v16

    .line 102
    add-long v16, v16, v14

    .line 104
    sub-long v16, v16, v7

    .line 106
    const-wide/16 v13, 0x0

    .line 108
    cmp-long v13, v16, v13

    .line 110
    if-gtz v13, :cond_2

    .line 112
    goto :goto_2

    .line 113
    :cond_2
    const-wide/32 v13, 0x186a0

    .line 116
    sub-long v18, v0, v13

    .line 118
    cmp-long v15, v16, v18

    .line 120
    if-ltz v15, :cond_3

    .line 122
    cmp-long v15, v16, v0

    .line 124
    if-lez v15, :cond_4

    .line 126
    add-long/2addr v13, v0

    .line 127
    cmp-long v13, v16, v13

    .line 129
    if-gez v13, :cond_4

    .line 131
    :cond_3
    move-wide/from16 v0, v16

    .line 133
    :cond_4
    :goto_2
    add-int/lit8 v12, v12, 0x1

    .line 135
    goto :goto_1

    .line 136
    :cond_5
    const-wide/16 v2, 0x3e8

    .line 138
    sget-object v4, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    .line 140
    invoke-static {v0, v1, v2, v3, v4}, Lcom/google/common/math/h;->g(JJLjava/math/RoundingMode;)J

    .line 143
    move-result-wide v0

    .line 144
    return-wide v0
.end method

.method private declared-synchronized E0()Landroidx/media3/common/z0$g;
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Q1:Landroidx/media3/common/z0$g;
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

.method private F0()J
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Y:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    mul-int/lit16 v0, v0, 0x3e8

    .line 7
    const/16 v1, 0x1388

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    return-wide v0
.end method

.method private static G0(Landroidx/media3/exoplayer/dash/manifest/g;)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_2

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 19
    iget v2, v2, Landroidx/media3/exoplayer/dash/manifest/a;->b:I

    .line 21
    const/4 v3, 0x1

    .line 22
    if-eq v2, v3, :cond_1

    .line 24
    const/4 v4, 0x2

    .line 25
    if-ne v2, v4, :cond_0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    :goto_1
    return v3

    .line 32
    :cond_2
    return v0
.end method

.method private static H0(Landroidx/media3/exoplayer/dash/manifest/g;)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_2

    .line 11
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 19
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 21
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 27
    invoke-virtual {v2}, Landroidx/media3/exoplayer/dash/manifest/j;->l()Landroidx/media3/exoplayer/dash/h;

    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    invoke-interface {v2}, Landroidx/media3/exoplayer/dash/h;->i()Z

    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_2
    return v0
.end method

.method private I0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/dash/DashMediaSource$a;

    .line 5
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/dash/DashMediaSource$a;-><init>(Landroidx/media3/exoplayer/dash/DashMediaSource;)V

    .line 8
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/util/d;->m(Landroidx/media3/exoplayer/upstream/Loader;Landroidx/media3/exoplayer/util/d$b;)V

    .line 11
    return-void
.end method

.method private R0(Ljava/io/IOException;)V
    .locals 4

    .prologue
    .line 1
    const-string v0, "DashMediaSource"

    .line 3
    const-string v1, "Failed to resolve time offset."

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 15
    move-result-wide v2

    .line 16
    sub-long/2addr v0, v2

    .line 17
    iput-wide v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->T0(Z)V

    .line 23
    return-void
.end method

.method private S0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->T0(Z)V

    .line 7
    return-void
.end method

.method private T0(Z)V
    .locals 35

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x0

    .line 4
    move v2, v1

    .line 5
    :goto_0
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->v:Landroid/util/SparseArray;

    .line 7
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 10
    move-result v3

    .line 11
    if-ge v2, v3, :cond_1

    .line 13
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->v:Landroid/util/SparseArray;

    .line 15
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 18
    move-result v3

    .line 19
    iget v4, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p0:I

    .line 21
    if-lt v3, v4, :cond_0

    .line 23
    iget-object v4, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->v:Landroid/util/SparseArray;

    .line 25
    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Landroidx/media3/exoplayer/dash/e;

    .line 31
    iget-object v5, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 33
    iget v6, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p0:I

    .line 35
    sub-int/2addr v3, v6

    .line 36
    invoke-virtual {v4, v5, v3}, Landroidx/media3/exoplayer/dash/e;->U(Landroidx/media3/exoplayer/dash/manifest/c;I)V

    .line 39
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 44
    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 47
    move-result-object v2

    .line 48
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 50
    invoke-virtual {v3}, Landroidx/media3/exoplayer/dash/manifest/c;->e()I

    .line 53
    move-result v3

    .line 54
    const/4 v4, 0x1

    .line 55
    sub-int/2addr v3, v4

    .line 56
    iget-object v5, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 58
    invoke-virtual {v5, v3}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 61
    move-result-object v5

    .line 62
    iget-object v6, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 64
    invoke-virtual {v6, v3}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 67
    move-result-wide v6

    .line 68
    iget-wide v8, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 70
    invoke-static {v8, v9}, Landroidx/media3/common/util/r1;->G0(J)J

    .line 73
    move-result-wide v8

    .line 74
    invoke-static {v8, v9}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 77
    move-result-wide v8

    .line 78
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 80
    invoke-virtual {v3, v1}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 83
    move-result-wide v10

    .line 84
    invoke-static {v2, v10, v11, v8, v9}, Landroidx/media3/exoplayer/dash/DashMediaSource;->C0(Landroidx/media3/exoplayer/dash/manifest/g;JJ)J

    .line 87
    move-result-wide v10

    .line 88
    invoke-static {v5, v6, v7, v8, v9}, Landroidx/media3/exoplayer/dash/DashMediaSource;->B0(Landroidx/media3/exoplayer/dash/manifest/g;JJ)J

    .line 91
    move-result-wide v6

    .line 92
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 94
    iget-boolean v3, v3, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 96
    if-eqz v3, :cond_2

    .line 98
    invoke-static {v5}, Landroidx/media3/exoplayer/dash/DashMediaSource;->H0(Landroidx/media3/exoplayer/dash/manifest/g;)Z

    .line 101
    move-result v3

    .line 102
    if-nez v3, :cond_2

    .line 104
    move v3, v4

    .line 105
    goto :goto_1

    .line 106
    :cond_2
    move v3, v1

    .line 107
    :goto_1
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 112
    if-eqz v3, :cond_3

    .line 114
    iget-object v5, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 116
    iget-wide v14, v5, Landroidx/media3/exoplayer/dash/manifest/c;->f:J

    .line 118
    cmp-long v5, v14, v12

    .line 120
    if-eqz v5, :cond_3

    .line 122
    invoke-static {v14, v15}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 125
    move-result-wide v14

    .line 126
    sub-long v14, v6, v14

    .line 128
    invoke-static {v10, v11, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 131
    move-result-wide v10

    .line 132
    :cond_3
    sub-long/2addr v6, v10

    .line 133
    iget-object v5, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 135
    iget-boolean v14, v5, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 137
    move-wide/from16 v31, v12

    .line 139
    if-eqz v14, :cond_6

    .line 141
    iget-wide v14, v5, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 143
    cmp-long v5, v14, v31

    .line 145
    if-eqz v5, :cond_4

    .line 147
    move v1, v4

    .line 148
    :cond_4
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 151
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 153
    iget-wide v4, v1, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 155
    invoke-static {v4, v5}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 158
    move-result-wide v4

    .line 159
    sub-long/2addr v8, v4

    .line 160
    sub-long/2addr v8, v10

    .line 161
    invoke-direct {v0, v8, v9, v6, v7}, Landroidx/media3/exoplayer/dash/DashMediaSource;->d1(JJ)V

    .line 164
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 166
    iget-wide v4, v1, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 168
    invoke-static {v10, v11}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 171
    move-result-wide v14

    .line 172
    add-long/2addr v14, v4

    .line 173
    invoke-direct {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->E0()Landroidx/media3/common/z0$g;

    .line 176
    move-result-object v1

    .line 177
    iget-wide v4, v1, Landroidx/media3/common/z0$g;->a:J

    .line 179
    invoke-static {v4, v5}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 182
    move-result-wide v4

    .line 183
    sub-long/2addr v8, v4

    .line 184
    iget-wide v4, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->q:J

    .line 186
    const-wide/16 v16, 0x2

    .line 188
    const-wide/16 v33, 0x0

    .line 190
    div-long v12, v6, v16

    .line 192
    invoke-static {v4, v5, v12, v13}, Ljava/lang/Math;->min(JJ)J

    .line 195
    move-result-wide v4

    .line 196
    cmp-long v1, v8, v4

    .line 198
    if-gez v1, :cond_5

    .line 200
    move-wide/from16 v26, v4

    .line 202
    :goto_2
    move-wide/from16 v17, v14

    .line 204
    goto :goto_3

    .line 205
    :cond_5
    move-wide/from16 v26, v8

    .line 207
    goto :goto_2

    .line 208
    :cond_6
    const-wide/16 v33, 0x0

    .line 210
    move-wide/from16 v17, v31

    .line 212
    move-wide/from16 v26, v33

    .line 214
    :goto_3
    iget-wide v1, v2, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 216
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 219
    move-result-wide v1

    .line 220
    sub-long v22, v10, v1

    .line 222
    new-instance v14, Landroidx/media3/exoplayer/dash/DashMediaSource$b;

    .line 224
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 226
    iget-wide v4, v1, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 228
    iget-wide v8, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 230
    iget v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p0:I

    .line 232
    invoke-virtual {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->b()Landroidx/media3/common/z0;

    .line 235
    move-result-object v29

    .line 236
    iget-object v10, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 238
    iget-boolean v10, v10, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 240
    if-eqz v10, :cond_7

    .line 242
    invoke-direct {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->E0()Landroidx/media3/common/z0$g;

    .line 245
    move-result-object v10

    .line 246
    :goto_4
    move-object/from16 v28, v1

    .line 248
    move/from16 v21, v2

    .line 250
    move-wide v15, v4

    .line 251
    move-wide/from16 v24, v6

    .line 253
    move-wide/from16 v19, v8

    .line 255
    move-object/from16 v30, v10

    .line 257
    goto :goto_5

    .line 258
    :cond_7
    const/4 v10, 0x0

    .line 259
    goto :goto_4

    .line 260
    :goto_5
    invoke-direct/range {v14 .. v30}, Landroidx/media3/exoplayer/dash/DashMediaSource$b;-><init>(JJJIJJJLandroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/common/z0;Landroidx/media3/common/z0$g;)V

    .line 263
    invoke-virtual {v0, v14}, Landroidx/media3/exoplayer/source/a;->p0(Landroidx/media3/common/o4;)V

    .line 266
    iget-boolean v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->h:Z

    .line 268
    if-nez v1, :cond_b

    .line 270
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 272
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->x:Ljava/lang/Runnable;

    .line 274
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 277
    if-eqz v3, :cond_8

    .line 279
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 281
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->x:Ljava/lang/Runnable;

    .line 283
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 285
    iget-wide v4, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 287
    invoke-static {v4, v5}, Landroidx/media3/common/util/r1;->G0(J)J

    .line 290
    move-result-wide v4

    .line 291
    invoke-static {v3, v4, v5}, Landroidx/media3/exoplayer/dash/DashMediaSource;->D0(Landroidx/media3/exoplayer/dash/manifest/c;J)J

    .line 294
    move-result-wide v3

    .line 295
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 298
    :cond_8
    iget-boolean v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->L:Z

    .line 300
    if-eqz v1, :cond_9

    .line 302
    invoke-direct {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->c1()V

    .line 305
    return-void

    .line 306
    :cond_9
    if-eqz p1, :cond_b

    .line 308
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 310
    iget-boolean v2, v1, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 312
    if-eqz v2, :cond_b

    .line 314
    iget-wide v1, v1, Landroidx/media3/exoplayer/dash/manifest/c;->e:J

    .line 316
    cmp-long v3, v1, v31

    .line 318
    if-eqz v3, :cond_b

    .line 320
    cmp-long v3, v1, v33

    .line 322
    if-nez v3, :cond_a

    .line 324
    const-wide/16 v1, 0x1388

    .line 326
    :cond_a
    iget-wide v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->M:J

    .line 328
    add-long/2addr v3, v1

    .line 329
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 332
    move-result-wide v1

    .line 333
    sub-long/2addr v3, v1

    .line 334
    move-wide/from16 v1, v33

    .line 336
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 339
    move-result-wide v1

    .line 340
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/dash/DashMediaSource;->Y0(J)V

    .line 343
    :cond_b
    return-void
.end method

.method private V0(Landroidx/media3/exoplayer/dash/manifest/o;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/dash/manifest/o;->a:Ljava/lang/String;

    .line 3
    const-string v1, "urn:mpeg:dash:utc:direct:2014"

    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_7

    .line 11
    const-string v1, "urn:mpeg:dash:utc:direct:2012"

    .line 13
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    goto :goto_3

    .line 20
    :cond_0
    const-string v1, "urn:mpeg:dash:utc:http-iso:2014"

    .line 22
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_6

    .line 28
    const-string v1, "urn:mpeg:dash:utc:http-iso:2012"

    .line 30
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    const-string v1, "urn:mpeg:dash:utc:http-xsdate:2014"

    .line 39
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_5

    .line 45
    const-string v1, "urn:mpeg:dash:utc:http-xsdate:2012"

    .line 47
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const-string p1, "urn:mpeg:dash:utc:ntp:2014"

    .line 56
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_4

    .line 62
    const-string p1, "urn:mpeg:dash:utc:ntp:2012"

    .line 64
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_3

    .line 70
    goto :goto_0

    .line 71
    :cond_3
    new-instance p1, Ljava/io/IOException;

    .line 73
    const-string v0, "Unsupported UTC timing scheme"

    .line 75
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 78
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->R0(Ljava/io/IOException;)V

    .line 81
    return-void

    .line 82
    :cond_4
    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->I0()V

    .line 85
    return-void

    .line 86
    :cond_5
    :goto_1
    new-instance v0, Landroidx/media3/exoplayer/dash/DashMediaSource$h;

    .line 88
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 91
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->X0(Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/upstream/p$a;)V

    .line 94
    return-void

    .line 95
    :cond_6
    :goto_2
    new-instance v0, Landroidx/media3/exoplayer/dash/DashMediaSource$d;

    .line 97
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 100
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->X0(Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/upstream/p$a;)V

    .line 103
    return-void

    .line 104
    :cond_7
    :goto_3
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->W0(Landroidx/media3/exoplayer/dash/manifest/o;)V

    .line 107
    return-void
.end method

.method private W0(Landroidx/media3/exoplayer/dash/manifest/o;)V
    .locals 4

    .prologue
    .line 1
    :try_start_0
    iget-object p1, p1, Landroidx/media3/exoplayer/dash/manifest/o;->b:Ljava/lang/String;

    .line 3
    invoke-static {p1}, Landroidx/media3/common/util/r1;->W1(Ljava/lang/String;)J

    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Q:J

    .line 9
    sub-long/2addr v0, v2

    .line 10
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->S0(J)V
    :try_end_0
    .catch Landroidx/media3/common/ParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->R0(Ljava/io/IOException;)V

    .line 18
    return-void
.end method

.method private X0(Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/upstream/p$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/dash/manifest/o;",
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/upstream/p;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->B:Landroidx/media3/datasource/o;

    .line 5
    iget-object p1, p1, Landroidx/media3/exoplayer/dash/manifest/o;->b:Ljava/lang/String;

    .line 7
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 10
    move-result-object p1

    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-direct {v0, v1, p1, v2, p2}, Landroidx/media3/exoplayer/upstream/p;-><init>(Landroidx/media3/datasource/o;Landroid/net/Uri;ILandroidx/media3/exoplayer/upstream/p$a;)V

    .line 15
    new-instance p1, Landroidx/media3/exoplayer/dash/DashMediaSource$g;

    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-direct {p1, p0, p2}, Landroidx/media3/exoplayer/dash/DashMediaSource$g;-><init>(Landroidx/media3/exoplayer/dash/DashMediaSource;Landroidx/media3/exoplayer/dash/DashMediaSource$a;)V

    .line 21
    const/4 p2, 0x1

    .line 22
    invoke-direct {p0, v0, p1, p2}, Landroidx/media3/exoplayer/dash/DashMediaSource;->b1(Landroidx/media3/exoplayer/upstream/p;Landroidx/media3/exoplayer/upstream/Loader$b;I)V

    .line 25
    return-void
.end method

.method private Y0(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->w:Ljava/lang/Runnable;

    .line 5
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 8
    return-void
.end method

.method private declared-synchronized Z0(Landroidx/media3/common/z0$g;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Q1:Landroidx/media3/common/z0$g;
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

.method private a1()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->T0(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-void

    .line 6
    :catch_0
    move-exception v0

    .line 7
    new-instance v1, Ljava/io/IOException;

    .line 9
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 12
    iput-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->E:Ljava/io/IOException;

    .line 14
    return-void
.end method

.method private b1(Landroidx/media3/exoplayer/upstream/p;Landroidx/media3/exoplayer/upstream/Loader$b;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "TT;>;",
            "Landroidx/media3/exoplayer/upstream/Loader$b<",
            "Landroidx/media3/exoplayer/upstream/p<",
            "TT;>;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    .line 6
    return-void
.end method

.method private c1()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->w:Ljava/lang/Runnable;

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 19
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iput-boolean v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->L:Z

    .line 28
    return-void

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->u:Ljava/lang/Object;

    .line 31
    monitor-enter v0

    .line 32
    :try_start_0
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->G:Landroid/net/Uri;

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    const/4 v0, 0x0

    .line 36
    iput-boolean v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->L:Z

    .line 38
    new-instance v0, Landroidx/media3/datasource/v$b;

    .line 40
    invoke-direct {v0}, Landroidx/media3/datasource/v$b;-><init>()V

    .line 43
    invoke-virtual {v0, v2}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 46
    invoke-virtual {v0, v1}, Landroidx/media3/datasource/v$b;->c(I)Landroidx/media3/datasource/v$b;

    .line 49
    invoke-virtual {v0}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 52
    move-result-object v0

    .line 53
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->l:Landroidx/media3/exoplayer/upstream/f;

    .line 55
    if-eqz v1, :cond_3

    .line 57
    new-instance v1, Landroidx/media3/exoplayer/upstream/h$f;

    .line 59
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->l:Landroidx/media3/exoplayer/upstream/f;

    .line 61
    const-string v3, "d"

    .line 63
    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/upstream/h$f;-><init>(Landroidx/media3/exoplayer/upstream/f;Ljava/lang/String;)V

    .line 66
    const-string v2, "m"

    .line 68
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/upstream/h$f;->l(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;

    .line 71
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 73
    if-eqz v2, :cond_2

    .line 75
    iget-boolean v2, v2, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 77
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/upstream/h$f;->i(Z)Landroidx/media3/exoplayer/upstream/h$f;

    .line 80
    :cond_2
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/h$f;->a()Landroidx/media3/exoplayer/upstream/h;

    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/upstream/h;->a(Landroidx/media3/datasource/v;)Landroidx/media3/datasource/v;

    .line 87
    move-result-object v0

    .line 88
    :cond_3
    new-instance v1, Landroidx/media3/exoplayer/upstream/p;

    .line 90
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->B:Landroidx/media3/datasource/o;

    .line 92
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->s:Landroidx/media3/exoplayer/upstream/p$a;

    .line 94
    const/4 v4, 0x4

    .line 95
    invoke-direct {v1, v2, v0, v4, v3}, Landroidx/media3/exoplayer/upstream/p;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;ILandroidx/media3/exoplayer/upstream/p$a;)V

    .line 98
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->t:Landroidx/media3/exoplayer/dash/DashMediaSource$e;

    .line 100
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 102
    invoke-interface {v2, v4}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 105
    move-result v2

    .line 106
    invoke-direct {p0, v1, v0, v2}, Landroidx/media3/exoplayer/dash/DashMediaSource;->b1(Landroidx/media3/exoplayer/upstream/p;Landroidx/media3/exoplayer/upstream/Loader$b;I)V

    .line 109
    return-void

    .line 110
    :catchall_0
    move-exception v1

    .line 111
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    throw v1
.end method

.method private d1(JJ)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->b()Landroidx/media3/common/z0;

    .line 6
    move-result-object v1

    .line 7
    iget-object v1, v1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 9
    invoke-static/range {p1 .. p2}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 12
    move-result-wide v6

    .line 13
    iget-wide v2, v1, Landroidx/media3/common/z0$g;->c:J

    .line 15
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    cmp-long v4, v2, v8

    .line 22
    if-eqz v4, :cond_0

    .line 24
    invoke-static {v6, v7, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 27
    move-result-wide v2

    .line 28
    :goto_0
    move-wide v10, v2

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 32
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 34
    if-eqz v2, :cond_1

    .line 36
    iget-wide v2, v2, Landroidx/media3/exoplayer/dash/manifest/l;->c:J

    .line 38
    cmp-long v4, v2, v8

    .line 40
    if-eqz v4, :cond_1

    .line 42
    invoke-static {v6, v7, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 45
    move-result-wide v2

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-wide v10, v6

    .line 48
    :goto_1
    sub-long v2, p1, p3

    .line 50
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 53
    move-result-wide v2

    .line 54
    const-wide/16 v4, 0x0

    .line 56
    cmp-long v12, v2, v4

    .line 58
    if-gez v12, :cond_2

    .line 60
    cmp-long v12, v10, v4

    .line 62
    if-lez v12, :cond_2

    .line 64
    move-wide v2, v4

    .line 65
    :cond_2
    iget-object v4, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 67
    iget-wide v4, v4, Landroidx/media3/exoplayer/dash/manifest/c;->c:J

    .line 69
    cmp-long v12, v4, v8

    .line 71
    if-eqz v12, :cond_3

    .line 73
    add-long/2addr v2, v4

    .line 74
    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 77
    move-result-wide v2

    .line 78
    :cond_3
    move-wide v4, v2

    .line 79
    iget-wide v2, v1, Landroidx/media3/common/z0$g;->b:J

    .line 81
    cmp-long v12, v2, v8

    .line 83
    if-eqz v12, :cond_5

    .line 85
    invoke-static/range {v2 .. v7}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 88
    move-result-wide v4

    .line 89
    :cond_4
    :goto_2
    move-wide v14, v4

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 93
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 95
    if-eqz v2, :cond_4

    .line 97
    iget-wide v2, v2, Landroidx/media3/exoplayer/dash/manifest/l;->b:J

    .line 99
    cmp-long v12, v2, v8

    .line 101
    if-eqz v12, :cond_4

    .line 103
    invoke-static/range {v2 .. v7}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 106
    move-result-wide v4

    .line 107
    goto :goto_2

    .line 108
    :goto_3
    cmp-long v2, v14, v10

    .line 110
    if-lez v2, :cond_6

    .line 112
    move-wide/from16 v16, v14

    .line 114
    goto :goto_4

    .line 115
    :cond_6
    move-wide/from16 v16, v10

    .line 117
    :goto_4
    invoke-direct {v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->E0()Landroidx/media3/common/z0$g;

    .line 120
    move-result-object v2

    .line 121
    iget-wide v2, v2, Landroidx/media3/common/z0$g;->a:J

    .line 123
    cmp-long v4, v2, v8

    .line 125
    if-eqz v4, :cond_7

    .line 127
    goto :goto_5

    .line 128
    :cond_7
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 130
    iget-object v3, v2, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 132
    if-eqz v3, :cond_8

    .line 134
    iget-wide v3, v3, Landroidx/media3/exoplayer/dash/manifest/l;->a:J

    .line 136
    cmp-long v5, v3, v8

    .line 138
    if-eqz v5, :cond_8

    .line 140
    move-wide v2, v3

    .line 141
    goto :goto_5

    .line 142
    :cond_8
    iget-wide v2, v2, Landroidx/media3/exoplayer/dash/manifest/c;->g:J

    .line 144
    cmp-long v4, v2, v8

    .line 146
    if-eqz v4, :cond_9

    .line 148
    goto :goto_5

    .line 149
    :cond_9
    iget-wide v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p:J

    .line 151
    :goto_5
    cmp-long v4, v2, v14

    .line 153
    if-gez v4, :cond_a

    .line 155
    move-wide v2, v14

    .line 156
    :cond_a
    cmp-long v4, v2, v16

    .line 158
    if-lez v4, :cond_b

    .line 160
    iget-wide v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->q:J

    .line 162
    const-wide/16 v4, 0x2

    .line 164
    div-long v4, p3, v4

    .line 166
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 169
    move-result-wide v2

    .line 170
    sub-long v2, p1, v2

    .line 172
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 175
    move-result-wide v12

    .line 176
    invoke-static/range {v12 .. v17}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 179
    move-result-wide v2

    .line 180
    :cond_b
    move-wide/from16 v10, v16

    .line 182
    iget v4, v1, Landroidx/media3/common/z0$g;->d:F

    .line 184
    const v5, -0x800001

    .line 187
    cmpl-float v6, v4, v5

    .line 189
    if-eqz v6, :cond_c

    .line 191
    goto :goto_6

    .line 192
    :cond_c
    iget-object v4, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 194
    iget-object v4, v4, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 196
    if-eqz v4, :cond_d

    .line 198
    iget v4, v4, Landroidx/media3/exoplayer/dash/manifest/l;->d:F

    .line 200
    goto :goto_6

    .line 201
    :cond_d
    move v4, v5

    .line 202
    :goto_6
    iget v1, v1, Landroidx/media3/common/z0$g;->e:F

    .line 204
    cmpl-float v6, v1, v5

    .line 206
    if-eqz v6, :cond_e

    .line 208
    goto :goto_7

    .line 209
    :cond_e
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 211
    iget-object v1, v1, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 213
    if-eqz v1, :cond_f

    .line 215
    iget v1, v1, Landroidx/media3/exoplayer/dash/manifest/l;->e:F

    .line 217
    goto :goto_7

    .line 218
    :cond_f
    move v1, v5

    .line 219
    :goto_7
    cmpl-float v6, v4, v5

    .line 221
    if-nez v6, :cond_11

    .line 223
    cmpl-float v5, v1, v5

    .line 225
    if-nez v5, :cond_11

    .line 227
    iget-object v5, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 229
    iget-object v5, v5, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 231
    if-eqz v5, :cond_10

    .line 233
    iget-wide v5, v5, Landroidx/media3/exoplayer/dash/manifest/l;->a:J

    .line 235
    cmp-long v5, v5, v8

    .line 237
    if-nez v5, :cond_11

    .line 239
    :cond_10
    const/high16 v4, 0x3f800000    # 1.0f

    .line 241
    move v1, v4

    .line 242
    :cond_11
    new-instance v5, Landroidx/media3/common/z0$g$a;

    .line 244
    invoke-direct {v5}, Landroidx/media3/common/z0$g$a;-><init>()V

    .line 247
    invoke-virtual {v5, v2, v3}, Landroidx/media3/common/z0$g$a;->k(J)Landroidx/media3/common/z0$g$a;

    .line 250
    invoke-virtual {v5, v14, v15}, Landroidx/media3/common/z0$g$a;->i(J)Landroidx/media3/common/z0$g$a;

    .line 253
    invoke-virtual {v5, v10, v11}, Landroidx/media3/common/z0$g$a;->g(J)Landroidx/media3/common/z0$g$a;

    .line 256
    invoke-virtual {v5, v4}, Landroidx/media3/common/z0$g$a;->j(F)Landroidx/media3/common/z0$g$a;

    .line 259
    invoke-virtual {v5, v1}, Landroidx/media3/common/z0$g$a;->h(F)Landroidx/media3/common/z0$g$a;

    .line 262
    invoke-virtual {v5}, Landroidx/media3/common/z0$g$a;->f()Landroidx/media3/common/z0$g;

    .line 265
    move-result-object v1

    .line 266
    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z0(Landroidx/media3/common/z0$g;)V

    .line 269
    return-void
.end method

.method public static synthetic v0(Landroidx/media3/exoplayer/dash/DashMediaSource;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->a1()V

    .line 4
    return-void
.end method

.method public static synthetic w0(Landroidx/media3/exoplayer/dash/DashMediaSource;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->c1()V

    .line 4
    return-void
.end method

.method static synthetic x0(Landroidx/media3/exoplayer/dash/DashMediaSource;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/dash/DashMediaSource;->S0(J)V

    .line 4
    return-void
.end method

.method static synthetic y0(Landroidx/media3/exoplayer/dash/DashMediaSource;Ljava/io/IOException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->R0(Ljava/io/IOException;)V

    .line 4
    return-void
.end method

.method static synthetic z0(Landroidx/media3/exoplayer/dash/DashMediaSource;)Landroidx/media3/exoplayer/upstream/Loader;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    return-object p0
.end method


# virtual methods
.method public D(Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/exoplayer/upstream/b;J)Landroidx/media3/exoplayer/source/r0;
    .locals 24

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v1, Landroidx/media3/exoplayer/source/s0$b;->a:Ljava/lang/Object;

    .line 7
    check-cast v2, Ljava/lang/Integer;

    .line 9
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result v2

    .line 13
    iget v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p0:I

    .line 15
    sub-int v8, v2, v3

    .line 17
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/source/a;->a0(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/source/a1$a;

    .line 20
    move-result-object v15

    .line 21
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/source/a;->U(Landroidx/media3/exoplayer/source/s0$b;)Landroidx/media3/exoplayer/drm/q$a;

    .line 24
    move-result-object v13

    .line 25
    new-instance v4, Landroidx/media3/exoplayer/dash/e;

    .line 27
    iget v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p0:I

    .line 29
    add-int v5, v1, v8

    .line 31
    iget-object v6, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 33
    iget-object v7, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->o:Landroidx/media3/exoplayer/dash/b;

    .line 35
    iget-object v9, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->j:Landroidx/media3/exoplayer/dash/c$a;

    .line 37
    iget-object v10, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->D:Landroidx/media3/datasource/m1;

    .line 39
    iget-object v11, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->l:Landroidx/media3/exoplayer/upstream/f;

    .line 41
    iget-object v12, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->m:Landroidx/media3/exoplayer/drm/r;

    .line 43
    iget-object v14, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 45
    iget-wide v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 47
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->z:Landroidx/media3/exoplayer/upstream/o;

    .line 49
    move-wide/from16 v16, v1

    .line 51
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->k:Landroidx/media3/exoplayer/source/h;

    .line 53
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->y:Landroidx/media3/exoplayer/dash/m$b;

    .line 55
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/a;->f0()Landroidx/media3/exoplayer/analytics/j4;

    .line 58
    move-result-object v22

    .line 59
    move-object/from16 v20, v1

    .line 61
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->A:Lcom/google/common/base/s0;

    .line 63
    move-object/from16 v19, p2

    .line 65
    move-object/from16 v23, v1

    .line 67
    move-object/from16 v21, v2

    .line 69
    move-object/from16 v18, v3

    .line 71
    invoke-direct/range {v4 .. v23}, Landroidx/media3/exoplayer/dash/e;-><init>(ILandroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/exoplayer/dash/b;ILandroidx/media3/exoplayer/dash/c$a;Landroidx/media3/datasource/m1;Landroidx/media3/exoplayer/upstream/f;Landroidx/media3/exoplayer/drm/r;Landroidx/media3/exoplayer/drm/q$a;Landroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;JLandroidx/media3/exoplayer/upstream/o;Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/source/h;Landroidx/media3/exoplayer/dash/m$b;Landroidx/media3/exoplayer/analytics/j4;Lcom/google/common/base/s0;)V

    .line 74
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->v:Landroid/util/SparseArray;

    .line 76
    invoke-virtual {v1, v5, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 79
    return-object v4
.end method

.method J0(J)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v2, v0, v2

    .line 10
    if-eqz v2, :cond_1

    .line 12
    cmp-long v0, v0, p1

    .line 14
    if-gez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z:J

    .line 20
    return-void
.end method

.method K0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->x:Ljava/lang/Runnable;

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->c1()V

    .line 11
    return-void
.end method

.method L0(Landroidx/media3/exoplayer/upstream/p;JJ)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "*>;JJ)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/c0;

    .line 3
    iget-wide v1, p1, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 5
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 7
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->b()J

    .line 18
    move-result-wide v10

    .line 19
    move-wide v6, p2

    .line 20
    move-wide/from16 v8, p4

    .line 22
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 25
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->r:Landroidx/media3/exoplayer/source/a1$a;

    .line 32
    iget p1, p1, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 34
    invoke-virtual {v1, v0, p1}, Landroidx/media3/exoplayer/source/a1$a;->l(Landroidx/media3/exoplayer/source/c0;I)V

    .line 37
    return-void
.end method

.method public declared-synchronized M(Landroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p1:Landroidx/media3/common/z0;

    .line 4
    iget-object p1, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Q1:Landroidx/media3/common/z0$g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw p1
.end method

.method M0(Landroidx/media3/exoplayer/upstream/p;JJ)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            ">;JJ)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    new-instance v2, Landroidx/media3/exoplayer/source/c0;

    .line 7
    iget-wide v3, v0, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 9
    iget-object v5, v0, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 14
    move-result-object v6

    .line 15
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 18
    move-result-object v7

    .line 19
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->b()J

    .line 22
    move-result-wide v12

    .line 23
    move-wide/from16 v8, p2

    .line 25
    move-wide/from16 v10, p4

    .line 27
    invoke-direct/range {v2 .. v13}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 30
    iget-object v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    iget-object v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->r:Landroidx/media3/exoplayer/source/a1$a;

    .line 37
    iget v4, v0, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 39
    invoke-virtual {v3, v2, v4}, Landroidx/media3/exoplayer/source/a1$a;->o(Landroidx/media3/exoplayer/source/c0;I)V

    .line 42
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->e()Ljava/lang/Object;

    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/c;

    .line 48
    iget-object v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 50
    const/4 v4, 0x0

    .line 51
    if-nez v3, :cond_0

    .line 53
    move v3, v4

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v3}, Landroidx/media3/exoplayer/dash/manifest/c;->e()I

    .line 58
    move-result v3

    .line 59
    :goto_0
    invoke-virtual {v2, v4}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 62
    move-result-object v5

    .line 63
    iget-wide v5, v5, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 65
    move v7, v4

    .line 66
    :goto_1
    if-ge v7, v3, :cond_1

    .line 68
    iget-object v10, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 70
    invoke-virtual {v10, v7}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 73
    move-result-object v10

    .line 74
    iget-wide v10, v10, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 76
    cmp-long v10, v10, v5

    .line 78
    if-gez v10, :cond_1

    .line 80
    add-int/lit8 v7, v7, 0x1

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    iget-boolean v5, v2, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 85
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 90
    if-eqz v5, :cond_5

    .line 92
    sub-int/2addr v3, v7

    .line 93
    invoke-virtual {v2}, Landroidx/media3/exoplayer/dash/manifest/c;->e()I

    .line 96
    move-result v5

    .line 97
    if-le v3, v5, :cond_2

    .line 99
    const-string v2, "DashMediaSource"

    .line 101
    const-string v3, "Loaded out of sync manifest"

    .line 103
    invoke-static {v2, v3}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    goto :goto_2

    .line 107
    :cond_2
    iget-wide v5, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z:J

    .line 109
    cmp-long v3, v5, v10

    .line 111
    if-eqz v3, :cond_4

    .line 113
    iget-wide v12, v2, Landroidx/media3/exoplayer/dash/manifest/c;->h:J

    .line 115
    const-wide/16 v14, 0x3e8

    .line 117
    mul-long/2addr v12, v14

    .line 118
    cmp-long v3, v12, v5

    .line 120
    if-gtz v3, :cond_4

    .line 122
    const-string v3, "DashMediaSource"

    .line 124
    new-instance v4, Ljava/lang/StringBuilder;

    .line 126
    const-string v5, "Loaded stale dynamic manifest: "

    .line 128
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    iget-wide v5, v2, Landroidx/media3/exoplayer/dash/manifest/c;->h:J

    .line 133
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 136
    const-string v2, ", "

    .line 138
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    iget-wide v5, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z:J

    .line 143
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 146
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    move-result-object v2

    .line 150
    invoke-static {v3, v2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    :goto_2
    iget v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->Y:I

    .line 155
    add-int/lit8 v3, v2, 0x1

    .line 157
    iput v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->Y:I

    .line 159
    iget-object v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 161
    iget v0, v0, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 163
    invoke-interface {v3, v0}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 166
    move-result v0

    .line 167
    if-ge v2, v0, :cond_3

    .line 169
    invoke-direct {v1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->F0()J

    .line 172
    move-result-wide v2

    .line 173
    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/dash/DashMediaSource;->Y0(J)V

    .line 176
    return-void

    .line 177
    :cond_3
    new-instance v0, Landroidx/media3/exoplayer/dash/DashManifestStaleException;

    .line 179
    invoke-direct {v0}, Landroidx/media3/exoplayer/dash/DashManifestStaleException;-><init>()V

    .line 182
    iput-object v0, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->E:Ljava/io/IOException;

    .line 184
    return-void

    .line 185
    :cond_4
    iput v4, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->Y:I

    .line 187
    :cond_5
    iput-object v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 189
    iget-boolean v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->L:Z

    .line 191
    iget-boolean v2, v2, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 193
    and-int/2addr v2, v3

    .line 194
    iput-boolean v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->L:Z

    .line 196
    sub-long v2, v8, p4

    .line 198
    iput-wide v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->M:J

    .line 200
    iput-wide v8, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->Q:J

    .line 202
    iget v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->p0:I

    .line 204
    add-int/2addr v2, v7

    .line 205
    iput v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->p0:I

    .line 207
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->u:Ljava/lang/Object;

    .line 209
    monitor-enter v2

    .line 210
    :try_start_0
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 212
    iget-object v3, v3, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 214
    iget-object v4, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->G:Landroid/net/Uri;

    .line 216
    invoke-virtual {v3, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 219
    move-result v3

    .line 220
    if-nez v3, :cond_6

    .line 222
    iget-object v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->l:Landroidx/media3/exoplayer/upstream/f;

    .line 224
    if-eqz v3, :cond_8

    .line 226
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 228
    iget-object v3, v3, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 230
    invoke-static {v3}, Landroidx/media3/exoplayer/upstream/h;->c(Landroid/net/Uri;)Landroid/net/Uri;

    .line 233
    move-result-object v3

    .line 234
    iget-object v4, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->G:Landroid/net/Uri;

    .line 236
    invoke-virtual {v3, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 239
    move-result v3

    .line 240
    if-eqz v3, :cond_8

    .line 242
    goto :goto_3

    .line 243
    :catchall_0
    move-exception v0

    .line 244
    goto :goto_5

    .line 245
    :cond_6
    :goto_3
    iget-object v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 247
    iget-object v3, v3, Landroidx/media3/exoplayer/dash/manifest/c;->k:Landroid/net/Uri;

    .line 249
    if-eqz v3, :cond_7

    .line 251
    goto :goto_4

    .line 252
    :cond_7
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 255
    move-result-object v0

    .line 256
    invoke-static {v0}, Landroidx/media3/exoplayer/upstream/h;->c(Landroid/net/Uri;)Landroid/net/Uri;

    .line 259
    move-result-object v3

    .line 260
    :goto_4
    iput-object v3, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->G:Landroid/net/Uri;

    .line 262
    :cond_8
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 263
    iget-object v0, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->I:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 265
    iget-boolean v2, v0, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 267
    if-eqz v2, :cond_a

    .line 269
    iget-wide v2, v1, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 271
    cmp-long v2, v2, v10

    .line 273
    if-nez v2, :cond_a

    .line 275
    iget-object v0, v0, Landroidx/media3/exoplayer/dash/manifest/c;->i:Landroidx/media3/exoplayer/dash/manifest/o;

    .line 277
    if-eqz v0, :cond_9

    .line 279
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->V0(Landroidx/media3/exoplayer/dash/manifest/o;)V

    .line 282
    return-void

    .line 283
    :cond_9
    invoke-direct {v1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->I0()V

    .line 286
    return-void

    .line 287
    :cond_a
    const/4 v0, 0x1

    .line 288
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->T0(Z)V

    .line 291
    return-void

    .line 292
    :goto_5
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 293
    throw v0
.end method

.method N0(Landroidx/media3/exoplayer/upstream/p;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            ">;JJ",
            "Ljava/io/IOException;",
            "I)",
            "Landroidx/media3/exoplayer/upstream/Loader$c;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 5
    iget-wide v2, p1, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 7
    iget-object v4, p1, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 9
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 12
    move-result-object v5

    .line 13
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 16
    move-result-object v6

    .line 17
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->b()J

    .line 20
    move-result-wide v11

    .line 21
    move-wide v7, p2

    .line 22
    move-wide/from16 v9, p4

    .line 24
    invoke-direct/range {v1 .. v12}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 27
    new-instance v2, Landroidx/media3/exoplayer/source/g0;

    .line 29
    iget v3, p1, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 31
    invoke-direct {v2, v3}, Landroidx/media3/exoplayer/source/g0;-><init>(I)V

    .line 34
    new-instance v3, Landroidx/media3/exoplayer/upstream/m$d;

    .line 36
    move/from16 v4, p7

    .line 38
    invoke-direct {v3, v1, v2, v0, v4}, Landroidx/media3/exoplayer/upstream/m$d;-><init>(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;I)V

    .line 41
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 43
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/upstream/m;->c(Landroidx/media3/exoplayer/upstream/m$d;)J

    .line 46
    move-result-wide v2

    .line 47
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    cmp-long v4, v2, v4

    .line 54
    if-nez v4, :cond_0

    .line 56
    sget-object v2, Landroidx/media3/exoplayer/upstream/Loader;->l:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 v4, 0x0

    .line 60
    invoke-static {v4, v2, v3}, Landroidx/media3/exoplayer/upstream/Loader;->i(ZJ)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 63
    move-result-object v2

    .line 64
    :goto_0
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/Loader$c;->c()Z

    .line 67
    move-result v3

    .line 68
    xor-int/lit8 v4, v3, 0x1

    .line 70
    iget-object v5, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->r:Landroidx/media3/exoplayer/source/a1$a;

    .line 72
    iget p1, p1, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 74
    invoke-virtual {v5, v1, p1, v0, v4}, Landroidx/media3/exoplayer/source/a1$a;->s(Landroidx/media3/exoplayer/source/c0;ILjava/io/IOException;Z)V

    .line 77
    if-nez v3, :cond_1

    .line 79
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    :cond_1
    return-object v2
.end method

.method O0(Landroidx/media3/exoplayer/upstream/p;JJI)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            ">;JJI)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v1, p6

    .line 5
    if-nez v1, :cond_0

    .line 7
    new-instance v2, Landroidx/media3/exoplayer/source/c0;

    .line 9
    iget-wide v3, v0, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 11
    iget-object v5, v0, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 13
    move-wide/from16 v6, p2

    .line 15
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;J)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v3, Landroidx/media3/exoplayer/source/c0;

    .line 21
    iget-wide v4, v0, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 23
    iget-object v6, v0, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 25
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 28
    move-result-object v7

    .line 29
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 32
    move-result-object v8

    .line 33
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/p;->b()J

    .line 36
    move-result-wide v13

    .line 37
    move-wide/from16 v9, p2

    .line 39
    move-wide/from16 v11, p4

    .line 41
    invoke-direct/range {v3 .. v14}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 44
    move-object v2, v3

    .line 45
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->r:Landroidx/media3/exoplayer/source/a1$a;

    .line 47
    iget v0, v0, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 49
    invoke-virtual {v3, v2, v0, v1}, Landroidx/media3/exoplayer/source/a1$a;->v(Landroidx/media3/exoplayer/source/c0;II)V

    .line 52
    return-void
.end method

.method P0(Landroidx/media3/exoplayer/upstream/p;JJ)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Ljava/lang/Long;",
            ">;JJ)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/c0;

    .line 3
    iget-wide v1, p1, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 5
    iget-object v3, p1, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 7
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->b()J

    .line 18
    move-result-wide v10

    .line 19
    move-wide v6, p2

    .line 20
    move-wide/from16 v8, p4

    .line 22
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 25
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->r:Landroidx/media3/exoplayer/source/a1$a;

    .line 32
    iget v2, p1, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 34
    invoke-virtual {v1, v0, v2}, Landroidx/media3/exoplayer/source/a1$a;->o(Landroidx/media3/exoplayer/source/c0;I)V

    .line 37
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->e()Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/Long;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 46
    move-result-wide v0

    .line 47
    sub-long/2addr v0, p2

    .line 48
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->S0(J)V

    .line 51
    return-void
.end method

.method Q0(Landroidx/media3/exoplayer/upstream/p;JJLjava/io/IOException;)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Ljava/lang/Long;",
            ">;JJ",
            "Ljava/io/IOException;",
            ")",
            "Landroidx/media3/exoplayer/upstream/Loader$c;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p6

    .line 7
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->r:Landroidx/media3/exoplayer/source/a1$a;

    .line 9
    new-instance v4, Landroidx/media3/exoplayer/source/c0;

    .line 11
    iget-wide v5, v1, Landroidx/media3/exoplayer/upstream/p;->a:J

    .line 13
    iget-object v7, v1, Landroidx/media3/exoplayer/upstream/p;->b:Landroidx/media3/datasource/v;

    .line 15
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/p;->f()Landroid/net/Uri;

    .line 18
    move-result-object v8

    .line 19
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 22
    move-result-object v9

    .line 23
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/p;->b()J

    .line 26
    move-result-wide v14

    .line 27
    move-wide/from16 v10, p2

    .line 29
    move-wide/from16 v12, p4

    .line 31
    invoke-direct/range {v4 .. v15}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 34
    iget v1, v1, Landroidx/media3/exoplayer/upstream/p;->c:I

    .line 36
    const/4 v5, 0x1

    .line 37
    invoke-virtual {v3, v4, v1, v2, v5}, Landroidx/media3/exoplayer/source/a1$a;->s(Landroidx/media3/exoplayer/source/c0;ILjava/io/IOException;Z)V

    .line 40
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/DashMediaSource;->n:Landroidx/media3/exoplayer/upstream/m;

    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-direct {v0, v2}, Landroidx/media3/exoplayer/dash/DashMediaSource;->R0(Ljava/io/IOException;)V

    .line 48
    sget-object v1, Landroidx/media3/exoplayer/upstream/Loader;->k:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 50
    return-object v1
.end method

.method public R(Landroidx/media3/common/z0;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->b()Landroidx/media3/common/z0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 12
    if-eqz p1, :cond_0

    .line 14
    iget-object v1, p1, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 16
    iget-object v2, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 18
    invoke-virtual {v1, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    iget-object v1, p1, Landroidx/media3/common/z0$h;->e:Ljava/util/List;

    .line 26
    iget-object v2, v0, Landroidx/media3/common/z0$h;->e:Ljava/util/List;

    .line 28
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 34
    iget-object p1, p1, Landroidx/media3/common/z0$h;->c:Landroidx/media3/common/z0$f;

    .line 36
    iget-object v0, v0, Landroidx/media3/common/z0$h;->c:Landroidx/media3/common/z0$f;

    .line 38
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    return p1
.end method

.method public U0(Landroid/net/Uri;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->u:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->G:Landroid/net/Uri;

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->H:Landroid/net/Uri;

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw p1
.end method

.method public declared-synchronized b()Landroidx/media3/common/z0;
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->p1:Landroidx/media3/common/z0;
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
    .locals 2
    .param p1    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->D:Landroidx/media3/datasource/m1;

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->m:Landroidx/media3/exoplayer/drm/r;

    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a;->f0()Landroidx/media3/exoplayer/analytics/j4;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/drm/r;->b(Landroid/os/Looper;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 16
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->m:Landroidx/media3/exoplayer/drm/r;

    .line 18
    invoke-interface {p1}, Landroidx/media3/exoplayer/drm/r;->prepare()V

    .line 21
    iget-boolean p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->h:Z

    .line 23
    if-eqz p1, :cond_0

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/dash/DashMediaSource;->T0(Z)V

    .line 29
    return-void

    .line 30
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->i:Landroidx/media3/datasource/o$a;

    .line 32
    invoke-interface {p1}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->B:Landroidx/media3/datasource/o;

    .line 38
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->A:Lcom/google/common/base/s0;

    .line 40
    if-eqz p1, :cond_1

    .line 42
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 44
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->A:Lcom/google/common/base/s0;

    .line 46
    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroidx/media3/exoplayer/util/c;

    .line 52
    invoke-direct {p1, v0}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Landroidx/media3/exoplayer/util/c;)V

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 58
    const-string v0, "DashMediaSource"

    .line 60
    invoke-direct {p1, v0}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 63
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 65
    invoke-static {}, Landroidx/media3/common/util/r1;->J()Landroid/os/Handler;

    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 71
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->c1()V

    .line 74
    return-void
.end method

.method protected q0()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->L:Z

    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->B:Landroidx/media3/datasource/o;

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 9
    if-eqz v2, :cond_0

    .line 11
    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    .line 14
    iput-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->C:Landroidx/media3/exoplayer/upstream/Loader;

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/dash/DashMediaSource;->b()Landroidx/media3/common/z0;

    .line 19
    move-result-object v2

    .line 20
    iget-object v2, v2, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 22
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z0(Landroidx/media3/common/z0$g;)V

    .line 25
    const-wide/16 v2, 0x0

    .line 27
    iput-wide v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->M:J

    .line 29
    iput-wide v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Q:J

    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->H:Landroid/net/Uri;

    .line 33
    iput-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->G:Landroid/net/Uri;

    .line 35
    iput-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->E:Ljava/io/IOException;

    .line 37
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 39
    if-eqz v2, :cond_1

    .line 41
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 44
    iput-object v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->F:Landroid/os/Handler;

    .line 46
    :cond_1
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 51
    iput-wide v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->X:J

    .line 53
    iput v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Y:I

    .line 55
    iput-wide v1, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->Z:J

    .line 57
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->v:Landroid/util/SparseArray;

    .line 59
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 62
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->o:Landroidx/media3/exoplayer/dash/b;

    .line 64
    invoke-virtual {v0}, Landroidx/media3/exoplayer/dash/b;->i()V

    .line 67
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->m:Landroidx/media3/exoplayer/drm/r;

    .line 69
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/r;->release()V

    .line 72
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/dash/e;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/exoplayer/dash/e;->O()V

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->v:Landroid/util/SparseArray;

    .line 8
    iget p1, p1, Landroidx/media3/exoplayer/dash/e;->a:I

    .line 10
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->remove(I)V

    .line 13
    return-void
.end method

.method public v()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/DashMediaSource;->z:Landroidx/media3/exoplayer/upstream/o;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/upstream/o;->b()V

    .line 6
    return-void
.end method
