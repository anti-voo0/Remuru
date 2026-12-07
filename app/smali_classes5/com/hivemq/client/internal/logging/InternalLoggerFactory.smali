.class public final Lcom/hivemq/client/internal/logging/InternalLoggerFactory;
.super Ljava/lang/Object;
.source "InternalLoggerFactory.java"


# static fields
.field private static final SLF4J_AVAILABLE:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "org.slf4j.Logger"

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/util/ClassUtil;->isAvailable(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    sput-boolean v0, Lcom/hivemq/client/internal/logging/InternalLoggerFactory;->SLF4J_AVAILABLE:Z

    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static getLogger(Ljava/lang/Class;)Lcom/hivemq/client/internal/logging/InternalLogger;
    .locals 1
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/hivemq/client/internal/logging/InternalLogger;"
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/logging/InternalLoggerFactory;->SLF4J_AVAILABLE:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/logging/InternalSlf4jLogger;

    .line 7
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/logging/InternalSlf4jLogger;-><init>(Ljava/lang/Class;)V

    .line 10
    return-object v0

    .line 11
    :cond_0
    sget-object p0, Lcom/hivemq/client/internal/logging/InternalNoopLogger;->INSTANCE:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 13
    return-object p0
.end method
