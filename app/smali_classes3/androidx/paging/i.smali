.class public final synthetic Landroidx/paging/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/paging/k;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/i;->a:Landroidx/paging/k;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/i;->a:Landroidx/paging/k;

    .line 3
    check-cast p1, Landroidx/paging/t;

    .line 5
    invoke-static {v0, p1}, Landroidx/paging/k;->b(Landroidx/paging/k;Landroidx/paging/t;)Lkotlin/Unit;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
