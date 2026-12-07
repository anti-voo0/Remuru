.class Landroidx/core/view/o3$m;
.super Landroidx/core/view/o3$l;
.source "WindowInsetsCompat.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x22
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/o3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "m"
.end annotation


# static fields
.field static final t:Landroidx/core/view/o3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/view/h4;->a()Landroid/view/WindowInsets;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/core/view/o3;->L(Landroid/view/WindowInsets;)Landroidx/core/view/o3;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/core/view/o3$m;->t:Landroidx/core/view/o3;

    .line 11
    return-void
.end method

.method constructor <init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/core/view/o3$l;-><init>(Landroidx/core/view/o3;Landroid/view/WindowInsets;)V

    return-void
.end method

.method constructor <init>(Landroidx/core/view/o3;Landroidx/core/view/o3$m;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/core/view/o3$l;-><init>(Landroidx/core/view/o3;Landroidx/core/view/o3$l;)V

    return-void
.end method


# virtual methods
.method public g(I)Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 3
    invoke-static {p1}, Landroidx/core/view/o3$r;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, Landroidx/core/view/g4;->a(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroidx/core/graphics/m;->g(Landroid/graphics/Insets;)Landroidx/core/graphics/m;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public h(I)Landroidx/core/graphics/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 3
    invoke-static {p1}, Landroidx/core/view/o3$r;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, Landroidx/core/view/f4;->a(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroidx/core/graphics/m;->g(Landroid/graphics/Insets;)Landroidx/core/graphics/m;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public q(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$h;->c:Landroid/view/WindowInsets;

    .line 3
    invoke-static {p1}, Landroidx/core/view/o3$r;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, Landroidx/core/view/i4;->a(Landroid/view/WindowInsets;I)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method
