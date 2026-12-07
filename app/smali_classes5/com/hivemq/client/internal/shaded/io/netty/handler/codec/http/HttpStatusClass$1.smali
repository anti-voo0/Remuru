.class final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;
.source "HttpStatusClass.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4008
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;IIILjava/lang/String;)V
    .locals 7

    .prologue
    .line 1
    const/4 v6, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;-><init>(Ljava/lang/String;IIILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass$1;)V

    .line 11
    return-void
.end method


# virtual methods
.method public contains(I)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x64

    .line 3
    if-lt p1, v0, :cond_1

    .line 5
    const/16 v0, 0x258

    .line 7
    if-lt p1, v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 13
    return p1
.end method
