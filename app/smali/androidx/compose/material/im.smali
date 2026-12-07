.class public final synthetic Landroidx/compose/material/im;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/im;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material/im;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/im;->b:F

    .line 3
    check-cast p1, Landroidx/compose/material/e8;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1, v0, p1}, Landroidx/compose/material/rm;->h(FFLandroidx/compose/material/e8;)Lkotlin/Unit;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
