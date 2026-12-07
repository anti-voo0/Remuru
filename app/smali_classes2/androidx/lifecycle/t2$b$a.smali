.class final Landroidx/lifecycle/t2$b$a;
.super Ljava/lang/Object;
.source "WithLifecycleState.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/t2$b;->d(Ljava/lang/Throwable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/lifecycle/d0;

.field final synthetic b:Landroidx/lifecycle/t2$c;


# direct methods
.method constructor <init>(Landroidx/lifecycle/d0;Landroidx/lifecycle/t2$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/lifecycle/t2$b$a;->a:Landroidx/lifecycle/d0;

    .line 3
    iput-object p2, p0, Landroidx/lifecycle/t2$b$a;->b:Landroidx/lifecycle/t2$c;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/t2$b$a;->a:Landroidx/lifecycle/d0;

    .line 3
    iget-object v1, p0, Landroidx/lifecycle/t2$b$a;->b:Landroidx/lifecycle/t2$c;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 8
    return-void
.end method
