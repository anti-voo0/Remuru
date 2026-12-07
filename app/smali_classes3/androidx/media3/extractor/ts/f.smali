.class public final Landroidx/media3/extractor/ts/f;
.super Ljava/lang/Object;
.source "Ac4Reader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final p:I = 0x0

.field private static final q:I = 0x1

.field private static final r:I = 0x2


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

.field private k:Z

.field private l:J

.field private m:Landroidx/media3/common/m0;

.field private n:I

.field private o:J


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1, p1}, Landroidx/media3/extractor/ts/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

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

    const/16 v1, 0x10

    new-array v2, v1, [B

    .line 4
    invoke-direct {v0, v2, v1}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 5
    iput-object v0, p0, Landroidx/media3/extractor/ts/f;->a:Landroidx/media3/common/util/r0;

    .line 6
    new-instance v1, Landroidx/media3/common/util/s0;

    iget-object v0, v0, Landroidx/media3/common/util/r0;->a:[B

    invoke-direct {v1, v0}, Landroidx/media3/common/util/s0;-><init>([B)V

    iput-object v1, p0, Landroidx/media3/extractor/ts/f;->b:Landroidx/media3/common/util/s0;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/media3/extractor/ts/f;->h:I

    .line 8
    iput v0, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 9
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/f;->j:Z

    .line 10
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/f;->k:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide v0, p0, Landroidx/media3/extractor/ts/f;->o:J

    .line 12
    iput-object p1, p0, Landroidx/media3/extractor/ts/f;->c:Ljava/lang/String;

    .line 13
    iput p2, p0, Landroidx/media3/extractor/ts/f;->d:I

    .line 14
    iput-object p3, p0, Landroidx/media3/extractor/ts/f;->e:Ljava/lang/String;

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
    iget v1, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 7
    sub-int v1, p3, v1

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    move-result v0

    .line 13
    iget v1, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 15
    invoke-virtual {p1, p2, v1, v0}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 18
    iget p1, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 20
    add-int/2addr p1, v0

    .line 21
    iput p1, p0, Landroidx/media3/extractor/ts/f;->i:I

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
    .locals 5
    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->a:Landroidx/media3/common/util/r0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->q(I)V

    .line 7
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->a:Landroidx/media3/common/util/r0;

    .line 9
    invoke-static {v0}, Landroidx/media3/extractor/c;->g(Landroidx/media3/common/util/r0;)Landroidx/media3/extractor/c$c;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/media3/extractor/ts/f;->m:Landroidx/media3/common/m0;

    .line 15
    const-string v2, "audio/ac4"

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget v3, v0, Landroidx/media3/extractor/c$c;->c:I

    .line 21
    iget v4, v1, Landroidx/media3/common/m0;->H:I

    .line 23
    if-ne v3, v4, :cond_0

    .line 25
    iget v3, v0, Landroidx/media3/extractor/c$c;->b:I

    .line 27
    iget v4, v1, Landroidx/media3/common/m0;->I:I

    .line 29
    if-ne v3, v4, :cond_0

    .line 31
    iget-object v1, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_1

    .line 39
    :cond_0
    new-instance v1, Landroidx/media3/common/m0$b;

    .line 41
    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 44
    iget-object v3, p0, Landroidx/media3/extractor/ts/f;->f:Ljava/lang/String;

    .line 46
    invoke-virtual {v1, v3}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 49
    iget-object v3, p0, Landroidx/media3/extractor/ts/f;->e:Ljava/lang/String;

    .line 51
    invoke-virtual {v1, v3}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 54
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 57
    iget v2, v0, Landroidx/media3/extractor/c$c;->c:I

    .line 59
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 62
    iget v2, v0, Landroidx/media3/extractor/c$c;->b:I

    .line 64
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 67
    iget-object v2, p0, Landroidx/media3/extractor/ts/f;->c:Ljava/lang/String;

    .line 69
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 72
    iget v2, p0, Landroidx/media3/extractor/ts/f;->d:I

    .line 74
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 77
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 80
    move-result-object v1

    .line 81
    iput-object v1, p0, Landroidx/media3/extractor/ts/f;->m:Landroidx/media3/common/m0;

    .line 83
    iget-object v2, p0, Landroidx/media3/extractor/ts/f;->g:Landroidx/media3/extractor/a1;

    .line 85
    invoke-interface {v2, v1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 88
    :cond_1
    iget v1, v0, Landroidx/media3/extractor/c$c;->d:I

    .line 90
    iput v1, p0, Landroidx/media3/extractor/ts/f;->n:I

    .line 92
    iget v0, v0, Landroidx/media3/extractor/c$c;->e:I

    .line 94
    int-to-long v0, v0

    .line 95
    const-wide/32 v2, 0xf4240

    .line 98
    mul-long/2addr v0, v2

    .line 99
    iget-object v2, p0, Landroidx/media3/extractor/ts/f;->m:Landroidx/media3/common/m0;

    .line 101
    iget v2, v2, Landroidx/media3/common/m0;->I:I

    .line 103
    int-to-long v2, v2

    .line 104
    div-long/2addr v0, v2

    .line 105
    iput-wide v0, p0, Landroidx/media3/extractor/ts/f;->l:J

    .line 107
    return-void
.end method

.method private h(Landroidx/media3/common/util/s0;)Z
    .locals 5

    .prologue
    .line 1
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_6

    .line 8
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/f;->j:Z

    .line 10
    const/16 v2, 0xac

    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v0, :cond_2

    .line 15
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 18
    move-result v0

    .line 19
    if-ne v0, v2, :cond_1

    .line 21
    move v1, v3

    .line 22
    :cond_1
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/f;->j:Z

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 28
    move-result v0

    .line 29
    if-ne v0, v2, :cond_3

    .line 31
    move v2, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_3
    move v2, v1

    .line 34
    :goto_1
    iput-boolean v2, p0, Landroidx/media3/extractor/ts/f;->j:Z

    .line 36
    const/16 v2, 0x40

    .line 38
    const/16 v4, 0x41

    .line 40
    if-eq v0, v2, :cond_4

    .line 42
    if-ne v0, v4, :cond_0

    .line 44
    :cond_4
    if-ne v0, v4, :cond_5

    .line 46
    move v1, v3

    .line 47
    :cond_5
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/f;->k:Z

    .line 49
    return v3

    .line 50
    :cond_6
    return v1
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->g:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_6

    .line 12
    iget v0, p0, Landroidx/media3/extractor/ts/f;->h:I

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
    iget v1, p0, Landroidx/media3/extractor/ts/f;->n:I

    .line 30
    iget v4, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 32
    sub-int/2addr v1, v4

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Landroidx/media3/extractor/ts/f;->g:Landroidx/media3/extractor/a1;

    .line 39
    invoke-interface {v1, p1, v0}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 42
    iget v1, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 44
    add-int/2addr v1, v0

    .line 45
    iput v1, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 47
    iget v0, p0, Landroidx/media3/extractor/ts/f;->n:I

    .line 49
    if-ne v1, v0, :cond_0

    .line 51
    iget-wide v0, p0, Landroidx/media3/extractor/ts/f;->o:J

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
    iget-object v4, p0, Landroidx/media3/extractor/ts/f;->g:Landroidx/media3/extractor/a1;

    .line 69
    iget-wide v5, p0, Landroidx/media3/extractor/ts/f;->o:J

    .line 71
    iget v8, p0, Landroidx/media3/extractor/ts/f;->n:I

    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v7, 0x1

    .line 76
    invoke-interface/range {v4 .. v10}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 79
    iget-wide v0, p0, Landroidx/media3/extractor/ts/f;->o:J

    .line 81
    iget-wide v3, p0, Landroidx/media3/extractor/ts/f;->l:J

    .line 83
    add-long/2addr v0, v3

    .line 84
    iput-wide v0, p0, Landroidx/media3/extractor/ts/f;->o:J

    .line 86
    iput v2, p0, Landroidx/media3/extractor/ts/f;->h:I

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->b:Landroidx/media3/common/util/s0;

    .line 91
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 94
    move-result-object v0

    .line 95
    const/16 v3, 0x10

    .line 97
    invoke-direct {p0, p1, v0, v3}, Landroidx/media3/extractor/ts/f;->f(Landroidx/media3/common/util/s0;[BI)Z

    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_0

    .line 103
    invoke-direct {p0}, Landroidx/media3/extractor/ts/f;->g()V

    .line 106
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->b:Landroidx/media3/common/util/s0;

    .line 108
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 111
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->g:Landroidx/media3/extractor/a1;

    .line 113
    iget-object v2, p0, Landroidx/media3/extractor/ts/f;->b:Landroidx/media3/common/util/s0;

    .line 115
    invoke-interface {v0, v2, v3}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 118
    iput v1, p0, Landroidx/media3/extractor/ts/f;->h:I

    .line 120
    goto :goto_0

    .line 121
    :cond_4
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/f;->h(Landroidx/media3/common/util/s0;)Z

    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_0

    .line 127
    iput v3, p0, Landroidx/media3/extractor/ts/f;->h:I

    .line 129
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->b:Landroidx/media3/common/util/s0;

    .line 131
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 134
    move-result-object v0

    .line 135
    const/16 v4, -0x54

    .line 137
    aput-byte v4, v0, v2

    .line 139
    iget-object v0, p0, Landroidx/media3/extractor/ts/f;->b:Landroidx/media3/common/util/s0;

    .line 141
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 144
    move-result-object v0

    .line 145
    iget-boolean v2, p0, Landroidx/media3/extractor/ts/f;->k:Z

    .line 147
    if-eqz v2, :cond_5

    .line 149
    const/16 v2, 0x41

    .line 151
    goto :goto_2

    .line 152
    :cond_5
    const/16 v2, 0x40

    .line 154
    :goto_2
    int-to-byte v2, v2

    .line 155
    aput-byte v2, v0, v3

    .line 157
    iput v1, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 159
    goto/16 :goto_0

    .line 161
    :cond_6
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/extractor/ts/f;->h:I

    .line 4
    iput v0, p0, Landroidx/media3/extractor/ts/f;->i:I

    .line 6
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/f;->j:Z

    .line 8
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/f;->k:Z

    .line 10
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    iput-wide v0, p0, Landroidx/media3/extractor/ts/f;->o:J

    .line 17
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
    iput-object v0, p0, Landroidx/media3/extractor/ts/f;->f:Ljava/lang/String;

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
    iput-object p1, p0, Landroidx/media3/extractor/ts/f;->g:Landroidx/media3/extractor/a1;

    .line 21
    return-void
.end method

.method public d(JI)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/ts/f;->o:J

    .line 3
    return-void
.end method

.method public e(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
