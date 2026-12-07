.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;
.super Ljava/lang/Object;
.source "AbstractNioChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "NioUnsafe"
.end annotation


# virtual methods
.method public abstract ch()Ljava/nio/channels/SelectableChannel;
.end method

.method public abstract finishConnect()V
.end method

.method public abstract forceFlush()V
.end method

.method public abstract read()V
.end method
