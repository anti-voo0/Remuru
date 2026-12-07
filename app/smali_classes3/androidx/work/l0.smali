.class public final synthetic Landroidx/work/l0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/Executor;

.field public final synthetic b:Landroidx/work/w0;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lkotlin/jvm/functions/Function0;

.field public final synthetic e:Landroidx/lifecycle/b1;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/l0;->a:Ljava/util/concurrent/Executor;

    .line 6
    iput-object p2, p0, Landroidx/work/l0;->b:Landroidx/work/w0;

    .line 8
    iput-object p3, p0, Landroidx/work/l0;->c:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Landroidx/work/l0;->d:Lkotlin/jvm/functions/Function0;

    .line 12
    iput-object p5, p0, Landroidx/work/l0;->e:Landroidx/lifecycle/b1;

    .line 14
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/l0;->a:Ljava/util/concurrent/Executor;

    .line 3
    iget-object v1, p0, Landroidx/work/l0;->b:Landroidx/work/w0;

    .line 5
    iget-object v2, p0, Landroidx/work/l0;->c:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Landroidx/work/l0;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, p0, Landroidx/work/l0;->e:Landroidx/lifecycle/b1;

    .line 11
    move-object v5, p1

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/work/n0;->a(Ljava/util/concurrent/Executor;Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
