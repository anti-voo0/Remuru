.class final Landroidx/media3/extractor/avi/e;
.super Ljava/lang/Object;
.source "ChunkReader.java"


# static fields
.field private static final o:I = 0x200

.field private static final p:I = 0x63640000

.field private static final q:I = 0x62640000

.field private static final r:I = 0x62770000


# instance fields
.field private final a:Landroidx/media3/extractor/avi/d;

.field private final b:Landroidx/media3/extractor/a1;

.field private final c:I

.field private final d:I

.field private final e:J

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:I

.field private l:J

.field private m:[J

.field private n:[I


# direct methods
.method public constructor <init>(ILandroidx/media3/extractor/avi/d;Landroidx/media3/extractor/a1;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/media3/extractor/avi/e;->a:Landroidx/media3/extractor/avi/d;

    .line 6
    invoke-virtual {p2}, Landroidx/media3/extractor/avi/d;->c()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v0, v2, :cond_1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :cond_1
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    if-ne v0, v1, :cond_2

    .line 23
    const/high16 v2, 0x63640000

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    const/high16 v2, 0x62770000

    .line 28
    :goto_1
    invoke-static {p1, v2}, Landroidx/media3/extractor/avi/e;->d(II)I

    .line 31
    move-result v2

    .line 32
    iput v2, p0, Landroidx/media3/extractor/avi/e;->c:I

    .line 34
    invoke-virtual {p2}, Landroidx/media3/extractor/avi/d;->a()J

    .line 37
    move-result-wide v2

    .line 38
    iput-wide v2, p0, Landroidx/media3/extractor/avi/e;->e:J

    .line 40
    iput-object p3, p0, Landroidx/media3/extractor/avi/e;->b:Landroidx/media3/extractor/a1;

    .line 42
    if-ne v0, v1, :cond_3

    .line 44
    const/high16 p3, 0x62640000

    .line 46
    invoke-static {p1, p3}, Landroidx/media3/extractor/avi/e;->d(II)I

    .line 49
    move-result p1

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    const/4 p1, -0x1

    .line 52
    :goto_2
    iput p1, p0, Landroidx/media3/extractor/avi/e;->d:I

    .line 54
    const-wide/16 v0, -0x1

    .line 56
    iput-wide v0, p0, Landroidx/media3/extractor/avi/e;->l:J

    .line 58
    const/16 p1, 0x200

    .line 60
    new-array p3, p1, [J

    .line 62
    iput-object p3, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 64
    new-array p1, p1, [I

    .line 66
    iput-object p1, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 68
    iget p1, p2, Landroidx/media3/extractor/avi/d;->e:I

    .line 70
    iput p1, p0, Landroidx/media3/extractor/avi/e;->f:I

    .line 72
    return-void
.end method

.method private static d(II)I
    .locals 1

    .prologue
    .line 1
    div-int/lit8 v0, p0, 0xa

    .line 3
    rem-int/lit8 p0, p0, 0xa

    .line 5
    add-int/lit8 p0, p0, 0x30

    .line 7
    shl-int/lit8 p0, p0, 0x8

    .line 9
    add-int/lit8 v0, v0, 0x30

    .line 11
    or-int/2addr p0, v0

    .line 12
    or-int/2addr p0, p1

    .line 13
    return p0
.end method

.method private e(I)J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/avi/e;->e:J

    .line 3
    int-to-long v2, p1

    .line 4
    mul-long/2addr v0, v2

    .line 5
    iget p1, p0, Landroidx/media3/extractor/avi/e;->f:I

    .line 7
    int-to-long v2, p1

    .line 8
    div-long/2addr v0, v2

    .line 9
    return-wide v0
.end method

.method private h(I)Landroidx/media3/extractor/t0;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/t0;

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 5
    aget v1, v1, p1

    .line 7
    int-to-long v1, v1

    .line 8
    const/4 v3, 0x1

    .line 9
    invoke-direct {p0, v3}, Landroidx/media3/extractor/avi/e;->e(I)J

    .line 12
    move-result-wide v3

    .line 13
    mul-long/2addr v1, v3

    .line 14
    iget-object v3, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 16
    aget-wide v4, v3, p1

    .line 18
    invoke-direct {v0, v1, v2, v4, v5}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 21
    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->i:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Landroidx/media3/extractor/avi/e;->i:I

    .line 7
    return-void
.end method

.method public b(JZ)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/avi/e;->l:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-wide p1, p0, Landroidx/media3/extractor/avi/e;->l:J

    .line 11
    :cond_0
    if-eqz p3, :cond_2

    .line 13
    iget p3, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 17
    array-length v0, v0

    .line 18
    if-ne p3, v0, :cond_1

    .line 20
    iget-object p3, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 22
    array-length v0, p3

    .line 23
    mul-int/lit8 v0, v0, 0x3

    .line 25
    div-int/lit8 v0, v0, 0x2

    .line 27
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 30
    move-result-object p3

    .line 31
    iput-object p3, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 33
    iget-object p3, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 35
    array-length v0, p3

    .line 36
    mul-int/lit8 v0, v0, 0x3

    .line 38
    div-int/lit8 v0, v0, 0x2

    .line 40
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([II)[I

    .line 43
    move-result-object p3

    .line 44
    iput-object p3, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 46
    :cond_1
    iget-object p3, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 48
    iget v0, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 50
    aput-wide p1, p3, v0

    .line 52
    iget-object p1, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 54
    iget p2, p0, Landroidx/media3/extractor/avi/e;->j:I

    .line 56
    aput p2, p1, v0

    .line 58
    add-int/lit8 v0, v0, 0x1

    .line 60
    iput v0, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 62
    :cond_2
    iget p1, p0, Landroidx/media3/extractor/avi/e;->j:I

    .line 64
    add-int/lit8 p1, p1, 0x1

    .line 66
    iput p1, p0, Landroidx/media3/extractor/avi/e;->j:I

    .line 68
    return-void
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 3
    iget v1, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 5
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 11
    iget-object v0, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 13
    iget v1, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 15
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 21
    invoke-virtual {p0}, Landroidx/media3/extractor/avi/e;->k()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    iget-object v0, p0, Landroidx/media3/extractor/avi/e;->a:Landroidx/media3/extractor/avi/d;

    .line 29
    iget v0, v0, Landroidx/media3/extractor/avi/d;->g:I

    .line 31
    if-eqz v0, :cond_0

    .line 33
    iget v0, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 35
    if-lez v0, :cond_0

    .line 37
    iput v0, p0, Landroidx/media3/extractor/avi/e;->f:I

    .line 39
    :cond_0
    return-void
.end method

.method public f()J
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->i:I

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/extractor/avi/e;->e(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/extractor/avi/e;->e(I)J

    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public i(J)Landroidx/media3/extractor/s0$a;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 7
    new-instance p2, Landroidx/media3/extractor/t0;

    .line 9
    const-wide/16 v0, 0x0

    .line 11
    iget-wide v2, p0, Landroidx/media3/extractor/avi/e;->l:J

    .line 13
    invoke-direct {p2, v0, v1, v2, v3}, Landroidx/media3/extractor/t0;-><init>(JJ)V

    .line 16
    invoke-direct {p1, p2, p2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 v0, 0x1

    .line 21
    invoke-direct {p0, v0}, Landroidx/media3/extractor/avi/e;->e(I)J

    .line 24
    move-result-wide v1

    .line 25
    div-long/2addr p1, v1

    .line 26
    long-to-int p1, p1

    .line 27
    iget-object p2, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 29
    invoke-static {p2, p1, v0, v0}, Landroidx/media3/common/util/r1;->m([IIZZ)I

    .line 32
    move-result p2

    .line 33
    iget-object v1, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 35
    aget v1, v1, p2

    .line 37
    if-ne v1, p1, :cond_1

    .line 39
    new-instance p1, Landroidx/media3/extractor/s0$a;

    .line 41
    invoke-direct {p0, p2}, Landroidx/media3/extractor/avi/e;->h(I)Landroidx/media3/extractor/t0;

    .line 44
    move-result-object p2

    .line 45
    invoke-direct {p1, p2, p2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 48
    return-object p1

    .line 49
    :cond_1
    invoke-direct {p0, p2}, Landroidx/media3/extractor/avi/e;->h(I)Landroidx/media3/extractor/t0;

    .line 52
    move-result-object p1

    .line 53
    add-int/2addr p2, v0

    .line 54
    iget-object v0, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 56
    array-length v0, v0

    .line 57
    if-ge p2, v0, :cond_2

    .line 59
    new-instance v0, Landroidx/media3/extractor/s0$a;

    .line 61
    invoke-direct {p0, p2}, Landroidx/media3/extractor/avi/e;->h(I)Landroidx/media3/extractor/t0;

    .line 64
    move-result-object p2

    .line 65
    invoke-direct {v0, p1, p2}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 68
    return-object v0

    .line 69
    :cond_2
    new-instance p2, Landroidx/media3/extractor/s0$a;

    .line 71
    invoke-direct {p2, p1, p1}, Landroidx/media3/extractor/s0$a;-><init>(Landroidx/media3/extractor/t0;Landroidx/media3/extractor/t0;)V

    .line 74
    return-object p2
.end method

.method public j(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->c:I

    .line 3
    if-eq v0, p1, :cond_1

    .line 5
    iget v0, p0, Landroidx/media3/extractor/avi/e;->d:I

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public k()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->c:I

    .line 3
    const/high16 v1, 0x62770000

    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public l()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 3
    iget v1, p0, Landroidx/media3/extractor/avi/e;->i:I

    .line 5
    invoke-static {v0, v1}, Ljava/util/Arrays;->binarySearch([II)I

    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public m()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->c:I

    .line 3
    const/high16 v1, 0x63640000

    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public n(Landroidx/media3/extractor/t;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->h:I

    .line 3
    iget-object v1, p0, Landroidx/media3/extractor/avi/e;->b:Landroidx/media3/extractor/a1;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {v1, p1, v0, v2}, Landroidx/media3/extractor/a1;->f(Landroidx/media3/common/b0;IZ)I

    .line 9
    move-result p1

    .line 10
    sub-int/2addr v0, p1

    .line 11
    iput v0, p0, Landroidx/media3/extractor/avi/e;->h:I

    .line 13
    if-nez v0, :cond_0

    .line 15
    const/4 v2, 0x1

    .line 16
    :cond_0
    if-eqz v2, :cond_2

    .line 18
    iget p1, p0, Landroidx/media3/extractor/avi/e;->g:I

    .line 20
    if-lez p1, :cond_1

    .line 22
    iget-object v3, p0, Landroidx/media3/extractor/avi/e;->b:Landroidx/media3/extractor/a1;

    .line 24
    iget p1, p0, Landroidx/media3/extractor/avi/e;->i:I

    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/extractor/avi/e;->e(I)J

    .line 29
    move-result-wide v4

    .line 30
    invoke-virtual {p0}, Landroidx/media3/extractor/avi/e;->l()Z

    .line 33
    move-result v6

    .line 34
    iget v7, p0, Landroidx/media3/extractor/avi/e;->g:I

    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v9, 0x0

    .line 38
    invoke-interface/range {v3 .. v9}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 41
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/extractor/avi/e;->a()V

    .line 44
    :cond_2
    return v2
.end method

.method public o(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/avi/e;->g:I

    .line 3
    iput p1, p0, Landroidx/media3/extractor/avi/e;->h:I

    .line 5
    return-void
.end method

.method public p(J)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/avi/e;->k:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    iput p1, p0, Landroidx/media3/extractor/avi/e;->i:I

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/avi/e;->m:[J

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-static {v0, p1, p2, v1, v1}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 15
    move-result p1

    .line 16
    iget-object p2, p0, Landroidx/media3/extractor/avi/e;->n:[I

    .line 18
    aget p1, p2, p1

    .line 20
    iput p1, p0, Landroidx/media3/extractor/avi/e;->i:I

    .line 22
    return-void
.end method
