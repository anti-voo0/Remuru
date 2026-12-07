.class public abstract Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
.super Ljava/lang/Object;
.source "MqttConnectBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Send;,
        Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Nested;,
        Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder<",
        "TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private cleanStart:Z

.field private enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private keepAlive:I

.field private restrictions:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private sessionExpiryInterval:J

.field private simpleAuth:Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private willPublish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x3c

    .line 2
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->keepAlive:I

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->cleanStart:Z

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->sessionExpiryInterval:J

    .line 5
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->restrictions:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 6
    sget-object v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x3c

    .line 8
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->keepAlive:I

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->cleanStart:Z

    const-wide/16 v0, 0x0

    .line 10
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->sessionExpiryInterval:J

    .line 11
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->restrictions:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 12
    sget-object v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getKeepAlive()I

    move-result v0

    iput v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->keepAlive:I

    .line 14
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->isCleanStart()Z

    move-result v0

    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->cleanStart:Z

    .line 15
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getSessionExpiryInterval()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->sessionExpiryInterval:J

    .line 16
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRestrictions()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->restrictions:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 17
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawSimpleAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->simpleAuth:Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 18
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawEnhancedAuthMechanism()Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 19
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;->getRawWillPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->willPublish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 20
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;->getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    return-void
.end method


# virtual methods
.method public build()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;
    .locals 10
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 3
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->keepAlive:I

    .line 5
    iget-boolean v2, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->cleanStart:Z

    .line 7
    iget-wide v3, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->sessionExpiryInterval:J

    .line 9
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->restrictions:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 11
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->simpleAuth:Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 13
    iget-object v7, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 15
    iget-object v8, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->willPublish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 17
    iget-object v9, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 19
    invoke-direct/range {v0 .. v9}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;-><init>(IZJLcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;)V

    .line 22
    return-object v0
.end method

.method public cleanStart(Z)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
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
    iput-boolean p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->cleanStart:Z

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public enhancedAuth(Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->enhancedAuthMechanism:Lcom/hivemq/client/mqtt/mqtt5/auth/Mqtt5EnhancedAuthMechanism;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public keepAlive(I)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Keep alive"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->unsignedShort(ILjava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->keepAlive:I

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public noKeepAlive()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->keepAlive:I

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public noSessionExpiry()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-wide v0, 0xffffffffL

    .line 6
    iput-wide v0, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->sessionExpiryInterval:J

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public restrictions(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5ConnectRestrictions;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5ConnectRestrictions;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5ConnectRestrictions;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    const-string v1, "Connect restrictions"

    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplemented(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->restrictions:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    move-result-object p1

    return-object p1
.end method

.method public restrictions()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictionsBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictionsBuilder$Nested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictionsBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->restrictions:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/message/connect/a;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/message/connect/a;-><init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictionsBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectRestrictions;Ljava/util/function/Function;)V

    return-object v0
.end method

.method abstract self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public sessionExpiryInterval(J)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Session expiry interval"

    .line 3
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/util/Checks;->unsignedInt(JLjava/lang/String;)J

    .line 6
    move-result-wide p1

    .line 7
    iput-wide p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->sessionExpiryInterval:J

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public simpleAuth()Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuthBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuthBuilder$Nested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuthBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/connect/c;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/message/connect/c;-><init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuthBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public simpleAuth(Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5SimpleAuth;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5SimpleAuth;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5SimpleAuth;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    const-string v1, "Simple auth"

    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplementedOrNull(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->simpleAuth:Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuth;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    move-result-object p1

    return-object p1
.end method

.method public userProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Nested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/message/connect/d;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/message/connect/d;-><init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;Ljava/util/function/Function;)V

    return-object v0
.end method

.method public userProperties(Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->userProperties(Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->userProperties:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    move-result-object p1

    return-object p1
.end method

.method public willPublish(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ")TB;"
        }
    .end annotation

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    const-class v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    const-string v1, "Will publish"

    .line 2
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplemented(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;->asWill()Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->willPublish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttWillPublish;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;->self()Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;

    move-result-object p1

    return-object p1
.end method

.method public willPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillNested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillNested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 4
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillNested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/message/connect/b;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/message/connect/b;-><init>(Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnectBuilder;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillNested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method
