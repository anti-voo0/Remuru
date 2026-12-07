.class final Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "DefaultAttributeMap.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "DefaultAttribute"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "TT;>;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final MAP_UPDATER:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x24ef3b9fc599cf83L


# instance fields
.field private volatile attributeMap:Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;

.field private final key:Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;

    .line 3
    const-string v1, "attributeMap"

    .line 5
    const-class v2, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;

    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->MAP_UPDATER:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 13
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->attributeMap:Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->key:Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    .line 8
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;)Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->key:Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    .line 3
    return-object p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->isRemoved()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private isRemoved()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->attributeMap:Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;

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


# virtual methods
.method public getAndRemove()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->attributeMap:Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->MAP_UPDATER:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    invoke-static {v2, p0, v0, v1}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    const/4 v2, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    if-eqz v2, :cond_1

    .line 23
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->key:Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    .line 25
    invoke-static {v0, v2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;)V

    .line 28
    :cond_1
    return-object v1
.end method

.method public key()Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->key:Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    .line 3
    return-object v0
.end method

.method public remove()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->attributeMap:Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->MAP_UPDATER:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    invoke-static {v2, p0, v0, v1}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    const/4 v2, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 20
    if-eqz v2, :cond_1

    .line 22
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;->key:Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    .line 24
    invoke-static {v0, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap$DefaultAttribute;)V

    .line 27
    :cond_1
    return-void
.end method

.method public setIfAbsent(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_1

    .line 8
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    :cond_1
    return-object v0
.end method
