.class final Lcom/google/zxing/pdf417/decoder/i;
.super Ljava/lang/Object;
.source "PDF417CodewordDecoder.java"


# static fields
.field private static final a:[[F


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    .line 1
    sget-object v0, Ll7/a;->i:[I

    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x2

    .line 5
    new-array v1, v1, [I

    .line 7
    const/4 v2, 0x1

    .line 8
    const/16 v3, 0x8

    .line 10
    aput v3, v1, v2

    .line 12
    const/4 v2, 0x0

    .line 13
    aput v0, v1, v2

    .line 15
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 17
    invoke-static {v0, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, [[F

    .line 23
    sput-object v0, Lcom/google/zxing/pdf417/decoder/i;->a:[[F

    .line 25
    move v0, v2

    .line 26
    :goto_0
    sget-object v1, Ll7/a;->i:[I

    .line 28
    array-length v4, v1

    .line 29
    if-ge v0, v4, :cond_2

    .line 31
    aget v1, v1, v0

    .line 33
    and-int/lit8 v4, v1, 0x1

    .line 35
    move v5, v2

    .line 36
    :goto_1
    if-ge v5, v3, :cond_1

    .line 38
    const/4 v6, 0x0

    .line 39
    :goto_2
    and-int/lit8 v7, v1, 0x1

    .line 41
    if-ne v7, v4, :cond_0

    .line 43
    const/high16 v7, 0x3f800000    # 1.0f

    .line 45
    add-float/2addr v6, v7

    .line 46
    shr-int/lit8 v1, v1, 0x1

    .line 48
    goto :goto_2

    .line 49
    :cond_0
    sget-object v4, Lcom/google/zxing/pdf417/decoder/i;->a:[[F

    .line 51
    aget-object v4, v4, v0

    .line 53
    rsub-int/lit8 v8, v5, 0x7

    .line 55
    const/high16 v9, 0x41880000    # 17.0f

    .line 57
    div-float/2addr v6, v9

    .line 58
    aput v6, v4, v8

    .line 60
    add-int/lit8 v5, v5, 0x1

    .line 62
    move v4, v7

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a([I)I
    .locals 7

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move v3, v2

    .line 5
    :goto_0
    array-length v4, p0

    .line 6
    if-ge v3, v4, :cond_2

    .line 8
    move v4, v2

    .line 9
    :goto_1
    aget v5, p0, v3

    .line 11
    if-ge v4, v5, :cond_1

    .line 13
    const/4 v5, 0x1

    .line 14
    shl-long/2addr v0, v5

    .line 15
    rem-int/lit8 v6, v3, 0x2

    .line 17
    if-nez v6, :cond_0

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    move v5, v2

    .line 21
    :goto_2
    int-to-long v5, v5

    .line 22
    or-long/2addr v0, v5

    .line 23
    add-int/lit8 v4, v4, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    long-to-int p0, v0

    .line 30
    return p0
.end method

.method private static b([I)I
    .locals 10

    .prologue
    .line 1
    invoke-static {p0}, Lh7/a;->d([I)I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 7
    new-array v2, v1, [F

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    if-le v0, v3, :cond_0

    .line 13
    move v3, v4

    .line 14
    :goto_0
    if-ge v3, v1, :cond_0

    .line 16
    aget v5, p0, v3

    .line 18
    int-to-float v5, v5

    .line 19
    int-to-float v6, v0

    .line 20
    div-float/2addr v5, v6

    .line 21
    aput v5, v2, v3

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const p0, 0x7f7fffff    # Float.MAX_VALUE

    .line 29
    const/4 v0, -0x1

    .line 30
    move v3, v4

    .line 31
    :goto_1
    sget-object v5, Lcom/google/zxing/pdf417/decoder/i;->a:[[F

    .line 33
    array-length v6, v5

    .line 34
    if-ge v3, v6, :cond_3

    .line 36
    aget-object v5, v5, v3

    .line 38
    const/4 v6, 0x0

    .line 39
    move v7, v4

    .line 40
    :goto_2
    if-ge v7, v1, :cond_1

    .line 42
    aget v8, v5, v7

    .line 44
    aget v9, v2, v7

    .line 46
    sub-float/2addr v8, v9

    .line 47
    mul-float/2addr v8, v8

    .line 48
    add-float/2addr v6, v8

    .line 49
    cmpl-float v8, v6, p0

    .line 51
    if-gez v8, :cond_1

    .line 53
    add-int/lit8 v7, v7, 0x1

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    cmpg-float v5, v6, p0

    .line 58
    if-gez v5, :cond_2

    .line 60
    sget-object p0, Ll7/a;->i:[I

    .line 62
    aget p0, p0, v3

    .line 64
    move v0, p0

    .line 65
    move p0, v6

    .line 66
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    return v0
.end method

.method private static c([I)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/zxing/pdf417/decoder/i;->a([I)I

    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ll7/a;->b(I)I

    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    return p0
.end method

.method static d([I)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/zxing/pdf417/decoder/i;->e([I)[I

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/zxing/pdf417/decoder/i;->c([I)I

    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-static {p0}, Lcom/google/zxing/pdf417/decoder/i;->b([I)I

    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method private static e([I)[I
    .locals 8

    .prologue
    .line 1
    invoke-static {p0}, Lh7/a;->d([I)I

    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    const/16 v1, 0x8

    .line 8
    new-array v1, v1, [I

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    move v4, v3

    .line 13
    :goto_0
    const/16 v5, 0x11

    .line 15
    if-ge v2, v5, :cond_1

    .line 17
    const/high16 v5, 0x42080000    # 34.0f

    .line 19
    div-float v5, v0, v5

    .line 21
    int-to-float v6, v2

    .line 22
    mul-float/2addr v6, v0

    .line 23
    const/high16 v7, 0x41880000    # 17.0f

    .line 25
    div-float/2addr v6, v7

    .line 26
    add-float/2addr v6, v5

    .line 27
    aget v5, p0, v4

    .line 29
    add-int v7, v3, v5

    .line 31
    int-to-float v7, v7

    .line 32
    cmpg-float v6, v7, v6

    .line 34
    if-gtz v6, :cond_0

    .line 36
    add-int/2addr v3, v5

    .line 37
    add-int/lit8 v4, v4, 0x1

    .line 39
    :cond_0
    aget v5, v1, v4

    .line 41
    add-int/lit8 v5, v5, 0x1

    .line 43
    aput v5, v1, v4

    .line 45
    add-int/lit8 v2, v2, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-object v1
.end method
