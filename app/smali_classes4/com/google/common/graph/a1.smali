.class abstract Lcom/google/common/graph/a1;
.super Ljava/util/AbstractSet;
.source "IncidentEdgeSet.java"


# annotations
.annotation runtime Lcom/google/common/graph/g0;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<N:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/AbstractSet<",
        "Lcom/google/common/graph/h0<",
        "TN;>;>;"
    }
.end annotation


# instance fields
.field final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TN;"
        }
    .end annotation
.end field

.field final b:Lcom/google/common/graph/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/graph/x<",
            "TN;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/common/graph/x;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "graph",
            "node"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/graph/x<",
            "TN;>;TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 6
    iput-object p2, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 8
    return-void
.end method


# virtual methods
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
            "obj"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/common/graph/h0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_1

    .line 7
    :cond_0
    check-cast p1, Lcom/google/common/graph/h0;

    .line 9
    iget-object v0, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 11
    invoke-interface {v0}, Lcom/google/common/graph/x;->c()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    invoke-virtual {p1}, Lcom/google/common/graph/h0;->c()Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-virtual {p1}, Lcom/google/common/graph/h0;->n()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1}, Lcom/google/common/graph/h0;->o()Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    iget-object v1, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 40
    iget-object v1, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 42
    iget-object v2, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 44
    invoke-interface {v1, v2}, Lcom/google/common/graph/x;->a(Ljava/lang/Object;)Ljava/util/Set;

    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_6

    .line 54
    :cond_2
    iget-object v1, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_7

    .line 62
    iget-object p1, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 64
    iget-object v1, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 66
    invoke-interface {p1, v1}, Lcom/google/common/graph/x;->b(Ljava/lang/Object;)Ljava/util/Set;

    .line 69
    move-result-object p1

    .line 70
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_7

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    invoke-virtual {p1}, Lcom/google/common/graph/h0;->c()Z

    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_4

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    iget-object v0, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 86
    iget-object v1, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 88
    invoke-interface {v0, v1}, Lcom/google/common/graph/x;->d(Ljava/lang/Object;)Ljava/util/Set;

    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1}, Lcom/google/common/graph/h0;->f()Ljava/lang/Object;

    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {p1}, Lcom/google/common/graph/h0;->i()Ljava/lang/Object;

    .line 99
    move-result-object p1

    .line 100
    iget-object v2, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 102
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_5

    .line 108
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_6

    .line 114
    :cond_5
    iget-object v2, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 116
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_7

    .line 122
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_7

    .line 128
    :cond_6
    :goto_0
    const/4 p1, 0x1

    .line 129
    return p1

    .line 130
    :cond_7
    :goto_1
    const/4 p1, 0x0

    .line 131
    return p1
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 0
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
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public size()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 3
    invoke-interface {v0}, Lcom/google/common/graph/x;->c()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 11
    iget-object v1, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 13
    invoke-interface {v0, v1}, Lcom/google/common/graph/x;->f(Ljava/lang/Object;)I

    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 19
    iget-object v2, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 21
    invoke-interface {v1, v2}, Lcom/google/common/graph/x;->l(Ljava/lang/Object;)I

    .line 24
    move-result v1

    .line 25
    add-int/2addr v0, v1

    .line 26
    iget-object v1, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 28
    iget-object v2, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 30
    invoke-interface {v1, v2}, Lcom/google/common/graph/x;->a(Ljava/lang/Object;)Ljava/util/Set;

    .line 33
    move-result-object v1

    .line 34
    iget-object v2, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 36
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 39
    move-result v1

    .line 40
    sub-int/2addr v0, v1

    .line 41
    return v0

    .line 42
    :cond_0
    iget-object v0, p0, Lcom/google/common/graph/a1;->b:Lcom/google/common/graph/x;

    .line 44
    iget-object v1, p0, Lcom/google/common/graph/a1;->a:Ljava/lang/Object;

    .line 46
    invoke-interface {v0, v1}, Lcom/google/common/graph/x;->d(Ljava/lang/Object;)Ljava/util/Set;

    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 53
    move-result v0

    .line 54
    return v0
.end method
