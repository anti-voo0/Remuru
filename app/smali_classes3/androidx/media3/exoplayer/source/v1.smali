.class final Landroidx/media3/exoplayer/source/v1;
.super Ljava/lang/Object;
.source "SingleSampleMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0;
.implements Landroidx/media3/exoplayer/upstream/Loader$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/v1$b;,
        Landroidx/media3/exoplayer/source/v1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/source/r0;",
        "Landroidx/media3/exoplayer/upstream/Loader$b<",
        "Landroidx/media3/exoplayer/source/v1$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final o:Ljava/lang/String;

.field private static final p:I = 0x400


# instance fields
.field private final a:Landroidx/media3/datasource/v;

.field private final b:Landroidx/media3/datasource/o$a;

.field private final c:Landroidx/media3/datasource/m1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:Landroidx/media3/exoplayer/upstream/m;

.field private final e:Landroidx/media3/exoplayer/source/a1$a;

.field private final f:Landroidx/media3/exoplayer/source/f2;

.field private final g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/source/v1$b;",
            ">;"
        }
    .end annotation
.end field

.field private final h:J

.field final i:Landroidx/media3/exoplayer/upstream/Loader;

.field final j:Landroidx/media3/common/m0;

.field final k:Z

.field l:Z

.field m:[B

.field n:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SingleSampleMediaPeriod"

    sput-object v0, Landroidx/media3/exoplayer/source/v1;->o:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/v;Landroidx/media3/datasource/o$a;Landroidx/media3/datasource/m1;Landroidx/media3/common/m0;JLandroidx/media3/exoplayer/upstream/m;Landroidx/media3/exoplayer/source/a1$a;ZLandroidx/media3/exoplayer/util/c;)V
    .locals 0
    .param p3    # Landroidx/media3/datasource/m1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p10    # Landroidx/media3/exoplayer/util/c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/v1;->a:Landroidx/media3/datasource/v;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/v1;->b:Landroidx/media3/datasource/o$a;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/v1;->c:Landroidx/media3/datasource/m1;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/v1;->j:Landroidx/media3/common/m0;

    .line 12
    iput-wide p5, p0, Landroidx/media3/exoplayer/source/v1;->h:J

    .line 14
    iput-object p7, p0, Landroidx/media3/exoplayer/source/v1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 16
    iput-object p8, p0, Landroidx/media3/exoplayer/source/v1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 18
    iput-boolean p9, p0, Landroidx/media3/exoplayer/source/v1;->k:Z

    .line 20
    new-instance p1, Landroidx/media3/exoplayer/source/f2;

    .line 22
    new-instance p2, Landroidx/media3/common/q4;

    .line 24
    filled-new-array {p4}, [Landroidx/media3/common/m0;

    .line 27
    move-result-object p3

    .line 28
    const-string p4, ""

    .line 30
    invoke-direct {p2, p4, p3}, Landroidx/media3/common/q4;-><init>(Ljava/lang/String;[Landroidx/media3/common/m0;)V

    .line 33
    filled-new-array {p2}, [Landroidx/media3/common/q4;

    .line 36
    move-result-object p2

    .line 37
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/source/f2;-><init>([Landroidx/media3/common/q4;)V

    .line 40
    iput-object p1, p0, Landroidx/media3/exoplayer/source/v1;->f:Landroidx/media3/exoplayer/source/f2;

    .line 42
    new-instance p1, Ljava/util/ArrayList;

    .line 44
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 47
    iput-object p1, p0, Landroidx/media3/exoplayer/source/v1;->g:Ljava/util/ArrayList;

    .line 49
    if-eqz p10, :cond_0

    .line 51
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 53
    invoke-direct {p1, p10}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Landroidx/media3/exoplayer/util/c;)V

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    .line 59
    const-string p2, "SingleSampleMediaPeriod"

    .line 61
    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 64
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/v1;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 66
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/v1;)Landroidx/media3/exoplayer/source/a1$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/v1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/v1;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 0

    .prologue
    .line 1
    return-wide p1
.end method

.method public d()J
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/v1;->l:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-wide/high16 v0, -0x8000000000000000L

    .line 7
    return-wide v0

    .line 8
    :cond_0
    const-wide/16 v0, 0x0

    .line 10
    return-wide v0
.end method

.method public e(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 3

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/v1;->l:Z

    .line 3
    if-nez p1, :cond_2

    .line 5
    iget-object p1, p0, Landroidx/media3/exoplayer/source/v1;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 7
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_2

    .line 13
    iget-object p1, p0, Landroidx/media3/exoplayer/source/v1;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 15
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/v1;->b:Landroidx/media3/datasource/o$a;

    .line 24
    invoke-interface {p1}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 27
    move-result-object p1

    .line 28
    iget-object v0, p0, Landroidx/media3/exoplayer/source/v1;->c:Landroidx/media3/datasource/m1;

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-interface {p1, v0}, Landroidx/media3/datasource/o;->k(Landroidx/media3/datasource/m1;)V

    .line 35
    :cond_1
    new-instance v0, Landroidx/media3/exoplayer/source/v1$c;

    .line 37
    iget-object v1, p0, Landroidx/media3/exoplayer/source/v1;->a:Landroidx/media3/datasource/v;

    .line 39
    invoke-direct {v0, v1, p1}, Landroidx/media3/exoplayer/source/v1$c;-><init>(Landroidx/media3/datasource/v;Landroidx/media3/datasource/o;)V

    .line 42
    iget-object p1, p0, Landroidx/media3/exoplayer/source/v1;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 44
    iget-object v1, p0, Landroidx/media3/exoplayer/source/v1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 46
    const/4 v2, 0x1

    .line 47
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 50
    move-result v1

    .line 51
    invoke-virtual {p1, v0, p0, v1}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    .line 54
    return v2

    .line 55
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 56
    return p1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/v1;->l:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/v1;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->k()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 16
    return-wide v0

    .line 17
    :cond_1
    :goto_0
    const-wide/high16 v0, -0x8000000000000000L

    .line 19
    return-wide v0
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
    check-cast p1, Landroidx/media3/exoplayer/source/v1$c;

    .line 3
    invoke-virtual/range {p0 .. p7}, Landroidx/media3/exoplayer/source/v1;->r(Landroidx/media3/exoplayer/source/v1$c;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public j(J)J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/v1;->g:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/source/v1;->g:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/source/v1$b;

    .line 18
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/v1$b;->c()V

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-wide p1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    return-wide v0
.end method

.method public m(Landroidx/media3/exoplayer/source/v1$c;JJZ)V
    .locals 13

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/source/v1$c;->b(Landroidx/media3/exoplayer/source/v1$c;)Landroidx/media3/datasource/k1;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 7
    iget-wide v2, p1, Landroidx/media3/exoplayer/source/v1$c;->a:J

    .line 9
    iget-object v4, p1, Landroidx/media3/exoplayer/source/v1$c;->b:Landroidx/media3/datasource/v;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 18
    move-result-object v6

    .line 19
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->u()J

    .line 22
    move-result-wide v11

    .line 23
    move-wide v7, p2

    .line 24
    move-wide/from16 v9, p4

    .line 26
    invoke-direct/range {v1 .. v12}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 29
    iget-object p1, p0, Landroidx/media3/exoplayer/source/v1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    move-object v2, v1

    .line 35
    iget-object v1, p0, Landroidx/media3/exoplayer/source/v1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 37
    iget-wide v10, p0, Landroidx/media3/exoplayer/source/v1;->h:J

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v3, 0x1

    .line 42
    const/4 v4, -0x1

    .line 43
    const/4 v5, 0x0

    .line 44
    const-wide/16 v8, 0x0

    .line 46
    invoke-virtual/range {v1 .. v11}, Landroidx/media3/exoplayer/source/a1$a;->m(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 49
    return-void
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
    check-cast p1, Landroidx/media3/exoplayer/source/v1$c;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/v1;->t(Landroidx/media3/exoplayer/source/v1$c;JJI)V

    .line 6
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/source/v1$c;JJ)V
    .locals 13

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/source/v1$c;->b(Landroidx/media3/exoplayer/source/v1$c;)Landroidx/media3/datasource/k1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->u()J

    .line 8
    move-result-wide v0

    .line 9
    long-to-int v0, v0

    .line 10
    iput v0, p0, Landroidx/media3/exoplayer/source/v1;->n:I

    .line 12
    invoke-static {p1}, Landroidx/media3/exoplayer/source/v1$c;->d(Landroidx/media3/exoplayer/source/v1$c;)[B

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    iput-object v0, p0, Landroidx/media3/exoplayer/source/v1;->m:[B

    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/v1;->l:Z

    .line 24
    invoke-static {p1}, Landroidx/media3/exoplayer/source/v1$c;->b(Landroidx/media3/exoplayer/source/v1$c;)Landroidx/media3/datasource/k1;

    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Landroidx/media3/exoplayer/source/c0;

    .line 30
    iget-wide v2, p1, Landroidx/media3/exoplayer/source/v1$c;->a:J

    .line 32
    iget-object v4, p1, Landroidx/media3/exoplayer/source/v1$c;->b:Landroidx/media3/datasource/v;

    .line 34
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 37
    move-result-object v5

    .line 38
    invoke-virtual {v0}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 41
    move-result-object v6

    .line 42
    iget p1, p0, Landroidx/media3/exoplayer/source/v1;->n:I

    .line 44
    int-to-long v11, p1

    .line 45
    move-wide v7, p2

    .line 46
    move-wide/from16 v9, p4

    .line 48
    invoke-direct/range {v1 .. v12}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 51
    iget-object p1, p0, Landroidx/media3/exoplayer/source/v1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    move-object v2, v1

    .line 57
    iget-object v1, p0, Landroidx/media3/exoplayer/source/v1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 59
    iget-object v5, p0, Landroidx/media3/exoplayer/source/v1;->j:Landroidx/media3/common/m0;

    .line 61
    iget-wide v10, p0, Landroidx/media3/exoplayer/source/v1;->h:J

    .line 63
    const/4 v6, 0x0

    .line 64
    const/4 v7, 0x0

    .line 65
    const/4 v3, 0x1

    .line 66
    const/4 v4, -0x1

    .line 67
    const-wide/16 v8, 0x0

    .line 69
    invoke-virtual/range {v1 .. v11}, Landroidx/media3/exoplayer/source/a1$a;->p(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 72
    return-void
.end method

.method public p()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/v1;->f:Landroidx/media3/exoplayer/source/f2;

    .line 3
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
    check-cast p1, Landroidx/media3/exoplayer/source/v1$c;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/v1;->m(Landroidx/media3/exoplayer/source/v1$c;JJZ)V

    .line 6
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/v1$c;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 25

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v12, p6

    .line 7
    move/from16 v2, p7

    .line 9
    invoke-static {v1}, Landroidx/media3/exoplayer/source/v1$c;->b(Landroidx/media3/exoplayer/source/v1$c;)Landroidx/media3/datasource/k1;

    .line 12
    move-result-object v3

    .line 13
    new-instance v13, Landroidx/media3/exoplayer/source/c0;

    .line 15
    iget-wide v14, v1, Landroidx/media3/exoplayer/source/v1$c;->a:J

    .line 17
    iget-object v1, v1, Landroidx/media3/exoplayer/source/v1$c;->b:Landroidx/media3/datasource/v;

    .line 19
    invoke-virtual {v3}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 22
    move-result-object v17

    .line 23
    invoke-virtual {v3}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 26
    move-result-object v18

    .line 27
    invoke-virtual {v3}, Landroidx/media3/datasource/k1;->u()J

    .line 30
    move-result-wide v23

    .line 31
    move-wide/from16 v19, p2

    .line 33
    move-wide/from16 v21, p4

    .line 35
    move-object/from16 v16, v1

    .line 37
    invoke-direct/range {v13 .. v24}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 40
    new-instance v14, Landroidx/media3/exoplayer/source/g0;

    .line 42
    iget-object v1, v0, Landroidx/media3/exoplayer/source/v1;->j:Landroidx/media3/common/m0;

    .line 44
    iget-wide v3, v0, Landroidx/media3/exoplayer/source/v1;->h:J

    .line 46
    invoke-static {v3, v4}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 49
    move-result-wide v22

    .line 50
    const/16 v19, 0x0

    .line 52
    const-wide/16 v20, 0x0

    .line 54
    const/4 v15, 0x1

    .line 55
    const/16 v16, -0x1

    .line 57
    const/16 v18, 0x0

    .line 59
    move-object/from16 v17, v1

    .line 61
    invoke-direct/range {v14 .. v23}, Landroidx/media3/exoplayer/source/g0;-><init>(IILandroidx/media3/common/m0;ILjava/lang/Object;JJ)V

    .line 64
    iget-object v1, v0, Landroidx/media3/exoplayer/source/v1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 66
    new-instance v3, Landroidx/media3/exoplayer/upstream/m$d;

    .line 68
    invoke-direct {v3, v13, v14, v12, v2}, Landroidx/media3/exoplayer/upstream/m$d;-><init>(Landroidx/media3/exoplayer/source/c0;Landroidx/media3/exoplayer/source/g0;Ljava/io/IOException;I)V

    .line 71
    invoke-interface {v1, v3}, Landroidx/media3/exoplayer/upstream/m;->c(Landroidx/media3/exoplayer/upstream/m$d;)J

    .line 74
    move-result-wide v3

    .line 75
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 80
    cmp-long v1, v3, v5

    .line 82
    const/4 v5, 0x0

    .line 83
    const/4 v6, 0x1

    .line 84
    if-eqz v1, :cond_1

    .line 86
    iget-object v7, v0, Landroidx/media3/exoplayer/source/v1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 88
    invoke-interface {v7, v6}, Landroidx/media3/exoplayer/upstream/m;->d(I)I

    .line 91
    move-result v7

    .line 92
    if-lt v2, v7, :cond_0

    .line 94
    goto :goto_0

    .line 95
    :cond_0
    move v2, v5

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    :goto_0
    move v2, v6

    .line 98
    :goto_1
    iget-boolean v7, v0, Landroidx/media3/exoplayer/source/v1;->k:Z

    .line 100
    if-eqz v7, :cond_2

    .line 102
    if-eqz v2, :cond_2

    .line 104
    const-string v1, "SingleSampleMediaPeriod"

    .line 106
    const-string v2, "Loading failed, treating as end-of-stream."

    .line 108
    invoke-static {v1, v2, v12}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 111
    iput-boolean v6, v0, Landroidx/media3/exoplayer/source/v1;->l:Z

    .line 113
    sget-object v1, Landroidx/media3/exoplayer/upstream/Loader;->k:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 115
    :goto_2
    move-object v14, v1

    .line 116
    goto :goto_3

    .line 117
    :cond_2
    if-eqz v1, :cond_3

    .line 119
    invoke-static {v5, v3, v4}, Landroidx/media3/exoplayer/upstream/Loader;->i(ZJ)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 122
    move-result-object v1

    .line 123
    goto :goto_2

    .line 124
    :cond_3
    sget-object v1, Landroidx/media3/exoplayer/upstream/Loader;->l:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 126
    goto :goto_2

    .line 127
    :goto_3
    invoke-virtual {v14}, Landroidx/media3/exoplayer/upstream/Loader$c;->c()Z

    .line 130
    move-result v15

    .line 131
    move-object v2, v13

    .line 132
    xor-int/lit8 v13, v15, 0x1

    .line 134
    iget-object v1, v0, Landroidx/media3/exoplayer/source/v1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 136
    iget-object v5, v0, Landroidx/media3/exoplayer/source/v1;->j:Landroidx/media3/common/m0;

    .line 138
    iget-wide v10, v0, Landroidx/media3/exoplayer/source/v1;->h:J

    .line 140
    const/4 v6, 0x0

    .line 141
    const/4 v7, 0x0

    .line 142
    const/4 v3, 0x1

    .line 143
    const/4 v4, -0x1

    .line 144
    const-wide/16 v8, 0x0

    .line 146
    invoke-virtual/range {v1 .. v13}, Landroidx/media3/exoplayer/source/a1$a;->r(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 149
    if-nez v15, :cond_4

    .line 151
    iget-object v1, v0, Landroidx/media3/exoplayer/source/v1;->d:Landroidx/media3/exoplayer/upstream/m;

    .line 153
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    :cond_4
    return-object v14
.end method

.method public s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_3

    .line 5
    aget-object v1, p3, v0

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    aget-object v3, p1, v0

    .line 12
    if-eqz v3, :cond_0

    .line 14
    aget-boolean v3, p2, v0

    .line 16
    if-nez v3, :cond_1

    .line 18
    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/v1;->g:Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 23
    aput-object v2, p3, v0

    .line 25
    :cond_1
    aget-object v1, p3, v0

    .line 27
    if-nez v1, :cond_2

    .line 29
    aget-object v1, p1, v0

    .line 31
    if-eqz v1, :cond_2

    .line 33
    new-instance v1, Landroidx/media3/exoplayer/source/v1$b;

    .line 35
    invoke-direct {v1, p0, v2}, Landroidx/media3/exoplayer/source/v1$b;-><init>(Landroidx/media3/exoplayer/source/v1;Landroidx/media3/exoplayer/source/v1$a;)V

    .line 38
    iget-object v2, p0, Landroidx/media3/exoplayer/source/v1;->g:Ljava/util/ArrayList;

    .line 40
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    aput-object v1, p3, v0

    .line 45
    const/4 v1, 0x1

    .line 46
    aput-boolean v1, p4, v0

    .line 48
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    return-wide p5
.end method

.method public t(Landroidx/media3/exoplayer/source/v1$c;JJI)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-static {v1}, Landroidx/media3/exoplayer/source/v1$c;->b(Landroidx/media3/exoplayer/source/v1$c;)Landroidx/media3/datasource/k1;

    .line 8
    move-result-object v2

    .line 9
    if-nez p6, :cond_0

    .line 11
    new-instance v3, Landroidx/media3/exoplayer/source/c0;

    .line 13
    iget-wide v4, v1, Landroidx/media3/exoplayer/source/v1$c;->a:J

    .line 15
    iget-object v6, v1, Landroidx/media3/exoplayer/source/v1$c;->b:Landroidx/media3/datasource/v;

    .line 17
    move-wide/from16 v7, p2

    .line 19
    invoke-direct/range {v3 .. v8}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;J)V

    .line 22
    move-object v6, v3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v4, Landroidx/media3/exoplayer/source/c0;

    .line 26
    iget-wide v5, v1, Landroidx/media3/exoplayer/source/v1$c;->a:J

    .line 28
    iget-object v7, v1, Landroidx/media3/exoplayer/source/v1$c;->b:Landroidx/media3/datasource/v;

    .line 30
    invoke-virtual {v2}, Landroidx/media3/datasource/k1;->v()Landroid/net/Uri;

    .line 33
    move-result-object v8

    .line 34
    invoke-virtual {v2}, Landroidx/media3/datasource/k1;->w()Ljava/util/Map;

    .line 37
    move-result-object v9

    .line 38
    invoke-virtual {v2}, Landroidx/media3/datasource/k1;->u()J

    .line 41
    move-result-wide v14

    .line 42
    move-wide/from16 v10, p2

    .line 44
    move-wide/from16 v12, p4

    .line 46
    invoke-direct/range {v4 .. v15}, Landroidx/media3/exoplayer/source/c0;-><init>(JLandroidx/media3/datasource/v;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 49
    move-object v6, v4

    .line 50
    :goto_0
    iget-object v5, v0, Landroidx/media3/exoplayer/source/v1;->e:Landroidx/media3/exoplayer/source/a1$a;

    .line 52
    iget-object v9, v0, Landroidx/media3/exoplayer/source/v1;->j:Landroidx/media3/common/m0;

    .line 54
    const-wide/16 v12, 0x0

    .line 56
    iget-wide v14, v0, Landroidx/media3/exoplayer/source/v1;->h:J

    .line 58
    const/4 v7, 0x1

    .line 59
    const/4 v8, -0x1

    .line 60
    const/4 v10, 0x0

    .line 61
    const/4 v11, 0x0

    .line 62
    move/from16 v16, p6

    .line 64
    invoke-virtual/range {v5 .. v16}, Landroidx/media3/exoplayer/source/a1$a;->x(Landroidx/media3/exoplayer/source/c0;IILandroidx/media3/common/m0;ILjava/lang/Object;JJI)V

    .line 67
    return-void
.end method

.method public u()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public v(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 4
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
    check-cast p1, Landroidx/media3/exoplayer/source/v1$c;

    .line 3
    invoke-virtual/range {p0 .. p5}, Landroidx/media3/exoplayer/source/v1;->o(Landroidx/media3/exoplayer/source/v1$c;JJ)V

    .line 6
    return-void
.end method

.method public x(JZ)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public y()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/v1;->i:Landroidx/media3/exoplayer/upstream/Loader;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    .line 7
    return-void
.end method
