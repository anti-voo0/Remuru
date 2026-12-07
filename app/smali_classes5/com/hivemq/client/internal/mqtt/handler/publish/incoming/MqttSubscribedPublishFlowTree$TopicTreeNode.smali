.class Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
.super Ljava/lang/Object;
.source "MqttSubscribedPublishFlowTree.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "TopicTreeNode"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final INDEX_SPEC:Lcom/hivemq/client/internal/util/collections/Index$Spec;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/Index$Spec<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private entries:Lcom/hivemq/client/internal/util/collections/NodeList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;"
        }
    .end annotation
.end field

.field private multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;"
        }
    .end annotation
.end field

.field private next:Lcom/hivemq/client/internal/util/collections/Index;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/Index<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;",
            ">;"
        }
    .end annotation
.end field

.field private parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/c;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    const/4 v2, 0x4

    .line 9
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/util/collections/Index$Spec;-><init>(Ljava/util/function/Function;I)V

    .line 12
    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->INDEX_SPEC:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 14
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 8
    return-void
.end method

.method public static synthetic a(Ljava/lang/Integer;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    new-instance p0, Ljava/util/LinkedList;

    .line 3
    invoke-direct {p0}, Ljava/util/LinkedList;-><init>()V

    .line 6
    return-object p0
.end method

.method private static add(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;Lcom/hivemq/client/internal/util/collections/NodeList;)V
    .locals 1
    .param p0    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/util/collections/NodeList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;",
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;->subscriptionFound:Z

    .line 6
    invoke-virtual {p1}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 9
    move-result-object p1

    .line 10
    :goto_0
    check-cast p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;->add(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlow;)Lcom/hivemq/client/internal/util/collections/HandleList$Handle;

    .line 21
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return-void
.end method

.method public static synthetic b(Ljava/util/Queue;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$IteratorNode;

    .line 3
    invoke-direct {v0, p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$IteratorNode;-><init>(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)V

    .line 6
    invoke-interface {p0, v0}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method public static synthetic c(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 3
    return-object p0
.end method

.method private static cancel(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;)V
    .locals 1
    .param p0    # Lcom/hivemq/client/internal/util/collections/NodeList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;",
            ")V"
        }
    .end annotation

    .prologue
    if-eqz p0, :cond_1

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object p0

    :goto_0
    check-cast p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;

    if-eqz p0, :cond_1

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    if-ne v0, p1, :cond_0

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->handle:Lcom/hivemq/client/internal/util/collections/HandleList$Handle;

    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object p0

    goto :goto_0

    :cond_1
    return-void
.end method

.method private static clear(Lcom/hivemq/client/internal/util/collections/NodeList;Ljava/lang/Throwable;)V
    .locals 2
    .param p0    # Lcom/hivemq/client/internal/util/collections/NodeList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object p0

    :goto_0
    check-cast p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;

    if-eqz p0, :cond_1

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->acknowledged:Z

    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;->onError(Ljava/lang/Throwable;)V

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object p0

    goto :goto_0

    :cond_1
    return-void
.end method

.method private compact()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 7
    if-nez v1, :cond_4

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 11
    if-nez v1, :cond_4

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    move v4, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v4, v2

    .line 22
    :goto_0
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 24
    if-eqz v5, :cond_1

    .line 26
    move v2, v3

    .line 27
    :cond_1
    if-nez v4, :cond_2

    .line 29
    if-nez v2, :cond_2

    .line 31
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->removeNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)V

    .line 34
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 36
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->compact()V

    .line 39
    return-void

    .line 40
    :cond_2
    if-eqz v4, :cond_3

    .line 42
    if-nez v2, :cond_3

    .line 44
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->fuse(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)V

    .line 47
    return-void

    .line 48
    :cond_3
    if-nez v4, :cond_4

    .line 50
    invoke-virtual {v5}, Lcom/hivemq/client/internal/util/collections/Index;->size()I

    .line 53
    move-result v0

    .line 54
    if-ne v0, v3, :cond_4

    .line 56
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 58
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/Index;->any()Ljava/lang/Object;

    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 64
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->fuse(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)V

    .line 67
    :cond_4
    return-void
.end method

.method private static findNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 7
    instance-of v2, v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    .line 9
    if-eqz v2, :cond_2

    .line 11
    check-cast v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    .line 13
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->forwardIfMatch(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    return-object v0

    .line 21
    :cond_2
    :goto_0
    return-object p0
.end method

.method private fuse(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 5
    iget-object v2, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 7
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->concat(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    .line 10
    move-result-object v1

    .line 11
    iput-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 13
    iput-object v1, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 15
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    iput-object p1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 26
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/util/collections/Index;->put(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    return-void
.end method

.method private getNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 3
    instance-of v1, v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    .line 5
    if-eqz v1, :cond_2

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    .line 9
    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->forwardWhileEqual(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;)I

    .line 12
    move-result p2

    .line 13
    invoke-virtual {v0, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->before(I)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 16
    move-result-object v1

    .line 17
    if-eq v1, v0, :cond_2

    .line 19
    invoke-virtual {v0, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->after(I)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 22
    move-result-object p2

    .line 23
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 25
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;-><init>(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)V

    .line 28
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard()Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 34
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 39
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/util/collections/Index;->put(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    :goto_0
    iput-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 44
    iput-object p2, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 46
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard()Z

    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_1

    .line 52
    iput-object p1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 54
    return-object v0

    .line 55
    :cond_1
    new-instance p2, Lcom/hivemq/client/internal/util/collections/Index;

    .line 57
    sget-object v1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->INDEX_SPEC:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 59
    invoke-direct {p2, v1}, Lcom/hivemq/client/internal/util/collections/Index;-><init>(Lcom/hivemq/client/internal/util/collections/Index$Spec;)V

    .line 62
    iput-object p2, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 64
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/util/collections/Index;->put(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    return-object v0

    .line 68
    :cond_2
    return-object p1
.end method

.method private static getSubscriptions(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;ZLjava/util/Map;)V
    .locals 8
    .param p0    # Lcom/hivemq/client/internal/util/collections/NodeList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;",
            "Z",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getLast()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;

    const/4 v0, 0x0

    :goto_0
    if-eqz p0, :cond_3

    .line 13
    iget-boolean v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->acknowledged:Z

    if-eqz v1, :cond_2

    .line 14
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->topicFilterPrefix:[B

    if-nez v1, :cond_1

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x1

    .line 15
    :cond_1
    invoke-static {v1, p1, p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->toFilter([BLcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;Z)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;

    move-result-object v3

    .line 16
    iget-byte v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->subscriptionOptions:B

    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;->decodeQos(B)Lcom/hivemq/client/mqtt/datatypes/MqttQos;

    move-result-object v4

    .line 17
    iget-byte v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->subscriptionOptions:B

    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;->decodeNoLocal(B)Z

    move-result v5

    .line 18
    iget-byte v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->subscriptionOptions:B

    .line 19
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;->decodeRetainHandling(B)Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5RetainHandling;

    move-result-object v6

    .line 20
    iget-byte v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->subscriptionOptions:B

    .line 21
    invoke-static {v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;->decodeRetainAsPublished(B)Z

    move-result v7

    .line 22
    new-instance v2, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;

    invoke-direct/range {v2 .. v7}, Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;-><init>(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;Lcom/hivemq/client/mqtt/datatypes/MqttQos;ZLcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5RetainHandling;Z)V

    .line 23
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->subscriptionIdentifier:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v3, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/d;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {p3, v1, v3}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getPrev()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;

    goto :goto_0

    :cond_3
    return-void
.end method

.method private removeNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 15
    iget-object p1, p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 17
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/util/collections/Index;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 22
    invoke-virtual {p1}, Lcom/hivemq/client/internal/util/collections/Index;->size()I

    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 28
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 30
    :cond_1
    return-void
.end method

.method private static suback(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;IZ)Z
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/util/collections/NodeList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;",
            "IZ)Z"
        }
    .end annotation

    .prologue
    if-eqz p0, :cond_4

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getPrefix()[B

    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object v0

    :goto_0
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;

    if-eqz v0, :cond_3

    .line 11
    iget v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->subscriptionIdentifier:I

    if-ne v1, p2, :cond_2

    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->topicFilterPrefix:[B

    .line 12
    invoke-static {p1, v1}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    if-eqz v1, :cond_2

    if-nez p3, :cond_0

    const/4 v1, 0x1

    .line 13
    iput-boolean v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->acknowledged:Z

    goto :goto_1

    .line 14
    :cond_0
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    if-eqz v1, :cond_1

    .line 15
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;->getTopicFilters()Lcom/hivemq/client/internal/util/collections/HandleList;

    move-result-object v1

    iget-object v2, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->handle:Lcom/hivemq/client/internal/util/collections/HandleList$Handle;

    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/util/collections/NodeList;->remove(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 16
    :cond_1
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/util/collections/NodeList;->remove(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 17
    :cond_2
    :goto_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object v0

    goto :goto_0

    .line 18
    :cond_3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;->isEmpty()Z

    move-result p0

    return p0

    :cond_4
    const/4 p0, 0x0

    return p0
.end method

.method private traverseNext(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->next()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->traverseNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    if-eqz v1, :cond_1

    .line 5
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/util/collections/Index;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->traverseNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private static traverseNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 7
    instance-of v2, v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    if-eqz v2, :cond_2

    .line 8
    check-cast v1, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->forwardIfEqual(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    return-object v0

    :cond_2
    :goto_0
    return-object p0
.end method

.method private static unsubscribe(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Z
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/util/collections/NodeList;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/util/collections/NodeList<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;",
            ">;",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;",
            ")Z"
        }
    .end annotation

    .prologue
    if-eqz p0, :cond_3

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;->getPrefix()[B

    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;->getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object v0

    :goto_0
    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;

    if-eqz v0, :cond_2

    .line 11
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->topicFilterPrefix:[B

    invoke-static {p1, v1}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-boolean v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->acknowledged:Z

    if-eqz v1, :cond_1

    .line 12
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;->getTopicFilters()Lcom/hivemq/client/internal/util/collections/HandleList;

    move-result-object v1

    iget-object v2, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->handle:Lcom/hivemq/client/internal/util/collections/HandleList$Handle;

    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/util/collections/NodeList;->remove(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 14
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;->getTopicFilters()Lcom/hivemq/client/internal/util/collections/HandleList;

    move-result-object v1

    invoke-virtual {v1}, Lcom/hivemq/client/internal/util/collections/NodeList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 15
    iget-object v1, v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;->flow:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;->onComplete()V

    .line 16
    :cond_0
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/util/collections/NodeList;->remove(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 17
    :cond_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->getNext()Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    move-result-object v0

    goto :goto_0

    .line 18
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;->isEmpty()Z

    move-result p0

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method cancel(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->traverseNext(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasMultiLevelWildcard()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->cancel(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;)V

    goto :goto_0

    .line 5
    :cond_1
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->cancel(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlow;)V

    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method clear(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/util/collections/Index;->any()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    if-eqz v0, :cond_1

    return-object v0

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 5
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->clear(Lcom/hivemq/client/internal/util/collections/NodeList;Ljava/lang/Throwable;)V

    .line 6
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 7
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    if-eqz v0, :cond_3

    .line 8
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->clear(Lcom/hivemq/client/internal/util/collections/NodeList;Ljava/lang/Throwable;)V

    .line 9
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 10
    :cond_3
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    if-eqz p1, :cond_4

    .line 11
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->removeNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;)V

    .line 12
    :cond_4
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->parent:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    return-object p1
.end method

.method findMatching(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_6

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 10
    invoke-static {p2, v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->add(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;Lcom/hivemq/client/internal/util/collections/NodeList;)V

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->next()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 19
    if-nez v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v2, v0}, Lcom/hivemq/client/internal/util/collections/Index;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    move-object v1, v0

    .line 27
    check-cast v1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 29
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 31
    if-nez v1, :cond_1

    .line 33
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->findNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_1
    if-nez v0, :cond_2

    .line 40
    invoke-static {v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->findNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->fork()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;

    .line 48
    move-result-object v2

    .line 49
    invoke-static {v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->findNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 52
    move-result-object v1

    .line 53
    if-nez v1, :cond_3

    .line 55
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->findNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 58
    move-result-object p1

    .line 59
    return-object p1

    .line 60
    :cond_3
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->findNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 63
    move-result-object p1

    .line 64
    if-nez p1, :cond_4

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    :goto_1
    if-eqz p1, :cond_5

    .line 69
    invoke-virtual {p1, v2, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->findMatching(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 72
    move-result-object p1

    .line 73
    goto :goto_1

    .line 74
    :cond_5
    :goto_2
    return-object v1

    .line 75
    :cond_6
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 77
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->add(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;Lcom/hivemq/client/internal/util/collections/NodeList;)V

    .line 80
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 82
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->add(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttStatefulPublishWithFlows;Lcom/hivemq/client/internal/util/collections/NodeList;)V

    .line 85
    return-object v1
.end method

.method getSubscriptions(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;Ljava/util/Map;Ljava/util/Queue;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/Queue;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscription;",
            ">;>;",
            "Ljava/util/Queue<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$IteratorNode;",
            ">;)V"
        }
    .end annotation

    .prologue
    if-eqz p1, :cond_1

    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;->concat(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevels;

    move-result-object p1

    goto :goto_1

    .line 3
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->topicLevel:Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 4
    :goto_1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    if-eqz v0, :cond_2

    const/4 v1, 0x0

    .line 5
    invoke-static {v0, p1, v1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->getSubscriptions(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;ZLjava/util/Map;)V

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    .line 7
    invoke-static {v0, p1, v1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->getSubscriptions(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;ZLjava/util/Map;)V

    .line 8
    :cond_3
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    if-eqz p2, :cond_4

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/e;

    invoke-direct {v0, p3, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/e;-><init>(Ljava/util/Queue;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)V

    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/util/collections/Index;->forEach(Ljava/util/function/Consumer;)V

    .line 10
    :cond_4
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    if-eqz p2, :cond_5

    .line 11
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$IteratorNode;

    invoke-direct {v0, p2, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$IteratorNode;-><init>(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)V

    invoke-interface {p3, v0}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    :cond_5
    return-void
.end method

.method isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 15
    if-nez v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method suback(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;IZ)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->traverseNext(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasMultiLevelWildcard()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    invoke-static {p1, p2, p3, p4}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->suback(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 5
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    goto :goto_0

    .line 6
    :cond_1
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    invoke-static {p1, p2, p3, p4}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->suback(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 7
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 8
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->compact()V

    return-object v0
.end method

.method subscribe(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeEntry;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->next()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->isSingleLevelWildcard()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 20
    if-nez v0, :cond_0

    .line 22
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 24
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->trim()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 27
    move-result-object p2

    .line 28
    invoke-direct {p1, p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;-><init>(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)V

    .line 31
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->singleLevel:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 33
    return-object p1

    .line 34
    :cond_0
    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->getNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 41
    if-nez v0, :cond_2

    .line 43
    new-instance v0, Lcom/hivemq/client/internal/util/collections/Index;

    .line 45
    sget-object v2, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->INDEX_SPEC:Lcom/hivemq/client/internal/util/collections/Index$Spec;

    .line 47
    invoke-direct {v0, v2}, Lcom/hivemq/client/internal/util/collections/Index;-><init>(Lcom/hivemq/client/internal/util/collections/Index$Spec;)V

    .line 50
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {v0, p2}, Lcom/hivemq/client/internal/util/collections/Index;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    move-result-object v0

    .line 57
    move-object v1, v0

    .line 58
    check-cast v1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 60
    :goto_0
    if-nez v1, :cond_3

    .line 62
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 64
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;->trim()Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;

    .line 67
    move-result-object p2

    .line 68
    invoke-direct {p1, p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;-><init>(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicLevel;)V

    .line 71
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->next:Lcom/hivemq/client/internal/util/collections/Index;

    .line 73
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/util/collections/Index;->put(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    return-object p1

    .line 77
    :cond_3
    invoke-direct {p0, v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->getNext(Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasMultiLevelWildcard()Z

    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_6

    .line 88
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 90
    if-nez p1, :cond_5

    .line 92
    new-instance p1, Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 94
    invoke-direct {p1}, Lcom/hivemq/client/internal/util/collections/NodeList;-><init>()V

    .line 97
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 99
    :cond_5
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 101
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/util/collections/NodeList;->add(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 104
    goto :goto_1

    .line 105
    :cond_6
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 107
    if-nez p1, :cond_7

    .line 109
    new-instance p1, Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 111
    invoke-direct {p1}, Lcom/hivemq/client/internal/util/collections/NodeList;-><init>()V

    .line 114
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 116
    :cond_7
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 118
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/util/collections/NodeList;->add(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 121
    :goto_1
    return-object v1
.end method

.method unsubscribe(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->traverseNext(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;)Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicIterator;->hasMultiLevelWildcard()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->unsubscribe(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 5
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->multiLevelEntries:Lcom/hivemq/client/internal/util/collections/NodeList;

    goto :goto_0

    .line 6
    :cond_1
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->unsubscribe(Lcom/hivemq/client/internal/util/collections/NodeList;Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicFilterImpl;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 7
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->entries:Lcom/hivemq/client/internal/util/collections/NodeList;

    .line 8
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttSubscribedPublishFlowTree$TopicTreeNode;->compact()V

    return-object v0
.end method
