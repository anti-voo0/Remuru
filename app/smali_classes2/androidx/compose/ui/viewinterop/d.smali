.class public final synthetic Landroidx/compose/ui/viewinterop/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/Fragment;

.field public final synthetic b:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/d;->a:Landroidx/fragment/app/Fragment;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/d;->b:Lkotlin/jvm/functions/Function3;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/d;->a:Landroidx/fragment/app/Fragment;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/d;->b:Lkotlin/jvm/functions/Function3;

    .line 5
    check-cast p1, Landroid/content/Context;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/viewinterop/k;->f(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function3;Landroid/content/Context;)Landroid/view/View;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
