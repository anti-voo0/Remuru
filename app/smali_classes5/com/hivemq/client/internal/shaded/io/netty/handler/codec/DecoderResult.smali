.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
.super Ljava/lang/Object;
.source "DecoderResult.java"


# static fields
.field protected static final SIGNAL_SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

.field protected static final SIGNAL_UNFINISHED:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

.field public static final SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

.field public static final UNFINISHED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;


# instance fields
.field private final cause:Ljava/lang/Throwable;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-string v0, "UNFINISHED"

    .line 3
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 5
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SIGNAL_UNFINISHED:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 11
    const-string v2, "SUCCESS"

    .line 13
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SIGNAL_SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 19
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 21
    invoke-direct {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;-><init>(Ljava/lang/Throwable;)V

    .line 24
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->UNFINISHED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 26
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 28
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;-><init>(Ljava/lang/Throwable;)V

    .line 31
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 33
    return-void
.end method

.method protected constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "cause"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->cause:Ljava/lang/Throwable;

    .line 14
    return-void
.end method

.method public static failure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 3
    const-string v1, "cause"

    .line 5
    invoke-static {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Throwable;

    .line 11
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;-><init>(Ljava/lang/Throwable;)V

    .line 14
    return-object v0
.end method


# virtual methods
.method public cause()Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->isFailure()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->cause:Ljava/lang/Throwable;

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public isFailure()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->cause:Ljava/lang/Throwable;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SIGNAL_SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SIGNAL_UNFINISHED:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public isFinished()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->cause:Ljava/lang/Throwable;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SIGNAL_UNFINISHED:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public isSuccess()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->cause:Ljava/lang/Throwable;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SIGNAL_SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->isFinished()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->isSuccess()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const-string v0, "success"

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->cause()Ljava/lang/Throwable;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 29
    move-result v2

    .line 30
    add-int/lit8 v2, v2, 0x11

    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 35
    const-string v2, "failure("

    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    const/16 v0, 0x29

    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    return-object v0

    .line 53
    :cond_1
    const-string v0, "unfinished"

    .line 55
    return-object v0
.end method
