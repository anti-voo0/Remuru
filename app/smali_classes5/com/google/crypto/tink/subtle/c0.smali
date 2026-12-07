.class public final enum Lcom/google/crypto/tink/subtle/c0;
.super Ljava/lang/Enum;
.source "PemKeyType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/crypto/tink/subtle/c0;",
        ">;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/crypto/tink/subtle/c0;

.field private static final BEGIN:Ljava/lang/String;

.field public static final enum ECDSA_P256_SHA256:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum ECDSA_P384_SHA384:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum ECDSA_P521_SHA512:Lcom/google/crypto/tink/subtle/c0;

.field private static final END:Ljava/lang/String;

.field private static final MARKER:Ljava/lang/String;

.field private static final PRIVATE_KEY:Ljava/lang/String;

.field private static final PUBLIC_KEY:Ljava/lang/String;

.field public static final enum RSA_PSS_2048_SHA256:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum RSA_PSS_3072_SHA256:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum RSA_PSS_4096_SHA256:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum RSA_PSS_4096_SHA512:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum RSA_SIGN_PKCS1_2048_SHA256:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum RSA_SIGN_PKCS1_3072_SHA256:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum RSA_SIGN_PKCS1_4096_SHA256:Lcom/google/crypto/tink/subtle/c0;

.field public static final enum RSA_SIGN_PKCS1_4096_SHA512:Lcom/google/crypto/tink/subtle/c0;


# instance fields
.field public final algorithm:Ljava/lang/String;

.field public final hash:Lcom/google/crypto/tink/subtle/w$a;

.field public final keySizeInBits:I

.field public final keyType:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 29

    .prologue
    const-string v0, "-----"

    sput-object v0, Lcom/google/crypto/tink/subtle/c0;->MARKER:Ljava/lang/String;

    const-string v0, "PRIVATE KEY"

    sput-object v0, Lcom/google/crypto/tink/subtle/c0;->PRIVATE_KEY:Ljava/lang/String;

    const-string v0, "PUBLIC KEY"

    sput-object v0, Lcom/google/crypto/tink/subtle/c0;->PUBLIC_KEY:Ljava/lang/String;

    const-string v0, "-----END "

    sput-object v0, Lcom/google/crypto/tink/subtle/c0;->END:Ljava/lang/String;

    const-string v0, "-----BEGIN "

    sput-object v0, Lcom/google/crypto/tink/subtle/c0;->BEGIN:Ljava/lang/String;

    .line 1
    new-instance v0, Lcom/google/crypto/tink/subtle/c0;

    .line 3
    sget-object v7, Lcom/google/crypto/tink/subtle/w$a;->SHA256:Lcom/google/crypto/tink/subtle/w$a;

    .line 5
    const-string v1, "RSA_PSS_2048_SHA256"

    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "RSA"

    .line 10
    const-string v4, "RSASSA-PSS"

    .line 12
    const/16 v5, 0x800

    .line 14
    move-object v6, v7

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 18
    sput-object v0, Lcom/google/crypto/tink/subtle/c0;->RSA_PSS_2048_SHA256:Lcom/google/crypto/tink/subtle/c0;

    .line 20
    new-instance v1, Lcom/google/crypto/tink/subtle/c0;

    .line 22
    const-string v5, "RSASSA-PSS"

    .line 24
    const/16 v6, 0xc00

    .line 26
    const-string v2, "RSA_PSS_3072_SHA256"

    .line 28
    const/4 v3, 0x1

    .line 29
    const-string v4, "RSA"

    .line 31
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 34
    move-object v8, v1

    .line 35
    sput-object v8, Lcom/google/crypto/tink/subtle/c0;->RSA_PSS_3072_SHA256:Lcom/google/crypto/tink/subtle/c0;

    .line 37
    new-instance v1, Lcom/google/crypto/tink/subtle/c0;

    .line 39
    const-string v5, "RSASSA-PSS"

    .line 41
    const/16 v6, 0x1000

    .line 43
    const-string v2, "RSA_PSS_4096_SHA256"

    .line 45
    const/4 v3, 0x2

    .line 46
    const-string v4, "RSA"

    .line 48
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 51
    move-object v9, v1

    .line 52
    sput-object v9, Lcom/google/crypto/tink/subtle/c0;->RSA_PSS_4096_SHA256:Lcom/google/crypto/tink/subtle/c0;

    .line 54
    new-instance v3, Lcom/google/crypto/tink/subtle/c0;

    .line 56
    sget-object v16, Lcom/google/crypto/tink/subtle/w$a;->SHA512:Lcom/google/crypto/tink/subtle/w$a;

    .line 58
    const-string v11, "RSA_PSS_4096_SHA512"

    .line 60
    const/4 v12, 0x3

    .line 61
    const-string v13, "RSA"

    .line 63
    const-string v14, "RSASSA-PSS"

    .line 65
    const/16 v15, 0x1000

    .line 67
    move-object v10, v3

    .line 68
    invoke-direct/range {v10 .. v16}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 71
    move-object/from16 v17, v10

    .line 73
    sput-object v17, Lcom/google/crypto/tink/subtle/c0;->RSA_PSS_4096_SHA512:Lcom/google/crypto/tink/subtle/c0;

    .line 75
    new-instance v1, Lcom/google/crypto/tink/subtle/c0;

    .line 77
    const-string v5, "RSASSA-PKCS1-v1_5"

    .line 79
    const/16 v6, 0x800

    .line 81
    const-string v2, "RSA_SIGN_PKCS1_2048_SHA256"

    .line 83
    const/4 v3, 0x4

    .line 84
    const-string v4, "RSA"

    .line 86
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 89
    move-object/from16 v18, v1

    .line 91
    sput-object v18, Lcom/google/crypto/tink/subtle/c0;->RSA_SIGN_PKCS1_2048_SHA256:Lcom/google/crypto/tink/subtle/c0;

    .line 93
    new-instance v1, Lcom/google/crypto/tink/subtle/c0;

    .line 95
    const-string v5, "RSASSA-PKCS1-v1_5"

    .line 97
    const/16 v6, 0xc00

    .line 99
    const-string v2, "RSA_SIGN_PKCS1_3072_SHA256"

    .line 101
    const/4 v3, 0x5

    .line 102
    const-string v4, "RSA"

    .line 104
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 107
    move-object/from16 v19, v1

    .line 109
    sput-object v19, Lcom/google/crypto/tink/subtle/c0;->RSA_SIGN_PKCS1_3072_SHA256:Lcom/google/crypto/tink/subtle/c0;

    .line 111
    new-instance v1, Lcom/google/crypto/tink/subtle/c0;

    .line 113
    const-string v5, "RSASSA-PKCS1-v1_5"

    .line 115
    const/16 v6, 0x1000

    .line 117
    const-string v2, "RSA_SIGN_PKCS1_4096_SHA256"

    .line 119
    const/4 v3, 0x6

    .line 120
    const-string v4, "RSA"

    .line 122
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 125
    move-object/from16 v20, v1

    .line 127
    sput-object v20, Lcom/google/crypto/tink/subtle/c0;->RSA_SIGN_PKCS1_4096_SHA256:Lcom/google/crypto/tink/subtle/c0;

    .line 129
    new-instance v10, Lcom/google/crypto/tink/subtle/c0;

    .line 131
    const-string v14, "RSASSA-PKCS1-v1_5"

    .line 133
    const-string v11, "RSA_SIGN_PKCS1_4096_SHA512"

    .line 135
    const/4 v12, 0x7

    .line 136
    const-string v13, "RSA"

    .line 138
    invoke-direct/range {v10 .. v16}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 141
    move-object/from16 v21, v10

    .line 143
    sput-object v21, Lcom/google/crypto/tink/subtle/c0;->RSA_SIGN_PKCS1_4096_SHA512:Lcom/google/crypto/tink/subtle/c0;

    .line 145
    new-instance v1, Lcom/google/crypto/tink/subtle/c0;

    .line 147
    const-string v5, "ECDSA"

    .line 149
    const/16 v6, 0x100

    .line 151
    const-string v2, "ECDSA_P256_SHA256"

    .line 153
    const/16 v3, 0x8

    .line 155
    const-string v4, "EC"

    .line 157
    invoke-direct/range {v1 .. v7}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 160
    sput-object v1, Lcom/google/crypto/tink/subtle/c0;->ECDSA_P256_SHA256:Lcom/google/crypto/tink/subtle/c0;

    .line 162
    new-instance v22, Lcom/google/crypto/tink/subtle/c0;

    .line 164
    const/16 v27, 0x180

    .line 166
    sget-object v28, Lcom/google/crypto/tink/subtle/w$a;->SHA384:Lcom/google/crypto/tink/subtle/w$a;

    .line 168
    const-string v23, "ECDSA_P384_SHA384"

    .line 170
    const/16 v24, 0x9

    .line 172
    const-string v25, "EC"

    .line 174
    const-string v26, "ECDSA"

    .line 176
    invoke-direct/range {v22 .. v28}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 179
    sput-object v22, Lcom/google/crypto/tink/subtle/c0;->ECDSA_P384_SHA384:Lcom/google/crypto/tink/subtle/c0;

    .line 181
    new-instance v10, Lcom/google/crypto/tink/subtle/c0;

    .line 183
    const-string v14, "ECDSA"

    .line 185
    const/16 v15, 0x209

    .line 187
    const-string v11, "ECDSA_P521_SHA512"

    .line 189
    const/16 v12, 0xa

    .line 191
    const-string v13, "EC"

    .line 193
    invoke-direct/range {v10 .. v16}, Lcom/google/crypto/tink/subtle/c0;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V

    .line 196
    sput-object v10, Lcom/google/crypto/tink/subtle/c0;->ECDSA_P521_SHA512:Lcom/google/crypto/tink/subtle/c0;

    .line 198
    move-object v2, v8

    .line 199
    move-object v8, v1

    .line 200
    move-object v1, v2

    .line 201
    move-object v2, v9

    .line 202
    move-object/from16 v3, v17

    .line 204
    move-object/from16 v4, v18

    .line 206
    move-object/from16 v5, v19

    .line 208
    move-object/from16 v6, v20

    .line 210
    move-object/from16 v7, v21

    .line 212
    move-object/from16 v9, v22

    .line 214
    filled-new-array/range {v0 .. v10}, [Lcom/google/crypto/tink/subtle/c0;

    .line 217
    move-result-object v0

    .line 218
    sput-object v0, Lcom/google/crypto/tink/subtle/c0;->$VALUES:[Lcom/google/crypto/tink/subtle/c0;

    .line 220
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILcom/google/crypto/tink/subtle/w$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "$enum$name",
            "$enum$ordinal",
            "keyType",
            "algorithm",
            "keySizeInBits",
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Lcom/google/crypto/tink/subtle/w$a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, Lcom/google/crypto/tink/subtle/c0;->keyType:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/google/crypto/tink/subtle/c0;->algorithm:Ljava/lang/String;

    .line 8
    iput p5, p0, Lcom/google/crypto/tink/subtle/c0;->keySizeInBits:I

    .line 10
    iput-object p6, p0, Lcom/google/crypto/tink/subtle/c0;->hash:Lcom/google/crypto/tink/subtle/w$a;

    .line 12
    return-void
.end method

.method private a([B)Ljava/security/Key;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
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
    iget-object v1, p0, Lcom/google/crypto/tink/subtle/c0;->keyType:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/security/KeyFactory;

    .line 11
    new-instance v1, Ljava/security/spec/PKCS8EncodedKeySpec;

    .line 13
    invoke-direct {v1, p1}, Ljava/security/spec/PKCS8EncodedKeySpec;-><init>([B)V

    .line 16
    invoke-virtual {v0, v1}, Ljava/security/KeyFactory;->generatePrivate(Ljava/security/spec/KeySpec;)Ljava/security/PrivateKey;

    .line 19
    move-result-object p1

    .line 20
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/subtle/c0;->d(Ljava/security/Key;)Ljava/security/Key;

    .line 23
    return-object p1
.end method

.method private b([B)Ljava/security/Key;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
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
    iget-object v1, p0, Lcom/google/crypto/tink/subtle/c0;->keyType:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/subtle/u;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/security/KeyFactory;

    .line 11
    new-instance v1, Ljava/security/spec/X509EncodedKeySpec;

    .line 13
    invoke-direct {v1, p1}, Ljava/security/spec/X509EncodedKeySpec;-><init>([B)V

    .line 16
    invoke-virtual {v0, v1}, Ljava/security/KeyFactory;->generatePublic(Ljava/security/spec/KeySpec;)Ljava/security/PublicKey;

    .line 19
    move-result-object p1

    .line 20
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/subtle/c0;->d(Ljava/security/Key;)Ljava/security/Key;

    .line 23
    return-object p1
.end method

.method private d(Ljava/security/Key;)Ljava/security/Key;
    .locals 3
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

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/subtle/c0;->keyType:Ljava/lang/String;

    .line 3
    const-string v1, "RSA"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Ljava/security/interfaces/RSAKey;

    .line 14
    invoke-interface {v0}, Ljava/security/interfaces/RSAKey;->getModulus()Ljava/math/BigInteger;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/math/BigInteger;->bitLength()I

    .line 21
    move-result v0

    .line 22
    iget v1, p0, Lcom/google/crypto/tink/subtle/c0;->keySizeInBits:I

    .line 24
    if-ne v0, v1, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 29
    iget v1, p0, Lcom/google/crypto/tink/subtle/c0;->keySizeInBits:I

    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object v0

    .line 39
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    const-string v1, "invalid RSA key size, want %d got %d"

    .line 45
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    move-result-object v0

    .line 49
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 52
    throw p1

    .line 53
    :cond_1
    move-object v0, p1

    .line 54
    check-cast v0, Ljava/security/interfaces/ECKey;

    .line 56
    invoke-interface {v0}, Ljava/security/interfaces/ECKey;->getParams()Ljava/security/spec/ECParameterSpec;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lcom/google/crypto/tink/internal/g;->i(Ljava/security/spec/ECParameterSpec;)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_3

    .line 66
    invoke-virtual {v0}, Ljava/security/spec/ECParameterSpec;->getCurve()Ljava/security/spec/EllipticCurve;

    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Lcom/google/crypto/tink/subtle/s;->i(Ljava/security/spec/EllipticCurve;)I

    .line 73
    move-result v0

    .line 74
    iget v1, p0, Lcom/google/crypto/tink/subtle/c0;->keySizeInBits:I

    .line 76
    if-ne v0, v1, :cond_2

    .line 78
    :goto_0
    return-object p1

    .line 79
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 81
    iget v1, p0, Lcom/google/crypto/tink/subtle/c0;->keySizeInBits:I

    .line 83
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    move-result-object v1

    .line 87
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    move-result-object v0

    .line 91
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    const-string v1, "invalid EC key size, want %d got %d"

    .line 97
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 104
    throw p1

    .line 105
    :cond_3
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 107
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    const-string v2, "unsupport EC spec: "

    .line 111
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    move-result-object v0

    .line 125
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 128
    throw p1
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/crypto/tink/subtle/c0;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/crypto/tink/subtle/c0;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/subtle/c0;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/crypto/tink/subtle/c0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/subtle/c0;->$VALUES:[Lcom/google/crypto/tink/subtle/c0;

    .line 3
    invoke-virtual {v0}, [Lcom/google/crypto/tink/subtle/c0;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/crypto/tink/subtle/c0;

    .line 9
    return-object v0
.end method


# virtual methods
.method public c(Ljava/io/BufferedReader;)Ljava/security/Key;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "reader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_0

    .line 7
    const-string v1, "-----BEGIN "

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    if-nez v0, :cond_1

    .line 23
    return-object v1

    .line 24
    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    const/16 v2, 0xb

    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    const-string v2, "-----"

    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 39
    move-result v3

    .line 40
    if-gez v3, :cond_2

    .line 42
    return-object v1

    .line 43
    :cond_2
    const/4 v4, 0x0

    .line 44
    invoke-virtual {v0, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    const-string v3, "-----END "

    .line 50
    invoke-static {v3, v0, v2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    move-result-object v2

    .line 54
    new-instance v3, Ljava/lang/StringBuilder;

    .line 56
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    :goto_1
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 62
    move-result-object v5

    .line 63
    if-eqz v5, :cond_5

    .line 65
    const-string v6, ":"

    .line 67
    invoke-virtual {v5, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 70
    move-result v6

    .line 71
    if-lez v6, :cond_3

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-virtual {v5, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_4

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    goto :goto_1

    .line 85
    :cond_5
    :goto_2
    :try_start_0
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1, v4}, Lcom/google/crypto/tink/subtle/g;->b(Ljava/lang/String;I)[B

    .line 92
    move-result-object p1

    .line 93
    const-string v2, "PUBLIC KEY"

    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_6

    .line 101
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/subtle/c0;->b([B)Ljava/security/Key;

    .line 104
    move-result-object p1

    .line 105
    return-object p1

    .line 106
    :cond_6
    const-string v2, "PRIVATE KEY"

    .line 108
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_7

    .line 114
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/subtle/c0;->a([B)Ljava/security/Key;

    .line 117
    move-result-object p1
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 118
    return-object p1

    .line 119
    :catch_0
    :cond_7
    return-object v1
.end method
