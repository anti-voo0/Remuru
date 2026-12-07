.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders$InstanceInitializer;
.super Ljava/lang/Object;
.source "EmptyHttpHeaders.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "InstanceInitializer"
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final EMPTY_HEADERS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders$InstanceInitializer;->EMPTY_HEADERS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;

    .line 8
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

.method static synthetic access$000()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders$InstanceInitializer;->EMPTY_HEADERS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;

    .line 3
    return-object v0
.end method
