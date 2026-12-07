.class public final synthetic Landroidx/paging/h3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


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
    iput-object p1, p0, Landroidx/paging/h3;->a:Landroidx/paging/q1;

    .line 6
    iput-object p2, p0, Landroidx/paging/h3;->b:Landroidx/paging/q1;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/h3;->a:Landroidx/paging/q1;

    .line 3
    iget-object v1, p0, Landroidx/paging/h3;->b:Landroidx/paging/q1;

    .line 5
    invoke-static {v0, v1}, Landroidx/paging/d3$d;->a(Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/b2$b;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
