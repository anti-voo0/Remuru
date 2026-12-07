.class public final synthetic Landroidx/compose/foundation/text/selection/z1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$LongRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$LongRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/z1;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/z1;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 3
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 5
    check-cast p2, Lo0/g;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/y1$f;->j(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
