.class final Landroidx/media3/exoplayer/v2$c;
.super Ljava/lang/Object;
.source "ExoPlayerImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/v2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private final a:I

.field private final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/media3/exoplayer/d;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private c:Landroidx/media3/exoplayer/c;

.field final synthetic d:Landroidx/media3/exoplayer/v2;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/v2;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 2
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$c;->d:Landroidx/media3/exoplayer/v2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p2, p0, Landroidx/media3/exoplayer/v2$c;->a:I

    .line 4
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/v2$c;->b:Ljava/util/Map;

    .line 5
    sget-object p1, Landroidx/media3/exoplayer/c;->b:Landroidx/media3/exoplayer/c;

    iput-object p1, p0, Landroidx/media3/exoplayer/v2$c;->c:Landroidx/media3/exoplayer/c;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/v2;ILandroidx/media3/exoplayer/v2$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v2$c;-><init>(Landroidx/media3/exoplayer/v2;I)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/exoplayer/v2$c;Landroidx/media3/exoplayer/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/v2$c;->f(Landroidx/media3/exoplayer/c;)V

    .line 4
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/v2$c;Landroidx/media3/exoplayer/d;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/v2$c;->d(Landroidx/media3/exoplayer/d;Ljava/util/List;)V

    .line 4
    return-void
.end method

.method static synthetic c(Landroidx/media3/exoplayer/v2$c;Landroidx/media3/exoplayer/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/v2$c;->g(Landroidx/media3/exoplayer/d;)V

    .line 4
    return-void
.end method

.method private d(Landroidx/media3/exoplayer/d;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/d;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$c;->b:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-direct {p0}, Landroidx/media3/exoplayer/v2$c;->h()V

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$c;->c:Landroidx/media3/exoplayer/c;

    .line 11
    invoke-direct {p0, v0, p2}, Landroidx/media3/exoplayer/v2$c;->e(Landroidx/media3/exoplayer/c;Ljava/util/List;)Landroidx/media3/exoplayer/c;

    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/d;->a(Landroidx/media3/exoplayer/c;)V

    .line 18
    return-void
.end method

.method private e(Landroidx/media3/exoplayer/c;Ljava/util/List;)Landroidx/media3/exoplayer/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/c;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/media3/exoplayer/c;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/c;->c()Landroidx/media3/exoplayer/c$b;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/HashSet;

    .line 7
    invoke-direct {v1, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 10
    invoke-virtual {p1}, Landroidx/media3/exoplayer/c;->f()Ljava/util/Set;

    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object p1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_1

    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Ljava/lang/String;

    .line 30
    invoke-virtual {v1, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 36
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/c$b;->b(Ljava/lang/String;)Landroidx/media3/exoplayer/c$b;

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c$b;->a()Landroidx/media3/exoplayer/c;

    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method private f(Landroidx/media3/exoplayer/c;)V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/v2$c;->b:Ljava/util/Map;

    .line 5
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 8
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/Map$Entry;

    .line 28
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Landroidx/media3/exoplayer/d;

    .line 34
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/util/List;

    .line 40
    invoke-direct {p0, p1, v1}, Landroidx/media3/exoplayer/v2$c;->e(Landroidx/media3/exoplayer/c;Ljava/util/List;)Landroidx/media3/exoplayer/c;

    .line 43
    move-result-object v3

    .line 44
    iget-object v4, p0, Landroidx/media3/exoplayer/v2$c;->c:Landroidx/media3/exoplayer/c;

    .line 46
    invoke-direct {p0, v4, v1}, Landroidx/media3/exoplayer/v2$c;->e(Landroidx/media3/exoplayer/c;Ljava/util/List;)Landroidx/media3/exoplayer/c;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v3, v1}, Landroidx/media3/exoplayer/c;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_0

    .line 56
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/d;->a(Landroidx/media3/exoplayer/c;)V

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iput-object p1, p0, Landroidx/media3/exoplayer/v2$c;->c:Landroidx/media3/exoplayer/c;

    .line 62
    return-void
.end method

.method private g(Landroidx/media3/exoplayer/d;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/v2$c;->b:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/media3/exoplayer/v2$c;->h()V

    .line 12
    :cond_0
    return-void
.end method

.method private h()V
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/y6;->s()Lcom/google/common/collect/y6$a;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/v2$c;->b:Ljava/util/Map;

    .line 7
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v1

    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/util/List;

    .line 27
    invoke-virtual {v0, v2}, Lcom/google/common/collect/y6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/y6$a;

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/v2$c;->d:Landroidx/media3/exoplayer/v2;

    .line 33
    iget v2, p0, Landroidx/media3/exoplayer/v2$c;->a:I

    .line 35
    const/16 v3, 0x16

    .line 37
    invoke-virtual {v0}, Lcom/google/common/collect/y6$a;->o()Lcom/google/common/collect/y6;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v1, v2, v3, v0}, Landroidx/media3/exoplayer/v2;->f4(Landroidx/media3/exoplayer/v2;IILjava/lang/Object;)V

    .line 44
    return-void
.end method
