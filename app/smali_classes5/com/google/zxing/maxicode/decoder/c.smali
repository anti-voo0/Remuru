.class public final Lcom/google/zxing/maxicode/decoder/c;
.super Ljava/lang/Object;
.source "Decoder.java"


# static fields
.field private static final b:I = 0x0

.field private static final c:I = 0x1

.field private static final d:I = 0x2


# instance fields
.field private final a:Lcom/google/zxing/common/reedsolomon/c;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/google/zxing/common/reedsolomon/c;

    .line 6
    sget-object v1, Lcom/google/zxing/common/reedsolomon/a;->o:Lcom/google/zxing/common/reedsolomon/a;

    .line 8
    invoke-direct {v0, v1}, Lcom/google/zxing/common/reedsolomon/c;-><init>(Lcom/google/zxing/common/reedsolomon/a;)V

    .line 11
    iput-object v0, p0, Lcom/google/zxing/maxicode/decoder/c;->a:Lcom/google/zxing/common/reedsolomon/c;

    .line 13
    return-void
.end method

.method private a([BIIII)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/ChecksumException;
        }
    .end annotation

    .prologue
    .line 1
    add-int v0, p3, p4

    .line 3
    if-nez p5, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x2

    .line 8
    :goto_0
    div-int v2, v0, v1

    .line 10
    new-array v2, v2, [I

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_1
    if-ge v4, v0, :cond_3

    .line 16
    if-eqz p5, :cond_1

    .line 18
    rem-int/lit8 v5, v4, 0x2

    .line 20
    add-int/lit8 v6, p5, -0x1

    .line 22
    if-ne v5, v6, :cond_2

    .line 24
    :cond_1
    div-int v5, v4, v1

    .line 26
    add-int v6, v4, p2

    .line 28
    aget-byte v6, p1, v6

    .line 30
    and-int/lit16 v6, v6, 0xff

    .line 32
    aput v6, v2, v5

    .line 34
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_3
    :try_start_0
    iget-object v0, p0, Lcom/google/zxing/maxicode/decoder/c;->a:Lcom/google/zxing/common/reedsolomon/c;

    .line 39
    div-int/2addr p4, v1

    .line 40
    invoke-virtual {v0, v2, p4}, Lcom/google/zxing/common/reedsolomon/c;->a([II)V
    :try_end_0
    .catch Lcom/google/zxing/common/reedsolomon/ReedSolomonException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    :goto_2
    if-ge v3, p3, :cond_6

    .line 45
    if-eqz p5, :cond_4

    .line 47
    rem-int/lit8 p4, v3, 0x2

    .line 49
    add-int/lit8 v0, p5, -0x1

    .line 51
    if-ne p4, v0, :cond_5

    .line 53
    :cond_4
    add-int p4, v3, p2

    .line 55
    div-int v0, v3, v1

    .line 57
    aget v0, v2, v0

    .line 59
    int-to-byte v0, v0

    .line 60
    aput-byte v0, p1, p4

    .line 62
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 64
    goto :goto_2

    .line 65
    :cond_6
    return-void

    .line 66
    :catch_0
    invoke-static {}, Lcom/google/zxing/ChecksumException;->a()Lcom/google/zxing/ChecksumException;

    .line 69
    move-result-object p1

    .line 70
    throw p1
.end method


# virtual methods
.method public b(Lcom/google/zxing/common/b;)Lcom/google/zxing/common/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/ChecksumException;,
            Lcom/google/zxing/FormatException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/zxing/maxicode/decoder/c;->c(Lcom/google/zxing/common/b;Ljava/util/Map;)Lcom/google/zxing/common/e;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public c(Lcom/google/zxing/common/b;Ljava/util/Map;)Lcom/google/zxing/common/e;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/zxing/common/b;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;)",
            "Lcom/google/zxing/common/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/FormatException;,
            Lcom/google/zxing/ChecksumException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p2, Lcom/google/zxing/maxicode/decoder/a;

    .line 3
    invoke-direct {p2, p1}, Lcom/google/zxing/maxicode/decoder/a;-><init>(Lcom/google/zxing/common/b;)V

    .line 6
    invoke-virtual {p2}, Lcom/google/zxing/maxicode/decoder/a;->a()[B

    .line 9
    move-result-object v1

    .line 10
    const/16 v4, 0xa

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/16 v3, 0xa

    .line 16
    move-object v0, p0

    .line 17
    invoke-direct/range {v0 .. v5}, Lcom/google/zxing/maxicode/decoder/c;->a([BIIII)V

    .line 20
    const/4 p1, 0x0

    .line 21
    aget-byte p2, v1, p1

    .line 23
    and-int/lit8 p2, p2, 0xf

    .line 25
    const/4 v0, 0x2

    .line 26
    if-eq p2, v0, :cond_1

    .line 28
    const/4 v0, 0x3

    .line 29
    if-eq p2, v0, :cond_1

    .line 31
    const/4 v0, 0x4

    .line 32
    if-eq p2, v0, :cond_1

    .line 34
    const/4 v0, 0x5

    .line 35
    if-ne p2, v0, :cond_0

    .line 37
    const/16 v4, 0x38

    .line 39
    const/4 v5, 0x1

    .line 40
    const/16 v2, 0x14

    .line 42
    const/16 v3, 0x44

    .line 44
    move-object v0, p0

    .line 45
    invoke-direct/range {v0 .. v5}, Lcom/google/zxing/maxicode/decoder/c;->a([BIIII)V

    .line 48
    const/4 v5, 0x2

    .line 49
    invoke-direct/range {v0 .. v5}, Lcom/google/zxing/maxicode/decoder/c;->a([BIIII)V

    .line 52
    const/16 v0, 0x4e

    .line 54
    new-array v0, v0, [B

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-static {}, Lcom/google/zxing/FormatException;->a()Lcom/google/zxing/FormatException;

    .line 60
    move-result-object p1

    .line 61
    throw p1

    .line 62
    :cond_1
    const/16 v4, 0x28

    .line 64
    const/4 v5, 0x1

    .line 65
    const/16 v2, 0x14

    .line 67
    const/16 v3, 0x54

    .line 69
    move-object v0, p0

    .line 70
    invoke-direct/range {v0 .. v5}, Lcom/google/zxing/maxicode/decoder/c;->a([BIIII)V

    .line 73
    const/4 v5, 0x2

    .line 74
    invoke-direct/range {v0 .. v5}, Lcom/google/zxing/maxicode/decoder/c;->a([BIIII)V

    .line 77
    const/16 v0, 0x5e

    .line 79
    new-array v0, v0, [B

    .line 81
    :goto_0
    const/16 v2, 0xa

    .line 83
    invoke-static {v1, p1, v0, p1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 86
    array-length p1, v0

    .line 87
    sub-int/2addr p1, v2

    .line 88
    const/16 v3, 0x14

    .line 90
    invoke-static {v1, v3, v0, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 93
    invoke-static {v0, p2}, Lcom/google/zxing/maxicode/decoder/b;->a([BI)Lcom/google/zxing/common/e;

    .line 96
    move-result-object p1

    .line 97
    return-object p1
.end method
