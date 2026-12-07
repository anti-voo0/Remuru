.class public final Landroidx/compose/ui/node/u;
.super Ljava/lang/Object;
.source "DrawModifierNode.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDrawModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,57:1\n79#2:58\n87#2:59\n573#3:60\n586#3,6:61\n592#3,3:68\n589#3,9:71\n602#3,2:81\n604#3,8:86\n612#3,9:97\n621#3,8:109\n1#4:67\n247#5:80\n240#6,3:83\n243#6,3:106\n1107#7:94\n1085#7,2:95\n*S KotlinDebug\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n*L\n41#1:58\n55#1:59\n55#1:60\n55#1:61,6\n55#1:68,3\n55#1:71,9\n55#1:81,2\n55#1:86,8\n55#1:97,9\n55#1:109,8\n55#1:80\n55#1:83,3\n55#1:106,3\n55#1:94\n55#1:95,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/node/t;",
        "",
        "b",
        "(Landroidx/compose/ui/node/t;)V",
        "Landroidx/compose/ui/node/j;",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "scope",
        "a",
        "(Landroidx/compose/ui/node/j;Landroidx/compose/ui/graphics/drawscope/c;)V",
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
        "SMAP\nDrawModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,57:1\n79#2:58\n87#2:59\n573#3:60\n586#3,6:61\n592#3,3:68\n589#3,9:71\n602#3,2:81\n604#3,8:86\n612#3,9:97\n621#3,8:109\n1#4:67\n247#5:80\n240#6,3:83\n243#6,3:106\n1107#7:94\n1085#7,2:95\n*S KotlinDebug\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n*L\n41#1:58\n55#1:59\n55#1:60\n55#1:61,6\n55#1:68,3\n55#1:71,9\n55#1:81,2\n55#1:86,8\n55#1:97,9\n55#1:109,8\n55#1:80\n55#1:83,3\n55#1:106,3\n55#1:94\n55#1:95,2\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/node/j;Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 7
    .param p0    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    move-object v1, v0

    .line 7
    :goto_0
    if-eqz p0, :cond_7

    .line 9
    instance-of v2, p0, Landroidx/compose/ui/node/t;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    check-cast p0, Landroidx/compose/ui/node/t;

    .line 15
    invoke-interface {p0, p1}, Landroidx/compose/ui/node/t;->S(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 18
    goto :goto_3

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 22
    move-result v2

    .line 23
    and-int/lit8 v2, v2, 0x4

    .line 25
    if-eqz v2, :cond_6

    .line 27
    instance-of v2, p0, Landroidx/compose/ui/node/m;

    .line 29
    if-eqz v2, :cond_6

    .line 31
    move-object v2, p0

    .line 32
    check-cast v2, Landroidx/compose/ui/node/m;

    .line 34
    invoke-virtual {v2}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x0

    .line 39
    move v4, v3

    .line 40
    :goto_1
    const/4 v5, 0x1

    .line 41
    if-eqz v2, :cond_5

    .line 43
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 46
    move-result v6

    .line 47
    and-int/lit8 v6, v6, 0x4

    .line 49
    if-eqz v6, :cond_4

    .line 51
    add-int/lit8 v4, v4, 0x1

    .line 53
    if-ne v4, v5, :cond_1

    .line 55
    move-object p0, v2

    .line 56
    goto :goto_2

    .line 57
    :cond_1
    if-nez v1, :cond_2

    .line 59
    new-instance v1, Landroidx/compose/runtime/collection/d;

    .line 61
    const/16 v5, 0x10

    .line 63
    new-array v5, v5, [Landroidx/compose/ui/g0$d;

    .line 65
    invoke-direct {v1, v5, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 68
    :cond_2
    if-eqz p0, :cond_3

    .line 70
    invoke-virtual {v1, p0}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 73
    move-object p0, v0

    .line 74
    :cond_3
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 77
    :cond_4
    :goto_2
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 80
    move-result-object v2

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    if-ne v4, v5, :cond_6

    .line 84
    goto :goto_0

    .line 85
    :cond_6
    :goto_3
    invoke-static {v1}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 88
    move-result-object p0

    .line 89
    goto :goto_0

    .line 90
    :cond_7
    return-void
.end method

.method public static final b(Landroidx/compose/ui/node/t;)V
    .locals 1
    .param p0    # Landroidx/compose/ui/node/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {p0, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->f7()V

    .line 19
    :cond_0
    return-void
.end method
