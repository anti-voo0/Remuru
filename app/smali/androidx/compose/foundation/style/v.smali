.class public final synthetic Landroidx/compose/foundation/style/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/style/z;

.field public final synthetic b:J

.field public final synthetic c:Landroidx/compose/ui/layout/t2;

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/style/z;JLandroidx/compose/ui/layout/t2;FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/style/v;->a:Landroidx/compose/foundation/style/z;

    .line 6
    iput-wide p2, p0, Landroidx/compose/foundation/style/v;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/foundation/style/v;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    iput p5, p0, Landroidx/compose/foundation/style/v;->d:F

    .line 12
    iput p6, p0, Landroidx/compose/foundation/style/v;->e:F

    .line 14
    iput p7, p0, Landroidx/compose/foundation/style/v;->f:F

    .line 16
    iput p8, p0, Landroidx/compose/foundation/style/v;->g:F

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/v;->a:Landroidx/compose/foundation/style/z;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/style/v;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/style/v;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    iget v4, p0, Landroidx/compose/foundation/style/v;->d:F

    .line 9
    iget v5, p0, Landroidx/compose/foundation/style/v;->e:F

    .line 11
    iget v6, p0, Landroidx/compose/foundation/style/v;->f:F

    .line 13
    iget v7, p0, Landroidx/compose/foundation/style/v;->g:F

    .line 15
    move-object v8, p1

    .line 16
    check-cast v8, Landroidx/compose/ui/layout/t2$a;

    .line 18
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/style/z;->vc(Landroidx/compose/foundation/style/z;JLandroidx/compose/ui/layout/t2;FFFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
