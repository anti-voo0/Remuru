.class public final Landroidx/compose/animation/core/f5;
.super Ljava/lang/Object;
.source "VectorizedAnimationSpec.kt"

# interfaces
.implements Landroidx/compose/animation/core/z4;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroidx/compose/animation/core/v;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/core/z4<",
        "TV;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n1#1,1038:1\n216#2,2:1039\n216#2,2:1041\n65#3:1043\n65#3:1044\n65#3:1045\n70#3:1047\n71#4:1046\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n*L\n246#1:1039,2\n259#1:1041,2\n301#1:1043\n304#1:1044\n335#1:1045\n469#1:1047\n418#1:1046\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0010\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0010\u0014\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003B;\u0008\u0016\u0012\u001e\u0010\u0008\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u000b\u0010\u000cBE\u0008\u0000\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0012\u0010\u0008\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00100\u000f\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u000b\u0010\u0014J\'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\'\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008$\u0010%J/\u0010(\u001a\u00028\u00002\u0006\u0010\'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008(\u0010)J/\u0010*\u001a\u00028\u00002\u0006\u0010\'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008*\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R \u0010\u0008\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00100\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u001a\u0010\t\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u0008+\u00101R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00082\u00100\u001a\u0004\u00083\u00101R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00100R\u0016\u00109\u001a\u0002078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010>R\u0018\u0010D\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010>R\u0016\u0010F\u001a\u00020:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010<R\u0016\u0010G\u001a\u00020:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010<R\u0016\u0010J\u001a\u00020H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010I\u00a8\u0006K"
    }
    d2 = {
        "Landroidx/compose/animation/core/f5;",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/z4;",
        "",
        "",
        "Lkotlin/Pair;",
        "Landroidx/compose/animation/core/l0;",
        "keyframes",
        "durationMillis",
        "delayMillis",
        "<init>",
        "(Ljava/util/Map;II)V",
        "Landroidx/collection/m0;",
        "timestamps",
        "Landroidx/collection/q0;",
        "Landroidx/compose/animation/core/e5;",
        "defaultEasing",
        "Landroidx/compose/animation/core/a0;",
        "initialArcMode",
        "(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "initialValue",
        "targetValue",
        "initialVelocity",
        "",
        "q",
        "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V",
        "timeMillis",
        "",
        "o",
        "(I)F",
        "index",
        "",
        "asFraction",
        "p",
        "(IIZ)F",
        "n",
        "(I)I",
        "",
        "playTimeNanos",
        "i",
        "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;",
        "g",
        "a",
        "Landroidx/collection/m0;",
        "b",
        "Landroidx/collection/q0;",
        "c",
        "I",
        "()I",
        "d",
        "k",
        "e",
        "Landroidx/compose/animation/core/l0;",
        "f",
        "",
        "[I",
        "modes",
        "",
        "h",
        "[F",
        "times",
        "Landroidx/compose/animation/core/v;",
        "valueVector",
        "j",
        "velocityVector",
        "lastInitialValue",
        "l",
        "lastTargetValue",
        "m",
        "posArray",
        "slopeArray",
        "Landroidx/compose/animation/core/b0;",
        "Landroidx/compose/animation/core/b0;",
        "arcSpline",
        "animation-core"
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
        "SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n1#1,1038:1\n216#2,2:1039\n216#2,2:1041\n65#3:1043\n65#3:1044\n65#3:1045\n70#3:1047\n71#4:1046\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n*L\n246#1:1039,2\n259#1:1041,2\n301#1:1043\n304#1:1044\n335#1:1045\n469#1:1047\n418#1:1046\n*E\n"
    }
.end annotation


# static fields
.field public static final p:I = 0x8


# instance fields
.field private final a:Landroidx/collection/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q0<",
            "Landroidx/compose/animation/core/e5<",
            "TV;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I

.field private final d:I

.field private final e:Landroidx/compose/animation/core/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:I

.field private g:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private o:Landroidx/compose/animation/core/b0;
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

.method private constructor <init>(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/m0;",
            "Landroidx/collection/q0<",
            "Landroidx/compose/animation/core/e5<",
            "TV;>;>;II",
            "Landroidx/compose/animation/core/l0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 4
    iput-object p2, p0, Landroidx/compose/animation/core/f5;->b:Landroidx/collection/q0;

    .line 5
    iput p3, p0, Landroidx/compose/animation/core/f5;->c:I

    .line 6
    iput p4, p0, Landroidx/compose/animation/core/f5;->d:I

    .line 7
    iput-object p5, p0, Landroidx/compose/animation/core/f5;->e:Landroidx/compose/animation/core/l0;

    .line 8
    iput p6, p0, Landroidx/compose/animation/core/f5;->f:I

    .line 9
    invoke-static {}, Landroidx/compose/animation/core/x4;->d()[I

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/animation/core/f5;->g:[I

    .line 10
    invoke-static {}, Landroidx/compose/animation/core/x4;->c()[F

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/animation/core/f5;->h:[F

    .line 11
    invoke-static {}, Landroidx/compose/animation/core/x4;->c()[F

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/animation/core/f5;->m:[F

    .line 12
    invoke-static {}, Landroidx/compose/animation/core/x4;->c()[F

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/animation/core/f5;->n:[F

    .line 13
    invoke-static {}, Landroidx/compose/animation/core/x4;->b()Landroidx/compose/animation/core/b0;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/animation/core/f5;-><init>(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;II)V
    .locals 8
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Lkotlin/Pair<",
            "+TV;+",
            "Landroidx/compose/animation/core/l0;",
            ">;>;II)V"
        }
    .end annotation

    .prologue
    .line 15
    new-instance v1, Landroidx/collection/y1;

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v0

    add-int/lit8 v0, v0, 0x2

    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, v0, v2}, Landroidx/collection/m0;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 17
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 18
    invoke-virtual {v1, v3}, Landroidx/collection/y1;->b0(I)Z

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {p1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 20
    invoke-virtual {v1, v0, v0}, Landroidx/collection/y1;->a0(II)V

    .line 21
    :cond_1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {p1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    .line 22
    invoke-virtual {v1, p2}, Landroidx/collection/y1;->b0(I)Z

    .line 23
    :cond_2
    invoke-virtual {v1}, Landroidx/collection/y1;->x0()V

    move-object v3, v2

    .line 24
    new-instance v2, Landroidx/collection/a2;

    const/4 v4, 0x1

    invoke-direct {v2, v0, v4, v3}, Landroidx/collection/a2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    .line 26
    new-instance v5, Landroidx/compose/animation/core/e5;

    .line 27
    invoke-virtual {v0}, Lkotlin/Pair;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/compose/animation/core/v;

    .line 28
    invoke-virtual {v0}, Lkotlin/Pair;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/animation/core/l0;

    .line 29
    sget-object v7, Landroidx/compose/animation/core/a0;->b:Landroidx/compose/animation/core/a0$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/animation/core/a0;->c()I

    move-result v7

    .line 31
    invoke-direct {v5, v6, v0, v7, v3}, Landroidx/compose/animation/core/e5;-><init>(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 32
    invoke-virtual {v2, v4, v5}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    goto :goto_1

    .line 33
    :cond_3
    invoke-static {}, Landroidx/compose/animation/core/v0;->e()Landroidx/compose/animation/core/l0;

    move-result-object v5

    .line 34
    sget-object p1, Landroidx/compose/animation/core/a0;->b:Landroidx/compose/animation/core/a0$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/animation/core/a0;->c()I

    move-result v6

    move-object v0, p0

    move v3, p2

    move v4, p3

    .line 36
    invoke-direct/range {v0 .. v6}, Landroidx/compose/animation/core/f5;-><init>(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 14
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/animation/core/f5;-><init>(Ljava/util/Map;II)V

    return-void
.end method

.method private final n(I)I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 3
    const/4 v4, 0x6

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move v1, p1

    .line 8
    invoke-static/range {v0 .. v5}, Landroidx/collection/m0;->f(Landroidx/collection/m0;IIIILjava/lang/Object;)I

    .line 11
    move-result p1

    .line 12
    const/4 v0, -0x1

    .line 13
    if-ge p1, v0, :cond_0

    .line 15
    add-int/lit8 p1, p1, 0x2

    .line 17
    neg-int p1, p1

    .line 18
    :cond_0
    return p1
.end method

.method private final o(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/f5;->n(I)I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, p1, v1}, Landroidx/compose/animation/core/f5;->p(IIZ)F

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method private final p(IIZ)F
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 3
    iget v1, v0, Landroidx/collection/m0;->b:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    const-wide/16 v2, 0x3e8

    .line 9
    if-lt p1, v1, :cond_0

    .line 11
    int-to-float p1, p2

    .line 12
    :goto_0
    long-to-float p2, v2

    .line 13
    div-float/2addr p1, p2

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/collection/m0;->w(I)I

    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 21
    add-int/lit8 p1, p1, 0x1

    .line 23
    invoke-virtual {v1, p1}, Landroidx/collection/m0;->w(I)I

    .line 26
    move-result p1

    .line 27
    if-ne p2, v0, :cond_1

    .line 29
    int-to-float p1, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sub-int/2addr p1, v0

    .line 32
    iget-object v1, p0, Landroidx/compose/animation/core/f5;->b:Landroidx/collection/q0;

    .line 34
    invoke-virtual {v1, v0}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroidx/compose/animation/core/e5;

    .line 40
    if-eqz v1, :cond_2

    .line 42
    invoke-virtual {v1}, Landroidx/compose/animation/core/e5;->g()Landroidx/compose/animation/core/l0;

    .line 45
    move-result-object v1

    .line 46
    if-nez v1, :cond_3

    .line 48
    :cond_2
    iget-object v1, p0, Landroidx/compose/animation/core/f5;->e:Landroidx/compose/animation/core/l0;

    .line 50
    :cond_3
    sub-int/2addr p2, v0

    .line 51
    int-to-float p2, p2

    .line 52
    int-to-float p1, p1

    .line 53
    div-float/2addr p2, p1

    .line 54
    invoke-interface {v1, p2}, Landroidx/compose/animation/core/l0;->a(F)F

    .line 57
    move-result p2

    .line 58
    if-eqz p3, :cond_4

    .line 60
    return p2

    .line 61
    :cond_4
    mul-float/2addr p1, p2

    .line 62
    int-to-float p2, v0

    .line 63
    add-float/2addr p1, p2

    .line 64
    goto :goto_0
.end method

.method private final q(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TV;TV;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    .line 3
    invoke-static {}, Landroidx/compose/animation/core/x4;->b()Landroidx/compose/animation/core/b0;

    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    move v0, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    iget-object v1, p0, Landroidx/compose/animation/core/f5;->i:Landroidx/compose/animation/core/v;

    .line 16
    if-nez v1, :cond_5

    .line 18
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 21
    move-result-object v1

    .line 22
    iput-object v1, p0, Landroidx/compose/animation/core/f5;->i:Landroidx/compose/animation/core/v;

    .line 24
    invoke-virtual {p3}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 27
    move-result-object p3

    .line 28
    iput-object p3, p0, Landroidx/compose/animation/core/f5;->j:Landroidx/compose/animation/core/v;

    .line 30
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 32
    iget p3, p3, Landroidx/collection/m0;->b:I

    .line 34
    new-array v1, p3, [F

    .line 36
    move v4, v2

    .line 37
    :goto_1
    if-ge v4, p3, :cond_1

    .line 39
    iget-object v5, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 41
    invoke-virtual {v5, v4}, Landroidx/collection/m0;->w(I)I

    .line 44
    move-result v5

    .line 45
    int-to-float v5, v5

    .line 46
    const-wide/16 v6, 0x3e8

    .line 48
    long-to-float v6, v6

    .line 49
    div-float/2addr v5, v6

    .line 50
    aput v5, v1, v4

    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    iput-object v1, p0, Landroidx/compose/animation/core/f5;->h:[F

    .line 57
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 59
    iget p3, p3, Landroidx/collection/m0;->b:I

    .line 61
    new-array v1, p3, [I

    .line 63
    move v4, v2

    .line 64
    :goto_2
    if-ge v4, p3, :cond_4

    .line 66
    iget-object v5, p0, Landroidx/compose/animation/core/f5;->b:Landroidx/collection/q0;

    .line 68
    iget-object v6, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 70
    invoke-virtual {v6, v4}, Landroidx/collection/m0;->w(I)I

    .line 73
    move-result v6

    .line 74
    invoke-virtual {v5, v6}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Landroidx/compose/animation/core/e5;

    .line 80
    if-eqz v5, :cond_2

    .line 82
    invoke-virtual {v5}, Landroidx/compose/animation/core/e5;->f()I

    .line 85
    move-result v5

    .line 86
    goto :goto_3

    .line 87
    :cond_2
    iget v5, p0, Landroidx/compose/animation/core/f5;->f:I

    .line 89
    :goto_3
    sget-object v6, Landroidx/compose/animation/core/a0;->b:Landroidx/compose/animation/core/a0$a;

    .line 91
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {}, Landroidx/compose/animation/core/a0;->c()I

    .line 97
    move-result v6

    .line 98
    if-ne v5, v6, :cond_3

    .line 100
    goto :goto_4

    .line 101
    :cond_3
    move v0, v3

    .line 102
    :goto_4
    aput v5, v1, v4

    .line 104
    add-int/lit8 v4, v4, 0x1

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    iput-object v1, p0, Landroidx/compose/animation/core/f5;->g:[I

    .line 109
    :cond_5
    if-nez v0, :cond_6

    .line 111
    goto :goto_5

    .line 112
    :cond_6
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    .line 114
    invoke-static {}, Landroidx/compose/animation/core/x4;->b()Landroidx/compose/animation/core/b0;

    .line 117
    move-result-object v0

    .line 118
    if-eq p3, v0, :cond_8

    .line 120
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->k:Landroidx/compose/animation/core/v;

    .line 122
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    move-result p3

    .line 126
    if-eqz p3, :cond_8

    .line 128
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->l:Landroidx/compose/animation/core/v;

    .line 130
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    move-result p3

    .line 134
    if-nez p3, :cond_7

    .line 136
    goto :goto_6

    .line 137
    :cond_7
    :goto_5
    return-void

    .line 138
    :cond_8
    :goto_6
    iput-object p1, p0, Landroidx/compose/animation/core/f5;->k:Landroidx/compose/animation/core/v;

    .line 140
    iput-object p2, p0, Landroidx/compose/animation/core/f5;->l:Landroidx/compose/animation/core/v;

    .line 142
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->b()I

    .line 145
    move-result p3

    .line 146
    rem-int/lit8 p3, p3, 0x2

    .line 148
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->b()I

    .line 151
    move-result v0

    .line 152
    add-int/2addr v0, p3

    .line 153
    new-array p3, v0, [F

    .line 155
    iput-object p3, p0, Landroidx/compose/animation/core/f5;->m:[F

    .line 157
    new-array p3, v0, [F

    .line 159
    iput-object p3, p0, Landroidx/compose/animation/core/f5;->n:[F

    .line 161
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 163
    iget p3, p3, Landroidx/collection/m0;->b:I

    .line 165
    new-array v1, p3, [[F

    .line 167
    move v3, v2

    .line 168
    :goto_7
    if-ge v3, p3, :cond_d

    .line 170
    iget-object v4, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 172
    invoke-virtual {v4, v3}, Landroidx/collection/m0;->w(I)I

    .line 175
    move-result v4

    .line 176
    iget-object v5, p0, Landroidx/compose/animation/core/f5;->b:Landroidx/collection/q0;

    .line 178
    invoke-virtual {v5, v4}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 181
    move-result-object v5

    .line 182
    check-cast v5, Landroidx/compose/animation/core/e5;

    .line 184
    if-nez v4, :cond_9

    .line 186
    if-nez v5, :cond_9

    .line 188
    new-array v4, v0, [F

    .line 190
    move v5, v2

    .line 191
    :goto_8
    if-ge v5, v0, :cond_c

    .line 193
    invoke-virtual {p1, v5}, Landroidx/compose/animation/core/v;->a(I)F

    .line 196
    move-result v6

    .line 197
    aput v6, v4, v5

    .line 199
    add-int/lit8 v5, v5, 0x1

    .line 201
    goto :goto_8

    .line 202
    :cond_9
    iget v6, p0, Landroidx/compose/animation/core/f5;->c:I

    .line 204
    if-ne v4, v6, :cond_a

    .line 206
    if-nez v5, :cond_a

    .line 208
    new-array v4, v0, [F

    .line 210
    move v5, v2

    .line 211
    :goto_9
    if-ge v5, v0, :cond_c

    .line 213
    invoke-virtual {p2, v5}, Landroidx/compose/animation/core/v;->a(I)F

    .line 216
    move-result v6

    .line 217
    aput v6, v4, v5

    .line 219
    add-int/lit8 v5, v5, 0x1

    .line 221
    goto :goto_9

    .line 222
    :cond_a
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 225
    invoke-virtual {v5}, Landroidx/compose/animation/core/e5;->h()Landroidx/compose/animation/core/v;

    .line 228
    move-result-object v4

    .line 229
    new-array v5, v0, [F

    .line 231
    move v6, v2

    .line 232
    :goto_a
    if-ge v6, v0, :cond_b

    .line 234
    invoke-virtual {v4, v6}, Landroidx/compose/animation/core/v;->a(I)F

    .line 237
    move-result v7

    .line 238
    aput v7, v5, v6

    .line 240
    add-int/lit8 v6, v6, 0x1

    .line 242
    goto :goto_a

    .line 243
    :cond_b
    move-object v4, v5

    .line 244
    :cond_c
    aput-object v4, v1, v3

    .line 246
    add-int/lit8 v3, v3, 0x1

    .line 248
    goto :goto_7

    .line 249
    :cond_d
    new-instance p1, Landroidx/compose/animation/core/b0;

    .line 251
    iget-object p2, p0, Landroidx/compose/animation/core/f5;->g:[I

    .line 253
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->h:[F

    .line 255
    invoke-direct {p1, p2, p3, v1}, Landroidx/compose/animation/core/b0;-><init>([I[F[[F)V

    .line 258
    iput-object p1, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    .line 260
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/f5;->c:I

    .line 3
    return v0
.end method

.method public g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 11
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v5, p5

    .line 3
    const-wide/32 v6, 0xf4240

    .line 6
    div-long/2addr p1, v6

    .line 7
    invoke-static {p0, p1, p2}, Landroidx/compose/animation/core/x4;->e(Landroidx/compose/animation/core/z4;J)J

    .line 10
    move-result-wide p1

    .line 11
    const-wide/16 v0, 0x0

    .line 13
    cmp-long v0, p1, v0

    .line 15
    if-gez v0, :cond_0

    .line 17
    return-object v5

    .line 18
    :cond_0
    invoke-direct {p0, p3, p4, v5}, Landroidx/compose/animation/core/f5;->q(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V

    .line 21
    iget-object v8, p0, Landroidx/compose/animation/core/f5;->j:Landroidx/compose/animation/core/v;

    .line 23
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 26
    iget-object v0, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    .line 28
    invoke-static {}, Landroidx/compose/animation/core/x4;->b()Landroidx/compose/animation/core/b0;

    .line 31
    move-result-object v1

    .line 32
    const/4 v9, 0x0

    .line 33
    if-eq v0, v1, :cond_1

    .line 35
    long-to-int p1, p1

    .line 36
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/f5;->o(I)F

    .line 39
    move-result p1

    .line 40
    iget-object p2, p0, Landroidx/compose/animation/core/f5;->n:[F

    .line 42
    iget-object v0, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    .line 44
    invoke-virtual {v0, p1, p2}, Landroidx/compose/animation/core/b0;->b(F[F)V

    .line 47
    array-length p1, p2

    .line 48
    :goto_0
    if-ge v9, p1, :cond_2

    .line 50
    aget v0, p2, v9

    .line 52
    invoke-virtual {v8, v9, v0}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 55
    add-int/lit8 v9, v9, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const-wide/16 v0, 0x1

    .line 60
    sub-long v0, p1, v0

    .line 62
    mul-long v1, v0, v6

    .line 64
    move-object v0, p0

    .line 65
    move-object v3, p3

    .line 66
    move-object v4, p4

    .line 67
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/animation/core/f5;->i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 70
    move-result-object v10

    .line 71
    mul-long v1, p1, v6

    .line 73
    move-object v0, p0

    .line 74
    move-object v3, p3

    .line 75
    move-object v4, p4

    .line 76
    move-object/from16 v5, p5

    .line 78
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/animation/core/f5;->i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {v10}, Landroidx/compose/animation/core/v;->b()I

    .line 85
    move-result p2

    .line 86
    :goto_1
    if-ge v9, p2, :cond_2

    .line 88
    invoke-virtual {v10, v9}, Landroidx/compose/animation/core/v;->a(I)F

    .line 91
    move-result v0

    .line 92
    invoke-virtual {p1, v9}, Landroidx/compose/animation/core/v;->a(I)F

    .line 95
    move-result v1

    .line 96
    sub-float/2addr v0, v1

    .line 97
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 99
    mul-float/2addr v0, v1

    .line 100
    invoke-virtual {v8, v9, v0}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 103
    add-int/lit8 v9, v9, 0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_2
    return-object v8
.end method

.method public i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 5
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/32 v0, 0xf4240

    .line 4
    div-long/2addr p1, v0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/compose/animation/core/x4;->e(Landroidx/compose/animation/core/z4;J)J

    .line 8
    move-result-wide p1

    .line 9
    long-to-int p1, p1

    .line 10
    iget-object p2, p0, Landroidx/compose/animation/core/f5;->b:Landroidx/collection/q0;

    .line 12
    invoke-virtual {p2, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroidx/compose/animation/core/e5;

    .line 18
    if-eqz p2, :cond_0

    .line 20
    invoke-virtual {p2}, Landroidx/compose/animation/core/e5;->h()Landroidx/compose/animation/core/v;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    iget p2, p0, Landroidx/compose/animation/core/f5;->c:I

    .line 27
    if-lt p1, p2, :cond_1

    .line 29
    return-object p4

    .line 30
    :cond_1
    if-gtz p1, :cond_2

    .line 32
    return-object p3

    .line 33
    :cond_2
    invoke-direct {p0, p3, p4, p5}, Landroidx/compose/animation/core/f5;->q(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V

    .line 36
    iget-object p2, p0, Landroidx/compose/animation/core/f5;->i:Landroidx/compose/animation/core/v;

    .line 38
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 41
    iget-object p5, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    .line 43
    invoke-static {}, Landroidx/compose/animation/core/x4;->b()Landroidx/compose/animation/core/b0;

    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x0

    .line 48
    if-eq p5, v0, :cond_3

    .line 50
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/f5;->o(I)F

    .line 53
    move-result p1

    .line 54
    iget-object p3, p0, Landroidx/compose/animation/core/f5;->m:[F

    .line 56
    iget-object p4, p0, Landroidx/compose/animation/core/f5;->o:Landroidx/compose/animation/core/b0;

    .line 58
    invoke-virtual {p4, p1, p3}, Landroidx/compose/animation/core/b0;->a(F[F)V

    .line 61
    array-length p1, p3

    .line 62
    :goto_0
    if-ge v1, p1, :cond_8

    .line 64
    aget p4, p3, v1

    .line 66
    invoke-virtual {p2, v1, p4}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 69
    add-int/lit8 v1, v1, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/f5;->n(I)I

    .line 75
    move-result p5

    .line 76
    const/4 v0, 0x1

    .line 77
    invoke-direct {p0, p5, p1, v0}, Landroidx/compose/animation/core/f5;->p(IIZ)F

    .line 80
    move-result p1

    .line 81
    iget-object v2, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 83
    invoke-virtual {v2, p5}, Landroidx/collection/m0;->w(I)I

    .line 86
    move-result v2

    .line 87
    iget-object v3, p0, Landroidx/compose/animation/core/f5;->b:Landroidx/collection/q0;

    .line 89
    invoke-virtual {v3, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Landroidx/compose/animation/core/e5;

    .line 95
    if-eqz v2, :cond_5

    .line 97
    invoke-virtual {v2}, Landroidx/compose/animation/core/e5;->h()Landroidx/compose/animation/core/v;

    .line 100
    move-result-object v2

    .line 101
    if-nez v2, :cond_4

    .line 103
    goto :goto_1

    .line 104
    :cond_4
    move-object p3, v2

    .line 105
    :cond_5
    :goto_1
    iget-object v2, p0, Landroidx/compose/animation/core/f5;->a:Landroidx/collection/m0;

    .line 107
    add-int/2addr p5, v0

    .line 108
    invoke-virtual {v2, p5}, Landroidx/collection/m0;->w(I)I

    .line 111
    move-result p5

    .line 112
    iget-object v2, p0, Landroidx/compose/animation/core/f5;->b:Landroidx/collection/q0;

    .line 114
    invoke-virtual {v2, p5}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 117
    move-result-object p5

    .line 118
    check-cast p5, Landroidx/compose/animation/core/e5;

    .line 120
    if-eqz p5, :cond_7

    .line 122
    invoke-virtual {p5}, Landroidx/compose/animation/core/e5;->h()Landroidx/compose/animation/core/v;

    .line 125
    move-result-object p5

    .line 126
    if-nez p5, :cond_6

    .line 128
    goto :goto_2

    .line 129
    :cond_6
    move-object p4, p5

    .line 130
    :cond_7
    :goto_2
    invoke-virtual {p2}, Landroidx/compose/animation/core/v;->b()I

    .line 133
    move-result p5

    .line 134
    :goto_3
    if-ge v1, p5, :cond_8

    .line 136
    invoke-virtual {p3, v1}, Landroidx/compose/animation/core/v;->a(I)F

    .line 139
    move-result v2

    .line 140
    invoke-virtual {p4, v1}, Landroidx/compose/animation/core/v;->a(I)F

    .line 143
    move-result v3

    .line 144
    int-to-float v4, v0

    .line 145
    sub-float/2addr v4, p1

    .line 146
    mul-float/2addr v4, v2

    .line 147
    mul-float/2addr v3, p1

    .line 148
    add-float/2addr v3, v4

    .line 149
    invoke-virtual {p2, v1, v3}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 152
    add-int/lit8 v1, v1, 0x1

    .line 154
    goto :goto_3

    .line 155
    :cond_8
    return-object p2
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/f5;->d:I

    .line 3
    return v0
.end method
