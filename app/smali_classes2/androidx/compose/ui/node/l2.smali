.class public final Landroidx/compose/ui/node/l2;
.super Ljava/lang/Object;
.source "SemanticsModifierNode.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSemanticsModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,147:1\n91#2:148\n91#2:149\n*S KotlinDebug\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n*L\n138#1:148\n141#1:149\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a#\u0010\t\u001a\u00020\u0008*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u001b\u0010\u000c\u001a\u00020\u0008*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\"\u0018\u0010\u0006\u001a\u00020\u0005*\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/ui/node/k2;",
        "",
        "d",
        "(Landroidx/compose/ui/node/k2;)V",
        "Landroidx/compose/ui/g0$d;",
        "",
        "useMinimumTouchTarget",
        "clipBounds",
        "Lo0/j;",
        "b",
        "(Landroidx/compose/ui/g0$d;ZZ)Lo0/j;",
        "Landroidx/compose/ui/layout/j0;",
        "a",
        "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;",
        "Landroidx/compose/ui/semantics/s;",
        "c",
        "(Landroidx/compose/ui/semantics/s;)Z",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSemanticsModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,147:1\n91#2:148\n91#2:149\n*S KotlinDebug\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n*L\n138#1:148\n141#1:149\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/layout/j0;Z)Lo0/j;
    .locals 1
    .param p0    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p0, p1}, Landroidx/compose/ui/layout/j0;->c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0$d;ZZ)Lo0/j;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    const/16 v0, 0x8

    .line 23
    if-nez p1, :cond_1

    .line 25
    invoke-static {p0, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1, p0, p2}, Landroidx/compose/ui/layout/j0;->c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-static {p0, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->u9()Lo0/j;

    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/semantics/s;)Z
    .locals 1
    .param p0    # Landroidx/compose/ui/semantics/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/r;->m()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static final d(Landroidx/compose/ui/node/k2;)V
    .locals 0
    .param p0    # Landroidx/compose/ui/node/k2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->i1()V

    .line 8
    return-void
.end method
