.class public final Landroidx/core/view/r4;
.super Ljava/lang/Object;
.source "WindowInsetsControllerCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/r4$f;,
        Landroidx/core/view/r4$g;,
        Landroidx/core/view/r4$d;,
        Landroidx/core/view/r4$c;,
        Landroidx/core/view/r4$b;,
        Landroidx/core/view/r4$a;,
        Landroidx/core/view/r4$h;,
        Landroidx/core/view/r4$e;
    }
.end annotation


# static fields
.field public static final b:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final c:I = 0x1

.field public static final d:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final e:I = 0x2


# instance fields
.field private final a:Landroidx/core/view/r4$g;


# direct methods
.method public constructor <init>(Landroid/view/Window;Landroid/view/View;)V
    .locals 2

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, Landroidx/core/view/m1;

    invoke-direct {v0, p2}, Landroidx/core/view/m1;-><init>(Landroid/view/View;)V

    .line 9
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt p2, v1, :cond_0

    .line 10
    new-instance p2, Landroidx/core/view/r4$f;

    .line 11
    invoke-direct {p2, p1, p0, v0}, Landroidx/core/view/r4$d;-><init>(Landroid/view/Window;Landroidx/core/view/r4;Landroidx/core/view/m1;)V

    .line 12
    iput-object p2, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    return-void

    :cond_0
    const/16 v1, 0x1e

    if-lt p2, v1, :cond_1

    .line 13
    new-instance p2, Landroidx/core/view/r4$d;

    invoke-direct {p2, p1, p0, v0}, Landroidx/core/view/r4$d;-><init>(Landroid/view/Window;Landroidx/core/view/r4;Landroidx/core/view/m1;)V

    iput-object p2, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    return-void

    .line 14
    :cond_1
    new-instance p2, Landroidx/core/view/r4$c;

    .line 15
    invoke-direct {p2, p1, v0}, Landroidx/core/view/r4$a;-><init>(Landroid/view/Window;Landroidx/core/view/m1;)V

    .line 16
    iput-object p2, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    return-void
.end method

.method private constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x1e
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Landroidx/core/view/r4$f;

    new-instance v1, Landroidx/core/view/m1;

    invoke-direct {v1, p1}, Landroidx/core/view/m1;-><init>(Landroid/view/WindowInsetsController;)V

    .line 4
    invoke-direct {v0, p1, p0, v1}, Landroidx/core/view/r4$d;-><init>(Landroid/view/WindowInsetsController;Landroidx/core/view/r4;Landroidx/core/view/m1;)V

    .line 5
    iput-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    return-void

    .line 6
    :cond_0
    new-instance v0, Landroidx/core/view/r4$d;

    new-instance v1, Landroidx/core/view/m1;

    invoke-direct {v1, p1}, Landroidx/core/view/m1;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, p0, v1}, Landroidx/core/view/r4$d;-><init>(Landroid/view/WindowInsetsController;Landroidx/core/view/r4;Landroidx/core/view/m1;)V

    iput-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    return-void
.end method

.method public static l(Landroid/view/WindowInsetsController;)Landroidx/core/view/r4;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1e
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/r4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/view/r4;-><init>(Landroid/view/WindowInsetsController;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/core/view/r4$h;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/r4$g;->a(Landroidx/core/view/r4$h;)V

    .line 6
    return-void
.end method

.method public b(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroidx/core/view/h3;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    move v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    invoke-virtual/range {v0 .. v6}, Landroidx/core/view/r4$g;->b(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroidx/core/view/h3;)V

    .line 11
    return-void
.end method

.method public c()I
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/r4$g;->c()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/r4$g;->d(I)V

    .line 6
    return-void
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/r4$g;->e()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0}, Landroidx/core/view/r4$g;->f()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g(Landroidx/core/view/r4$h;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/r4$g;->g(Landroidx/core/view/r4$h;)V

    .line 6
    return-void
.end method

.method public h(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/r4$g;->h(Z)V

    .line 6
    return-void
.end method

.method public i(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/r4$g;->i(Z)V

    .line 6
    return-void
.end method

.method public j(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/r4$g;->j(I)V

    .line 6
    return-void
.end method

.method public k(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4;->a:Landroidx/core/view/r4$g;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/core/view/r4$g;->k(I)V

    .line 6
    return-void
.end method
