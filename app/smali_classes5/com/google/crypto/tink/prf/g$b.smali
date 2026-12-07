.class public final Lcom/google/crypto/tink/prf/g$b;
.super Ljava/lang/Object;
.source "HkdfPrfKey.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/prf/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Lcom/google/crypto/tink/prf/m;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private b:Lx5/c;
    .annotation runtime Ltb/h;
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/google/crypto/tink/prf/g$b;->a:Lcom/google/crypto/tink/prf/m;

    .line 4
    iput-object v0, p0, Lcom/google/crypto/tink/prf/g$b;->b:Lx5/c;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/crypto/tink/prf/g$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/prf/g$b;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/prf/g;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/prf/g$b;->a:Lcom/google/crypto/tink/prf/m;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/prf/g$b;->b:Lx5/c;

    .line 7
    if-eqz v1, :cond_1

    .line 9
    invoke-virtual {v0}, Lcom/google/crypto/tink/prf/m;->d()I

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/google/crypto/tink/prf/g$b;->b:Lx5/c;

    .line 15
    invoke-virtual {v1}, Lx5/c;->d()I

    .line 18
    move-result v1

    .line 19
    if-ne v0, v1, :cond_0

    .line 21
    new-instance v0, Lcom/google/crypto/tink/prf/g;

    .line 23
    iget-object v1, p0, Lcom/google/crypto/tink/prf/g$b;->a:Lcom/google/crypto/tink/prf/m;

    .line 25
    iget-object v2, p0, Lcom/google/crypto/tink/prf/g$b;->b:Lx5/c;

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v0, v1, v2, v3}, Lcom/google/crypto/tink/prf/g;-><init>(Lcom/google/crypto/tink/prf/m;Lx5/c;Lcom/google/crypto/tink/prf/g$a;)V

    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 34
    const-string v1, "Key size mismatch"

    .line 36
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 39
    throw v0

    .line 40
    :cond_1
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 42
    const-string v1, "Cannot build without parameters and/or key material"

    .line 44
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 47
    throw v0
.end method

.method public b(Lx5/c;)Lcom/google/crypto/tink/prf/g$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "keyBytes"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/prf/g$b;->b:Lx5/c;

    .line 3
    return-object p0
.end method

.method public c(Lcom/google/crypto/tink/prf/m;)Lcom/google/crypto/tink/prf/g$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "parameters"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/prf/g$b;->a:Lcom/google/crypto/tink/prf/m;

    .line 3
    return-object p0
.end method
