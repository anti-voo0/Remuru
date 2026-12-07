.class public final synthetic Landroidx/work/h1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic b:Landroidx/concurrent/futures/d$a;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;Landroidx/concurrent/futures/d$a;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/h1;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    iput-object p2, p0, Landroidx/work/h1;->b:Landroidx/concurrent/futures/d$a;

    .line 8
    iput-object p3, p0, Landroidx/work/h1;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/h1;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    iget-object v1, p0, Landroidx/work/h1;->b:Landroidx/concurrent/futures/d$a;

    .line 5
    iget-object v2, p0, Landroidx/work/h1;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/j1;->a(Ljava/util/concurrent/atomic/AtomicBoolean;Landroidx/concurrent/futures/d$a;Lkotlin/jvm/functions/Function0;)V

    .line 10
    return-void
.end method
