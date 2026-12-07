.class Landroidx/core/view/o3$e;
.super Landroidx/core/view/o3$d;
.source "WindowInsetsCompat.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1e
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/o3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/core/view/o3$d;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/core/view/o3;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/core/view/o3$d;-><init>(Landroidx/core/view/o3;)V

    return-void
.end method


# virtual methods
.method d(ILandroidx/core/graphics/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$d;->c:Landroid/view/WindowInsets$Builder;

    .line 3
    invoke-static {p1}, Landroidx/core/view/o3$q;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p2}, Landroidx/core/graphics/m;->h()Landroid/graphics/Insets;

    .line 10
    move-result-object p2

    .line 11
    invoke-static {v0, p1, p2}, Landroidx/core/view/w3;->a(Landroid/view/WindowInsets$Builder;ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 14
    return-void
.end method

.method e(ILandroidx/core/graphics/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$d;->c:Landroid/view/WindowInsets$Builder;

    .line 3
    invoke-static {p1}, Landroidx/core/view/o3$q;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p2}, Landroidx/core/graphics/m;->h()Landroid/graphics/Insets;

    .line 10
    move-result-object p2

    .line 11
    invoke-static {v0, p1, p2}, Landroidx/core/view/y3;->a(Landroid/view/WindowInsets$Builder;ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 14
    return-void
.end method

.method k(IZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$d;->c:Landroid/view/WindowInsets$Builder;

    .line 3
    invoke-static {p1}, Landroidx/core/view/o3$q;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/core/view/x3;->a(Landroid/view/WindowInsets$Builder;IZ)Landroid/view/WindowInsets$Builder;

    .line 10
    return-void
.end method
