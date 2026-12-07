.class public final synthetic Landroidx/paging/p4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/paging/r1;

.field public final synthetic b:Landroidx/paging/h4$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/r1;Landroidx/paging/h4$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/p4;->a:Landroidx/paging/r1;

    .line 6
    iput-object p2, p0, Landroidx/paging/p4;->b:Landroidx/paging/h4$b;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/p4;->a:Landroidx/paging/r1;

    .line 3
    iget-object v1, p0, Landroidx/paging/p4;->b:Landroidx/paging/h4$b;

    .line 5
    check-cast p1, Landroidx/paging/b;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/paging/n4$d$a;->n(Landroidx/paging/r1;Landroidx/paging/h4$b;Landroidx/paging/b;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
