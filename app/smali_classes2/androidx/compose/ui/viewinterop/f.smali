.class public final synthetic Landroidx/compose/ui/viewinterop/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;

.field public final synthetic b:Landroidx/fragment/app/Fragment;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/f;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/f;->b:Landroidx/fragment/app/Fragment;

    .line 8
    iput-object p3, p0, Landroidx/compose/ui/viewinterop/f;->c:Landroid/content/Context;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/f;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/f;->b:Landroidx/fragment/app/Fragment;

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/viewinterop/f;->c:Landroid/content/Context;

    .line 7
    check-cast p1, Landroid/view/View;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/ui/viewinterop/k;->b(Lkotlin/jvm/functions/Function1;Landroidx/fragment/app/Fragment;Landroid/content/Context;Landroid/view/View;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
