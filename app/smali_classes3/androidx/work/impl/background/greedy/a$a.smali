.class Landroidx/work/impl/background/greedy/a$a;
.super Ljava/lang/Object;
.source "DelayedWorkTracker.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/background/greedy/a;->a(Landroidx/work/impl/model/x;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/work/impl/model/x;

.field final synthetic b:Landroidx/work/impl/background/greedy/a;


# direct methods
.method constructor <init>(Landroidx/work/impl/background/greedy/a;Landroidx/work/impl/model/x;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$0",
            "val$workSpec"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/background/greedy/a$a;->b:Landroidx/work/impl/background/greedy/a;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/background/greedy/a$a;->a:Landroidx/work/impl/model/x;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/work/impl/background/greedy/a;->e:Ljava/lang/String;

    .line 7
    iget-object v1, p0, Landroidx/work/impl/background/greedy/a$a;->a:Landroidx/work/impl/model/x;

    .line 9
    iget-object v1, v1, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iget-object v0, p0, Landroidx/work/impl/background/greedy/a$a;->b:Landroidx/work/impl/background/greedy/a;

    .line 16
    iget-object v0, v0, Landroidx/work/impl/background/greedy/a;->a:Landroidx/work/impl/v;

    .line 18
    iget-object v1, p0, Landroidx/work/impl/background/greedy/a$a;->a:Landroidx/work/impl/model/x;

    .line 20
    filled-new-array {v1}, [Landroidx/work/impl/model/x;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, v1}, Landroidx/work/impl/v;->c([Landroidx/work/impl/model/x;)V

    .line 27
    return-void
.end method
