.class final Landroidx/media3/common/util/y0$c;
.super Ljava/lang/Object;
.source "StuckPlayerDetector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private final a:I

.field private b:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:I

.field private d:I

.field private e:J

.field private f:J

.field private g:Z

.field private h:J

.field final synthetic i:Landroidx/media3/common/util/y0;


# direct methods
.method public constructor <init>(Landroidx/media3/common/util/y0;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/media3/common/util/y0$c;->a:I

    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/media3/common/m1;->getPlaybackState()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v1, :cond_5

    .line 15
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 17
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Landroidx/media3/common/m1;->p0()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_5

    .line 27
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 29
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Landroidx/media3/common/m1;->M1()I

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 39
    goto/16 :goto_1

    .line 41
    :cond_0
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 43
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 57
    const/4 v1, 0x0

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object v1, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 61
    invoke-static {v1}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v1}, Landroidx/media3/common/m1;->x0()I

    .line 68
    move-result v1

    .line 69
    invoke-virtual {v0, v1}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 72
    move-result-object v1

    .line 73
    :goto_0
    iget-object v3, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 75
    invoke-static {v3}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 78
    move-result-object v3

    .line 79
    invoke-interface {v3}, Landroidx/media3/common/m1;->a0()I

    .line 82
    move-result v3

    .line 83
    iget-object v4, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 85
    invoke-static {v4}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 88
    move-result-object v4

    .line 89
    invoke-interface {v4}, Landroidx/media3/common/m1;->C0()I

    .line 92
    move-result v4

    .line 93
    iget-object v5, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 95
    invoke-static {v5}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 98
    move-result-object v5

    .line 99
    invoke-interface {v5}, Landroidx/media3/common/m1;->m2()J

    .line 102
    move-result-wide v5

    .line 103
    iget-object v7, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 105
    invoke-static {v7}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 108
    move-result-object v7

    .line 109
    invoke-interface {v7}, Landroidx/media3/common/m1;->b1()J

    .line 112
    move-result-wide v7

    .line 113
    sub-long v7, v5, v7

    .line 115
    const-wide/16 v9, 0x0

    .line 117
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 120
    move-result-wide v7

    .line 121
    iget-object v11, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 123
    invoke-static {v11}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 126
    move-result-object v11

    .line 127
    invoke-interface {v11}, Landroidx/media3/common/m1;->x()J

    .line 130
    move-result-wide v11

    .line 131
    sub-long/2addr v11, v7

    .line 132
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 135
    move-result-wide v7

    .line 136
    if-eqz v1, :cond_2

    .line 138
    const/4 v9, -0x1

    .line 139
    if-ne v3, v9, :cond_2

    .line 141
    iget-object v9, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 143
    invoke-static {v9}, Landroidx/media3/common/util/y0;->e(Landroidx/media3/common/util/y0;)Landroidx/media3/common/o4$b;

    .line 146
    move-result-object v9

    .line 147
    invoke-virtual {v0, v1, v9}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 150
    move-result-object v0

    .line 151
    iget-wide v9, v0, Landroidx/media3/common/o4$b;->e:J

    .line 153
    invoke-static {v9, v10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 156
    move-result-wide v9

    .line 157
    sub-long/2addr v5, v9

    .line 158
    :cond_2
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 160
    invoke-static {v0}, Landroidx/media3/common/util/y0;->f(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/k;

    .line 163
    move-result-object v0

    .line 164
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 167
    move-result-wide v9

    .line 168
    iget-boolean v0, p0, Landroidx/media3/common/util/y0$c;->g:Z

    .line 170
    if-eqz v0, :cond_4

    .line 172
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->b:Ljava/lang/Object;

    .line 174
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_4

    .line 180
    iget v0, p0, Landroidx/media3/common/util/y0$c;->c:I

    .line 182
    if-ne v3, v0, :cond_4

    .line 184
    iget v0, p0, Landroidx/media3/common/util/y0$c;->d:I

    .line 186
    if-ne v4, v0, :cond_4

    .line 188
    iget-wide v11, p0, Landroidx/media3/common/util/y0$c;->e:J

    .line 190
    cmp-long v0, v5, v11

    .line 192
    if-nez v0, :cond_4

    .line 194
    iget-wide v11, p0, Landroidx/media3/common/util/y0$c;->f:J

    .line 196
    cmp-long v0, v7, v11

    .line 198
    if-nez v0, :cond_4

    .line 200
    iget-wide v0, p0, Landroidx/media3/common/util/y0$c;->h:J

    .line 202
    sub-long/2addr v9, v0

    .line 203
    iget v0, p0, Landroidx/media3/common/util/y0$c;->a:I

    .line 205
    int-to-long v0, v0

    .line 206
    cmp-long v0, v9, v0

    .line 208
    if-ltz v0, :cond_3

    .line 210
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 212
    invoke-static {v0}, Landroidx/media3/common/util/y0;->g(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/y0$b;

    .line 215
    move-result-object v0

    .line 216
    new-instance v1, Landroidx/media3/common/util/StuckPlayerException;

    .line 218
    iget v3, p0, Landroidx/media3/common/util/y0$c;->a:I

    .line 220
    invoke-direct {v1, v2, v3}, Landroidx/media3/common/util/StuckPlayerException;-><init>(II)V

    .line 223
    invoke-interface {v0, v1}, Landroidx/media3/common/util/y0$b;->D(Landroidx/media3/common/util/StuckPlayerException;)V

    .line 226
    :cond_3
    return-void

    .line 227
    :cond_4
    iput-boolean v2, p0, Landroidx/media3/common/util/y0$c;->g:Z

    .line 229
    iput-wide v9, p0, Landroidx/media3/common/util/y0$c;->h:J

    .line 231
    iput-object v1, p0, Landroidx/media3/common/util/y0$c;->b:Ljava/lang/Object;

    .line 233
    iput v3, p0, Landroidx/media3/common/util/y0$c;->c:I

    .line 235
    iput v4, p0, Landroidx/media3/common/util/y0$c;->d:I

    .line 237
    iput-wide v5, p0, Landroidx/media3/common/util/y0$c;->e:J

    .line 239
    iput-wide v7, p0, Landroidx/media3/common/util/y0$c;->f:J

    .line 241
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 243
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 246
    move-result-object v0

    .line 247
    invoke-interface {v0, v2}, Landroidx/media3/common/util/x;->p(I)V

    .line 250
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 252
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 255
    move-result-object v0

    .line 256
    iget v1, p0, Landroidx/media3/common/util/y0$c;->a:I

    .line 258
    invoke-interface {v0, v2, v1}, Landroidx/media3/common/util/x;->a(II)Z

    .line 261
    return-void

    .line 262
    :cond_5
    :goto_1
    iget-boolean v0, p0, Landroidx/media3/common/util/y0$c;->g:Z

    .line 264
    if-eqz v0, :cond_6

    .line 266
    iget-object v0, p0, Landroidx/media3/common/util/y0$c;->i:Landroidx/media3/common/util/y0;

    .line 268
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 271
    move-result-object v0

    .line 272
    invoke-interface {v0, v2}, Landroidx/media3/common/util/x;->p(I)V

    .line 275
    :cond_6
    const/4 v0, 0x0

    .line 276
    iput-boolean v0, p0, Landroidx/media3/common/util/y0$c;->g:Z

    .line 278
    return-void
.end method
