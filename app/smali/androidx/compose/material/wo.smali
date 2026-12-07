.class public final synthetic Landroidx/compose/material/wo;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/wo;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material/wo;->b:Landroidx/compose/runtime/e5;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/wo;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material/wo;->b:Landroidx/compose/runtime/e5;

    .line 5
    check-cast p1, Lo0/n;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material/yo$a;->e(FLandroidx/compose/runtime/e5;Lo0/n;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
