.class Landroidx/core/view/r4$f;
.super Landroidx/core/view/r4$e;
.source "WindowInsetsControllerCompat.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x23
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/r4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "f"
.end annotation


# direct methods
.method constructor <init>(Landroid/view/Window;Landroidx/core/view/r4;Landroidx/core/view/m1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/core/view/r4$d;-><init>(Landroid/view/Window;Landroidx/core/view/r4;Landroidx/core/view/m1;)V

    return-void
.end method

.method constructor <init>(Landroid/view/WindowInsetsController;Landroidx/core/view/r4;Landroidx/core/view/m1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroidx/core/view/r4$d;-><init>(Landroid/view/WindowInsetsController;Landroidx/core/view/r4;Landroidx/core/view/m1;)V

    return-void
.end method


# virtual methods
.method public e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 3
    invoke-static {v0}, Landroidx/core/view/s4;->a(Landroid/view/WindowInsetsController;)I

    .line 6
    move-result v0

    .line 7
    and-int/lit8 v0, v0, 0x10

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 3
    invoke-static {v0}, Landroidx/core/view/s4;->a(Landroid/view/WindowInsetsController;)I

    .line 6
    move-result v0

    .line 7
    and-int/lit8 v0, v0, 0x8

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method
