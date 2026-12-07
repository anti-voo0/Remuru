.class Landroidx/lifecycle/i1;
.super Ljava/lang/Object;
.source "ReflectiveGenericLifecycleObserver.java"

# interfaces
.implements Landroidx/lifecycle/j0;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Landroidx/lifecycle/g$a;


# direct methods
.method constructor <init>(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/lifecycle/i1;->a:Ljava/lang/Object;

    .line 6
    sget-object v0, Landroidx/lifecycle/g;->c:Landroidx/lifecycle/g;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Landroidx/lifecycle/g;->c(Ljava/lang/Class;)Landroidx/lifecycle/g$a;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/lifecycle/i1;->b:Landroidx/lifecycle/g$a;

    .line 18
    return-void
.end method


# virtual methods
.method public k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/i1;->b:Landroidx/lifecycle/g$a;

    .line 3
    iget-object v1, p0, Landroidx/lifecycle/i1;->a:Ljava/lang/Object;

    .line 5
    invoke-virtual {v0, p1, p2, v1}, Landroidx/lifecycle/g$a;->a(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;Ljava/lang/Object;)V

    .line 8
    return-void
.end method
