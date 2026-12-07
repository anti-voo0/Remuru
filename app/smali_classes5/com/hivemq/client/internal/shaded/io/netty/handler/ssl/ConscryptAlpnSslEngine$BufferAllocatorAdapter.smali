.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAllocatorAdapter;
.super Lorg/conscrypt/BufferAllocator;
.source "ConscryptAlpnSslEngine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "BufferAllocatorAdapter"
.end annotation


# instance fields
.field private final alloc:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/conscrypt/BufferAllocator;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAllocatorAdapter;->alloc:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 6
    return-void
.end method


# virtual methods
.method public allocateDirectBuffer(I)Lorg/conscrypt/AllocatedBuffer;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAdapter;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAllocatorAdapter;->alloc:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 5
    invoke-interface {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAdapter;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 12
    return-object v0
.end method
