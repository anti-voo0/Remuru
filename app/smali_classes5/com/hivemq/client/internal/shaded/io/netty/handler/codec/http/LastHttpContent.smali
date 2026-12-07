.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.super Ljava/lang/Object;
.source "LastHttpContent.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;


# static fields
.field public static final EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 8
    return-void
.end method


# virtual methods
.method public abstract copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
.end method

.method public abstract trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;
.end method
