.class public final Landroidx/media3/extractor/mp4/b0;
.super Ljava/lang/Object;
.source "TrackSampleTable.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Landroidx/media3/extractor/mp4/y;

.field public final b:I

.field public final c:[J

.field public final d:[I

.field public final e:I

.field public final f:[J

.field public final g:[I

.field public final h:[I

.field public final i:J

.field public final j:Z


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    array-length v0, p3

    .line 5
    array-length v1, p5

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    move v0, v3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v2

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 16
    array-length v0, p2

    .line 17
    array-length v1, p5

    .line 18
    if-ne v0, v1, :cond_1

    .line 20
    move v0, v3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, v2

    .line 23
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 26
    array-length v0, p6

    .line 27
    array-length v1, p5

    .line 28
    if-ne v0, v1, :cond_2

    .line 30
    move v2, v3

    .line 31
    :cond_2
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 34
    iput-object p1, p0, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 36
    iput-object p2, p0, Landroidx/media3/extractor/mp4/b0;->c:[J

    .line 38
    iput-object p3, p0, Landroidx/media3/extractor/mp4/b0;->d:[I

    .line 40
    iput p4, p0, Landroidx/media3/extractor/mp4/b0;->e:I

    .line 42
    iput-object p5, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 44
    iput-object p6, p0, Landroidx/media3/extractor/mp4/b0;->g:[I

    .line 46
    iput-object p7, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 48
    iput-boolean p8, p0, Landroidx/media3/extractor/mp4/b0;->j:Z

    .line 50
    iput-wide p9, p0, Landroidx/media3/extractor/mp4/b0;->i:J

    .line 52
    iput p11, p0, Landroidx/media3/extractor/mp4/b0;->b:I

    .line 54
    array-length p1, p6

    .line 55
    if-lez p1, :cond_3

    .line 57
    array-length p1, p6

    .line 58
    sub-int/2addr p1, v3

    .line 59
    aget p2, p6, p1

    .line 61
    const/high16 p3, 0x20000000

    .line 63
    or-int/2addr p2, p3

    .line 64
    aput p2, p6, p1

    .line 66
    :cond_3
    return-void
.end method


# virtual methods
.method public a(J)I
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/b0;->c()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/b0;->j:Z

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 17
    invoke-static {v0, p1, p2, v3, v2}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 24
    array-length v0, v0

    .line 25
    sub-int/2addr v0, v3

    .line 26
    move v3, v1

    .line 27
    :goto_0
    if-gt v2, v0, :cond_3

    .line 29
    const/4 v4, 0x2

    .line 30
    invoke-static {v0, v2, v4, v2}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 33
    move-result v4

    .line 34
    iget-object v5, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 36
    iget-object v6, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 38
    aget v6, v6, v4

    .line 40
    aget-wide v6, v5, v6

    .line 42
    cmp-long v5, v6, p1

    .line 44
    if-gtz v5, :cond_2

    .line 46
    add-int/lit8 v2, v4, 0x1

    .line 48
    move v3, v4

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    add-int/lit8 v4, v4, -0x1

    .line 52
    move v0, v4

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    if-ne v3, v1, :cond_4

    .line 56
    return v1

    .line 57
    :cond_4
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 59
    iget-object v1, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 61
    aget v1, v1, v3

    .line 63
    aget-wide v1, v0, v1

    .line 65
    cmp-long p1, v1, p1

    .line 67
    if-nez p1, :cond_5

    .line 69
    :goto_1
    if-lez v3, :cond_5

    .line 71
    iget-object p1, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 73
    iget-object p2, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 75
    add-int/lit8 v0, v3, -0x1

    .line 77
    aget p2, p2, v0

    .line 79
    aget-wide v4, p1, p2

    .line 81
    cmp-long p1, v4, v1

    .line 83
    if-nez p1, :cond_5

    .line 85
    add-int/lit8 v3, v3, -0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    iget-object p1, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 90
    aget p1, p1, v3

    .line 92
    return p1
.end method

.method public b(J)I
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/mp4/b0;->c()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/extractor/mp4/b0;->j:Z

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 17
    invoke-static {v0, p1, p2, v3, v2}, Landroidx/media3/common/util/r1;->j([JJZZ)I

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 24
    array-length v0, v0

    .line 25
    sub-int/2addr v0, v3

    .line 26
    move v4, v1

    .line 27
    :goto_0
    if-gt v2, v0, :cond_3

    .line 29
    const/4 v5, 0x2

    .line 30
    invoke-static {v0, v2, v5, v2}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 33
    move-result v5

    .line 34
    iget-object v6, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 36
    iget-object v7, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 38
    aget v7, v7, v5

    .line 40
    aget-wide v7, v6, v7

    .line 42
    cmp-long v6, v7, p1

    .line 44
    if-ltz v6, :cond_2

    .line 46
    add-int/lit8 v0, v5, -0x1

    .line 48
    move v4, v5

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 52
    move v2, v5

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    if-ne v4, v1, :cond_4

    .line 56
    return v1

    .line 57
    :cond_4
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 59
    iget-object v1, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 61
    aget v1, v1, v4

    .line 63
    aget-wide v1, v0, v1

    .line 65
    cmp-long p1, v1, p1

    .line 67
    if-nez p1, :cond_5

    .line 69
    :goto_1
    iget-object p1, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 71
    array-length p2, p1

    .line 72
    sub-int/2addr p2, v3

    .line 73
    if-ge v4, p2, :cond_5

    .line 75
    iget-object p2, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 77
    add-int/lit8 v0, v4, 0x1

    .line 79
    aget p1, p1, v0

    .line 81
    aget-wide p1, p2, p1

    .line 83
    cmp-long p1, p1, v1

    .line 85
    if-nez p1, :cond_5

    .line 87
    move v4, v0

    .line 88
    goto :goto_1

    .line 89
    :cond_5
    iget-object p1, p0, Landroidx/media3/extractor/mp4/b0;->h:[I

    .line 91
    aget p1, p1, v4

    .line 93
    return p1
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b0;->f:[J

    .line 3
    array-length v0, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method
