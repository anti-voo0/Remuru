.class public final synthetic Landroidx/compose/material/zi;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/ranges/ClosedFloatingPointRange;IFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/zi;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 6
    iput p2, p0, Landroidx/compose/material/zi;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/material/zi;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/material/zi;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/zi;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/zi;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    iget v1, p0, Landroidx/compose/material/zi;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/material/zi;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/zi;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/zi;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 16
    move-result v5

    .line 17
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/oj;->m(Lkotlin/ranges/ClosedFloatingPointRange;IFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;F)Z

    .line 20
    move-result p1

    .line 21
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
