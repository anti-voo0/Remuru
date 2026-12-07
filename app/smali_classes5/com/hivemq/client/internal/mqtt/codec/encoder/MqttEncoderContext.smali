.class public Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;
.super Ljava/lang/Object;
.source "MqttEncoderContext.java"


# instance fields
.field private final allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private maximumPacketSize:I


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const v0, 0x10000004

    .line 7
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->maximumPacketSize:I

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 11
    return-void
.end method


# virtual methods
.method public getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->allocator:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 3
    return-object v0
.end method

.method public getMaximumPacketSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->maximumPacketSize:I

    .line 3
    return v0
.end method

.method setMaximumPacketSize(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/codec/encoder/MqttEncoderContext;->maximumPacketSize:I

    .line 3
    return-void
.end method
