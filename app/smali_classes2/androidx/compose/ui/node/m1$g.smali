.class final Landroidx/compose/ui/node/m1$g;
.super Lkotlin/jvm/internal/Lambda;
.source "NodeCoordinator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/m1;->m5()Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/graphics/z1;",
        "Landroidx/compose/ui/graphics/layer/c;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$drawBlock$1\n+ 2 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,1770:1\n138#2,2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$drawBlock$1\n*L\n517#1:1771,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "Landroidx/compose/ui/graphics/layer/c;",
        "parentLayer",
        "",
        "d",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$drawBlock$1\n+ 2 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,1770:1\n138#2,2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$drawBlock$1\n*L\n517#1:1771,2\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/node/m1;

.field final synthetic c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/m1;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/m1;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/node/m1$g;->c:Lkotlin/jvm/functions/Function0;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 15
    invoke-static {v0, p1}, Landroidx/compose/ui/node/m1;->s4(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/graphics/z1;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 20
    invoke-static {p1, p2}, Landroidx/compose/ui/node/m1;->v4(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 25
    invoke-static {p1}, Landroidx/compose/ui/node/m1;->p4(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/b2;

    .line 28
    move-result-object p1

    .line 29
    iget-object p2, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 31
    invoke-static {}, Landroidx/compose/ui/node/m1;->e4()Lkotlin/jvm/functions/Function1;

    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, Landroidx/compose/ui/node/m1$g;->c:Lkotlin/jvm/functions/Function0;

    .line 37
    invoke-static {p1}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, p2, v0, v1}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 44
    iget-object p1, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 46
    const/4 p2, 0x0

    .line 47
    invoke-static {p1, p2}, Landroidx/compose/ui/node/m1;->y4(Landroidx/compose/ui/node/m1;Z)V

    .line 50
    return-void

    .line 51
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/node/m1$g;->b:Landroidx/compose/ui/node/m1;

    .line 53
    const/4 p2, 0x1

    .line 54
    invoke-static {p1, p2}, Landroidx/compose/ui/node/m1;->y4(Landroidx/compose/ui/node/m1;Z)V

    .line 57
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/z1;

    .line 3
    check-cast p2, Landroidx/compose/ui/graphics/layer/c;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1$g;->d(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p1
.end method
