.class public interface abstract Landroidx/compose/animation/b2;
.super Ljava/lang/Object;
.source "SharedTransitionScope.kt"

# interfaces
.implements Landroidx/compose/ui/layout/b1;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/b2$a;,
        Landroidx/compose/animation/b2$b;,
        Landroidx/compose/animation/b2$c;,
        Landroidx/compose/animation/b2$d;,
        Landroidx/compose/animation/b2$e;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n1047#2,6:1623\n1#3:1629\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope\n*L\n853#1:1623,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008g\u0018\u00002\u00020\u0001:\u0005789:;J#\u0010\u0006\u001a\u00020\u0002*\u00020\u00022\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J#\u0010\u0008\u001a\u00020\u0002*\u00020\u00022\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0007J-\u0010\u000c\u001a\u00020\u0002*\u00020\u00022\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H&\u00a2\u0006\u0004\u0008\u000c\u0010\rJU\u0010\u0019\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJs\u0010!\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008!\u0010\"JU\u0010$\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010\'\u001a\u00020&H&\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0017\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00100\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010/\u001a\u00020.H\u0017\u00a2\u0006\u0004\u00080\u00101J\u000f\u00102\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00082\u00103R\u0014\u00106\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u00105\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006<\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/animation/b2;",
        "Landroidx/compose/ui/layout/b1;",
        "Landroidx/compose/ui/g0;",
        "Lkotlin/Function0;",
        "",
        "enabled",
        "z",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "w",
        "",
        "zIndexInOverlay",
        "renderInOverlay",
        "e0",
        "(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/b2$e;",
        "sharedContentState",
        "Landroidx/compose/animation/q;",
        "animatedVisibilityScope",
        "Landroidx/compose/animation/y;",
        "boundsTransform",
        "Landroidx/compose/animation/b2$b;",
        "placeholderSize",
        "renderInOverlayDuringTransition",
        "Landroidx/compose/animation/b2$a;",
        "clipInOverlayDuringTransition",
        "b0",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/n0;",
        "enter",
        "Landroidx/compose/animation/p0;",
        "exit",
        "Landroidx/compose/animation/b2$c;",
        "resizeMode",
        "l0",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;",
        "visible",
        "P",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/graphics/j5;",
        "clipShape",
        "q0",
        "(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/animation/b2$a;",
        "",
        "key",
        "W",
        "(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/b2$e;",
        "Landroidx/compose/animation/b2$d;",
        "config",
        "L",
        "(Ljava/lang/Object;Landroidx/compose/animation/b2$d;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/b2$e;",
        "S",
        "()Landroidx/compose/animation/b2$d;",
        "o",
        "()Z",
        "isTransitionActive",
        "b",
        "c",
        "a",
        "e",
        "d",
        "animation"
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
        "SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n1047#2,6:1623\n1#3:1629\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope\n*L\n853#1:1623,6\n*E\n"
    }
.end annotation


# direct methods
.method public static G(Landroidx/compose/animation/b2;Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 17

    .prologue
    .line 1
    move/from16 v0, p12

    .line 3
    if-nez p13, :cond_8

    .line 5
    and-int/lit8 v1, v0, 0x4

    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-static {v4, v3, v2, v4}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 15
    move-result-object v1

    .line 16
    move-object v9, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object/from16 v9, p4

    .line 20
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 22
    if-eqz v1, :cond_1

    .line 24
    invoke-static {v4, v3, v2, v4}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 27
    move-result-object v1

    .line 28
    move-object v10, v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object/from16 v10, p5

    .line 32
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 34
    if-eqz v1, :cond_2

    .line 36
    sget-object v1, Landroidx/compose/animation/a2;->a:Landroidx/compose/animation/a2;

    .line 38
    invoke-virtual {v1}, Landroidx/compose/animation/a2;->c()Landroidx/compose/animation/y;

    .line 41
    move-result-object v1

    .line 42
    move-object v11, v1

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move-object/from16 v11, p6

    .line 46
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 48
    if-eqz v1, :cond_3

    .line 50
    sget-object v1, Landroidx/compose/animation/b2$c;->a:Landroidx/compose/animation/b2$c$a;

    .line 52
    sget-object v2, Landroidx/compose/ui/layout/n;->a:Landroidx/compose/ui/layout/n$a;

    .line 54
    invoke-virtual {v2}, Landroidx/compose/ui/layout/n$a;->g()Landroidx/compose/ui/layout/n;

    .line 57
    move-result-object v2

    .line 58
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 60
    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {v2, v4}, Landroidx/compose/animation/d2;->d(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)Landroidx/compose/animation/q1;

    .line 70
    move-result-object v1

    .line 71
    move-object v12, v1

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    move-object/from16 v12, p7

    .line 75
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 77
    if-eqz v1, :cond_4

    .line 79
    sget-object v1, Landroidx/compose/animation/b2$b;->a:Landroidx/compose/animation/b2$b$a;

    .line 81
    invoke-virtual {v1}, Landroidx/compose/animation/b2$b$a;->b()Landroidx/compose/animation/b2$b;

    .line 84
    move-result-object v1

    .line 85
    move-object v13, v1

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    move-object/from16 v13, p8

    .line 89
    :goto_4
    and-int/lit16 v1, v0, 0x80

    .line 91
    if-eqz v1, :cond_5

    .line 93
    const/4 v1, 0x1

    .line 94
    move v14, v1

    .line 95
    goto :goto_5

    .line 96
    :cond_5
    move/from16 v14, p9

    .line 98
    :goto_5
    and-int/lit16 v1, v0, 0x100

    .line 100
    if-eqz v1, :cond_6

    .line 102
    move v15, v3

    .line 103
    goto :goto_6

    .line 104
    :cond_6
    move/from16 v15, p10

    .line 106
    :goto_6
    and-int/lit16 v0, v0, 0x200

    .line 108
    if-eqz v0, :cond_7

    .line 110
    invoke-static {}, Landroidx/compose/animation/d2;->f()Landroidx/compose/animation/b2$a;

    .line 113
    move-result-object v0

    .line 114
    move-object/from16 v16, v0

    .line 116
    :goto_7
    move-object/from16 v5, p0

    .line 118
    move-object/from16 v6, p1

    .line 120
    move-object/from16 v7, p2

    .line 122
    move-object/from16 v8, p3

    .line 124
    goto :goto_8

    .line 125
    :cond_7
    move-object/from16 v16, p11

    .line 127
    goto :goto_7

    .line 128
    :goto_8
    invoke-interface/range {v5 .. v16}, Landroidx/compose/animation/b2;->l0(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 131
    move-result-object v0

    .line 132
    return-object v0

    .line 133
    :cond_8
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 135
    const-string v1, "Super calls with default arguments not supported in this target, function: sharedBounds"

    .line 137
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 140
    throw v0
.end method

.method public static synthetic M(Landroidx/compose/animation/b2;Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_2

    .line 3
    and-int/lit8 p5, p4, 0x1

    .line 5
    if-eqz p5, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 10
    if-eqz p4, :cond_1

    .line 12
    new-instance p3, Landroidx/compose/animation/b2$f;

    .line 14
    invoke-direct {p3, p0}, Landroidx/compose/animation/b2$f;-><init>(Landroidx/compose/animation/b2;)V

    .line 17
    :cond_1
    invoke-interface {p0, p1, p2, p3}, Landroidx/compose/animation/b2;->e0(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 24
    const-string p1, "Super calls with default arguments not supported in this target, function: renderInSharedTransitionScopeOverlay"

    .line 26
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p0
.end method

.method public static synthetic c0(Landroidx/compose/animation/b2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    new-instance p2, Landroidx/compose/animation/b2$k;

    .line 9
    invoke-direct {p2, p0}, Landroidx/compose/animation/b2$k;-><init>(Landroidx/compose/animation/b2;)V

    .line 12
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/animation/b2;->z(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    const-string p1, "Super calls with default arguments not supported in this target, function: skipToLookaheadSize"

    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p0
.end method

.method public static synthetic h0(Landroidx/compose/animation/b2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    new-instance p2, Landroidx/compose/animation/b2$g;

    .line 9
    invoke-direct {p2, p0}, Landroidx/compose/animation/b2$g;-><init>(Landroidx/compose/animation/b2;)V

    .line 12
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/animation/b2;->w(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    const-string p1, "Super calls with default arguments not supported in this target, function: skipToLookaheadPosition"

    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p0
.end method

.method public static synthetic i(Landroidx/compose/animation/b2;Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 9

    .prologue
    .line 1
    if-nez p10, :cond_5

    .line 3
    and-int/lit8 v0, p9, 0x4

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p4, Landroidx/compose/animation/a2;->a:Landroidx/compose/animation/a2;

    .line 9
    invoke-virtual {p4}, Landroidx/compose/animation/a2;->c()Landroidx/compose/animation/y;

    .line 12
    move-result-object p4

    .line 13
    :cond_0
    move-object v4, p4

    .line 14
    and-int/lit8 p4, p9, 0x8

    .line 16
    if-eqz p4, :cond_1

    .line 18
    sget-object p4, Landroidx/compose/animation/b2$b;->a:Landroidx/compose/animation/b2$b$a;

    .line 20
    invoke-virtual {p4}, Landroidx/compose/animation/b2$b$a;->b()Landroidx/compose/animation/b2$b;

    .line 23
    move-result-object p5

    .line 24
    :cond_1
    move-object v5, p5

    .line 25
    and-int/lit8 p4, p9, 0x10

    .line 27
    if-eqz p4, :cond_2

    .line 29
    const/4 p4, 0x1

    .line 30
    move v6, p4

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    move v6, p6

    .line 33
    :goto_0
    and-int/lit8 p4, p9, 0x20

    .line 35
    if-eqz p4, :cond_3

    .line 37
    const/4 p4, 0x0

    .line 38
    move v7, p4

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    move/from16 v7, p7

    .line 42
    :goto_1
    and-int/lit8 p4, p9, 0x40

    .line 44
    if-eqz p4, :cond_4

    .line 46
    invoke-static {}, Landroidx/compose/animation/d2;->f()Landroidx/compose/animation/b2$a;

    .line 49
    move-result-object p4

    .line 50
    move-object v8, p4

    .line 51
    :goto_2
    move-object v0, p0

    .line 52
    move-object v1, p1

    .line 53
    move-object v2, p2

    .line 54
    move-object v3, p3

    .line 55
    goto :goto_3

    .line 56
    :cond_4
    move-object/from16 v8, p8

    .line 58
    goto :goto_2

    .line 59
    :goto_3
    invoke-interface/range {v0 .. v8}, Landroidx/compose/animation/b2;->b0(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_5
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 66
    const-string p1, "Super calls with default arguments not supported in this target, function: sharedElement"

    .line 68
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p0
.end method

.method public static synthetic j0(Landroidx/compose/animation/b2;Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 9

    .prologue
    .line 1
    if-nez p10, :cond_5

    .line 3
    and-int/lit8 v0, p9, 0x4

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p4, Landroidx/compose/animation/a2;->a:Landroidx/compose/animation/a2;

    .line 9
    invoke-virtual {p4}, Landroidx/compose/animation/a2;->c()Landroidx/compose/animation/y;

    .line 12
    move-result-object p4

    .line 13
    :cond_0
    move-object v4, p4

    .line 14
    and-int/lit8 p4, p9, 0x8

    .line 16
    if-eqz p4, :cond_1

    .line 18
    sget-object p4, Landroidx/compose/animation/b2$b;->a:Landroidx/compose/animation/b2$b$a;

    .line 20
    invoke-virtual {p4}, Landroidx/compose/animation/b2$b$a;->b()Landroidx/compose/animation/b2$b;

    .line 23
    move-result-object p5

    .line 24
    :cond_1
    move-object v5, p5

    .line 25
    and-int/lit8 p4, p9, 0x10

    .line 27
    if-eqz p4, :cond_2

    .line 29
    const/4 p4, 0x1

    .line 30
    move v6, p4

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    move v6, p6

    .line 33
    :goto_0
    and-int/lit8 p4, p9, 0x20

    .line 35
    if-eqz p4, :cond_3

    .line 37
    const/4 p4, 0x0

    .line 38
    move v7, p4

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    move/from16 v7, p7

    .line 42
    :goto_1
    and-int/lit8 p4, p9, 0x40

    .line 44
    if-eqz p4, :cond_4

    .line 46
    invoke-static {}, Landroidx/compose/animation/d2;->f()Landroidx/compose/animation/b2$a;

    .line 49
    move-result-object p4

    .line 50
    move-object v8, p4

    .line 51
    :goto_2
    move-object v0, p0

    .line 52
    move-object v1, p1

    .line 53
    move-object v2, p2

    .line 54
    move v3, p3

    .line 55
    goto :goto_3

    .line 56
    :cond_4
    move-object/from16 v8, p8

    .line 58
    goto :goto_2

    .line 59
    :goto_3
    invoke-interface/range {v0 .. v8}, Landroidx/compose/animation/b2;->P(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_5
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 66
    const-string p1, "Super calls with default arguments not supported in this target, function: sharedElementWithCallerManagedVisibility"

    .line 68
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p0
.end method


# virtual methods
.method public L(Ljava/lang/Object;Landroidx/compose/animation/b2$d;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/b2$e;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xbd41
        key = -0x8e0bbe4
        startOffset = 0xbc16
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v0, -0x8e0bbe4

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.animation.SharedTransitionScope.rememberSharedContentState (SharedTransitionScope.kt:850)"

    .line 16
    invoke-static {v0, p4, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 22
    move-result p4

    .line 23
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    if-nez p4, :cond_1

    .line 29
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 31
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 34
    move-result-object p4

    .line 35
    if-ne v0, p4, :cond_2

    .line 37
    :cond_1
    new-instance v0, Landroidx/compose/animation/b2$e;

    .line 39
    invoke-direct {v0, p1, p2}, Landroidx/compose/animation/b2$e;-><init>(Ljava/lang/Object;Landroidx/compose/animation/b2$d;)V

    .line 42
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 45
    :cond_2
    check-cast v0, Landroidx/compose/animation/b2$e;

    .line 47
    invoke-virtual {v0, p2}, Landroidx/compose/animation/b2$e;->k(Landroidx/compose/animation/b2$d;)V

    .line 50
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_3

    .line 56
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 59
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 62
    return-object v0
.end method

.method public abstract P(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public S()Landroidx/compose/animation/b2$d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/a0;->a:Landroidx/compose/animation/a0;

    .line 3
    return-object v0
.end method

.method public W(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/b2$e;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xb85c
        key = 0x2fba2c32
        startOffset = 0xb7c8
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v0, 0x2fba2c32

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.animation.SharedTransitionScope.rememberSharedContentState (SharedTransitionScope.kt:828)"

    .line 16
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object v0, Landroidx/compose/animation/a2$a;->a:Landroidx/compose/animation/a2$a;

    .line 21
    and-int/lit8 v1, p3, 0xe

    .line 23
    or-int/lit8 v1, v1, 0x30

    .line 25
    shl-int/lit8 p3, p3, 0x3

    .line 27
    and-int/lit16 p3, p3, 0x380

    .line 29
    or-int/2addr p3, v1

    .line 30
    invoke-interface {p0, p1, v0, p2, p3}, Landroidx/compose/animation/b2;->L(Ljava/lang/Object;Landroidx/compose/animation/b2$d;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/b2$e;

    .line 33
    move-result-object p1

    .line 34
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 37
    move-result p3

    .line 38
    if-eqz p3, :cond_1

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 43
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 46
    return-object p1
.end method

.method public abstract b0(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract e0(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "F",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract l0(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/animation/b2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract o()Z
.end method

.method public abstract q0(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/animation/b2$a;
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public w(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 3
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/b2$h;->b:Landroidx/compose/animation/b2$h;

    .line 3
    new-instance v1, Landroidx/compose/animation/b2$i;

    .line 5
    invoke-direct {v1, p2}, Landroidx/compose/animation/b2$i;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 8
    new-instance v2, Landroidx/compose/animation/b2$j;

    .line 10
    invoke-direct {v2, p2, p0}, Landroidx/compose/animation/b2$j;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/b2;)V

    .line 13
    invoke-static {p1, v0, v1, v2}, Landroidx/compose/ui/layout/d1;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public abstract z(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method
