.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant;
.source "SslContextOption.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
        "TT;>;>;"
    }
.end annotation


# static fields
.field private static final pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    .line 8
    return-void
.end method

.method private constructor <init>(ILjava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant;-><init>(ILjava/lang/String;)V

    return-void
.end method

.method synthetic constructor <init>(ILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;-><init>(ILjava/lang/String;)V

    return-void
.end method

.method protected constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->nextId()I

    move-result v0

    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;-><init>(ILjava/lang/String;)V

    return-void
.end method

.method public static exists(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    .line 3
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->exists(Ljava/lang/String;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;

    return-object p0
.end method


# virtual methods
.method public validate(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    return-void
.end method
