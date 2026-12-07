.class public final synthetic Landroidx/compose/material/m1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method public synthetic constructor <init>(FFFLkotlin/jvm/internal/Ref$FloatRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/m1;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material/m1;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/material/m1;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/material/m1;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/m1;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/material/m1;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/material/m1;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/m1;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    check-cast p1, Landroidx/compose/material/e8;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/material/e2;->g(FFFLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/material/e8;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
