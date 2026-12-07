.class public final Landroidx/media3/exoplayer/video/v;
.super Ljava/lang/Object;
.source "VideoFrameReleaseControl.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/v$c;,
        Landroidx/media3/exoplayer/video/v$b;,
        Landroidx/media3/exoplayer/video/v$a;
    }
.end annotation


# static fields
.field public static final q:I = 0x0

.field public static final r:I = 0x1

.field public static final s:I = 0x2

.field public static final t:I = 0x3

.field public static final u:I = 0x4

.field public static final v:I = 0x5

.field private static final w:J = 0xc350L


# instance fields
.field private final a:Landroidx/media3/exoplayer/video/v$c;

.field private final b:Landroidx/media3/exoplayer/video/x;

.field private final c:J

.field private d:Z

.field private e:I

.field private f:J

.field private g:J

.field private h:J

.field private i:J

.field private j:Z

.field private k:F

.field private l:Landroidx/media3/common/util/k;

.field private m:Z

.field private n:Z

.field private o:Z

.field private p:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/video/v$c;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/video/v;->a:Landroidx/media3/exoplayer/video/v$c;

    .line 6
    iput-wide p3, p0, Landroidx/media3/exoplayer/video/v;->c:J

    .line 8
    new-instance p2, Landroidx/media3/exoplayer/video/x;

    .line 10
    invoke-direct {p2, p1}, Landroidx/media3/exoplayer/video/x;-><init>(Landroid/content/Context;)V

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 15
    const/4 p1, 0x0

    .line 16
    iput p1, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 18
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/v;->f:J

    .line 25
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/v;->h:J

    .line 27
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 29
    const/high16 p1, 0x3f800000    # 1.0f

    .line 31
    iput p1, p0, Landroidx/media3/exoplayer/video/v;->k:F

    .line 33
    sget-object p1, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 35
    iput-object p1, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 37
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/v;->p:Z

    .line 40
    return-void
.end method

.method private b(JJJ)J
    .locals 0

    .prologue
    .line 1
    sub-long/2addr p5, p1

    .line 2
    long-to-double p1, p5

    .line 3
    iget p5, p0, Landroidx/media3/exoplayer/video/v;->k:F

    .line 5
    float-to-double p5, p5

    .line 6
    div-double/2addr p1, p5

    .line 7
    double-to-long p1, p1

    .line 8
    iget-boolean p5, p0, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 10
    if-eqz p5, :cond_0

    .line 12
    iget-object p5, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 14
    invoke-interface {p5}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 17
    move-result-wide p5

    .line 18
    invoke-static {p5, p6}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 21
    move-result-wide p5

    .line 22
    sub-long/2addr p5, p3

    .line 23
    sub-long/2addr p1, p5

    .line 24
    :cond_0
    return-wide p1
.end method

.method private g(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 9
    return-void
.end method

.method private s(JJJ)Z
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->j:Z

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 19
    if-eqz v0, :cond_6

    .line 21
    const/4 v1, 0x1

    .line 22
    if-eq v0, v1, :cond_5

    .line 24
    const/4 v4, 0x2

    .line 25
    if-eq v0, v4, :cond_3

    .line 27
    const/4 p5, 0x3

    .line 28
    if-ne v0, p5, :cond_2

    .line 30
    iget-object p5, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 32
    invoke-interface {p5}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 35
    move-result-wide p5

    .line 36
    invoke-static {p5, p6}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 39
    move-result-wide p5

    .line 40
    iget-wide v4, p0, Landroidx/media3/exoplayer/video/v;->g:J

    .line 42
    sub-long/2addr p5, v4

    .line 43
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 45
    if-eqz v0, :cond_4

    .line 47
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->o:Z

    .line 49
    if-nez v0, :cond_1

    .line 51
    iget-wide v4, p0, Landroidx/media3/exoplayer/video/v;->f:J

    .line 53
    cmp-long v0, v4, v2

    .line 55
    if-eqz v0, :cond_4

    .line 57
    cmp-long p1, v4, p1

    .line 59
    if-eqz p1, :cond_4

    .line 61
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/v;->a:Landroidx/media3/exoplayer/video/v$c;

    .line 63
    invoke-interface {p1, p3, p4, p5, p6}, Landroidx/media3/exoplayer/video/v$c;->r(JJ)Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 72
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 75
    throw p1

    .line 76
    :cond_3
    cmp-long p1, p1, p5

    .line 78
    if-ltz p1, :cond_4

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 82
    return p1

    .line 83
    :cond_5
    :goto_1
    return v1

    .line 84
    :cond_6
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 86
    return p1
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput v0, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 8
    :cond_0
    return-void
.end method

.method c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->o:Z

    .line 4
    return-void
.end method

.method public d(JJJJZZLandroidx/media3/exoplayer/video/v$b;)I
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v5, p1

    .line 5
    move-wide/from16 v1, p3

    .line 7
    move-object/from16 v9, p11

    .line 9
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->a(Landroidx/media3/exoplayer/video/v$b;)V

    .line 12
    iget-boolean v3, v0, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 14
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    if-eqz v3, :cond_0

    .line 21
    iget-wide v3, v0, Landroidx/media3/exoplayer/video/v;->f:J

    .line 23
    cmp-long v3, v3, v7

    .line 25
    if-nez v3, :cond_0

    .line 27
    iput-wide v1, v0, Landroidx/media3/exoplayer/video/v;->f:J

    .line 29
    :cond_0
    iget-wide v3, v0, Landroidx/media3/exoplayer/video/v;->h:J

    .line 31
    cmp-long v3, v3, v5

    .line 33
    if-eqz v3, :cond_1

    .line 35
    iget-object v3, v0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 37
    invoke-virtual {v3, v5, v6}, Landroidx/media3/exoplayer/video/x;->f(J)V

    .line 40
    iput-wide v5, v0, Landroidx/media3/exoplayer/video/v;->h:J

    .line 42
    :cond_1
    move-wide/from16 v3, p5

    .line 44
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/video/v;->b(JJJ)J

    .line 47
    move-result-wide v10

    .line 48
    move-object v12, v0

    .line 49
    move-wide v13, v5

    .line 50
    invoke-static {v9, v10, v11}, Landroidx/media3/exoplayer/video/v$b;->c(Landroidx/media3/exoplayer/video/v$b;J)J

    .line 53
    if-eqz p9, :cond_2

    .line 55
    if-nez p10, :cond_2

    .line 57
    goto/16 :goto_2

    .line 59
    :cond_2
    iget-boolean v0, v12, Landroidx/media3/exoplayer/video/v;->m:Z

    .line 61
    const/4 v10, 0x5

    .line 62
    const/4 v11, 0x1

    .line 63
    if-nez v0, :cond_5

    .line 65
    iget-boolean v0, v12, Landroidx/media3/exoplayer/video/v;->p:Z

    .line 67
    if-eqz v0, :cond_5

    .line 69
    iget-object v0, v12, Landroidx/media3/exoplayer/video/v;->a:Landroidx/media3/exoplayer/video/v$c;

    .line 71
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->b(Landroidx/media3/exoplayer/video/v$b;)J

    .line 74
    move-result-wide v1

    .line 75
    const/4 v8, 0x1

    .line 76
    move-wide/from16 v3, p3

    .line 78
    move-wide/from16 v5, p5

    .line 80
    move/from16 v7, p10

    .line 82
    invoke-interface/range {v0 .. v8}, Landroidx/media3/exoplayer/video/v$c;->M(JJJZZ)Z

    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 88
    goto/16 :goto_1

    .line 90
    :cond_3
    iget-boolean v0, v12, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 92
    if-eqz v0, :cond_4

    .line 94
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->b(Landroidx/media3/exoplayer/video/v$b;)J

    .line 97
    move-result-wide v0

    .line 98
    const-wide/16 v2, 0x7530

    .line 100
    cmp-long v0, v0, v2

    .line 102
    if-gez v0, :cond_4

    .line 104
    goto/16 :goto_2

    .line 106
    :cond_4
    iput-boolean v11, v12, Landroidx/media3/exoplayer/video/v;->n:Z

    .line 108
    return v10

    .line 109
    :cond_5
    iget-boolean v0, v12, Landroidx/media3/exoplayer/video/v;->p:Z

    .line 111
    if-nez v0, :cond_6

    .line 113
    iput-boolean v11, v12, Landroidx/media3/exoplayer/video/v;->n:Z

    .line 115
    :cond_6
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->b(Landroidx/media3/exoplayer/video/v$b;)J

    .line 118
    move-result-wide v3

    .line 119
    move-wide/from16 v1, p3

    .line 121
    move-wide/from16 v5, p7

    .line 123
    move-object v0, v12

    .line 124
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/video/v;->s(JJJ)Z

    .line 127
    move-result v3

    .line 128
    const/4 v0, 0x0

    .line 129
    if-eqz v3, :cond_7

    .line 131
    return v0

    .line 132
    :cond_7
    iget-boolean v1, v12, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 134
    if-eqz v1, :cond_e

    .line 136
    iget-wide v1, v12, Landroidx/media3/exoplayer/video/v;->f:J

    .line 138
    cmp-long v1, p3, v1

    .line 140
    if-nez v1, :cond_8

    .line 142
    goto :goto_3

    .line 143
    :cond_8
    iget-object v1, v12, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 145
    invoke-interface {v1}, Landroidx/media3/common/util/k;->nanoTime()J

    .line 148
    move-result-wide v1

    .line 149
    iget-object v3, v12, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 151
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->b(Landroidx/media3/exoplayer/video/v$b;)J

    .line 154
    move-result-wide v4

    .line 155
    const-wide/16 v15, 0x3e8

    .line 157
    mul-long/2addr v4, v15

    .line 158
    add-long/2addr v4, v1

    .line 159
    invoke-virtual {v3, v4, v5, v13, v14}, Landroidx/media3/exoplayer/video/x;->a(JJ)J

    .line 162
    move-result-wide v3

    .line 163
    invoke-static {v9, v3, v4}, Landroidx/media3/exoplayer/video/v$b;->e(Landroidx/media3/exoplayer/video/v$b;J)J

    .line 166
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->d(Landroidx/media3/exoplayer/video/v$b;)J

    .line 169
    move-result-wide v3

    .line 170
    sub-long/2addr v3, v1

    .line 171
    div-long/2addr v3, v15

    .line 172
    invoke-static {v9, v3, v4}, Landroidx/media3/exoplayer/video/v$b;->c(Landroidx/media3/exoplayer/video/v$b;J)J

    .line 175
    iget-wide v1, v12, Landroidx/media3/exoplayer/video/v;->i:J

    .line 177
    cmp-long v1, v1, v7

    .line 179
    if-eqz v1, :cond_9

    .line 181
    iget-boolean v1, v12, Landroidx/media3/exoplayer/video/v;->j:Z

    .line 183
    if-nez v1, :cond_9

    .line 185
    move v8, v11

    .line 186
    goto :goto_0

    .line 187
    :cond_9
    move v8, v0

    .line 188
    :goto_0
    iget-object v0, v12, Landroidx/media3/exoplayer/video/v;->a:Landroidx/media3/exoplayer/video/v$c;

    .line 190
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->b(Landroidx/media3/exoplayer/video/v$b;)J

    .line 193
    move-result-wide v1

    .line 194
    move-wide/from16 v3, p3

    .line 196
    move-wide/from16 v5, p5

    .line 198
    move/from16 v7, p10

    .line 200
    invoke-interface/range {v0 .. v8}, Landroidx/media3/exoplayer/video/v$c;->M(JJJZZ)Z

    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_a

    .line 206
    :goto_1
    const/4 v0, 0x4

    .line 207
    return v0

    .line 208
    :cond_a
    iget-object v0, v12, Landroidx/media3/exoplayer/video/v;->a:Landroidx/media3/exoplayer/video/v$c;

    .line 210
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->b(Landroidx/media3/exoplayer/video/v$b;)J

    .line 213
    move-result-wide v1

    .line 214
    move-wide/from16 v3, p5

    .line 216
    move/from16 v5, p10

    .line 218
    invoke-interface/range {v0 .. v5}, Landroidx/media3/exoplayer/video/v$c;->x(JJZ)Z

    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_c

    .line 224
    if-eqz v8, :cond_b

    .line 226
    :goto_2
    const/4 v0, 0x3

    .line 227
    return v0

    .line 228
    :cond_b
    const/4 v0, 0x2

    .line 229
    return v0

    .line 230
    :cond_c
    invoke-static {v9}, Landroidx/media3/exoplayer/video/v$b;->b(Landroidx/media3/exoplayer/video/v$b;)J

    .line 233
    move-result-wide v0

    .line 234
    const-wide/32 v2, 0xc350

    .line 237
    cmp-long v0, v0, v2

    .line 239
    if-lez v0, :cond_d

    .line 241
    goto :goto_3

    .line 242
    :cond_d
    return v11

    .line 243
    :cond_e
    :goto_3
    return v10
.end method

.method public e(Z)Z
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    if-eqz p1, :cond_1

    .line 9
    iget p1, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 11
    const/4 v3, 0x3

    .line 12
    if-eq p1, v3, :cond_0

    .line 14
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/v;->n:Z

    .line 16
    if-eqz p1, :cond_1

    .line 18
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/v;->m:Z

    .line 20
    if-eqz p1, :cond_0

    .line 22
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/v;->p:Z

    .line 24
    if-nez p1, :cond_1

    .line 26
    :cond_0
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 28
    return v0

    .line 29
    :cond_1
    iget-wide v3, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 31
    cmp-long p1, v3, v1

    .line 33
    const/4 v3, 0x0

    .line 34
    if-nez p1, :cond_2

    .line 36
    return v3

    .line 37
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 39
    invoke-interface {p1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 42
    move-result-wide v4

    .line 43
    iget-wide v6, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 45
    cmp-long p1, v4, v6

    .line 47
    if-gez p1, :cond_3

    .line 49
    return v0

    .line 50
    :cond_3
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 52
    return v3
.end method

.method public f(Z)V
    .locals 4

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/v;->j:Z

    .line 3
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/v;->c:J

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long p1, v0, v2

    .line 9
    if-lez p1, :cond_0

    .line 11
    iget-object p1, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 13
    invoke-interface {p1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 16
    move-result-wide v0

    .line 17
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/v;->c:J

    .line 19
    add-long/2addr v0, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    :goto_0
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 28
    return-void
.end method

.method public h()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iput v1, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 13
    invoke-interface {v1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 16
    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 20
    move-result-wide v1

    .line 21
    iput-wide v1, p0, Landroidx/media3/exoplayer/video/v;->g:J

    .line 23
    return v0
.end method

.method public i()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 6
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/v;->g:J

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 18
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/x;->i()V

    .line 21
    return-void
.end method

.method public j()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->d:Z

    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/x;->j()V

    .line 16
    return-void
.end method

.method public k(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_2

    .line 4
    if-eq p1, v0, :cond_1

    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/v;->g(I)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 18
    throw p1

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    iput p1, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    iput v0, p0, Landroidx/media3/exoplayer/video/v;->e:I

    .line 25
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 27
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/x;->h()V

    .line 30
    return-void
.end method

.method public l()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/x;->h()V

    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/v;->h:J

    .line 13
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/v;->f:J

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/video/v;->g(I)V

    .line 19
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/v;->i:J

    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->n:Z

    .line 24
    return-void
.end method

.method public m(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/x;->m(I)V

    .line 6
    return-void
.end method

.method public n(Landroidx/media3/common/util/k;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/v;->l:Landroidx/media3/common/util/k;

    .line 3
    return-void
.end method

.method public o(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/x;->e(F)V

    .line 6
    return-void
.end method

.method public p(Landroid/view/Surface;)V
    .locals 3
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    iput-boolean v2, p0, Landroidx/media3/exoplayer/video/v;->m:Z

    .line 10
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/v;->n:Z

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 14
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/x;->k(Landroid/view/Surface;)V

    .line 17
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/video/v;->g(I)V

    .line 20
    return-void
.end method

.method public q(F)V
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 12
    iget v0, p0, Landroidx/media3/exoplayer/video/v;->k:F

    .line 14
    cmpl-float v0, p1, v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    return-void

    .line 19
    :cond_1
    iput p1, p0, Landroidx/media3/exoplayer/video/v;->k:F

    .line 21
    iget-object v0, p0, Landroidx/media3/exoplayer/video/v;->b:Landroidx/media3/exoplayer/video/x;

    .line 23
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/x;->g(F)V

    .line 26
    return-void
.end method

.method public r(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/v;->p:Z

    .line 3
    return-void
.end method
