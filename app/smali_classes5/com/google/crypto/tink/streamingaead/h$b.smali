.class public final Lcom/google/crypto/tink/streamingaead/h$b;
.super Ljava/lang/Object;
.source "AesCtrHmacStreamingParameters.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/streamingaead/h;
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

.field private c:Lcom/google/crypto/tink/streamingaead/h$c;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private d:Lcom/google/crypto/tink/streamingaead/h$c;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private e:Ljava/lang/Integer;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private f:Ljava/lang/Integer;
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
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->a:Ljava/lang/Integer;

    .line 7
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 9
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->c:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 11
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->d:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 13
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 15
    iput-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->f:Ljava/lang/Integer;

    .line 17
    return-void
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/streamingaead/h;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->a:Ljava/lang/Integer;

    .line 3
    if-eqz v0, :cond_d

    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 7
    if-eqz v0, :cond_c

    .line 9
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->c:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 11
    if-eqz v1, :cond_b

    .line 13
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->d:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 15
    if-eqz v1, :cond_a

    .line 17
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 19
    if-eqz v1, :cond_9

    .line 21
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->f:Ljava/lang/Integer;

    .line 23
    if-eqz v1, :cond_8

    .line 25
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result v0

    .line 29
    const/16 v1, 0x10

    .line 31
    const/16 v2, 0x20

    .line 33
    if-eq v0, v1, :cond_1

    .line 35
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 37
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v0

    .line 41
    if-ne v0, v2, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 46
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    const-string v2, "derivedKeySizeBytes needs to be 16 or 32, not "

    .line 50
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    iget-object v2, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 65
    throw v0

    .line 66
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->a:Ljava/lang/Integer;

    .line 68
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 71
    move-result v0

    .line 72
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 74
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 77
    move-result v1

    .line 78
    if-lt v0, v1, :cond_7

    .line 80
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->f:Ljava/lang/Integer;

    .line 82
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 85
    move-result v0

    .line 86
    iget-object v1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 88
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 91
    move-result v1

    .line 92
    iget-object v3, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 94
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 97
    move-result v3

    .line 98
    add-int/2addr v3, v1

    .line 99
    add-int/lit8 v3, v3, 0x8

    .line 101
    if-le v0, v3, :cond_6

    .line 103
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->d:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 105
    sget-object v1, Lcom/google/crypto/tink/streamingaead/h$c;->b:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 107
    if-ne v0, v1, :cond_2

    .line 109
    const/16 v1, 0x14

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    const/4 v1, 0x0

    .line 113
    :goto_1
    sget-object v3, Lcom/google/crypto/tink/streamingaead/h$c;->c:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 115
    if-ne v0, v3, :cond_3

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    move v2, v1

    .line 119
    :goto_2
    sget-object v1, Lcom/google/crypto/tink/streamingaead/h$c;->d:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 121
    if-ne v0, v1, :cond_4

    .line 123
    const/16 v2, 0x40

    .line 125
    :cond_4
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 127
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 130
    move-result v0

    .line 131
    const/16 v1, 0xa

    .line 133
    if-lt v0, v1, :cond_5

    .line 135
    iget-object v0, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 137
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 140
    move-result v0

    .line 141
    if-gt v0, v2, :cond_5

    .line 143
    new-instance v3, Lcom/google/crypto/tink/streamingaead/h;

    .line 145
    iget-object v4, p0, Lcom/google/crypto/tink/streamingaead/h$b;->a:Ljava/lang/Integer;

    .line 147
    iget-object v5, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 149
    iget-object v6, p0, Lcom/google/crypto/tink/streamingaead/h$b;->c:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 151
    iget-object v7, p0, Lcom/google/crypto/tink/streamingaead/h$b;->d:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 153
    iget-object v8, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 155
    iget-object v9, p0, Lcom/google/crypto/tink/streamingaead/h$b;->f:Ljava/lang/Integer;

    .line 157
    const/4 v10, 0x0

    .line 158
    invoke-direct/range {v3 .. v10}, Lcom/google/crypto/tink/streamingaead/h;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/google/crypto/tink/streamingaead/h$c;Lcom/google/crypto/tink/streamingaead/h$c;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/google/crypto/tink/streamingaead/h$a;)V

    .line 161
    return-object v3

    .line 162
    :cond_5
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 164
    const-string v1, "hmacTagSize must be in range [10, "

    .line 166
    const-string v3, "], but is "

    .line 168
    invoke-static {v1, v2, v3}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    move-result-object v1

    .line 172
    iget-object v2, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 174
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 177
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    move-result-object v1

    .line 181
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 184
    throw v0

    .line 185
    :cond_6
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 187
    new-instance v1, Ljava/lang/StringBuilder;

    .line 189
    const-string v2, "ciphertextSegmentSizeBytes needs to be at least derivedKeySizeBytes + hmacTagSizeBytes + 9, i.e., "

    .line 191
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    iget-object v2, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 196
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 199
    move-result v2

    .line 200
    iget-object v3, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 202
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 205
    move-result v3

    .line 206
    add-int/2addr v3, v2

    .line 207
    add-int/lit8 v3, v3, 0x9

    .line 209
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 212
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    move-result-object v1

    .line 216
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 219
    throw v0

    .line 220
    :cond_7
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 222
    new-instance v1, Ljava/lang/StringBuilder;

    .line 224
    const-string v2, "keySizeBytes needs to be at least derivedKeySizeBytes, i.e., "

    .line 226
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 229
    iget-object v2, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 231
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 234
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    move-result-object v1

    .line 238
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 241
    throw v0

    .line 242
    :cond_8
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 244
    const-string v1, "ciphertextSegmentSizeBytes needs to be set"

    .line 246
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 249
    throw v0

    .line 250
    :cond_9
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 252
    const-string v1, "hmacTagSizeBytes needs to be set"

    .line 254
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 257
    throw v0

    .line 258
    :cond_a
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 260
    const-string v1, "hmacHashType needs to be set"

    .line 262
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 265
    throw v0

    .line 266
    :cond_b
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 268
    const-string v1, "hkdfHashType needs to be set"

    .line 270
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 273
    throw v0

    .line 274
    :cond_c
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 276
    const-string v1, "derivedKeySizeBytes needs to be set"

    .line 278
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 281
    throw v0

    .line 282
    :cond_d
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 284
    const-string v1, "keySizeBytes needs to be set"

    .line 286
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 289
    throw v0
.end method

.method public b(I)Lcom/google/crypto/tink/streamingaead/h$b;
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
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->f:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method

.method public c(I)Lcom/google/crypto/tink/streamingaead/h$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "derivedKeySizeBytes"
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
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->b:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method

.method public d(Lcom/google/crypto/tink/streamingaead/h$c;)Lcom/google/crypto/tink/streamingaead/h$b;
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
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->c:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 3
    return-object p0
.end method

.method public e(Lcom/google/crypto/tink/streamingaead/h$c;)Lcom/google/crypto/tink/streamingaead/h$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hmacHashType"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->d:Lcom/google/crypto/tink/streamingaead/h$c;

    .line 3
    return-object p0
.end method

.method public f(Ljava/lang/Integer;)Lcom/google/crypto/tink/streamingaead/h$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hmacTagSizeBytes"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->e:Ljava/lang/Integer;

    .line 3
    return-object p0
.end method

.method public g(I)Lcom/google/crypto/tink/streamingaead/h$b;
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
    iput-object p1, p0, Lcom/google/crypto/tink/streamingaead/h$b;->a:Ljava/lang/Integer;

    .line 7
    return-object p0
.end method
