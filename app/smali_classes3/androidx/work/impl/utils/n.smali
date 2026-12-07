.class public final synthetic Landroidx/work/impl/utils/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/utils/p;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/utils/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/utils/n;->a:Landroidx/work/impl/utils/p;

    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/n;->a:Landroidx/work/impl/utils/p;

    .line 3
    invoke-static {v0}, Landroidx/work/impl/utils/p;->b(Landroidx/work/impl/utils/p;)Ljava/lang/Integer;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
