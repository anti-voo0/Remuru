.class public final Lcom/google/crypto/tink/streamingaead/i0;
.super Ljava/lang/Object;
.source "StreamingAeadKeyTemplates.java"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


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
    .locals 6

    .prologue
    .line 1
    sget-object v1, Lcom/google/crypto/tink/proto/x2;->SHA256:Lcom/google/crypto/tink/proto/x2;

    .line 3
    const/16 v4, 0x20

    .line 5
    const/16 v5, 0x1000

    .line 7
    const/16 v0, 0x10

    .line 9
    const/16 v2, 0x10

    .line 11
    move-object v3, v1

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/streamingaead/i0;->a(ILcom/google/crypto/tink/proto/x2;ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/google/crypto/tink/streamingaead/i0;->a:Lcom/google/crypto/tink/proto/m5;

    .line 18
    const/high16 v5, 0x100000

    .line 20
    const/16 v0, 0x10

    .line 22
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/streamingaead/i0;->a(ILcom/google/crypto/tink/proto/x2;ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/google/crypto/tink/streamingaead/i0;->b:Lcom/google/crypto/tink/proto/m5;

    .line 28
    const/16 v5, 0x1000

    .line 30
    const/16 v0, 0x20

    .line 32
    const/16 v2, 0x20

    .line 34
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/streamingaead/i0;->a(ILcom/google/crypto/tink/proto/x2;ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lcom/google/crypto/tink/streamingaead/i0;->c:Lcom/google/crypto/tink/proto/m5;

    .line 40
    const/high16 v5, 0x100000

    .line 42
    const/16 v0, 0x20

    .line 44
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/streamingaead/i0;->a(ILcom/google/crypto/tink/proto/x2;ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lcom/google/crypto/tink/streamingaead/i0;->d:Lcom/google/crypto/tink/proto/m5;

    .line 50
    const/16 v0, 0x10

    .line 52
    const/16 v2, 0x1000

    .line 54
    invoke-static {v0, v1, v0, v2}, Lcom/google/crypto/tink/streamingaead/i0;->b(ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 57
    move-result-object v3

    .line 58
    sput-object v3, Lcom/google/crypto/tink/streamingaead/i0;->e:Lcom/google/crypto/tink/proto/m5;

    .line 60
    const/high16 v3, 0x100000

    .line 62
    invoke-static {v0, v1, v0, v3}, Lcom/google/crypto/tink/streamingaead/i0;->b(ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lcom/google/crypto/tink/streamingaead/i0;->f:Lcom/google/crypto/tink/proto/m5;

    .line 68
    const/16 v0, 0x20

    .line 70
    invoke-static {v0, v1, v0, v2}, Lcom/google/crypto/tink/streamingaead/i0;->b(ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 73
    move-result-object v2

    .line 74
    sput-object v2, Lcom/google/crypto/tink/streamingaead/i0;->g:Lcom/google/crypto/tink/proto/m5;

    .line 76
    invoke-static {v0, v1, v0, v3}, Lcom/google/crypto/tink/streamingaead/i0;->b(ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;

    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lcom/google/crypto/tink/streamingaead/i0;->h:Lcom/google/crypto/tink/proto/m5;

    .line 82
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

.method public static a(ILcom/google/crypto/tink/proto/x2;ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "mainKeySize",
            "hkdfHashType",
            "derivedKeySize",
            "macHashType",
            "tagSize",
            "ciphertextSegmentSize"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/k3;->Y9()Lcom/google/crypto/tink/proto/k3$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, Lcom/google/crypto/tink/proto/k3$b;->s9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/k3$b;

    .line 8
    invoke-virtual {v0, p4}, Lcom/google/crypto/tink/proto/k3$b;->u9(I)Lcom/google/crypto/tink/proto/k3$b;

    .line 11
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 14
    move-result-object p3

    .line 15
    check-cast p3, Lcom/google/crypto/tink/proto/k3;

    .line 17
    invoke-static {}, Lcom/google/crypto/tink/proto/x;->ga()Lcom/google/crypto/tink/proto/x$b;

    .line 20
    move-result-object p4

    .line 21
    invoke-virtual {p4, p5}, Lcom/google/crypto/tink/proto/x$b;->v9(I)Lcom/google/crypto/tink/proto/x$b;

    .line 24
    invoke-virtual {p4, p2}, Lcom/google/crypto/tink/proto/x$b;->w9(I)Lcom/google/crypto/tink/proto/x$b;

    .line 27
    invoke-virtual {p4, p1}, Lcom/google/crypto/tink/proto/x$b;->x9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/x$b;

    .line 30
    invoke-virtual {p4, p3}, Lcom/google/crypto/tink/proto/x$b;->A9(Lcom/google/crypto/tink/proto/k3;)Lcom/google/crypto/tink/proto/x$b;

    .line 33
    invoke-virtual {p4}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lcom/google/crypto/tink/proto/x;

    .line 39
    invoke-static {}, Lcom/google/crypto/tink/proto/u;->ca()Lcom/google/crypto/tink/proto/u$b;

    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/proto/u$b;->w9(Lcom/google/crypto/tink/proto/x;)Lcom/google/crypto/tink/proto/u$b;

    .line 46
    invoke-virtual {p2, p0}, Lcom/google/crypto/tink/proto/u$b;->u9(I)Lcom/google/crypto/tink/proto/u$b;

    .line 49
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Lcom/google/crypto/tink/proto/u;

    .line 55
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 66
    invoke-static {}, Lcom/google/crypto/tink/streamingaead/g;->k()Ljava/lang/String;

    .line 69
    const-string p0, "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey"

    .line 71
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 74
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->RAW:Lcom/google/crypto/tink/proto/e6;

    .line 76
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 79
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 85
    return-object p0
.end method

.method public static b(ILcom/google/crypto/tink/proto/x2;II)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "mainKeySize",
            "hkdfHashType",
            "derivedKeySize",
            "ciphertextSegmentSize"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/s0;->ba()Lcom/google/crypto/tink/proto/s0$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, Lcom/google/crypto/tink/proto/s0$b;->t9(I)Lcom/google/crypto/tink/proto/s0$b;

    .line 8
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/proto/s0$b;->u9(I)Lcom/google/crypto/tink/proto/s0$b;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/s0$b;->v9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/s0$b;

    .line 14
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/google/crypto/tink/proto/s0;

    .line 20
    invoke-static {}, Lcom/google/crypto/tink/proto/p0;->ca()Lcom/google/crypto/tink/proto/p0$b;

    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2, p0}, Lcom/google/crypto/tink/proto/p0$b;->u9(I)Lcom/google/crypto/tink/proto/p0$b;

    .line 27
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/proto/p0$b;->w9(Lcom/google/crypto/tink/proto/s0;)Lcom/google/crypto/tink/proto/p0$b;

    .line 30
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Lcom/google/crypto/tink/proto/p0;

    .line 36
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 47
    invoke-static {}, Lcom/google/crypto/tink/streamingaead/p;->l()Ljava/lang/String;

    .line 50
    const-string p0, "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey"

    .line 52
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 55
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->RAW:Lcom/google/crypto/tink/proto/e6;

    .line 57
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 60
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 66
    return-object p0
.end method
