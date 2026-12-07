.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakerFactory;
.super Ljava/lang/Object;
.source "WebSocketClientHandshakerFactory.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .locals 6

    .prologue
    const/high16 v5, 0x10000

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    .line 1
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakerFactory;->newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    move-result-object p0

    return-object p0
.end method

.method public static newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .locals 8

    .prologue
    const/4 v6, 0x1

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    .line 2
    invoke-static/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakerFactory;->newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZ)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    move-result-object p0

    return-object p0
.end method

.method public static newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZ)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .locals 10

    .prologue
    const-wide/16 v8, -0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    .line 3
    invoke-static/range {v0 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakerFactory;->newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJ)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    move-result-object p0

    return-object p0
.end method

.method public static newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJ)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .locals 12

    .prologue
    .line 4
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V13:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v2, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;

    move-object v1, p0

    move-object v3, p2

    move v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-wide/from16 v9, p8

    invoke-direct/range {v0 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJ)V

    return-object v0

    .line 6
    :cond_0
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V08:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_1

    .line 7
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker08;

    move-object v2, p0

    move-object v4, p2

    move v5, p3

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-wide/from16 v10, p8

    invoke-direct/range {v1 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker08;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJ)V

    return-object v1

    .line 8
    :cond_1
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V07:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_2

    .line 9
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker07;

    move-object v2, p0

    move-object v4, p2

    move v5, p3

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-wide/from16 v10, p8

    invoke-direct/range {v1 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker07;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJ)V

    return-object v1

    .line 10
    :cond_2
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V00:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_3

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker00;

    move-object v2, p0

    move-object v4, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-wide/from16 v7, p8

    invoke-direct/range {v1 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker00;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IJ)V

    return-object v1

    .line 12
    :cond_3
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Protocol version "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " not supported."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZ)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .locals 13

    .prologue
    .line 13
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V13:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v2, :cond_0

    .line 14
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;

    move-object v1, p0

    move-object v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-wide/from16 v9, p8

    move/from16 v11, p10

    invoke-direct/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZ)V

    return-object v0

    .line 15
    :cond_0
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V08:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_1

    .line 16
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker08;

    move-object v2, p0

    move-object v4, p2

    move/from16 v5, p3

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-wide/from16 v10, p8

    move/from16 v12, p10

    invoke-direct/range {v1 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker08;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZ)V

    return-object v1

    .line 17
    :cond_1
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V07:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_2

    .line 18
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker07;

    move-object v2, p0

    move-object v4, p2

    move/from16 v5, p3

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-wide/from16 v10, p8

    move/from16 v12, p10

    invoke-direct/range {v1 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker07;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZ)V

    return-object v1

    .line 19
    :cond_2
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V00:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_3

    .line 20
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker00;

    move-object v2, p0

    move-object v4, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-wide/from16 v7, p8

    move/from16 v9, p10

    invoke-direct/range {v1 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker00;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IJZ)V

    return-object v1

    .line 21
    :cond_3
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Protocol version "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " not supported."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static newHandshaker(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZZ)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .locals 14

    .prologue
    .line 22
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V13:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v2, :cond_0

    .line 23
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;

    move-object v1, p0

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-wide/from16 v9, p8

    move/from16 v11, p10

    move/from16 v12, p11

    invoke-direct/range {v0 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZZ)V

    return-object v0

    .line 24
    :cond_0
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V08:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_1

    .line 25
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker08;

    move-object v2, p0

    move-object/from16 v4, p2

    move/from16 v5, p3

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-wide/from16 v10, p8

    move/from16 v12, p10

    move/from16 v13, p11

    invoke-direct/range {v1 .. v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker08;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZZ)V

    return-object v1

    .line 26
    :cond_1
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V07:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_2

    .line 27
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker07;

    move-object v2, p0

    move-object/from16 v4, p2

    move/from16 v5, p3

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move-wide/from16 v10, p8

    move/from16 v12, p10

    move/from16 v13, p11

    invoke-direct/range {v1 .. v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker07;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZZ)V

    return-object v1

    .line 28
    :cond_2
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V00:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    if-ne p1, v3, :cond_3

    .line 29
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker00;

    move-object v2, p0

    move-object/from16 v4, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-wide/from16 v7, p8

    move/from16 v9, p10

    move/from16 v10, p11

    invoke-direct/range {v1 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker00;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IJZZ)V

    return-object v1

    .line 30
    :cond_3
    new-instance p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Protocol version "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " not supported."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
