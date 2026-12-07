.class final Landroidx/media3/exoplayer/source/j1$c;
.super Ljava/lang/Object;
.source "ProgressiveMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/Loader$e;
.implements Landroidx/media3/exoplayer/source/b0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "c"
.end annotation


# instance fields
.field private final a:J

.field private final b:Landroid/net/Uri;

.field private final c:Landroidx/media3/datasource/k1;

.field private final d:Landroidx/media3/exoplayer/source/e1;

.field private final e:Landroidx/media3/extractor/u;

.field private final f:Landroidx/media3/common/util/p;

.field private final g:Landroidx/media3/extractor/q0;

.field private volatile h:Z

.field private i:Z

.field private j:J

.field private k:Landroidx/media3/datasource/v;

.field private l:Landroidx/media3/extractor/a1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:Z

.field final synthetic n:Landroidx/media3/exoplayer/source/j1;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/j1;Landroid/net/Uri;Landroidx/media3/datasource/o;Landroidx/media3/exoplayer/source/e1;Landroidx/media3/extractor/u;Landroidx/media3/common/util/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/j1$c;->b:Landroid/net/Uri;

    .line 8
    new-instance p1, Landroidx/media3/datasource/k1;

    .line 10
    invoke-direct {p1, p3}, Landroidx/media3/datasource/k1;-><init>(Landroidx/media3/datasource/o;)V

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 15
    iput-object p4, p0, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 17
    iput-object p5, p0, Landroidx/media3/exoplayer/source/j1$c;->e:Landroidx/media3/extractor/u;

    .line 19
    iput-object p6, p0, Landroidx/media3/exoplayer/source/j1$c;->f:Landroidx/media3/common/util/p;

    .line 21
    new-instance p1, Landroidx/media3/extractor/q0;

    .line 23
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$c;->g:Landroidx/media3/extractor/q0;

    .line 28
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/j1$c;->i:Z

    .line 31
    invoke-static {}, Landroidx/media3/exoplayer/source/c0;->b()J

    .line 34
    move-result-wide p1

    .line 35
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/j1$c;->a:J

    .line 37
    const-wide/16 p1, 0x0

    .line 39
    const/4 p3, 0x0

    .line 40
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/j1$c;->i(JLjava/lang/String;)Landroidx/media3/datasource/v;

    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Landroidx/media3/exoplayer/source/j1$c;->k:Landroidx/media3/datasource/v;

    .line 46
    return-void
.end method

.method static synthetic d(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/k1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/exoplayer/source/j1$c;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1$c;->a:J

    .line 3
    return-wide v0
.end method

.method static synthetic f(Landroidx/media3/exoplayer/source/j1$c;)Landroidx/media3/datasource/v;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/j1$c;->k:Landroidx/media3/datasource/v;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/source/j1$c;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/j1$c;->j:J

    .line 3
    return-wide v0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/source/j1$c;JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/j1$c;->j(JJ)V

    .line 4
    return-void
.end method

.method private i(JLjava/lang/String;)Landroidx/media3/datasource/v;
    .locals 2
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/source/j1;->G()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const-string v1, "W/"

    .line 9
    invoke-virtual {p3, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    new-instance v1, Lcom/google/common/collect/m6$b;

    .line 17
    invoke-direct {v1}, Lcom/google/common/collect/m6$b;-><init>()V

    .line 20
    invoke-virtual {v1, v0}, Lcom/google/common/collect/m6$b;->l(Ljava/util/Map;)Lcom/google/common/collect/m6$b;

    .line 23
    move-result-object v0

    .line 24
    const-string v1, "If-Range"

    .line 26
    invoke-virtual {v0, v1, p3}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 29
    move-result-object p3

    .line 30
    invoke-virtual {p3}, Lcom/google/common/collect/m6$b;->c()Lcom/google/common/collect/m6;

    .line 33
    move-result-object v0

    .line 34
    :cond_0
    new-instance p3, Landroidx/media3/datasource/v$b;

    .line 36
    invoke-direct {p3}, Landroidx/media3/datasource/v$b;-><init>()V

    .line 39
    iget-object v1, p0, Landroidx/media3/exoplayer/source/j1$c;->b:Landroid/net/Uri;

    .line 41
    invoke-virtual {p3, v1}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 44
    invoke-virtual {p3, p1, p2}, Landroidx/media3/datasource/v$b;->i(J)Landroidx/media3/datasource/v$b;

    .line 47
    iget-object p1, p0, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 49
    invoke-static {p1}, Landroidx/media3/exoplayer/source/j1;->H(Landroidx/media3/exoplayer/source/j1;)Ljava/lang/String;

    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p3, p1}, Landroidx/media3/datasource/v$b;->g(Ljava/lang/String;)Landroidx/media3/datasource/v$b;

    .line 56
    const/4 p1, 0x6

    .line 57
    invoke-virtual {p3, p1}, Landroidx/media3/datasource/v$b;->c(I)Landroidx/media3/datasource/v$b;

    .line 60
    invoke-virtual {p3, v0}, Landroidx/media3/datasource/v$b;->f(Ljava/util/Map;)Landroidx/media3/datasource/v$b;

    .line 63
    invoke-virtual {p3}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 66
    move-result-object p1

    .line 67
    return-object p1
.end method

.method private j(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$c;->g:Landroidx/media3/extractor/q0;

    .line 3
    iput-wide p1, v0, Landroidx/media3/extractor/q0;->a:J

    .line 5
    iput-wide p3, p0, Landroidx/media3/exoplayer/source/j1$c;->j:J

    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/j1$c;->i:Z

    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/j1$c;->m:Z

    .line 13
    return-void
.end method


# virtual methods
.method public a()V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v0

    .line 6
    move-object v4, v2

    .line 7
    :goto_0
    if-nez v3, :cond_c

    .line 9
    iget-boolean v5, v1, Landroidx/media3/exoplayer/source/j1$c;->h:Z

    .line 11
    if-nez v5, :cond_c

    .line 13
    const/4 v5, 0x1

    .line 14
    const-wide/16 v6, -0x1

    .line 16
    :try_start_0
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->g:Landroidx/media3/extractor/q0;

    .line 18
    iget-wide v13, v8, Landroidx/media3/extractor/q0;->a:J

    .line 20
    invoke-direct {v1, v13, v14, v4}, Landroidx/media3/exoplayer/source/j1$c;->i(JLjava/lang/String;)Landroidx/media3/datasource/v;

    .line 23
    move-result-object v4

    .line 24
    iput-object v4, v1, Landroidx/media3/exoplayer/source/j1$c;->k:Landroidx/media3/datasource/v;

    .line 26
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 28
    invoke-virtual {v8, v4}, Landroidx/media3/datasource/k1;->a(Landroidx/media3/datasource/v;)J

    .line 31
    move-result-wide v8

    .line 32
    iget-boolean v4, v1, Landroidx/media3/exoplayer/source/j1$c;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    if-eqz v4, :cond_2

    .line 36
    if-ne v3, v5, :cond_0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    iget-object v0, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 41
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/e1;->c()J

    .line 44
    move-result-wide v2

    .line 45
    cmp-long v0, v2, v6

    .line 47
    if-eqz v0, :cond_1

    .line 49
    iget-object v0, v1, Landroidx/media3/exoplayer/source/j1$c;->g:Landroidx/media3/extractor/q0;

    .line 51
    iget-object v2, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 53
    invoke-interface {v2}, Landroidx/media3/exoplayer/source/e1;->c()J

    .line 56
    move-result-wide v2

    .line 57
    iput-wide v2, v0, Landroidx/media3/extractor/q0;->a:J

    .line 59
    :cond_1
    :goto_1
    iget-object v0, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 61
    invoke-static {v0}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 64
    return-void

    .line 65
    :cond_2
    :try_start_1
    iget-object v4, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 67
    invoke-virtual {v4}, Landroidx/media3/datasource/k1;->b()Ljava/util/Map;

    .line 70
    move-result-object v4

    .line 71
    const-string v10, "ETag"

    .line 73
    invoke-interface {v4, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/util/List;

    .line 79
    if-eqz v4, :cond_3

    .line 81
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 84
    move-result v10

    .line 85
    if-nez v10, :cond_3

    .line 87
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Ljava/lang/String;

    .line 93
    goto :goto_2

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    goto/16 :goto_5

    .line 97
    :cond_3
    move-object v4, v2

    .line 98
    :goto_2
    cmp-long v10, v8, v6

    .line 100
    if-eqz v10, :cond_4

    .line 102
    add-long/2addr v8, v13

    .line 103
    iget-object v10, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 105
    invoke-static {v10}, Landroidx/media3/exoplayer/source/j1;->J(Landroidx/media3/exoplayer/source/j1;)V

    .line 108
    :cond_4
    move-wide v15, v8

    .line 109
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 111
    iget-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 113
    invoke-virtual {v9}, Landroidx/media3/datasource/k1;->b()Ljava/util/Map;

    .line 116
    move-result-object v9

    .line 117
    invoke-static {v9}, Landroidx/media3/extractor/metadata/icy/b;->d(Ljava/util/Map;)Landroidx/media3/extractor/metadata/icy/b;

    .line 120
    move-result-object v9

    .line 121
    invoke-static {v8, v9}, Landroidx/media3/exoplayer/source/j1;->L(Landroidx/media3/exoplayer/source/j1;Landroidx/media3/extractor/metadata/icy/b;)Landroidx/media3/extractor/metadata/icy/b;

    .line 124
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 126
    iget-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 128
    invoke-static {v9}, Landroidx/media3/exoplayer/source/j1;->K(Landroidx/media3/exoplayer/source/j1;)Landroidx/media3/extractor/metadata/icy/b;

    .line 131
    move-result-object v9

    .line 132
    if-eqz v9, :cond_5

    .line 134
    iget-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 136
    invoke-static {v9}, Landroidx/media3/exoplayer/source/j1;->K(Landroidx/media3/exoplayer/source/j1;)Landroidx/media3/extractor/metadata/icy/b;

    .line 139
    move-result-object v9

    .line 140
    iget v9, v9, Landroidx/media3/extractor/metadata/icy/b;->f:I

    .line 142
    const/4 v10, -0x1

    .line 143
    if-eq v9, v10, :cond_5

    .line 145
    new-instance v8, Landroidx/media3/exoplayer/source/b0;

    .line 147
    iget-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 149
    iget-object v10, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 151
    invoke-static {v10}, Landroidx/media3/exoplayer/source/j1;->K(Landroidx/media3/exoplayer/source/j1;)Landroidx/media3/extractor/metadata/icy/b;

    .line 154
    move-result-object v10

    .line 155
    iget v10, v10, Landroidx/media3/extractor/metadata/icy/b;->f:I

    .line 157
    invoke-direct {v8, v9, v10, v1}, Landroidx/media3/exoplayer/source/b0;-><init>(Landroidx/media3/datasource/o;ILandroidx/media3/exoplayer/source/b0$a;)V

    .line 160
    iget-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 162
    invoke-virtual {v9}, Landroidx/media3/exoplayer/source/j1;->U()Landroidx/media3/extractor/a1;

    .line 165
    move-result-object v9

    .line 166
    iput-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->l:Landroidx/media3/extractor/a1;

    .line 168
    invoke-static {}, Landroidx/media3/exoplayer/source/j1;->M()Landroidx/media3/common/m0;

    .line 171
    move-result-object v10

    .line 172
    invoke-interface {v9, v10}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 175
    :cond_5
    move-object v10, v8

    .line 176
    iget-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 178
    iget-object v11, v1, Landroidx/media3/exoplayer/source/j1$c;->b:Landroid/net/Uri;

    .line 180
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 182
    invoke-virtual {v8}, Landroidx/media3/datasource/k1;->b()Ljava/util/Map;

    .line 185
    move-result-object v12

    .line 186
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->e:Landroidx/media3/extractor/u;

    .line 188
    move-object/from16 v17, v8

    .line 190
    invoke-interface/range {v9 .. v17}, Landroidx/media3/exoplayer/source/e1;->b(Landroidx/media3/common/b0;Landroid/net/Uri;Ljava/util/Map;JJLandroidx/media3/extractor/u;)V

    .line 193
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 195
    invoke-static {v8}, Landroidx/media3/exoplayer/source/j1;->K(Landroidx/media3/exoplayer/source/j1;)Landroidx/media3/extractor/metadata/icy/b;

    .line 198
    move-result-object v8

    .line 199
    if-eqz v8, :cond_6

    .line 201
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 203
    invoke-interface {v8}, Landroidx/media3/exoplayer/source/e1;->e()V

    .line 206
    :cond_6
    iget-boolean v8, v1, Landroidx/media3/exoplayer/source/j1$c;->i:Z

    .line 208
    if-eqz v8, :cond_7

    .line 210
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 212
    iget-wide v9, v1, Landroidx/media3/exoplayer/source/j1$c;->j:J

    .line 214
    invoke-interface {v8, v13, v14, v9, v10}, Landroidx/media3/exoplayer/source/e1;->a(JJ)V

    .line 217
    iput-boolean v0, v1, Landroidx/media3/exoplayer/source/j1$c;->i:Z

    .line 219
    :cond_7
    :goto_3
    if-nez v3, :cond_8

    .line 221
    iget-boolean v8, v1, Landroidx/media3/exoplayer/source/j1$c;->h:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 223
    if-nez v8, :cond_8

    .line 225
    :try_start_2
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->f:Landroidx/media3/common/util/p;

    .line 227
    invoke-virtual {v8}, Landroidx/media3/common/util/p;->a()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 230
    :try_start_3
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 232
    iget-object v9, v1, Landroidx/media3/exoplayer/source/j1$c;->g:Landroidx/media3/extractor/q0;

    .line 234
    invoke-interface {v8, v9}, Landroidx/media3/exoplayer/source/e1;->f(Landroidx/media3/extractor/q0;)I

    .line 237
    move-result v3

    .line 238
    iget-object v8, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 240
    invoke-interface {v8}, Landroidx/media3/exoplayer/source/e1;->c()J

    .line 243
    move-result-wide v8

    .line 244
    iget-object v10, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 246
    invoke-static {v10}, Landroidx/media3/exoplayer/source/j1;->C(Landroidx/media3/exoplayer/source/j1;)J

    .line 249
    move-result-wide v10

    .line 250
    add-long/2addr v10, v13

    .line 251
    cmp-long v10, v8, v10

    .line 253
    if-lez v10, :cond_7

    .line 255
    iget-object v10, v1, Landroidx/media3/exoplayer/source/j1$c;->f:Landroidx/media3/common/util/p;

    .line 257
    invoke-virtual {v10}, Landroidx/media3/common/util/p;->e()Z

    .line 260
    iget-object v10, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 262
    invoke-static {v10}, Landroidx/media3/exoplayer/source/j1;->E(Landroidx/media3/exoplayer/source/j1;)Landroid/os/Handler;

    .line 265
    move-result-object v10

    .line 266
    iget-object v11, v1, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 268
    invoke-static {v11}, Landroidx/media3/exoplayer/source/j1;->D(Landroidx/media3/exoplayer/source/j1;)Ljava/lang/Runnable;

    .line 271
    move-result-object v11

    .line 272
    invoke-virtual {v10, v11}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 275
    move-wide v13, v8

    .line 276
    goto :goto_3

    .line 277
    :catch_0
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 279
    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 282
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 283
    :cond_8
    if-ne v3, v5, :cond_9

    .line 285
    move v3, v0

    .line 286
    goto :goto_4

    .line 287
    :cond_9
    iget-object v5, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 289
    invoke-interface {v5}, Landroidx/media3/exoplayer/source/e1;->c()J

    .line 292
    move-result-wide v8

    .line 293
    cmp-long v5, v8, v6

    .line 295
    if-eqz v5, :cond_a

    .line 297
    iget-object v5, v1, Landroidx/media3/exoplayer/source/j1$c;->g:Landroidx/media3/extractor/q0;

    .line 299
    iget-object v6, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 301
    invoke-interface {v6}, Landroidx/media3/exoplayer/source/e1;->c()J

    .line 304
    move-result-wide v6

    .line 305
    iput-wide v6, v5, Landroidx/media3/extractor/q0;->a:J

    .line 307
    :cond_a
    :goto_4
    iget-object v5, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 309
    invoke-static {v5}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 312
    goto/16 :goto_0

    .line 314
    :goto_5
    if-eq v3, v5, :cond_b

    .line 316
    iget-object v2, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 318
    invoke-interface {v2}, Landroidx/media3/exoplayer/source/e1;->c()J

    .line 321
    move-result-wide v2

    .line 322
    cmp-long v2, v2, v6

    .line 324
    if-eqz v2, :cond_b

    .line 326
    iget-object v2, v1, Landroidx/media3/exoplayer/source/j1$c;->g:Landroidx/media3/extractor/q0;

    .line 328
    iget-object v3, v1, Landroidx/media3/exoplayer/source/j1$c;->d:Landroidx/media3/exoplayer/source/e1;

    .line 330
    invoke-interface {v3}, Landroidx/media3/exoplayer/source/e1;->c()J

    .line 333
    move-result-wide v3

    .line 334
    iput-wide v3, v2, Landroidx/media3/extractor/q0;->a:J

    .line 336
    :cond_b
    iget-object v2, v1, Landroidx/media3/exoplayer/source/j1$c;->c:Landroidx/media3/datasource/k1;

    .line 338
    invoke-static {v2}, Landroidx/media3/datasource/u;->a(Landroidx/media3/datasource/o;)V

    .line 341
    throw v0

    .line 342
    :cond_c
    return-void
.end method

.method public b(Landroidx/media3/common/util/s0;)V
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/j1$c;->m:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j1$c;->j:J

    .line 8
    :goto_0
    move-wide v5, v2

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j1$c;->n:Landroidx/media3/exoplayer/source/j1;

    .line 12
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/j1;->F(Landroidx/media3/exoplayer/source/j1;Z)J

    .line 15
    move-result-wide v2

    .line 16
    iget-wide v4, p0, Landroidx/media3/exoplayer/source/j1$c;->j:J

    .line 18
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 21
    move-result-wide v2

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 26
    move-result v8

    .line 27
    iget-object v4, p0, Landroidx/media3/exoplayer/source/j1$c;->l:Landroidx/media3/extractor/a1;

    .line 29
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-interface {v4, p1, v8}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v10, 0x0

    .line 37
    const/4 v7, 0x1

    .line 38
    invoke-interface/range {v4 .. v10}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 41
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/j1$c;->m:Z

    .line 43
    return-void
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/j1$c;->h:Z

    .line 4
    return-void
.end method
