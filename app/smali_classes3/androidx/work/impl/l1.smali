.class public final synthetic Landroidx/work/impl/l1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/k1$b;

.field public final synthetic b:Landroidx/work/impl/k1;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/k1$b;Landroidx/work/impl/k1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/l1;->a:Landroidx/work/impl/k1$b;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/l1;->b:Landroidx/work/impl/k1;

    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/l1;->a:Landroidx/work/impl/k1$b;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/l1;->b:Landroidx/work/impl/k1;

    .line 5
    invoke-static {v0, v1}, Landroidx/work/impl/k1$c;->j(Landroidx/work/impl/k1$b;Landroidx/work/impl/k1;)Ljava/lang/Boolean;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
