.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant;
.source "AttributeKey.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant<",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
        "TT;>;>;"
    }
.end annotation


# static fields
.field private static final pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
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
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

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

.method synthetic constructor <init>(ILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;-><init>(ILjava/lang/String;)V

    return-void
.end method

.method public static exists(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    .line 3
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->exists(Ljava/lang/String;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    .line 3
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    .line 9
    return-object p0
.end method

.method public static valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    return-object p0
.end method
