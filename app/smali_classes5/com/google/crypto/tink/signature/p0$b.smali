.class public Lcom/google/crypto/tink/signature/p0$b;
.super Ljava/lang/Object;
.source "RsaSsaPkcs1PrivateKey.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/signature/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field private static final h:I = 0xa


# instance fields
.field private a:Lcom/google/crypto/tink/signature/q0;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private b:Lx5/b;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private c:Lx5/b;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private d:Lx5/b;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private e:Lx5/b;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private f:Lx5/b;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private g:Lx5/b;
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
    iput-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->a:Lcom/google/crypto/tink/signature/q0;

    .line 4
    iput-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->b:Lx5/b;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->c:Lx5/b;

    .line 6
    iput-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->d:Lx5/b;

    .line 7
    iput-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->e:Lx5/b;

    .line 8
    iput-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->f:Lx5/b;

    .line 9
    iput-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->g:Lx5/b;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/crypto/tink/signature/p0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/signature/p0$b;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lcom/google/crypto/tink/signature/p0;
    .locals 11
    .annotation build Lcom/google/crypto/tink/a;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/signature/p0$b;->a:Lcom/google/crypto/tink/signature/q0;

    .line 3
    if-eqz v0, :cond_b

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/signature/p0$b;->c:Lx5/b;

    .line 7
    if-eqz v1, :cond_a

    .line 9
    iget-object v1, p0, Lcom/google/crypto/tink/signature/p0$b;->d:Lx5/b;

    .line 11
    if-eqz v1, :cond_a

    .line 13
    iget-object v1, p0, Lcom/google/crypto/tink/signature/p0$b;->b:Lx5/b;

    .line 15
    if-eqz v1, :cond_9

    .line 17
    iget-object v1, p0, Lcom/google/crypto/tink/signature/p0$b;->e:Lx5/b;

    .line 19
    if-eqz v1, :cond_8

    .line 21
    iget-object v1, p0, Lcom/google/crypto/tink/signature/p0$b;->f:Lx5/b;

    .line 23
    if-eqz v1, :cond_8

    .line 25
    iget-object v1, p0, Lcom/google/crypto/tink/signature/p0$b;->g:Lx5/b;

    .line 27
    if-eqz v1, :cond_7

    .line 29
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/q0;->i()Lcom/google/crypto/tink/signature/o0;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/google/crypto/tink/signature/o0;->e()Ljava/math/BigInteger;

    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/google/crypto/tink/signature/p0$b;->a:Lcom/google/crypto/tink/signature/q0;

    .line 39
    invoke-virtual {v1}, Lcom/google/crypto/tink/signature/q0;->g()Ljava/math/BigInteger;

    .line 42
    move-result-object v1

    .line 43
    iget-object v2, p0, Lcom/google/crypto/tink/signature/p0$b;->c:Lx5/b;

    .line 45
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 52
    move-result-object v2

    .line 53
    iget-object v3, p0, Lcom/google/crypto/tink/signature/p0$b;->d:Lx5/b;

    .line 55
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v3, v4}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 62
    move-result-object v3

    .line 63
    iget-object v4, p0, Lcom/google/crypto/tink/signature/p0$b;->b:Lx5/b;

    .line 65
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {v4, v5}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 72
    move-result-object v4

    .line 73
    iget-object v5, p0, Lcom/google/crypto/tink/signature/p0$b;->e:Lx5/b;

    .line 75
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v5, v6}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 82
    move-result-object v5

    .line 83
    iget-object v6, p0, Lcom/google/crypto/tink/signature/p0$b;->f:Lx5/b;

    .line 85
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 88
    move-result-object v7

    .line 89
    invoke-virtual {v6, v7}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 92
    move-result-object v6

    .line 93
    iget-object v7, p0, Lcom/google/crypto/tink/signature/p0$b;->g:Lx5/b;

    .line 95
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 98
    move-result-object v8

    .line 99
    invoke-virtual {v7, v8}, Lx5/b;->c(Lcom/google/crypto/tink/w1;)Ljava/math/BigInteger;

    .line 102
    move-result-object v7

    .line 103
    const/16 v8, 0xa

    .line 105
    invoke-virtual {v2, v8}, Ljava/math/BigInteger;->isProbablePrime(I)Z

    .line 108
    move-result v9

    .line 109
    if-eqz v9, :cond_6

    .line 111
    invoke-virtual {v3, v8}, Ljava/math/BigInteger;->isProbablePrime(I)Z

    .line 114
    move-result v8

    .line 115
    if-eqz v8, :cond_5

    .line 117
    invoke-virtual {v2, v3}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 120
    move-result-object v8

    .line 121
    invoke-virtual {v8, v1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_4

    .line 127
    sget-object v1, Ljava/math/BigInteger;->ONE:Ljava/math/BigInteger;

    .line 129
    invoke-virtual {v2, v1}, Ljava/math/BigInteger;->subtract(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 132
    move-result-object v8

    .line 133
    invoke-virtual {v3, v1}, Ljava/math/BigInteger;->subtract(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 136
    move-result-object v9

    .line 137
    invoke-virtual {v8, v9}, Ljava/math/BigInteger;->gcd(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 140
    move-result-object v10

    .line 141
    invoke-virtual {v8, v10}, Ljava/math/BigInteger;->divide(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 144
    move-result-object v10

    .line 145
    invoke-virtual {v10, v9}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 148
    move-result-object v10

    .line 149
    invoke-virtual {v0, v4}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 152
    move-result-object v4

    .line 153
    invoke-virtual {v4, v10}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 156
    move-result-object v4

    .line 157
    invoke-virtual {v4, v1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_3

    .line 163
    invoke-virtual {v0, v5}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 166
    move-result-object v4

    .line 167
    invoke-virtual {v4, v8}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v4, v1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 174
    move-result v4

    .line 175
    if-eqz v4, :cond_2

    .line 177
    invoke-virtual {v0, v6}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0, v9}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_1

    .line 191
    invoke-virtual {v3, v7}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_0

    .line 205
    new-instance v1, Lcom/google/crypto/tink/signature/p0;

    .line 207
    iget-object v2, p0, Lcom/google/crypto/tink/signature/p0$b;->a:Lcom/google/crypto/tink/signature/q0;

    .line 209
    iget-object v3, p0, Lcom/google/crypto/tink/signature/p0$b;->c:Lx5/b;

    .line 211
    iget-object v4, p0, Lcom/google/crypto/tink/signature/p0$b;->d:Lx5/b;

    .line 213
    iget-object v5, p0, Lcom/google/crypto/tink/signature/p0$b;->b:Lx5/b;

    .line 215
    iget-object v6, p0, Lcom/google/crypto/tink/signature/p0$b;->e:Lx5/b;

    .line 217
    iget-object v7, p0, Lcom/google/crypto/tink/signature/p0$b;->f:Lx5/b;

    .line 219
    iget-object v8, p0, Lcom/google/crypto/tink/signature/p0$b;->g:Lx5/b;

    .line 221
    const/4 v9, 0x0

    .line 222
    invoke-direct/range {v1 .. v9}, Lcom/google/crypto/tink/signature/p0;-><init>(Lcom/google/crypto/tink/signature/q0;Lx5/b;Lx5/b;Lx5/b;Lx5/b;Lx5/b;Lx5/b;Lcom/google/crypto/tink/signature/p0$a;)V

    .line 225
    return-object v1

    .line 226
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 228
    const-string v1, "qInv is invalid."

    .line 230
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 233
    throw v0

    .line 234
    :cond_1
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 236
    const-string v1, "dQ is invalid."

    .line 238
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 241
    throw v0

    .line 242
    :cond_2
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 244
    const-string v1, "dP is invalid."

    .line 246
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 249
    throw v0

    .line 250
    :cond_3
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 252
    const-string v1, "D is invalid."

    .line 254
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 257
    throw v0

    .line 258
    :cond_4
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 260
    const-string v1, "Prime p times prime q is not equal to the public key\'s modulus"

    .line 262
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 265
    throw v0

    .line 266
    :cond_5
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 268
    const-string v1, "q is not a prime"

    .line 270
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 273
    throw v0

    .line 274
    :cond_6
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 276
    const-string v1, "p is not a prime"

    .line 278
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 281
    throw v0

    .line 282
    :cond_7
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 284
    const-string v1, "Cannot build without CRT coefficient"

    .line 286
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 289
    throw v0

    .line 290
    :cond_8
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 292
    const-string v1, "Cannot build without prime exponents"

    .line 294
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 297
    throw v0

    .line 298
    :cond_9
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 300
    const-string v1, "Cannot build without private exponent"

    .line 302
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 305
    throw v0

    .line 306
    :cond_a
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 308
    const-string v1, "Cannot build without prime factors"

    .line 310
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 313
    throw v0

    .line 314
    :cond_b
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 316
    const-string v1, "Cannot build without a RSA SSA PKCS1 public key"

    .line 318
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 321
    throw v0
.end method

.method public b(Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "qInv"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/signature/p0$b;->g:Lx5/b;

    .line 3
    return-object p0
.end method

.method public c(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "dP",
            "dQ"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/signature/p0$b;->e:Lx5/b;

    .line 3
    iput-object p2, p0, Lcom/google/crypto/tink/signature/p0$b;->f:Lx5/b;

    .line 5
    return-object p0
.end method

.method public d(Lx5/b;Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "p",
            "q"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/signature/p0$b;->c:Lx5/b;

    .line 3
    iput-object p2, p0, Lcom/google/crypto/tink/signature/p0$b;->d:Lx5/b;

    .line 5
    return-object p0
.end method

.method public e(Lx5/b;)Lcom/google/crypto/tink/signature/p0$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "d"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/signature/p0$b;->b:Lx5/b;

    .line 3
    return-object p0
.end method

.method public f(Lcom/google/crypto/tink/signature/q0;)Lcom/google/crypto/tink/signature/p0$b;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "publicKey"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/signature/p0$b;->a:Lcom/google/crypto/tink/signature/q0;

    .line 3
    return-object p0
.end method
