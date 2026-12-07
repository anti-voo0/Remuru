.class public Landroidx/appcompat/view/i;
.super Ljava/lang/Object;
.source "ViewPropertyAnimatorCompatSet.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/core/view/l2;",
            ">;"
        }
    .end annotation
.end field

.field private b:J

.field private c:Landroid/view/animation/Interpolator;

.field d:Landroidx/core/view/m2;

.field private e:Z

.field private final f:Landroidx/core/view/n2;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide/16 v0, -0x1

    .line 6
    iput-wide v0, p0, Landroidx/appcompat/view/i;->b:J

    .line 8
    new-instance v0, Landroidx/appcompat/view/i$a;

    .line 10
    invoke-direct {v0, p0}, Landroidx/appcompat/view/i$a;-><init>(Landroidx/appcompat/view/i;)V

    .line 13
    iput-object v0, p0, Landroidx/appcompat/view/i;->f:Landroidx/core/view/n2;

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    iput-object v0, p0, Landroidx/appcompat/view/i;->a:Ljava/util/ArrayList;

    .line 22
    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/i;->a:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    if-ge v3, v1, :cond_1

    .line 16
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 22
    check-cast v4, Landroidx/core/view/l2;

    .line 24
    invoke-virtual {v4}, Landroidx/core/view/l2;->d()V

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iput-boolean v2, p0, Landroidx/appcompat/view/i;->e:Z

    .line 30
    return-void
.end method

.method b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 4
    return-void
.end method

.method public c(Landroidx/core/view/l2;)Landroidx/appcompat/view/i;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/appcompat/view/i;->a:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_0
    return-object p0
.end method

.method public d(Landroidx/core/view/l2;Landroidx/core/view/l2;)Landroidx/appcompat/view/i;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/i;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p1}, Landroidx/core/view/l2;->e()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p2, v0, v1}, Landroidx/core/view/l2;->v(J)Landroidx/core/view/l2;

    .line 13
    iget-object p1, p0, Landroidx/appcompat/view/i;->a:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    return-object p0
.end method

.method public e(J)Landroidx/appcompat/view/i;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput-wide p1, p0, Landroidx/appcompat/view/i;->b:J

    .line 7
    :cond_0
    return-object p0
.end method

.method public f(Landroid/view/animation/Interpolator;)Landroidx/appcompat/view/i;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/appcompat/view/i;->c:Landroid/view/animation/Interpolator;

    .line 7
    :cond_0
    return-object p0
.end method

.method public g(Landroidx/core/view/m2;)Landroidx/appcompat/view/i;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/appcompat/view/i;->d:Landroidx/core/view/m2;

    .line 7
    :cond_0
    return-object p0
.end method

.method public h()V
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/i;->a:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_4

    .line 15
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 21
    check-cast v3, Landroidx/core/view/l2;

    .line 23
    iget-wide v4, p0, Landroidx/appcompat/view/i;->b:J

    .line 25
    const-wide/16 v6, 0x0

    .line 27
    cmp-long v6, v4, v6

    .line 29
    if-ltz v6, :cond_1

    .line 31
    invoke-virtual {v3, v4, v5}, Landroidx/core/view/l2;->r(J)Landroidx/core/view/l2;

    .line 34
    :cond_1
    iget-object v4, p0, Landroidx/appcompat/view/i;->c:Landroid/view/animation/Interpolator;

    .line 36
    if-eqz v4, :cond_2

    .line 38
    invoke-virtual {v3, v4}, Landroidx/core/view/l2;->s(Landroid/view/animation/Interpolator;)Landroidx/core/view/l2;

    .line 41
    :cond_2
    iget-object v4, p0, Landroidx/appcompat/view/i;->d:Landroidx/core/view/m2;

    .line 43
    if-eqz v4, :cond_3

    .line 45
    iget-object v4, p0, Landroidx/appcompat/view/i;->f:Landroidx/core/view/n2;

    .line 47
    invoke-virtual {v3, v4}, Landroidx/core/view/l2;->t(Landroidx/core/view/m2;)Landroidx/core/view/l2;

    .line 50
    :cond_3
    invoke-virtual {v3}, Landroidx/core/view/l2;->x()V

    .line 53
    goto :goto_0

    .line 54
    :cond_4
    const/4 v0, 0x1

    .line 55
    iput-boolean v0, p0, Landroidx/appcompat/view/i;->e:Z

    .line 57
    return-void
.end method
