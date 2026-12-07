.class Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;
.super Ljava/lang/Object;
.source "AbstractChannel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

.field final synthetic val$fireChannelInactive:Z

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;ZLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 3
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$fireChannelInactive:Z

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 4
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 6
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doDeregister()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$fireChannelInactive:Z

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 15
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 17
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 24
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 26
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 28
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 34
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 36
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 38
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$002(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Z)Z

    .line 41
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 43
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 45
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 54
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 56
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception v1

    .line 61
    :try_start_1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 64
    move-result-object v2

    .line 65
    const-string v3, "Unexpected exception occurred while deregistering a channel."

    .line 67
    invoke-interface {v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$fireChannelInactive:Z

    .line 72
    if-eqz v1, :cond_2

    .line 74
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 76
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 78
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 85
    :cond_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 87
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 89
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Z

    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_3

    .line 95
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 97
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 99
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$002(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Z)Z

    .line 102
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 104
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 106
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 113
    :cond_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 115
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 117
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 120
    return-void

    .line 121
    :catchall_1
    move-exception v1

    .line 122
    iget-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$fireChannelInactive:Z

    .line 124
    if-eqz v2, :cond_4

    .line 126
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 128
    iget-object v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 130
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 137
    :cond_4
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 139
    iget-object v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 141
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Z

    .line 144
    move-result v2

    .line 145
    if-eqz v2, :cond_5

    .line 147
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 149
    iget-object v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 151
    invoke-static {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$002(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Z)Z

    .line 154
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 156
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 158
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 165
    :cond_5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 167
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 169
    invoke-virtual {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 172
    throw v1
.end method
