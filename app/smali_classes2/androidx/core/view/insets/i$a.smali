.class Landroidx/core/view/insets/i$a;
.super Landroid/view/View;
.source "SystemBarStateMonitor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/view/insets/i;-><init>(Landroid/view/ViewGroup;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/view/ViewGroup;

.field final synthetic b:Landroidx/core/view/insets/i;


# direct methods
.method constructor <init>(Landroidx/core/view/insets/i;Landroid/content/Context;Landroid/view/ViewGroup;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/view/insets/i$a;->b:Landroidx/core/view/insets/i;

    .line 3
    iput-object p3, p0, Landroidx/core/view/insets/i$a;->a:Landroid/view/ViewGroup;

    .line 5
    invoke-direct {p0, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 8
    return-void
.end method


# virtual methods
.method protected onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/view/insets/i$a;->a:Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object p1

    .line 7
    instance-of v0, p1, Landroid/graphics/drawable/ColorDrawable;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p1, Landroid/graphics/drawable/ColorDrawable;

    .line 13
    invoke-virtual {p1}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    iget-object v0, p0, Landroidx/core/view/insets/i$a;->b:Landroidx/core/view/insets/i;

    .line 21
    invoke-static {v0}, Landroidx/core/view/insets/i;->c(Landroidx/core/view/insets/i;)I

    .line 24
    move-result v0

    .line 25
    if-eq v0, p1, :cond_1

    .line 27
    iget-object v0, p0, Landroidx/core/view/insets/i$a;->b:Landroidx/core/view/insets/i;

    .line 29
    invoke-static {v0, p1}, Landroidx/core/view/insets/i;->d(Landroidx/core/view/insets/i;I)I

    .line 32
    iget-object v0, p0, Landroidx/core/view/insets/i$a;->b:Landroidx/core/view/insets/i;

    .line 34
    invoke-static {v0}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 41
    move-result v0

    .line 42
    add-int/lit8 v0, v0, -0x1

    .line 44
    :goto_1
    if-ltz v0, :cond_1

    .line 46
    iget-object v1, p0, Landroidx/core/view/insets/i$a;->b:Landroidx/core/view/insets/i;

    .line 48
    invoke-static {v1}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Landroidx/core/view/insets/i$c;

    .line 58
    invoke-interface {v1, p1}, Landroidx/core/view/insets/i$c;->e(I)V

    .line 61
    add-int/lit8 v0, v0, -0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    return-void
.end method
