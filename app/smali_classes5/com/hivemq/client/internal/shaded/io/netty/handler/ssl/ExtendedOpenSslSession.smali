.class abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;
.super Ljavax/net/ssl/ExtendedSSLSession;
.source "ExtendedOpenSslSession.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;


# annotations
.annotation build Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SuppressJava6Requirement;
    reason = "Usage guarded by java version check"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession$SSLSessionBindingListenerDecorator;
    }
.end annotation


# static fields
.field private static final LOCAL_SUPPORTED_SIGNATURE_ALGORITHMS:[Ljava/lang/String;


# instance fields
.field private final wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    .line 1
    const-string v9, "SHA1withECDSA"

    .line 3
    const-string v10, "RSASSA-PSS"

    .line 5
    const-string v0, "SHA512withRSA"

    .line 7
    const-string v1, "SHA512withECDSA"

    .line 9
    const-string v2, "SHA384withRSA"

    .line 11
    const-string v3, "SHA384withECDSA"

    .line 13
    const-string v4, "SHA256withRSA"

    .line 15
    const-string v5, "SHA256withECDSA"

    .line 17
    const-string v6, "SHA224withRSA"

    .line 19
    const-string v7, "SHA224withECDSA"

    .line 21
    const-string v8, "SHA1withRSA"

    .line 23
    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->LOCAL_SUPPORTED_SIGNATURE_ALGORITHMS:[Ljava/lang/String;

    .line 29
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljavax/net/ssl/ExtendedSSLSession;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 6
    return-void
.end method


# virtual methods
.method public final getApplicationBufferSize()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getApplicationBufferSize()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getCipherSuite()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getCipherSuite()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getCreationTime()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getCreationTime()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getId()[B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getId()[B

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getLastAccessedTime()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getLastAccessedTime()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getLocalCertificates()[Ljava/security/cert/Certificate;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getLocalCertificates()[Ljava/security/cert/Certificate;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getLocalPrincipal()Ljava/security/Principal;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getLocalPrincipal()Ljava/security/Principal;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getLocalSupportedSignatureAlgorithms()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->LOCAL_SUPPORTED_SIGNATURE_ALGORITHMS:[Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ljava/lang/String;

    .line 9
    return-object v0
.end method

.method public final getPacketBufferSize()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getPacketBufferSize()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getPeerCertificateChain()[Ljavax/security/cert/X509Certificate;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLPeerUnverifiedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getPeerCertificateChain()[Ljavax/security/cert/X509Certificate;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getPeerCertificates()[Ljava/security/cert/Certificate;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLPeerUnverifiedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getPeerCertificates()[Ljava/security/cert/Certificate;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getPeerHost()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getPeerHost()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getPeerPort()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getPeerPort()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getPeerPrincipal()Ljava/security/Principal;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLPeerUnverifiedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getPeerPrincipal()Ljava/security/Principal;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getPeerSupportedSignatureAlgorithms()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public getProtocol()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getProtocol()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public abstract getRequestedServerNames()Ljava/util/List;
.end method

.method public final getSessionContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;->getSessionContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getSessionContext()Ljavax/net/ssl/SSLSessionContext;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->getSessionContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;

    move-result-object v0

    return-object v0
.end method

.method public getStatusResponses()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final getValue(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0, p1}, Ljavax/net/ssl/SSLSession;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession$SSLSessionBindingListenerDecorator;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession$SSLSessionBindingListenerDecorator;

    .line 13
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession$SSLSessionBindingListenerDecorator;->delegate:Ljavax/net/ssl/SSLSessionBindingListener;

    .line 15
    :cond_0
    return-object p1
.end method

.method public final getValueNames()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->getValueNames()[Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public handshakeFinished([BLjava/lang/String;Ljava/lang/String;[B[[BJJ)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-wide/from16 v6, p6

    .line 10
    move-wide/from16 v8, p8

    .line 12
    invoke-interface/range {v0 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;->handshakeFinished([BLjava/lang/String;Ljava/lang/String;[B[[BJJ)V

    .line 15
    return-void
.end method

.method public final invalidate()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->invalidate()V

    .line 6
    return-void
.end method

.method public final isValid()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Ljavax/net/ssl/SSLSession;->isValid()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final putValue(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p2, Ljavax/net/ssl/SSLSessionBindingListener;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession$SSLSessionBindingListenerDecorator;

    .line 7
    check-cast p2, Ljavax/net/ssl/SSLSessionBindingListener;

    .line 9
    invoke-direct {v0, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession$SSLSessionBindingListenerDecorator;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;Ljavax/net/ssl/SSLSessionBindingListener;)V

    .line 12
    move-object p2, v0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 15
    invoke-interface {v0, p1, p2}, Ljavax/net/ssl/SSLSession;->putValue(Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    return-void
.end method

.method public final removeValue(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0, p1}, Ljavax/net/ssl/SSLSession;->removeValue(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;->sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final setLocalCertificate([Ljava/security/cert/Certificate;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;->setLocalCertificate([Ljava/security/cert/Certificate;)V

    .line 6
    return-void
.end method

.method public setSessionId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;->setSessionId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V

    .line 6
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "ExtendedOpenSslSession{wrapped="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x7d

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final tryExpandApplicationBufferSize(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ExtendedOpenSslSession;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;->tryExpandApplicationBufferSize(I)V

    .line 6
    return-void
.end method
