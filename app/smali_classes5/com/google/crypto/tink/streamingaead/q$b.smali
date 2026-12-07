.class public final Lcom/google/crypto/tink/streamingaead/q$b;
.super Ljava/lang/Object;
.source "AesGcmHkdfStreamingParameters.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/streamingaead/q;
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

.field private c:Lcom/google/crypto/tink/streamingaead/q$c;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private d:Ljava/lang/Integer;
    .annotation runtime Ltb/h;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->a:Ljava/lang/Integer;

    .line 7
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 9
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->c:Lcom/google/crypto/tink/streamingaead/q$c;

    .line 11
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->d:Ljava/lang/Integer;

    .line 13
    return-void
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/streamingaead/q;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->a:Ljava/lang/Integer;

    .line 3
    if-eqz v0, :cond_7

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 7
    if-eqz v0, :cond_6

    .line 9
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->c:Lcom/google/crypto/tink/streamingaead/q$c;

    .line 11
    if-eqz v1, :cond_5

    .line 13
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->d:Ljava/lang/Integer;

    .line 15
    if-eqz v1, :cond_4

    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v0

    .line 21
    const/16 v1, 0x10

    .line 23
    if-eq v0, v1, :cond_1

    .line 25
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x20

    .line 33
    if-ne v0, v1, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    const-string v2, "derivedAesGcmKeySizeBytes needs to be 16 or 32, not "

    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    iget-object v2, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 57
    throw v0

    .line 58
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->a:Ljava/lang/Integer;

    .line 60
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 63
    move-result v0

    .line 64
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 66
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 69
    move-result v1

    .line 70
    if-lt v0, v1, :cond_3

    .line 72
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/q$b;->d:Ljava/lang/Integer;

    .line 74
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 77
    move-result v0

    .line 78
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 80
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 83
    move-result v1

    .line 84
    add-int/lit8 v1, v1, 0x18

    .line 86
    if-le v0, v1, :cond_2

    .line 88
    new-instance v2, Lcom/google/crypto/tink/streamingaead/q;

    .line 90
    iget-object v3, p0, Lcom/google/crypto/tink/streamingaead/q$b;->a:Ljava/lang/Integer;

    .line 92
    iget-object v4, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 94
    iget-object v5, p0, Lcom/google/crypto/tink/streamingaead/q$b;->c:Lcom/google/crypto/tink/streamingaead/q$c;

    .line 96
    iget-object v6, p0, Lcom/google/crypto/tink/streamingaead/q$b;->d:Ljava/lang/Integer;

    .line 98
    const/4 v7, 0x0

    .line 99
    invoke-direct/range {v2 .. v7}, Lcom/google/crypto/tink/streamingaead/q;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/google/crypto/tink/streamingaead/q$c;Ljava/lang/Integer;Lcom/google/crypto/tink/streamingaead/q$a;)V

    .line 102
    return-object v2

    .line 103
    :cond_2
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 105
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    const-string v2, "ciphertextSegmentSizeBytes needs to be at least derivedAesGcmKeySizeBytes + 25, i.e., "

    .line 109
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    iget-object v2, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 114
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 117
    move-result v2

    .line 118
    add-int/lit8 v2, v2, 0x19

    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 130
    throw v0

    .line 131
    :cond_3
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 135
    const-string v2, "keySizeBytes needs to be at least derivedAesGcmKeySizeBytes, i.e., "

    .line 137
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    iget-object v2, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 142
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 145
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    move-result-object v1

    .line 149
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 152
    throw v0

    .line 153
    :cond_4
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 155
    const-string v1, "ciphertextSegmentSizeBytes needs to be set"

    .line 157
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 160
    throw v0

    .line 161
    :cond_5
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 163
    const-string v1, "hkdfHashType needs to be set"

    .line 165
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 168
    throw v0

    .line 169
    :cond_6
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 171
    const-string v1, "derivedAesGcmKeySizeBytes needs to be set"

    .line 173
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 176
    throw v0

    .line 177
    :cond_7
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 179
    const-string v1, "keySizeBytes needs to be set"

    .line 181
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 184
    throw v0
.end method

.method public b(I)Lcom/google/crypto/tink/streamingaead/q$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "ciphertextSegmentSizeBytes"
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
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->d:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method

.method public c(I)Lcom/google/crypto/tink/streamingaead/q$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "derivedAesGcmKeySizeBytes"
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
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->b:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method

.method public d(Lcom/google/crypto/tink/streamingaead/q$c;)Lcom/google/crypto/tink/streamingaead/q$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hkdfHashType"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->c:Lcom/google/crypto/tink/streamingaead/q$c;

    .line 3
    return-object p0
.end method

.method public e(I)Lcom/google/crypto/tink/streamingaead/q$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "keySizeBytes"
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
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/q$b;->a:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method
