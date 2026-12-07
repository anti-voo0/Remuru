.class Landroidx/core/view/insets/i;
.super Ljava/lang/Object;
.source "SystemBarStateMonitor.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/insets/i$c;
    }
.end annotation


# instance fields
.field private final a:Landroid/view/View;

.field private final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/core/view/insets/i$c;",
            ">;"
        }
    .end annotation
.end field

.field private c:Landroidx/core/graphics/m;

.field private d:Landroidx/core/graphics/m;

.field private e:I


# direct methods
.method constructor <init>(Landroid/view/ViewGroup;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 11
    sget-object v0, Landroidx/core/graphics/m;->e:Landroidx/core/graphics/m;

    .line 13
    iput-object v0, p0, Landroidx/core/view/insets/i;->c:Landroidx/core/graphics/m;

    .line 15
    iput-object v0, p0, Landroidx/core/view/insets/i;->d:Landroidx/core/graphics/m;

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 20
    move-result-object v0

    .line 21
    instance-of v1, v0, Landroid/graphics/drawable/ColorDrawable;

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_0

    .line 26
    check-cast v0, Landroid/graphics/drawable/ColorDrawable;

    .line 28
    invoke-virtual {v0}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 31
    move-result v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v0, v2

    .line 34
    :goto_0
    iput v0, p0, Landroidx/core/view/insets/i;->e:I

    .line 36
    new-instance v0, Landroidx/core/view/insets/i$a;

    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v0, p0, v1, p1}, Landroidx/core/view/insets/i$a;-><init>(Landroidx/core/view/insets/i;Landroid/content/Context;Landroid/view/ViewGroup;)V

    .line 45
    iput-object v0, p0, Landroidx/core/view/insets/i;->a:Landroid/view/View;

    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 51
    new-instance v1, Landroidx/core/view/insets/g;

    .line 53
    invoke-direct {v1, p0}, Landroidx/core/view/insets/g;-><init>(Landroidx/core/view/insets/i;)V

    .line 56
    invoke-static {v0, v1}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 59
    new-instance v1, Landroidx/core/view/insets/i$b;

    .line 61
    invoke-direct {v1, p0, v2}, Landroidx/core/view/insets/i$b;-><init>(Landroidx/core/view/insets/i;I)V

    .line 64
    invoke-static {v0, v1}, Landroidx/core/view/y1;->I2(Landroid/view/View;Landroidx/core/view/r2$b;)V

    .line 67
    invoke-virtual {p1, v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 70
    return-void
.end method

.method public static synthetic a(Landroidx/core/view/insets/i;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/i;->a:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    check-cast v0, Landroid/view/ViewGroup;

    .line 13
    iget-object p0, p0, Landroidx/core/view/insets/i;->a:Landroid/view/View;

    .line 15
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic b(Landroidx/core/view/insets/i;Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/core/view/insets/i;->i(Landroidx/core/view/o3;)Landroidx/core/graphics/m;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p2}, Landroidx/core/view/insets/i;->j(Landroidx/core/view/o3;)Landroidx/core/graphics/m;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Landroidx/core/view/insets/i;->c:Landroidx/core/graphics/m;

    .line 11
    invoke-virtual {p1, v1}, Landroidx/core/graphics/m;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    iget-object v1, p0, Landroidx/core/view/insets/i;->d:Landroidx/core/graphics/m;

    .line 19
    invoke-virtual {v0, v1}, Landroidx/core/graphics/m;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 25
    :cond_0
    iput-object p1, p0, Landroidx/core/view/insets/i;->c:Landroidx/core/graphics/m;

    .line 27
    iput-object v0, p0, Landroidx/core/view/insets/i;->d:Landroidx/core/graphics/m;

    .line 29
    iget-object v1, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 31
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 34
    move-result v1

    .line 35
    add-int/lit8 v1, v1, -0x1

    .line 37
    :goto_0
    if-ltz v1, :cond_1

    .line 39
    iget-object v2, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 41
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroidx/core/view/insets/i$c;

    .line 47
    invoke-interface {v2, p1, v0}, Landroidx/core/view/insets/i$c;->c(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)V

    .line 50
    add-int/lit8 v1, v1, -0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    return-object p2
.end method

.method static synthetic c(Landroidx/core/view/insets/i;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/core/view/insets/i;->e:I

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/core/view/insets/i;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/insets/i;->e:I

    .line 3
    return p1
.end method

.method static synthetic e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/core/view/insets/i;Landroidx/core/view/o3;)Landroidx/core/graphics/m;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/core/view/insets/i;->i(Landroidx/core/view/o3;)Landroidx/core/graphics/m;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private i(Landroidx/core/view/o3;)Landroidx/core/graphics/m;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x207

    .line 3
    invoke-virtual {p1, v0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x40

    .line 9
    invoke-virtual {p1, v1}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {v0, p1}, Landroidx/core/graphics/m;->c(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)Landroidx/core/graphics/m;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method private j(Landroidx/core/view/o3;)Landroidx/core/graphics/m;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x207

    .line 3
    invoke-virtual {p1, v0}, Landroidx/core/view/o3;->g(I)Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x40

    .line 9
    invoke-virtual {p1, v1}, Landroidx/core/view/o3;->g(I)Landroidx/core/graphics/m;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {v0, p1}, Landroidx/core/graphics/m;->c(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)Landroidx/core/graphics/m;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method


# virtual methods
.method g(Landroidx/core/view/insets/i$c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    iget-object v0, p0, Landroidx/core/view/insets/i;->c:Landroidx/core/graphics/m;

    .line 17
    iget-object v1, p0, Landroidx/core/view/insets/i;->d:Landroidx/core/graphics/m;

    .line 19
    invoke-interface {p1, v0, v1}, Landroidx/core/view/insets/i$c;->c(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)V

    .line 22
    iget v0, p0, Landroidx/core/view/insets/i;->e:I

    .line 24
    invoke-interface {p1, v0}, Landroidx/core/view/insets/i$c;->e(I)V

    .line 27
    return-void
.end method

.method h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/i;->a:Landroid/view/View;

    .line 3
    new-instance v1, Landroidx/core/view/insets/h;

    .line 5
    invoke-direct {v1, p0}, Landroidx/core/view/insets/h;-><init>(Landroidx/core/view/insets/i;)V

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    return-void
.end method

.method k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method l(Landroidx/core/view/insets/i$c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/i;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method
