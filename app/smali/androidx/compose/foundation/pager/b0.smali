.class public final synthetic Landroidx/compose/foundation/pager/b0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/foundation/pager/o1;

.field public final synthetic c:Lkotlinx/coroutines/r0;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/pager/b0;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/pager/b0;->b:Landroidx/compose/foundation/pager/o1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/pager/b0;->c:Lkotlinx/coroutines/r0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/pager/b0;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/pager/b0;->b:Landroidx/compose/foundation/pager/o1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/pager/b0;->c:Lkotlinx/coroutines/r0;

    .line 7
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/pager/k0;->h(ZLandroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
