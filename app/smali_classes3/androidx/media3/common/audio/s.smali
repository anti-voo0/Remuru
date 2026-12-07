.class public final Landroidx/media3/common/audio/s;
.super Ljava/lang/Object;
.source "ChannelMixingMatrix.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:I

.field private final b:I

.field private final c:[F

.field private final d:Z

.field private final e:Z

.field private final f:Z


# direct methods
.method public constructor <init>(II[F)V
    .locals 9

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-lez p1, :cond_0

    .line 8
    move v2, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v2, v0

    .line 11
    :goto_0
    const-string v3, "Input channel count must be positive."

    .line 13
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 16
    if-lez p2, :cond_1

    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move v2, v0

    .line 21
    :goto_1
    const-string v3, "Output channel count must be positive."

    .line 23
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 26
    array-length v2, p3

    .line 27
    mul-int v3, p1, p2

    .line 29
    if-ne v2, v3, :cond_2

    .line 31
    move v2, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move v2, v0

    .line 34
    :goto_2
    const-string v3, "Coefficient array length is invalid."

    .line 36
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 39
    iput p1, p0, Landroidx/media3/common/audio/s;->a:I

    .line 41
    iput p2, p0, Landroidx/media3/common/audio/s;->b:I

    .line 43
    invoke-static {p3}, Landroidx/media3/common/audio/s;->a([F)[F

    .line 46
    iput-object p3, p0, Landroidx/media3/common/audio/s;->c:[F

    .line 48
    move p3, v0

    .line 49
    move v2, v1

    .line 50
    move v3, v2

    .line 51
    move v4, v3

    .line 52
    :goto_3
    if-ge p3, p1, :cond_7

    .line 54
    move v5, v0

    .line 55
    :goto_4
    if-ge v5, p2, :cond_6

    .line 57
    invoke-virtual {p0, p3, v5}, Landroidx/media3/common/audio/s;->i(II)F

    .line 60
    move-result v6

    .line 61
    if-ne p3, v5, :cond_3

    .line 63
    move v7, v1

    .line 64
    goto :goto_5

    .line 65
    :cond_3
    move v7, v0

    .line 66
    :goto_5
    const/high16 v8, 0x3f800000    # 1.0f

    .line 68
    cmpl-float v8, v6, v8

    .line 70
    if-eqz v8, :cond_4

    .line 72
    if-eqz v7, :cond_4

    .line 74
    move v4, v0

    .line 75
    :cond_4
    const/4 v8, 0x0

    .line 76
    cmpl-float v6, v6, v8

    .line 78
    if-eqz v6, :cond_5

    .line 80
    move v2, v0

    .line 81
    if-nez v7, :cond_5

    .line 83
    move v3, v2

    .line 84
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 86
    goto :goto_4

    .line 87
    :cond_6
    add-int/lit8 p3, p3, 0x1

    .line 89
    goto :goto_3

    .line 90
    :cond_7
    iput-boolean v2, p0, Landroidx/media3/common/audio/s;->d:Z

    .line 92
    invoke-virtual {p0}, Landroidx/media3/common/audio/s;->n()Z

    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_8

    .line 98
    if-eqz v3, :cond_8

    .line 100
    move p1, v1

    .line 101
    goto :goto_6

    .line 102
    :cond_8
    move p1, v0

    .line 103
    :goto_6
    iput-boolean p1, p0, Landroidx/media3/common/audio/s;->e:Z

    .line 105
    if-eqz p1, :cond_9

    .line 107
    if-eqz v4, :cond_9

    .line 109
    move v0, v1

    .line 110
    :cond_9
    iput-boolean v0, p0, Landroidx/media3/common/audio/s;->f:Z

    .line 112
    return-void
.end method

.method private static a([F)[F
    .locals 3
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p0

    .line 3
    if-ge v0, v1, :cond_1

    .line 5
    aget v1, p0, v0

    .line 7
    const/4 v2, 0x0

    .line 8
    cmpg-float v1, v1, v2

    .line 10
    if-ltz v1, :cond_0

    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    const-string v1, "Coefficient at index "

    .line 19
    const-string v2, " is negative."

    .line 21
    invoke-static {v1, v0, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p0

    .line 29
    :cond_1
    return-object p0
.end method

.method private static b(II)[F
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    invoke-static {p1}, Landroidx/media3/common/audio/s;->k(I)[F

    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    const/4 v1, 0x1

    .line 10
    if-ne p0, v1, :cond_1

    .line 12
    if-ne p1, v0, :cond_1

    .line 14
    new-array p0, v0, [F

    .line 16
    fill-array-data p0, :array_0

    .line 19
    return-object p0

    .line 20
    :cond_1
    if-ne p0, v0, :cond_2

    .line 22
    if-ne p1, v1, :cond_2

    .line 24
    new-array p0, v0, [F

    .line 26
    fill-array-data p0, :array_1

    .line 29
    return-object p0

    .line 30
    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 32
    const-string v1, "Default channel mixing coefficients for "

    .line 34
    const-string v2, "->"

    .line 36
    const-string v3, " are not yet implemented."

    .line 38
    invoke-static {v1, p0, v2, p1, v3}, Landroidx/compose/runtime/collection/e;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 45
    throw v0

    .line 16
    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    .line 26
    :array_1
    .array-data 4
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data
.end method

.method private static c(II)[F
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 4
    invoke-static {p0}, Landroidx/media3/common/audio/s;->f(I)[F

    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    const/4 v0, 0x2

    .line 10
    if-ne p1, v0, :cond_1

    .line 12
    invoke-static {p0}, Landroidx/media3/common/audio/s;->g(I)[F

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    if-ne p0, p1, :cond_2

    .line 19
    invoke-static {p1}, Landroidx/media3/common/audio/s;->k(I)[F

    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 26
    const-string v1, "Default constant power channel mixing coefficients for "

    .line 28
    const-string v2, "->"

    .line 30
    const-string v3, " are not implemented."

    .line 32
    invoke-static {v1, p0, v2, p1, v3}, Landroidx/compose/runtime/collection/e;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 39
    throw v0
.end method

.method public static d(II)Landroidx/media3/common/audio/s;
    .locals 2
    .param p0    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
            to = 0x2L
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
            to = 0x2L
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/audio/s;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/common/audio/s;->b(II)[F

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, p1, v1}, Landroidx/media3/common/audio/s;-><init>(II[F)V

    .line 10
    return-object v0
.end method

.method public static e(II)Landroidx/media3/common/audio/s;
    .locals 2
    .param p0    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
            to = 0x6L
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
            to = 0x2L
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/audio/s;

    .line 3
    invoke-static {p0, p1}, Landroidx/media3/common/audio/s;->c(II)[F

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, p1, v1}, Landroidx/media3/common/audio/s;-><init>(II[F)V

    .line 10
    return-object v0
.end method

.method private static f(I)[F
    .locals 3

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    packed-switch p0, :pswitch_data_0

    .line 6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 8
    const-string v1, "Default constant power channel mixing coefficients for "

    .line 10
    const-string v2, "->1 are not implemented."

    .line 12
    invoke-static {v1, p0, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw v0

    .line 20
    :pswitch_0
    const/4 p0, 0x6

    .line 21
    new-array p0, p0, [F

    .line 23
    fill-array-data p0, :array_0

    .line 26
    return-object p0

    .line 27
    :pswitch_1
    const/4 p0, 0x5

    .line 28
    new-array p0, p0, [F

    .line 30
    fill-array-data p0, :array_1

    .line 33
    return-object p0

    .line 34
    :pswitch_2
    const/4 p0, 0x4

    .line 35
    new-array p0, p0, [F

    .line 37
    fill-array-data p0, :array_2

    .line 40
    return-object p0

    .line 41
    :pswitch_3
    const/4 p0, 0x3

    .line 42
    new-array p0, p0, [F

    .line 44
    fill-array-data p0, :array_3

    .line 47
    return-object p0

    .line 48
    :pswitch_4
    const/4 p0, 0x2

    .line 49
    new-array p0, p0, [F

    .line 51
    fill-array-data p0, :array_4

    .line 54
    return-object p0

    .line 55
    :pswitch_5
    const/4 p0, 0x1

    .line 56
    new-array p0, p0, [F

    .line 58
    const/4 v1, 0x0

    .line 59
    aput v0, p0, v1

    .line 61
    return-object p0

    .line 3
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 23
    :array_0
    .array-data 4
        0x3f350481    # 0.7071f
        0x3f350481    # 0.7071f
        0x3f800000    # 1.0f
        0x3f350481    # 0.7071f
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data

    .line 30
    :array_1
    .array-data 4
        0x3f350481    # 0.7071f
        0x3f350481    # 0.7071f
        0x3f800000    # 1.0f
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data

    .line 37
    :array_2
    .array-data 4
        0x3f350481    # 0.7071f
        0x3f350481    # 0.7071f
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data

    .line 44
    :array_3
    .array-data 4
        0x3f350481    # 0.7071f
        0x3f350481    # 0.7071f
        0x3f800000    # 1.0f
    .end array-data

    .line 51
    :array_4
    .array-data 4
        0x3f350481    # 0.7071f
        0x3f350481    # 0.7071f
    .end array-data
.end method

.method private static g(I)[F
    .locals 3

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 6
    const-string v1, "Default constant power channel mixing coefficients for "

    .line 8
    const-string v2, "->2 are not implemented."

    .line 10
    invoke-static {v1, p0, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    throw v0

    .line 18
    :pswitch_0
    const/16 p0, 0xc

    .line 20
    new-array p0, p0, [F

    .line 22
    fill-array-data p0, :array_0

    .line 25
    return-object p0

    .line 26
    :pswitch_1
    const/16 p0, 0xa

    .line 28
    new-array p0, p0, [F

    .line 30
    fill-array-data p0, :array_1

    .line 33
    return-object p0

    .line 34
    :pswitch_2
    const/16 p0, 0x8

    .line 36
    new-array p0, p0, [F

    .line 38
    fill-array-data p0, :array_2

    .line 41
    return-object p0

    .line 42
    :pswitch_3
    const/4 p0, 0x6

    .line 43
    new-array p0, p0, [F

    .line 45
    fill-array-data p0, :array_3

    .line 48
    return-object p0

    .line 49
    :pswitch_4
    const/4 p0, 0x4

    .line 50
    new-array p0, p0, [F

    .line 52
    fill-array-data p0, :array_4

    .line 55
    return-object p0

    .line 56
    :pswitch_5
    const/4 p0, 0x2

    .line 57
    new-array p0, p0, [F

    .line 59
    fill-array-data p0, :array_5

    .line 62
    return-object p0

    .line 1
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 22
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x3f350481    # 0.7071f
        0x3f000000    # 0.5f
        0x3f350481    # 0.7071f
        0x0
        0x0
        0x3f800000    # 1.0f
        0x3f350481    # 0.7071f
        0x3f000000    # 0.5f
        0x0
        0x3f350481    # 0.7071f
    .end array-data

    .line 30
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x3f350481    # 0.7071f
        0x3f350481    # 0.7071f
        0x0
        0x0
        0x3f800000    # 1.0f
        0x3f350481    # 0.7071f
        0x0
        0x3f350481    # 0.7071f
    .end array-data

    .line 38
    :array_2
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x3f350481    # 0.7071f
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
        0x3f350481    # 0.7071f
    .end array-data

    .line 45
    :array_3
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x3f350481    # 0.7071f
        0x0
        0x3f800000    # 1.0f
        0x3f350481    # 0.7071f
    .end array-data

    .line 52
    :array_4
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 59
    :array_5
    .array-data 4
        0x3f350481    # 0.7071f
        0x3f350481    # 0.7071f
    .end array-data
.end method

.method private static k(I)[F
    .locals 4

    .prologue
    .line 1
    mul-int v0, p0, p0

    .line 3
    new-array v0, v0, [F

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, p0, :cond_0

    .line 8
    mul-int v2, p0, v1

    .line 10
    add-int/2addr v2, v1

    .line 11
    const/high16 v3, 0x3f800000    # 1.0f

    .line 13
    aput v3, v0, v2

    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0
.end method


# virtual methods
.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/s;->a:I

    .line 3
    return v0
.end method

.method public i(II)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/s;->c:[F

    .line 3
    iget v1, p0, Landroidx/media3/common/audio/s;->b:I

    .line 5
    mul-int/2addr p1, v1

    .line 6
    add-int/2addr p1, p2

    .line 7
    aget p1, v0, p1

    .line 9
    return p1
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/s;->b:I

    .line 3
    return v0
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/s;->e:Z

    .line 3
    return v0
.end method

.method public m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/s;->f:Z

    .line 3
    return v0
.end method

.method public n()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/audio/s;->a:I

    .line 3
    iget v1, p0, Landroidx/media3/common/audio/s;->b:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public o()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/common/audio/s;->d:Z

    .line 3
    return v0
.end method

.method public p(F)Landroidx/media3/common/audio/s;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/s;->c:[F

    .line 3
    array-length v0, v0

    .line 4
    new-array v0, v0, [F

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Landroidx/media3/common/audio/s;->c:[F

    .line 9
    array-length v3, v2

    .line 10
    if-ge v1, v3, :cond_0

    .line 12
    aget v2, v2, v1

    .line 14
    mul-float/2addr v2, p1

    .line 15
    aput v2, v0, v1

    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Landroidx/media3/common/audio/s;

    .line 22
    iget v1, p0, Landroidx/media3/common/audio/s;->a:I

    .line 24
    iget v2, p0, Landroidx/media3/common/audio/s;->b:I

    .line 26
    invoke-direct {p1, v1, v2, v0}, Landroidx/media3/common/audio/s;-><init>(II[F)V

    .line 29
    return-object p1
.end method
