.class public final synthetic Landroidx/activity/p1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Landroid/view/ViewTreeObserver$OnScrollChangedListener;

.field public final synthetic c:Landroid/view/View$OnLayoutChangeListener;

.field public final synthetic d:Landroidx/activity/m1$b$a;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/view/ViewTreeObserver$OnScrollChangedListener;Landroid/view/View$OnLayoutChangeListener;Landroidx/activity/m1$b$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/p1;->a:Landroid/view/View;

    .line 6
    iput-object p2, p0, Landroidx/activity/p1;->b:Landroid/view/ViewTreeObserver$OnScrollChangedListener;

    .line 8
    iput-object p3, p0, Landroidx/activity/p1;->c:Landroid/view/View$OnLayoutChangeListener;

    .line 10
    iput-object p4, p0, Landroidx/activity/p1;->d:Landroidx/activity/m1$b$a;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/p1;->a:Landroid/view/View;

    .line 3
    iget-object v1, p0, Landroidx/activity/p1;->b:Landroid/view/ViewTreeObserver$OnScrollChangedListener;

    .line 5
    iget-object v2, p0, Landroidx/activity/p1;->c:Landroid/view/View$OnLayoutChangeListener;

    .line 7
    iget-object v3, p0, Landroidx/activity/p1;->d:Landroidx/activity/m1$b$a;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/activity/m1$b;->l(Landroid/view/View;Landroid/view/ViewTreeObserver$OnScrollChangedListener;Landroid/view/View$OnLayoutChangeListener;Landroidx/activity/m1$b$a;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
