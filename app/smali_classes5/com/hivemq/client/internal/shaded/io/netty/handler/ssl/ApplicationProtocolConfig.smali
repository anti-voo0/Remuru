.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;
.super Ljava/lang/Object;
.source "ApplicationProtocolConfig.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;
    }
.end annotation


# static fields
.field public static final DISABLED:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;


# instance fields
.field private final protocol:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

.field private final selectedBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;

.field private final selectorBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;

.field private final supportedProtocols:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->DISABLED:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->supportedProtocols:Ljava/util/List;

    .line 13
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->protocol:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

    .line 14
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;->CHOOSE_MY_LAST_PROTOCOL:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectorBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;

    .line 15
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;->ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectedBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;Ljava/lang/Iterable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolUtil;->toList(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p4

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;Ljava/util/List;)V

    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "supportedProtocols"

    invoke-static {p4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->supportedProtocols:Ljava/util/List;

    .line 5
    const-string v1, "protocol"

    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->protocol:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

    .line 6
    const-string v1, "selectorBehavior"

    invoke-static {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectorBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;

    .line 7
    const-string p2, "selectedBehavior"

    invoke-static {p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectedBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;

    .line 8
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

    if-eq p1, p2, :cond_0

    .line 9
    invoke-static {p4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNonEmpty(Ljava/util/Collection;Ljava/lang/String;)Ljava/util/Collection;

    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "protocol ("

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p4, ") must not be "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p2, 0x2e

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public varargs constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;[Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-static {p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolUtil;->toList([Ljava/lang/String;)Ljava/util/List;

    move-result-object p4

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public protocol()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->protocol:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

    .line 3
    return-object v0
.end method

.method public selectedListenerFailureBehavior()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectedBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;

    .line 3
    return-object v0
.end method

.method public selectorFailureBehavior()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectorBehavior:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;

    .line 3
    return-object v0
.end method

.method public supportedProtocols()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->supportedProtocols:Ljava/util/List;

    .line 3
    return-object v0
.end method
