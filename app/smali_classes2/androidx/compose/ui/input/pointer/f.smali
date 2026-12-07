.class public final Landroidx/compose/ui/input/pointer/f;
.super Ljava/lang/Object;
.source "HitPathTracker.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 PointerIdArray.kt\nandroidx/compose/ui/input/pointer/util/PointerIdArray\n+ 4 LongObjectMap.kt\nandroidx/collection/MutableLongObjectMap\n+ 5 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,708:1\n348#2,7:709\n128#3:716\n128#3:721\n679#4:717\n679#4:722\n1516#5:718\n1516#5:723\n1#6:719\n1#6:720\n1#6:724\n382#7,4:725\n354#7,6:729\n364#7,3:736\n367#7,9:740\n386#7:749\n1399#8:735\n1270#8:739\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n*L\n89#1:709,7\n93#1:716\n112#1:721\n97#1:717\n116#1:722\n100#1:718\n117#1:723\n97#1:719\n116#1:724\n129#1:725,4\n129#1:729,6\n129#1:736,3\n129#1:740,9\n129#1:749\n129#1:735\n129#1:739\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ%\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J-\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u00122\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0008\u00a2\u0006\u0004\u0008 \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0016\u0010$\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010#R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010#R\u0016\u0010\'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010#R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010#R\u001a\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u001a\u00100\u001a\u00020,8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008-\u0010/R \u00103\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0\r018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u00102\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/f;",
        "",
        "Landroidx/compose/ui/layout/j0;",
        "rootCoordinates",
        "<init>",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Landroidx/compose/ui/g0$d;",
        "pointerInputNode",
        "",
        "j",
        "(Landroidx/compose/ui/g0$d;)V",
        "",
        "pointerId",
        "Landroidx/collection/n2;",
        "Landroidx/compose/ui/input/pointer/p;",
        "hitNodes",
        "i",
        "(JLandroidx/collection/n2;)V",
        "Landroidx/compose/ui/input/pointer/e0;",
        "",
        "pointerInputNodes",
        "",
        "prunePointerIdsAndChangesNotInNodesList",
        "b",
        "(JLjava/util/List;Z)V",
        "Landroidx/compose/ui/input/pointer/h;",
        "internalPointerEvent",
        "isInBounds",
        "e",
        "(Landroidx/compose/ui/input/pointer/h;Z)Z",
        "d",
        "()V",
        "h",
        "a",
        "Landroidx/compose/ui/layout/j0;",
        "Z",
        "dispatchingEvent",
        "c",
        "dispatchCancelAfterDispatchedEvent",
        "clearNodeCacheAfterDispatchedEvent",
        "removeSpecificNodesAfterDispatchedEvent",
        "f",
        "Landroidx/collection/n2;",
        "nodesToRemove",
        "Landroidx/compose/ui/input/pointer/q;",
        "g",
        "Landroidx/compose/ui/input/pointer/q;",
        "()Landroidx/compose/ui/input/pointer/q;",
        "root",
        "Landroidx/collection/h2;",
        "Landroidx/collection/h2;",
        "hitPointerIdsAndNodesForPruningNonMatches",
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
        "SMAP\nHitPathTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 PointerIdArray.kt\nandroidx/compose/ui/input/pointer/util/PointerIdArray\n+ 4 LongObjectMap.kt\nandroidx/collection/MutableLongObjectMap\n+ 5 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,708:1\n348#2,7:709\n128#3:716\n128#3:721\n679#4:717\n679#4:722\n1516#5:718\n1516#5:723\n1#6:719\n1#6:720\n1#6:724\n382#7,4:725\n354#7,6:729\n364#7,3:736\n367#7,9:740\n386#7:749\n1399#8:735\n1270#8:739\n*S KotlinDebug\n*F\n+ 1 HitPathTracker.kt\nandroidx/compose/ui/input/pointer/HitPathTracker\n*L\n89#1:709,7\n93#1:716\n112#1:721\n97#1:717\n116#1:722\n100#1:718\n117#1:723\n97#1:719\n116#1:724\n129#1:725,4\n129#1:729,6\n129#1:736,3\n129#1:740,9\n129#1:749\n129#1:735\n129#1:739\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z

.field private c:Z

.field private d:Z

.field private e:Z

.field private final f:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Landroidx/compose/ui/g0$d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/ui/input/pointer/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/collection/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/h2<",
            "Landroidx/collection/n2<",
            "Landroidx/compose/ui/input/pointer/p;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/layout/j0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/f;->a:Landroidx/compose/ui/layout/j0;

    .line 6
    new-instance p1, Landroidx/collection/n2;

    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {p1, v2, v0, v1}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/f;->f:Landroidx/collection/n2;

    .line 16
    new-instance p1, Landroidx/compose/ui/input/pointer/q;

    .line 18
    invoke-direct {p1}, Landroidx/compose/ui/input/pointer/q;-><init>()V

    .line 21
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 23
    new-instance p1, Landroidx/collection/h2;

    .line 25
    const/16 v0, 0xa

    .line 27
    invoke-direct {p1, v0}, Landroidx/collection/h2;-><init>(I)V

    .line 30
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/f;->h:Landroidx/collection/h2;

    .line 32
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/input/pointer/f;Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/input/pointer/f;->j(Landroidx/compose/ui/g0$d;)V

    .line 4
    return-void
.end method

.method public static synthetic c(Landroidx/compose/ui/input/pointer/f;JLjava/util/List;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/f;->b(JLjava/util/List;Z)V

    .line 9
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/input/pointer/f;Landroidx/compose/ui/input/pointer/h;ZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/input/pointer/f;->e(Landroidx/compose/ui/input/pointer/h;Z)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final i(JLandroidx/collection/n2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/collection/n2<",
            "Landroidx/compose/ui/input/pointer/p;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/q;->h(JLandroidx/collection/n2;)V

    .line 6
    return-void
.end method

.method private final j(Landroidx/compose/ui/g0$d;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/f;->e:Z

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f;->f:Landroidx/collection/n2;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/compose/ui/input/pointer/q;->i(Landroidx/compose/ui/g0$d;)V

    .line 19
    return-void
.end method


# virtual methods
.method public final b(JLjava/util/List;Z)V
    .locals 17
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/g0$d;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-object/from16 v3, p3

    .line 7
    iget-object v4, v0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 9
    move-object v5, v3

    .line 10
    check-cast v5, Ljava/util/Collection;

    .line 12
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 15
    move-result v5

    .line 16
    const/4 v7, 0x0

    .line 17
    move v8, v7

    .line 18
    const/4 v9, 0x1

    .line 19
    :goto_0
    if-ge v8, v5, :cond_9

    .line 21
    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    move-result-object v10

    .line 25
    check-cast v10, Landroidx/compose/ui/g0$d;

    .line 27
    invoke-virtual {v10}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 30
    move-result v11

    .line 31
    if-eqz v11, :cond_4

    .line 33
    new-instance v11, Landroidx/compose/ui/input/pointer/f$a;

    .line 35
    invoke-direct {v11, v0, v10}, Landroidx/compose/ui/input/pointer/f$a;-><init>(Landroidx/compose/ui/input/pointer/f;Landroidx/compose/ui/g0$d;)V

    .line 38
    invoke-virtual {v10, v11}, Landroidx/compose/ui/g0$d;->Yb(Lkotlin/jvm/functions/Function0;)V

    .line 41
    const/4 v11, 0x0

    .line 42
    if-eqz v9, :cond_6

    .line 44
    invoke-virtual {v4}, Landroidx/compose/ui/input/pointer/q;->g()Landroidx/compose/runtime/collection/d;

    .line 47
    move-result-object v12

    .line 48
    iget-object v13, v12, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 50
    invoke-virtual {v12}, Landroidx/compose/runtime/collection/d;->J()I

    .line 53
    move-result v12

    .line 54
    move v14, v7

    .line 55
    :goto_1
    if-ge v14, v12, :cond_1

    .line 57
    aget-object v15, v13, v14

    .line 59
    move-object/from16 v16, v15

    .line 61
    check-cast v16, Landroidx/compose/ui/input/pointer/p;

    .line 63
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/input/pointer/p;->l()Landroidx/compose/ui/g0$d;

    .line 66
    move-result-object v6

    .line 67
    invoke-static {v6, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_0

    .line 73
    goto :goto_2

    .line 74
    :cond_0
    add-int/lit8 v14, v14, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move-object v15, v11

    .line 78
    :goto_2
    check-cast v15, Landroidx/compose/ui/input/pointer/p;

    .line 80
    if-eqz v15, :cond_5

    .line 82
    invoke-virtual {v15}, Landroidx/compose/ui/input/pointer/p;->o()V

    .line 85
    invoke-virtual {v15}, Landroidx/compose/ui/input/pointer/p;->m()Lt0/f;

    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v4, v1, v2}, Lt0/f;->a(J)Z

    .line 92
    if-eqz p4, :cond_3

    .line 94
    iget-object v4, v0, Landroidx/compose/ui/input/pointer/f;->h:Landroidx/collection/h2;

    .line 96
    invoke-virtual {v4, v1, v2}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 99
    move-result-object v6

    .line 100
    if-nez v6, :cond_2

    .line 102
    new-instance v6, Landroidx/collection/n2;

    .line 104
    const/4 v10, 0x1

    .line 105
    invoke-direct {v6, v7, v10, v11}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 108
    invoke-virtual {v4, v1, v2, v6}, Landroidx/collection/h2;->j0(JLjava/lang/Object;)V

    .line 111
    :cond_2
    check-cast v6, Landroidx/collection/n2;

    .line 113
    invoke-virtual {v6, v15}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 116
    :cond_3
    move-object v4, v15

    .line 117
    :cond_4
    const/4 v13, 0x1

    .line 118
    goto :goto_5

    .line 119
    :cond_5
    move v9, v7

    .line 120
    :cond_6
    new-instance v6, Landroidx/compose/ui/input/pointer/p;

    .line 122
    invoke-direct {v6, v10}, Landroidx/compose/ui/input/pointer/p;-><init>(Landroidx/compose/ui/g0$d;)V

    .line 125
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/p;->m()Lt0/f;

    .line 128
    move-result-object v10

    .line 129
    invoke-virtual {v10, v1, v2}, Lt0/f;->a(J)Z

    .line 132
    if-eqz p4, :cond_8

    .line 134
    iget-object v10, v0, Landroidx/compose/ui/input/pointer/f;->h:Landroidx/collection/h2;

    .line 136
    invoke-virtual {v10, v1, v2}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 139
    move-result-object v12

    .line 140
    if-nez v12, :cond_7

    .line 142
    new-instance v12, Landroidx/collection/n2;

    .line 144
    const/4 v13, 0x1

    .line 145
    invoke-direct {v12, v7, v13, v11}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 148
    invoke-virtual {v10, v1, v2, v12}, Landroidx/collection/h2;->j0(JLjava/lang/Object;)V

    .line 151
    goto :goto_3

    .line 152
    :cond_7
    const/4 v13, 0x1

    .line 153
    :goto_3
    check-cast v12, Landroidx/collection/n2;

    .line 155
    invoke-virtual {v12, v6}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 158
    goto :goto_4

    .line 159
    :cond_8
    const/4 v13, 0x1

    .line 160
    :goto_4
    invoke-virtual {v4}, Landroidx/compose/ui/input/pointer/q;->g()Landroidx/compose/runtime/collection/d;

    .line 163
    move-result-object v4

    .line 164
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 167
    move-object v4, v6

    .line 168
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 170
    goto/16 :goto_0

    .line 172
    :cond_9
    if-eqz p4, :cond_d

    .line 174
    iget-object v1, v0, Landroidx/compose/ui/input/pointer/f;->h:Landroidx/collection/h2;

    .line 176
    iget-object v2, v1, Landroidx/collection/e1;->b:[J

    .line 178
    iget-object v3, v1, Landroidx/collection/e1;->c:[Ljava/lang/Object;

    .line 180
    iget-object v1, v1, Landroidx/collection/e1;->a:[J

    .line 182
    array-length v4, v1

    .line 183
    add-int/lit8 v4, v4, -0x2

    .line 185
    if-ltz v4, :cond_d

    .line 187
    move v5, v7

    .line 188
    :goto_6
    aget-wide v8, v1, v5

    .line 190
    not-long v10, v8

    .line 191
    const/4 v6, 0x7

    .line 192
    shl-long/2addr v10, v6

    .line 193
    and-long/2addr v10, v8

    .line 194
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 199
    and-long/2addr v10, v12

    .line 200
    cmp-long v6, v10, v12

    .line 202
    if-eqz v6, :cond_c

    .line 204
    sub-int v6, v5, v4

    .line 206
    not-int v6, v6

    .line 207
    ushr-int/lit8 v6, v6, 0x1f

    .line 209
    const/16 v10, 0x8

    .line 211
    rsub-int/lit8 v6, v6, 0x8

    .line 213
    move v11, v7

    .line 214
    :goto_7
    if-ge v11, v6, :cond_b

    .line 216
    const-wide/16 v12, 0xff

    .line 218
    and-long/2addr v12, v8

    .line 219
    const-wide/16 v14, 0x80

    .line 221
    cmp-long v12, v12, v14

    .line 223
    if-gez v12, :cond_a

    .line 225
    shl-int/lit8 v12, v5, 0x3

    .line 227
    add-int/2addr v12, v11

    .line 228
    aget-wide v13, v2, v12

    .line 230
    aget-object v12, v3, v12

    .line 232
    check-cast v12, Landroidx/collection/n2;

    .line 234
    invoke-direct {v0, v13, v14, v12}, Landroidx/compose/ui/input/pointer/f;->i(JLandroidx/collection/n2;)V

    .line 237
    :cond_a
    shr-long/2addr v8, v10

    .line 238
    add-int/lit8 v11, v11, 0x1

    .line 240
    goto :goto_7

    .line 241
    :cond_b
    if-ne v6, v10, :cond_d

    .line 243
    :cond_c
    if-eq v5, v4, :cond_d

    .line 245
    add-int/lit8 v5, v5, 0x1

    .line 247
    goto :goto_6

    .line 248
    :cond_d
    iget-object v1, v0, Landroidx/compose/ui/input/pointer/f;->h:Landroidx/collection/h2;

    .line 250
    invoke-virtual {v1}, Landroidx/collection/h2;->P()V

    .line 253
    return-void
.end method

.method public final d()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f;->d:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/f;->d:Z

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/q;->c()V

    .line 14
    return-void
.end method

.method public final e(Landroidx/compose/ui/input/pointer/h;Z)Z
    .locals 5
    .param p1    # Landroidx/compose/ui/input/pointer/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/f;->a:Landroidx/compose/ui/layout/j0;

    .line 9
    invoke-virtual {v0, v1, v2, p1, p2}, Landroidx/compose/ui/input/pointer/q;->a(Landroidx/collection/i1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/input/pointer/h;Z)Z

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 16
    return v1

    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/f;->b:Z

    .line 20
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/h;->b()Landroidx/collection/i1;

    .line 25
    move-result-object v3

    .line 26
    iget-object v4, p0, Landroidx/compose/ui/input/pointer/f;->a:Landroidx/compose/ui/layout/j0;

    .line 28
    invoke-virtual {v2, v3, v4, p1, p2}, Landroidx/compose/ui/input/pointer/q;->f(Landroidx/collection/i1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/input/pointer/h;Z)Z

    .line 31
    move-result p2

    .line 32
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 34
    invoke-virtual {v2, p1}, Landroidx/compose/ui/input/pointer/q;->e(Landroidx/compose/ui/input/pointer/h;)Z

    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_2

    .line 40
    if-eqz p2, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move v0, v1

    .line 44
    :cond_2
    :goto_0
    iput-boolean v1, p0, Landroidx/compose/ui/input/pointer/f;->b:Z

    .line 46
    iget-boolean p1, p0, Landroidx/compose/ui/input/pointer/f;->e:Z

    .line 48
    if-eqz p1, :cond_4

    .line 50
    iput-boolean v1, p0, Landroidx/compose/ui/input/pointer/f;->e:Z

    .line 52
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/f;->f:Landroidx/collection/n2;

    .line 54
    iget p1, p1, Landroidx/collection/z2;->b:I

    .line 56
    move p2, v1

    .line 57
    :goto_1
    if-ge p2, p1, :cond_3

    .line 59
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/f;->f:Landroidx/collection/n2;

    .line 61
    invoke-virtual {v2, p2}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Landroidx/compose/ui/g0$d;

    .line 67
    invoke-direct {p0, v2}, Landroidx/compose/ui/input/pointer/f;->j(Landroidx/compose/ui/g0$d;)V

    .line 70
    add-int/lit8 p2, p2, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/f;->f:Landroidx/collection/n2;

    .line 75
    invoke-virtual {p1}, Landroidx/collection/n2;->l0()V

    .line 78
    :cond_4
    iget-boolean p1, p0, Landroidx/compose/ui/input/pointer/f;->c:Z

    .line 80
    if-eqz p1, :cond_5

    .line 82
    iput-boolean v1, p0, Landroidx/compose/ui/input/pointer/f;->c:Z

    .line 84
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f;->h()V

    .line 87
    :cond_5
    iget-boolean p1, p0, Landroidx/compose/ui/input/pointer/f;->d:Z

    .line 89
    if-eqz p1, :cond_6

    .line 91
    iput-boolean v1, p0, Landroidx/compose/ui/input/pointer/f;->d:Z

    .line 93
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f;->d()V

    .line 96
    :cond_6
    return v0
.end method

.method public final g()Landroidx/compose/ui/input/pointer/q;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 3
    return-object v0
.end method

.method public final h()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/f;->c:Z

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f;->g:Landroidx/compose/ui/input/pointer/q;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/q;->d()V

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f;->d()V

    .line 17
    return-void
.end method
