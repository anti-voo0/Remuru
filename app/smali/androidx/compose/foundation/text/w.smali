.class public final synthetic Landroidx/compose/foundation/text/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/a3;

.field public final synthetic b:Landroidx/compose/foundation/text/y$c;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/a3;Landroidx/compose/foundation/text/y$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/w;->a:Landroidx/compose/foundation/text/a3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/w;->b:Landroidx/compose/foundation/text/y$c;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/w;->a:Landroidx/compose/foundation/text/a3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/w;->b:Landroidx/compose/foundation/text/y$c;

    .line 5
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/y;->a(Landroidx/compose/foundation/text/a3;Landroidx/compose/foundation/text/y$c;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
