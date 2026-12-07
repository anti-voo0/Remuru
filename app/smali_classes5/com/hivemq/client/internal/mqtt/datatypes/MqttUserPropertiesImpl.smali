.class public Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;
.super Ljava/lang/Object;
.source "MqttUserPropertiesImpl.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserProperties;


# annotations
.annotation build Lcom/hivemq/client/annotations/Immutable;
.end annotation


# static fields
.field public static final NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private encodedLength:I

.field private final userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->of()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;-><init>(Lcom/hivemq/client/internal/util/collections/ImmutableList;)V

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 12
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/util/collections/ImmutableList;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/util/collections/ImmutableList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encodedLength:I

    .line 7
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 9
    return-void
.end method

.method public static build(Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;
    .locals 0
    .param p0    # Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder<",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    sget-object p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->build()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->of(Lcom/hivemq/client/internal/util/collections/ImmutableList;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private calculateEncodedLength()I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    move-result v2

    .line 9
    if-ge v0, v2, :cond_0

    .line 11
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 13
    invoke-interface {v2, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;

    .line 19
    invoke-virtual {v2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;->encodedLength()I

    .line 22
    move-result v2

    .line 23
    add-int/2addr v1, v2

    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return v1
.end method

.method public static of(Lcom/hivemq/client/internal/util/collections/ImmutableList;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;
    .locals 1
    .param p0    # Lcom/hivemq/client/internal/util/collections/ImmutableList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->NO_USER_PROPERTIES:Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 12
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;-><init>(Lcom/hivemq/client/internal/util/collections/ImmutableList;)V

    .line 15
    return-object v0
.end method


# virtual methods
.method public asList()Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    return-object v0
.end method

.method public bridge synthetic asList()Ljava/util/List;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->asList()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object v0

    return-object v0
.end method

.method public encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 12
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;

    .line 18
    invoke-virtual {v1, p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertyImpl;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public encodedLength()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encodedLength:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->calculateEncodedLength()I

    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encodedLength:I

    .line 12
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->encodedLength:I

    .line 14
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 15
    iget-object p1, p1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public extend()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Default;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Default;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Default;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;)V

    return-object v0
.end method

.method public bridge synthetic extend()Lcom/hivemq/client/mqtt/mqtt5/datatypes/Mqtt5UserPropertiesBuilder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->extend()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImplBuilder$Default;

    move-result-object v0

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;->userProperties:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
