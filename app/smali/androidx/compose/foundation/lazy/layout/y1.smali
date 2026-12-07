.class public final synthetic Landroidx/compose/foundation/lazy/layout/y1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/x1;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic e:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic f:Z

.field public final synthetic g:F

.field public final synthetic h:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Lkotlin/jvm/internal/Ref$ObjectRef;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/x1;IFLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$BooleanRef;ZFLkotlin/jvm/internal/Ref$IntRef;IILkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/y1;->a:Landroidx/compose/foundation/lazy/layout/x1;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/y1;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/foundation/lazy/layout/y1;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/y1;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/lazy/layout/y1;->e:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/lazy/layout/y1;->f:Z

    .line 16
    iput p7, p0, Landroidx/compose/foundation/lazy/layout/y1;->g:F

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/lazy/layout/y1;->h:Lkotlin/jvm/internal/Ref$IntRef;

    .line 20
    iput p9, p0, Landroidx/compose/foundation/lazy/layout/y1;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/foundation/lazy/layout/y1;->j:I

    .line 24
    iput-object p11, p0, Landroidx/compose/foundation/lazy/layout/y1;->k:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/y1;->a:Landroidx/compose/foundation/lazy/layout/x1;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/y1;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/lazy/layout/y1;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/y1;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/lazy/layout/y1;->e:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/lazy/layout/y1;->f:Z

    .line 13
    iget v6, p0, Landroidx/compose/foundation/lazy/layout/y1;->g:F

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/lazy/layout/y1;->h:Lkotlin/jvm/internal/Ref$IntRef;

    .line 17
    iget v8, p0, Landroidx/compose/foundation/lazy/layout/y1;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/foundation/lazy/layout/y1;->j:I

    .line 21
    iget-object v10, p0, Landroidx/compose/foundation/lazy/layout/y1;->k:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 23
    move-object v11, p1

    .line 24
    check-cast v11, Landroidx/compose/animation/core/m;

    .line 26
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/lazy/layout/a2;->a(Landroidx/compose/foundation/lazy/layout/x1;IFLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$BooleanRef;ZFLkotlin/jvm/internal/Ref$IntRef;IILkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
