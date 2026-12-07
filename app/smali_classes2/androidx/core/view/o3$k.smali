.class Landroidx/core/view/o3$k;
.super Landroidx/core/view/o3$j;
.source "WindowInsetsCompat.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1d
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/o3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "k"
.end annotation


# instance fields
.field private p:Landroidx/core/graphics/m;

.field private q:Landroidx/core/graphics/m;

.field private r:Landroidx/core/graphics/m;


# direct methods
.method constructor <init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/core/view/o3$j;-><init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/core/view/o3$k;->p:Landroidx/core/graphics/m;

    .line 3
    iput-object p1, p0, Landroidx/core/view/o3$k;->q:Landroidx/core/graphics/m;

    .line 4
    iput-object p1, p0, Landroidx/core/view/o3$k;->r:Landroidx/core/graphics/m;

    return-void
.end method

.method constructor <init>(Landroidx/core/view/o3;Landroidx/core/view/o3$k;)V
    .locals 0

    .prologue
    .line 5
    invoke-direct {p0, p1, p2}, Landroidx/core/view/o3$j;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$j;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Landroidx/core/view/o3$k;->p:Landroidx/core/graphics/m;

    .line 7
    iput-object p1, p0, Landroidx/core/view/o3$k;->q:Landroidx/core/graphics/m;

    .line 8
    iput-object p1, p0, Landroidx/core/view/o3$k;->r:Landroidx/core/graphics/m;

    return-void
.end method


# virtual methods
.method i()Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$k;->q:Landroidx/core/graphics/m;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 7
    invoke-static {v0}, Landroidx/core/view/d4;->a(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroidx/core/graphics/m;->g(Landroid/graphics/Insets;)Landroidx/core/graphics/m;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/core/view/o3$k;->q:Landroidx/core/graphics/m;

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/core/view/o3$k;->q:Landroidx/core/graphics/m;

    .line 19
    return-object v0
.end method

.method k()Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$k;->p:Landroidx/core/graphics/m;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 7
    invoke-static {v0}, Landroidx/core/view/e4;->a(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroidx/core/graphics/m;->g(Landroid/graphics/Insets;)Landroidx/core/graphics/m;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/core/view/o3$k;->p:Landroidx/core/graphics/m;

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/core/view/o3$k;->p:Landroidx/core/graphics/m;

    .line 19
    return-object v0
.end method

.method m()Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$k;->r:Landroidx/core/graphics/m;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 7
    invoke-static {v0}, Landroidx/core/view/b4;->a(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroidx/core/graphics/m;->g(Landroid/graphics/Insets;)Landroidx/core/graphics/m;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/core/view/o3$k;->r:Landroidx/core/graphics/m;

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/core/view/o3$k;->r:Landroidx/core/graphics/m;

    .line 19
    return-object v0
.end method

.method n(IIII)Landroidx/core/view/o3;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/core/view/c4;->a(Landroid/view/WindowInsets;IIII)Landroid/view/WindowInsets;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroidx/core/view/o3;->L(Landroid/view/WindowInsets;)Landroidx/core/view/o3;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public u(Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
