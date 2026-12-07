.class public final synthetic Landroidx/compose/material/e9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(FFZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/e9;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material/e9;->b:F

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/e9;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/e9;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/material/e9;->b:F

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material/e9;->c:Z

    .line 7
    check-cast p1, Landroidx/compose/material/e8;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material/o9;->w(FFZLandroidx/compose/material/e8;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
