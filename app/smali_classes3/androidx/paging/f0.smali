.class public final synthetic Landroidx/paging/f0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/m0;

.field public final synthetic b:Landroidx/paging/d0$c;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/m0;Landroidx/paging/d0$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/paging/f0;->a:Lkotlinx/coroutines/m0;

    .line 6
    iput-object p2, p0, Landroidx/paging/f0;->b:Landroidx/paging/d0$c;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/f0;->a:Lkotlinx/coroutines/m0;

    .line 3
    iget-object v1, p0, Landroidx/paging/f0;->b:Landroidx/paging/d0$c;

    .line 5
    invoke-static {v0, v1}, Landroidx/paging/d0$c;->c(Lkotlinx/coroutines/m0;Landroidx/paging/d0$c;)Landroidx/paging/w3;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
