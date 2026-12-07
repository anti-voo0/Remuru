.class public Lcom/google/crypto/tink/signature/q0$b;
.super Ljava/lang/Object;
.source "RsaSsaPkcs1PublicKey.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/signature/q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private a:Lcom/google/crypto/tink/signature/o0;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private b:Ljava/math/BigInteger;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private c:Ljava/lang/Integer;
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
    iput-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 4
    iput-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->b:Ljava/math/BigInteger;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->c:Ljava/lang/Integer;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/crypto/tink/signature/q0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/signature/q0$b;-><init>()V

    return-void
.end method

.method private b()Lx5/a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/o0;->f()Lcom/google/crypto/tink/signature/o0$d;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/google/crypto/tink/signature/o0$d;->e:Lcom/google/crypto/tink/signature/o0$d;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    sget-object v0, Lcom/google/crypto/tink/internal/g0;->d:Lx5/a;

    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 16
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/o0;->f()Lcom/google/crypto/tink/signature/o0$d;

    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lcom/google/crypto/tink/signature/o0$d;->d:Lcom/google/crypto/tink/signature/o0$d;

    .line 22
    if-eq v0, v1, :cond_3

    .line 24
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 26
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/o0;->f()Lcom/google/crypto/tink/signature/o0$d;

    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Lcom/google/crypto/tink/signature/o0$d;->c:Lcom/google/crypto/tink/signature/o0$d;

    .line 32
    if-ne v0, v1, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 37
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/o0;->f()Lcom/google/crypto/tink/signature/o0$d;

    .line 40
    move-result-object v0

    .line 41
    sget-object v1, Lcom/google/crypto/tink/signature/o0$d;->b:Lcom/google/crypto/tink/signature/o0$d;

    .line 43
    if-ne v0, v1, :cond_2

    .line 45
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->c:Ljava/lang/Integer;

    .line 47
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 50
    move-result v0

    .line 51
    invoke-static {v0}, Lcom/google/crypto/tink/internal/g0;->b(I)Lx5/a;

    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    const-string v2, "Unknown RsaSsaPkcs1Parameters.Variant: "

    .line 62
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    iget-object v2, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 67
    invoke-virtual {v2}, Lcom/google/crypto/tink/signature/o0;->f()Lcom/google/crypto/tink/signature/o0$d;

    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object v1

    .line 78
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    throw v0

    .line 82
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->c:Ljava/lang/Integer;

    .line 84
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 87
    move-result v0

    .line 88
    invoke-static {v0}, Lcom/google/crypto/tink/internal/g0;->a(I)Lx5/a;

    .line 91
    move-result-object v0

    .line 92
    return-object v0
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/signature/q0;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 3
    if-eqz v0, :cond_6

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->b:Ljava/math/BigInteger;

    .line 7
    if-eqz v0, :cond_5

    .line 9
    invoke-virtual {v0}, Ljava/math/BigInteger;->bitLength()I

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 15
    invoke-virtual {v1}, Lcom/google/crypto/tink/signature/o0;->d()I

    .line 18
    move-result v1

    .line 19
    if-ne v0, v1, :cond_4

    .line 21
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 23
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/o0;->a()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->c:Ljava/lang/Integer;

    .line 31
    if-eqz v0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 36
    const-string v1, "Cannot create key without ID requirement with parameters with ID requirement"

    .line 38
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 41
    throw v0

    .line 42
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 44
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/o0;->a()Z

    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_3

    .line 50
    iget-object v0, p0, Lcom/google/crypto/tink/signature/q0$b;->c:Ljava/lang/Integer;

    .line 52
    if-nez v0, :cond_2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 57
    const-string v1, "Cannot create key with ID requirement with parameters without ID requirement"

    .line 59
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 62
    throw v0

    .line 63
    :cond_3
    :goto_1
    invoke-direct {p0}, Lcom/google/crypto/tink/signature/q0$b;->b()Lx5/a;

    .line 66
    move-result-object v5

    .line 67
    new-instance v2, Lcom/google/crypto/tink/signature/q0;

    .line 69
    iget-object v3, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 71
    iget-object v4, p0, Lcom/google/crypto/tink/signature/q0$b;->b:Ljava/math/BigInteger;

    .line 73
    iget-object v6, p0, Lcom/google/crypto/tink/signature/q0$b;->c:Ljava/lang/Integer;

    .line 75
    const/4 v7, 0x0

    .line 76
    invoke-direct/range {v2 .. v7}, Lcom/google/crypto/tink/signature/q0;-><init>(Lcom/google/crypto/tink/signature/o0;Ljava/math/BigInteger;Lx5/a;Ljava/lang/Integer;Lcom/google/crypto/tink/signature/q0$a;)V

    .line 79
    return-object v2

    .line 80
    :cond_4
    new-instance v2, Ljava/security/GeneralSecurityException;

    .line 82
    const-string v3, "Got modulus size "

    .line 84
    const-string v4, ", but parameters requires modulus size "

    .line 86
    invoke-static {v3, v0, v4, v1}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 89
    move-result-object v0

    .line 90
    invoke-direct {v2, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 93
    throw v2

    .line 94
    :cond_5
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 96
    const-string v1, "Cannot build without modulus"

    .line 98
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 101
    throw v0

    .line 102
    :cond_6
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 104
    const-string v1, "Cannot build without parameters"

    .line 106
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 109
    throw v0
.end method

.method public c(Ljava/lang/Integer;)Lcom/google/crypto/tink/signature/q0$b;
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "idRequirement"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/signature/q0$b;->c:Ljava/lang/Integer;

    .line 3
    return-object p0
.end method

.method public d(Ljava/math/BigInteger;)Lcom/google/crypto/tink/signature/q0$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "modulus"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/signature/q0$b;->b:Ljava/math/BigInteger;

    .line 3
    return-object p0
.end method

.method public e(Lcom/google/crypto/tink/signature/o0;)Lcom/google/crypto/tink/signature/q0$b;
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
    iput-object p1, p0, Lcom/google/crypto/tink/signature/q0$b;->a:Lcom/google/crypto/tink/signature/o0;

    .line 3
    return-object p0
.end method
