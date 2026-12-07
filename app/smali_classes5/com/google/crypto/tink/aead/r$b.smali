.class public final Lcom/google/crypto/tink/aead/r$b;
.super Ljava/lang/Object;
.source "AesCtrHmacAeadParameters.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/aead/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Ljava/lang/Integer;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private b:Ljava/lang/Integer;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private c:Ljava/lang/Integer;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private d:Ljava/lang/Integer;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private e:Lcom/google/crypto/tink/aead/r$c;

.field private f:Lcom/google/crypto/tink/aead/r$d;


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->a:Ljava/lang/Integer;

    .line 4
    iput-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->b:Ljava/lang/Integer;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->c:Ljava/lang/Integer;

    .line 6
    iput-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->d:Ljava/lang/Integer;

    .line 7
    iput-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->e:Lcom/google/crypto/tink/aead/r$c;

    .line 8
    sget-object v0, Lcom/google/crypto/tink/aead/r$d;->d:Lcom/google/crypto/tink/aead/r$d;

    iput-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->f:Lcom/google/crypto/tink/aead/r$d;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/crypto/tink/aead/r$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/aead/r$b;-><init>()V

    return-void
.end method

.method private static h(ILcom/google/crypto/tink/aead/r$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "tagSizeBytes",
            "hashType"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/aead/r$c;->b:Lcom/google/crypto/tink/aead/r$c;

    .line 3
    if-ne p1, v0, :cond_1

    .line 5
    const/16 p1, 0x14

    .line 7
    if-gt p0, p1, :cond_0

    .line 9
    goto/16 :goto_0

    .line 11
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    move-result-object p0

    .line 17
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    const-string v0, "Invalid tag size in bytes %d; can be at most 20 bytes for SHA1"

    .line 23
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p1

    .line 31
    :cond_1
    sget-object v0, Lcom/google/crypto/tink/aead/r$c;->c:Lcom/google/crypto/tink/aead/r$c;

    .line 33
    if-ne p1, v0, :cond_3

    .line 35
    const/16 p1, 0x1c

    .line 37
    if-gt p0, p1, :cond_2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 42
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object p0

    .line 46
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 49
    move-result-object p0

    .line 50
    const-string v0, "Invalid tag size in bytes %d; can be at most 28 bytes for SHA224"

    .line 52
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    move-result-object p0

    .line 56
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 59
    throw p1

    .line 60
    :cond_3
    sget-object v0, Lcom/google/crypto/tink/aead/r$c;->d:Lcom/google/crypto/tink/aead/r$c;

    .line 62
    if-ne p1, v0, :cond_5

    .line 64
    const/16 p1, 0x20

    .line 66
    if-gt p0, p1, :cond_4

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 71
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    move-result-object p0

    .line 75
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 78
    move-result-object p0

    .line 79
    const-string v0, "Invalid tag size in bytes %d; can be at most 32 bytes for SHA256"

    .line 81
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    move-result-object p0

    .line 85
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p1

    .line 89
    :cond_5
    sget-object v0, Lcom/google/crypto/tink/aead/r$c;->e:Lcom/google/crypto/tink/aead/r$c;

    .line 91
    if-ne p1, v0, :cond_7

    .line 93
    const/16 p1, 0x30

    .line 95
    if-gt p0, p1, :cond_6

    .line 97
    goto :goto_0

    .line 98
    :cond_6
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 100
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    move-result-object p0

    .line 104
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 107
    move-result-object p0

    .line 108
    const-string v0, "Invalid tag size in bytes %d; can be at most 48 bytes for SHA384"

    .line 110
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    move-result-object p0

    .line 114
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 117
    throw p1

    .line 118
    :cond_7
    sget-object v0, Lcom/google/crypto/tink/aead/r$c;->f:Lcom/google/crypto/tink/aead/r$c;

    .line 120
    if-ne p1, v0, :cond_9

    .line 122
    const/16 p1, 0x40

    .line 124
    if-gt p0, p1, :cond_8

    .line 126
    :goto_0
    return-void

    .line 127
    :cond_8
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 129
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    move-result-object p0

    .line 133
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 136
    move-result-object p0

    .line 137
    const-string v0, "Invalid tag size in bytes %d; can be at most 64 bytes for SHA512"

    .line 139
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    move-result-object p0

    .line 143
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 146
    throw p1

    .line 147
    :cond_9
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 149
    const-string p1, "unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512"

    .line 151
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 154
    throw p0
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/aead/r;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->a:Ljava/lang/Integer;

    .line 3
    if-eqz v0, :cond_5

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->b:Ljava/lang/Integer;

    .line 7
    if-eqz v0, :cond_4

    .line 9
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->c:Ljava/lang/Integer;

    .line 11
    if-eqz v0, :cond_3

    .line 13
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->d:Ljava/lang/Integer;

    .line 15
    if-eqz v0, :cond_2

    .line 17
    iget-object v1, p0, Lcom/google/crypto/tink/aead/r$b;->e:Lcom/google/crypto/tink/aead/r$c;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    iget-object v1, p0, Lcom/google/crypto/tink/aead/r$b;->f:Lcom/google/crypto/tink/aead/r$d;

    .line 23
    if-eqz v1, :cond_0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Lcom/google/crypto/tink/aead/r$b;->e:Lcom/google/crypto/tink/aead/r$c;

    .line 31
    invoke-static {v0, v1}, Lcom/google/crypto/tink/aead/r$b;->h(ILcom/google/crypto/tink/aead/r$c;)V

    .line 34
    new-instance v2, Lcom/google/crypto/tink/aead/r;

    .line 36
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->a:Ljava/lang/Integer;

    .line 38
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 41
    move-result v3

    .line 42
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->b:Ljava/lang/Integer;

    .line 44
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 47
    move-result v4

    .line 48
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->c:Ljava/lang/Integer;

    .line 50
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 53
    move-result v5

    .line 54
    iget-object v0, p0, Lcom/google/crypto/tink/aead/r$b;->d:Ljava/lang/Integer;

    .line 56
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 59
    move-result v6

    .line 60
    iget-object v7, p0, Lcom/google/crypto/tink/aead/r$b;->f:Lcom/google/crypto/tink/aead/r$d;

    .line 62
    iget-object v8, p0, Lcom/google/crypto/tink/aead/r$b;->e:Lcom/google/crypto/tink/aead/r$c;

    .line 64
    const/4 v9, 0x0

    .line 65
    invoke-direct/range {v2 .. v9}, Lcom/google/crypto/tink/aead/r;-><init>(IIIILcom/google/crypto/tink/aead/r$d;Lcom/google/crypto/tink/aead/r$c;Lcom/google/crypto/tink/aead/r$a;)V

    .line 68
    return-object v2

    .line 69
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 71
    const-string v1, "variant is not set"

    .line 73
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 76
    throw v0

    .line 77
    :cond_1
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 79
    const-string v1, "hash type is not set"

    .line 81
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 84
    throw v0

    .line 85
    :cond_2
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 87
    const-string v1, "tag size is not set"

    .line 89
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 92
    throw v0

    .line 93
    :cond_3
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 95
    const-string v1, "iv size is not set"

    .line 97
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 100
    throw v0

    .line 101
    :cond_4
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 103
    const-string v1, "HMAC key size is not set"

    .line 105
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 108
    throw v0

    .line 109
    :cond_5
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 111
    const-string v1, "AES key size is not set"

    .line 113
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 116
    throw v0
.end method

.method public b(I)Lcom/google/crypto/tink/aead/r$b;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "aesKeySizeBytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    if-eq p1, v0, :cond_1

    .line 5
    const/16 v0, 0x18

    .line 7
    if-eq p1, v0, :cond_1

    .line 9
    const/16 v0, 0x20

    .line 11
    if-ne p1, v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Ljava/security/InvalidAlgorithmParameterException;

    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    move-result-object p1

    .line 20
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    const-string v1, "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported"

    .line 26
    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 33
    throw v0

    .line 34
    :cond_1
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/google/crypto/tink/aead/r$b;->a:Ljava/lang/Integer;

    .line 40
    return-object p0
.end method

.method public c(Lcom/google/crypto/tink/aead/r$c;)Lcom/google/crypto/tink/aead/r$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hashType"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/aead/r$b;->e:Lcom/google/crypto/tink/aead/r$c;

    .line 3
    return-object p0
.end method

.method public d(I)Lcom/google/crypto/tink/aead/r$b;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hmacKeySizeBytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/google/crypto/tink/aead/r$b;->b:Ljava/lang/Integer;

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Ljava/security/InvalidAlgorithmParameterException;

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object p1

    .line 18
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    const-string v1, "Invalid key size in bytes %d; HMAC key must be at least 16 bytes"

    .line 24
    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0
.end method

.method public e(I)Lcom/google/crypto/tink/aead/r$b;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "ivSizeBytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    const/16 v0, 0x10

    .line 7
    if-gt p1, v0, :cond_0

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/google/crypto/tink/aead/r$b;->c:Ljava/lang/Integer;

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    move-result-object p1

    .line 22
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    const-string v1, "Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes"

    .line 28
    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 35
    throw v0
.end method

.method public f(I)Lcom/google/crypto/tink/aead/r$b;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "tagSizeBytes"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/google/crypto/tink/aead/r$b;->d:Ljava/lang/Integer;

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object p1

    .line 18
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    const-string v1, "Invalid tag size in bytes %d; must be at least 10 bytes"

    .line 24
    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0
.end method

.method public g(Lcom/google/crypto/tink/aead/r$d;)Lcom/google/crypto/tink/aead/r$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "variant"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/aead/r$b;->f:Lcom/google/crypto/tink/aead/r$d;

    .line 3
    return-object p0
.end method
