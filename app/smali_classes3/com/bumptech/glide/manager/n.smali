.class public Lcom/bumptech/glide/manager/n;
.super Ljava/lang/Object;
.source "RequestTracker.java"


# static fields
.field private static final d:Ljava/lang/String;


# instance fields
.field private final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/bumptech/glide/request/d;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/request/d;",
            ">;"
        }
    .end annotation
.end field

.field private c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "RequestTracker"

    sput-object v0, Lcom/bumptech/glide/manager/n;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/WeakHashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 9
    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    iput-object v0, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 22
    return-void
.end method


# virtual methods
.method a(Lcom/bumptech/glide/request/d;)V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public b(Lcom/bumptech/glide/request/d;)Z
    .locals 3
    .param p1    # Lcom/bumptech/glide/request/d;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 7
    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 13
    invoke-interface {v2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_2

    .line 19
    if-eqz v1, :cond_1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    .line 25
    invoke-interface {p1}, Lcom/bumptech/glide/request/d;->clear()V

    .line 28
    :cond_3
    return v0
.end method

.method public c()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 3
    invoke-static {v0}, Lcom/bumptech/glide/util/m;->k(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_0

    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    check-cast v3, Lcom/bumptech/glide/request/d;

    .line 24
    invoke-virtual {p0, v3}, Lcom/bumptech/glide/manager/n;->b(Lcom/bumptech/glide/request/d;)Z

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 30
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 33
    return-void
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/bumptech/glide/manager/n;->c:Z

    .line 3
    return v0
.end method

.method public e()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/bumptech/glide/manager/n;->c:Z

    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 6
    invoke-static {v0}, Lcom/bumptech/glide/util/m;->k(Ljava/util/Collection;)Ljava/util/List;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_2

    .line 19
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v3

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    check-cast v3, Lcom/bumptech/glide/request/d;

    .line 27
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->isRunning()Z

    .line 30
    move-result v4

    .line 31
    if-nez v4, :cond_1

    .line 33
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->b()Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 39
    :cond_1
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->clear()V

    .line 42
    iget-object v4, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 44
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    return-void
.end method

.method public f()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/bumptech/glide/manager/n;->c:Z

    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 6
    invoke-static {v0}, Lcom/bumptech/glide/util/m;->k(Ljava/util/Collection;)Ljava/util/List;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 19
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v3

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    check-cast v3, Lcom/bumptech/glide/request/d;

    .line 27
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->isRunning()Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 33
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->pause()V

    .line 36
    iget-object v4, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 38
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-void
.end method

.method public g()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 3
    invoke-static {v0}, Lcom/bumptech/glide/util/m;->k(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_2

    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    check-cast v3, Lcom/bumptech/glide/request/d;

    .line 24
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->b()Z

    .line 27
    move-result v4

    .line 28
    if-nez v4, :cond_0

    .line 30
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->f()Z

    .line 33
    move-result v4

    .line 34
    if-nez v4, :cond_0

    .line 36
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->clear()V

    .line 39
    iget-boolean v4, p0, Lcom/bumptech/glide/manager/n;->c:Z

    .line 41
    if-nez v4, :cond_1

    .line 43
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->i()V

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-object v4, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 49
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-void
.end method

.method public h()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/bumptech/glide/manager/n;->c:Z

    .line 4
    iget-object v1, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 6
    invoke-static {v1}, Lcom/bumptech/glide/util/m;->k(Ljava/util/Collection;)Ljava/util/List;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v2

    .line 16
    :cond_0
    :goto_0
    if-ge v0, v2, :cond_1

    .line 18
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 24
    check-cast v3, Lcom/bumptech/glide/request/d;

    .line 26
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->b()Z

    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_0

    .line 32
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->isRunning()Z

    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_0

    .line 38
    invoke-interface {v3}, Lcom/bumptech/glide/request/d;->i()V

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 44
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 47
    return-void
.end method

.method public i(Lcom/bumptech/glide/request/d;)V
    .locals 2
    .param p1    # Lcom/bumptech/glide/request/d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    iget-boolean v0, p0, Lcom/bumptech/glide/manager/n;->c:Z

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-interface {p1}, Lcom/bumptech/glide/request/d;->i()V

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-interface {p1}, Lcom/bumptech/glide/request/d;->clear()V

    .line 17
    const-string v0, "RequestTracker"

    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 23
    iget-object v0, p0, Lcom/bumptech/glide/manager/n;->b:Ljava/util/List;

    .line 25
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "{numRequests="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/bumptech/glide/manager/n;->a:Ljava/util/Set;

    .line 20
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", isPaused="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-boolean v1, p0, Lcom/bumptech/glide/manager/n;->c:Z

    .line 34
    const-string v2, "}"

    .line 36
    invoke-static {v0, v1, v2}, Landroidx/appcompat/app/h;->a(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
