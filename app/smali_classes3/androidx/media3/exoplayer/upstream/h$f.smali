.class public final Landroidx/media3/exoplayer/upstream/h$f;
.super Ljava/lang/Object;
.source "CmcdData.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/upstream/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# static fields
.field private static final m:Ljava/util/regex/Pattern;


# instance fields
.field private final a:Landroidx/media3/exoplayer/upstream/f;

.field private final b:Ljava/lang/String;

.field private c:Landroidx/media3/exoplayer/trackselection/v;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private d:J

.field private e:F

.field private f:Ljava/lang/Boolean;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Z

.field private h:Z

.field private i:J

.field private j:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, ".*-.*"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/exoplayer/upstream/h$f;->m:Ljava/util/regex/Pattern;

    .line 9
    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/upstream/f;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/upstream/h$f;->d:J

    .line 13
    const p1, -0x800001

    .line 16
    iput p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->e:F

    .line 18
    iput-object p2, p0, Landroidx/media3/exoplayer/upstream/h$f;->b:Ljava/lang/String;

    .line 20
    iput-wide v0, p0, Landroidx/media3/exoplayer/upstream/h$f;->i:J

    .line 22
    return-void
.end method

.method private static b(Landroidx/media3/common/m0;)Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/h1;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 9
    invoke-static {v1}, Landroidx/media3/common/h1;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    if-eqz v0, :cond_0

    .line 15
    if-eqz v1, :cond_0

    .line 17
    const-string p0, "av"

    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 22
    invoke-static {v0}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 25
    move-result v0

    .line 26
    const/4 v1, -0x1

    .line 27
    if-ne v0, v1, :cond_1

    .line 29
    iget-object p0, p0, Landroidx/media3/common/m0;->o:Ljava/lang/String;

    .line 31
    invoke-static {p0}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 34
    move-result v0

    .line 35
    :cond_1
    const/4 p0, 0x1

    .line 36
    if-ne v0, p0, :cond_2

    .line 38
    const-string p0, "a"

    .line 40
    return-object p0

    .line 41
    :cond_2
    const/4 p0, 0x2

    .line 42
    if-ne v0, p0, :cond_3

    .line 44
    const-string p0, "v"

    .line 46
    return-object p0

    .line 47
    :cond_3
    const/4 p0, 0x0

    .line 48
    return-object p0
.end method

.method private static c(Ljava/lang/String;)Z
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "m"

    .line 3
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static d(Ljava/lang/String;)Z
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "a"

    .line 3
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    const-string v0, "v"

    .line 11
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    const-string v0, "av"

    .line 19
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method private o(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 17
    const-string v1, "="

    .line 19
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    aget-object v0, v0, v1

    .line 26
    sget-object v1, Landroidx/media3/exoplayer/upstream/h$f;->m:Ljava/util/regex/Pattern;

    .line 28
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/upstream/h;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/upstream/h$f;->j:Ljava/lang/String;

    .line 5
    const-string v2, "m"

    .line 7
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 15
    const-string v3, "Track selection must be set"

    .line 17
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    :cond_0
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->j:Ljava/lang/String;

    .line 22
    if-nez v2, :cond_1

    .line 24
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-interface {v2}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 32
    move-result-object v2

    .line 33
    invoke-static {v2}, Landroidx/media3/exoplayer/upstream/h$f;->b(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 36
    move-result-object v2

    .line 37
    iput-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->j:Ljava/lang/String;

    .line 39
    :cond_1
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->j:Ljava/lang/String;

    .line 41
    invoke-static {v2}, Landroidx/media3/exoplayer/upstream/h$f;->d(Ljava/lang/String;)Z

    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x1

    .line 46
    const/4 v4, 0x0

    .line 47
    if-eqz v2, :cond_4

    .line 49
    iget-wide v5, v0, Landroidx/media3/exoplayer/upstream/h$f;->d:J

    .line 51
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 56
    cmp-long v5, v5, v7

    .line 58
    if-eqz v5, :cond_2

    .line 60
    move v5, v3

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move v5, v4

    .line 63
    :goto_0
    const-string v6, "Buffered duration must be set"

    .line 65
    invoke-static {v5, v6}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 68
    iget-wide v5, v0, Landroidx/media3/exoplayer/upstream/h$f;->i:J

    .line 70
    cmp-long v5, v5, v7

    .line 72
    if-eqz v5, :cond_3

    .line 74
    move v5, v3

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    move v5, v4

    .line 77
    :goto_1
    const-string v6, "Chunk duration must be set"

    .line 79
    invoke-static {v5, v6}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 82
    :cond_4
    iget-object v5, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 84
    iget-object v5, v5, Landroidx/media3/exoplayer/upstream/f;->c:Landroidx/media3/exoplayer/upstream/f$e;

    .line 86
    invoke-interface {v5}, Landroidx/media3/exoplayer/upstream/f$e;->b()Lcom/google/common/collect/l6;

    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v5}, Lcom/google/common/collect/q6;->y()Lcom/google/common/collect/y6;

    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v6}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 97
    move-result-object v6

    .line 98
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    move-result v7

    .line 102
    if-eqz v7, :cond_5

    .line 104
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    move-result-object v7

    .line 108
    check-cast v7, Ljava/lang/String;

    .line 110
    invoke-virtual {v5, v7}, Lcom/google/common/collect/l6;->S(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 113
    move-result-object v7

    .line 114
    invoke-direct {v0, v7}, Landroidx/media3/exoplayer/upstream/h$f;->o(Ljava/util/List;)V

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    const v6, -0x7fffffff

    .line 121
    const-wide/32 v7, -0x7fffffff

    .line 124
    if-nez v1, :cond_8

    .line 126
    iget-object v1, v0, Landroidx/media3/exoplayer/upstream/h$f;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 128
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    invoke-interface {v1}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 134
    move-result-object v9

    .line 135
    iget v9, v9, Landroidx/media3/common/m0;->j:I

    .line 137
    const/16 v10, 0x3e8

    .line 139
    invoke-static {v9, v10}, Landroidx/media3/common/util/r1;->q(II)I

    .line 142
    move-result v11

    .line 143
    invoke-interface {v1}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 146
    move-result-object v12

    .line 147
    move v13, v4

    .line 148
    :goto_3
    iget v14, v12, Landroidx/media3/common/q4;->a:I

    .line 150
    if-ge v13, v14, :cond_6

    .line 152
    invoke-virtual {v12, v13}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 155
    move-result-object v14

    .line 156
    iget v14, v14, Landroidx/media3/common/m0;->j:I

    .line 158
    invoke-static {v9, v14}, Ljava/lang/Math;->max(II)I

    .line 161
    move-result v9

    .line 162
    add-int/lit8 v13, v13, 0x1

    .line 164
    goto :goto_3

    .line 165
    :cond_6
    invoke-static {v9, v10}, Landroidx/media3/common/util/r1;->q(II)I

    .line 168
    move-result v9

    .line 169
    invoke-interface {v1}, Landroidx/media3/exoplayer/trackselection/v;->a()J

    .line 172
    move-result-wide v12

    .line 173
    cmp-long v10, v12, v7

    .line 175
    if-eqz v10, :cond_7

    .line 177
    invoke-interface {v1}, Landroidx/media3/exoplayer/trackselection/v;->a()J

    .line 180
    move-result-wide v7

    .line 181
    const-wide/16 v12, 0x3e8

    .line 183
    invoke-static {v7, v8, v12, v13}, Landroidx/media3/common/util/r1;->r(JJ)J

    .line 186
    move-result-wide v7

    .line 187
    :cond_7
    iget-object v1, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 189
    iget-object v1, v1, Landroidx/media3/exoplayer/upstream/f;->c:Landroidx/media3/exoplayer/upstream/f$e;

    .line 191
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    goto :goto_4

    .line 195
    :cond_8
    move v9, v6

    .line 196
    move v11, v9

    .line 197
    :goto_4
    new-instance v1, Landroidx/media3/exoplayer/upstream/h$b$a;

    .line 199
    invoke-direct {v1}, Landroidx/media3/exoplayer/upstream/h$b$a;-><init>()V

    .line 202
    iget-object v10, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 204
    invoke-virtual {v10}, Landroidx/media3/exoplayer/upstream/f;->a()Z

    .line 207
    invoke-virtual {v1, v11}, Landroidx/media3/exoplayer/upstream/h$b$a;->g(I)Landroidx/media3/exoplayer/upstream/h$b$a;

    .line 210
    iget-object v10, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 212
    invoke-virtual {v10}, Landroidx/media3/exoplayer/upstream/f;->q()Z

    .line 215
    invoke-virtual {v1, v9}, Landroidx/media3/exoplayer/upstream/h$b$a;->k(I)Landroidx/media3/exoplayer/upstream/h$b$a;

    .line 218
    if-eqz v2, :cond_9

    .line 220
    iget-object v9, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 222
    invoke-virtual {v9}, Landroidx/media3/exoplayer/upstream/f;->j()Z

    .line 225
    iget-wide v9, v0, Landroidx/media3/exoplayer/upstream/h$f;->i:J

    .line 227
    invoke-static {v9, v10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 230
    move-result-wide v9

    .line 231
    invoke-virtual {v1, v9, v10}, Landroidx/media3/exoplayer/upstream/h$b$a;->i(J)Landroidx/media3/exoplayer/upstream/h$b$a;

    .line 234
    :cond_9
    iget-object v9, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 236
    invoke-virtual {v9}, Landroidx/media3/exoplayer/upstream/f;->k()Z

    .line 239
    iget-object v9, v0, Landroidx/media3/exoplayer/upstream/h$f;->j:Ljava/lang/String;

    .line 241
    invoke-virtual {v1, v9}, Landroidx/media3/exoplayer/upstream/h$b$a;->j(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$b$a;

    .line 244
    const-string v9, "CMCD-Object"

    .line 246
    invoke-virtual {v5, v9}, Lcom/google/common/collect/q6;->containsKey(Ljava/lang/Object;)Z

    .line 249
    move-result v10

    .line 250
    if-eqz v10, :cond_a

    .line 252
    invoke-virtual {v5, v9}, Lcom/google/common/collect/l6;->S(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 255
    move-result-object v9

    .line 256
    invoke-virtual {v1, v9}, Landroidx/media3/exoplayer/upstream/h$b$a;->h(Ljava/util/List;)Landroidx/media3/exoplayer/upstream/h$b$a;

    .line 259
    :cond_a
    new-instance v9, Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 261
    invoke-direct {v9}, Landroidx/media3/exoplayer/upstream/h$c$a;-><init>()V

    .line 264
    if-eqz v2, :cond_b

    .line 266
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 268
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/f;->b()Z

    .line 271
    iget-wide v10, v0, Landroidx/media3/exoplayer/upstream/h$f;->d:J

    .line 273
    invoke-static {v10, v11}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 276
    move-result-wide v10

    .line 277
    invoke-virtual {v9, v10, v11}, Landroidx/media3/exoplayer/upstream/h$c$a;->i(J)Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 280
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 282
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/f;->e()Z

    .line 285
    iget-wide v10, v0, Landroidx/media3/exoplayer/upstream/h$f;->d:J

    .line 287
    long-to-float v2, v10

    .line 288
    iget v10, v0, Landroidx/media3/exoplayer/upstream/h$f;->e:F

    .line 290
    div-float/2addr v2, v10

    .line 291
    float-to-long v10, v2

    .line 292
    invoke-static {v10, v11}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 295
    move-result-wide v10

    .line 296
    invoke-virtual {v9, v10, v11}, Landroidx/media3/exoplayer/upstream/h$c$a;->k(J)Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 299
    :cond_b
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 301
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/f;->g()Z

    .line 304
    invoke-virtual {v9, v7, v8}, Landroidx/media3/exoplayer/upstream/h$c$a;->l(J)Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 307
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 309
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/f;->n()Z

    .line 312
    iget-boolean v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->g:Z

    .line 314
    if-nez v2, :cond_d

    .line 316
    iget-boolean v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->h:Z

    .line 318
    if-eqz v2, :cond_c

    .line 320
    goto :goto_5

    .line 321
    :cond_c
    move v3, v4

    .line 322
    :cond_d
    :goto_5
    invoke-virtual {v9, v3}, Landroidx/media3/exoplayer/upstream/h$c$a;->o(Z)Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 325
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 327
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/f;->h()Z

    .line 330
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->k:Ljava/lang/String;

    .line 332
    invoke-virtual {v9, v2}, Landroidx/media3/exoplayer/upstream/h$c$a;->m(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 335
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 337
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/f;->i()Z

    .line 340
    iget-object v2, v0, Landroidx/media3/exoplayer/upstream/h$f;->l:Ljava/lang/String;

    .line 342
    invoke-virtual {v9, v2}, Landroidx/media3/exoplayer/upstream/h$c$a;->n(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 345
    const-string v2, "CMCD-Request"

    .line 347
    invoke-virtual {v5, v2}, Lcom/google/common/collect/q6;->containsKey(Ljava/lang/Object;)Z

    .line 350
    move-result v3

    .line 351
    if-eqz v3, :cond_e

    .line 353
    invoke-virtual {v5, v2}, Lcom/google/common/collect/l6;->S(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 356
    move-result-object v2

    .line 357
    invoke-virtual {v9, v2}, Landroidx/media3/exoplayer/upstream/h$c$a;->j(Ljava/util/List;)Landroidx/media3/exoplayer/upstream/h$c$a;

    .line 360
    :cond_e
    new-instance v2, Landroidx/media3/exoplayer/upstream/h$d$a;

    .line 362
    invoke-direct {v2}, Landroidx/media3/exoplayer/upstream/h$d$a;-><init>()V

    .line 365
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 367
    invoke-virtual {v3}, Landroidx/media3/exoplayer/upstream/f;->d()Z

    .line 370
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 372
    iget-object v3, v3, Landroidx/media3/exoplayer/upstream/f;->b:Ljava/lang/String;

    .line 374
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/upstream/h$d$a;->h(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$d$a;

    .line 377
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 379
    invoke-virtual {v3}, Landroidx/media3/exoplayer/upstream/f;->m()Z

    .line 382
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 384
    iget-object v3, v3, Landroidx/media3/exoplayer/upstream/f;->a:Ljava/lang/String;

    .line 386
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/upstream/h$d$a;->k(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$d$a;

    .line 389
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 391
    invoke-virtual {v3}, Landroidx/media3/exoplayer/upstream/f;->p()Z

    .line 394
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->b:Ljava/lang/String;

    .line 396
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/upstream/h$d$a;->m(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$d$a;

    .line 399
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->f:Ljava/lang/Boolean;

    .line 401
    if-eqz v3, :cond_10

    .line 403
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 405
    invoke-virtual {v3}, Landroidx/media3/exoplayer/upstream/f;->o()Z

    .line 408
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->f:Ljava/lang/Boolean;

    .line 410
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 413
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 416
    move-result v3

    .line 417
    if-eqz v3, :cond_f

    .line 419
    const-string v3, "l"

    .line 421
    goto :goto_6

    .line 422
    :cond_f
    const-string v3, "v"

    .line 424
    :goto_6
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/upstream/h$d$a;->l(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$d$a;

    .line 427
    :cond_10
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 429
    invoke-virtual {v3}, Landroidx/media3/exoplayer/upstream/f;->l()Z

    .line 432
    iget v3, v0, Landroidx/media3/exoplayer/upstream/h$f;->e:F

    .line 434
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/upstream/h$d$a;->j(F)Landroidx/media3/exoplayer/upstream/h$d$a;

    .line 437
    const-string v3, "CMCD-Session"

    .line 439
    invoke-virtual {v5, v3}, Lcom/google/common/collect/q6;->containsKey(Ljava/lang/Object;)Z

    .line 442
    move-result v4

    .line 443
    if-eqz v4, :cond_11

    .line 445
    invoke-virtual {v5, v3}, Lcom/google/common/collect/l6;->S(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 448
    move-result-object v3

    .line 449
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/upstream/h$d$a;->i(Ljava/util/List;)Landroidx/media3/exoplayer/upstream/h$d$a;

    .line 452
    :cond_11
    new-instance v3, Landroidx/media3/exoplayer/upstream/h$e$a;

    .line 454
    invoke-direct {v3}, Landroidx/media3/exoplayer/upstream/h$e$a;-><init>()V

    .line 457
    iget-object v4, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 459
    invoke-virtual {v4}, Landroidx/media3/exoplayer/upstream/f;->f()Z

    .line 462
    invoke-virtual {v3, v6}, Landroidx/media3/exoplayer/upstream/h$e$a;->g(I)Landroidx/media3/exoplayer/upstream/h$e$a;

    .line 465
    iget-object v4, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 467
    invoke-virtual {v4}, Landroidx/media3/exoplayer/upstream/f;->c()Z

    .line 470
    iget-boolean v4, v0, Landroidx/media3/exoplayer/upstream/h$f;->g:Z

    .line 472
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/upstream/h$e$a;->e(Z)Landroidx/media3/exoplayer/upstream/h$e$a;

    .line 475
    const-string v4, "CMCD-Status"

    .line 477
    invoke-virtual {v5, v4}, Lcom/google/common/collect/q6;->containsKey(Ljava/lang/Object;)Z

    .line 480
    move-result v6

    .line 481
    if-eqz v6, :cond_12

    .line 483
    invoke-virtual {v5, v4}, Lcom/google/common/collect/l6;->S(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 486
    move-result-object v4

    .line 487
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/upstream/h$e$a;->f(Ljava/util/List;)Landroidx/media3/exoplayer/upstream/h$e$a;

    .line 490
    :cond_12
    new-instance v10, Landroidx/media3/exoplayer/upstream/h;

    .line 492
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/h$b$a;->f()Landroidx/media3/exoplayer/upstream/h$b;

    .line 495
    move-result-object v11

    .line 496
    invoke-virtual {v9}, Landroidx/media3/exoplayer/upstream/h$c$a;->h()Landroidx/media3/exoplayer/upstream/h$c;

    .line 499
    move-result-object v12

    .line 500
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/h$d$a;->g()Landroidx/media3/exoplayer/upstream/h$d;

    .line 503
    move-result-object v13

    .line 504
    invoke-virtual {v3}, Landroidx/media3/exoplayer/upstream/h$e$a;->d()Landroidx/media3/exoplayer/upstream/h$e;

    .line 507
    move-result-object v14

    .line 508
    iget-object v1, v0, Landroidx/media3/exoplayer/upstream/h$f;->a:Landroidx/media3/exoplayer/upstream/f;

    .line 510
    iget v15, v1, Landroidx/media3/exoplayer/upstream/f;->d:I

    .line 512
    const/16 v16, 0x0

    .line 514
    invoke-direct/range {v10 .. v16}, Landroidx/media3/exoplayer/upstream/h;-><init>(Landroidx/media3/exoplayer/upstream/h$b;Landroidx/media3/exoplayer/upstream/h$c;Landroidx/media3/exoplayer/upstream/h$d;Landroidx/media3/exoplayer/upstream/h$e;ILandroidx/media3/exoplayer/upstream/h$a;)V

    .line 517
    return-object v10
.end method

.method public e(J)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 2
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->d:J

    .line 15
    return-object p0
.end method

.method public f(J)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 2
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->i:J

    .line 15
    return-object p0
.end method

.method public g(Z)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->g:Z

    .line 3
    return-object p0
.end method

.method public h(Z)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->h:Z

    .line 3
    return-object p0
.end method

.method public i(Z)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->f:Ljava/lang/Boolean;

    .line 7
    return-object p0
.end method

.method public j(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->k:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public k(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->l:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public l(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->j:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public m(F)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const v0, -0x800001

    .line 4
    cmpl-float v0, p1, v0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    const/4 v0, 0x0

    .line 9
    cmpl-float v0, p1, v0

    .line 11
    if-lez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 20
    iput p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->e:F

    .line 22
    return-object p0
.end method

.method public n(Landroidx/media3/exoplayer/trackselection/v;)Landroidx/media3/exoplayer/upstream/h$f;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/h$f;->c:Landroidx/media3/exoplayer/trackselection/v;

    .line 3
    return-object p0
.end method
