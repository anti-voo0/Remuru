.class public final Landroidx/compose/foundation/layout/e3;
.super Ljava/lang/Object;
.source "FlexBox.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexWrap$Companion\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2499:1\n2474#1,12:2570\n81#2,6:2500\n88#2,6:2515\n96#2:2524\n402#3,9:2506\n411#3,3:2521\n1047#4,6:2525\n2053#5:2531\n2053#5:2558\n1367#6,10:2532\n1367#6,10:2559\n134#7,2:2542\n35#7,5:2544\n136#7:2549\n35#7,5:2550\n35#7,3:2555\n39#7:2569\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxKt\n*L\n2496#1:2570,12\n140#1:2500,6\n140#1:2515,6\n140#1:2524\n140#1:2506,9\n140#1:2521,3\n158#1:2525,6\n1146#1:2531\n1177#1:2558\n1146#1:2532,10\n1177#1:2559,10\n1147#1:2542,2\n1147#1:2544,5\n1147#1:2549\n1151#1:2550,5\n1172#1:2555,3\n1172#1:2569\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001aB\u0010\n\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u0007\u00a2\u0006\u0002\u0008\u0008H\u0087\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u00020\u000e2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000cH\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001aM\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u001d\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018\u00a2\u0006\u0002\u0008\u0008H\u0082\u0008\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001al\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u00162\u001d\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018\u00a2\u0006\u0002\u0008\u00082\u001d\u0010\u001d\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018\u00a2\u0006\u0002\u0008\u0008H\u0082\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001aY\u0010&\u001a\u00020\u0006\"\u0004\u0008\u0000\u0010 *\u0012\u0012\u0004\u0012\u00028\u00000!j\u0008\u0012\u0004\u0012\u00028\u0000`\"2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0004H\u0082\u0008\u0082\u0002\u0008\n\u0006\u0008\u0001\u0012\u0002\u0010\u0003\u00a2\u0006\u0004\u0008&\u0010\'\u001aY\u0010)\u001a\u00020\u0016\"\u0004\u0008\u0000\u0010 *\u0012\u0012\u0004\u0012\u00028\u00000!j\u0008\u0012\u0004\u0012\u00028\u0000`\"2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0004H\u0082\u0008\u0082\u0002\u0008\n\u0006\u0008\u0001\u0012\u0002\u0010\u0003\u00a2\u0006\u0004\u0008)\u0010*\"\u001a\u0010/\u001a\u00020+8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010,\u001a\u0004\u0008-\u0010.\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/foundation/layout/c3;",
        "config",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/i3;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/c3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/runtime/d9;",
        "flexBoxConfigState",
        "Landroidx/compose/ui/layout/f1;",
        "d",
        "(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;",
        "Landroidx/compose/foundation/layout/u8;",
        "flexBoxConfig",
        "",
        "Landroidx/compose/ui/layout/a0;",
        "measurables",
        "",
        "crossAxisAvailable",
        "Lkotlin/Function2;",
        "mainAxisSize",
        "g",
        "(Landroidx/compose/foundation/layout/u8;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I",
        "mainAxisAvailable",
        "crossAxisSize",
        "f",
        "(Landroidx/compose/foundation/layout/u8;Ljava/util/List;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)I",
        "T",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "fromIndex",
        "toIndex",
        "action",
        "b",
        "(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function1;)V",
        "selector",
        "c",
        "(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function1;)I",
        "Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/unit/e;",
        "e",
        "()Landroidx/compose/ui/unit/e;",
        "DefaultDensity",
        "foundation-layout"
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
        "SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexWrap$Companion\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2499:1\n2474#1,12:2570\n81#2,6:2500\n88#2,6:2515\n96#2:2524\n402#3,9:2506\n411#3,3:2521\n1047#4,6:2525\n2053#5:2531\n2053#5:2558\n1367#6,10:2532\n1367#6,10:2559\n134#7,2:2542\n35#7,5:2544\n136#7:2549\n35#7,5:2550\n35#7,3:2555\n39#7:2569\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxKt\n*L\n2496#1:2570,12\n140#1:2500,6\n140#1:2515,6\n140#1:2524\n140#1:2506,9\n140#1:2521,3\n158#1:2525,6\n1146#1:2531\n1177#1:2558\n1146#1:2532,10\n1177#1:2559,10\n1147#1:2542,2\n1147#1:2544,5\n1147#1:2549\n1151#1:2550,5\n1172#1:2555,3\n1172#1:2569\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/e3$a;

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/layout/e3$a;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/layout/e3;->a:Landroidx/compose/ui/unit/e;

    .line 8
    return-void
.end method

.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/c3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 4
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/c3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/layout/m2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1e92
        key = -0x79de3c0f
        startOffset = 0x1d0b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/layout/c3;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/i3;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    sget-object p1, Landroidx/compose/foundation/layout/c3;->a:Landroidx/compose/foundation/layout/c3$a;

    .line 13
    :cond_1
    shr-int/lit8 p4, p4, 0x3

    .line 15
    and-int/lit8 p5, p4, 0xe

    .line 17
    invoke-static {p1, p3, p5}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 20
    move-result-object p1

    .line 21
    const/4 p5, 0x0

    .line 22
    invoke-static {p1, p3, p5}, Landroidx/compose/foundation/layout/e3;->d(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 25
    move-result-object p1

    .line 26
    invoke-static {p3, p5}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 29
    move-result-wide v0

    .line 30
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 33
    move-result p5

    .line 34
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 37
    move-result-object v0

    .line 38
    invoke-static {p3, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object p0

    .line 42
    sget-object v1, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 44
    invoke-virtual {v1}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 47
    move-result-object v2

    .line 48
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 51
    move-result-object v3

    .line 52
    if-eqz v3, :cond_3

    .line 54
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->A()V

    .line 57
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_2

    .line 63
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->v()V

    .line 70
    :goto_0
    invoke-static {v1, p3, p1, p3, v0}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 73
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object p1

    .line 77
    invoke-static {v1, p3, p1, p3}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 80
    move-result-object p1

    .line 81
    invoke-static {p3, p0, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 84
    sget-object p0, Landroidx/compose/foundation/layout/j3;->a:Landroidx/compose/foundation/layout/j3;

    .line 86
    and-int/lit8 p1, p4, 0x70

    .line 88
    or-int/lit8 p1, p1, 0x6

    .line 90
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    move-result-object p1

    .line 94
    invoke-interface {p2, p0, p3, p1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->y()V

    .line 100
    return-void

    .line 101
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 104
    const/4 p0, 0x0

    .line 105
    throw p0
.end method

.method private static final b(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/ArrayList<",
            "TT;>;II",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x5d

    .line 3
    const-string v1, ") is out of bounds [0, "

    .line 5
    if-ltz p1, :cond_2

    .line 7
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v2

    .line 11
    if-gt p1, v2, :cond_2

    .line 13
    if-ltz p2, :cond_1

    .line 15
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v2

    .line 19
    if-gt p2, v2, :cond_1

    .line 21
    :goto_0
    if-ge p1, p2, :cond_0

    .line 23
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    add-int/lit8 p1, p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void

    .line 34
    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 36
    const-string p3, "toIndex ("

    .line 38
    invoke-static {p3, p2, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 45
    move-result p0

    .line 46
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    move-result-object p0

    .line 56
    invoke-direct {p1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 59
    throw p1

    .line 60
    :cond_2
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 62
    const-string p3, "fromIndex ("

    .line 64
    invoke-static {p3, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 71
    move-result p0

    .line 72
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    move-result-object p0

    .line 82
    invoke-direct {p2, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 85
    throw p2
.end method

.method private static final c(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function1;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/ArrayList<",
            "TT;>;II",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x5d

    .line 3
    const-string v1, ") is out of bounds [0, "

    .line 5
    if-ltz p1, :cond_2

    .line 7
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v2

    .line 11
    if-gt p1, v2, :cond_2

    .line 13
    if-ltz p2, :cond_1

    .line 15
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v2

    .line 19
    if-gt p2, v2, :cond_1

    .line 21
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-ge p1, p2, :cond_0

    .line 24
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/Number;

    .line 34
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 37
    move-result v1

    .line 38
    add-int/2addr v0, v1

    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return v0

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 45
    const-string p3, "toIndex ("

    .line 47
    invoke-static {p3, p2, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 54
    move-result p0

    .line 55
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object p0

    .line 65
    invoke-direct {p1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 68
    throw p1

    .line 69
    :cond_2
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 71
    const-string p3, "fromIndex ("

    .line 73
    invoke-static {p3, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 80
    move-result p0

    .line 81
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 87
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    move-result-object p0

    .line 91
    invoke-direct {p2, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 94
    throw p2
.end method

.method public static final d(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;
    .locals 3
    .param p0    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/layout/m2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2041
        key = 0x39239202
        startOffset = 0x1f67
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Landroidx/compose/foundation/layout/c3;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/ui/layout/f1;"
        }
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.layout.flexMultiContentMeasurePolicy (FlexBox.kt:156)"

    .line 9
    const v1, 0x39239202

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p2, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x4

    .line 21
    if-le v0, v1, :cond_1

    .line 23
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    :cond_1
    and-int/lit8 p2, p2, 0x6

    .line 31
    if-ne p2, v1, :cond_3

    .line 33
    :cond_2
    const/4 p2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_3
    const/4 p2, 0x0

    .line 36
    :goto_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    if-nez p2, :cond_4

    .line 42
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 44
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 47
    move-result-object p2

    .line 48
    if-ne v0, p2, :cond_5

    .line 50
    :cond_4
    new-instance v0, Landroidx/compose/foundation/layout/h3;

    .line 52
    invoke-direct {v0, p0}, Landroidx/compose/foundation/layout/h3;-><init>(Landroidx/compose/runtime/d9;)V

    .line 55
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 58
    :cond_5
    check-cast v0, Landroidx/compose/foundation/layout/h3;

    .line 60
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_6

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 69
    :cond_6
    return-object v0
.end method

.method public static final e()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/e3;->a:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method private static final f(Landroidx/compose/foundation/layout/u8;Ljava/util/List;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)I
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/u8;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/u8;->h0()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/u8;->w()I

    .line 16
    move-result v2

    .line 17
    move-object v3, p1

    .line 18
    check-cast v3, Ljava/util/Collection;

    .line 20
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 23
    move-result v3

    .line 24
    move v4, v1

    .line 25
    move v5, v4

    .line 26
    move v6, v5

    .line 27
    :goto_0
    if-ge v1, v3, :cond_3

    .line 29
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v7

    .line 33
    check-cast v7, Landroidx/compose/ui/layout/a0;

    .line 35
    const v8, 0x7fffffff

    .line 38
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object v8

    .line 42
    invoke-interface {p3, v7, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v8

    .line 46
    check-cast v8, Ljava/lang/Number;

    .line 48
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 51
    move-result v8

    .line 52
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object v9

    .line 56
    invoke-interface {p4, v7, v9}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v7

    .line 60
    check-cast v7, Ljava/lang/Number;

    .line 62
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 65
    move-result v7

    .line 66
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/u8;->Z()I

    .line 69
    move-result v9

    .line 70
    const/4 v10, 0x1

    .line 71
    if-ne v9, v10, :cond_1

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/u8;->Z()I

    .line 77
    move-result v9

    .line 78
    const/4 v10, 0x2

    .line 79
    if-ne v9, v10, :cond_2

    .line 81
    :goto_1
    if-eqz v6, :cond_2

    .line 83
    add-int v9, v6, v8

    .line 85
    if-le v9, p2, :cond_2

    .line 87
    add-int/2addr v5, v2

    .line 88
    add-int/2addr v5, v4

    .line 89
    add-int/2addr v8, v0

    .line 90
    move v4, v5

    .line 91
    move v5, v7

    .line 92
    :goto_2
    move v6, v8

    .line 93
    goto :goto_3

    .line 94
    :cond_2
    add-int/2addr v8, v0

    .line 95
    add-int/2addr v8, v6

    .line 96
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 99
    move-result v5

    .line 100
    goto :goto_2

    .line 101
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_3
    add-int/2addr v4, v5

    .line 105
    return v4
.end method

.method private static final g(Landroidx/compose/foundation/layout/u8;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/u8;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/u8;->h0()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/u8;->Z()I

    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v2, v3, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/u8;->Z()I

    .line 24
    move-result p0

    .line 25
    const/4 v2, 0x2

    .line 26
    if-ne p0, v2, :cond_3

    .line 28
    :goto_0
    move-object p0, p1

    .line 29
    check-cast p0, Ljava/util/Collection;

    .line 31
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 34
    move-result p0

    .line 35
    move v0, v1

    .line 36
    :goto_1
    if-ge v1, p0, :cond_2

    .line 38
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Landroidx/compose/ui/layout/a0;

    .line 44
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    move-result-object v3

    .line 48
    invoke-interface {p3, v2, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Ljava/lang/Number;

    .line 54
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 57
    move-result v2

    .line 58
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 61
    move-result v0

    .line 62
    add-int/lit8 v1, v1, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    return v0

    .line 66
    :cond_3
    move-object p0, p1

    .line 67
    check-cast p0, Ljava/util/Collection;

    .line 69
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 72
    move-result p0

    .line 73
    move v2, v1

    .line 74
    move v4, v2

    .line 75
    :goto_2
    if-ge v2, p0, :cond_4

    .line 77
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    move-result-object v5

    .line 81
    check-cast v5, Landroidx/compose/ui/layout/a0;

    .line 83
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    move-result-object v6

    .line 87
    invoke-interface {p3, v5, v6}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    move-result-object v5

    .line 91
    check-cast v5, Ljava/lang/Number;

    .line 93
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 96
    move-result v5

    .line 97
    add-int/2addr v4, v5

    .line 98
    add-int/lit8 v2, v2, 0x1

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 104
    move-result p0

    .line 105
    sub-int/2addr p0, v3

    .line 106
    if-gez p0, :cond_5

    .line 108
    goto :goto_3

    .line 109
    :cond_5
    move v1, p0

    .line 110
    :goto_3
    mul-int/2addr v1, v0

    .line 111
    add-int/2addr v1, v4

    .line 112
    return v1
.end method
