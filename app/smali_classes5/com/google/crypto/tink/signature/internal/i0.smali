.class public final Lcom/google/crypto/tink/signature/internal/i0;
.super Ljava/lang/Object;
.source "RsaSsaPssProtoSerialization.java"


# annotations
.annotation build Lcom/google/crypto/tink/a;
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Lx5/a;

.field private static final c:Ljava/lang/String;

.field private static final d:Lx5/a;

.field private static final e:Lcom/google/crypto/tink/internal/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/i0<",
            "Lcom/google/crypto/tink/signature/y0;",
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
            "Lcom/google/crypto/tink/signature/a1;",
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

.field private static final i:Lcom/google/crypto/tink/internal/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/n<",
            "Lcom/google/crypto/tink/signature/z0;",
            "Lcom/google/crypto/tink/internal/q0;",
            ">;"
        }
    .end annotation
.end field

.field private static final j:Lcom/google/crypto/tink/internal/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/m<",
            "Lcom/google/crypto/tink/internal/q0;",
            ">;"
        }
    .end annotation
.end field

.field private static final k:Lcom/google/crypto/tink/internal/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/h<",
            "Lcom/google/crypto/tink/proto/e6;",
            "Lcom/google/crypto/tink/signature/y0$d;",
            ">;"
        }
    .end annotation
.end field

.field private static final l:Lcom/google/crypto/tink/internal/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/h<",
            "Lcom/google/crypto/tink/proto/x2;",
            "Lcom/google/crypto/tink/signature/y0$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    const-string v0, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey"

    sput-object v0, Lcom/google/crypto/tink/signature/internal/i0;->a:Ljava/lang/String;

    const-string v0, "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey"

    sput-object v0, Lcom/google/crypto/tink/signature/internal/i0;->c:Ljava/lang/String;

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey"

    .line 3
    invoke-static {v0}, Lcom/google/crypto/tink/internal/w0;->i(Ljava/lang/String;)Lx5/a;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/crypto/tink/signature/internal/i0;->b:Lx5/a;

    .line 9
    const-string v1, "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey"

    .line 11
    invoke-static {v1}, Lcom/google/crypto/tink/internal/w0;->i(Ljava/lang/String;)Lx5/a;

    .line 14
    move-result-object v1

    .line 15
    sput-object v1, Lcom/google/crypto/tink/signature/internal/i0;->d:Lx5/a;

    .line 17
    new-instance v2, Lcom/google/crypto/tink/signature/internal/c0;

    .line 19
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 22
    const-class v3, Lcom/google/crypto/tink/signature/y0;

    .line 24
    const-class v4, Lcom/google/crypto/tink/internal/r0;

    .line 26
    invoke-static {v2, v3, v4}, Lcom/google/crypto/tink/internal/i0;->a(Lcom/google/crypto/tink/internal/i0$b;Ljava/lang/Class;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/i0;

    .line 29
    move-result-object v2

    .line 30
    sput-object v2, Lcom/google/crypto/tink/signature/internal/i0;->e:Lcom/google/crypto/tink/internal/i0;

    .line 32
    new-instance v2, Lcom/google/crypto/tink/signature/internal/d0;

    .line 34
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 37
    invoke-static {v2, v0, v4}, Lcom/google/crypto/tink/internal/h0;->a(Lcom/google/crypto/tink/internal/h0$b;Lx5/a;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/h0;

    .line 40
    move-result-object v2

    .line 41
    sput-object v2, Lcom/google/crypto/tink/signature/internal/i0;->f:Lcom/google/crypto/tink/internal/h0;

    .line 43
    new-instance v2, Lcom/google/crypto/tink/signature/internal/e0;

    .line 45
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 48
    const-class v3, Lcom/google/crypto/tink/signature/a1;

    .line 50
    const-class v4, Lcom/google/crypto/tink/internal/q0;

    .line 52
    invoke-static {v2, v3, v4}, Lcom/google/crypto/tink/internal/n;->a(Lcom/google/crypto/tink/internal/n$b;Ljava/lang/Class;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/n;

    .line 55
    move-result-object v2

    .line 56
    sput-object v2, Lcom/google/crypto/tink/signature/internal/i0;->g:Lcom/google/crypto/tink/internal/n;

    .line 58
    new-instance v2, Lcom/google/crypto/tink/signature/internal/f0;

    .line 60
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 63
    invoke-static {v2, v1, v4}, Lcom/google/crypto/tink/internal/m;->a(Lcom/google/crypto/tink/internal/m$b;Lx5/a;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/m;

    .line 66
    move-result-object v1

    .line 67
    sput-object v1, Lcom/google/crypto/tink/signature/internal/i0;->h:Lcom/google/crypto/tink/internal/m;

    .line 69
    new-instance v1, Lcom/google/crypto/tink/signature/internal/g0;

    .line 71
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 74
    const-class v2, Lcom/google/crypto/tink/signature/z0;

    .line 76
    invoke-static {v1, v2, v4}, Lcom/google/crypto/tink/internal/n;->a(Lcom/google/crypto/tink/internal/n$b;Ljava/lang/Class;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/n;

    .line 79
    move-result-object v1

    .line 80
    sput-object v1, Lcom/google/crypto/tink/signature/internal/i0;->i:Lcom/google/crypto/tink/internal/n;

    .line 82
    new-instance v1, Lcom/google/crypto/tink/signature/internal/h0;

    .line 84
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 87
    invoke-static {v1, v0, v4}, Lcom/google/crypto/tink/internal/m;->a(Lcom/google/crypto/tink/internal/m$b;Lx5/a;Ljava/lang/Class;)Lcom/google/crypto/tink/internal/m;

    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Lcom/google/crypto/tink/signature/internal/i0;->j:Lcom/google/crypto/tink/internal/m;

    .line 93
    invoke-static {}, Lcom/google/crypto/tink/internal/h;->a()Lcom/google/crypto/tink/internal/h$b;

    .line 96
    move-result-object v0

    .line 97
    sget-object v1, Lcom/google/crypto/tink/proto/e6;->RAW:Lcom/google/crypto/tink/proto/e6;

    .line 99
    sget-object v2, Lcom/google/crypto/tink/signature/y0$d;->e:Lcom/google/crypto/tink/signature/y0$d;

    .line 101
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 104
    sget-object v1, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 106
    sget-object v2, Lcom/google/crypto/tink/signature/y0$d;->b:Lcom/google/crypto/tink/signature/y0$d;

    .line 108
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 111
    sget-object v1, Lcom/google/crypto/tink/proto/e6;->CRUNCHY:Lcom/google/crypto/tink/proto/e6;

    .line 113
    sget-object v2, Lcom/google/crypto/tink/signature/y0$d;->c:Lcom/google/crypto/tink/signature/y0$d;

    .line 115
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 118
    sget-object v1, Lcom/google/crypto/tink/proto/e6;->LEGACY:Lcom/google/crypto/tink/proto/e6;

    .line 120
    sget-object v2, Lcom/google/crypto/tink/signature/y0$d;->d:Lcom/google/crypto/tink/signature/y0$d;

    .line 122
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 125
    invoke-virtual {v0}, Lcom/google/crypto/tink/internal/h$b;->b()Lcom/google/crypto/tink/internal/h;

    .line 128
    move-result-object v0

    .line 129
    sput-object v0, Lcom/google/crypto/tink/signature/internal/i0;->k:Lcom/google/crypto/tink/internal/h;

    .line 131
    invoke-static {}, Lcom/google/crypto/tink/internal/h;->a()Lcom/google/crypto/tink/internal/h$b;

    .line 134
    move-result-object v0

    .line 135
    sget-object v1, Lcom/google/crypto/tink/proto/x2;->SHA256:Lcom/google/crypto/tink/proto/x2;

    .line 137
    sget-object v2, Lcom/google/crypto/tink/signature/y0$c;->b:Lcom/google/crypto/tink/signature/y0$c;

    .line 139
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 142
    sget-object v1, Lcom/google/crypto/tink/proto/x2;->SHA384:Lcom/google/crypto/tink/proto/x2;

    .line 144
    sget-object v2, Lcom/google/crypto/tink/signature/y0$c;->c:Lcom/google/crypto/tink/signature/y0$c;

    .line 146
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 149
    sget-object v1, Lcom/google/crypto/tink/proto/x2;->SHA512:Lcom/google/crypto/tink/proto/x2;

    .line 151
    sget-object v2, Lcom/google/crypto/tink/signature/y0$c;->d:Lcom/google/crypto/tink/signature/y0$c;

    .line 153
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/internal/h$b;->a(Ljava/lang/Enum;Ljava/lang/Object;)Lcom/google/crypto/tink/internal/h$b;

    .line 156
    invoke-virtual {v0}, Lcom/google/crypto/tink/internal/h$b;->b()Lcom/google/crypto/tink/internal/h;

    .line 159
    move-result-object v0

    .line 160
    sput-object v0, Lcom/google/crypto/tink/signature/internal/i0;->l:Lcom/google/crypto/tink/internal/h;

    .line 162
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

.method public static synthetic a(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/signature/a1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->o(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/signature/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/google/crypto/tink/internal/r0;)Lcom/google/crypto/tink/signature/y0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/signature/internal/i0;->m(Lcom/google/crypto/tink/internal/r0;)Lcom/google/crypto/tink/signature/y0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/internal/r0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/signature/internal/i0;->r(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/internal/r0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/google/crypto/tink/signature/a1;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->t(Lcom/google/crypto/tink/signature/a1;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/signature/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->n(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/signature/z0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/google/crypto/tink/signature/z0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->s(Lcom/google/crypto/tink/signature/z0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static g(Lcom/google/crypto/tink/shaded/protobuf/u;)Ljava/math/BigInteger;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "data"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/u;->v0()[B

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/crypto/tink/internal/a;->a([B)Ljava/math/BigInteger;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static h(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/w1;)Lx5/b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "data",
            "access"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/u;->v0()[B

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/crypto/tink/internal/a;->a([B)Ljava/math/BigInteger;

    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0, p1}, Lx5/b;->b(Ljava/math/BigInteger;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "i"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/internal/a;->b(Ljava/math/BigInteger;)[B

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/u;->w([B)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static j(Lx5/b;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "i",
            "access"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static k(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/proto/a7;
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
    invoke-static {}, Lcom/google/crypto/tink/proto/a7;->ca()Lcom/google/crypto/tink/proto/a7$b;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/google/crypto/tink/signature/internal/i0;->l:Lcom/google/crypto/tink/internal/h;

    .line 7
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/y0;->g()Lcom/google/crypto/tink/signature/y0$c;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lcom/google/crypto/tink/proto/x2;

    .line 17
    invoke-virtual {v0, v2}, Lcom/google/crypto/tink/proto/a7$b;->w9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/a7$b;

    .line 20
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/y0;->c()Lcom/google/crypto/tink/signature/y0$c;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/google/crypto/tink/proto/x2;

    .line 30
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/a7$b;->t9(Lcom/google/crypto/tink/proto/x2;)Lcom/google/crypto/tink/proto/a7$b;

    .line 33
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/y0;->f()I

    .line 36
    move-result p0

    .line 37
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/a7$b;->v9(I)Lcom/google/crypto/tink/proto/a7$b;

    .line 40
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/google/crypto/tink/proto/a7;

    .line 46
    return-object p0
.end method

.method private static l(Lcom/google/crypto/tink/signature/a1;)Lcom/google/crypto/tink/proto/e7;
    .locals 2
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
    invoke-static {}, Lcom/google/crypto/tink/proto/e7;->fa()Lcom/google/crypto/tink/proto/e7$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/a1;->i()Lcom/google/crypto/tink/signature/y0;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->k(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/proto/a7;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/e7$b;->y9(Lcom/google/crypto/tink/proto/a7;)Lcom/google/crypto/tink/proto/e7$b;

    .line 16
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/a1;->g()Ljava/math/BigInteger;

    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/e7$b;->w9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/e7$b;

    .line 27
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/a1;->i()Lcom/google/crypto/tink/signature/y0;

    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/y0;->e()Ljava/math/BigInteger;

    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/e7$b;->v9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/e7$b;

    .line 42
    const/4 p0, 0x0

    .line 43
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/e7$b;->z9(I)Lcom/google/crypto/tink/proto/e7$b;

    .line 46
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lcom/google/crypto/tink/proto/e7;

    .line 52
    return-object p0
.end method

.method private static m(Lcom/google/crypto/tink/internal/r0;)Lcom/google/crypto/tink/signature/y0;
    .locals 4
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
    const-string v0, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey"

    .line 3
    invoke-static {p0, v0}, Lcom/google/crypto/tink/aead/n1;->a(Lcom/google/crypto/tink/internal/r0;Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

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
    invoke-static {v0, v1}, Lcom/google/crypto/tink/proto/y6;->ha(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/y6;

    .line 24
    move-result-object v0
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    invoke-static {}, Lcom/google/crypto/tink/signature/y0;->b()Lcom/google/crypto/tink/signature/y0$b;

    .line 28
    move-result-object v1

    .line 29
    sget-object v2, Lcom/google/crypto/tink/signature/internal/i0;->l:Lcom/google/crypto/tink/internal/h;

    .line 31
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/y6;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3}, Lcom/google/crypto/tink/proto/a7;->o6()Lcom/google/crypto/tink/proto/x2;

    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lcom/google/crypto/tink/signature/y0$c;

    .line 45
    invoke-virtual {v1, v3}, Lcom/google/crypto/tink/signature/y0$b;->f(Lcom/google/crypto/tink/signature/y0$c;)Lcom/google/crypto/tink/signature/y0$b;

    .line 48
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/y6;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Lcom/google/crypto/tink/proto/a7;->N5()Lcom/google/crypto/tink/proto/x2;

    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lcom/google/crypto/tink/signature/y0$c;

    .line 62
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/signature/y0$b;->b(Lcom/google/crypto/tink/signature/y0$c;)Lcom/google/crypto/tink/signature/y0$b;

    .line 65
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/y6;->R()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2}, Lcom/google/crypto/tink/signature/internal/i0;->g(Lcom/google/crypto/tink/shaded/protobuf/u;)Ljava/math/BigInteger;

    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/signature/y0$b;->d(Ljava/math/BigInteger;)Lcom/google/crypto/tink/signature/y0$b;

    .line 76
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/y6;->N()I

    .line 79
    move-result v2

    .line 80
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/signature/y0$b;->c(I)Lcom/google/crypto/tink/signature/y0$b;

    .line 83
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/y6;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/a7;->r6()I

    .line 90
    move-result v0

    .line 91
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/signature/y0$b;->e(I)Lcom/google/crypto/tink/signature/y0$b;

    .line 94
    sget-object v0, Lcom/google/crypto/tink/signature/internal/i0;->k:Lcom/google/crypto/tink/internal/h;

    .line 96
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/r0;->e()Lcom/google/crypto/tink/proto/m5;

    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p0}, Lcom/google/crypto/tink/proto/m5;->e0()Lcom/google/crypto/tink/proto/e6;

    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Lcom/google/crypto/tink/signature/y0$d;

    .line 110
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/signature/y0$b;->g(Lcom/google/crypto/tink/signature/y0$d;)Lcom/google/crypto/tink/signature/y0$b;

    .line 113
    invoke-virtual {v1}, Lcom/google/crypto/tink/signature/y0$b;->a()Lcom/google/crypto/tink/signature/y0;

    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :catch_0
    move-exception p0

    .line 119
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 121
    const-string v1, "Parsing RsaSsaPssParameters failed: "

    .line 123
    invoke-direct {v0, v1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 126
    throw v0

    .line 127
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 129
    new-instance v1, Ljava/lang/StringBuilder;

    .line 131
    const-string v2, "Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: "

    .line 133
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    invoke-static {p0, v1}, Lcom/google/crypto/tink/aead/m1;->a(Lcom/google/crypto/tink/internal/r0;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 139
    move-result-object p0

    .line 140
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 143
    throw v0
.end method

.method private static n(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/signature/z0;
    .locals 8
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
    const-string v1, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey"

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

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
    invoke-static {v0, v1}, Lcom/google/crypto/tink/proto/c7;->wa(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/c7;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->getVersion()I

    .line 28
    move-result v1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    const-string v2, "Only version 0 keys are accepted"

    .line 31
    if-nez v1, :cond_1

    .line 33
    :try_start_1
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->h()Lcom/google/crypto/tink/proto/e7;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lcom/google/crypto/tink/proto/e7;->getVersion()I

    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_0

    .line 43
    invoke-virtual {v1}, Lcom/google/crypto/tink/proto/e7;->Y()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 46
    move-result-object v2

    .line 47
    invoke-static {v2}, Lcom/google/crypto/tink/signature/internal/i0;->g(Lcom/google/crypto/tink/shaded/protobuf/u;)Ljava/math/BigInteger;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Ljava/math/BigInteger;->bitLength()I

    .line 54
    move-result v3

    .line 55
    invoke-virtual {v1}, Lcom/google/crypto/tink/proto/e7;->H()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 58
    move-result-object v4

    .line 59
    invoke-static {v4}, Lcom/google/crypto/tink/signature/internal/i0;->g(Lcom/google/crypto/tink/shaded/protobuf/u;)Ljava/math/BigInteger;

    .line 62
    move-result-object v4

    .line 63
    invoke-static {}, Lcom/google/crypto/tink/signature/y0;->b()Lcom/google/crypto/tink/signature/y0$b;

    .line 66
    move-result-object v5

    .line 67
    sget-object v6, Lcom/google/crypto/tink/signature/internal/i0;->l:Lcom/google/crypto/tink/internal/h;

    .line 69
    invoke-virtual {v1}, Lcom/google/crypto/tink/proto/e7;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 72
    move-result-object v7

    .line 73
    invoke-virtual {v7}, Lcom/google/crypto/tink/proto/a7;->o6()Lcom/google/crypto/tink/proto/x2;

    .line 76
    move-result-object v7

    .line 77
    invoke-virtual {v6, v7}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 80
    move-result-object v7

    .line 81
    check-cast v7, Lcom/google/crypto/tink/signature/y0$c;

    .line 83
    invoke-virtual {v5, v7}, Lcom/google/crypto/tink/signature/y0$b;->f(Lcom/google/crypto/tink/signature/y0$c;)Lcom/google/crypto/tink/signature/y0$b;

    .line 86
    invoke-virtual {v1}, Lcom/google/crypto/tink/proto/e7;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 89
    move-result-object v7

    .line 90
    invoke-virtual {v7}, Lcom/google/crypto/tink/proto/a7;->N5()Lcom/google/crypto/tink/proto/x2;

    .line 93
    move-result-object v7

    .line 94
    invoke-virtual {v6, v7}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 97
    move-result-object v6

    .line 98
    check-cast v6, Lcom/google/crypto/tink/signature/y0$c;

    .line 100
    invoke-virtual {v5, v6}, Lcom/google/crypto/tink/signature/y0$b;->b(Lcom/google/crypto/tink/signature/y0$c;)Lcom/google/crypto/tink/signature/y0$b;

    .line 103
    invoke-virtual {v5, v4}, Lcom/google/crypto/tink/signature/y0$b;->d(Ljava/math/BigInteger;)Lcom/google/crypto/tink/signature/y0$b;

    .line 106
    invoke-virtual {v5, v3}, Lcom/google/crypto/tink/signature/y0$b;->c(I)Lcom/google/crypto/tink/signature/y0$b;

    .line 109
    invoke-virtual {v1}, Lcom/google/crypto/tink/proto/e7;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Lcom/google/crypto/tink/proto/a7;->r6()I

    .line 116
    move-result v1

    .line 117
    invoke-virtual {v5, v1}, Lcom/google/crypto/tink/signature/y0$b;->e(I)Lcom/google/crypto/tink/signature/y0$b;

    .line 120
    sget-object v1, Lcom/google/crypto/tink/signature/internal/i0;->k:Lcom/google/crypto/tink/internal/h;

    .line 122
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->e()Lcom/google/crypto/tink/proto/e6;

    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v1, v3}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Lcom/google/crypto/tink/signature/y0$d;

    .line 132
    invoke-virtual {v5, v1}, Lcom/google/crypto/tink/signature/y0$b;->g(Lcom/google/crypto/tink/signature/y0$d;)Lcom/google/crypto/tink/signature/y0$b;

    .line 135
    invoke-virtual {v5}, Lcom/google/crypto/tink/signature/y0$b;->a()Lcom/google/crypto/tink/signature/y0;

    .line 138
    move-result-object v1

    .line 139
    invoke-static {}, Lcom/google/crypto/tink/signature/a1;->f()Lcom/google/crypto/tink/signature/a1$b;

    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {v3, v1}, Lcom/google/crypto/tink/signature/a1$b;->e(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/signature/a1$b;

    .line 146
    invoke-virtual {v3, v2}, Lcom/google/crypto/tink/signature/a1$b;->d(Ljava/math/BigInteger;)Lcom/google/crypto/tink/signature/a1$b;

    .line 149
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->c()Ljava/lang/Integer;

    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {v3, p0}, Lcom/google/crypto/tink/signature/a1$b;->c(Ljava/lang/Integer;)Lcom/google/crypto/tink/signature/a1$b;

    .line 156
    invoke-virtual {v3}, Lcom/google/crypto/tink/signature/a1$b;->a()Lcom/google/crypto/tink/signature/a1;

    .line 159
    move-result-object p0

    .line 160
    invoke-static {p1}, Lcom/google/crypto/tink/w1;->b(Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/w1;

    .line 163
    invoke-static {}, Lcom/google/crypto/tink/signature/z0;->g()Lcom/google/crypto/tink/signature/z0$b;

    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/signature/z0$b;->f(Lcom/google/crypto/tink/signature/a1;)Lcom/google/crypto/tink/signature/z0$b;

    .line 170
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->Z()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 173
    move-result-object p0

    .line 174
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->h(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->a0()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 181
    move-result-object v2

    .line 182
    invoke-static {v2, p1}, Lcom/google/crypto/tink/signature/internal/i0;->h(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v1, p0, v2}, Lcom/google/crypto/tink/signature/z0$b;->d(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/signature/z0$b;

    .line 189
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->L()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 192
    move-result-object p0

    .line 193
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->h(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 196
    move-result-object p0

    .line 197
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/signature/z0$b;->e(Lx5/b;)Lcom/google/crypto/tink/signature/z0$b;

    .line 200
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->T()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 203
    move-result-object p0

    .line 204
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->h(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 207
    move-result-object p0

    .line 208
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->V()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 211
    move-result-object v2

    .line 212
    invoke-static {v2, p1}, Lcom/google/crypto/tink/signature/internal/i0;->h(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {v1, p0, v2}, Lcom/google/crypto/tink/signature/z0$b;->c(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/signature/z0$b;

    .line 219
    invoke-virtual {v0}, Lcom/google/crypto/tink/proto/c7;->S()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 222
    move-result-object p0

    .line 223
    invoke-static {p0, p1}, Lcom/google/crypto/tink/signature/internal/i0;->h(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/w1;)Lx5/b;

    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/signature/z0$b;->b(Lx5/b;)Lcom/google/crypto/tink/signature/z0$b;

    .line 230
    invoke-virtual {v1}, Lcom/google/crypto/tink/signature/z0$b;->a()Lcom/google/crypto/tink/signature/z0;

    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 237
    invoke-direct {p0, v2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 240
    throw p0

    .line 241
    :cond_1
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 243
    invoke-direct {p0, v2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 246
    throw p0
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    .line 247
    :catch_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 249
    const-string p1, "Parsing RsaSsaPssPrivateKey failed"

    .line 251
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 254
    throw p0

    .line 255
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 257
    new-instance v0, Ljava/lang/StringBuilder;

    .line 259
    const-string v1, "Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: "

    .line 261
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 264
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->f()Ljava/lang/String;

    .line 267
    move-result-object p0

    .line 268
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    move-result-object p0

    .line 275
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 278
    throw p1
.end method

.method private static o(Lcom/google/crypto/tink/internal/q0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/signature/a1;
    .locals 5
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
    move-result-object p1

    .line 5
    const-string v0, "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_1

    .line 13
    :try_start_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/u0;->d()Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {p1, v0}, Lcom/google/crypto/tink/proto/e7;->ka(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/e7;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/google/crypto/tink/proto/e7;->getVersion()I

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 31
    invoke-virtual {p1}, Lcom/google/crypto/tink/proto/e7;->Y()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/google/crypto/tink/signature/internal/i0;->g(Lcom/google/crypto/tink/shaded/protobuf/u;)Ljava/math/BigInteger;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Ljava/math/BigInteger;->bitLength()I

    .line 42
    move-result v1

    .line 43
    invoke-static {}, Lcom/google/crypto/tink/signature/y0;->b()Lcom/google/crypto/tink/signature/y0$b;

    .line 46
    move-result-object v2

    .line 47
    sget-object v3, Lcom/google/crypto/tink/signature/internal/i0;->l:Lcom/google/crypto/tink/internal/h;

    .line 49
    invoke-virtual {p1}, Lcom/google/crypto/tink/proto/e7;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4}, Lcom/google/crypto/tink/proto/a7;->o6()Lcom/google/crypto/tink/proto/x2;

    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Lcom/google/crypto/tink/signature/y0$c;

    .line 63
    invoke-virtual {v2, v4}, Lcom/google/crypto/tink/signature/y0$b;->f(Lcom/google/crypto/tink/signature/y0$c;)Lcom/google/crypto/tink/signature/y0$b;

    .line 66
    invoke-virtual {p1}, Lcom/google/crypto/tink/proto/e7;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v4}, Lcom/google/crypto/tink/proto/a7;->N5()Lcom/google/crypto/tink/proto/x2;

    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v3, v4}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Lcom/google/crypto/tink/signature/y0$c;

    .line 80
    invoke-virtual {v2, v3}, Lcom/google/crypto/tink/signature/y0$b;->b(Lcom/google/crypto/tink/signature/y0$c;)Lcom/google/crypto/tink/signature/y0$b;

    .line 83
    invoke-virtual {p1}, Lcom/google/crypto/tink/proto/e7;->H()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 86
    move-result-object v3

    .line 87
    invoke-static {v3}, Lcom/google/crypto/tink/signature/internal/i0;->g(Lcom/google/crypto/tink/shaded/protobuf/u;)Ljava/math/BigInteger;

    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v2, v3}, Lcom/google/crypto/tink/signature/y0$b;->d(Ljava/math/BigInteger;)Lcom/google/crypto/tink/signature/y0$b;

    .line 94
    invoke-virtual {v2, v1}, Lcom/google/crypto/tink/signature/y0$b;->c(I)Lcom/google/crypto/tink/signature/y0$b;

    .line 97
    invoke-virtual {p1}, Lcom/google/crypto/tink/proto/e7;->getParams()Lcom/google/crypto/tink/proto/a7;

    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p1}, Lcom/google/crypto/tink/proto/a7;->r6()I

    .line 104
    move-result p1

    .line 105
    invoke-virtual {v2, p1}, Lcom/google/crypto/tink/signature/y0$b;->e(I)Lcom/google/crypto/tink/signature/y0$b;

    .line 108
    sget-object p1, Lcom/google/crypto/tink/signature/internal/i0;->k:Lcom/google/crypto/tink/internal/h;

    .line 110
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->e()Lcom/google/crypto/tink/proto/e6;

    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {p1, v1}, Lcom/google/crypto/tink/internal/h;->b(Ljava/lang/Enum;)Ljava/lang/Object;

    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lcom/google/crypto/tink/signature/y0$d;

    .line 120
    invoke-virtual {v2, p1}, Lcom/google/crypto/tink/signature/y0$b;->g(Lcom/google/crypto/tink/signature/y0$d;)Lcom/google/crypto/tink/signature/y0$b;

    .line 123
    invoke-virtual {v2}, Lcom/google/crypto/tink/signature/y0$b;->a()Lcom/google/crypto/tink/signature/y0;

    .line 126
    move-result-object p1

    .line 127
    invoke-static {}, Lcom/google/crypto/tink/signature/a1;->f()Lcom/google/crypto/tink/signature/a1$b;

    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v1, p1}, Lcom/google/crypto/tink/signature/a1$b;->e(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/signature/a1$b;

    .line 134
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/signature/a1$b;->d(Ljava/math/BigInteger;)Lcom/google/crypto/tink/signature/a1$b;

    .line 137
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->c()Ljava/lang/Integer;

    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/signature/a1$b;->c(Ljava/lang/Integer;)Lcom/google/crypto/tink/signature/a1$b;

    .line 144
    invoke-virtual {v1}, Lcom/google/crypto/tink/signature/a1$b;->a()Lcom/google/crypto/tink/signature/a1;

    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 151
    const-string p1, "Only version 0 keys are accepted"

    .line 153
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 156
    throw p0
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    :catch_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 159
    const-string p1, "Parsing RsaSsaPssPublicKey failed"

    .line 161
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 164
    throw p0

    .line 165
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 167
    new-instance v0, Ljava/lang/StringBuilder;

    .line 169
    const-string v1, "Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: "

    .line 171
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 174
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->f()Ljava/lang/String;

    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    move-result-object p0

    .line 185
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 188
    throw p1
.end method

.method public static p()V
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
    invoke-static {v0}, Lcom/google/crypto/tink/signature/internal/i0;->q(Lcom/google/crypto/tink/internal/f0;)V

    .line 8
    return-void
.end method

.method public static q(Lcom/google/crypto/tink/internal/f0;)V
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
    sget-object v0, Lcom/google/crypto/tink/signature/internal/i0;->e:Lcom/google/crypto/tink/internal/i0;

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->o(Lcom/google/crypto/tink/internal/i0;)V

    .line 6
    sget-object v0, Lcom/google/crypto/tink/signature/internal/i0;->f:Lcom/google/crypto/tink/internal/h0;

    .line 8
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->n(Lcom/google/crypto/tink/internal/h0;)V

    .line 11
    sget-object v0, Lcom/google/crypto/tink/signature/internal/i0;->g:Lcom/google/crypto/tink/internal/n;

    .line 13
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->m(Lcom/google/crypto/tink/internal/n;)V

    .line 16
    sget-object v0, Lcom/google/crypto/tink/signature/internal/i0;->h:Lcom/google/crypto/tink/internal/m;

    .line 18
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->l(Lcom/google/crypto/tink/internal/m;)V

    .line 21
    sget-object v0, Lcom/google/crypto/tink/signature/internal/i0;->i:Lcom/google/crypto/tink/internal/n;

    .line 23
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->m(Lcom/google/crypto/tink/internal/n;)V

    .line 26
    sget-object v0, Lcom/google/crypto/tink/signature/internal/i0;->j:Lcom/google/crypto/tink/internal/m;

    .line 28
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/f0;->l(Lcom/google/crypto/tink/internal/m;)V

    .line 31
    return-void
.end method

.method private static r(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/internal/r0;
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
    const-string v1, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey"

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 10
    invoke-static {}, Lcom/google/crypto/tink/proto/y6;->ca()Lcom/google/crypto/tink/proto/y6$b;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {p0}, Lcom/google/crypto/tink/signature/internal/i0;->k(Lcom/google/crypto/tink/signature/y0;)Lcom/google/crypto/tink/proto/a7;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/y6$b;->w9(Lcom/google/crypto/tink/proto/a7;)Lcom/google/crypto/tink/proto/y6$b;

    .line 21
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/y0;->d()I

    .line 24
    move-result v2

    .line 25
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/y6$b;->u9(I)Lcom/google/crypto/tink/proto/y6$b;

    .line 28
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/y0;->e()Ljava/math/BigInteger;

    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/y6$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/y6$b;

    .line 39
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/google/crypto/tink/proto/y6;

    .line 45
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 52
    sget-object v1, Lcom/google/crypto/tink/signature/internal/i0;->k:Lcom/google/crypto/tink/internal/h;

    .line 54
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/y0;->h()Lcom/google/crypto/tink/signature/y0$d;

    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {v1, p0}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Lcom/google/crypto/tink/proto/e6;

    .line 64
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 67
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 73
    invoke-static {p0}, Lcom/google/crypto/tink/internal/r0;->c(Lcom/google/crypto/tink/proto/m5;)Lcom/google/crypto/tink/internal/r0;

    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method private static s(Lcom/google/crypto/tink/signature/z0;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;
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
    invoke-static {p1}, Lcom/google/crypto/tink/w1;->b(Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/w1;

    .line 4
    invoke-static {}, Lcom/google/crypto/tink/proto/c7;->ra()Lcom/google/crypto/tink/proto/c7$b;

    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/c7$b;->H9(I)Lcom/google/crypto/tink/proto/c7$b;

    .line 12
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->p()Lcom/google/crypto/tink/signature/a1;

    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->l(Lcom/google/crypto/tink/signature/a1;)Lcom/google/crypto/tink/proto/e7;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/c7$b;->F9(Lcom/google/crypto/tink/proto/e7;)Lcom/google/crypto/tink/proto/c7$b;

    .line 23
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->o()Lx5/b;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p1}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/c7$b;->A9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/c7$b;

    .line 38
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->m()Lx5/b;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1, p1}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/c7$b;->D9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/c7$b;

    .line 53
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->n()Lx5/b;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1, p1}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/c7$b;->G9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/c7$b;

    .line 68
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->k()Lx5/b;

    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1, p1}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 75
    move-result-object v1

    .line 76
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/c7$b;->B9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/c7$b;

    .line 83
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->l()Lx5/b;

    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1, p1}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 90
    move-result-object v1

    .line 91
    invoke-static {v1}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/c7$b;->C9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/c7$b;

    .line 98
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->i()Lx5/b;

    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v1, p1}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 105
    move-result-object p1

    .line 106
    invoke-static {p1}, Lcom/google/crypto/tink/signature/internal/i0;->i(Ljava/math/BigInteger;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/proto/c7$b;->z9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/c7$b;

    .line 113
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/google/crypto/tink/proto/c7;

    .line 119
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 122
    move-result-object p1

    .line 123
    sget-object v0, Lcom/google/crypto/tink/proto/j5$c;->ASYMMETRIC_PRIVATE:Lcom/google/crypto/tink/proto/j5$c;

    .line 125
    sget-object v1, Lcom/google/crypto/tink/signature/internal/i0;->k:Lcom/google/crypto/tink/internal/h;

    .line 127
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/z0;->j()Lcom/google/crypto/tink/signature/y0;

    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v2}, Lcom/google/crypto/tink/signature/y0;->h()Lcom/google/crypto/tink/signature/y0$d;

    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 138
    move-result-object v1

    .line 139
    check-cast v1, Lcom/google/crypto/tink/proto/e6;

    .line 141
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/n1;->b()Ljava/lang/Integer;

    .line 144
    move-result-object p0

    .line 145
    const-string v2, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey"

    .line 147
    invoke-static {v2, p1, v0, v1, p0}, Lcom/google/crypto/tink/internal/q0;->b(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/proto/j5$c;Lcom/google/crypto/tink/proto/e6;Ljava/lang/Integer;)Lcom/google/crypto/tink/internal/q0;

    .line 150
    move-result-object p0

    .line 151
    return-object p0
.end method

.method private static t(Lcom/google/crypto/tink/signature/a1;Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;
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
    invoke-static {p0}, Lcom/google/crypto/tink/signature/internal/i0;->l(Lcom/google/crypto/tink/signature/a1;)Lcom/google/crypto/tink/proto/e7;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Lcom/google/crypto/tink/proto/j5$c;->ASYMMETRIC_PUBLIC:Lcom/google/crypto/tink/proto/j5$c;

    .line 11
    sget-object v1, Lcom/google/crypto/tink/signature/internal/i0;->k:Lcom/google/crypto/tink/internal/h;

    .line 13
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/a1;->i()Lcom/google/crypto/tink/signature/y0;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lcom/google/crypto/tink/signature/y0;->h()Lcom/google/crypto/tink/signature/y0$d;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/internal/h;->c(Ljava/lang/Object;)Ljava/lang/Enum;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/google/crypto/tink/proto/e6;

    .line 27
    invoke-virtual {p0}, Lcom/google/crypto/tink/signature/a1;->b()Ljava/lang/Integer;

    .line 30
    move-result-object p0

    .line 31
    const-string v2, "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey"

    .line 33
    invoke-static {v2, p1, v0, v1, p0}, Lcom/google/crypto/tink/internal/q0;->b(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/proto/j5$c;Lcom/google/crypto/tink/proto/e6;Ljava/lang/Integer;)Lcom/google/crypto/tink/internal/q0;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method
