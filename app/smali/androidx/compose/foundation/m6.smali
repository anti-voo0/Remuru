.class public final Landroidx/compose/foundation/m6;
.super Ljava/lang/Object;
.source "Scroll.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/b5;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/m6$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,521:1\n78#2:522\n111#2,2:523\n78#2:532\n111#2,2:533\n78#2:535\n111#2,2:536\n614#3,7:525\n85#4:538\n85#4:539\n27#5:540\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n*L\n93#1:522\n93#1:523,2\n112#1:532\n112#1:533,2\n127#1:535\n127#1:536,2\n101#1:525,7\n174#1:538\n176#1:539\n144#1:540\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u00016\u0008\u0007\u0018\u0000 K2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\'\u0010\u000e\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u0008\u00a2\u0006\u0002\u0008\rH\u0096@\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0016H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028G@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\u0005R+\u0010$\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028F@@X\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u001e\u001a\u0004\u0008\"\u0010 \"\u0004\u0008#\u0010\u0005R+\u0010\'\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u001e\u001a\u0004\u0008%\u0010 \"\u0004\u0008&\u0010\u0005R\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010\u001eR\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010\"R\u0014\u00105\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u001b\u0010>\u001a\u00020:8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u00083\u0010=R\u001b\u0010A\u001a\u00020:8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008?\u0010<\u001a\u0004\u0008@\u0010=R$\u0010E\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u00028F@@X\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008C\u0010 \"\u0004\u0008D\u0010\u0005R\u0011\u0010I\u001a\u00020F8F\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010HR\u0014\u0010J\u001a\u00020:8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010=R\u0014\u0010L\u001a\u00020:8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010=R\u0014\u0010M\u001a\u00020:8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u0010=R\u0016\u0010Q\u001a\u0004\u0018\u00010N8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010P\u00a8\u0006R"
    }
    d2 = {
        "Landroidx/compose/foundation/m6;",
        "Landroidx/compose/foundation/gestures/b5;",
        "",
        "initial",
        "<init>",
        "(I)V",
        "Landroidx/compose/foundation/z4;",
        "scrollPriority",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/gestures/d4;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "c",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "delta",
        "b",
        "(F)F",
        "value",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "w",
        "(ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "G",
        "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "<set-?>",
        "a",
        "Landroidx/compose/runtime/c5;",
        "E",
        "()I",
        "K",
        "F",
        "L",
        "viewportSize",
        "A",
        "I",
        "contentSize",
        "Landroidx/compose/foundation/interaction/j;",
        "d",
        "Landroidx/compose/foundation/interaction/j;",
        "C",
        "()Landroidx/compose/foundation/interaction/j;",
        "internalInteractionSource",
        "Landroidx/compose/runtime/c5;",
        "e",
        "_maxValueState",
        "f",
        "accumulator",
        "g",
        "Landroidx/compose/foundation/gestures/b5;",
        "scrollableState",
        "androidx/compose/foundation/m6$b",
        "h",
        "Landroidx/compose/foundation/m6$b;",
        "_scrollIndicatorState",
        "",
        "i",
        "Landroidx/compose/runtime/d9;",
        "()Z",
        "canScrollForward",
        "j",
        "l",
        "canScrollBackward",
        "newMax",
        "D",
        "J",
        "maxValue",
        "Landroidx/compose/foundation/interaction/h;",
        "B",
        "()Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "isScrollInProgress",
        "k",
        "lastScrolledForward",
        "lastScrolledBackward",
        "Landroidx/compose/foundation/z5;",
        "n",
        "()Landroidx/compose/foundation/z5;",
        "scrollIndicatorState",
        "foundation"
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
        "SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,521:1\n78#2:522\n111#2,2:523\n78#2:532\n111#2,2:533\n78#2:535\n111#2,2:536\n614#3,7:525\n85#4:538\n85#4:539\n27#5:540\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n*L\n93#1:522\n93#1:523,2\n112#1:532\n112#1:533,2\n127#1:535\n127#1:536,2\n101#1:525,7\n174#1:538\n176#1:539\n144#1:540\n*E\n"
    }
.end annotation


# static fields
.field public static final k:Landroidx/compose/foundation/m6$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final l:I

.field private static final m:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/foundation/m6;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:F

.field private final g:Landroidx/compose/foundation/gestures/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/foundation/m6$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/m6$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/m6;->k:Landroidx/compose/foundation/m6$a;

    .line 8
    new-instance v0, Landroidx/compose/foundation/k6;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/foundation/l6;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/foundation/m6;->m:Landroidx/compose/runtime/saveable/d0;

    .line 24
    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/compose/foundation/m6;->b:Landroidx/compose/runtime/c5;

    .line 17
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Landroidx/compose/foundation/m6;->c:Landroidx/compose/runtime/c5;

    .line 23
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Landroidx/compose/foundation/m6;->d:Landroidx/compose/foundation/interaction/j;

    .line 29
    const p1, 0x7fffffff

    .line 32
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Landroidx/compose/foundation/m6;->e:Landroidx/compose/runtime/c5;

    .line 38
    new-instance p1, Landroidx/compose/foundation/h6;

    .line 40
    invoke-direct {p1, p0}, Landroidx/compose/foundation/h6;-><init>(Landroidx/compose/foundation/m6;)V

    .line 43
    invoke-static {p1}, Landroidx/compose/foundation/gestures/d5;->b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/b5;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/compose/foundation/m6;->g:Landroidx/compose/foundation/gestures/b5;

    .line 49
    new-instance p1, Landroidx/compose/foundation/m6$b;

    .line 51
    invoke-direct {p1, p0}, Landroidx/compose/foundation/m6$b;-><init>(Landroidx/compose/foundation/m6;)V

    .line 54
    iput-object p1, p0, Landroidx/compose/foundation/m6;->h:Landroidx/compose/foundation/m6$b;

    .line 56
    new-instance p1, Landroidx/compose/foundation/i6;

    .line 58
    invoke-direct {p1, p0}, Landroidx/compose/foundation/i6;-><init>(Landroidx/compose/foundation/m6;)V

    .line 61
    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, Landroidx/compose/foundation/m6;->i:Landroidx/compose/runtime/d9;

    .line 67
    new-instance p1, Landroidx/compose/foundation/j6;

    .line 69
    invoke-direct {p1, p0}, Landroidx/compose/foundation/j6;-><init>(Landroidx/compose/foundation/m6;)V

    .line 72
    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Landroidx/compose/foundation/m6;->j:Landroidx/compose/runtime/d9;

    .line 78
    return-void
.end method

.method private static final H(Landroidx/compose/foundation/m6;F)F
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    add-float/2addr v0, p1

    .line 9
    iget v1, p0, Landroidx/compose/foundation/m6;->f:F

    .line 11
    add-float/2addr v0, v1

    .line 12
    iget-object v1, p0, Landroidx/compose/foundation/m6;->e:Landroidx/compose/runtime/c5;

    .line 14
    invoke-interface {v1}, Landroidx/compose/runtime/c5;->h()I

    .line 17
    move-result v1

    .line 18
    int-to-float v1, v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v0, v2, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 23
    move-result v1

    .line 24
    cmpg-float v0, v0, v1

    .line 26
    if-nez v0, :cond_0

    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 33
    invoke-interface {v2}, Landroidx/compose/runtime/b3;->h()I

    .line 36
    move-result v2

    .line 37
    int-to-float v2, v2

    .line 38
    sub-float/2addr v1, v2

    .line 39
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 42
    move-result v2

    .line 43
    iget-object v3, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 45
    invoke-interface {v3}, Landroidx/compose/runtime/b3;->h()I

    .line 48
    move-result v3

    .line 49
    add-int/2addr v3, v2

    .line 50
    invoke-direct {p0, v3}, Landroidx/compose/foundation/m6;->K(I)V

    .line 53
    int-to-float v2, v2

    .line 54
    sub-float v2, v1, v2

    .line 56
    iput v2, p0, Landroidx/compose/foundation/m6;->f:F

    .line 58
    if-nez v0, :cond_1

    .line 60
    return v1

    .line 61
    :cond_1
    return p1
.end method

.method private final K(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public static synthetic o(Landroidx/compose/foundation/m6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/m6;->y(Landroidx/compose/foundation/m6;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic p(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/m6;)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/m6;->t(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/m6;)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Landroidx/compose/foundation/m6;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/m6;->z(Landroidx/compose/foundation/m6;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static r(I)Landroidx/compose/foundation/m6;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/m6;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/m6;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static synthetic s(Landroidx/compose/foundation/m6;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/m6;->H(Landroidx/compose/foundation/m6;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final t(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/m6;)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p1, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final u(I)Landroidx/compose/foundation/m6;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/m6;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/m6;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static final synthetic v()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/m6;->m:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method

.method public static synthetic x(Landroidx/compose/foundation/m6;ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 7
    const/4 v4, 0x7

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    move-object p2, v0

    .line 16
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/m6;->w(ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static final y(Landroidx/compose/foundation/m6;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result p0

    .line 7
    if-lez p0, :cond_0

    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method private static final z(Landroidx/compose/foundation/m6;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Landroidx/compose/foundation/m6;->e:Landroidx/compose/runtime/c5;

    .line 9
    invoke-interface {p0}, Landroidx/compose/runtime/c5;->h()I

    .line 12
    move-result p0

    .line 13
    if-ge v0, p0, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method


# virtual methods
.method public final A()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->c:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final B()Landroidx/compose/foundation/interaction/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->d:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final C()Landroidx/compose/foundation/interaction/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->d:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final D()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->e:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/c5;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final E()I
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final F()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->b:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final G(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Float;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    sub-int/2addr p1, v0

    .line 8
    int-to-float p1, p1

    .line 9
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/z3;->e(Landroidx/compose/foundation/gestures/b5;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final I(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->c:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public final J(I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->e:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 17
    move-result-object v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 23
    move-result-object v3

    .line 24
    :try_start_0
    iget-object v4, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 26
    invoke-interface {v4}, Landroidx/compose/runtime/b3;->h()I

    .line 29
    move-result v4

    .line 30
    if-le v4, p1, :cond_1

    .line 32
    invoke-direct {p0, p1}, Landroidx/compose/foundation/m6;->K(I)V

    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 43
    return-void

    .line 44
    :goto_2
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 47
    throw p1
.end method

.method public final L(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->b:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->g:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->g:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/b5;->b(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/gestures/d4;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->g:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/foundation/gestures/b5;->c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->i:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->g:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->g:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->k()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->j:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public n()Landroidx/compose/foundation/z5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->h:Landroidx/compose/foundation/m6$b;

    .line 3
    return-object v0
.end method

.method public final w(ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/m6;->a:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    sub-int/2addr p1, v0

    .line 8
    int-to-float p1, p1

    .line 9
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/z3;->a(Landroidx/compose/foundation/gestures/b5;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, p2, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method
