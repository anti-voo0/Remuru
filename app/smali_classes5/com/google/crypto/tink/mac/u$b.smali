.class public final Lcom/google/crypto/tink/mac/u$b;
.super Ljava/lang/Object;
.source "HmacParameters.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/mac/u;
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

.field private c:Lcom/google/crypto/tink/mac/u$c;

.field private d:Lcom/google/crypto/tink/mac/u$d;


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->a:Ljava/lang/Integer;

    .line 4
    iput-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->b:Ljava/lang/Integer;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->c:Lcom/google/crypto/tink/mac/u$c;

    .line 6
    sget-object v0, Lcom/google/crypto/tink/mac/u$d;->e:Lcom/google/crypto/tink/mac/u$d;

    iput-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->d:Lcom/google/crypto/tink/mac/u$d;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/crypto/tink/mac/u$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/mac/u$b;-><init>()V

    return-void
.end method

.method private static f(ILcom/google/crypto/tink/mac/u$c;)V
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
    const/16 v0, 0xa

    .line 3
    if-lt p0, v0, :cond_a

    .line 5
    sget-object v0, Lcom/google/crypto/tink/mac/u$c;->b:Lcom/google/crypto/tink/mac/u$c;

    .line 7
    if-ne p1, v0, :cond_1

    .line 9
    const/16 p1, 0x14

    .line 11
    if-gt p0, p1, :cond_0

    .line 13
    goto/16 :goto_0

    .line 15
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 17
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    move-result-object p0

    .line 21
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 24
    move-result-object p0

    .line 25
    const-string v0, "Invalid tag size in bytes %d; can be at most 20 bytes for SHA1"

    .line 27
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    move-result-object p0

    .line 31
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1

    .line 35
    :cond_1
    sget-object v0, Lcom/google/crypto/tink/mac/u$c;->c:Lcom/google/crypto/tink/mac/u$c;

    .line 37
    if-ne p1, v0, :cond_3

    .line 39
    const/16 p1, 0x1c

    .line 41
    if-gt p0, p1, :cond_2

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 46
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    move-result-object p0

    .line 50
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 53
    move-result-object p0

    .line 54
    const-string v0, "Invalid tag size in bytes %d; can be at most 28 bytes for SHA224"

    .line 56
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    move-result-object p0

    .line 60
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :cond_3
    sget-object v0, Lcom/google/crypto/tink/mac/u$c;->d:Lcom/google/crypto/tink/mac/u$c;

    .line 66
    if-ne p1, v0, :cond_5

    .line 68
    const/16 p1, 0x20

    .line 70
    if-gt p0, p1, :cond_4

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 75
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    move-result-object p0

    .line 79
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 82
    move-result-object p0

    .line 83
    const-string v0, "Invalid tag size in bytes %d; can be at most 32 bytes for SHA256"

    .line 85
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    move-result-object p0

    .line 89
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 92
    throw p1

    .line 93
    :cond_5
    sget-object v0, Lcom/google/crypto/tink/mac/u$c;->e:Lcom/google/crypto/tink/mac/u$c;

    .line 95
    if-ne p1, v0, :cond_7

    .line 97
    const/16 p1, 0x30

    .line 99
    if-gt p0, p1, :cond_6

    .line 101
    goto :goto_0

    .line 102
    :cond_6
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 104
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    move-result-object p0

    .line 108
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 111
    move-result-object p0

    .line 112
    const-string v0, "Invalid tag size in bytes %d; can be at most 48 bytes for SHA384"

    .line 114
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    move-result-object p0

    .line 118
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 121
    throw p1

    .line 122
    :cond_7
    sget-object v0, Lcom/google/crypto/tink/mac/u$c;->f:Lcom/google/crypto/tink/mac/u$c;

    .line 124
    if-ne p1, v0, :cond_9

    .line 126
    const/16 p1, 0x40

    .line 128
    if-gt p0, p1, :cond_8

    .line 130
    :goto_0
    return-void

    .line 131
    :cond_8
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 133
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    move-result-object p0

    .line 137
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 140
    move-result-object p0

    .line 141
    const-string v0, "Invalid tag size in bytes %d; can be at most 64 bytes for SHA512"

    .line 143
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    move-result-object p0

    .line 147
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 150
    throw p1

    .line 151
    :cond_9
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 153
    const-string p1, "unknown hash type; must be SHA256, SHA384 or SHA512"

    .line 155
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 158
    throw p0

    .line 159
    :cond_a
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 161
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    move-result-object p0

    .line 165
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 168
    move-result-object p0

    .line 169
    const-string v0, "Invalid tag size in bytes %d; must be at least 10 bytes"

    .line 171
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    move-result-object p0

    .line 175
    invoke-direct {p1, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 178
    throw p1
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/mac/u;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->a:Ljava/lang/Integer;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/mac/u$b;->b:Ljava/lang/Integer;

    .line 7
    if-eqz v1, :cond_3

    .line 9
    iget-object v1, p0, Lcom/google/crypto/tink/mac/u$b;->c:Lcom/google/crypto/tink/mac/u$c;

    .line 11
    if-eqz v1, :cond_2

    .line 13
    iget-object v1, p0, Lcom/google/crypto/tink/mac/u$b;->d:Lcom/google/crypto/tink/mac/u$d;

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v0

    .line 21
    const/16 v1, 0x10

    .line 23
    if-lt v0, v1, :cond_0

    .line 25
    iget-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->b:Ljava/lang/Integer;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lcom/google/crypto/tink/mac/u$b;->c:Lcom/google/crypto/tink/mac/u$c;

    .line 33
    invoke-static {v0, v1}, Lcom/google/crypto/tink/mac/u$b;->f(ILcom/google/crypto/tink/mac/u$c;)V

    .line 36
    new-instance v2, Lcom/google/crypto/tink/mac/u;

    .line 38
    iget-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->a:Ljava/lang/Integer;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 43
    move-result v3

    .line 44
    iget-object v0, p0, Lcom/google/crypto/tink/mac/u$b;->b:Ljava/lang/Integer;

    .line 46
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 49
    move-result v4

    .line 50
    iget-object v5, p0, Lcom/google/crypto/tink/mac/u$b;->d:Lcom/google/crypto/tink/mac/u$d;

    .line 52
    iget-object v6, p0, Lcom/google/crypto/tink/mac/u$b;->c:Lcom/google/crypto/tink/mac/u$c;

    .line 54
    const/4 v7, 0x0

    .line 55
    invoke-direct/range {v2 .. v7}, Lcom/google/crypto/tink/mac/u;-><init>(IILcom/google/crypto/tink/mac/u$d;Lcom/google/crypto/tink/mac/u$c;Lcom/google/crypto/tink/mac/u$a;)V

    .line 58
    return-object v2

    .line 59
    :cond_0
    new-instance v0, Ljava/security/InvalidAlgorithmParameterException;

    .line 61
    iget-object v1, p0, Lcom/google/crypto/tink/mac/u$b;->a:Ljava/lang/Integer;

    .line 63
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 66
    move-result-object v1

    .line 67
    const-string v2, "Invalid key size in bytes %d; must be at least 16 bytes"

    .line 69
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v0, v1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 76
    throw v0

    .line 77
    :cond_1
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 79
    const-string v1, "variant is not set"

    .line 81
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 84
    throw v0

    .line 85
    :cond_2
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 87
    const-string v1, "hash type is not set"

    .line 89
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 92
    throw v0

    .line 93
    :cond_3
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 95
    const-string v1, "tag size is not set"

    .line 97
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 100
    throw v0

    .line 101
    :cond_4
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 103
    const-string v1, "key size is not set"

    .line 105
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 108
    throw v0
.end method

.method public b(Lcom/google/crypto/tink/mac/u$c;)Lcom/google/crypto/tink/mac/u$b;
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
    iput-object p1, p0, Lcom/google/crypto/tink/mac/u$b;->c:Lcom/google/crypto/tink/mac/u$c;

    .line 3
    return-object p0
.end method

.method public c(I)Lcom/google/crypto/tink/mac/u$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "keySizeBytes"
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
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/crypto/tink/mac/u$b;->a:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method

.method public d(I)Lcom/google/crypto/tink/mac/u$b;
    .locals 0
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
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/crypto/tink/mac/u$b;->b:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method

.method public e(Lcom/google/crypto/tink/mac/u$d;)Lcom/google/crypto/tink/mac/u$b;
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
    iput-object p1, p0, Lcom/google/crypto/tink/mac/u$b;->d:Lcom/google/crypto/tink/mac/u$d;

    .line 3
    return-object p0
.end method
