.class public final Lkotlin/io/encoding/Base64Kt;
.super Ljava/lang/Object;
.source "Base64.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBase64.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,843:1\n13880#2,3:844\n13880#2,3:847\n*S KotlinDebug\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n*L\n785#1:844,3\n801#1:847,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0008\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0008\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007\"\u0014\u0010\u000c\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0007\"\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u000b\u00a8\u0006\u0011"
    }
    d2 = {
        "",
        "symbol",
        "",
        "e",
        "(I)Z",
        "",
        "a",
        "[B",
        "base64EncodeMap",
        "",
        "b",
        "[I",
        "base64DecodeMap",
        "c",
        "base64UrlEncodeMap",
        "d",
        "base64UrlDecodeMap",
        "kotlin-stdlib"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBase64.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,843:1\n13880#2,3:844\n13880#2,3:847\n*S KotlinDebug\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n*L\n785#1:844,3\n801#1:847,3\n*E\n"
    }
.end annotation


# static fields
.field private static final a:[B
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:[B
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:[I
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    new-array v0, v0, [B

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Lkotlin/io/encoding/Base64Kt;->a:[B

    .line 10
    const/16 v1, 0x100

    .line 12
    new-array v2, v1, [I

    .line 14
    const/4 v6, 0x6

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v3, -0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-static/range {v2 .. v7}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    .line 22
    const/16 v3, 0x3d

    .line 24
    const/4 v4, -0x2

    .line 25
    aput v4, v2, v3

    .line 27
    array-length v5, v0

    .line 28
    const/4 v6, 0x0

    .line 29
    move v7, v6

    .line 30
    move v8, v7

    .line 31
    :goto_0
    if-ge v7, v5, :cond_0

    .line 33
    aget-byte v9, v0, v7

    .line 35
    add-int/lit8 v10, v8, 0x1

    .line 37
    aput v8, v2, v9

    .line 39
    add-int/lit8 v7, v7, 0x1

    .line 41
    move v8, v10

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sput-object v2, Lkotlin/io/encoding/Base64Kt;->b:[I

    .line 45
    const/16 v0, 0x40

    .line 47
    new-array v0, v0, [B

    .line 49
    fill-array-data v0, :array_1

    .line 52
    sput-object v0, Lkotlin/io/encoding/Base64Kt;->c:[B

    .line 54
    new-array v7, v1, [I

    .line 56
    const/4 v11, 0x6

    .line 57
    const/4 v12, 0x0

    .line 58
    const/4 v8, -0x1

    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v10, 0x0

    .line 61
    invoke-static/range {v7 .. v12}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    .line 64
    aput v4, v7, v3

    .line 66
    array-length v1, v0

    .line 67
    move v2, v6

    .line 68
    :goto_1
    if-ge v6, v1, :cond_1

    .line 70
    aget-byte v3, v0, v6

    .line 72
    add-int/lit8 v4, v2, 0x1

    .line 74
    aput v2, v7, v3

    .line 76
    add-int/lit8 v6, v6, 0x1

    .line 78
    move v2, v4

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    sput-object v7, Lkotlin/io/encoding/Base64Kt;->d:[I

    .line 82
    return-void

    .line 5
    :array_0
    .array-data 1
        0x41t
        0x42t
        0x43t
        0x44t
        0x45t
        0x46t
        0x47t
        0x48t
        0x49t
        0x4at
        0x4bt
        0x4ct
        0x4dt
        0x4et
        0x4ft
        0x50t
        0x51t
        0x52t
        0x53t
        0x54t
        0x55t
        0x56t
        0x57t
        0x58t
        0x59t
        0x5at
        0x61t
        0x62t
        0x63t
        0x64t
        0x65t
        0x66t
        0x67t
        0x68t
        0x69t
        0x6at
        0x6bt
        0x6ct
        0x6dt
        0x6et
        0x6ft
        0x70t
        0x71t
        0x72t
        0x73t
        0x74t
        0x75t
        0x76t
        0x77t
        0x78t
        0x79t
        0x7at
        0x30t
        0x31t
        0x32t
        0x33t
        0x34t
        0x35t
        0x36t
        0x37t
        0x38t
        0x39t
        0x2bt
        0x2ft
    .end array-data

    .line 49
    :array_1
    .array-data 1
        0x41t
        0x42t
        0x43t
        0x44t
        0x45t
        0x46t
        0x47t
        0x48t
        0x49t
        0x4at
        0x4bt
        0x4ct
        0x4dt
        0x4et
        0x4ft
        0x50t
        0x51t
        0x52t
        0x53t
        0x54t
        0x55t
        0x56t
        0x57t
        0x58t
        0x59t
        0x5at
        0x61t
        0x62t
        0x63t
        0x64t
        0x65t
        0x66t
        0x67t
        0x68t
        0x69t
        0x6at
        0x6bt
        0x6ct
        0x6dt
        0x6et
        0x6ft
        0x70t
        0x71t
        0x72t
        0x73t
        0x74t
        0x75t
        0x76t
        0x77t
        0x78t
        0x79t
        0x7at
        0x30t
        0x31t
        0x32t
        0x33t
        0x34t
        0x35t
        0x36t
        0x37t
        0x38t
        0x39t
        0x2dt
        0x5ft
    .end array-data
.end method

.method public static final synthetic a()[I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/io/encoding/Base64Kt;->b:[I

    .line 3
    return-object v0
.end method

.method public static final synthetic b()[B
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/io/encoding/Base64Kt;->a:[B

    .line 3
    return-object v0
.end method

.method public static final synthetic c()[I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/io/encoding/Base64Kt;->d:[I

    .line 3
    return-object v0
.end method

.method public static final synthetic d()[B
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/io/encoding/Base64Kt;->c:[B

    .line 3
    return-object v0
.end method

.method public static final e(I)Z
    .locals 2
    .annotation build Lkotlin/SinceKotlin;
        version = "1.8"
    .end annotation

    .prologue
    .line 1
    if-ltz p0, :cond_0

    .line 3
    sget-object v0, Lkotlin/io/encoding/Base64Kt;->b:[I

    .line 5
    array-length v1, v0

    .line 6
    if-ge p0, v1, :cond_0

    .line 8
    aget p0, v0, p0

    .line 10
    const/4 v0, -0x1

    .line 11
    if-eq p0, v0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method
