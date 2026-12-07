.class public Lcom/hivemq/client/internal/util/collections/NodeList;
.super Ljava/lang/Object;
.source "NodeList.java"


# annotations
.annotation build Lcom/hivemq/client/internal/annotations/NotThreadSafe;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/util/collections/NodeList$Node;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<N:",
        "Lcom/hivemq/client/internal/util/collections/NodeList$Node<",
        "TN;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TN;"
        }
    .end annotation
.end field

.field private last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TN;"
        }
    .end annotation
.end field

.field private size:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public add(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/util/collections/NodeList$Node;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 7
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput-object p1, v0, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->next:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 12
    iput-object v0, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->prev:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 14
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 16
    :goto_0
    iget p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 18
    add-int/lit8 p1, p1, 0x1

    .line 20
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 22
    return-void
.end method

.method public addFirst(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/util/collections/NodeList$Node;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 7
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput-object p1, v0, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->prev:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 12
    iput-object v0, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->next:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 14
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 16
    :goto_0
    iget p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 18
    add-int/lit8 p1, p1, 0x1

    .line 20
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 22
    return-void
.end method

.method public clear()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 4
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 9
    return-void
.end method

.method public getFirst()Lcom/hivemq/client/internal/util/collections/NodeList$Node;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 3
    return-object v0
.end method

.method public getLast()Lcom/hivemq/client/internal/util/collections/NodeList$Node;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 3
    return-object v0
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public remove(Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/util/collections/NodeList$Node;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->prev:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 3
    iget-object p1, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->next:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 5
    if-nez v0, :cond_0

    .line 7
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput-object p1, v0, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->next:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 12
    :goto_0
    if-nez p1, :cond_1

    .line 14
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iput-object v0, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->prev:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 19
    :goto_1
    iget p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 21
    add-int/lit8 p1, p1, -0x1

    .line 23
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 25
    return-void
.end method

.method public replace(Lcom/hivemq/client/internal/util/collections/NodeList$Node;Lcom/hivemq/client/internal/util/collections/NodeList$Node;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/util/collections/NodeList$Node;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/util/collections/NodeList$Node;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->prev:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 3
    iget-object p1, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->next:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 5
    iput-object v0, p2, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->prev:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 7
    iput-object p1, p2, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->next:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 9
    if-nez v0, :cond_0

    .line 11
    iput-object p2, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->first:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iput-object p2, v0, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->next:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 16
    :goto_0
    if-nez p1, :cond_1

    .line 18
    iput-object p2, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->last:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 20
    return-void

    .line 21
    :cond_1
    iput-object p2, p1, Lcom/hivemq/client/internal/util/collections/NodeList$Node;->prev:Lcom/hivemq/client/internal/util/collections/NodeList$Node;

    .line 23
    return-void
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/NodeList;->size:I

    .line 3
    return v0
.end method
