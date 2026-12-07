.class public final synthetic Landroidx/navigation/compose/a1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigation/t2;

.field public final synthetic b:Landroidx/lifecycle/o0;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/t2;Landroidx/lifecycle/o0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/a1;->a:Landroidx/navigation/t2;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/a1;->b:Landroidx/lifecycle/o0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/a1;->a:Landroidx/navigation/t2;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/a1;->b:Landroidx/lifecycle/o0;

    .line 5
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/navigation/compose/e1;->x(Landroidx/navigation/t2;Landroidx/lifecycle/o0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
