.class public final Landroidx/compose/foundation/lazy/layout/f0;
.super Ljava/lang/Object;
.source "LazyLayoutItemAnimation.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/layout/f0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutItemAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n85#2:282\n117#2,2:283\n85#2:285\n117#2,2:286\n85#2:288\n117#2,2:289\n85#2:291\n117#2,2:292\n85#2:294\n117#2,2:295\n1#3:297\n32#4:298\n80#5:299\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n*L\n57#1:282\n57#1:283,2\n61#1:285\n61#1:286,2\n65#1:288\n65#1:289,2\n69#1:291\n69#1:292,2\n99#1:294\n99#1:295,2\n239#1:298\n239#1:299\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u00081\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u0000 M2\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u000cJ\r\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u000cJ\r\u0010\u0015\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010\u001f\u001a\u0004\u0008&\u0010!\"\u0004\u0008\'\u0010#R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010\u001f\u001a\u0004\u0008*\u0010!\"\u0004\u0008+\u0010#R$\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101R+\u00109\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00084\u00105\u001a\u0004\u00086\u00101\"\u0004\u00087\u00108R+\u0010=\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008:\u00105\u001a\u0004\u0008;\u00101\"\u0004\u0008<\u00108R+\u0010A\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008>\u00105\u001a\u0004\u0008?\u00101\"\u0004\u0008@\u00108R+\u0010E\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008B\u00105\u001a\u0004\u0008C\u00101\"\u0004\u0008D\u00108R\"\u0010L\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR\"\u0010N\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010G\u001a\u0004\u0008M\u0010I\"\u0004\u0008G\u0010KR(\u0010S\u001a\u0004\u0018\u00010O2\u0008\u0010-\u001a\u0004\u0018\u00010O8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010P\u001a\u0004\u0008Q\u0010RR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020U0T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010VR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020X0T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010VR+\u0010\\\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008 \u00105\u001a\u0004\u0008Z\u0010I\"\u0004\u0008[\u0010KR\"\u0010_\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010G\u001a\u0004\u0008]\u0010I\"\u0004\u0008^\u0010K\u00a8\u0006`"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/f0;",
        "",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "Lkotlin/Function0;",
        "",
        "onLayerPropertyChanged",
        "<init>",
        "(Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function0;)V",
        "p",
        "()V",
        "Landroidx/compose/ui/unit/r;",
        "delta",
        "",
        "isMovingAway",
        "o",
        "(JZ)V",
        "m",
        "n",
        "D",
        "a",
        "Lkotlinx/coroutines/r0;",
        "b",
        "Landroidx/compose/ui/graphics/f3;",
        "c",
        "Lkotlin/jvm/functions/Function0;",
        "Landroidx/compose/animation/core/z0;",
        "",
        "d",
        "Landroidx/compose/animation/core/z0;",
        "q",
        "()Landroidx/compose/animation/core/z0;",
        "H",
        "(Landroidx/compose/animation/core/z0;)V",
        "fadeInSpec",
        "e",
        "w",
        "N",
        "placementSpec",
        "f",
        "r",
        "I",
        "fadeOutSpec",
        "value",
        "g",
        "Z",
        "C",
        "()Z",
        "isRunningMovingAwayAnimation",
        "<set-?>",
        "h",
        "Landroidx/compose/runtime/e5;",
        "B",
        "L",
        "(Z)V",
        "isPlacementAnimationInProgress",
        "i",
        "y",
        "E",
        "isAppearanceAnimationInProgress",
        "j",
        "A",
        "G",
        "isDisappearanceAnimationInProgress",
        "k",
        "z",
        "F",
        "isDisappearanceAnimationFinished",
        "l",
        "J",
        "x",
        "()J",
        "O",
        "(J)V",
        "rawOffset",
        "s",
        "finalOffset",
        "Landroidx/compose/ui/graphics/layer/c;",
        "Landroidx/compose/ui/graphics/layer/c;",
        "t",
        "()Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "Landroidx/compose/animation/core/c;",
        "Landroidx/compose/animation/core/s;",
        "Landroidx/compose/animation/core/c;",
        "placementDeltaAnimation",
        "Landroidx/compose/animation/core/r;",
        "visibilityAnimation",
        "v",
        "M",
        "placementDelta",
        "u",
        "K",
        "lookaheadOffset",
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
        "SMAP\nLazyLayoutItemAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n85#2:282\n117#2,2:283\n85#2:285\n117#2,2:286\n85#2:288\n117#2,2:289\n85#2:291\n117#2,2:292\n85#2:294\n117#2,2:295\n1#3:297\n32#4:298\n80#5:299\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n*L\n57#1:282\n57#1:283,2\n61#1:285\n61#1:286,2\n65#1:288\n65#1:289,2\n69#1:291\n69#1:292,2\n99#1:294\n99#1:295,2\n239#1:298\n239#1:299\n*E\n"
    }
.end annotation


# static fields
.field public static final s:Landroidx/compose/foundation/lazy/layout/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final t:I = 0x8

.field private static final u:J


# instance fields
.field private final a:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/graphics/f3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Z

.field private final h:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:J

.field private m:J

.field private n:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final o:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/f0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/lazy/layout/f0;->s:Landroidx/compose/foundation/lazy/layout/f0$a;

    .line 8
    const v0, 0x7fffffff

    .line 11
    int-to-long v0, v0

    .line 12
    const/16 v2, 0x20

    .line 14
    shl-long v2, v0, v2

    .line 16
    const-wide v4, 0xffffffffL

    .line 21
    and-long/2addr v0, v4

    .line 22
    or-long/2addr v0, v2

    .line 23
    sput-wide v0, Landroidx/compose/foundation/lazy/layout/f0;->u:J

    .line 25
    return-void
.end method

.method public constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function0;)V
    .locals 11
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/f3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/ui/graphics/f3;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/f0;->b:Landroidx/compose/ui/graphics/f3;

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/f0;->c:Lkotlin/jvm/functions/Function0;

    .line 5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 p3, 0x0

    const/4 v0, 0x2

    invoke-static {p1, p3, v0, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->h:Landroidx/compose/runtime/e5;

    .line 6
    invoke-static {p1, p3, v0, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->i:Landroidx/compose/runtime/e5;

    .line 7
    invoke-static {p1, p3, v0, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->j:Landroidx/compose/runtime/e5;

    .line 8
    invoke-static {p1, p3, v0, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->k:Landroidx/compose/runtime/e5;

    .line 9
    sget-wide v1, Landroidx/compose/foundation/lazy/layout/f0;->u:J

    iput-wide v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->l:J

    .line 10
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    move-result-wide v3

    .line 12
    iput-wide v3, p0, Landroidx/compose/foundation/lazy/layout/f0;->m:J

    if-eqz p2, :cond_0

    .line 13
    invoke-interface {p2}, Landroidx/compose/ui/graphics/f3;->b()Landroidx/compose/ui/graphics/layer/c;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, p3

    :goto_0
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/f0;->n:Landroidx/compose/ui/graphics/layer/c;

    .line 14
    new-instance v3, Landroidx/compose/animation/core/c;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    move-result-wide v4

    .line 16
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    move-result-object v4

    invoke-static {p1}, Landroidx/compose/animation/core/v4;->N(Landroidx/compose/ui/unit/r$a;)Landroidx/compose/animation/core/b4;

    move-result-object v5

    const/16 v8, 0xc

    const/4 v9, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v3 .. v9}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v3, p0, Landroidx/compose/foundation/lazy/layout/f0;->o:Landroidx/compose/animation/core/c;

    .line 17
    new-instance v4, Landroidx/compose/animation/core/c;

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    sget-object p2, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    invoke-static {p2}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    move-result-object v6

    const/16 v9, 0xc

    const/4 v10, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v4, p0, Landroidx/compose/foundation/lazy/layout/f0;->p:Landroidx/compose/animation/core/c;

    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    move-result-wide p1

    .line 20
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    move-result-object p1

    invoke-static {p1, p3, v0, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->q:Landroidx/compose/runtime/e5;

    .line 21
    iput-wide v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->r:J

    return-void
.end method

.method public synthetic constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 22
    new-instance p3, Landroidx/compose/foundation/lazy/layout/e0;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 23
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/f0;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method private final E(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final F(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->k:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final G(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->j:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final L(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final M(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->q:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static a()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method private static final b()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/lazy/layout/f0;->u:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/lazy/layout/f0;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/f0;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/f0;->o:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/f0;->p:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/lazy/layout/f0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/f0;->E(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic h(Landroidx/compose/foundation/lazy/layout/f0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/f0;->F(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic i(Landroidx/compose/foundation/lazy/layout/f0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/f0;->G(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic j(Landroidx/compose/foundation/lazy/layout/f0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/f0;->L(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic k(Landroidx/compose/foundation/lazy/layout/f0;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0;->M(J)V

    .line 4
    return-void
.end method

.method public static final synthetic l(Landroidx/compose/foundation/lazy/layout/f0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->g:Z

    .line 3
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->j:Landroidx/compose/runtime/e5;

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

.method public final B()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->h:Landroidx/compose/runtime/e5;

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

.method public final C()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->g:Z

    .line 3
    return v0
.end method

.method public final D()V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->B()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/layout/f0;->L(Z)V

    .line 12
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 14
    new-instance v6, Landroidx/compose/foundation/lazy/layout/f0$g;

    .line 16
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/lazy/layout/f0$g;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Lkotlin/coroutines/Continuation;)V

    .line 19
    const/4 v7, 0x3

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->y()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/layout/f0;->E(Z)V

    .line 35
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 37
    new-instance v6, Landroidx/compose/foundation/lazy/layout/f0$h;

    .line 39
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/lazy/layout/f0$h;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Lkotlin/coroutines/Continuation;)V

    .line 42
    const/4 v7, 0x3

    .line 43
    const/4 v8, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->A()Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 55
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/layout/f0;->G(Z)V

    .line 58
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 60
    new-instance v6, Landroidx/compose/foundation/lazy/layout/f0$i;

    .line 62
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/lazy/layout/f0$i;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Lkotlin/coroutines/Continuation;)V

    .line 65
    const/4 v7, 0x3

    .line 66
    const/4 v8, 0x0

    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v5, 0x0

    .line 69
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 72
    :cond_2
    iput-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->g:Z

    .line 74
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 82
    move-result-wide v0

    .line 83
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/lazy/layout/f0;->M(J)V

    .line 86
    sget-wide v0, Landroidx/compose/foundation/lazy/layout/f0;->u:J

    .line 88
    iput-wide v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->l:J

    .line 90
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->n:Landroidx/compose/ui/graphics/layer/c;

    .line 92
    if-eqz v0, :cond_3

    .line 94
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->b:Landroidx/compose/ui/graphics/f3;

    .line 96
    if-eqz v1, :cond_3

    .line 98
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 101
    :cond_3
    iput-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0;->n:Landroidx/compose/ui/graphics/layer/c;

    .line 103
    iput-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0;->d:Landroidx/compose/animation/core/z0;

    .line 105
    iput-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0;->f:Landroidx/compose/animation/core/z0;

    .line 107
    iput-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0;->e:Landroidx/compose/animation/core/z0;

    .line 109
    return-void
.end method

.method public final H(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->d:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final I(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->f:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final J(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->m:J

    .line 3
    return-void
.end method

.method public final K(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->r:J

    .line 3
    return-void
.end method

.method public final N(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->e:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final O(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->l:J

    .line 3
    return-void
.end method

.method public final m()V
    .locals 11

    .prologue
    .line 1
    iget-object v4, p0, Landroidx/compose/foundation/lazy/layout/f0;->n:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/f0;->d:Landroidx/compose/animation/core/z0;

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->y()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    if-eqz v3, :cond_0

    .line 13
    if-nez v4, :cond_1

    .line 15
    :cond_0
    move-object v2, p0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x1

    .line 18
    invoke-direct {p0, v0}, Landroidx/compose/foundation/lazy/layout/f0;->E(Z)V

    .line 21
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->A()Z

    .line 24
    move-result v0

    .line 25
    xor-int/lit8 v1, v0, 0x1

    .line 27
    if-nez v0, :cond_2

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {v4, v0}, Landroidx/compose/ui/graphics/layer/c;->V(F)V

    .line 33
    :cond_2
    iget-object v6, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 35
    new-instance v0, Landroidx/compose/foundation/lazy/layout/f0$c;

    .line 37
    const/4 v5, 0x0

    .line 38
    move-object v2, p0

    .line 39
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/f0$c;-><init>(ZLandroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)V

    .line 42
    const/4 v9, 0x3

    .line 43
    const/4 v10, 0x0

    .line 44
    move-object v5, v6

    .line 45
    const/4 v6, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    move-object v8, v0

    .line 48
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 51
    return-void

    .line 52
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->A()Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 58
    if-eqz v4, :cond_3

    .line 60
    const/high16 v0, 0x3f800000    # 1.0f

    .line 62
    invoke-virtual {v4, v0}, Landroidx/compose/ui/graphics/layer/c;->V(F)V

    .line 65
    :cond_3
    iget-object v5, v2, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 67
    new-instance v8, Landroidx/compose/foundation/lazy/layout/f0$b;

    .line 69
    const/4 v0, 0x0

    .line 70
    invoke-direct {v8, p0, v0}, Landroidx/compose/foundation/lazy/layout/f0$b;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Lkotlin/coroutines/Continuation;)V

    .line 73
    const/4 v9, 0x3

    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v6, 0x0

    .line 76
    const/4 v7, 0x0

    .line 77
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 80
    :cond_4
    return-void
.end method

.method public final n()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->n:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->f:Landroidx/compose/animation/core/z0;

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->A()Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_1

    .line 13
    if-nez v1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x1

    .line 17
    invoke-direct {p0, v2}, Landroidx/compose/foundation/lazy/layout/f0;->G(Z)V

    .line 20
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 22
    new-instance v6, Landroidx/compose/foundation/lazy/layout/f0$d;

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v6, p0, v1, v0, v2}, Landroidx/compose/foundation/lazy/layout/f0$d;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)V

    .line 28
    const/4 v7, 0x3

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method public final o(JZ)V
    .locals 11

    .prologue
    .line 1
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0;->e:Landroidx/compose/animation/core/z0;

    .line 3
    if-nez v2, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->v()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/unit/r;->r(JJ)J

    .line 13
    move-result-wide v3

    .line 14
    invoke-direct {p0, v3, v4}, Landroidx/compose/foundation/lazy/layout/f0;->M(J)V

    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/f0;->L(Z)V

    .line 21
    iput-boolean p3, p0, Landroidx/compose/foundation/lazy/layout/f0;->g:Z

    .line 23
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 25
    new-instance v0, Landroidx/compose/foundation/lazy/layout/f0$e;

    .line 27
    const/4 v5, 0x0

    .line 28
    move-object v1, p0

    .line 29
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/f0$e;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;JLkotlin/coroutines/Continuation;)V

    .line 32
    const/4 v9, 0x3

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    move-object v5, p1

    .line 37
    move-object v8, v0

    .line 38
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 41
    return-void
.end method

.method public final p()V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/f0;->B()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0;->a:Lkotlinx/coroutines/r0;

    .line 9
    new-instance v4, Landroidx/compose/foundation/lazy/layout/f0$f;

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/lazy/layout/f0$f;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Lkotlin/coroutines/Continuation;)V

    .line 15
    const/4 v5, 0x3

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 22
    :cond_0
    return-void
.end method

.method public final q()Landroidx/compose/animation/core/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->d:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final r()Landroidx/compose/animation/core/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->f:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final s()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->m:J

    .line 3
    return-wide v0
.end method

.method public final t()Landroidx/compose/ui/graphics/layer/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->n:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    return-object v0
.end method

.method public final u()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->r:J

    .line 3
    return-wide v0
.end method

.method public final v()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->q:Landroidx/compose/runtime/e5;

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

.method public final w()Landroidx/compose/animation/core/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->e:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final x()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->l:J

    .line 3
    return-wide v0
.end method

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->i:Landroidx/compose/runtime/e5;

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

.method public final z()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0;->k:Landroidx/compose/runtime/e5;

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
