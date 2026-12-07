.class final Lcom/google/android/libraries/places/internal/zzccy;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field private static final zza:[I

.field private static final zzb:[B

.field private static final zzc:Lcom/google/android/libraries/places/internal/zzccy;


# instance fields
.field private final zzd:Lcom/google/android/libraries/places/internal/zzccx;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x100

    .line 3
    new-array v1, v0, [I

    .line 5
    fill-array-data v1, :array_0

    .line 8
    sput-object v1, Lcom/google/android/libraries/places/internal/zzccy;->zza:[I

    .line 10
    new-array v0, v0, [B

    .line 12
    fill-array-data v0, :array_1

    .line 15
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccy;->zzb:[B

    .line 17
    new-instance v0, Lcom/google/android/libraries/places/internal/zzccy;

    .line 19
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzccy;-><init>()V

    .line 22
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccy;->zzc:Lcom/google/android/libraries/places/internal/zzccy;

    .line 24
    return-void

    .line 5
    :array_0
    .array-data 4
        0x1ff8
        0x7fffd8
        0xfffffe2
        0xfffffe3
        0xfffffe4
        0xfffffe5
        0xfffffe6
        0xfffffe7
        0xfffffe8
        0xffffea
        0x3ffffffc    # 1.9999995f
        0xfffffe9
        0xfffffea
        0x3ffffffd    # 1.9999996f
        0xfffffeb
        0xfffffec
        0xfffffed
        0xfffffee
        0xfffffef
        0xffffff0
        0xffffff1
        0xffffff2
        0x3ffffffe    # 1.9999998f
        0xffffff3
        0xffffff4
        0xffffff5
        0xffffff6
        0xffffff7
        0xffffff8
        0xffffff9
        0xffffffa
        0xffffffb
        0x14
        0x3f8
        0x3f9
        0xffa
        0x1ff9
        0x15
        0xf8
        0x7fa
        0x3fa
        0x3fb
        0xf9
        0x7fb
        0xfa
        0x16
        0x17
        0x18
        0x0
        0x1
        0x2
        0x19
        0x1a
        0x1b
        0x1c
        0x1d
        0x1e
        0x1f
        0x5c
        0xfb
        0x7ffc
        0x20
        0xffb
        0x3fc
        0x1ffa
        0x21
        0x5d
        0x5e
        0x5f
        0x60
        0x61
        0x62
        0x63
        0x64
        0x65
        0x66
        0x67
        0x68
        0x69
        0x6a
        0x6b
        0x6c
        0x6d
        0x6e
        0x6f
        0x70
        0x71
        0x72
        0xfc
        0x73
        0xfd
        0x1ffb
        0x7fff0
        0x1ffc
        0x3ffc
        0x22
        0x7ffd
        0x3
        0x23
        0x4
        0x24
        0x5
        0x25
        0x26
        0x27
        0x6
        0x74
        0x75
        0x28
        0x29
        0x2a
        0x7
        0x2b
        0x76
        0x2c
        0x8
        0x9
        0x2d
        0x77
        0x78
        0x79
        0x7a
        0x7b
        0x7ffe
        0x7fc
        0x3ffd
        0x1ffd
        0xffffffc
        0xfffe6
        0x3fffd2
        0xfffe7
        0xfffe8
        0x3fffd3
        0x3fffd4
        0x3fffd5
        0x7fffd9
        0x3fffd6
        0x7fffda
        0x7fffdb
        0x7fffdc
        0x7fffdd
        0x7fffde
        0xffffeb
        0x7fffdf
        0xffffec
        0xffffed
        0x3fffd7
        0x7fffe0
        0xffffee
        0x7fffe1
        0x7fffe2
        0x7fffe3
        0x7fffe4
        0x1fffdc
        0x3fffd8
        0x7fffe5
        0x3fffd9
        0x7fffe6
        0x7fffe7
        0xffffef
        0x3fffda
        0x1fffdd
        0xfffe9
        0x3fffdb
        0x3fffdc
        0x7fffe8
        0x7fffe9
        0x1fffde
        0x7fffea
        0x3fffdd
        0x3fffde
        0xfffff0
        0x1fffdf
        0x3fffdf
        0x7fffeb
        0x7fffec
        0x1fffe0
        0x1fffe1
        0x3fffe0
        0x1fffe2
        0x7fffed
        0x3fffe1
        0x7fffee
        0x7fffef
        0xfffea
        0x3fffe2
        0x3fffe3
        0x3fffe4
        0x7ffff0
        0x3fffe5
        0x3fffe6
        0x7ffff1
        0x3ffffe0
        0x3ffffe1
        0xfffeb
        0x7fff1
        0x3fffe7
        0x7ffff2
        0x3fffe8
        0x1ffffec
        0x3ffffe2
        0x3ffffe3
        0x3ffffe4
        0x7ffffde
        0x7ffffdf
        0x3ffffe5
        0xfffff1
        0x1ffffed
        0x7fff2
        0x1fffe3
        0x3ffffe6
        0x7ffffe0
        0x7ffffe1
        0x3ffffe7
        0x7ffffe2
        0xfffff2
        0x1fffe4
        0x1fffe5
        0x3ffffe8
        0x3ffffe9
        0xffffffd
        0x7ffffe3
        0x7ffffe4
        0x7ffffe5
        0xfffec
        0xfffff3
        0xfffed
        0x1fffe6
        0x3fffe9
        0x1fffe7
        0x1fffe8
        0x7ffff3
        0x3fffea
        0x3fffeb
        0x1ffffee
        0x1ffffef
        0xfffff4
        0xfffff5
        0x3ffffea
        0x7ffff4
        0x3ffffeb
        0x7ffffe6
        0x3ffffec
        0x3ffffed
        0x7ffffe7
        0x7ffffe8
        0x7ffffe9
        0x7ffffea
        0x7ffffeb
        0xffffffe
        0x7ffffec
        0x7ffffed
        0x7ffffee
        0x7ffffef
        0x7fffff0
        0x3ffffee
    .end array-data

    .line 12
    :array_1
    .array-data 1
        0xdt
        0x17t
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x18t
        0x1et
        0x1ct
        0x1ct
        0x1et
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1et
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x1ct
        0x6t
        0xat
        0xat
        0xct
        0xdt
        0x6t
        0x8t
        0xbt
        0xat
        0xat
        0x8t
        0xbt
        0x8t
        0x6t
        0x6t
        0x6t
        0x5t
        0x5t
        0x5t
        0x6t
        0x6t
        0x6t
        0x6t
        0x6t
        0x6t
        0x6t
        0x7t
        0x8t
        0xft
        0x6t
        0xct
        0xat
        0xdt
        0x6t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0x8t
        0x7t
        0x8t
        0xdt
        0x13t
        0xdt
        0xet
        0x6t
        0xft
        0x5t
        0x6t
        0x5t
        0x6t
        0x5t
        0x6t
        0x6t
        0x6t
        0x5t
        0x7t
        0x7t
        0x6t
        0x6t
        0x6t
        0x5t
        0x6t
        0x7t
        0x6t
        0x5t
        0x5t
        0x6t
        0x7t
        0x7t
        0x7t
        0x7t
        0x7t
        0xft
        0xbt
        0xet
        0xdt
        0x1ct
        0x14t
        0x16t
        0x14t
        0x14t
        0x16t
        0x16t
        0x16t
        0x17t
        0x16t
        0x17t
        0x17t
        0x17t
        0x17t
        0x17t
        0x18t
        0x17t
        0x18t
        0x18t
        0x16t
        0x17t
        0x18t
        0x17t
        0x17t
        0x17t
        0x17t
        0x15t
        0x16t
        0x17t
        0x16t
        0x17t
        0x17t
        0x18t
        0x16t
        0x15t
        0x14t
        0x16t
        0x16t
        0x17t
        0x17t
        0x15t
        0x17t
        0x16t
        0x16t
        0x18t
        0x15t
        0x16t
        0x17t
        0x17t
        0x15t
        0x15t
        0x16t
        0x15t
        0x17t
        0x16t
        0x17t
        0x17t
        0x14t
        0x16t
        0x16t
        0x16t
        0x17t
        0x16t
        0x16t
        0x17t
        0x1at
        0x1at
        0x14t
        0x13t
        0x16t
        0x17t
        0x16t
        0x19t
        0x1at
        0x1at
        0x1at
        0x1bt
        0x1bt
        0x1at
        0x18t
        0x19t
        0x13t
        0x15t
        0x1at
        0x1bt
        0x1bt
        0x1at
        0x1bt
        0x18t
        0x15t
        0x15t
        0x1at
        0x1at
        0x1ct
        0x1bt
        0x1bt
        0x1bt
        0x14t
        0x18t
        0x14t
        0x15t
        0x16t
        0x15t
        0x15t
        0x17t
        0x16t
        0x16t
        0x19t
        0x19t
        0x18t
        0x18t
        0x1at
        0x17t
        0x1at
        0x1bt
        0x1at
        0x1at
        0x1bt
        0x1bt
        0x1bt
        0x1bt
        0x1bt
        0x1ct
        0x1bt
        0x1bt
        0x1bt
        0x1bt
        0x1bt
        0x1at
    .end array-data
.end method

.method private constructor <init>()V
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/google/android/libraries/places/internal/zzccx;

    .line 6
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzccx;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzccy;->zzd:Lcom/google/android/libraries/places/internal/zzccx;

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    const/16 v1, 0x100

    .line 14
    if-ge v0, v1, :cond_4

    .line 16
    sget-object v1, Lcom/google/android/libraries/places/internal/zzccy;->zza:[I

    .line 18
    aget v1, v1, v0

    .line 20
    sget-object v2, Lcom/google/android/libraries/places/internal/zzccy;->zzb:[B

    .line 22
    aget-byte v2, v2, v0

    .line 24
    new-instance v3, Lcom/google/android/libraries/places/internal/zzccx;

    .line 26
    invoke-direct {v3, v0, v2}, Lcom/google/android/libraries/places/internal/zzccx;-><init>(II)V

    .line 29
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzccy;->zzd:Lcom/google/android/libraries/places/internal/zzccx;

    .line 31
    :goto_1
    const/16 v5, 0x8

    .line 33
    if-le v2, v5, :cond_2

    .line 35
    add-int/lit8 v2, v2, -0x8

    .line 37
    ushr-int v5, v1, v2

    .line 39
    and-int/lit16 v5, v5, 0xff

    .line 41
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 44
    move-result-object v6

    .line 45
    if-eqz v6, :cond_1

    .line 47
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 50
    move-result-object v6

    .line 51
    aget-object v6, v6, v5

    .line 53
    if-nez v6, :cond_0

    .line 55
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 58
    move-result-object v6

    .line 59
    new-instance v7, Lcom/google/android/libraries/places/internal/zzccx;

    .line 61
    invoke-direct {v7}, Lcom/google/android/libraries/places/internal/zzccx;-><init>()V

    .line 64
    aput-object v7, v6, v5

    .line 66
    :cond_0
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 69
    move-result-object v4

    .line 70
    aget-object v4, v4, v5

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 75
    const-string v1, "invalid dictionary: prefix not unique"

    .line 77
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    throw v0

    .line 81
    :cond_2
    rsub-int/lit8 v2, v2, 0x8

    .line 83
    shl-int/2addr v1, v2

    .line 84
    and-int/lit16 v1, v1, 0xff

    .line 86
    move v5, v1

    .line 87
    :goto_2
    const/4 v6, 0x1

    .line 88
    shl-int/2addr v6, v2

    .line 89
    add-int/2addr v6, v1

    .line 90
    if-ge v5, v6, :cond_3

    .line 92
    invoke-virtual {v4}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 95
    move-result-object v6

    .line 96
    aput-object v3, v6, v5

    .line 98
    add-int/lit8 v5, v5, 0x1

    .line 100
    goto :goto_2

    .line 101
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_4
    return-void
.end method

.method public static zza()Lcom/google/android/libraries/places/internal/zzccy;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzccy;->zzc:Lcom/google/android/libraries/places/internal/zzccy;

    .line 3
    return-object v0
.end method


# virtual methods
.method final zzb([B)[B
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzccy;->zzd:Lcom/google/android/libraries/places/internal/zzccx;

    .line 8
    const/4 v2, 0x0

    .line 9
    move-object v5, v1

    .line 10
    move v3, v2

    .line 11
    move v4, v3

    .line 12
    :goto_0
    array-length v6, p1

    .line 13
    if-ge v2, v6, :cond_2

    .line 15
    aget-byte v6, p1, v2

    .line 17
    and-int/lit16 v6, v6, 0xff

    .line 19
    shl-int/lit8 v3, v3, 0x8

    .line 21
    add-int/lit8 v4, v4, 0x8

    .line 23
    :goto_1
    or-int v7, v3, v6

    .line 25
    const/16 v8, 0x8

    .line 27
    if-lt v4, v8, :cond_1

    .line 29
    add-int/lit8 v8, v4, -0x8

    .line 31
    ushr-int/2addr v7, v8

    .line 32
    and-int/lit16 v7, v7, 0xff

    .line 34
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 37
    move-result-object v5

    .line 38
    aget-object v5, v5, v7

    .line 40
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 43
    move-result-object v7

    .line 44
    if-nez v7, :cond_0

    .line 46
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzccx;->zzb()I

    .line 49
    move-result v7

    .line 50
    invoke-virtual {v0, v7}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 53
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzccx;->zzc()I

    .line 56
    move-result v5

    .line 57
    sub-int/2addr v4, v5

    .line 58
    move-object v5, v1

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    move v4, v8

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 64
    move v3, v7

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    :goto_2
    if-lez v4, :cond_4

    .line 68
    rsub-int/lit8 p1, v4, 0x8

    .line 70
    shl-int p1, v3, p1

    .line 72
    and-int/lit16 p1, p1, 0xff

    .line 74
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 77
    move-result-object v2

    .line 78
    aget-object p1, v2, p1

    .line 80
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzccx;->zza()[Lcom/google/android/libraries/places/internal/zzccx;

    .line 83
    move-result-object v2

    .line 84
    if-nez v2, :cond_4

    .line 86
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzccx;->zzc()I

    .line 89
    move-result v2

    .line 90
    if-le v2, v4, :cond_3

    .line 92
    goto :goto_3

    .line 93
    :cond_3
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzccx;->zzb()I

    .line 96
    move-result v2

    .line 97
    invoke-virtual {v0, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 100
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzccx;->zzc()I

    .line 103
    move-result p1

    .line 104
    sub-int/2addr v4, p1

    .line 105
    move-object v5, v1

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    :goto_3
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 110
    move-result-object p1

    .line 111
    return-object p1
.end method
