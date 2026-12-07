.class public final Landroidx/compose/material3/s00;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/x2;


# annotations
.annotation build Landroidx/compose/material3/af;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/s00$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3223:1\n81#2:3224\n114#2,2:3225\n81#2:3249\n114#2,2:3250\n81#2:3252\n114#2,2:3253\n1#3:3227\n78#4:3228\n111#4,2:3229\n78#4:3231\n111#4,2:3232\n78#4:3234\n111#4,2:3235\n78#4:3237\n111#4,2:3238\n85#5:3240\n117#5,2:3241\n69#6:3243\n65#6:3246\n70#7:3244\n60#7:3247\n22#8:3245\n22#8:3248\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n*L\n2737#1:3224\n2737#1:3225,2\n2842#1:3249\n2842#1:3250,2\n2843#1:3252\n2843#1:3253,2\n2800#1:3228\n2800#1:3229,2\n2801#1:3231\n2801#1:3232,2\n2803#1:3234\n2803#1:3235,2\n2804#1:3237\n2804#1:3238,2\n2817#1:3240\n2817#1:3241,2\n2835#1:3243\n2837#1:3246\n2835#1:3244\n2837#1:3247\n2835#1:3245\n2837#1:3248\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u0014\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 R2\u00020\u0001:\u0001\u001fB=\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0003\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0014JA\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\'\u0010\u001e\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019\u00a2\u0006\u0002\u0008\u001dH\u0096@\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0000\u00a2\u0006\u0004\u0008*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010,\u001a\u0004\u0008-\u0010.R*\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010/\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107R+\u0010>\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010#R0\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010?8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010C\"\u0004\u0008D\u0010ER\"\u0010N\u001a\u00020G8G@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MR\u001a\u0010T\u001a\u00020O8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010SR+\u0010Y\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010U\u001a\u0004\u0008V\u0010.\"\u0004\u0008W\u0010XR+\u0010]\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008Z\u0010U\u001a\u0004\u0008[\u0010.\"\u0004\u0008\\\u0010XR\"\u0010a\u001a\u00020G8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010I\u001a\u0004\u0008_\u0010K\"\u0004\u0008`\u0010MR+\u0010e\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008b\u0010U\u001a\u0004\u0008c\u0010.\"\u0004\u0008d\u0010XR+\u0010h\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008B\u0010U\u001a\u0004\u0008f\u0010.\"\u0004\u0008g\u0010XR\"\u0010n\u001a\u00020i8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00080\u0010j\u001a\u0004\u0008k\u0010l\"\u0004\u0008,\u0010mR\"\u0010q\u001a\u00020G8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008k\u0010I\u001a\u0004\u0008o\u0010K\"\u0004\u0008p\u0010MR+\u0010v\u001a\u00020G2\u0006\u00108\u001a\u00020G8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008r\u0010s\u001a\u0004\u0008t\u0010K\"\u0004\u0008u\u0010MR \u0010x\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008w\u0010/\u001a\u0004\u0008b\u00101R+\u0010z\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008o\u0010:\u001a\u0004\u0008w\u0010<\"\u0004\u0008y\u0010#R+\u0010|\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008-\u0010:\u001a\u0004\u0008r\u0010<\"\u0004\u0008{\u0010#R\u0014\u0010~\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008f\u0010}R\u0016\u0010\u0081\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008c\u0010\u0080\u0001R&\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0082\u0001\u0010<\"\u0005\u0008\u0083\u0001\u0010#R\u0012\u0010\u0084\u0001\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010<\u00a8\u0006\u0085\u0001"
    }
    d2 = {
        "Landroidx/compose/material3/s00;",
        "Landroidx/compose/foundation/gestures/x2;",
        "",
        "value",
        "",
        "steps",
        "Lkotlin/Function0;",
        "",
        "onValueChangeFinished",
        "Lkotlin/ranges/ClosedFloatingPointRange;",
        "valueRange",
        "<init>",
        "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V",
        "newVal",
        "h",
        "(F)F",
        "minPx",
        "maxPx",
        "offset",
        "E",
        "(FFF)F",
        "userValue",
        "D",
        "Landroidx/compose/foundation/z4;",
        "dragPriority",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/gestures/f2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "a",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "delta",
        "b",
        "(F)V",
        "newTotalWidth",
        "newTotalHeight",
        "V",
        "(II)V",
        "Lo0/g;",
        "pos",
        "C",
        "(J)V",
        "I",
        "r",
        "()I",
        "Lkotlin/jvm/functions/Function0;",
        "m",
        "()Lkotlin/jvm/functions/Function0;",
        "H",
        "(Lkotlin/jvm/functions/Function0;)V",
        "c",
        "Lkotlin/ranges/ClosedFloatingPointRange;",
        "y",
        "()Lkotlin/ranges/ClosedFloatingPointRange;",
        "<set-?>",
        "d",
        "Landroidx/compose/runtime/b5;",
        "z",
        "()F",
        "T",
        "valueState",
        "Lkotlin/Function1;",
        "e",
        "Lkotlin/jvm/functions/Function1;",
        "l",
        "()Lkotlin/jvm/functions/Function1;",
        "G",
        "(Lkotlin/jvm/functions/Function1;)V",
        "onValueChange",
        "",
        "f",
        "Z",
        "U",
        "()Z",
        "N",
        "(Z)V",
        "shouldAutoSnap",
        "",
        "g",
        "[F",
        "u",
        "()[F",
        "tickFractions",
        "Landroidx/compose/runtime/c5;",
        "w",
        "R",
        "(I)V",
        "totalWidth",
        "i",
        "v",
        "Q",
        "totalHeight",
        "j",
        "B",
        "M",
        "isRtl",
        "k",
        "t",
        "P",
        "thumbWidth",
        "s",
        "O",
        "thumbHeight",
        "Landroidx/compose/foundation/gestures/u3;",
        "Landroidx/compose/foundation/gestures/u3;",
        "n",
        "()Landroidx/compose/foundation/gestures/u3;",
        "(Landroidx/compose/foundation/gestures/u3;)V",
        "orientation",
        "q",
        "L",
        "reverseVerticalDirection",
        "o",
        "Landroidx/compose/runtime/e5;",
        "A",
        "F",
        "isDragging",
        "p",
        "gestureEndAction",
        "K",
        "rawOffset",
        "J",
        "pressOffset",
        "Landroidx/compose/foundation/gestures/f2;",
        "dragScope",
        "Landroidx/compose/foundation/a5;",
        "Landroidx/compose/foundation/a5;",
        "scrollMutex",
        "x",
        "S",
        "coercedValueAsFraction",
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
        "SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3223:1\n81#2:3224\n114#2,2:3225\n81#2:3249\n114#2,2:3250\n81#2:3252\n114#2,2:3253\n1#3:3227\n78#4:3228\n111#4,2:3229\n78#4:3231\n111#4,2:3232\n78#4:3234\n111#4,2:3235\n78#4:3237\n111#4,2:3238\n85#5:3240\n117#5,2:3241\n69#6:3243\n65#6:3246\n70#7:3244\n60#7:3247\n22#8:3245\n22#8:3248\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n*L\n2737#1:3224\n2737#1:3225,2\n2842#1:3249\n2842#1:3250,2\n2843#1:3252\n2843#1:3253,2\n2800#1:3228\n2800#1:3229,2\n2801#1:3231\n2801#1:3232,2\n2803#1:3234\n2803#1:3235,2\n2804#1:3237\n2804#1:3238,2\n2817#1:3240\n2817#1:3241,2\n2835#1:3243\n2837#1:3246\n2835#1:3244\n2837#1:3247\n2835#1:3245\n2837#1:3248\n*E\n"
    }
.end annotation


# static fields
.field public static final u:Landroidx/compose/material3/s00$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final v:I = 0x8


# instance fields
.field private final a:I

.field private b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Lkotlin/ranges/ClosedFloatingPointRange;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Z

.field private final g:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Z

.field private final k:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:Z

.field private final o:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Lkotlin/jvm/functions/Function0;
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

.field private final q:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/foundation/gestures/f2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/foundation/a5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/s00$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/s00;->u:Landroidx/compose/material3/s00$a;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .prologue
    .line 1
    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/s00;-><init>(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/ranges/ClosedFloatingPointRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FI",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p2, p0, Landroidx/compose/material3/s00;->a:I

    .line 4
    iput-object p3, p0, Landroidx/compose/material3/s00;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p4, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 6
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/material3/s00;->d:Landroidx/compose/runtime/b5;

    const/4 p3, 0x1

    .line 7
    iput-boolean p3, p0, Landroidx/compose/material3/s00;->f:Z

    .line 8
    invoke-static {p2}, Landroidx/compose/material3/i00;->h0(I)[F

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/s00;->g:[F

    const/4 p2, 0x0

    .line 9
    invoke-static {p2}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/material3/s00;->h:Landroidx/compose/runtime/c5;

    .line 10
    invoke-static {p2}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/material3/s00;->i:Landroidx/compose/runtime/c5;

    .line 11
    invoke-static {p2}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/material3/s00;->k:Landroidx/compose/runtime/c5;

    .line 12
    invoke-static {p2}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/s00;->l:Landroidx/compose/runtime/c5;

    .line 13
    sget-object p2, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    iput-object p2, p0, Landroidx/compose/material3/s00;->m:Landroidx/compose/foundation/gestures/u3;

    .line 14
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 p3, 0x0

    const/4 p4, 0x2

    invoke-static {p2, p3, p4, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/s00;->o:Landroidx/compose/runtime/e5;

    .line 15
    new-instance p2, Landroidx/compose/material3/p00;

    invoke-direct {p2, p0}, Landroidx/compose/material3/p00;-><init>(Landroidx/compose/material3/s00;)V

    iput-object p2, p0, Landroidx/compose/material3/s00;->p:Lkotlin/jvm/functions/Function0;

    const/4 p2, 0x0

    .line 16
    invoke-direct {p0, p2, p2, p1}, Landroidx/compose/material3/s00;->D(FFF)F

    move-result p1

    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/s00;->q:Landroidx/compose/runtime/b5;

    .line 17
    invoke-static {p2}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/s00;->r:Landroidx/compose/runtime/b5;

    .line 18
    new-instance p1, Landroidx/compose/material3/s00$c;

    invoke-direct {p1, p0}, Landroidx/compose/material3/s00$c;-><init>(Landroidx/compose/material3/s00;)V

    iput-object p1, p0, Landroidx/compose/material3/s00;->s:Landroidx/compose/foundation/gestures/f2;

    .line 19
    new-instance p1, Landroidx/compose/foundation/a5;

    invoke-direct {p1}, Landroidx/compose/foundation/a5;-><init>()V

    iput-object p1, p0, Landroidx/compose/material3/s00;->t:Landroidx/compose/foundation/a5;

    return-void
.end method

.method public synthetic constructor <init>(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    const/4 p2, 0x0

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    const/4 p3, 0x0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    const/high16 p4, 0x3f800000    # 1.0f

    .line 20
    invoke-static {v0, p4}, Lkotlin/ranges/RangesKt;->e(FF)Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object p4

    .line 21
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material3/s00;-><init>(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V

    return-void
.end method

.method private final D(FFF)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 15
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Number;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 24
    move-result v1

    .line 25
    invoke-static {v0, v1, p3, p1, p2}, Landroidx/compose/material3/i00;->e0(FFFFF)F

    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method private final E(FFF)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 15
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Number;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 24
    move-result v1

    .line 25
    invoke-static {p1, p2, p3, v0, v1}, Landroidx/compose/material3/i00;->e0(FFFFF)F

    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method private final F(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final J(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->r:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final K(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->q:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final Q(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->i:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private final R(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->h:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private final T(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->d:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public static synthetic d(Landroidx/compose/material3/s00;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/s00;->i(Landroidx/compose/material3/s00;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/material3/s00;)Landroidx/compose/foundation/gestures/f2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/s00;->s:Landroidx/compose/foundation/gestures/f2;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/material3/s00;)Landroidx/compose/foundation/a5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/s00;->t:Landroidx/compose/foundation/a5;

    .line 3
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/material3/s00;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/s00;->F(Z)V

    .line 4
    return-void
.end method

.method private final h(F)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 15
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Number;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 24
    move-result v1

    .line 25
    invoke-static {p1, v0, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 28
    move-result p1

    .line 29
    iget-object v0, p0, Landroidx/compose/material3/s00;->g:[F

    .line 31
    iget-object v1, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 33
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/lang/Number;

    .line 39
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 42
    move-result v1

    .line 43
    iget-object v2, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 45
    invoke-interface {v2}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/lang/Number;

    .line 51
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 54
    move-result v2

    .line 55
    invoke-static {p1, v0, v1, v2}, Landroidx/compose/material3/i00;->g0(F[FFF)F

    .line 58
    move-result p1

    .line 59
    return p1
.end method

.method private static final i(Landroidx/compose/material3/s00;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/s00;->A()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object p0, p0, Landroidx/compose/material3/s00;->b:Lkotlin/jvm/functions/Function0;

    .line 9
    if-eqz p0, :cond_0

    .line 11
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

.method private final o()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->r:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final p()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->q:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final v()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->i:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final w()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->h:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final z()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->d:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->o:Landroidx/compose/runtime/e5;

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
    iget-boolean v0, p0, Landroidx/compose/material3/s00;->j:Z

    .line 3
    return v0
.end method

.method public final C(J)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->m:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_1

    .line 7
    iget-boolean v0, p0, Landroidx/compose/material3/s00;->n:Z

    .line 9
    const-wide v1, 0xffffffffL

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/material3/s00;->i:Landroidx/compose/runtime/c5;

    .line 18
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 21
    move-result v0

    .line 22
    int-to-float v0, v0

    .line 23
    and-long/2addr p1, v1

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    move-result p1

    .line 29
    :goto_0
    sub-float/2addr v0, p1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    and-long/2addr p1, v1

    .line 32
    long-to-int p1, p1

    .line 33
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/material3/s00;->j:Z

    .line 40
    const/16 v1, 0x20

    .line 42
    if-eqz v0, :cond_2

    .line 44
    iget-object v0, p0, Landroidx/compose/material3/s00;->h:Landroidx/compose/runtime/c5;

    .line 46
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 49
    move-result v0

    .line 50
    int-to-float v0, v0

    .line 51
    shr-long/2addr p1, v1

    .line 52
    long-to-int p1, p1

    .line 53
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    move-result p1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    shr-long/2addr p1, v1

    .line 59
    long-to-int p1, p1

    .line 60
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    move-result v0

    .line 64
    :goto_1
    iget-object p1, p0, Landroidx/compose/material3/s00;->q:Landroidx/compose/runtime/b5;

    .line 66
    invoke-interface {p1}, Landroidx/compose/runtime/d2;->d()F

    .line 69
    move-result p1

    .line 70
    sub-float/2addr v0, p1

    .line 71
    invoke-direct {p0, v0}, Landroidx/compose/material3/s00;->J(F)V

    .line 74
    return-void
.end method

.method public final G(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/s00;->e:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final H(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/s00;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final I(Landroidx/compose/foundation/gestures/u3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/s00;->m:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-void
.end method

.method public final L(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/s00;->n:Z

    .line 3
    return-void
.end method

.method public final M(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/s00;->j:Z

    .line 3
    return-void
.end method

.method public final N(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/s00;->f:Z

    .line 3
    return-void
.end method

.method public final O(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->l:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public final P(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->k:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public final S(F)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/s00;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p1}, Landroidx/compose/material3/s00;->h(F)F

    .line 8
    move-result p1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/material3/s00;->T(F)V

    .line 12
    return-void
.end method

.method public final U()Z
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "shouldAutoSnap"
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/s00;->f:Z

    .line 3
    return v0
.end method

.method public final V(II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/s00;->R(I)V

    .line 4
    invoke-direct {p0, p2}, Landroidx/compose/material3/s00;->Q(I)V

    .line 7
    return-void
.end method

.method public a(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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
            "Landroidx/compose/foundation/gestures/f2;",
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
    new-instance v0, Landroidx/compose/material3/s00$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Landroidx/compose/material3/s00$b;-><init>(Landroidx/compose/material3/s00;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0, p3}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p1, p2, :cond_0

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method public b(F)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->m:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 5
    const/4 v2, 0x0

    .line 6
    const/high16 v3, 0x40000000    # 2.0f

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/material3/s00;->i:Landroidx/compose/runtime/c5;

    .line 12
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 15
    move-result v0

    .line 16
    int-to-float v0, v0

    .line 17
    iget-object v1, p0, Landroidx/compose/material3/s00;->l:Landroidx/compose/runtime/c5;

    .line 19
    invoke-interface {v1}, Landroidx/compose/runtime/b3;->h()I

    .line 22
    move-result v1

    .line 23
    int-to-float v1, v1

    .line 24
    div-float/2addr v1, v3

    .line 25
    sub-float/2addr v0, v1

    .line 26
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 29
    move-result v0

    .line 30
    iget-object v1, p0, Landroidx/compose/material3/s00;->l:Landroidx/compose/runtime/c5;

    .line 32
    invoke-interface {v1}, Landroidx/compose/runtime/b3;->h()I

    .line 35
    move-result v1

    .line 36
    int-to-float v1, v1

    .line 37
    div-float/2addr v1, v3

    .line 38
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 41
    move-result v1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/s00;->h:Landroidx/compose/runtime/c5;

    .line 45
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 48
    move-result v0

    .line 49
    int-to-float v0, v0

    .line 50
    iget-object v1, p0, Landroidx/compose/material3/s00;->k:Landroidx/compose/runtime/c5;

    .line 52
    invoke-interface {v1}, Landroidx/compose/runtime/b3;->h()I

    .line 55
    move-result v1

    .line 56
    int-to-float v1, v1

    .line 57
    div-float/2addr v1, v3

    .line 58
    sub-float/2addr v0, v1

    .line 59
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 62
    move-result v0

    .line 63
    iget-object v1, p0, Landroidx/compose/material3/s00;->k:Landroidx/compose/runtime/c5;

    .line 65
    invoke-interface {v1}, Landroidx/compose/runtime/b3;->h()I

    .line 68
    move-result v1

    .line 69
    int-to-float v1, v1

    .line 70
    div-float/2addr v1, v3

    .line 71
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 74
    move-result v1

    .line 75
    :goto_0
    iget-object v3, p0, Landroidx/compose/material3/s00;->q:Landroidx/compose/runtime/b5;

    .line 77
    invoke-interface {v3}, Landroidx/compose/runtime/d2;->d()F

    .line 80
    move-result v3

    .line 81
    add-float/2addr v3, p1

    .line 82
    iget-object p1, p0, Landroidx/compose/material3/s00;->r:Landroidx/compose/runtime/b5;

    .line 84
    invoke-interface {p1}, Landroidx/compose/runtime/d2;->d()F

    .line 87
    move-result p1

    .line 88
    add-float/2addr p1, v3

    .line 89
    invoke-direct {p0, p1}, Landroidx/compose/material3/s00;->K(F)V

    .line 92
    invoke-direct {p0, v2}, Landroidx/compose/material3/s00;->J(F)V

    .line 95
    iget-object p1, p0, Landroidx/compose/material3/s00;->q:Landroidx/compose/runtime/b5;

    .line 97
    invoke-interface {p1}, Landroidx/compose/runtime/d2;->d()F

    .line 100
    move-result p1

    .line 101
    iget-object v2, p0, Landroidx/compose/material3/s00;->g:[F

    .line 103
    invoke-static {p1, v2, v1, v0}, Landroidx/compose/material3/i00;->g0(F[FFF)F

    .line 106
    move-result p1

    .line 107
    invoke-direct {p0, v1, v0, p1}, Landroidx/compose/material3/s00;->E(FFF)F

    .line 110
    move-result p1

    .line 111
    iget-object v0, p0, Landroidx/compose/material3/s00;->d:Landroidx/compose/runtime/b5;

    .line 113
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 116
    move-result v0

    .line 117
    cmpg-float v0, p1, v0

    .line 119
    if-nez v0, :cond_1

    .line 121
    return-void

    .line 122
    :cond_1
    iget-object v0, p0, Landroidx/compose/material3/s00;->e:Lkotlin/jvm/functions/Function1;

    .line 124
    if-eqz v0, :cond_3

    .line 126
    if-eqz v0, :cond_2

    .line 128
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 131
    move-result-object p1

    .line 132
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    :cond_2
    return-void

    .line 136
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/compose/material3/s00;->S(F)V

    .line 139
    return-void
.end method

.method public final j()F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 15
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Number;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 24
    move-result v1

    .line 25
    iget-object v2, p0, Landroidx/compose/material3/s00;->d:Landroidx/compose/runtime/b5;

    .line 27
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 30
    move-result v2

    .line 31
    iget-object v3, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 33
    invoke-interface {v3}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/Number;

    .line 39
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 42
    move-result v3

    .line 43
    iget-object v4, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 45
    invoke-interface {v4}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Ljava/lang/Number;

    .line 51
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 54
    move-result v4

    .line 55
    invoke-static {v2, v3, v4}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 58
    move-result v2

    .line 59
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/i00;->Z(FFF)F

    .line 62
    move-result v0

    .line 63
    return v0
.end method

.method public final k()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->p:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final l()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->e:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final m()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/foundation/gestures/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->m:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-object v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/s00;->n:Z

    .line 3
    return v0
.end method

.method public final r()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/s00;->a:I

    .line 3
    return v0
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->l:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->k:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final u()[F
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->g:[F

    .line 3
    return-object v0
.end method

.method public final x()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->d:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final y()Lkotlin/ranges/ClosedFloatingPointRange;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    return-object v0
.end method
