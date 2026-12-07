.class public final Lcom/google/crypto/tink/jwt/o;
.super Ljava/lang/Object;
.source "JwtEcdsaSignKeyManager.java"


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
            "Lcom/google/crypto/tink/jwt/d;",
            "Lcom/google/crypto/tink/jwt/l0;",
            ">;"
        }
    .end annotation
.end field

.field private static final d:Lcom/google/crypto/tink/internal/y$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/y$a<",
            "Lcom/google/crypto/tink/jwt/c;",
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
    invoke-static {}, Lcom/google/crypto/tink/proto/j4;->qa()Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey"

    .line 7
    const-class v2, Ljava/lang/Void;

    .line 9
    invoke-static {v1, v2, v0}, Lcom/google/crypto/tink/internal/r;->k(Ljava/lang/String;Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/f3;)Lcom/google/crypto/tink/r1;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/google/crypto/tink/jwt/o;->a:Lcom/google/crypto/tink/r1;

    .line 15
    invoke-static {}, Lcom/google/crypto/tink/jwt/q;->e()Ljava/lang/String;

    .line 18
    sget-object v0, Lcom/google/crypto/tink/proto/j5$c;->ASYMMETRIC_PUBLIC:Lcom/google/crypto/tink/proto/j5$c;

    .line 20
    invoke-static {}, Lcom/google/crypto/tink/proto/l4;->xa()Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 23
    move-result-object v1

    .line 24
    const-string v3, "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey"

    .line 26
    invoke-static {v3, v2, v0, v1}, Lcom/google/crypto/tink/internal/r;->j(Ljava/lang/String;Ljava/lang/Class;Lcom/google/crypto/tink/proto/j5$c;Lcom/google/crypto/tink/shaded/protobuf/f3;)Lcom/google/crypto/tink/z0;

    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/google/crypto/tink/jwt/o;->b:Lcom/google/crypto/tink/z0;

    .line 32
    new-instance v0, Lcom/google/crypto/tink/jwt/m;

    .line 34
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 37
    const-class v1, Lcom/google/crypto/tink/jwt/d;

    .line 39
    const-class v2, Lcom/google/crypto/tink/jwt/l0;

    .line 41
    invoke-static {v0, v1, v2}, Lcom/google/crypto/tink/internal/k0;->b(Lcom/google/crypto/tink/internal/k0$b;Ljava/lang/Class;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/k0;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/google/crypto/tink/jwt/o;->c:Lcom/google/crypto/tink/internal/k0;

    .line 47
    new-instance v0, Lcom/google/crypto/tink/jwt/n;

    .line 49
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 52
    sput-object v0, Lcom/google/crypto/tink/jwt/o;->d:Lcom/google/crypto/tink/internal/y$a;

    .line 54
    sget-object v0, Lcom/google/crypto/tink/config/internal/c$b;->ALGORITHM_REQUIRES_BORINGCRYPTO:Lcom/google/crypto/tink/config/internal/c$b;

    .line 56
    sput-object v0, Lcom/google/crypto/tink/jwt/o;->e:Lcom/google/crypto/tink/config/internal/c$b;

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

.method public static synthetic a(Lcom/google/crypto/tink/jwt/c;Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/d;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/jwt/o;->c(Lcom/google/crypto/tink/jwt/c;Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static b(Lcom/google/crypto/tink/jwt/d;)Lcom/google/crypto/tink/jwt/l0;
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
    invoke-static {p0}, Lcom/google/crypto/tink/jwt/o;->g(Lcom/google/crypto/tink/jwt/d;)Lcom/google/crypto/tink/signature/b;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/crypto/tink/signature/internal/h;->b(Lcom/google/crypto/tink/signature/b;)Lcom/google/crypto/tink/s1;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/google/crypto/tink/jwt/d;->a:Lcom/google/crypto/tink/jwt/l;

    .line 11
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/l;->g()Lcom/google/crypto/tink/jwt/c;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c;->d()Lcom/google/crypto/tink/jwt/c$b;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c$b;->b()Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Lcom/google/crypto/tink/jwt/o$a;

    .line 25
    invoke-direct {v2, v1, p0, v0}, Lcom/google/crypto/tink/jwt/o$a;-><init>(Ljava/lang/String;Lcom/google/crypto/tink/jwt/d;Lcom/google/crypto/tink/s1;)V

    .line 28
    return-object v2
.end method

.method private static c(Lcom/google/crypto/tink/jwt/c;Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/d;
    .locals 3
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
    invoke-virtual {p0}, Lcom/google/crypto/tink/jwt/c;->d()Lcom/google/crypto/tink/jwt/c$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/crypto/tink/jwt/c$b;->a()Ljava/security/spec/ECParameterSpec;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/google/crypto/tink/subtle/s;->l(Ljava/security/spec/ECParameterSpec;)Ljava/security/KeyPair;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/security/interfaces/ECPublicKey;

    .line 19
    invoke-virtual {v0}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/security/interfaces/ECPrivateKey;

    .line 25
    invoke-static {}, Lcom/google/crypto/tink/jwt/l;->f()Lcom/google/crypto/tink/jwt/l$b;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, p0}, Lcom/google/crypto/tink/jwt/l$b;->e(Lcom/google/crypto/tink/jwt/c;)Lcom/google/crypto/tink/jwt/l$b;

    .line 32
    invoke-interface {v1}, Ljava/security/interfaces/ECPublicKey;->getW()Ljava/security/spec/ECPoint;

    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v2, p0}, Lcom/google/crypto/tink/jwt/l$b;->f(Ljava/security/spec/ECPoint;)Lcom/google/crypto/tink/jwt/l$b;

    .line 39
    if-eqz p1, :cond_0

    .line 41
    invoke-virtual {v2, p1}, Lcom/google/crypto/tink/jwt/l$b;->d(Ljava/lang/Integer;)Lcom/google/crypto/tink/jwt/l$b;

    .line 44
    :cond_0
    invoke-virtual {v2}, Lcom/google/crypto/tink/jwt/l$b;->a()Lcom/google/crypto/tink/jwt/l;

    .line 47
    move-result-object p0

    .line 48
    invoke-interface {v0}, Ljava/security/interfaces/ECPrivateKey;->getS()Ljava/math/BigInteger;

    .line 51
    move-result-object p1

    .line 52
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 55
    move-result-object v0

    .line 56
    invoke-static {p1, v0}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 59
    move-result-object p1

    .line 60
    invoke-static {p0, p1}, Lcom/google/crypto/tink/jwt/d;->g(Lcom/google/crypto/tink/jwt/l;Lx5/b;)Lcom/google/crypto/tink/jwt/d;

    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method static d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey"

    .line 3
    return-object v0
.end method

.method private static e()Ljava/util/Map;
    .locals 6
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
    invoke-static {}, Lcom/google/crypto/tink/jwt/c;->c()Lcom/google/crypto/tink/jwt/c$c;

    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lcom/google/crypto/tink/jwt/c$b;->c:Lcom/google/crypto/tink/jwt/c$b;

    .line 12
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 15
    move-result-object v3

    .line 16
    iput-object v3, v1, Lcom/google/crypto/tink/jwt/c$c;->b:Ljava/util/Optional;

    .line 18
    sget-object v3, Lcom/google/crypto/tink/jwt/c$d;->c:Lcom/google/crypto/tink/jwt/c$d;

    .line 20
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 23
    move-result-object v4

    .line 24
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/c$c;->a:Ljava/util/Optional;

    .line 26
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c$c;->a()Lcom/google/crypto/tink/jwt/c;

    .line 29
    move-result-object v1

    .line 30
    const-string v4, "JWT_ES256_RAW"

    .line 32
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    invoke-static {}, Lcom/google/crypto/tink/jwt/c;->c()Lcom/google/crypto/tink/jwt/c$c;

    .line 38
    move-result-object v1

    .line 39
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 42
    move-result-object v2

    .line 43
    iput-object v2, v1, Lcom/google/crypto/tink/jwt/c$c;->b:Ljava/util/Optional;

    .line 45
    sget-object v2, Lcom/google/crypto/tink/jwt/c$d;->b:Lcom/google/crypto/tink/jwt/c$d;

    .line 47
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 50
    move-result-object v4

    .line 51
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/c$c;->a:Ljava/util/Optional;

    .line 53
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c$c;->a()Lcom/google/crypto/tink/jwt/c;

    .line 56
    move-result-object v1

    .line 57
    const-string v4, "JWT_ES256"

    .line 59
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    invoke-static {}, Lcom/google/crypto/tink/jwt/c;->c()Lcom/google/crypto/tink/jwt/c$c;

    .line 65
    move-result-object v1

    .line 66
    sget-object v4, Lcom/google/crypto/tink/jwt/c$b;->d:Lcom/google/crypto/tink/jwt/c$b;

    .line 68
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 71
    move-result-object v5

    .line 72
    iput-object v5, v1, Lcom/google/crypto/tink/jwt/c$c;->b:Ljava/util/Optional;

    .line 74
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 77
    move-result-object v5

    .line 78
    iput-object v5, v1, Lcom/google/crypto/tink/jwt/c$c;->a:Ljava/util/Optional;

    .line 80
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c$c;->a()Lcom/google/crypto/tink/jwt/c;

    .line 83
    move-result-object v1

    .line 84
    const-string v5, "JWT_ES384_RAW"

    .line 86
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    invoke-static {}, Lcom/google/crypto/tink/jwt/c;->c()Lcom/google/crypto/tink/jwt/c$c;

    .line 92
    move-result-object v1

    .line 93
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 96
    move-result-object v4

    .line 97
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/c$c;->b:Ljava/util/Optional;

    .line 99
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 102
    move-result-object v4

    .line 103
    iput-object v4, v1, Lcom/google/crypto/tink/jwt/c$c;->a:Ljava/util/Optional;

    .line 105
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c$c;->a()Lcom/google/crypto/tink/jwt/c;

    .line 108
    move-result-object v1

    .line 109
    const-string v4, "JWT_ES384"

    .line 111
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    invoke-static {}, Lcom/google/crypto/tink/jwt/c;->c()Lcom/google/crypto/tink/jwt/c$c;

    .line 117
    move-result-object v1

    .line 118
    sget-object v4, Lcom/google/crypto/tink/jwt/c$b;->e:Lcom/google/crypto/tink/jwt/c$b;

    .line 120
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 123
    move-result-object v5

    .line 124
    iput-object v5, v1, Lcom/google/crypto/tink/jwt/c$c;->b:Ljava/util/Optional;

    .line 126
    invoke-static {v3}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 129
    move-result-object v3

    .line 130
    iput-object v3, v1, Lcom/google/crypto/tink/jwt/c$c;->a:Ljava/util/Optional;

    .line 132
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c$c;->a()Lcom/google/crypto/tink/jwt/c;

    .line 135
    move-result-object v1

    .line 136
    const-string v3, "JWT_ES512_RAW"

    .line 138
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    invoke-static {}, Lcom/google/crypto/tink/jwt/c;->c()Lcom/google/crypto/tink/jwt/c$c;

    .line 144
    move-result-object v1

    .line 145
    invoke-static {v4}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 148
    move-result-object v3

    .line 149
    iput-object v3, v1, Lcom/google/crypto/tink/jwt/c$c;->b:Ljava/util/Optional;

    .line 151
    invoke-static {v2}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    .line 154
    move-result-object v2

    .line 155
    iput-object v2, v1, Lcom/google/crypto/tink/jwt/c$c;->a:Ljava/util/Optional;

    .line 157
    invoke-virtual {v1}, Lcom/google/crypto/tink/jwt/c$c;->a()Lcom/google/crypto/tink/jwt/c;

    .line 160
    move-result-object v1

    .line 161
    const-string v2, "JWT_ES512"

    .line 163
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 169
    move-result-object v0

    .line 170
    return-object v0
.end method

.method public static f(Z)V
    .locals 3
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
    sget-object v0, Lcom/google/crypto/tink/jwt/o;->e:Lcom/google/crypto/tink/config/internal/c$b;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/config/internal/c$b;->a()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-static {}, Lcom/google/crypto/tink/internal/l;->d()Lcom/google/crypto/tink/internal/l;

    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/google/crypto/tink/jwt/o;->a:Lcom/google/crypto/tink/r1;

    .line 15
    invoke-virtual {v1, v2, v0, p0}, Lcom/google/crypto/tink/internal/l;->i(Lcom/google/crypto/tink/z0;Lcom/google/crypto/tink/config/internal/c$b;Z)V

    .line 18
    invoke-static {}, Lcom/google/crypto/tink/internal/l;->d()Lcom/google/crypto/tink/internal/l;

    .line 21
    move-result-object p0

    .line 22
    sget-object v1, Lcom/google/crypto/tink/jwt/o;->b:Lcom/google/crypto/tink/z0;

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p0, v1, v0, v2}, Lcom/google/crypto/tink/internal/l;->i(Lcom/google/crypto/tink/z0;Lcom/google/crypto/tink/config/internal/c$b;Z)V

    .line 28
    invoke-static {}, Lcom/google/crypto/tink/internal/y;->f()Lcom/google/crypto/tink/internal/y;

    .line 31
    move-result-object p0

    .line 32
    sget-object v0, Lcom/google/crypto/tink/jwt/o;->d:Lcom/google/crypto/tink/internal/y$a;

    .line 34
    const-class v1, Lcom/google/crypto/tink/jwt/c;

    .line 36
    invoke-virtual {p0, v0, v1}, Lcom/google/crypto/tink/internal/y;->b(Lcom/google/crypto/tink/internal/y$a;Ljava/lang/Class;)V

    .line 39
    invoke-static {}, Lcom/google/crypto/tink/jwt/k;->l()V

    .line 42
    invoke-static {}, Lcom/google/crypto/tink/internal/c0;->c()Lcom/google/crypto/tink/internal/c0;

    .line 45
    move-result-object p0

    .line 46
    sget-object v0, Lcom/google/crypto/tink/jwt/q;->a:Lcom/google/crypto/tink/internal/k0;

    .line 48
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/c0;->d(Lcom/google/crypto/tink/internal/k0;)V

    .line 51
    invoke-static {}, Lcom/google/crypto/tink/internal/c0;->c()Lcom/google/crypto/tink/internal/c0;

    .line 54
    move-result-object p0

    .line 55
    sget-object v0, Lcom/google/crypto/tink/jwt/o;->c:Lcom/google/crypto/tink/internal/k0;

    .line 57
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/c0;->d(Lcom/google/crypto/tink/internal/k0;)V

    .line 60
    invoke-static {}, Lcom/google/crypto/tink/internal/b0;->c()Lcom/google/crypto/tink/internal/b0;

    .line 63
    move-result-object p0

    .line 64
    invoke-static {}, Lcom/google/crypto/tink/jwt/o;->e()Ljava/util/Map;

    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/b0;->e(Ljava/util/Map;)V

    .line 71
    return-void

    .line 72
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 74
    const-string v0, "Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available."

    .line 76
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 79
    throw p0
.end method

.method private static g(Lcom/google/crypto/tink/jwt/d;)Lcom/google/crypto/tink/signature/b;
    .locals 2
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
    invoke-static {}, Lcom/google/crypto/tink/signature/b;->g()Lcom/google/crypto/tink/signature/b$b;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/jwt/d;->a:Lcom/google/crypto/tink/jwt/l;

    .line 7
    invoke-static {v1}, Lcom/google/crypto/tink/jwt/q;->g(Lcom/google/crypto/tink/jwt/l;)Lcom/google/crypto/tink/signature/c;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/signature/b$b;->c(Lcom/google/crypto/tink/signature/c;)Lcom/google/crypto/tink/signature/b$b;

    .line 14
    iget-object p0, p0, Lcom/google/crypto/tink/jwt/d;->b:Lx5/b;

    .line 16
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/signature/b$b;->b(Lx5/b;)Lcom/google/crypto/tink/signature/b$b;

    .line 19
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/b$b;->a()Lcom/google/crypto/tink/signature/b;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
