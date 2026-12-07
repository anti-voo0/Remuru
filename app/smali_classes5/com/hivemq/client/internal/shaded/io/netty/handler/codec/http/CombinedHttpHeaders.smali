.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/CombinedHttpHeaders;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;
.source "CombinedHttpHeaders.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/CombinedHttpHeaders$CombinedHttpHeadersImpl;
    }
.end annotation


# direct methods
.method public constructor <init>(Z)V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/CombinedHttpHeaders$CombinedHttpHeadersImpl;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->CASE_INSENSITIVE_HASHER:Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;

    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;->valueConverter()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter;

    .line 8
    move-result-object v2

    .line 9
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;->nameValidator(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;

    .line 12
    move-result-object v3

    .line 13
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;->valueValidator(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;

    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, v1, v2, v3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/CombinedHttpHeaders$CombinedHttpHeadersImpl;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ValueConverter;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$NameValidator;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueValidator;)V

    .line 20
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;)V

    .line 23
    return-void
.end method


# virtual methods
.method public containsValue(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->trimOws(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p2

    .line 5
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->containsValue(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
