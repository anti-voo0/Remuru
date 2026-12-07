.class public final synthetic Landroidx/compose/material/yi;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/yi;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput p2, p0, Landroidx/compose/material/yi;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/yi;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget v1, p0, Landroidx/compose/material/yi;->b:F

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p1

    .line 11
    invoke-static {v0, v1, p1}, Landroidx/compose/material/oj;->v(Landroidx/compose/runtime/d9;FF)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
