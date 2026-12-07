.class public final synthetic Landroidx/compose/foundation/layout/lb;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/foundation/layout/kb;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic e:Landroid/view/WindowInsetsAnimationController;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/layout/lb;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/lb;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/layout/lb;->c:Landroidx/compose/foundation/layout/kb;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/layout/lb;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/layout/lb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/layout/lb;->f:Z

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/lb;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/lb;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/layout/lb;->c:Landroidx/compose/foundation/layout/kb;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/layout/lb;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/layout/lb;->e:Landroid/view/WindowInsetsAnimationController;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/layout/lb;->f:Z

    .line 13
    check-cast p1, Ljava/lang/Float;

    .line 15
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 18
    move-result v6

    .line 19
    check-cast p2, Ljava/lang/Float;

    .line 21
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 24
    move-result v7

    .line 25
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/layout/kb$d$a;->j(IILandroidx/compose/foundation/layout/kb;Lkotlin/jvm/internal/Ref$FloatRef;Landroid/view/WindowInsetsAnimationController;ZFF)Lkotlin/Unit;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method
