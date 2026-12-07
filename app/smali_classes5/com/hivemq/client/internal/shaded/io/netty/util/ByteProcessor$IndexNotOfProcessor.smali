.class public Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;
.super Ljava/lang/Object;
.source "ByteProcessor.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "IndexNotOfProcessor"
.end annotation


# instance fields
.field private final byteToNotFind:B


# direct methods
.method public constructor <init>(B)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-byte p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;->byteToNotFind:B

    .line 6
    return-void
.end method


# virtual methods
.method public process(B)Z
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;->byteToNotFind:B

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method
