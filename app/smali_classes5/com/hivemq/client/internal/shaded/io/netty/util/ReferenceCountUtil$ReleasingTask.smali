.class final Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;
.super Ljava/lang/Object;
.source "ReferenceCountUtil.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "ReleasingTask"
.end annotation


# instance fields
.field private final decrement:I

.field private final obj:Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->obj:Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    .line 6
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->decrement:I

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->obj:Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    .line 3
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->decrement:I

    .line 5
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release(I)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "Non-zero refCnt: {}"

    .line 17
    invoke-interface {v0, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    return-void

    .line 21
    :catch_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 26
    move-result-object v0

    .line 27
    const-string v1, "Released: {}"

    .line 29
    invoke-interface {v0, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    return-void

    .line 33
    :goto_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 36
    move-result-object v1

    .line 37
    const-string v2, "Failed to release an object: {}"

    .line 39
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->obj:Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    .line 41
    invoke-interface {v1, v2, v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->obj:Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    .line 8
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, ".release("

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->decrement:I

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, ") refCnt: "

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil$ReleasingTask;->obj:Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    .line 32
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->refCnt()I

    .line 35
    move-result v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method
