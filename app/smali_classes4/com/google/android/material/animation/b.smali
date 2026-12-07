.class public Lcom/google/android/material/animation/b;
.super Ljava/lang/Object;
.source "AnimationCoordinator.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/animation/b$c;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/animation/Animator;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/dynamicanimation/animation/h<",
            "*>;>;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/animation/b$c;",
            ">;"
        }
    .end annotation
.end field

.field private d:I

.field private e:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/animation/b;->a:Ljava/util/List;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object v0, p0, Lcom/google/android/material/animation/b;->b:Ljava/util/List;

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    iput-object v0, p0, Lcom/google/android/material/animation/b;->c:Ljava/util/List;

    .line 25
    const/4 v0, 0x0

    .line 26
    iput v0, p0, Lcom/google/android/material/animation/b;->d:I

    .line 28
    iput-boolean v0, p0, Lcom/google/android/material/animation/b;->e:Z

    .line 30
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/animation/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/animation/b;->g()V

    .line 4
    return-void
.end method

.method private f()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/animation/b;->c:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/google/android/material/animation/b$c;

    .line 19
    invoke-interface {v1}, Lcom/google/android/material/animation/b$c;->b()V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Lcom/google/android/material/animation/b;->e:Z

    .line 26
    return-void
.end method

.method private g()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/animation/b;->d:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Lcom/google/android/material/animation/b;->d:I

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/animation/b;->f()V

    .line 12
    :cond_0
    return-void
.end method


# virtual methods
.method public b(Landroid/animation/Animator;)V
    .locals 1
    .param p1    # Landroid/animation/Animator;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/animation/b;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public c(Landroidx/dynamicanimation/animation/h;)V
    .locals 1
    .param p1    # Landroidx/dynamicanimation/animation/h;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/dynamicanimation/animation/h<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/animation/b;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public d(Lcom/google/android/material/animation/b$c;)V
    .locals 1
    .param p1    # Lcom/google/android/material/animation/b$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/animation/b;->c:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public e()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    iget-object v1, p0, Lcom/google/android/material/animation/b;->a:Ljava/util/List;

    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 8
    iget-object v1, p0, Lcom/google/android/material/animation/b;->a:Ljava/util/List;

    .line 10
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v3, v1, :cond_0

    .line 21
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    add-int/lit8 v3, v3, 0x1

    .line 27
    check-cast v4, Landroid/animation/Animator;

    .line 29
    invoke-virtual {v4}, Landroid/animation/Animator;->end()V

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    iget-object v1, p0, Lcom/google/android/material/animation/b;->b:Ljava/util/List;

    .line 37
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 40
    iget-object v1, p0, Lcom/google/android/material/animation/b;->b:Ljava/util/List;

    .line 42
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 48
    move-result v1

    .line 49
    move v3, v2

    .line 50
    :goto_1
    if-ge v3, v1, :cond_3

    .line 52
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v4

    .line 56
    add-int/lit8 v3, v3, 0x1

    .line 58
    check-cast v4, Landroidx/dynamicanimation/animation/h;

    .line 60
    instance-of v5, v4, Landroidx/dynamicanimation/animation/n;

    .line 62
    if-eqz v5, :cond_2

    .line 64
    check-cast v4, Landroidx/dynamicanimation/animation/n;

    .line 66
    invoke-virtual {v4}, Landroidx/dynamicanimation/animation/n;->D()Z

    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_1

    .line 72
    invoke-virtual {v4}, Landroidx/dynamicanimation/animation/n;->H()V

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    invoke-virtual {v4}, Landroidx/dynamicanimation/animation/n;->d()V

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {v4}, Landroidx/dynamicanimation/animation/h;->d()V

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/animation/b;->c:Ljava/util/List;

    .line 86
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 89
    iput v2, p0, Lcom/google/android/material/animation/b;->d:I

    .line 91
    iput-boolean v2, p0, Lcom/google/android/material/animation/b;->e:Z

    .line 93
    return-void
.end method

.method public h(Lcom/google/android/material/animation/b$c;)V
    .locals 1
    .param p1    # Lcom/google/android/material/animation/b$c;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/animation/b;->c:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public i()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/animation/b;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto/16 :goto_2

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/google/android/material/animation/b;->e:Z

    .line 10
    iget-object v1, p0, Lcom/google/android/material/animation/b;->c:Ljava/util/List;

    .line 12
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/google/android/material/animation/b$c;

    .line 28
    invoke-interface {v2}, Lcom/google/android/material/animation/b$c;->a()V

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/animation/b;->b:Ljava/util/List;

    .line 34
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 37
    move-result v1

    .line 38
    iput v1, p0, Lcom/google/android/material/animation/b;->d:I

    .line 40
    iget-object v1, p0, Lcom/google/android/material/animation/b;->a:Ljava/util/List;

    .line 42
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_2

    .line 48
    iget v1, p0, Lcom/google/android/material/animation/b;->d:I

    .line 50
    add-int/2addr v1, v0

    .line 51
    iput v1, p0, Lcom/google/android/material/animation/b;->d:I

    .line 53
    :cond_2
    iget v0, p0, Lcom/google/android/material/animation/b;->d:I

    .line 55
    if-nez v0, :cond_3

    .line 57
    invoke-direct {p0}, Lcom/google/android/material/animation/b;->f()V

    .line 60
    return-void

    .line 61
    :cond_3
    new-instance v0, Lcom/google/android/material/animation/b$a;

    .line 63
    invoke-direct {v0, p0}, Lcom/google/android/material/animation/b$a;-><init>(Lcom/google/android/material/animation/b;)V

    .line 66
    iget-object v1, p0, Lcom/google/android/material/animation/b;->b:Ljava/util/List;

    .line 68
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 71
    move-result-object v1

    .line 72
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_4

    .line 78
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Landroidx/dynamicanimation/animation/h;

    .line 84
    invoke-virtual {v2, v0}, Landroidx/dynamicanimation/animation/h;->b(Landroidx/dynamicanimation/animation/h$q;)Landroidx/dynamicanimation/animation/h;

    .line 87
    invoke-virtual {v2}, Landroidx/dynamicanimation/animation/h;->z()V

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/animation/b;->a:Ljava/util/List;

    .line 93
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_5

    .line 99
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 101
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 104
    new-instance v1, Ljava/util/ArrayList;

    .line 106
    iget-object v2, p0, Lcom/google/android/material/animation/b;->a:Ljava/util/List;

    .line 108
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 111
    invoke-static {v0, v1}, Lcom/google/android/material/animation/d;->a(Landroid/animation/AnimatorSet;Ljava/util/List;)V

    .line 114
    new-instance v1, Lcom/google/android/material/animation/b$b;

    .line 116
    invoke-direct {v1, p0}, Lcom/google/android/material/animation/b$b;-><init>(Lcom/google/android/material/animation/b;)V

    .line 119
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 122
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 125
    :cond_5
    :goto_2
    return-void
.end method
