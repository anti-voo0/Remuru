.class public final Landroidx/media3/exoplayer/source/ads/k;
.super Ljava/lang/Object;
.source "ServerSideAdInsertionUtil.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static varargs a(Landroidx/media3/common/b;JJ[J)Landroidx/media3/common/b;
    .locals 7
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-static {p1, p2, v0, p0}, Landroidx/media3/exoplayer/source/ads/k;->f(JILandroidx/media3/common/b;)J

    .line 5
    move-result-wide p1

    .line 6
    iget v0, p0, Landroidx/media3/common/b;->e:I

    .line 8
    move v2, v0

    .line 9
    :goto_0
    iget v0, p0, Landroidx/media3/common/b;->b:I

    .line 11
    if-ge v2, v0, :cond_0

    .line 13
    invoke-virtual {p0, v2}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 16
    move-result-object v0

    .line 17
    iget-wide v0, v0, Landroidx/media3/common/b$b;->a:J

    .line 19
    const-wide/high16 v3, -0x8000000000000000L

    .line 21
    cmp-long v0, v0, v3

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {p0, v2}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 28
    move-result-object v0

    .line 29
    iget-wide v0, v0, Landroidx/media3/common/b$b;->a:J

    .line 31
    cmp-long v0, v0, p1

    .line 33
    if-gtz v0, :cond_0

    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0, v2, p1, p2}, Landroidx/media3/common/b;->K(IJ)Landroidx/media3/common/b;

    .line 41
    move-result-object p0

    .line 42
    const/4 p1, 0x1

    .line 43
    invoke-virtual {p0, v2, p1}, Landroidx/media3/common/b;->G(IZ)Landroidx/media3/common/b;

    .line 46
    move-result-object p0

    .line 47
    array-length p1, p5

    .line 48
    invoke-virtual {p0, v2, p1}, Landroidx/media3/common/b;->r(II)Landroidx/media3/common/b;

    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0, v2, p5}, Landroidx/media3/common/b;->s(I[J)Landroidx/media3/common/b;

    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0, v2, p3, p4}, Landroidx/media3/common/b;->E(IJ)Landroidx/media3/common/b;

    .line 59
    move-result-object p0

    .line 60
    const/4 p1, 0x0

    .line 61
    move-object v1, p0

    .line 62
    :goto_1
    array-length p0, p5

    .line 63
    if-ge p1, p0, :cond_1

    .line 65
    aget-wide v3, p5, p1

    .line 67
    const-wide/16 v5, 0x0

    .line 69
    cmp-long p0, v3, v5

    .line 71
    if-nez p0, :cond_1

    .line 73
    add-int/lit8 p0, p1, 0x1

    .line 75
    invoke-virtual {v1, v2, p1}, Landroidx/media3/common/b;->Q(II)Landroidx/media3/common/b;

    .line 78
    move-result-object v1

    .line 79
    move p1, p0

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    invoke-static {p5}, Landroidx/media3/common/util/r1;->F2([J)J

    .line 84
    move-result-wide v3

    .line 85
    move-wide v5, p3

    .line 86
    invoke-static/range {v1 .. v6}, Landroidx/media3/exoplayer/source/ads/k;->b(Landroidx/media3/common/b;IJJ)Landroidx/media3/common/b;

    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method

.method private static b(Landroidx/media3/common/b;IJJ)Landroidx/media3/common/b;
    .locals 2

    .prologue
    .line 1
    neg-long p2, p2

    .line 2
    add-long/2addr p2, p4

    .line 3
    :cond_0
    :goto_0
    add-int/lit8 p1, p1, 0x1

    .line 5
    iget p4, p0, Landroidx/media3/common/b;->b:I

    .line 7
    if-ge p1, p4, :cond_1

    .line 9
    invoke-virtual {p0, p1}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 12
    move-result-object p4

    .line 13
    iget-wide p4, p4, Landroidx/media3/common/b$b;->a:J

    .line 15
    const-wide/high16 v0, -0x8000000000000000L

    .line 17
    cmp-long v0, p4, v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    add-long/2addr p4, p2

    .line 22
    invoke-virtual {p0, p1, p4, p5}, Landroidx/media3/common/b;->u(IJ)Landroidx/media3/common/b;

    .line 25
    move-result-object p0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-object p0
.end method

.method public static c(Landroidx/media3/common/b;I)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 4
    move-result-object p0

    .line 5
    iget p0, p0, Landroidx/media3/common/b$b;->b:I

    .line 7
    const/4 p1, -0x1

    .line 8
    if-ne p0, p1, :cond_0

    .line 10
    const/4 p0, 0x0

    .line 11
    :cond_0
    return p0
.end method

.method public static d(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget v0, p2, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 9
    iget p2, p2, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 11
    invoke-static {p0, p1, v0, p2, p3}, Landroidx/media3/exoplayer/source/ads/k;->e(JIILandroidx/media3/common/b;)J

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0

    .line 16
    :cond_0
    iget p2, p2, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 18
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/ads/k;->f(JILandroidx/media3/common/b;)J

    .line 21
    move-result-wide p0

    .line 22
    return-wide p0
.end method

.method public static e(JIILandroidx/media3/common/b;)J
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p4, p2}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, v0, Landroidx/media3/common/b$b;->a:J

    .line 7
    sub-long/2addr p0, v1

    .line 8
    iget v1, p4, Landroidx/media3/common/b;->e:I

    .line 10
    :goto_0
    const/4 v2, 0x0

    .line 11
    if-ge v1, p2, :cond_1

    .line 13
    invoke-virtual {p4, v1}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 16
    move-result-object v3

    .line 17
    :goto_1
    invoke-static {p4, v1}, Landroidx/media3/exoplayer/source/ads/k;->c(Landroidx/media3/common/b;I)I

    .line 20
    move-result v4

    .line 21
    if-ge v2, v4, :cond_0

    .line 23
    iget-object v4, v3, Landroidx/media3/common/b$b;->g:[J

    .line 25
    aget-wide v5, v4, v2

    .line 27
    sub-long/2addr p0, v5

    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    iget-wide v2, v3, Landroidx/media3/common/b$b;->j:J

    .line 33
    add-long/2addr p0, v2

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {p4, p2}, Landroidx/media3/exoplayer/source/ads/k;->c(Landroidx/media3/common/b;I)I

    .line 40
    move-result p2

    .line 41
    if-ge p3, p2, :cond_2

    .line 43
    :goto_2
    if-ge v2, p3, :cond_2

    .line 45
    iget-object p2, v0, Landroidx/media3/common/b$b;->g:[J

    .line 47
    aget-wide v3, p2, v2

    .line 49
    sub-long/2addr p0, v3

    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    return-wide p0
.end method

.method public static f(JILandroidx/media3/common/b;)J
    .locals 10

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p2, v0, :cond_0

    .line 4
    iget p2, p3, Landroidx/media3/common/b;->b:I

    .line 6
    :cond_0
    iget v0, p3, Landroidx/media3/common/b;->e:I

    .line 8
    const-wide/16 v1, 0x0

    .line 10
    :goto_0
    if-ge v0, p2, :cond_4

    .line 12
    invoke-virtual {p3, v0}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 15
    move-result-object v3

    .line 16
    iget-wide v4, v3, Landroidx/media3/common/b$b;->a:J

    .line 18
    const-wide/high16 v6, -0x8000000000000000L

    .line 20
    cmp-long v6, v4, v6

    .line 22
    if-eqz v6, :cond_4

    .line 24
    sub-long v6, p0, v1

    .line 26
    cmp-long v4, v4, v6

    .line 28
    if-lez v4, :cond_1

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    const/4 v4, 0x0

    .line 32
    :goto_1
    invoke-static {p3, v0}, Landroidx/media3/exoplayer/source/ads/k;->c(Landroidx/media3/common/b;I)I

    .line 35
    move-result v5

    .line 36
    if-ge v4, v5, :cond_2

    .line 38
    iget-object v5, v3, Landroidx/media3/common/b$b;->g:[J

    .line 40
    aget-wide v6, v5, v4

    .line 42
    add-long/2addr v1, v6

    .line 43
    add-int/lit8 v4, v4, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget-wide v4, v3, Landroidx/media3/common/b$b;->j:J

    .line 48
    sub-long/2addr v1, v4

    .line 49
    iget-wide v6, v3, Landroidx/media3/common/b$b;->a:J

    .line 51
    add-long/2addr v4, v6

    .line 52
    sub-long v8, p0, v1

    .line 54
    cmp-long v3, v4, v8

    .line 56
    if-lez v3, :cond_3

    .line 58
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 61
    move-result-wide p0

    .line 62
    return-wide p0

    .line 63
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    :goto_2
    sub-long/2addr p0, v1

    .line 67
    return-wide p0
.end method

.method public static g(JLandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/b;)J
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/s0$b;->c()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget v0, p2, Landroidx/media3/exoplayer/source/s0$b;->b:I

    .line 9
    iget p2, p2, Landroidx/media3/exoplayer/source/s0$b;->c:I

    .line 11
    invoke-static {p0, p1, v0, p2, p3}, Landroidx/media3/exoplayer/source/ads/k;->i(JIILandroidx/media3/common/b;)J

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0

    .line 16
    :cond_0
    iget p2, p2, Landroidx/media3/exoplayer/source/s0$b;->e:I

    .line 18
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/source/ads/k;->j(JILandroidx/media3/common/b;)J

    .line 21
    move-result-wide p0

    .line 22
    return-wide p0
.end method

.method public static h(Landroidx/media3/common/m1;Ljava/lang/Object;)J
    .locals 6

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/media3/common/m1;->N1()Landroidx/media3/common/o4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/common/o4;->z()Z

    .line 8
    move-result v1

    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    if-eqz v1, :cond_0

    .line 16
    return-wide v2

    .line 17
    :cond_0
    invoke-interface {p0}, Landroidx/media3/common/m1;->x0()I

    .line 20
    move-result v1

    .line 21
    new-instance v4, Landroidx/media3/common/o4$b;

    .line 23
    invoke-direct {v4}, Landroidx/media3/common/o4$b;-><init>()V

    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-virtual {v0, v1, v4, v5}, Landroidx/media3/common/o4;->n(ILandroidx/media3/common/o4$b;Z)Landroidx/media3/common/o4$b;

    .line 30
    move-result-object v0

    .line 31
    iget-object v1, v0, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 33
    iget-object v1, v1, Landroidx/media3/common/b;->a:Ljava/lang/Object;

    .line 35
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_1

    .line 41
    return-wide v2

    .line 42
    :cond_1
    invoke-interface {p0}, Landroidx/media3/common/m1;->w()Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 48
    invoke-interface {p0}, Landroidx/media3/common/m1;->a0()I

    .line 51
    move-result p1

    .line 52
    invoke-interface {p0}, Landroidx/media3/common/m1;->C0()I

    .line 55
    move-result v1

    .line 56
    invoke-interface {p0}, Landroidx/media3/common/m1;->b1()J

    .line 59
    move-result-wide v2

    .line 60
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 63
    move-result-wide v2

    .line 64
    iget-object p0, v0, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 66
    invoke-static {v2, v3, p1, v1, p0}, Landroidx/media3/exoplayer/source/ads/k;->i(JIILandroidx/media3/common/b;)J

    .line 69
    move-result-wide p0

    .line 70
    return-wide p0

    .line 71
    :cond_2
    invoke-interface {p0}, Landroidx/media3/common/m1;->b1()J

    .line 74
    move-result-wide p0

    .line 75
    invoke-static {p0, p1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 78
    move-result-wide p0

    .line 79
    iget-wide v1, v0, Landroidx/media3/common/o4$b;->e:J

    .line 81
    sub-long/2addr p0, v1

    .line 82
    const/4 v1, -0x1

    .line 83
    iget-object v0, v0, Landroidx/media3/common/o4$b;->g:Landroidx/media3/common/b;

    .line 85
    invoke-static {p0, p1, v1, v0}, Landroidx/media3/exoplayer/source/ads/k;->j(JILandroidx/media3/common/b;)J

    .line 88
    move-result-wide p0

    .line 89
    return-wide p0
.end method

.method public static i(JIILandroidx/media3/common/b;)J
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p4, p2}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, v0, Landroidx/media3/common/b$b;->a:J

    .line 7
    add-long/2addr p0, v1

    .line 8
    iget v1, p4, Landroidx/media3/common/b;->e:I

    .line 10
    :goto_0
    const/4 v2, 0x0

    .line 11
    if-ge v1, p2, :cond_1

    .line 13
    invoke-virtual {p4, v1}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 16
    move-result-object v3

    .line 17
    :goto_1
    invoke-static {p4, v1}, Landroidx/media3/exoplayer/source/ads/k;->c(Landroidx/media3/common/b;I)I

    .line 20
    move-result v4

    .line 21
    if-ge v2, v4, :cond_0

    .line 23
    iget-object v4, v3, Landroidx/media3/common/b$b;->g:[J

    .line 25
    aget-wide v5, v4, v2

    .line 27
    add-long/2addr p0, v5

    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    iget-wide v2, v3, Landroidx/media3/common/b$b;->j:J

    .line 33
    sub-long/2addr p0, v2

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {p4, p2}, Landroidx/media3/exoplayer/source/ads/k;->c(Landroidx/media3/common/b;I)I

    .line 40
    move-result p2

    .line 41
    if-ge p3, p2, :cond_2

    .line 43
    :goto_2
    if-ge v2, p3, :cond_2

    .line 45
    iget-object p2, v0, Landroidx/media3/common/b$b;->g:[J

    .line 47
    aget-wide v3, p2, v2

    .line 49
    add-long/2addr p0, v3

    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    return-wide p0
.end method

.method public static j(JILandroidx/media3/common/b;)J
    .locals 10

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p2, v0, :cond_0

    .line 4
    iget p2, p3, Landroidx/media3/common/b;->b:I

    .line 6
    :cond_0
    iget v0, p3, Landroidx/media3/common/b;->e:I

    .line 8
    const-wide/16 v1, 0x0

    .line 10
    :goto_0
    if-ge v0, p2, :cond_4

    .line 12
    invoke-virtual {p3, v0}, Landroidx/media3/common/b;->h(I)Landroidx/media3/common/b$b;

    .line 15
    move-result-object v3

    .line 16
    iget-wide v4, v3, Landroidx/media3/common/b$b;->a:J

    .line 18
    const-wide/high16 v6, -0x8000000000000000L

    .line 20
    cmp-long v6, v4, v6

    .line 22
    if-eqz v6, :cond_4

    .line 24
    cmp-long v6, v4, p0

    .line 26
    if-lez v6, :cond_1

    .line 28
    goto :goto_2

    .line 29
    :cond_1
    add-long/2addr v4, v1

    .line 30
    const/4 v6, 0x0

    .line 31
    :goto_1
    invoke-static {p3, v0}, Landroidx/media3/exoplayer/source/ads/k;->c(Landroidx/media3/common/b;I)I

    .line 34
    move-result v7

    .line 35
    if-ge v6, v7, :cond_2

    .line 37
    iget-object v7, v3, Landroidx/media3/common/b$b;->g:[J

    .line 39
    aget-wide v8, v7, v6

    .line 41
    add-long/2addr v1, v8

    .line 42
    add-int/lit8 v6, v6, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    iget-wide v6, v3, Landroidx/media3/common/b$b;->j:J

    .line 47
    sub-long/2addr v1, v6

    .line 48
    iget-wide v8, v3, Landroidx/media3/common/b$b;->a:J

    .line 50
    add-long/2addr v8, v6

    .line 51
    cmp-long v3, v8, p0

    .line 53
    if-lez v3, :cond_3

    .line 55
    add-long/2addr p0, v1

    .line 56
    invoke-static {v4, v5, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 59
    move-result-wide p0

    .line 60
    return-wide p0

    .line 61
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_4
    :goto_2
    add-long/2addr p0, v1

    .line 65
    return-wide p0
.end method
