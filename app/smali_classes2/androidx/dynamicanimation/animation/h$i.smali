.class Landroidx/dynamicanimation/animation/h$i;
.super Landroidx/dynamicanimation/animation/h$s;
.source "DynamicAnimation.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/dynamicanimation/animation/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)F
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroid/view/View;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/dynamicanimation/animation/h$i;->d(Landroid/view/View;)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;F)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroid/view/View;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/dynamicanimation/animation/h$i;->e(Landroid/view/View;F)V

    .line 6
    return-void
.end method

.method public d(Landroid/view/View;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/core/view/y1;->F0(Landroid/view/View;)F

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public e(Landroid/view/View;F)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/core/view/y1;->H2(Landroid/view/View;F)V

    .line 4
    return-void
.end method
