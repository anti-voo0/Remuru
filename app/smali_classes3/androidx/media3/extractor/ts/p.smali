.class public final Landroidx/media3/extractor/ts/p;
.super Ljava/lang/Object;
.source "H264Reader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/p$b;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/ts/g0;

.field private final b:Z

.field private final c:Z

.field private final d:Ljava/lang/String;

.field private final e:Landroidx/media3/extractor/ts/w;

.field private final f:Landroidx/media3/extractor/ts/w;

.field private final g:Landroidx/media3/extractor/ts/w;

.field private h:J

.field private final i:[Z

.field private j:Ljava/lang/String;

.field private k:Landroidx/media3/extractor/a1;

.field private l:Landroidx/media3/extractor/ts/p$b;

.field private m:Z

.field private n:J

.field private o:Z

.field private final p:Landroidx/media3/common/util/s0;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/ts/g0;ZZLjava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/p;->a:Landroidx/media3/extractor/ts/g0;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/extractor/ts/p;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/media3/extractor/ts/p;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/media3/extractor/ts/p;->d:Ljava/lang/String;

    .line 12
    const/4 p1, 0x3

    .line 13
    new-array p1, p1, [Z

    .line 15
    iput-object p1, p0, Landroidx/media3/extractor/ts/p;->i:[Z

    .line 17
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 19
    const/4 p2, 0x7

    .line 20
    const/16 p3, 0x80

    .line 22
    invoke-direct {p1, p2, p3}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 25
    iput-object p1, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 27
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 29
    const/16 p2, 0x8

    .line 31
    invoke-direct {p1, p2, p3}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 34
    iput-object p1, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 36
    new-instance p1, Landroidx/media3/extractor/ts/w;

    .line 38
    const/4 p2, 0x6

    .line 39
    invoke-direct {p1, p2, p3}, Landroidx/media3/extractor/ts/w;-><init>(II)V

    .line 42
    iput-object p1, p0, Landroidx/media3/extractor/ts/p;->g:Landroidx/media3/extractor/ts/w;

    .line 44
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 49
    iput-wide p1, p0, Landroidx/media3/extractor/ts/p;->n:J

    .line 51
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 53
    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    .line 56
    iput-object p1, p0, Landroidx/media3/extractor/ts/p;->p:Landroidx/media3/common/util/s0;

    .line 58
    return-void
.end method

.method private f()V
    .locals 1
    .annotation runtime Lxc/d;
        value = {
            "output",
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->k:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 8
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method private g(JIIJ)V
    .locals 7
    .annotation runtime Lxc/m;
        value = {
            "output",
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p;->m:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/p$b;->c()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_3

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 15
    invoke-virtual {v0, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 18
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 20
    invoke-virtual {v0, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 23
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p;->m:Z

    .line 25
    const/4 v1, 0x3

    .line 26
    if-nez v0, :cond_1

    .line 28
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 30
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->c()Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 36
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 38
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->c()Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_3

    .line 44
    new-instance v0, Ljava/util/ArrayList;

    .line 46
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 49
    iget-object v2, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 51
    iget-object v3, v2, Landroidx/media3/extractor/ts/w;->d:[B

    .line 53
    iget v2, v2, Landroidx/media3/extractor/ts/w;->e:I

    .line 55
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    iget-object v2, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 64
    iget-object v3, v2, Landroidx/media3/extractor/ts/w;->d:[B

    .line 66
    iget v2, v2, Landroidx/media3/extractor/ts/w;->e:I

    .line 68
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    iget-object v2, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 77
    iget-object v3, v2, Landroidx/media3/extractor/ts/w;->d:[B

    .line 79
    iget v2, v2, Landroidx/media3/extractor/ts/w;->e:I

    .line 81
    invoke-static {v3, v1, v2}, Landroidx/media3/container/h;->G([BII)Landroidx/media3/container/h$m;

    .line 84
    move-result-object v2

    .line 85
    iget-object v3, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 87
    iget-object v4, v3, Landroidx/media3/extractor/ts/w;->d:[B

    .line 89
    iget v3, v3, Landroidx/media3/extractor/ts/w;->e:I

    .line 91
    invoke-static {v4, v1, v3}, Landroidx/media3/container/h;->E([BII)Landroidx/media3/container/h$l;

    .line 94
    move-result-object v1

    .line 95
    iget v3, v2, Landroidx/media3/container/h$m;->a:I

    .line 97
    iget v4, v2, Landroidx/media3/container/h$m;->b:I

    .line 99
    iget v5, v2, Landroidx/media3/container/h$m;->c:I

    .line 101
    invoke-static {v3, v4, v5}, Landroidx/media3/common/util/m;->g(III)Ljava/lang/String;

    .line 104
    move-result-object v3

    .line 105
    iget-object v4, p0, Landroidx/media3/extractor/ts/p;->k:Landroidx/media3/extractor/a1;

    .line 107
    new-instance v5, Landroidx/media3/common/m0$b;

    .line 109
    invoke-direct {v5}, Landroidx/media3/common/m0$b;-><init>()V

    .line 112
    iget-object v6, p0, Landroidx/media3/extractor/ts/p;->j:Ljava/lang/String;

    .line 114
    invoke-virtual {v5, v6}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 117
    iget-object v6, p0, Landroidx/media3/extractor/ts/p;->d:Ljava/lang/String;

    .line 119
    invoke-virtual {v5, v6}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 122
    const-string v6, "video/avc"

    .line 124
    invoke-virtual {v5, v6}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 127
    invoke-virtual {v5, v3}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 130
    iget v3, v2, Landroidx/media3/container/h$m;->f:I

    .line 132
    invoke-virtual {v5, v3}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 135
    iget v3, v2, Landroidx/media3/container/h$m;->g:I

    .line 137
    invoke-virtual {v5, v3}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 140
    new-instance v3, Landroidx/media3/common/a0$b;

    .line 142
    invoke-direct {v3}, Landroidx/media3/common/a0$b;-><init>()V

    .line 145
    iget v6, v2, Landroidx/media3/container/h$m;->q:I

    .line 147
    invoke-virtual {v3, v6}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    .line 150
    iget v6, v2, Landroidx/media3/container/h$m;->r:I

    .line 152
    invoke-virtual {v3, v6}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    .line 155
    iget v6, v2, Landroidx/media3/container/h$m;->s:I

    .line 157
    invoke-virtual {v3, v6}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 160
    iget v6, v2, Landroidx/media3/container/h$m;->i:I

    .line 162
    add-int/lit8 v6, v6, 0x8

    .line 164
    invoke-virtual {v3, v6}, Landroidx/media3/common/a0$b;->g(I)Landroidx/media3/common/a0$b;

    .line 167
    iget v6, v2, Landroidx/media3/container/h$m;->j:I

    .line 169
    add-int/lit8 v6, v6, 0x8

    .line 171
    invoke-virtual {v3, v6}, Landroidx/media3/common/a0$b;->b(I)Landroidx/media3/common/a0$b;

    .line 174
    invoke-virtual {v3}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 177
    move-result-object v3

    .line 178
    invoke-virtual {v5, v3}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    .line 181
    iget v3, v2, Landroidx/media3/container/h$m;->h:F

    .line 183
    invoke-virtual {v5, v3}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    .line 186
    invoke-virtual {v5, v0}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 189
    iget v0, v2, Landroidx/media3/container/h$m;->t:I

    .line 191
    invoke-virtual {v5, v0}, Landroidx/media3/common/m0$b;->q0(I)Landroidx/media3/common/m0$b;

    .line 194
    invoke-virtual {v5}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 197
    move-result-object v0

    .line 198
    invoke-interface {v4, v0}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 201
    const/4 v0, 0x1

    .line 202
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/p;->m:Z

    .line 204
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->a:Landroidx/media3/extractor/ts/g0;

    .line 206
    iget v3, v2, Landroidx/media3/container/h$m;->t:I

    .line 208
    invoke-virtual {v0, v3}, Landroidx/media3/extractor/ts/g0;->f(I)V

    .line 211
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 213
    invoke-virtual {v0, v2}, Landroidx/media3/extractor/ts/p$b;->f(Landroidx/media3/container/h$m;)V

    .line 216
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 218
    invoke-virtual {v0, v1}, Landroidx/media3/extractor/ts/p$b;->e(Landroidx/media3/container/h$l;)V

    .line 221
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 223
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 226
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 228
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 231
    goto :goto_0

    .line 232
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 234
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->c()Z

    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_2

    .line 240
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 242
    iget-object v2, v0, Landroidx/media3/extractor/ts/w;->d:[B

    .line 244
    iget v0, v0, Landroidx/media3/extractor/ts/w;->e:I

    .line 246
    invoke-static {v2, v1, v0}, Landroidx/media3/container/h;->G([BII)Landroidx/media3/container/h$m;

    .line 249
    move-result-object v0

    .line 250
    iget-object v1, p0, Landroidx/media3/extractor/ts/p;->a:Landroidx/media3/extractor/ts/g0;

    .line 252
    iget v2, v0, Landroidx/media3/container/h$m;->t:I

    .line 254
    invoke-virtual {v1, v2}, Landroidx/media3/extractor/ts/g0;->f(I)V

    .line 257
    iget-object v1, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 259
    invoke-virtual {v1, v0}, Landroidx/media3/extractor/ts/p$b;->f(Landroidx/media3/container/h$m;)V

    .line 262
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 264
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 267
    goto :goto_0

    .line 268
    :cond_2
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 270
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->c()Z

    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_3

    .line 276
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 278
    iget-object v2, v0, Landroidx/media3/extractor/ts/w;->d:[B

    .line 280
    iget v0, v0, Landroidx/media3/extractor/ts/w;->e:I

    .line 282
    invoke-static {v2, v1, v0}, Landroidx/media3/container/h;->E([BII)Landroidx/media3/container/h$l;

    .line 285
    move-result-object v0

    .line 286
    iget-object v1, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 288
    invoke-virtual {v1, v0}, Landroidx/media3/extractor/ts/p$b;->e(Landroidx/media3/container/h$l;)V

    .line 291
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 293
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 296
    :cond_3
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->g:Landroidx/media3/extractor/ts/w;

    .line 298
    invoke-virtual {v0, p4}, Landroidx/media3/extractor/ts/w;->b(I)Z

    .line 301
    move-result p4

    .line 302
    if-eqz p4, :cond_4

    .line 304
    iget-object p4, p0, Landroidx/media3/extractor/ts/p;->g:Landroidx/media3/extractor/ts/w;

    .line 306
    iget-object v0, p4, Landroidx/media3/extractor/ts/w;->d:[B

    .line 308
    iget p4, p4, Landroidx/media3/extractor/ts/w;->e:I

    .line 310
    invoke-static {v0, p4}, Landroidx/media3/container/h;->P([BI)I

    .line 313
    move-result p4

    .line 314
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->p:Landroidx/media3/common/util/s0;

    .line 316
    iget-object v1, p0, Landroidx/media3/extractor/ts/p;->g:Landroidx/media3/extractor/ts/w;

    .line 318
    iget-object v1, v1, Landroidx/media3/extractor/ts/w;->d:[B

    .line 320
    invoke-virtual {v0, v1, p4}, Landroidx/media3/common/util/s0;->h0([BI)V

    .line 323
    iget-object p4, p0, Landroidx/media3/extractor/ts/p;->p:Landroidx/media3/common/util/s0;

    .line 325
    const/4 v0, 0x4

    .line 326
    invoke-virtual {p4, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 329
    iget-object p4, p0, Landroidx/media3/extractor/ts/p;->a:Landroidx/media3/extractor/ts/g0;

    .line 331
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->p:Landroidx/media3/common/util/s0;

    .line 333
    invoke-virtual {p4, p5, p6, v0}, Landroidx/media3/extractor/ts/g0;->c(JLandroidx/media3/common/util/s0;)V

    .line 336
    :cond_4
    iget-object p4, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 338
    iget-boolean p5, p0, Landroidx/media3/extractor/ts/p;->m:Z

    .line 340
    invoke-virtual {p4, p1, p2, p3, p5}, Landroidx/media3/extractor/ts/p$b;->b(JIZ)Z

    .line 343
    move-result p1

    .line 344
    if-eqz p1, :cond_5

    .line 346
    const/4 p1, 0x0

    .line 347
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/p;->o:Z

    .line 349
    :cond_5
    return-void
.end method

.method private h([BII)V
    .locals 1
    .annotation runtime Lxc/m;
        value = {
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p;->m:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/p$b;->c()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 15
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 18
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 20
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->g:Landroidx/media3/extractor/ts/w;

    .line 25
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/w;->a([BII)V

    .line 28
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 30
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/extractor/ts/p$b;->a([BII)V

    .line 33
    return-void
.end method

.method private i(JIJ)V
    .locals 8
    .annotation runtime Lxc/m;
        value = {
            "sampleReader"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p;->m:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/p$b;->c()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 15
    invoke-virtual {v0, p3}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 18
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 20
    invoke-virtual {v0, p3}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->g:Landroidx/media3/extractor/ts/w;

    .line 25
    invoke-virtual {v0, p3}, Landroidx/media3/extractor/ts/w;->e(I)V

    .line 28
    iget-object v1, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 30
    iget-boolean v7, p0, Landroidx/media3/extractor/ts/p;->o:Z

    .line 32
    move-wide v2, p1

    .line 33
    move v4, p3

    .line 34
    move-wide v5, p4

    .line 35
    invoke-virtual/range {v1 .. v7}, Landroidx/media3/extractor/ts/p$b;->i(JIJZ)V

    .line 38
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 14

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/ts/p;->f()V

    .line 4
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 7
    move-result v1

    .line 8
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 11
    move-result v7

    .line 12
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 15
    move-result-object v8

    .line 16
    iget-wide v2, p0, Landroidx/media3/extractor/ts/p;->h:J

    .line 18
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 21
    move-result v4

    .line 22
    int-to-long v4, v4

    .line 23
    add-long/2addr v2, v4

    .line 24
    iput-wide v2, p0, Landroidx/media3/extractor/ts/p;->h:J

    .line 26
    iget-object v2, p0, Landroidx/media3/extractor/ts/p;->k:Landroidx/media3/extractor/a1;

    .line 28
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 31
    move-result v3

    .line 32
    invoke-interface {v2, p1, v3}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 35
    :goto_0
    iget-object v2, p0, Landroidx/media3/extractor/ts/p;->i:[Z

    .line 37
    invoke-static {v8, v1, v7, v2}, Landroidx/media3/container/h;->f([BII[Z)I

    .line 40
    move-result v2

    .line 41
    if-ne v2, v7, :cond_0

    .line 43
    invoke-direct {p0, v8, v1, v7}, Landroidx/media3/extractor/ts/p;->h([BII)V

    .line 46
    return-void

    .line 47
    :cond_0
    invoke-static {v8, v2}, Landroidx/media3/container/h;->l([BI)I

    .line 50
    move-result v9

    .line 51
    if-lez v2, :cond_1

    .line 53
    add-int/lit8 v3, v2, -0x1

    .line 55
    aget-byte v3, v8, v3

    .line 57
    if-nez v3, :cond_1

    .line 59
    add-int/lit8 v2, v2, -0x1

    .line 61
    const/4 v3, 0x4

    .line 62
    :goto_1
    move v10, v2

    .line 63
    move v11, v3

    .line 64
    goto :goto_2

    .line 65
    :cond_1
    const/4 v3, 0x3

    .line 66
    goto :goto_1

    .line 67
    :goto_2
    sub-int v2, v10, v1

    .line 69
    if-lez v2, :cond_2

    .line 71
    invoke-direct {p0, v8, v1, v10}, Landroidx/media3/extractor/ts/p;->h([BII)V

    .line 74
    :cond_2
    sub-int v3, v7, v10

    .line 76
    iget-wide v4, p0, Landroidx/media3/extractor/ts/p;->h:J

    .line 78
    int-to-long v12, v3

    .line 79
    sub-long/2addr v4, v12

    .line 80
    if-gez v2, :cond_3

    .line 82
    neg-int v1, v2

    .line 83
    :goto_3
    move-wide v12, v4

    .line 84
    goto :goto_4

    .line 85
    :cond_3
    const/4 v1, 0x0

    .line 86
    goto :goto_3

    .line 87
    :goto_4
    iget-wide v5, p0, Landroidx/media3/extractor/ts/p;->n:J

    .line 89
    move-object v0, p0

    .line 90
    move v4, v1

    .line 91
    move-wide v1, v12

    .line 92
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/ts/p;->g(JIIJ)V

    .line 95
    iget-wide v4, p0, Landroidx/media3/extractor/ts/p;->n:J

    .line 97
    move v3, v9

    .line 98
    invoke-direct/range {v0 .. v5}, Landroidx/media3/extractor/ts/p;->i(JIJ)V

    .line 101
    add-int v1, v10, v11

    .line 103
    goto :goto_0
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/extractor/ts/p;->h:J

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/p;->o:Z

    .line 8
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    iput-wide v0, p0, Landroidx/media3/extractor/ts/p;->n:J

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->i:[Z

    .line 17
    invoke-static {v0}, Landroidx/media3/container/h;->c([Z)V

    .line 20
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->e:Landroidx/media3/extractor/ts/w;

    .line 22
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 25
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->f:Landroidx/media3/extractor/ts/w;

    .line 27
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 30
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->g:Landroidx/media3/extractor/ts/w;

    .line 32
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/w;->d()V

    .line 35
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->a:Landroidx/media3/extractor/ts/g0;

    .line 37
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/g0;->b()V

    .line 40
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 42
    if-eqz v0, :cond_0

    .line 44
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/p$b;->g()V

    .line 47
    :cond_0
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 4
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/extractor/ts/p;->j:Ljava/lang/String;

    .line 10
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/media3/extractor/ts/p;->k:Landroidx/media3/extractor/a1;

    .line 21
    new-instance v1, Landroidx/media3/extractor/ts/p$b;

    .line 23
    iget-boolean v2, p0, Landroidx/media3/extractor/ts/p;->b:Z

    .line 25
    iget-boolean v3, p0, Landroidx/media3/extractor/ts/p;->c:Z

    .line 27
    invoke-direct {v1, v0, v2, v3}, Landroidx/media3/extractor/ts/p$b;-><init>(Landroidx/media3/extractor/a1;ZZ)V

    .line 30
    iput-object v1, p0, Landroidx/media3/extractor/ts/p;->l:Landroidx/media3/extractor/ts/p$b;

    .line 32
    iget-object v0, p0, Landroidx/media3/extractor/ts/p;->a:Landroidx/media3/extractor/ts/g0;

    .line 34
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/ts/g0;->d(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V

    .line 37
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/ts/p;->n:J

    .line 3
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/p;->o:Z

    .line 5
    and-int/lit8 p2, p3, 0x2

    .line 7
    if-eqz p2, :cond_0

    .line 9
    const/4 p2, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p2, 0x0

    .line 12
    :goto_0
    or-int/2addr p1, p2

    .line 13
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/p;->o:Z

    .line 15
    return-void
.end method

.method public e(Z)V
    .locals 14

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/extractor/ts/p;->f()V

    .line 4
    if-eqz p1, :cond_0

    .line 6
    iget-object p1, p0, Landroidx/media3/extractor/ts/p;->a:Landroidx/media3/extractor/ts/g0;

    .line 8
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/g0;->e()V

    .line 11
    iget-wide v1, p0, Landroidx/media3/extractor/ts/p;->h:J

    .line 13
    const/4 v4, 0x0

    .line 14
    iget-wide v5, p0, Landroidx/media3/extractor/ts/p;->n:J

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v0, p0

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/media3/extractor/ts/p;->g(JIIJ)V

    .line 21
    move-object v7, v0

    .line 22
    iget-wide v8, v7, Landroidx/media3/extractor/ts/p;->h:J

    .line 24
    const/16 v10, 0x9

    .line 26
    iget-wide v11, v7, Landroidx/media3/extractor/ts/p;->n:J

    .line 28
    invoke-direct/range {v7 .. v12}, Landroidx/media3/extractor/ts/p;->i(JIJ)V

    .line 31
    iget-wide v8, v7, Landroidx/media3/extractor/ts/p;->h:J

    .line 33
    const/4 v11, 0x0

    .line 34
    iget-wide v12, v7, Landroidx/media3/extractor/ts/p;->n:J

    .line 36
    const/4 v10, 0x0

    .line 37
    invoke-direct/range {v7 .. v13}, Landroidx/media3/extractor/ts/p;->g(JIIJ)V

    .line 40
    :cond_0
    return-void
.end method
