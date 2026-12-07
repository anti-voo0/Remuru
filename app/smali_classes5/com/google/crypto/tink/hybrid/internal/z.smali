.class public final Lcom/google/crypto/tink/hybrid/internal/z;
.super Ljava/lang/Object;
.source "LegacyFullHybridDecrypt.java"

# interfaces
.implements Lcom/google/crypto/tink/s0;


# annotations
.annotation runtime Ly5/j;
.end annotation


# instance fields
.field private final a:Lcom/google/crypto/tink/s0;

.field private final b:[B


# direct methods
.method private constructor <init>(Lcom/google/crypto/tink/s0;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "rawHybridDecrypt",
            "outputPrefix"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/hybrid/internal/z;->a:Lcom/google/crypto/tink/s0;

    .line 6
    iput-object p2, p0, Lcom/google/crypto/tink/hybrid/internal/z;->b:[B

    .line 8
    return-void
.end method

.method public static a(Lcom/google/crypto/tink/internal/s;)Lcom/google/crypto/tink/s0;
    .locals 4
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
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/s;->f(Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/google/crypto/tink/proto/j5;->ca()Lcom/google/crypto/tink/proto/j5$b;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0}, Lcom/google/crypto/tink/internal/q0;->f()Ljava/lang/String;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/j5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/j5$b;

    .line 20
    invoke-virtual {v0}, Lcom/google/crypto/tink/internal/q0;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/j5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/j5$b;

    .line 27
    invoke-virtual {v0}, Lcom/google/crypto/tink/internal/q0;->d()Lcom/google/crypto/tink/proto/j5$c;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/proto/j5$b;->t9(Lcom/google/crypto/tink/proto/j5$c;)Lcom/google/crypto/tink/proto/j5$b;

    .line 34
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/google/crypto/tink/proto/j5;

    .line 40
    const-class v2, Lcom/google/crypto/tink/s0;

    .line 42
    invoke-static {v1, v2}, Lcom/google/crypto/tink/u1;->g(Lcom/google/crypto/tink/proto/j5;Ljava/lang/Class;)Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/google/crypto/tink/s0;

    .line 48
    invoke-virtual {v0}, Lcom/google/crypto/tink/internal/q0;->e()Lcom/google/crypto/tink/proto/e6;

    .line 51
    move-result-object v0

    .line 52
    sget-object v2, Lcom/google/crypto/tink/hybrid/internal/z$a;->a:[I

    .line 54
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 57
    move-result v3

    .line 58
    aget v2, v2, v3

    .line 60
    const/4 v3, 0x1

    .line 61
    if-eq v2, v3, :cond_2

    .line 63
    const/4 v3, 0x2

    .line 64
    if-eq v2, v3, :cond_1

    .line 66
    const/4 v3, 0x3

    .line 67
    if-eq v2, v3, :cond_1

    .line 69
    const/4 v3, 0x4

    .line 70
    if-ne v2, v3, :cond_0

    .line 72
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/s;->b()Ljava/lang/Integer;

    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 79
    move-result p0

    .line 80
    invoke-static {p0}, Lcom/google/crypto/tink/internal/g0;->b(I)Lx5/a;

    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0}, Lx5/a;->d()[B

    .line 87
    move-result-object p0

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 91
    new-instance v1, Ljava/lang/StringBuilder;

    .line 93
    const-string v2, "unknown output prefix type "

    .line 95
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    move-result-object v0

    .line 105
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 108
    throw p0

    .line 109
    :cond_1
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/s;->b()Ljava/lang/Integer;

    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 116
    move-result p0

    .line 117
    invoke-static {p0}, Lcom/google/crypto/tink/internal/g0;->a(I)Lx5/a;

    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p0}, Lx5/a;->d()[B

    .line 124
    move-result-object p0

    .line 125
    goto :goto_0

    .line 126
    :cond_2
    sget-object p0, Lcom/google/crypto/tink/internal/g0;->d:Lx5/a;

    .line 128
    invoke-virtual {p0}, Lx5/a;->d()[B

    .line 131
    move-result-object p0

    .line 132
    :goto_0
    new-instance v0, Lcom/google/crypto/tink/hybrid/internal/z;

    .line 134
    invoke-direct {v0, v1, p0}, Lcom/google/crypto/tink/hybrid/internal/z;-><init>(Lcom/google/crypto/tink/s0;[B)V

    .line 137
    return-object v0
.end method


# virtual methods
.method public b([B[B)[B
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "ciphertext",
            "contextInfo"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/hybrid/internal/z;->b:[B

    .line 3
    array-length v1, v0

    .line 4
    if-nez v1, :cond_0

    .line 6
    iget-object v0, p0, Lcom/google/crypto/tink/hybrid/internal/z;->a:Lcom/google/crypto/tink/s0;

    .line 8
    invoke-interface {v0, p1, p2}, Lcom/google/crypto/tink/s0;->b([B[B)[B

    .line 11
    move-result-object p1

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-static {v0, p1}, Lcom/google/crypto/tink/internal/w0;->e([B[B)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iget-object v0, p0, Lcom/google/crypto/tink/hybrid/internal/z;->b:[B

    .line 21
    array-length v0, v0

    .line 22
    array-length v1, p1

    .line 23
    invoke-static {p1, v0, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/google/crypto/tink/hybrid/internal/z;->a:Lcom/google/crypto/tink/s0;

    .line 29
    invoke-interface {v0, p1, p2}, Lcom/google/crypto/tink/s0;->b([B[B)[B

    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 36
    const-string p2, "Invalid ciphertext (output prefix mismatch)"

    .line 38
    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 41
    throw p1
.end method
