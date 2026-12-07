.class public final Landroidx/compose/material3/i6;
.super Landroidx/compose/ui/node/m;
.source "TimePicker.kt"

# interfaces
.implements Landroidx/compose/ui/node/f2;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/f0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2144:1\n85#2:2145\n117#2,2:2146\n1#3:2148\n54#4:2149\n85#5:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n*L\n1491#1:2145\n1491#1:2146,2\n1553#1:2149\n1553#1:2150\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u001c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0016\u0010)\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010(R\u0016\u0010+\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010(R+\u00103\u001a\u00020,2\u0006\u0010-\u001a\u00020,8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101\"\u0004\u00082\u0010\u0014R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0014\u00109\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00106R\u0014\u0010<\u001a\u00020\u000c8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010;\u00a8\u0006="
    }
    d2 = {
        "Landroidx/compose/material3/i6;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/f2;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/f0;",
        "Landroidx/compose/material3/k;",
        "state",
        "",
        "autoSwitchToMinute",
        "Landroidx/compose/material3/h80;",
        "selection",
        "Landroidx/compose/animation/core/n;",
        "",
        "animationSpec",
        "<init>",
        "(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "",
        "w",
        "(J)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "s4",
        "()V",
        "Dc",
        "(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;)V",
        "s",
        "Landroidx/compose/material3/k;",
        "t",
        "Z",
        "u",
        "I",
        "v",
        "Landroidx/compose/animation/core/n;",
        "F",
        "offsetX",
        "x",
        "offsetY",
        "Landroidx/compose/ui/unit/r;",
        "<set-?>",
        "y",
        "Landroidx/compose/runtime/e5;",
        "Ac",
        "()J",
        "Cc",
        "center",
        "Landroidx/compose/ui/input/pointer/c1;",
        "z",
        "Landroidx/compose/ui/input/pointer/c1;",
        "pointerInputTapNode",
        "A",
        "pointerInputDragNode",
        "Bc",
        "()F",
        "maxDist",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2144:1\n85#2:2145\n117#2,2:2146\n1#3:2148\n54#4:2149\n85#5:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n*L\n1491#1:2145\n1491#1:2146,2\n1553#1:2149\n1553#1:2150\n*E\n"
    }
.end annotation


# static fields
.field public static final B:I = 0x8


# instance fields
.field private final A:Landroidx/compose/ui/input/pointer/c1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/material3/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Z

.field private u:I

.field private v:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:F

.field private x:F

.field private final y:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final z:Landroidx/compose/ui/input/pointer/c1;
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

.method private constructor <init>(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/k;",
            "ZI",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/material3/i6;->s:Landroidx/compose/material3/k;

    .line 4
    iput-boolean p2, p0, Landroidx/compose/material3/i6;->t:Z

    .line 5
    iput p3, p0, Landroidx/compose/material3/i6;->u:I

    .line 6
    iput-object p4, p0, Landroidx/compose/material3/i6;->v:Landroidx/compose/animation/core/n;

    .line 7
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    move-result-wide p1

    .line 9
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    move-result-object p1

    const/4 p2, 0x2

    const/4 p3, 0x0

    invoke-static {p1, p3, p2, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/i6;->y:Landroidx/compose/runtime/e5;

    .line 10
    new-instance p1, Landroidx/compose/material3/i6$b;

    invoke-direct {p1, p0}, Landroidx/compose/material3/i6$b;-><init>(Landroidx/compose/material3/i6;)V

    invoke-static {p1}, Landroidx/compose/ui/input/pointer/a1;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/input/pointer/c1;

    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    check-cast p1, Landroidx/compose/ui/input/pointer/c1;

    iput-object p1, p0, Landroidx/compose/material3/i6;->z:Landroidx/compose/ui/input/pointer/c1;

    .line 12
    new-instance p1, Landroidx/compose/material3/i6$a;

    invoke-direct {p1, p0}, Landroidx/compose/material3/i6$a;-><init>(Landroidx/compose/material3/i6;)V

    invoke-static {p1}, Landroidx/compose/ui/input/pointer/a1;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/input/pointer/c1;

    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    check-cast p1, Landroidx/compose/ui/input/pointer/c1;

    iput-object p1, p0, Landroidx/compose/material3/i6;->A:Landroidx/compose/ui/input/pointer/c1;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material3/i6;-><init>(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;)V

    return-void
.end method

.method private final Ac()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/i6;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/r;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/unit/r;->x()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method private final Bc()F
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroidx/compose/material3/t70;->w1()F

    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Landroidx/compose/material3/i6;->s:Landroidx/compose/material3/k;

    .line 19
    invoke-virtual {v2}, Landroidx/compose/material3/k;->v()F

    .line 22
    move-result v2

    .line 23
    invoke-interface {v0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 26
    move-result v2

    .line 27
    int-to-float v2, v2

    .line 28
    mul-float/2addr v1, v2

    .line 29
    sget-object v2, Lc0/b3;->a:Lc0/b3;

    .line 31
    invoke-virtual {v2}, Lc0/b3;->b()F

    .line 34
    move-result v2

    .line 35
    invoke-interface {v0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 38
    move-result v0

    .line 39
    int-to-float v0, v0

    .line 40
    div-float/2addr v1, v0

    .line 41
    return v1
.end method

.method private final Cc(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/i6;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static final synthetic rc(Landroidx/compose/material3/i6;)Landroidx/compose/animation/core/n;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/i6;->v:Landroidx/compose/animation/core/n;

    .line 3
    return-object p0
.end method

.method public static final synthetic sc(Landroidx/compose/material3/i6;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/material3/i6;->t:Z

    .line 3
    return p0
.end method

.method public static final synthetic tc(Landroidx/compose/material3/i6;)J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/i6;->Ac()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static final synthetic uc(Landroidx/compose/material3/i6;)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/i6;->Bc()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic vc(Landroidx/compose/material3/i6;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material3/i6;->w:F

    .line 3
    return p0
.end method

.method public static final synthetic wc(Landroidx/compose/material3/i6;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material3/i6;->x:F

    .line 3
    return p0
.end method

.method public static final synthetic xc(Landroidx/compose/material3/i6;)Landroidx/compose/material3/k;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/i6;->s:Landroidx/compose/material3/k;

    .line 3
    return-object p0
.end method

.method public static final synthetic yc(Landroidx/compose/material3/i6;F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/i6;->w:F

    .line 3
    return-void
.end method

.method public static final synthetic zc(Landroidx/compose/material3/i6;F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/i6;->x:F

    .line 3
    return-void
.end method


# virtual methods
.method public final Dc(Landroidx/compose/material3/k;ZILandroidx/compose/animation/core/n;)V
    .locals 6
    .param p1    # Landroidx/compose/material3/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/k;",
            "ZI",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/i6;->s:Landroidx/compose/material3/k;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/i6;->t:Z

    .line 5
    iput-object p4, p0, Landroidx/compose/material3/i6;->v:Landroidx/compose/animation/core/n;

    .line 7
    iget p2, p0, Landroidx/compose/material3/i6;->u:I

    .line 9
    if-ne p2, p3, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iput p3, p0, Landroidx/compose/material3/i6;->u:I

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 17
    move-result-object v0

    .line 18
    new-instance v3, Landroidx/compose/material3/i6$c;

    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-direct {v3, p1, p4, p2}, Landroidx/compose/material3/i6$c;-><init>(Landroidx/compose/material3/k;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 24
    const/4 v4, 0x3

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 31
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 1
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/i6;->z:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/node/f2;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 6
    iget-object v0, p0, Landroidx/compose/material3/i6;->A:Landroidx/compose/ui/input/pointer/c1;

    .line 8
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/node/f2;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 11
    return-void
.end method

.method public s4()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/i6;->z:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/node/f2;->s4()V

    .line 6
    iget-object v0, p0, Landroidx/compose/material3/i6;->A:Landroidx/compose/ui/input/pointer/c1;

    .line 8
    invoke-interface {v0}, Landroidx/compose/ui/node/f2;->s4()V

    .line 11
    return-void
.end method

.method public w(J)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/w;->b(J)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Landroidx/compose/material3/i6;->Cc(J)V

    .line 8
    iget-object v0, p0, Landroidx/compose/material3/i6;->s:Landroidx/compose/material3/k;

    .line 10
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 17
    move-result-object v1

    .line 18
    const/16 v2, 0x20

    .line 20
    shr-long/2addr p1, v2

    .line 21
    long-to-int p1, p1

    .line 22
    invoke-interface {v1, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 25
    move-result p1

    .line 26
    invoke-virtual {v0, p1}, Landroidx/compose/material3/k;->E(F)V

    .line 29
    return-void
.end method
