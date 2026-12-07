.class public final synthetic Landroidx/paging/q0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/paging/r1;

.field public final synthetic b:Landroidx/paging/k5;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/r1;Landroidx/paging/k5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/q0;->a:Landroidx/paging/r1;

    .line 6
    iput-object p2, p0, Landroidx/paging/q0;->b:Landroidx/paging/k5;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/q0;->a:Landroidx/paging/r1;

    .line 3
    iget-object v1, p0, Landroidx/paging/q0;->b:Landroidx/paging/k5;

    .line 5
    check-cast p1, Landroidx/paging/r0$a;

    .line 7
    check-cast p2, Landroidx/paging/r0$a;

    .line 9
    invoke-static {v0, v1, p1, p2}, Landroidx/paging/r0;->b(Landroidx/paging/r1;Landroidx/paging/k5;Landroidx/paging/r0$a;Landroidx/paging/r0$a;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
