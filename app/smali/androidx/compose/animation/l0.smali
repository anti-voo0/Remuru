.class public final Landroidx/compose/animation/l0;
.super Ljava/lang/Object;
.source "EnterExitTransition.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1464:1\n1047#2,6:1465\n1047#2,6:1471\n1047#2,6:1477\n1047#2,6:1483\n1047#2,6:1489\n1047#2,6:1495\n1047#2,6:1501\n1047#2,6:1507\n1047#2,6:1513\n1047#2,6:1519\n1047#2,6:1525\n85#3:1531\n117#3,2:1532\n85#3:1534\n117#3,2:1535\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n*L\n932#1:1465,6\n945#1:1471,6\n951#1:1477,6\n958#1:1483,6\n977#1:1489,6\n988#1:1495,6\n1010#1:1501,6\n1030#1:1507,6\n1065#1:1513,6\n1073#1:1519,6\n1085#1:1525,6\n1010#1:1531\n1010#1:1532,2\n1030#1:1534\n1030#1:1535,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\u0004\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001c\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a)\u0010\u000c\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a)\u0010\u000f\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0008\u0008\u0002\u0010\u000e\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001aB\u0010\u0018\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00082!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0013\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u00110\u0012H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001aB\u0010\u001b\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00082!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0013\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u00110\u0012H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a3\u0010 \u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0008\u0008\u0002\u0010\u001d\u001a\u00020\t2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001eH\u0007\u00a2\u0006\u0004\u0008 \u0010!\u001a3\u0010#\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0008\u0008\u0002\u0010\"\u001a\u00020\t2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001eH\u0007\u00a2\u0006\u0004\u0008#\u0010$\u001a3\u0010)\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020%0\u00082\u0008\u0008\u0002\u0010&\u001a\u00020%2\u0008\u0008\u0002\u0010(\u001a\u00020\'H\u0007\u00a2\u0006\u0004\u0008)\u0010*\u001a3\u0010,\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020%0\u00082\u0008\u0008\u0002\u0010+\u001a\u00020%2\u0008\u0008\u0002\u0010(\u001a\u00020\'H\u0007\u00a2\u0006\u0004\u0008,\u0010-\u001aX\u00102\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00082\u0008\u0008\u0002\u0010/\u001a\u00020.2\u0008\u0008\u0002\u00100\u001a\u00020\'2#\u0008\u0002\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0013\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u00130\u0012H\u0007\u00a2\u0006\u0004\u00082\u00103\u001aX\u00106\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00082\u0008\u0008\u0002\u00104\u001a\u00020.2\u0008\u0008\u0002\u00100\u001a\u00020\'2#\u0008\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0013\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u00130\u0012H\u0007\u00a2\u0006\u0004\u00086\u00107\u001aX\u0010<\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00082\u0008\u0008\u0002\u0010/\u001a\u0002082\u0008\u0008\u0002\u00100\u001a\u00020\'2#\u0008\u0002\u0010;\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(:\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008<\u0010=\u001aX\u0010A\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00082\u0008\u0008\u0002\u0010/\u001a\u00020>2\u0008\u0008\u0002\u00100\u001a\u00020\'2#\u0008\u0002\u0010@\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(?\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008A\u0010B\u001aX\u0010D\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00082\u0008\u0008\u0002\u00104\u001a\u0002082\u0008\u0008\u0002\u00100\u001a\u00020\'2#\u0008\u0002\u0010C\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(:\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008D\u0010E\u001aX\u0010G\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00082\u0008\u0008\u0002\u00104\u001a\u00020>2\u0008\u0008\u0002\u00100\u001a\u00020\'2#\u0008\u0002\u0010F\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(?\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008G\u0010H\u001aD\u0010J\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00082#\u0008\u0002\u0010I\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(:\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008J\u0010\u0019\u001aD\u0010L\u001a\u00020\u00002\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00082#\u0008\u0002\u0010K\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(?\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008L\u0010\u0019\u001aD\u0010N\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00082#\u0008\u0002\u0010M\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(:\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008N\u0010\u001c\u001aD\u0010P\u001a\u00020\u00052\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00082#\u0008\u0002\u0010O\u001a\u001d\u0012\u0013\u0012\u001109\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(?\u0012\u0004\u0012\u0002090\u0012H\u0007\u00a2\u0006\u0004\u0008P\u0010\u001c\u001a\u0013\u0010Q\u001a\u00020.*\u000208H\u0002\u00a2\u0006\u0004\u0008Q\u0010R\u001a\u0013\u0010S\u001a\u00020.*\u00020>H\u0002\u00a2\u0006\u0004\u0008S\u0010T\u001a.\u0010X\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010U*\u00020\u0001*\u00020\u00002\u000c\u0010W\u001a\u0008\u0012\u0004\u0012\u00028\u00000VH\u0080\u0002\u00a2\u0006\u0004\u0008X\u0010Y\u001a.\u0010Z\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010U*\u00020\u0001*\u00020\u00052\u000c\u0010W\u001a\u0008\u0012\u0004\u0012\u00028\u00000VH\u0080\u0002\u00a2\u0006\u0004\u0008Z\u0010[\u001aK\u0010f\u001a\u00020e*\u0008\u0012\u0004\u0012\u00020]0\\2\u0006\u0010^\u001a\u00020\u00002\u0006\u0010_\u001a\u00020\u00052\u0008\u0008\u0002\u0010`\u001a\u00020\'2\u000e\u0008\u0002\u0010b\u001a\u0008\u0012\u0004\u0012\u00020\'0a2\u0006\u0010d\u001a\u00020cH\u0001\u00a2\u0006\u0004\u0008f\u0010g\u001a!\u0010h\u001a\u00020\u0000*\u0008\u0012\u0004\u0012\u00020]0\\2\u0006\u0010^\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008h\u0010i\u001a!\u0010j\u001a\u00020\u0005*\u0008\u0012\u0004\u0012\u00020]0\\2\u0006\u0010_\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\u0008j\u0010k\u001a1\u0010m\u001a\u00020l*\u0008\u0012\u0004\u0012\u00020]0\\2\u0006\u0010^\u001a\u00020\u00002\u0006\u0010_\u001a\u00020\u00052\u0006\u0010d\u001a\u00020cH\u0003\u00a2\u0006\u0004\u0008m\u0010n\" \u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008q\u0010r\"\u001a\u0010w\u001a\u0008\u0012\u0004\u0012\u00020\t0t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008u\u0010v\"\u001a\u0010y\u001a\u0008\u0012\u0004\u0012\u00020%0t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008x\u0010v\"\u001a\u0010{\u001a\u0008\u0012\u0004\u0012\u00020\u00110t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008z\u0010v\"\u001a\u0010}\u001a\u0008\u0012\u0004\u0012\u00020\u00130t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008|\u0010v\u00a8\u0006\u0080\u0001\u00b2\u0006\u000e\u0010~\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u007f\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Landroidx/compose/animation/n0;",
        "Landroidx/compose/animation/a3;",
        "effect",
        "c0",
        "(Landroidx/compose/animation/n0;Landroidx/compose/animation/a3;)Landroidx/compose/animation/n0;",
        "Landroidx/compose/animation/p0;",
        "d0",
        "(Landroidx/compose/animation/p0;Landroidx/compose/animation/a3;)Landroidx/compose/animation/p0;",
        "Landroidx/compose/animation/core/z0;",
        "",
        "animationSpec",
        "initialAlpha",
        "o",
        "(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/n0;",
        "targetAlpha",
        "q",
        "(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/p0;",
        "Landroidx/compose/ui/unit/r;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/unit/v;",
        "Lkotlin/ParameterName;",
        "name",
        "fullSize",
        "initialOffset",
        "E",
        "(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;",
        "targetOffset",
        "K",
        "(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;",
        "initialScale",
        "Landroidx/compose/ui/graphics/s5;",
        "transformOrigin",
        "u",
        "(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/n0;",
        "targetScale",
        "w",
        "(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/p0;",
        "Landroidx/compose/ui/graphics/h2;",
        "initialColor",
        "",
        "matchParentSize",
        "Y",
        "(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/n0;",
        "targetColor",
        "a0",
        "(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/p0;",
        "Landroidx/compose/ui/e;",
        "expandFrom",
        "clip",
        "initialSize",
        "k",
        "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;",
        "shrinkTowards",
        "targetSize",
        "A",
        "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;",
        "Landroidx/compose/ui/e$b;",
        "",
        "fullWidth",
        "initialWidth",
        "i",
        "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;",
        "Landroidx/compose/ui/e$c;",
        "fullHeight",
        "initialHeight",
        "m",
        "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;",
        "targetWidth",
        "y",
        "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;",
        "targetHeight",
        "C",
        "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;",
        "initialOffsetX",
        "G",
        "initialOffsetY",
        "I",
        "targetOffsetX",
        "M",
        "targetOffsetY",
        "O",
        "Q",
        "(Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;",
        "R",
        "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;",
        "T",
        "Landroidx/compose/animation/b3;",
        "key",
        "s",
        "(Landroidx/compose/animation/n0;Landroidx/compose/animation/b3;)Landroidx/compose/animation/a3;",
        "t",
        "(Landroidx/compose/animation/p0;Landroidx/compose/animation/b3;)Landroidx/compose/animation/a3;",
        "Landroidx/compose/animation/core/n3;",
        "Landroidx/compose/animation/i0;",
        "enter",
        "exit",
        "trackActiveEnterExit",
        "Lkotlin/Function0;",
        "isEnabled",
        "",
        "label",
        "Landroidx/compose/ui/g0;",
        "h",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;",
        "S",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/n0;",
        "V",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/p0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/p0;",
        "Landroidx/compose/animation/y0;",
        "f",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/y0;",
        "Landroidx/compose/animation/core/b4;",
        "Landroidx/compose/animation/core/s;",
        "a",
        "Landroidx/compose/animation/core/b4;",
        "TransformOriginVectorConverter",
        "Landroidx/compose/animation/core/s2;",
        "b",
        "Landroidx/compose/animation/core/s2;",
        "DefaultAlphaAndScaleSpring",
        "c",
        "DefaultColorAnimationSpec",
        "d",
        "DefaultOffsetAnimationSpec",
        "e",
        "DefaultSizeAnimationSpec",
        "activeEnter",
        "activeExit",
        "animation"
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
        "SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1464:1\n1047#2,6:1465\n1047#2,6:1471\n1047#2,6:1477\n1047#2,6:1483\n1047#2,6:1489\n1047#2,6:1495\n1047#2,6:1501\n1047#2,6:1507\n1047#2,6:1513\n1047#2,6:1519\n1047#2,6:1525\n85#3:1531\n117#3,2:1532\n85#3:1534\n117#3,2:1535\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionKt\n*L\n932#1:1465,6\n945#1:1471,6\n951#1:1477,6\n958#1:1483,6\n977#1:1489,6\n988#1:1495,6\n1010#1:1501,6\n1030#1:1507,6\n1065#1:1513,6\n1073#1:1519,6\n1085#1:1525,6\n1010#1:1531\n1010#1:1532,2\n1030#1:1534\n1030#1:1535,2\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "Landroidx/compose/ui/graphics/s5;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/animation/core/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s2<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/animation/core/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s2<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/animation/core/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s2<",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/compose/animation/core/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s2<",
            "Landroidx/compose/ui/unit/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/l0$a;->b:Landroidx/compose/animation/l0$a;

    .line 3
    sget-object v1, Landroidx/compose/animation/l0$b;->b:Landroidx/compose/animation/l0$b;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/animation/core/v4;->K(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/b4;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/compose/animation/l0;->a:Landroidx/compose/animation/core/b4;

    .line 11
    const/4 v0, 0x0

    .line 12
    const/high16 v1, 0x43c80000    # 400.0f

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x5

    .line 16
    invoke-static {v0, v1, v2, v3, v2}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 19
    move-result-object v4

    .line 20
    sput-object v4, Landroidx/compose/animation/l0;->b:Landroidx/compose/animation/core/s2;

    .line 22
    invoke-static {v0, v1, v2, v3, v2}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 25
    move-result-object v3

    .line 26
    sput-object v3, Landroidx/compose/animation/l0;->c:Landroidx/compose/animation/core/s2;

    .line 28
    sget-object v3, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 30
    invoke-static {v3}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 33
    move-result-wide v3

    .line 34
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 37
    move-result-object v3

    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-static {v0, v1, v3, v4, v2}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 42
    move-result-object v3

    .line 43
    sput-object v3, Landroidx/compose/animation/l0;->d:Landroidx/compose/animation/core/s2;

    .line 45
    sget-object v3, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 47
    invoke-static {v3}, Landroidx/compose/animation/core/l5;->e(Landroidx/compose/ui/unit/v$a;)J

    .line 50
    move-result-wide v5

    .line 51
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 54
    move-result-object v3

    .line 55
    invoke-static {v0, v1, v3, v4, v2}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Landroidx/compose/animation/l0;->e:Landroidx/compose/animation/core/s2;

    .line 61
    return-void
.end method

.method public static final A(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
            ">;",
            "Landroidx/compose/ui/e;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/ui/unit/v;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/q0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v4, Landroidx/compose/animation/b0;

    .line 7
    invoke-direct {v4, p1, p3, p0, p2}, Landroidx/compose/animation/b0;-><init>(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;Z)V

    .line 10
    const/16 v9, 0x7b

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 25
    return-object v0
.end method

.method public static synthetic B(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p5, :cond_0

    .line 6
    sget-object p0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 8
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->e(Landroidx/compose/ui/unit/v$a;)J

    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 15
    move-result-object p0

    .line 16
    const/4 p5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/high16 v2, 0x43c80000    # 400.0f

    .line 20
    invoke-static {v1, v2, p0, v0, p5}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 26
    if-eqz p5, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->e()Landroidx/compose/ui/e;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 36
    if-eqz p5, :cond_2

    .line 38
    move p2, v0

    .line 39
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 41
    if-eqz p4, :cond_3

    .line 43
    sget-object p3, Landroidx/compose/animation/l0$s;->b:Landroidx/compose/animation/l0$s;

    .line 45
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->A(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static final C(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
            ">;",
            "Landroidx/compose/ui/e$c;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/animation/l0;->R(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroidx/compose/animation/l0$u;

    .line 7
    invoke-direct {v0, p3}, Landroidx/compose/animation/l0$u;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/animation/l0;->A(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic D(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p5, :cond_0

    .line 6
    sget-object p0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 8
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->e(Landroidx/compose/ui/unit/v$a;)J

    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 15
    move-result-object p0

    .line 16
    const/4 p5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/high16 v2, 0x43c80000    # 400.0f

    .line 20
    invoke-static {v1, v2, p0, v0, p5}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 26
    if-eqz p5, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->a()Landroidx/compose/ui/e$c;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 36
    if-eqz p5, :cond_2

    .line 38
    move p2, v0

    .line 39
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 41
    if-eqz p4, :cond_3

    .line 43
    sget-object p3, Landroidx/compose/animation/l0$t;->b:Landroidx/compose/animation/l0$t;

    .line 45
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->C(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static final E(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/ui/unit/r;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/o0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v3, Landroidx/compose/animation/q2;

    .line 7
    invoke-direct {v3, p1, p0}, Landroidx/compose/animation/q2;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;)V

    .line 10
    const/16 v9, 0x7d

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    invoke-direct {v0, v1}, Landroidx/compose/animation/o0;-><init>(Landroidx/compose/animation/z2;)V

    .line 25
    return-object v0
.end method

.method public static synthetic F(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 2

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 14
    move-result-object p0

    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    const/high16 v1, 0x43c80000    # 400.0f

    .line 19
    invoke-static {v0, v1, p0, p3, p2}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 22
    move-result-object p0

    .line 23
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->E(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static final G(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/l0$w;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/animation/l0$w;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/animation/l0;->E(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic H(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 14
    move-result-object p0

    .line 15
    const/4 p3, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    const/high16 v1, 0x43c80000    # 400.0f

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-static {v0, v1, p0, v2, p3}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 26
    if-eqz p2, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/animation/l0$v;->b:Landroidx/compose/animation/l0$v;

    .line 30
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->G(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final I(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/l0$y;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/animation/l0$y;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/animation/l0;->E(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic J(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 14
    move-result-object p0

    .line 15
    const/4 p3, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    const/high16 v1, 0x43c80000    # 400.0f

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-static {v0, v1, p0, v2, p3}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 26
    if-eqz p2, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/animation/l0$x;->b:Landroidx/compose/animation/l0$x;

    .line 30
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->I(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final K(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/ui/unit/r;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/q0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v3, Landroidx/compose/animation/q2;

    .line 7
    invoke-direct {v3, p1, p0}, Landroidx/compose/animation/q2;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;)V

    .line 10
    const/16 v9, 0x7d

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 25
    return-object v0
.end method

.method public static synthetic L(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 2

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 14
    move-result-object p0

    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    const/high16 v1, 0x43c80000    # 400.0f

    .line 19
    invoke-static {v0, v1, p0, p3, p2}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 22
    move-result-object p0

    .line 23
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->K(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static final M(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/l0$a0;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/animation/l0$a0;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/animation/l0;->K(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic N(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 14
    move-result-object p0

    .line 15
    const/4 p3, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    const/high16 v1, 0x43c80000    # 400.0f

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-static {v0, v1, p0, v2, p3}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 26
    if-eqz p2, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/animation/l0$z;->b:Landroidx/compose/animation/l0$z;

    .line 30
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->M(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final O(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/l0$c0;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/animation/l0$c0;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/animation/l0;->K(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic P(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 14
    move-result-object p0

    .line 15
    const/4 p3, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    const/high16 v1, 0x43c80000    # 400.0f

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-static {v0, v1, p0, v2, p3}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 26
    if-eqz p2, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/animation/l0$b0;->b:Landroidx/compose/animation/l0$b0;

    .line 30
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->O(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method private static final Q(Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->o()Landroidx/compose/ui/e;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->s()Landroidx/compose/ui/e$b;

    .line 21
    move-result-object v1

    .line 22
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->k()Landroidx/compose/ui/e;

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method private static final R(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->y()Landroidx/compose/ui/e;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->a()Landroidx/compose/ui/e$c;

    .line 21
    move-result-object v1

    .line 22
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->c()Landroidx/compose/ui/e;

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static final S(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/n0;
    .locals 3
    .param p0    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xb139
        key = 0x149cfa6
        startOffset = 0xad76
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/n0;"
        }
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
    const-string v0, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:1004)"

    .line 9
    const v1, 0x149cfa6

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p3, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x4

    .line 21
    if-le v0, v1, :cond_1

    .line 23
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    :cond_1
    and-int/lit8 p3, p3, 0x6

    .line 31
    if-ne p3, v1, :cond_3

    .line 33
    :cond_2
    const/4 p3, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_3
    const/4 p3, 0x0

    .line 36
    :goto_0
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    if-nez p3, :cond_4

    .line 42
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 44
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 47
    move-result-object p3

    .line 48
    if-ne v0, p3, :cond_5

    .line 50
    :cond_4
    const/4 p3, 0x2

    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-static {p1, v0, p3, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 55
    move-result-object v0

    .line 56
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 59
    :cond_5
    check-cast v0, Landroidx/compose/runtime/e5;

    .line 61
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 68
    move-result-object p3

    .line 69
    if-ne p2, p3, :cond_7

    .line 71
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 74
    move-result-object p2

    .line 75
    sget-object p3, Landroidx/compose/animation/i0;->Visible:Landroidx/compose/animation/i0;

    .line 77
    if-ne p2, p3, :cond_7

    .line 79
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->E()Z

    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_6

    .line 85
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 88
    goto :goto_1

    .line 89
    :cond_6
    sget-object p0, Landroidx/compose/animation/n0;->a:Landroidx/compose/animation/n0$a;

    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {}, Landroidx/compose/animation/n0;->a()Landroidx/compose/animation/n0;

    .line 97
    move-result-object p0

    .line 98
    invoke-interface {v0, p0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 101
    goto :goto_1

    .line 102
    :cond_7
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 105
    move-result-object p0

    .line 106
    sget-object p2, Landroidx/compose/animation/i0;->Visible:Landroidx/compose/animation/i0;

    .line 108
    if-ne p0, p2, :cond_8

    .line 110
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 113
    move-result-object p0

    .line 114
    check-cast p0, Landroidx/compose/animation/n0;

    .line 116
    invoke-virtual {p0, p1}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 119
    move-result-object p0

    .line 120
    invoke-interface {v0, p0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 123
    :cond_8
    :goto_1
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Landroidx/compose/animation/n0;

    .line 129
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_9

    .line 135
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 138
    :cond_9
    return-object p0
.end method

.method private static final T(Landroidx/compose/runtime/e5;)Landroidx/compose/animation/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/animation/n0;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/animation/n0;

    .line 7
    return-object p0
.end method

.method private static final U(Landroidx/compose/runtime/e5;Landroidx/compose/animation/n0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static final V(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/p0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/p0;
    .locals 3
    .param p0    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xb506
        key = -0x514aece4
        startOffset = 0xb150
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/p0;"
        }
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
    const-string v0, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:1024)"

    .line 9
    const v1, -0x514aece4

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p3, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x4

    .line 21
    if-le v0, v1, :cond_1

    .line 23
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    :cond_1
    and-int/lit8 p3, p3, 0x6

    .line 31
    if-ne p3, v1, :cond_3

    .line 33
    :cond_2
    const/4 p3, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_3
    const/4 p3, 0x0

    .line 36
    :goto_0
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    if-nez p3, :cond_4

    .line 42
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 44
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 47
    move-result-object p3

    .line 48
    if-ne v0, p3, :cond_5

    .line 50
    :cond_4
    const/4 p3, 0x2

    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-static {p1, v0, p3, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 55
    move-result-object v0

    .line 56
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 59
    :cond_5
    check-cast v0, Landroidx/compose/runtime/e5;

    .line 61
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 68
    move-result-object p3

    .line 69
    if-ne p2, p3, :cond_7

    .line 71
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 74
    move-result-object p2

    .line 75
    sget-object p3, Landroidx/compose/animation/i0;->Visible:Landroidx/compose/animation/i0;

    .line 77
    if-ne p2, p3, :cond_7

    .line 79
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->E()Z

    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_6

    .line 85
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 88
    goto :goto_1

    .line 89
    :cond_6
    sget-object p0, Landroidx/compose/animation/p0;->a:Landroidx/compose/animation/p0$a;

    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {}, Landroidx/compose/animation/p0;->b()Landroidx/compose/animation/p0;

    .line 97
    move-result-object p0

    .line 98
    invoke-interface {v0, p0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 101
    goto :goto_1

    .line 102
    :cond_7
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 105
    move-result-object p0

    .line 106
    sget-object p2, Landroidx/compose/animation/i0;->Visible:Landroidx/compose/animation/i0;

    .line 108
    if-eq p0, p2, :cond_8

    .line 110
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 113
    move-result-object p0

    .line 114
    check-cast p0, Landroidx/compose/animation/p0;

    .line 116
    invoke-virtual {p0, p1}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 119
    move-result-object p0

    .line 120
    invoke-interface {v0, p0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 123
    :cond_8
    :goto_1
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Landroidx/compose/animation/p0;

    .line 129
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_9

    .line 135
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 138
    :cond_9
    return-object p0
.end method

.method private static final W(Landroidx/compose/runtime/e5;)Landroidx/compose/animation/p0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/animation/p0;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/animation/p0;

    .line 7
    return-object p0
.end method

.method private static final X(Landroidx/compose/runtime/e5;Landroidx/compose/animation/p0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static final Y(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/n0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/animation/r0;
    .end annotation

    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;JZ)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/o0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v2, Landroidx/compose/animation/d3;

    .line 7
    const/16 v9, 0xe

    .line 9
    const/4 v10, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    move-wide v3, p1

    .line 15
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 18
    move-result-wide v5

    .line 19
    const/4 v9, 0x0

    .line 20
    move-object v7, p0

    .line 21
    move v8, p3

    .line 22
    invoke-direct/range {v2 .. v9}, Landroidx/compose/animation/d3;-><init>(JJLandroidx/compose/animation/core/z0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    const/16 v9, 0x6f

    .line 27
    move-object v6, v2

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    invoke-direct {v0, v1}, Landroidx/compose/animation/o0;-><init>(Landroidx/compose/animation/z2;)V

    .line 40
    return-object v0
.end method

.method public static Z(Landroidx/compose/animation/core/z0;JZILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 8

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/high16 p0, 0x43c80000    # 400.0f

    .line 7
    const/4 p5, 0x5

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, p0, v1, p5, v1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 16
    if-eqz p5, :cond_1

    .line 18
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 26
    move-result-wide v0

    .line 27
    const/16 v6, 0xe

    .line 29
    const/4 v7, 0x0

    .line 30
    const/high16 v2, 0x3f000000    # 0.5f

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 38
    move-result-wide p1

    .line 39
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 41
    if-eqz p4, :cond_2

    .line 43
    const/4 p3, 0x0

    .line 44
    :cond_2
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->Y(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/n0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/core/n3$a;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/l0;->g(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/core/n3$a;)Lkotlin/jvm/functions/Function1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final a0(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/p0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/animation/r0;
    .end annotation

    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;JZ)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/q0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v2, Landroidx/compose/animation/d3;

    .line 7
    const/16 v9, 0xe

    .line 9
    const/4 v10, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    move-wide v3, p1

    .line 15
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 18
    move-result-wide p1

    .line 19
    const/4 v9, 0x0

    .line 20
    move-object v7, p0

    .line 21
    move v8, p3

    .line 22
    move-wide v5, v3

    .line 23
    move-wide v3, p1

    .line 24
    invoke-direct/range {v2 .. v9}, Landroidx/compose/animation/d3;-><init>(JJLandroidx/compose/animation/core/z0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    const/16 v9, 0x6f

    .line 29
    move-object v6, v2

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 42
    return-object v0
.end method

.method public static final synthetic b()Landroidx/compose/animation/core/s2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/l0;->b:Landroidx/compose/animation/core/s2;

    .line 3
    return-object v0
.end method

.method public static b0(Landroidx/compose/animation/core/z0;JZILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 8

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/high16 p0, 0x43c80000    # 400.0f

    .line 7
    const/4 p5, 0x5

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, p0, v1, p5, v1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 16
    if-eqz p5, :cond_1

    .line 18
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 26
    move-result-wide v0

    .line 27
    const/16 v6, 0xe

    .line 29
    const/4 v7, 0x0

    .line 30
    const/high16 v2, 0x3f000000    # 0.5f

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 38
    move-result-wide p1

    .line 39
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 41
    if-eqz p4, :cond_2

    .line 43
    const/4 p3, 0x0

    .line 44
    :cond_2
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->a0(Landroidx/compose/animation/core/z0;JZ)Landroidx/compose/animation/p0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static final synthetic c()Landroidx/compose/animation/core/s2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/l0;->c:Landroidx/compose/animation/core/s2;

    .line 3
    return-object v0
.end method

.method public static final c0(Landroidx/compose/animation/n0;Landroidx/compose/animation/a3;)Landroidx/compose/animation/n0;
    .locals 10
    .param p0    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/a3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/animation/o0;

    .line 3
    new-instance v0, Landroidx/compose/animation/z2;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/animation/a3;->a()Landroidx/compose/animation/b3;

    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lkotlin/Pair;

    .line 11
    invoke-direct {v2, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    invoke-static {v2}, Lkotlin/collections/MapsKt;->k(Lkotlin/Pair;)Ljava/util/Map;

    .line 17
    move-result-object v7

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v8, 0x3f

    .line 26
    const/4 v9, 0x0

    .line 27
    invoke-direct/range {v0 .. v9}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 30
    invoke-direct {p0, v0}, Landroidx/compose/animation/o0;-><init>(Landroidx/compose/animation/z2;)V

    .line 33
    return-object p0
.end method

.method public static final synthetic d()Landroidx/compose/animation/core/s2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/l0;->d:Landroidx/compose/animation/core/s2;

    .line 3
    return-object v0
.end method

.method public static final d0(Landroidx/compose/animation/p0;Landroidx/compose/animation/a3;)Landroidx/compose/animation/p0;
    .locals 10
    .param p0    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/a3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/animation/q0;

    .line 3
    new-instance v0, Landroidx/compose/animation/z2;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/animation/a3;->a()Landroidx/compose/animation/b3;

    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lkotlin/Pair;

    .line 11
    invoke-direct {v2, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    invoke-static {v2}, Lkotlin/collections/MapsKt;->k(Lkotlin/Pair;)Ljava/util/Map;

    .line 17
    move-result-object v7

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v8, 0x3f

    .line 26
    const/4 v9, 0x0

    .line 27
    invoke-direct/range {v0 .. v9}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 30
    invoke-direct {p0, v0}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 33
    return-object p0
.end method

.method public static final synthetic e()Landroidx/compose/animation/core/s2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/l0;->e:Landroidx/compose/animation/core/s2;

    .line 3
    return-object v0
.end method

.method private static final f(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/y0;
    .locals 19
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xc6ab
        key = 0x264802d5
        startOffset = 0xb585
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/y0;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    move-object/from16 v3, p4

    .line 5
    move/from16 v7, p5

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const-string v1, "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:1052)"

    .line 15
    const v2, 0x264802d5

    .line 18
    const/4 v4, -0x1

    .line 19
    invoke-static {v2, v7, v4, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->l()Landroidx/compose/animation/u0;

    .line 29
    move-result-object v1

    .line 30
    const/4 v8, 0x1

    .line 31
    const/4 v9, 0x0

    .line 32
    if-nez v1, :cond_2

    .line 34
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->l()Landroidx/compose/animation/u0;

    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move v1, v9

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_0
    move v1, v8

    .line 48
    :goto_1
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 55
    move-result-object v2

    .line 56
    if-nez v2, :cond_4

    .line 58
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_3

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    move v10, v9

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    :goto_2
    move v10, v8

    .line 72
    :goto_3
    const/4 v11, 0x0

    .line 73
    if-eqz v1, :cond_6

    .line 75
    const v1, -0x29f458fd

    .line 78
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 81
    sget-object v1, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 83
    invoke-static {v1}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 90
    move-result-object v1

    .line 91
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 93
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 96
    move-result-object v4

    .line 97
    if-ne v1, v4, :cond_5

    .line 99
    new-instance v1, Ljava/lang/StringBuilder;

    .line 101
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    const-string v4, " alpha"

    .line 109
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    move-result-object v1

    .line 116
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 119
    :cond_5
    check-cast v1, Ljava/lang/String;

    .line 121
    and-int/lit8 v4, v7, 0xe

    .line 123
    or-int/lit16 v5, v4, 0x180

    .line 125
    const/4 v6, 0x0

    .line 126
    move-object v4, v3

    .line 127
    move-object v3, v1

    .line 128
    move-object/from16 v1, p0

    .line 130
    invoke-static/range {v1 .. v6}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 133
    move-result-object v2

    .line 134
    move-object v3, v4

    .line 135
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 138
    move-object v13, v2

    .line 139
    goto :goto_4

    .line 140
    :cond_6
    const v1, -0x29f1c318

    .line 143
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 146
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 149
    move-object v13, v11

    .line 150
    :goto_4
    if-eqz v10, :cond_8

    .line 152
    const v1, -0x29f0badd

    .line 155
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 158
    sget-object v1, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 160
    invoke-static {v1}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 163
    move-result-object v1

    .line 164
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 167
    move-result-object v2

    .line 168
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 170
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 173
    move-result-object v4

    .line 174
    if-ne v2, v4, :cond_7

    .line 176
    new-instance v2, Ljava/lang/StringBuilder;

    .line 178
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    const-string v0, " scale"

    .line 186
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    move-result-object v2

    .line 193
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 196
    :cond_7
    check-cast v2, Ljava/lang/String;

    .line 198
    and-int/lit8 v0, v7, 0xe

    .line 200
    or-int/lit16 v4, v0, 0x180

    .line 202
    const/4 v5, 0x0

    .line 203
    move-object/from16 v0, p0

    .line 205
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 208
    move-result-object v1

    .line 209
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 212
    move-object v14, v1

    .line 213
    goto :goto_5

    .line 214
    :cond_8
    const v0, -0x29ee24f8

    .line 217
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 220
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 223
    move-object v14, v11

    .line 224
    :goto_5
    if-eqz v10, :cond_9

    .line 226
    const v0, -0x29ecf5a0

    .line 229
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 232
    sget-object v1, Landroidx/compose/animation/l0;->a:Landroidx/compose/animation/core/b4;

    .line 234
    and-int/lit8 v0, v7, 0xe

    .line 236
    or-int/lit16 v4, v0, 0x180

    .line 238
    const/4 v5, 0x0

    .line 239
    const-string v2, "TransformOriginInterruptionHandling"

    .line 241
    move-object/from16 v0, p0

    .line 243
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 246
    move-result-object v11

    .line 247
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 250
    goto :goto_6

    .line 251
    :cond_9
    const v0, -0x29ea5478

    .line 254
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 257
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 260
    :goto_6
    invoke-interface {v3, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 263
    move-result v0

    .line 264
    and-int/lit8 v1, v7, 0x70

    .line 266
    xor-int/lit8 v1, v1, 0x30

    .line 268
    const/16 v2, 0x20

    .line 270
    if-le v1, v2, :cond_a

    .line 272
    move-object/from16 v1, p1

    .line 274
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 277
    move-result v4

    .line 278
    if-nez v4, :cond_b

    .line 280
    goto :goto_7

    .line 281
    :cond_a
    move-object/from16 v1, p1

    .line 283
    :goto_7
    and-int/lit8 v4, v7, 0x30

    .line 285
    if-ne v4, v2, :cond_c

    .line 287
    :cond_b
    move v2, v8

    .line 288
    goto :goto_8

    .line 289
    :cond_c
    move v2, v9

    .line 290
    :goto_8
    or-int/2addr v0, v2

    .line 291
    and-int/lit16 v2, v7, 0x380

    .line 293
    xor-int/lit16 v2, v2, 0x180

    .line 295
    const/16 v4, 0x100

    .line 297
    if-le v2, v4, :cond_d

    .line 299
    move-object/from16 v2, p2

    .line 301
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 304
    move-result v5

    .line 305
    if-nez v5, :cond_e

    .line 307
    goto :goto_9

    .line 308
    :cond_d
    move-object/from16 v2, p2

    .line 310
    :goto_9
    and-int/lit16 v5, v7, 0x180

    .line 312
    if-ne v5, v4, :cond_f

    .line 314
    :cond_e
    move v4, v8

    .line 315
    goto :goto_a

    .line 316
    :cond_f
    move v4, v9

    .line 317
    :goto_a
    or-int/2addr v0, v4

    .line 318
    invoke-interface {v3, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 321
    move-result v4

    .line 322
    or-int/2addr v0, v4

    .line 323
    and-int/lit8 v4, v7, 0xe

    .line 325
    xor-int/lit8 v4, v4, 0x6

    .line 327
    const/4 v5, 0x4

    .line 328
    move-object/from16 v15, p0

    .line 330
    if-le v4, v5, :cond_10

    .line 332
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 335
    move-result v4

    .line 336
    if-nez v4, :cond_12

    .line 338
    :cond_10
    and-int/lit8 v4, v7, 0x6

    .line 340
    if-ne v4, v5, :cond_11

    .line 342
    goto :goto_b

    .line 343
    :cond_11
    move v8, v9

    .line 344
    :cond_12
    :goto_b
    or-int/2addr v0, v8

    .line 345
    invoke-interface {v3, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 348
    move-result v4

    .line 349
    or-int/2addr v0, v4

    .line 350
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 353
    move-result-object v4

    .line 354
    if-nez v0, :cond_13

    .line 356
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 358
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 361
    move-result-object v0

    .line 362
    if-ne v4, v0, :cond_14

    .line 364
    :cond_13
    new-instance v12, Landroidx/compose/animation/k0;

    .line 366
    move-object/from16 v16, v1

    .line 368
    move-object/from16 v17, v2

    .line 370
    move-object/from16 v18, v11

    .line 372
    invoke-direct/range {v12 .. v18}, Landroidx/compose/animation/k0;-><init>(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/core/n3$a;)V

    .line 375
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 378
    move-object v4, v12

    .line 379
    :cond_14
    check-cast v4, Landroidx/compose/animation/y0;

    .line 381
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 384
    move-result v0

    .line 385
    if-eqz v0, :cond_15

    .line 387
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 390
    :cond_15
    return-object v4
.end method

.method private static final g(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/core/n3$a;)Lkotlin/jvm/functions/Function1;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 4
    new-instance v1, Landroidx/compose/animation/l0$c;

    .line 6
    invoke-direct {v1, p3, p4}, Landroidx/compose/animation/l0$c;-><init>(Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 9
    new-instance v2, Landroidx/compose/animation/l0$d;

    .line 11
    invoke-direct {v2, p3, p4}, Landroidx/compose/animation/l0$d;-><init>(Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 14
    invoke-virtual {p0, v1, v2}, Landroidx/compose/animation/core/n3$a;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/d9;

    .line 17
    move-result-object p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p0, v0

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    new-instance v1, Landroidx/compose/animation/l0$f;

    .line 24
    invoke-direct {v1, p3, p4}, Landroidx/compose/animation/l0$f;-><init>(Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 27
    new-instance v2, Landroidx/compose/animation/l0$g;

    .line 29
    invoke-direct {v2, p3, p4}, Landroidx/compose/animation/l0$g;-><init>(Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 32
    invoke-virtual {p1, v1, v2}, Landroidx/compose/animation/core/n3$a;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/d9;

    .line 35
    move-result-object p1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object p1, v0

    .line 38
    :goto_1
    invoke-virtual {p2}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    sget-object v1, Landroidx/compose/animation/i0;->PreEnter:Landroidx/compose/animation/i0;

    .line 44
    if-ne p2, v1, :cond_4

    .line 46
    invoke-virtual {p3}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 53
    move-result-object p2

    .line 54
    if-eqz p2, :cond_2

    .line 56
    :goto_2
    invoke-virtual {p2}, Landroidx/compose/animation/p1;->h()J

    .line 59
    move-result-wide v1

    .line 60
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/s5;->b(J)Landroidx/compose/ui/graphics/s5;

    .line 63
    move-result-object p2

    .line 64
    goto :goto_4

    .line 65
    :cond_2
    invoke-virtual {p4}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p2}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 72
    move-result-object p2

    .line 73
    if-eqz p2, :cond_3

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move-object p2, v0

    .line 77
    goto :goto_4

    .line 78
    :cond_4
    invoke-virtual {p4}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p2}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 85
    move-result-object p2

    .line 86
    if-eqz p2, :cond_5

    .line 88
    :goto_3
    invoke-virtual {p2}, Landroidx/compose/animation/p1;->h()J

    .line 91
    move-result-wide v1

    .line 92
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/s5;->b(J)Landroidx/compose/ui/graphics/s5;

    .line 95
    move-result-object p2

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    invoke-virtual {p3}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p2}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 104
    move-result-object p2

    .line 105
    if-eqz p2, :cond_3

    .line 107
    goto :goto_3

    .line 108
    :goto_4
    if-eqz p5, :cond_6

    .line 110
    sget-object v0, Landroidx/compose/animation/l0$h;->b:Landroidx/compose/animation/l0$h;

    .line 112
    new-instance v1, Landroidx/compose/animation/l0$i;

    .line 114
    invoke-direct {v1, p2, p3, p4}, Landroidx/compose/animation/l0$i;-><init>(Landroidx/compose/ui/graphics/s5;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 117
    invoke-virtual {p5, v0, v1}, Landroidx/compose/animation/core/n3$a;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/d9;

    .line 120
    move-result-object v0

    .line 121
    :cond_6
    new-instance p2, Landroidx/compose/animation/l0$e;

    .line 123
    invoke-direct {p2, p0, p1, v0}, Landroidx/compose/animation/l0$e;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V

    .line 126
    return-object p2
.end method

.method public static final h(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;
    .locals 19
    .param p0    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xad5f
        key = -0x7139cf46
        startOffset = 0xa1ed
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v6, p5

    .line 5
    move-object/from16 v3, p6

    .line 7
    move/from16 v7, p7

    .line 9
    and-int/lit8 v1, p8, 0x4

    .line 11
    const/4 v8, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    move v1, v8

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move/from16 v1, p3

    .line 18
    :goto_0
    and-int/lit8 v2, p8, 0x8

    .line 20
    if-eqz v2, :cond_2

    .line 22
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 28
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 31
    move-result-object v4

    .line 32
    if-ne v2, v4, :cond_1

    .line 34
    sget-object v2, Landroidx/compose/animation/l0$j;->b:Landroidx/compose/animation/l0$j;

    .line 36
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 39
    :cond_1
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 41
    move-object v9, v2

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v9, p4

    .line 45
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_3

    .line 51
    const-string v2, "androidx.compose.animation.createModifier (EnterExitTransition.kt:933)"

    .line 53
    const v4, -0x7139cf46

    .line 56
    const/4 v5, -0x1

    .line 57
    invoke-static {v4, v7, v5, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 60
    :cond_3
    if-eqz v1, :cond_4

    .line 62
    const v2, -0xa02f487

    .line 65
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 68
    and-int/lit8 v2, v7, 0x7e

    .line 70
    move-object/from16 v4, p1

    .line 72
    invoke-static {v0, v4, v3, v2}, Landroidx/compose/animation/l0;->S(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/n0;

    .line 75
    move-result-object v2

    .line 76
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 79
    move-object v10, v2

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move-object/from16 v4, p1

    .line 83
    const v2, -0xa02f001

    .line 86
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 89
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 92
    move-object v10, v4

    .line 93
    :goto_2
    if-eqz v1, :cond_5

    .line 95
    const v1, -0xa02e94a

    .line 98
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 101
    and-int/lit8 v1, v7, 0xe

    .line 103
    shr-int/lit8 v2, v7, 0x3

    .line 105
    and-int/lit8 v2, v2, 0x70

    .line 107
    or-int/2addr v1, v2

    .line 108
    move-object/from16 v2, p2

    .line 110
    invoke-static {v0, v2, v3, v1}, Landroidx/compose/animation/l0;->V(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/p0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/p0;

    .line 113
    move-result-object v1

    .line 114
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 117
    move-object v11, v1

    .line 118
    goto :goto_3

    .line 119
    :cond_5
    move-object/from16 v2, p2

    .line 121
    const v1, -0xa02e522

    .line 124
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 127
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 130
    move-object v11, v2

    .line 131
    :goto_3
    invoke-virtual {v10}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 138
    move-result-object v1

    .line 139
    const/4 v12, 0x0

    .line 140
    if-nez v1, :cond_7

    .line 142
    invoke-virtual {v11}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 149
    move-result-object v1

    .line 150
    if-eqz v1, :cond_6

    .line 152
    goto :goto_4

    .line 153
    :cond_6
    move v13, v12

    .line 154
    goto :goto_5

    .line 155
    :cond_7
    :goto_4
    move v13, v8

    .line 156
    :goto_5
    invoke-virtual {v10}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->o()Landroidx/compose/animation/q2;

    .line 163
    move-result-object v1

    .line 164
    if-nez v1, :cond_9

    .line 166
    invoke-virtual {v11}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->o()Landroidx/compose/animation/q2;

    .line 173
    move-result-object v1

    .line 174
    if-eqz v1, :cond_8

    .line 176
    goto :goto_6

    .line 177
    :cond_8
    move v1, v12

    .line 178
    goto :goto_7

    .line 179
    :cond_9
    :goto_6
    move v1, v8

    .line 180
    :goto_7
    invoke-virtual {v10}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v2}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 187
    move-result-object v2

    .line 188
    if-nez v2, :cond_b

    .line 190
    invoke-virtual {v11}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v2}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 197
    move-result-object v2

    .line 198
    if-eqz v2, :cond_a

    .line 200
    goto :goto_8

    .line 201
    :cond_a
    move v14, v12

    .line 202
    goto :goto_9

    .line 203
    :cond_b
    :goto_8
    move v14, v8

    .line 204
    :goto_9
    const/4 v15, 0x0

    .line 205
    if-eqz v1, :cond_d

    .line 207
    const v1, -0x3654347f

    .line 210
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 213
    sget-object v1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 215
    invoke-static {v1}, Landroidx/compose/animation/core/v4;->N(Landroidx/compose/ui/unit/r$a;)Landroidx/compose/animation/core/b4;

    .line 218
    move-result-object v1

    .line 219
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 222
    move-result-object v2

    .line 223
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 225
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 228
    move-result-object v4

    .line 229
    if-ne v2, v4, :cond_c

    .line 231
    new-instance v2, Ljava/lang/StringBuilder;

    .line 233
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    const-string v4, " slide"

    .line 241
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    move-result-object v2

    .line 248
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 251
    :cond_c
    check-cast v2, Ljava/lang/String;

    .line 253
    and-int/lit8 v4, v7, 0xe

    .line 255
    or-int/lit16 v4, v4, 0x180

    .line 257
    const/4 v5, 0x0

    .line 258
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 261
    move-result-object v1

    .line 262
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 265
    move-object/from16 v16, v1

    .line 267
    goto :goto_a

    .line 268
    :cond_d
    const v0, -0x36529734    # -1420569.5f

    .line 271
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 274
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 277
    move-object/from16 v16, v15

    .line 279
    :goto_a
    if-eqz v14, :cond_f

    .line 281
    const v0, -0x365130a5

    .line 284
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 287
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 289
    invoke-static {v0}, Landroidx/compose/animation/core/v4;->O(Landroidx/compose/ui/unit/v$a;)Landroidx/compose/animation/core/b4;

    .line 292
    move-result-object v1

    .line 293
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 296
    move-result-object v0

    .line 297
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 299
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 302
    move-result-object v2

    .line 303
    if-ne v0, v2, :cond_e

    .line 305
    new-instance v0, Ljava/lang/StringBuilder;

    .line 307
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 310
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    const-string v2, " shrink/expand"

    .line 315
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    move-result-object v0

    .line 322
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 325
    :cond_e
    move-object v2, v0

    .line 326
    check-cast v2, Ljava/lang/String;

    .line 328
    and-int/lit8 v0, v7, 0xe

    .line 330
    or-int/lit16 v4, v0, 0x180

    .line 332
    const/4 v5, 0x0

    .line 333
    move-object/from16 v0, p0

    .line 335
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 338
    move-result-object v1

    .line 339
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 342
    move-object/from16 v17, v1

    .line 344
    goto :goto_b

    .line 345
    :cond_f
    const v0, -0x364f7fbd

    .line 348
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 351
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 354
    move-object/from16 v17, v15

    .line 356
    :goto_b
    if-eqz v14, :cond_11

    .line 358
    const v0, -0x364e6023

    .line 361
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 364
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 366
    invoke-static {v0}, Landroidx/compose/animation/core/v4;->N(Landroidx/compose/ui/unit/r$a;)Landroidx/compose/animation/core/b4;

    .line 369
    move-result-object v1

    .line 370
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 373
    move-result-object v0

    .line 374
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 376
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 379
    move-result-object v2

    .line 380
    if-ne v0, v2, :cond_10

    .line 382
    new-instance v0, Ljava/lang/StringBuilder;

    .line 384
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 387
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    const-string v2, " InterruptionHandlingOffset"

    .line 392
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    move-result-object v0

    .line 399
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 402
    :cond_10
    move-object v2, v0

    .line 403
    check-cast v2, Ljava/lang/String;

    .line 405
    and-int/lit8 v0, v7, 0xe

    .line 407
    or-int/lit16 v4, v0, 0x180

    .line 409
    const/4 v5, 0x0

    .line 410
    move-object/from16 v0, p0

    .line 412
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 415
    move-result-object v1

    .line 416
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 419
    move-object/from16 v18, v1

    .line 421
    goto :goto_c

    .line 422
    :cond_11
    const v0, -0x364bc67d

    .line 425
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 428
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 431
    move-object/from16 v18, v15

    .line 433
    :goto_c
    invoke-virtual {v10}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 436
    move-result-object v0

    .line 437
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 440
    move-result-object v0

    .line 441
    if-eqz v0, :cond_12

    .line 443
    invoke-virtual {v0}, Landroidx/compose/animation/b0;->i()Z

    .line 446
    move-result v0

    .line 447
    if-nez v0, :cond_12

    .line 449
    goto :goto_d

    .line 450
    :cond_12
    invoke-virtual {v11}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 453
    move-result-object v0

    .line 454
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 457
    move-result-object v0

    .line 458
    if-eqz v0, :cond_13

    .line 460
    invoke-virtual {v0}, Landroidx/compose/animation/b0;->i()Z

    .line 463
    move-result v0

    .line 464
    if-nez v0, :cond_13

    .line 466
    goto :goto_d

    .line 467
    :cond_13
    if-nez v14, :cond_14

    .line 469
    :goto_d
    move v14, v8

    .line 470
    goto :goto_e

    .line 471
    :cond_14
    move v14, v12

    .line 472
    :goto_e
    invoke-virtual {v10}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 475
    move-result-object v0

    .line 476
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 479
    move-result-object v0

    .line 480
    if-eqz v0, :cond_15

    .line 482
    invoke-virtual {v0}, Landroidx/compose/animation/d3;->h()J

    .line 485
    move-result-wide v0

    .line 486
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 489
    move-result-object v0

    .line 490
    if-nez v0, :cond_1a

    .line 492
    :cond_15
    invoke-virtual {v10}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 495
    move-result-object v0

    .line 496
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 499
    move-result-object v0

    .line 500
    if-eqz v0, :cond_16

    .line 502
    invoke-virtual {v0}, Landroidx/compose/animation/d3;->j()J

    .line 505
    move-result-wide v0

    .line 506
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 509
    move-result-object v0

    .line 510
    goto :goto_10

    .line 511
    :cond_16
    invoke-virtual {v11}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 514
    move-result-object v0

    .line 515
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 518
    move-result-object v0

    .line 519
    if-eqz v0, :cond_17

    .line 521
    invoke-virtual {v0}, Landroidx/compose/animation/d3;->h()J

    .line 524
    move-result-wide v0

    .line 525
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 528
    move-result-object v0

    .line 529
    goto :goto_f

    .line 530
    :cond_17
    move-object v0, v15

    .line 531
    :goto_f
    if-nez v0, :cond_1a

    .line 533
    invoke-virtual {v11}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 536
    move-result-object v0

    .line 537
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 540
    move-result-object v0

    .line 541
    if-eqz v0, :cond_18

    .line 543
    invoke-virtual {v0}, Landroidx/compose/animation/d3;->j()J

    .line 546
    move-result-wide v0

    .line 547
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 550
    move-result-object v15

    .line 551
    :cond_18
    if-nez v15, :cond_19

    .line 553
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 555
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 558
    move-result-object v0

    .line 559
    goto :goto_10

    .line 560
    :cond_19
    move-object v0, v15

    .line 561
    :cond_1a
    :goto_10
    if-eqz v13, :cond_1c

    .line 563
    const v1, -0x3643bdf3

    .line 566
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 569
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 571
    invoke-static {v1}, Landroidx/compose/animation/c0;->a(Landroidx/compose/ui/graphics/h2$a;)Lkotlin/jvm/functions/Function1;

    .line 574
    move-result-object v1

    .line 575
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 578
    move-result-object v0

    .line 579
    move-object v1, v0

    .line 580
    check-cast v1, Landroidx/compose/animation/core/b4;

    .line 582
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 585
    move-result-object v0

    .line 586
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 588
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 591
    move-result-object v2

    .line 592
    if-ne v0, v2, :cond_1b

    .line 594
    new-instance v0, Ljava/lang/StringBuilder;

    .line 596
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 599
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 602
    const-string v2, " veil"

    .line 604
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 610
    move-result-object v0

    .line 611
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 614
    :cond_1b
    move-object v2, v0

    .line 615
    check-cast v2, Ljava/lang/String;

    .line 617
    and-int/lit8 v0, v7, 0xe

    .line 619
    or-int/lit16 v4, v0, 0x180

    .line 621
    const/4 v5, 0x0

    .line 622
    move-object/from16 v0, p0

    .line 624
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 627
    move-result-object v1

    .line 628
    new-instance v2, Landroidx/compose/animation/e3;

    .line 630
    invoke-direct {v2, v0, v1, v10, v11}, Landroidx/compose/animation/e3;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V

    .line 633
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 636
    :goto_11
    move-object v13, v2

    .line 637
    goto :goto_12

    .line 638
    :cond_1c
    move-object/from16 v0, p0

    .line 640
    const v1, -0x363f7c78    # -1577073.0f

    .line 643
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 646
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 649
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 651
    goto :goto_11

    .line 652
    :goto_12
    invoke-virtual {v10}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 655
    move-result-object v1

    .line 656
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 659
    move-result-object v1

    .line 660
    if-eqz v1, :cond_1d

    .line 662
    :goto_13
    invoke-virtual {v1}, Landroidx/compose/animation/d3;->i()Z

    .line 665
    move-result v1

    .line 666
    move v15, v1

    .line 667
    goto :goto_14

    .line 668
    :cond_1d
    invoke-virtual {v11}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 671
    move-result-object v1

    .line 672
    invoke-virtual {v1}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 675
    move-result-object v1

    .line 676
    if-eqz v1, :cond_1e

    .line 678
    goto :goto_13

    .line 679
    :cond_1e
    move v15, v12

    .line 680
    :goto_14
    and-int/lit8 v1, v7, 0xe

    .line 682
    shr-int/lit8 v2, v7, 0x6

    .line 684
    and-int/lit16 v2, v2, 0x1c00

    .line 686
    or-int v5, v1, v2

    .line 688
    move-object v4, v3

    .line 689
    move-object v3, v6

    .line 690
    move-object v1, v10

    .line 691
    move-object v2, v11

    .line 692
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/l0;->f(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/y0;

    .line 695
    move-result-object v3

    .line 696
    if-eqz v15, :cond_1f

    .line 698
    move-object v0, v13

    .line 699
    goto :goto_15

    .line 700
    :cond_1f
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 702
    :goto_15
    sget-object v10, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 704
    invoke-interface {v4, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 707
    move-result v5

    .line 708
    const v6, 0xe000

    .line 711
    and-int/2addr v6, v7

    .line 712
    xor-int/lit16 v6, v6, 0x6000

    .line 714
    const/16 v11, 0x4000

    .line 716
    if-le v6, v11, :cond_20

    .line 718
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 721
    move-result v6

    .line 722
    if-nez v6, :cond_22

    .line 724
    :cond_20
    and-int/lit16 v6, v7, 0x6000

    .line 726
    if-ne v6, v11, :cond_21

    .line 728
    goto :goto_16

    .line 729
    :cond_21
    move v8, v12

    .line 730
    :cond_22
    :goto_16
    or-int/2addr v5, v8

    .line 731
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 734
    move-result-object v6

    .line 735
    if-nez v5, :cond_23

    .line 737
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 739
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 742
    move-result-object v5

    .line 743
    if-ne v6, v5, :cond_24

    .line 745
    :cond_23
    new-instance v6, Landroidx/compose/animation/l0$k;

    .line 747
    invoke-direct {v6, v14, v9}, Landroidx/compose/animation/l0$k;-><init>(ZLkotlin/jvm/functions/Function0;)V

    .line 750
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 753
    :cond_24
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 755
    invoke-static {v10, v6}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 758
    move-result-object v4

    .line 759
    invoke-interface {v0, v4}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 762
    move-result-object v11

    .line 763
    new-instance v0, Landroidx/compose/animation/j0;

    .line 765
    move-object v5, v1

    .line 766
    move-object v6, v2

    .line 767
    move-object v8, v3

    .line 768
    move-object v7, v9

    .line 769
    move-object/from16 v4, v16

    .line 771
    move-object/from16 v2, v17

    .line 773
    move-object/from16 v3, v18

    .line 775
    move-object/from16 v1, p0

    .line 777
    invoke-direct/range {v0 .. v8}, Landroidx/compose/animation/j0;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/y0;)V

    .line 780
    invoke-interface {v11, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 783
    move-result-object v0

    .line 784
    if-nez v15, :cond_25

    .line 786
    goto :goto_17

    .line 787
    :cond_25
    move-object v13, v10

    .line 788
    :goto_17
    invoke-interface {v0, v13}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 791
    move-result-object v0

    .line 792
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 795
    move-result v1

    .line 796
    if-eqz v1, :cond_26

    .line 798
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 801
    :cond_26
    return-object v0
.end method

.method public static final i(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
            ">;",
            "Landroidx/compose/ui/e$b;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/animation/l0;->Q(Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroidx/compose/animation/l0$m;

    .line 7
    invoke-direct {v0, p3}, Landroidx/compose/animation/l0$m;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/animation/l0;->k(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p5, :cond_0

    .line 6
    sget-object p0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 8
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->e(Landroidx/compose/ui/unit/v$a;)J

    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 15
    move-result-object p0

    .line 16
    const/4 p5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/high16 v2, 0x43c80000    # 400.0f

    .line 20
    invoke-static {v1, v2, p0, v0, p5}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 26
    if-eqz p5, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->s()Landroidx/compose/ui/e$b;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 36
    if-eqz p5, :cond_2

    .line 38
    move p2, v0

    .line 39
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 41
    if-eqz p4, :cond_3

    .line 43
    sget-object p3, Landroidx/compose/animation/l0$l;->b:Landroidx/compose/animation/l0$l;

    .line 45
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->i(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static final k(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
            ">;",
            "Landroidx/compose/ui/e;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/ui/unit/v;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/o0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v4, Landroidx/compose/animation/b0;

    .line 7
    invoke-direct {v4, p1, p3, p0, p2}, Landroidx/compose/animation/b0;-><init>(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;Z)V

    .line 10
    const/16 v9, 0x7b

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    invoke-direct {v0, v1}, Landroidx/compose/animation/o0;-><init>(Landroidx/compose/animation/z2;)V

    .line 25
    return-object v0
.end method

.method public static synthetic l(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p5, :cond_0

    .line 6
    sget-object p0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 8
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->e(Landroidx/compose/ui/unit/v$a;)J

    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 15
    move-result-object p0

    .line 16
    const/4 p5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/high16 v2, 0x43c80000    # 400.0f

    .line 20
    invoke-static {v1, v2, p0, v0, p5}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 26
    if-eqz p5, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->e()Landroidx/compose/ui/e;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 36
    if-eqz p5, :cond_2

    .line 38
    move p2, v0

    .line 39
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 41
    if-eqz p4, :cond_3

    .line 43
    sget-object p3, Landroidx/compose/animation/l0$n;->b:Landroidx/compose/animation/l0$n;

    .line 45
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->k(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static final m(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
            ">;",
            "Landroidx/compose/ui/e$c;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/animation/l0;->R(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroidx/compose/animation/l0$p;

    .line 7
    invoke-direct {v0, p3}, Landroidx/compose/animation/l0$p;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/animation/l0;->k(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p5, :cond_0

    .line 6
    sget-object p0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 8
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->e(Landroidx/compose/ui/unit/v$a;)J

    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 15
    move-result-object p0

    .line 16
    const/4 p5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/high16 v2, 0x43c80000    # 400.0f

    .line 20
    invoke-static {v1, v2, p0, v0, p5}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 26
    if-eqz p5, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->a()Landroidx/compose/ui/e$c;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 36
    if-eqz p5, :cond_2

    .line 38
    move p2, v0

    .line 39
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 41
    if-eqz p4, :cond_3

    .line 43
    sget-object p3, Landroidx/compose/animation/l0$o;->b:Landroidx/compose/animation/l0$o;

    .line 45
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->m(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static final o(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/n0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;F)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/o0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v2, Landroidx/compose/animation/u0;

    .line 7
    invoke-direct {v2, p1, p0}, Landroidx/compose/animation/u0;-><init>(FLandroidx/compose/animation/core/z0;)V

    .line 10
    const/16 v9, 0x7e

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    invoke-direct {v0, v1}, Landroidx/compose/animation/o0;-><init>(Landroidx/compose/animation/z2;)V

    .line 25
    return-object v0
.end method

.method public static synthetic p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 6
    const/high16 p0, 0x43c80000    # 400.0f

    .line 8
    const/4 p3, 0x5

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, p0, v1, p3, v1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 16
    if-eqz p2, :cond_1

    .line 18
    move p1, v0

    .line 19
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->o(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/n0;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final q(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/p0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;F)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/q0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v2, Landroidx/compose/animation/u0;

    .line 7
    invoke-direct {v2, p1, p0}, Landroidx/compose/animation/u0;-><init>(FLandroidx/compose/animation/core/z0;)V

    .line 10
    const/16 v9, 0x7e

    .line 12
    const/4 v10, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 25
    return-object v0
.end method

.method public static synthetic r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 6
    const/high16 p0, 0x43c80000    # 400.0f

    .line 8
    const/4 p3, 0x5

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, p0, v1, p3, v1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 16
    if-eqz p2, :cond_1

    .line 18
    move p1, v0

    .line 19
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/animation/l0;->q(Landroidx/compose/animation/core/z0;F)Landroidx/compose/animation/p0;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final s(Landroidx/compose/animation/n0;Landroidx/compose/animation/b3;)Landroidx/compose/animation/a3;
    .locals 0
    .param p0    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/b3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/compose/animation/a3;",
            ">(",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/b3<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/animation/z2;->k()Ljava/util/Map;

    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    instance-of p1, p0, Landroidx/compose/animation/a3;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    check-cast p0, Landroidx/compose/animation/a3;

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public static final t(Landroidx/compose/animation/p0;Landroidx/compose/animation/b3;)Landroidx/compose/animation/a3;
    .locals 0
    .param p0    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/b3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/compose/animation/a3;",
            ">(",
            "Landroidx/compose/animation/p0;",
            "Landroidx/compose/animation/b3<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/animation/z2;->k()Ljava/util/Map;

    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    instance-of p1, p0, Landroidx/compose/animation/a3;

    .line 15
    if-eqz p1, :cond_0

    .line 17
    check-cast p0, Landroidx/compose/animation/a3;

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public static final u(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/n0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;FJ)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/o0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v2, Landroidx/compose/animation/p1;

    .line 7
    const/4 v7, 0x0

    .line 8
    move-object v6, p0

    .line 9
    move v3, p1

    .line 10
    move-wide v4, p2

    .line 11
    invoke-direct/range {v2 .. v7}, Landroidx/compose/animation/p1;-><init>(FJLandroidx/compose/animation/core/z0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    const/16 v9, 0x77

    .line 16
    const/4 v10, 0x0

    .line 17
    move-object v5, v2

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    invoke-direct {v0, v1}, Landroidx/compose/animation/o0;-><init>(Landroidx/compose/animation/z2;)V

    .line 30
    return-object v0
.end method

.method public static v(Landroidx/compose/animation/core/z0;FJILjava/lang/Object;)Landroidx/compose/animation/n0;
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    const/high16 p0, 0x43c80000    # 400.0f

    .line 8
    const/4 p5, 0x5

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, p0, v1, p5, v1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 16
    if-eqz p5, :cond_1

    .line 18
    move p1, v0

    .line 19
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 21
    if-eqz p4, :cond_2

    .line 23
    sget-object p2, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 31
    move-result-wide p2

    .line 32
    :cond_2
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->u(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/n0;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static final w(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/p0;
    .locals 11
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;FJ)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/q0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    new-instance v2, Landroidx/compose/animation/p1;

    .line 7
    const/4 v7, 0x0

    .line 8
    move-object v6, p0

    .line 9
    move v3, p1

    .line 10
    move-wide v4, p2

    .line 11
    invoke-direct/range {v2 .. v7}, Landroidx/compose/animation/p1;-><init>(FJLandroidx/compose/animation/core/z0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    const/16 v9, 0x77

    .line 16
    const/4 v10, 0x0

    .line 17
    move-object v5, v2

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 30
    return-object v0
.end method

.method public static x(Landroidx/compose/animation/core/z0;FJILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    const/high16 p0, 0x43c80000    # 400.0f

    .line 8
    const/4 p5, 0x5

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, p0, v1, p5, v1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 16
    if-eqz p5, :cond_1

    .line 18
    move p1, v0

    .line 19
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 21
    if-eqz p4, :cond_2

    .line 23
    sget-object p2, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 31
    move-result-wide p2

    .line 32
    :cond_2
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->w(Landroidx/compose/animation/core/z0;FJ)Landroidx/compose/animation/p0;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static final y(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;
    .locals 1
    .param p0    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
            ">;",
            "Landroidx/compose/ui/e$b;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/animation/l0;->Q(Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroidx/compose/animation/l0$r;

    .line 7
    invoke-direct {v0, p3}, Landroidx/compose/animation/l0$r;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-static {p0, p1, p2, v0}, Landroidx/compose/animation/l0;->A(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic z(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p5, :cond_0

    .line 6
    sget-object p0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 8
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->e(Landroidx/compose/ui/unit/v$a;)J

    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 15
    move-result-object p0

    .line 16
    const/4 p5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/high16 v2, 0x43c80000    # 400.0f

    .line 20
    invoke-static {v1, v2, p0, v0, p5}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 23
    move-result-object p0

    .line 24
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 26
    if-eqz p5, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->s()Landroidx/compose/ui/e$b;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 36
    if-eqz p5, :cond_2

    .line 38
    move p2, v0

    .line 39
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 41
    if-eqz p4, :cond_3

    .line 43
    sget-object p3, Landroidx/compose/animation/l0$q;->b:Landroidx/compose/animation/l0$q;

    .line 45
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/l0;->y(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method
