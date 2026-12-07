.class public Landroidx/core/view/o3;
.super Ljava/lang/Object;
.source "WindowInsetsCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/o3$m;,
        Landroidx/core/view/o3$n;,
        Landroidx/core/view/o3$l;,
        Landroidx/core/view/o3$k;,
        Landroidx/core/view/o3$j;,
        Landroidx/core/view/o3$i;,
        Landroidx/core/view/o3$h;,
        Landroidx/core/view/o3$p;,
        Landroidx/core/view/o3$b;,
        Landroidx/core/view/o3$a;,
        Landroidx/core/view/o3$r;,
        Landroidx/core/view/o3$q;,
        Landroidx/core/view/o3$o;,
        Landroidx/core/view/o3$f;,
        Landroidx/core/view/o3$e;,
        Landroidx/core/view/o3$d;,
        Landroidx/core/view/o3$c;,
        Landroidx/core/view/o3$g;
    }
.end annotation


# static fields
.field private static final b:Ljava/lang/String;

.field public static final c:Landroidx/core/view/o3;


# instance fields
.field private final a:Landroidx/core/view/o3$n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "WindowInsetsCompat"

    sput-object v0, Landroidx/core/view/o3;->b:Ljava/lang/String;

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/core/view/o3$m;->t:Landroidx/core/view/o3;

    .line 9
    sput-object v0, Landroidx/core/view/o3;->c:Landroidx/core/view/o3;

    .line 11
    return-void

    .line 12
    :cond_0
    const/16 v1, 0x1e

    .line 14
    if-lt v0, v1, :cond_1

    .line 16
    sget-object v0, Landroidx/core/view/o3$l;->s:Landroidx/core/view/o3;

    .line 18
    sput-object v0, Landroidx/core/view/o3;->c:Landroidx/core/view/o3;

    .line 20
    return-void

    .line 21
    :cond_1
    sget-object v0, Landroidx/core/view/o3$n;->b:Landroidx/core/view/o3;

    .line 23
    sput-object v0, Landroidx/core/view/o3;->c:Landroidx/core/view/o3;

    .line 25
    return-void
.end method

.method private constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x14
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Landroidx/core/view/o3$m;

    invoke-direct {v0, p0, p1}, Landroidx/core/view/o3$m;-><init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    return-void

    :cond_0
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, Landroidx/core/view/o3$l;

    invoke-direct {v0, p0, p1}, Landroidx/core/view/o3$l;-><init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    return-void

    :cond_1
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, Landroidx/core/view/o3$k;

    invoke-direct {v0, p0, p1}, Landroidx/core/view/o3$k;-><init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    return-void

    :cond_2
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_3

    .line 6
    new-instance v0, Landroidx/core/view/o3$j;

    invoke-direct {v0, p0, p1}, Landroidx/core/view/o3$j;-><init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    return-void

    .line 7
    :cond_3
    new-instance v0, Landroidx/core/view/o3$i;

    invoke-direct {v0, p0, p1}, Landroidx/core/view/o3$i;-><init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    return-void
.end method

.method public constructor <init>(Landroidx/core/view/o3;)V
    .locals 2

    .prologue
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_6

    .line 9
    iget-object p1, p1, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 10
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    instance-of v1, p1, Landroidx/core/view/o3$m;

    if-eqz v1, :cond_0

    .line 11
    new-instance v0, Landroidx/core/view/o3$m;

    move-object v1, p1

    check-cast v1, Landroidx/core/view/o3$m;

    invoke-direct {v0, p0, v1}, Landroidx/core/view/o3$m;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$m;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_1

    .line 12
    instance-of v1, p1, Landroidx/core/view/o3$l;

    if-eqz v1, :cond_1

    .line 13
    new-instance v0, Landroidx/core/view/o3$l;

    move-object v1, p1

    check-cast v1, Landroidx/core/view/o3$l;

    invoke-direct {v0, p0, v1}, Landroidx/core/view/o3$l;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$l;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    goto :goto_0

    :cond_1
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_2

    .line 14
    instance-of v1, p1, Landroidx/core/view/o3$k;

    if-eqz v1, :cond_2

    .line 15
    new-instance v0, Landroidx/core/view/o3$k;

    move-object v1, p1

    check-cast v1, Landroidx/core/view/o3$k;

    invoke-direct {v0, p0, v1}, Landroidx/core/view/o3$k;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$k;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    goto :goto_0

    :cond_2
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_3

    .line 16
    instance-of v0, p1, Landroidx/core/view/o3$j;

    if-eqz v0, :cond_3

    .line 17
    new-instance v0, Landroidx/core/view/o3$j;

    move-object v1, p1

    check-cast v1, Landroidx/core/view/o3$j;

    invoke-direct {v0, p0, v1}, Landroidx/core/view/o3$j;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$j;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    goto :goto_0

    .line 18
    :cond_3
    instance-of v0, p1, Landroidx/core/view/o3$i;

    if-eqz v0, :cond_4

    .line 19
    new-instance v0, Landroidx/core/view/o3$i;

    move-object v1, p1

    check-cast v1, Landroidx/core/view/o3$i;

    invoke-direct {v0, p0, v1}, Landroidx/core/view/o3$i;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$i;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    goto :goto_0

    .line 20
    :cond_4
    instance-of v0, p1, Landroidx/core/view/o3$h;

    if-eqz v0, :cond_5

    .line 21
    new-instance v0, Landroidx/core/view/o3$h;

    move-object v1, p1

    check-cast v1, Landroidx/core/view/o3$h;

    invoke-direct {v0, p0, v1}, Landroidx/core/view/o3$h;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$h;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    goto :goto_0

    .line 22
    :cond_5
    new-instance v0, Landroidx/core/view/o3$n;

    invoke-direct {v0, p0}, Landroidx/core/view/o3$n;-><init>(Landroidx/core/view/o3;)V

    iput-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 23
    :goto_0
    invoke-virtual {p1, p0}, Landroidx/core/view/o3$n;->e(Landroidx/core/view/o3;)V

    return-void

    .line 24
    :cond_6
    new-instance p1, Landroidx/core/view/o3$n;

    invoke-direct {p1, p0}, Landroidx/core/view/o3$n;-><init>(Landroidx/core/view/o3;)V

    iput-object p1, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    return-void
.end method

.method public static L(Landroid/view/WindowInsets;)Landroidx/core/view/o3;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x14
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/core/view/o3;->M(Landroid/view/WindowInsets;Landroid/view/View;)Landroidx/core/view/o3;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static M(Landroid/view/WindowInsets;Landroid/view/View;)Landroidx/core/view/o3;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x14
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/o3;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-direct {v0, p0}, Landroidx/core/view/o3;-><init>(Landroid/view/WindowInsets;)V

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 17
    invoke-static {p1}, Landroidx/core/view/y1;->t0(Landroid/view/View;)Landroidx/core/view/o3;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, p0}, Landroidx/core/view/o3;->H(Landroidx/core/view/o3;)V

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v0, p0}, Landroidx/core/view/o3;->d(Landroid/view/View;)V

    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 34
    move-result p0

    .line 35
    invoke-virtual {v0, p0}, Landroidx/core/view/o3;->J(I)V

    .line 38
    :cond_0
    return-object v0
.end method

.method static z(Landroidx/core/graphics/m;IIII)Landroidx/core/graphics/m;
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/graphics/m;->a:I

    .line 3
    sub-int/2addr v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 8
    move-result v0

    .line 9
    iget v2, p0, Landroidx/core/graphics/m;->b:I

    .line 11
    sub-int/2addr v2, p2

    .line 12
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 15
    move-result v2

    .line 16
    iget v3, p0, Landroidx/core/graphics/m;->c:I

    .line 18
    sub-int/2addr v3, p3

    .line 19
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 22
    move-result v3

    .line 23
    iget v4, p0, Landroidx/core/graphics/m;->d:I

    .line 25
    sub-int/2addr v4, p4

    .line 26
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 29
    move-result v1

    .line 30
    if-ne v0, p1, :cond_0

    .line 32
    if-ne v2, p2, :cond_0

    .line 34
    if-ne v3, p3, :cond_0

    .line 36
    if-ne v1, p4, :cond_0

    .line 38
    return-object p0

    .line 39
    :cond_0
    invoke-static {v0, v2, v3, v1}, Landroidx/core/graphics/m;->d(IIII)Landroidx/core/graphics/m;

    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method


# virtual methods
.method public A()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->o()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public B()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->p()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public C(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->q(I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public D(IIII)Landroidx/core/view/o3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/o3$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/view/o3$b;-><init>(Landroidx/core/view/o3;)V

    .line 6
    invoke-static {p1, p2, p3, p4}, Landroidx/core/graphics/m;->d(IIII)Landroidx/core/graphics/m;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$b;->h(Landroidx/core/graphics/m;)Landroidx/core/view/o3$b;

    .line 13
    invoke-virtual {v0}, Landroidx/core/view/o3$b;->a()Landroidx/core/view/o3;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public E(Landroid/graphics/Rect;)Landroidx/core/view/o3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/o3$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/view/o3$b;-><init>(Landroidx/core/view/o3;)V

    .line 6
    invoke-static {p1}, Landroidx/core/graphics/m;->e(Landroid/graphics/Rect;)Landroidx/core/graphics/m;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$b;->h(Landroidx/core/graphics/m;)Landroidx/core/view/o3$b;

    .line 13
    invoke-virtual {v0}, Landroidx/core/view/o3$b;->a()Landroidx/core/view/o3;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method F([Landroidx/core/graphics/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->r([Landroidx/core/graphics/m;)V

    .line 6
    return-void
.end method

.method G(Landroidx/core/graphics/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->s(Landroidx/core/graphics/m;)V

    .line 6
    return-void
.end method

.method H(Landroidx/core/view/o3;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->t(Landroidx/core/view/o3;)V

    .line 6
    return-void
.end method

.method I(Landroidx/core/graphics/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->u(Landroidx/core/graphics/m;)V

    .line 6
    return-void
.end method

.method J(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->v(I)V

    .line 6
    return-void
.end method

.method public K()Landroid/view/WindowInsets;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x14
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    instance-of v1, v0, Landroidx/core/view/o3$h;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/core/view/o3$h;

    .line 9
    iget-object v0, v0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public a()Landroidx/core/view/o3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->a()Landroidx/core/view/o3;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()Landroidx/core/view/o3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->b()Landroidx/core/view/o3;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()Landroidx/core/view/o3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->c()Landroidx/core/view/o3;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method d(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->d(Landroid/view/View;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/core/view/z;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->f()Landroidx/core/view/z;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/core/view/o3;

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Landroidx/core/view/o3;

    .line 13
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 15
    iget-object p1, p1, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 17
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public f(I)Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->g(I)Landroidx/core/graphics/m;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public g(I)Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/o3$n;->h(I)Landroidx/core/graphics/m;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public h()Landroidx/core/graphics/m;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->i()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->hashCode()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public i()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->j()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->d:I

    .line 9
    return v0
.end method

.method public j()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->j()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->a:I

    .line 9
    return v0
.end method

.method public k()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->j()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->c:I

    .line 9
    return v0
.end method

.method public l()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->j()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->b:I

    .line 9
    return v0
.end method

.method public m()Landroidx/core/graphics/m;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->j()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public n()Landroidx/core/graphics/m;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->k()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->l()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->d:I

    .line 9
    return v0
.end method

.method public p()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->l()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->a:I

    .line 9
    return v0
.end method

.method public q()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->l()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->c:I

    .line 9
    return v0
.end method

.method public r()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->l()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroidx/core/graphics/m;->b:I

    .line 9
    return v0
.end method

.method public s()Landroidx/core/graphics/m;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->l()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public t()Landroidx/core/graphics/m;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->m()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public u()Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 5
    move-result-object v0

    .line 6
    sget-object v1, Landroidx/core/graphics/m;->e:Landroidx/core/graphics/m;

    .line 8
    invoke-virtual {v0, v1}, Landroidx/core/graphics/m;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    const/16 v0, -0x9

    .line 16
    invoke-virtual {p0, v0}, Landroidx/core/view/o3;->g(I)Landroidx/core/graphics/m;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, v1}, Landroidx/core/graphics/m;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-virtual {p0}, Landroidx/core/view/o3;->e()Landroidx/core/view/z;

    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    return v0

    .line 35
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 36
    return v0
.end method

.method public v()Z
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->j()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/core/graphics/m;->e:Landroidx/core/graphics/m;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/core/graphics/m;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    xor-int/lit8 v0, v0, 0x1

    .line 15
    return v0
.end method

.method public w()Z
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/o3$n;->l()Landroidx/core/graphics/m;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/core/graphics/m;->e:Landroidx/core/graphics/m;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/core/graphics/m;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    xor-int/lit8 v0, v0, 0x1

    .line 15
    return v0
.end method

.method public x(IIII)Landroidx/core/view/o3;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3;->a:Landroidx/core/view/o3$n;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/core/view/o3$n;->n(IIII)Landroidx/core/view/o3;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public y(Landroidx/core/graphics/m;)Landroidx/core/view/o3;
    .locals 3

    .prologue
    .line 1
    iget v0, p1, Landroidx/core/graphics/m;->a:I

    .line 3
    iget v1, p1, Landroidx/core/graphics/m;->b:I

    .line 5
    iget v2, p1, Landroidx/core/graphics/m;->c:I

    .line 7
    iget p1, p1, Landroidx/core/graphics/m;->d:I

    .line 9
    invoke-virtual {p0, v0, v1, v2, p1}, Landroidx/core/view/o3;->x(IIII)Landroidx/core/view/o3;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
