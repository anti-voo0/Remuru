.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;
.super Ljava/lang/Object;
.source "CipherSuiteConverter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "CachedValue"
.end annotation


# static fields
.field private static final NULL:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;


# instance fields
.field final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;-><init>(Ljava/lang/String;)V

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;->NULL:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;

    .line 9
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;->value:Ljava/lang/String;

    .line 6
    return-void
.end method

.method static of(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;

    .line 5
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;-><init>(Ljava/lang/String;)V

    .line 8
    return-object v0

    .line 9
    :cond_0
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;->NULL:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteConverter$CachedValue;

    .line 11
    return-object p0
.end method
