.class public final synthetic Landroidx/navigation/fragment/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigation/fragment/q;

.field public final synthetic b:Landroidx/fragment/app/Fragment;

.field public final synthetic c:Landroidx/navigation/p0;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/fragment/q;Landroidx/fragment/app/Fragment;Landroidx/navigation/p0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/k;->a:Landroidx/navigation/fragment/q;

    .line 6
    iput-object p2, p0, Landroidx/navigation/fragment/k;->b:Landroidx/fragment/app/Fragment;

    .line 8
    iput-object p3, p0, Landroidx/navigation/fragment/k;->c:Landroidx/navigation/p0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/fragment/k;->a:Landroidx/navigation/fragment/q;

    .line 3
    iget-object v1, p0, Landroidx/navigation/fragment/k;->b:Landroidx/fragment/app/Fragment;

    .line 5
    iget-object v2, p0, Landroidx/navigation/fragment/k;->c:Landroidx/navigation/p0;

    .line 7
    check-cast p1, Landroidx/lifecycle/o0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/navigation/fragment/q;->s(Landroidx/navigation/fragment/q;Landroidx/fragment/app/Fragment;Landroidx/navigation/p0;Landroidx/lifecycle/o0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
