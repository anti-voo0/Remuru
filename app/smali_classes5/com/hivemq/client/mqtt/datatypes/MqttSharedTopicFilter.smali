.class public interface abstract Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilter;
.super Ljava/lang/Object;
.source "MqttSharedTopicFilter.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# static fields
.field public static final SHARE_PREFIX:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "$share/"

    sput-object v0, Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilter;->SHARE_PREFIX:Ljava/lang/String;

    return-void
.end method

.method public static builder(Ljava/lang/String;)Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilterBuilder;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImplBuilder$SharedDefault;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImplBuilder$SharedDefault;-><init>(Ljava/lang/String;)V

    .line 6
    return-object v0
.end method

.method public static of(Ljava/lang/String;Ljava/lang/String;)Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilter;
    .locals 0
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;->of(Ljava/lang/String;Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttSharedTopicFilterImpl;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public abstract extendShared()Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilterBuilder$Complete;
.end method

.method public abstract getShareName()Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getTopicFilter()Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilter;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
