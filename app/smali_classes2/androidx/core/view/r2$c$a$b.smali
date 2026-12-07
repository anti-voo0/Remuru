.class Landroidx/core/view/r2$c$a$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "WindowInsetsAnimationCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/view/r2$c$a;->onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/core/view/r2;

.field final synthetic b:Landroid/view/View;

.field final synthetic c:Landroidx/core/view/r2$c$a;


# direct methods
.method constructor <init>(Landroidx/core/view/r2$c$a;Landroidx/core/view/r2;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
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
    iput-object p1, p0, Landroidx/core/view/r2$c$a$b;->c:Landroidx/core/view/r2$c$a;

    .line 3
    iput-object p2, p0, Landroidx/core/view/r2$c$a$b;->a:Landroidx/core/view/r2;

    .line 5
    iput-object p3, p0, Landroidx/core/view/r2$c$a$b;->b:Landroid/view/View;

    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/view/r2$c$a$b;->a:Landroidx/core/view/r2;

    .line 3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    invoke-virtual {p1, v0}, Landroidx/core/view/r2;->i(F)V

    .line 8
    iget-object p1, p0, Landroidx/core/view/r2$c$a$b;->b:Landroid/view/View;

    .line 10
    iget-object v0, p0, Landroidx/core/view/r2$c$a$b;->a:Landroidx/core/view/r2;

    .line 12
    invoke-static {p1, v0}, Landroidx/core/view/r2$c;->m(Landroid/view/View;Landroidx/core/view/r2;)V

    .line 15
    return-void
.end method
