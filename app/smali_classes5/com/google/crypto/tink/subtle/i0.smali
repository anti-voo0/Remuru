.class public final Lcom/google/crypto/tink/subtle/i0;
.super Ljava/lang/Object;
.source "RsaSsaPkcs1SignJce.java"

# interfaces
.implements Lcom/google/crypto/tink/s1;


# annotations
.annotation runtime Ly5/j;
.end annotation


# static fields
.field public static final f:Lcom/google/crypto/tink/config/internal/c$b;

.field private static final g:[B

.field private static final h:[B

.field private static final i:[B


# instance fields
.field private final a:Ljava/security/interfaces/RSAPrivateCrtKey;

.field private final b:Ljava/security/interfaces/RSAPublicKey;

.field private final c:Ljava/lang/String;

.field private final d:[B

.field private final e:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/config/internal/c$b;->ALGORITHM_REQUIRES_BORINGCRYPTO:Lcom/google/crypto/tink/config/internal/c$b;

    .line 3
    sput-object v0, Lcom/google/crypto/tink/subtle/i0;->f:Lcom/google/crypto/tink/config/internal/c$b;

    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v1, v0, [B

    .line 8
    sput-object v1, Lcom/google/crypto/tink/subtle/i0;->g:[B

    .line 10
    const/4 v1, 0x1

    .line 11
    new-array v1, v1, [B

    .line 13
    aput-byte v0, v1, v0

    .line 15
    sput-object v1, Lcom/google/crypto/tink/subtle/i0;->h:[B

    .line 17
    const/4 v0, 0x3

    .line 18
    new-array v0, v0, [B

    .line 20
    fill-array-data v0, :array_0

    .line 23
    sput-object v0, Lcom/google/crypto/tink/subtle/i0;->i:[B

    .line 25
    return-void

    .line 20
    nop

    :array_0
    .array-data 1
        0x1t
        0x2t
        0x3t
    .end array-data
.end method

.method public constructor <init>(Ljava/security/interfaces/RSAPrivateCrtKey;Lcom/google/crypto/tink/subtle/w$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x0
        }
        names = {
            "priv",
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 14
    sget-object v0, Lcom/google/crypto/tink/subtle/i0;->g:[B

    invoke-direct {p0, p1, p2, v0, v0}, Lcom/google/crypto/tink/subtle/i0;-><init>(Ljava/security/interfaces/RSAPrivateCrtKey;Lcom/google/crypto/tink/subtle/w$a;[B[B)V

    return-void
.end method

.method private constructor <init>(Ljava/security/interfaces/RSAPrivateCrtKey;Lcom/google/crypto/tink/subtle/w$a;[B[B)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x0,
            0x0,
            0x0
        }
        names = {
            "priv",
            "hash",
            "outputPrefix",
            "messageSuffix"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/google/crypto/tink/subtle/i0;->f:Lcom/google/crypto/tink/config/internal/c$b;

    invoke-virtual {v0}, Lcom/google/crypto/tink/config/internal/c$b;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {p2}, Lcom/google/crypto/tink/subtle/v0;->h(Lcom/google/crypto/tink/subtle/w$a;)V

    .line 4
    invoke-interface {p1}, Ljava/security/interfaces/RSAKey;->getModulus()Ljava/math/BigInteger;

    move-result-object v0

    invoke-virtual {v0}, Ljava/math/BigInteger;->bitLength()I

    move-result v0

    invoke-static {v0}, Lcom/google/crypto/tink/subtle/v0;->f(I)V

    .line 5
    invoke-interface {p1}, Ljava/security/interfaces/RSAPrivateCrtKey;->getPublicExponent()Ljava/math/BigInteger;

    move-result-object v0

    invoke-static {v0}, Lcom/google/crypto/tink/subtle/v0;->g(Ljava/math/BigInteger;)V

    .line 6
    iput-object p1, p0, Lcom/google/crypto/tink/subtle/i0;->a:Ljava/security/interfaces/RSAPrivateCrtKey;

    .line 7
    invoke-static {p2}, Lcom/google/crypto/tink/subtle/u0;->i(Lcom/google/crypto/tink/subtle/w$a;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/google/crypto/tink/subtle/i0;->c:Ljava/lang/String;

    .line 8
    sget-object p2, Lcom/google/crypto/tink/subtle/u;->h:Lcom/google/crypto/tink/subtle/u;

    const-string v0, "RSA"

    invoke-virtual {p2, v0}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/security/KeyFactory;

    .line 9
    new-instance v0, Ljava/security/spec/RSAPublicKeySpec;

    .line 10
    invoke-interface {p1}, Ljava/security/interfaces/RSAKey;->getModulus()Ljava/math/BigInteger;

    move-result-object v1

    invoke-interface {p1}, Ljava/security/interfaces/RSAPrivateCrtKey;->getPublicExponent()Ljava/math/BigInteger;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Ljava/security/spec/RSAPublicKeySpec;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;)V

    invoke-virtual {p2, v0}, Ljava/security/KeyFactory;->generatePublic(Ljava/security/spec/KeySpec;)Ljava/security/PublicKey;

    move-result-object p1

    check-cast p1, Ljava/security/interfaces/RSAPublicKey;

    iput-object p1, p0, Lcom/google/crypto/tink/subtle/i0;->b:Ljava/security/interfaces/RSAPublicKey;

    .line 11
    iput-object p3, p0, Lcom/google/crypto/tink/subtle/i0;->d:[B

    .line 12
    iput-object p4, p0, Lcom/google/crypto/tink/subtle/i0;->e:[B

    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string p2, "Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available."

    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static b(Lcom/google/crypto/tink/signature/p0;)Lcom/google/crypto/tink/s1;
    .locals 11
    .annotation build Lcom/google/crypto/tink/a;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/subtle/u;->h:Lcom/google/crypto/tink/subtle/u;

    .line 3
    const-string v1, "RSA"

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/security/KeyFactory;

    .line 11
    new-instance v1, Ljava/security/spec/RSAPrivateCrtKeySpec;

    .line 13
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->p()Lcom/google/crypto/tink/signature/q0;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lcom/google/crypto/tink/signature/q0;->g()Ljava/math/BigInteger;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->j()Lcom/google/crypto/tink/signature/o0;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Lcom/google/crypto/tink/signature/o0;->e()Ljava/math/BigInteger;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->o()Lx5/b;

    .line 32
    move-result-object v4

    .line 33
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v4, v5}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->m()Lx5/b;

    .line 44
    move-result-object v5

    .line 45
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {v5, v6}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->n()Lx5/b;

    .line 56
    move-result-object v6

    .line 57
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 60
    move-result-object v7

    .line 61
    invoke-virtual {v6, v7}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->k()Lx5/b;

    .line 68
    move-result-object v7

    .line 69
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 72
    move-result-object v8

    .line 73
    invoke-virtual {v7, v8}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 76
    move-result-object v7

    .line 77
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->l()Lx5/b;

    .line 80
    move-result-object v8

    .line 81
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 84
    move-result-object v9

    .line 85
    invoke-virtual {v8, v9}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->i()Lx5/b;

    .line 92
    move-result-object v9

    .line 93
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 96
    move-result-object v10

    .line 97
    invoke-virtual {v9, v10}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 100
    move-result-object v9

    .line 101
    invoke-direct/range {v1 .. v9}, Ljava/security/spec/RSAPrivateCrtKeySpec;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;)V

    .line 104
    invoke-virtual {v0, v1}, Ljava/security/KeyFactory;->generatePrivate(Ljava/security/spec/KeySpec;)Ljava/security/PrivateKey;

    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Ljava/security/interfaces/RSAPrivateCrtKey;

    .line 110
    new-instance v1, Lcom/google/crypto/tink/subtle/i0;

    .line 112
    sget-object v2, Lcom/google/crypto/tink/subtle/j0;->e:Lcom/google/crypto/tink/internal/h;

    .line 114
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->j()Lcom/google/crypto/tink/signature/o0;

    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v3}, Lcom/google/crypto/tink/signature/o0;->c()Lcom/google/crypto/tink/signature/o0$c;

    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v2, v3}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Lcom/google/crypto/tink/subtle/w$a;

    .line 128
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/n1;->d()Lx5/a;

    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v3}, Lx5/a;->d()[B

    .line 135
    move-result-object v3

    .line 136
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->j()Lcom/google/crypto/tink/signature/o0;

    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v4}, Lcom/google/crypto/tink/signature/o0;->f()Lcom/google/crypto/tink/signature/o0$d;

    .line 143
    move-result-object v4

    .line 144
    sget-object v5, Lcom/google/crypto/tink/signature/o0$d;->d:Lcom/google/crypto/tink/signature/o0$d;

    .line 146
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 149
    move-result v4

    .line 150
    if-eqz v4, :cond_0

    .line 152
    sget-object v4, Lcom/google/crypto/tink/subtle/i0;->h:[B

    .line 154
    goto :goto_0

    .line 155
    :cond_0
    sget-object v4, Lcom/google/crypto/tink/subtle/i0;->g:[B

    .line 157
    :goto_0
    invoke-direct {v1, v0, v2, v3, v4}, Lcom/google/crypto/tink/subtle/i0;-><init>(Ljava/security/interfaces/RSAPrivateCrtKey;Lcom/google/crypto/tink/subtle/w$a;[B[B)V

    .line 160
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/p0;->p()Lcom/google/crypto/tink/signature/q0;

    .line 163
    move-result-object p0

    .line 164
    invoke-static {p0}, Lcom/google/crypto/tink/subtle/j0;->c(Lcom/google/crypto/tink/signature/q0;)Lcom/google/crypto/tink/t1;

    .line 167
    move-result-object p0

    .line 168
    :try_start_0
    sget-object v0, Lcom/google/crypto/tink/subtle/i0;->i:[B

    .line 170
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/subtle/i0;->a([B)[B

    .line 173
    move-result-object v2

    .line 174
    invoke-interface {p0, v2, v0}, Lcom/google/crypto/tink/t1;->a([B[B)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 177
    return-object v1

    .line 178
    :catch_0
    move-exception v0

    .line 179
    move-object p0, v0

    .line 180
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 182
    const-string v1, "RsaSsaPkcs1 signing with private key followed by verifying with public key failed. The key may be corrupted."

    .line 184
    invoke-direct {v0, v1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 187
    throw v0
.end method

.method private c([B)[B
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "data"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/subtle/u;->d:Lcom/google/crypto/tink/subtle/u;

    .line 3
    iget-object v1, p0, Lcom/google/crypto/tink/subtle/i0;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/security/Signature;

    .line 11
    iget-object v2, p0, Lcom/google/crypto/tink/subtle/i0;->a:Ljava/security/interfaces/RSAPrivateCrtKey;

    .line 13
    invoke-virtual {v1, v2}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    .line 16
    invoke-virtual {v1, p1}, Ljava/security/Signature;->update([B)V

    .line 19
    iget-object v2, p0, Lcom/google/crypto/tink/subtle/i0;->e:[B

    .line 21
    array-length v3, v2

    .line 22
    if-lez v3, :cond_0

    .line 24
    invoke-virtual {v1, v2}, Ljava/security/Signature;->update([B)V

    .line 27
    :cond_0
    invoke-virtual {v1}, Ljava/security/Signature;->sign()[B

    .line 30
    move-result-object v1

    .line 31
    iget-object v2, p0, Lcom/google/crypto/tink/subtle/i0;->c:Ljava/lang/String;

    .line 33
    invoke-virtual {v0, v2}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/security/Signature;

    .line 39
    iget-object v2, p0, Lcom/google/crypto/tink/subtle/i0;->b:Ljava/security/interfaces/RSAPublicKey;

    .line 41
    invoke-virtual {v0, v2}, Ljava/security/Signature;->initVerify(Ljava/security/PublicKey;)V

    .line 44
    invoke-virtual {v0, p1}, Ljava/security/Signature;->update([B)V

    .line 47
    iget-object p1, p0, Lcom/google/crypto/tink/subtle/i0;->e:[B

    .line 49
    array-length v2, p1

    .line 50
    if-lez v2, :cond_1

    .line 52
    invoke-virtual {v0, p1}, Ljava/security/Signature;->update([B)V

    .line 55
    :cond_1
    invoke-virtual {v0, v1}, Ljava/security/Signature;->verify([B)Z

    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 61
    return-object v1

    .line 62
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 64
    const-string v0, "Security bug: RSA signature computation error"

    .line 66
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    throw p1
.end method


# virtual methods
.method public a([B)[B
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "data"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/subtle/i0;->c([B)[B

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/subtle/i0;->d:[B

    .line 7
    array-length v1, v0

    .line 8
    if-nez v1, :cond_0

    .line 10
    return-object p1

    .line 11
    :cond_0
    filled-new-array {v0, p1}, [[B

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lcom/google/crypto/tink/subtle/h;->d([[B)[B

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
