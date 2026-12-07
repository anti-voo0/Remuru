.class public final synthetic Landroidx/work/m0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/work/w0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Landroidx/lifecycle/b1;

.field public final synthetic e:Landroidx/concurrent/futures/d$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/m0;->a:Landroidx/work/w0;

    .line 6
    iput-object p2, p0, Landroidx/work/m0;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/work/m0;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/work/m0;->d:Landroidx/lifecycle/b1;

    .line 12
    iput-object p5, p0, Landroidx/work/m0;->e:Landroidx/concurrent/futures/d$a;

    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/m0;->a:Landroidx/work/w0;

    .line 3
    iget-object v1, p0, Landroidx/work/m0;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/work/m0;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/work/m0;->d:Landroidx/lifecycle/b1;

    .line 9
    iget-object v4, p0, Landroidx/work/m0;->e:Landroidx/concurrent/futures/d$a;

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/work/n0;->b(Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)V

    .line 14
    return-void
.end method
