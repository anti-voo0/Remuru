.class public Lorg/jsoup/select/h;
.super Lorg/jsoup/select/q;
.source "Elements.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/jsoup/select/q<",
        "Lorg/jsoup/nodes/o;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/jsoup/select/q;-><init>()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Collection;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lorg/jsoup/nodes/o;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/jsoup/nodes/o;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-void
.end method

.method public varargs constructor <init>([Lorg/jsoup/nodes/o;)V
    .locals 0

    .prologue
    .line 5
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 6
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-void
.end method

.method private N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lorg/jsoup/select/h;

    .line 3
    invoke-direct {v0}, Lorg/jsoup/select/h;-><init>()V

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-static {p1}, Lorg/jsoup/select/t;->C(Ljava/lang/String;)Lorg/jsoup/select/k;

    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_1
    if-ge v2, v1, :cond_6

    .line 21
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v3

    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 27
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 29
    :cond_1
    if-eqz p2, :cond_2

    .line 31
    invoke-virtual {v3}, Lorg/jsoup/nodes/v;->p0()Lorg/jsoup/nodes/o;

    .line 34
    move-result-object v3

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    invoke-virtual {v3}, Lorg/jsoup/nodes/v;->J0()Lorg/jsoup/nodes/o;

    .line 39
    move-result-object v3

    .line 40
    :goto_2
    if-nez v3, :cond_3

    .line 42
    goto :goto_1

    .line 43
    :cond_3
    if-eqz p1, :cond_4

    .line 45
    invoke-virtual {v3, p1}, Lorg/jsoup/nodes/o;->X2(Lorg/jsoup/select/k;)Z

    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_5

    .line 51
    :cond_4
    invoke-virtual {v0, v3}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 54
    :cond_5
    if-nez p3, :cond_1

    .line 56
    goto :goto_1

    .line 57
    :cond_6
    return-object v0
.end method

.method private O(Ljava/lang/Class;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lorg/jsoup/nodes/v;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :cond_0
    if-ge v3, v1, :cond_2

    .line 14
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 20
    check-cast v4, Lorg/jsoup/nodes/o;

    .line 22
    move v5, v2

    .line 23
    :goto_0
    invoke-virtual {v4}, Lorg/jsoup/nodes/o;->x()I

    .line 26
    move-result v6

    .line 27
    if-ge v5, v6, :cond_0

    .line 29
    invoke-virtual {v4, v5}, Lorg/jsoup/nodes/v;->w(I)Lorg/jsoup/nodes/v;

    .line 32
    move-result-object v6

    .line 33
    invoke-virtual {p1, v6}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 36
    move-result v7

    .line 37
    if-eqz v7, :cond_1

    .line 39
    invoke-virtual {p1, v6}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Lorg/jsoup/nodes/v;

    .line 45
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    return-object v0
.end method


# virtual methods
.method public A0()Lorg/jsoup/select/h;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, v0, v1, v1}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public B(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/jsoup/select/q;->b(Ljava/lang/String;)Lorg/jsoup/select/q;

    .line 4
    return-object p0
.end method

.method public B0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public C0()Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, v2, v0, v1}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public D0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-direct {p0, p1, v0, v1}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public E(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->n1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public F0(I)Lorg/jsoup/nodes/o;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/jsoup/select/q;->q(I)Lorg/jsoup/nodes/v;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lorg/jsoup/nodes/o;

    .line 7
    return-object p1
.end method

.method public G(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :cond_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/v;->e0(Ljava/lang/String;)Z

    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 22
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/v;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    const-string p1, ""

    .line 29
    return-object p1
.end method

.method public G0()Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lorg/jsoup/select/q;->s()Lorg/jsoup/select/q;

    .line 4
    return-object p0
.end method

.method public H0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->u3(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public I0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->v3(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public J(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1, p2}, Lorg/jsoup/nodes/o;->v1(Ljava/lang/String;Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public J0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Lorg/jsoup/select/Selector;->d(Ljava/lang/String;Ljava/lang/Iterable;)Lorg/jsoup/select/h;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public K0(Ljava/lang/String;)Lorg/jsoup/nodes/o;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Lorg/jsoup/select/Selector;->g(Ljava/lang/String;Ljava/lang/Iterable;)Lorg/jsoup/nodes/o;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public L0(ILorg/jsoup/nodes/o;)Lorg/jsoup/nodes/o;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lorg/jsoup/select/q;->t(ILorg/jsoup/nodes/v;)Lorg/jsoup/nodes/v;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lorg/jsoup/nodes/o;

    .line 7
    return-object p1
.end method

.method public M(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/jsoup/select/q;->e(Ljava/lang/String;)Lorg/jsoup/select/q;

    .line 4
    return-object p0
.end method

.method public O0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->Y3(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public P0()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lorg/jsoup/select/g;

    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    invoke-interface {v0, v1}, Ljava/util/stream/Stream;->map(Ljava/util/function/Function;)Ljava/util/stream/Stream;

    .line 13
    move-result-object v0

    .line 14
    const-string v1, " "

    .line 16
    invoke-static {v1}, Lorg/jsoup/internal/w;->t(Ljava/lang/String;)Ljava/util/stream/Collector;

    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/stream/Stream;->collect(Ljava/util/stream/Collector;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/String;

    .line 26
    return-object v0
.end method

.method public Q()Lorg/jsoup/select/h;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lorg/jsoup/select/h;

    .line 3
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_0

    .line 17
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 25
    invoke-virtual {v3}, Lorg/jsoup/nodes/o;->N1()Lorg/jsoup/nodes/o;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v3}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public Q0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/jsoup/nodes/b0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lorg/jsoup/nodes/b0;

    .line 3
    invoke-direct {p0, v0}, Lorg/jsoup/select/h;->O(Ljava/lang/Class;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public R0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->d4(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public S()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/jsoup/nodes/d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lorg/jsoup/nodes/d;

    .line 3
    invoke-direct {p0, v0}, Lorg/jsoup/select/h;->O(Ljava/lang/Class;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public S0(Lorg/jsoup/select/o;)Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Lorg/jsoup/select/n;->d(Lorg/jsoup/select/o;Lorg/jsoup/select/h;)V

    .line 4
    return-object p0
.end method

.method public T()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/jsoup/nodes/e;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lorg/jsoup/nodes/e;

    .line 3
    invoke-direct {p0, v0}, Lorg/jsoup/select/h;->O(Ljava/lang/Class;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public T0()Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2}, Lorg/jsoup/nodes/v;->c1()Lorg/jsoup/nodes/v;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public U(I)Lorg/jsoup/nodes/o;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/jsoup/select/q;->i(I)Lorg/jsoup/nodes/v;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lorg/jsoup/nodes/o;

    .line 7
    return-object p1
.end method

.method public U0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lorg/jsoup/select/h;->h0()Lorg/jsoup/nodes/o;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lorg/jsoup/nodes/o;->g4()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const-string v0, ""

    .line 18
    return-object v0
.end method

.method public V0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->h4(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public X(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 17
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 25
    invoke-virtual {v3, p1}, Lorg/jsoup/nodes/v;->e0(Ljava/lang/String;)Z

    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_0

    .line 31
    invoke-virtual {v3, p1}, Lorg/jsoup/nodes/v;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-object v0
.end method

.method public X0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/jsoup/select/q;->w(Ljava/lang/String;)Lorg/jsoup/select/q;

    .line 4
    return-object p0
.end method

.method public Y()Ljava/util/List;
    .locals 5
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
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 17
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 25
    invoke-virtual {v3}, Lorg/jsoup/nodes/o;->M2()Z

    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_0

    .line 31
    invoke-virtual {v3}, Lorg/jsoup/nodes/o;->a4()Ljava/lang/String;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-object v0
.end method

.method public a0()Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2}, Lorg/jsoup/nodes/o;->c2()Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public bridge synthetic b(Ljava/lang/String;)Lorg/jsoup/select/q;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/select/h;->B(Ljava/lang/String;)Lorg/jsoup/select/h;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lorg/jsoup/nodes/o;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    return-object v0
.end method

.method public c0(I)Lorg/jsoup/select/h;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 4
    move-result v0

    .line 5
    if-le v0, p1, :cond_0

    .line 7
    new-instance v0, Lorg/jsoup/select/h;

    .line 9
    invoke-virtual {p0, p1}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lorg/jsoup/nodes/o;

    .line 15
    filled-new-array {p1}, [Lorg/jsoup/nodes/o;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, p1}, Lorg/jsoup/select/h;-><init>([Lorg/jsoup/nodes/o;)V

    .line 22
    return-object v0

    .line 23
    :cond_0
    new-instance p1, Lorg/jsoup/select/h;

    .line 25
    invoke-direct {p1}, Lorg/jsoup/select/h;-><init>()V

    .line 28
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/select/h;->Q()Lorg/jsoup/select/h;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic e(Ljava/lang/String;)Lorg/jsoup/select/q;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/select/h;->M(Ljava/lang/String;)Lorg/jsoup/select/h;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e0(Ljava/lang/String;)Lorg/jsoup/nodes/o;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1, p0}, Lorg/jsoup/select/Selector;->g(Ljava/lang/String;Ljava/lang/Iterable;)Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "No elements matched the query \'%s\' in the elements."

    .line 7
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, v1, p1}, Lorg/jsoup/helper/k;->e(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic f()Lorg/jsoup/select/q;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/select/h;->Q()Lorg/jsoup/select/h;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f0(Lorg/jsoup/select/m;)Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Lorg/jsoup/select/n;->b(Lorg/jsoup/select/m;Lorg/jsoup/select/h;)V

    .line 4
    return-object p0
.end method

.method public h0()Lorg/jsoup/nodes/o;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/jsoup/select/q;->m()Lorg/jsoup/nodes/v;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lorg/jsoup/nodes/o;

    .line 7
    return-object v0
.end method

.method public bridge synthetic i(I)Lorg/jsoup/nodes/v;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/select/h;->U(I)Lorg/jsoup/nodes/o;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i0()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/jsoup/nodes/t;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 19
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 21
    instance-of v4, v3, Lorg/jsoup/nodes/t;

    .line 23
    if-eqz v4, :cond_0

    .line 25
    check-cast v3, Lorg/jsoup/nodes/t;

    .line 27
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object v0
.end method

.method public j0(Ljava/lang/String;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :cond_0
    if-ge v2, v0, :cond_1

    .line 9
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v3

    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 15
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 17
    invoke-virtual {v3, p1}, Lorg/jsoup/nodes/v;->e0(Ljava/lang/String;)Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_1
    return v1
.end method

.method public l0(Ljava/lang/String;)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :cond_0
    if-ge v2, v0, :cond_1

    .line 9
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v3

    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 15
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 17
    invoke-virtual {v3, p1}, Lorg/jsoup/nodes/o;->L2(Ljava/lang/String;)Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_1
    return v1
.end method

.method public bridge synthetic m()Lorg/jsoup/nodes/v;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/select/h;->h0()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public m0()Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :cond_0
    if-ge v2, v0, :cond_1

    .line 9
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v3

    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 15
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 17
    invoke-virtual {v3}, Lorg/jsoup/nodes/o;->M2()Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_1
    return v1
.end method

.method public bridge synthetic n()Lorg/jsoup/nodes/v;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/select/h;->q0()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public n0()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lorg/jsoup/select/f;

    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    invoke-interface {v0, v1}, Ljava/util/stream/Stream;->map(Ljava/util/function/Function;)Ljava/util/stream/Stream;

    .line 13
    move-result-object v0

    .line 14
    const-string v1, "\n"

    .line 16
    invoke-static {v1}, Lorg/jsoup/internal/w;->t(Ljava/lang/String;)Ljava/util/stream/Collector;

    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/stream/Stream;->collect(Ljava/util/stream/Collector;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/String;

    .line 26
    return-object v0
.end method

.method public o0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->O2(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public p0(Ljava/lang/String;)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {p1}, Lorg/jsoup/select/t;->C(Ljava/lang/String;)Lorg/jsoup/select/k;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :cond_0
    if-ge v2, v0, :cond_1

    .line 13
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 19
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 21
    invoke-virtual {v3, p1}, Lorg/jsoup/nodes/o;->X2(Lorg/jsoup/select/k;)Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    return v1
.end method

.method public bridge synthetic q(I)Lorg/jsoup/nodes/v;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/select/h;->F0(I)Lorg/jsoup/nodes/o;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public q0()Lorg/jsoup/nodes/o;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/jsoup/select/q;->n()Lorg/jsoup/nodes/v;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lorg/jsoup/nodes/o;

    .line 7
    return-object v0
.end method

.method public r0()Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, v2, v0, v1}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public bridge synthetic remove(I)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/select/h;->F0(I)Lorg/jsoup/nodes/o;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic s()Lorg/jsoup/select/q;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/jsoup/select/h;->G0()Lorg/jsoup/select/h;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public s0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v1}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p2, Lorg/jsoup/nodes/o;

    .line 3
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/select/h;->L0(ILorg/jsoup/nodes/o;)Lorg/jsoup/nodes/o;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic t(ILorg/jsoup/nodes/v;)Lorg/jsoup/nodes/v;
    .locals 0

    .prologue
    .line 1
    check-cast p2, Lorg/jsoup/nodes/o;

    .line 3
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/select/h;->L0(ILorg/jsoup/nodes/o;)Lorg/jsoup/nodes/o;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public u0()Lorg/jsoup/select/h;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-direct {p0, v0, v1, v1}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public v0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lorg/jsoup/select/h;->N0(Ljava/lang/String;ZZ)Lorg/jsoup/select/h;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/String;)Lorg/jsoup/select/q;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/jsoup/select/h;->X0(Ljava/lang/String;)Lorg/jsoup/select/h;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->k1(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method

.method public x0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Lorg/jsoup/select/Selector;->d(Ljava/lang/String;Ljava/lang/Iterable;)Lorg/jsoup/select/h;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lorg/jsoup/select/Selector;->c(Ljava/util/Collection;Ljava/util/Collection;)Lorg/jsoup/select/h;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public y0()Lorg/jsoup/select/h;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 13
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 19
    check-cast v3, Lorg/jsoup/nodes/o;

    .line 21
    invoke-virtual {v3}, Lorg/jsoup/nodes/o;->i3()Lorg/jsoup/select/h;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v0, v3}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v1, Lorg/jsoup/select/h;

    .line 31
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 34
    return-object v1
.end method

.method public z0(Ljava/lang/String;)Lorg/jsoup/select/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 16
    invoke-virtual {v2, p1}, Lorg/jsoup/nodes/o;->j3(Ljava/lang/String;)Lorg/jsoup/nodes/o;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0
.end method
