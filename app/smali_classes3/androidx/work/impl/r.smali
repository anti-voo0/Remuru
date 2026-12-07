.class public final synthetic Landroidx/work/impl/r;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/t;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/t;Ljava/util/ArrayList;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/r;->a:Landroidx/work/impl/t;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/r;->b:Ljava/util/ArrayList;

    .line 8
    iput-object p3, p0, Landroidx/work/impl/r;->c:Ljava/lang/String;

    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/r;->a:Landroidx/work/impl/t;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/r;->b:Ljava/util/ArrayList;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/r;->c:Ljava/lang/String;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/impl/t;->b(Landroidx/work/impl/t;Ljava/util/ArrayList;Ljava/lang/String;)Landroidx/work/impl/model/x;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
