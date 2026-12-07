.class public final Landroidx/compose/ui/node/m1$b;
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
    value = "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1770:1\n91#2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n*L\n1650#1:1771\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "androidx/compose/ui/node/m1$b",
        "Landroidx/compose/ui/node/m1$f;",
        "Landroidx/compose/ui/node/o1;",
        "Landroidx/compose/ui/node/k2;",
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
        "f",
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
        "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1770:1\n91#2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n*L\n1650#1:1771\n*E\n"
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
    const/16 v0, 0x8

    .line 3
    return v0
.end method

.method public b(Landroidx/compose/ui/g0$d;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public c(Landroidx/compose/ui/node/w;Landroidx/compose/ui/node/l0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public d(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZ)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p6}, Landroidx/compose/ui/node/l0;->W0(JLandroidx/compose/ui/node/w;IZ)V

    .line 4
    return-void
.end method

.method public e(Landroidx/compose/ui/node/l0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/s;->s()Z

    .line 12
    move-result p1

    .line 13
    if-ne p1, v1, :cond_0

    .line 15
    move v0, v1

    .line 16
    :cond_0
    xor-int/lit8 p1, v0, 0x1

    .line 18
    return p1
.end method

.method public f(Landroidx/compose/ui/g0$d;)Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/l;->m:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/a0;->a(Landroidx/compose/ui/node/l0;Z)Landroidx/compose/ui/semantics/z;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Landroidx/compose/ui/semantics/e0;->o(Landroidx/compose/ui/semantics/z;)Z

    .line 19
    move-result p1

    .line 20
    return p1
.end method
