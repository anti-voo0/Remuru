.class Landroidx/core/view/r4$d;
.super Landroidx/core/view/r4$g;
.source "WindowInsetsControllerCompat.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1e
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/r4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field final b:Landroidx/core/view/r4;

.field final c:Landroid/view/WindowInsetsController;

.field final d:Landroidx/core/view/m1;

.field private final e:Landroidx/collection/o3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/o3<",
            "Landroidx/core/view/r4$h;",
            "Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;",
            ">;"
        }
    .end annotation
.end field

.field protected f:Landroid/view/Window;


# direct methods
.method constructor <init>(Landroid/view/Window;Landroidx/core/view/r4;Landroidx/core/view/m1;)V
    .locals 1

    .prologue
    .line 6
    invoke-static {p1}, Landroidx/core/view/t4;->a(Landroid/view/Window;)Landroid/view/WindowInsetsController;

    move-result-object v0

    invoke-direct {p0, v0, p2, p3}, Landroidx/core/view/r4$d;-><init>(Landroid/view/WindowInsetsController;Landroidx/core/view/r4;Landroidx/core/view/m1;)V

    .line 7
    iput-object p1, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    return-void
.end method

.method constructor <init>(Landroid/view/WindowInsetsController;Landroidx/core/view/r4;Landroidx/core/view/m1;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/collection/o3;

    invoke-direct {v0}, Landroidx/collection/o3;-><init>()V

    iput-object v0, p0, Landroidx/core/view/r4$d;->e:Landroidx/collection/o3;

    .line 3
    iput-object p1, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 4
    iput-object p2, p0, Landroidx/core/view/r4$d;->b:Landroidx/core/view/r4;

    .line 5
    iput-object p3, p0, Landroidx/core/view/r4$d;->d:Landroidx/core/view/m1;

    return-void
.end method

.method public static synthetic l(Landroidx/core/view/r4$d;Landroidx/core/view/r4$h;Landroid/view/WindowInsetsController;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 3
    if-ne v0, p2, :cond_0

    .line 5
    iget-object p0, p0, Landroidx/core/view/r4$d;->b:Landroidx/core/view/r4;

    .line 7
    invoke-interface {p1, p0, p3}, Landroidx/core/view/r4$h;->a(Landroidx/core/view/r4;I)V

    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method a(Landroidx/core/view/r4$h;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->e:Landroidx/collection/o3;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/o3;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Landroidx/core/view/x4;

    .line 12
    invoke-direct {v0, p0, p1}, Landroidx/core/view/x4;-><init>(Landroidx/core/view/r4$d;Landroidx/core/view/r4$h;)V

    .line 15
    iget-object v1, p0, Landroidx/core/view/r4$d;->e:Landroidx/collection/o3;

    .line 17
    invoke-virtual {v1, p1, v0}, Landroidx/collection/o3;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget-object p1, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 22
    invoke-static {p1, v0}, Landroidx/core/view/p1;->a(Landroid/view/WindowInsetsController;Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;)V

    .line 25
    return-void
.end method

.method b(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroidx/core/view/h3;)V
    .locals 7

    .prologue
    .line 1
    new-instance v6, Landroidx/core/view/r4$d$a;

    .line 3
    invoke-direct {v6, p0, p6}, Landroidx/core/view/r4$d$a;-><init>(Landroidx/core/view/r4$d;Landroidx/core/view/h3;)V

    .line 6
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 8
    move v1, p1

    .line 9
    move-wide v2, p2

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/layout/db;->a(Landroid/view/WindowInsetsController;IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroid/view/WindowInsetsAnimationControlListener;)V

    .line 15
    return-void
.end method

.method c()I
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    move-result-object v0

    .line 9
    const v1, 0x1538b9a6

    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    check-cast v0, Ljava/lang/Integer;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v0

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 29
    invoke-static {v0}, Landroidx/core/view/w4;->a(Landroid/view/WindowInsetsController;)I

    .line 32
    move-result v0

    .line 33
    return v0
.end method

.method d(I)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 v0, p1, 0x8

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/core/view/r4$d;->d:Landroidx/core/view/m1;

    .line 7
    invoke-virtual {v0}, Landroidx/core/view/m1;->a()V

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 12
    and-int/lit8 p1, p1, -0x9

    .line 14
    invoke-static {v0, p1}, Landroidx/core/view/r1;->a(Landroid/view/WindowInsetsController;I)V

    .line 17
    return-void
.end method

.method public e()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1, v1}, Landroidx/core/splashscreen/t;->a(Landroid/view/WindowInsetsController;II)V

    .line 7
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 9
    invoke-static {v0}, Landroidx/core/view/s4;->a(Landroid/view/WindowInsetsController;)I

    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x10

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    return v1
.end method

.method public f()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1, v1}, Landroidx/core/splashscreen/t;->a(Landroid/view/WindowInsetsController;II)V

    .line 7
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 9
    invoke-static {v0}, Landroidx/core/view/s4;->a(Landroid/view/WindowInsetsController;)I

    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x8

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    return v1
.end method

.method g(Landroidx/core/view/r4$h;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->e:Landroidx/collection/o3;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/o3;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroidx/core/view/v4;->a(Ljava/lang/Object;)Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;

    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 15
    invoke-static {v0, p1}, Landroidx/core/view/q1;->a(Landroid/view/WindowInsetsController;Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;)V

    .line 18
    :cond_0
    return-void
.end method

.method public h(Z)V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    if-eqz p1, :cond_1

    .line 5
    iget-object p1, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p0, v0}, Landroidx/core/view/r4$d;->m(I)V

    .line 12
    :cond_0
    iget-object p1, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 14
    invoke-static {p1, v0, v0}, Landroidx/core/splashscreen/t;->a(Landroid/view/WindowInsetsController;II)V

    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p1, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 20
    if-eqz p1, :cond_2

    .line 22
    invoke-virtual {p0, v0}, Landroidx/core/view/r4$d;->n(I)V

    .line 25
    :cond_2
    iget-object p1, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {p1, v1, v0}, Landroidx/core/splashscreen/t;->a(Landroid/view/WindowInsetsController;II)V

    .line 31
    return-void
.end method

.method public i(Z)V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x2000

    .line 3
    const/16 v1, 0x8

    .line 5
    if-eqz p1, :cond_1

    .line 7
    iget-object p1, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/core/view/r4$d;->m(I)V

    .line 14
    :cond_0
    iget-object p1, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 16
    invoke-static {p1, v1, v1}, Landroidx/core/splashscreen/t;->a(Landroid/view/WindowInsetsController;II)V

    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p1, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 22
    if-eqz p1, :cond_2

    .line 24
    invoke-virtual {p0, v0}, Landroidx/core/view/r4$d;->n(I)V

    .line 27
    :cond_2
    iget-object p1, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p1, v0, v1}, Landroidx/core/splashscreen/t;->a(Landroid/view/WindowInsetsController;II)V

    .line 33
    return-void
.end method

.method j(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 3
    if-eqz v0, :cond_3

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v1

    .line 13
    const v2, 0x1538b9a6

    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 19
    if-eqz p1, :cond_2

    .line 21
    const/4 v0, 0x1

    .line 22
    const/16 v1, 0x1000

    .line 24
    const/16 v2, 0x800

    .line 26
    if-eq p1, v0, :cond_1

    .line 28
    const/4 v0, 0x2

    .line 29
    if-eq p1, v0, :cond_0

    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {p0, v2}, Landroidx/core/view/r4$d;->n(I)V

    .line 35
    invoke-virtual {p0, v1}, Landroidx/core/view/r4$d;->m(I)V

    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p0, v1}, Landroidx/core/view/r4$d;->n(I)V

    .line 42
    invoke-virtual {p0, v2}, Landroidx/core/view/r4$d;->m(I)V

    .line 45
    return-void

    .line 46
    :cond_2
    const/16 p1, 0x1800

    .line 48
    invoke-virtual {p0, p1}, Landroidx/core/view/r4$d;->n(I)V

    .line 51
    return-void

    .line 52
    :cond_3
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 54
    invoke-static {v0, p1}, Landroidx/core/view/u4;->a(Landroid/view/WindowInsetsController;I)V

    .line 57
    return-void
.end method

.method k(I)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 v0, p1, 0x8

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/core/view/r4$d;->d:Landroidx/core/view/m1;

    .line 7
    invoke-virtual {v0}, Landroidx/core/view/m1;->b()V

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 12
    and-int/lit8 p1, p1, -0x9

    .line 14
    invoke-static {v0, p1}, Landroidx/core/view/o1;->a(Landroid/view/WindowInsetsController;I)V

    .line 17
    return-void
.end method

.method protected m(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 3
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 10
    move-result v1

    .line 11
    or-int/2addr p1, v1

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 15
    return-void
.end method

.method protected n(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->f:Landroid/view/Window;

    .line 3
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 10
    move-result v1

    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, v1

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 16
    return-void
.end method
