.class final Landroidx/compose/material/internal/v;
.super Landroidx/compose/ui/platform/AbstractComposeView;
.source "ExposedDropdownMenuPopup.android.kt"

# interfaces
.implements Landroidx/compose/ui/platform/o5;
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ViewConstructor"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material/internal/v$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,460:1\n113#2:461\n1#3:462\n85#4:463\n117#4,2:464\n85#4:466\n117#4,2:467\n85#4:469\n85#4:470\n117#4,2:471\n30#5:473\n80#6:474\n53#6,3:476\n60#6:480\n60#6:483\n70#6:486\n70#6:489\n30#7:475\n65#8:479\n65#8:482\n69#8:485\n69#8:488\n22#9:481\n22#9:484\n22#9:487\n22#9:490\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/PopupLayout\n*L\n237#1:461\n229#1:463\n229#1:464,2\n230#1:466\n230#1:467,2\n233#1:469\n288#1:470\n288#1:471,2\n344#1:473\n344#1:474\n392#1:476,3\n250#1:480\n251#1:483\n252#1:486\n253#1:489\n392#1:475\n250#1:479\n251#1:482\n252#1:485\n253#1:488\n250#1:481\n251#1:484\n252#1:487\n253#1:490\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B?\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ(\u0010$\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\"\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0017\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008+\u0010,J-\u0010-\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008-\u0010.J\r\u0010/\u001a\u00020\u0005\u00a2\u0006\u0004\u0008/\u0010\u001fJ\r\u00100\u001a\u00020\u0005\u00a2\u0006\u0004\u00080\u0010\u001fJ\u0019\u00102\u001a\u00020*2\u0008\u0010)\u001a\u0004\u0018\u000101H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u000204H\u0016\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u00087\u0010\u001fR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u0014\u0010H\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\"\u0010O\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010NR\"\u0010U\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010\u0016R/\u0010]\u001a\u0004\u0018\u00010\u001b2\u0008\u0010V\u001a\u0004\u0018\u00010\u001b8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008W\u0010X\u001a\u0004\u0008Y\u0010Z\"\u0004\u0008[\u0010\\R/\u0010d\u001a\u0004\u0018\u00010^2\u0008\u0010V\u001a\u0004\u0018\u00010^8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008_\u0010X\u001a\u0004\u0008`\u0010a\"\u0004\u0008b\u0010cR\u001b\u0010i\u001a\u00020*8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u0014\u0010p\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR\u0014\u0010r\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008q\u0010oR(\u0010w\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010t\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020*0s8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008u\u0010vRA\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\"2\u0011\u0010V\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\"8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008x\u0010X\u001a\u0004\u0008y\u0010z\"\u0004\u0008{\u0010|R$\u0010\u007f\u001a\u00020*2\u0006\u0010}\u001a\u00020*8\u0014@RX\u0094\u000e\u00a2\u0006\u000c\n\u0004\u0008~\u0010{\u001a\u0004\u0008_\u0010hR\u0017\u0010\u0082\u0001\u001a\u00020\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u00a8\u0006\u0083\u0001"
    }
    d2 = {
        "Landroidx/compose/material/internal/v;",
        "Landroidx/compose/ui/platform/AbstractComposeView;",
        "Landroidx/compose/ui/platform/o5;",
        "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;",
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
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
        "<init>",
        "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;)V",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "g0",
        "(Landroidx/compose/ui/unit/x;)V",
        "Landroid/view/WindowManager$LayoutParams;",
        "O",
        "()Landroid/view/WindowManager$LayoutParams;",
        "Landroid/graphics/Rect;",
        "Landroidx/compose/ui/unit/t;",
        "h0",
        "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;",
        "f0",
        "()V",
        "Landroidx/compose/runtime/m0;",
        "parent",
        "Landroidx/compose/runtime/q;",
        "content",
        "Y",
        "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V",
        "f",
        "(Landroidx/compose/runtime/h0;I)V",
        "Landroid/view/KeyEvent;",
        "event",
        "",
        "dispatchKeyEvent",
        "(Landroid/view/KeyEvent;)Z",
        "i0",
        "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V",
        "j0",
        "P",
        "Landroid/view/MotionEvent;",
        "onTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "",
        "setLayoutDirection",
        "(I)V",
        "onGlobalLayout",
        "k",
        "Lkotlin/jvm/functions/Function0;",
        "l",
        "Ljava/lang/String;",
        "X",
        "()Ljava/lang/String;",
        "e0",
        "(Ljava/lang/String;)V",
        "m",
        "Landroid/view/View;",
        "Landroid/view/WindowManager;",
        "n",
        "Landroid/view/WindowManager;",
        "windowManager",
        "o",
        "Landroid/view/WindowManager$LayoutParams;",
        "params",
        "p",
        "Landroidx/compose/ui/window/v;",
        "W",
        "()Landroidx/compose/ui/window/v;",
        "d0",
        "(Landroidx/compose/ui/window/v;)V",
        "positionProvider",
        "q",
        "Landroidx/compose/ui/unit/x;",
        "U",
        "()Landroidx/compose/ui/unit/x;",
        "b0",
        "parentLayoutDirection",
        "<set-?>",
        "r",
        "Landroidx/compose/runtime/e5;",
        "T",
        "()Landroidx/compose/ui/unit/t;",
        "a0",
        "(Landroidx/compose/ui/unit/t;)V",
        "parentBounds",
        "Landroidx/compose/ui/unit/v;",
        "s",
        "V",
        "()Landroidx/compose/ui/unit/v;",
        "c0",
        "(Landroidx/compose/ui/unit/v;)V",
        "popupContentSize",
        "t",
        "Landroidx/compose/runtime/d9;",
        "R",
        "()Z",
        "canCalculatePosition",
        "Landroidx/compose/ui/unit/i;",
        "u",
        "F",
        "maxSupportedElevation",
        "v",
        "Landroid/graphics/Rect;",
        "previousWindowVisibleFrame",
        "w",
        "tmpWindowVisibleFrame",
        "Lkotlin/Function2;",
        "Lo0/g;",
        "x",
        "Lkotlin/jvm/functions/Function2;",
        "dismissOnOutsideClick",
        "y",
        "S",
        "()Lkotlin/jvm/functions/Function2;",
        "Z",
        "(Lkotlin/jvm/functions/Function2;)V",
        "value",
        "z",
        "shouldCreateCompositionOnAttachedToWindow",
        "c",
        "()Landroidx/compose/ui/platform/AbstractComposeView;",
        "subCompositionView",
        "material"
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
        "SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,460:1\n113#2:461\n1#3:462\n85#4:463\n117#4,2:464\n85#4:466\n117#4,2:467\n85#4:469\n85#4:470\n117#4,2:471\n30#5:473\n80#6:474\n53#6,3:476\n60#6:480\n60#6:483\n70#6:486\n70#6:489\n30#7:475\n65#8:479\n65#8:482\n69#8:485\n69#8:488\n22#9:481\n22#9:484\n22#9:487\n22#9:490\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/PopupLayout\n*L\n237#1:461\n229#1:463\n229#1:464,2\n230#1:466\n230#1:467,2\n233#1:469\n288#1:470\n288#1:471,2\n344#1:473\n344#1:474\n392#1:476,3\n250#1:480\n251#1:483\n252#1:486\n253#1:489\n392#1:475\n250#1:479\n251#1:482\n252#1:485\n253#1:488\n250#1:481\n251#1:484\n252#1:487\n253#1:490\n*E\n"
    }
.end annotation


# instance fields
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

.field private l:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroid/view/WindowManager;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroid/view/WindowManager$LayoutParams;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:Landroidx/compose/ui/window/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:F

.field private final v:Landroid/graphics/Rect;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w:Landroid/graphics/Rect;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Lo0/g;",
            "Landroidx/compose/ui/unit/t;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private z:Z


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;)V
    .locals 6
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/UUID;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/window/v;",
            "Ljava/util/UUID;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v1

    .line 5
    const/4 v4, 0x6

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/AbstractComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    iput-object p1, v0, Landroidx/compose/material/internal/v;->k:Lkotlin/jvm/functions/Function0;

    .line 15
    iput-object p2, v0, Landroidx/compose/material/internal/v;->l:Ljava/lang/String;

    .line 17
    iput-object p3, v0, Landroidx/compose/material/internal/v;->m:Landroid/view/View;

    .line 19
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    move-result-object p1

    .line 23
    const-string p2, "window"

    .line 25
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    const-string p2, "null cannot be cast to non-null type android.view.WindowManager"

    .line 31
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    check-cast p1, Landroid/view/WindowManager;

    .line 36
    iput-object p1, v0, Landroidx/compose/material/internal/v;->n:Landroid/view/WindowManager;

    .line 38
    invoke-direct {p0}, Landroidx/compose/material/internal/v;->O()Landroid/view/WindowManager$LayoutParams;

    .line 41
    move-result-object p1

    .line 42
    iput-object p1, v0, Landroidx/compose/material/internal/v;->o:Landroid/view/WindowManager$LayoutParams;

    .line 44
    iput-object p5, v0, Landroidx/compose/material/internal/v;->p:Landroidx/compose/ui/window/v;

    .line 46
    sget-object p1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 48
    iput-object p1, v0, Landroidx/compose/material/internal/v;->q:Landroidx/compose/ui/unit/x;

    .line 50
    const/4 p1, 0x0

    .line 51
    const/4 p2, 0x2

    .line 52
    invoke-static {p1, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 55
    move-result-object p5

    .line 56
    iput-object p5, v0, Landroidx/compose/material/internal/v;->r:Landroidx/compose/runtime/e5;

    .line 58
    invoke-static {p1, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 61
    move-result-object p5

    .line 62
    iput-object p5, v0, Landroidx/compose/material/internal/v;->s:Landroidx/compose/runtime/e5;

    .line 64
    new-instance p5, Landroidx/compose/material/internal/t;

    .line 66
    invoke-direct {p5, p0}, Landroidx/compose/material/internal/t;-><init>(Landroidx/compose/material/internal/v;)V

    .line 69
    invoke-static {p5}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 72
    move-result-object p5

    .line 73
    iput-object p5, v0, Landroidx/compose/material/internal/v;->t:Landroidx/compose/runtime/d9;

    .line 75
    const/16 p5, 0x8

    .line 77
    int-to-float p5, p5

    .line 78
    iput p5, v0, Landroidx/compose/material/internal/v;->u:F

    .line 80
    new-instance v1, Landroid/graphics/Rect;

    .line 82
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 85
    iput-object v1, v0, Landroidx/compose/material/internal/v;->v:Landroid/graphics/Rect;

    .line 87
    new-instance v1, Landroid/graphics/Rect;

    .line 89
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 92
    iput-object v1, v0, Landroidx/compose/material/internal/v;->w:Landroid/graphics/Rect;

    .line 94
    new-instance v1, Landroidx/compose/material/internal/u;

    .line 96
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 99
    iput-object v1, v0, Landroidx/compose/material/internal/v;->x:Lkotlin/jvm/functions/Function2;

    .line 101
    const v1, 0x1020002

    .line 104
    invoke-virtual {p0, v1}, Landroid/view/View;->setId(I)V

    .line 107
    invoke-static {p3}, Landroidx/lifecycle/q2;->a(Landroid/view/View;)Landroidx/lifecycle/o0;

    .line 110
    move-result-object v1

    .line 111
    invoke-static {p0, v1}, Landroidx/lifecycle/q2;->b(Landroid/view/View;Landroidx/lifecycle/o0;)V

    .line 114
    invoke-static {p3}, Landroidx/lifecycle/s2;->a(Landroid/view/View;)Landroidx/lifecycle/o2;

    .line 117
    move-result-object v1

    .line 118
    invoke-static {p0, v1}, Landroidx/lifecycle/s2;->b(Landroid/view/View;Landroidx/lifecycle/o2;)V

    .line 121
    invoke-static {p3}, Landroidx/savedstate/r;->a(Landroid/view/View;)Landroidx/savedstate/m;

    .line 124
    move-result-object v1

    .line 125
    invoke-static {p0, v1}, Landroidx/savedstate/r;->b(Landroid/view/View;Landroidx/savedstate/m;)V

    .line 128
    invoke-virtual {p3}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 131
    move-result-object p3

    .line 132
    invoke-virtual {p3, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 135
    sget p3, Landroidx/compose/ui/i0$b;->J:I

    .line 137
    new-instance v1, Ljava/lang/StringBuilder;

    .line 139
    const-string v2, "Popup:"

    .line 141
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    invoke-virtual {v1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    move-result-object p6

    .line 151
    invoke-virtual {p0, p3, p6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 154
    const/4 p3, 0x0

    .line 155
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 158
    invoke-interface {p4, p5}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 161
    move-result p3

    .line 162
    invoke-virtual {p0, p3}, Landroid/view/View;->setElevation(F)V

    .line 165
    new-instance p3, Landroidx/compose/material/internal/v$a;

    .line 167
    invoke-direct {p3}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 170
    invoke-virtual {p0, p3}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 173
    sget-object p3, Landroidx/compose/material/internal/b;->a:Landroidx/compose/material/internal/b;

    .line 175
    invoke-virtual {p3}, Landroidx/compose/material/internal/b;->b()Lkotlin/jvm/functions/Function2;

    .line 178
    move-result-object p3

    .line 179
    invoke-static {p3, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 182
    move-result-object p1

    .line 183
    iput-object p1, v0, Landroidx/compose/material/internal/v;->y:Landroidx/compose/runtime/e5;

    .line 185
    return-void
.end method

.method public static synthetic J(Landroidx/compose/material/internal/v;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/internal/v;->M(Landroidx/compose/material/internal/v;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic K(Landroidx/compose/material/internal/v;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/internal/v;->N(Landroidx/compose/material/internal/v;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic L(Lo0/g;Landroidx/compose/ui/unit/t;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/internal/v;->Q(Lo0/g;Landroidx/compose/ui/unit/t;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final M(Landroidx/compose/material/internal/v;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 3
    invoke-static {p1}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p2, p1}, Landroidx/compose/material/internal/v;->f(Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final N(Landroidx/compose/material/internal/v;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->T()Landroidx/compose/ui/unit/t;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->V()Landroidx/compose/ui/unit/v;

    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private final O()Landroid/view/WindowManager$LayoutParams;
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
    const v1, 0x60020

    .line 14
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 16
    const/4 v1, 0x1

    .line 17
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    .line 19
    const/16 v1, 0x3e8

    .line 21
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 23
    iget-object v1, p0, Landroidx/compose/material/internal/v;->m:Landroid/view/View;

    .line 25
    invoke-virtual {v1}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    .line 28
    move-result-object v1

    .line 29
    iput-object v1, v0, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 31
    const/4 v1, -0x2

    .line 32
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 34
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 36
    const/4 v1, -0x3

    .line 37
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 39
    iget-object v1, p0, Landroidx/compose/material/internal/v;->m:Landroid/view/View;

    .line 41
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    move-result-object v1

    .line 49
    sget v2, Landroidx/compose/ui/i0$c;->e:I

    .line 51
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 58
    return-object v0
.end method

.method private static final Q(Lo0/g;Landroidx/compose/ui/unit/t;)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 8
    move-result-wide v1

    .line 9
    const/16 v3, 0x20

    .line 11
    shr-long/2addr v1, v3

    .line 12
    long-to-int v1, v1

    .line 13
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 20
    move-result v2

    .line 21
    int-to-float v2, v2

    .line 22
    cmpg-float v1, v1, v2

    .line 24
    if-ltz v1, :cond_2

    .line 26
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 29
    move-result-wide v1

    .line 30
    shr-long/2addr v1, v3

    .line 31
    long-to-int v1, v1

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    move-result v1

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 39
    move-result v2

    .line 40
    int-to-float v2, v2

    .line 41
    cmpl-float v1, v1, v2

    .line 43
    if-gtz v1, :cond_2

    .line 45
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 48
    move-result-wide v1

    .line 49
    const-wide v3, 0xffffffffL

    .line 54
    and-long/2addr v1, v3

    .line 55
    long-to-int v1, v1

    .line 56
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    move-result v1

    .line 60
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 63
    move-result v2

    .line 64
    int-to-float v2, v2

    .line 65
    cmpg-float v1, v1, v2

    .line 67
    if-ltz v1, :cond_2

    .line 69
    invoke-virtual {p0}, Lo0/g;->B()J

    .line 72
    move-result-wide v1

    .line 73
    and-long/2addr v1, v3

    .line 74
    long-to-int p0, v1

    .line 75
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 78
    move-result p0

    .line 79
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 82
    move-result p1

    .line 83
    int-to-float p1, p1

    .line 84
    cmpl-float p0, p0, p1

    .line 86
    if-lez p0, :cond_1

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    return v0

    .line 90
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 91
    return p0
.end method

.method private final S()Lkotlin/jvm/functions/Function2;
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
    iget-object v0, p0, Landroidx/compose/material/internal/v;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 9
    return-object v0
.end method

.method private final Z(Lkotlin/jvm/functions/Function2;)V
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
    iget-object v0, p0, Landroidx/compose/material/internal/v;->y:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final g0(Landroidx/compose/ui/unit/x;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/internal/v$b;->a:[I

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

.method private final h0(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/unit/t;

    .line 3
    iget v1, p1, Landroid/graphics/Rect;->left:I

    .line 5
    iget v2, p1, Landroid/graphics/Rect;->top:I

    .line 7
    iget v3, p1, Landroid/graphics/Rect;->right:I

    .line 9
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 11
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/compose/ui/unit/t;-><init>(IIII)V

    .line 14
    return-object v0
.end method


# virtual methods
.method public final P()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/lifecycle/q2;->b(Landroid/view/View;Landroidx/lifecycle/o0;)V

    .line 5
    iget-object v0, p0, Landroidx/compose/material/internal/v;->m:Landroid/view/View;

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 14
    iget-object v0, p0, Landroidx/compose/material/internal/v;->n:Landroid/view/WindowManager;

    .line 16
    invoke-interface {v0, p0}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V

    .line 19
    return-void
.end method

.method public final R()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->t:Landroidx/compose/runtime/d9;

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

.method public final T()Landroidx/compose/ui/unit/t;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/t;

    .line 9
    return-object v0
.end method

.method public final U()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->q:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public final V()Landroidx/compose/ui/unit/v;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/v;

    .line 9
    return-object v0
.end method

.method public final W()Landroidx/compose/ui/window/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->p:Landroidx/compose/ui/window/v;

    .line 3
    return-object v0
.end method

.method public final X()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->l:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final Y(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V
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
    invoke-direct {p0, p2}, Landroidx/compose/material/internal/v;->Z(Lkotlin/jvm/functions/Function2;)V

    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/compose/material/internal/v;->z:Z

    .line 10
    return-void
.end method

.method public final a0(Landroidx/compose/ui/unit/t;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final b0(Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/internal/v;->q:Landroidx/compose/ui/unit/x;

    .line 3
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

.method public final c0(Landroidx/compose/ui/unit/v;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/v;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final d0(Landroidx/compose/ui/window/v;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/internal/v;->p:Landroidx/compose/ui/window/v;

    .line 3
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
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x6f

    .line 14
    if-ne v0, v1, :cond_4

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x1

    .line 32
    if-nez v1, :cond_2

    .line 34
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 40
    invoke-virtual {v0, p1, p0}, Landroid/view/KeyEvent$DispatcherState;->startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V

    .line 43
    return v2

    .line 44
    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 47
    move-result v1

    .line 48
    if-ne v1, v2, :cond_4

    .line 50
    invoke-virtual {v0, p1}, Landroid/view/KeyEvent$DispatcherState;->isTracking(Landroid/view/KeyEvent;)Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 56
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCanceled()Z

    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_4

    .line 62
    iget-object p1, p0, Landroidx/compose/material/internal/v;->k:Lkotlin/jvm/functions/Function0;

    .line 64
    if-eqz p1, :cond_3

    .line 66
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 69
    :cond_3
    return v2

    .line 70
    :cond_4
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 73
    move-result p1

    .line 74
    return p1
.end method

.method public final e0(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/internal/v;->l:Ljava/lang/String;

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
        endOffset = 0x2ec2
        key = -0x3384f299
        startOffset = 0x2e9b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, -0x3384f299    # -6.5811868E7f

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
    const-string v3, "androidx.compose.material.internal.PopupLayout.Content (ExposedDropdownMenuPopup.android.kt:303)"

    .line 50
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 53
    :cond_3
    invoke-direct {p0}, Landroidx/compose/material/internal/v;->S()Lkotlin/jvm/functions/Function2;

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
    new-instance v0, Landroidx/compose/material/internal/s;

    .line 78
    invoke-direct {v0, p0, p2}, Landroidx/compose/material/internal/s;-><init>(Landroidx/compose/material/internal/v;I)V

    .line 81
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 83
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 86
    :cond_6
    return-void
.end method

.method public final f0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->n:Landroid/view/WindowManager;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/internal/v;->o:Landroid/view/WindowManager$LayoutParams;

    .line 5
    invoke-interface {v0, p0, v1}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    return-void
.end method

.method public final i0(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/unit/x;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/internal/v;->k:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/internal/v;->l:Ljava/lang/String;

    .line 5
    invoke-direct {p0, p3}, Landroidx/compose/material/internal/v;->g0(Landroidx/compose/ui/unit/x;)V

    .line 8
    return-void
.end method

.method public final j0()V
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->T()Landroidx/compose/ui/unit/t;

    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->V()Landroidx/compose/ui/unit/v;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/unit/v;->q()J

    .line 17
    move-result-wide v5

    .line 18
    iget-object v0, p0, Landroidx/compose/material/internal/v;->v:Landroid/graphics/Rect;

    .line 20
    iget-object v2, p0, Landroidx/compose/material/internal/v;->m:Landroid/view/View;

    .line 22
    invoke-virtual {v2, v0}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 25
    invoke-direct {p0, v0}, Landroidx/compose/material/internal/v;->h0(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/t;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->G()I

    .line 32
    move-result v2

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/unit/t;->r()I

    .line 36
    move-result v0

    .line 37
    int-to-long v2, v2

    .line 38
    const/16 v7, 0x20

    .line 40
    shl-long/2addr v2, v7

    .line 41
    int-to-long v8, v0

    .line 42
    const-wide v10, 0xffffffffL

    .line 47
    and-long/2addr v8, v10

    .line 48
    or-long/2addr v2, v8

    .line 49
    iget-object v0, p0, Landroidx/compose/material/internal/v;->p:Landroidx/compose/ui/window/v;

    .line 51
    iget-object v4, p0, Landroidx/compose/material/internal/v;->q:Landroidx/compose/ui/unit/x;

    .line 53
    invoke-interface/range {v0 .. v6}, Landroidx/compose/ui/window/v;->a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J

    .line 56
    move-result-wide v0

    .line 57
    iget-object v2, p0, Landroidx/compose/material/internal/v;->o:Landroid/view/WindowManager$LayoutParams;

    .line 59
    shr-long v3, v0, v7

    .line 61
    long-to-int v3, v3

    .line 62
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 64
    and-long/2addr v0, v10

    .line 65
    long-to-int v0, v0

    .line 66
    iput v0, v2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 68
    iget-object v0, p0, Landroidx/compose/material/internal/v;->n:Landroid/view/WindowManager;

    .line 70
    invoke-interface {v0, p0, v2}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 73
    :cond_1
    :goto_0
    return-void
.end method

.method public onGlobalLayout()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/v;->m:Landroid/view/View;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/internal/v;->w:Landroid/graphics/Rect;

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/material/internal/v;->w:Landroid/graphics/Rect;

    .line 10
    iget-object v1, p0, Landroidx/compose/material/internal/v;->v:Landroid/graphics/Rect;

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->j0()V

    .line 21
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 10
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 6
    move-result p1

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 18
    move-result v0

    .line 19
    cmpg-float v0, v0, v1

    .line 21
    if-ltz v0, :cond_2

    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 30
    move-result v2

    .line 31
    int-to-float v2, v2

    .line 32
    cmpl-float v0, v0, v2

    .line 34
    if-gez v0, :cond_2

    .line 36
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 39
    move-result v0

    .line 40
    cmpg-float v0, v0, v1

    .line 42
    if-ltz v0, :cond_2

    .line 44
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 47
    move-result v0

    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 51
    move-result v2

    .line 52
    int-to-float v2, v2

    .line 53
    cmpl-float v0, v0, v2

    .line 55
    if-gez v0, :cond_2

    .line 57
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 60
    move-result v0

    .line 61
    const/4 v2, 0x4

    .line 62
    if-ne v0, v2, :cond_7

    .line 64
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->T()Landroidx/compose/ui/unit/t;

    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_5

    .line 70
    iget-object v2, p0, Landroidx/compose/material/internal/v;->x:Lkotlin/jvm/functions/Function2;

    .line 72
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 75
    move-result v3

    .line 76
    cmpg-float v3, v3, v1

    .line 78
    if-nez v3, :cond_3

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 84
    move-result v3

    .line 85
    cmpg-float v1, v3, v1

    .line 87
    if-nez v1, :cond_4

    .line 89
    :goto_0
    const/4 v1, 0x0

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 94
    move-result v1

    .line 95
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 98
    move-result v3

    .line 99
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 102
    move-result v1

    .line 103
    int-to-long v4, v1

    .line 104
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 107
    move-result v1

    .line 108
    int-to-long v6, v1

    .line 109
    const/16 v1, 0x20

    .line 111
    shl-long v3, v4, v1

    .line 113
    const-wide v8, 0xffffffffL

    .line 118
    and-long v5, v6, v8

    .line 120
    or-long/2addr v3, v5

    .line 121
    invoke-static {v3, v4}, Lo0/g;->d(J)Lo0/g;

    .line 124
    move-result-object v1

    .line 125
    :goto_1
    invoke-interface {v2, v1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Ljava/lang/Boolean;

    .line 131
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_7

    .line 137
    :cond_5
    iget-object p1, p0, Landroidx/compose/material/internal/v;->k:Lkotlin/jvm/functions/Function0;

    .line 139
    if-eqz p1, :cond_6

    .line 141
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 144
    :cond_6
    const/4 p1, 0x1

    .line 145
    return p1

    .line 146
    :cond_7
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 149
    move-result p1

    .line 150
    return p1
.end method

.method protected s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/internal/v;->z:Z

    .line 3
    return v0
.end method

.method public setLayoutDirection(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
