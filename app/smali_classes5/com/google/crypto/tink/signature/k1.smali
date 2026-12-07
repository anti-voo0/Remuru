.class public final Lcom/google/crypto/tink/signature/k1;
.super Ljava/lang/Object;
.source "SignatureKeyTemplates.java"


# static fields
.field public static final a:Lcom/google/crypto/tink/proto/m5;

.field public static final b:Lcom/google/crypto/tink/proto/m5;

.field public static final c:Lcom/google/crypto/tink/proto/m5;

.field public static final d:Lcom/google/crypto/tink/proto/m5;

.field public static final e:Lcom/google/crypto/tink/proto/m5;

.field public static final f:Lcom/google/crypto/tink/proto/m5;

.field public static final g:Lcom/google/crypto/tink/proto/m5;

.field public static final h:Lcom/google/crypto/tink/proto/m5;

.field public static final i:Lcom/google/crypto/tink/proto/m5;

.field public static final j:Lcom/google/crypto/tink/proto/m5;

.field public static final k:Lcom/google/crypto/tink/proto/m5;

.field public static final l:Lcom/google/crypto/tink/proto/m5;

.field public static final m:Lcom/google/crypto/tink/proto/m5;

.field public static final n:Lcom/google/crypto/tink/proto/m5;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x2;->SHA256:Lcom/google/crypto/tink/proto/x2;

    .line 3
    sget-object v1, Lcom/google/crypto/tink/proto/u2;->NIST_P256:Lcom/google/crypto/tink/proto/u2;

    .line 5
    sget-object v2, Lcom/google/crypto/tink/proto/z1;->DER:Lcom/google/crypto/tink/proto/z1;

    .line 7
    sget-object v3, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/google/crypto/tink/signature/k1;->a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 12
    move-result-object v4

    .line 13
    sput-object v4, Lcom/google/crypto/tink/signature/k1;->a:Lcom/google/crypto/tink/proto/m5;

    .line 15
    sget-object v4, Lcom/google/crypto/tink/proto/x2;->SHA512:Lcom/google/crypto/tink/proto/x2;

    .line 17
    sget-object v5, Lcom/google/crypto/tink/proto/u2;->NIST_P384:Lcom/google/crypto/tink/proto/u2;

    .line 19
    invoke-static {v4, v5, v2, v3}, Lcom/google/crypto/tink/signature/k1;->a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 22
    move-result-object v6

    .line 23
    sput-object v6, Lcom/google/crypto/tink/signature/k1;->b:Lcom/google/crypto/tink/proto/m5;

    .line 25
    sget-object v6, Lcom/google/crypto/tink/proto/u2;->NIST_P521:Lcom/google/crypto/tink/proto/u2;

    .line 27
    invoke-static {v4, v6, v2, v3}, Lcom/google/crypto/tink/signature/k1;->a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 30
    move-result-object v2

    .line 31
    sput-object v2, Lcom/google/crypto/tink/signature/k1;->c:Lcom/google/crypto/tink/proto/m5;

    .line 33
    sget-object v2, Lcom/google/crypto/tink/proto/z1;->IEEE_P1363:Lcom/google/crypto/tink/proto/z1;

    .line 35
    invoke-static {v0, v1, v2, v3}, Lcom/google/crypto/tink/signature/k1;->a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 38
    move-result-object v7

    .line 39
    sput-object v7, Lcom/google/crypto/tink/signature/k1;->d:Lcom/google/crypto/tink/proto/m5;

    .line 41
    invoke-static {v4, v5, v2, v3}, Lcom/google/crypto/tink/signature/k1;->a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 44
    move-result-object v5

    .line 45
    sput-object v5, Lcom/google/crypto/tink/signature/k1;->e:Lcom/google/crypto/tink/proto/m5;

    .line 47
    sget-object v5, Lcom/google/crypto/tink/proto/e6;->RAW:Lcom/google/crypto/tink/proto/e6;

    .line 49
    invoke-static {v0, v1, v2, v5}, Lcom/google/crypto/tink/signature/k1;->a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 52
    move-result-object v1

    .line 53
    sput-object v1, Lcom/google/crypto/tink/signature/k1;->f:Lcom/google/crypto/tink/proto/m5;

    .line 55
    invoke-static {v4, v6, v2, v3}, Lcom/google/crypto/tink/signature/k1;->a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 58
    move-result-object v1

    .line 59
    sput-object v1, Lcom/google/crypto/tink/signature/k1;->g:Lcom/google/crypto/tink/proto/m5;

    .line 61
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 64
    move-result-object v1

    .line 65
    invoke-static {}, Lcom/google/crypto/tink/signature/o;->f()Ljava/lang/String;

    .line 68
    const-string v2, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey"

    .line 70
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 73
    invoke-virtual {v1, v3}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 76
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Lcom/google/crypto/tink/proto/m5;

    .line 82
    sput-object v1, Lcom/google/crypto/tink/signature/k1;->h:Lcom/google/crypto/tink/proto/m5;

    .line 84
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 91
    invoke-virtual {v1, v5}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 94
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lcom/google/crypto/tink/proto/m5;

    .line 100
    sput-object v1, Lcom/google/crypto/tink/signature/k1;->i:Lcom/google/crypto/tink/proto/m5;

    .line 102
    sget-object v1, Ljava/security/spec/RSAKeyGenParameterSpec;->F4:Ljava/math/BigInteger;

    .line 104
    const/16 v2, 0xc00

    .line 106
    invoke-static {v0, v2, v1, v3}, Lcom/google/crypto/tink/signature/k1;->b(Lcom/google/crypto/tink/proto/x2;ILjava/math/BigInteger;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 109
    move-result-object v6

    .line 110
    sput-object v6, Lcom/google/crypto/tink/signature/k1;->j:Lcom/google/crypto/tink/proto/m5;

    .line 112
    invoke-static {v0, v2, v1, v5}, Lcom/google/crypto/tink/signature/k1;->b(Lcom/google/crypto/tink/proto/x2;ILjava/math/BigInteger;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 115
    move-result-object v5

    .line 116
    sput-object v5, Lcom/google/crypto/tink/signature/k1;->k:Lcom/google/crypto/tink/proto/m5;

    .line 118
    const/16 v5, 0x1000

    .line 120
    invoke-static {v4, v5, v1, v3}, Lcom/google/crypto/tink/signature/k1;->b(Lcom/google/crypto/tink/proto/x2;ILjava/math/BigInteger;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;

    .line 123
    move-result-object v3

    .line 124
    sput-object v3, Lcom/google/crypto/tink/signature/k1;->l:Lcom/google/crypto/tink/proto/m5;

    .line 126
    const/16 v3, 0x20

    .line 128
    invoke-static {v0, v0, v3, v2, v1}, Lcom/google/crypto/tink/signature/k1;->c(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/x2;IILjava/math/BigInteger;)Lcom/google/crypto/tink/proto/m5;

    .line 131
    move-result-object v0

    .line 132
    sput-object v0, Lcom/google/crypto/tink/signature/k1;->m:Lcom/google/crypto/tink/proto/m5;

    .line 134
    const/16 v0, 0x40

    .line 136
    invoke-static {v4, v4, v0, v5, v1}, Lcom/google/crypto/tink/signature/k1;->c(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/x2;IILjava/math/BigInteger;)Lcom/google/crypto/tink/proto/m5;

    .line 139
    move-result-object v0

    .line 140
    sput-object v0, Lcom/google/crypto/tink/signature/k1;->n:Lcom/google/crypto/tink/proto/m5;

    .line 142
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

.method public static a(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/u2;Lcom/google/crypto/tink/proto/z1;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "hashType",
            "curve",
            "encoding",
            "prefixType"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/t1;->da()Lcom/google/crypto/tink/proto/t1$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/t1$b;->x9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/t1$b;

    .line 8
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/t1$b;->t9(Lcom/google/crypto/tink/proto/u2;)Lcom/google/crypto/tink/proto/t1$b;

    .line 11
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/proto/t1$b;->v9(Lcom/google/crypto/tink/proto/z1;)Lcom/google/crypto/tink/proto/t1$b;

    .line 14
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/google/crypto/tink/proto/t1;

    .line 20
    invoke-static {}, Lcom/google/crypto/tink/proto/r1;->Z9()Lcom/google/crypto/tink/proto/r1$b;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/r1$b;->u9(Lcom/google/crypto/tink/proto/t1;)Lcom/google/crypto/tink/proto/r1$b;

    .line 27
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/google/crypto/tink/proto/r1;

    .line 33
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 44
    invoke-static {}, Lcom/google/crypto/tink/signature/g;->f()Ljava/lang/String;

    .line 47
    const-string p0, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey"

    .line 49
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 52
    invoke-virtual {p1, p3}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 55
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 61
    return-object p0
.end method

.method public static b(Lcom/google/crypto/tink/proto/x2;ILjava/math/BigInteger;Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "hashType",
            "modulusSize",
            "publicExponent",
            "prefixType"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/r6;->V9()Lcom/google/crypto/tink/proto/r6$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/r6$b;->r9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/r6$b;

    .line 8
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/crypto/tink/proto/r6;

    .line 14
    invoke-static {}, Lcom/google/crypto/tink/proto/p6;->ca()Lcom/google/crypto/tink/proto/p6$b;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/p6$b;->w9(Lcom/google/crypto/tink/proto/r6;)Lcom/google/crypto/tink/proto/p6$b;

    .line 21
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/p6$b;->u9(I)Lcom/google/crypto/tink/proto/p6$b;

    .line 24
    invoke-virtual {p2}, Ljava/math/BigInteger;->toByteArray()[B

    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/u;->w([B)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/p6$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/p6$b;

    .line 35
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lcom/google/crypto/tink/proto/p6;

    .line 41
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 52
    invoke-static {}, Lcom/google/crypto/tink/signature/w0;->g()Ljava/lang/String;

    .line 55
    const-string p0, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey"

    .line 57
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 60
    invoke-virtual {p1, p3}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 63
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 69
    return-object p0
.end method

.method public static c(Lcom/google/crypto/tink/proto/x2;Lcom/google/crypto/tink/proto/x2;IILjava/math/BigInteger;)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "sigHash",
            "mgf1Hash",
            "saltLength",
            "modulusSize",
            "publicExponent"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/a7;->ca()Lcom/google/crypto/tink/proto/a7$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/a7$b;->w9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/a7$b;

    .line 8
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/a7$b;->t9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/a7$b;

    .line 11
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/proto/a7$b;->v9(I)Lcom/google/crypto/tink/proto/a7$b;

    .line 14
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/google/crypto/tink/proto/a7;

    .line 20
    invoke-static {}, Lcom/google/crypto/tink/proto/y6;->ca()Lcom/google/crypto/tink/proto/y6$b;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/y6$b;->w9(Lcom/google/crypto/tink/proto/a7;)Lcom/google/crypto/tink/proto/y6$b;

    .line 27
    invoke-virtual {p1, p3}, Lcom/google/crypto/tink/proto/y6$b;->u9(I)Lcom/google/crypto/tink/proto/y6$b;

    .line 30
    invoke-virtual {p4}, Ljava/math/BigInteger;->toByteArray()[B

    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/u;->w([B)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/y6$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/y6$b;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Lcom/google/crypto/tink/proto/y6;

    .line 47
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 58
    invoke-static {}, Lcom/google/crypto/tink/signature/g1;->g()Ljava/lang/String;

    .line 61
    const-string p0, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey"

    .line 63
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 66
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 68
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 71
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 77
    return-object p0
.end method
