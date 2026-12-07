.class public Landroidx/media3/exoplayer/dash/manifest/j$c;
.super Landroidx/media3/exoplayer/dash/manifest/j;
.source "Representation.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/dash/manifest/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final k:Landroid/net/Uri;

.field public final l:J

.field private final m:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final n:Landroidx/media3/exoplayer/dash/manifest/i;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final o:Landroidx/media3/exoplayer/dash/manifest/m;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k$e;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;J)V
    .locals 10
    .param p6    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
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
            "Landroidx/media3/exoplayer/dash/manifest/k$e;",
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
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v9, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object/from16 v6, p6

    .line 9
    move-object/from16 v7, p7

    .line 11
    move-object/from16 v8, p8

    .line 13
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/dash/manifest/j;-><init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/j$a;)V

    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroidx/media3/exoplayer/dash/manifest/b;

    .line 23
    iget-object p1, p1, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 25
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->k:Landroid/net/Uri;

    .line 31
    invoke-virtual {p5}, Landroidx/media3/exoplayer/dash/manifest/k$e;->c()Landroidx/media3/exoplayer/dash/manifest/i;

    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->n:Landroidx/media3/exoplayer/dash/manifest/i;

    .line 37
    move-object/from16 p2, p9

    .line 39
    iput-object p2, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->m:Ljava/lang/String;

    .line 41
    move-wide/from16 p2, p10

    .line 43
    iput-wide p2, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->l:J

    .line 45
    if-eqz p1, :cond_0

    .line 47
    const/4 p1, 0x0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance p1, Landroidx/media3/exoplayer/dash/manifest/m;

    .line 51
    new-instance p4, Landroidx/media3/exoplayer/dash/manifest/i;

    .line 53
    const/4 p5, 0x0

    .line 54
    const-wide/16 v1, 0x0

    .line 56
    move-wide/from16 p6, p2

    .line 58
    move-object p2, p4

    .line 59
    move-object p3, p5

    .line 60
    move-wide p4, v1

    .line 61
    invoke-direct/range {p2 .. p7}, Landroidx/media3/exoplayer/dash/manifest/i;-><init>(Ljava/lang/String;JJ)V

    .line 64
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/dash/manifest/m;-><init>(Landroidx/media3/exoplayer/dash/manifest/i;)V

    .line 67
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->o:Landroidx/media3/exoplayer/dash/manifest/m;

    .line 69
    return-void
.end method

.method public static q(JLandroidx/media3/common/m0;Ljava/lang/String;JJJJLjava/util/List;Ljava/lang/String;J)Landroidx/media3/exoplayer/dash/manifest/j$c;
    .locals 20
    .param p13    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/common/m0;",
            "Ljava/lang/String;",
            "JJJJ",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Landroidx/media3/exoplayer/dash/manifest/j$c;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/i;

    .line 3
    sub-long v1, p6, p4

    .line 5
    const-wide/16 v6, 0x1

    .line 7
    add-long v4, v1, v6

    .line 9
    const/4 v1, 0x0

    .line 10
    move-wide/from16 v2, p4

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/dash/manifest/i;-><init>(Ljava/lang/String;JJ)V

    .line 15
    new-instance v13, Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 17
    sub-long v1, p10, p8

    .line 19
    add-long v8, v1, v6

    .line 21
    const-wide/16 v2, 0x1

    .line 23
    const-wide/16 v4, 0x0

    .line 25
    move-wide/from16 v6, p8

    .line 27
    move-object v1, v0

    .line 28
    move-object v0, v13

    .line 29
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/dash/manifest/k$e;-><init>(Landroidx/media3/exoplayer/dash/manifest/i;JJJJ)V

    .line 32
    new-instance v1, Landroidx/media3/exoplayer/dash/manifest/b;

    .line 34
    move-object/from16 v2, p3

    .line 36
    invoke-direct {v1, v2}, Landroidx/media3/exoplayer/dash/manifest/b;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-static {v1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 42
    move-result-object v12

    .line 43
    new-instance v8, Landroidx/media3/exoplayer/dash/manifest/j$c;

    .line 45
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 48
    move-result-object v15

    .line 49
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 52
    move-result-object v16

    .line 53
    move-wide/from16 v9, p0

    .line 55
    move-object/from16 v11, p2

    .line 57
    move-object/from16 v14, p12

    .line 59
    move-object/from16 v17, p13

    .line 61
    move-wide/from16 v18, p14

    .line 63
    invoke-direct/range {v8 .. v19}, Landroidx/media3/exoplayer/dash/manifest/j$c;-><init>(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k$e;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;J)V

    .line 66
    return-object v8
.end method


# virtual methods
.method public k()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->m:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public l()Landroidx/media3/exoplayer/dash/h;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->o:Landroidx/media3/exoplayer/dash/manifest/m;

    .line 3
    return-object v0
.end method

.method public m()Landroidx/media3/exoplayer/dash/manifest/i;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/j$c;->n:Landroidx/media3/exoplayer/dash/manifest/i;

    .line 3
    return-object v0
.end method
