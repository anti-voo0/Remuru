.class final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;
.super Ljava/lang/Enum;
.source "Snappy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "State"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

.field public static final enum READING_COPY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

.field public static final enum READING_LITERAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

.field public static final enum READING_PREAMBLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

.field public static final enum READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 3
    const-string v1, "READING_PREAMBLE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_PREAMBLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 13
    const-string v2, "READING_TAG"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_TAG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 21
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 23
    const-string v3, "READING_LITERAL"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_LITERAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 31
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 33
    const-string v4, "READING_COPY"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->READING_COPY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 47
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/Snappy$State;

    .line 9
    return-object v0
.end method
