.class public Lcom/annimon/stream/operator/y;
.super Lcom/annimon/stream/iterator/g$b;
.source "IntConcat.java"


# instance fields
.field private final a:Lcom/annimon/stream/iterator/g$b;

.field private final b:Lcom/annimon/stream/iterator/g$b;

.field private c:Z


# direct methods
.method public constructor <init>(Lcom/annimon/stream/iterator/g$b;Lcom/annimon/stream/iterator/g$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/annimon/stream/operator/y;->a:Lcom/annimon/stream/iterator/g$b;

    .line 6
    iput-object p2, p0, Lcom/annimon/stream/operator/y;->b:Lcom/annimon/stream/iterator/g$b;

    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/annimon/stream/operator/y;->c:Z

    .line 11
    return-void
.end method


# virtual methods
.method public b()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/annimon/stream/operator/y;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/annimon/stream/operator/y;->a:Lcom/annimon/stream/iterator/g$b;

    .line 7
    :goto_0
    invoke-virtual {v0}, Lcom/annimon/stream/iterator/g$b;->b()I

    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/annimon/stream/operator/y;->b:Lcom/annimon/stream/iterator/g$b;

    .line 14
    goto :goto_0
.end method

.method public hasNext()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/annimon/stream/operator/y;->c:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/annimon/stream/operator/y;->a:Lcom/annimon/stream/iterator/g$b;

    .line 7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/annimon/stream/operator/y;->c:Z

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/annimon/stream/operator/y;->b:Lcom/annimon/stream/iterator/g$b;

    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v0

    .line 24
    return v0
.end method
