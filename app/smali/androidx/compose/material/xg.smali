.class public final Landroidx/compose/material/xg;
.super Ljava/lang/Object;
.source "ProgressIndicator.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,608:1\n113#2:609\n113#2:740\n113#2:741\n65#3,10:610\n65#3,10:675\n1#4:620\n1047#5,6:621\n1047#5,6:627\n1047#5,6:633\n1047#5,6:639\n1047#5,6:645\n1047#5,6:651\n1047#5,6:686\n1047#5,6:693\n1047#5,6:699\n1047#5,6:705\n57#6:657\n61#6:660\n57#6:711\n61#6:726\n61#6:729\n60#7:658\n70#7:661\n53#7,3:664\n53#7,3:668\n53#7,3:672\n60#7:712\n53#7,3:715\n53#7,3:719\n70#7:727\n70#7:730\n22#8:659\n22#8:662\n22#8:713\n22#8:728\n22#8:731\n30#9:663\n30#9:667\n30#9:671\n30#9:714\n75#10:685\n75#10:692\n33#11:718\n60#12,4:722\n85#13:732\n85#13:733\n85#13:734\n85#13:735\n85#13:736\n85#13:737\n85#13:738\n85#13:739\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n*L\n58#1:609\n551#1:740\n555#1:741\n110#1:610,10\n315#1:675,10\n116#1:621,6\n156#1:627,6\n169#1:633,6\n182#1:639,6\n195#1:645,6\n207#1:651,6\n321#1:686,6\n388#1:693,6\n402#1:699,6\n409#1:705,6\n243#1:657\n244#1:660\n464#1:711\n117#1:726\n208#1:729\n243#1:658\n244#1:661\n255#1:664,3\n267#1:668,3\n268#1:672,3\n464#1:712\n470#1:715,3\n471#1:719,3\n117#1:727\n208#1:730\n243#1:659\n244#1:662\n464#1:713\n117#1:728\n208#1:731\n255#1:663\n267#1:667\n268#1:671\n470#1:714\n316#1:685\n355#1:692\n471#1:718\n533#1:722,4\n151#1:732\n164#1:733\n177#1:734\n190#1:735\n360#1:736\n374#1:737\n383#1:738\n397#1:739\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u001f\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001aA\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00062\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a7\u0010\u000e\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00062\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a5\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a-\u0010\u0012\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a;\u0010\u0018\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001aK\u0010\u001d\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00062\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001aA\u0010\u001f\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00062\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u001a5\u0010!\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u001cH\u0007\u00a2\u0006\u0004\u0008!\u0010\"\u001a-\u0010#\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u001cH\u0007\u00a2\u0006\u0004\u0008#\u0010$\u001a3\u0010)\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008)\u0010*\u001a#\u0010+\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008+\u0010,\u001a3\u0010-\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008-\u0010*\u001a;\u0010.\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008.\u0010/\"\u0014\u00102\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101\"\u0014\u00104\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00101\"\u0014\u00106\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00101\"\u0014\u0010:\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00088\u00109\"\u0014\u0010<\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008;\u00109\"\u0014\u0010>\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008=\u00109\"\u0014\u0010@\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008?\u00109\"\u0014\u0010B\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008A\u00109\"\u0014\u0010D\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008C\u00109\"\u0014\u0010F\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008E\u00109\"\u0014\u0010H\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008G\u00109\"\u0014\u0010J\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008I\u00109\"\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010M\"\u0014\u0010P\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008O\u0010M\"\u0014\u0010R\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010M\"\u0014\u0010T\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010M\"\u0014\u0010V\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008U\u00109\"\u0014\u0010X\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008W\u00109\"\u0014\u0010Z\u001a\u00020\u00038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008Y\u00101\"\u0014\u0010\\\u001a\u00020\u00038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008[\u00101\"\u0014\u0010^\u001a\u00020\u00038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008]\u00101\"\u0014\u0010_\u001a\u00020\u00038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u00101\"\u0014\u0010`\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001f\u00109\"\u0014\u0010a\u001a\u0002078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008!\u00109\"\u0014\u0010b\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010M\u00a8\u0006j\u00b2\u0006\u000c\u0010c\u001a\u00020\u00038\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010d\u001a\u00020\u00038\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010e\u001a\u00020\u00038\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010f\u001a\u00020\u00038\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010g\u001a\u0002078\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010h\u001a\u00020\u00038\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010i\u001a\u00020\u00038\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010%\u001a\u00020\u00038\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "j0",
        "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;",
        "",
        "progress",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "backgroundColor",
        "Landroidx/compose/ui/graphics/n5;",
        "strokeCap",
        "",
        "N",
        "(FLandroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V",
        "L",
        "(Landroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V",
        "O",
        "(FLandroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V",
        "M",
        "(Landroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "startFraction",
        "endFraction",
        "strokeWidth",
        "h0",
        "(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V",
        "i0",
        "(Landroidx/compose/ui/graphics/drawscope/f;JFI)V",
        "Landroidx/compose/ui/unit/i;",
        "v",
        "(FLandroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V",
        "w",
        "(Landroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V",
        "x",
        "(FLandroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V",
        "y",
        "(Landroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V",
        "startAngle",
        "sweep",
        "Landroidx/compose/ui/graphics/drawscope/n;",
        "stroke",
        "d0",
        "(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V",
        "e0",
        "(Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/graphics/drawscope/n;)V",
        "f0",
        "g0",
        "(Landroidx/compose/ui/graphics/drawscope/f;FFFJLandroidx/compose/ui/graphics/drawscope/n;)V",
        "a",
        "F",
        "LinearIndicatorHeight",
        "b",
        "LinearIndicatorWidth",
        "c",
        "CircularIndicatorDiameter",
        "",
        "d",
        "I",
        "LinearAnimationDuration",
        "e",
        "FirstLineHeadDuration",
        "f",
        "FirstLineTailDuration",
        "g",
        "SecondLineHeadDuration",
        "h",
        "SecondLineTailDuration",
        "i",
        "FirstLineHeadDelay",
        "j",
        "FirstLineTailDelay",
        "k",
        "SecondLineHeadDelay",
        "l",
        "SecondLineTailDelay",
        "Landroidx/compose/animation/core/e0;",
        "m",
        "Landroidx/compose/animation/core/e0;",
        "FirstLineHeadEasing",
        "n",
        "FirstLineTailEasing",
        "o",
        "SecondLineHeadEasing",
        "p",
        "SecondLineTailEasing",
        "q",
        "RotationsPerCycle",
        "r",
        "RotationDuration",
        "s",
        "StartAngleOffset",
        "t",
        "BaseRotationAngle",
        "u",
        "JumpRotationAngle",
        "RotationAngleOffset",
        "HeadAndTailAnimationDuration",
        "HeadAndTailDelayDuration",
        "CircularEasing",
        "firstLineHead",
        "firstLineTail",
        "secondLineHead",
        "secondLineTail",
        "currentRotation",
        "baseRotation",
        "endAngle",
        "material"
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
        "SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,608:1\n113#2:609\n113#2:740\n113#2:741\n65#3,10:610\n65#3,10:675\n1#4:620\n1047#5,6:621\n1047#5,6:627\n1047#5,6:633\n1047#5,6:639\n1047#5,6:645\n1047#5,6:651\n1047#5,6:686\n1047#5,6:693\n1047#5,6:699\n1047#5,6:705\n57#6:657\n61#6:660\n57#6:711\n61#6:726\n61#6:729\n60#7:658\n70#7:661\n53#7,3:664\n53#7,3:668\n53#7,3:672\n60#7:712\n53#7,3:715\n53#7,3:719\n70#7:727\n70#7:730\n22#8:659\n22#8:662\n22#8:713\n22#8:728\n22#8:731\n30#9:663\n30#9:667\n30#9:671\n30#9:714\n75#10:685\n75#10:692\n33#11:718\n60#12,4:722\n85#13:732\n85#13:733\n85#13:734\n85#13:735\n85#13:736\n85#13:737\n85#13:738\n85#13:739\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n*L\n58#1:609\n551#1:740\n555#1:741\n110#1:610,10\n315#1:675,10\n116#1:621,6\n156#1:627,6\n169#1:633,6\n182#1:639,6\n195#1:645,6\n207#1:651,6\n321#1:686,6\n388#1:693,6\n402#1:699,6\n409#1:705,6\n243#1:657\n244#1:660\n464#1:711\n117#1:726\n208#1:729\n243#1:658\n244#1:661\n255#1:664,3\n267#1:668,3\n268#1:672,3\n464#1:712\n470#1:715,3\n471#1:719,3\n117#1:727\n208#1:730\n243#1:659\n244#1:662\n464#1:713\n117#1:728\n208#1:731\n255#1:663\n267#1:667\n268#1:671\n470#1:714\n316#1:685\n355#1:692\n471#1:718\n533#1:722,4\n151#1:732\n164#1:733\n177#1:734\n190#1:735\n360#1:736\n374#1:737\n383#1:738\n397#1:739\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:I = 0x708

.field private static final e:I = 0x2ee

.field private static final f:I = 0x352

.field private static final g:I = 0x237

.field private static final h:I = 0x215

.field private static final i:I = 0x0

.field private static final j:I = 0x14d

.field private static final k:I = 0x3e8

.field private static final l:I = 0x4f3

.field private static final m:Landroidx/compose/animation/core/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final n:Landroidx/compose/animation/core/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final o:Landroidx/compose/animation/core/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final p:Landroidx/compose/animation/core/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final q:I = 0x5

.field private static final r:I = 0x534

.field private static final s:F = -90.0f

.field private static final t:F = 286.0f

.field private static final u:F = 290.0f

.field private static final v:F = 216.0f

.field private static final w:I = 0x29a

.field private static final x:I = 0x29a

.field private static final y:Landroidx/compose/animation/core/e0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/bg;->a:Landroidx/compose/material/bg;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material/bg;->b()F

    .line 6
    move-result v0

    .line 7
    sput v0, Landroidx/compose/material/xg;->a:F

    .line 9
    const/16 v0, 0xf0

    .line 11
    int-to-float v0, v0

    .line 12
    sput v0, Landroidx/compose/material/xg;->b:F

    .line 14
    const/16 v0, 0x28

    .line 16
    int-to-float v0, v0

    .line 17
    sput v0, Landroidx/compose/material/xg;->c:F

    .line 19
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 21
    const v1, 0x3f4ccccd    # 0.8f

    .line 24
    const v2, 0x3e4ccccd    # 0.2f

    .line 27
    const/4 v3, 0x0

    .line 28
    const/high16 v4, 0x3f800000    # 1.0f

    .line 30
    invoke-direct {v0, v2, v3, v1, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 33
    sput-object v0, Landroidx/compose/material/xg;->m:Landroidx/compose/animation/core/e0;

    .line 35
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 37
    const v1, 0x3ecccccd    # 0.4f

    .line 40
    invoke-direct {v0, v1, v3, v4, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 43
    sput-object v0, Landroidx/compose/material/xg;->n:Landroidx/compose/animation/core/e0;

    .line 45
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 47
    const v5, 0x3f266666    # 0.65f

    .line 50
    invoke-direct {v0, v3, v3, v5, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 53
    sput-object v0, Landroidx/compose/material/xg;->o:Landroidx/compose/animation/core/e0;

    .line 55
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 57
    const v5, 0x3dcccccd    # 0.1f

    .line 60
    const v6, 0x3ee66666    # 0.45f

    .line 63
    invoke-direct {v0, v5, v3, v6, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 66
    sput-object v0, Landroidx/compose/material/xg;->p:Landroidx/compose/animation/core/e0;

    .line 68
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 70
    invoke-direct {v0, v1, v3, v2, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 73
    sput-object v0, Landroidx/compose/material/xg;->y:Landroidx/compose/animation/core/e0;

    .line 75
    return-void
.end method

.method private static final A(FLandroidx/compose/ui/g0;JFJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v3, p2

    .line 10
    move/from16 v5, p4

    .line 12
    move-wide/from16 v6, p5

    .line 14
    move/from16 v8, p7

    .line 16
    move/from16 v11, p9

    .line 18
    move-object/from16 v9, p10

    .line 20
    invoke-static/range {v1 .. v11}, Landroidx/compose/material/xg;->v(FLandroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final B(Landroidx/compose/runtime/d9;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final C(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final D(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x534

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/t1;->h(I)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Landroidx/compose/material/xg;->y:Landroidx/compose/animation/core/e0;

    .line 18
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/q1;->c(Landroidx/compose/animation/core/l0;)V

    .line 21
    const/high16 v0, 0x43910000    # 290.0f

    .line 23
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 26
    move-result-object v0

    .line 27
    const/16 v1, 0x29a

    .line 29
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final E(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final F(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x534

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/t1;->h(I)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x29a

    .line 13
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Landroidx/compose/material/xg;->y:Landroidx/compose/animation/core/e0;

    .line 19
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/q1;->c(Landroidx/compose/animation/core/l0;)V

    .line 22
    const/high16 v0, 0x43910000    # 290.0f

    .line 24
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0}, Landroidx/compose/animation/core/t1;->e()I

    .line 31
    move-result v1

    .line 32
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    return-object p0
.end method

.method private static final G(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final H(JLandroidx/compose/ui/graphics/drawscope/n;FJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-static {p10, p0, p1, p2}, Landroidx/compose/material/xg;->e0(Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 4
    invoke-static {p6}, Landroidx/compose/material/xg;->B(Landroidx/compose/runtime/d9;)I

    .line 7
    move-result p0

    .line 8
    int-to-float p0, p0

    .line 9
    const/high16 p1, 0x43580000    # 216.0f

    .line 11
    mul-float/2addr p0, p1

    .line 12
    const/high16 p1, 0x43b40000    # 360.0f

    .line 14
    rem-float/2addr p0, p1

    .line 15
    invoke-static {p7}, Landroidx/compose/material/xg;->E(Landroidx/compose/runtime/d9;)F

    .line 18
    move-result p1

    .line 19
    invoke-static {p8}, Landroidx/compose/material/xg;->G(Landroidx/compose/runtime/d9;)F

    .line 22
    move-result p6

    .line 23
    sub-float/2addr p1, p6

    .line 24
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 27
    move-result p1

    .line 28
    const/high16 p6, -0x3d4c0000    # -90.0f

    .line 30
    add-float/2addr p0, p6

    .line 31
    invoke-static {p9}, Landroidx/compose/material/xg;->C(Landroidx/compose/runtime/d9;)F

    .line 34
    move-result p6

    .line 35
    add-float/2addr p0, p6

    .line 36
    invoke-interface {p8}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 39
    move-result-object p6

    .line 40
    check-cast p6, Ljava/lang/Number;

    .line 42
    invoke-virtual {p6}, Ljava/lang/Number;->floatValue()F

    .line 45
    move-result p6

    .line 46
    add-float/2addr p6, p0

    .line 47
    move-wide v0, p4

    .line 48
    move p4, p3

    .line 49
    move p3, p6

    .line 50
    move-wide p6, v0

    .line 51
    move p5, p1

    .line 52
    move-object p8, p2

    .line 53
    move-object p2, p10

    .line 54
    invoke-static/range {p2 .. p8}, Landroidx/compose/material/xg;->g0(Landroidx/compose/ui/graphics/drawscope/f;FFFJLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    return-object p0
.end method

.method private static final I(Landroidx/compose/ui/g0;JFJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    move v4, p3

    .line 10
    move-wide v5, p4

    .line 11
    move/from16 v7, p6

    .line 13
    move/from16 v10, p8

    .line 15
    move-object/from16 v8, p9

    .line 17
    invoke-static/range {v1 .. v10}, Landroidx/compose/material/xg;->w(Landroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final J(FLandroidx/compose/ui/g0;JFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-wide v2, p2

    .line 10
    move v4, p4

    .line 11
    move v7, p6

    .line 12
    move-object v5, p7

    .line 13
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/xg;->x(FLandroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final K(Landroidx/compose/ui/g0;JFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move v3, p3

    .line 10
    move v6, p5

    .line 11
    move-object v4, p6

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/xg;->y(Landroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final L(Landroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V
    .locals 40
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2480
        key = 0x598122d0
        startOffset = 0x1918
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v7, p7

    .line 3
    const v0, 0x598122d0

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v13

    .line 12
    and-int/lit8 v1, p8, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    or-int/lit8 v2, v7, 0x6

    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v2, v7, 0x6

    .line 24
    if-nez v2, :cond_2

    .line 26
    move-object/from16 v2, p0

    .line 28
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v7

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v2, p0

    .line 41
    move v3, v7

    .line 42
    :goto_1
    and-int/lit8 v4, v7, 0x30

    .line 44
    if-nez v4, :cond_4

    .line 46
    and-int/lit8 v4, p8, 0x2

    .line 48
    move-wide/from16 v8, p1

    .line 50
    if-nez v4, :cond_3

    .line 52
    invoke-interface {v13, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_3

    .line 58
    const/16 v4, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/16 v4, 0x10

    .line 63
    :goto_2
    or-int/2addr v3, v4

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    move-wide/from16 v8, p1

    .line 67
    :goto_3
    and-int/lit16 v4, v7, 0x180

    .line 69
    const/16 v6, 0x100

    .line 71
    if-nez v4, :cond_6

    .line 73
    and-int/lit8 v4, p8, 0x4

    .line 75
    move-wide/from16 v10, p3

    .line 77
    if-nez v4, :cond_5

    .line 79
    invoke-interface {v13, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_5

    .line 85
    move v4, v6

    .line 86
    goto :goto_4

    .line 87
    :cond_5
    const/16 v4, 0x80

    .line 89
    :goto_4
    or-int/2addr v3, v4

    .line 90
    goto :goto_5

    .line 91
    :cond_6
    move-wide/from16 v10, p3

    .line 93
    :goto_5
    and-int/lit16 v4, v7, 0xc00

    .line 95
    if-nez v4, :cond_9

    .line 97
    and-int/lit8 v4, p8, 0x8

    .line 99
    if-nez v4, :cond_7

    .line 101
    move/from16 v4, p5

    .line 103
    invoke-interface {v13, v4}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 106
    move-result v14

    .line 107
    if-eqz v14, :cond_8

    .line 109
    const/16 v14, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_7
    move/from16 v4, p5

    .line 114
    :cond_8
    const/16 v14, 0x400

    .line 116
    :goto_6
    or-int/2addr v3, v14

    .line 117
    goto :goto_7

    .line 118
    :cond_9
    move/from16 v4, p5

    .line 120
    :goto_7
    and-int/lit16 v14, v3, 0x493

    .line 122
    const/4 v15, 0x1

    .line 123
    const/16 v12, 0x492

    .line 125
    const/4 v5, 0x0

    .line 126
    if-eq v14, v12, :cond_a

    .line 128
    move v12, v15

    .line 129
    goto :goto_8

    .line 130
    :cond_a
    move v12, v5

    .line 131
    :goto_8
    and-int/lit8 v14, v3, 0x1

    .line 133
    invoke-interface {v13, v12, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 136
    move-result v12

    .line 137
    if-eqz v12, :cond_25

    .line 139
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->u0()V

    .line 142
    and-int/lit8 v12, v7, 0x1

    .line 144
    if-eqz v12, :cond_f

    .line 146
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->H()Z

    .line 149
    move-result v12

    .line 150
    if-eqz v12, :cond_b

    .line 152
    goto :goto_9

    .line 153
    :cond_b
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 156
    and-int/lit8 v1, p8, 0x2

    .line 158
    if-eqz v1, :cond_c

    .line 160
    and-int/lit8 v3, v3, -0x71

    .line 162
    :cond_c
    and-int/lit8 v1, p8, 0x4

    .line 164
    if-eqz v1, :cond_d

    .line 166
    and-int/lit16 v3, v3, -0x381

    .line 168
    :cond_d
    and-int/lit8 v1, p8, 0x8

    .line 170
    if-eqz v1, :cond_e

    .line 172
    and-int/lit16 v3, v3, -0x1c01

    .line 174
    :cond_e
    move-object v1, v2

    .line 175
    move-wide/from16 v17, v10

    .line 177
    move-wide/from16 v38, v8

    .line 179
    move v8, v3

    .line 180
    move-wide/from16 v2, v38

    .line 182
    goto :goto_c

    .line 183
    :cond_f
    :goto_9
    if-eqz v1, :cond_10

    .line 185
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 187
    goto :goto_a

    .line 188
    :cond_10
    move-object v1, v2

    .line 189
    :goto_a
    and-int/lit8 v2, p8, 0x2

    .line 191
    if-eqz v2, :cond_11

    .line 193
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 195
    const/4 v8, 0x6

    .line 196
    invoke-virtual {v2, v13, v8}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v2}, Landroidx/compose/material/a6;->j()J

    .line 203
    move-result-wide v8

    .line 204
    and-int/lit8 v3, v3, -0x71

    .line 206
    :cond_11
    move-wide/from16 v16, v8

    .line 208
    and-int/lit8 v2, p8, 0x4

    .line 210
    if-eqz v2, :cond_12

    .line 212
    const/16 v20, 0x0

    .line 214
    const/16 v21, 0x0

    .line 216
    const v18, 0x3e75c28f    # 0.24f

    .line 219
    const/16 v19, 0x0

    .line 221
    const/16 v22, 0xe

    .line 223
    const/16 v23, 0x0

    .line 225
    invoke-static/range {v16 .. v23}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 228
    move-result-wide v8

    .line 229
    and-int/lit16 v2, v3, -0x381

    .line 231
    move v3, v2

    .line 232
    goto :goto_b

    .line 233
    :cond_12
    move-wide v8, v10

    .line 234
    :goto_b
    and-int/lit8 v2, p8, 0x8

    .line 236
    if-eqz v2, :cond_13

    .line 238
    sget-object v2, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 240
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 246
    move-result v2

    .line 247
    and-int/lit16 v3, v3, -0x1c01

    .line 249
    move v4, v2

    .line 250
    :cond_13
    move-wide/from16 v38, v8

    .line 252
    move v8, v3

    .line 253
    move-wide/from16 v2, v16

    .line 255
    move-wide/from16 v17, v38

    .line 257
    :goto_c
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->i0()V

    .line 260
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 263
    move-result v9

    .line 264
    if-eqz v9, :cond_14

    .line 266
    const/4 v9, -0x1

    .line 267
    const-string v10, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:144)"

    .line 269
    invoke-static {v0, v8, v9, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 272
    :cond_14
    const/4 v0, 0x0

    .line 273
    invoke-static {v0, v13, v5, v15}, Landroidx/compose/animation/core/o1;->j(Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/j1;

    .line 276
    move-result-object v0

    .line 277
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 280
    move-result-object v9

    .line 281
    sget-object v16, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 283
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 286
    move-result-object v10

    .line 287
    if-ne v9, v10, :cond_15

    .line 289
    new-instance v9, Landroidx/compose/material/fg;

    .line 291
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 294
    invoke-interface {v13, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 297
    :cond_15
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 299
    invoke-static {v9}, Landroidx/compose/animation/core/o;->h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/s1;

    .line 302
    move-result-object v9

    .line 303
    const/4 v10, 0x0

    .line 304
    const-wide/16 v11, 0x0

    .line 306
    const/4 v14, 0x6

    .line 307
    const/16 v19, 0x0

    .line 309
    move-object/from16 p0, v9

    .line 311
    move-object/from16 p1, v10

    .line 313
    move-wide/from16 p2, v11

    .line 315
    move/from16 p4, v14

    .line 317
    move-object/from16 p5, v19

    .line 319
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 322
    move-result-object v11

    .line 323
    sget v9, Landroidx/compose/animation/core/j1;->f:I

    .line 325
    or-int/lit16 v9, v9, 0x1b0

    .line 327
    sget v10, Landroidx/compose/animation/core/h1;->d:I

    .line 329
    shl-int/lit8 v10, v10, 0x9

    .line 331
    or-int v14, v9, v10

    .line 333
    const/high16 v10, 0x3f800000    # 1.0f

    .line 335
    const/4 v12, 0x0

    .line 336
    const/4 v9, 0x0

    .line 337
    move/from16 v19, v15

    .line 339
    const/16 v15, 0x8

    .line 341
    move-object/from16 p0, v1

    .line 343
    move v5, v8

    .line 344
    move-object v8, v0

    .line 345
    move-wide/from16 v0, v17

    .line 347
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/core/o1;->d(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 350
    move-result-object v22

    .line 351
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 354
    move-result-object v9

    .line 355
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 358
    move-result-object v10

    .line 359
    if-ne v9, v10, :cond_16

    .line 361
    new-instance v9, Landroidx/compose/material/gg;

    .line 363
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 366
    invoke-interface {v13, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 369
    :cond_16
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 371
    invoke-static {v9}, Landroidx/compose/animation/core/o;->h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/s1;

    .line 374
    move-result-object v23

    .line 375
    const/16 v24, 0x0

    .line 377
    const-wide/16 v25, 0x0

    .line 379
    const/16 v27, 0x6

    .line 381
    const/16 v28, 0x0

    .line 383
    invoke-static/range {v23 .. v28}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 386
    move-result-object v11

    .line 387
    const/high16 v10, 0x3f800000    # 1.0f

    .line 389
    const/4 v12, 0x0

    .line 390
    const/4 v9, 0x0

    .line 391
    const/16 v15, 0x8

    .line 393
    move-object/from16 v29, v22

    .line 395
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/core/o1;->d(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 398
    move-result-object v23

    .line 399
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 402
    move-result-object v9

    .line 403
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 406
    move-result-object v10

    .line 407
    if-ne v9, v10, :cond_17

    .line 409
    new-instance v9, Landroidx/compose/material/hg;

    .line 411
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 414
    invoke-interface {v13, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 417
    :cond_17
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 419
    invoke-static {v9}, Landroidx/compose/animation/core/o;->h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/s1;

    .line 422
    move-result-object v30

    .line 423
    const/16 v31, 0x0

    .line 425
    const-wide/16 v32, 0x0

    .line 427
    const/16 v34, 0x6

    .line 429
    const/16 v35, 0x0

    .line 431
    invoke-static/range {v30 .. v35}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 434
    move-result-object v11

    .line 435
    const/high16 v10, 0x3f800000    # 1.0f

    .line 437
    const/4 v12, 0x0

    .line 438
    const/4 v9, 0x0

    .line 439
    const/16 v15, 0x8

    .line 441
    move-object/from16 v36, v23

    .line 443
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/core/o1;->d(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 446
    move-result-object v24

    .line 447
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 450
    move-result-object v9

    .line 451
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 454
    move-result-object v10

    .line 455
    if-ne v9, v10, :cond_18

    .line 457
    new-instance v9, Landroidx/compose/material/ig;

    .line 459
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 462
    invoke-interface {v13, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 465
    :cond_18
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 467
    invoke-static {v9}, Landroidx/compose/animation/core/o;->h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/s1;

    .line 470
    move-result-object v30

    .line 471
    const/16 v31, 0x0

    .line 473
    const-wide/16 v32, 0x0

    .line 475
    const/16 v34, 0x6

    .line 477
    const/16 v35, 0x0

    .line 479
    invoke-static/range {v30 .. v35}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 482
    move-result-object v11

    .line 483
    const/high16 v10, 0x3f800000    # 1.0f

    .line 485
    const/4 v12, 0x0

    .line 486
    const/4 v9, 0x0

    .line 487
    const/16 v15, 0x8

    .line 489
    move-object/from16 v37, v24

    .line 491
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/core/o1;->d(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 494
    move-result-object v8

    .line 495
    invoke-static/range {p0 .. p0}, Landroidx/compose/material/xg;->j0(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 498
    move-result-object v9

    .line 499
    invoke-static {v9}, Landroidx/compose/foundation/w5;->c(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 502
    move-result-object v9

    .line 503
    sget v10, Landroidx/compose/material/xg;->b:F

    .line 505
    sget v11, Landroidx/compose/material/xg;->a:F

    .line 507
    invoke-static {v9, v10, v11}, Landroidx/compose/foundation/layout/u9;->y(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 510
    move-result-object v9

    .line 511
    and-int/lit16 v10, v5, 0x380

    .line 513
    xor-int/lit16 v10, v10, 0x180

    .line 515
    if-le v10, v6, :cond_19

    .line 517
    invoke-interface {v13, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 520
    move-result v10

    .line 521
    if-nez v10, :cond_1a

    .line 523
    :cond_19
    and-int/lit16 v10, v5, 0x180

    .line 525
    if-ne v10, v6, :cond_1b

    .line 527
    :cond_1a
    move/from16 v15, v19

    .line 529
    goto :goto_d

    .line 530
    :cond_1b
    const/4 v15, 0x0

    .line 531
    :goto_d
    and-int/lit16 v6, v5, 0x1c00

    .line 533
    xor-int/lit16 v6, v6, 0xc00

    .line 535
    const/16 v10, 0x800

    .line 537
    if-le v6, v10, :cond_1c

    .line 539
    invoke-interface {v13, v4}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 542
    move-result v6

    .line 543
    if-nez v6, :cond_1d

    .line 545
    :cond_1c
    and-int/lit16 v6, v5, 0xc00

    .line 547
    if-ne v6, v10, :cond_1e

    .line 549
    :cond_1d
    move/from16 v6, v19

    .line 551
    goto :goto_e

    .line 552
    :cond_1e
    const/4 v6, 0x0

    .line 553
    :goto_e
    or-int/2addr v6, v15

    .line 554
    move-object/from16 v10, v29

    .line 556
    invoke-interface {v13, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 559
    move-result v11

    .line 560
    or-int/2addr v6, v11

    .line 561
    move-object/from16 v11, v36

    .line 563
    invoke-interface {v13, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 566
    move-result v12

    .line 567
    or-int/2addr v6, v12

    .line 568
    and-int/lit8 v12, v5, 0x70

    .line 570
    xor-int/lit8 v12, v12, 0x30

    .line 572
    const/16 v14, 0x20

    .line 574
    if-le v12, v14, :cond_1f

    .line 576
    invoke-interface {v13, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 579
    move-result v12

    .line 580
    if-nez v12, :cond_20

    .line 582
    :cond_1f
    and-int/lit8 v5, v5, 0x30

    .line 584
    if-ne v5, v14, :cond_21

    .line 586
    :cond_20
    move/from16 v15, v19

    .line 588
    goto :goto_f

    .line 589
    :cond_21
    const/4 v15, 0x0

    .line 590
    :goto_f
    or-int v5, v6, v15

    .line 592
    move-object/from16 v6, v37

    .line 594
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 597
    move-result v12

    .line 598
    or-int/2addr v5, v12

    .line 599
    invoke-interface {v13, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 602
    move-result v12

    .line 603
    or-int/2addr v5, v12

    .line 604
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 607
    move-result-object v12

    .line 608
    if-nez v5, :cond_23

    .line 610
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 613
    move-result-object v5

    .line 614
    if-ne v12, v5, :cond_22

    .line 616
    goto :goto_10

    .line 617
    :cond_22
    move-wide/from16 v20, v2

    .line 619
    move/from16 v19, v4

    .line 621
    goto :goto_11

    .line 622
    :cond_23
    :goto_10
    new-instance v16, Landroidx/compose/material/jg;

    .line 624
    move-wide/from16 v17, v0

    .line 626
    move-wide/from16 v20, v2

    .line 628
    move/from16 v19, v4

    .line 630
    move-object/from16 v24, v6

    .line 632
    move-object/from16 v25, v8

    .line 634
    move-object/from16 v22, v10

    .line 636
    move-object/from16 v23, v11

    .line 638
    invoke-direct/range {v16 .. v25}, Landroidx/compose/material/jg;-><init>(JIJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V

    .line 641
    move-object/from16 v12, v16

    .line 643
    invoke-interface {v13, v12}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 646
    :goto_11
    check-cast v12, Lkotlin/jvm/functions/Function1;

    .line 648
    const/4 v2, 0x0

    .line 649
    invoke-static {v9, v12, v13, v2}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 652
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 655
    move-result v2

    .line 656
    if-eqz v2, :cond_24

    .line 658
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 661
    :cond_24
    move-wide v4, v0

    .line 662
    move/from16 v6, v19

    .line 664
    move-wide/from16 v2, v20

    .line 666
    move-object/from16 v1, p0

    .line 668
    goto :goto_12

    .line 669
    :cond_25
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 672
    move-object v1, v2

    .line 673
    move v6, v4

    .line 674
    move-wide v2, v8

    .line 675
    move-wide v4, v10

    .line 676
    :goto_12
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 679
    move-result-object v9

    .line 680
    if-eqz v9, :cond_26

    .line 682
    new-instance v0, Landroidx/compose/material/kg;

    .line 684
    move/from16 v8, p8

    .line 686
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material/kg;-><init>(Landroidx/compose/ui/g0;JJIII)V

    .line 689
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 691
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 694
    :cond_26
    return-void
.end method

.method public static final M(Landroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V
    .locals 22
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2791
        key = -0x30d701c2
        startOffset = 0x267a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v6, p6

    .line 3
    const v0, -0x30d701c2

    .line 6
    move-object/from16 v1, p5

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v13

    .line 12
    and-int/lit8 v1, p7, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    or-int/lit8 v2, v6, 0x6

    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v2, v6, 0x6

    .line 24
    if-nez v2, :cond_2

    .line 26
    move-object/from16 v2, p0

    .line 28
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v6

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v2, p0

    .line 41
    move v3, v6

    .line 42
    :goto_1
    and-int/lit8 v4, v6, 0x30

    .line 44
    if-nez v4, :cond_5

    .line 46
    and-int/lit8 v4, p7, 0x2

    .line 48
    if-nez v4, :cond_3

    .line 50
    move-wide/from16 v4, p1

    .line 52
    invoke-interface {v13, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_4

    .line 58
    const/16 v7, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-wide/from16 v4, p1

    .line 63
    :cond_4
    const/16 v7, 0x10

    .line 65
    :goto_2
    or-int/2addr v3, v7

    .line 66
    goto :goto_3

    .line 67
    :cond_5
    move-wide/from16 v4, p1

    .line 69
    :goto_3
    and-int/lit16 v7, v6, 0x180

    .line 71
    if-nez v7, :cond_8

    .line 73
    and-int/lit8 v7, p7, 0x4

    .line 75
    if-nez v7, :cond_6

    .line 77
    move-wide/from16 v7, p3

    .line 79
    invoke-interface {v13, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_7

    .line 85
    const/16 v9, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move-wide/from16 v7, p3

    .line 90
    :cond_7
    const/16 v9, 0x80

    .line 92
    :goto_4
    or-int/2addr v3, v9

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-wide/from16 v7, p3

    .line 96
    :goto_5
    and-int/lit16 v9, v3, 0x93

    .line 98
    const/16 v10, 0x92

    .line 100
    if-eq v9, v10, :cond_9

    .line 102
    const/4 v9, 0x1

    .line 103
    goto :goto_6

    .line 104
    :cond_9
    const/4 v9, 0x0

    .line 105
    :goto_6
    and-int/lit8 v10, v3, 0x1

    .line 107
    invoke-interface {v13, v9, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 110
    move-result v9

    .line 111
    if-eqz v9, :cond_13

    .line 113
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->u0()V

    .line 116
    and-int/lit8 v9, v6, 0x1

    .line 118
    if-eqz v9, :cond_d

    .line 120
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->H()Z

    .line 123
    move-result v9

    .line 124
    if-eqz v9, :cond_a

    .line 126
    goto :goto_7

    .line 127
    :cond_a
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 130
    and-int/lit8 v1, p7, 0x2

    .line 132
    if-eqz v1, :cond_b

    .line 134
    and-int/lit8 v3, v3, -0x71

    .line 136
    :cond_b
    and-int/lit8 v1, p7, 0x4

    .line 138
    if-eqz v1, :cond_c

    .line 140
    and-int/lit16 v3, v3, -0x381

    .line 142
    :cond_c
    move-wide v10, v7

    .line 143
    move-object v7, v2

    .line 144
    move-wide v8, v4

    .line 145
    goto :goto_9

    .line 146
    :cond_d
    :goto_7
    if-eqz v1, :cond_e

    .line 148
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 150
    goto :goto_8

    .line 151
    :cond_e
    move-object v1, v2

    .line 152
    :goto_8
    and-int/lit8 v2, p7, 0x2

    .line 154
    if-eqz v2, :cond_f

    .line 156
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 158
    const/4 v4, 0x6

    .line 159
    invoke-virtual {v2, v13, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v2}, Landroidx/compose/material/a6;->j()J

    .line 166
    move-result-wide v4

    .line 167
    and-int/lit8 v3, v3, -0x71

    .line 169
    :cond_f
    move-wide v14, v4

    .line 170
    and-int/lit8 v2, p7, 0x4

    .line 172
    if-eqz v2, :cond_10

    .line 174
    const/16 v18, 0x0

    .line 176
    const/16 v19, 0x0

    .line 178
    const v16, 0x3e75c28f    # 0.24f

    .line 181
    const/16 v17, 0x0

    .line 183
    const/16 v20, 0xe

    .line 185
    const/16 v21, 0x0

    .line 187
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 190
    move-result-wide v4

    .line 191
    and-int/lit16 v3, v3, -0x381

    .line 193
    move-object v7, v1

    .line 194
    move-wide v10, v4

    .line 195
    move-wide v8, v14

    .line 196
    goto :goto_9

    .line 197
    :cond_10
    move-wide v10, v7

    .line 198
    move-wide v8, v14

    .line 199
    move-object v7, v1

    .line 200
    :goto_9
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->i0()V

    .line 203
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_11

    .line 209
    const/4 v1, -0x1

    .line 210
    const-string v2, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:233)"

    .line 212
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 215
    :cond_11
    sget-object v0, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 217
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 223
    move-result v12

    .line 224
    and-int/lit16 v14, v3, 0x3fe

    .line 226
    const/4 v15, 0x0

    .line 227
    invoke-static/range {v7 .. v15}, Landroidx/compose/material/xg;->L(Landroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V

    .line 230
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_12

    .line 236
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 239
    :cond_12
    move-object v1, v7

    .line 240
    move-wide v2, v8

    .line 241
    move-wide v4, v10

    .line 242
    goto :goto_a

    .line 243
    :cond_13
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 246
    move-object v1, v2

    .line 247
    move-wide v2, v4

    .line 248
    move-wide v4, v7

    .line 249
    :goto_a
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 252
    move-result-object v8

    .line 253
    if-eqz v8, :cond_14

    .line 255
    new-instance v0, Landroidx/compose/material/eg;

    .line 257
    move/from16 v7, p7

    .line 259
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material/eg;-><init>(Landroidx/compose/ui/g0;JJII)V

    .line 262
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 264
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 267
    :cond_14
    return-void
.end method

.method public static final N(FLandroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V
    .locals 25
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x15dc
        key = -0x1fb571e0
        startOffset = 0x12d9
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move/from16 v8, p8

    .line 5
    const v0, -0x1fb571e0

    .line 8
    move-object/from16 v2, p7

    .line 10
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v2

    .line 14
    and-int/lit8 v3, v8, 0x6

    .line 16
    if-nez v3, :cond_1

    .line 18
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const/4 v3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x2

    .line 27
    :goto_0
    or-int/2addr v3, v8

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v3, v8

    .line 30
    :goto_1
    and-int/lit8 v4, p9, 0x2

    .line 32
    if-eqz v4, :cond_3

    .line 34
    or-int/lit8 v3, v3, 0x30

    .line 36
    :cond_2
    move-object/from16 v5, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v5, v8, 0x30

    .line 41
    if-nez v5, :cond_2

    .line 43
    move-object/from16 v5, p1

    .line 45
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_4

    .line 51
    const/16 v6, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v6, 0x10

    .line 56
    :goto_2
    or-int/2addr v3, v6

    .line 57
    :goto_3
    and-int/lit16 v6, v8, 0x180

    .line 59
    if-nez v6, :cond_6

    .line 61
    and-int/lit8 v6, p9, 0x4

    .line 63
    move-wide/from16 v9, p2

    .line 65
    if-nez v6, :cond_5

    .line 67
    invoke-interface {v2, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_5

    .line 73
    const/16 v6, 0x100

    .line 75
    goto :goto_4

    .line 76
    :cond_5
    const/16 v6, 0x80

    .line 78
    :goto_4
    or-int/2addr v3, v6

    .line 79
    goto :goto_5

    .line 80
    :cond_6
    move-wide/from16 v9, p2

    .line 82
    :goto_5
    and-int/lit16 v6, v8, 0xc00

    .line 84
    const/16 v11, 0x800

    .line 86
    if-nez v6, :cond_8

    .line 88
    and-int/lit8 v6, p9, 0x8

    .line 90
    move-wide/from16 v12, p4

    .line 92
    if-nez v6, :cond_7

    .line 94
    invoke-interface {v2, v12, v13}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_7

    .line 100
    move v6, v11

    .line 101
    goto :goto_6

    .line 102
    :cond_7
    const/16 v6, 0x400

    .line 104
    :goto_6
    or-int/2addr v3, v6

    .line 105
    goto :goto_7

    .line 106
    :cond_8
    move-wide/from16 v12, p4

    .line 108
    :goto_7
    and-int/lit16 v6, v8, 0x6000

    .line 110
    if-nez v6, :cond_b

    .line 112
    and-int/lit8 v6, p9, 0x10

    .line 114
    if-nez v6, :cond_9

    .line 116
    move/from16 v6, p6

    .line 118
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 121
    move-result v15

    .line 122
    if-eqz v15, :cond_a

    .line 124
    const/16 v15, 0x4000

    .line 126
    goto :goto_8

    .line 127
    :cond_9
    move/from16 v6, p6

    .line 129
    :cond_a
    const/16 v15, 0x2000

    .line 131
    :goto_8
    or-int/2addr v3, v15

    .line 132
    goto :goto_9

    .line 133
    :cond_b
    move/from16 v6, p6

    .line 135
    :goto_9
    and-int/lit16 v15, v3, 0x2493

    .line 137
    const/16 v16, 0x1

    .line 139
    const/16 v7, 0x2492

    .line 141
    const/4 v14, 0x0

    .line 142
    if-eq v15, v7, :cond_c

    .line 144
    move/from16 v7, v16

    .line 146
    goto :goto_a

    .line 147
    :cond_c
    move v7, v14

    .line 148
    :goto_a
    and-int/lit8 v15, v3, 0x1

    .line 150
    invoke-interface {v2, v7, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 153
    move-result v7

    .line 154
    if-eqz v7, :cond_27

    .line 156
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 159
    and-int/lit8 v7, v8, 0x1

    .line 161
    const v15, -0xe001

    .line 164
    if-eqz v7, :cond_11

    .line 166
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 169
    move-result v7

    .line 170
    if-eqz v7, :cond_d

    .line 172
    goto :goto_b

    .line 173
    :cond_d
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 176
    and-int/lit8 v4, p9, 0x4

    .line 178
    if-eqz v4, :cond_e

    .line 180
    and-int/lit16 v3, v3, -0x381

    .line 182
    :cond_e
    and-int/lit8 v4, p9, 0x8

    .line 184
    if-eqz v4, :cond_f

    .line 186
    and-int/lit16 v3, v3, -0x1c01

    .line 188
    :cond_f
    and-int/lit8 v4, p9, 0x10

    .line 190
    if-eqz v4, :cond_10

    .line 192
    and-int/2addr v3, v15

    .line 193
    :cond_10
    move-object v4, v5

    .line 194
    goto :goto_e

    .line 195
    :cond_11
    :goto_b
    if-eqz v4, :cond_12

    .line 197
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 199
    goto :goto_c

    .line 200
    :cond_12
    move-object v4, v5

    .line 201
    :goto_c
    and-int/lit8 v5, p9, 0x4

    .line 203
    if-eqz v5, :cond_13

    .line 205
    sget-object v5, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 207
    const/4 v7, 0x6

    .line 208
    invoke-virtual {v5, v2, v7}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 211
    move-result-object v5

    .line 212
    invoke-virtual {v5}, Landroidx/compose/material/a6;->j()J

    .line 215
    move-result-wide v9

    .line 216
    and-int/lit16 v3, v3, -0x381

    .line 218
    :cond_13
    move-wide/from16 v17, v9

    .line 220
    and-int/lit8 v5, p9, 0x8

    .line 222
    if-eqz v5, :cond_14

    .line 224
    const/16 v21, 0x0

    .line 226
    const/16 v22, 0x0

    .line 228
    const v19, 0x3e75c28f    # 0.24f

    .line 231
    const/16 v20, 0x0

    .line 233
    const/16 v23, 0xe

    .line 235
    const/16 v24, 0x0

    .line 237
    invoke-static/range {v17 .. v24}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 240
    move-result-wide v9

    .line 241
    and-int/lit16 v3, v3, -0x1c01

    .line 243
    goto :goto_d

    .line 244
    :cond_14
    move-wide v9, v12

    .line 245
    :goto_d
    and-int/lit8 v5, p9, 0x10

    .line 247
    if-eqz v5, :cond_15

    .line 249
    sget-object v5, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 251
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 257
    move-result v5

    .line 258
    and-int/2addr v3, v15

    .line 259
    move v6, v5

    .line 260
    :cond_15
    move-wide v12, v9

    .line 261
    move-wide/from16 v9, v17

    .line 263
    :goto_e
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 266
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 269
    move-result v5

    .line 270
    if-eqz v5, :cond_16

    .line 272
    const/4 v5, -0x1

    .line 273
    const-string v7, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:108)"

    .line 275
    invoke-static {v0, v3, v5, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 278
    :cond_16
    const/4 v0, 0x0

    .line 279
    cmpg-float v5, v1, v0

    .line 281
    if-gez v5, :cond_17

    .line 283
    move v5, v0

    .line 284
    goto :goto_f

    .line 285
    :cond_17
    move v5, v1

    .line 286
    :goto_f
    const/high16 v7, 0x3f800000    # 1.0f

    .line 288
    cmpl-float v15, v5, v7

    .line 290
    if-lez v15, :cond_18

    .line 292
    move v5, v7

    .line 293
    :cond_18
    invoke-static {v4}, Landroidx/compose/material/xg;->j0(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 296
    move-result-object v7

    .line 297
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 300
    move-result-object v15

    .line 301
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 304
    move-result v17

    .line 305
    if-nez v17, :cond_19

    .line 307
    goto :goto_10

    .line 308
    :cond_19
    const/4 v15, 0x0

    .line 309
    :goto_10
    if-eqz v15, :cond_1a

    .line 311
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 314
    move-result v0

    .line 315
    :cond_1a
    const/4 v15, 0x0

    .line 316
    const/16 v17, 0x0

    .line 318
    const/16 v18, 0x6

    .line 320
    const/16 v19, 0x0

    .line 322
    move/from16 p2, v0

    .line 324
    move-object/from16 p1, v7

    .line 326
    move-object/from16 p3, v15

    .line 328
    move/from16 p4, v17

    .line 330
    move/from16 p5, v18

    .line 332
    move-object/from16 p6, v19

    .line 334
    invoke-static/range {p1 .. p6}, Landroidx/compose/foundation/w5;->e(Landroidx/compose/ui/g0;FLkotlin/ranges/ClosedFloatingPointRange;IILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 337
    move-result-object v0

    .line 338
    sget v7, Landroidx/compose/material/xg;->b:F

    .line 340
    sget v15, Landroidx/compose/material/xg;->a:F

    .line 342
    invoke-static {v0, v7, v15}, Landroidx/compose/foundation/layout/u9;->y(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 345
    move-result-object v0

    .line 346
    and-int/lit16 v7, v3, 0x1c00

    .line 348
    xor-int/lit16 v7, v7, 0xc00

    .line 350
    if-le v7, v11, :cond_1b

    .line 352
    invoke-interface {v2, v12, v13}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 355
    move-result v7

    .line 356
    if-nez v7, :cond_1c

    .line 358
    :cond_1b
    and-int/lit16 v7, v3, 0xc00

    .line 360
    if-ne v7, v11, :cond_1d

    .line 362
    :cond_1c
    move/from16 v7, v16

    .line 364
    goto :goto_11

    .line 365
    :cond_1d
    move v7, v14

    .line 366
    :goto_11
    const v11, 0xe000

    .line 369
    and-int/2addr v11, v3

    .line 370
    xor-int/lit16 v11, v11, 0x6000

    .line 372
    const/16 v15, 0x4000

    .line 374
    if-le v11, v15, :cond_1e

    .line 376
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 379
    move-result v11

    .line 380
    if-nez v11, :cond_1f

    .line 382
    :cond_1e
    and-int/lit16 v11, v3, 0x6000

    .line 384
    if-ne v11, v15, :cond_20

    .line 386
    :cond_1f
    move/from16 v11, v16

    .line 388
    goto :goto_12

    .line 389
    :cond_20
    move v11, v14

    .line 390
    :goto_12
    or-int/2addr v7, v11

    .line 391
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 394
    move-result v11

    .line 395
    or-int/2addr v7, v11

    .line 396
    and-int/lit16 v11, v3, 0x380

    .line 398
    xor-int/lit16 v11, v11, 0x180

    .line 400
    const/16 v15, 0x100

    .line 402
    if-le v11, v15, :cond_21

    .line 404
    invoke-interface {v2, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 407
    move-result v11

    .line 408
    if-nez v11, :cond_23

    .line 410
    :cond_21
    and-int/lit16 v3, v3, 0x180

    .line 412
    if-ne v3, v15, :cond_22

    .line 414
    goto :goto_13

    .line 415
    :cond_22
    move/from16 v16, v14

    .line 417
    :cond_23
    :goto_13
    or-int v3, v7, v16

    .line 419
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 422
    move-result-object v7

    .line 423
    if-nez v3, :cond_25

    .line 425
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 427
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 430
    move-result-object v3

    .line 431
    if-ne v7, v3, :cond_24

    .line 433
    goto :goto_14

    .line 434
    :cond_24
    move/from16 v20, v6

    .line 436
    move-wide/from16 v22, v9

    .line 438
    move-wide/from16 v18, v12

    .line 440
    goto :goto_15

    .line 441
    :cond_25
    :goto_14
    new-instance v17, Landroidx/compose/material/mg;

    .line 443
    move/from16 v21, v5

    .line 445
    move/from16 v20, v6

    .line 447
    move-wide/from16 v22, v9

    .line 449
    move-wide/from16 v18, v12

    .line 451
    invoke-direct/range {v17 .. v23}, Landroidx/compose/material/mg;-><init>(JIFJ)V

    .line 454
    move-object/from16 v7, v17

    .line 456
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 459
    :goto_15
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 461
    invoke-static {v0, v7, v2, v14}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 464
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 467
    move-result v0

    .line 468
    if-eqz v0, :cond_26

    .line 470
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 473
    :cond_26
    move-wide/from16 v5, v18

    .line 475
    move/from16 v7, v20

    .line 477
    goto :goto_16

    .line 478
    :cond_27
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 481
    move-object v4, v5

    .line 482
    move v7, v6

    .line 483
    move-wide/from16 v22, v9

    .line 485
    move-wide v5, v12

    .line 486
    :goto_16
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 489
    move-result-object v10

    .line 490
    if-eqz v10, :cond_28

    .line 492
    new-instance v0, Landroidx/compose/material/og;

    .line 494
    move/from16 v9, p9

    .line 496
    move-object v2, v4

    .line 497
    move-wide/from16 v3, v22

    .line 499
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/og;-><init>(FLandroidx/compose/ui/g0;JJIII)V

    .line 502
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 504
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 507
    :cond_28
    return-void
.end method

.method public static final O(FLandroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V
    .locals 24
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2618
        key = -0x32aeb272
        startOffset = 0x24e2
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v7, p7

    .line 3
    const v0, -0x32aeb272

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v15

    .line 12
    and-int/lit8 v1, v7, 0x6

    .line 14
    move/from16 v8, p0

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    const/4 v1, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x2

    .line 27
    :goto_0
    or-int/2addr v1, v7

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, v7

    .line 30
    :goto_1
    and-int/lit8 v2, p8, 0x2

    .line 32
    if-eqz v2, :cond_3

    .line 34
    or-int/lit8 v1, v1, 0x30

    .line 36
    :cond_2
    move-object/from16 v3, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v3, v7, 0x30

    .line 41
    if-nez v3, :cond_2

    .line 43
    move-object/from16 v3, p1

    .line 45
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_4

    .line 51
    const/16 v4, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v4, 0x10

    .line 56
    :goto_2
    or-int/2addr v1, v4

    .line 57
    :goto_3
    and-int/lit16 v4, v7, 0x180

    .line 59
    if-nez v4, :cond_7

    .line 61
    and-int/lit8 v4, p8, 0x4

    .line 63
    if-nez v4, :cond_5

    .line 65
    move-wide/from16 v4, p2

    .line 67
    invoke-interface {v15, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_6

    .line 73
    const/16 v6, 0x100

    .line 75
    goto :goto_4

    .line 76
    :cond_5
    move-wide/from16 v4, p2

    .line 78
    :cond_6
    const/16 v6, 0x80

    .line 80
    :goto_4
    or-int/2addr v1, v6

    .line 81
    goto :goto_5

    .line 82
    :cond_7
    move-wide/from16 v4, p2

    .line 84
    :goto_5
    and-int/lit16 v6, v7, 0xc00

    .line 86
    if-nez v6, :cond_9

    .line 88
    and-int/lit8 v6, p8, 0x8

    .line 90
    move-wide/from16 v9, p4

    .line 92
    if-nez v6, :cond_8

    .line 94
    invoke-interface {v15, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_8

    .line 100
    const/16 v6, 0x800

    .line 102
    goto :goto_6

    .line 103
    :cond_8
    const/16 v6, 0x400

    .line 105
    :goto_6
    or-int/2addr v1, v6

    .line 106
    goto :goto_7

    .line 107
    :cond_9
    move-wide/from16 v9, p4

    .line 109
    :goto_7
    and-int/lit16 v6, v1, 0x493

    .line 111
    const/16 v11, 0x492

    .line 113
    if-eq v6, v11, :cond_a

    .line 115
    const/4 v6, 0x1

    .line 116
    goto :goto_8

    .line 117
    :cond_a
    const/4 v6, 0x0

    .line 118
    :goto_8
    and-int/lit8 v11, v1, 0x1

    .line 120
    invoke-interface {v15, v6, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 123
    move-result v6

    .line 124
    if-eqz v6, :cond_14

    .line 126
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    .line 129
    and-int/lit8 v6, v7, 0x1

    .line 131
    if-eqz v6, :cond_e

    .line 133
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_b

    .line 139
    goto :goto_9

    .line 140
    :cond_b
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 143
    and-int/lit8 v2, p8, 0x4

    .line 145
    if-eqz v2, :cond_c

    .line 147
    and-int/lit16 v1, v1, -0x381

    .line 149
    :cond_c
    and-int/lit8 v2, p8, 0x8

    .line 151
    if-eqz v2, :cond_d

    .line 153
    and-int/lit16 v1, v1, -0x1c01

    .line 155
    :cond_d
    move-wide v12, v9

    .line 156
    move-object v9, v3

    .line 157
    move-wide v10, v4

    .line 158
    goto :goto_c

    .line 159
    :cond_e
    :goto_9
    if-eqz v2, :cond_f

    .line 161
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 163
    goto :goto_a

    .line 164
    :cond_f
    move-object v2, v3

    .line 165
    :goto_a
    and-int/lit8 v3, p8, 0x4

    .line 167
    if-eqz v3, :cond_10

    .line 169
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 171
    const/4 v4, 0x6

    .line 172
    invoke-virtual {v3, v15, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 175
    move-result-object v3

    .line 176
    invoke-virtual {v3}, Landroidx/compose/material/a6;->j()J

    .line 179
    move-result-wide v3

    .line 180
    and-int/lit16 v1, v1, -0x381

    .line 182
    move-wide/from16 v16, v3

    .line 184
    goto :goto_b

    .line 185
    :cond_10
    move-wide/from16 v16, v4

    .line 187
    :goto_b
    and-int/lit8 v3, p8, 0x8

    .line 189
    if-eqz v3, :cond_11

    .line 191
    const/16 v20, 0x0

    .line 193
    const/16 v21, 0x0

    .line 195
    const v18, 0x3e75c28f    # 0.24f

    .line 198
    const/16 v19, 0x0

    .line 200
    const/16 v22, 0xe

    .line 202
    const/16 v23, 0x0

    .line 204
    invoke-static/range {v16 .. v23}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 207
    move-result-wide v3

    .line 208
    and-int/lit16 v1, v1, -0x1c01

    .line 210
    move-object v9, v2

    .line 211
    move-wide v12, v3

    .line 212
    move-wide/from16 v10, v16

    .line 214
    goto :goto_c

    .line 215
    :cond_11
    move-wide v12, v9

    .line 216
    move-wide/from16 v10, v16

    .line 218
    move-object v9, v2

    .line 219
    :goto_c
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    .line 222
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_12

    .line 228
    const/4 v2, -0x1

    .line 229
    const-string v3, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:225)"

    .line 231
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 234
    :cond_12
    sget-object v0, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 236
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 242
    move-result v14

    .line 243
    and-int/lit16 v0, v1, 0x1ffe

    .line 245
    const/16 v17, 0x0

    .line 247
    move/from16 v16, v0

    .line 249
    invoke-static/range {v8 .. v17}, Landroidx/compose/material/xg;->N(FLandroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V

    .line 252
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_13

    .line 258
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 261
    :cond_13
    move-object v2, v9

    .line 262
    move-wide v3, v10

    .line 263
    move-wide v5, v12

    .line 264
    goto :goto_d

    .line 265
    :cond_14
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 268
    move-object v2, v3

    .line 269
    move-wide v3, v4

    .line 270
    move-wide v5, v9

    .line 271
    :goto_d
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 274
    move-result-object v9

    .line 275
    if-eqz v9, :cond_15

    .line 277
    new-instance v0, Landroidx/compose/material/cg;

    .line 279
    move/from16 v1, p0

    .line 281
    move/from16 v8, p8

    .line 283
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material/cg;-><init>(FLandroidx/compose/ui/g0;JJII)V

    .line 286
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 288
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 291
    :cond_15
    return-void
.end method

.method private static final P(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x708

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/t1;->h(I)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Landroidx/compose/material/xg;->m:Landroidx/compose/animation/core/e0;

    .line 18
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/q1;->c(Landroidx/compose/animation/core/l0;)V

    .line 21
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 26
    move-result-object v0

    .line 27
    const/16 v1, 0x2ee

    .line 29
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final Q(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final R(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x708

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/t1;->h(I)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x14d

    .line 13
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Landroidx/compose/material/xg;->n:Landroidx/compose/animation/core/e0;

    .line 19
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/q1;->c(Landroidx/compose/animation/core/l0;)V

    .line 22
    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 27
    move-result-object v0

    .line 28
    const/16 v1, 0x49f

    .line 30
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p0
.end method

.method private static final S(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final T(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x708

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/t1;->h(I)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x3e8

    .line 13
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Landroidx/compose/material/xg;->o:Landroidx/compose/animation/core/e0;

    .line 19
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/q1;->c(Landroidx/compose/animation/core/l0;)V

    .line 22
    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 27
    move-result-object v0

    .line 28
    const/16 v1, 0x61f

    .line 30
    invoke-virtual {p0, v0, v1}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p0
.end method

.method private static final U(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final V(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x708

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/t1;->h(I)V

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v1

    .line 11
    const/16 v2, 0x4f3

    .line 13
    invoke-virtual {p0, v1, v2}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Landroidx/compose/material/xg;->p:Landroidx/compose/animation/core/e0;

    .line 19
    invoke-virtual {v1, v2}, Landroidx/compose/animation/core/q1;->c(Landroidx/compose/animation/core/l0;)V

    .line 22
    const/high16 v1, 0x3f800000    # 1.0f

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p0, v1, v0}, Landroidx/compose/animation/core/s1$b;->j(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;

    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p0
.end method

.method private static final W(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final X(JIJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    invoke-interface/range {p9 .. p9}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v6

    .line 16
    const/4 v2, 0x0

    .line 17
    const/high16 v3, 0x3f800000    # 1.0f

    .line 19
    move-wide v4, p0

    .line 20
    move v7, p2

    .line 21
    move-object/from16 v1, p9

    .line 23
    invoke-static/range {v1 .. v7}, Landroidx/compose/material/xg;->h0(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V

    .line 26
    invoke-static {p5}, Landroidx/compose/material/xg;->Q(Landroidx/compose/runtime/d9;)F

    .line 29
    move-result p0

    .line 30
    invoke-static {p6}, Landroidx/compose/material/xg;->S(Landroidx/compose/runtime/d9;)F

    .line 33
    move-result p1

    .line 34
    sub-float/2addr p0, p1

    .line 35
    const/4 p1, 0x0

    .line 36
    cmpl-float p0, p0, p1

    .line 38
    if-lez p0, :cond_0

    .line 40
    invoke-interface {p5}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Ljava/lang/Number;

    .line 46
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 49
    move-result v2

    .line 50
    invoke-interface {p6}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Ljava/lang/Number;

    .line 56
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 59
    move-result v3

    .line 60
    move v7, p2

    .line 61
    move-wide v4, p3

    .line 62
    move-object/from16 v1, p9

    .line 64
    invoke-static/range {v1 .. v7}, Landroidx/compose/material/xg;->h0(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V

    .line 67
    :cond_0
    invoke-static {p7}, Landroidx/compose/material/xg;->U(Landroidx/compose/runtime/d9;)F

    .line 70
    move-result p0

    .line 71
    invoke-static/range {p8 .. p8}, Landroidx/compose/material/xg;->W(Landroidx/compose/runtime/d9;)F

    .line 74
    move-result p5

    .line 75
    sub-float/2addr p0, p5

    .line 76
    cmpl-float p0, p0, p1

    .line 78
    if-lez p0, :cond_1

    .line 80
    invoke-interface {p7}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Ljava/lang/Number;

    .line 86
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 89
    move-result v2

    .line 90
    invoke-interface/range {p8 .. p8}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 93
    move-result-object p0

    .line 94
    check-cast p0, Ljava/lang/Number;

    .line 96
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 99
    move-result v3

    .line 100
    move v7, p2

    .line 101
    move-wide v4, p3

    .line 102
    move-object/from16 v1, p9

    .line 104
    invoke-static/range {v1 .. v7}, Landroidx/compose/material/xg;->h0(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V

    .line 107
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    return-object p0
.end method

.method private static final Y(Landroidx/compose/ui/g0;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    move v6, p5

    .line 11
    move/from16 v9, p7

    .line 13
    move-object/from16 v7, p8

    .line 15
    invoke-static/range {v1 .. v9}, Landroidx/compose/material/xg;->L(Landroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method private static final Z(Landroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-wide v3, p3

    .line 10
    move v7, p6

    .line 11
    move-object v5, p7

    .line 12
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/xg;->M(Landroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static synthetic a(FLandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/xg;->k0(FLandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final a0(JIFJLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    invoke-interface {p6}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v6

    .line 16
    const/4 v2, 0x0

    .line 17
    const/high16 v3, 0x3f800000    # 1.0f

    .line 19
    move-wide v4, p0

    .line 20
    move v7, p2

    .line 21
    move-object v1, p6

    .line 22
    invoke-static/range {v1 .. v7}, Landroidx/compose/material/xg;->h0(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V

    .line 25
    move-object p0, v1

    .line 26
    move p6, v7

    .line 27
    const/4 p1, 0x0

    .line 28
    move p2, p3

    .line 29
    move-wide p3, p4

    .line 30
    move p5, v6

    .line 31
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/xg;->h0(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V

    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object p0
.end method

.method public static synthetic b(FLandroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/xg;->c0(FLandroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b0(FLandroidx/compose/ui/g0;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-wide v3, p2

    .line 10
    move-wide v5, p4

    .line 11
    move/from16 v7, p6

    .line 13
    move/from16 v10, p8

    .line 15
    move-object/from16 v8, p9

    .line 17
    invoke-static/range {v1 .. v10}, Landroidx/compose/material/xg;->N(FLandroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method public static synthetic c(FLandroidx/compose/ui/g0;JFJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material/xg;->A(FLandroidx/compose/ui/g0;JFJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c0(FLandroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v3, p2

    .line 10
    move-wide v5, p4

    .line 11
    move/from16 v9, p7

    .line 13
    move-object/from16 v7, p8

    .line 15
    invoke-static/range {v1 .. v9}, Landroidx/compose/material/xg;->O(FLandroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method public static synthetic d(FLandroidx/compose/ui/g0;JFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/xg;->J(FLandroidx/compose/ui/g0;JFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d0(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V
    .locals 25

    .prologue
    .line 1
    invoke-virtual/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/n;->g()F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    int-to-float v1, v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 11
    move-result-wide v2

    .line 12
    const/16 v4, 0x20

    .line 14
    shr-long/2addr v2, v4

    .line 15
    long-to-int v2, v2

    .line 16
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    move-result v2

    .line 20
    mul-float/2addr v1, v0

    .line 21
    sub-float/2addr v2, v1

    .line 22
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 25
    move-result v1

    .line 26
    int-to-long v5, v1

    .line 27
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 30
    move-result v0

    .line 31
    int-to-long v0, v0

    .line 32
    shl-long/2addr v5, v4

    .line 33
    const-wide v7, 0xffffffffL

    .line 38
    and-long/2addr v0, v7

    .line 39
    or-long v15, v5, v0

    .line 41
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 44
    move-result v0

    .line 45
    int-to-long v0, v0

    .line 46
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    move-result v2

    .line 50
    int-to-long v2, v2

    .line 51
    shl-long/2addr v0, v4

    .line 52
    and-long/2addr v2, v7

    .line 53
    or-long v17, v0, v2

    .line 55
    const/16 v23, 0x340

    .line 57
    const/16 v24, 0x0

    .line 59
    const/4 v14, 0x0

    .line 60
    const/16 v19, 0x0

    .line 62
    const/16 v21, 0x0

    .line 64
    const/16 v22, 0x0

    .line 66
    move-object/from16 v9, p0

    .line 68
    move/from16 v12, p1

    .line 70
    move/from16 v13, p2

    .line 72
    move-wide/from16 v10, p3

    .line 74
    move-object/from16 v20, p5

    .line 76
    invoke-static/range {v9 .. v24}, Landroidx/compose/ui/graphics/drawscope/f;->K2(Landroidx/compose/ui/graphics/drawscope/f;JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 79
    return-void
.end method

.method public static synthetic e(Landroidx/compose/ui/g0;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/xg;->Y(Landroidx/compose/ui/g0;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e0(Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/graphics/drawscope/n;)V
    .locals 6

    .prologue
    .line 1
    const/4 v1, 0x0

    .line 2
    const/high16 v2, 0x43b40000    # 360.0f

    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move-object v5, p3

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/xg;->d0(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 10
    return-void
.end method

.method public static synthetic f(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/xg;->T(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f0(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/xg;->d0(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 4
    return-void
.end method

.method public static g(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final g0(Landroidx/compose/ui/graphics/drawscope/f;FFFJLandroidx/compose/ui/graphics/drawscope/n;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p6}, Landroidx/compose/ui/graphics/drawscope/n;->c()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 13
    move-result v1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    const/4 p2, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget v0, Landroidx/compose/material/xg;->c:F

    .line 20
    const/4 v1, 0x2

    .line 21
    int-to-float v1, v1

    .line 22
    div-float/2addr v0, v1

    .line 23
    div-float/2addr p2, v0

    .line 24
    const v0, 0x42652ee1

    .line 27
    mul-float/2addr p2, v0

    .line 28
    const/high16 v0, 0x40000000    # 2.0f

    .line 30
    div-float/2addr p2, v0

    .line 31
    :goto_0
    add-float v1, p1, p2

    .line 33
    const p1, 0x3dcccccd    # 0.1f

    .line 36
    invoke-static {p3, p1}, Ljava/lang/Math;->max(FF)F

    .line 39
    move-result v2

    .line 40
    move-object v0, p0

    .line 41
    move-wide v3, p4

    .line 42
    move-object v5, p6

    .line 43
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/xg;->d0(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 46
    return-void
.end method

.method public static synthetic h(FLandroidx/compose/ui/g0;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/xg;->b0(FLandroidx/compose/ui/g0;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h0(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V
    .locals 26

    .prologue
    .line 1
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    move-result v0

    .line 13
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 16
    move-result-wide v3

    .line 17
    const-wide v5, 0xffffffffL

    .line 22
    and-long/2addr v3, v5

    .line 23
    long-to-int v1, v3

    .line 24
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    move-result v1

    .line 28
    const/4 v3, 0x2

    .line 29
    int-to-float v3, v3

    .line 30
    div-float v4, v1, v3

    .line 32
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 35
    move-result-object v7

    .line 36
    sget-object v8, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 38
    if-ne v7, v8, :cond_0

    .line 40
    const/4 v7, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v7, 0x0

    .line 43
    :goto_0
    const/high16 v8, 0x3f800000    # 1.0f

    .line 45
    if-eqz v7, :cond_1

    .line 47
    move/from16 v9, p1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sub-float v9, v8, p2

    .line 52
    :goto_1
    mul-float/2addr v9, v0

    .line 53
    if-eqz v7, :cond_2

    .line 55
    move/from16 v8, p2

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    sub-float v8, v8, p1

    .line 60
    :goto_2
    mul-float/2addr v8, v0

    .line 61
    sget-object v7, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 63
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 69
    move-result v7

    .line 70
    move/from16 v10, p6

    .line 72
    if-ne v10, v7, :cond_3

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    cmpl-float v1, v1, v0

    .line 77
    if-lez v1, :cond_4

    .line 79
    :goto_3
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 82
    move-result v0

    .line 83
    int-to-long v0, v0

    .line 84
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 87
    move-result v3

    .line 88
    int-to-long v9, v3

    .line 89
    shl-long/2addr v0, v2

    .line 90
    and-long/2addr v9, v5

    .line 91
    or-long v14, v0, v9

    .line 93
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 96
    move-result v0

    .line 97
    int-to-long v0, v0

    .line 98
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    move-result v3

    .line 102
    int-to-long v3, v3

    .line 103
    shl-long/2addr v0, v2

    .line 104
    and-long v2, v3, v5

    .line 106
    or-long v16, v0, v2

    .line 108
    const/16 v24, 0x1f0

    .line 110
    const/16 v25, 0x0

    .line 112
    const/16 v19, 0x0

    .line 114
    const/16 v20, 0x0

    .line 116
    const/16 v21, 0x0

    .line 118
    const/16 v22, 0x0

    .line 120
    const/16 v23, 0x0

    .line 122
    move-object/from16 v11, p0

    .line 124
    move-wide/from16 v12, p3

    .line 126
    move/from16 v18, p5

    .line 128
    invoke-static/range {v11 .. v25}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 131
    return-void

    .line 132
    :cond_4
    div-float v1, p5, v3

    .line 134
    sub-float/2addr v0, v1

    .line 135
    invoke-static {v1, v0}, Lkotlin/ranges/RangesKt;->e(FF)Lkotlin/ranges/ClosedFloatingPointRange;

    .line 138
    move-result-object v0

    .line 139
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 142
    move-result-object v1

    .line 143
    invoke-static {v1, v0}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 146
    move-result-object v1

    .line 147
    check-cast v1, Ljava/lang/Number;

    .line 149
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 152
    move-result v1

    .line 153
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 156
    move-result-object v3

    .line 157
    invoke-static {v3, v0}, Lkotlin/ranges/RangesKt;->N(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;

    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Ljava/lang/Number;

    .line 163
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 166
    move-result v0

    .line 167
    sub-float v3, p2, p1

    .line 169
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 172
    move-result v3

    .line 173
    const/4 v7, 0x0

    .line 174
    cmpl-float v3, v3, v7

    .line 176
    if-lez v3, :cond_5

    .line 178
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 181
    move-result v1

    .line 182
    int-to-long v7, v1

    .line 183
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 186
    move-result v1

    .line 187
    int-to-long v11, v1

    .line 188
    shl-long/2addr v7, v2

    .line 189
    and-long/2addr v11, v5

    .line 190
    or-long v13, v7, v11

    .line 192
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 195
    move-result v0

    .line 196
    int-to-long v0, v0

    .line 197
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 200
    move-result v3

    .line 201
    int-to-long v3, v3

    .line 202
    shl-long/2addr v0, v2

    .line 203
    and-long v2, v3, v5

    .line 205
    or-long v15, v0, v2

    .line 207
    const/16 v23, 0x1e0

    .line 209
    const/16 v24, 0x0

    .line 211
    const/16 v19, 0x0

    .line 213
    const/16 v20, 0x0

    .line 215
    const/16 v21, 0x0

    .line 217
    const/16 v22, 0x0

    .line 219
    move-wide/from16 v11, p3

    .line 221
    move/from16 v17, p5

    .line 223
    move/from16 v18, v10

    .line 225
    move-object/from16 v10, p0

    .line 227
    invoke-static/range {v10 .. v24}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 230
    :cond_5
    return-void
.end method

.method public static synthetic i(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/xg;->D(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final i0(Landroidx/compose/ui/graphics/drawscope/f;JFI)V
    .locals 7

    .prologue
    .line 1
    const/4 v1, 0x0

    .line 2
    const/high16 v2, 0x3f800000    # 1.0f

    .line 4
    move-object v0, p0

    .line 5
    move-wide v3, p1

    .line 6
    move v5, p3

    .line 7
    move v6, p4

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/xg;->h0(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V

    .line 11
    return-void
.end method

.method public static synthetic j(JLandroidx/compose/ui/graphics/drawscope/n;FJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/xg;->H(JLandroidx/compose/ui/graphics/drawscope/n;FJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final j0(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;
    .locals 4
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    int-to-float v0, v0

    .line 4
    new-instance v1, Landroidx/compose/material/sg;

    .line 6
    invoke-direct {v1, v0}, Landroidx/compose/material/sg;-><init>(F)V

    .line 9
    invoke-static {p0, v1}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p0

    .line 13
    new-instance v1, Landroidx/compose/material/tg;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-static {p0, v2, v1}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 22
    move-result-object p0

    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-static {p0, v1, v0, v2, v3}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/ui/g0;JFJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/xg;->I(Landroidx/compose/ui/g0;JFJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final k0(FLandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 8

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 4
    move-result p0

    .line 5
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

    .line 8
    move-result-wide v0

    .line 9
    mul-int/lit8 p3, p0, 0x2

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v0, v1, v2, p3}, Landroidx/compose/ui/unit/d;->q(JII)J

    .line 15
    move-result-wide v0

    .line 16
    invoke-interface {p2, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 23
    move-result v0

    .line 24
    sub-int v3, v0, p3

    .line 26
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 29
    move-result v2

    .line 30
    new-instance v5, Landroidx/compose/material/wg;

    .line 32
    invoke-direct {v5, p2, p0}, Landroidx/compose/material/wg;-><init>(Landroidx/compose/ui/layout/t2;I)V

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v6, 0x4

    .line 38
    move-object v1, p1

    .line 39
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/xg;->V(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final l0(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    neg-int v3, p1

    .line 2
    const/4 v5, 0x4

    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p2

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/xg;->F(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final m0(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic n(JIJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/xg;->X(JIJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/xg;->Z(Landroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/xg;->P(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/xg;->l0(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic r(JIFJLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/xg;->a0(JIFJLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic s(Landroidx/compose/ui/g0;JFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/xg;->K(Landroidx/compose/ui/g0;JFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic t(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/xg;->R(Landroidx/compose/animation/core/s1$b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u(FJLandroidx/compose/ui/graphics/drawscope/n;JLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/xg;->z(FJLandroidx/compose/ui/graphics/drawscope/n;JLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final v(FLandroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V
    .locals 26
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x36c2
        key = 0x681b4850
        startOffset = 0x3343
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move/from16 v9, p9

    .line 5
    const v0, 0x681b4850

    .line 8
    move-object/from16 v2, p8

    .line 10
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v2

    .line 14
    and-int/lit8 v3, v9, 0x6

    .line 16
    if-nez v3, :cond_1

    .line 18
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const/4 v3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x2

    .line 27
    :goto_0
    or-int/2addr v3, v9

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v3, v9

    .line 30
    :goto_1
    and-int/lit8 v4, p10, 0x2

    .line 32
    if-eqz v4, :cond_3

    .line 34
    or-int/lit8 v3, v3, 0x30

    .line 36
    :cond_2
    move-object/from16 v5, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v5, v9, 0x30

    .line 41
    if-nez v5, :cond_2

    .line 43
    move-object/from16 v5, p1

    .line 45
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_4

    .line 51
    const/16 v6, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v6, 0x10

    .line 56
    :goto_2
    or-int/2addr v3, v6

    .line 57
    :goto_3
    and-int/lit16 v6, v9, 0x180

    .line 59
    if-nez v6, :cond_6

    .line 61
    and-int/lit8 v6, p10, 0x4

    .line 63
    move-wide/from16 v10, p2

    .line 65
    if-nez v6, :cond_5

    .line 67
    invoke-interface {v2, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_5

    .line 73
    const/16 v6, 0x100

    .line 75
    goto :goto_4

    .line 76
    :cond_5
    const/16 v6, 0x80

    .line 78
    :goto_4
    or-int/2addr v3, v6

    .line 79
    goto :goto_5

    .line 80
    :cond_6
    move-wide/from16 v10, p2

    .line 82
    :goto_5
    and-int/lit8 v6, p10, 0x8

    .line 84
    if-eqz v6, :cond_8

    .line 86
    or-int/lit16 v3, v3, 0xc00

    .line 88
    :cond_7
    move/from16 v8, p4

    .line 90
    goto :goto_7

    .line 91
    :cond_8
    and-int/lit16 v8, v9, 0xc00

    .line 93
    if-nez v8, :cond_7

    .line 95
    move/from16 v8, p4

    .line 97
    invoke-interface {v2, v8}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 100
    move-result v12

    .line 101
    if-eqz v12, :cond_9

    .line 103
    const/16 v12, 0x800

    .line 105
    goto :goto_6

    .line 106
    :cond_9
    const/16 v12, 0x400

    .line 108
    :goto_6
    or-int/2addr v3, v12

    .line 109
    :goto_7
    and-int/lit8 v12, p10, 0x10

    .line 111
    if-eqz v12, :cond_b

    .line 113
    or-int/lit16 v3, v3, 0x6000

    .line 115
    :cond_a
    move-wide/from16 v14, p5

    .line 117
    goto :goto_9

    .line 118
    :cond_b
    and-int/lit16 v14, v9, 0x6000

    .line 120
    if-nez v14, :cond_a

    .line 122
    move-wide/from16 v14, p5

    .line 124
    invoke-interface {v2, v14, v15}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 127
    move-result v16

    .line 128
    if-eqz v16, :cond_c

    .line 130
    const/16 v16, 0x4000

    .line 132
    goto :goto_8

    .line 133
    :cond_c
    const/16 v16, 0x2000

    .line 135
    :goto_8
    or-int v3, v3, v16

    .line 137
    :goto_9
    const/high16 v16, 0x30000

    .line 139
    and-int v16, v9, v16

    .line 141
    if-nez v16, :cond_e

    .line 143
    and-int/lit8 v16, p10, 0x20

    .line 145
    move/from16 v7, p7

    .line 147
    if-nez v16, :cond_d

    .line 149
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 152
    move-result v16

    .line 153
    if-eqz v16, :cond_d

    .line 155
    const/high16 v16, 0x20000

    .line 157
    goto :goto_a

    .line 158
    :cond_d
    const/high16 v16, 0x10000

    .line 160
    :goto_a
    or-int v3, v3, v16

    .line 162
    goto :goto_b

    .line 163
    :cond_e
    move/from16 v7, p7

    .line 165
    :goto_b
    const v16, 0x12493

    .line 168
    and-int v13, v3, v16

    .line 170
    const/16 v16, 0x1

    .line 172
    const v0, 0x12492

    .line 175
    const/4 v1, 0x0

    .line 176
    if-eq v13, v0, :cond_f

    .line 178
    move/from16 v0, v16

    .line 180
    goto :goto_c

    .line 181
    :cond_f
    move v0, v1

    .line 182
    :goto_c
    and-int/lit8 v13, v3, 0x1

    .line 184
    invoke-interface {v2, v0, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_24

    .line 190
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 193
    and-int/lit8 v0, v9, 0x1

    .line 195
    const v13, -0x70001

    .line 198
    if-eqz v0, :cond_13

    .line 200
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_10

    .line 206
    goto :goto_d

    .line 207
    :cond_10
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 210
    and-int/lit8 v0, p10, 0x4

    .line 212
    if-eqz v0, :cond_11

    .line 214
    and-int/lit16 v3, v3, -0x381

    .line 216
    :cond_11
    and-int/lit8 v0, p10, 0x20

    .line 218
    if-eqz v0, :cond_12

    .line 220
    and-int/2addr v3, v13

    .line 221
    :cond_12
    move/from16 v21, v7

    .line 223
    goto :goto_e

    .line 224
    :cond_13
    :goto_d
    if-eqz v4, :cond_14

    .line 226
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 228
    move-object v5, v0

    .line 229
    :cond_14
    and-int/lit8 v0, p10, 0x4

    .line 231
    if-eqz v0, :cond_15

    .line 233
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 235
    const/4 v4, 0x6

    .line 236
    invoke-virtual {v0, v2, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v0}, Landroidx/compose/material/a6;->j()J

    .line 243
    move-result-wide v10

    .line 244
    and-int/lit16 v3, v3, -0x381

    .line 246
    :cond_15
    if-eqz v6, :cond_16

    .line 248
    sget-object v0, Landroidx/compose/material/bg;->a:Landroidx/compose/material/bg;

    .line 250
    invoke-virtual {v0}, Landroidx/compose/material/bg;->b()F

    .line 253
    move-result v0

    .line 254
    move v8, v0

    .line 255
    :cond_16
    if-eqz v12, :cond_17

    .line 257
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 259
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 265
    move-result-wide v14

    .line 266
    :cond_17
    and-int/lit8 v0, p10, 0x20

    .line 268
    if-eqz v0, :cond_12

    .line 270
    sget-object v0, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 272
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 278
    move-result v0

    .line 279
    and-int/2addr v3, v13

    .line 280
    move/from16 v21, v0

    .line 282
    :goto_e
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 285
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_18

    .line 291
    const/4 v0, -0x1

    .line 292
    const-string v4, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:313)"

    .line 294
    const v6, 0x681b4850

    .line 297
    invoke-static {v6, v3, v0, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 300
    :cond_18
    const/4 v0, 0x0

    .line 301
    cmpg-float v4, p0, v0

    .line 303
    if-gez v4, :cond_19

    .line 305
    move v4, v0

    .line 306
    goto :goto_f

    .line 307
    :cond_19
    move/from16 v4, p0

    .line 309
    :goto_f
    const/high16 v6, 0x3f800000    # 1.0f

    .line 311
    cmpl-float v7, v4, v6

    .line 313
    if-lez v7, :cond_1a

    .line 315
    move v4, v6

    .line 316
    :cond_1a
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 319
    move-result-object v6

    .line 320
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 323
    move-result-object v6

    .line 324
    check-cast v6, Landroidx/compose/ui/unit/e;

    .line 326
    new-instance v18, Landroidx/compose/ui/graphics/drawscope/n;

    .line 328
    invoke-interface {v6, v8}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 331
    move-result v19

    .line 332
    const/16 v22, 0x0

    .line 334
    const/16 v23, 0x0

    .line 336
    const/16 v20, 0x0

    .line 338
    const/16 v24, 0x1a

    .line 340
    const/16 v25, 0x0

    .line 342
    invoke-direct/range {v18 .. v25}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 345
    move-object/from16 v6, v18

    .line 347
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 350
    move-result-object v7

    .line 351
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 354
    move-result v12

    .line 355
    if-nez v12, :cond_1b

    .line 357
    goto :goto_10

    .line 358
    :cond_1b
    const/4 v7, 0x0

    .line 359
    :goto_10
    if-eqz v7, :cond_1c

    .line 361
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    .line 364
    move-result v0

    .line 365
    :cond_1c
    const/4 v7, 0x0

    .line 366
    const/4 v12, 0x0

    .line 367
    const/4 v13, 0x6

    .line 368
    const/16 v17, 0x0

    .line 370
    move/from16 p2, v0

    .line 372
    move-object/from16 p1, v5

    .line 374
    move-object/from16 p3, v7

    .line 376
    move/from16 p4, v12

    .line 378
    move/from16 p5, v13

    .line 380
    move-object/from16 p6, v17

    .line 382
    invoke-static/range {p1 .. p6}, Landroidx/compose/foundation/w5;->e(Landroidx/compose/ui/g0;FLkotlin/ranges/ClosedFloatingPointRange;IILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 385
    move-result-object v0

    .line 386
    sget v7, Landroidx/compose/material/xg;->c:F

    .line 388
    invoke-static {v0, v7}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 391
    move-result-object v0

    .line 392
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 395
    move-result v7

    .line 396
    const v12, 0xe000

    .line 399
    and-int/2addr v12, v3

    .line 400
    const/16 v13, 0x4000

    .line 402
    if-ne v12, v13, :cond_1d

    .line 404
    move/from16 v12, v16

    .line 406
    goto :goto_11

    .line 407
    :cond_1d
    move v12, v1

    .line 408
    :goto_11
    or-int/2addr v7, v12

    .line 409
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 412
    move-result v12

    .line 413
    or-int/2addr v7, v12

    .line 414
    and-int/lit16 v12, v3, 0x380

    .line 416
    xor-int/lit16 v12, v12, 0x180

    .line 418
    const/16 v13, 0x100

    .line 420
    if-le v12, v13, :cond_1e

    .line 422
    invoke-interface {v2, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 425
    move-result v12

    .line 426
    if-nez v12, :cond_20

    .line 428
    :cond_1e
    and-int/lit16 v3, v3, 0x180

    .line 430
    if-ne v3, v13, :cond_1f

    .line 432
    goto :goto_12

    .line 433
    :cond_1f
    move/from16 v16, v1

    .line 435
    :cond_20
    :goto_12
    or-int v3, v7, v16

    .line 437
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 440
    move-result-object v7

    .line 441
    if-nez v3, :cond_21

    .line 443
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 445
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 448
    move-result-object v3

    .line 449
    if-ne v7, v3, :cond_22

    .line 451
    :cond_21
    new-instance v3, Landroidx/compose/material/ug;

    .line 453
    move-object/from16 p1, v3

    .line 455
    move/from16 p2, v4

    .line 457
    move-object/from16 p5, v6

    .line 459
    move-wide/from16 p6, v10

    .line 461
    move-wide/from16 p3, v14

    .line 463
    invoke-direct/range {p1 .. p7}, Landroidx/compose/material/ug;-><init>(FJLandroidx/compose/ui/graphics/drawscope/n;J)V

    .line 466
    move-object/from16 v7, p1

    .line 468
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 471
    :cond_22
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 473
    invoke-static {v0, v7, v2, v1}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 476
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 479
    move-result v0

    .line 480
    if-eqz v0, :cond_23

    .line 482
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 485
    :cond_23
    :goto_13
    move-wide v3, v10

    .line 486
    move-wide v6, v14

    .line 487
    goto :goto_14

    .line 488
    :cond_24
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 491
    move/from16 v21, v7

    .line 493
    goto :goto_13

    .line 494
    :goto_14
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 497
    move-result-object v11

    .line 498
    if-eqz v11, :cond_25

    .line 500
    new-instance v0, Landroidx/compose/material/vg;

    .line 502
    move/from16 v1, p0

    .line 504
    move/from16 v10, p10

    .line 506
    move-object v2, v5

    .line 507
    move v5, v8

    .line 508
    move/from16 v8, v21

    .line 510
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material/vg;-><init>(FLandroidx/compose/ui/g0;JFJIII)V

    .line 513
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 515
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 518
    :cond_25
    return-void
.end method

.method public static final w(Landroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V
    .locals 33
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x458c
        key = -0x42b466e0
        startOffset = 0x3a49
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, -0x42b466e0

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v15

    .line 12
    and-int/lit8 v1, p9, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    or-int/lit8 v3, v8, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v8, 0x6

    .line 24
    if-nez v3, :cond_2

    .line 26
    move-object/from16 v3, p0

    .line 28
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v4, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v8

    .line 42
    :goto_1
    and-int/lit8 v5, v8, 0x30

    .line 44
    if-nez v5, :cond_4

    .line 46
    and-int/lit8 v5, p9, 0x2

    .line 48
    move-wide/from16 v9, p1

    .line 50
    if-nez v5, :cond_3

    .line 52
    invoke-interface {v15, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_3

    .line 58
    const/16 v5, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/16 v5, 0x10

    .line 63
    :goto_2
    or-int/2addr v4, v5

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    move-wide/from16 v9, p1

    .line 67
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 69
    if-eqz v5, :cond_6

    .line 71
    or-int/lit16 v4, v4, 0x180

    .line 73
    :cond_5
    move/from16 v11, p3

    .line 75
    goto :goto_5

    .line 76
    :cond_6
    and-int/lit16 v11, v8, 0x180

    .line 78
    if-nez v11, :cond_5

    .line 80
    move/from16 v11, p3

    .line 82
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 85
    move-result v12

    .line 86
    if-eqz v12, :cond_7

    .line 88
    const/16 v12, 0x100

    .line 90
    goto :goto_4

    .line 91
    :cond_7
    const/16 v12, 0x80

    .line 93
    :goto_4
    or-int/2addr v4, v12

    .line 94
    :goto_5
    and-int/lit8 v12, p9, 0x8

    .line 96
    if-eqz v12, :cond_9

    .line 98
    or-int/lit16 v4, v4, 0xc00

    .line 100
    :cond_8
    move-wide/from16 v13, p4

    .line 102
    goto :goto_7

    .line 103
    :cond_9
    and-int/lit16 v14, v8, 0xc00

    .line 105
    if-nez v14, :cond_8

    .line 107
    move-wide/from16 v13, p4

    .line 109
    invoke-interface {v15, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 112
    move-result v16

    .line 113
    if-eqz v16, :cond_a

    .line 115
    const/16 v16, 0x800

    .line 117
    goto :goto_6

    .line 118
    :cond_a
    const/16 v16, 0x400

    .line 120
    :goto_6
    or-int v4, v4, v16

    .line 122
    :goto_7
    and-int/lit16 v6, v8, 0x6000

    .line 124
    if-nez v6, :cond_d

    .line 126
    and-int/lit8 v6, p9, 0x10

    .line 128
    if-nez v6, :cond_b

    .line 130
    move/from16 v6, p6

    .line 132
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 135
    move-result v16

    .line 136
    if-eqz v16, :cond_c

    .line 138
    const/16 v16, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_b
    move/from16 v6, p6

    .line 143
    :cond_c
    const/16 v16, 0x2000

    .line 145
    :goto_8
    or-int v4, v4, v16

    .line 147
    goto :goto_9

    .line 148
    :cond_d
    move/from16 v6, p6

    .line 150
    :goto_9
    and-int/lit16 v7, v4, 0x2493

    .line 152
    const/4 v14, 0x1

    .line 153
    const/16 v13, 0x2492

    .line 155
    const/4 v2, 0x0

    .line 156
    if-eq v7, v13, :cond_e

    .line 158
    move v7, v14

    .line 159
    goto :goto_a

    .line 160
    :cond_e
    move v7, v2

    .line 161
    :goto_a
    and-int/lit8 v13, v4, 0x1

    .line 163
    invoke-interface {v15, v7, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 166
    move-result v7

    .line 167
    if-eqz v7, :cond_23

    .line 169
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    .line 172
    and-int/lit8 v7, v8, 0x1

    .line 174
    const v13, -0xe001

    .line 177
    if-eqz v7, :cond_12

    .line 179
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    .line 182
    move-result v7

    .line 183
    if-eqz v7, :cond_f

    .line 185
    goto :goto_c

    .line 186
    :cond_f
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 189
    and-int/lit8 v1, p9, 0x2

    .line 191
    if-eqz v1, :cond_10

    .line 193
    and-int/lit8 v4, v4, -0x71

    .line 195
    :cond_10
    and-int/lit8 v1, p9, 0x10

    .line 197
    if-eqz v1, :cond_11

    .line 199
    and-int/2addr v4, v13

    .line 200
    :cond_11
    move-wide/from16 v20, p4

    .line 202
    move-object v1, v3

    .line 203
    move/from16 v25, v6

    .line 205
    move v5, v11

    .line 206
    :goto_b
    move v6, v4

    .line 207
    move-wide v3, v9

    .line 208
    goto :goto_f

    .line 209
    :cond_12
    :goto_c
    if-eqz v1, :cond_13

    .line 211
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 213
    goto :goto_d

    .line 214
    :cond_13
    move-object v1, v3

    .line 215
    :goto_d
    and-int/lit8 v3, p9, 0x2

    .line 217
    if-eqz v3, :cond_14

    .line 219
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 221
    const/4 v7, 0x6

    .line 222
    invoke-virtual {v3, v15, v7}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v3}, Landroidx/compose/material/a6;->j()J

    .line 229
    move-result-wide v9

    .line 230
    and-int/lit8 v4, v4, -0x71

    .line 232
    :cond_14
    if-eqz v5, :cond_15

    .line 234
    sget-object v3, Landroidx/compose/material/bg;->a:Landroidx/compose/material/bg;

    .line 236
    invoke-virtual {v3}, Landroidx/compose/material/bg;->b()F

    .line 239
    move-result v3

    .line 240
    move v11, v3

    .line 241
    :cond_15
    if-eqz v12, :cond_16

    .line 243
    sget-object v3, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 245
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 251
    move-result-wide v16

    .line 252
    goto :goto_e

    .line 253
    :cond_16
    move-wide/from16 v16, p4

    .line 255
    :goto_e
    and-int/lit8 v3, p9, 0x10

    .line 257
    if-eqz v3, :cond_17

    .line 259
    sget-object v3, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 261
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->c()I

    .line 267
    move-result v3

    .line 268
    and-int/2addr v4, v13

    .line 269
    move/from16 v25, v3

    .line 271
    move v6, v4

    .line 272
    move-wide v3, v9

    .line 273
    move v5, v11

    .line 274
    move-wide/from16 v20, v16

    .line 276
    goto :goto_f

    .line 277
    :cond_17
    move/from16 v25, v6

    .line 279
    move v5, v11

    .line 280
    move-wide/from16 v20, v16

    .line 282
    goto :goto_b

    .line 283
    :goto_f
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    .line 286
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 289
    move-result v7

    .line 290
    if-eqz v7, :cond_18

    .line 292
    const/4 v7, -0x1

    .line 293
    const-string v9, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)"

    .line 295
    invoke-static {v0, v6, v7, v9}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 298
    :cond_18
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 301
    move-result-object v0

    .line 302
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 305
    move-result-object v0

    .line 306
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 308
    new-instance v22, Landroidx/compose/ui/graphics/drawscope/n;

    .line 310
    invoke-interface {v0, v5}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 313
    move-result v23

    .line 314
    const/16 v26, 0x0

    .line 316
    const/16 v27, 0x0

    .line 318
    const/16 v24, 0x0

    .line 320
    const/16 v28, 0x1a

    .line 322
    const/16 v29, 0x0

    .line 324
    invoke-direct/range {v22 .. v29}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 327
    move-object/from16 v7, v22

    .line 329
    move/from16 v0, v25

    .line 331
    const/4 v9, 0x0

    .line 332
    invoke-static {v9, v15, v2, v14}, Landroidx/compose/animation/core/o1;->j(Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/j1;

    .line 335
    move-result-object v10

    .line 336
    move-object v11, v10

    .line 337
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    move-result-object v10

    .line 341
    const/4 v12, 0x5

    .line 342
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    move-result-object v12

    .line 346
    sget-object v13, Lkotlin/jvm/internal/IntCompanionObject;->a:Lkotlin/jvm/internal/IntCompanionObject;

    .line 348
    invoke-static {v13}, Landroidx/compose/animation/core/v4;->Q(Lkotlin/jvm/internal/IntCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 351
    move-result-object v13

    .line 352
    const/16 v14, 0x1a04

    .line 354
    move/from16 v30, v0

    .line 356
    invoke-static {}, Landroidx/compose/animation/core/v0;->e()Landroidx/compose/animation/core/l0;

    .line 359
    move-result-object v0

    .line 360
    move-object/from16 v31, v1

    .line 362
    const/4 v1, 0x2

    .line 363
    invoke-static {v14, v2, v0, v1, v9}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 366
    move-result-object v0

    .line 367
    const/4 v1, 0x0

    .line 368
    const-wide/16 v22, 0x0

    .line 370
    const/4 v14, 0x6

    .line 371
    const/16 v17, 0x0

    .line 373
    move-object/from16 p0, v0

    .line 375
    move-object/from16 p1, v1

    .line 377
    move/from16 p4, v14

    .line 379
    move-object/from16 p5, v17

    .line 381
    move-wide/from16 p2, v22

    .line 383
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 386
    move-result-object v0

    .line 387
    sget v1, Landroidx/compose/animation/core/j1;->f:I

    .line 389
    or-int/lit16 v1, v1, 0x1b0

    .line 391
    sget v19, Landroidx/compose/animation/core/h1;->d:I

    .line 393
    shl-int/lit8 v14, v19, 0xc

    .line 395
    or-int/2addr v14, v1

    .line 396
    const/16 v17, 0x10

    .line 398
    move/from16 v16, v14

    .line 400
    const/16 v22, 0x1

    .line 402
    const/4 v14, 0x0

    .line 403
    move-object/from16 v32, v13

    .line 405
    move-object v13, v0

    .line 406
    move-object v0, v9

    .line 407
    move-object v9, v11

    .line 408
    move-object v11, v12

    .line 409
    move-object/from16 v12, v32

    .line 411
    invoke-static/range {v9 .. v17}, Landroidx/compose/animation/core/o1;->f(Landroidx/compose/animation/core/j1;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 414
    move-result-object v10

    .line 415
    const/16 v11, 0x534

    .line 417
    invoke-static {}, Landroidx/compose/animation/core/v0;->e()Landroidx/compose/animation/core/l0;

    .line 420
    move-result-object v12

    .line 421
    const/4 v13, 0x2

    .line 422
    invoke-static {v11, v2, v12, v13, v0}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 425
    move-result-object v0

    .line 426
    const/4 v11, 0x0

    .line 427
    const-wide/16 v12, 0x0

    .line 429
    const/4 v14, 0x6

    .line 430
    const/16 v16, 0x0

    .line 432
    move-object/from16 p0, v0

    .line 434
    move-object/from16 p1, v11

    .line 436
    move-wide/from16 p2, v12

    .line 438
    move/from16 p4, v14

    .line 440
    move-object/from16 p5, v16

    .line 442
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 445
    move-result-object v0

    .line 446
    shl-int/lit8 v11, v19, 0x9

    .line 448
    or-int/2addr v1, v11

    .line 449
    const/high16 v11, 0x438f0000    # 286.0f

    .line 451
    const/4 v12, 0x0

    .line 452
    const/4 v13, 0x0

    .line 453
    const/16 v14, 0x8

    .line 455
    move-object/from16 p3, v0

    .line 457
    move/from16 p6, v1

    .line 459
    move-object/from16 p0, v9

    .line 461
    move/from16 p2, v11

    .line 463
    move-object/from16 p4, v12

    .line 465
    move/from16 p1, v13

    .line 467
    move/from16 p7, v14

    .line 469
    move-object/from16 p5, v15

    .line 471
    invoke-static/range {p0 .. p7}, Landroidx/compose/animation/core/o1;->d(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 474
    move-result-object v0

    .line 475
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 478
    move-result-object v11

    .line 479
    sget-object v12, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 481
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 484
    move-result-object v13

    .line 485
    if-ne v11, v13, :cond_19

    .line 487
    new-instance v11, Landroidx/compose/material/ng;

    .line 489
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 492
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 495
    :cond_19
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 497
    invoke-static {v11}, Landroidx/compose/animation/core/o;->h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/s1;

    .line 500
    move-result-object v11

    .line 501
    const/4 v13, 0x0

    .line 502
    const-wide/16 v16, 0x0

    .line 504
    const/4 v14, 0x6

    .line 505
    const/16 v18, 0x0

    .line 507
    move-object/from16 p0, v11

    .line 509
    move-object/from16 p1, v13

    .line 511
    move/from16 p4, v14

    .line 513
    move-wide/from16 p2, v16

    .line 515
    move-object/from16 p5, v18

    .line 517
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 520
    move-result-object v11

    .line 521
    const/high16 v13, 0x43910000    # 290.0f

    .line 523
    const/4 v14, 0x0

    .line 524
    const/16 v16, 0x0

    .line 526
    const/16 v17, 0x8

    .line 528
    move/from16 p6, v1

    .line 530
    move-object/from16 p0, v9

    .line 532
    move-object/from16 p3, v11

    .line 534
    move/from16 p2, v13

    .line 536
    move-object/from16 p4, v14

    .line 538
    move-object/from16 p5, v15

    .line 540
    move/from16 p1, v16

    .line 542
    move/from16 p7, v17

    .line 544
    invoke-static/range {p0 .. p7}, Landroidx/compose/animation/core/o1;->d(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 547
    move-result-object v1

    .line 548
    move/from16 v11, p6

    .line 550
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 553
    move-result-object v13

    .line 554
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 557
    move-result-object v14

    .line 558
    if-ne v13, v14, :cond_1a

    .line 560
    new-instance v13, Landroidx/compose/material/pg;

    .line 562
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 565
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 568
    :cond_1a
    check-cast v13, Lkotlin/jvm/functions/Function1;

    .line 570
    invoke-static {v13}, Landroidx/compose/animation/core/o;->h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/s1;

    .line 573
    move-result-object v13

    .line 574
    const/4 v14, 0x0

    .line 575
    const-wide/16 v16, 0x0

    .line 577
    const/16 v18, 0x6

    .line 579
    const/16 v19, 0x0

    .line 581
    move-object/from16 p0, v13

    .line 583
    move-object/from16 p1, v14

    .line 585
    move-wide/from16 p2, v16

    .line 587
    move/from16 p4, v18

    .line 589
    move-object/from16 p5, v19

    .line 591
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/core/o;->g(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;JILjava/lang/Object;)Landroidx/compose/animation/core/h1;

    .line 594
    move-result-object v13

    .line 595
    const/high16 v14, 0x43910000    # 290.0f

    .line 597
    const/16 v16, 0x0

    .line 599
    const/16 v17, 0x0

    .line 601
    const/16 v18, 0x8

    .line 603
    move-object/from16 p0, v9

    .line 605
    move/from16 p6, v11

    .line 607
    move-object/from16 p3, v13

    .line 609
    move/from16 p2, v14

    .line 611
    move-object/from16 p5, v15

    .line 613
    move-object/from16 p4, v16

    .line 615
    move/from16 p1, v17

    .line 617
    move/from16 p7, v18

    .line 619
    invoke-static/range {p0 .. p7}, Landroidx/compose/animation/core/o1;->d(Landroidx/compose/animation/core/j1;FFLandroidx/compose/animation/core/h1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 622
    move-result-object v9

    .line 623
    invoke-static/range {v31 .. v31}, Landroidx/compose/foundation/w5;->c(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 626
    move-result-object v11

    .line 627
    sget v13, Landroidx/compose/material/xg;->c:F

    .line 629
    invoke-static {v11, v13}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 632
    move-result-object v11

    .line 633
    and-int/lit16 v13, v6, 0x1c00

    .line 635
    const/16 v14, 0x800

    .line 637
    if-ne v13, v14, :cond_1b

    .line 639
    move/from16 v14, v22

    .line 641
    goto :goto_10

    .line 642
    :cond_1b
    move v14, v2

    .line 643
    :goto_10
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 646
    move-result v13

    .line 647
    or-int/2addr v13, v14

    .line 648
    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 651
    move-result v14

    .line 652
    or-int/2addr v13, v14

    .line 653
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 656
    move-result v14

    .line 657
    or-int/2addr v13, v14

    .line 658
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 661
    move-result v14

    .line 662
    or-int/2addr v13, v14

    .line 663
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 666
    move-result v14

    .line 667
    or-int/2addr v13, v14

    .line 668
    and-int/lit16 v14, v6, 0x380

    .line 670
    const/16 v2, 0x100

    .line 672
    if-ne v14, v2, :cond_1c

    .line 674
    move/from16 v14, v22

    .line 676
    goto :goto_11

    .line 677
    :cond_1c
    const/4 v14, 0x0

    .line 678
    :goto_11
    or-int v2, v13, v14

    .line 680
    and-int/lit8 v13, v6, 0x70

    .line 682
    xor-int/lit8 v13, v13, 0x30

    .line 684
    const/16 v14, 0x20

    .line 686
    if-le v13, v14, :cond_1d

    .line 688
    invoke-interface {v15, v3, v4}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 691
    move-result v13

    .line 692
    if-nez v13, :cond_1e

    .line 694
    :cond_1d
    and-int/lit8 v6, v6, 0x30

    .line 696
    if-ne v6, v14, :cond_1f

    .line 698
    :cond_1e
    move/from16 v14, v22

    .line 700
    goto :goto_12

    .line 701
    :cond_1f
    const/4 v14, 0x0

    .line 702
    :goto_12
    or-int/2addr v2, v14

    .line 703
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 706
    move-result-object v6

    .line 707
    if-nez v2, :cond_21

    .line 709
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 712
    move-result-object v2

    .line 713
    if-ne v6, v2, :cond_20

    .line 715
    goto :goto_13

    .line 716
    :cond_20
    move-wide/from16 v24, v3

    .line 718
    move/from16 v23, v5

    .line 720
    goto :goto_14

    .line 721
    :cond_21
    :goto_13
    new-instance v19, Landroidx/compose/material/qg;

    .line 723
    move-object/from16 v29, v0

    .line 725
    move-object/from16 v27, v1

    .line 727
    move-wide/from16 v24, v3

    .line 729
    move/from16 v23, v5

    .line 731
    move-object/from16 v22, v7

    .line 733
    move-object/from16 v28, v9

    .line 735
    move-object/from16 v26, v10

    .line 737
    invoke-direct/range {v19 .. v29}, Landroidx/compose/material/qg;-><init>(JLandroidx/compose/ui/graphics/drawscope/n;FJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V

    .line 740
    move-object/from16 v6, v19

    .line 742
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 745
    :goto_14
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 747
    const/4 v0, 0x0

    .line 748
    invoke-static {v11, v6, v15, v0}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 751
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 754
    move-result v0

    .line 755
    if-eqz v0, :cond_22

    .line 757
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 760
    :cond_22
    move-wide/from16 v5, v20

    .line 762
    move/from16 v4, v23

    .line 764
    move-wide/from16 v2, v24

    .line 766
    move/from16 v7, v30

    .line 768
    move-object/from16 v1, v31

    .line 770
    goto :goto_15

    .line 771
    :cond_23
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 774
    move-object v1, v3

    .line 775
    move v7, v6

    .line 776
    move-wide v2, v9

    .line 777
    move v4, v11

    .line 778
    move-wide/from16 v5, p4

    .line 780
    :goto_15
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 783
    move-result-object v10

    .line 784
    if-eqz v10, :cond_24

    .line 786
    new-instance v0, Landroidx/compose/material/rg;

    .line 788
    move/from16 v9, p9

    .line 790
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/rg;-><init>(Landroidx/compose/ui/g0;JFJIII)V

    .line 793
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 795
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 798
    :cond_24
    return-void
.end method

.method public static final x(FLandroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V
    .locals 18
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4774
        key = -0x186ac24b
        startOffset = 0x45ee
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v6, p6

    .line 3
    const v0, -0x186ac24b

    .line 6
    move-object/from16 v1, p5

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v15

    .line 12
    and-int/lit8 v1, v6, 0x6

    .line 14
    if-nez v1, :cond_1

    .line 16
    move/from16 v1, p0

    .line 18
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v6

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v1, p0

    .line 31
    move v2, v6

    .line 32
    :goto_1
    and-int/lit8 v3, p7, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 38
    :cond_2
    move-object/from16 v4, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v4, v6, 0x30

    .line 43
    if-nez v4, :cond_2

    .line 45
    move-object/from16 v4, p1

    .line 47
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_4

    .line 53
    const/16 v5, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v5, 0x10

    .line 58
    :goto_2
    or-int/2addr v2, v5

    .line 59
    :goto_3
    and-int/lit16 v5, v6, 0x180

    .line 61
    if-nez v5, :cond_6

    .line 63
    and-int/lit8 v5, p7, 0x4

    .line 65
    move-wide/from16 v7, p2

    .line 67
    if-nez v5, :cond_5

    .line 69
    invoke-interface {v15, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_5

    .line 75
    const/16 v5, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    const/16 v5, 0x80

    .line 80
    :goto_4
    or-int/2addr v2, v5

    .line 81
    goto :goto_5

    .line 82
    :cond_6
    move-wide/from16 v7, p2

    .line 84
    :goto_5
    and-int/lit8 v5, p7, 0x8

    .line 86
    if-eqz v5, :cond_8

    .line 88
    or-int/lit16 v2, v2, 0xc00

    .line 90
    :cond_7
    move/from16 v9, p4

    .line 92
    goto :goto_7

    .line 93
    :cond_8
    and-int/lit16 v9, v6, 0xc00

    .line 95
    if-nez v9, :cond_7

    .line 97
    move/from16 v9, p4

    .line 99
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 102
    move-result v10

    .line 103
    if-eqz v10, :cond_9

    .line 105
    const/16 v10, 0x800

    .line 107
    goto :goto_6

    .line 108
    :cond_9
    const/16 v10, 0x400

    .line 110
    :goto_6
    or-int/2addr v2, v10

    .line 111
    :goto_7
    and-int/lit16 v10, v2, 0x493

    .line 113
    const/16 v11, 0x492

    .line 115
    if-eq v10, v11, :cond_a

    .line 117
    const/4 v10, 0x1

    .line 118
    goto :goto_8

    .line 119
    :cond_a
    const/4 v10, 0x0

    .line 120
    :goto_8
    and-int/lit8 v11, v2, 0x1

    .line 122
    invoke-interface {v15, v10, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 125
    move-result v10

    .line 126
    if-eqz v10, :cond_13

    .line 128
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    .line 131
    and-int/lit8 v10, v6, 0x1

    .line 133
    if-eqz v10, :cond_d

    .line 135
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    .line 138
    move-result v10

    .line 139
    if-eqz v10, :cond_b

    .line 141
    goto :goto_9

    .line 142
    :cond_b
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 145
    and-int/lit8 v3, p7, 0x4

    .line 147
    if-eqz v3, :cond_c

    .line 149
    and-int/lit16 v2, v2, -0x381

    .line 151
    :cond_c
    move v11, v9

    .line 152
    move-wide v9, v7

    .line 153
    move-object v8, v4

    .line 154
    goto :goto_c

    .line 155
    :cond_d
    :goto_9
    if-eqz v3, :cond_e

    .line 157
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 159
    goto :goto_a

    .line 160
    :cond_e
    move-object v3, v4

    .line 161
    :goto_a
    and-int/lit8 v4, p7, 0x4

    .line 163
    if-eqz v4, :cond_f

    .line 165
    sget-object v4, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 167
    const/4 v7, 0x6

    .line 168
    invoke-virtual {v4, v15, v7}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 171
    move-result-object v4

    .line 172
    invoke-virtual {v4}, Landroidx/compose/material/a6;->j()J

    .line 175
    move-result-wide v7

    .line 176
    and-int/lit16 v2, v2, -0x381

    .line 178
    :cond_f
    if-eqz v5, :cond_10

    .line 180
    sget-object v4, Landroidx/compose/material/bg;->a:Landroidx/compose/material/bg;

    .line 182
    invoke-virtual {v4}, Landroidx/compose/material/bg;->b()F

    .line 185
    move-result v4

    .line 186
    move v11, v4

    .line 187
    :goto_b
    move-wide v9, v7

    .line 188
    move-object v8, v3

    .line 189
    goto :goto_c

    .line 190
    :cond_10
    move v11, v9

    .line 191
    goto :goto_b

    .line 192
    :goto_c
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    .line 195
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 198
    move-result v3

    .line 199
    if-eqz v3, :cond_11

    .line 201
    const/4 v3, -0x1

    .line 202
    const-string v4, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:430)"

    .line 204
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 207
    :cond_11
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 209
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 215
    move-result-wide v12

    .line 216
    sget-object v0, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 218
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 224
    move-result v14

    .line 225
    and-int/lit8 v0, v2, 0xe

    .line 227
    or-int/lit16 v0, v0, 0x6000

    .line 229
    and-int/lit8 v3, v2, 0x70

    .line 231
    or-int/2addr v0, v3

    .line 232
    and-int/lit16 v3, v2, 0x380

    .line 234
    or-int/2addr v0, v3

    .line 235
    and-int/lit16 v2, v2, 0x1c00

    .line 237
    or-int v16, v0, v2

    .line 239
    const/16 v17, 0x0

    .line 241
    move v7, v1

    .line 242
    invoke-static/range {v7 .. v17}, Landroidx/compose/material/xg;->v(FLandroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V

    .line 245
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_12

    .line 251
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 254
    :cond_12
    move-object v2, v8

    .line 255
    move-wide v3, v9

    .line 256
    move v5, v11

    .line 257
    goto :goto_d

    .line 258
    :cond_13
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 261
    move-object v2, v4

    .line 262
    move-wide v3, v7

    .line 263
    move v5, v9

    .line 264
    :goto_d
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 267
    move-result-object v8

    .line 268
    if-eqz v8, :cond_14

    .line 270
    new-instance v0, Landroidx/compose/material/lg;

    .line 272
    move/from16 v1, p0

    .line 274
    move/from16 v7, p7

    .line 276
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material/lg;-><init>(FLandroidx/compose/ui/g0;JFII)V

    .line 279
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 281
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 284
    :cond_14
    return-void
.end method

.method public static final y(Landroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V
    .locals 16
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4937
        key = -0x175ed17b
        startOffset = 0x47d6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v5, p5

    .line 3
    const v0, -0x175ed17b

    .line 6
    move-object/from16 v1, p4

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v13

    .line 12
    and-int/lit8 v1, p6, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    or-int/lit8 v2, v5, 0x6

    .line 18
    move v3, v2

    .line 19
    move-object/from16 v2, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v2, v5, 0x6

    .line 24
    if-nez v2, :cond_2

    .line 26
    move-object/from16 v2, p0

    .line 28
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v5

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v2, p0

    .line 41
    move v3, v5

    .line 42
    :goto_1
    and-int/lit8 v4, v5, 0x30

    .line 44
    if-nez v4, :cond_4

    .line 46
    and-int/lit8 v4, p6, 0x2

    .line 48
    move-wide/from16 v6, p1

    .line 50
    if-nez v4, :cond_3

    .line 52
    invoke-interface {v13, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_3

    .line 58
    const/16 v4, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/16 v4, 0x10

    .line 63
    :goto_2
    or-int/2addr v3, v4

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    move-wide/from16 v6, p1

    .line 67
    :goto_3
    and-int/lit8 v4, p6, 0x4

    .line 69
    if-eqz v4, :cond_6

    .line 71
    or-int/lit16 v3, v3, 0x180

    .line 73
    :cond_5
    move/from16 v8, p3

    .line 75
    goto :goto_5

    .line 76
    :cond_6
    and-int/lit16 v8, v5, 0x180

    .line 78
    if-nez v8, :cond_5

    .line 80
    move/from16 v8, p3

    .line 82
    invoke-interface {v13, v8}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 85
    move-result v9

    .line 86
    if-eqz v9, :cond_7

    .line 88
    const/16 v9, 0x100

    .line 90
    goto :goto_4

    .line 91
    :cond_7
    const/16 v9, 0x80

    .line 93
    :goto_4
    or-int/2addr v3, v9

    .line 94
    :goto_5
    and-int/lit16 v9, v3, 0x93

    .line 96
    const/16 v10, 0x92

    .line 98
    if-eq v9, v10, :cond_8

    .line 100
    const/4 v9, 0x1

    .line 101
    goto :goto_6

    .line 102
    :cond_8
    const/4 v9, 0x0

    .line 103
    :goto_6
    and-int/lit8 v10, v3, 0x1

    .line 105
    invoke-interface {v13, v9, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 108
    move-result v9

    .line 109
    if-eqz v9, :cond_11

    .line 111
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->u0()V

    .line 114
    and-int/lit8 v9, v5, 0x1

    .line 116
    if-eqz v9, :cond_b

    .line 118
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->H()Z

    .line 121
    move-result v9

    .line 122
    if-eqz v9, :cond_9

    .line 124
    goto :goto_7

    .line 125
    :cond_9
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 128
    and-int/lit8 v1, p6, 0x2

    .line 130
    if-eqz v1, :cond_a

    .line 132
    and-int/lit8 v3, v3, -0x71

    .line 134
    :cond_a
    move v9, v8

    .line 135
    move-wide v7, v6

    .line 136
    move-object v6, v2

    .line 137
    goto :goto_a

    .line 138
    :cond_b
    :goto_7
    if-eqz v1, :cond_c

    .line 140
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 142
    goto :goto_8

    .line 143
    :cond_c
    move-object v1, v2

    .line 144
    :goto_8
    and-int/lit8 v2, p6, 0x2

    .line 146
    if-eqz v2, :cond_d

    .line 148
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 150
    const/4 v6, 0x6

    .line 151
    invoke-virtual {v2, v13, v6}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2}, Landroidx/compose/material/a6;->j()J

    .line 158
    move-result-wide v6

    .line 159
    and-int/lit8 v3, v3, -0x71

    .line 161
    :cond_d
    if-eqz v4, :cond_e

    .line 163
    sget-object v2, Landroidx/compose/material/bg;->a:Landroidx/compose/material/bg;

    .line 165
    invoke-virtual {v2}, Landroidx/compose/material/bg;->b()F

    .line 168
    move-result v2

    .line 169
    move v9, v2

    .line 170
    :goto_9
    move-wide v7, v6

    .line 171
    move-object v6, v1

    .line 172
    goto :goto_a

    .line 173
    :cond_e
    move v9, v8

    .line 174
    goto :goto_9

    .line 175
    :goto_a
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->i0()V

    .line 178
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_f

    .line 184
    const/4 v1, -0x1

    .line 185
    const-string v2, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:446)"

    .line 187
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 190
    :cond_f
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 192
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 198
    move-result-wide v10

    .line 199
    sget-object v0, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 201
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->c()I

    .line 207
    move-result v12

    .line 208
    and-int/lit8 v0, v3, 0xe

    .line 210
    or-int/lit16 v0, v0, 0xc00

    .line 212
    and-int/lit8 v1, v3, 0x70

    .line 214
    or-int/2addr v0, v1

    .line 215
    and-int/lit16 v1, v3, 0x380

    .line 217
    or-int v14, v0, v1

    .line 219
    const/4 v15, 0x0

    .line 220
    invoke-static/range {v6 .. v15}, Landroidx/compose/material/xg;->w(Landroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V

    .line 223
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_10

    .line 229
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 232
    :cond_10
    move-object v1, v6

    .line 233
    move-wide v2, v7

    .line 234
    move v4, v9

    .line 235
    goto :goto_b

    .line 236
    :cond_11
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 239
    move-object v1, v2

    .line 240
    move-wide v2, v6

    .line 241
    move v4, v8

    .line 242
    :goto_b
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 245
    move-result-object v7

    .line 246
    if-eqz v7, :cond_12

    .line 248
    new-instance v0, Landroidx/compose/material/dg;

    .line 250
    move/from16 v6, p6

    .line 252
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material/dg;-><init>(Landroidx/compose/ui/g0;JFII)V

    .line 255
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 257
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 260
    :cond_12
    return-void
.end method

.method private static final z(FJLandroidx/compose/ui/graphics/drawscope/n;JLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    const/high16 v0, 0x43b40000    # 360.0f

    .line 3
    mul-float/2addr p0, v0

    .line 4
    invoke-static {p6, p1, p2, p3}, Landroidx/compose/material/xg;->e0(Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 7
    const/high16 p1, 0x43870000    # 270.0f

    .line 9
    move-wide v1, p4

    .line 10
    move-object p5, p3

    .line 11
    move-wide p3, v1

    .line 12
    move p2, p0

    .line 13
    move-object p0, p6

    .line 14
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/xg;->d0(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method
