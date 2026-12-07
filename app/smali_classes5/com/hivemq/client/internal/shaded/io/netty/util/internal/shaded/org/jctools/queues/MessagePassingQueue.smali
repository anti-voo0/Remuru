.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue;
.super Ljava/lang/Object;
.source "MessagePassingQueue.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final UNBOUNDED_CAPACITY:I = -0x1


# virtual methods
.method public abstract capacity()I
.end method

.method public abstract clear()V
.end method

.method public abstract drain(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "TT;>;)I"
        }
    .end annotation
.end method

.method public abstract drain(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "TT;>;I)I"
        }
    .end annotation
.end method

.method public abstract drain(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Consumer<",
            "TT;>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;",
            ")V"
        }
    .end annotation
.end method

.method public abstract fill(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "TT;>;)I"
        }
    .end annotation
.end method

.method public abstract fill(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "TT;>;I)I"
        }
    .end annotation
.end method

.method public abstract fill(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$Supplier<",
            "TT;>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$WaitStrategy;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue$ExitCondition;",
            ")V"
        }
    .end annotation
.end method

.method public abstract isEmpty()Z
.end method

.method public abstract offer(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation
.end method

.method public abstract peek()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public abstract poll()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public abstract relaxedOffer(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation
.end method

.method public abstract relaxedPeek()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public abstract relaxedPoll()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public abstract size()I
.end method
