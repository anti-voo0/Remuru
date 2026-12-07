.class public final Landroidx/media3/datasource/c;
.super Ljava/lang/Object;
.source "AesFlushingCipher.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljavax/crypto/Cipher;

.field private final b:I

.field private final c:[B

.field private final d:[B

.field private e:I


# direct methods
.method public constructor <init>(I[BJJ)V
    .locals 8

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    :try_start_0
    const-string v0, "AES/CTR/NoPadding"

    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/datasource/c;->a:Ljavax/crypto/Cipher;

    .line 4
    invoke-virtual {v0}, Ljavax/crypto/Cipher;->getBlockSize()I

    move-result v2

    iput v2, p0, Landroidx/media3/datasource/c;->b:I

    .line 5
    new-array v3, v2, [B

    iput-object v3, p0, Landroidx/media3/datasource/c;->c:[B

    .line 6
    new-array v3, v2, [B

    iput-object v3, p0, Landroidx/media3/datasource/c;->d:[B

    int-to-long v3, v2

    .line 7
    div-long v3, p5, v3

    int-to-long v5, v2

    .line 8
    rem-long v5, p5, v5

    long-to-int v2, v5

    .line 9
    new-instance v5, Ljavax/crypto/spec/SecretKeySpec;

    .line 10
    invoke-virtual {v0}, Ljavax/crypto/Cipher;->getAlgorithm()Ljava/lang/String;

    move-result-object v6

    const-string v7, "/"

    invoke-static {v6, v7}, Landroidx/media3/common/util/r1;->A2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    aget-object v6, v6, v7

    invoke-direct {v5, p2, v6}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    new-instance v6, Ljavax/crypto/spec/IvParameterSpec;

    .line 11
    invoke-direct {p0, p3, p4, v3, v4}, Landroidx/media3/datasource/c;->b(JJ)[B

    move-result-object v3

    invoke-direct {v6, v3}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    .line 12
    invoke-virtual {v0, p1, v5, v6}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    if-eqz v2, :cond_0

    .line 13
    new-array v0, v2, [B

    const/4 v3, 0x0

    move-object v4, v0

    move v5, v3

    move-object p1, p0

    move-object p2, v0

    move p4, v2

    move p3, v3

    move-object p5, v4

    move p6, v5

    .line 14
    invoke-virtual/range {p1 .. p6}, Landroidx/media3/datasource/c;->d([BII[BI)V
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/InvalidAlgorithmParameterException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    goto :goto_0

    :catch_3
    move-exception v0

    goto :goto_0

    :cond_0
    return-void

    .line 15
    :goto_0
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public constructor <init>(I[BLjava/lang/String;J)V
    .locals 7
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p3}, Landroidx/media3/datasource/c;->a(Ljava/lang/String;)J

    move-result-wide v3

    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move-wide v5, p4

    invoke-direct/range {v0 .. v6}, Landroidx/media3/datasource/c;-><init>(I[BJJ)V

    return-void
.end method

.method private static a(Ljava/lang/String;)J
    .locals 7
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    if-nez p0, :cond_0

    .line 5
    return-wide v0

    .line 6
    :cond_0
    const/4 v2, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 10
    move-result v3

    .line 11
    if-ge v2, v3, :cond_1

    .line 13
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 16
    move-result v3

    .line 17
    int-to-long v3, v3

    .line 18
    xor-long/2addr v0, v3

    .line 19
    const/4 v3, 0x1

    .line 20
    shl-long v3, v0, v3

    .line 22
    const/4 v5, 0x4

    .line 23
    shl-long v5, v0, v5

    .line 25
    add-long/2addr v3, v5

    .line 26
    const/4 v5, 0x5

    .line 27
    shl-long v5, v0, v5

    .line 29
    add-long/2addr v3, v5

    .line 30
    const/4 v5, 0x7

    .line 31
    shl-long v5, v0, v5

    .line 33
    add-long/2addr v3, v5

    .line 34
    const/16 v5, 0x8

    .line 36
    shl-long v5, v0, v5

    .line 38
    add-long/2addr v3, v5

    .line 39
    const/16 v5, 0x28

    .line 41
    shl-long v5, v0, v5

    .line 43
    add-long/2addr v3, v5

    .line 44
    add-long/2addr v0, v3

    .line 45
    add-int/lit8 v2, v2, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-wide v0
.end method

.method private b(JJ)[B
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p3, p4}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private c([BII[BI)I
    .locals 6

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/datasource/c;->a:Ljavax/crypto/Cipher;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, Ljavax/crypto/Cipher;->update([BII[BI)I

    .line 11
    move-result p1
    :try_end_0
    .catch Ljavax/crypto/ShortBufferException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return p1

    .line 13
    :catch_0
    move-exception v0

    .line 14
    move-object p1, v0

    .line 15
    new-instance p2, Ljava/lang/RuntimeException;

    .line 17
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 20
    throw p2
.end method


# virtual methods
.method public d([BII[BI)V
    .locals 10

    .prologue
    .line 1
    move v2, p2

    .line 2
    move v3, p3

    .line 3
    move v5, p5

    .line 4
    :cond_0
    iget v1, p0, Landroidx/media3/datasource/c;->e:I

    .line 6
    if-lez v1, :cond_1

    .line 8
    aget-byte v4, p1, v2

    .line 10
    iget-object v6, p0, Landroidx/media3/datasource/c;->d:[B

    .line 12
    iget v7, p0, Landroidx/media3/datasource/c;->b:I

    .line 14
    sub-int/2addr v7, v1

    .line 15
    aget-byte v6, v6, v7

    .line 17
    xor-int/2addr v4, v6

    .line 18
    int-to-byte v4, v4

    .line 19
    aput-byte v4, p4, v5

    .line 21
    add-int/lit8 v5, v5, 0x1

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 27
    iput v1, p0, Landroidx/media3/datasource/c;->e:I

    .line 29
    add-int/lit8 v3, v3, -0x1

    .line 31
    if-nez v3, :cond_0

    .line 33
    goto :goto_3

    .line 34
    :cond_1
    move-object v0, p0

    .line 35
    move-object v1, p1

    .line 36
    move-object v4, p4

    .line 37
    invoke-direct/range {v0 .. v5}, Landroidx/media3/datasource/c;->c([BII[BI)I

    .line 40
    move-result v1

    .line 41
    if-ne v3, v1, :cond_2

    .line 43
    goto :goto_3

    .line 44
    :cond_2
    sub-int v6, v3, v1

    .line 46
    iget v2, p0, Landroidx/media3/datasource/c;->b:I

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x1

    .line 50
    if-ge v6, v2, :cond_3

    .line 52
    move v2, v8

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    move v2, v7

    .line 55
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->g0(Z)V

    .line 58
    add-int v9, v5, v1

    .line 60
    iget v1, p0, Landroidx/media3/datasource/c;->b:I

    .line 62
    sub-int v3, v1, v6

    .line 64
    iput v3, p0, Landroidx/media3/datasource/c;->e:I

    .line 66
    iget-object v1, p0, Landroidx/media3/datasource/c;->c:[B

    .line 68
    iget-object v4, p0, Landroidx/media3/datasource/c;->d:[B

    .line 70
    const/4 v5, 0x0

    .line 71
    const/4 v2, 0x0

    .line 72
    move-object v0, p0

    .line 73
    invoke-direct/range {v0 .. v5}, Landroidx/media3/datasource/c;->c([BII[BI)I

    .line 76
    move-result v1

    .line 77
    iget v2, p0, Landroidx/media3/datasource/c;->b:I

    .line 79
    if-ne v1, v2, :cond_4

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    move v8, v7

    .line 83
    :goto_1
    invoke-static {v8}, Lcom/google/common/base/j0;->g0(Z)V

    .line 86
    :goto_2
    if-ge v7, v6, :cond_5

    .line 88
    add-int/lit8 v1, v9, 0x1

    .line 90
    iget-object v2, p0, Landroidx/media3/datasource/c;->d:[B

    .line 92
    aget-byte v2, v2, v7

    .line 94
    aput-byte v2, p4, v9

    .line 96
    add-int/lit8 v7, v7, 0x1

    .line 98
    move v9, v1

    .line 99
    goto :goto_2

    .line 100
    :cond_5
    :goto_3
    return-void
.end method

.method public e([BII)V
    .locals 6

    .prologue
    .line 1
    move-object v4, p1

    .line 2
    move v5, p2

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/datasource/c;->d([BII[BI)V

    .line 10
    return-void
.end method
