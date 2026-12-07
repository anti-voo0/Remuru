.class public final Lcom/google/crypto/tink/aead/q1$c;
.super Ljava/lang/Object;
.source "LegacyKmsEnvelopeAeadParameters.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/aead/q1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Ly5/j;
.end annotation


# static fields
.field public static final b:Lcom/google/crypto/tink/aead/q1$c;

.field public static final c:Lcom/google/crypto/tink/aead/q1$c;

.field public static final d:Lcom/google/crypto/tink/aead/q1$c;

.field public static final e:Lcom/google/crypto/tink/aead/q1$c;

.field public static final f:Lcom/google/crypto/tink/aead/q1$c;

.field public static final g:Lcom/google/crypto/tink/aead/q1$c;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/aead/q1$c;

    .line 3
    const-string v1, "ASSUME_AES_GCM"

    .line 5
    invoke-direct {v0, v1}, Lcom/google/crypto/tink/aead/q1$c;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Lcom/google/crypto/tink/aead/q1$c;->b:Lcom/google/crypto/tink/aead/q1$c;

    .line 10
    new-instance v0, Lcom/google/crypto/tink/aead/q1$c;

    .line 12
    const-string v1, "ASSUME_XCHACHA20POLY1305"

    .line 14
    invoke-direct {v0, v1}, Lcom/google/crypto/tink/aead/q1$c;-><init>(Ljava/lang/String;)V

    .line 17
    sput-object v0, Lcom/google/crypto/tink/aead/q1$c;->c:Lcom/google/crypto/tink/aead/q1$c;

    .line 19
    new-instance v0, Lcom/google/crypto/tink/aead/q1$c;

    .line 21
    const-string v1, "ASSUME_CHACHA20POLY1305"

    .line 23
    invoke-direct {v0, v1}, Lcom/google/crypto/tink/aead/q1$c;-><init>(Ljava/lang/String;)V

    .line 26
    sput-object v0, Lcom/google/crypto/tink/aead/q1$c;->d:Lcom/google/crypto/tink/aead/q1$c;

    .line 28
    new-instance v0, Lcom/google/crypto/tink/aead/q1$c;

    .line 30
    const-string v1, "ASSUME_AES_CTR_HMAC"

    .line 32
    invoke-direct {v0, v1}, Lcom/google/crypto/tink/aead/q1$c;-><init>(Ljava/lang/String;)V

    .line 35
    sput-object v0, Lcom/google/crypto/tink/aead/q1$c;->e:Lcom/google/crypto/tink/aead/q1$c;

    .line 37
    new-instance v0, Lcom/google/crypto/tink/aead/q1$c;

    .line 39
    const-string v1, "ASSUME_AES_EAX"

    .line 41
    invoke-direct {v0, v1}, Lcom/google/crypto/tink/aead/q1$c;-><init>(Ljava/lang/String;)V

    .line 44
    sput-object v0, Lcom/google/crypto/tink/aead/q1$c;->f:Lcom/google/crypto/tink/aead/q1$c;

    .line 46
    new-instance v0, Lcom/google/crypto/tink/aead/q1$c;

    .line 48
    const-string v1, "ASSUME_AES_GCM_SIV"

    .line 50
    invoke-direct {v0, v1}, Lcom/google/crypto/tink/aead/q1$c;-><init>(Ljava/lang/String;)V

    .line 53
    sput-object v0, Lcom/google/crypto/tink/aead/q1$c;->g:Lcom/google/crypto/tink/aead/q1$c;

    .line 55
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "name"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/aead/q1$c;->a:Ljava/lang/String;

    .line 6
    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/q1$c;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method
