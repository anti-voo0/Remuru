.class public final synthetic Landroidx/compose/foundation/layout/e0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/t2;

.field public final synthetic b:Landroidx/compose/ui/layout/e1;

.field public final synthetic c:Landroidx/compose/ui/layout/h1;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Landroidx/compose/foundation/layout/g0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/layout/h1;IILandroidx/compose/foundation/layout/g0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/e0;->a:Landroidx/compose/ui/layout/t2;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/e0;->b:Landroidx/compose/ui/layout/e1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/layout/e0;->c:Landroidx/compose/ui/layout/h1;

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/e0;->d:I

    .line 12
    iput p5, p0, Landroidx/compose/foundation/layout/e0;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/layout/e0;->f:Landroidx/compose/foundation/layout/g0;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/e0;->a:Landroidx/compose/ui/layout/t2;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/e0;->b:Landroidx/compose/ui/layout/e1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/layout/e0;->c:Landroidx/compose/ui/layout/h1;

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/e0;->d:I

    .line 9
    iget v4, p0, Landroidx/compose/foundation/layout/e0;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/layout/e0;->f:Landroidx/compose/foundation/layout/g0;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/t2$a;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/layout/g0;->g(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/layout/h1;IILandroidx/compose/foundation/layout/g0;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
