.class public final synthetic Landroidx/compose/ui/adaptive/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/adaptive/b;

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/adaptive/b;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/adaptive/a;->a:Landroidx/compose/ui/adaptive/b;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/adaptive/a;->b:Landroid/view/View;

    .line 8
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/adaptive/a;->a:Landroidx/compose/ui/adaptive/b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/adaptive/a;->b:Landroid/view/View;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$c;->d(Landroidx/compose/ui/adaptive/b;Landroid/view/View;)V

    .line 8
    return-void
.end method
