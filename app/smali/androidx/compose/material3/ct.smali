.class public final Landroidx/compose/material3/ct;
.super Ljava/lang/Object;
.source "Slider.kt"


# annotations
.annotation build Landroidx/compose/material3/af;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/ct$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/RangeSliderState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3223:1\n81#2:3224\n114#2,2:3225\n81#2:3227\n114#2,2:3228\n81#2:3230\n114#2,2:3231\n81#2:3233\n114#2,2:3234\n81#2:3236\n114#2,2:3237\n81#2:3239\n114#2,2:3240\n81#2:3245\n114#2,2:3246\n81#2:3248\n114#2,2:3249\n81#2:3257\n114#2,2:3258\n81#2:3260\n114#2,2:3261\n78#3:3242\n111#3,2:3243\n85#4:3251\n117#4,2:3252\n85#4:3254\n117#4,2:3255\n1#5:3263\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/RangeSliderState\n*L\n2948#1:3224\n2948#1:3225,2\n2949#1:3227\n2949#1:3228,2\n2985#1:3230\n2985#1:3231,2\n2986#1:3233\n2986#1:3234,2\n2987#1:3236\n2987#1:3237,2\n2988#1:3239\n2988#1:3240,2\n2990#1:3245\n2990#1:3246,2\n2991#1:3248\n2991#1:3249,2\n2998#1:3257\n2998#1:3258,2\n2999#1:3260\n2999#1:3261,2\n2989#1:3242\n2989#1:3243,2\n2992#1:3251\n2992#1:3252,2\n2994#1:3254\n2994#1:3255,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008#\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0014\n\u0002\u00085\u0008\u0007\u0018\u0000 H2\u00020\u0001:\u0001\u001dBG\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u0005\u0012\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u0012\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ/\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\'\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&R\u001d\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R+\u00102\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R+\u00105\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00083\u0010-\u001a\u0004\u0008,\u0010/\"\u0004\u00084\u00101R0\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0008\u0018\u0001068\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R\u001a\u0010B\u001a\u00020=8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010AR+\u0010F\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008C\u0010-\u001a\u0004\u0008D\u0010/\"\u0004\u0008E\u00101R+\u0010J\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008G\u0010-\u001a\u0004\u0008H\u0010/\"\u0004\u0008I\u00101R+\u0010N\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008K\u0010-\u001a\u0004\u0008L\u0010/\"\u0004\u0008M\u00101R+\u0010P\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008L\u0010-\u001a\u0004\u0008K\u0010/\"\u0004\u0008O\u00101R+\u0010V\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00058@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010 \"\u0004\u0008T\u0010UR+\u0010Z\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008W\u0010-\u001a\u0004\u0008X\u0010/\"\u0004\u0008Y\u00101R+\u0010^\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008[\u0010-\u001a\u0004\u0008\\\u0010/\"\u0004\u0008]\u00101R+\u0010c\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00088\u0010_\u001a\u0004\u0008`\u0010a\"\u0004\u0008\u001e\u0010bR+\u0010f\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008#\u0010_\u001a\u0004\u0008d\u0010a\"\u0004\u0008e\u0010bR&\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0008068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\\\u00107\u001a\u0004\u0008Q\u00109R+\u0010\u0011\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008X\u0010-\u001a\u0004\u0008W\u0010/\"\u0004\u0008h\u00101R+\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00028B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008i\u0010-\u001a\u0004\u0008[\u0010/\"\u0004\u0008j\u00101R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u00028F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00083\u0010/\"\u0004\u0008l\u00101R$\u0010\u0004\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u00028F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010/\"\u0004\u0008m\u00101R\u0014\u0010n\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010/R\u0014\u0010o\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010/R\u0014\u0010p\u001a\u00020\u00058@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010 R\u0014\u0010q\u001a\u00020\u00058@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010 \u00a8\u0006r"
    }
    d2 = {
        "Landroidx/compose/material3/ct;",
        "",
        "",
        "activeRangeStart",
        "activeRangeEnd",
        "",
        "steps",
        "Lkotlin/Function0;",
        "",
        "onValueChangeFinished",
        "Lkotlin/ranges/ClosedFloatingPointRange;",
        "valueRange",
        "<init>",
        "(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V",
        "",
        "isStart",
        "minPx",
        "maxPx",
        "Landroidx/compose/material3/o00;",
        "offset",
        "D",
        "(ZFFJ)J",
        "userValue",
        "C",
        "(FFF)F",
        "B",
        "(ZF)V",
        "V",
        "()V",
        "a",
        "I",
        "v",
        "()I",
        "b",
        "Lkotlin/jvm/functions/Function0;",
        "p",
        "()Lkotlin/jvm/functions/Function0;",
        "O",
        "(Lkotlin/jvm/functions/Function0;)V",
        "c",
        "Lkotlin/ranges/ClosedFloatingPointRange;",
        "y",
        "()Lkotlin/ranges/ClosedFloatingPointRange;",
        "<set-?>",
        "d",
        "Landroidx/compose/runtime/b5;",
        "f",
        "()F",
        "H",
        "(F)V",
        "activeRangeStartState",
        "e",
        "F",
        "activeRangeEndState",
        "Lkotlin/Function1;",
        "Lkotlin/jvm/functions/Function1;",
        "o",
        "()Lkotlin/jvm/functions/Function1;",
        "N",
        "(Lkotlin/jvm/functions/Function1;)V",
        "onValueChange",
        "",
        "g",
        "[F",
        "w",
        "()[F",
        "tickFractions",
        "h",
        "u",
        "T",
        "startThumbWidth",
        "i",
        "t",
        "S",
        "startThumbHeight",
        "j",
        "k",
        "K",
        "endThumbWidth",
        "J",
        "endThumbHeight",
        "l",
        "Landroidx/compose/runtime/c5;",
        "x",
        "U",
        "(I)V",
        "totalWidth",
        "m",
        "r",
        "Q",
        "rawOffsetStart",
        "n",
        "q",
        "P",
        "rawOffsetEnd",
        "Landroidx/compose/runtime/e5;",
        "z",
        "()Z",
        "(Z)V",
        "isDragging",
        "A",
        "R",
        "isRtl",
        "gestureEndAction",
        "L",
        "s",
        "M",
        "newVal",
        "G",
        "E",
        "coercedActiveRangeStartAsFraction",
        "coercedActiveRangeEndAsFraction",
        "startSteps",
        "endSteps",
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
        "SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/RangeSliderState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3223:1\n81#2:3224\n114#2,2:3225\n81#2:3227\n114#2,2:3228\n81#2:3230\n114#2,2:3231\n81#2:3233\n114#2,2:3234\n81#2:3236\n114#2,2:3237\n81#2:3239\n114#2,2:3240\n81#2:3245\n114#2,2:3246\n81#2:3248\n114#2,2:3249\n81#2:3257\n114#2,2:3258\n81#2:3260\n114#2,2:3261\n78#3:3242\n111#3,2:3243\n85#4:3251\n117#4,2:3252\n85#4:3254\n117#4,2:3255\n1#5:3263\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/RangeSliderState\n*L\n2948#1:3224\n2948#1:3225,2\n2949#1:3227\n2949#1:3228,2\n2985#1:3230\n2985#1:3231,2\n2986#1:3233\n2986#1:3234,2\n2987#1:3236\n2987#1:3237,2\n2988#1:3239\n2988#1:3240,2\n2990#1:3245\n2990#1:3246,2\n2991#1:3248\n2991#1:3249,2\n2998#1:3257\n2998#1:3258,2\n2999#1:3260\n2999#1:3261,2\n2989#1:3242\n2989#1:3243,2\n2992#1:3251\n2992#1:3252,2\n2994#1:3254\n2994#1:3255,2\n*E\n"
    }
.end annotation


# static fields
.field public static final t:Landroidx/compose/material3/ct$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final u:I = 0x8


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

.field private final e:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material3/o00;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ct$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/ct;->t:Landroidx/compose/material3/ct$a;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .prologue
    .line 1
    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/ct;-><init>(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/ranges/ClosedFloatingPointRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFI",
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
    iput p3, p0, Landroidx/compose/material3/ct;->a:I

    .line 4
    iput-object p4, p0, Landroidx/compose/material3/ct;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p5, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 6
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 7
    invoke-static {p2}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 8
    invoke-static {p3}, Landroidx/compose/material3/i00;->h0(I)[F

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/ct;->g:[F

    const/4 p1, 0x0

    .line 9
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->h:Landroidx/compose/runtime/b5;

    .line 10
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->i:Landroidx/compose/runtime/b5;

    .line 11
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->j:Landroidx/compose/runtime/b5;

    .line 12
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->k:Landroidx/compose/runtime/b5;

    const/4 p2, 0x0

    .line 13
    invoke-static {p2}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->l:Landroidx/compose/runtime/c5;

    .line 14
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->m:Landroidx/compose/runtime/b5;

    .line 15
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->n:Landroidx/compose/runtime/b5;

    .line 16
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 p3, 0x0

    const/4 p4, 0x2

    invoke-static {p2, p3, p4, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p5

    iput-object p5, p0, Landroidx/compose/material3/ct;->o:Landroidx/compose/runtime/e5;

    .line 17
    invoke-static {p2, p3, p4, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->p:Landroidx/compose/runtime/e5;

    .line 18
    new-instance p2, Landroidx/compose/material3/zs;

    invoke-direct {p2, p0}, Landroidx/compose/material3/zs;-><init>(Landroidx/compose/material3/ct;)V

    iput-object p2, p0, Landroidx/compose/material3/ct;->q:Lkotlin/jvm/functions/Function1;

    .line 19
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 20
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    return-void
.end method

.method public synthetic constructor <init>(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 2

    .prologue
    and-int/lit8 p7, p6, 0x1

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p7, p6, 0x2

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz p7, :cond_1

    move p2, v1

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    const/4 p3, 0x0

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    const/4 p4, 0x0

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    .line 21
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->e(FF)Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object p5

    :cond_4
    move-object p6, p5

    move-object p5, p4

    move p4, p3

    move p3, p2

    move p2, p1

    move-object p1, p0

    .line 22
    invoke-direct/range {p1 .. p6}, Landroidx/compose/material3/ct;-><init>(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V

    return-void
.end method

.method private final C(FFF)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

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
    iget-object v1, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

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

.method private final D(ZFFJ)J
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v6

    .line 13
    iget-object v0, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 15
    invoke-interface {v0}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/Number;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 24
    move-result v7

    .line 25
    move v1, p1

    .line 26
    move v2, p2

    .line 27
    move v3, p3

    .line 28
    move-wide v4, p4

    .line 29
    invoke-static/range {v1 .. v7}, Landroidx/compose/material3/i00;->f0(ZFFJFF)J

    .line 32
    move-result-wide p1

    .line 33
    return-wide p1
.end method

.method private final F(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final H(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final L(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final M(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public static synthetic a(Landroidx/compose/material3/ct;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ct;->b(Landroidx/compose/material3/ct;Z)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Landroidx/compose/material3/ct;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/ct;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private final d()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final f()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final m()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final n()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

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
    iget-object v0, p0, Landroidx/compose/material3/ct;->p:Landroidx/compose/runtime/e5;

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

.method public final B(ZF)V
    .locals 8

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/compose/material3/ct;->m:Landroidx/compose/runtime/b5;

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 8
    move-result v0

    .line 9
    add-float/2addr v0, p2

    .line 10
    invoke-virtual {p0, v0}, Landroidx/compose/material3/ct;->Q(F)V

    .line 13
    iget-object p2, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 15
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 18
    move-result p2

    .line 19
    iget-object v0, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 21
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 24
    move-result v0

    .line 25
    iget-object v1, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 27
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 30
    move-result v1

    .line 31
    invoke-direct {p0, p2, v0, v1}, Landroidx/compose/material3/ct;->C(FFF)F

    .line 34
    move-result p2

    .line 35
    invoke-virtual {p0, p2}, Landroidx/compose/material3/ct;->P(F)V

    .line 38
    iget-object p2, p0, Landroidx/compose/material3/ct;->n:Landroidx/compose/runtime/b5;

    .line 40
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 43
    move-result p2

    .line 44
    iget-object v0, p0, Landroidx/compose/material3/ct;->m:Landroidx/compose/runtime/b5;

    .line 46
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 49
    move-result v0

    .line 50
    iget-object v1, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 52
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 55
    move-result v1

    .line 56
    invoke-static {v0, v1, p2}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 59
    move-result v0

    .line 60
    iget-object v1, p0, Landroidx/compose/material3/ct;->g:[F

    .line 62
    iget-object v2, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 64
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 67
    move-result v2

    .line 68
    iget-object v3, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 70
    invoke-interface {v3}, Landroidx/compose/runtime/d2;->d()F

    .line 73
    move-result v3

    .line 74
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/i00;->g0(F[FFF)F

    .line 77
    move-result v0

    .line 78
    cmpl-float v1, v0, p2

    .line 80
    if-lez v1, :cond_0

    .line 82
    move v0, p2

    .line 83
    :cond_0
    invoke-static {v0, p2}, Landroidx/compose/material3/i00;->U(FF)J

    .line 86
    move-result-wide v0

    .line 87
    :goto_0
    move-wide v6, v0

    .line 88
    goto :goto_1

    .line 89
    :cond_1
    iget-object v0, p0, Landroidx/compose/material3/ct;->n:Landroidx/compose/runtime/b5;

    .line 91
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 94
    move-result v0

    .line 95
    add-float/2addr v0, p2

    .line 96
    invoke-virtual {p0, v0}, Landroidx/compose/material3/ct;->P(F)V

    .line 99
    iget-object p2, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 101
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 104
    move-result p2

    .line 105
    iget-object v0, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 107
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 110
    move-result v0

    .line 111
    iget-object v1, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 113
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 116
    move-result v1

    .line 117
    invoke-direct {p0, p2, v0, v1}, Landroidx/compose/material3/ct;->C(FFF)F

    .line 120
    move-result p2

    .line 121
    invoke-virtual {p0, p2}, Landroidx/compose/material3/ct;->Q(F)V

    .line 124
    iget-object p2, p0, Landroidx/compose/material3/ct;->m:Landroidx/compose/runtime/b5;

    .line 126
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 129
    move-result p2

    .line 130
    iget-object v0, p0, Landroidx/compose/material3/ct;->n:Landroidx/compose/runtime/b5;

    .line 132
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 135
    move-result v0

    .line 136
    iget-object v1, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 138
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 141
    move-result v1

    .line 142
    invoke-static {v0, p2, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 145
    move-result v0

    .line 146
    iget-object v1, p0, Landroidx/compose/material3/ct;->g:[F

    .line 148
    iget-object v2, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 150
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 153
    move-result v2

    .line 154
    iget-object v3, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 156
    invoke-interface {v3}, Landroidx/compose/runtime/d2;->d()F

    .line 159
    move-result v3

    .line 160
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/i00;->g0(F[FFF)F

    .line 163
    move-result v0

    .line 164
    cmpg-float v1, v0, p2

    .line 166
    if-gez v1, :cond_2

    .line 168
    move v0, p2

    .line 169
    :cond_2
    invoke-static {p2, v0}, Landroidx/compose/material3/i00;->U(FF)J

    .line 172
    move-result-wide v0

    .line 173
    goto :goto_0

    .line 174
    :goto_1
    iget-object p2, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 176
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 179
    move-result v4

    .line 180
    iget-object p2, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 182
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 185
    move-result v5

    .line 186
    move-object v2, p0

    .line 187
    move v3, p1

    .line 188
    invoke-direct/range {v2 .. v7}, Landroidx/compose/material3/ct;->D(ZFFJ)J

    .line 191
    move-result-wide p1

    .line 192
    iget-object v0, v2, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 194
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 197
    move-result v0

    .line 198
    iget-object v1, v2, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 200
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 203
    move-result v1

    .line 204
    invoke-static {v0, v1}, Landroidx/compose/material3/i00;->U(FF)J

    .line 207
    move-result-wide v0

    .line 208
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/material3/o00;->e(JJ)Z

    .line 211
    move-result v0

    .line 212
    if-nez v0, :cond_4

    .line 214
    iget-object v0, v2, Landroidx/compose/material3/ct;->f:Lkotlin/jvm/functions/Function1;

    .line 216
    if-eqz v0, :cond_3

    .line 218
    if-eqz v0, :cond_4

    .line 220
    invoke-static {p1, p2}, Landroidx/compose/material3/o00;->b(J)Landroidx/compose/material3/o00;

    .line 223
    move-result-object p1

    .line 224
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    return-void

    .line 228
    :cond_3
    invoke-static {p1, p2}, Landroidx/compose/material3/o00;->j(J)F

    .line 231
    move-result v0

    .line 232
    invoke-virtual {p0, v0}, Landroidx/compose/material3/ct;->G(F)V

    .line 235
    invoke-static {p1, p2}, Landroidx/compose/material3/o00;->g(J)F

    .line 238
    move-result p1

    .line 239
    invoke-virtual {p0, p1}, Landroidx/compose/material3/ct;->E(F)V

    .line 242
    :cond_4
    return-void
.end method

.method public final E(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 9
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Number;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 18
    move-result v1

    .line 19
    invoke-static {p1, v0, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 22
    move-result p1

    .line 23
    iget-object v0, p0, Landroidx/compose/material3/ct;->g:[F

    .line 25
    iget-object v1, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 27
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Number;

    .line 33
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 36
    move-result v1

    .line 37
    iget-object v2, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 39
    invoke-interface {v2}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Number;

    .line 45
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 48
    move-result v2

    .line 49
    invoke-static {p1, v0, v1, v2}, Landroidx/compose/material3/i00;->g0(F[FFF)F

    .line 52
    move-result p1

    .line 53
    invoke-direct {p0, p1}, Landroidx/compose/material3/ct;->F(F)V

    .line 56
    return-void
.end method

.method public final G(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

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
    iget-object v1, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 15
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 18
    move-result v1

    .line 19
    invoke-static {p1, v0, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 22
    move-result p1

    .line 23
    iget-object v0, p0, Landroidx/compose/material3/ct;->g:[F

    .line 25
    iget-object v1, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 27
    invoke-interface {v1}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Number;

    .line 33
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 36
    move-result v1

    .line 37
    iget-object v2, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 39
    invoke-interface {v2}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Number;

    .line 45
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 48
    move-result v2

    .line 49
    invoke-static {p1, v0, v1, v2}, Landroidx/compose/material3/i00;->g0(F[FFF)F

    .line 52
    move-result p1

    .line 53
    invoke-direct {p0, p1}, Landroidx/compose/material3/ct;->H(F)V

    .line 56
    return-void
.end method

.method public final I(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final J(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->k:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final K(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final N(Lkotlin/jvm/functions/Function1;)V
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
            "Landroidx/compose/material3/o00;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ct;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final O(Lkotlin/jvm/functions/Function0;)V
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
    iput-object p1, p0, Landroidx/compose/material3/ct;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final P(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->n:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final Q(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->m:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final R(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->p:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final S(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->i:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final T(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->h:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final U(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->l:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method public final V()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->l:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    iget-object v1, p0, Landroidx/compose/material3/ct;->j:Landroidx/compose/runtime/b5;

    .line 10
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x2

    .line 15
    int-to-float v2, v2

    .line 16
    div-float/2addr v1, v2

    .line 17
    sub-float/2addr v0, v1

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Landroidx/compose/material3/ct;->h:Landroidx/compose/runtime/b5;

    .line 25
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 28
    move-result v1

    .line 29
    div-float/2addr v1, v2

    .line 30
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 33
    move-result v1

    .line 34
    invoke-virtual {p0}, Landroidx/compose/material3/ct;->z()Z

    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_1

    .line 40
    iget-object v2, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 42
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 45
    move-result v2

    .line 46
    cmpg-float v2, v2, v1

    .line 48
    if-nez v2, :cond_0

    .line 50
    iget-object v2, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 52
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 55
    move-result v2

    .line 56
    cmpg-float v2, v2, v0

    .line 58
    if-nez v2, :cond_0

    .line 60
    iget-object v2, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 62
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 65
    move-result v2

    .line 66
    iget-object v3, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 68
    invoke-interface {v3}, Landroidx/compose/runtime/d2;->d()F

    .line 71
    move-result v3

    .line 72
    cmpg-float v2, v2, v3

    .line 74
    if-nez v2, :cond_0

    .line 76
    return-void

    .line 77
    :cond_0
    invoke-direct {p0, v1}, Landroidx/compose/material3/ct;->M(F)V

    .line 80
    invoke-direct {p0, v0}, Landroidx/compose/material3/ct;->L(F)V

    .line 83
    iget-object v0, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 85
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 88
    move-result v0

    .line 89
    iget-object v1, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 91
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 94
    move-result v1

    .line 95
    iget-object v2, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 97
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 100
    move-result v2

    .line 101
    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/material3/ct;->C(FFF)F

    .line 104
    move-result v0

    .line 105
    invoke-virtual {p0, v0}, Landroidx/compose/material3/ct;->Q(F)V

    .line 108
    iget-object v0, p0, Landroidx/compose/material3/ct;->s:Landroidx/compose/runtime/b5;

    .line 110
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 113
    move-result v0

    .line 114
    iget-object v1, p0, Landroidx/compose/material3/ct;->r:Landroidx/compose/runtime/b5;

    .line 116
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 119
    move-result v1

    .line 120
    iget-object v2, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 122
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 125
    move-result v2

    .line 126
    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/material3/ct;->C(FFF)F

    .line 129
    move-result v0

    .line 130
    invoke-virtual {p0, v0}, Landroidx/compose/material3/ct;->P(F)V

    .line 133
    :cond_1
    return-void
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final g()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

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
    iget-object v1, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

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
    iget-object v2, p0, Landroidx/compose/material3/ct;->e:Landroidx/compose/runtime/b5;

    .line 27
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 30
    move-result v2

    .line 31
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/i00;->Z(FFF)F

    .line 34
    move-result v0

    .line 35
    return v0
.end method

.method public final h()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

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
    iget-object v1, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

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
    iget-object v2, p0, Landroidx/compose/material3/ct;->d:Landroidx/compose/runtime/b5;

    .line 27
    invoke-interface {v2}, Landroidx/compose/runtime/d2;->d()F

    .line 30
    move-result v2

    .line 31
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/i00;->Z(FFF)F

    .line 34
    move-result v0

    .line 35
    return v0
.end method

.method public final i()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/ct;->a:I

    .line 3
    int-to-float v0, v0

    .line 4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    invoke-virtual {p0}, Landroidx/compose/material3/ct;->h()F

    .line 9
    move-result v2

    .line 10
    sub-float/2addr v1, v2

    .line 11
    mul-float/2addr v1, v0

    .line 12
    float-to-double v0, v1

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 16
    move-result-wide v0

    .line 17
    double-to-float v0, v0

    .line 18
    float-to-int v0, v0

    .line 19
    return v0
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->k:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final k()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final l()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->q:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final o()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/material3/o00;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final p()Lkotlin/jvm/functions/Function0;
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
    iget-object v0, p0, Landroidx/compose/material3/ct;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final q()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->n:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final r()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->m:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final s()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/ct;->a:I

    .line 3
    int-to-float v0, v0

    .line 4
    invoke-virtual {p0}, Landroidx/compose/material3/ct;->g()F

    .line 7
    move-result v1

    .line 8
    mul-float/2addr v1, v0

    .line 9
    float-to-double v0, v1

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 13
    move-result-wide v0

    .line 14
    double-to-float v0, v0

    .line 15
    float-to-int v0, v0

    .line 16
    return v0
.end method

.method public final t()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->i:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final u()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->h:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final v()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/ct;->a:I

    .line 3
    return v0
.end method

.method public final w()[F
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->g:[F

    .line 3
    return-object v0
.end method

.method public final x()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->l:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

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
    iget-object v0, p0, Landroidx/compose/material3/ct;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    return-object v0
.end method

.method public final z()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ct;->o:Landroidx/compose/runtime/e5;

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
