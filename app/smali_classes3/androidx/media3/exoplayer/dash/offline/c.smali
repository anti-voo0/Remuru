.class public final Landroidx/media3/exoplayer/dash/offline/c;
.super Landroidx/media3/exoplayer/offline/b0;
.source "DashDownloader.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/dash/offline/c$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/offline/b0<",
        "Landroidx/media3/exoplayer/dash/manifest/c;",
        ">;"
    }
.end annotation


# instance fields
.field private final p:Landroidx/media3/exoplayer/dash/b;


# direct methods
.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/exoplayer/dash/offline/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/dash/offline/c;-><init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;)V
    .locals 11
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    new-instance v2, Landroidx/media3/exoplayer/dash/manifest/d;

    invoke-direct {v2}, Landroidx/media3/exoplayer/dash/manifest/d;-><init>()V

    const-wide/16 v7, 0x0

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const-wide/16 v5, 0x4e20

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v10}, Landroidx/media3/exoplayer/dash/offline/c;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJJ)V

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            ">;",
            "Landroidx/media3/datasource/cache/a$d;",
            "Ljava/util/concurrent/Executor;",
            "JJJ)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct/range {p0 .. p10}, Landroidx/media3/exoplayer/offline/b0;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJJ)V

    move-object p1, p0

    .line 5
    new-instance p2, Landroidx/media3/exoplayer/dash/b;

    invoke-direct {p2}, Landroidx/media3/exoplayer/dash/b;-><init>()V

    iput-object p2, p1, Landroidx/media3/exoplayer/dash/offline/c;->p:Landroidx/media3/exoplayer/dash/b;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJJLandroidx/media3/exoplayer/dash/offline/c$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p10}, Landroidx/media3/exoplayer/dash/offline/c;-><init>(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/upstream/p$a;Landroidx/media3/datasource/cache/a$d;Ljava/util/concurrent/Executor;JJJ)V

    return-void
.end method

.method public static synthetic m(Landroidx/media3/exoplayer/dash/offline/c;Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/dash/manifest/j;)Landroidx/media3/common/util/u0;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/dash/offline/c$a;

    .line 6
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/media3/exoplayer/dash/offline/c$a;-><init>(Landroidx/media3/exoplayer/dash/offline/c;Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/dash/manifest/j;)V

    .line 9
    return-object v0
.end method

.method private n(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/dash/manifest/a;JJZLjava/util/ArrayList;)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/o;",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            "JJZ",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/offline/b0$d;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v7, p2

    .line 5
    move-wide/from16 v8, p5

    .line 7
    move/from16 v10, p7

    .line 9
    move-object/from16 v11, p8

    .line 11
    const/4 v0, 0x0

    .line 12
    move v12, v0

    .line 13
    :goto_0
    iget-object v0, v7, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    move-result v0

    .line 19
    if-ge v12, v0, :cond_b

    .line 21
    iget-object v0, v7, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 23
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    move-object v2, v0

    .line 28
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 30
    :try_start_0
    iget v0, v7, Landroidx/media3/exoplayer/dash/manifest/a;->b:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 32
    move-object/from16 v13, p1

    .line 34
    :try_start_1
    invoke-direct {v1, v13, v0, v2, v10}, Landroidx/media3/exoplayer/dash/offline/c;->p(Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/dash/manifest/j;Z)Landroidx/media3/exoplayer/dash/h;

    .line 37
    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 38
    if-eqz v0, :cond_8

    .line 40
    invoke-interface {v0, v8, v9}, Landroidx/media3/exoplayer/dash/h;->f(J)J

    .line 43
    move-result-wide v14

    .line 44
    const-wide/16 v3, -0x1

    .line 46
    cmp-long v3, v14, v3

    .line 48
    if-eqz v3, :cond_7

    .line 50
    iget-object v3, v1, Landroidx/media3/exoplayer/dash/offline/c;->p:Landroidx/media3/exoplayer/dash/b;

    .line 52
    iget-object v4, v2, Landroidx/media3/exoplayer/dash/manifest/j;->d:Lcom/google/common/collect/k6;

    .line 54
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/dash/b;->j(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/b;

    .line 57
    move-result-object v3

    .line 58
    invoke-static {v3}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    iget-object v3, v3, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 63
    invoke-virtual {v2}, Landroidx/media3/exoplayer/dash/manifest/j;->n()Landroidx/media3/exoplayer/dash/manifest/i;

    .line 66
    move-result-object v6

    .line 67
    if-eqz v6, :cond_0

    .line 69
    move-wide/from16 v4, p3

    .line 71
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/dash/offline/c;->o(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;JLandroidx/media3/exoplayer/dash/manifest/i;)Landroidx/media3/exoplayer/offline/b0$d;

    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    :cond_0
    invoke-virtual {v2}, Landroidx/media3/exoplayer/dash/manifest/j;->m()Landroidx/media3/exoplayer/dash/manifest/i;

    .line 81
    move-result-object v6

    .line 82
    move-object/from16 v1, p0

    .line 84
    if-eqz v6, :cond_1

    .line 86
    move-wide/from16 v4, p3

    .line 88
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/dash/offline/c;->o(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;JLandroidx/media3/exoplayer/dash/manifest/i;)Landroidx/media3/exoplayer/offline/b0$d;

    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    :cond_1
    iget-wide v4, v1, Landroidx/media3/exoplayer/offline/b0;->a:J

    .line 97
    sub-long v4, v4, p3

    .line 99
    move-object v6, v2

    .line 100
    move-object/from16 v16, v3

    .line 102
    iget-wide v2, v1, Landroidx/media3/exoplayer/offline/b0;->b:J

    .line 104
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 109
    cmp-long v19, v2, v17

    .line 111
    if-eqz v19, :cond_2

    .line 113
    add-long/2addr v2, v4

    .line 114
    goto :goto_1

    .line 115
    :cond_2
    move-wide/from16 v2, v17

    .line 117
    :goto_1
    if-nez v10, :cond_4

    .line 119
    const-wide/16 v19, 0x0

    .line 121
    cmp-long v19, v4, v19

    .line 123
    if-gtz v19, :cond_3

    .line 125
    goto :goto_2

    .line 126
    :cond_3
    invoke-interface {v0, v4, v5, v8, v9}, Landroidx/media3/exoplayer/dash/h;->e(JJ)J

    .line 129
    move-result-wide v4

    .line 130
    goto :goto_3

    .line 131
    :cond_4
    :goto_2
    invoke-interface {v0}, Landroidx/media3/exoplayer/dash/h;->g()J

    .line 134
    move-result-wide v4

    .line 135
    :goto_3
    cmp-long v17, v2, v17

    .line 137
    const-wide/16 v18, 0x1

    .line 139
    if-eqz v17, :cond_6

    .line 141
    if-nez v10, :cond_6

    .line 143
    add-long v20, p3, v8

    .line 145
    cmp-long v17, v2, v20

    .line 147
    if-ltz v17, :cond_5

    .line 149
    goto :goto_5

    .line 150
    :cond_5
    invoke-interface {v0, v2, v3, v8, v9}, Landroidx/media3/exoplayer/dash/h;->e(JJ)J

    .line 153
    move-result-wide v2

    .line 154
    :goto_4
    move-wide v14, v2

    .line 155
    goto :goto_6

    .line 156
    :cond_6
    :goto_5
    invoke-interface {v0}, Landroidx/media3/exoplayer/dash/h;->g()J

    .line 159
    move-result-wide v2

    .line 160
    add-long/2addr v2, v14

    .line 161
    sub-long v2, v2, v18

    .line 163
    goto :goto_4

    .line 164
    :goto_6
    move-wide v2, v4

    .line 165
    cmp-long v4, v2, v14

    .line 167
    if-gtz v4, :cond_9

    .line 169
    invoke-interface {v0, v2, v3}, Landroidx/media3/exoplayer/dash/h;->a(J)J

    .line 172
    move-result-wide v4

    .line 173
    add-long v4, v4, p3

    .line 175
    move-object/from16 v17, v6

    .line 177
    invoke-interface {v0, v2, v3}, Landroidx/media3/exoplayer/dash/h;->h(J)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 180
    move-result-object v6

    .line 181
    move-wide/from16 v22, v2

    .line 183
    move-object/from16 v3, v16

    .line 185
    move-object/from16 v2, v17

    .line 187
    move-wide/from16 v16, v22

    .line 189
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/dash/offline/c;->o(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;JLandroidx/media3/exoplayer/dash/manifest/i;)Landroidx/media3/exoplayer/offline/b0$d;

    .line 192
    move-result-object v4

    .line 193
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    add-long v4, v16, v18

    .line 198
    move-object/from16 v1, p0

    .line 200
    move-object v6, v2

    .line 201
    move-object/from16 v16, v3

    .line 203
    goto :goto_6

    .line 204
    :cond_7
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadException;

    .line 206
    const-string v1, "Unbounded segment index"

    .line 208
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 211
    throw v0

    .line 212
    :cond_8
    :try_start_2
    new-instance v0, Landroidx/media3/exoplayer/offline/DownloadException;

    .line 214
    const-string v1, "Missing segment index"

    .line 216
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 219
    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 220
    :catch_0
    move-exception v0

    .line 221
    goto :goto_7

    .line 222
    :catch_1
    move-exception v0

    .line 223
    move-object/from16 v13, p1

    .line 225
    :goto_7
    if-eqz v10, :cond_a

    .line 227
    :cond_9
    add-int/lit8 v12, v12, 0x1

    .line 229
    move-object/from16 v1, p0

    .line 231
    goto/16 :goto_0

    .line 233
    :cond_a
    throw v0

    .line 234
    :cond_b
    return-void
.end method

.method private o(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;JLandroidx/media3/exoplayer/dash/manifest/i;)Landroidx/media3/exoplayer/offline/b0$d;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {}, Lcom/google/common/collect/m6;->r()Lcom/google/common/collect/m6;

    .line 5
    move-result-object v1

    .line 6
    invoke-static {p1, p2, p5, v0, v1}, Landroidx/media3/exoplayer/dash/i;->c(Landroidx/media3/exoplayer/dash/manifest/j;Ljava/lang/String;Landroidx/media3/exoplayer/dash/manifest/i;ILjava/util/Map;)Landroidx/media3/datasource/v;

    .line 9
    move-result-object p1

    .line 10
    new-instance p2, Landroidx/media3/exoplayer/offline/b0$d;

    .line 12
    invoke-direct {p2, p3, p4, p1}, Landroidx/media3/exoplayer/offline/b0$d;-><init>(JLandroidx/media3/datasource/v;)V

    .line 15
    return-object p2
.end method

.method private p(Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/dash/manifest/j;Z)Landroidx/media3/exoplayer/dash/h;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/media3/exoplayer/dash/manifest/j;->l()Landroidx/media3/exoplayer/dash/h;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/dash/offline/a;

    .line 10
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/media3/exoplayer/dash/offline/a;-><init>(Landroidx/media3/exoplayer/dash/offline/c;Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/dash/manifest/j;)V

    .line 13
    invoke-virtual {p0, v0, p4}, Landroidx/media3/exoplayer/offline/b0;->f(Lcom/google/common/base/s0;Z)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroidx/media3/extractor/g;

    .line 19
    if-nez p1, :cond_1

    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_1
    new-instance p2, Landroidx/media3/exoplayer/dash/j;

    .line 25
    iget-wide p3, p3, Landroidx/media3/exoplayer/dash/manifest/j;->e:J

    .line 27
    invoke-direct {p2, p1, p3, p4}, Landroidx/media3/exoplayer/dash/j;-><init>(Landroidx/media3/extractor/g;J)V

    .line 30
    return-object p2
.end method


# virtual methods
.method protected bridge synthetic i(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/offline/w;Z)Ljava/util/List;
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

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/dash/offline/c;->q(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/dash/manifest/c;Z)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected q(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/dash/manifest/c;Z)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/o;",
            "Landroidx/media3/exoplayer/dash/manifest/c;",
            "Z)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/offline/b0$d;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v9, p2

    .line 5
    new-instance v8, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 10
    const/4 v11, 0x0

    .line 11
    :goto_0
    invoke-virtual {v9}, Landroidx/media3/exoplayer/dash/manifest/c;->e()I

    .line 14
    move-result v1

    .line 15
    if-ge v11, v1, :cond_4

    .line 17
    invoke-virtual {v9, v11}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 20
    move-result-object v1

    .line 21
    iget-wide v2, v1, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 23
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 26
    move-result-wide v3

    .line 27
    invoke-virtual {v9, v11}, Landroidx/media3/exoplayer/dash/manifest/c;->g(I)J

    .line 30
    move-result-wide v5

    .line 31
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    cmp-long v2, v5, v12

    .line 38
    if-eqz v2, :cond_0

    .line 40
    add-long v14, v3, v5

    .line 42
    move/from16 v16, v11

    .line 44
    iget-wide v10, v0, Landroidx/media3/exoplayer/offline/b0;->a:J

    .line 46
    cmp-long v2, v14, v10

    .line 48
    if-gtz v2, :cond_1

    .line 50
    goto :goto_2

    .line 51
    :cond_0
    move/from16 v16, v11

    .line 53
    :cond_1
    iget-wide v10, v0, Landroidx/media3/exoplayer/offline/b0;->b:J

    .line 55
    cmp-long v2, v10, v12

    .line 57
    if-eqz v2, :cond_2

    .line 59
    iget-wide v12, v0, Landroidx/media3/exoplayer/offline/b0;->a:J

    .line 61
    add-long/2addr v12, v10

    .line 62
    cmp-long v2, v3, v12

    .line 64
    if-ltz v2, :cond_2

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    iget-object v10, v1, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 69
    const/4 v11, 0x0

    .line 70
    :goto_1
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 73
    move-result v1

    .line 74
    if-ge v11, v1, :cond_3

    .line 76
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    move-result-object v1

    .line 80
    move-object v2, v1

    .line 81
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 83
    move-object/from16 v1, p1

    .line 85
    move/from16 v7, p3

    .line 87
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/offline/c;->n(Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/dash/manifest/a;JJZLjava/util/ArrayList;)V

    .line 90
    add-int/lit8 v11, v11, 0x1

    .line 92
    move-object/from16 v0, p0

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    :goto_2
    add-int/lit8 v11, v16, 0x1

    .line 97
    move-object/from16 v0, p0

    .line 99
    goto :goto_0

    .line 100
    :cond_4
    :goto_3
    return-object v8
.end method
