.class public final synthetic Landroidx/compose/foundation/text/k6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic b:Landroidx/compose/ui/text/f$e;

.field public final synthetic c:Landroidx/compose/ui/text/z3;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/k6;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/k6;->b:Landroidx/compose/ui/text/f$e;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/k6;->c:Landroidx/compose/ui/text/z3;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/k6;->a:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/k6;->b:Landroidx/compose/ui/text/f$e;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/k6;->c:Landroidx/compose/ui/text/z3;

    .line 7
    check-cast p1, Landroidx/compose/ui/text/f$e;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/l6;->a(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
