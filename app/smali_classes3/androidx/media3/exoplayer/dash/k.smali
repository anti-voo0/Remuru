.class public Landroidx/media3/exoplayer/dash/k;
.super Ljava/lang/Object;
.source "DefaultDashChunkSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/dash/c;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/dash/k$b;,
        Landroidx/media3/exoplayer/dash/k$c;,
        Landroidx/media3/exoplayer/dash/k$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/upstream/o;

.field private final b:Landroidx/media3/exoplayer/dash/b;

.field private final c:[I

.field private final d:I

.field private final e:Landroidx/media3/datasource/o;

.field private final f:J

.field private final g:I

.field private final h:Landroidx/media3/exoplayer/dash/m$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final i:Landroidx/media3/exoplayer/upstream/f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field protected final j:[Landroidx/media3/exoplayer/dash/k$b;

.field private k:Landroidx/media3/exoplayer/trackselection/v;

.field private l:Landroidx/media3/exoplayer/dash/manifest/c;

.field private m:I

.field private n:Ljava/io/IOException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:Z

.field private p:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/chunk/g$a;Landroidx/media3/exoplayer/upstream/o;Landroidx/media3/exoplayer/dash/manifest/c;Landroidx/media3/exoplayer/dash/b;I[ILandroidx/media3/exoplayer/trackselection/v;ILandroidx/media3/datasource/o;JIZLjava/util/List;Landroidx/media3/exoplayer/dash/m$c;Landroidx/media3/exoplayer/analytics/j4;Landroidx/media3/exoplayer/upstream/f;)V
    .locals 19
    .param p15    # Landroidx/media3/exoplayer/dash/m$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p17    # Landroidx/media3/exoplayer/upstream/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/chunk/g$a;",
            "Landroidx/media3/exoplayer/upstream/o;",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            "Landroidx/media3/exoplayer/dash/b;",
            "I[I",
            "Landroidx/media3/exoplayer/trackselection/v;",
            "I",
            "Landroidx/media3/datasource/o;",
            "JIZ",
            "Ljava/util/List<",
            "Landroidx/media3/common/m0;",
            ">;",
            "Landroidx/media3/exoplayer/dash/m$c;",
            "Landroidx/media3/exoplayer/analytics/j4;",
            "Landroidx/media3/exoplayer/upstream/f;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    move-object/from16 v2, p4

    .line 7
    move/from16 v3, p5

    .line 9
    move-object/from16 v4, p7

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    move-object/from16 v5, p2

    .line 16
    iput-object v5, v0, Landroidx/media3/exoplayer/dash/k;->a:Landroidx/media3/exoplayer/upstream/o;

    .line 18
    iput-object v1, v0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 20
    iput-object v2, v0, Landroidx/media3/exoplayer/dash/k;->b:Landroidx/media3/exoplayer/dash/b;

    .line 22
    move-object/from16 v5, p6

    .line 24
    iput-object v5, v0, Landroidx/media3/exoplayer/dash/k;->c:[I

    .line 26
    iput-object v4, v0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 28
    move/from16 v6, p8

    .line 30
    iput v6, v0, Landroidx/media3/exoplayer/dash/k;->d:I

    .line 32
    move-object/from16 v5, p9

    .line 34
    iput-object v5, v0, Landroidx/media3/exoplayer/dash/k;->e:Landroidx/media3/datasource/o;

    .line 36
    iput v3, v0, Landroidx/media3/exoplayer/dash/k;->m:I

    .line 38
    move-wide/from16 v7, p10

    .line 40
    iput-wide v7, v0, Landroidx/media3/exoplayer/dash/k;->f:J

    .line 42
    move/from16 v5, p12

    .line 44
    iput v5, v0, Landroidx/media3/exoplayer/dash/k;->g:I

    .line 46
    move-object/from16 v10, p15

    .line 48
    iput-object v10, v0, Landroidx/media3/exoplayer/dash/k;->h:Landroidx/media3/exoplayer/dash/m$c;

    .line 50
    move-object/from16 v5, p17

    .line 52
    iput-object v5, v0, Landroidx/media3/exoplayer/dash/k;->i:Landroidx/media3/exoplayer/upstream/f;

    .line 54
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 59
    iput-wide v7, v0, Landroidx/media3/exoplayer/dash/k;->p:J

    .line 61
    invoke-virtual {v1, v3}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 64
    move-result-wide v12

    .line 65
    invoke-direct {v0}, Landroidx/media3/exoplayer/dash/k;->n()Ljava/util/ArrayList;

    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 72
    move-result v3

    .line 73
    new-array v3, v3, [Landroidx/media3/exoplayer/dash/k$b;

    .line 75
    iput-object v3, v0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 77
    const/4 v3, 0x0

    .line 78
    move v14, v3

    .line 79
    :goto_0
    iget-object v5, v0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 81
    array-length v5, v5

    .line 82
    if-ge v14, v5, :cond_1

    .line 84
    invoke-interface {v4, v14}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 87
    move-result v5

    .line 88
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    move-result-object v5

    .line 92
    move-object v15, v5

    .line 93
    check-cast v15, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 95
    iget-object v5, v15, Landroidx/media3/exoplayer/dash/manifest/j;->d:Lcom/google/common/collect/k6;

    .line 97
    invoke-virtual {v2, v5}, Landroidx/media3/exoplayer/dash/b;->j(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/b;

    .line 100
    move-result-object v5

    .line 101
    iget-object v7, v0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 103
    new-instance v16, Landroidx/media3/exoplayer/dash/k$b;

    .line 105
    if-eqz v5, :cond_0

    .line 107
    :goto_1
    move-object/from16 v17, v5

    .line 109
    move-object v5, v7

    .line 110
    goto :goto_2

    .line 111
    :cond_0
    iget-object v5, v15, Landroidx/media3/exoplayer/dash/manifest/j;->d:Lcom/google/common/collect/k6;

    .line 113
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object v5

    .line 117
    check-cast v5, Landroidx/media3/exoplayer/dash/manifest/b;

    .line 119
    goto :goto_1

    .line 120
    :goto_2
    iget-object v7, v15, Landroidx/media3/exoplayer/dash/manifest/j;->c:Landroidx/media3/common/m0;

    .line 122
    move/from16 v8, p13

    .line 124
    move-object/from16 v9, p14

    .line 126
    move-object/from16 v11, p16

    .line 128
    move-object/from16 v18, v5

    .line 130
    move-object/from16 v5, p1

    .line 132
    invoke-interface/range {v5 .. v11}, Landroidx/media3/exoplayer/source/chunk/g$a;->e(ILandroidx/media3/common/m0;ZLjava/util/List;Landroidx/media3/extractor/a1;Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/source/chunk/g;

    .line 135
    move-result-object v7

    .line 136
    move-object v5, v15

    .line 137
    move-object/from16 v9, v16

    .line 139
    const-wide/16 v15, 0x0

    .line 141
    move-wide v10, v12

    .line 142
    move-object/from16 v13, v17

    .line 144
    invoke-virtual {v5}, Landroidx/media3/exoplayer/dash/manifest/j;->l()Landroidx/media3/exoplayer/dash/h;

    .line 147
    move-result-object v17

    .line 148
    move-object v12, v5

    .line 149
    move v5, v14

    .line 150
    move-object v14, v7

    .line 151
    invoke-direct/range {v9 .. v17}, Landroidx/media3/exoplayer/dash/k$b;-><init>(JLandroidx/media3/exoplayer/dash/manifest/j;Landroidx/media3/exoplayer/dash/manifest/b;Landroidx/media3/exoplayer/source/chunk/g;JLandroidx/media3/exoplayer/dash/h;)V

    .line 154
    aput-object v9, v18, v5

    .line 156
    add-int/lit8 v14, v5, 0x1

    .line 158
    move/from16 v6, p8

    .line 160
    move-wide v12, v10

    .line 161
    move-object/from16 v10, p15

    .line 163
    goto :goto_0

    .line 164
    :cond_1
    return-void
.end method

.method private j(Landroidx/media3/exoplayer/trackselection/v;Ljava/util/List;)Landroidx/media3/exoplayer/upstream/m$a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/trackselection/v;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;)",
            "Landroidx/media3/exoplayer/upstream/m$a;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p1}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v3, v2, :cond_1

    .line 13
    invoke-interface {p1, v3, v0, v1}, Landroidx/media3/exoplayer/trackselection/v;->b(IJ)Z

    .line 16
    move-result v5

    .line 17
    if-eqz v5, :cond_0

    .line 19
    add-int/lit8 v4, v4, 0x1

    .line 21
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static {p2}, Landroidx/media3/exoplayer/dash/b;->f(Ljava/util/List;)I

    .line 27
    move-result p1

    .line 28
    new-instance v0, Landroidx/media3/exoplayer/upstream/m$a;

    .line 30
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->b:Landroidx/media3/exoplayer/dash/b;

    .line 32
    invoke-virtual {v1, p2}, Landroidx/media3/exoplayer/dash/b;->g(Ljava/util/List;)I

    .line 35
    move-result p2

    .line 36
    sub-int p2, p1, p2

    .line 38
    invoke-direct {v0, p1, p2, v2, v4}, Landroidx/media3/exoplayer/upstream/m$a;-><init>(IIII)V

    .line 41
    return-object v0
.end method

.method private k(JJ)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    iget-boolean v0, v0, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 9
    const/4 v1, 0x0

    .line 10
    aget-object v0, v0, v1

    .line 12
    invoke-virtual {v0}, Landroidx/media3/exoplayer/dash/k$b;->h()J

    .line 15
    move-result-wide v2

    .line 16
    const-wide/16 v4, 0x0

    .line 18
    cmp-long v0, v2, v4

    .line 20
    if-nez v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 25
    aget-object v0, v0, v1

    .line 27
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/dash/k$b;->g(J)J

    .line 30
    move-result-wide v2

    .line 31
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 33
    aget-object v0, v0, v1

    .line 35
    invoke-virtual {v0, v2, v3}, Landroidx/media3/exoplayer/dash/k$b;->i(J)J

    .line 38
    move-result-wide v0

    .line 39
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/dash/k;->m(J)J

    .line 42
    move-result-wide p1

    .line 43
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 46
    move-result-wide p1

    .line 47
    sub-long/2addr p1, p3

    .line 48
    invoke-static {v4, v5, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 51
    move-result-wide p1

    .line 52
    return-wide p1

    .line 53
    :cond_1
    :goto_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 58
    return-wide p1
.end method

.method private l(JLandroidx/media3/exoplayer/dash/manifest/i;Landroidx/media3/exoplayer/dash/k$b;)Landroid/util/Pair;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/exoplayer/dash/manifest/i;",
            "Landroidx/media3/exoplayer/dash/k$b;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x1

    .line 3
    add-long/2addr p1, v0

    .line 4
    invoke-virtual {p4}, Landroidx/media3/exoplayer/dash/k$b;->h()J

    .line 7
    move-result-wide v0

    .line 8
    cmp-long v0, p1, v0

    .line 10
    if-ltz v0, :cond_0

    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p4, p1, p2}, Landroidx/media3/exoplayer/dash/k$b;->l(J)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 17
    move-result-object p1

    .line 18
    iget-object p2, p4, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 20
    iget-object p2, p2, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 22
    invoke-virtual {p3, p2}, Landroidx/media3/exoplayer/dash/manifest/i;->b(Ljava/lang/String;)Landroid/net/Uri;

    .line 25
    move-result-object p2

    .line 26
    iget-object p3, p4, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 28
    iget-object p3, p3, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 30
    invoke-virtual {p1, p3}, Landroidx/media3/exoplayer/dash/manifest/i;->b(Ljava/lang/String;)Landroid/net/Uri;

    .line 33
    move-result-object p3

    .line 34
    invoke-static {p2, p3}, Landroidx/media3/common/util/i1;->a(Landroid/net/Uri;Landroid/net/Uri;)Ljava/lang/String;

    .line 37
    move-result-object p2

    .line 38
    new-instance p3, Ljava/lang/StringBuilder;

    .line 40
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    iget-wide v0, p1, Landroidx/media3/exoplayer/dash/manifest/i;->a:J

    .line 45
    const-string p4, "-"

    .line 47
    invoke-static {p3, v0, v1, p4}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 50
    move-result-object p3

    .line 51
    iget-wide v0, p1, Landroidx/media3/exoplayer/dash/manifest/i;->b:J

    .line 53
    const-wide/16 v2, -0x1

    .line 55
    cmp-long p4, v0, v2

    .line 57
    if-eqz p4, :cond_1

    .line 59
    invoke-static {p3}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    move-result-object p3

    .line 63
    iget-wide v0, p1, Landroidx/media3/exoplayer/dash/manifest/i;->a:J

    .line 65
    iget-wide v2, p1, Landroidx/media3/exoplayer/dash/manifest/i;->b:J

    .line 67
    add-long/2addr v0, v2

    .line 68
    invoke-virtual {p3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    move-result-object p3

    .line 75
    :cond_1
    new-instance p1, Landroid/util/Pair;

    .line 77
    invoke-direct {p1, p2, p3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    return-object p1
.end method

.method private m(J)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    iget-wide v1, v0, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 5
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    cmp-long v5, v1, v3

    .line 12
    if-nez v5, :cond_0

    .line 14
    return-wide v3

    .line 15
    :cond_0
    iget v3, p0, Landroidx/media3/exoplayer/dash/k;->m:I

    .line 17
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 20
    move-result-object v0

    .line 21
    iget-wide v3, v0, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 23
    add-long/2addr v1, v3

    .line 24
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 27
    move-result-wide v0

    .line 28
    sub-long/2addr p1, v0

    .line 29
    return-wide p1
.end method

.method private n()Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/dash/manifest/j;",
            ">;"
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "manifest",
            "adaptationSetIndices"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/dash/k;->m:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/k;->c:[I

    .line 18
    array-length v3, v2

    .line 19
    const/4 v4, 0x0

    .line 20
    :goto_0
    if-ge v4, v3, :cond_0

    .line 22
    aget v5, v2, v4

    .line 24
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v5

    .line 28
    check-cast v5, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 30
    iget-object v5, v5, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 32
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 35
    add-int/lit8 v4, v4, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-object v1
.end method

.method private o(Landroidx/media3/exoplayer/dash/k$b;Landroidx/media3/exoplayer/source/chunk/n;JJJ)J
    .locals 0
    .param p2    # Landroidx/media3/exoplayer/source/chunk/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/chunk/n;->g()J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1

    .line 8
    :cond_0
    invoke-virtual {p1, p3, p4}, Landroidx/media3/exoplayer/dash/k$b;->j(J)J

    .line 11
    move-result-wide p3

    .line 12
    invoke-static/range {p3 .. p8}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 15
    move-result-wide p1

    .line 16
    return-wide p1
.end method

.method private r(I)Landroidx/media3/exoplayer/dash/k$b;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 3
    aget-object v0, v0, p1

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->b:Landroidx/media3/exoplayer/dash/b;

    .line 7
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/k$b;->b:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 9
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/j;->d:Lcom/google/common/collect/k6;

    .line 11
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/dash/b;->j(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/b;

    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 19
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/dash/manifest/b;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 25
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/dash/k$b;->d(Landroidx/media3/exoplayer/dash/manifest/b;)Landroidx/media3/exoplayer/dash/k$b;

    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 31
    aput-object v0, v1, p1

    .line 33
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/source/chunk/f;ZLandroidx/media3/exoplayer/upstream/m$d;Landroidx/media3/exoplayer/upstream/m;)Z
    .locals 5

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    goto/16 :goto_1

    .line 5
    :cond_0
    iget-object p2, p0, Landroidx/media3/exoplayer/dash/k;->h:Landroidx/media3/exoplayer/dash/m$c;

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p2, :cond_1

    .line 10
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/dash/m$c;->k(Landroidx/media3/exoplayer/source/chunk/f;)Z

    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 19
    iget-boolean p2, p2, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 21
    if-nez p2, :cond_2

    .line 23
    instance-of p2, p1, Landroidx/media3/exoplayer/source/chunk/n;

    .line 25
    if-eqz p2, :cond_2

    .line 27
    iget-object p2, p3, Landroidx/media3/exoplayer/upstream/m$d;->c:Ljava/io/IOException;

    .line 29
    instance-of v1, p2, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 31
    if-eqz v1, :cond_2

    .line 33
    check-cast p2, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 35
    iget p2, p2, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->h:I

    .line 37
    const/16 v1, 0x194

    .line 39
    if-ne p2, v1, :cond_2

    .line 41
    iget-object p2, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 43
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 45
    iget-object v2, p1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 47
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/trackselection/b0;->p(Landroidx/media3/common/m0;)I

    .line 50
    move-result v1

    .line 51
    aget-object p2, p2, v1

    .line 53
    invoke-virtual {p2}, Landroidx/media3/exoplayer/dash/k$b;->h()J

    .line 56
    move-result-wide v1

    .line 57
    const-wide/16 v3, -0x1

    .line 59
    cmp-long v3, v1, v3

    .line 61
    if-eqz v3, :cond_2

    .line 63
    const-wide/16 v3, 0x0

    .line 65
    cmp-long v3, v1, v3

    .line 67
    if-eqz v3, :cond_2

    .line 69
    invoke-virtual {p2}, Landroidx/media3/exoplayer/dash/k$b;->f()J

    .line 72
    move-result-wide v3

    .line 73
    add-long/2addr v3, v1

    .line 74
    const-wide/16 v1, 0x1

    .line 76
    sub-long/2addr v3, v1

    .line 77
    move-object p2, p1

    .line 78
    check-cast p2, Landroidx/media3/exoplayer/source/chunk/n;

    .line 80
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/chunk/n;->g()J

    .line 83
    move-result-wide v1

    .line 84
    cmp-long p2, v1, v3

    .line 86
    if-lez p2, :cond_2

    .line 88
    iput-boolean v0, p0, Landroidx/media3/exoplayer/dash/k;->o:Z

    .line 90
    return v0

    .line 91
    :cond_2
    iget-object p2, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 93
    iget-object v1, p1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 95
    invoke-interface {p2, v1}, Landroidx/media3/exoplayer/trackselection/b0;->p(Landroidx/media3/common/m0;)I

    .line 98
    move-result p2

    .line 99
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 101
    aget-object p2, v1, p2

    .line 103
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->b:Landroidx/media3/exoplayer/dash/b;

    .line 105
    iget-object v2, p2, Landroidx/media3/exoplayer/dash/k$b;->b:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 107
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/j;->d:Lcom/google/common/collect/k6;

    .line 109
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/dash/b;->j(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/b;

    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_3

    .line 115
    iget-object v2, p2, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 117
    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/dash/manifest/b;->equals(Ljava/lang/Object;)Z

    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_3

    .line 123
    :goto_0
    return v0

    .line 124
    :cond_3
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 126
    iget-object v2, p2, Landroidx/media3/exoplayer/dash/k$b;->b:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 128
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/j;->d:Lcom/google/common/collect/k6;

    .line 130
    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/dash/k;->j(Landroidx/media3/exoplayer/trackselection/v;Ljava/util/List;)Landroidx/media3/exoplayer/upstream/m$a;

    .line 133
    move-result-object v1

    .line 134
    const/4 v2, 0x2

    .line 135
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/upstream/m$a;->a(I)Z

    .line 138
    move-result v3

    .line 139
    if-nez v3, :cond_4

    .line 141
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/upstream/m$a;->a(I)Z

    .line 144
    move-result v3

    .line 145
    if-nez v3, :cond_4

    .line 147
    goto :goto_1

    .line 148
    :cond_4
    invoke-interface {p4, v1, p3}, Landroidx/media3/exoplayer/upstream/m;->b(Landroidx/media3/exoplayer/upstream/m$a;Landroidx/media3/exoplayer/upstream/m$d;)Landroidx/media3/exoplayer/upstream/m$b;

    .line 151
    move-result-object p3

    .line 152
    if-eqz p3, :cond_7

    .line 154
    iget p4, p3, Landroidx/media3/exoplayer/upstream/m$b;->a:I

    .line 156
    invoke-virtual {v1, p4}, Landroidx/media3/exoplayer/upstream/m$a;->a(I)Z

    .line 159
    move-result p4

    .line 160
    if-nez p4, :cond_5

    .line 162
    goto :goto_1

    .line 163
    :cond_5
    iget p4, p3, Landroidx/media3/exoplayer/upstream/m$b;->a:I

    .line 165
    if-ne p4, v2, :cond_6

    .line 167
    iget-object p2, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 169
    iget-object p1, p1, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 171
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/trackselection/b0;->p(Landroidx/media3/common/m0;)I

    .line 174
    move-result p1

    .line 175
    iget-wide p3, p3, Landroidx/media3/exoplayer/upstream/m$b;->b:J

    .line 177
    invoke-interface {p2, p1, p3, p4}, Landroidx/media3/exoplayer/trackselection/v;->f(IJ)Z

    .line 180
    move-result p1

    .line 181
    return p1

    .line 182
    :cond_6
    if-ne p4, v0, :cond_7

    .line 184
    iget-object p1, p0, Landroidx/media3/exoplayer/dash/k;->b:Landroidx/media3/exoplayer/dash/b;

    .line 186
    iget-object p2, p2, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 188
    iget-wide p3, p3, Landroidx/media3/exoplayer/upstream/m$b;->b:J

    .line 190
    invoke-virtual {p1, p2, p3, p4}, Landroidx/media3/exoplayer/dash/b;->e(Landroidx/media3/exoplayer/dash/manifest/b;J)V

    .line 193
    return v0

    .line 194
    :cond_7
    :goto_1
    const/4 p1, 0x0

    .line 195
    return p1
.end method

.method public b()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->n:Ljava/io/IOException;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->a:Landroidx/media3/exoplayer/upstream/o;

    .line 7
    invoke-interface {v0}, Landroidx/media3/exoplayer/upstream/o;->b()V

    .line 10
    return-void

    .line 11
    :cond_0
    throw v0
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 16

    .prologue
    .line 1
    move-wide/from16 v1, p1

    .line 3
    move-object/from16 v7, p0

    .line 5
    iget-object v0, v7, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 7
    array-length v3, v0

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    if-ge v4, v3, :cond_4

    .line 11
    aget-object v5, v0, v4

    .line 13
    iget-object v6, v5, Landroidx/media3/exoplayer/dash/k$b;->d:Landroidx/media3/exoplayer/dash/h;

    .line 15
    if-eqz v6, :cond_3

    .line 17
    invoke-virtual {v5}, Landroidx/media3/exoplayer/dash/k$b;->h()J

    .line 20
    move-result-wide v8

    .line 21
    const-wide/16 v10, 0x0

    .line 23
    cmp-long v6, v8, v10

    .line 25
    if-nez v6, :cond_0

    .line 27
    goto :goto_3

    .line 28
    :cond_0
    invoke-virtual {v5, v1, v2}, Landroidx/media3/exoplayer/dash/k$b;->j(J)J

    .line 31
    move-result-wide v3

    .line 32
    move-wide v10, v3

    .line 33
    invoke-virtual {v5, v10, v11}, Landroidx/media3/exoplayer/dash/k$b;->k(J)J

    .line 36
    move-result-wide v3

    .line 37
    cmp-long v0, v3, v1

    .line 39
    if-gez v0, :cond_2

    .line 41
    const-wide/16 v12, -0x1

    .line 43
    cmp-long v0, v8, v12

    .line 45
    const-wide/16 v12, 0x1

    .line 47
    if-eqz v0, :cond_1

    .line 49
    invoke-virtual {v5}, Landroidx/media3/exoplayer/dash/k$b;->f()J

    .line 52
    move-result-wide v14

    .line 53
    add-long/2addr v14, v8

    .line 54
    sub-long/2addr v14, v12

    .line 55
    cmp-long v0, v10, v14

    .line 57
    if-gez v0, :cond_2

    .line 59
    :cond_1
    add-long v8, v10, v12

    .line 61
    invoke-virtual {v5, v8, v9}, Landroidx/media3/exoplayer/dash/k$b;->k(J)J

    .line 64
    move-result-wide v5

    .line 65
    :goto_1
    move-object/from16 v0, p3

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    move-wide v5, v3

    .line 69
    goto :goto_1

    .line 70
    :goto_2
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/o5;->a(JJJ)J

    .line 73
    move-result-wide v0

    .line 74
    return-wide v0

    .line 75
    :cond_3
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 77
    move-wide/from16 v1, p1

    .line 79
    goto :goto_0

    .line 80
    :cond_4
    return-wide p1
.end method

.method public d(Landroidx/media3/exoplayer/source/chunk/f;)V
    .locals 7

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/media3/exoplayer/source/chunk/m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/chunk/m;

    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 10
    iget-object v0, v0, Landroidx/media3/exoplayer/source/chunk/f;->d:Landroidx/media3/common/m0;

    .line 12
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/trackselection/b0;->p(Landroidx/media3/common/m0;)I

    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 18
    aget-object v1, v1, v0

    .line 20
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/k$b;->d:Landroidx/media3/exoplayer/dash/h;

    .line 22
    if-nez v2, :cond_0

    .line 24
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/k$b;->a:Landroidx/media3/exoplayer/source/chunk/g;

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-interface {v2}, Landroidx/media3/exoplayer/source/chunk/g;->c()Landroidx/media3/extractor/g;

    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_0

    .line 35
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 37
    new-instance v4, Landroidx/media3/exoplayer/dash/j;

    .line 39
    iget-object v5, v1, Landroidx/media3/exoplayer/dash/k$b;->b:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 41
    iget-wide v5, v5, Landroidx/media3/exoplayer/dash/manifest/j;->e:J

    .line 43
    invoke-direct {v4, v2, v5, v6}, Landroidx/media3/exoplayer/dash/j;-><init>(Landroidx/media3/extractor/g;J)V

    .line 46
    invoke-virtual {v1, v4}, Landroidx/media3/exoplayer/dash/k$b;->c(Landroidx/media3/exoplayer/dash/h;)Landroidx/media3/exoplayer/dash/k$b;

    .line 49
    move-result-object v1

    .line 50
    aput-object v1, v3, v0

    .line 52
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->h:Landroidx/media3/exoplayer/dash/m$c;

    .line 54
    if-eqz v0, :cond_1

    .line 56
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/dash/m$c;->j(Landroidx/media3/exoplayer/source/chunk/f;)V

    .line 59
    :cond_1
    return-void
.end method

.method public e(Landroidx/media3/exoplayer/w3;JLjava/util/List;Landroidx/media3/exoplayer/source/chunk/h;)V
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/w3;",
            "J",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;",
            "Landroidx/media3/exoplayer/source/chunk/h;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v9, p1

    .line 5
    move-object/from16 v15, p5

    .line 7
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/k;->n:Ljava/io/IOException;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v10, v9, Landroidx/media3/exoplayer/w3;->a:J

    .line 14
    sub-long v19, p2, v10

    .line 16
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 18
    iget-wide v1, v1, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 20
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 23
    move-result-wide v1

    .line 24
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 26
    iget v4, v0, Landroidx/media3/exoplayer/dash/k;->m:I

    .line 28
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 31
    move-result-object v3

    .line 32
    iget-wide v3, v3, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 34
    invoke-static {v3, v4}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 37
    move-result-wide v3

    .line 38
    add-long/2addr v3, v1

    .line 39
    add-long v3, v3, p2

    .line 41
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/k;->h:Landroidx/media3/exoplayer/dash/m$c;

    .line 43
    if-eqz v1, :cond_1

    .line 45
    iget-object v1, v1, Landroidx/media3/exoplayer/dash/m$c;->h:Landroidx/media3/exoplayer/dash/m;

    .line 47
    invoke-virtual {v1, v3, v4}, Landroidx/media3/exoplayer/dash/m;->j(J)Z

    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_1

    .line 53
    :goto_0
    return-void

    .line 54
    :cond_1
    iget-wide v1, v0, Landroidx/media3/exoplayer/dash/k;->f:J

    .line 56
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->G0(J)J

    .line 59
    move-result-wide v1

    .line 60
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 63
    move-result-wide v12

    .line 64
    invoke-direct {v0, v12, v13}, Landroidx/media3/exoplayer/dash/k;->m(J)J

    .line 67
    move-result-wide v16

    .line 68
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    .line 71
    move-result v1

    .line 72
    const/4 v14, 0x1

    .line 73
    const/16 v25, 0x0

    .line 75
    if-eqz v1, :cond_2

    .line 77
    move-object/from16 v1, p4

    .line 79
    move-object/from16 v2, v25

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    move-object/from16 v1, p4

    .line 84
    invoke-static {v1, v14}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 87
    move-result-object v2

    .line 88
    check-cast v2, Landroidx/media3/exoplayer/source/chunk/n;

    .line 90
    :goto_1
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 92
    invoke-interface {v3}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 95
    move-result v3

    .line 96
    new-array v4, v3, [Landroidx/media3/exoplayer/source/chunk/o;

    .line 98
    const/16 v26, 0x0

    .line 100
    move/from16 v5, v26

    .line 102
    :goto_2
    if-ge v5, v3, :cond_5

    .line 104
    iget-object v6, v0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 106
    aget-object v6, v6, v5

    .line 108
    iget-object v7, v6, Landroidx/media3/exoplayer/dash/k$b;->d:Landroidx/media3/exoplayer/dash/h;

    .line 110
    if-nez v7, :cond_3

    .line 112
    sget-object v6, Landroidx/media3/exoplayer/source/chunk/o;->a:Landroidx/media3/exoplayer/source/chunk/o;

    .line 114
    aput-object v6, v4, v5

    .line 116
    move-object v8, v0

    .line 117
    move-object/from16 v28, v2

    .line 119
    move/from16 v18, v3

    .line 121
    move-object/from16 v24, v4

    .line 123
    move/from16 v27, v14

    .line 125
    move-wide/from16 v29, v16

    .line 127
    move v14, v5

    .line 128
    goto :goto_3

    .line 129
    :cond_3
    invoke-virtual {v6, v12, v13}, Landroidx/media3/exoplayer/dash/k$b;->e(J)J

    .line 132
    move-result-wide v7

    .line 133
    move-wide/from16 v21, v7

    .line 135
    invoke-virtual {v6, v12, v13}, Landroidx/media3/exoplayer/dash/k$b;->g(J)J

    .line 138
    move-result-wide v7

    .line 139
    move/from16 v18, v3

    .line 141
    move-object/from16 v24, v4

    .line 143
    move-object v1, v6

    .line 144
    move/from16 v27, v14

    .line 146
    move-wide/from16 v3, p2

    .line 148
    move v14, v5

    .line 149
    move-wide/from16 v5, v21

    .line 151
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/k;->o(Landroidx/media3/exoplayer/dash/k$b;Landroidx/media3/exoplayer/source/chunk/n;JJJ)J

    .line 154
    move-result-wide v21

    .line 155
    move-wide/from16 v31, v7

    .line 157
    move-object v8, v0

    .line 158
    move-wide/from16 v0, v31

    .line 160
    move-object/from16 v28, v2

    .line 162
    cmp-long v2, v21, v5

    .line 164
    if-gez v2, :cond_4

    .line 166
    sget-object v0, Landroidx/media3/exoplayer/source/chunk/o;->a:Landroidx/media3/exoplayer/source/chunk/o;

    .line 168
    aput-object v0, v24, v14

    .line 170
    move-wide/from16 v29, v16

    .line 172
    goto :goto_3

    .line 173
    :cond_4
    move-wide v4, v0

    .line 174
    invoke-direct {v8, v14}, Landroidx/media3/exoplayer/dash/k;->r(I)Landroidx/media3/exoplayer/dash/k$b;

    .line 177
    move-result-object v1

    .line 178
    new-instance v0, Landroidx/media3/exoplayer/dash/k$c;

    .line 180
    move-wide/from16 v6, v16

    .line 182
    move-wide/from16 v2, v21

    .line 184
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/dash/k$c;-><init>(Landroidx/media3/exoplayer/dash/k$b;JJJ)V

    .line 187
    move-wide/from16 v29, v6

    .line 189
    aput-object v0, v24, v14

    .line 191
    :goto_3
    add-int/lit8 v5, v14, 0x1

    .line 193
    move-object/from16 v1, p4

    .line 195
    move-object v0, v8

    .line 196
    move/from16 v3, v18

    .line 198
    move-object/from16 v4, v24

    .line 200
    move/from16 v14, v27

    .line 202
    move-object/from16 v2, v28

    .line 204
    move-wide/from16 v16, v29

    .line 206
    goto :goto_2

    .line 207
    :cond_5
    move-object v8, v0

    .line 208
    move-object/from16 v28, v2

    .line 210
    move-object/from16 v24, v4

    .line 212
    move/from16 v27, v14

    .line 214
    move-wide/from16 v29, v16

    .line 216
    invoke-direct {v8, v12, v13, v10, v11}, Landroidx/media3/exoplayer/dash/k;->k(JJ)J

    .line 219
    move-result-wide v21

    .line 220
    iget-object v0, v8, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 222
    move-object/from16 v23, p4

    .line 224
    move-object/from16 v16, v0

    .line 226
    move-wide/from16 v17, v10

    .line 228
    invoke-interface/range {v16 .. v24}, Landroidx/media3/exoplayer/trackselection/v;->r(JJJLjava/util/List;[Landroidx/media3/exoplayer/source/chunk/o;)V

    .line 231
    move-wide/from16 v0, v19

    .line 233
    iget-object v2, v8, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 235
    invoke-interface {v2}, Landroidx/media3/exoplayer/trackselection/v;->c()I

    .line 238
    move-result v2

    .line 239
    iget-object v3, v8, Landroidx/media3/exoplayer/dash/k;->i:Landroidx/media3/exoplayer/upstream/f;

    .line 241
    const-wide/16 v4, 0x0

    .line 243
    if-nez v3, :cond_6

    .line 245
    move-object/from16 v14, v25

    .line 247
    goto :goto_4

    .line 248
    :cond_6
    new-instance v3, Landroidx/media3/exoplayer/upstream/h$f;

    .line 250
    iget-object v6, v8, Landroidx/media3/exoplayer/dash/k;->i:Landroidx/media3/exoplayer/upstream/f;

    .line 252
    const-string v7, "d"

    .line 254
    invoke-direct {v3, v6, v7}, Landroidx/media3/exoplayer/upstream/h$f;-><init>(Landroidx/media3/exoplayer/upstream/f;Ljava/lang/String;)V

    .line 257
    iget-object v6, v8, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 259
    invoke-virtual {v3, v6}, Landroidx/media3/exoplayer/upstream/h$f;->n(Landroidx/media3/exoplayer/trackselection/v;)Landroidx/media3/exoplayer/upstream/h$f;

    .line 262
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 265
    move-result-wide v0

    .line 266
    invoke-virtual {v3, v0, v1}, Landroidx/media3/exoplayer/upstream/h$f;->e(J)Landroidx/media3/exoplayer/upstream/h$f;

    .line 269
    iget v0, v9, Landroidx/media3/exoplayer/w3;->b:F

    .line 271
    invoke-virtual {v3, v0}, Landroidx/media3/exoplayer/upstream/h$f;->m(F)Landroidx/media3/exoplayer/upstream/h$f;

    .line 274
    iget-object v0, v8, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 276
    iget-boolean v0, v0, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 278
    invoke-virtual {v3, v0}, Landroidx/media3/exoplayer/upstream/h$f;->i(Z)Landroidx/media3/exoplayer/upstream/h$f;

    .line 281
    iget-wide v0, v8, Landroidx/media3/exoplayer/dash/k;->p:J

    .line 283
    invoke-virtual {v9, v0, v1}, Landroidx/media3/exoplayer/w3;->b(J)Z

    .line 286
    move-result v0

    .line 287
    invoke-virtual {v3, v0}, Landroidx/media3/exoplayer/upstream/h$f;->g(Z)Landroidx/media3/exoplayer/upstream/h$f;

    .line 290
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    .line 293
    move-result v0

    .line 294
    invoke-virtual {v3, v0}, Landroidx/media3/exoplayer/upstream/h$f;->h(Z)Landroidx/media3/exoplayer/upstream/h$f;

    .line 297
    move-object v14, v3

    .line 298
    :goto_4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 301
    move-result-wide v0

    .line 302
    iput-wide v0, v8, Landroidx/media3/exoplayer/dash/k;->p:J

    .line 304
    invoke-direct {v8, v2}, Landroidx/media3/exoplayer/dash/k;->r(I)Landroidx/media3/exoplayer/dash/k$b;

    .line 307
    move-result-object v1

    .line 308
    iget-object v0, v1, Landroidx/media3/exoplayer/dash/k$b;->a:Landroidx/media3/exoplayer/source/chunk/g;

    .line 310
    if-eqz v0, :cond_9

    .line 312
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/k$b;->b:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 314
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/chunk/g;->e()[Landroidx/media3/common/m0;

    .line 317
    move-result-object v0

    .line 318
    if-nez v0, :cond_7

    .line 320
    invoke-virtual {v2}, Landroidx/media3/exoplayer/dash/manifest/j;->n()Landroidx/media3/exoplayer/dash/manifest/i;

    .line 323
    move-result-object v0

    .line 324
    move-object v6, v0

    .line 325
    goto :goto_5

    .line 326
    :cond_7
    move-object/from16 v6, v25

    .line 328
    :goto_5
    iget-object v0, v1, Landroidx/media3/exoplayer/dash/k$b;->d:Landroidx/media3/exoplayer/dash/h;

    .line 330
    if-nez v0, :cond_8

    .line 332
    invoke-virtual {v2}, Landroidx/media3/exoplayer/dash/manifest/j;->m()Landroidx/media3/exoplayer/dash/manifest/i;

    .line 335
    move-result-object v25

    .line 336
    :cond_8
    move-object/from16 v7, v25

    .line 338
    if-nez v6, :cond_a

    .line 340
    if-eqz v7, :cond_9

    .line 342
    goto :goto_6

    .line 343
    :cond_9
    move-object v0, v8

    .line 344
    goto :goto_7

    .line 345
    :cond_a
    :goto_6
    iget-object v2, v8, Landroidx/media3/exoplayer/dash/k;->e:Landroidx/media3/datasource/o;

    .line 347
    iget-object v0, v8, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 349
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 352
    move-result-object v3

    .line 353
    iget-object v0, v8, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 355
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->v()I

    .line 358
    move-result v4

    .line 359
    iget-object v0, v8, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 361
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/v;->t()Ljava/lang/Object;

    .line 364
    move-result-object v5

    .line 365
    move-object v0, v8

    .line 366
    move-object v8, v14

    .line 367
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/k;->p(Landroidx/media3/exoplayer/dash/k$b;Landroidx/media3/datasource/o;Landroidx/media3/common/m0;ILjava/lang/Object;Landroidx/media3/exoplayer/dash/manifest/i;Landroidx/media3/exoplayer/dash/manifest/i;Landroidx/media3/exoplayer/upstream/h$f;)Landroidx/media3/exoplayer/source/chunk/f;

    .line 370
    move-result-object v1

    .line 371
    iput-object v1, v15, Landroidx/media3/exoplayer/source/chunk/h;->a:Landroidx/media3/exoplayer/source/chunk/f;

    .line 373
    return-void

    .line 374
    :goto_7
    invoke-static {v1}, Landroidx/media3/exoplayer/dash/k$b;->a(Landroidx/media3/exoplayer/dash/k$b;)J

    .line 377
    move-result-wide v9

    .line 378
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 380
    iget-boolean v3, v2, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 382
    if-eqz v3, :cond_b

    .line 384
    iget v3, v0, Landroidx/media3/exoplayer/dash/k;->m:I

    .line 386
    invoke-virtual {v2}, Landroidx/media3/exoplayer/dash/manifest/c;->e()I

    .line 389
    move-result v2

    .line 390
    add-int/lit8 v2, v2, -0x1

    .line 392
    if-ne v3, v2, :cond_b

    .line 394
    move/from16 v2, v27

    .line 396
    goto :goto_8

    .line 397
    :cond_b
    move/from16 v2, v26

    .line 399
    :goto_8
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 404
    if-eqz v2, :cond_d

    .line 406
    cmp-long v3, v9, v16

    .line 408
    if-eqz v3, :cond_c

    .line 410
    goto :goto_9

    .line 411
    :cond_c
    move/from16 v3, v26

    .line 413
    goto :goto_a

    .line 414
    :cond_d
    :goto_9
    move/from16 v3, v27

    .line 416
    :goto_a
    invoke-virtual {v1}, Landroidx/media3/exoplayer/dash/k$b;->h()J

    .line 419
    move-result-wide v6

    .line 420
    cmp-long v4, v6, v4

    .line 422
    if-nez v4, :cond_e

    .line 424
    iput-boolean v3, v15, Landroidx/media3/exoplayer/source/chunk/h;->b:Z

    .line 426
    return-void

    .line 427
    :cond_e
    invoke-virtual {v1, v12, v13}, Landroidx/media3/exoplayer/dash/k$b;->e(J)J

    .line 430
    move-result-wide v5

    .line 431
    invoke-virtual {v1, v12, v13}, Landroidx/media3/exoplayer/dash/k$b;->g(J)J

    .line 434
    move-result-wide v7

    .line 435
    if-eqz v2, :cond_10

    .line 437
    invoke-virtual {v1, v7, v8}, Landroidx/media3/exoplayer/dash/k$b;->i(J)J

    .line 440
    move-result-wide v11

    .line 441
    invoke-virtual {v1, v7, v8}, Landroidx/media3/exoplayer/dash/k$b;->k(J)J

    .line 444
    move-result-wide v18

    .line 445
    sub-long v18, v11, v18

    .line 447
    add-long v18, v18, v11

    .line 449
    cmp-long v2, v18, v9

    .line 451
    if-ltz v2, :cond_f

    .line 453
    move/from16 v26, v27

    .line 455
    :cond_f
    and-int v3, v3, v26

    .line 457
    :cond_10
    move v11, v3

    .line 458
    move-object/from16 v2, v28

    .line 460
    move-wide/from16 v3, p2

    .line 462
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/k;->o(Landroidx/media3/exoplayer/dash/k$b;Landroidx/media3/exoplayer/source/chunk/n;JJJ)J

    .line 465
    move-result-wide v12

    .line 466
    cmp-long v2, v12, v5

    .line 468
    if-gez v2, :cond_11

    .line 470
    new-instance v1, Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    .line 472
    invoke-direct {v1}, Landroidx/media3/exoplayer/source/BehindLiveWindowException;-><init>()V

    .line 475
    iput-object v1, v0, Landroidx/media3/exoplayer/dash/k;->n:Ljava/io/IOException;

    .line 477
    return-void

    .line 478
    :cond_11
    cmp-long v2, v12, v7

    .line 480
    if-gtz v2, :cond_16

    .line 482
    iget-boolean v3, v0, Landroidx/media3/exoplayer/dash/k;->o:Z

    .line 484
    if-eqz v3, :cond_12

    .line 486
    if-ltz v2, :cond_12

    .line 488
    goto :goto_d

    .line 489
    :cond_12
    if-eqz v11, :cond_13

    .line 491
    invoke-virtual {v1, v12, v13}, Landroidx/media3/exoplayer/dash/k$b;->k(J)J

    .line 494
    move-result-wide v2

    .line 495
    cmp-long v2, v2, v9

    .line 497
    if-ltz v2, :cond_13

    .line 499
    move/from16 v2, v27

    .line 501
    iput-boolean v2, v15, Landroidx/media3/exoplayer/source/chunk/h;->b:Z

    .line 503
    return-void

    .line 504
    :cond_13
    iget v2, v0, Landroidx/media3/exoplayer/dash/k;->g:I

    .line 506
    int-to-long v2, v2

    .line 507
    sub-long/2addr v7, v12

    .line 508
    const-wide/16 v4, 0x1

    .line 510
    add-long/2addr v7, v4

    .line 511
    invoke-static {v2, v3, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 514
    move-result-wide v2

    .line 515
    long-to-int v2, v2

    .line 516
    cmp-long v3, v9, v16

    .line 518
    if-eqz v3, :cond_14

    .line 520
    const/4 v3, 0x1

    .line 521
    :goto_b
    if-le v2, v3, :cond_14

    .line 523
    int-to-long v6, v2

    .line 524
    add-long/2addr v6, v12

    .line 525
    sub-long/2addr v6, v4

    .line 526
    invoke-virtual {v1, v6, v7}, Landroidx/media3/exoplayer/dash/k$b;->k(J)J

    .line 529
    move-result-wide v6

    .line 530
    cmp-long v6, v6, v9

    .line 532
    if-ltz v6, :cond_14

    .line 534
    add-int/lit8 v2, v2, -0x1

    .line 536
    goto :goto_b

    .line 537
    :cond_14
    move v9, v2

    .line 538
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    .line 541
    move-result v2

    .line 542
    if-eqz v2, :cond_15

    .line 544
    move-wide/from16 v10, p2

    .line 546
    goto :goto_c

    .line 547
    :cond_15
    move-wide/from16 v10, v16

    .line 549
    :goto_c
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/k;->e:Landroidx/media3/datasource/o;

    .line 551
    iget v3, v0, Landroidx/media3/exoplayer/dash/k;->d:I

    .line 553
    iget-object v4, v0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 555
    invoke-interface {v4}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 558
    move-result-object v4

    .line 559
    iget-object v5, v0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 561
    invoke-interface {v5}, Landroidx/media3/exoplayer/trackselection/v;->v()I

    .line 564
    move-result v5

    .line 565
    iget-object v6, v0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 567
    invoke-interface {v6}, Landroidx/media3/exoplayer/trackselection/v;->t()Ljava/lang/Object;

    .line 570
    move-result-object v6

    .line 571
    move-wide v7, v12

    .line 572
    move-wide/from16 v12, v29

    .line 574
    invoke-virtual/range {v0 .. v14}, Landroidx/media3/exoplayer/dash/k;->q(Landroidx/media3/exoplayer/dash/k$b;Landroidx/media3/datasource/o;ILandroidx/media3/common/m0;ILjava/lang/Object;JIJJLandroidx/media3/exoplayer/upstream/h$f;)Landroidx/media3/exoplayer/source/chunk/f;

    .line 577
    move-result-object v1

    .line 578
    iput-object v1, v15, Landroidx/media3/exoplayer/source/chunk/h;->a:Landroidx/media3/exoplayer/source/chunk/f;

    .line 580
    return-void

    .line 581
    :cond_16
    :goto_d
    iput-boolean v11, v15, Landroidx/media3/exoplayer/source/chunk/h;->b:Z

    .line 583
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    return-void
.end method

.method public g(JLjava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->n:Ljava/io/IOException;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 7
    invoke-interface {v0}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    if-ge v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 17
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/v;->l(JLjava/util/List;)I

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_1
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public h(Landroidx/media3/exoplayer/dash/manifest/c;I)V
    .locals 5

    .prologue
    .line 1
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/k;->l:Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    iput p2, p0, Landroidx/media3/exoplayer/dash/k;->m:I

    .line 5
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 8
    move-result-wide p1

    .line 9
    invoke-direct {p0}, Landroidx/media3/exoplayer/dash/k;->n()Ljava/util/ArrayList;

    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 16
    array-length v2, v2

    .line 17
    if-ge v1, v2, :cond_0

    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 21
    invoke-interface {v2, v1}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 31
    iget-object v3, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 33
    aget-object v4, v3, v1

    .line 35
    invoke-virtual {v4, p1, p2, v2}, Landroidx/media3/exoplayer/dash/k$b;->b(JLandroidx/media3/exoplayer/dash/manifest/j;)Landroidx/media3/exoplayer/dash/k$b;

    .line 38
    move-result-object v2

    .line 39
    aput-object v2, v3, v1
    :try_end_0
    .catch Landroidx/media3/exoplayer/source/BehindLiveWindowException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    add-int/lit8 v1, v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception p1

    .line 45
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/k;->n:Ljava/io/IOException;

    .line 47
    :cond_0
    return-void
.end method

.method public i(JLandroidx/media3/exoplayer/source/chunk/f;Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/media3/exoplayer/source/chunk/f;",
            "Ljava/util/List<",
            "+",
            "Landroidx/media3/exoplayer/source/chunk/n;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->n:Ljava/io/IOException;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->k:Landroidx/media3/exoplayer/trackselection/v;

    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/trackselection/v;->j(JLandroidx/media3/exoplayer/source/chunk/f;Ljava/util/List;)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected p(Landroidx/media3/exoplayer/dash/k$b;Landroidx/media3/datasource/o;Landroidx/media3/common/m0;ILjava/lang/Object;Landroidx/media3/exoplayer/dash/manifest/i;Landroidx/media3/exoplayer/dash/manifest/i;Landroidx/media3/exoplayer/upstream/h$f;)Landroidx/media3/exoplayer/source/chunk/f;
    .locals 7
    .param p5    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/exoplayer/dash/manifest/i;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/exoplayer/dash/manifest/i;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Landroidx/media3/exoplayer/upstream/h$f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Lxc/m;
        value = {
            "#1.chunkExtractor"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/dash/k$b;->b:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 3
    if-eqz p6, :cond_1

    .line 5
    iget-object v1, p1, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 7
    iget-object v1, v1, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 9
    invoke-virtual {p6, p7, v1}, Landroidx/media3/exoplayer/dash/manifest/i;->a(Landroidx/media3/exoplayer/dash/manifest/i;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 12
    move-result-object p7

    .line 13
    if-nez p7, :cond_0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    move-object p6, p7

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    iget-object p7, p1, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 24
    iget-object p7, p7, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 30
    move-result-object v2

    .line 31
    invoke-static {v0, p7, p6, v1, v2}, Landroidx/media3/exoplayer/dash/i;->c(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;Landroidx/media3/exoplayer/dash/manifest/i;ILjava/util/Map;)Landroidx/media3/datasource/v;

    .line 34
    move-result-object p6

    .line 35
    if-eqz p8, :cond_2

    .line 37
    const-string p7, "i"

    .line 39
    invoke-virtual {p8, p7}, Landroidx/media3/exoplayer/upstream/h$f;->l(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;

    .line 42
    invoke-virtual {p8}, Landroidx/media3/exoplayer/upstream/h$f;->a()Landroidx/media3/exoplayer/upstream/h;

    .line 45
    move-result-object p7

    .line 46
    invoke-virtual {p7, p6}, Landroidx/media3/exoplayer/upstream/h;->a(Landroidx/media3/datasource/v;)Landroidx/media3/datasource/v;

    .line 49
    move-result-object p6

    .line 50
    :cond_2
    move-object v2, p6

    .line 51
    new-instance v0, Landroidx/media3/exoplayer/source/chunk/m;

    .line 53
    iget-object v6, p1, Landroidx/media3/exoplayer/dash/k$b;->a:Landroidx/media3/exoplayer/source/chunk/g;

    .line 55
    move-object v1, p2

    .line 56
    move-object v3, p3

    .line 57
    move v4, p4

    .line 58
    move-object v5, p5

    .line 59
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/source/chunk/m;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;Landroidx/media3/exoplayer/source/chunk/g;)V

    .line 62
    return-object v0
.end method

.method protected q(Landroidx/media3/exoplayer/dash/k$b;Landroidx/media3/datasource/o;ILandroidx/media3/common/m0;ILjava/lang/Object;JIJJLandroidx/media3/exoplayer/upstream/h$f;)Landroidx/media3/exoplayer/source/chunk/f;
    .locals 23
    .param p6    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p14    # Landroidx/media3/exoplayer/upstream/h$f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-wide/from16 v11, p7

    .line 7
    move-wide/from16 v2, p12

    .line 9
    move-object/from16 v4, p14

    .line 11
    iget-object v5, v1, Landroidx/media3/exoplayer/dash/k$b;->b:Landroidx/media3/exoplayer/dash/manifest/j;

    .line 13
    invoke-virtual {v1, v11, v12}, Landroidx/media3/exoplayer/dash/k$b;->k(J)J

    .line 16
    move-result-wide v7

    .line 17
    invoke-virtual {v1, v11, v12}, Landroidx/media3/exoplayer/dash/k$b;->l(J)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 20
    move-result-object v6

    .line 21
    iget-object v9, v1, Landroidx/media3/exoplayer/dash/k$b;->a:Landroidx/media3/exoplayer/source/chunk/g;

    .line 23
    const/16 v10, 0x8

    .line 25
    if-nez v9, :cond_3

    .line 27
    move v14, v10

    .line 28
    invoke-virtual {v1, v11, v12}, Landroidx/media3/exoplayer/dash/k$b;->i(J)J

    .line 31
    move-result-wide v9

    .line 32
    invoke-virtual {v1, v11, v12, v2, v3}, Landroidx/media3/exoplayer/dash/k$b;->m(JJ)Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 38
    const/4 v13, 0x0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move v13, v14

    .line 41
    :goto_0
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 43
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 45
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 48
    move-result-object v3

    .line 49
    invoke-static {v5, v2, v6, v13, v3}, Landroidx/media3/exoplayer/dash/i;->c(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;Landroidx/media3/exoplayer/dash/manifest/i;ILjava/util/Map;)Landroidx/media3/datasource/v;

    .line 52
    move-result-object v2

    .line 53
    if-eqz v4, :cond_2

    .line 55
    sub-long v13, v9, v7

    .line 57
    invoke-virtual {v4, v13, v14}, Landroidx/media3/exoplayer/upstream/h$f;->f(J)Landroidx/media3/exoplayer/upstream/h$f;

    .line 60
    invoke-direct {v0, v11, v12, v6, v1}, Landroidx/media3/exoplayer/dash/k;->l(JLandroidx/media3/exoplayer/dash/manifest/i;Landroidx/media3/exoplayer/dash/k$b;)Landroid/util/Pair;

    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_1

    .line 66
    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 68
    check-cast v3, Ljava/lang/String;

    .line 70
    invoke-virtual {v4, v3}, Landroidx/media3/exoplayer/upstream/h$f;->j(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;

    .line 73
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 75
    check-cast v1, Ljava/lang/String;

    .line 77
    invoke-virtual {v4, v1}, Landroidx/media3/exoplayer/upstream/h$f;->k(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;

    .line 80
    :cond_1
    invoke-virtual {v4}, Landroidx/media3/exoplayer/upstream/h$f;->a()Landroidx/media3/exoplayer/upstream/h;

    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/upstream/h;->a(Landroidx/media3/datasource/v;)Landroidx/media3/datasource/v;

    .line 87
    move-result-object v2

    .line 88
    :cond_2
    move-object v3, v2

    .line 89
    new-instance v1, Landroidx/media3/exoplayer/source/chunk/s;

    .line 91
    move-object/from16 v14, p4

    .line 93
    move-object/from16 v2, p2

    .line 95
    move/from16 v13, p3

    .line 97
    move-object/from16 v4, p4

    .line 99
    move/from16 v5, p5

    .line 101
    move-object/from16 v6, p6

    .line 103
    invoke-direct/range {v1 .. v14}, Landroidx/media3/exoplayer/source/chunk/s;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJILandroidx/media3/common/m0;)V

    .line 106
    return-object v1

    .line 107
    :cond_3
    move v14, v10

    .line 108
    const/4 v9, 0x1

    .line 109
    move/from16 v15, p9

    .line 111
    move v10, v9

    .line 112
    :goto_1
    if-ge v9, v15, :cond_5

    .line 114
    int-to-long v13, v9

    .line 115
    add-long/2addr v13, v11

    .line 116
    invoke-virtual {v1, v13, v14}, Landroidx/media3/exoplayer/dash/k$b;->l(J)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 119
    move-result-object v13

    .line 120
    iget-object v14, v1, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 122
    iget-object v14, v14, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 124
    invoke-virtual {v6, v13, v14}, Landroidx/media3/exoplayer/dash/manifest/i;->a(Landroidx/media3/exoplayer/dash/manifest/i;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 127
    move-result-object v13

    .line 128
    if-nez v13, :cond_4

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    add-int/lit8 v10, v10, 0x1

    .line 133
    add-int/lit8 v9, v9, 0x1

    .line 135
    move-object v6, v13

    .line 136
    const/16 v14, 0x8

    .line 138
    goto :goto_1

    .line 139
    :cond_5
    :goto_2
    int-to-long v13, v10

    .line 140
    add-long/2addr v13, v11

    .line 141
    const-wide/16 v18, 0x1

    .line 143
    sub-long v13, v13, v18

    .line 145
    move/from16 v17, v10

    .line 147
    const/16 v15, 0x8

    .line 149
    invoke-virtual {v1, v13, v14}, Landroidx/media3/exoplayer/dash/k$b;->i(J)J

    .line 152
    move-result-wide v9

    .line 153
    invoke-static {v1}, Landroidx/media3/exoplayer/dash/k$b;->a(Landroidx/media3/exoplayer/dash/k$b;)J

    .line 156
    move-result-wide v18

    .line 157
    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    .line 162
    cmp-long v22, v18, v20

    .line 164
    if-eqz v22, :cond_6

    .line 166
    cmp-long v22, v18, v9

    .line 168
    if-gtz v22, :cond_6

    .line 170
    goto :goto_3

    .line 171
    :cond_6
    move-wide/from16 v18, v20

    .line 173
    :goto_3
    invoke-virtual {v1, v13, v14, v2, v3}, Landroidx/media3/exoplayer/dash/k$b;->m(JJ)Z

    .line 176
    move-result v2

    .line 177
    if-eqz v2, :cond_7

    .line 179
    const/4 v15, 0x0

    .line 180
    :cond_7
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/k$b;->c:Landroidx/media3/exoplayer/dash/manifest/b;

    .line 182
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 184
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 187
    move-result-object v3

    .line 188
    invoke-static {v5, v2, v6, v15, v3}, Landroidx/media3/exoplayer/dash/i;->c(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;Landroidx/media3/exoplayer/dash/manifest/i;ILjava/util/Map;)Landroidx/media3/datasource/v;

    .line 191
    move-result-object v2

    .line 192
    if-eqz v4, :cond_9

    .line 194
    sub-long v13, v9, v7

    .line 196
    invoke-virtual {v4, v13, v14}, Landroidx/media3/exoplayer/upstream/h$f;->f(J)Landroidx/media3/exoplayer/upstream/h$f;

    .line 199
    invoke-direct {v0, v11, v12, v6, v1}, Landroidx/media3/exoplayer/dash/k;->l(JLandroidx/media3/exoplayer/dash/manifest/i;Landroidx/media3/exoplayer/dash/k$b;)Landroid/util/Pair;

    .line 202
    move-result-object v3

    .line 203
    if-eqz v3, :cond_8

    .line 205
    iget-object v6, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 207
    check-cast v6, Ljava/lang/String;

    .line 209
    invoke-virtual {v4, v6}, Landroidx/media3/exoplayer/upstream/h$f;->j(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;

    .line 212
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 214
    check-cast v3, Ljava/lang/String;

    .line 216
    invoke-virtual {v4, v3}, Landroidx/media3/exoplayer/upstream/h$f;->k(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;

    .line 219
    :cond_8
    invoke-virtual {v4}, Landroidx/media3/exoplayer/upstream/h$f;->a()Landroidx/media3/exoplayer/upstream/h;

    .line 222
    move-result-object v3

    .line 223
    invoke-virtual {v3, v2}, Landroidx/media3/exoplayer/upstream/h;->a(Landroidx/media3/datasource/v;)Landroidx/media3/datasource/v;

    .line 226
    move-result-object v2

    .line 227
    :cond_9
    move-object v3, v2

    .line 228
    iget-wide v4, v5, Landroidx/media3/exoplayer/dash/manifest/j;->e:J

    .line 230
    neg-long v4, v4

    .line 231
    move-object/from16 v2, p4

    .line 233
    iget-object v6, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 235
    invoke-static {v6}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 238
    move-result v6

    .line 239
    if-eqz v6, :cond_a

    .line 241
    add-long/2addr v4, v7

    .line 242
    :cond_a
    new-instance v6, Landroidx/media3/exoplayer/source/chunk/k;

    .line 244
    iget-object v1, v1, Landroidx/media3/exoplayer/dash/k$b;->a:Landroidx/media3/exoplayer/source/chunk/g;

    .line 246
    move-object/from16 v20, v1

    .line 248
    move-object v1, v6

    .line 249
    move-wide v15, v11

    .line 250
    move-wide/from16 v13, v18

    .line 252
    move-object/from16 v6, p6

    .line 254
    move-wide/from16 v11, p10

    .line 256
    move-wide/from16 v18, v4

    .line 258
    move/from16 v5, p5

    .line 260
    move-object v4, v2

    .line 261
    move-object/from16 v2, p2

    .line 263
    invoke-direct/range {v1 .. v20}, Landroidx/media3/exoplayer/source/chunk/k;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/v;Landroidx/media3/common/m0;ILjava/lang/Object;JJJJJIJLandroidx/media3/exoplayer/source/chunk/g;)V

    .line 266
    return-object v1
.end method

.method public release()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/k;->j:[Landroidx/media3/exoplayer/dash/k$b;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 7
    aget-object v3, v0, v2

    .line 9
    iget-object v3, v3, Landroidx/media3/exoplayer/dash/k$b;->a:Landroidx/media3/exoplayer/source/chunk/g;

    .line 11
    if-eqz v3, :cond_0

    .line 13
    invoke-interface {v3}, Landroidx/media3/exoplayer/source/chunk/g;->release()V

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return-void
.end method
