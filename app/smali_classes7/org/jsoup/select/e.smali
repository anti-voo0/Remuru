.class public abstract Lorg/jsoup/select/e;
.super Lorg/jsoup/select/k;
.source "CombiningEvaluator.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/jsoup/select/e$b;,
        Lorg/jsoup/select/e$a;
    }
.end annotation


# instance fields
.field final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lorg/jsoup/select/k;",
            ">;"
        }
    .end annotation
.end field

.field final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/jsoup/select/k;",
            ">;"
        }
    .end annotation
.end field

.field c:I

.field d:I

.field e:Z


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/jsoup/select/k;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lorg/jsoup/select/e;->c:I

    .line 3
    iput v0, p0, Lorg/jsoup/select/e;->d:I

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lorg/jsoup/select/e;->b:Ljava/util/List;

    return-void
.end method

.method constructor <init>(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lorg/jsoup/select/k;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 6
    invoke-direct {p0}, Lorg/jsoup/select/e;-><init>()V

    .line 7
    iget-object v0, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 8
    invoke-virtual {p0}, Lorg/jsoup/select/e;->l()V

    return-void
.end method


# virtual methods
.method protected e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/jsoup/select/e;->d:I

    .line 3
    return v0
.end method

.method protected i()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    check-cast v3, Lorg/jsoup/select/k;

    .line 18
    invoke-virtual {v3}, Lorg/jsoup/select/k;->i()V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lorg/jsoup/select/e;->e:Z

    .line 3
    return v0
.end method

.method public k(Lorg/jsoup/select/k;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p0}, Lorg/jsoup/select/e;->l()V

    .line 9
    return-void
.end method

.method l()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lorg/jsoup/select/e;->c:I

    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lorg/jsoup/select/e;->d:I

    .line 12
    iget-object v1, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v2

    .line 18
    move v3, v0

    .line 19
    :goto_0
    if-ge v3, v2, :cond_0

    .line 21
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    add-int/lit8 v3, v3, 0x1

    .line 27
    check-cast v4, Lorg/jsoup/select/k;

    .line 29
    iget v5, p0, Lorg/jsoup/select/e;->d:I

    .line 31
    invoke-virtual {v4}, Lorg/jsoup/select/k;->e()I

    .line 34
    move-result v4

    .line 35
    add-int/2addr v5, v4

    .line 36
    iput v5, p0, Lorg/jsoup/select/e;->d:I

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object v1, p0, Lorg/jsoup/select/e;->b:Ljava/util/List;

    .line 41
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 44
    iget-object v1, p0, Lorg/jsoup/select/e;->b:Ljava/util/List;

    .line 46
    iget-object v2, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    .line 48
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 51
    iget-object v1, p0, Lorg/jsoup/select/e;->b:Ljava/util/List;

    .line 53
    new-instance v2, Lorg/jsoup/select/d;

    .line 55
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 58
    invoke-static {v2}, Ljava/util/Comparator;->comparingInt(Ljava/util/function/ToIntFunction;)Ljava/util/Comparator;

    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v1, v2}, Ljava/util/List;->sort(Ljava/util/Comparator;)V

    .line 65
    iget-object v1, p0, Lorg/jsoup/select/e;->a:Ljava/util/ArrayList;

    .line 67
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 70
    move-result v2

    .line 71
    :cond_1
    if-ge v0, v2, :cond_2

    .line 73
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    move-result-object v3

    .line 77
    add-int/lit8 v0, v0, 0x1

    .line 79
    check-cast v3, Lorg/jsoup/select/k;

    .line 81
    invoke-virtual {v3}, Lorg/jsoup/select/k;->j()Z

    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_1

    .line 87
    const/4 v0, 0x1

    .line 88
    iput-boolean v0, p0, Lorg/jsoup/select/e;->e:Z

    .line 90
    :cond_2
    return-void
.end method
