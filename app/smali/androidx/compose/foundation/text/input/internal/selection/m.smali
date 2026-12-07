.class public final Landroidx/compose/foundation/text/input/internal/selection/m;
.super Landroidx/compose/foundation/text/input/internal/selection/i;
.source "AndroidTextFieldMagnifier.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidTextFieldMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,215:1\n85#2:216\n117#2,2:217\n1#3:219\n30#4:220\n80#5:221\n*S KotlinDebug\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n*L\n52#1:216\n52#1:217,2\n75#1:220\n75#1:221\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ/\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u000cJ\u0013\u0010\u0013\u001a\u00020\r*\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\r*\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R+\u0010,\u001a\u00020$2\u0006\u0010%\u001a\u00020$8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010+R \u00102\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/selection/m;",
        "Landroidx/compose/foundation/text/input/internal/selection/i;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "textFieldSelectionState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "",
        "visible",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V",
        "",
        "Dc",
        "()V",
        "Pb",
        "rc",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "t0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "t",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "u",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "v",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "w",
        "Z",
        "Landroidx/compose/ui/unit/v;",
        "<set-?>",
        "x",
        "Landroidx/compose/runtime/e5;",
        "Ac",
        "()J",
        "Ec",
        "(J)V",
        "magnifierSize",
        "Landroidx/compose/animation/core/c;",
        "Lo0/g;",
        "Landroidx/compose/animation/core/s;",
        "y",
        "Landroidx/compose/animation/core/c;",
        "animatable",
        "Landroidx/compose/foundation/n4;",
        "z",
        "Landroidx/compose/foundation/n4;",
        "magnifierNode",
        "Lkotlinx/coroutines/m2;",
        "A",
        "Lkotlinx/coroutines/m2;",
        "animationJob",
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
        "SMAP\nAndroidTextFieldMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,215:1\n85#2:216\n117#2,2:217\n1#3:219\n30#4:220\n80#5:221\n*S KotlinDebug\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n*L\n52#1:216\n52#1:217,2\n75#1:220\n75#1:221\n*E\n"
    }
.end annotation


# static fields
.field public static final B:I


# instance fields
.field private A:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Landroidx/compose/foundation/text/input/internal/n7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Landroidx/compose/foundation/text/input/internal/selection/a0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Landroidx/compose/foundation/text/input/internal/d7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Z

.field private final x:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Lo0/g;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final z:Landroidx/compose/foundation/n4;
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

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V
    .locals 17
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/selection/i;-><init>()V

    .line 6
    move-object/from16 v1, p1

    .line 8
    iput-object v1, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->t:Landroidx/compose/foundation/text/input/internal/n7;

    .line 10
    move-object/from16 v1, p2

    .line 12
    iput-object v1, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 14
    move-object/from16 v1, p3

    .line 16
    iput-object v1, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->v:Landroidx/compose/foundation/text/input/internal/d7;

    .line 18
    move/from16 v1, p4

    .line 20
    iput-boolean v1, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->w:Z

    .line 22
    sget-object v1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 30
    move-result-wide v1

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 34
    move-result-object v1

    .line 35
    const/4 v2, 0x2

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-static {v1, v3, v2, v3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 40
    move-result-object v1

    .line 41
    iput-object v1, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->x:Landroidx/compose/runtime/e5;

    .line 43
    new-instance v2, Landroidx/compose/animation/core/c;

    .line 45
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->t:Landroidx/compose/foundation/text/input/internal/n7;

    .line 47
    iget-object v3, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 49
    iget-object v4, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->v:Landroidx/compose/foundation/text/input/internal/d7;

    .line 51
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/selection/m;->Ac()J

    .line 54
    move-result-wide v5

    .line 55
    invoke-static {v1, v3, v4, v5, v6}, Landroidx/compose/foundation/text/input/internal/selection/h;->a(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;J)J

    .line 58
    move-result-wide v3

    .line 59
    invoke-static {v3, v4}, Lo0/g;->d(J)Lo0/g;

    .line 62
    move-result-object v3

    .line 63
    invoke-static {}, Landroidx/compose/foundation/text/selection/o2;->n()Landroidx/compose/animation/core/b4;

    .line 66
    move-result-object v4

    .line 67
    invoke-static {}, Landroidx/compose/foundation/text/selection/o2;->m()J

    .line 70
    move-result-wide v5

    .line 71
    invoke-static {v5, v6}, Lo0/g;->d(J)Lo0/g;

    .line 74
    move-result-object v5

    .line 75
    const/16 v7, 0x8

    .line 77
    const/4 v8, 0x0

    .line 78
    const/4 v6, 0x0

    .line 79
    invoke-direct/range {v2 .. v8}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 82
    iput-object v2, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->y:Landroidx/compose/animation/core/c;

    .line 84
    new-instance v3, Landroidx/compose/foundation/n4;

    .line 86
    new-instance v4, Landroidx/compose/foundation/text/input/internal/selection/j;

    .line 88
    invoke-direct {v4, v0}, Landroidx/compose/foundation/text/input/internal/selection/j;-><init>(Landroidx/compose/foundation/text/input/internal/selection/m;)V

    .line 91
    new-instance v6, Landroidx/compose/foundation/text/input/internal/selection/k;

    .line 93
    invoke-direct {v6, v0}, Landroidx/compose/foundation/text/input/internal/selection/k;-><init>(Landroidx/compose/foundation/text/input/internal/selection/m;)V

    .line 96
    const/16 v15, 0x3ea

    .line 98
    const/16 v16, 0x0

    .line 100
    const/4 v5, 0x0

    .line 101
    const/4 v7, 0x0

    .line 102
    const/4 v8, 0x1

    .line 103
    const-wide/16 v9, 0x0

    .line 105
    const/4 v11, 0x0

    .line 106
    const/4 v12, 0x0

    .line 107
    const/4 v13, 0x0

    .line 108
    const/4 v14, 0x0

    .line 109
    invoke-direct/range {v3 .. v16}, Landroidx/compose/foundation/n4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 112
    invoke-virtual {v0, v3}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 115
    iput-object v3, v0, Landroidx/compose/foundation/text/input/internal/selection/m;->z:Landroidx/compose/foundation/n4;

    .line 117
    return-void
.end method

.method private final Ac()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->x:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/v;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/unit/v;->q()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method private static final Bc(Landroidx/compose/foundation/text/input/internal/selection/m;Landroidx/compose/ui/unit/e;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->y:Landroidx/compose/animation/core/c;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo0/g;

    .line 9
    return-object p0
.end method

.method private static final Cc(Landroidx/compose/foundation/text/input/internal/selection/m;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/unit/m;->x()J

    .line 14
    move-result-wide v1

    .line 15
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/m;->p(J)F

    .line 18
    move-result v1

    .line 19
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/unit/m;->x()J

    .line 26
    move-result-wide v2

    .line 27
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/m;->m(J)F

    .line 30
    move-result p1

    .line 31
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 34
    move-result p1

    .line 35
    int-to-long v0, v1

    .line 36
    const/16 v2, 0x20

    .line 38
    shl-long/2addr v0, v2

    .line 39
    int-to-long v2, p1

    .line 40
    const-wide v4, 0xffffffffL

    .line 45
    and-long/2addr v2, v4

    .line 46
    or-long/2addr v0, v2

    .line 47
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/m;->Ec(J)V

    .line 50
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    return-object p0
.end method

.method private final Dc()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->A:Lkotlinx/coroutines/m2;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    :cond_0
    iput-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->A:Lkotlinx/coroutines/m2;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/o4;->d(IILjava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 23
    move-result-object v3

    .line 24
    new-instance v6, Landroidx/compose/foundation/text/input/internal/selection/m$a;

    .line 26
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/text/input/internal/selection/m$a;-><init>(Landroidx/compose/foundation/text/input/internal/selection/m;Lkotlin/coroutines/Continuation;)V

    .line 29
    const/4 v7, 0x3

    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->A:Lkotlinx/coroutines/m2;

    .line 39
    return-void
.end method

.method private final Ec(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->x:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static synthetic sc(Landroidx/compose/foundation/text/input/internal/selection/m;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/m;->Cc(Landroidx/compose/foundation/text/input/internal/selection/m;Landroidx/compose/ui/unit/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic tc(Landroidx/compose/foundation/text/input/internal/selection/m;Landroidx/compose/ui/unit/e;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/m;->Bc(Landroidx/compose/foundation/text/input/internal/selection/m;Landroidx/compose/ui/unit/e;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic uc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->y:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic vc(Landroidx/compose/foundation/text/input/internal/selection/m;)J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->Ac()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static final synthetic wc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/foundation/text/input/internal/selection/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    return-object p0
.end method

.method public static final synthetic xc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/foundation/text/input/internal/n7;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->t:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    return-object p0
.end method

.method public static final synthetic yc(Landroidx/compose/foundation/text/input/internal/selection/m;)Landroidx/compose/foundation/text/input/internal/d7;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->v:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    return-object p0
.end method

.method public static final synthetic zc(Landroidx/compose/foundation/text/input/internal/selection/m;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->w:Z

    .line 3
    return p0
.end method


# virtual methods
.method public Pb()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->Dc()V

    .line 4
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->z:Landroidx/compose/foundation/n4;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/n4;->S(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 9
    return-void
.end method

.method public rc(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->t:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->v:Landroidx/compose/foundation/text/input/internal/d7;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->w:Z

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->t:Landroidx/compose/foundation/text/input/internal/n7;

    .line 11
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->u:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 13
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->v:Landroidx/compose/foundation/text/input/internal/d7;

    .line 15
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->w:Z

    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 23
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 29
    invoke-static {p3, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    if-eq p4, v3, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-void

    .line 39
    :cond_1
    :goto_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/m;->Dc()V

    .line 42
    return-void
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->z:Landroidx/compose/foundation/n4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/n4;->t0(Landroidx/compose/ui/layout/j0;)V

    .line 6
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/m;->z:Landroidx/compose/foundation/n4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/n4;->w0(Landroidx/compose/ui/semantics/k0;)V

    .line 6
    return-void
.end method
