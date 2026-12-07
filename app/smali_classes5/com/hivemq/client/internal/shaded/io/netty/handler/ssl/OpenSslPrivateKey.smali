.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;
.source "OpenSslPrivateKey.java"

# interfaces
.implements Ljava/security/PrivateKey;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey$OpenSslPrivateKeyMaterial;
    }
.end annotation


# instance fields
.field private privateKeyAddress:J


# direct methods
.method constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;-><init>()V

    .line 4
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->privateKeyAddress:J

    .line 6
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;)J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->privateKeyAddress()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private privateKeyAddress()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->privateKeyAddress:J

    .line 9
    return-wide v0

    .line 10
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;

    .line 12
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;-><init>()V

    .line 15
    throw v0
.end method


# virtual methods
.method protected deallocate()V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->privateKeyAddress:J

    .line 3
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->freePrivateKey(J)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->privateKeyAddress:J

    .line 10
    return-void
.end method

.method public destroy()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->release(I)Z

    .line 8
    return-void
.end method

.method public getAlgorithm()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "unknown"

    .line 3
    return-object v0
.end method

.method public getEncoded()[B
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getFormat()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public isDestroyed()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method newKeyMaterial(J[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterial;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey$OpenSslPrivateKeyMaterial;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey$OpenSslPrivateKeyMaterial;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;J[Ljava/security/cert/X509Certificate;)V

    .line 6
    return-object v0
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;
    .locals 0

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKey;

    move-result-object p1

    return-object p1
.end method
