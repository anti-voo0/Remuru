.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;
.super Ljavax/net/ssl/SSLHandshakeException;
.source "StacklessSSLHandshakeException.java"


# static fields
.field private static final serialVersionUID:J = -0x11465a961db3763dL


# direct methods
.method private constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Ljavax/net/ssl/SSLHandshakeException;-><init>(Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method static newInstance(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThrowableUtil;->unknownStackTrace(Ljava/lang/Throwable;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Throwable;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;

    .line 12
    return-object p0
.end method


# virtual methods
.method public fillInStackTrace()Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method
