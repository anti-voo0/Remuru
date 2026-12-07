.class public final Landroidx/media3/extractor/ts/c;
.super Ljava/lang/Object;
.source "Ac3Reader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final o:I = 0x0

.field private static final p:I = 0x1

.field private static final q:I = 0x2

.field private static final r:I = 0x80


# instance fields
.field private final a:Landroidx/media3/common/util/r0;

.field private final b:Landroidx/media3/common/util/s0;

.field private final c:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:I

.field private final e:Ljava/lang/String;

.field private f:Ljava/lang/String;

.field private g:Landroidx/media3/extractor/a1;

.field private h:I

.field private i:I

.field private j:Z

.field private k:J

.field private l:Landroidx/media3/common/m0;

.field private m:I

.field private n:J


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1, p1}, Landroidx/media3/extractor/ts/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroidx/media3/common/util/r0;

    const/16 v1, 0x80

    new-array v2, v1, [B

    .line 4
    invoke-direct {v0, v2, v1}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 5
    iput-object v0, p0, Landroidx/media3/extractor/ts/c;->a:Landroidx/media3/common/util/r0;

    .line 6
    new-instance v1, Landroidx/media3/common/util/s0;

    iget-object v0, v0, Landroidx/media3/common/util/r0;->a:[B

    invoke-direct {v1, v0}, Landroidx/media3/common/util/s0;-><init>([B)V

    iput-object v1, p0, Landroidx/media3/extractor/ts/c;->b:Landroidx/media3/common/util/s0;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/media3/extractor/ts/c;->h:I

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    iput-wide v0, p0, Landroidx/media3/extractor/ts/c;->n:J

    .line 9
    iput-object p1, p0, Landroidx/media3/extractor/ts/c;->c:Ljava/lang/String;

    .line 10
    iput p2, p0, Landroidx/media3/extractor/ts/c;->d:I

    .line 11
    iput-object p3, p0, Landroidx/media3/extractor/ts/c;->e:Ljava/lang/String;

    return-void
.end method

.method private f(Landroidx/media3/common/util/s0;[BI)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 7
    sub-int v1, p3, v1

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    move-result v0

    .line 13
    iget v1, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 15
    invoke-virtual {p1, p2, v1, v0}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 18
    iget p1, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 20
    add-int/2addr p1, v0

    .line 21
    iput p1, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 23
    if-ne p1, p3, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method private g()V
    .locals 4
    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->a:Landroidx/media3/common/util/r0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->q(I)V

    .line 7
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->a:Landroidx/media3/common/util/r0;

    .line 9
    invoke-static {v0}, Landroidx/media3/extractor/b;->f(Landroidx/media3/common/util/r0;)Landroidx/media3/extractor/b$b;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/media3/extractor/ts/c;->l:Landroidx/media3/common/m0;

    .line 15
    if-eqz v1, :cond_0

    .line 17
    iget v2, v0, Landroidx/media3/extractor/b$b;->d:I

    .line 19
    iget v3, v1, Landroidx/media3/common/m0;->H:I

    .line 21
    if-ne v2, v3, :cond_0

    .line 23
    iget v2, v0, Landroidx/media3/extractor/b$b;->c:I

    .line 25
    iget v3, v1, Landroidx/media3/common/m0;->I:I

    .line 27
    if-ne v2, v3, :cond_0

    .line 29
    iget-object v2, v0, Landroidx/media3/extractor/b$b;->a:Ljava/lang/String;

    .line 31
    iget-object v1, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 33
    invoke-static {v2, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_2

    .line 39
    :cond_0
    new-instance v1, Landroidx/media3/common/m0$b;

    .line 41
    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 44
    iget-object v2, p0, Landroidx/media3/extractor/ts/c;->f:Ljava/lang/String;

    .line 46
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 49
    iget-object v2, p0, Landroidx/media3/extractor/ts/c;->e:Ljava/lang/String;

    .line 51
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 54
    iget-object v2, v0, Landroidx/media3/extractor/b$b;->a:Ljava/lang/String;

    .line 56
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 59
    iget v2, v0, Landroidx/media3/extractor/b$b;->d:I

    .line 61
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 64
    iget v2, v0, Landroidx/media3/extractor/b$b;->c:I

    .line 66
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 69
    iget-object v2, p0, Landroidx/media3/extractor/ts/c;->c:Ljava/lang/String;

    .line 71
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 74
    iget v2, p0, Landroidx/media3/extractor/ts/c;->d:I

    .line 76
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 79
    iget v2, v0, Landroidx/media3/extractor/b$b;->g:I

    .line 81
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    .line 84
    const-string v2, "audio/ac3"

    .line 86
    iget-object v3, v0, Landroidx/media3/extractor/b$b;->a:Ljava/lang/String;

    .line 88
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_1

    .line 94
    iget v2, v0, Landroidx/media3/extractor/b$b;->g:I

    .line 96
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 99
    :cond_1
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 102
    move-result-object v1

    .line 103
    iput-object v1, p0, Landroidx/media3/extractor/ts/c;->l:Landroidx/media3/common/m0;

    .line 105
    iget-object v2, p0, Landroidx/media3/extractor/ts/c;->g:Landroidx/media3/extractor/a1;

    .line 107
    invoke-interface {v2, v1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 110
    :cond_2
    iget v1, v0, Landroidx/media3/extractor/b$b;->e:I

    .line 112
    iput v1, p0, Landroidx/media3/extractor/ts/c;->m:I

    .line 114
    iget v0, v0, Landroidx/media3/extractor/b$b;->f:I

    .line 116
    int-to-long v0, v0

    .line 117
    const-wide/32 v2, 0xf4240

    .line 120
    mul-long/2addr v0, v2

    .line 121
    iget-object v2, p0, Landroidx/media3/extractor/ts/c;->l:Landroidx/media3/common/m0;

    .line 123
    iget v2, v2, Landroidx/media3/common/m0;->I:I

    .line 125
    int-to-long v2, v2

    .line 126
    div-long/2addr v0, v2

    .line 127
    iput-wide v0, p0, Landroidx/media3/extractor/ts/c;->k:J

    .line 129
    return-void
.end method

.method private h(Landroidx/media3/common/util/s0;)Z
    .locals 5

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_4

    .line 8
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/c;->j:Z

    .line 10
    const/16 v2, 0xb

    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 18
    move-result v0

    .line 19
    if-ne v0, v2, :cond_0

    .line 21
    move v1, v3

    .line 22
    :cond_0
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/c;->j:Z

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 28
    move-result v0

    .line 29
    const/16 v4, 0x77

    .line 31
    if-ne v0, v4, :cond_2

    .line 33
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/c;->j:Z

    .line 35
    return v3

    .line 36
    :cond_2
    if-ne v0, v2, :cond_3

    .line 38
    move v1, v3

    .line 39
    :cond_3
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/c;->j:Z

    .line 41
    goto :goto_0

    .line 42
    :cond_4
    return v1
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->g:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_5

    .line 12
    iget v0, p0, Landroidx/media3/extractor/ts/c;->h:I

    .line 14
    const/4 v1, 0x2

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz v0, :cond_4

    .line 19
    if-eq v0, v3, :cond_3

    .line 21
    if-eq v0, v1, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 27
    move-result v0

    .line 28
    iget v1, p0, Landroidx/media3/extractor/ts/c;->m:I

    .line 30
    iget v4, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 32
    sub-int/2addr v1, v4

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Landroidx/media3/extractor/ts/c;->g:Landroidx/media3/extractor/a1;

    .line 39
    invoke-interface {v1, p1, v0}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 42
    iget v1, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 44
    add-int/2addr v1, v0

    .line 45
    iput v1, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 47
    iget v0, p0, Landroidx/media3/extractor/ts/c;->m:I

    .line 49
    if-ne v1, v0, :cond_0

    .line 51
    iget-wide v0, p0, Landroidx/media3/extractor/ts/c;->n:J

    .line 53
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 58
    cmp-long v0, v0, v4

    .line 60
    if-eqz v0, :cond_2

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move v3, v2

    .line 64
    :goto_1
    invoke-static {v3}, Lcom/google/common/base/j0;->g0(Z)V

    .line 67
    iget-object v4, p0, Landroidx/media3/extractor/ts/c;->g:Landroidx/media3/extractor/a1;

    .line 69
    iget-wide v5, p0, Landroidx/media3/extractor/ts/c;->n:J

    .line 71
    iget v8, p0, Landroidx/media3/extractor/ts/c;->m:I

    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v7, 0x1

    .line 76
    invoke-interface/range {v4 .. v10}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 79
    iget-wide v0, p0, Landroidx/media3/extractor/ts/c;->n:J

    .line 81
    iget-wide v3, p0, Landroidx/media3/extractor/ts/c;->k:J

    .line 83
    add-long/2addr v0, v3

    .line 84
    iput-wide v0, p0, Landroidx/media3/extractor/ts/c;->n:J

    .line 86
    iput v2, p0, Landroidx/media3/extractor/ts/c;->h:I

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->b:Landroidx/media3/common/util/s0;

    .line 91
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 94
    move-result-object v0

    .line 95
    const/16 v3, 0x80

    .line 97
    invoke-direct {p0, p1, v0, v3}, Landroidx/media3/extractor/ts/c;->f(Landroidx/media3/common/util/s0;[BI)Z

    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_0

    .line 103
    invoke-direct {p0}, Landroidx/media3/extractor/ts/c;->g()V

    .line 106
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->b:Landroidx/media3/common/util/s0;

    .line 108
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 111
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->g:Landroidx/media3/extractor/a1;

    .line 113
    iget-object v2, p0, Landroidx/media3/extractor/ts/c;->b:Landroidx/media3/common/util/s0;

    .line 115
    invoke-interface {v0, v2, v3}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 118
    iput v1, p0, Landroidx/media3/extractor/ts/c;->h:I

    .line 120
    goto :goto_0

    .line 121
    :cond_4
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/c;->h(Landroidx/media3/common/util/s0;)Z

    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_0

    .line 127
    iput v3, p0, Landroidx/media3/extractor/ts/c;->h:I

    .line 129
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->b:Landroidx/media3/common/util/s0;

    .line 131
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 134
    move-result-object v0

    .line 135
    const/16 v4, 0xb

    .line 137
    aput-byte v4, v0, v2

    .line 139
    iget-object v0, p0, Landroidx/media3/extractor/ts/c;->b:Landroidx/media3/common/util/s0;

    .line 141
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 144
    move-result-object v0

    .line 145
    const/16 v2, 0x77

    .line 147
    aput-byte v2, v0, v3

    .line 149
    iput v1, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 151
    goto/16 :goto_0

    .line 153
    :cond_5
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/extractor/ts/c;->h:I

    .line 4
    iput v0, p0, Landroidx/media3/extractor/ts/c;->i:I

    .line 6
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/c;->j:Z

    .line 8
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    iput-wide v0, p0, Landroidx/media3/extractor/ts/c;->n:J

    .line 15
    return-void
.end method

.method public c(Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->a()V

    .line 4
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->b()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/extractor/ts/c;->f:Ljava/lang/String;

    .line 10
    invoke-virtual {p2}, Landroidx/media3/extractor/ts/m0$e;->c()I

    .line 13
    move-result p2

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-interface {p1, p2, v0}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Landroidx/media3/extractor/ts/c;->g:Landroidx/media3/extractor/a1;

    .line 21
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/ts/c;->n:J

    .line 3
    return-void
.end method

.method public e(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
