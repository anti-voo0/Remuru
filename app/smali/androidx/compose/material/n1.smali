.class public final synthetic Landroidx/compose/material/n1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/material/l2;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/material/l2;Lkotlin/jvm/internal/Ref$FloatRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/n1;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material/n1;->b:Landroidx/compose/material/l2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/n1;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/n1;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material/n1;->b:Landroidx/compose/material/l2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/n1;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 9
    check-cast p2, Landroidx/compose/ui/unit/c;

    .line 11
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/material/e2;->e(FLandroidx/compose/material/l2;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
