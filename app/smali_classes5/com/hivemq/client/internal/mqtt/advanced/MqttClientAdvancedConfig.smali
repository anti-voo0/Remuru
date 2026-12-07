.class public Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;
.super Ljava/lang/Object;
.source "MqttClientAdvancedConfig.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/advanced/Mqtt5ClientAdvancedConfig;


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final allowServerReAuth:Z

.field private final interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final validatePayloadFormat:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v1, v2}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;-><init>(ZZLcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;)V

    .line 8
    sput-object v0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->DEFAULT:Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    .line 10
    return-void
.end method

.method constructor <init>(ZZLcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;)V
    .locals 0
    .param p3    # Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->allowServerReAuth:Z

    .line 6
    iput-boolean p2, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->validatePayloadFormat:Z

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    .line 10
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;

    .line 13
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->allowServerReAuth:Z

    .line 15
    iget-boolean v3, p1, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->allowServerReAuth:Z

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->validatePayloadFormat:Z

    .line 21
    iget-boolean v3, p1, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->validatePayloadFormat:Z

    .line 23
    if-ne v1, v3, :cond_2

    .line 25
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    .line 27
    iget-object p1, p1, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    .line 29
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 35
    return v0

    .line 36
    :cond_2
    return v2
.end method

.method public extend()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder$Default;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder$Default;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder$Default;-><init>(Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;)V

    return-object v0
.end method

.method public bridge synthetic extend()Lcom/hivemq/client/mqtt/mqtt5/advanced/Mqtt5ClientAdvancedConfigBuilder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->extend()Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfigBuilder$Default;

    move-result-object v0

    return-object v0
.end method

.method public getInterceptors()Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    return-object v0
.end method

.method public bridge synthetic getInterceptors()Lcom/hivemq/client/mqtt/mqtt5/advanced/interceptor/Mqtt5ClientInterceptors;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->getInterceptors()Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    move-result-object v0

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->allowServerReAuth:Z

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-boolean v2, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->validatePayloadFormat:Z

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->interceptors:Lcom/hivemq/client/internal/mqtt/advanced/interceptor/MqttClientInterceptors;

    .line 18
    invoke-static {v1}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 21
    move-result v1

    .line 22
    add-int/2addr v1, v0

    .line 23
    return v1
.end method

.method public isAllowServerReAuth()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->allowServerReAuth:Z

    .line 3
    return v0
.end method

.method public isValidatePayloadFormat()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/advanced/MqttClientAdvancedConfig;->validatePayloadFormat:Z

    .line 3
    return v0
.end method
