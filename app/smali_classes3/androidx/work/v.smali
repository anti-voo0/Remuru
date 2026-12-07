.class public final synthetic Landroidx/work/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/Executor;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/v;->a:Ljava/util/concurrent/Executor;

    .line 6
    iput-object p2, p0, Landroidx/work/v;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/work/v;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/v;->a:Ljava/util/concurrent/Executor;

    .line 3
    iget-object v1, p0, Landroidx/work/v;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/work/v;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-static {v0, v1, v2, p1}, Landroidx/work/a0;->d(Ljava/util/concurrent/Executor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 10
    return-object v1
.end method
