.class synthetic Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$1;
.super Ljava/lang/Object;
.source "Snappy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$io$netty$handler$codec$compression$Snappy$State:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 8
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$1;->$SwitchMap$io$netty$handler$codec$compression$Snappy$State:[I

    .line 10
    :try_start_0
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_PREAMBLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :catch_0
    :try_start_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$1;->$SwitchMap$io$netty$handler$codec$compression$Snappy$State:[I

    .line 21
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 23
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x2

    .line 28
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    :catch_1
    :try_start_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$1;->$SwitchMap$io$netty$handler$codec$compression$Snappy$State:[I

    .line 32
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_LITERAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 37
    move-result v1

    .line 38
    const/4 v2, 0x3

    .line 39
    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 41
    :catch_2
    :try_start_3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$1;->$SwitchMap$io$netty$handler$codec$compression$Snappy$State:[I

    .line 43
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_COPY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 45
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 48
    move-result v1

    .line 49
    const/4 v2, 0x4

    .line 50
    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 52
    :catch_3
    return-void
.end method
