.class public final synthetic Landroidx/core/view/insets/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Landroidx/core/view/insets/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/core/view/insets/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/view/insets/c;->a:Landroidx/core/view/insets/e;

    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/c;->a:Landroidx/core/view/insets/e;

    .line 3
    invoke-static {v0, p1}, Landroidx/core/view/insets/e;->b(Landroidx/core/view/insets/e;Landroid/animation/ValueAnimator;)V

    .line 6
    return-void
.end method
