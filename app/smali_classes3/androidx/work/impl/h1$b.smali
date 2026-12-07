.class final Landroidx/work/impl/h1$b;
.super Lkotlin/jvm/internal/Lambda;
.source "WorkerUpdater.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/h1;->e(Landroidx/work/impl/c1;Landroidx/work/c1;)Lcom/google/common/util/concurrent/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/work/a1$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/work/a1$b;",
        "d",
        "()Landroidx/work/a1$b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/work/impl/c1;

.field final synthetic c:Landroidx/work/c1;


# direct methods
.method constructor <init>(Landroidx/work/impl/c1;Landroidx/work/c1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/h1$b;->b:Landroidx/work/impl/c1;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/h1$b;->c:Landroidx/work/c1;

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d()Landroidx/work/a1$b;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/h1$b;->b:Landroidx/work/impl/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/c1;->Q()Landroidx/work/impl/t;

    .line 6
    move-result-object v1

    .line 7
    const-string v0, "processor"

    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object v0, p0, Landroidx/work/impl/h1$b;->b:Landroidx/work/impl/c1;

    .line 14
    invoke-virtual {v0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 17
    move-result-object v2

    .line 18
    const-string v0, "workDatabase"

    .line 20
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    iget-object v0, p0, Landroidx/work/impl/h1$b;->b:Landroidx/work/impl/c1;

    .line 25
    invoke-virtual {v0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 28
    move-result-object v3

    .line 29
    const-string v0, "configuration"

    .line 31
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    iget-object v0, p0, Landroidx/work/impl/h1$b;->b:Landroidx/work/impl/c1;

    .line 36
    invoke-virtual {v0}, Landroidx/work/impl/c1;->S()Ljava/util/List;

    .line 39
    move-result-object v4

    .line 40
    const-string v0, "schedulers"

    .line 42
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    iget-object v0, p0, Landroidx/work/impl/h1$b;->c:Landroidx/work/c1;

    .line 47
    invoke-virtual {v0}, Landroidx/work/c1;->d()Landroidx/work/impl/model/x;

    .line 50
    move-result-object v5

    .line 51
    iget-object v0, p0, Landroidx/work/impl/h1$b;->c:Landroidx/work/c1;

    .line 53
    invoke-virtual {v0}, Landroidx/work/c1;->c()Ljava/util/Set;

    .line 56
    move-result-object v6

    .line 57
    invoke-static/range {v1 .. v6}, Landroidx/work/impl/h1;->b(Landroidx/work/impl/t;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Ljava/util/List;Landroidx/work/impl/model/x;Ljava/util/Set;)Landroidx/work/a1$b;

    .line 60
    move-result-object v0

    .line 61
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/h1$b;->d()Landroidx/work/a1$b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
