.class public abstract Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;
.super Ljava/lang/Object;
.source "MqttClientAdvancedConfigBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder$Nested;,
        Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder<",
        "TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private allowServerReAuth:Z

.field private interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private validatePayloadFormat:Z


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->isAllowServerReAuth()Z

    move-result v0

    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->allowServerReAuth:Z

    .line 4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->isValidatePayloadFormat()Z

    move-result v0

    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->validatePayloadFormat:Z

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->getInterceptors()Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    return-void
.end method


# virtual methods
.method public allowServerReAuth(Z)Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TB;"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->allowServerReAuth:Z

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->self()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public build()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;
    .locals 4
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    .line 3
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->allowServerReAuth:Z

    .line 5
    iget-boolean v2, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->validatePayloadFormat:Z

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    .line 9
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;-><init>(ZZLcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;)V

    .line 12
    return-object v0
.end method

.method public interceptors(Lcom/hivemq/client/mqtt/mqtt5/advanced/interceptor/Mqtt5ClientInterceptors;)Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/advanced/interceptor/Mqtt5ClientInterceptors;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/advanced/interceptor/Mqtt5ClientInterceptors;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    const-string v1, "Interceptors"

    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplementedOrNull(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->self()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;

    move-result-object p1

    return-object p1
.end method

.method public interceptors()Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptorsBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptorsBuilder$Nested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptorsBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/advanced/a;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/advanced/a;-><init>(Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptorsBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;Ljava/util/function/Function;)V

    return-object v0
.end method

.method abstract self()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public validatePayloadFormat(Z)Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TB;"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->validatePayloadFormat:Z

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;->self()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
