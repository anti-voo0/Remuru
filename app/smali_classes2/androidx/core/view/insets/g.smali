.class public final synthetic Landroidx/core/view/insets/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/view/d1;


# instance fields
.field public final synthetic a:Landroidx/core/view/insets/i;


# direct methods
.method public synthetic constructor <init>(Landroidx/core/view/insets/i;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/view/insets/g;->a:Landroidx/core/view/insets/i;

    .line 6
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/insets/g;->a:Landroidx/core/view/insets/i;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/core/view/insets/i;->b(Landroidx/core/view/insets/i;Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;

    .line 6
    return-object p2
.end method
