.class Lcom/google/common/collect/c3$d;
.super Ljava/util/AbstractSet;
.source "CompactHashMap.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/collect/c3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractSet<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/google/common/collect/c3;


# direct methods
.method constructor <init>(Lcom/google/common/collect/c3;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            "this$0"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 3
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public clear()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/collect/c3;->clear()V

    .line 6
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "o"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/collect/c3;->y()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    check-cast p1, Ljava/util/Map$Entry;

    .line 25
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 27
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    invoke-static {v0, v2}, Lcom/google/common/collect/c3;->j(Lcom/google/common/collect/c3;Ljava/lang/Object;)I

    .line 34
    move-result v0

    .line 35
    const/4 v2, -0x1

    .line 36
    if-eq v0, v2, :cond_1

    .line 38
    iget-object v2, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 40
    invoke-static {v2, v0}, Lcom/google/common/collect/c3;->k(Lcom/google/common/collect/c3;I)Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    invoke-static {v0, p1}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 54
    const/4 p1, 0x1

    .line 55
    return p1

    .line 56
    :cond_1
    return v1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/collect/c3;->A()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 8
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "o"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/collect/c3;->y()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 20
    if-eqz v0, :cond_3

    .line 22
    check-cast p1, Ljava/util/Map$Entry;

    .line 24
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 26
    invoke-virtual {v0}, Lcom/google/common/collect/c3;->L()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 35
    invoke-static {v0}, Lcom/google/common/collect/c3;->l(Lcom/google/common/collect/c3;)I

    .line 38
    move-result v3

    .line 39
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 42
    move-result-object v1

    .line 43
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    move-result-object v2

    .line 47
    iget-object p1, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 49
    invoke-static {p1}, Lcom/google/common/collect/c3;->m(Lcom/google/common/collect/c3;)Ljava/lang/Object;

    .line 52
    move-result-object v4

    .line 53
    iget-object p1, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 55
    invoke-static {p1}, Lcom/google/common/collect/c3;->n(Lcom/google/common/collect/c3;)[I

    .line 58
    move-result-object v5

    .line 59
    iget-object p1, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 61
    invoke-static {p1}, Lcom/google/common/collect/c3;->c(Lcom/google/common/collect/c3;)[Ljava/lang/Object;

    .line 64
    move-result-object v6

    .line 65
    iget-object p1, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 67
    invoke-static {p1}, Lcom/google/common/collect/c3;->d(Lcom/google/common/collect/c3;)[Ljava/lang/Object;

    .line 70
    move-result-object v7

    .line 71
    invoke-static/range {v1 .. v7}, Lcom/google/common/collect/e3;->f(Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;[I[Ljava/lang/Object;[Ljava/lang/Object;)I

    .line 74
    move-result p1

    .line 75
    const/4 v0, -0x1

    .line 76
    if-ne p1, v0, :cond_2

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 81
    invoke-virtual {v0, p1, v3}, Lcom/google/common/collect/c3;->K(II)V

    .line 84
    iget-object p1, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 86
    invoke-static {p1}, Lcom/google/common/collect/c3;->e(Lcom/google/common/collect/c3;)I

    .line 89
    iget-object p1, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 91
    invoke-virtual {p1}, Lcom/google/common/collect/c3;->E()V

    .line 94
    const/4 p1, 0x1

    .line 95
    return p1

    .line 96
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 97
    return p1
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/c3$d;->a:Lcom/google/common/collect/c3;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/collect/c3;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
