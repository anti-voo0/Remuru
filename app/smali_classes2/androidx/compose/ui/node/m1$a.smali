.class public final Landroidx/compose/ui/node/m1$a;
.super Ljava/lang/Object;
.source "NodeCoordinator.kt"

# interfaces
.implements Landroidx/compose/ui/node/m1$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/node/m1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1770:1\n95#2:1771\n95#2:1772\n573#3:1773\n586#3,12:1774\n602#3,2:1787\n604#3,8:1792\n612#3,9:1803\n621#3,8:1815\n247#4:1786\n240#5,3:1789\n243#5,3:1812\n1107#6:1800\n1085#6,2:1801\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n*L\n1616#1:1771\n1619#1:1772\n1619#1:1773\n1619#1:1774,12\n1619#1:1787,2\n1619#1:1792,8\n1619#1:1803,9\n1619#1:1815,8\n1619#1:1786\n1619#1:1789,3\n1619#1:1812,3\n1619#1:1800\n1619#1:1801,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "androidx/compose/ui/node/m1$a",
        "Landroidx/compose/ui/node/m1$f;",
        "Landroidx/compose/ui/node/o1;",
        "Landroidx/compose/ui/node/f2;",
        "a",
        "()I",
        "Landroidx/compose/ui/g0$d;",
        "node",
        "",
        "b",
        "(Landroidx/compose/ui/g0$d;)Z",
        "Landroidx/compose/ui/node/l0;",
        "parentLayoutNode",
        "e",
        "(Landroidx/compose/ui/node/l0;)Z",
        "layoutNode",
        "Lo0/g;",
        "pointerPosition",
        "Landroidx/compose/ui/node/w;",
        "hitTestResult",
        "Landroidx/compose/ui/input/pointer/t0;",
        "pointerType",
        "isInLayer",
        "",
        "d",
        "(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZ)V",
        "child",
        "c",
        "(Landroidx/compose/ui/node/w;Landroidx/compose/ui/node/l0;)Z",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1770:1\n95#2:1771\n95#2:1772\n573#3:1773\n586#3,12:1774\n602#3,2:1787\n604#3,8:1792\n612#3,9:1803\n621#3,8:1815\n247#4:1786\n240#5,3:1789\n243#5,3:1812\n1107#6:1800\n1085#6,2:1801\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n*L\n1616#1:1771\n1619#1:1772\n1619#1:1773\n1619#1:1774,12\n1619#1:1787,2\n1619#1:1792,8\n1619#1:1803,9\n1619#1:1815,8\n1619#1:1786\n1619#1:1789,3\n1619#1:1812,3\n1619#1:1800\n1619#1:1801,2\n*E\n"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    return v0
.end method

.method public b(Landroidx/compose/ui/g0$d;)Z
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, v0

    .line 3
    :goto_0
    const/4 v2, 0x0

    .line 4
    if-eqz p1, :cond_7

    .line 6
    instance-of v3, p1, Landroidx/compose/ui/node/f2;

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v3, :cond_0

    .line 11
    check-cast p1, Landroidx/compose/ui/node/f2;

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/node/f2;->L1()Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_6

    .line 19
    return v4

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 23
    move-result v3

    .line 24
    const/16 v5, 0x10

    .line 26
    and-int/2addr v3, v5

    .line 27
    if-eqz v3, :cond_6

    .line 29
    instance-of v3, p1, Landroidx/compose/ui/node/m;

    .line 31
    if-eqz v3, :cond_6

    .line 33
    move-object v3, p1

    .line 34
    check-cast v3, Landroidx/compose/ui/node/m;

    .line 36
    invoke-virtual {v3}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 39
    move-result-object v3

    .line 40
    move v6, v2

    .line 41
    :goto_1
    if-eqz v3, :cond_5

    .line 43
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 46
    move-result v7

    .line 47
    and-int/2addr v7, v5

    .line 48
    if-eqz v7, :cond_4

    .line 50
    add-int/lit8 v6, v6, 0x1

    .line 52
    if-ne v6, v4, :cond_1

    .line 54
    move-object p1, v3

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    if-nez v1, :cond_2

    .line 58
    new-instance v1, Landroidx/compose/runtime/collection/d;

    .line 60
    new-array v7, v5, [Landroidx/compose/ui/g0$d;

    .line 62
    invoke-direct {v1, v7, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 65
    :cond_2
    if-eqz p1, :cond_3

    .line 67
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 70
    move-object p1, v0

    .line 71
    :cond_3
    invoke-virtual {v1, v3}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 74
    :cond_4
    :goto_2
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 77
    move-result-object v3

    .line 78
    goto :goto_1

    .line 79
    :cond_5
    if-ne v6, v4, :cond_6

    .line 81
    goto :goto_0

    .line 82
    :cond_6
    invoke-static {v1}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 85
    move-result-object p1

    .line 86
    goto :goto_0

    .line 87
    :cond_7
    return v2
.end method

.method public c(Landroidx/compose/ui/node/w;Landroidx/compose/ui/node/l0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/node/m1;->j9()Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/node/w;->b()V

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public d(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZ)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p6}, Landroidx/compose/ui/node/l0;->U0(JLandroidx/compose/ui/node/w;IZ)V

    .line 4
    return-void
.end method

.method public e(Landroidx/compose/ui/node/l0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
