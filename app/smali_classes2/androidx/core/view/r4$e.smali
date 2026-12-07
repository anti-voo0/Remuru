.class Landroidx/core/view/r4$e;
.super Landroidx/core/view/r4$d;
.source "WindowInsetsControllerCompat.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/r4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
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
.method c()I
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 3
    invoke-static {v0}, Landroidx/core/view/w4;->a(Landroid/view/WindowInsetsController;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method j(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r4$d;->c:Landroid/view/WindowInsetsController;

    .line 3
    invoke-static {v0, p1}, Landroidx/core/view/u4;->a(Landroid/view/WindowInsetsController;I)V

    .line 6
    return-void
.end method
