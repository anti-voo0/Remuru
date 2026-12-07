.class public final Lcom/google/crypto/tink/aead/h;
.super Ljava/lang/Object;
.source "AeadKeyTemplates.java"


# static fields
.field public static final a:Lcom/google/crypto/tink/proto/m5;

.field public static final b:Lcom/google/crypto/tink/proto/m5;

.field public static final c:Lcom/google/crypto/tink/proto/m5;

.field public static final d:Lcom/google/crypto/tink/proto/m5;

.field public static final e:Lcom/google/crypto/tink/proto/m5;

.field public static final f:Lcom/google/crypto/tink/proto/m5;

.field public static final g:Lcom/google/crypto/tink/proto/m5;

.field public static final h:Lcom/google/crypto/tink/proto/m5;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-static {v0}, Lcom/google/crypto/tink/aead/h;->c(I)Lcom/google/crypto/tink/proto/m5;

    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Lcom/google/crypto/tink/aead/h;->a:Lcom/google/crypto/tink/proto/m5;

    .line 9
    const/16 v1, 0x20

    .line 11
    invoke-static {v1}, Lcom/google/crypto/tink/aead/h;->c(I)Lcom/google/crypto/tink/proto/m5;

    .line 14
    move-result-object v2

    .line 15
    sput-object v2, Lcom/google/crypto/tink/aead/h;->b:Lcom/google/crypto/tink/proto/m5;

    .line 17
    invoke-static {v0, v0}, Lcom/google/crypto/tink/aead/h;->b(II)Lcom/google/crypto/tink/proto/m5;

    .line 20
    move-result-object v2

    .line 21
    sput-object v2, Lcom/google/crypto/tink/aead/h;->c:Lcom/google/crypto/tink/proto/m5;

    .line 23
    invoke-static {v1, v0}, Lcom/google/crypto/tink/aead/h;->b(II)Lcom/google/crypto/tink/proto/m5;

    .line 26
    move-result-object v2

    .line 27
    sput-object v2, Lcom/google/crypto/tink/aead/h;->d:Lcom/google/crypto/tink/proto/m5;

    .line 29
    sget-object v2, Lcom/google/crypto/tink/proto/x2;->SHA256:Lcom/google/crypto/tink/proto/x2;

    .line 31
    invoke-static {v0, v0, v1, v0, v2}, Lcom/google/crypto/tink/aead/h;->a(IIIILcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/m5;

    .line 34
    move-result-object v3

    .line 35
    sput-object v3, Lcom/google/crypto/tink/aead/h;->e:Lcom/google/crypto/tink/proto/m5;

    .line 37
    invoke-static {v1, v0, v1, v1, v2}, Lcom/google/crypto/tink/aead/h;->a(IIIILcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/m5;

    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/google/crypto/tink/aead/h;->f:Lcom/google/crypto/tink/proto/m5;

    .line 43
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 46
    move-result-object v0

    .line 47
    invoke-static {}, Lcom/google/crypto/tink/aead/x0;->g()Ljava/lang/String;

    .line 50
    const-string v1, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key"

    .line 52
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 55
    sget-object v1, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 57
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 60
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/google/crypto/tink/proto/m5;

    .line 66
    sput-object v0, Lcom/google/crypto/tink/aead/h;->g:Lcom/google/crypto/tink/proto/m5;

    .line 68
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 71
    move-result-object v0

    .line 72
    invoke-static {}, Lcom/google/crypto/tink/aead/q2;->g()Ljava/lang/String;

    .line 75
    const-string v2, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key"

    .line 77
    invoke-virtual {v0, v2}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 80
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 83
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lcom/google/crypto/tink/proto/m5;

    .line 89
    sput-object v0, Lcom/google/crypto/tink/aead/h;->h:Lcom/google/crypto/tink/proto/m5;

    .line 91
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

.method public static a(IIIILcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/m5;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "aesKeySize",
            "ivSize",
            "hmacKeySize",
            "tagSize",
            "hashType"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/a0;->Z9()Lcom/google/crypto/tink/proto/a0$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/proto/d0;->U9()Lcom/google/crypto/tink/proto/d0$b;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Lcom/google/crypto/tink/proto/d0$b;->r9(I)Lcom/google/crypto/tink/proto/d0$b;

    .line 12
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/google/crypto/tink/proto/d0;

    .line 18
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/a0$b;->v9(Lcom/google/crypto/tink/proto/d0;)Lcom/google/crypto/tink/proto/a0$b;

    .line 21
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/a0$b;->t9(I)Lcom/google/crypto/tink/proto/a0$b;

    .line 24
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/google/crypto/tink/proto/a0;

    .line 30
    invoke-static {}, Lcom/google/crypto/tink/proto/h3;->ca()Lcom/google/crypto/tink/proto/h3$b;

    .line 33
    move-result-object p1

    .line 34
    invoke-static {}, Lcom/google/crypto/tink/proto/k3;->Y9()Lcom/google/crypto/tink/proto/k3$b;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, p4}, Lcom/google/crypto/tink/proto/k3$b;->s9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/k3$b;

    .line 41
    invoke-virtual {v0, p3}, Lcom/google/crypto/tink/proto/k3$b;->u9(I)Lcom/google/crypto/tink/proto/k3$b;

    .line 44
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 47
    move-result-object p3

    .line 48
    check-cast p3, Lcom/google/crypto/tink/proto/k3;

    .line 50
    invoke-virtual {p1, p3}, Lcom/google/crypto/tink/proto/h3$b;->w9(Lcom/google/crypto/tink/proto/k3;)Lcom/google/crypto/tink/proto/h3$b;

    .line 53
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/proto/h3$b;->u9(I)Lcom/google/crypto/tink/proto/h3$b;

    .line 56
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/google/crypto/tink/proto/h3;

    .line 62
    invoke-static {}, Lcom/google/crypto/tink/proto/p;->ba()Lcom/google/crypto/tink/proto/p$b;

    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p2, p0}, Lcom/google/crypto/tink/proto/p$b;->v9(Lcom/google/crypto/tink/proto/a0;)Lcom/google/crypto/tink/proto/p$b;

    .line 69
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/proto/p$b;->x9(Lcom/google/crypto/tink/proto/h3;)Lcom/google/crypto/tink/proto/p$b;

    .line 72
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Lcom/google/crypto/tink/proto/p;

    .line 78
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 89
    invoke-static {}, Lcom/google/crypto/tink/aead/q;->g()Ljava/lang/String;

    .line 92
    const-string p0, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 94
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 97
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 99
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 102
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 108
    return-object p0
.end method

.method public static b(II)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "keySize",
            "ivSize"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/h0;->Z9()Lcom/google/crypto/tink/proto/h0$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/h0$b;->t9(I)Lcom/google/crypto/tink/proto/h0$b;

    .line 8
    invoke-static {}, Lcom/google/crypto/tink/proto/k0;->U9()Lcom/google/crypto/tink/proto/k0$b;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/proto/k0$b;->r9(I)Lcom/google/crypto/tink/proto/k0$b;

    .line 15
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/google/crypto/tink/proto/k0;

    .line 21
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/h0$b;->v9(Lcom/google/crypto/tink/proto/k0;)Lcom/google/crypto/tink/proto/h0$b;

    .line 24
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/google/crypto/tink/proto/h0;

    .line 30
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 41
    invoke-static {}, Lcom/google/crypto/tink/aead/y;->i()Ljava/lang/String;

    .line 44
    const-string p0, "type.googleapis.com/google.crypto.tink.AesEaxKey"

    .line 46
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 49
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 51
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 54
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 60
    return-object p0
.end method

.method public static c(I)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "keySize"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/v0;->X9()Lcom/google/crypto/tink/proto/v0$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/v0$b;->s9(I)Lcom/google/crypto/tink/proto/v0$b;

    .line 8
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/crypto/tink/proto/v0;

    .line 14
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 25
    invoke-static {}, Lcom/google/crypto/tink/aead/h0;->j()Ljava/lang/String;

    .line 28
    const-string p0, "type.googleapis.com/google.crypto.tink.AesGcmKey"

    .line 30
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 33
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 35
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 38
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 44
    return-object p0
.end method

.method public static d(Ljava/lang/String;Lcom/google/crypto/tink/proto/m5;)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "kekUri",
            "dekTemplate"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/b6;->aa()Lcom/google/crypto/tink/proto/b6$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/b6$b;->u9(Lcom/google/crypto/tink/proto/m5;)Lcom/google/crypto/tink/proto/b6$b;

    .line 8
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/b6$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/b6$b;

    .line 11
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/google/crypto/tink/proto/b6;

    .line 17
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 28
    invoke-static {}, Lcom/google/crypto/tink/aead/f1;->e()Ljava/lang/String;

    .line 31
    const-string p0, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey"

    .line 33
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 36
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->RAW:Lcom/google/crypto/tink/proto/e6;

    .line 38
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 41
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 47
    return-object p0
.end method
