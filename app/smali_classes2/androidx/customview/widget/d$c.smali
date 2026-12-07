.class Landroidx/customview/widget/d$c;
.super Ljava/lang/Object;
.source "ViewDragHelper.java"

# interfaces
.implements Landroid/view/animation/Interpolator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/customview/widget/d;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroidx/customview/widget/d$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/customview/widget/d;


# direct methods
.method constructor <init>(Landroidx/customview/widget/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/customview/widget/d$c;->a:Landroidx/customview/widget/d;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public getInterpolation(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/customview/widget/d$c;->a:Landroidx/customview/widget/d;

    .line 3
    invoke-static {v0}, Landroidx/customview/widget/d;->b(Landroidx/customview/widget/d;)Landroid/view/animation/Interpolator;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 10
    move-result p1

    .line 11
    return p1
.end method
