.class public final synthetic Landroidx/compose/foundation/t3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/graphics/painter/e;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/ui/e;

.field public final synthetic e:Landroidx/compose/ui/layout/n;

.field public final synthetic f:F

.field public final synthetic g:Landroidx/compose/ui/graphics/i2;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/t3;->a:Landroidx/compose/ui/graphics/painter/e;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/t3;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/t3;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/t3;->d:Landroidx/compose/ui/e;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/t3;->e:Landroidx/compose/ui/layout/n;

    .line 14
    iput p6, p0, Landroidx/compose/foundation/t3;->f:F

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/t3;->g:Landroidx/compose/ui/graphics/i2;

    .line 18
    iput p8, p0, Landroidx/compose/foundation/t3;->h:I

    .line 20
    iput p9, p0, Landroidx/compose/foundation/t3;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/t3;->a:Landroidx/compose/ui/graphics/painter/e;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/t3;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/t3;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/t3;->d:Landroidx/compose/ui/e;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/t3;->e:Landroidx/compose/ui/layout/n;

    .line 11
    iget v5, p0, Landroidx/compose/foundation/t3;->f:F

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/t3;->g:Landroidx/compose/ui/graphics/i2;

    .line 15
    iget v7, p0, Landroidx/compose/foundation/t3;->h:I

    .line 17
    iget v8, p0, Landroidx/compose/foundation/t3;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/v3;->a(Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
