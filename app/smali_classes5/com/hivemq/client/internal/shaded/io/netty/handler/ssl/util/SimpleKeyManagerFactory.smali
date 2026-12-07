.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;
.super Ljavax/net/ssl/KeyManagerFactory;
.source "SimpleKeyManagerFactory.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi;
    }
.end annotation


# static fields
.field private static final CURRENT_SPI:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi;",
            ">;"
        }
    .end annotation
.end field

.field private static final PROVIDER:Ljava/security/Provider;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$1;

    .line 3
    const-string v1, ""

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$1;-><init>(Ljava/lang/String;DLjava/lang/String;)V

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;->PROVIDER:Ljava/security/Provider;

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$2;

    .line 14
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$2;-><init>()V

    .line 17
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;->CURRENT_SPI:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 19
    return-void
.end method

.method protected constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, ""

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method protected constructor <init>(Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;->CURRENT_SPI:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljavax/net/ssl/KeyManagerFactorySpi;

    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;->PROVIDER:Ljava/security/Provider;

    const-string v3, "name"

    invoke-static {p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-direct {p0, v1, v2, p1}, Ljavax/net/ssl/KeyManagerFactory;-><init>(Ljavax/net/ssl/KeyManagerFactorySpi;Ljava/security/Provider;Ljava/lang/String;)V

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi;

    invoke-virtual {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi;->init(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/SimpleKeyManagerFactory;)V

    .line 4
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->remove()V

    return-void
.end method


# virtual methods
.method protected abstract engineGetKeyManagers()[Ljavax/net/ssl/KeyManager;
.end method

.method protected abstract engineInit(Ljava/security/KeyStore;[C)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract engineInit(Ljavax/net/ssl/ManagerFactoryParameters;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
