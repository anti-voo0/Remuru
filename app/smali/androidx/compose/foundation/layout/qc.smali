.class public final synthetic Landroidx/compose/foundation/layout/qc;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/rc;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/ui/layout/t2;

.field public final synthetic d:I

.field public final synthetic e:Landroidx/compose/ui/layout/h1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/rc;ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/h1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/qc;->a:Landroidx/compose/foundation/layout/rc;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/qc;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/layout/qc;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/qc;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/layout/qc;->e:Landroidx/compose/ui/layout/h1;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/qc;->a:Landroidx/compose/foundation/layout/rc;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/qc;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/layout/qc;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/qc;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/layout/qc;->e:Landroidx/compose/ui/layout/h1;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/layout/t2$a;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/layout/rc;->gc(Landroidx/compose/foundation/layout/rc;ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
