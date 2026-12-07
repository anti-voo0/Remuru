.class public final synthetic Landroidx/work/impl/y0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/z0;

.field public final synthetic b:Landroidx/work/impl/z;

.field public final synthetic c:Landroidx/work/WorkerParameters$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/z0;Landroidx/work/impl/z;Landroidx/work/WorkerParameters$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/y0;->a:Landroidx/work/impl/z0;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/y0;->b:Landroidx/work/impl/z;

    .line 8
    iput-object p3, p0, Landroidx/work/impl/y0;->c:Landroidx/work/WorkerParameters$a;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/y0;->a:Landroidx/work/impl/z0;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/y0;->b:Landroidx/work/impl/z;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/y0;->c:Landroidx/work/WorkerParameters$a;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/impl/z0;->f(Landroidx/work/impl/z0;Landroidx/work/impl/z;Landroidx/work/WorkerParameters$a;)V

    .line 10
    return-void
.end method
