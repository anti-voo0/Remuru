.class public Lcom/google/crypto/tink/aead/internal/i0;
.super Lcom/google/crypto/tink/aead/internal/e0;
.source "InsecureNonceXChaCha20.java"


# static fields
.field public static final c:I = 0x18


# direct methods
.method public constructor <init>([BI)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "initialCounter"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/crypto/tink/aead/internal/e0;-><init>([BI)V

    .line 4
    return-void
.end method


# virtual methods
.method b([II)[I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x0
        }
        names = {
            "nonce",
            "counter"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x6

    .line 3
    if-ne v0, v1, :cond_0

    .line 5
    const/16 v0, 0x10

    .line 7
    new-array v0, v0, [I

    .line 9
    iget-object v1, p0, Lcom/google/crypto/tink/aead/internal/e0;->a:[I

    .line 11
    invoke-static {v1, p1}, Lcom/google/crypto/tink/aead/internal/b0;->b([I[I)[I

    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lcom/google/crypto/tink/aead/internal/b0;->e([I[I)V

    .line 18
    const/16 v1, 0xc

    .line 20
    aput p2, v0, v1

    .line 22
    const/16 p2, 0xd

    .line 24
    const/4 v1, 0x0

    .line 25
    aput v1, v0, p2

    .line 27
    const/16 p2, 0xe

    .line 29
    const/4 v1, 0x4

    .line 30
    aget v1, p1, v1

    .line 32
    aput v1, v0, p2

    .line 34
    const/4 p2, 0x5

    .line 35
    aget p1, p1, p2

    .line 37
    const/16 p2, 0xf

    .line 39
    aput p1, v0, p2

    .line 41
    return-object v0

    .line 42
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 44
    array-length p1, p1

    .line 45
    mul-int/lit8 p1, p1, 0x20

    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object p1

    .line 51
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 54
    move-result-object p1

    .line 55
    const-string v0, "XChaCha20 uses 192-bit nonces, but got a %d-bit nonce"

    .line 57
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p2
.end method

.method public bridge synthetic c([BLjava/nio/ByteBuffer;)[B
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "nonce",
            "ciphertext"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/crypto/tink/aead/internal/e0;->c([BLjava/nio/ByteBuffer;)[B

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d([B[B)[B
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "nonce",
            "ciphertext"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/crypto/tink/aead/internal/e0;->d([B[B)[B

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Ljava/nio/ByteBuffer;[B[B)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            "output",
            "nonce",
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
    invoke-super {p0, p1, p2, p3}, Lcom/google/crypto/tink/aead/internal/e0;->e(Ljava/nio/ByteBuffer;[B[B)V

    .line 4
    return-void
.end method

.method public bridge synthetic f([B[B)[B
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "nonce",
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
    invoke-super {p0, p1, p2}, Lcom/google/crypto/tink/aead/internal/e0;->f([B[B)[B

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method g()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x18

    .line 3
    return v0
.end method
