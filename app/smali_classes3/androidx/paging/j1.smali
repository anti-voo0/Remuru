.class public final synthetic Landroidx/paging/j1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/paging/l1;


# direct methods
.method public synthetic constructor <init>(Landroidx/paging/l1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/j1;->a:Landroidx/paging/l1;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/j1;->a:Landroidx/paging/l1;

    .line 3
    invoke-static {v0}, Landroidx/paging/l1;->t(Landroidx/paging/l1;)Lkotlin/Unit;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
