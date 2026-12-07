.class public interface abstract Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;
.super Ljava/lang/Object;
.source "MqttAuthHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;


# static fields
.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "auth"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttAuthHandler;->NAME:Ljava/lang/String;

    return-void
.end method
