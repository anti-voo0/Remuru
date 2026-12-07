.class public final synthetic Landroidx/room/coroutines/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/room/coroutines/h;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/room/coroutines/h;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/room/coroutines/f;->a:Landroidx/room/coroutines/h;

    .line 6
    iput-boolean p2, p0, Landroidx/room/coroutines/f;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/f;->a:Landroidx/room/coroutines/h;

    .line 3
    iget-boolean v1, p0, Landroidx/room/coroutines/f;->b:Z

    .line 5
    invoke-static {v0, v1}, Landroidx/room/coroutines/h;->a(Landroidx/room/coroutines/h;Z)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
