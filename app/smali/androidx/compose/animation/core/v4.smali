.class public final Landroidx/compose/animation/core/v4;
.super Ljava/lang/Object;
.source "VectorConverters.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVectorConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,175:1\n132#2:176\n197#2:177\n53#3,3:178\n60#3:182\n70#3:185\n53#3,3:187\n60#3:191\n70#3:194\n53#3,3:196\n80#3:201\n85#3:203\n90#3:205\n80#3:211\n57#4:181\n61#4:184\n22#5:183\n22#5:192\n26#5:199\n26#5:206\n26#5:208\n33#6:186\n65#7:190\n69#7:193\n30#8:195\n32#9:200\n54#10:202\n59#10:204\n105#11:207\n105#11:209\n30#12:210\n*S KotlinDebug\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n129#1:176\n129#1:177\n129#1:178,3\n135#1:182\n135#1:185\n136#1:187,3\n142#1:191\n142#1:194\n143#1:196,3\n150#1:201\n160#1:203\n160#1:205\n162#1:211\n135#1:181\n135#1:184\n135#1:183\n142#1:192\n150#1:199\n163#1:206\n164#1:208\n136#1:186\n142#1:190\n142#1:193\n143#1:195\n150#1:200\n160#1:202\n160#1:204\n163#1:207\n164#1:209\n162#1:210\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b6\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\u0008\u0000\u0010\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a(\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\tH\u0080\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000e\" \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\" \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0011\" \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0011\" \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0011\" \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u0011\" \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u0011\" \u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010\u0011\" \u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001a0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\u0011\" \u0010,\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010\u0011\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u0006*\u00020-8F\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010/\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0006*\u0002018F\u00a2\u0006\u0006\u001a\u0004\u00082\u00103\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0\u0006*\u0002048F\u00a2\u0006\u0006\u001a\u0004\u00085\u00106\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u0006*\u0002078F\u00a2\u0006\u0006\u001a\u0004\u00088\u00109\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020:8F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010<\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020=8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0000\u0010>\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001a0\u0006*\u00020?8F\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010A\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020B8F\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010D\"!\u00100\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001a0\u0006*\u00020E8F\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010G\u00a8\u0006H"
    }
    d2 = {
        "T",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Lkotlin/Function1;",
        "convertToVector",
        "convertFromVector",
        "Landroidx/compose/animation/core/b4;",
        "K",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/b4;",
        "",
        "start",
        "stop",
        "fraction",
        "U",
        "(FFF)F",
        "Landroidx/compose/animation/core/r;",
        "a",
        "Landroidx/compose/animation/core/b4;",
        "FloatToVector",
        "",
        "b",
        "IntToVector",
        "Landroidx/compose/ui/unit/i;",
        "c",
        "DpToVector",
        "Landroidx/compose/ui/unit/k;",
        "Landroidx/compose/animation/core/s;",
        "d",
        "DpOffsetToVector",
        "Lo0/n;",
        "e",
        "SizeToVector",
        "Lo0/g;",
        "f",
        "OffsetToVector",
        "Landroidx/compose/ui/unit/r;",
        "g",
        "IntOffsetToVector",
        "Landroidx/compose/ui/unit/v;",
        "h",
        "IntSizeToVector",
        "Lo0/j;",
        "Landroidx/compose/animation/core/u;",
        "i",
        "RectToVector",
        "Lkotlin/Float$Companion;",
        "P",
        "(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;",
        "VectorConverter",
        "Lkotlin/Int$Companion;",
        "Q",
        "(Lkotlin/jvm/internal/IntCompanionObject;)Landroidx/compose/animation/core/b4;",
        "Lo0/j$a;",
        "S",
        "(Lo0/j$a;)Landroidx/compose/animation/core/b4;",
        "Landroidx/compose/ui/unit/i$a;",
        "L",
        "(Landroidx/compose/ui/unit/i$a;)Landroidx/compose/animation/core/b4;",
        "Landroidx/compose/ui/unit/k$a;",
        "M",
        "(Landroidx/compose/ui/unit/k$a;)Landroidx/compose/animation/core/b4;",
        "Lo0/n$a;",
        "(Lo0/n$a;)Landroidx/compose/animation/core/b4;",
        "Lo0/g$a;",
        "R",
        "(Lo0/g$a;)Landroidx/compose/animation/core/b4;",
        "Landroidx/compose/ui/unit/r$a;",
        "N",
        "(Landroidx/compose/ui/unit/r$a;)Landroidx/compose/animation/core/b4;",
        "Landroidx/compose/ui/unit/v$a;",
        "O",
        "(Landroidx/compose/ui/unit/v$a;)Landroidx/compose/animation/core/b4;",
        "animation-core"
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
        "SMAP\nVectorConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,175:1\n132#2:176\n197#2:177\n53#3,3:178\n60#3:182\n70#3:185\n53#3,3:187\n60#3:191\n70#3:194\n53#3,3:196\n80#3:201\n85#3:203\n90#3:205\n80#3:211\n57#4:181\n61#4:184\n22#5:183\n22#5:192\n26#5:199\n26#5:206\n26#5:208\n33#6:186\n65#7:190\n69#7:193\n30#8:195\n32#9:200\n54#10:202\n59#10:204\n105#11:207\n105#11:209\n30#12:210\n*S KotlinDebug\n*F\n+ 1 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n129#1:176\n129#1:177\n129#1:178,3\n135#1:182\n135#1:185\n136#1:187,3\n142#1:191\n142#1:194\n143#1:196,3\n150#1:201\n160#1:203\n160#1:205\n162#1:211\n135#1:181\n135#1:184\n135#1:183\n142#1:192\n150#1:199\n163#1:206\n164#1:208\n136#1:186\n142#1:190\n142#1:193\n143#1:195\n150#1:200\n160#1:202\n160#1:204\n163#1:207\n164#1:209\n162#1:210\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/k;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Lo0/n;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Lo0/g;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final h:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Lo0/j;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/d4;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/animation/core/u4;

    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 13
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 16
    sput-object v2, Landroidx/compose/animation/core/v4;->a:Landroidx/compose/animation/core/b4;

    .line 18
    new-instance v0, Landroidx/compose/animation/core/e4;

    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    new-instance v1, Landroidx/compose/animation/core/f4;

    .line 25
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 30
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 33
    sput-object v2, Landroidx/compose/animation/core/v4;->b:Landroidx/compose/animation/core/b4;

    .line 35
    new-instance v0, Landroidx/compose/animation/core/g4;

    .line 37
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 40
    new-instance v1, Landroidx/compose/animation/core/h4;

    .line 42
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 45
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 47
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 50
    sput-object v2, Landroidx/compose/animation/core/v4;->c:Landroidx/compose/animation/core/b4;

    .line 52
    new-instance v0, Landroidx/compose/animation/core/i4;

    .line 54
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 57
    new-instance v1, Landroidx/compose/animation/core/j4;

    .line 59
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 62
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 64
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 67
    sput-object v2, Landroidx/compose/animation/core/v4;->d:Landroidx/compose/animation/core/b4;

    .line 69
    new-instance v0, Landroidx/compose/animation/core/k4;

    .line 71
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 74
    new-instance v1, Landroidx/compose/animation/core/l4;

    .line 76
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 79
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 81
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 84
    sput-object v2, Landroidx/compose/animation/core/v4;->e:Landroidx/compose/animation/core/b4;

    .line 86
    new-instance v0, Landroidx/compose/animation/core/m4;

    .line 88
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 91
    new-instance v1, Landroidx/compose/animation/core/n4;

    .line 93
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 96
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 98
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 101
    sput-object v2, Landroidx/compose/animation/core/v4;->f:Landroidx/compose/animation/core/b4;

    .line 103
    new-instance v0, Landroidx/compose/animation/core/o4;

    .line 105
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 108
    new-instance v1, Landroidx/compose/animation/core/p4;

    .line 110
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 113
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 115
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 118
    sput-object v2, Landroidx/compose/animation/core/v4;->g:Landroidx/compose/animation/core/b4;

    .line 120
    new-instance v0, Landroidx/compose/animation/core/q4;

    .line 122
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 125
    new-instance v1, Landroidx/compose/animation/core/r4;

    .line 127
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 130
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 132
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 135
    sput-object v2, Landroidx/compose/animation/core/v4;->h:Landroidx/compose/animation/core/b4;

    .line 137
    new-instance v0, Landroidx/compose/animation/core/s4;

    .line 139
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 142
    new-instance v1, Landroidx/compose/animation/core/t4;

    .line 144
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 147
    new-instance v2, Landroidx/compose/animation/core/c4;

    .line 149
    invoke-direct {v2, v0, v1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 152
    sput-object v2, Landroidx/compose/animation/core/v4;->i:Landroidx/compose/animation/core/b4;

    .line 154
    return-void
.end method

.method private static final A(Landroidx/compose/ui/unit/v;)Landroidx/compose/animation/core/s;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/s;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/unit/v;->q()J

    .line 6
    move-result-wide v1

    .line 7
    const/16 v3, 0x20

    .line 9
    shr-long/2addr v1, v3

    .line 10
    long-to-int v1, v1

    .line 11
    int-to-float v1, v1

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/unit/v;->q()J

    .line 15
    move-result-wide v2

    .line 16
    const-wide v4, 0xffffffffL

    .line 21
    and-long/2addr v2, v4

    .line 22
    long-to-int p0, v2

    .line 23
    int-to-float p0, p0

    .line 24
    invoke-direct {v0, v1, p0}, Landroidx/compose/animation/core/s;-><init>(FF)V

    .line 27
    return-object v0
.end method

.method private static final B(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/v;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->f()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-gez v0, :cond_0

    .line 12
    move v0, v1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->g()F

    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 20
    move-result p0

    .line 21
    if-gez p0, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move v1, p0

    .line 25
    :goto_0
    int-to-long v2, v0

    .line 26
    const/16 p0, 0x20

    .line 28
    shl-long/2addr v2, p0

    .line 29
    int-to-long v0, v1

    .line 30
    const-wide v4, 0xffffffffL

    .line 35
    and-long/2addr v0, v4

    .line 36
    or-long/2addr v0, v2

    .line 37
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method private static final C(I)Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/r;

    .line 3
    int-to-float p0, p0

    .line 4
    invoke-direct {v0, p0}, Landroidx/compose/animation/core/r;-><init>(F)V

    .line 7
    return-object v0
.end method

.method private static final D(Landroidx/compose/animation/core/r;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/r;->f()F

    .line 4
    move-result p0

    .line 5
    float-to-int p0, p0

    .line 6
    return p0
.end method

.method private static final E(Lo0/g;)Landroidx/compose/animation/core/s;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/s;

    .line 3
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 6
    move-result-wide v1

    .line 7
    const/16 v3, 0x20

    .line 9
    shr-long/2addr v1, v3

    .line 10
    long-to-int v1, v1

    .line 11
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 18
    move-result-wide v2

    .line 19
    const-wide v4, 0xffffffffL

    .line 24
    and-long/2addr v2, v4

    .line 25
    long-to-int p0, v2

    .line 26
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    move-result p0

    .line 30
    invoke-direct {v0, v1, p0}, Landroidx/compose/animation/core/s;-><init>(FF)V

    .line 33
    return-object v0
.end method

.method private static final F(Landroidx/compose/animation/core/s;)Lo0/g;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->f()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->g()F

    .line 8
    move-result p0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    move-result p0

    .line 18
    int-to-long v2, p0

    .line 19
    const/16 p0, 0x20

    .line 21
    shl-long/2addr v0, p0

    .line 22
    const-wide v4, 0xffffffffL

    .line 27
    and-long/2addr v2, v4

    .line 28
    or-long/2addr v0, v2

    .line 29
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private static final G(Lo0/j;)Landroidx/compose/animation/core/u;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/u;

    .line 3
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 18
    move-result p0

    .line 19
    invoke-direct {v0, v1, v2, v3, p0}, Landroidx/compose/animation/core/u;-><init>(FFFF)V

    .line 22
    return-object v0
.end method

.method private static final H(Landroidx/compose/animation/core/u;)Lo0/j;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/animation/core/u;->f()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/animation/core/u;->g()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Landroidx/compose/animation/core/u;->h()F

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Landroidx/compose/animation/core/u;->i()F

    .line 18
    move-result p0

    .line 19
    invoke-direct {v0, v1, v2, v3, p0}, Lo0/j;-><init>(FFFF)V

    .line 22
    return-object v0
.end method

.method private static final I(Lo0/n;)Landroidx/compose/animation/core/s;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/s;

    .line 3
    invoke-virtual {p0}, Lo0/n;->y()J

    .line 6
    move-result-wide v1

    .line 7
    const/16 v3, 0x20

    .line 9
    shr-long/2addr v1, v3

    .line 10
    long-to-int v1, v1

    .line 11
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Lo0/n;->y()J

    .line 18
    move-result-wide v2

    .line 19
    const-wide v4, 0xffffffffL

    .line 24
    and-long/2addr v2, v4

    .line 25
    long-to-int p0, v2

    .line 26
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    move-result p0

    .line 30
    invoke-direct {v0, v1, p0}, Landroidx/compose/animation/core/s;-><init>(FF)V

    .line 33
    return-object v0
.end method

.method private static final J(Landroidx/compose/animation/core/s;)Lo0/n;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->f()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->g()F

    .line 8
    move-result p0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    move-result p0

    .line 18
    int-to-long v2, p0

    .line 19
    const/16 p0, 0x20

    .line 21
    shl-long/2addr v0, p0

    .line 22
    const-wide v4, 0xffffffffL

    .line 27
    and-long/2addr v2, v4

    .line 28
    or-long/2addr v0, v2

    .line 29
    invoke-static {v0, v1}, Lo0/n;->c(J)Lo0/n;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static final K(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/b4;
    .locals 1
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "V:",
            "Landroidx/compose/animation/core/v;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+TV;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;+TT;>;)",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/c4;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/animation/core/c4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method public static final L(Landroidx/compose/ui/unit/i$a;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Landroidx/compose/ui/unit/i$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/i$a;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->c:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final M(Landroidx/compose/ui/unit/k$a;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Landroidx/compose/ui/unit/k$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/k$a;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/k;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->d:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final N(Landroidx/compose/ui/unit/r$a;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Landroidx/compose/ui/unit/r$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/r$a;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/r;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->g:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final O(Landroidx/compose/ui/unit/v$a;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Landroidx/compose/ui/unit/v$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/v$a;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->h:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Lkotlin/jvm/internal/FloatCompanionObject;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/FloatCompanionObject;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->a:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final Q(Lkotlin/jvm/internal/IntCompanionObject;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Lkotlin/jvm/internal/IntCompanionObject;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/IntCompanionObject;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->b:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final R(Lo0/g$a;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Lo0/g$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo0/g$a;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Lo0/g;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->f:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final S(Lo0/j$a;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Lo0/j$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo0/j$a;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Lo0/j;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->i:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final T(Lo0/n$a;)Landroidx/compose/animation/core/b4;
    .locals 0
    .param p0    # Lo0/n$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo0/n$a;",
            ")",
            "Landroidx/compose/animation/core/b4<",
            "Lo0/n;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/animation/core/v4;->e:Landroidx/compose/animation/core/b4;

    .line 3
    return-object p0
.end method

.method public static final U(FFF)F
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-float v0, v0

    .line 3
    sub-float/2addr v0, p2

    .line 4
    mul-float/2addr v0, p0

    .line 5
    mul-float/2addr p1, p2

    .line 6
    add-float/2addr p1, v0

    .line 7
    return p1
.end method

.method public static synthetic a(Landroidx/compose/ui/unit/v;)Landroidx/compose/animation/core/s;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->A(Landroidx/compose/ui/unit/v;)Landroidx/compose/animation/core/s;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/unit/i;)Landroidx/compose/animation/core/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->u(Landroidx/compose/ui/unit/i;)Landroidx/compose/animation/core/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lo0/n;)Landroidx/compose/animation/core/s;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->I(Lo0/n;)Landroidx/compose/animation/core/s;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/animation/core/r;)Landroidx/compose/ui/unit/i;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->v(Landroidx/compose/animation/core/r;)Landroidx/compose/ui/unit/i;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(F)Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/r;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/animation/core/r;-><init>(F)V

    .line 6
    return-object v0
.end method

.method public static f(Landroidx/compose/animation/core/r;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/r;->f()F

    .line 4
    move-result p0

    .line 5
    float-to-int p0, p0

    .line 6
    return p0
.end method

.method public static synthetic g(Landroidx/compose/ui/unit/k;)Landroidx/compose/animation/core/s;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->s(Landroidx/compose/ui/unit/k;)Landroidx/compose/animation/core/s;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/v;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->B(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/v;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/k;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->t(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/k;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static j(Landroidx/compose/animation/core/r;)F
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/r;->f()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic k(Landroidx/compose/ui/unit/r;)Landroidx/compose/animation/core/s;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->y(Landroidx/compose/ui/unit/r;)Landroidx/compose/animation/core/s;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(I)Landroidx/compose/animation/core/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->C(I)Landroidx/compose/animation/core/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->z(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/animation/core/s;)Lo0/g;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->F(Landroidx/compose/animation/core/s;)Lo0/g;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/animation/core/s;)Lo0/n;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->J(Landroidx/compose/animation/core/s;)Lo0/n;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Lo0/g;)Landroidx/compose/animation/core/s;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->E(Lo0/g;)Landroidx/compose/animation/core/s;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Landroidx/compose/animation/core/u;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->H(Landroidx/compose/animation/core/u;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic r(Lo0/j;)Landroidx/compose/animation/core/u;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/v4;->G(Lo0/j;)Landroidx/compose/animation/core/u;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final s(Landroidx/compose/ui/unit/k;)Landroidx/compose/animation/core/s;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/s;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/unit/k;->r()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/k;->j(J)F

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/unit/k;->r()J

    .line 14
    move-result-wide v2

    .line 15
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/k;->l(J)F

    .line 18
    move-result p0

    .line 19
    invoke-direct {v0, v1, p0}, Landroidx/compose/animation/core/s;-><init>(FF)V

    .line 22
    return-object v0
.end method

.method private static final t(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/k;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->f()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->g()F

    .line 8
    move-result p0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    move-result p0

    .line 18
    int-to-long v2, p0

    .line 19
    const/16 p0, 0x20

    .line 21
    shl-long/2addr v0, p0

    .line 22
    const-wide v4, 0xffffffffL

    .line 27
    and-long/2addr v2, v4

    .line 28
    or-long/2addr v0, v2

    .line 29
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/k;->c(J)Landroidx/compose/ui/unit/k;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private static final u(Landroidx/compose/ui/unit/i;)Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/r;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/unit/i;->u()F

    .line 6
    move-result p0

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/animation/core/r;-><init>(F)V

    .line 10
    return-object v0
.end method

.method private static final v(Landroidx/compose/animation/core/r;)Landroidx/compose/ui/unit/i;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/r;->f()F

    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final w(F)Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/r;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/animation/core/r;-><init>(F)V

    .line 6
    return-object v0
.end method

.method private static final x(Landroidx/compose/animation/core/r;)F
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/r;->f()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final y(Landroidx/compose/ui/unit/r;)Landroidx/compose/animation/core/s;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/s;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/unit/r;->x()J

    .line 6
    move-result-wide v1

    .line 7
    const/16 v3, 0x20

    .line 9
    shr-long/2addr v1, v3

    .line 10
    long-to-int v1, v1

    .line 11
    int-to-float v1, v1

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/unit/r;->x()J

    .line 15
    move-result-wide v2

    .line 16
    const-wide v4, 0xffffffffL

    .line 21
    and-long/2addr v2, v4

    .line 22
    long-to-int p0, v2

    .line 23
    int-to-float p0, p0

    .line 24
    invoke-direct {v0, v1, p0}, Landroidx/compose/animation/core/s;-><init>(FF)V

    .line 27
    return-object v0
.end method

.method private static final z(Landroidx/compose/animation/core/s;)Landroidx/compose/ui/unit/r;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->f()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/animation/core/s;->g()F

    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 16
    move-result p0

    .line 17
    int-to-long v0, v0

    .line 18
    const/16 v2, 0x20

    .line 20
    shl-long/2addr v0, v2

    .line 21
    int-to-long v2, p0

    .line 22
    const-wide v4, 0xffffffffL

    .line 27
    and-long/2addr v2, v4

    .line 28
    or-long/2addr v0, v2

    .line 29
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
