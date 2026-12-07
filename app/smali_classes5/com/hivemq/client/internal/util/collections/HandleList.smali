.class public Lcom/hivemq/client/internal/util/collections/HandleList;
.super Lcom/hivemq/client/internal/util/collections/NodeList;
.source "HandleList.java"


# annotations
.annotation build Lcom/hivemq/client/internal/annotations/NotThreadSafe;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/util/collections/HandleList$Handle;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/util/collections/NodeList<",
        "Lcom/hivemq/client/internal/util/collections/HandleList$Handle<",
        "TE;>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/NodeList;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public add(Ljava/lang/Object;)Lcom/hivemq/client/internal/util/collections/HandleList$Handle;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/hivemq/client/internal/util/collections/HandleList$Handle<",
            "TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/util/collections/HandleList$Handle;

    .line 3
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/util/collections/HandleList$Handle;-><init>(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/util/collections/NodeList;->add(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V

    .line 9
    return-object v0
.end method
