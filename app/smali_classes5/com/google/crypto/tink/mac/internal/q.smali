.class public final Lcom/google/crypto/tink/mac/internal/q;
.super Ljava/lang/Object;
.source "HmacProtoSerialization.java"


# annotations
.annotation build Lcom/google/crypto/tink/a;
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Lx5/a;

.field private static final c:Lcom/google/crypto/tink/internal/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/h<",
            "Lcom/google/crypto/tink/proto/e6;",
            "Lcom/google/crypto/tink/mac/u$d;",
            ">;"
        }
    .end annotation
.end field

.field private static final d:Lcom/google/crypto/tink/internal/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/h<",
            "Lcom/google/crypto/tink/proto/x2;",
            "Lcom/google/crypto/tink/mac/u$c;",
            ">;"
        }
    .end annotation
.end field

.field private static final e:Lcom/google/crypto/tink/internal/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/i0<",
            "Lcom/google/crypto/tink/mac/u;",
            "Lcom/google/crypto/tink/internal/r0;",
            ">;"
        }
    .end annotation
.end field

.field private static final f:Lcom/google/crypto/tink/internal/h0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/h0<",
            "Lcom/google/crypto/tink/internal/r0;",
            ">;"
        }
    .end annotation
.end field

.field private static final g:Lcom/google/crypto/tink/internal/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/n<",
            "Lcom/google/crypto/tink/mac/m;",
            "Lcom/google/crypto/tink/internal/q0;",
            ">;"
        }
    .end annotation
.end field

.field private static final h:Lcom/google/crypto/tink/internal/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/m<",
            "Lcom/google/crypto/tink/internal/q0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const-string v0, "type.googleapis.com/google.crypto.tink.HmacKey"

    sput-object v0, Lcom/google/crypto/tink/mac/internal/q;->a:Ljava/lang/String;

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.HmacKey"

    .line 3
    invoke-static {v0}, Lcom/google/crypto/tink/internal/w0;->i(Ljava/lang/String;)Lx5/a;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/crypto/tink/mac/internal/q;->b:Lx5/a;

    .line 9
    invoke-static {}, Lcom/google/crypto/tink/internal/h;->a()Lcom/google/crypto/tink/internal/h$b;

    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/google/crypto/tink/proto/e6;->RAW:Lcom/google/crypto/tink/proto/e6;

    .line 15
    sget-object v3, Lcom/google/crypto/tink/mac/u$d;->e:Lcom/google/crypto/tink/mac/u$d;

    .line 17
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 20
    sget-object v2, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 22
    sget-object v3, Lcom/google/crypto/tink/mac/u$d;->b:Lcom/google/crypto/tink/mac/u$d;

    .line 24
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 27
    sget-object v2, Lcom/google/crypto/tink/proto/e6;->LEGACY:Lcom/google/crypto/tink/proto/e6;

    .line 29
    sget-object v3, Lcom/google/crypto/tink/mac/u$d;->d:Lcom/google/crypto/tink/mac/u$d;

    .line 31
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 34
    sget-object v2, Lcom/google/crypto/tink/proto/e6;->CRUNCHY:Lcom/google/crypto/tink/proto/e6;

    .line 36
    sget-object v3, Lcom/google/crypto/tink/mac/u$d;->c:Lcom/google/crypto/tink/mac/u$d;

    .line 38
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 41
    invoke-virtual {v1}, Lcom/google/crypto/tink/internal/h$b;->b()Lcom/google/crypto/tink/internal/h;

    .line 44
    move-result-object v1

    .line 45
    sput-object v1, Lcom/google/crypto/tink/mac/internal/q;->c:Lcom/google/crypto/tink/internal/h;

    .line 47
    invoke-static {}, Lcom/google/crypto/tink/internal/h;->a()Lcom/google/crypto/tink/internal/h$b;

    .line 50
    move-result-object v1

    .line 51
    sget-object v2, Lcom/google/crypto/tink/proto/x2;->SHA1:Lcom/google/crypto/tink/proto/x2;

    .line 53
    sget-object v3, Lcom/google/crypto/tink/mac/u$c;->b:Lcom/google/crypto/tink/mac/u$c;

    .line 55
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 58
    sget-object v2, Lcom/google/crypto/tink/proto/x2;->SHA224:Lcom/google/crypto/tink/proto/x2;

    .line 60
    sget-object v3, Lcom/google/crypto/tink/mac/u$c;->c:Lcom/google/crypto/tink/mac/u$c;

    .line 62
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 65
    sget-object v2, Lcom/google/crypto/tink/proto/x2;->SHA256:Lcom/google/crypto/tink/proto/x2;

    .line 67
    sget-object v3, Lcom/google/crypto/tink/mac/u$c;->d:Lcom/google/crypto/tink/mac/u$c;

    .line 69
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 72
    sget-object v2, Lcom/google/crypto/tink/proto/x2;->SHA384:Lcom/google/crypto/tink/proto/x2;

    .line 74
    sget-object v3, Lcom/google/crypto/tink/mac/u$c;->e:Lcom/google/crypto/tink/mac/u$c;

    .line 76
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 79
    sget-object v2, Lcom/google/crypto/tink/proto/x2;->SHA512:Lcom/google/crypto/tink/proto/x2;

    .line 81
    sget-object v3, Lcom/google/crypto/tink/mac/u$c;->f:Lcom/google/crypto/tink/mac/u$c;

    .line 83
    invoke-virtual {v1, v2, v3}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 86
    invoke-virtual {v1}, Lcom/google/crypto/tink/internal/h$b;->b()Lcom/google/crypto/tink/internal/h;

    .line 89
    move-result-object v1

    .line 90
    sput-object v1, Lcom/google/crypto/tink/mac/internal/q;->d:Lcom/google/crypto/tink/internal/h;

    .line 92
    new-instance v1, Lcom/google/crypto/tink/mac/internal/m;

    .line 94
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 97
    const-class v2, Lcom/google/crypto/tink/mac/u;

    .line 99
    const-class v3, Lcom/google/crypto/tink/internal/r0;

    .line 101
    invoke-static {v1, v2, v3}, Lcom/google/crypto/tink/internal/i0;->a(Lcom/google/crypto/tink/internal/i0$b;Ljava/lang/Class;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/i0;

    .line 104
    move-result-object v1

    .line 105
    sput-object v1, Lcom/google/crypto/tink/mac/internal/q;->e:Lcom/google/crypto/tink/internal/i0;

    .line 107
    new-instance v1, Lcom/google/crypto/tink/mac/internal/n;

    .line 109
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 112
    invoke-static {v1, v0, v3}, Lcom/google/crypto/tink/internal/h0;->a(Lcom/google/crypto/tink/internal/h0$b;Lx5/a;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/h0;

    .line 115
    move-result-object v1

    .line 116
    sput-object v1, Lcom/google/crypto/tink/mac/internal/q;->f:Lcom/google/crypto/tink/internal/h0;

    .line 118
    new-instance v1, Lcom/google/crypto/tink/mac/internal/o;

    .line 120
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 123
    const-class v2, Lcom/google/crypto/tink/mac/m;

    .line 125
    const-class v3, Lcom/google/crypto/tink/internal/q0;

    .line 127
    invoke-static {v1, v2, v3}, Lcom/google/crypto/tink/internal/n;->a(Lcom/google/crypto/tink/internal/n$b;Ljava/lang/Class;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/n;

    .line 130
    move-result-object v1

    .line 131
    sput-object v1, Lcom/google/crypto/tink/mac/internal/q;->g:Lcom/google/crypto/tink/internal/n;

    .line 133
    new-instance v1, Lcom/google/crypto/tink/mac/internal/p;

    .line 135
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 138
    invoke-static {v1, v0, v3}, Lcom/google/crypto/tink/internal/m;->a(Lcom/google/crypto/tink/internal/m$b;Lx5/a;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/m;

    .line 141
    move-result-object v0

    .line 142
    sput-object v0, Lcom/google/crypto/tink/mac/internal/q;->h:Lcom/google/crypto/tink/internal/m;

    .line 144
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

.method public static synthetic a(Lcom/google/crypto/tink/mac/u;)Lcom/google/crypto/tink/internal/r0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/mac/internal/q;->k(Lcom/google/crypto/tink/mac/u;)Lcom/google/crypto/tink/internal/r0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/google/crypto/tink/internal/r0;)Lcom/google/crypto/tink/mac/u;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/mac/internal/q;->g(Lcom/google/crypto/tink/internal/r0;)Lcom/google/crypto/tink/mac/u;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/mac/m;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/mac/internal/q;->f(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/mac/m;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/google/crypto/tink/mac/m;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/mac/internal/q;->j(Lcom/google/crypto/tink/mac/m;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static e(Lcom/google/crypto/tink/mac/u;)Lcom/google/crypto/tink/proto/k3;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "parameters"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/k3;->Y9()Lcom/google/crypto/tink/proto/k3$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/u;->c()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/k3$b;->u9(I)Lcom/google/crypto/tink/proto/k3$b;

    .line 12
    sget-object v1, Lcom/google/crypto/tink/mac/internal/q;->d:Lcom/google/crypto/tink/internal/h;

    .line 14
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/u;->d()Lcom/google/crypto/tink/mac/u$c;

    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/google/crypto/tink/proto/x2;

    .line 24
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/k3$b;->s9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/k3$b;

    .line 27
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/google/crypto/tink/proto/k3;

    .line 33
    return-object p0
.end method

.method private static f(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/mac/m;
    .locals 4
    .param p1    # Lcom/google/crypto/tink/w1;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "serialization",
            "access"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->f()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "type.googleapis.com/google.crypto.tink.HmacKey"

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    :try_start_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/u0;->d()Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Lcom/google/crypto/tink/proto/g3;->ha(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/g3;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/g3;->getVersion()I

    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 31
    invoke-static {}, Lcom/google/crypto/tink/mac/u;->b()Lcom/google/crypto/tink/mac/u$b;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/g3;->c()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/u;->size()I

    .line 42
    move-result v2

    .line 43
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/mac/u$b;->c(I)Lcom/google/crypto/tink/mac/u$b;

    .line 46
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/g3;->getParams()Lcom/google/crypto/tink/proto/k3;

    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2}, Lcom/google/crypto/tink/proto/k3;->T0()I

    .line 53
    move-result v2

    .line 54
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/mac/u$b;->d(I)Lcom/google/crypto/tink/mac/u$b;

    .line 57
    sget-object v2, Lcom/google/crypto/tink/mac/internal/q;->d:Lcom/google/crypto/tink/internal/h;

    .line 59
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/g3;->getParams()Lcom/google/crypto/tink/proto/k3;

    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v3}, Lcom/google/crypto/tink/proto/k3;->G()Lcom/google/crypto/tink/proto/x2;

    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v2, v3}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Lcom/google/crypto/tink/mac/u$c;

    .line 73
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/mac/u$b;->b(Lcom/google/crypto/tink/mac/u$c;)Lcom/google/crypto/tink/mac/u$b;

    .line 76
    sget-object v2, Lcom/google/crypto/tink/mac/internal/q;->c:Lcom/google/crypto/tink/internal/h;

    .line 78
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->e()Lcom/google/crypto/tink/proto/e6;

    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v2, v3}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Lcom/google/crypto/tink/mac/u$d;

    .line 88
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/mac/u$b;->e(Lcom/google/crypto/tink/mac/u$d;)Lcom/google/crypto/tink/mac/u$b;

    .line 91
    invoke-virtual {v1}, Lcom/google/crypto/tink/mac/u$b;->a()Lcom/google/crypto/tink/mac/u;

    .line 94
    move-result-object v1

    .line 95
    invoke-static {}, Lcom/google/crypto/tink/mac/m;->f()Lcom/google/crypto/tink/mac/m$b;

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v2, v1}, Lcom/google/crypto/tink/mac/m$b;->e(Lcom/google/crypto/tink/mac/u;)Lcom/google/crypto/tink/mac/m$b;

    .line 102
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/g3;->c()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/u;->v0()[B

    .line 109
    move-result-object v0

    .line 110
    invoke-static {p1}, Lcom/google/crypto/tink/w1;->b(Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/w1;

    .line 113
    invoke-static {v0, p1}, Lx5/c;->a([BLcom/google/crypto/tink/w1;)Lx5/c;

    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v2, p1}, Lcom/google/crypto/tink/mac/m$b;->d(Lx5/c;)Lcom/google/crypto/tink/mac/m$b;

    .line 120
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->c()Ljava/lang/Integer;

    .line 123
    move-result-object p0

    .line 124
    invoke-virtual {v2, p0}, Lcom/google/crypto/tink/mac/m$b;->c(Ljava/lang/Integer;)Lcom/google/crypto/tink/mac/m$b;

    .line 127
    invoke-virtual {v2}, Lcom/google/crypto/tink/mac/m$b;->a()Lcom/google/crypto/tink/mac/m;

    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 134
    const-string p1, "Only version 0 keys are accepted"

    .line 136
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 139
    throw p0
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    :catch_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 142
    const-string p1, "Parsing HmacKey failed"

    .line 144
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 147
    throw p0

    .line 148
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 150
    const-string p1, "Wrong type URL in call to HmacProtoSerialization.parseKey"

    .line 152
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 155
    throw p0
.end method

.method private static g(Lcom/google/crypto/tink/internal/r0;)Lcom/google/crypto/tink/mac/u;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "serialization"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.HmacKey"

    .line 3
    invoke-static {p0, v0}, Lcom/google/crypto/tink/aead/n1;->a(Lcom/google/crypto/tink/internal/r0;Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    :try_start_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/r0;->e()Lcom/google/crypto/tink/proto/m5;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/m5;->getValue()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/u0;->d()Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Lcom/google/crypto/tink/proto/h3;->ha(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/h3;

    .line 24
    move-result-object v0
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/h3;->getVersion()I

    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 31
    invoke-static {}, Lcom/google/crypto/tink/mac/u;->b()Lcom/google/crypto/tink/mac/u$b;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/h3;->d()I

    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/mac/u$b;->c(I)Lcom/google/crypto/tink/mac/u$b;

    .line 42
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/h3;->getParams()Lcom/google/crypto/tink/proto/k3;

    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Lcom/google/crypto/tink/proto/k3;->T0()I

    .line 49
    move-result v2

    .line 50
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/mac/u$b;->d(I)Lcom/google/crypto/tink/mac/u$b;

    .line 53
    sget-object v2, Lcom/google/crypto/tink/mac/internal/q;->d:Lcom/google/crypto/tink/internal/h;

    .line 55
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/h3;->getParams()Lcom/google/crypto/tink/proto/k3;

    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/k3;->G()Lcom/google/crypto/tink/proto/x2;

    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v2, v0}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lcom/google/crypto/tink/mac/u$c;

    .line 69
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/mac/u$b;->b(Lcom/google/crypto/tink/mac/u$c;)Lcom/google/crypto/tink/mac/u$b;

    .line 72
    sget-object v0, Lcom/google/crypto/tink/mac/internal/q;->c:Lcom/google/crypto/tink/internal/h;

    .line 74
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/r0;->e()Lcom/google/crypto/tink/proto/m5;

    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lcom/google/crypto/tink/proto/m5;->e0()Lcom/google/crypto/tink/proto/e6;

    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 85
    move-result-object p0

    .line 86
    check-cast p0, Lcom/google/crypto/tink/mac/u$d;

    .line 88
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/mac/u$b;->e(Lcom/google/crypto/tink/mac/u$d;)Lcom/google/crypto/tink/mac/u$b;

    .line 91
    invoke-virtual {v1}, Lcom/google/crypto/tink/mac/u$b;->a()Lcom/google/crypto/tink/mac/u;

    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    .line 100
    const-string v2, "Parsing HmacParameters failed: unknown Version "

    .line 102
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 105
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/h3;->getVersion()I

    .line 108
    move-result v0

    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    move-result-object v0

    .line 116
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 119
    throw p0

    .line 120
    :catch_0
    move-exception p0

    .line 121
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 123
    const-string v1, "Parsing HmacParameters failed: "

    .line 125
    invoke-direct {v0, v1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 128
    throw v0

    .line 129
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 131
    new-instance v1, Ljava/lang/StringBuilder;

    .line 133
    const-string v2, "Wrong type URL in call to HmacProtoSerialization.parseParameters: "

    .line 135
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    invoke-static {p0, v1}, Lcom/google/crypto/tink/aead/m1;->a(Lcom/google/crypto/tink/internal/r0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 141
    move-result-object p0

    .line 142
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 145
    throw v0
.end method

.method public static h()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/internal/f0;->c()Lcom/google/crypto/tink/internal/f0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/crypto/tink/mac/internal/q;->i(Lcom/google/crypto/tink/internal/f0;)V

    .line 8
    return-void
.end method

.method public static i(Lcom/google/crypto/tink/internal/f0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "registry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/mac/internal/q;->e:Lcom/google/crypto/tink/internal/i0;

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->o(Lcom/google/crypto/tink/internal/i0;)V

    .line 6
    sget-object v0, Lcom/google/crypto/tink/mac/internal/q;->f:Lcom/google/crypto/tink/internal/h0;

    .line 8
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->n(Lcom/google/crypto/tink/internal/h0;)V

    .line 11
    sget-object v0, Lcom/google/crypto/tink/mac/internal/q;->g:Lcom/google/crypto/tink/internal/n;

    .line 13
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->m(Lcom/google/crypto/tink/internal/n;)V

    .line 16
    sget-object v0, Lcom/google/crypto/tink/mac/internal/q;->h:Lcom/google/crypto/tink/internal/m;

    .line 18
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->l(Lcom/google/crypto/tink/internal/m;)V

    .line 21
    return-void
.end method

.method private static j(Lcom/google/crypto/tink/mac/m;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;
    .locals 3
    .param p1    # Lcom/google/crypto/tink/w1;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "access"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/g3;->ca()Lcom/google/crypto/tink/proto/g3$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/m;->i()Lcom/google/crypto/tink/mac/u;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lcom/google/crypto/tink/mac/internal/q;->e(Lcom/google/crypto/tink/mac/u;)Lcom/google/crypto/tink/proto/k3;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/g3$b;->w9(Lcom/google/crypto/tink/proto/k3;)Lcom/google/crypto/tink/proto/g3$b;

    .line 16
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/m;->g()Lx5/c;

    .line 19
    move-result-object v1

    .line 20
    invoke-static {p1}, Lcom/google/crypto/tink/w1;->b(Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/w1;

    .line 23
    invoke-virtual {v1, p1}, Lx5/c;->e(Lcom/google/crypto/tink/w1;)[B

    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/u;->w([B)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/g3$b;->u9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/g3$b;

    .line 34
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/google/crypto/tink/proto/g3;

    .line 40
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 43
    move-result-object p1

    .line 44
    sget-object v0, Lcom/google/crypto/tink/proto/j5$c;->SYMMETRIC:Lcom/google/crypto/tink/proto/j5$c;

    .line 46
    sget-object v1, Lcom/google/crypto/tink/mac/internal/q;->c:Lcom/google/crypto/tink/internal/h;

    .line 48
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/m;->i()Lcom/google/crypto/tink/mac/u;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Lcom/google/crypto/tink/mac/u;->g()Lcom/google/crypto/tink/mac/u$d;

    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lcom/google/crypto/tink/proto/e6;

    .line 62
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/m;->b()Ljava/lang/Integer;

    .line 65
    move-result-object p0

    .line 66
    const-string v2, "type.googleapis.com/google.crypto.tink.HmacKey"

    .line 68
    invoke-static {v2, p1, v0, v1, p0}, Lcom/google/crypto/tink/internal/q0;->b(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/proto/j5$c;Lcom/google/crypto/tink/proto/e6;Ljava/lang/Integer;)Lcom/google/crypto/tink/internal/q0;

    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method private static k(Lcom/google/crypto/tink/mac/u;)Lcom/google/crypto/tink/internal/r0;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "parameters"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "type.googleapis.com/google.crypto.tink.HmacKey"

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 10
    invoke-static {}, Lcom/google/crypto/tink/proto/h3;->ca()Lcom/google/crypto/tink/proto/h3$b;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {p0}, Lcom/google/crypto/tink/mac/internal/q;->e(Lcom/google/crypto/tink/mac/u;)Lcom/google/crypto/tink/proto/k3;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/h3$b;->w9(Lcom/google/crypto/tink/proto/k3;)Lcom/google/crypto/tink/proto/h3$b;

    .line 21
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/u;->e()I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/h3$b;->u9(I)Lcom/google/crypto/tink/proto/h3$b;

    .line 28
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/google/crypto/tink/proto/h3;

    .line 34
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 41
    sget-object v1, Lcom/google/crypto/tink/mac/internal/q;->c:Lcom/google/crypto/tink/internal/h;

    .line 43
    invoke-virtual {p0}, Lcom/google/crypto/tink/mac/u;->g()Lcom/google/crypto/tink/mac/u$d;

    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lcom/google/crypto/tink/proto/e6;

    .line 53
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 56
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 62
    invoke-static {p0}, Lcom/google/crypto/tink/internal/r0;->c(Lcom/google/crypto/tink/proto/m5;)Lcom/google/crypto/tink/internal/r0;

    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
