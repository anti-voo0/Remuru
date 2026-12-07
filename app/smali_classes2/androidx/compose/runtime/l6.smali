.class public final synthetic Landroidx/compose/runtime/l6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/m6;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/collection/m2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/m6;ILandroidx/collection/m2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/l6;->a:Landroidx/compose/runtime/m6;

    .line 6
    iput p2, p0, Landroidx/compose/runtime/l6;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/l6;->c:Landroidx/collection/m2;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/l6;->a:Landroidx/compose/runtime/m6;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/l6;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/l6;->c:Landroidx/collection/m2;

    .line 7
    check-cast p1, Landroidx/compose/runtime/l0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/runtime/m6;->c(Landroidx/compose/runtime/m6;ILandroidx/collection/m2;Landroidx/compose/runtime/l0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
