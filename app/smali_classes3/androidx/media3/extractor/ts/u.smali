.class public final Landroidx/media3/extractor/ts/u;
.super Ljava/lang/Object;
.source "MpeghReader.java"

# interfaces
.implements Landroidx/media3/extractor/ts/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final A:I = 0x2

.field private static final B:I = 0xf

.field private static final w:I = 0x0

.field private static final x:I = 0x1

.field private static final y:I = 0x2

.field private static final z:I = 0x3


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Landroidx/media3/common/util/s0;

.field private final c:Landroidx/media3/common/util/r0;

.field private final d:Landroidx/media3/common/util/s0;

.field private e:I

.field private f:Ljava/lang/String;

.field private g:Landroidx/media3/extractor/a1;

.field private h:D

.field private i:D

.field private j:Z

.field private k:Z

.field private l:I

.field private m:I

.field private n:Z

.field private o:I

.field private p:I

.field private q:Landroidx/media3/extractor/ts/v$b;

.field private r:I

.field private s:I

.field private t:I

.field private u:J

.field private v:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/u;->a:Ljava/lang/String;

    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Landroidx/media3/extractor/ts/u;->e:I

    .line 9
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 11
    const/16 v0, 0xf

    .line 13
    new-array v0, v0, [B

    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-direct {p1, v0, v1}, Landroidx/media3/common/util/s0;-><init>([BI)V

    .line 19
    iput-object p1, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 21
    new-instance p1, Landroidx/media3/common/util/r0;

    .line 23
    invoke-direct {p1}, Landroidx/media3/common/util/r0;-><init>()V

    .line 26
    iput-object p1, p0, Landroidx/media3/extractor/ts/u;->c:Landroidx/media3/common/util/r0;

    .line 28
    new-instance p1, Landroidx/media3/common/util/s0;

    .line 30
    invoke-direct {p1}, Landroidx/media3/common/util/s0;-><init>()V

    .line 33
    iput-object p1, p0, Landroidx/media3/extractor/ts/u;->d:Landroidx/media3/common/util/s0;

    .line 35
    new-instance p1, Landroidx/media3/extractor/ts/v$b;

    .line 37
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 40
    iput-object p1, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 42
    const p1, -0x7fffffff

    .line 45
    iput p1, p0, Landroidx/media3/extractor/ts/u;->r:I

    .line 47
    const/4 p1, -0x1

    .line 48
    iput p1, p0, Landroidx/media3/extractor/ts/u;->s:I

    .line 50
    const-wide/16 v0, -0x1

    .line 52
    iput-wide v0, p0, Landroidx/media3/extractor/ts/u;->u:J

    .line 54
    const/4 p1, 0x1

    .line 55
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/u;->k:Z

    .line 57
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/u;->n:Z

    .line 59
    const-wide/high16 v0, -0x3c20000000000000L    # -9.223372036854776E18

    .line 61
    iput-wide v0, p0, Landroidx/media3/extractor/ts/u;->h:D

    .line 63
    iput-wide v0, p0, Landroidx/media3/extractor/ts/u;->i:D

    .line 65
    return-void
.end method

.method private f(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Z)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->a()I

    .line 12
    move-result v2

    .line 13
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->f()[B

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p2}, Landroidx/media3/common/util/s0;->g()I

    .line 24
    move-result v3

    .line 25
    invoke-virtual {p1, v2, v3, v1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 28
    invoke-virtual {p2, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 31
    if-eqz p3, :cond_0

    .line 33
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 36
    :cond_0
    return-void
.end method

.method private g()V
    .locals 10
    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/u;->v:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/u;->k:Z

    .line 8
    const/4 v0, 0x1

    .line 9
    move v5, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v5, v1

    .line 12
    :goto_0
    iget v0, p0, Landroidx/media3/extractor/ts/u;->s:I

    .line 14
    iget v2, p0, Landroidx/media3/extractor/ts/u;->t:I

    .line 16
    sub-int/2addr v0, v2

    .line 17
    int-to-double v2, v0

    .line 18
    const-wide v6, 0x412e848000000000L    # 1000000.0

    .line 23
    mul-double/2addr v2, v6

    .line 24
    iget v0, p0, Landroidx/media3/extractor/ts/u;->r:I

    .line 26
    int-to-double v6, v0

    .line 27
    div-double/2addr v2, v6

    .line 28
    iget-wide v6, p0, Landroidx/media3/extractor/ts/u;->h:D

    .line 30
    invoke-static {v6, v7}, Ljava/lang/Math;->round(D)J

    .line 33
    move-result-wide v6

    .line 34
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/u;->j:Z

    .line 36
    if-eqz v0, :cond_1

    .line 38
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/u;->j:Z

    .line 40
    iget-wide v2, p0, Landroidx/media3/extractor/ts/u;->i:D

    .line 42
    iput-wide v2, p0, Landroidx/media3/extractor/ts/u;->h:D

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-wide v8, p0, Landroidx/media3/extractor/ts/u;->h:D

    .line 47
    add-double/2addr v8, v2

    .line 48
    iput-wide v8, p0, Landroidx/media3/extractor/ts/u;->h:D

    .line 50
    :goto_1
    iget-object v2, p0, Landroidx/media3/extractor/ts/u;->g:Landroidx/media3/extractor/a1;

    .line 52
    move-wide v3, v6

    .line 53
    iget v6, p0, Landroidx/media3/extractor/ts/u;->p:I

    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v8, 0x0

    .line 57
    invoke-interface/range {v2 .. v8}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 60
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/u;->v:Z

    .line 62
    iput v1, p0, Landroidx/media3/extractor/ts/u;->t:I

    .line 64
    iput v1, p0, Landroidx/media3/extractor/ts/u;->p:I

    .line 66
    return-void
.end method

.method private h(Landroidx/media3/common/util/r0;)V
    .locals 4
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
    invoke-static {p1}, Landroidx/media3/extractor/ts/v;->h(Landroidx/media3/common/util/r0;)Landroidx/media3/extractor/ts/v$c;

    .line 4
    move-result-object p1

    .line 5
    iget v0, p1, Landroidx/media3/extractor/ts/v$c;->b:I

    .line 7
    iput v0, p0, Landroidx/media3/extractor/ts/u;->r:I

    .line 9
    iget v0, p1, Landroidx/media3/extractor/ts/v$c;->c:I

    .line 11
    iput v0, p0, Landroidx/media3/extractor/ts/u;->s:I

    .line 13
    iget-wide v0, p0, Landroidx/media3/extractor/ts/u;->u:J

    .line 15
    iget-object v2, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 17
    iget-wide v2, v2, Landroidx/media3/extractor/ts/v$b;->b:J

    .line 19
    cmp-long v0, v0, v2

    .line 21
    if-eqz v0, :cond_2

    .line 23
    iput-wide v2, p0, Landroidx/media3/extractor/ts/u;->u:J

    .line 25
    iget v0, p1, Landroidx/media3/extractor/ts/v$c;->a:I

    .line 27
    const/4 v1, -0x1

    .line 28
    const-string v2, "mhm1"

    .line 30
    if-eq v0, v1, :cond_0

    .line 32
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v0

    .line 36
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    const-string v1, ".%02X"

    .line 42
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v2

    .line 50
    :cond_0
    iget-object p1, p1, Landroidx/media3/extractor/ts/v$c;->d:[B

    .line 52
    if-eqz p1, :cond_1

    .line 54
    array-length v0, p1

    .line 55
    if-lez v0, :cond_1

    .line 57
    sget-object v0, Landroidx/media3/common/util/r1;->f:[B

    .line 59
    invoke-static {v0, p1}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 62
    move-result-object p1

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    const/4 p1, 0x0

    .line 65
    :goto_0
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 67
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 70
    iget-object v1, p0, Landroidx/media3/extractor/ts/u;->f:Ljava/lang/String;

    .line 72
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 75
    iget-object v1, p0, Landroidx/media3/extractor/ts/u;->a:Ljava/lang/String;

    .line 77
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 80
    const-string v1, "audio/mhm1"

    .line 82
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 85
    iget v1, p0, Landroidx/media3/extractor/ts/u;->r:I

    .line 87
    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 90
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 93
    invoke-virtual {v0, p1}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 96
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 99
    move-result-object p1

    .line 100
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->g:Landroidx/media3/extractor/a1;

    .line 102
    invoke-interface {v0, p1}, Landroidx/media3/extractor/a1;->e(Landroidx/media3/common/m0;)V

    .line 105
    :cond_2
    const/4 p1, 0x1

    .line 106
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/u;->v:Z

    .line 108
    return-void
.end method

.method private i()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->j()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/media3/extractor/ts/u;->c:Landroidx/media3/common/util/r0;

    .line 9
    iget-object v2, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 11
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->f()[B

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2, v0}, Landroidx/media3/common/util/r0;->p([BI)V

    .line 18
    iget-object v1, p0, Landroidx/media3/extractor/ts/u;->c:Landroidx/media3/common/util/r0;

    .line 20
    iget-object v2, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 22
    invoke-static {v1, v2}, Landroidx/media3/extractor/ts/v;->g(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/ts/v$b;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    const/4 v2, 0x0

    .line 29
    iput v2, p0, Landroidx/media3/extractor/ts/u;->o:I

    .line 31
    iget v2, p0, Landroidx/media3/extractor/ts/u;->p:I

    .line 33
    iget-object v3, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 35
    iget v3, v3, Landroidx/media3/extractor/ts/v$b;->c:I

    .line 37
    add-int/2addr v3, v0

    .line 38
    add-int/2addr v3, v2

    .line 39
    iput v3, p0, Landroidx/media3/extractor/ts/u;->p:I

    .line 41
    :cond_0
    return v1
.end method

.method private j(I)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 4
    const/16 v1, 0x11

    .line 6
    if-ne p1, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    :goto_0
    return v0
.end method

.method private k(Landroidx/media3/common/util/s0;)Z
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/ts/u;->l:I

    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 8
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 15
    return v2

    .line 16
    :cond_0
    and-int/lit8 v0, v0, 0x4

    .line 18
    const/4 v1, 0x1

    .line 19
    if-nez v0, :cond_3

    .line 21
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_2

    .line 27
    iget v0, p0, Landroidx/media3/extractor/ts/u;->m:I

    .line 29
    shl-int/lit8 v0, v0, 0x8

    .line 31
    iput v0, p0, Landroidx/media3/extractor/ts/u;->m:I

    .line 33
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 36
    move-result v3

    .line 37
    or-int/2addr v0, v3

    .line 38
    iput v0, p0, Landroidx/media3/extractor/ts/u;->m:I

    .line 40
    invoke-static {v0}, Landroidx/media3/extractor/ts/v;->e(I)Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 46
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 49
    move-result v0

    .line 50
    add-int/lit8 v0, v0, -0x3

    .line 52
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 55
    iput v2, p0, Landroidx/media3/extractor/ts/u;->m:I

    .line 57
    return v1

    .line 58
    :cond_2
    return v2

    .line 59
    :cond_3
    return v1
.end method

.method private l(Landroidx/media3/common/util/s0;)V
    .locals 3
    .annotation runtime Lxc/m;
        value = {
            "output"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 7
    iget v1, v1, Landroidx/media3/extractor/ts/v$b;->c:I

    .line 9
    iget v2, p0, Landroidx/media3/extractor/ts/u;->o:I

    .line 11
    sub-int/2addr v1, v2

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Landroidx/media3/extractor/ts/u;->g:Landroidx/media3/extractor/a1;

    .line 18
    invoke-interface {v1, p1, v0}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 21
    iget p1, p0, Landroidx/media3/extractor/ts/u;->o:I

    .line 23
    add-int/2addr p1, v0

    .line 24
    iput p1, p0, Landroidx/media3/extractor/ts/u;->o:I

    .line 26
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->g:Landroidx/media3/extractor/a1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_a

    .line 12
    iget v0, p0, Landroidx/media3/extractor/ts/u;->e:I

    .line 14
    const/4 v1, 0x1

    .line 15
    if-eqz v0, :cond_9

    .line 17
    const/4 v2, 0x2

    .line 18
    if-eq v0, v1, :cond_6

    .line 20
    if-ne v0, v2, :cond_5

    .line 22
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 24
    iget v0, v0, Landroidx/media3/extractor/ts/v$b;->a:I

    .line 26
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/u;->j(I)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->d:Landroidx/media3/common/util/s0;

    .line 34
    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/extractor/ts/u;->f(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Z)V

    .line 37
    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/u;->l(Landroidx/media3/common/util/s0;)V

    .line 40
    iget v0, p0, Landroidx/media3/extractor/ts/u;->o:I

    .line 42
    iget-object v3, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 44
    iget v4, v3, Landroidx/media3/extractor/ts/v$b;->c:I

    .line 46
    if-ne v0, v4, :cond_0

    .line 48
    iget v0, v3, Landroidx/media3/extractor/ts/v$b;->a:I

    .line 50
    if-ne v0, v1, :cond_2

    .line 52
    new-instance v0, Landroidx/media3/common/util/r0;

    .line 54
    iget-object v2, p0, Landroidx/media3/extractor/ts/u;->d:Landroidx/media3/common/util/s0;

    .line 56
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->f()[B

    .line 59
    move-result-object v2

    .line 60
    array-length v3, v2

    .line 61
    invoke-direct {v0, v2, v3}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 64
    invoke-direct {p0, v0}, Landroidx/media3/extractor/ts/u;->h(Landroidx/media3/common/util/r0;)V

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const/16 v3, 0x11

    .line 70
    if-ne v0, v3, :cond_3

    .line 72
    new-instance v0, Landroidx/media3/common/util/r0;

    .line 74
    iget-object v2, p0, Landroidx/media3/extractor/ts/u;->d:Landroidx/media3/common/util/s0;

    .line 76
    invoke-virtual {v2}, Landroidx/media3/common/util/s0;->f()[B

    .line 79
    move-result-object v2

    .line 80
    array-length v3, v2

    .line 81
    invoke-direct {v0, v2, v3}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 84
    invoke-static {v0}, Landroidx/media3/extractor/ts/v;->f(Landroidx/media3/common/util/r0;)I

    .line 87
    move-result v0

    .line 88
    iput v0, p0, Landroidx/media3/extractor/ts/u;->t:I

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    if-ne v0, v2, :cond_4

    .line 93
    invoke-direct {p0}, Landroidx/media3/extractor/ts/u;->g()V

    .line 96
    :cond_4
    :goto_1
    iput v1, p0, Landroidx/media3/extractor/ts/u;->e:I

    .line 98
    goto :goto_0

    .line 99
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 101
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 104
    throw p1

    .line 105
    :cond_6
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 107
    const/4 v3, 0x0

    .line 108
    invoke-direct {p0, p1, v0, v3}, Landroidx/media3/extractor/ts/u;->f(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Z)V

    .line 111
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 113
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->a()I

    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_8

    .line 119
    invoke-direct {p0}, Landroidx/media3/extractor/ts/u;->i()Z

    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_7

    .line 125
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 127
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 130
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->g:Landroidx/media3/extractor/a1;

    .line 132
    iget-object v3, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 134
    invoke-virtual {v3}, Landroidx/media3/common/util/s0;->j()I

    .line 137
    move-result v4

    .line 138
    invoke-interface {v0, v3, v4}, Landroidx/media3/extractor/a1;->b(Landroidx/media3/common/util/s0;I)V

    .line 141
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 143
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 146
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->d:Landroidx/media3/common/util/s0;

    .line 148
    iget-object v3, p0, Landroidx/media3/extractor/ts/u;->q:Landroidx/media3/extractor/ts/v$b;

    .line 150
    iget v3, v3, Landroidx/media3/extractor/ts/v$b;->c:I

    .line 152
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 155
    iput-boolean v1, p0, Landroidx/media3/extractor/ts/u;->n:Z

    .line 157
    iput v2, p0, Landroidx/media3/extractor/ts/u;->e:I

    .line 159
    goto/16 :goto_0

    .line 161
    :cond_7
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 163
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->j()I

    .line 166
    move-result v0

    .line 167
    const/16 v2, 0xf

    .line 169
    if-ge v0, v2, :cond_0

    .line 171
    iget-object v0, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 173
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->j()I

    .line 176
    move-result v2

    .line 177
    add-int/2addr v2, v1

    .line 178
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 181
    iput-boolean v3, p0, Landroidx/media3/extractor/ts/u;->n:Z

    .line 183
    goto/16 :goto_0

    .line 185
    :cond_8
    iput-boolean v3, p0, Landroidx/media3/extractor/ts/u;->n:Z

    .line 187
    goto/16 :goto_0

    .line 189
    :cond_9
    invoke-direct {p0, p1}, Landroidx/media3/extractor/ts/u;->k(Landroidx/media3/common/util/s0;)Z

    .line 192
    move-result v0

    .line 193
    if-eqz v0, :cond_0

    .line 195
    iput v1, p0, Landroidx/media3/extractor/ts/u;->e:I

    .line 197
    goto/16 :goto_0

    .line 199
    :cond_a
    return-void
.end method

.method public b()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/extractor/ts/u;->e:I

    .line 4
    iput v0, p0, Landroidx/media3/extractor/ts/u;->m:I

    .line 6
    iget-object v1, p0, Landroidx/media3/extractor/ts/u;->b:Landroidx/media3/common/util/s0;

    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 12
    iput v0, p0, Landroidx/media3/extractor/ts/u;->o:I

    .line 14
    iput v0, p0, Landroidx/media3/extractor/ts/u;->p:I

    .line 16
    const v1, -0x7fffffff

    .line 19
    iput v1, p0, Landroidx/media3/extractor/ts/u;->r:I

    .line 21
    const/4 v1, -0x1

    .line 22
    iput v1, p0, Landroidx/media3/extractor/ts/u;->s:I

    .line 24
    iput v0, p0, Landroidx/media3/extractor/ts/u;->t:I

    .line 26
    const-wide/16 v1, -0x1

    .line 28
    iput-wide v1, p0, Landroidx/media3/extractor/ts/u;->u:J

    .line 30
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/u;->v:Z

    .line 32
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/u;->j:Z

    .line 34
    const/4 v0, 0x1

    .line 35
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/u;->n:Z

    .line 37
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/u;->k:Z

    .line 39
    const-wide/high16 v0, -0x3c20000000000000L    # -9.223372036854776E18

    .line 41
    iput-wide v0, p0, Landroidx/media3/extractor/ts/u;->h:D

    .line 43
    iput-wide v0, p0, Landroidx/media3/extractor/ts/u;->i:D

    .line 45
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
    iput-object v0, p0, Landroidx/media3/extractor/ts/u;->f:Ljava/lang/String;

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
    iput-object p1, p0, Landroidx/media3/extractor/ts/u;->g:Landroidx/media3/extractor/a1;

    .line 21
    return-void
.end method

.method public d(JI)V
    .locals 2

    .prologue
    .line 1
    iput p3, p0, Landroidx/media3/extractor/ts/u;->l:I

    .line 3
    iget-boolean p3, p0, Landroidx/media3/extractor/ts/u;->k:Z

    .line 5
    if-nez p3, :cond_1

    .line 7
    iget p3, p0, Landroidx/media3/extractor/ts/u;->p:I

    .line 9
    if-nez p3, :cond_0

    .line 11
    iget-boolean p3, p0, Landroidx/media3/extractor/ts/u;->n:Z

    .line 13
    if-nez p3, :cond_1

    .line 15
    :cond_0
    const/4 p3, 0x1

    .line 16
    iput-boolean p3, p0, Landroidx/media3/extractor/ts/u;->j:Z

    .line 18
    :cond_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    cmp-long p3, p1, v0

    .line 25
    if-eqz p3, :cond_3

    .line 27
    iget-boolean p3, p0, Landroidx/media3/extractor/ts/u;->j:Z

    .line 29
    if-eqz p3, :cond_2

    .line 31
    long-to-double p1, p1

    .line 32
    iput-wide p1, p0, Landroidx/media3/extractor/ts/u;->i:D

    .line 34
    return-void

    .line 35
    :cond_2
    long-to-double p1, p1

    .line 36
    iput-wide p1, p0, Landroidx/media3/extractor/ts/u;->h:D

    .line 38
    :cond_3
    return-void
.end method

.method public e(Z)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
