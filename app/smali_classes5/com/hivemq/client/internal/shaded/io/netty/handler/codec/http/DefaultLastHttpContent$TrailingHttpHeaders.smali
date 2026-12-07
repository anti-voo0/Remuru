.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent$TrailingHttpHeaders;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;
.source "DefaultLastHttpContent.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "TrailingHttpHeaders"
.end annotation


# static fields
.field private static final TrailerNameValidator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator<",
            "Ljava/lang/CharSequence;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent$TrailingHttpHeaders$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent$TrailingHttpHeaders$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent$TrailingHttpHeaders;->TrailerNameValidator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;

    .line 8
    return-void
.end method

.method constructor <init>(Z)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent$TrailingHttpHeaders;->TrailerNameValidator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;->NOT_NULL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;

    .line 8
    :goto_0
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;-><init>(ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;)V

    .line 11
    return-void
.end method
