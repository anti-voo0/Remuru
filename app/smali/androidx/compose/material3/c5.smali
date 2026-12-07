.class public final Landroidx/compose/material3/c5;
.super Ljava/lang/Object;
.source "Checkbox.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/c5$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n75#2:740\n75#2:754\n1#3:741\n1282#4,6:742\n1282#4,6:748\n1282#4,6:774\n1282#4,6:780\n60#5:755\n1925#6:756\n1923#6:757\n1832#6,7:758\n1925#6:765\n1923#6:766\n1832#6,7:767\n57#7:786\n57#7:821\n60#8:787\n53#8,3:790\n53#8,3:794\n53#8,3:798\n53#8,3:802\n53#8,3:806\n53#8,3:810\n53#8,3:814\n53#8,3:818\n60#8:822\n22#9:788\n22#9:823\n33#10:789\n33#10:801\n33#10:813\n33#11:793\n33#11:805\n33#11:817\n30#12:797\n30#12:809\n113#13:824\n113#13:825\n113#13:826\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n*L\n99#1:740\n216#1:754\n104#1:742,6\n167#1:748,6\n440#1:774,6\n444#1:780,6\n285#1:755\n406#1:756\n406#1:757\n406#1:758,7\n424#1:765\n424#1:766\n424#1:767,7\n463#1:786\n496#1:821\n463#1:787\n467#1:790,3\n468#1:794,3\n474#1:798,3\n475#1:802,3\n476#1:806,3\n481#1:810,3\n482#1:814,3\n483#1:818,3\n496#1:822\n463#1:788\n496#1:823\n467#1:789\n475#1:801\n482#1:813\n468#1:793\n476#1:805\n483#1:817\n474#1:797\n481#1:809\n736#1:824\n737#1:825\n738#1:826\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001aW\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001ag\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aQ\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001aa\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a?\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a3\u0010%\u001a\u00020\u0003*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008%\u0010&\u001a;\u0010,\u001a\u00020\u0003*\u00020\u001e2\u0006\u0010\'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008,\u0010-\"\u0014\u00101\u001a\u00020.8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008/\u00100\"\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104\"\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00104\"\u0014\u00109\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00104\u00a8\u0006:"
    }
    d2 = {
        "",
        "checked",
        "Lkotlin/Function1;",
        "",
        "onCheckedChange",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "enabled",
        "Landroidx/compose/material3/s4;",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "i",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/graphics/drawscope/n;",
        "checkmarkStroke",
        "outlineStroke",
        "j",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "Lx0/a;",
        "state",
        "Lkotlin/Function0;",
        "onClick",
        "r",
        "(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "s",
        "(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "value",
        "o",
        "(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroidx/compose/ui/graphics/h2;",
        "boxColor",
        "borderColor",
        "",
        "radius",
        "stroke",
        "v",
        "(Landroidx/compose/ui/graphics/drawscope/f;JJFLandroidx/compose/ui/graphics/drawscope/n;)V",
        "checkColor",
        "checkFraction",
        "crossCenterGravitation",
        "Landroidx/compose/material3/r4;",
        "drawingCache",
        "w",
        "(Landroidx/compose/ui/graphics/drawscope/f;JFFLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;)V",
        "",
        "a",
        "I",
        "SnapAnimationDelay",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "CheckboxDefaultPadding",
        "c",
        "CheckboxSize",
        "d",
        "RadiusSize",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n75#2:740\n75#2:754\n1#3:741\n1282#4,6:742\n1282#4,6:748\n1282#4,6:774\n1282#4,6:780\n60#5:755\n1925#6:756\n1923#6:757\n1832#6,7:758\n1925#6:765\n1923#6:766\n1832#6,7:767\n57#7:786\n57#7:821\n60#8:787\n53#8,3:790\n53#8,3:794\n53#8,3:798\n53#8,3:802\n53#8,3:806\n53#8,3:810\n53#8,3:814\n53#8,3:818\n60#8:822\n22#9:788\n22#9:823\n33#10:789\n33#10:801\n33#10:813\n33#11:793\n33#11:805\n33#11:817\n30#12:797\n30#12:809\n113#13:824\n113#13:825\n113#13:826\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxKt\n*L\n99#1:740\n216#1:754\n104#1:742,6\n167#1:748,6\n440#1:774,6\n444#1:780,6\n285#1:755\n406#1:756\n406#1:757\n406#1:758,7\n424#1:765\n424#1:766\n424#1:767,7\n463#1:786\n496#1:821\n463#1:787\n467#1:790,3\n468#1:794,3\n474#1:798,3\n475#1:802,3\n476#1:806,3\n481#1:810,3\n482#1:814,3\n483#1:818,3\n496#1:822\n463#1:788\n496#1:823\n467#1:789\n475#1:801\n482#1:813\n468#1:793\n476#1:805\n483#1:817\n474#1:797\n481#1:809\n736#1:824\n737#1:825\n738#1:826\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x64

.field private static final b:F

.field private static final c:F

.field private static final d:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Landroidx/compose/material3/c5;->b:F

    .line 5
    const/16 v1, 0x14

    .line 7
    int-to-float v1, v1

    .line 8
    sput v1, Landroidx/compose/material3/c5;->c:F

    .line 10
    sput v0, Landroidx/compose/material3/c5;->d:F

    .line 12
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/c5;->k(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/c5;->t(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/c5;->u(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/c5;->p(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/c5;->m(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/c5;->l(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/c5;->n(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/c5;->q(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final i(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/s4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/s4;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move/from16 v7, p7

    .line 7
    const v0, -0x53d92a91

    .line 10
    move-object/from16 v3, p6

    .line 12
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v3

    .line 16
    and-int/lit8 v4, p8, 0x1

    .line 18
    if-eqz v4, :cond_0

    .line 20
    or-int/lit8 v4, v7, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v4, v7, 0x6

    .line 25
    if-nez v4, :cond_2

    .line 27
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 33
    const/4 v4, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v4, 0x2

    .line 36
    :goto_0
    or-int/2addr v4, v7

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v4, v7

    .line 39
    :goto_1
    and-int/lit8 v6, p8, 0x2

    .line 41
    const/16 v8, 0x20

    .line 43
    if-eqz v6, :cond_3

    .line 45
    or-int/lit8 v4, v4, 0x30

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v6, v7, 0x30

    .line 50
    if-nez v6, :cond_5

    .line 52
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_4

    .line 58
    move v6, v8

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    const/16 v6, 0x10

    .line 62
    :goto_2
    or-int/2addr v4, v6

    .line 63
    :cond_5
    :goto_3
    and-int/lit8 v6, p8, 0x4

    .line 65
    if-eqz v6, :cond_7

    .line 67
    or-int/lit16 v4, v4, 0x180

    .line 69
    :cond_6
    move-object/from16 v9, p2

    .line 71
    goto :goto_5

    .line 72
    :cond_7
    and-int/lit16 v9, v7, 0x180

    .line 74
    if-nez v9, :cond_6

    .line 76
    move-object/from16 v9, p2

    .line 78
    invoke-interface {v3, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 81
    move-result v10

    .line 82
    if-eqz v10, :cond_8

    .line 84
    const/16 v10, 0x100

    .line 86
    goto :goto_4

    .line 87
    :cond_8
    const/16 v10, 0x80

    .line 89
    :goto_4
    or-int/2addr v4, v10

    .line 90
    :goto_5
    and-int/lit8 v10, p8, 0x8

    .line 92
    if-eqz v10, :cond_a

    .line 94
    or-int/lit16 v4, v4, 0xc00

    .line 96
    :cond_9
    move/from16 v11, p3

    .line 98
    goto :goto_7

    .line 99
    :cond_a
    and-int/lit16 v11, v7, 0xc00

    .line 101
    if-nez v11, :cond_9

    .line 103
    move/from16 v11, p3

    .line 105
    invoke-interface {v3, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 108
    move-result v12

    .line 109
    if-eqz v12, :cond_b

    .line 111
    const/16 v12, 0x800

    .line 113
    goto :goto_6

    .line 114
    :cond_b
    const/16 v12, 0x400

    .line 116
    :goto_6
    or-int/2addr v4, v12

    .line 117
    :goto_7
    and-int/lit16 v12, v7, 0x6000

    .line 119
    if-nez v12, :cond_e

    .line 121
    and-int/lit8 v12, p8, 0x10

    .line 123
    if-nez v12, :cond_c

    .line 125
    move-object/from16 v12, p4

    .line 127
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 130
    move-result v13

    .line 131
    if-eqz v13, :cond_d

    .line 133
    const/16 v13, 0x4000

    .line 135
    goto :goto_8

    .line 136
    :cond_c
    move-object/from16 v12, p4

    .line 138
    :cond_d
    const/16 v13, 0x2000

    .line 140
    :goto_8
    or-int/2addr v4, v13

    .line 141
    goto :goto_9

    .line 142
    :cond_e
    move-object/from16 v12, p4

    .line 144
    :goto_9
    and-int/lit8 v13, p8, 0x20

    .line 146
    const/high16 v14, 0x30000

    .line 148
    if-eqz v13, :cond_10

    .line 150
    or-int/2addr v4, v14

    .line 151
    :cond_f
    move-object/from16 v14, p5

    .line 153
    goto :goto_b

    .line 154
    :cond_10
    and-int/2addr v14, v7

    .line 155
    if-nez v14, :cond_f

    .line 157
    move-object/from16 v14, p5

    .line 159
    invoke-interface {v3, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 162
    move-result v15

    .line 163
    if-eqz v15, :cond_11

    .line 165
    const/high16 v15, 0x20000

    .line 167
    goto :goto_a

    .line 168
    :cond_11
    const/high16 v15, 0x10000

    .line 170
    :goto_a
    or-int/2addr v4, v15

    .line 171
    :goto_b
    const v15, 0x12493

    .line 174
    and-int/2addr v15, v4

    .line 175
    const/16 v16, 0x1

    .line 177
    const v5, 0x12492

    .line 180
    const/16 v17, 0x0

    .line 182
    if-eq v15, v5, :cond_12

    .line 184
    move/from16 v5, v16

    .line 186
    goto :goto_c

    .line 187
    :cond_12
    move/from16 v5, v17

    .line 189
    :goto_c
    and-int/lit8 v15, v4, 0x1

    .line 191
    invoke-interface {v3, v5, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 194
    move-result v5

    .line 195
    if-eqz v5, :cond_20

    .line 197
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->u0()V

    .line 200
    and-int/lit8 v5, v7, 0x1

    .line 202
    const/4 v15, 0x6

    .line 203
    const/16 v18, 0x0

    .line 205
    const v19, -0xe001

    .line 208
    if-eqz v5, :cond_15

    .line 210
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->H()Z

    .line 213
    move-result v5

    .line 214
    if-eqz v5, :cond_13

    .line 216
    goto :goto_e

    .line 217
    :cond_13
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 220
    and-int/lit8 v5, p8, 0x10

    .line 222
    if-eqz v5, :cond_14

    .line 224
    and-int v4, v4, v19

    .line 226
    :cond_14
    move v13, v11

    .line 227
    move v5, v15

    .line 228
    move-object v15, v14

    .line 229
    move-object v14, v12

    .line 230
    :goto_d
    move-object v12, v9

    .line 231
    goto :goto_f

    .line 232
    :cond_15
    :goto_e
    if-eqz v6, :cond_16

    .line 234
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 236
    move-object v9, v5

    .line 237
    :cond_16
    if-eqz v10, :cond_17

    .line 239
    move/from16 v11, v16

    .line 241
    :cond_17
    and-int/lit8 v5, p8, 0x10

    .line 243
    if-eqz v5, :cond_18

    .line 245
    sget-object v5, Landroidx/compose/material3/t4;->a:Landroidx/compose/material3/t4;

    .line 247
    invoke-virtual {v5, v3, v15}, Landroidx/compose/material3/t4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s4;

    .line 250
    move-result-object v5

    .line 251
    and-int v4, v4, v19

    .line 253
    move-object v12, v5

    .line 254
    :cond_18
    if-eqz v13, :cond_14

    .line 256
    move v13, v11

    .line 257
    move-object v14, v12

    .line 258
    move v5, v15

    .line 259
    move-object/from16 v15, v18

    .line 261
    goto :goto_d

    .line 262
    :goto_f
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->i0()V

    .line 265
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 268
    move-result v6

    .line 269
    if-eqz v6, :cond_19

    .line 271
    const/4 v6, -0x1

    .line 272
    const-string v9, "androidx.compose.material3.Checkbox (Checkbox.kt:97)"

    .line 274
    invoke-static {v0, v4, v6, v9}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 277
    :cond_19
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 280
    move-result-object v0

    .line 281
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 284
    move-result-object v0

    .line 285
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 287
    sget-object v6, Landroidx/compose/material3/t4;->a:Landroidx/compose/material3/t4;

    .line 289
    invoke-virtual {v6}, Landroidx/compose/material3/t4;->d()F

    .line 292
    move-result v6

    .line 293
    invoke-interface {v0, v6}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 296
    move-result v0

    .line 297
    float-to-double v9, v0

    .line 298
    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    .line 301
    move-result-wide v9

    .line 302
    double-to-float v0, v9

    .line 303
    invoke-static {v1}, Lx0/b;->a(Z)Lx0/a;

    .line 306
    move-result-object v6

    .line 307
    if-eqz v2, :cond_1e

    .line 309
    const v9, 0x7b26fdf6

    .line 312
    invoke-interface {v3, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 315
    and-int/lit8 v9, v4, 0x70

    .line 317
    if-ne v9, v8, :cond_1a

    .line 319
    move/from16 v8, v16

    .line 321
    goto :goto_10

    .line 322
    :cond_1a
    move/from16 v8, v17

    .line 324
    :goto_10
    and-int/lit8 v9, v4, 0xe

    .line 326
    const/4 v10, 0x4

    .line 327
    if-ne v9, v10, :cond_1b

    .line 329
    goto :goto_11

    .line 330
    :cond_1b
    move/from16 v16, v17

    .line 332
    :goto_11
    or-int v8, v8, v16

    .line 334
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 337
    move-result-object v9

    .line 338
    if-nez v8, :cond_1c

    .line 340
    sget-object v8, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 342
    invoke-virtual {v8}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 345
    move-result-object v8

    .line 346
    if-ne v9, v8, :cond_1d

    .line 348
    :cond_1c
    new-instance v9, Landroidx/compose/material3/a5;

    .line 350
    invoke-direct {v9, v2, v1}, Landroidx/compose/material3/a5;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    .line 353
    invoke-interface {v3, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 356
    :cond_1d
    move-object/from16 v18, v9

    .line 358
    check-cast v18, Lkotlin/jvm/functions/Function0;

    .line 360
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 363
    :goto_12
    move-object/from16 v9, v18

    .line 365
    goto :goto_13

    .line 366
    :cond_1e
    const v8, 0x7b27fe8f

    .line 369
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->N(I)V

    .line 372
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 375
    goto :goto_12

    .line 376
    :goto_13
    new-instance v10, Landroidx/compose/ui/graphics/drawscope/n;

    .line 378
    sget-object v8, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 380
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 383
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->c()I

    .line 386
    move-result v22

    .line 387
    const/16 v23, 0x0

    .line 389
    const/16 v24, 0x0

    .line 391
    const/16 v21, 0x0

    .line 393
    const/16 v25, 0x1a

    .line 395
    const/16 v26, 0x0

    .line 397
    move/from16 v20, v0

    .line 399
    move-object/from16 v19, v10

    .line 401
    invoke-direct/range {v19 .. v26}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 404
    new-instance v11, Landroidx/compose/ui/graphics/drawscope/n;

    .line 406
    const/16 v22, 0x0

    .line 408
    const/16 v25, 0x1e

    .line 410
    move-object/from16 v19, v11

    .line 412
    invoke-direct/range {v19 .. v26}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 415
    shl-int/lit8 v0, v4, 0x6

    .line 417
    const v4, 0x1ffe000

    .line 420
    and-int v17, v0, v4

    .line 422
    const/16 v18, 0x0

    .line 424
    move-object/from16 v16, v3

    .line 426
    move-object v8, v6

    .line 427
    invoke-static/range {v8 .. v18}, Landroidx/compose/material3/c5;->s(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 430
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 433
    move-result v0

    .line 434
    if-eqz v0, :cond_1f

    .line 436
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 439
    :cond_1f
    move-object v3, v12

    .line 440
    move v4, v13

    .line 441
    move-object v5, v14

    .line 442
    move-object v6, v15

    .line 443
    goto :goto_14

    .line 444
    :cond_20
    move-object/from16 v16, v3

    .line 446
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->E()V

    .line 449
    move-object v3, v9

    .line 450
    move v4, v11

    .line 451
    move-object v5, v12

    .line 452
    move-object v6, v14

    .line 453
    :goto_14
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 456
    move-result-object v9

    .line 457
    if-eqz v9, :cond_21

    .line 459
    new-instance v0, Landroidx/compose/material3/b5;

    .line 461
    move/from16 v8, p8

    .line 463
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/b5;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;II)V

    .line 466
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 468
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 471
    :cond_21
    return-void
.end method

.method public static final j(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/drawscope/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/drawscope/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material3/s4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/drawscope/n;",
            "Landroidx/compose/ui/graphics/drawscope/n;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/s4;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move/from16 v9, p9

    .line 7
    move/from16 v10, p10

    .line 9
    const v0, 0x1fe26c6f

    .line 12
    move-object/from16 v3, p8

    .line 14
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v3

    .line 18
    and-int/lit8 v4, v10, 0x1

    .line 20
    if-eqz v4, :cond_0

    .line 22
    or-int/lit8 v4, v9, 0x6

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v4, v9, 0x6

    .line 27
    if-nez v4, :cond_2

    .line 29
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 35
    const/4 v4, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v4, 0x2

    .line 38
    :goto_0
    or-int/2addr v4, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v4, v9

    .line 41
    :goto_1
    and-int/lit8 v6, v10, 0x2

    .line 43
    if-eqz v6, :cond_3

    .line 45
    or-int/lit8 v4, v4, 0x30

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v6, v9, 0x30

    .line 50
    if-nez v6, :cond_5

    .line 52
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_4

    .line 58
    const/16 v6, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_4
    const/16 v6, 0x10

    .line 63
    :goto_2
    or-int/2addr v4, v6

    .line 64
    :cond_5
    :goto_3
    and-int/lit8 v6, v10, 0x4

    .line 66
    if-eqz v6, :cond_6

    .line 68
    or-int/lit16 v4, v4, 0x180

    .line 70
    move-object/from16 v13, p2

    .line 72
    goto :goto_5

    .line 73
    :cond_6
    and-int/lit16 v6, v9, 0x180

    .line 75
    move-object/from16 v13, p2

    .line 77
    if-nez v6, :cond_8

    .line 79
    invoke-interface {v3, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_7

    .line 85
    const/16 v6, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_7
    const/16 v6, 0x80

    .line 90
    :goto_4
    or-int/2addr v4, v6

    .line 91
    :cond_8
    :goto_5
    and-int/lit8 v6, v10, 0x8

    .line 93
    if-eqz v6, :cond_9

    .line 95
    or-int/lit16 v4, v4, 0xc00

    .line 97
    move-object/from16 v14, p3

    .line 99
    goto :goto_7

    .line 100
    :cond_9
    and-int/lit16 v6, v9, 0xc00

    .line 102
    move-object/from16 v14, p3

    .line 104
    if-nez v6, :cond_b

    .line 106
    invoke-interface {v3, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_a

    .line 112
    const/16 v6, 0x800

    .line 114
    goto :goto_6

    .line 115
    :cond_a
    const/16 v6, 0x400

    .line 117
    :goto_6
    or-int/2addr v4, v6

    .line 118
    :cond_b
    :goto_7
    and-int/lit8 v6, v10, 0x10

    .line 120
    if-eqz v6, :cond_d

    .line 122
    or-int/lit16 v4, v4, 0x6000

    .line 124
    :cond_c
    move-object/from16 v8, p4

    .line 126
    goto :goto_9

    .line 127
    :cond_d
    and-int/lit16 v8, v9, 0x6000

    .line 129
    if-nez v8, :cond_c

    .line 131
    move-object/from16 v8, p4

    .line 133
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 136
    move-result v11

    .line 137
    if-eqz v11, :cond_e

    .line 139
    const/16 v11, 0x4000

    .line 141
    goto :goto_8

    .line 142
    :cond_e
    const/16 v11, 0x2000

    .line 144
    :goto_8
    or-int/2addr v4, v11

    .line 145
    :goto_9
    and-int/lit8 v11, v10, 0x20

    .line 147
    const/high16 v12, 0x30000

    .line 149
    if-eqz v11, :cond_10

    .line 151
    or-int/2addr v4, v12

    .line 152
    :cond_f
    move/from16 v12, p5

    .line 154
    goto :goto_b

    .line 155
    :cond_10
    and-int/2addr v12, v9

    .line 156
    if-nez v12, :cond_f

    .line 158
    move/from16 v12, p5

    .line 160
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 163
    move-result v15

    .line 164
    if-eqz v15, :cond_11

    .line 166
    const/high16 v15, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_11
    const/high16 v15, 0x10000

    .line 171
    :goto_a
    or-int/2addr v4, v15

    .line 172
    :goto_b
    const/high16 v15, 0x180000

    .line 174
    and-int/2addr v15, v9

    .line 175
    if-nez v15, :cond_14

    .line 177
    and-int/lit8 v15, v10, 0x40

    .line 179
    if-nez v15, :cond_12

    .line 181
    move-object/from16 v15, p6

    .line 183
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 186
    move-result v16

    .line 187
    if-eqz v16, :cond_13

    .line 189
    const/high16 v16, 0x100000

    .line 191
    goto :goto_c

    .line 192
    :cond_12
    move-object/from16 v15, p6

    .line 194
    :cond_13
    const/high16 v16, 0x80000

    .line 196
    :goto_c
    or-int v4, v4, v16

    .line 198
    goto :goto_d

    .line 199
    :cond_14
    move-object/from16 v15, p6

    .line 201
    :goto_d
    and-int/lit16 v5, v10, 0x80

    .line 203
    const/high16 v16, 0xc00000

    .line 205
    if-eqz v5, :cond_15

    .line 207
    or-int v4, v4, v16

    .line 209
    move-object/from16 v7, p7

    .line 211
    goto :goto_f

    .line 212
    :cond_15
    and-int v16, v9, v16

    .line 214
    move-object/from16 v7, p7

    .line 216
    if-nez v16, :cond_17

    .line 218
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 221
    move-result v17

    .line 222
    if-eqz v17, :cond_16

    .line 224
    const/high16 v17, 0x800000

    .line 226
    goto :goto_e

    .line 227
    :cond_16
    const/high16 v17, 0x400000

    .line 229
    :goto_e
    or-int v4, v4, v17

    .line 231
    :cond_17
    :goto_f
    const v17, 0x492493

    .line 234
    and-int v0, v4, v17

    .line 236
    const/16 v17, 0x1

    .line 238
    move/from16 v19, v4

    .line 240
    const v4, 0x492492

    .line 243
    const/16 v20, 0x0

    .line 245
    if-eq v0, v4, :cond_18

    .line 247
    move/from16 v0, v17

    .line 249
    goto :goto_10

    .line 250
    :cond_18
    move/from16 v0, v20

    .line 252
    :goto_10
    and-int/lit8 v4, v19, 0x1

    .line 254
    invoke-interface {v3, v0, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_27

    .line 260
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->u0()V

    .line 263
    and-int/lit8 v0, v9, 0x1

    .line 265
    const/4 v4, 0x0

    .line 266
    const v21, -0x380001

    .line 269
    if-eqz v0, :cond_1c

    .line 271
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->H()Z

    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_19

    .line 277
    goto :goto_13

    .line 278
    :cond_19
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 281
    and-int/lit8 v0, v10, 0x40

    .line 283
    if-eqz v0, :cond_1b

    .line 285
    and-int v0, v19, v21

    .line 287
    move v6, v0

    .line 288
    :cond_1a
    move-object/from16 v18, v7

    .line 290
    :goto_11
    move/from16 v16, v12

    .line 292
    move/from16 v7, v17

    .line 294
    :goto_12
    const v0, 0x1fe26c6f

    .line 297
    const/16 v5, 0x20

    .line 299
    move-object/from16 v17, v15

    .line 301
    move-object v15, v8

    .line 302
    goto :goto_15

    .line 303
    :cond_1b
    move-object/from16 v18, v7

    .line 305
    move/from16 v16, v12

    .line 307
    move/from16 v7, v17

    .line 309
    move/from16 v6, v19

    .line 311
    goto :goto_12

    .line 312
    :cond_1c
    :goto_13
    if-eqz v6, :cond_1d

    .line 314
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 316
    move-object v8, v0

    .line 317
    :cond_1d
    if-eqz v11, :cond_1e

    .line 319
    move/from16 v12, v17

    .line 321
    :cond_1e
    and-int/lit8 v0, v10, 0x40

    .line 323
    if-eqz v0, :cond_1f

    .line 325
    sget-object v0, Landroidx/compose/material3/t4;->a:Landroidx/compose/material3/t4;

    .line 327
    const/4 v6, 0x6

    .line 328
    invoke-virtual {v0, v3, v6}, Landroidx/compose/material3/t4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s4;

    .line 331
    move-result-object v0

    .line 332
    and-int v6, v19, v21

    .line 334
    move-object v15, v0

    .line 335
    goto :goto_14

    .line 336
    :cond_1f
    move/from16 v6, v19

    .line 338
    :goto_14
    if-eqz v5, :cond_1a

    .line 340
    move-object/from16 v18, v4

    .line 342
    goto :goto_11

    .line 343
    :goto_15
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->i0()V

    .line 346
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 349
    move-result v8

    .line 350
    if-eqz v8, :cond_20

    .line 352
    const/4 v8, -0x1

    .line 353
    const-string v11, "androidx.compose.material3.Checkbox (Checkbox.kt:161)"

    .line 355
    invoke-static {v0, v6, v8, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 358
    :cond_20
    invoke-static {v1}, Lx0/b;->a(Z)Lx0/a;

    .line 361
    move-result-object v11

    .line 362
    if-eqz v2, :cond_25

    .line 364
    const v0, 0x6e2f6436

    .line 367
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 370
    and-int/lit8 v0, v6, 0x70

    .line 372
    if-ne v0, v5, :cond_21

    .line 374
    move v0, v7

    .line 375
    goto :goto_16

    .line 376
    :cond_21
    move/from16 v0, v20

    .line 378
    :goto_16
    and-int/lit8 v4, v6, 0xe

    .line 380
    const/4 v5, 0x4

    .line 381
    if-ne v4, v5, :cond_22

    .line 383
    goto :goto_17

    .line 384
    :cond_22
    move/from16 v7, v20

    .line 386
    :goto_17
    or-int/2addr v0, v7

    .line 387
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 390
    move-result-object v4

    .line 391
    if-nez v0, :cond_23

    .line 393
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 395
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 398
    move-result-object v0

    .line 399
    if-ne v4, v0, :cond_24

    .line 401
    :cond_23
    new-instance v4, Landroidx/compose/material3/x4;

    .line 403
    invoke-direct {v4, v2, v1}, Landroidx/compose/material3/x4;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    .line 406
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 409
    :cond_24
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 411
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 414
    :goto_18
    move-object v12, v4

    .line 415
    goto :goto_19

    .line 416
    :cond_25
    const v0, 0x6e3064cf

    .line 419
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 422
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 425
    goto :goto_18

    .line 426
    :goto_19
    const v0, 0x1ffff80

    .line 429
    and-int v20, v6, v0

    .line 431
    const/16 v21, 0x0

    .line 433
    move-object/from16 v19, v3

    .line 435
    invoke-static/range {v11 .. v21}, Landroidx/compose/material3/c5;->s(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 438
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 441
    move-result v0

    .line 442
    if-eqz v0, :cond_26

    .line 444
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 447
    :cond_26
    move-object v5, v15

    .line 448
    move/from16 v6, v16

    .line 450
    move-object/from16 v7, v17

    .line 452
    move-object/from16 v8, v18

    .line 454
    goto :goto_1a

    .line 455
    :cond_27
    move-object/from16 v19, v3

    .line 457
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 460
    move-object v5, v8

    .line 461
    move v6, v12

    .line 462
    move-object v8, v7

    .line 463
    move-object v7, v15

    .line 464
    :goto_1a
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 467
    move-result-object v11

    .line 468
    if-eqz v11, :cond_28

    .line 470
    new-instance v0, Landroidx/compose/material3/y4;

    .line 472
    move-object/from16 v3, p2

    .line 474
    move-object/from16 v4, p3

    .line 476
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/y4;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;II)V

    .line 479
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 481
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 484
    :cond_28
    return-void
.end method

.method private static final k(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final l(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    or-int/lit8 v0, p6, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v8

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/c5;->i(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final m(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final n(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/c5;->j(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final o(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/h0;I)V
    .locals 27
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-object/from16 v12, p4

    .line 11
    move-object/from16 v8, p5

    .line 13
    move/from16 v0, p7

    .line 15
    const v5, -0x35209ea0    # -7319728.0f

    .line 18
    move-object/from16 v6, p6

    .line 20
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 23
    move-result-object v6

    .line 24
    and-int/lit8 v7, v0, 0x6

    .line 26
    const/4 v9, 0x2

    .line 27
    if-nez v7, :cond_1

    .line 29
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_0

    .line 35
    const/4 v7, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v7, v9

    .line 38
    :goto_0
    or-int/2addr v7, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v7, v0

    .line 41
    :goto_1
    and-int/lit8 v10, v0, 0x30

    .line 43
    if-nez v10, :cond_3

    .line 45
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 48
    move-result v10

    .line 49
    invoke-interface {v6, v10}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 52
    move-result v10

    .line 53
    if-eqz v10, :cond_2

    .line 55
    const/16 v10, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/16 v10, 0x10

    .line 60
    :goto_2
    or-int/2addr v7, v10

    .line 61
    :cond_3
    and-int/lit16 v10, v0, 0x180

    .line 63
    if-nez v10, :cond_5

    .line 65
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 68
    move-result v10

    .line 69
    if-eqz v10, :cond_4

    .line 71
    const/16 v10, 0x100

    .line 73
    goto :goto_3

    .line 74
    :cond_4
    const/16 v10, 0x80

    .line 76
    :goto_3
    or-int/2addr v7, v10

    .line 77
    :cond_5
    and-int/lit16 v10, v0, 0xc00

    .line 79
    if-nez v10, :cond_7

    .line 81
    invoke-interface {v6, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v10

    .line 85
    if-eqz v10, :cond_6

    .line 87
    const/16 v10, 0x800

    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v10, 0x400

    .line 92
    :goto_4
    or-int/2addr v7, v10

    .line 93
    :cond_7
    and-int/lit16 v10, v0, 0x6000

    .line 95
    if-nez v10, :cond_9

    .line 97
    invoke-interface {v6, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 100
    move-result v10

    .line 101
    if-eqz v10, :cond_8

    .line 103
    const/16 v10, 0x4000

    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const/16 v10, 0x2000

    .line 108
    :goto_5
    or-int/2addr v7, v10

    .line 109
    :cond_9
    const/high16 v10, 0x30000

    .line 111
    and-int/2addr v10, v0

    .line 112
    if-nez v10, :cond_b

    .line 114
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 117
    move-result v10

    .line 118
    if-eqz v10, :cond_a

    .line 120
    const/high16 v10, 0x20000

    .line 122
    goto :goto_6

    .line 123
    :cond_a
    const/high16 v10, 0x10000

    .line 125
    :goto_6
    or-int/2addr v7, v10

    .line 126
    :cond_b
    const v10, 0x12493

    .line 129
    and-int/2addr v10, v7

    .line 130
    const v13, 0x12492

    .line 133
    const/4 v14, 0x0

    .line 134
    if-eq v10, v13, :cond_c

    .line 136
    const/4 v10, 0x1

    .line 137
    goto :goto_7

    .line 138
    :cond_c
    move v10, v14

    .line 139
    :goto_7
    and-int/lit8 v13, v7, 0x1

    .line 141
    invoke-interface {v6, v10, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 144
    move-result v10

    .line 145
    if-eqz v10, :cond_23

    .line 147
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 150
    move-result v10

    .line 151
    const/4 v13, -0x1

    .line 152
    if-eqz v10, :cond_d

    .line 154
    const-string v10, "androidx.compose.material3.CheckboxImpl (Checkbox.kt:401)"

    .line 156
    invoke-static {v5, v7, v13, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 159
    :cond_d
    shr-int/lit8 v5, v7, 0x3

    .line 161
    and-int/lit8 v10, v5, 0xe

    .line 163
    const/4 v15, 0x0

    .line 164
    invoke-static {v2, v15, v6, v10, v9}, Landroidx/compose/animation/core/y3;->I(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 167
    move-result-object v16

    .line 168
    sget-object v15, Lc0/h1;->DefaultSpatial:Lc0/h1;

    .line 170
    const/4 v9, 0x6

    .line 171
    invoke-static {v15, v6, v9}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 174
    move-result-object v9

    .line 175
    new-instance v15, Landroidx/compose/material3/c5$b;

    .line 177
    invoke-direct {v15, v9}, Landroidx/compose/material3/c5$b;-><init>(Landroidx/compose/animation/core/z0;)V

    .line 180
    sget-object v21, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 182
    invoke-static/range {v21 .. v21}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 185
    move-result-object v17

    .line 186
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 189
    move-result-object v18

    .line 190
    check-cast v18, Lx0/a;

    .line 192
    const v11, -0x2dcb949a

    .line 195
    invoke-interface {v6, v11}, Landroidx/compose/runtime/h0;->N(I)V

    .line 198
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 201
    move-result v19

    .line 202
    const-string v0, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:415)"

    .line 204
    if-eqz v19, :cond_e

    .line 206
    invoke-static {v11, v14, v13, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 209
    :cond_e
    sget-object v22, Landroidx/compose/material3/c5$c;->a:[I

    .line 211
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Enum;->ordinal()I

    .line 214
    move-result v18

    .line 215
    aget v13, v22, v18

    .line 217
    const/4 v14, 0x3

    .line 218
    const/16 v23, 0x0

    .line 220
    const/high16 v24, 0x3f800000    # 1.0f

    .line 222
    const/4 v11, 0x1

    .line 223
    if-eq v13, v11, :cond_f

    .line 225
    const/4 v11, 0x2

    .line 226
    if-eq v13, v11, :cond_11

    .line 228
    if-ne v13, v14, :cond_10

    .line 230
    :cond_f
    move/from16 v11, v24

    .line 232
    goto :goto_8

    .line 233
    :cond_10
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 235
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 238
    throw v0

    .line 239
    :cond_11
    move/from16 v11, v23

    .line 241
    :goto_8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 244
    move-result v13

    .line 245
    if-eqz v13, :cond_12

    .line 247
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 250
    :cond_12
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 253
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 256
    move-result-object v11

    .line 257
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 260
    move-result-object v13

    .line 261
    check-cast v13, Lx0/a;

    .line 263
    const v14, -0x2dcb949a

    .line 266
    invoke-interface {v6, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 269
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 272
    move-result v20

    .line 273
    move/from16 v25, v7

    .line 275
    move/from16 v26, v10

    .line 277
    if-eqz v20, :cond_13

    .line 279
    const/4 v7, 0x0

    .line 280
    const/4 v10, -0x1

    .line 281
    invoke-static {v14, v7, v10, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 284
    goto :goto_9

    .line 285
    :cond_13
    const/4 v10, -0x1

    .line 286
    :goto_9
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 289
    move-result v0

    .line 290
    aget v0, v22, v0

    .line 292
    const/4 v7, 0x1

    .line 293
    if-eq v0, v7, :cond_16

    .line 295
    const/4 v7, 0x2

    .line 296
    if-eq v0, v7, :cond_15

    .line 298
    const/4 v7, 0x3

    .line 299
    if-ne v0, v7, :cond_14

    .line 301
    :goto_a
    move/from16 v0, v24

    .line 303
    goto :goto_b

    .line 304
    :cond_14
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 306
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 309
    throw v0

    .line 310
    :cond_15
    const/4 v7, 0x3

    .line 311
    move/from16 v0, v23

    .line 313
    goto :goto_b

    .line 314
    :cond_16
    const/4 v7, 0x3

    .line 315
    goto :goto_a

    .line 316
    :goto_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 319
    move-result v13

    .line 320
    if-eqz v13, :cond_17

    .line 322
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 325
    :cond_17
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 328
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 331
    move-result-object v0

    .line 332
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 335
    move-result-object v13

    .line 336
    const/16 v18, 0x0

    .line 338
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 341
    move-result-object v14

    .line 342
    invoke-virtual {v15, v13, v6, v14}, Landroidx/compose/material3/c5$b;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 345
    move-result-object v13

    .line 346
    check-cast v13, Landroidx/compose/animation/core/z0;

    .line 348
    move/from16 v14, v18

    .line 350
    const-string v18, "FloatAnimation"

    .line 352
    const/16 v20, 0x0

    .line 354
    move-object/from16 v15, v16

    .line 356
    move-object/from16 v16, v13

    .line 358
    move-object v13, v15

    .line 359
    move-object v15, v0

    .line 360
    move-object/from16 v19, v6

    .line 362
    move v0, v14

    .line 363
    const/4 v6, 0x0

    .line 364
    move-object v14, v11

    .line 365
    invoke-static/range {v13 .. v20}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 368
    move-result-object v11

    .line 369
    move-object v14, v13

    .line 370
    move-object/from16 v13, v19

    .line 372
    new-instance v15, Landroidx/compose/material3/c5$a;

    .line 374
    invoke-direct {v15, v9}, Landroidx/compose/material3/c5$a;-><init>(Landroidx/compose/animation/core/z0;)V

    .line 377
    invoke-static/range {v21 .. v21}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 380
    move-result-object v17

    .line 381
    invoke-virtual {v14}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 384
    move-result-object v9

    .line 385
    check-cast v9, Lx0/a;

    .line 387
    const v6, 0x6dad01af

    .line 390
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 393
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 396
    move-result v16

    .line 397
    const-string v7, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:433)"

    .line 399
    if-eqz v16, :cond_18

    .line 401
    invoke-static {v6, v0, v10, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 404
    :cond_18
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 407
    move-result v9

    .line 408
    aget v9, v22, v9

    .line 410
    const/4 v0, 0x1

    .line 411
    if-eq v9, v0, :cond_1a

    .line 413
    const/4 v0, 0x2

    .line 414
    if-eq v9, v0, :cond_1a

    .line 416
    const/4 v0, 0x3

    .line 417
    if-ne v9, v0, :cond_19

    .line 419
    move/from16 v0, v24

    .line 421
    goto :goto_c

    .line 422
    :cond_19
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 424
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 427
    throw v0

    .line 428
    :cond_1a
    move/from16 v0, v23

    .line 430
    :goto_c
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 433
    move-result v9

    .line 434
    if-eqz v9, :cond_1b

    .line 436
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 439
    :cond_1b
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->J()V

    .line 442
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 445
    move-result-object v0

    .line 446
    invoke-virtual {v14}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 449
    move-result-object v9

    .line 450
    check-cast v9, Lx0/a;

    .line 452
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 455
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 458
    move-result v16

    .line 459
    if-eqz v16, :cond_1c

    .line 461
    move-object/from16 v16, v0

    .line 463
    const/4 v0, 0x0

    .line 464
    invoke-static {v6, v0, v10, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 467
    goto :goto_d

    .line 468
    :cond_1c
    move-object/from16 v16, v0

    .line 470
    :goto_d
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 473
    move-result v0

    .line 474
    aget v0, v22, v0

    .line 476
    const/4 v7, 0x1

    .line 477
    if-eq v0, v7, :cond_1e

    .line 479
    const/4 v7, 0x2

    .line 480
    if-eq v0, v7, :cond_1e

    .line 482
    const/4 v7, 0x3

    .line 483
    if-ne v0, v7, :cond_1d

    .line 485
    move/from16 v23, v24

    .line 487
    goto :goto_e

    .line 488
    :cond_1d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 490
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 493
    throw v0

    .line 494
    :cond_1e
    :goto_e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 497
    move-result v0

    .line 498
    if-eqz v0, :cond_1f

    .line 500
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 503
    :cond_1f
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->J()V

    .line 506
    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 509
    move-result-object v0

    .line 510
    invoke-virtual {v14}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 513
    move-result-object v6

    .line 514
    const/16 v21, 0x0

    .line 516
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 519
    move-result-object v7

    .line 520
    invoke-virtual {v15, v6, v13, v7}, Landroidx/compose/material3/c5$a;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 523
    move-result-object v6

    .line 524
    check-cast v6, Landroidx/compose/animation/core/z0;

    .line 526
    const-string v18, "FloatAnimation"

    .line 528
    move-object v15, v0

    .line 529
    move-object/from16 v19, v13

    .line 531
    move-object v13, v14

    .line 532
    move-object/from16 v14, v16

    .line 534
    move-object/from16 v16, v6

    .line 536
    invoke-static/range {v13 .. v20}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 539
    move-result-object v0

    .line 540
    move-object/from16 v14, v19

    .line 542
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 545
    move-result-object v6

    .line 546
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 548
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 551
    move-result-object v9

    .line 552
    if-ne v6, v9, :cond_20

    .line 554
    new-instance v15, Landroidx/compose/material3/r4;

    .line 556
    const/16 v17, 0x0

    .line 558
    const/16 v18, 0x0

    .line 560
    const/16 v16, 0x0

    .line 562
    const/16 v19, 0x7

    .line 564
    const/16 v20, 0x0

    .line 566
    invoke-direct/range {v15 .. v20}, Landroidx/compose/material3/r4;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 569
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 572
    move-object v6, v15

    .line 573
    :cond_20
    move-object v13, v6

    .line 574
    check-cast v13, Landroidx/compose/material3/r4;

    .line 576
    shr-int/lit8 v6, v25, 0x6

    .line 578
    and-int/lit8 v6, v6, 0x70

    .line 580
    or-int v6, v26, v6

    .line 582
    invoke-virtual {v4, v2, v14, v6}, Landroidx/compose/material3/s4;->c(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 585
    move-result-object v9

    .line 586
    and-int/lit8 v6, v25, 0x7e

    .line 588
    and-int/lit16 v5, v5, 0x380

    .line 590
    or-int/2addr v5, v6

    .line 591
    invoke-virtual {v4, v1, v2, v14, v5}, Landroidx/compose/material3/s4;->b(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 594
    move-result-object v6

    .line 595
    invoke-virtual {v4, v1, v2, v14, v5}, Landroidx/compose/material3/s4;->a(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 598
    move-result-object v5

    .line 599
    sget-object v10, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 601
    invoke-virtual {v10}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 604
    move-result-object v10

    .line 605
    const/4 v1, 0x0

    .line 606
    const/4 v2, 0x0

    .line 607
    const/4 v15, 0x2

    .line 608
    invoke-static {v3, v10, v1, v15, v2}, Landroidx/compose/foundation/layout/u9;->H(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 611
    move-result-object v2

    .line 612
    sget v1, Landroidx/compose/material3/c5;->c:F

    .line 614
    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/u9;->o(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 617
    move-result-object v1

    .line 618
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 621
    move-result v2

    .line 622
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 625
    move-result v10

    .line 626
    or-int/2addr v2, v10

    .line 627
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 630
    move-result v10

    .line 631
    or-int/2addr v2, v10

    .line 632
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 635
    move-result v10

    .line 636
    or-int/2addr v2, v10

    .line 637
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 640
    move-result v10

    .line 641
    or-int/2addr v2, v10

    .line 642
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 645
    move-result v10

    .line 646
    or-int/2addr v2, v10

    .line 647
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 650
    move-result v10

    .line 651
    or-int/2addr v2, v10

    .line 652
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 655
    move-result-object v10

    .line 656
    if-nez v2, :cond_21

    .line 658
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 661
    move-result-object v2

    .line 662
    if-ne v10, v2, :cond_22

    .line 664
    :cond_21
    move-object v7, v5

    .line 665
    new-instance v5, Landroidx/compose/material3/u4;

    .line 667
    move-object v10, v11

    .line 668
    move-object v11, v0

    .line 669
    invoke-direct/range {v5 .. v13}, Landroidx/compose/material3/u4;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;)V

    .line 672
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 675
    move-object v10, v5

    .line 676
    :cond_22
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 678
    const/4 v0, 0x0

    .line 679
    invoke-static {v1, v10, v14, v0}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 682
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 685
    move-result v0

    .line 686
    if-eqz v0, :cond_24

    .line 688
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 691
    goto :goto_f

    .line 692
    :cond_23
    move-object v14, v6

    .line 693
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 696
    :cond_24
    :goto_f
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 699
    move-result-object v8

    .line 700
    if-eqz v8, :cond_25

    .line 702
    new-instance v0, Landroidx/compose/material3/v4;

    .line 704
    move/from16 v1, p0

    .line 706
    move-object/from16 v2, p1

    .line 708
    move-object/from16 v5, p4

    .line 710
    move-object/from16 v6, p5

    .line 712
    move/from16 v7, p7

    .line 714
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/v4;-><init>(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;I)V

    .line 717
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 719
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 722
    :cond_25
    return-void
.end method

.method private static final p(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 20
    move-result-wide v3

    .line 21
    sget p0, Landroidx/compose/material3/c5;->d:F

    .line 23
    invoke-interface {p8, p0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 26
    move-result v5

    .line 27
    move-object v6, p2

    .line 28
    move-object v0, p8

    .line 29
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/c5;->v(Landroidx/compose/ui/graphics/drawscope/f;JJFLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 32
    move-object p0, v0

    .line 33
    invoke-interface {p3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroidx/compose/ui/graphics/h2;

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 42
    move-result-wide p1

    .line 43
    invoke-interface {p4}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 46
    move-result-object p3

    .line 47
    check-cast p3, Ljava/lang/Number;

    .line 49
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 52
    move-result p3

    .line 53
    invoke-interface {p5}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 56
    move-result-object p4

    .line 57
    check-cast p4, Ljava/lang/Number;

    .line 59
    invoke-virtual {p4}, Ljava/lang/Number;->floatValue()F

    .line 62
    move-result p4

    .line 63
    move-object p5, p6

    .line 64
    move-object p6, p7

    .line 65
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/c5;->w(Landroidx/compose/ui/graphics/drawscope/f;JFFLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;)V

    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p0
.end method

.method private static final q(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p6, p6, 0x1

    .line 3
    invoke-static {p6}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v7

    .line 7
    move v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    move-object v6, p7

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/c5;->o(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/h0;I)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method public static final r(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/s4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/a;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/s4;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v7, p7

    .line 3
    const v0, -0x5fdd98b1

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p8, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v2, v7, 0x6

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    and-int/lit8 v2, v7, 0x6

    .line 21
    if-nez v2, :cond_2

    .line 23
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v2

    .line 27
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v7

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v7

    .line 39
    :goto_1
    and-int/lit8 v3, p8, 0x2

    .line 41
    if-eqz v3, :cond_3

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    move-object/from16 v9, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v3, v7, 0x30

    .line 50
    move-object/from16 v9, p1

    .line 52
    if-nez v3, :cond_5

    .line 54
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 60
    const/16 v3, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v3, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v3

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v3, p8, 0x4

    .line 68
    if-eqz v3, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move-object/from16 v4, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v7, 0x180

    .line 77
    if-nez v4, :cond_6

    .line 79
    move-object/from16 v4, p2

    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 87
    const/16 v5, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v5

    .line 93
    :goto_5
    and-int/lit8 v5, p8, 0x8

    .line 95
    if-eqz v5, :cond_a

    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 99
    :cond_9
    move/from16 v6, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v6, v7, 0xc00

    .line 104
    if-nez v6, :cond_9

    .line 106
    move/from16 v6, p3

    .line 108
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_b

    .line 114
    const/16 v8, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v8, 0x400

    .line 119
    :goto_6
    or-int/2addr v2, v8

    .line 120
    :goto_7
    and-int/lit16 v8, v7, 0x6000

    .line 122
    if-nez v8, :cond_e

    .line 124
    and-int/lit8 v8, p8, 0x10

    .line 126
    if-nez v8, :cond_c

    .line 128
    move-object/from16 v8, p4

    .line 130
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v10

    .line 134
    if-eqz v10, :cond_d

    .line 136
    const/16 v10, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v8, p4

    .line 141
    :cond_d
    const/16 v10, 0x2000

    .line 143
    :goto_8
    or-int/2addr v2, v10

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v8, p4

    .line 147
    :goto_9
    and-int/lit8 v10, p8, 0x20

    .line 149
    const/high16 v11, 0x30000

    .line 151
    if-eqz v10, :cond_10

    .line 153
    or-int/2addr v2, v11

    .line 154
    :cond_f
    move-object/from16 v11, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v11, v7

    .line 158
    if-nez v11, :cond_f

    .line 160
    move-object/from16 v11, p5

    .line 162
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 165
    move-result v12

    .line 166
    if-eqz v12, :cond_11

    .line 168
    const/high16 v12, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v12, 0x10000

    .line 173
    :goto_a
    or-int/2addr v2, v12

    .line 174
    :goto_b
    const v12, 0x12493

    .line 177
    and-int/2addr v12, v2

    .line 178
    const v13, 0x12492

    .line 181
    const/4 v14, 0x1

    .line 182
    if-eq v12, v13, :cond_12

    .line 184
    move v12, v14

    .line 185
    goto :goto_c

    .line 186
    :cond_12
    const/4 v12, 0x0

    .line 187
    :goto_c
    and-int/lit8 v13, v2, 0x1

    .line 189
    invoke-interface {v1, v12, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 192
    move-result v12

    .line 193
    if-eqz v12, :cond_1c

    .line 195
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 198
    and-int/lit8 v12, v7, 0x1

    .line 200
    const/4 v13, 0x6

    .line 201
    const v15, -0xe001

    .line 204
    if-eqz v12, :cond_15

    .line 206
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 209
    move-result v12

    .line 210
    if-eqz v12, :cond_13

    .line 212
    goto :goto_d

    .line 213
    :cond_13
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 216
    and-int/lit8 v3, p8, 0x10

    .line 218
    if-eqz v3, :cond_14

    .line 220
    and-int/2addr v2, v15

    .line 221
    :cond_14
    move-object v12, v4

    .line 222
    move-object v14, v8

    .line 223
    move-object v15, v11

    .line 224
    move v3, v13

    .line 225
    move v13, v6

    .line 226
    goto :goto_11

    .line 227
    :cond_15
    :goto_d
    if-eqz v3, :cond_16

    .line 229
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 231
    goto :goto_e

    .line 232
    :cond_16
    move-object v3, v4

    .line 233
    :goto_e
    if-eqz v5, :cond_17

    .line 235
    goto :goto_f

    .line 236
    :cond_17
    move v14, v6

    .line 237
    :goto_f
    and-int/lit8 v4, p8, 0x10

    .line 239
    if-eqz v4, :cond_18

    .line 241
    sget-object v4, Landroidx/compose/material3/t4;->a:Landroidx/compose/material3/t4;

    .line 243
    invoke-virtual {v4, v1, v13}, Landroidx/compose/material3/t4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s4;

    .line 246
    move-result-object v4

    .line 247
    and-int/2addr v2, v15

    .line 248
    move-object v8, v4

    .line 249
    :cond_18
    if-eqz v10, :cond_19

    .line 251
    const/4 v4, 0x0

    .line 252
    move-object v12, v3

    .line 253
    move-object v15, v4

    .line 254
    :goto_10
    move v3, v13

    .line 255
    move v13, v14

    .line 256
    move-object v14, v8

    .line 257
    goto :goto_11

    .line 258
    :cond_19
    move-object v12, v3

    .line 259
    move-object v15, v11

    .line 260
    goto :goto_10

    .line 261
    :goto_11
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 264
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 267
    move-result v4

    .line 268
    if-eqz v4, :cond_1a

    .line 270
    const/4 v4, -0x1

    .line 271
    const-string v5, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:214)"

    .line 273
    invoke-static {v0, v2, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 276
    :cond_1a
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 279
    move-result-object v0

    .line 280
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 283
    move-result-object v0

    .line 284
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 286
    sget-object v4, Landroidx/compose/material3/t4;->a:Landroidx/compose/material3/t4;

    .line 288
    invoke-virtual {v4}, Landroidx/compose/material3/t4;->d()F

    .line 291
    move-result v4

    .line 292
    invoke-interface {v0, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 295
    move-result v0

    .line 296
    float-to-double v4, v0

    .line 297
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 300
    move-result-wide v4

    .line 301
    double-to-float v0, v4

    .line 302
    new-instance v10, Landroidx/compose/ui/graphics/drawscope/n;

    .line 304
    sget-object v4, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 306
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->c()I

    .line 312
    move-result v19

    .line 313
    const/16 v20, 0x0

    .line 315
    const/16 v21, 0x0

    .line 317
    const/16 v18, 0x0

    .line 319
    const/16 v22, 0x1a

    .line 321
    const/16 v23, 0x0

    .line 323
    move/from16 v17, v0

    .line 325
    move-object/from16 v16, v10

    .line 327
    invoke-direct/range {v16 .. v23}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 330
    new-instance v11, Landroidx/compose/ui/graphics/drawscope/n;

    .line 332
    const/16 v19, 0x0

    .line 334
    const/16 v22, 0x1e

    .line 336
    move-object/from16 v16, v11

    .line 338
    invoke-direct/range {v16 .. v23}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 341
    and-int/lit8 v0, v2, 0x7e

    .line 343
    shl-int/2addr v2, v3

    .line 344
    const v3, 0xe000

    .line 347
    and-int/2addr v3, v2

    .line 348
    or-int/2addr v0, v3

    .line 349
    const/high16 v3, 0x70000

    .line 351
    and-int/2addr v3, v2

    .line 352
    or-int/2addr v0, v3

    .line 353
    const/high16 v3, 0x380000

    .line 355
    and-int/2addr v3, v2

    .line 356
    or-int/2addr v0, v3

    .line 357
    const/high16 v3, 0x1c00000

    .line 359
    and-int/2addr v2, v3

    .line 360
    or-int v17, v0, v2

    .line 362
    const/16 v18, 0x0

    .line 364
    move-object/from16 v8, p0

    .line 366
    move-object/from16 v16, v1

    .line 368
    invoke-static/range {v8 .. v18}, Landroidx/compose/material3/c5;->s(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 371
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 374
    move-result v0

    .line 375
    if-eqz v0, :cond_1b

    .line 377
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 380
    :cond_1b
    move-object v3, v12

    .line 381
    move v4, v13

    .line 382
    move-object v5, v14

    .line 383
    move-object v6, v15

    .line 384
    goto :goto_12

    .line 385
    :cond_1c
    move-object/from16 v16, v1

    .line 387
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->E()V

    .line 390
    move-object v3, v4

    .line 391
    move v4, v6

    .line 392
    move-object v5, v8

    .line 393
    move-object v6, v11

    .line 394
    :goto_12
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 397
    move-result-object v9

    .line 398
    if-eqz v9, :cond_1d

    .line 400
    new-instance v0, Landroidx/compose/material3/z4;

    .line 402
    move-object/from16 v1, p0

    .line 404
    move-object/from16 v2, p1

    .line 406
    move/from16 v8, p8

    .line 408
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/z4;-><init>(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;II)V

    .line 411
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 413
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 416
    :cond_1d
    return-void
.end method

.method public static final s(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p0    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/drawscope/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/drawscope/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material3/s4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/a;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/drawscope/n;",
            "Landroidx/compose/ui/graphics/drawscope/n;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/s4;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v6, p1

    .line 3
    move/from16 v9, p9

    .line 5
    move/from16 v10, p10

    .line 7
    const v0, -0x1836c9b1

    .line 10
    move-object/from16 v1, p8

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v7

    .line 16
    and-int/lit8 v1, v10, 0x1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    or-int/lit8 v1, v9, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v1, v9, 0x6

    .line 25
    if-nez v1, :cond_2

    .line 27
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Enum;->ordinal()I

    .line 30
    move-result v1

    .line 31
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    const/4 v1, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v1, 0x2

    .line 40
    :goto_0
    or-int/2addr v1, v9

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v1, v9

    .line 43
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 45
    if-eqz v3, :cond_3

    .line 47
    or-int/lit8 v1, v1, 0x30

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 52
    if-nez v3, :cond_5

    .line 54
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 60
    const/16 v3, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v3, 0x10

    .line 65
    :goto_2
    or-int/2addr v1, v3

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v3, v10, 0x4

    .line 68
    if-eqz v3, :cond_6

    .line 70
    or-int/lit16 v1, v1, 0x180

    .line 72
    move-object/from16 v8, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_6
    and-int/lit16 v3, v9, 0x180

    .line 77
    move-object/from16 v8, p2

    .line 79
    if-nez v3, :cond_8

    .line 81
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_7

    .line 87
    const/16 v3, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_7
    const/16 v3, 0x80

    .line 92
    :goto_4
    or-int/2addr v1, v3

    .line 93
    :cond_8
    :goto_5
    and-int/lit8 v3, v10, 0x8

    .line 95
    if-eqz v3, :cond_9

    .line 97
    or-int/lit16 v1, v1, 0xc00

    .line 99
    move-object/from16 v11, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_9
    and-int/lit16 v3, v9, 0xc00

    .line 104
    move-object/from16 v11, p3

    .line 106
    if-nez v3, :cond_b

    .line 108
    invoke-interface {v7, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_a

    .line 114
    const/16 v3, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_a
    const/16 v3, 0x400

    .line 119
    :goto_6
    or-int/2addr v1, v3

    .line 120
    :cond_b
    :goto_7
    and-int/lit8 v3, v10, 0x10

    .line 122
    if-eqz v3, :cond_d

    .line 124
    or-int/lit16 v1, v1, 0x6000

    .line 126
    :cond_c
    move-object/from16 v4, p4

    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v4, v9, 0x6000

    .line 131
    if-nez v4, :cond_c

    .line 133
    move-object/from16 v4, p4

    .line 135
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 138
    move-result v5

    .line 139
    if-eqz v5, :cond_e

    .line 141
    const/16 v5, 0x4000

    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v5, 0x2000

    .line 146
    :goto_8
    or-int/2addr v1, v5

    .line 147
    :goto_9
    and-int/lit8 v5, v10, 0x20

    .line 149
    const/high16 v12, 0x30000

    .line 151
    if-eqz v5, :cond_10

    .line 153
    or-int/2addr v1, v12

    .line 154
    :cond_f
    move/from16 v12, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v12, v9

    .line 158
    if-nez v12, :cond_f

    .line 160
    move/from16 v12, p5

    .line 162
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 165
    move-result v13

    .line 166
    if-eqz v13, :cond_11

    .line 168
    const/high16 v13, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v13, 0x10000

    .line 173
    :goto_a
    or-int/2addr v1, v13

    .line 174
    :goto_b
    const/high16 v13, 0x180000

    .line 176
    and-int/2addr v13, v9

    .line 177
    if-nez v13, :cond_14

    .line 179
    and-int/lit8 v13, v10, 0x40

    .line 181
    if-nez v13, :cond_12

    .line 183
    move-object/from16 v13, p6

    .line 185
    invoke-interface {v7, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 188
    move-result v14

    .line 189
    if-eqz v14, :cond_13

    .line 191
    const/high16 v14, 0x100000

    .line 193
    goto :goto_c

    .line 194
    :cond_12
    move-object/from16 v13, p6

    .line 196
    :cond_13
    const/high16 v14, 0x80000

    .line 198
    :goto_c
    or-int/2addr v1, v14

    .line 199
    goto :goto_d

    .line 200
    :cond_14
    move-object/from16 v13, p6

    .line 202
    :goto_d
    and-int/lit16 v14, v10, 0x80

    .line 204
    const/high16 v15, 0xc00000

    .line 206
    if-eqz v14, :cond_16

    .line 208
    or-int/2addr v1, v15

    .line 209
    :cond_15
    move-object/from16 v15, p7

    .line 211
    goto :goto_f

    .line 212
    :cond_16
    and-int/2addr v15, v9

    .line 213
    if-nez v15, :cond_15

    .line 215
    move-object/from16 v15, p7

    .line 217
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 220
    move-result v16

    .line 221
    if-eqz v16, :cond_17

    .line 223
    const/high16 v16, 0x800000

    .line 225
    goto :goto_e

    .line 226
    :cond_17
    const/high16 v16, 0x400000

    .line 228
    :goto_e
    or-int v1, v1, v16

    .line 230
    :goto_f
    const v16, 0x492493

    .line 233
    and-int v2, v1, v16

    .line 235
    const v0, 0x492492

    .line 238
    const/16 v17, 0x1

    .line 240
    if-eq v2, v0, :cond_18

    .line 242
    move/from16 v0, v17

    .line 244
    goto :goto_10

    .line 245
    :cond_18
    const/4 v0, 0x0

    .line 246
    :goto_10
    and-int/lit8 v2, v1, 0x1

    .line 248
    invoke-interface {v7, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_24

    .line 254
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u0()V

    .line 257
    and-int/lit8 v0, v9, 0x1

    .line 259
    const/4 v2, 0x6

    .line 260
    const v18, -0x380001

    .line 263
    if-eqz v0, :cond_1b

    .line 265
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->H()Z

    .line 268
    move-result v0

    .line 269
    if-eqz v0, :cond_19

    .line 271
    goto :goto_11

    .line 272
    :cond_19
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 275
    and-int/lit8 v0, v10, 0x40

    .line 277
    if-eqz v0, :cond_1a

    .line 279
    and-int v1, v1, v18

    .line 281
    :cond_1a
    move v14, v1

    .line 282
    move v0, v2

    .line 283
    move v1, v12

    .line 284
    move-object v2, v15

    .line 285
    move-object v12, v4

    .line 286
    goto :goto_13

    .line 287
    :cond_1b
    :goto_11
    if-eqz v3, :cond_1c

    .line 289
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 291
    goto :goto_12

    .line 292
    :cond_1c
    move-object v0, v4

    .line 293
    :goto_12
    if-eqz v5, :cond_1d

    .line 295
    move/from16 v12, v17

    .line 297
    :cond_1d
    and-int/lit8 v3, v10, 0x40

    .line 299
    if-eqz v3, :cond_1e

    .line 301
    sget-object v3, Landroidx/compose/material3/t4;->a:Landroidx/compose/material3/t4;

    .line 303
    invoke-virtual {v3, v7, v2}, Landroidx/compose/material3/t4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s4;

    .line 306
    move-result-object v3

    .line 307
    and-int v1, v1, v18

    .line 309
    move-object v13, v3

    .line 310
    :cond_1e
    if-eqz v14, :cond_1f

    .line 312
    const/4 v3, 0x0

    .line 313
    move v14, v1

    .line 314
    move v1, v12

    .line 315
    move-object v12, v0

    .line 316
    move v0, v2

    .line 317
    move-object v2, v3

    .line 318
    goto :goto_13

    .line 319
    :cond_1f
    move v14, v1

    .line 320
    move v1, v12

    .line 321
    move-object v12, v0

    .line 322
    move v0, v2

    .line 323
    move-object v2, v15

    .line 324
    :goto_13
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->i0()V

    .line 327
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 330
    move-result v3

    .line 331
    if-eqz v3, :cond_20

    .line 333
    const/4 v3, -0x1

    .line 334
    const-string v4, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:275)"

    .line 336
    const v5, -0x1836c9b1

    .line 339
    invoke-static {v5, v14, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 342
    :cond_20
    if-eqz v6, :cond_21

    .line 344
    move v3, v0

    .line 345
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 347
    sget-object v4, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 349
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 352
    invoke-static {}, Landroidx/compose/ui/semantics/n;->c()I

    .line 355
    move-result v4

    .line 356
    sget-object v5, Lc0/q;->a:Lc0/q;

    .line 358
    invoke-virtual {v5}, Lc0/q;->F()F

    .line 361
    move-result v5

    .line 362
    const/4 v15, 0x2

    .line 363
    int-to-float v15, v15

    .line 364
    div-float v17, v5, v15

    .line 366
    const/16 v16, 0x0

    .line 368
    const-wide/16 v18, 0x0

    .line 370
    const/16 v20, 0x4

    .line 372
    const/16 v21, 0x0

    .line 374
    invoke-static/range {v16 .. v21}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 377
    move-result-object v5

    .line 378
    invoke-static {v4}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 381
    move-result-object v4

    .line 382
    move v15, v3

    .line 383
    move-object v3, v5

    .line 384
    move-object v5, v4

    .line 385
    move v4, v1

    .line 386
    move-object/from16 v1, p0

    .line 388
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->j(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 391
    move-result-object v0

    .line 392
    move-object/from16 v16, v2

    .line 394
    move v1, v4

    .line 395
    goto :goto_14

    .line 396
    :cond_21
    move v15, v0

    .line 397
    move-object/from16 v16, v2

    .line 399
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 401
    :goto_14
    if-eqz p1, :cond_22

    .line 403
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 405
    invoke-static {v2}, Landroidx/compose/material3/xi;->j(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 408
    move-result-object v2

    .line 409
    goto :goto_15

    .line 410
    :cond_22
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 412
    :goto_15
    invoke-interface {v12, v2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 415
    move-result-object v2

    .line 416
    invoke-interface {v2, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 419
    move-result-object v0

    .line 420
    sget v2, Landroidx/compose/material3/c5;->b:F

    .line 422
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/d8;->s(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 425
    move-result-object v3

    .line 426
    shr-int/lit8 v0, v14, 0xf

    .line 428
    and-int/lit8 v0, v0, 0xe

    .line 430
    shl-int/lit8 v2, v14, 0x3

    .line 432
    and-int/lit8 v2, v2, 0x70

    .line 434
    or-int/2addr v0, v2

    .line 435
    shr-int/lit8 v2, v14, 0x9

    .line 437
    and-int/lit16 v2, v2, 0x1c00

    .line 439
    or-int/2addr v0, v2

    .line 440
    shl-int/lit8 v2, v14, 0x6

    .line 442
    const v4, 0xe000

    .line 445
    and-int/2addr v4, v2

    .line 446
    or-int/2addr v0, v4

    .line 447
    const/high16 v4, 0x70000

    .line 449
    and-int/2addr v2, v4

    .line 450
    or-int/2addr v0, v2

    .line 451
    move-object/from16 v2, p0

    .line 453
    move-object v5, v8

    .line 454
    move-object v6, v11

    .line 455
    move-object v4, v13

    .line 456
    move v8, v0

    .line 457
    invoke-static/range {v1 .. v8}, Landroidx/compose/material3/c5;->o(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/h0;I)V

    .line 460
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 463
    move-result v0

    .line 464
    if-eqz v0, :cond_23

    .line 466
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 469
    :cond_23
    move v6, v1

    .line 470
    move-object v0, v7

    .line 471
    move-object v5, v12

    .line 472
    move-object/from16 v8, v16

    .line 474
    move-object v7, v4

    .line 475
    goto :goto_16

    .line 476
    :cond_24
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 479
    move-object v5, v4

    .line 480
    move-object v0, v7

    .line 481
    move v6, v12

    .line 482
    move-object v7, v13

    .line 483
    move-object v8, v15

    .line 484
    :goto_16
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 487
    move-result-object v11

    .line 488
    if-eqz v11, :cond_25

    .line 490
    new-instance v0, Landroidx/compose/material3/w4;

    .line 492
    move-object/from16 v1, p0

    .line 494
    move-object/from16 v2, p1

    .line 496
    move-object/from16 v3, p2

    .line 498
    move-object/from16 v4, p3

    .line 500
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/w4;-><init>(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;II)V

    .line 503
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 505
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 508
    :cond_25
    return-void
.end method

.method private static final t(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    or-int/lit8 v0, p6, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v8

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/c5;->r(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final u(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/c5;->s(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/s4;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final v(Landroidx/compose/ui/graphics/drawscope/f;JJFLandroidx/compose/ui/graphics/drawscope/n;)V
    .locals 38

    .prologue
    .line 1
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x40000000    # 2.0f

    .line 7
    div-float/2addr v0, v1

    .line 8
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 11
    move-result-wide v1

    .line 12
    const/16 v3, 0x20

    .line 14
    shr-long/2addr v1, v3

    .line 15
    long-to-int v1, v1

    .line 16
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    move-result v1

    .line 20
    invoke-static/range {p1 .. p4}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 23
    move-result v2

    .line 24
    const-wide v4, 0xffffffffL

    .line 29
    if-eqz v2, :cond_0

    .line 31
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 34
    move-result v0

    .line 35
    int-to-long v6, v0

    .line 36
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 39
    move-result v0

    .line 40
    int-to-long v0, v0

    .line 41
    shl-long/2addr v6, v3

    .line 42
    and-long/2addr v0, v4

    .line 43
    or-long v13, v6, v0

    .line 45
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 48
    move-result v0

    .line 49
    int-to-long v0, v0

    .line 50
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 53
    move-result v2

    .line 54
    int-to-long v6, v2

    .line 55
    shl-long/2addr v0, v3

    .line 56
    and-long v2, v6, v4

    .line 58
    or-long v15, v0, v2

    .line 60
    sget-object v17, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 62
    const/16 v21, 0xe2

    .line 64
    const/16 v22, 0x0

    .line 66
    const-wide/16 v11, 0x0

    .line 68
    const/16 v18, 0x0

    .line 70
    const/16 v19, 0x0

    .line 72
    const/16 v20, 0x0

    .line 74
    move-object/from16 v8, p0

    .line 76
    move-wide/from16 v9, p1

    .line 78
    invoke-static/range {v8 .. v22}, Landroidx/compose/ui/graphics/drawscope/f;->hb(Landroidx/compose/ui/graphics/drawscope/f;JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 81
    return-void

    .line 82
    :cond_0
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 85
    move-result v2

    .line 86
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 89
    move-result v6

    .line 90
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 93
    move-result v2

    .line 94
    int-to-long v7, v2

    .line 95
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 98
    move-result v2

    .line 99
    int-to-long v9, v2

    .line 100
    shl-long v6, v7, v3

    .line 102
    and-long v8, v9, v4

    .line 104
    or-long v26, v6, v8

    .line 106
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 109
    move-result v2

    .line 110
    const/4 v6, 0x2

    .line 111
    int-to-float v6, v6

    .line 112
    mul-float/2addr v2, v6

    .line 113
    sub-float v2, v1, v2

    .line 115
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 118
    move-result v7

    .line 119
    mul-float/2addr v7, v6

    .line 120
    sub-float v6, v1, v7

    .line 122
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 125
    move-result v2

    .line 126
    int-to-long v7, v2

    .line 127
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 130
    move-result v2

    .line 131
    int-to-long v9, v2

    .line 132
    shl-long v6, v7, v3

    .line 134
    and-long v8, v9, v4

    .line 136
    or-long v28, v6, v8

    .line 138
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 141
    move-result v2

    .line 142
    sub-float v2, p5, v2

    .line 144
    const/4 v6, 0x0

    .line 145
    invoke-static {v6, v2}, Ljava/lang/Math;->max(FF)F

    .line 148
    move-result v2

    .line 149
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 152
    move-result v6

    .line 153
    int-to-long v6, v6

    .line 154
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 157
    move-result v2

    .line 158
    int-to-long v8, v2

    .line 159
    shl-long/2addr v6, v3

    .line 160
    and-long/2addr v8, v4

    .line 161
    or-long v30, v6, v8

    .line 163
    sget-object v32, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 165
    const/16 v36, 0xe0

    .line 167
    const/16 v37, 0x0

    .line 169
    const/16 v33, 0x0

    .line 171
    const/16 v34, 0x0

    .line 173
    const/16 v35, 0x0

    .line 175
    move-object/from16 v23, p0

    .line 177
    move-wide/from16 v24, p1

    .line 179
    invoke-static/range {v23 .. v37}, Landroidx/compose/ui/graphics/drawscope/f;->hb(Landroidx/compose/ui/graphics/drawscope/f;JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 182
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 185
    move-result v2

    .line 186
    int-to-long v6, v2

    .line 187
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 190
    move-result v2

    .line 191
    int-to-long v8, v2

    .line 192
    shl-long/2addr v6, v3

    .line 193
    and-long/2addr v8, v4

    .line 194
    or-long v26, v6, v8

    .line 196
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 199
    move-result v2

    .line 200
    sub-float v2, v1, v2

    .line 202
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 205
    move-result v6

    .line 206
    sub-float/2addr v1, v6

    .line 207
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 210
    move-result v2

    .line 211
    int-to-long v6, v2

    .line 212
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 215
    move-result v1

    .line 216
    int-to-long v1, v1

    .line 217
    shl-long/2addr v6, v3

    .line 218
    and-long/2addr v1, v4

    .line 219
    or-long v28, v6, v1

    .line 221
    sub-float v0, p5, v0

    .line 223
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 226
    move-result v1

    .line 227
    int-to-long v1, v1

    .line 228
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 231
    move-result v0

    .line 232
    int-to-long v6, v0

    .line 233
    shl-long v0, v1, v3

    .line 235
    and-long v2, v6, v4

    .line 237
    or-long v30, v0, v2

    .line 239
    const/16 v36, 0xe0

    .line 241
    const/16 v37, 0x0

    .line 243
    const/16 v33, 0x0

    .line 245
    const/16 v34, 0x0

    .line 247
    const/16 v35, 0x0

    .line 249
    move-object/from16 v23, p0

    .line 251
    move-wide/from16 v24, p3

    .line 253
    move-object/from16 v32, p6

    .line 255
    invoke-static/range {v23 .. v37}, Landroidx/compose/ui/graphics/drawscope/f;->hb(Landroidx/compose/ui/graphics/drawscope/f;JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 258
    return-void
.end method

.method private static final w(Landroidx/compose/ui/graphics/drawscope/f;JFFLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/material3/r4;)V
    .locals 15

    .prologue
    .line 1
    move/from16 v0, p4

    .line 3
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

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
    const v2, 0x3ecccccd    # 0.4f

    .line 18
    const/high16 v3, 0x3f000000    # 0.5f

    .line 20
    invoke-static {v2, v3, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 23
    move-result v2

    .line 24
    const v4, 0x3f333333    # 0.7f

    .line 27
    invoke-static {v4, v3, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 30
    move-result v4

    .line 31
    invoke-static {v3, v3, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 34
    move-result v5

    .line 35
    const v6, 0x3e99999a    # 0.3f

    .line 38
    invoke-static {v6, v3, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 41
    move-result v0

    .line 42
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->a()Landroidx/compose/ui/graphics/d4;

    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v3}, Landroidx/compose/ui/graphics/d4;->rewind()V

    .line 49
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->a()Landroidx/compose/ui/graphics/d4;

    .line 52
    move-result-object v3

    .line 53
    const v6, 0x3e4ccccd    # 0.2f

    .line 56
    mul-float/2addr v6, v1

    .line 57
    mul-float/2addr v5, v1

    .line 58
    invoke-interface {v3, v6, v5}, Landroidx/compose/ui/graphics/d4;->E(FF)V

    .line 61
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->a()Landroidx/compose/ui/graphics/d4;

    .line 64
    move-result-object v3

    .line 65
    mul-float/2addr v2, v1

    .line 66
    mul-float/2addr v4, v1

    .line 67
    invoke-interface {v3, v2, v4}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 70
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->a()Landroidx/compose/ui/graphics/d4;

    .line 73
    move-result-object v2

    .line 74
    const v3, 0x3f4ccccd    # 0.8f

    .line 77
    mul-float/2addr v3, v1

    .line 78
    mul-float/2addr v1, v0

    .line 79
    invoke-interface {v2, v3, v1}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 82
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->b()Landroidx/compose/ui/graphics/l4;

    .line 85
    move-result-object v0

    .line 86
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->a()Landroidx/compose/ui/graphics/d4;

    .line 89
    move-result-object v1

    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/l4;->d(Landroidx/compose/ui/graphics/d4;Z)V

    .line 94
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->c()Landroidx/compose/ui/graphics/d4;

    .line 97
    move-result-object v0

    .line 98
    invoke-interface {v0}, Landroidx/compose/ui/graphics/d4;->rewind()V

    .line 101
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->b()Landroidx/compose/ui/graphics/l4;

    .line 104
    move-result-object v0

    .line 105
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->b()Landroidx/compose/ui/graphics/l4;

    .line 108
    move-result-object v1

    .line 109
    invoke-interface {v1}, Landroidx/compose/ui/graphics/l4;->getLength()F

    .line 112
    move-result v1

    .line 113
    mul-float v1, v1, p3

    .line 115
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->c()Landroidx/compose/ui/graphics/d4;

    .line 118
    move-result-object v2

    .line 119
    const/4 v3, 0x1

    .line 120
    const/4 v4, 0x0

    .line 121
    invoke-interface {v0, v4, v1, v2, v3}, Landroidx/compose/ui/graphics/l4;->b(FFLandroidx/compose/ui/graphics/d4;Z)Z

    .line 124
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/r4;->c()Landroidx/compose/ui/graphics/d4;

    .line 127
    move-result-object v6

    .line 128
    const/16 v13, 0x34

    .line 130
    const/4 v14, 0x0

    .line 131
    const/4 v9, 0x0

    .line 132
    const/4 v11, 0x0

    .line 133
    const/4 v12, 0x0

    .line 134
    move-object v5, p0

    .line 135
    move-wide/from16 v7, p1

    .line 137
    move-object/from16 v10, p5

    .line 139
    invoke-static/range {v5 .. v14}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 142
    return-void
.end method
