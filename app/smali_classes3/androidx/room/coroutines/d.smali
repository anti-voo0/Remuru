.class public final synthetic Landroidx/room/coroutines/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lu3/d;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lu3/d;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/room/coroutines/d;->a:Lu3/d;

    .line 6
    iput-object p2, p0, Landroidx/room/coroutines/d;->b:Ljava/lang/String;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/d;->a:Lu3/d;

    .line 3
    iget-object v1, p0, Landroidx/room/coroutines/d;->b:Ljava/lang/String;

    .line 5
    invoke-static {v0, v1}, Landroidx/room/coroutines/h;->b(Lu3/d;Ljava/lang/String;)Lu3/c;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
