.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeadersImpl;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;
.source "DefaultHeadersImpl.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders<",
        "TK;TV;",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeadersImpl<",
        "TK;TV;>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy<",
            "TK;>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter<",
            "TV;>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator<",
            "TK;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;ILcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy<",
            "TK;>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter<",
            "TV;>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator<",
            "TK;>;I",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator<",
            "TV;>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct/range {p0 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;ILcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;)V

    return-void
.end method
