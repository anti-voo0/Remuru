.class final Lcom/google/crypto/tink/hybrid/internal/c$a;
.super Ljava/lang/Object;
.source "EciesDemHelper.java"

# interfaces
.implements Lcom/google/crypto/tink/hybrid/internal/c$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/hybrid/internal/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Lcom/google/crypto/tink/aead/r;

.field private final b:I


# direct methods
.method public constructor <init>(Lcom/google/crypto/tink/aead/r;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "parameters"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->a:Lcom/google/crypto/tink/aead/r;

    .line 6
    invoke-virtual {p1}, Lcom/google/crypto/tink/aead/r;->c()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Lcom/google/crypto/tink/aead/r;->f()I

    .line 13
    move-result p1

    .line 14
    add-int/2addr p1, v0

    .line 15
    iput p1, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->b:I

    .line 17
    return-void
.end method

.method private d([B)Lcom/google/crypto/tink/b;
    .locals 4
    .annotation build Lcom/google/crypto/tink/a;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "symmetricKeyValue"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->a:Lcom/google/crypto/tink/aead/r;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/aead/r;->c()I

    .line 6
    move-result v0

    .line 7
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->a:Lcom/google/crypto/tink/aead/r;

    .line 13
    invoke-virtual {v1}, Lcom/google/crypto/tink/aead/r;->c()I

    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->a:Lcom/google/crypto/tink/aead/r;

    .line 19
    invoke-virtual {v2}, Lcom/google/crypto/tink/aead/r;->c()I

    .line 22
    move-result v2

    .line 23
    iget-object v3, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->a:Lcom/google/crypto/tink/aead/r;

    .line 25
    invoke-virtual {v3}, Lcom/google/crypto/tink/aead/r;->f()I

    .line 28
    move-result v3

    .line 29
    add-int/2addr v3, v2

    .line 30
    invoke-static {p1, v1, v3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 33
    move-result-object p1

    .line 34
    invoke-static {}, Lcom/google/crypto/tink/aead/l;->f()Lcom/google/crypto/tink/aead/l$b;

    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->a:Lcom/google/crypto/tink/aead/r;

    .line 40
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/aead/l$b;->f(Lcom/google/crypto/tink/aead/r;)Lcom/google/crypto/tink/aead/l$b;

    .line 43
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 46
    move-result-object v2

    .line 47
    invoke-static {v0, v2}, Lx5/c;->a([BLcom/google/crypto/tink/w1;)Lx5/c;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/aead/l$b;->c(Lx5/c;)Lcom/google/crypto/tink/aead/l$b;

    .line 54
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 57
    move-result-object v0

    .line 58
    invoke-static {p1, v0}, Lx5/c;->a([BLcom/google/crypto/tink/w1;)Lx5/c;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v1, p1}, Lcom/google/crypto/tink/aead/l$b;->d(Lx5/c;)Lcom/google/crypto/tink/aead/l$b;

    .line 65
    invoke-virtual {v1}, Lcom/google/crypto/tink/aead/l$b;->a()Lcom/google/crypto/tink/aead/l;

    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1}, Lcom/google/crypto/tink/subtle/t;->c(Lcom/google/crypto/tink/aead/l;)Lcom/google/crypto/tink/b;

    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method


# virtual methods
.method public a([B[B[B[B)[B
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "demKeyValue",
            "prefix",
            "header",
            "plaintext"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/hybrid/internal/c$a;->d([B)Lcom/google/crypto/tink/b;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/hybrid/internal/c;->a()[B

    .line 8
    move-result-object v0

    .line 9
    check-cast p1, Lcom/google/crypto/tink/subtle/t;

    .line 11
    invoke-virtual {p1, p4, v0}, Lcom/google/crypto/tink/subtle/t;->a([B[B)[B

    .line 14
    move-result-object p1

    .line 15
    filled-new-array {p2, p3, p1}, [[B

    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lcom/google/crypto/tink/subtle/h;->d([[B)[B

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public b([B[BI)[B
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "demKeyValue",
            "ciphertext",
            "prefixAndHeaderSize"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    if-lt v0, p3, :cond_0

    .line 4
    array-length v0, p2

    .line 5
    invoke-static {p2, p3, v0}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 8
    move-result-object p2

    .line 9
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/hybrid/internal/c$a;->d([B)Lcom/google/crypto/tink/b;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {}, Lcom/google/crypto/tink/hybrid/internal/c;->a()[B

    .line 16
    move-result-object p3

    .line 17
    check-cast p1, Lcom/google/crypto/tink/subtle/t;

    .line 19
    invoke-virtual {p1, p2, p3}, Lcom/google/crypto/tink/subtle/t;->b([B[B)[B

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 26
    const-string p2, "ciphertext too short"

    .line 28
    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p1
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/hybrid/internal/c$a;->b:I

    .line 3
    return v0
.end method
