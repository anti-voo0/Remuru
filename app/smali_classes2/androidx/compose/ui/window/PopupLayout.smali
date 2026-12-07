.class public final Landroidx/compose/ui/window/PopupLayout;
.super Landroidx/compose/ui/platform/AbstractComposeView;
.source "AndroidPopup.android.kt"

# interfaces
.implements Landroidx/compose/ui/platform/o5;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ViewConstructor"
    }
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/window/PopupLayout$c;,
        Landroidx/compose/ui/window/PopupLayout$e;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,1140:1\n118#2:1141\n1#3:1142\n85#4:1143\n117#4,2:1144\n85#4:1146\n117#4,2:1147\n85#4:1149\n85#4:1150\n117#4,2:1151\n65#5:1153\n69#5:1160\n60#6:1154\n70#6:1161\n80#6:1163\n80#6:1165\n85#6:1167\n90#6:1169\n23#7,5:1155\n32#8:1162\n30#9:1164\n54#10:1166\n59#10:1168\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n*L\n642#1:1141\n631#1:1143\n631#1:1144,2\n632#1:1146\n632#1:1147,2\n636#1:1149\n699#1:1150\n699#1:1151,2\n888#1:1153\n888#1:1160\n888#1:1154\n888#1:1161\n888#1:1163\n902#1:1165\n926#1:1167\n926#1:1169\n888#1:1155,5\n888#1:1162\n902#1:1164\n926#1:1166\n926#1:1168\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0011\u0008\u0001\u0018\u0000 \u00ab\u00012\u00020\u00012\u00020\u0002:\u0002\u00a8\u0001BY\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\r\u0010\'\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\'\u0010\u0019J(\u0010,\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0008*\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u00080\u0010\u0019J\u000f\u00101\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u00081\u0010\u0019J\u001f\u00105\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0010\u00a2\u0006\u0004\u00085\u00106J7\u0010<\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u0002022\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u0002022\u0006\u0010;\u001a\u000202H\u0010\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010@\u001a\u00020\u00122\u0006\u0010?\u001a\u00020>H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ5\u0010B\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008B\u0010CJ\u0015\u0010F\u001a\u00020\u00042\u0006\u0010E\u001a\u00020D\u00a2\u0006\u0004\u0008F\u0010GJ\r\u0010H\u001a\u00020\u0004\u00a2\u0006\u0004\u0008H\u0010\u0019J\u000f\u0010I\u001a\u00020\u0004H\u0001\u00a2\u0006\u0004\u0008I\u0010\u0019J\r\u0010J\u001a\u00020\u0004\u00a2\u0006\u0004\u0008J\u0010\u0019J\r\u0010K\u001a\u00020\u0004\u00a2\u0006\u0004\u0008K\u0010\u0019J\u0019\u0010M\u001a\u00020\u00122\u0008\u0010?\u001a\u0004\u0018\u00010LH\u0016\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010O\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u000202H\u0016\u00a2\u0006\u0004\u0008O\u0010PR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\"\u0010\t\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010V\u001a\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008]\u0010,R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR \u0010h\u001a\u00020!8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008d\u0010e\u0012\u0004\u0008g\u0010\u0019\u001a\u0004\u0008f\u0010#R\"\u0010o\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008i\u0010j\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010nR\"\u0010u\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008p\u0010q\u001a\u0004\u0008r\u0010s\"\u0004\u0008t\u0010 R/\u0010~\u001a\u0004\u0018\u00010v2\u0008\u0010w\u001a\u0004\u0018\u00010v8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008x\u0010y\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010}R1\u0010E\u001a\u0004\u0018\u00010D2\u0008\u0010w\u001a\u0004\u0018\u00010D8B@BX\u0082\u008e\u0002\u00a2\u0006\u0014\n\u0004\u0008<\u0010y\u001a\u0005\u0008\u007f\u0010\u0080\u0001\"\u0005\u0008\u0081\u0001\u0010GR\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u00085\u0010\u0082\u0001R \u0010\u0088\u0001\u001a\u00020\u00128FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u0084\u0001\u0010\u0085\u0001\u001a\u0006\u0008\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0093\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001RF\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0008*2\u0011\u0010w\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0008*8B@BX\u0082\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u009f\u0001\u0010y\u001a\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\"\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R(\u0010\u00a5\u0001\u001a\u00020\u00122\u0007\u0010\u00a4\u0001\u001a\u00020\u00128\u0014@RX\u0094\u000e\u00a2\u0006\u000e\n\u0005\u0008\u008b\u0001\u0010,\u001a\u0005\u0008i\u0010\u0087\u0001R\u0018\u0010\u00a7\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a6\u0001\u0010\u0093\u0001R\u0017\u0010\u00aa\u0001\u001a\u00020\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001\u00a8\u0006\u00ac\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/window/PopupLayout;",
        "Landroidx/compose/ui/platform/AbstractComposeView;",
        "Landroidx/compose/ui/platform/o5;",
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "Landroidx/compose/ui/window/w;",
        "properties",
        "",
        "testTag",
        "Landroid/view/View;",
        "composeView",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/window/v;",
        "initialPositionProvider",
        "Ljava/util/UUID;",
        "popupId",
        "",
        "isNested",
        "Landroidx/compose/ui/window/p;",
        "popupLayoutHelper",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;ZLandroidx/compose/ui/window/p;)V",
        "W",
        "()V",
        "X",
        "l0",
        "(Landroidx/compose/ui/window/w;)V",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "h0",
        "(Landroidx/compose/ui/unit/x;)V",
        "Landroid/view/WindowManager$LayoutParams;",
        "K",
        "()Landroid/view/WindowManager$LayoutParams;",
        "Landroidx/compose/ui/unit/t;",
        "O",
        "()Landroidx/compose/ui/unit/t;",
        "g0",
        "Landroidx/compose/runtime/m0;",
        "parent",
        "Landroidx/compose/runtime/q;",
        "content",
        "Z",
        "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V",
        "f",
        "(Landroidx/compose/runtime/h0;I)V",
        "onAttachedToWindow",
        "onDetachedFromWindow",
        "",
        "widthMeasureSpec",
        "heightMeasureSpec",
        "w",
        "(II)V",
        "changed",
        "left",
        "top",
        "right",
        "bottom",
        "v",
        "(ZIIII)V",
        "Landroid/view/KeyEvent;",
        "event",
        "dispatchKeyEvent",
        "(Landroid/view/KeyEvent;)Z",
        "i0",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V",
        "Landroidx/compose/ui/layout/j0;",
        "parentLayoutCoordinates",
        "k0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Y",
        "j0",
        "m0",
        "L",
        "Landroid/view/MotionEvent;",
        "onTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "setLayoutDirection",
        "(I)V",
        "k",
        "Lkotlin/jvm/functions/Function0;",
        "l",
        "Landroidx/compose/ui/window/w;",
        "m",
        "Ljava/lang/String;",
        "V",
        "()Ljava/lang/String;",
        "f0",
        "(Ljava/lang/String;)V",
        "n",
        "Landroid/view/View;",
        "o",
        "p",
        "Landroidx/compose/ui/window/p;",
        "Landroid/view/WindowManager;",
        "q",
        "Landroid/view/WindowManager;",
        "windowManager",
        "r",
        "Landroid/view/WindowManager$LayoutParams;",
        "P",
        "Q",
        "params",
        "s",
        "Landroidx/compose/ui/window/v;",
        "U",
        "()Landroidx/compose/ui/window/v;",
        "e0",
        "(Landroidx/compose/ui/window/v;)V",
        "positionProvider",
        "t",
        "Landroidx/compose/ui/unit/x;",
        "S",
        "()Landroidx/compose/ui/unit/x;",
        "c0",
        "parentLayoutDirection",
        "Landroidx/compose/ui/unit/v;",
        "<set-?>",
        "u",
        "Landroidx/compose/runtime/e5;",
        "T",
        "()Landroidx/compose/ui/unit/v;",
        "d0",
        "(Landroidx/compose/ui/unit/v;)V",
        "popupContentSize",
        "R",
        "()Landroidx/compose/ui/layout/j0;",
        "b0",
        "Landroidx/compose/ui/unit/t;",
        "parentBounds",
        "x",
        "Landroidx/compose/runtime/d9;",
        "M",
        "()Z",
        "canCalculatePosition",
        "Landroidx/compose/ui/unit/i;",
        "y",
        "F",
        "maxSupportedElevation",
        "Landroid/graphics/Rect;",
        "z",
        "Landroid/graphics/Rect;",
        "previousWindowVisibleFrame",
        "",
        "A",
        "[I",
        "parentLocationOnScreen",
        "B",
        "parentLocationInWindow",
        "Landroidx/compose/runtime/snapshots/q0;",
        "C",
        "Landroidx/compose/runtime/snapshots/q0;",
        "snapshotStateObserver",
        "",
        "D",
        "Ljava/lang/Object;",
        "backCallback",
        "E",
        "N",
        "()Lkotlin/jvm/functions/Function2;",
        "a0",
        "(Lkotlin/jvm/functions/Function2;)V",
        "value",
        "shouldCreateCompositionOnAttachedToWindow",
        "G",
        "locationOnScreen",
        "c",
        "()Landroidx/compose/ui/platform/AbstractComposeView;",
        "subCompositionView",
        "H",
        "ui"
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
        "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,1140:1\n118#2:1141\n1#3:1142\n85#4:1143\n117#4,2:1144\n85#4:1146\n117#4,2:1147\n85#4:1149\n85#4:1150\n117#4,2:1151\n65#5:1153\n69#5:1160\n60#6:1154\n70#6:1161\n80#6:1163\n80#6:1165\n85#6:1167\n90#6:1169\n23#7,5:1155\n32#8:1162\n30#9:1164\n54#10:1166\n59#10:1168\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n*L\n642#1:1141\n631#1:1143\n631#1:1144,2\n632#1:1146\n632#1:1147,2\n636#1:1149\n699#1:1150\n699#1:1151,2\n888#1:1153\n888#1:1160\n888#1:1154\n888#1:1161\n888#1:1163\n902#1:1165\n926#1:1167\n926#1:1169\n888#1:1155,5\n888#1:1162\n902#1:1164\n926#1:1166\n926#1:1168\n*E\n"
    }
.end annotation


# static fields
.field private static final H:Landroidx/compose/ui/window/PopupLayout$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final I:I = 0x8

.field private static final L:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/window/PopupLayout;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final A:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final B:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final C:Landroidx/compose/runtime/snapshots/q0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private D:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final E:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private F:Z

.field private final G:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Lkotlin/jvm/functions/Function0;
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

.field private l:Landroidx/compose/ui/window/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Z

.field private final p:Landroidx/compose/ui/window/p;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroid/view/WindowManager;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroid/view/WindowManager$LayoutParams;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/window/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/unit/t;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final x:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:F

.field private final z:Landroid/graphics/Rect;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/window/PopupLayout$c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/window/PopupLayout;->H:Landroidx/compose/ui/window/PopupLayout$c;

    .line 8
    sget-object v0, Landroidx/compose/ui/window/PopupLayout$b;->b:Landroidx/compose/ui/window/PopupLayout$b;

    .line 10
    sput-object v0, Landroidx/compose/ui/window/PopupLayout;->L:Lkotlin/jvm/functions/Function1;

    .line 12
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;ZLandroidx/compose/ui/window/p;)V
    .locals 6
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/window/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/util/UUID;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/window/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/w;",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/window/v;",
            "Ljava/util/UUID;",
            "Z",
            "Landroidx/compose/ui/window/p;",
            ")V"
        }
    .end annotation

    .prologue
    .line 9
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/AbstractComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    iput-object p1, v0, Landroidx/compose/ui/window/PopupLayout;->k:Lkotlin/jvm/functions/Function0;

    .line 12
    iput-object p2, v0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 13
    iput-object p3, v0, Landroidx/compose/ui/window/PopupLayout;->m:Ljava/lang/String;

    .line 14
    iput-object p4, v0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 15
    iput-boolean p8, v0, Landroidx/compose/ui/window/PopupLayout;->o:Z

    .line 16
    iput-object p9, v0, Landroidx/compose/ui/window/PopupLayout;->p:Landroidx/compose/ui/window/p;

    .line 17
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string p2, "window"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/view/WindowManager;

    iput-object p1, v0, Landroidx/compose/ui/window/PopupLayout;->q:Landroid/view/WindowManager;

    .line 18
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->K()Landroid/view/WindowManager$LayoutParams;

    move-result-object p1

    iput-object p1, v0, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 19
    iput-object p6, v0, Landroidx/compose/ui/window/PopupLayout;->s:Landroidx/compose/ui/window/v;

    .line 20
    sget-object p1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    iput-object p1, v0, Landroidx/compose/ui/window/PopupLayout;->t:Landroidx/compose/ui/unit/x;

    const/4 p1, 0x0

    const/4 p2, 0x2

    .line 21
    invoke-static {p1, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p3

    iput-object p3, v0, Landroidx/compose/ui/window/PopupLayout;->u:Landroidx/compose/runtime/e5;

    .line 22
    invoke-static {p1, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p3

    iput-object p3, v0, Landroidx/compose/ui/window/PopupLayout;->v:Landroidx/compose/runtime/e5;

    .line 23
    new-instance p3, Landroidx/compose/ui/window/PopupLayout$f;

    invoke-direct {p3, p0}, Landroidx/compose/ui/window/PopupLayout$f;-><init>(Landroidx/compose/ui/window/PopupLayout;)V

    invoke-static {p3}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p3

    iput-object p3, v0, Landroidx/compose/ui/window/PopupLayout;->x:Landroidx/compose/runtime/d9;

    const/16 p3, 0x8

    int-to-float p3, p3

    .line 24
    iput p3, v0, Landroidx/compose/ui/window/PopupLayout;->y:F

    .line 25
    new-instance p6, Landroid/graphics/Rect;

    invoke-direct {p6}, Landroid/graphics/Rect;-><init>()V

    iput-object p6, v0, Landroidx/compose/ui/window/PopupLayout;->z:Landroid/graphics/Rect;

    .line 26
    new-array p6, p2, [I

    iput-object p6, v0, Landroidx/compose/ui/window/PopupLayout;->A:[I

    .line 27
    new-array p6, p2, [I

    iput-object p6, v0, Landroidx/compose/ui/window/PopupLayout;->B:[I

    .line 28
    new-instance p6, Landroidx/compose/runtime/snapshots/q0;

    .line 29
    new-instance p8, Landroidx/compose/ui/window/PopupLayout$g;

    invoke-direct {p8, p0}, Landroidx/compose/ui/window/PopupLayout$g;-><init>(Landroidx/compose/ui/window/PopupLayout;)V

    .line 30
    invoke-direct {p6, p8}, Landroidx/compose/runtime/snapshots/q0;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object p6, v0, Landroidx/compose/ui/window/PopupLayout;->C:Landroidx/compose/runtime/snapshots/q0;

    const p6, 0x1020002

    .line 31
    invoke-virtual {p0, p6}, Landroid/view/View;->setId(I)V

    .line 32
    invoke-static {p4}, Landroidx/lifecycle/q2;->a(Landroid/view/View;)Landroidx/lifecycle/o0;

    move-result-object p6

    invoke-static {p0, p6}, Landroidx/lifecycle/q2;->b(Landroid/view/View;Landroidx/lifecycle/o0;)V

    .line 33
    invoke-static {p4}, Landroidx/lifecycle/s2;->a(Landroid/view/View;)Landroidx/lifecycle/o2;

    move-result-object p6

    invoke-static {p0, p6}, Landroidx/lifecycle/s2;->b(Landroid/view/View;Landroidx/lifecycle/o2;)V

    .line 34
    invoke-static {p4}, Landroidx/savedstate/r;->a(Landroid/view/View;)Landroidx/savedstate/m;

    move-result-object p4

    invoke-static {p0, p4}, Landroidx/savedstate/r;->b(Landroid/view/View;Landroidx/savedstate/m;)V

    .line 35
    sget p4, Landroidx/compose/ui/i0$b;->J:I

    new-instance p6, Ljava/lang/StringBuilder;

    const-string p8, "Popup:"

    invoke-direct {p6, p8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p6, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p6

    invoke-virtual {p0, p4, p6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/4 p4, 0x0

    .line 36
    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 37
    invoke-interface {p5, p3}, Landroidx/compose/ui/unit/e;->va(F)F

    move-result p3

    invoke-virtual {p0, p3}, Landroid/view/View;->setElevation(F)V

    .line 38
    new-instance p3, Landroidx/compose/ui/window/PopupLayout$a;

    .line 39
    invoke-direct {p3}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 40
    invoke-virtual {p0, p3}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 41
    sget-object p3, Landroidx/compose/ui/window/j;->a:Landroidx/compose/ui/window/j;

    invoke-virtual {p3}, Landroidx/compose/ui/window/j;->a()Lkotlin/jvm/functions/Function2;

    move-result-object p3

    invoke-static {p3, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, v0, Landroidx/compose/ui/window/PopupLayout;->E:Landroidx/compose/runtime/e5;

    .line 42
    new-array p1, p2, [I

    iput-object p1, v0, Landroidx/compose/ui/window/PopupLayout;->G:[I

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;ZLandroidx/compose/ui/window/p;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 11

    .prologue
    move/from16 v0, p10

    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 2
    new-instance v0, Landroidx/compose/ui/window/t;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    goto :goto_0

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, Landroidx/compose/ui/window/q;

    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    goto :goto_0

    .line 6
    :cond_1
    new-instance v0, Landroidx/compose/ui/window/u;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :goto_0
    move-object v10, v0

    :goto_1
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    goto :goto_2

    :cond_2
    move-object/from16 v10, p9

    goto :goto_1

    .line 8
    :goto_2
    invoke-direct/range {v1 .. v10}, Landroidx/compose/ui/window/PopupLayout;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;ZLandroidx/compose/ui/window/p;)V

    return-void
.end method

.method public static final synthetic J(Landroidx/compose/ui/window/PopupLayout;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->R()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final K()Landroid/view/WindowManager$LayoutParams;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    .line 3
    invoke-direct {v0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 6
    const v1, 0x800033

    .line 9
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 13
    iget-object v2, p0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 15
    invoke-static {v2}, Landroidx/compose/ui/window/c;->n(Landroid/view/View;)Z

    .line 18
    move-result v2

    .line 19
    invoke-static {v1, v2}, Landroidx/compose/ui/window/c;->h(Landroidx/compose/ui/window/w;Z)I

    .line 22
    move-result v1

    .line 23
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 25
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 27
    invoke-virtual {v1}, Landroidx/compose/ui/window/w;->k()I

    .line 30
    move-result v1

    .line 31
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 33
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 35
    invoke-virtual {v1}, Landroidx/compose/ui/window/w;->j()Landroid/os/IBinder;

    .line 38
    move-result-object v1

    .line 39
    if-nez v1, :cond_0

    .line 41
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 43
    invoke-virtual {v1}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    .line 46
    move-result-object v1

    .line 47
    :cond_0
    iput-object v1, v0, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 49
    const/4 v1, -0x2

    .line 50
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 52
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 54
    const/4 v1, -0x3

    .line 55
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 57
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 59
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    move-result-object v1

    .line 67
    sget v2, Landroidx/compose/ui/i0$c;->e:I

    .line 69
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 76
    return-object v0
.end method

.method private final N()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->E:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 9
    return-object v0
.end method

.method private final O()Landroidx/compose/ui/unit/t;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->z:Landroid/graphics/Rect;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/window/w;->a()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->p:Landroidx/compose/ui/window/p;

    .line 13
    iget-object v2, p0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 15
    invoke-interface {v1, v2, v0}, Landroidx/compose/ui/window/p;->d(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->p:Landroidx/compose/ui/window/p;

    .line 21
    iget-object v2, p0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 23
    invoke-interface {v1, v2, v0}, Landroidx/compose/ui/window/p;->c(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 26
    :goto_0
    invoke-static {v0}, Landroidx/compose/ui/window/c;->i(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;

    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public static synthetic Q()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final R()Landroidx/compose/ui/layout/j0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->v:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/j0;

    .line 9
    return-object v0
.end method

.method private final W()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/window/w;->b()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    const/16 v1, 0x21

    .line 13
    if-ge v0, v1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->D:Ljava/lang/Object;

    .line 18
    if-nez v0, :cond_1

    .line 20
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->k:Lkotlin/jvm/functions/Function0;

    .line 22
    new-instance v1, Landroidx/compose/ui/window/g;

    .line 24
    invoke-direct {v1, v0}, Landroidx/compose/ui/window/g;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 27
    iput-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->D:Ljava/lang/Object;

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->D:Ljava/lang/Object;

    .line 31
    invoke-static {p0, v0}, Landroidx/compose/ui/window/h;->d(Landroid/view/View;Ljava/lang/Object;)V

    .line 34
    :cond_2
    :goto_0
    return-void
.end method

.method private final X()V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->D:Ljava/lang/Object;

    .line 9
    invoke-static {p0, v0}, Landroidx/compose/ui/window/h;->e(Landroid/view/View;Ljava/lang/Object;)V

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->D:Ljava/lang/Object;

    .line 15
    return-void
.end method

.method private final a0(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->E:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final b0(Landroidx/compose/ui/layout/j0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->v:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final h0(Landroidx/compose/ui/unit/x;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/window/PopupLayout$e;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne p1, v1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 18
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 21
    throw p1

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-super {p0, v0}, Landroid/view/View;->setLayoutDirection(I)V

    .line 26
    return-void
.end method

.method private final l0(Landroidx/compose/ui/window/w;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/window/w;->i()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/window/w;->i()Z

    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 26
    const/4 v1, -0x2

    .line 27
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 29
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 31
    :cond_1
    iput-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 33
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 35
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 37
    invoke-static {v1}, Landroidx/compose/ui/window/c;->n(Landroid/view/View;)Z

    .line 40
    move-result v1

    .line 41
    invoke-static {p1, v1}, Landroidx/compose/ui/window/c;->h(Landroidx/compose/ui/window/w;Z)I

    .line 44
    move-result p1

    .line 45
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 47
    iget-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->p:Landroidx/compose/ui/window/p;

    .line 49
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->q:Landroid/view/WindowManager;

    .line 51
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 53
    invoke-interface {p1, v0, p0, v1}, Landroidx/compose/ui/window/p;->a(Landroid/view/WindowManager;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 56
    return-void
.end method


# virtual methods
.method public final L()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/lifecycle/q2;->b(Landroid/view/View;Landroidx/lifecycle/o0;)V

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->q:Landroid/view/WindowManager;

    .line 7
    invoke-interface {v0, p0}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V

    .line 10
    return-void
.end method

.method public final M()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->x:Landroidx/compose/runtime/d9;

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

.method public final P()Landroid/view/WindowManager$LayoutParams;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 3
    return-object v0
.end method

.method public final S()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->t:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public final T()Landroidx/compose/ui/unit/v;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->u:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/v;

    .line 9
    return-object v0
.end method

.method public final U()Landroidx/compose/ui/window/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->s:Landroidx/compose/ui/window/v;

    .line 3
    return-object v0
.end method

.method public final V()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->m:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final Y()V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->G:[I

    .line 10
    const/4 v1, 0x0

    .line 11
    aget v2, v0, v1

    .line 13
    const/4 v3, 0x1

    .line 14
    aget v4, v0, v3

    .line 16
    iget-object v5, p0, Landroidx/compose/ui/window/PopupLayout;->n:Landroid/view/View;

    .line 18
    invoke-virtual {v5, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 21
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->G:[I

    .line 23
    aget v1, v0, v1

    .line 25
    if-ne v2, v1, :cond_2

    .line 27
    aget v0, v0, v3

    .line 29
    if-eq v4, v0, :cond_1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    return-void

    .line 33
    :cond_2
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/window/PopupLayout;->j0()V

    .line 36
    return-void
.end method

.method public final Z(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/m0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AbstractComposeView;->D(Landroidx/compose/runtime/m0;)V

    .line 4
    invoke-direct {p0, p2}, Landroidx/compose/ui/window/PopupLayout;->a0(Lkotlin/jvm/functions/Function2;)V

    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/compose/ui/window/PopupLayout;->F:Z

    .line 10
    return-void
.end method

.method public c()Landroidx/compose/ui/platform/AbstractComposeView;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final c0(Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->t:Landroidx/compose/ui/unit/x;

    .line 3
    return-void
.end method

.method public final d0(Landroidx/compose/ui/unit/v;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/v;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->u:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 3
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/window/w;->b()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq v0, v1, :cond_1

    .line 21
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 24
    move-result v0

    .line 25
    const/16 v1, 0x6f

    .line 27
    if-ne v0, v1, :cond_5

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    .line 32
    move-result-object v0

    .line 33
    if-nez v0, :cond_2

    .line 35
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x1

    .line 45
    if-nez v1, :cond_3

    .line 47
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_3

    .line 53
    invoke-virtual {v0, p1, p0}, Landroid/view/KeyEvent$DispatcherState;->startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V

    .line 56
    return v2

    .line 57
    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 60
    move-result v1

    .line 61
    if-ne v1, v2, :cond_5

    .line 63
    invoke-virtual {v0, p1}, Landroid/view/KeyEvent$DispatcherState;->isTracking(Landroid/view/KeyEvent;)Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_5

    .line 69
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCanceled()Z

    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_5

    .line 75
    iget-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->k:Lkotlin/jvm/functions/Function0;

    .line 77
    if-eqz p1, :cond_4

    .line 79
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 82
    :cond_4
    return v2

    .line 83
    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 86
    move-result p1

    .line 87
    return p1
.end method

.method public final e0(Landroidx/compose/ui/window/v;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->s:Landroidx/compose/ui/window/v;

    .line 3
    return-void
.end method

.method public f(Landroidx/compose/runtime/h0;I)V
    .locals 5
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x7db0
        key = -0x331e2520
        startOffset = 0x7d89
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/ui/n0;
    .end annotation

    .prologue
    .line 1
    const v0, -0x331e2520

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p2, 0x6

    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 13
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p2

    .line 25
    :goto_1
    and-int/lit8 v3, v1, 0x3

    .line 27
    const/4 v4, 0x0

    .line 28
    if-eq v3, v2, :cond_2

    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v2, v4

    .line 33
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 35
    invoke-interface {p1, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_4

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 47
    const/4 v2, -0x1

    .line 48
    const-string v3, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:715)"

    .line 50
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 53
    :cond_3
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->N()Lkotlin/jvm/functions/Function2;

    .line 56
    move-result-object v0

    .line 57
    invoke-static {v4, v0, p1}, Landroidx/compose/foundation/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_5

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 70
    :cond_5
    :goto_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_6

    .line 76
    new-instance v0, Landroidx/compose/ui/window/PopupLayout$d;

    .line 78
    invoke-direct {v0, p0, p2}, Landroidx/compose/ui/window/PopupLayout$d;-><init>(Landroidx/compose/ui/window/PopupLayout;I)V

    .line 81
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 83
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 86
    :cond_6
    return-void
.end method

.method public final f0(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->m:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final g0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->q:Landroid/view/WindowManager;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 5
    invoke-interface {v0, p0, v1}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    return-void
.end method

.method public final i0(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/window/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/w;",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/unit/x;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->k:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p3, p0, Landroidx/compose/ui/window/PopupLayout;->m:Ljava/lang/String;

    .line 5
    invoke-direct {p0, p2}, Landroidx/compose/ui/window/PopupLayout;->l0(Landroidx/compose/ui/window/w;)V

    .line 8
    invoke-direct {p0, p4}, Landroidx/compose/ui/window/PopupLayout;->h0(Landroidx/compose/ui/unit/x;)V

    .line 11
    return-void
.end method

.method public final j0()V
    .locals 10
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->R()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 7
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_1

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->b()J

    .line 21
    move-result-wide v1

    .line 22
    iget-boolean v3, p0, Landroidx/compose/ui/window/PopupLayout;->o:Z

    .line 24
    if-eqz v3, :cond_2

    .line 26
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 29
    move-result-wide v3

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->i(Landroidx/compose/ui/layout/j0;)J

    .line 34
    move-result-wide v3

    .line 35
    :goto_1
    const/16 v0, 0x20

    .line 37
    shr-long v5, v3, v0

    .line 39
    long-to-int v5, v5

    .line 40
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 43
    move-result v5

    .line 44
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 47
    move-result v5

    .line 48
    const-wide v6, 0xffffffffL

    .line 53
    and-long/2addr v3, v6

    .line 54
    long-to-int v3, v3

    .line 55
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 58
    move-result v3

    .line 59
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 62
    move-result v3

    .line 63
    int-to-long v4, v5

    .line 64
    shl-long/2addr v4, v0

    .line 65
    int-to-long v8, v3

    .line 66
    and-long/2addr v6, v8

    .line 67
    or-long v3, v4, v6

    .line 69
    invoke-static {v3, v4, v1, v2}, Landroidx/compose/ui/unit/u;->b(JJ)Landroidx/compose/ui/unit/t;

    .line 72
    move-result-object v0

    .line 73
    iget-object v1, p0, Landroidx/compose/ui/window/PopupLayout;->w:Landroidx/compose/ui/unit/t;

    .line 75
    invoke-virtual {v0, v1}, Landroidx/compose/ui/unit/t;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_3

    .line 81
    iput-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->w:Landroidx/compose/ui/unit/t;

    .line 83
    invoke-virtual {p0}, Landroidx/compose/ui/window/PopupLayout;->m0()V

    .line 86
    :cond_3
    :goto_2
    return-void
.end method

.method public final k0(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/window/PopupLayout;->b0(Landroidx/compose/ui/layout/j0;)V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/window/PopupLayout;->j0()V

    .line 7
    return-void
.end method

.method public final m0()V
    .locals 13

    .prologue
    .line 1
    iget-object v3, p0, Landroidx/compose/ui/window/PopupLayout;->w:Landroidx/compose/ui/unit/t;

    .line 3
    if-nez v3, :cond_1

    .line 5
    :cond_0
    move-object v2, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/window/PopupLayout;->T()Landroidx/compose/ui/unit/v;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/unit/v;->q()J

    .line 16
    move-result-wide v6

    .line 17
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->O()Landroidx/compose/ui/unit/t;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->G()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->r()I

    .line 28
    move-result v0

    .line 29
    int-to-long v1, v1

    .line 30
    const/16 v8, 0x20

    .line 32
    shl-long/2addr v1, v8

    .line 33
    int-to-long v4, v0

    .line 34
    const-wide v9, 0xffffffffL

    .line 39
    and-long/2addr v4, v9

    .line 40
    or-long/2addr v4, v1

    .line 41
    new-instance v1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 43
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 46
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 54
    move-result-wide v11

    .line 55
    iput-wide v11, v1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 57
    iget-object v11, p0, Landroidx/compose/ui/window/PopupLayout;->C:Landroidx/compose/runtime/snapshots/q0;

    .line 59
    sget-object v12, Landroidx/compose/ui/window/PopupLayout;->L:Lkotlin/jvm/functions/Function1;

    .line 61
    new-instance v0, Landroidx/compose/ui/window/PopupLayout$h;

    .line 63
    move-object v2, p0

    .line 64
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/window/PopupLayout$h;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/ui/window/PopupLayout;Landroidx/compose/ui/unit/t;JJ)V

    .line 67
    invoke-virtual {v11, p0, v12, v0}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 70
    iget-object v0, v2, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 72
    iget-wide v6, v1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 74
    shr-long v11, v6, v8

    .line 76
    long-to-int v1, v11

    .line 77
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 79
    and-long/2addr v6, v9

    .line 80
    long-to-int v1, v6

    .line 81
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 83
    iget-object v0, v2, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 85
    invoke-virtual {v0}, Landroidx/compose/ui/window/w;->d()Z

    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_2

    .line 91
    iget-object v0, v2, Landroidx/compose/ui/window/PopupLayout;->p:Landroidx/compose/ui/window/p;

    .line 93
    shr-long v6, v4, v8

    .line 95
    long-to-int v1, v6

    .line 96
    and-long v3, v4, v9

    .line 98
    long-to-int v3, v3

    .line 99
    invoke-interface {v0, p0, v1, v3}, Landroidx/compose/ui/window/p;->b(Landroid/view/View;II)V

    .line 102
    :cond_2
    iget-object v0, v2, Landroidx/compose/ui/window/PopupLayout;->p:Landroidx/compose/ui/window/p;

    .line 104
    iget-object v1, v2, Landroidx/compose/ui/window/PopupLayout;->q:Landroid/view/WindowManager;

    .line 106
    iget-object v3, v2, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 108
    invoke-interface {v0, v1, p0, v3}, Landroidx/compose/ui/window/p;->a(Landroid/view/WindowManager;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    :goto_0
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->onAttachedToWindow()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->C:Landroidx/compose/runtime/snapshots/q0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->t()V

    .line 9
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->W()V

    .line 12
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->C:Landroidx/compose/runtime/snapshots/q0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->u()V

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->C:Landroidx/compose/runtime/snapshots/q0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->f()V

    .line 14
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->X()V

    .line 17
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/window/w;->c()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    if-eqz p1, :cond_3

    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_3

    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    cmpg-float v1, v1, v2

    .line 30
    if-ltz v1, :cond_1

    .line 32
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 35
    move-result v1

    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 39
    move-result v3

    .line 40
    int-to-float v3, v3

    .line 41
    cmpl-float v1, v1, v3

    .line 43
    if-gez v1, :cond_1

    .line 45
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 48
    move-result v1

    .line 49
    cmpg-float v1, v1, v2

    .line 51
    if-ltz v1, :cond_1

    .line 53
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 56
    move-result v1

    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 60
    move-result v2

    .line 61
    int-to-float v2, v2

    .line 62
    cmpl-float v1, v1, v2

    .line 64
    if-ltz v1, :cond_3

    .line 66
    :cond_1
    iget-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->k:Lkotlin/jvm/functions/Function0;

    .line 68
    if-eqz p1, :cond_2

    .line 70
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 73
    :cond_2
    return v0

    .line 74
    :cond_3
    if-eqz p1, :cond_5

    .line 76
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 79
    move-result v1

    .line 80
    const/4 v2, 0x4

    .line 81
    if-ne v1, v2, :cond_5

    .line 83
    iget-object p1, p0, Landroidx/compose/ui/window/PopupLayout;->k:Lkotlin/jvm/functions/Function0;

    .line 85
    if-eqz p1, :cond_4

    .line 87
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 90
    :cond_4
    return v0

    .line 91
    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 94
    move-result p1

    .line 95
    return p1
.end method

.method protected s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/window/PopupLayout;->F:Z

    .line 3
    return v0
.end method

.method public setLayoutDirection(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public v(ZIIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/compose/ui/platform/AbstractComposeView;->v(ZIIII)V

    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 7
    invoke-virtual {p2}, Landroidx/compose/ui/window/w;->i()Z

    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_1

    .line 13
    const/4 p2, 0x0

    .line 14
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    move-result-object p2

    .line 18
    if-nez p2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p3, p1, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 26
    move-result p4

    .line 27
    iput p4, p3, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 29
    iget-object p3, p1, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 31
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 34
    move-result p2

    .line 35
    iput p2, p3, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 37
    iget-object p2, p1, Landroidx/compose/ui/window/PopupLayout;->p:Landroidx/compose/ui/window/p;

    .line 39
    iget-object p3, p1, Landroidx/compose/ui/window/PopupLayout;->q:Landroid/view/WindowManager;

    .line 41
    iget-object p4, p1, Landroidx/compose/ui/window/PopupLayout;->r:Landroid/view/WindowManager$LayoutParams;

    .line 43
    invoke-interface {p2, p3, p0, p4}, Landroidx/compose/ui/window/p;->a(Landroid/view/WindowManager;Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 46
    :cond_1
    :goto_0
    return-void
.end method

.method public w(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/PopupLayout;->l:Landroidx/compose/ui/window/w;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/window/w;->i()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/platform/AbstractComposeView;->w(II)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/window/PopupLayout;->O()Landroidx/compose/ui/unit/t;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->G()I

    .line 20
    move-result p2

    .line 21
    const/high16 v0, -0x80000000

    .line 23
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 26
    move-result p2

    .line 27
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->r()I

    .line 30
    move-result p1

    .line 31
    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 34
    move-result p1

    .line 35
    invoke-super {p0, p2, p1}, Landroidx/compose/ui/platform/AbstractComposeView;->w(II)V

    .line 38
    return-void
.end method
