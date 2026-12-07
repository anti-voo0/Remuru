.class public final synthetic Landroidx/lifecycle/compose/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/o0;

.field public final synthetic b:Landroidx/lifecycle/d0$b;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/lifecycle/compose/a;->a:Landroidx/lifecycle/o0;

    .line 6
    iput-object p2, p0, Landroidx/lifecycle/compose/a;->b:Landroidx/lifecycle/d0$b;

    .line 8
    iput-object p3, p0, Landroidx/lifecycle/compose/a;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/compose/a;->a:Landroidx/lifecycle/o0;

    .line 3
    iget-object v1, p0, Landroidx/lifecycle/compose/a;->b:Landroidx/lifecycle/d0$b;

    .line 5
    iget-object v2, p0, Landroidx/lifecycle/compose/a;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/lifecycle/compose/b;->a(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
