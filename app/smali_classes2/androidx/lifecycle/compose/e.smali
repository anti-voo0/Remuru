.class public final synthetic Landroidx/lifecycle/compose/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/o0;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/lifecycle/compose/e;->a:Landroidx/lifecycle/o0;

    .line 6
    iput-object p2, p0, Landroidx/lifecycle/compose/e;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput p3, p0, Landroidx/lifecycle/compose/e;->c:I

    .line 10
    iput p4, p0, Landroidx/lifecycle/compose/e;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/compose/e;->a:Landroidx/lifecycle/o0;

    .line 3
    iget-object v1, p0, Landroidx/lifecycle/compose/e;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget v2, p0, Landroidx/lifecycle/compose/e;->c:I

    .line 7
    iget v3, p0, Landroidx/lifecycle/compose/e;->d:I

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v5

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/lifecycle/compose/w;->o(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
