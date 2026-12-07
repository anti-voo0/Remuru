.class public final synthetic Landroidx/compose/runtime/l1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/m1;

.field public final synthetic b:Landroidx/compose/runtime/internal/m0;

.field public final synthetic c:Landroidx/collection/m2;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/m1;Landroidx/compose/runtime/internal/m0;Landroidx/collection/m2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/l1;->a:Landroidx/compose/runtime/m1;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/l1;->b:Landroidx/compose/runtime/internal/m0;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/l1;->c:Landroidx/collection/m2;

    .line 10
    iput p4, p0, Landroidx/compose/runtime/l1;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/l1;->a:Landroidx/compose/runtime/m1;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/l1;->b:Landroidx/compose/runtime/internal/m0;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/l1;->c:Landroidx/collection/m2;

    .line 7
    iget v3, p0, Landroidx/compose/runtime/l1;->d:I

    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/runtime/m1;->Z(Landroidx/compose/runtime/m1;Landroidx/compose/runtime/internal/m0;Landroidx/collection/m2;ILjava/lang/Object;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
