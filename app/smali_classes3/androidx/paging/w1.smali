.class public final synthetic Landroidx/paging/w1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/paging/q1;

.field public final synthetic b:Landroidx/paging/q1;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/q1;Landroidx/paging/q1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/w1;->a:Landroidx/paging/q1;

    .line 6
    iput-object p2, p0, Landroidx/paging/w1;->b:Landroidx/paging/q1;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/w1;->a:Landroidx/paging/q1;

    .line 3
    iget-object v1, p0, Landroidx/paging/w1;->b:Landroidx/paging/q1;

    .line 5
    check-cast p1, Landroidx/paging/t;

    .line 7
    invoke-static {p1, v0, v1}, Landroidx/paging/y1;->b(Landroidx/paging/t;Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/t;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
