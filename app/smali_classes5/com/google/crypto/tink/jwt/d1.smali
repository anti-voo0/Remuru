.class public final Lcom/google/crypto/tink/jwt/d1;
.super Ljava/lang/Object;
.source "JwtRsaSsaPkcs1SignKeyManager.java"


# static fields
.field private static final a:Lcom/google/crypto/tink/r1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/r1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private static final b:Lcom/google/crypto/tink/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/z0<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field private static final c:Lcom/google/crypto/tink/internal/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/k0<",
            "Lcom/google/crypto/tink/jwt/s0;",
            "Lcom/google/crypto/tink/jwt/l0;",
            ">;"
        }
    .end annotation
.end field

.field private static final d:Lcom/google/crypto/tink/internal/y$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/y$a<",
            "Lcom/google/crypto/tink/jwt/r0;",
            ">;"
        }
    .end annotation
.end field

.field private static final e:Lcom/google/crypto/tink/config/internal/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/x4;->Fa()Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey"

    .line 7
    const-class v2, Ljava/lang/Void;

    .line 9
    invoke-static {v1, v2, v0}, Lcom/google/crypto/tink/internal/r;->k(Ljava/lang/String;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/f3;)Lcom/google/crypto/tink/r1;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/google/crypto/tink/jwt/d1;->a:Lcom/google/crypto/tink/r1;

    .line 15
    invoke-static {}, Lcom/google/crypto/tink/jwt/f1;->b()Ljava/lang/String;

    .line 18
    sget-object v0, Lcom/google/crypto/tink/proto/j5$c;->ASYMMETRIC_PUBLIC:Lcom/google/crypto/tink/proto/j5$c;

    .line 20
    invoke-static {}, Lcom/google/crypto/tink/proto/z4;->xa()Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 23
    move-result-object v1

    .line 24
    const-string v3, "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey"

    .line 26
    invoke-static {v3, v2, v0, v1}, Lcom/google/crypto/tink/internal/r;->j(Ljava/lang/String;Ljava/lang/Class;Lcom/google/crypto/tink/proto/j5$c;Lcom/google/crypto/tink/shaded/protobuf/f3;)Lcom/google/crypto/tink/z0;

    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/google/crypto/tink/jwt/d1;->b:Lcom/google/crypto/tink/z0;

    .line 32
    new-instance v0, Lcom/google/crypto/tink/jwt/b1;

    .line 34
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 37
    const-class v1, Lcom/google/crypto/tink/jwt/s0;

    .line 39
    const-class v2, Lcom/google/crypto/tink/jwt/l0;

    .line 41
    invoke-static {v0, v1, v2}, Lcom/google/crypto/tink/internal/k0;->b(Lcom/google/crypto/tink/internal/k0$b;Ljava/lang/Class;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/k0;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/google/crypto/tink/jwt/d1;->c:Lcom/google/crypto/tink/internal/k0;

    .line 47
    new-instance v0, Lcom/google/crypto/tink/jwt/c1;

    .line 49
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 52
    sput-object v0, Lcom/google/crypto/tink/jwt/d1;->d:Lcom/google/crypto/tink/internal/y$a;

    .line 54
    sget-object v0, Lcom/google/crypto/tink/config/internal/c$b;->ALGORITHM_REQUIRES_BORINGCRYPTO:Lcom/google/crypto/tink/config/internal/c$b;

    .line 56
    sput-object v0, Lcom/google/crypto/tink/jwt/d1;->e:Lcom/google/crypto/tink/config/internal/c$b;

    .line 58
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

.method public static synthetic a(Lcom/google/crypto/tink/jwt/r0;Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/s0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/jwt/d1;->c(Lcom/google/crypto/tink/jwt/r0;Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/s0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static b(Lcom/google/crypto/tink/jwt/s0;)Lcom/google/crypto/tink/jwt/l0;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "privateKey"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/jwt/d1;->g(Lcom/google/crypto/tink/jwt/s0;)Lcom/google/crypto/tink/signature/p0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/crypto/tink/subtle/i0;->b(Lcom/google/crypto/tink/signature/p0;)Lcom/google/crypto/tink/s1;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->j()Lcom/google/crypto/tink/jwt/r0;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0;->d()Lcom/google/crypto/tink/jwt/r0$b;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$b;->a()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/google/crypto/tink/jwt/d1$a;

    .line 23
    invoke-direct {v2, v1, p0, v0}, Lcom/google/crypto/tink/jwt/d1$a;-><init>(Ljava/lang/String;Lcom/google/crypto/tink/jwt/s0;Lcom/google/crypto/tink/s1;)V

    .line 26
    return-object v2
.end method

.method private static c(Lcom/google/crypto/tink/jwt/r0;Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/s0;
    .locals 6
    .param p1    # Ljava/lang/Integer;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation build Lcom/google/crypto/tink/a;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "parameters",
            "idRequirement"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/subtle/u;->g:Lcom/google/crypto/tink/subtle/u;

    .line 3
    const-string v1, "RSA"

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/security/KeyPairGenerator;

    .line 11
    new-instance v1, Ljava/security/spec/RSAKeyGenParameterSpec;

    .line 13
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/r0;->f()I

    .line 16
    move-result v2

    .line 17
    new-instance v3, Ljava/math/BigInteger;

    .line 19
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/r0;->g()Ljava/math/BigInteger;

    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4}, Ljava/math/BigInteger;->toByteArray()[B

    .line 26
    move-result-object v4

    .line 27
    const/4 v5, 0x1

    .line 28
    invoke-direct {v3, v5, v4}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 31
    invoke-direct {v1, v2, v3}, Ljava/security/spec/RSAKeyGenParameterSpec;-><init>(ILjava/math/BigInteger;)V

    .line 34
    invoke-virtual {v0, v1}, Ljava/security/KeyPairGenerator;->initialize(Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 37
    invoke-virtual {v0}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/security/interfaces/RSAPublicKey;

    .line 47
    invoke-virtual {v0}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/security/interfaces/RSAPrivateCrtKey;

    .line 53
    invoke-static {}, Lcom/google/crypto/tink/jwt/a1;->f()Lcom/google/crypto/tink/jwt/a1$b;

    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2, p0}, Lcom/google/crypto/tink/jwt/a1$b;->f(Lcom/google/crypto/tink/jwt/r0;)Lcom/google/crypto/tink/jwt/a1$b;

    .line 60
    invoke-interface {v1}, Ljava/security/interfaces/RSAKey;->getModulus()Ljava/math/BigInteger;

    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {v2, p0}, Lcom/google/crypto/tink/jwt/a1$b;->e(Ljava/math/BigInteger;)Lcom/google/crypto/tink/jwt/a1$b;

    .line 67
    if-eqz p1, :cond_0

    .line 69
    invoke-virtual {v2, p1}, Lcom/google/crypto/tink/jwt/a1$b;->d(Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/a1$b;

    .line 72
    :cond_0
    invoke-virtual {v2}, Lcom/google/crypto/tink/jwt/a1$b;->a()Lcom/google/crypto/tink/jwt/a1;

    .line 75
    move-result-object p0

    .line 76
    invoke-static {}, Lcom/google/crypto/tink/jwt/s0;->g()Lcom/google/crypto/tink/jwt/s0$b;

    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/jwt/s0$b;->f(Lcom/google/crypto/tink/jwt/a1;)Lcom/google/crypto/tink/jwt/s0$b;

    .line 83
    invoke-interface {v0}, Ljava/security/interfaces/RSAPrivateCrtKey;->getPrimeP()Ljava/math/BigInteger;

    .line 86
    move-result-object p0

    .line 87
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 90
    move-result-object v1

    .line 91
    invoke-static {p0, v1}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 94
    move-result-object p0

    .line 95
    invoke-interface {v0}, Ljava/security/interfaces/RSAPrivateCrtKey;->getPrimeQ()Ljava/math/BigInteger;

    .line 98
    move-result-object v1

    .line 99
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 102
    move-result-object v2

    .line 103
    invoke-static {v1, v2}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {p1, p0, v1}, Lcom/google/crypto/tink/jwt/s0$b;->d(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/jwt/s0$b;

    .line 110
    invoke-interface {v0}, Ljava/security/interfaces/RSAPrivateKey;->getPrivateExponent()Ljava/math/BigInteger;

    .line 113
    move-result-object p0

    .line 114
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 117
    move-result-object v1

    .line 118
    invoke-static {p0, v1}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/jwt/s0$b;->e(Lx5/b;)Lcom/google/crypto/tink/jwt/s0$b;

    .line 125
    invoke-interface {v0}, Ljava/security/interfaces/RSAPrivateCrtKey;->getPrimeExponentP()Ljava/math/BigInteger;

    .line 128
    move-result-object p0

    .line 129
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 132
    move-result-object v1

    .line 133
    invoke-static {p0, v1}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 136
    move-result-object p0

    .line 137
    invoke-interface {v0}, Ljava/security/interfaces/RSAPrivateCrtKey;->getPrimeExponentQ()Ljava/math/BigInteger;

    .line 140
    move-result-object v1

    .line 141
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 144
    move-result-object v2

    .line 145
    invoke-static {v1, v2}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {p1, p0, v1}, Lcom/google/crypto/tink/jwt/s0$b;->c(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/jwt/s0$b;

    .line 152
    invoke-interface {v0}, Ljava/security/interfaces/RSAPrivateCrtKey;->getCrtCoefficient()Ljava/math/BigInteger;

    .line 155
    move-result-object p0

    .line 156
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 159
    move-result-object v0

    .line 160
    invoke-static {p0, v0}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/jwt/s0$b;->b(Lx5/b;)Lcom/google/crypto/tink/jwt/s0$b;

    .line 167
    invoke-virtual {p1}, Lcom/google/crypto/tink/jwt/s0$b;->a()Lcom/google/crypto/tink/jwt/s0;

    .line 170
    move-result-object p0

    .line 171
    return-object p0
.end method

.method static d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey"

    .line 3
    return-object v0
.end method

.method private static e()Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/google/crypto/tink/o1;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 9
    move-result-object v1

    .line 10
    const/16 v2, 0x800

    .line 12
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 15
    sget-object v3, Lcom/google/crypto/tink/jwt/r0;->e:Ljava/math/BigInteger;

    .line 17
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 20
    move-result-object v4

    .line 21
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 23
    sget-object v4, Lcom/google/crypto/tink/jwt/r0$b;->b:Lcom/google/crypto/tink/jwt/r0$b;

    .line 25
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 28
    move-result-object v5

    .line 29
    iput-object v5, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 31
    sget-object v5, Lcom/google/crypto/tink/jwt/r0$d;->c:Lcom/google/crypto/tink/jwt/r0$d;

    .line 33
    invoke-static {v5}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 36
    move-result-object v6

    .line 37
    iput-object v6, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 39
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 42
    move-result-object v1

    .line 43
    const-string v6, "JWT_RS256_2048_F4_RAW"

    .line 45
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 55
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 58
    move-result-object v2

    .line 59
    iput-object v2, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 61
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 64
    move-result-object v2

    .line 65
    iput-object v2, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 67
    sget-object v2, Lcom/google/crypto/tink/jwt/r0$d;->b:Lcom/google/crypto/tink/jwt/r0$d;

    .line 69
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 72
    move-result-object v6

    .line 73
    iput-object v6, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 75
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 78
    move-result-object v1

    .line 79
    const-string v6, "JWT_RS256_2048_F4"

    .line 81
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 87
    move-result-object v1

    .line 88
    const/16 v6, 0xc00

    .line 90
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 93
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 96
    move-result-object v7

    .line 97
    iput-object v7, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 99
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 102
    move-result-object v7

    .line 103
    iput-object v7, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 105
    invoke-static {v5}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 108
    move-result-object v7

    .line 109
    iput-object v7, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 111
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 114
    move-result-object v1

    .line 115
    const-string v7, "JWT_RS256_3072_F4_RAW"

    .line 117
    invoke-virtual {v0, v7, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 127
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 130
    move-result-object v7

    .line 131
    iput-object v7, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 133
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 136
    move-result-object v4

    .line 137
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 139
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 142
    move-result-object v4

    .line 143
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 145
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 148
    move-result-object v1

    .line 149
    const-string v4, "JWT_RS256_3072_F4"

    .line 151
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 161
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 164
    move-result-object v4

    .line 165
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 167
    sget-object v4, Lcom/google/crypto/tink/jwt/r0$b;->c:Lcom/google/crypto/tink/jwt/r0$b;

    .line 169
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 172
    move-result-object v7

    .line 173
    iput-object v7, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 175
    invoke-static {v5}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 178
    move-result-object v7

    .line 179
    iput-object v7, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 181
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 184
    move-result-object v1

    .line 185
    const-string v7, "JWT_RS384_3072_F4_RAW"

    .line 187
    invoke-virtual {v0, v7, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 197
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 200
    move-result-object v6

    .line 201
    iput-object v6, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 203
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 206
    move-result-object v4

    .line 207
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 209
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 212
    move-result-object v4

    .line 213
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 215
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 218
    move-result-object v1

    .line 219
    const-string v4, "JWT_RS384_3072_F4"

    .line 221
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 227
    move-result-object v1

    .line 228
    const/16 v4, 0x1000

    .line 230
    invoke-virtual {v1, v4}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 233
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 236
    move-result-object v6

    .line 237
    iput-object v6, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 239
    sget-object v6, Lcom/google/crypto/tink/jwt/r0$b;->d:Lcom/google/crypto/tink/jwt/r0$b;

    .line 241
    invoke-static {v6}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 244
    move-result-object v7

    .line 245
    iput-object v7, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 247
    invoke-static {v5}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 250
    move-result-object v5

    .line 251
    iput-object v5, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 253
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 256
    move-result-object v1

    .line 257
    const-string v5, "JWT_RS512_4096_F4_RAW"

    .line 259
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    invoke-static {}, Lcom/google/crypto/tink/jwt/r0;->c()Lcom/google/crypto/tink/jwt/r0$c;

    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {v1, v4}, Lcom/google/crypto/tink/jwt/r0$c;->d(I)Lcom/google/crypto/tink/jwt/r0$c;

    .line 269
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 272
    move-result-object v3

    .line 273
    iput-object v3, v1, Lcom/google/crypto/tink/jwt/r0$c;->b:Ljava/util/Optional;

    .line 275
    invoke-static {v6}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 278
    move-result-object v3

    .line 279
    iput-object v3, v1, Lcom/google/crypto/tink/jwt/r0$c;->d:Ljava/util/Optional;

    .line 281
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 284
    move-result-object v2

    .line 285
    iput-object v2, v1, Lcom/google/crypto/tink/jwt/r0$c;->c:Ljava/util/Optional;

    .line 287
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/r0$c;->a()Lcom/google/crypto/tink/jwt/r0;

    .line 290
    move-result-object v1

    .line 291
    const-string v2, "JWT_RS512_4096_F4"

    .line 293
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 299
    move-result-object v0

    .line 300
    return-object v0
.end method

.method public static f(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "newKeyAllowed"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/jwt/d1;->e:Lcom/google/crypto/tink/config/internal/c$b;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/config/internal/c$b;->a()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-static {}, Lcom/google/crypto/tink/jwt/z0;->q()V

    .line 12
    invoke-static {}, Lcom/google/crypto/tink/internal/c0;->c()Lcom/google/crypto/tink/internal/c0;

    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lcom/google/crypto/tink/jwt/f1;->a:Lcom/google/crypto/tink/internal/k0;

    .line 18
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/c0;->d(Lcom/google/crypto/tink/internal/k0;)V

    .line 21
    invoke-static {}, Lcom/google/crypto/tink/internal/c0;->c()Lcom/google/crypto/tink/internal/c0;

    .line 24
    move-result-object v1

    .line 25
    sget-object v2, Lcom/google/crypto/tink/jwt/d1;->c:Lcom/google/crypto/tink/internal/k0;

    .line 27
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/c0;->d(Lcom/google/crypto/tink/internal/k0;)V

    .line 30
    invoke-static {}, Lcom/google/crypto/tink/internal/b0;->c()Lcom/google/crypto/tink/internal/b0;

    .line 33
    move-result-object v1

    .line 34
    invoke-static {}, Lcom/google/crypto/tink/jwt/d1;->e()Ljava/util/Map;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/b0;->e(Ljava/util/Map;)V

    .line 41
    invoke-static {}, Lcom/google/crypto/tink/internal/y;->f()Lcom/google/crypto/tink/internal/y;

    .line 44
    move-result-object v1

    .line 45
    sget-object v2, Lcom/google/crypto/tink/jwt/d1;->d:Lcom/google/crypto/tink/internal/y$a;

    .line 47
    const-class v3, Lcom/google/crypto/tink/jwt/r0;

    .line 49
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/y;->b(Lcom/google/crypto/tink/internal/y$a;Ljava/lang/Class;)V

    .line 52
    invoke-static {}, Lcom/google/crypto/tink/internal/l;->d()Lcom/google/crypto/tink/internal/l;

    .line 55
    move-result-object v1

    .line 56
    sget-object v2, Lcom/google/crypto/tink/jwt/d1;->a:Lcom/google/crypto/tink/r1;

    .line 58
    invoke-virtual {v1, v2, v0, p0}, Lcom/google/crypto/tink/internal/l;->i(Lcom/google/crypto/tink/z0;Lcom/google/crypto/tink/config/internal/c$b;Z)V

    .line 61
    invoke-static {}, Lcom/google/crypto/tink/internal/l;->d()Lcom/google/crypto/tink/internal/l;

    .line 64
    move-result-object p0

    .line 65
    sget-object v1, Lcom/google/crypto/tink/jwt/d1;->b:Lcom/google/crypto/tink/z0;

    .line 67
    const/4 v2, 0x0

    .line 68
    invoke-virtual {p0, v1, v0, v2}, Lcom/google/crypto/tink/internal/l;->i(Lcom/google/crypto/tink/z0;Lcom/google/crypto/tink/config/internal/c$b;Z)V

    .line 71
    return-void

    .line 72
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 74
    const-string v0, "Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available."

    .line 76
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 79
    throw p0
.end method

.method static g(Lcom/google/crypto/tink/jwt/s0;)Lcom/google/crypto/tink/signature/p0;
    .locals 3
    .annotation build Lcom/google/crypto/tink/a;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "privateKey"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->p()Lcom/google/crypto/tink/jwt/a1;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/crypto/tink/jwt/f1;->d(Lcom/google/crypto/tink/jwt/a1;)Lcom/google/crypto/tink/signature/q0;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/google/crypto/tink/signature/p0;->g()Lcom/google/crypto/tink/signature/p0$b;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/signature/p0$b;->f(Lcom/google/crypto/tink/signature/q0;)Lcom/google/crypto/tink/signature/p0$b;

    .line 16
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->m()Lx5/b;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->n()Lx5/b;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v0, v2}, Lcom/google/crypto/tink/signature/p0$b;->d(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;

    .line 27
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->o()Lx5/b;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/signature/p0$b;->e(Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;

    .line 34
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->k()Lx5/b;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->l()Lx5/b;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v0, v2}, Lcom/google/crypto/tink/signature/p0$b;->c(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;

    .line 45
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/s0;->i()Lx5/b;

    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/signature/p0$b;->b(Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;

    .line 52
    invoke-virtual {v1}, Lcom/google/crypto/tink/signature/p0$b;->a()Lcom/google/crypto/tink/signature/p0;

    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method
