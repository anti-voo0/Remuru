.class public final Landroidx/media3/extractor/ts/s;
.super Ljava/lang/Object;
.source "LatmReader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final A:I = 0x3

.field private static final B:I = 0x400

.field private static final C:I = 0x56

.field private static final D:I = 0xe0

.field private static final x:I = 0x0

.field private static final y:I = 0x1

.field private static final z:I = 0x2


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final b:I

.field private final c:Ljava/lang/String;

.field private final d:Landroidx/media3/common/util/s0;

.field private final e:Landroidx/media3/common/util/r0;

.field private f:Landroidx/media3/extractor/a1;

.field private g:Ljava/lang/String;

.field private h:Landroidx/media3/common/m0;

.field private i:I

.field private j:I

.field private k:I

.field private l:I

.field private m:J

.field private n:Z

.field private o:I

.field private p:I

.field private q:I

.field private r:Z

.field private s:J

.field private t:I

.field private u:J

.field private v:I

.field private w:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/s;->a:Ljava/lang/String;

    .line 6
    iput p2, p0, Landroidx/media3/extractor/ts/s;->b:I

    .line 8
    iput-object p3, p0, Landroidx/media3/extractor/ts/s;->c:Ljava/lang/String;

    .line 10
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 12
    const/16 p2, 0x400

    .line 14
    invoke-direct {p1, p2}, Landroidx/media3/common/util/s0;-><init>(I)V

    .line 17
    iput-object p1, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 19
    new-instance p2, Landroidx/media3/common/util/r0;

    .line 21
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 24
    move-result-object p1

    .line 25
    array-length p3, p1

    .line 26
    invoke-direct {p2, p1, p3}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 29
    iput-object p2, p0, Landroidx/media3/extractor/ts/s;->e:Landroidx/media3/common/util/r0;

    .line 31
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    iput-wide p1, p0, Landroidx/media3/extractor/ts/s;->m:J

    .line 38
    return-void
.end method

.method private static f(Landroidx/media3/common/util/r0;)J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 5
    move-result v0

    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 8
    mul-int/lit8 v0, v0, 0x8

    .line 10
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 13
    move-result p0

    .line 14
    int-to-long v0, p0

    .line 15
    return-wide v0
.end method

.method private g(Landroidx/media3/common/util/r0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/s;->n:Z

    .line 10
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/s;->l(Landroidx/media3/common/util/r0;)V

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/s;->n:Z

    .line 16
    if-nez v0, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    iget v0, p0, Landroidx/media3/extractor/ts/s;->o:I

    .line 21
    const/4 v1, 0x0

    .line 22
    if-nez v0, :cond_4

    .line 24
    iget v0, p0, Landroidx/media3/extractor/ts/s;->p:I

    .line 26
    if-nez v0, :cond_3

    .line 28
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/s;->j(Landroidx/media3/common/util/r0;)I

    .line 31
    move-result v0

    .line 32
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/ts/s;->k(Landroidx/media3/common/util/r0;I)V

    .line 35
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/s;->r:Z

    .line 37
    if-eqz v0, :cond_2

    .line 39
    iget-wide v0, p0, Landroidx/media3/extractor/ts/s;->s:J

    .line 41
    long-to-int v0, v0

    .line 42
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 45
    :cond_2
    :goto_1
    return-void

    .line 46
    :cond_3
    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 49
    move-result-object p1

    .line 50
    throw p1

    .line 51
    :cond_4
    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 54
    move-result-object p1

    .line 55
    throw p1
.end method

.method private h(Landroidx/media3/common/util/r0;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->b()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p1, v1}, Landroidx/media3/extractor/a;->e(Landroidx/media3/common/util/r0;Z)Landroidx/media3/extractor/a$c;

    .line 9
    move-result-object v1

    .line 10
    iget-object v2, v1, Landroidx/media3/extractor/a$c;->c:Ljava/lang/String;

    .line 12
    iput-object v2, p0, Landroidx/media3/extractor/ts/s;->w:Ljava/lang/String;

    .line 14
    iget v2, v1, Landroidx/media3/extractor/a$c;->a:I

    .line 16
    iput v2, p0, Landroidx/media3/extractor/ts/s;->t:I

    .line 18
    iget v1, v1, Landroidx/media3/extractor/a$c;->b:I

    .line 20
    iput v1, p0, Landroidx/media3/extractor/ts/s;->v:I

    .line 22
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->b()I

    .line 25
    move-result p1

    .line 26
    sub-int/2addr v0, p1

    .line 27
    return v0
.end method

.method private i(Landroidx/media3/common/util/r0;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 5
    move-result v1

    .line 6
    iput v1, p0, Landroidx/media3/extractor/ts/s;->q:I

    .line 8
    if-eqz v1, :cond_4

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v1, v2, :cond_3

    .line 13
    const/4 v3, 0x6

    .line 14
    if-eq v1, v0, :cond_2

    .line 16
    const/4 v0, 0x4

    .line 17
    if-eq v1, v0, :cond_2

    .line 19
    const/4 v0, 0x5

    .line 20
    if-eq v1, v0, :cond_2

    .line 22
    if-eq v1, v3, :cond_1

    .line 24
    const/4 v0, 0x7

    .line 25
    if-ne v1, v0, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 33
    throw p1

    .line 34
    :cond_1
    :goto_0
    invoke-virtual {p1, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 37
    return-void

    .line 38
    :cond_2
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 41
    return-void

    .line 42
    :cond_3
    const/16 v0, 0x9

    .line 44
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 47
    return-void

    .line 48
    :cond_4
    const/16 v0, 0x8

    .line 50
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 53
    return-void
.end method

.method private j(Landroidx/media3/common/util/r0;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/ts/s;->q:I

    .line 3
    if-nez v0, :cond_1

    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    const/16 v1, 0x8

    .line 8
    invoke-virtual {p1, v1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 11
    move-result v1

    .line 12
    add-int/2addr v0, v1

    .line 13
    const/16 v2, 0xff

    .line 15
    if-eq v1, v2, :cond_0

    .line 17
    return v0

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    invoke-static {p1, p1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 22
    move-result-object p1

    .line 23
    throw p1
.end method

.method private k(Landroidx/media3/common/util/r0;I)V
    .locals 10
    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->e()I

    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, v0, 0x7

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 10
    iget-object p1, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 12
    shr-int/lit8 v0, v0, 0x3

    .line 14
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 20
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 23
    move-result-object v0

    .line 24
    mul-int/lit8 v1, p2, 0x8

    .line 26
    invoke-virtual {p1, v0, v2, v1}, Landroidx/media3/common/util/r0;->i([BII)V

    .line 29
    iget-object p1, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 31
    invoke-virtual {p1, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 34
    :goto_0
    iget-object p1, p0, Landroidx/media3/extractor/ts/s;->f:Landroidx/media3/extractor/a1;

    .line 36
    iget-object v0, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 38
    invoke-interface {p1, v0, p2}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 41
    iget-wide v0, p0, Landroidx/media3/extractor/ts/s;->m:J

    .line 43
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    cmp-long p1, v0, v3

    .line 50
    if-eqz p1, :cond_1

    .line 52
    const/4 v2, 0x1

    .line 53
    :cond_1
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 56
    iget-object v3, p0, Landroidx/media3/extractor/ts/s;->f:Landroidx/media3/extractor/a1;

    .line 58
    iget-wide v4, p0, Landroidx/media3/extractor/ts/s;->m:J

    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v9, 0x0

    .line 62
    const/4 v6, 0x1

    .line 63
    move v7, p2

    .line 64
    invoke-interface/range {v3 .. v9}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 67
    iget-wide p1, p0, Landroidx/media3/extractor/ts/s;->m:J

    .line 69
    iget-wide v0, p0, Landroidx/media3/extractor/ts/s;->u:J

    .line 71
    add-long/2addr p1, v0

    .line 72
    iput-wide p1, p0, Landroidx/media3/extractor/ts/s;->m:J

    .line 74
    return-void
.end method

.method private l(Landroidx/media3/common/util/r0;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ne v1, v0, :cond_0

    .line 9
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 12
    move-result v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v3, v2

    .line 15
    :goto_0
    iput v3, p0, Landroidx/media3/extractor/ts/s;->o:I

    .line 17
    const/4 v4, 0x0

    .line 18
    if-nez v3, :cond_9

    .line 20
    if-ne v1, v0, :cond_1

    .line 22
    invoke-static {p1}, Landroidx/media3/extractor/ts/s;->f(Landroidx/media3/common/util/r0;)J

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_8

    .line 31
    const/4 v3, 0x6

    .line 32
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 35
    move-result v3

    .line 36
    iput v3, p0, Landroidx/media3/extractor/ts/s;->p:I

    .line 38
    const/4 v3, 0x4

    .line 39
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 42
    move-result v3

    .line 43
    const/4 v5, 0x3

    .line 44
    invoke-virtual {p1, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 47
    move-result v5

    .line 48
    if-nez v3, :cond_7

    .line 50
    if-nez v5, :cond_7

    .line 52
    const/16 v3, 0x8

    .line 54
    if-nez v1, :cond_2

    .line 56
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->e()I

    .line 59
    move-result v4

    .line 60
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/s;->h(Landroidx/media3/common/util/r0;)I

    .line 63
    move-result v5

    .line 64
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/r0;->q(I)V

    .line 67
    add-int/lit8 v4, v5, 0x7

    .line 69
    div-int/2addr v4, v3

    .line 70
    new-array v4, v4, [B

    .line 72
    invoke-virtual {p1, v4, v2, v5}, Landroidx/media3/common/util/r0;->i([BII)V

    .line 75
    new-instance v2, Landroidx/media3/common/m0$b;

    .line 77
    invoke-direct {v2}, Landroidx/media3/common/m0$b;-><init>()V

    .line 80
    iget-object v5, p0, Landroidx/media3/extractor/ts/s;->g:Ljava/lang/String;

    .line 82
    invoke-virtual {v2, v5}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 85
    iget-object v5, p0, Landroidx/media3/extractor/ts/s;->c:Ljava/lang/String;

    .line 87
    invoke-virtual {v2, v5}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 90
    const-string v5, "audio/mp4a-latm"

    .line 92
    invoke-virtual {v2, v5}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 95
    iget-object v5, p0, Landroidx/media3/extractor/ts/s;->w:Ljava/lang/String;

    .line 97
    invoke-virtual {v2, v5}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 100
    iget v5, p0, Landroidx/media3/extractor/ts/s;->v:I

    .line 102
    invoke-virtual {v2, v5}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 105
    iget v5, p0, Landroidx/media3/extractor/ts/s;->t:I

    .line 107
    invoke-virtual {v2, v5}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 110
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 113
    move-result-object v4

    .line 114
    invoke-virtual {v2, v4}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 117
    iget-object v4, p0, Landroidx/media3/extractor/ts/s;->a:Ljava/lang/String;

    .line 119
    invoke-virtual {v2, v4}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 122
    iget v4, p0, Landroidx/media3/extractor/ts/s;->b:I

    .line 124
    invoke-virtual {v2, v4}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 127
    invoke-virtual {v2}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 130
    move-result-object v2

    .line 131
    iget-object v4, p0, Landroidx/media3/extractor/ts/s;->h:Landroidx/media3/common/m0;

    .line 133
    invoke-virtual {v2, v4}, Landroidx/media3/common/m0;->equals(Ljava/lang/Object;)Z

    .line 136
    move-result v4

    .line 137
    if-nez v4, :cond_3

    .line 139
    iput-object v2, p0, Landroidx/media3/extractor/ts/s;->h:Landroidx/media3/common/m0;

    .line 141
    iget v4, v2, Landroidx/media3/common/m0;->I:I

    .line 143
    int-to-long v4, v4

    .line 144
    const-wide/32 v6, 0x3d090000

    .line 147
    div-long/2addr v6, v4

    .line 148
    iput-wide v6, p0, Landroidx/media3/extractor/ts/s;->u:J

    .line 150
    iget-object v4, p0, Landroidx/media3/extractor/ts/s;->f:Landroidx/media3/extractor/a1;

    .line 152
    invoke-interface {v4, v2}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 155
    goto :goto_1

    .line 156
    :cond_2
    invoke-static {p1}, Landroidx/media3/extractor/ts/s;->f(Landroidx/media3/common/util/r0;)J

    .line 159
    move-result-wide v4

    .line 160
    long-to-int v2, v4

    .line 161
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/s;->h(Landroidx/media3/common/util/r0;)I

    .line 164
    move-result v4

    .line 165
    sub-int/2addr v2, v4

    .line 166
    invoke-virtual {p1, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 169
    :cond_3
    :goto_1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/s;->i(Landroidx/media3/common/util/r0;)V

    .line 172
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 175
    move-result v2

    .line 176
    iput-boolean v2, p0, Landroidx/media3/extractor/ts/s;->r:Z

    .line 178
    const-wide/16 v4, 0x0

    .line 180
    iput-wide v4, p0, Landroidx/media3/extractor/ts/s;->s:J

    .line 182
    if-eqz v2, :cond_5

    .line 184
    if-ne v1, v0, :cond_4

    .line 186
    invoke-static {p1}, Landroidx/media3/extractor/ts/s;->f(Landroidx/media3/common/util/r0;)J

    .line 189
    move-result-wide v0

    .line 190
    iput-wide v0, p0, Landroidx/media3/extractor/ts/s;->s:J

    .line 192
    goto :goto_2

    .line 193
    :cond_4
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 196
    move-result v0

    .line 197
    iget-wide v1, p0, Landroidx/media3/extractor/ts/s;->s:J

    .line 199
    shl-long/2addr v1, v3

    .line 200
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 203
    move-result v4

    .line 204
    int-to-long v4, v4

    .line 205
    add-long/2addr v1, v4

    .line 206
    iput-wide v1, p0, Landroidx/media3/extractor/ts/s;->s:J

    .line 208
    if-nez v0, :cond_4

    .line 210
    :cond_5
    :goto_2
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_6

    .line 216
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 219
    :cond_6
    return-void

    .line 220
    :cond_7
    invoke-static {v4, v4}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 223
    move-result-object p1

    .line 224
    throw p1

    .line 225
    :cond_8
    invoke-static {v4, v4}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 228
    move-result-object p1

    .line 229
    throw p1

    .line 230
    :cond_9
    invoke-static {v4, v4}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 233
    move-result-object p1

    .line 234
    throw p1
.end method

.method private m(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 6
    iget-object p1, p0, Landroidx/media3/extractor/ts/s;->e:Landroidx/media3/common/util/r0;

    .line 8
    iget-object v0, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    array-length v1, v0

    .line 18
    invoke-virtual {p1, v0, v1}, Landroidx/media3/common/util/r0;->p([BI)V

    .line 21
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/s;->f:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_7

    .line 12
    iget v0, p0, Landroidx/media3/extractor/ts/s;->i:I

    .line 14
    const/16 v1, 0x56

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v0, :cond_6

    .line 19
    const/4 v3, 0x2

    .line 20
    const/4 v4, 0x0

    .line 21
    if-eq v0, v2, :cond_4

    .line 23
    const/4 v1, 0x3

    .line 24
    if-eq v0, v3, :cond_2

    .line 26
    if-ne v0, v1, :cond_1

    .line 28
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 31
    move-result v0

    .line 32
    iget v1, p0, Landroidx/media3/extractor/ts/s;->k:I

    .line 34
    iget v2, p0, Landroidx/media3/extractor/ts/s;->j:I

    .line 36
    sub-int/2addr v1, v2

    .line 37
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 40
    move-result v0

    .line 41
    iget-object v1, p0, Landroidx/media3/extractor/ts/s;->e:Landroidx/media3/common/util/r0;

    .line 43
    iget-object v1, v1, Landroidx/media3/common/util/r0;->a:[B

    .line 45
    iget v2, p0, Landroidx/media3/extractor/ts/s;->j:I

    .line 47
    invoke-virtual {p1, v1, v2, v0}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 50
    iget v1, p0, Landroidx/media3/extractor/ts/s;->j:I

    .line 52
    add-int/2addr v1, v0

    .line 53
    iput v1, p0, Landroidx/media3/extractor/ts/s;->j:I

    .line 55
    iget v0, p0, Landroidx/media3/extractor/ts/s;->k:I

    .line 57
    if-ne v1, v0, :cond_0

    .line 59
    iget-object v0, p0, Landroidx/media3/extractor/ts/s;->e:Landroidx/media3/common/util/r0;

    .line 61
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/r0;->q(I)V

    .line 64
    iget-object v0, p0, Landroidx/media3/extractor/ts/s;->e:Landroidx/media3/common/util/r0;

    .line 66
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/s;->g(Landroidx/media3/common/util/r0;)V

    .line 69
    iput v4, p0, Landroidx/media3/extractor/ts/s;->i:I

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 74
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 77
    throw p1

    .line 78
    :cond_2
    iget v0, p0, Landroidx/media3/extractor/ts/s;->l:I

    .line 80
    and-int/lit16 v0, v0, -0xe1

    .line 82
    shl-int/lit8 v0, v0, 0x8

    .line 84
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 87
    move-result v2

    .line 88
    or-int/2addr v0, v2

    .line 89
    iput v0, p0, Landroidx/media3/extractor/ts/s;->k:I

    .line 91
    iget-object v2, p0, Landroidx/media3/extractor/ts/s;->d:Landroidx/media3/common/util/s0;

    .line 93
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->f()[B

    .line 96
    move-result-object v2

    .line 97
    array-length v2, v2

    .line 98
    if-le v0, v2, :cond_3

    .line 100
    iget v0, p0, Landroidx/media3/extractor/ts/s;->k:I

    .line 102
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/s;->m(I)V

    .line 105
    :cond_3
    iput v4, p0, Landroidx/media3/extractor/ts/s;->j:I

    .line 107
    iput v1, p0, Landroidx/media3/extractor/ts/s;->i:I

    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 113
    move-result v0

    .line 114
    and-int/lit16 v2, v0, 0xe0

    .line 116
    const/16 v5, 0xe0

    .line 118
    if-ne v2, v5, :cond_5

    .line 120
    iput v0, p0, Landroidx/media3/extractor/ts/s;->l:I

    .line 122
    iput v3, p0, Landroidx/media3/extractor/ts/s;->i:I

    .line 124
    goto :goto_0

    .line 125
    :cond_5
    if-eq v0, v1, :cond_0

    .line 127
    iput v4, p0, Landroidx/media3/extractor/ts/s;->i:I

    .line 129
    goto :goto_0

    .line 130
    :cond_6
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 133
    move-result v0

    .line 134
    if-ne v0, v1, :cond_0

    .line 136
    iput v2, p0, Landroidx/media3/extractor/ts/s;->i:I

    .line 138
    goto/16 :goto_0

    .line 140
    :cond_7
    return-void
.end method

.method public b()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/extractor/ts/s;->i:I

    .line 4
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide v1, p0, Landroidx/media3/extractor/ts/s;->m:J

    .line 11
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/s;->n:Z

    .line 13
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 4
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-interface {p1, v0, v1}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Landroidx/media3/extractor/ts/s;->f:Landroidx/media3/extractor/a1;

    .line 15
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Landroidx/media3/extractor/ts/s;->g:Ljava/lang/String;

    .line 21
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/ts/s;->m:J

    .line 3
    return-void
.end method

.method public e(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
