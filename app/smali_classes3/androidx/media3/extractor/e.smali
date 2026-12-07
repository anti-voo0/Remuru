.class public abstract Landroidx/media3/extractor/e;
.super Ljava/lang/Object;
.source "BinarySearchSeeker.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/e$f;,
        Landroidx/media3/extractor/e$a;,
        Landroidx/media3/extractor/e$d;,
        Landroidx/media3/extractor/e$c;,
        Landroidx/media3/extractor/e$e;,
        Landroidx/media3/extractor/e$b;
    }
.end annotation


# static fields
.field private static final e:J = 0x40000L


# instance fields
.field protected final a:Landroidx/media3/extractor/e$a;

.field protected final b:Landroidx/media3/extractor/e$f;

.field protected c:Landroidx/media3/extractor/e$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:I


# direct methods
.method protected constructor <init>(Landroidx/media3/extractor/e$d;Landroidx/media3/extractor/e$f;JJJJJJI)V
    .locals 14

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    move-object/from16 v0, p2

    .line 6
    iput-object v0, p0, Landroidx/media3/extractor/e;->b:Landroidx/media3/extractor/e$f;

    .line 8
    move/from16 v0, p15

    .line 10
    iput v0, p0, Landroidx/media3/extractor/e;->d:I

    .line 12
    new-instance v0, Landroidx/media3/extractor/e$a;

    .line 14
    move-object v1, p1

    .line 15
    move-wide/from16 v2, p3

    .line 17
    move-wide/from16 v4, p5

    .line 19
    move-wide/from16 v6, p7

    .line 21
    move-wide/from16 v8, p9

    .line 23
    move-wide/from16 v10, p11

    .line 25
    move-wide/from16 v12, p13

    .line 27
    invoke-direct/range {v0 .. v13}, Landroidx/media3/extractor/e$a;-><init>(Landroidx/media3/extractor/e$d;JJJJJJ)V

    .line 30
    iput-object v0, p0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 32
    return-void
.end method


# virtual methods
.method protected a(J)Landroidx/media3/extractor/e$c;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/media3/extractor/e$c;

    .line 5
    iget-object v2, v0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 7
    move-wide/from16 v3, p1

    .line 9
    invoke-virtual {v2, v3, v4}, Landroidx/media3/extractor/e$a;->p(J)J

    .line 12
    move-result-wide v5

    .line 13
    iget-object v2, v0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 15
    invoke-static {v2}, Landroidx/media3/extractor/e$a;->c(Landroidx/media3/extractor/e$a;)J

    .line 18
    move-result-wide v7

    .line 19
    iget-object v2, v0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 21
    invoke-static {v2}, Landroidx/media3/extractor/e$a;->l(Landroidx/media3/extractor/e$a;)J

    .line 24
    move-result-wide v9

    .line 25
    iget-object v2, v0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 27
    invoke-static {v2}, Landroidx/media3/extractor/e$a;->m(Landroidx/media3/extractor/e$a;)J

    .line 30
    move-result-wide v11

    .line 31
    iget-object v2, v0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 33
    invoke-static {v2}, Landroidx/media3/extractor/e$a;->n(Landroidx/media3/extractor/e$a;)J

    .line 36
    move-result-wide v13

    .line 37
    iget-object v2, v0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 39
    invoke-static {v2}, Landroidx/media3/extractor/e$a;->o(Landroidx/media3/extractor/e$a;)J

    .line 42
    move-result-wide v15

    .line 43
    move-wide v2, v3

    .line 44
    move-wide v4, v5

    .line 45
    move-wide v6, v7

    .line 46
    move-wide v8, v9

    .line 47
    move-wide v10, v11

    .line 48
    move-wide v12, v13

    .line 49
    move-wide v14, v15

    .line 50
    invoke-direct/range {v1 .. v15}, Landroidx/media3/extractor/e$c;-><init>(JJJJJJJ)V

    .line 53
    return-object v1
.end method

.method public final b()Landroidx/media3/extractor/s0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/e;->a:Landroidx/media3/extractor/e$a;

    .line 3
    return-object v0
.end method

.method public c(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/e;->c:Landroidx/media3/extractor/e$c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Landroidx/media3/extractor/e$c;->b(Landroidx/media3/extractor/e$c;)J

    .line 9
    move-result-wide v1

    .line 10
    invoke-static {v0}, Landroidx/media3/extractor/e$c;->c(Landroidx/media3/extractor/e$c;)J

    .line 13
    move-result-wide v3

    .line 14
    invoke-static {v0}, Landroidx/media3/extractor/e$c;->d(Landroidx/media3/extractor/e$c;)J

    .line 17
    move-result-wide v5

    .line 18
    sub-long/2addr v3, v1

    .line 19
    iget v7, p0, Landroidx/media3/extractor/e;->d:I

    .line 21
    int-to-long v7, v7

    .line 22
    cmp-long v3, v3, v7

    .line 24
    const/4 v4, 0x0

    .line 25
    if-gtz v3, :cond_0

    .line 27
    invoke-virtual {p0, v4, v1, v2}, Landroidx/media3/extractor/e;->e(ZJ)V

    .line 30
    invoke-virtual {p0, p1, v1, v2, p2}, Landroidx/media3/extractor/e;->g(Landroidx/media3/extractor/t;JLandroidx/media3/extractor/q0;)I

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_0
    invoke-virtual {p0, p1, v5, v6}, Landroidx/media3/extractor/e;->i(Landroidx/media3/extractor/t;J)Z

    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_1

    .line 41
    invoke-virtual {p0, p1, v5, v6, p2}, Landroidx/media3/extractor/e;->g(Landroidx/media3/extractor/t;JLandroidx/media3/extractor/q0;)I

    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->o()V

    .line 49
    iget-object v1, p0, Landroidx/media3/extractor/e;->b:Landroidx/media3/extractor/e$f;

    .line 51
    invoke-static {v0}, Landroidx/media3/extractor/e$c;->e(Landroidx/media3/extractor/e$c;)J

    .line 54
    move-result-wide v2

    .line 55
    invoke-interface {v1, p1, v2, v3}, Landroidx/media3/extractor/e$f;->a(Landroidx/media3/extractor/t;J)Landroidx/media3/extractor/e$e;

    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->a(Landroidx/media3/extractor/e$e;)I

    .line 62
    move-result v2

    .line 63
    const/4 v3, -0x3

    .line 64
    if-eq v2, v3, :cond_5

    .line 66
    const/4 v3, -0x2

    .line 67
    if-eq v2, v3, :cond_4

    .line 69
    const/4 v3, -0x1

    .line 70
    if-eq v2, v3, :cond_3

    .line 72
    if-nez v2, :cond_2

    .line 74
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->c(Landroidx/media3/extractor/e$e;)J

    .line 77
    move-result-wide v2

    .line 78
    invoke-virtual {p0, p1, v2, v3}, Landroidx/media3/extractor/e;->i(Landroidx/media3/extractor/t;J)Z

    .line 81
    const/4 v0, 0x1

    .line 82
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->c(Landroidx/media3/extractor/e$e;)J

    .line 85
    move-result-wide v2

    .line 86
    invoke-virtual {p0, v0, v2, v3}, Landroidx/media3/extractor/e;->e(ZJ)V

    .line 89
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->c(Landroidx/media3/extractor/e$e;)J

    .line 92
    move-result-wide v0

    .line 93
    invoke-virtual {p0, p1, v0, v1, p2}, Landroidx/media3/extractor/e;->g(Landroidx/media3/extractor/t;JLandroidx/media3/extractor/q0;)I

    .line 96
    move-result p1

    .line 97
    return p1

    .line 98
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 100
    const-string p2, "Invalid case"

    .line 102
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    throw p1

    .line 106
    :cond_3
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->b(Landroidx/media3/extractor/e$e;)J

    .line 109
    move-result-wide v2

    .line 110
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->c(Landroidx/media3/extractor/e$e;)J

    .line 113
    move-result-wide v4

    .line 114
    invoke-static {v0, v2, v3, v4, v5}, Landroidx/media3/extractor/e$c;->f(Landroidx/media3/extractor/e$c;JJ)V

    .line 117
    goto :goto_0

    .line 118
    :cond_4
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->b(Landroidx/media3/extractor/e$e;)J

    .line 121
    move-result-wide v2

    .line 122
    invoke-static {v1}, Landroidx/media3/extractor/e$e;->c(Landroidx/media3/extractor/e$e;)J

    .line 125
    move-result-wide v4

    .line 126
    invoke-static {v0, v2, v3, v4, v5}, Landroidx/media3/extractor/e$c;->g(Landroidx/media3/extractor/e$c;JJ)V

    .line 129
    goto/16 :goto_0

    .line 131
    :cond_5
    invoke-virtual {p0, v4, v5, v6}, Landroidx/media3/extractor/e;->e(ZJ)V

    .line 134
    invoke-virtual {p0, p1, v5, v6, p2}, Landroidx/media3/extractor/e;->g(Landroidx/media3/extractor/t;JLandroidx/media3/extractor/q0;)I

    .line 137
    move-result p1

    .line 138
    return p1
.end method

.method public final d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/e;->c:Landroidx/media3/extractor/e$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method protected final e(ZJ)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/media3/extractor/e;->c:Landroidx/media3/extractor/e$c;

    .line 4
    iget-object p1, p0, Landroidx/media3/extractor/e;->b:Landroidx/media3/extractor/e$f;

    .line 6
    invoke-interface {p1}, Landroidx/media3/extractor/e$f;->b()V

    .line 9
    return-void
.end method

.method protected f(ZJ)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected final g(Landroidx/media3/extractor/t;JLandroidx/media3/extractor/q0;)I
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 4
    move-result-wide v0

    .line 5
    cmp-long p1, p2, v0

    .line 7
    if-nez p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iput-wide p2, p4, Landroidx/media3/extractor/q0;->a:J

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1
.end method

.method public final h(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/e;->c:Landroidx/media3/extractor/e$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/media3/extractor/e$c;->a(Landroidx/media3/extractor/e$c;)J

    .line 8
    move-result-wide v0

    .line 9
    cmp-long v0, v0, p1

    .line 11
    if-nez v0, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/media3/extractor/e;->a(J)Landroidx/media3/extractor/e$c;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/media3/extractor/e;->c:Landroidx/media3/extractor/e$c;

    .line 20
    return-void
.end method

.method protected final i(Landroidx/media3/extractor/t;J)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/media3/extractor/t;->getPosition()J

    .line 4
    move-result-wide v0

    .line 5
    sub-long/2addr p2, v0

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v0, p2, v0

    .line 10
    if-ltz v0, :cond_0

    .line 12
    const-wide/32 v0, 0x40000

    .line 15
    cmp-long v0, p2, v0

    .line 17
    if-gtz v0, :cond_0

    .line 19
    long-to-int p2, p2

    .line 20
    invoke-interface {p1, p2}, Landroidx/media3/extractor/t;->r(I)V

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method
