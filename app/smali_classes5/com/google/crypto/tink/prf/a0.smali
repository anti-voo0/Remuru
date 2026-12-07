.class public final Lcom/google/crypto/tink/prf/a0;
.super Ljava/lang/Object;
.source "PrfConfig.java"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/prf/l;->g()Ljava/lang/String;

    .line 4
    const-string v0, "type.googleapis.com/google.crypto.tink.HkdfPrfKey"

    .line 6
    sput-object v0, Lcom/google/crypto/tink/prf/a0;->a:Ljava/lang/String;

    .line 8
    invoke-static {}, Lcom/google/crypto/tink/prf/s;->e()Ljava/lang/String;

    .line 11
    const-string v0, "type.googleapis.com/google.crypto.tink.HmacPrfKey"

    .line 13
    sput-object v0, Lcom/google/crypto/tink/prf/a0;->b:Ljava/lang/String;

    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/prf/j0;->d()V

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-static {v0}, Lcom/google/crypto/tink/prf/s;->j(Z)V

    .line 8
    invoke-static {}, Lcom/google/crypto/tink/config/internal/c;->e()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {v0}, Lcom/google/crypto/tink/prf/e;->i(Z)V

    .line 18
    invoke-static {v0}, Lcom/google/crypto/tink/prf/l;->k(Z)V

    .line 21
    return-void
.end method
