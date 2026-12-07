.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;
.source "SslContextOption.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method protected newConstant(ILjava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;-><init>(ILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption$1;)V

    return-object v0
.end method

.method protected bridge synthetic newConstant(ILjava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption$1;->newConstant(ILjava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;

    move-result-object p1

    return-object p1
.end method
