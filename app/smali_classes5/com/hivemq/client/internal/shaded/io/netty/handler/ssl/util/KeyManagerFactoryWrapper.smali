.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/KeyManagerFactoryWrapper;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;
.source "KeyManagerFactoryWrapper.java"


# instance fields
.field private final km:Ljavax/net/ssl/KeyManager;


# direct methods
.method public constructor <init>(Ljavax/net/ssl/KeyManager;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;-><init>()V

    .line 4
    const-string v0, "km"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljavax/net/ssl/KeyManager;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/KeyManagerFactoryWrapper;->km:Ljavax/net/ssl/KeyManager;

    .line 14
    return-void
.end method


# virtual methods
.method protected engineGetKeyManagers()[Ljavax/net/ssl/KeyManager;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/KeyManagerFactoryWrapper;->km:Ljavax/net/ssl/KeyManager;

    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljavax/net/ssl/KeyManager;

    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 9
    return-object v1
.end method

.method protected engineInit(Ljava/security/KeyStore;[C)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected engineInit(Ljavax/net/ssl/ManagerFactoryParameters;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    return-void
.end method
