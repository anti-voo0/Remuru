.class public final synthetic Landroidx/work/impl/utils/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/c1;

.field public final synthetic b:Ljava/util/UUID;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/c1;Ljava/util/UUID;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/e;->a:Landroidx/work/impl/c1;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/utils/e;->b:Ljava/util/UUID;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/e;->a:Landroidx/work/impl/c1;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/e;->b:Ljava/util/UUID;

    .line 5
    invoke-static {v0, v1}, Landroidx/work/impl/utils/d$b;->d(Landroidx/work/impl/c1;Ljava/util/UUID;)V

    .line 8
    return-void
.end method
