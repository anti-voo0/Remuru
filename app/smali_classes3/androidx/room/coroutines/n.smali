.class public final synthetic Landroidx/room/coroutines/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/room/coroutines/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/room/coroutines/o;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/room/coroutines/n;->a:Landroidx/room/coroutines/o;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/n;->a:Landroidx/room/coroutines/o;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/o;->a(Landroidx/room/coroutines/o;)Lu3/c;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
