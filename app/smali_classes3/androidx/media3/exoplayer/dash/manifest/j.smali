.class public abstract Landroidx/media3/exoplayer/dash/manifest/j;
.super Ljava/lang/Object;
.source "Representation.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/dash/manifest/j$c;,
        Landroidx/media3/exoplayer/dash/manifest/j$b;
    }
.end annotation


# static fields
.field public static final j:J = -0x1L


# instance fields
.field public final b:J

.field public final c:Landroidx/media3/common/m0;

.field public final d:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;"
        }
    .end annotation
.end field

.field public final e:J

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Landroidx/media3/exoplayer/dash/manifest/i;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .param p6    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/common/m0;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;",
            "Landroidx/media3/exoplayer/dash/manifest/k;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-interface {p4}, Ljava/util/List;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 4
    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/manifest/j;->b:J

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/dash/manifest/j;->c:Landroidx/media3/common/m0;

    .line 6
    invoke-static {p4}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/j;->d:Lcom/google/common/collect/k6;

    if-nez p6, :cond_0

    .line 7
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p6}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/j;->f:Ljava/util/List;

    .line 9
    iput-object p7, p0, Landroidx/media3/exoplayer/dash/manifest/j;->g:Ljava/util/List;

    .line 10
    iput-object p8, p0, Landroidx/media3/exoplayer/dash/manifest/j;->h:Ljava/util/List;

    .line 11
    invoke-virtual {p5, p0}, Landroidx/media3/exoplayer/dash/manifest/k;->a(Landroidx/media3/exoplayer/dash/manifest/j;)Landroidx/media3/exoplayer/dash/manifest/i;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/j;->i:Landroidx/media3/exoplayer/dash/manifest/i;

    .line 12
    invoke-virtual {p5}, Landroidx/media3/exoplayer/dash/manifest/k;->b()J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/manifest/j;->e:J

    return-void
.end method

.method synthetic constructor <init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/j$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/media3/exoplayer/dash/manifest/j;-><init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public static o(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;)Landroidx/media3/exoplayer/dash/manifest/j;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/common/m0;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;",
            "Landroidx/media3/exoplayer/dash/manifest/k;",
            ")",
            "Landroidx/media3/exoplayer/dash/manifest/j;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 4
    move-result-object v6

    .line 5
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 8
    move-result-object v7

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    move-wide v0, p0

    .line 12
    move-object v2, p2

    .line 13
    move-object v3, p3

    .line 14
    move-object v4, p4

    .line 15
    invoke-static/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/manifest/j;->p(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/j;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static p(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/j;
    .locals 14
    .param p5    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/common/m0;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;",
            "Landroidx/media3/exoplayer/dash/manifest/k;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Landroidx/media3/exoplayer/dash/manifest/j;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    instance-of v1, v0, Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    new-instance v2, Landroidx/media3/exoplayer/dash/manifest/j$c;

    .line 9
    move-object v7, v0

    .line 10
    check-cast v7, Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 12
    const-wide/16 v12, -0x1

    .line 14
    move-wide v3, p0

    .line 15
    move-object/from16 v5, p2

    .line 17
    move-object/from16 v6, p3

    .line 19
    move-object/from16 v8, p5

    .line 21
    move-object/from16 v9, p6

    .line 23
    move-object/from16 v10, p7

    .line 25
    move-object/from16 v11, p8

    .line 27
    invoke-direct/range {v2 .. v13}, Landroidx/media3/exoplayer/dash/manifest/j$c;-><init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k$e;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;J)V

    .line 30
    return-object v2

    .line 31
    :cond_0
    instance-of v1, v0, Landroidx/media3/exoplayer/dash/manifest/k$a;

    .line 33
    if-eqz v1, :cond_1

    .line 35
    new-instance v3, Landroidx/media3/exoplayer/dash/manifest/j$b;

    .line 37
    move-object v8, v0

    .line 38
    check-cast v8, Landroidx/media3/exoplayer/dash/manifest/k$a;

    .line 40
    move-wide v4, p0

    .line 41
    move-object/from16 v6, p2

    .line 43
    move-object/from16 v7, p3

    .line 45
    move-object/from16 v9, p5

    .line 47
    move-object/from16 v10, p6

    .line 49
    move-object/from16 v11, p7

    .line 51
    invoke-direct/range {v3 .. v11}, Landroidx/media3/exoplayer/dash/manifest/j$b;-><init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k$a;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 54
    return-object v3

    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 57
    const-string p1, "segmentBase must be of type SingleSegmentBase or MultiSegmentBase"

    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p0
.end method


# virtual methods
.method public abstract k()Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract l()Landroidx/media3/exoplayer/dash/h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract m()Landroidx/media3/exoplayer/dash/manifest/i;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public n()Landroidx/media3/exoplayer/dash/manifest/i;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/j;->i:Landroidx/media3/exoplayer/dash/manifest/i;

    .line 3
    return-object v0
.end method
