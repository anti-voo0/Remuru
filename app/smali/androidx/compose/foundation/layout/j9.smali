.class public final synthetic Landroidx/compose/foundation/layout/j9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/x2;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroidx/compose/ui/layout/t2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/x2;IILandroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/j9;->a:Landroidx/compose/ui/layout/x2;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/j9;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/foundation/layout/j9;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/layout/j9;->d:Landroidx/compose/ui/layout/t2;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/j9;->a:Landroidx/compose/ui/layout/x2;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/j9;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/j9;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/layout/j9;->d:Landroidx/compose/ui/layout/t2;

    .line 9
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/layout/p9;->f(Landroidx/compose/ui/layout/x2;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
