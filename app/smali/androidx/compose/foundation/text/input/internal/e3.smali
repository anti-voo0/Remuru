.class public final synthetic Landroidx/compose/foundation/text/input/internal/e3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$IntRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e3;->a:Lkotlin/jvm/internal/Ref$IntRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/e3;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e3;->a:Lkotlin/jvm/internal/Ref$IntRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e3;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 5
    check-cast p1, Lkotlin/text/MatchResult;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/input/internal/g3;->b(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/text/MatchResult;)Ljava/lang/CharSequence;

    .line 10
    const-string p1, ""

    .line 12
    return-object p1
.end method
