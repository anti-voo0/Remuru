.class public final synthetic Landroidx/compose/foundation/text/input/internal/m3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/m3;->a:Ljava/lang/String;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/text/input/internal/m3;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/m3;->a:Ljava/lang/String;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/m3;->b:I

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/k;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/input/internal/q3;->b(Ljava/lang/String;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
