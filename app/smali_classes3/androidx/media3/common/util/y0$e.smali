.class final Landroidx/media3/common/util/y0$e;
.super Ljava/lang/Object;
.source "StuckPlayerDetector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "e"
.end annotation


# instance fields
.field private final a:I

.field private b:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:I

.field private d:I

.field private e:Z

.field private f:J

.field final synthetic g:Landroidx/media3/common/util/y0;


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
    iput-object p1, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/media3/common/util/y0$e;->a:I

    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    const/4 v1, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 21
    invoke-static {v1}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Landroidx/media3/common/m1;->x0()I

    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0, v1}, Landroidx/media3/common/o4;->v(I)Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    :goto_0
    iget-object v2, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 35
    invoke-static {v2}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Landroidx/media3/common/m1;->a0()I

    .line 42
    move-result v2

    .line 43
    iget-object v3, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 45
    invoke-static {v3}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 48
    move-result-object v3

    .line 49
    invoke-interface {v3}, Landroidx/media3/common/m1;->C0()I

    .line 52
    move-result v3

    .line 53
    iget-object v4, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 55
    invoke-static {v4}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 58
    move-result-object v4

    .line 59
    invoke-interface {v4}, Landroidx/media3/common/m1;->b1()J

    .line 62
    move-result-wide v4

    .line 63
    const/4 v6, -0x1

    .line 64
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    if-eqz v1, :cond_1

    .line 71
    if-ne v2, v6, :cond_1

    .line 73
    iget-object v6, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 75
    invoke-static {v6}, Landroidx/media3/common/util/y0;->e(Landroidx/media3/common/util/y0;)Landroidx/media3/common/o4$b;

    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v0, v1, v6}, Landroidx/media3/common/o4;->o(Ljava/lang/Object;Landroidx/media3/common/o4$b;)Landroidx/media3/common/o4$b;

    .line 82
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 84
    invoke-static {v0}, Landroidx/media3/common/util/y0;->e(Landroidx/media3/common/util/y0;)Landroidx/media3/common/o4$b;

    .line 87
    move-result-object v0

    .line 88
    iget-wide v9, v0, Landroidx/media3/common/o4$b;->e:J

    .line 90
    invoke-static {v9, v10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 93
    move-result-wide v9

    .line 94
    sub-long/2addr v4, v9

    .line 95
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 97
    invoke-static {v0}, Landroidx/media3/common/util/y0;->e(Landroidx/media3/common/util/y0;)Landroidx/media3/common/o4$b;

    .line 100
    move-result-object v0

    .line 101
    iget-wide v9, v0, Landroidx/media3/common/o4$b;->d:J

    .line 103
    invoke-static {v9, v10}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 106
    move-result-wide v9

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    if-eq v2, v6, :cond_2

    .line 110
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 112
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0}, Landroidx/media3/common/m1;->b()J

    .line 119
    move-result-wide v9

    .line 120
    goto :goto_1

    .line 121
    :cond_2
    move-wide v9, v7

    .line 122
    :goto_1
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 124
    invoke-static {v0}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 127
    move-result-object v0

    .line 128
    invoke-interface {v0}, Landroidx/media3/common/m1;->l()Z

    .line 131
    move-result v0

    .line 132
    const/4 v6, 0x3

    .line 133
    if-eqz v0, :cond_6

    .line 135
    cmp-long v11, v9, v7

    .line 137
    if-eqz v11, :cond_6

    .line 139
    cmp-long v11, v4, v9

    .line 141
    if-gez v11, :cond_3

    .line 143
    goto :goto_2

    .line 144
    :cond_3
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 146
    invoke-static {v0}, Landroidx/media3/common/util/y0;->f(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/k;

    .line 149
    move-result-object v0

    .line 150
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 153
    move-result-wide v4

    .line 154
    iget-boolean v0, p0, Landroidx/media3/common/util/y0$e;->e:Z

    .line 156
    if-eqz v0, :cond_5

    .line 158
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->b:Ljava/lang/Object;

    .line 160
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_5

    .line 166
    iget v0, p0, Landroidx/media3/common/util/y0$e;->c:I

    .line 168
    if-ne v2, v0, :cond_5

    .line 170
    iget v0, p0, Landroidx/media3/common/util/y0$e;->d:I

    .line 172
    if-ne v3, v0, :cond_5

    .line 174
    iget-wide v0, p0, Landroidx/media3/common/util/y0$e;->f:J

    .line 176
    sub-long/2addr v4, v0

    .line 177
    iget v0, p0, Landroidx/media3/common/util/y0$e;->a:I

    .line 179
    int-to-long v0, v0

    .line 180
    cmp-long v0, v4, v0

    .line 182
    if-ltz v0, :cond_4

    .line 184
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 186
    invoke-static {v0}, Landroidx/media3/common/util/y0;->g(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/y0$b;

    .line 189
    move-result-object v0

    .line 190
    new-instance v1, Landroidx/media3/common/util/StuckPlayerException;

    .line 192
    iget v2, p0, Landroidx/media3/common/util/y0$e;->a:I

    .line 194
    invoke-direct {v1, v6, v2}, Landroidx/media3/common/util/StuckPlayerException;-><init>(II)V

    .line 197
    invoke-interface {v0, v1}, Landroidx/media3/common/util/y0$b;->D(Landroidx/media3/common/util/StuckPlayerException;)V

    .line 200
    :cond_4
    return-void

    .line 201
    :cond_5
    const/4 v0, 0x1

    .line 202
    iput-boolean v0, p0, Landroidx/media3/common/util/y0$e;->e:Z

    .line 204
    iput-wide v4, p0, Landroidx/media3/common/util/y0$e;->f:J

    .line 206
    iput-object v1, p0, Landroidx/media3/common/util/y0$e;->b:Ljava/lang/Object;

    .line 208
    iput v2, p0, Landroidx/media3/common/util/y0$e;->c:I

    .line 210
    iput v3, p0, Landroidx/media3/common/util/y0$e;->d:I

    .line 212
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 214
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 217
    move-result-object v0

    .line 218
    invoke-interface {v0, v6}, Landroidx/media3/common/util/x;->p(I)V

    .line 221
    iget-object v0, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 223
    invoke-static {v0}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 226
    move-result-object v0

    .line 227
    iget v1, p0, Landroidx/media3/common/util/y0$e;->a:I

    .line 229
    invoke-interface {v0, v6, v1}, Landroidx/media3/common/util/x;->a(II)Z

    .line 232
    return-void

    .line 233
    :cond_6
    :goto_2
    iget-object v1, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 235
    invoke-static {v1}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 238
    move-result-object v1

    .line 239
    invoke-interface {v1, v6}, Landroidx/media3/common/util/x;->p(I)V

    .line 242
    if-eqz v0, :cond_7

    .line 244
    cmp-long v0, v9, v7

    .line 246
    if-eqz v0, :cond_7

    .line 248
    sub-long/2addr v9, v4

    .line 249
    long-to-float v0, v9

    .line 250
    iget-object v1, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 252
    invoke-static {v1}, Landroidx/media3/common/util/y0;->c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;

    .line 255
    move-result-object v1

    .line 256
    invoke-interface {v1}, Landroidx/media3/common/m1;->d()Landroidx/media3/common/l1;

    .line 259
    move-result-object v1

    .line 260
    iget v1, v1, Landroidx/media3/common/l1;->a:F

    .line 262
    div-float/2addr v0, v1

    .line 263
    iget-object v1, p0, Landroidx/media3/common/util/y0$e;->g:Landroidx/media3/common/util/y0;

    .line 265
    invoke-static {v1}, Landroidx/media3/common/util/y0;->d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;

    .line 268
    move-result-object v1

    .line 269
    float-to-double v2, v0

    .line 270
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 273
    move-result-wide v2

    .line 274
    double-to-int v0, v2

    .line 275
    invoke-interface {v1, v6, v0}, Landroidx/media3/common/util/x;->a(II)Z

    .line 278
    :cond_7
    const/4 v0, 0x0

    .line 279
    iput-boolean v0, p0, Landroidx/media3/common/util/y0$e;->e:Z

    .line 281
    return-void
.end method
