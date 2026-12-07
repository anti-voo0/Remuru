.class public final synthetic Landroidx/compose/foundation/layout/r8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/s8;

.field public final synthetic b:Landroidx/compose/ui/layout/e1;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/s8;Landroidx/compose/ui/layout/e1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/r8;->a:Landroidx/compose/foundation/layout/s8;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/r8;->b:Landroidx/compose/ui/layout/e1;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/layout/r8;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/r8;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/r8;->a:Landroidx/compose/foundation/layout/s8;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/r8;->b:Landroidx/compose/ui/layout/e1;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/r8;->c:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/r8;->d:I

    .line 9
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/layout/s8;->qc(Landroidx/compose/foundation/layout/s8;Landroidx/compose/ui/layout/e1;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
