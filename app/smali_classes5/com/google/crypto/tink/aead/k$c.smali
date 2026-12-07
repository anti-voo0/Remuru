.class Lcom/google/crypto/tink/aead/k$c;
.super Ljava/lang/Object;
.source "AeadWrapper.java"

# interfaces
.implements Lcom/google/crypto/tink/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/aead/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# instance fields
.field private final a:Lcom/google/crypto/tink/aead/k$b;

.field private final b:Lcom/google/crypto/tink/internal/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/internal/j0<",
            "Lcom/google/crypto/tink/aead/k$b;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Lcom/google/crypto/tink/internal/v$a;

.field private final d:Lcom/google/crypto/tink/internal/v$a;


# direct methods
.method private constructor <init>(Lcom/google/crypto/tink/aead/k$b;Lcom/google/crypto/tink/internal/j0;Lcom/google/crypto/tink/internal/v$a;Lcom/google/crypto/tink/internal/v$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "primary",
            "allAeads",
            "encLogger",
            "decLogger"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/crypto/tink/aead/k$b;",
            "Lcom/google/crypto/tink/internal/j0<",
            "Lcom/google/crypto/tink/aead/k$b;",
            ">;",
            "Lcom/google/crypto/tink/internal/v$a;",
            "Lcom/google/crypto/tink/internal/v$a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/crypto/tink/aead/k$c;->a:Lcom/google/crypto/tink/aead/k$b;

    .line 4
    iput-object p2, p0, Lcom/google/crypto/tink/aead/k$c;->b:Lcom/google/crypto/tink/internal/j0;

    .line 5
    iput-object p3, p0, Lcom/google/crypto/tink/aead/k$c;->c:Lcom/google/crypto/tink/internal/v$a;

    .line 6
    iput-object p4, p0, Lcom/google/crypto/tink/aead/k$c;->d:Lcom/google/crypto/tink/internal/v$a;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/crypto/tink/aead/k$b;Lcom/google/crypto/tink/internal/j0;Lcom/google/crypto/tink/internal/v$a;Lcom/google/crypto/tink/internal/v$a;Lcom/google/crypto/tink/aead/k$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/crypto/tink/aead/k$c;-><init>(Lcom/google/crypto/tink/aead/k$b;Lcom/google/crypto/tink/internal/j0;Lcom/google/crypto/tink/internal/v$a;Lcom/google/crypto/tink/internal/v$a;)V

    return-void
.end method


# virtual methods
.method public a([B[B)[B
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "plaintext",
            "associatedData"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/crypto/tink/aead/k$c;->a:Lcom/google/crypto/tink/aead/k$b;

    .line 3
    iget-object v0, v0, Lcom/google/crypto/tink/aead/k$b;->a:Lcom/google/crypto/tink/b;

    .line 5
    invoke-interface {v0, p1, p2}, Lcom/google/crypto/tink/b;->a([B[B)[B

    .line 8
    move-result-object p2

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/aead/k$c;->c:Lcom/google/crypto/tink/internal/v$a;

    .line 11
    iget-object v1, p0, Lcom/google/crypto/tink/aead/k$c;->a:Lcom/google/crypto/tink/aead/k$b;

    .line 13
    iget v1, v1, Lcom/google/crypto/tink/aead/k$b;->b:I

    .line 15
    array-length p1, p1

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    return-object p2

    .line 20
    :catch_0
    move-exception p1

    .line 21
    iget-object p2, p0, Lcom/google/crypto/tink/aead/k$c;->c:Lcom/google/crypto/tink/internal/v$a;

    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    throw p1
.end method

.method public b([B[B)[B
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "ciphertext",
            "associatedData"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/k$c;->b:Lcom/google/crypto/tink/internal/j0;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/internal/j0;->a([B)Ljava/lang/Iterable;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :catch_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/google/crypto/tink/aead/k$b;

    .line 23
    :try_start_0
    iget-object v1, v1, Lcom/google/crypto/tink/aead/k$b;->a:Lcom/google/crypto/tink/b;

    .line 25
    invoke-interface {v1, p1, p2}, Lcom/google/crypto/tink/b;->b([B[B)[B

    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lcom/google/crypto/tink/aead/k$c;->d:Lcom/google/crypto/tink/internal/v$a;

    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    return-object v1

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/google/crypto/tink/aead/k$c;->d:Lcom/google/crypto/tink/internal/v$a;

    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 42
    const-string p2, "decryption failed"

    .line 44
    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1
.end method
