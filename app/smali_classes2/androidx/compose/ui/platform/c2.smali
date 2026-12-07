.class public final Landroidx/compose/ui/platform/c2;
.super Ljava/lang/Object;
.source "GraphicsLayerOwnerLayer.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/y1;
.implements Landroidx/compose/ui/layout/t;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,435:1\n30#2:436\n30#2:469\n80#3:437\n85#3:439\n90#3:441\n53#3,3:443\n60#3:447\n70#3:450\n85#3:453\n90#3:455\n53#3,3:457\n80#3:470\n60#3:478\n70#3:482\n54#4:438\n59#4:440\n54#4:452\n59#4:454\n30#5:442\n30#5:456\n278#5:475\n65#6:446\n69#6:449\n71#6:476\n65#6:477\n73#6:480\n69#6:481\n23#7:448\n23#7:451\n23#7:479\n78#8,5:460\n103#8,4:465\n1#9:471\n49#10:472\n52#10,2:473\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n*L\n63#1:436\n358#1:469\n63#1:437\n145#1:439\n146#1:441\n144#1:443,3\n222#1:447\n223#1:450\n270#1:453\n271#1:455\n269#1:457,3\n358#1:470\n411#1:478\n411#1:482\n145#1:438\n146#1:440\n270#1:452\n271#1:454\n144#1:442\n269#1:456\n412#1:475\n222#1:446\n223#1:449\n411#1:476\n411#1:477\n411#1:480\n411#1:481\n222#1:448\n223#1:451\n411#1:479\n335#1:460,5\n338#1:465,4\n391#1:472\n403#1:473,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u0012\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010\'\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020&H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008+\u0010(J!\u0010,\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008.\u0010\u0016J\u000f\u0010/\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008/\u0010\u0016J\u000f\u00100\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00080\u0010\u0016J\u001f\u00103\u001a\u00020!2\u0006\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020#H\u0016\u00a2\u0006\u0004\u00083\u00104J\u001f\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u0002052\u0006\u00102\u001a\u00020#H\u0016\u00a2\u0006\u0004\u00087\u00108JW\u00109\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010>\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008>\u0010=R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010?R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010BRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010CR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0016\u0010J\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0014\u0010L\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010KR$\u0010R\u001a\u00020#2\u0006\u0010O\u001a\u00020#8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u00083\u0010I\"\u0004\u0008P\u0010QR\u0016\u0010U\u001a\u00020S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010TR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0014\u0010\u001e\u001a\u00020Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010[R\u0016\u0010^\u001a\u00020\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010]R\u0016\u0010a\u001a\u00020_8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010GR\u0018\u0010d\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010cR\u0016\u0010e\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010IR\u0016\u0010f\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010IR\u0016\u0010h\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010IR\"\u0010n\u001a\u00020i8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008j\u0010k\u001a\u0004\u0008`\u0010l\"\u0004\u0008W\u0010mR\"\u0010p\u001a\u00020#8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010I\u001a\u0004\u0008g\u0010o\"\u0004\u0008F\u0010QR\u0016\u0010q\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010IR%\u0010v\u001a\u0013\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u000f0r\u00a2\u0006\u0002\u0008t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010uR\u0014\u0010y\u001a\u00020w8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010xR\u0014\u0010z\u001a\u00020w8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010xR\u0014\u0010{\u001a\u00020\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010\u001a\u00a8\u0006|"
    }
    d2 = {
        "Landroidx/compose/ui/platform/c2;",
        "Landroidx/compose/ui/node/y1;",
        "Landroidx/compose/ui/layout/t;",
        "Landroidx/compose/ui/graphics/layer/c;",
        "graphicsLayer",
        "Landroidx/compose/ui/graphics/f3;",
        "context",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "ownerView",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/graphics/z1;",
        "Lkotlin/ParameterName;",
        "name",
        "canvas",
        "parentLayer",
        "",
        "drawBlock",
        "Lkotlin/Function0;",
        "invalidateParentLayer",
        "<init>",
        "(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/graphics/f3;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V",
        "x",
        "()V",
        "z",
        "Landroidx/compose/ui/graphics/v3;",
        "v",
        "()[F",
        "u",
        "y",
        "Landroidx/compose/ui/graphics/e5;",
        "scope",
        "n",
        "(Landroidx/compose/ui/graphics/e5;)V",
        "Lo0/g;",
        "position",
        "",
        "m",
        "(J)Z",
        "Landroidx/compose/ui/unit/r;",
        "q",
        "(J)V",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "k",
        "d",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V",
        "r",
        "invalidate",
        "destroy",
        "point",
        "inverse",
        "j",
        "(JZ)J",
        "Lo0/e;",
        "rect",
        "h",
        "(Lo0/e;Z)V",
        "c",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V",
        "matrix",
        "a",
        "([F)V",
        "p",
        "Landroidx/compose/ui/graphics/layer/c;",
        "b",
        "Landroidx/compose/ui/graphics/f3;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "Lkotlin/jvm/functions/Function2;",
        "e",
        "Lkotlin/jvm/functions/Function0;",
        "f",
        "J",
        "g",
        "Z",
        "isDestroyed",
        "[F",
        "matrixCache",
        "i",
        "inverseMatrixCache",
        "value",
        "w",
        "(Z)V",
        "isDirty",
        "Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/x;",
        "l",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "",
        "I",
        "mutatedFields",
        "Landroidx/compose/ui/graphics/s5;",
        "o",
        "transformOrigin",
        "Landroidx/compose/ui/graphics/y3;",
        "Landroidx/compose/ui/graphics/y3;",
        "outline",
        "isMatrixDirty",
        "isInverseMatrixDirty",
        "s",
        "isIdentity",
        "",
        "t",
        "F",
        "()F",
        "(F)V",
        "frameRate",
        "()Z",
        "isFrameRateFromParent",
        "drawnWithEnabledZ",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/ExtensionFunctionType;",
        "Lkotlin/jvm/functions/Function1;",
        "recordLambda",
        "",
        "()J",
        "layerId",
        "ownerViewId",
        "underlyingMatrix",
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
        "SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,435:1\n30#2:436\n30#2:469\n80#3:437\n85#3:439\n90#3:441\n53#3,3:443\n60#3:447\n70#3:450\n85#3:453\n90#3:455\n53#3,3:457\n80#3:470\n60#3:478\n70#3:482\n54#4:438\n59#4:440\n54#4:452\n59#4:454\n30#5:442\n30#5:456\n278#5:475\n65#6:446\n69#6:449\n71#6:476\n65#6:477\n73#6:480\n69#6:481\n23#7:448\n23#7:451\n23#7:479\n78#8,5:460\n103#8,4:465\n1#9:471\n49#10:472\n52#10,2:473\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n*L\n63#1:436\n358#1:469\n63#1:437\n145#1:439\n146#1:441\n144#1:443,3\n222#1:447\n223#1:450\n270#1:453\n271#1:455\n269#1:457,3\n358#1:470\n411#1:478\n411#1:482\n145#1:438\n146#1:440\n270#1:452\n271#1:454\n144#1:442\n269#1:456\n412#1:475\n222#1:446\n223#1:449\n411#1:476\n411#1:477\n411#1:480\n411#1:481\n222#1:448\n223#1:451\n411#1:479\n335#1:460,5\n338#1:465,4\n391#1:472\n403#1:473,2\n*E\n"
    }
.end annotation


# static fields
.field public static final x:I = 0x8


# instance fields
.field private a:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/graphics/f3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/platform/AndroidComposeView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Lkotlin/jvm/functions/Function0;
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

.field private f:J

.field private g:Z

.field private final h:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:[F
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Z

.field private k:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/ui/graphics/drawscope/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:I

.field private o:J

.field private p:Landroidx/compose/ui/graphics/y3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private q:Z

.field private r:Z

.field private s:Z

.field private t:F

.field private u:Z

.field private v:Z

.field private final w:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/graphics/f3;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/f3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/platform/AndroidComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Landroidx/compose/ui/graphics/f3;",
            "Landroidx/compose/ui/platform/AndroidComposeView;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/platform/c2;->b:Landroidx/compose/ui/graphics/f3;

    .line 8
    iput-object p3, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 10
    iput-object p4, p0, Landroidx/compose/ui/platform/c2;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/ui/platform/c2;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    const p1, 0x7fffffff

    .line 17
    int-to-long p1, p1

    .line 18
    const/16 p3, 0x20

    .line 20
    shl-long p3, p1, p3

    .line 22
    const-wide v0, 0xffffffffL

    .line 27
    and-long/2addr p1, v0

    .line 28
    or-long/2addr p1, p3

    .line 29
    iput-wide p1, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 31
    const/4 p1, 0x0

    .line 32
    const/4 p2, 0x1

    .line 33
    invoke-static {p1, p2, p1}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 36
    move-result-object p3

    .line 37
    iput-object p3, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 39
    const/4 p3, 0x0

    .line 40
    const/4 p4, 0x2

    .line 41
    const/high16 p5, 0x3f800000    # 1.0f

    .line 43
    invoke-static {p5, p3, p4, p1}, Landroidx/compose/ui/unit/g;->b(FFILjava/lang/Object;)Landroidx/compose/ui/unit/e;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/compose/ui/platform/c2;->k:Landroidx/compose/ui/unit/e;

    .line 49
    sget-object p1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 51
    iput-object p1, p0, Landroidx/compose/ui/platform/c2;->l:Landroidx/compose/ui/unit/x;

    .line 53
    new-instance p1, Landroidx/compose/ui/graphics/drawscope/a;

    .line 55
    invoke-direct {p1}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    .line 58
    iput-object p1, p0, Landroidx/compose/ui/platform/c2;->m:Landroidx/compose/ui/graphics/drawscope/a;

    .line 60
    sget-object p1, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 68
    move-result-wide p3

    .line 69
    iput-wide p3, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 71
    iput-boolean p2, p0, Landroidx/compose/ui/platform/c2;->s:Z

    .line 73
    new-instance p1, Landroidx/compose/ui/platform/c2$a;

    .line 75
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/c2$a;-><init>(Landroidx/compose/ui/platform/c2;)V

    .line 78
    iput-object p1, p0, Landroidx/compose/ui/platform/c2;->w:Lkotlin/jvm/functions/Function1;

    .line 80
    return-void
.end method

.method public static final synthetic t(Landroidx/compose/ui/platform/c2;)Lkotlin/jvm/functions/Function2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/c2;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object p0
.end method

.method private final u()[F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->i:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-static {v1, v0, v1}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/platform/c2;->i:[F

    .line 13
    :cond_0
    iget-boolean v2, p0, Landroidx/compose/ui/platform/c2;->r:Z

    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_2

    .line 18
    aget v2, v0, v3

    .line 20
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    return-object v1

    .line 27
    :cond_1
    return-object v0

    .line 28
    :cond_2
    iput-boolean v3, p0, Landroidx/compose/ui/platform/c2;->r:Z

    .line 30
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->y()V

    .line 33
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 35
    iget-boolean v4, p0, Landroidx/compose/ui/platform/c2;->s:Z

    .line 37
    if-eqz v4, :cond_3

    .line 39
    return-object v2

    .line 40
    :cond_3
    invoke-static {v2, v0}, Landroidx/compose/ui/platform/p2;->a([F[F)Z

    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_4

    .line 46
    return-object v0

    .line 47
    :cond_4
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 49
    aput v2, v0, v3

    .line 51
    return-object v1
.end method

.method private final v()[F
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->y()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 6
    return-object v0
.end method

.method private final w(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/c2;->j:Z

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    iput-boolean p1, p0, Landroidx/compose/ui/platform/c2;->j:Z

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    invoke-virtual {v0, p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->B2(Landroidx/compose/ui/node/y1;Z)V

    .line 12
    :cond_0
    return-void
.end method

.method private final x()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/a6;->a:Landroidx/compose/ui/platform/a6;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/a6;->a(Landroidx/compose/ui/platform/AndroidComposeView;)V

    .line 8
    return-void
.end method

.method private final y()V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/compose/ui/platform/c2;->q:Z

    .line 5
    if-eqz v1, :cond_1

    .line 7
    iget-object v1, v0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->x()J

    .line 12
    move-result-wide v2

    .line 13
    const-wide v4, 0x7fffffff7fffffffL

    .line 18
    and-long/2addr v2, v4

    .line 19
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 24
    cmp-long v2, v2, v4

    .line 26
    if-nez v2, :cond_0

    .line 28
    iget-wide v2, v0, Landroidx/compose/ui/platform/c2;->f:J

    .line 30
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 33
    move-result-wide v2

    .line 34
    invoke-static {v2, v3}, Lo0/o;->b(J)J

    .line 37
    move-result-wide v2

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->x()J

    .line 42
    move-result-wide v2

    .line 43
    :goto_0
    const/16 v4, 0x20

    .line 45
    shr-long v4, v2, v4

    .line 47
    long-to-int v4, v4

    .line 48
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    move-result v6

    .line 52
    const-wide v4, 0xffffffffL

    .line 57
    and-long/2addr v2, v4

    .line 58
    long-to-int v2, v2

    .line 59
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 62
    move-result v7

    .line 63
    iget-object v5, v0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 65
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->I()F

    .line 68
    move-result v8

    .line 69
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->J()F

    .line 72
    move-result v9

    .line 73
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->z()F

    .line 76
    move-result v11

    .line 77
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->A()F

    .line 80
    move-result v12

    .line 81
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->B()F

    .line 84
    move-result v13

    .line 85
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->C()F

    .line 88
    move-result v14

    .line 89
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->D()F

    .line 92
    move-result v15

    .line 93
    const/4 v10, 0x0

    .line 94
    const/16 v16, 0x0

    .line 96
    const/16 v17, 0x410

    .line 98
    const/16 v18, 0x0

    .line 100
    invoke-static/range {v5 .. v18}, Landroidx/compose/ui/graphics/v3;->o([FFFFFFFFFFFFILjava/lang/Object;)V

    .line 103
    const/4 v1, 0x0

    .line 104
    iput-boolean v1, v0, Landroidx/compose/ui/platform/c2;->q:Z

    .line 106
    iget-object v1, v0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 108
    invoke-static {v1}, Landroidx/compose/ui/graphics/w3;->b([F)Z

    .line 111
    move-result v1

    .line 112
    iput-boolean v1, v0, Landroidx/compose/ui/platform/c2;->s:Z

    .line 114
    :cond_1
    return-void
.end method

.method private final z()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->p:Landroidx/compose/ui/graphics/y3;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 8
    invoke-static {v1, v0}, Landroidx/compose/ui/graphics/layer/e;->b(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/graphics/y3;)V

    .line 11
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    const/16 v2, 0x21

    .line 15
    if-ge v1, v2, :cond_2

    .line 17
    instance-of v1, v0, Landroidx/compose/ui/graphics/y3$a;

    .line 19
    if-nez v1, :cond_1

    .line 21
    instance-of v1, v0, Landroidx/compose/ui/graphics/y3$c;

    .line 23
    if-eqz v1, :cond_2

    .line 25
    check-cast v0, Landroidx/compose/ui/graphics/y3$c;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lo0/m;->q(Lo0/l;)Z

    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 37
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->e:Lkotlin/jvm/functions/Function0;

    .line 39
    if-eqz v0, :cond_2

    .line 41
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 44
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public a([F)V
    .locals 1
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->y()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 6
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/v3;->w([F[F)V

    .line 9
    return-void
.end method

.method public b()[F
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->y()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 6
    return-object v0
.end method

.method public c(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V
    .locals 5
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->b:Landroidx/compose/ui/graphics/f3;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/layer/c;->K()Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    const-string v1, "layer should have been released before reuse"

    .line 15
    invoke-static {v1}, Lu0/a;->g(Ljava/lang/String;)V

    .line 18
    :cond_0
    invoke-interface {v0}, Landroidx/compose/ui/graphics/f3;->b()Landroidx/compose/ui/graphics/layer/c;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 24
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Landroidx/compose/ui/platform/c2;->g:Z

    .line 27
    iput-object p1, p0, Landroidx/compose/ui/platform/c2;->d:Lkotlin/jvm/functions/Function2;

    .line 29
    iput-object p2, p0, Landroidx/compose/ui/platform/c2;->e:Lkotlin/jvm/functions/Function0;

    .line 31
    iput-boolean v0, p0, Landroidx/compose/ui/platform/c2;->q:Z

    .line 33
    iput-boolean v0, p0, Landroidx/compose/ui/platform/c2;->r:Z

    .line 35
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, Landroidx/compose/ui/platform/c2;->s:Z

    .line 38
    iget-object p1, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 40
    invoke-static {p1}, Landroidx/compose/ui/graphics/v3;->m([F)V

    .line 43
    iget-object p1, p0, Landroidx/compose/ui/platform/c2;->i:[F

    .line 45
    if-eqz p1, :cond_1

    .line 47
    invoke-static {p1}, Landroidx/compose/ui/graphics/v3;->m([F)V

    .line 50
    :cond_1
    sget-object p1, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 58
    move-result-wide p1

    .line 59
    iput-wide p1, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 61
    iput-boolean v0, p0, Landroidx/compose/ui/platform/c2;->v:Z

    .line 63
    const p1, 0x7fffffff

    .line 66
    int-to-long p1, p1

    .line 67
    const/16 v1, 0x20

    .line 69
    shl-long v1, p1, v1

    .line 71
    const-wide v3, 0xffffffffL

    .line 76
    and-long/2addr p1, v3

    .line 77
    or-long/2addr p1, v1

    .line 78
    iput-wide p1, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 80
    const/4 p1, 0x0

    .line 81
    iput-object p1, p0, Landroidx/compose/ui/platform/c2;->p:Landroidx/compose/ui/graphics/y3;

    .line 83
    iput v0, p0, Landroidx/compose/ui/platform/c2;->n:I

    .line 85
    return-void

    .line 86
    :cond_2
    const-string p1, "currently reuse is only supported when we manage the layer lifecycle"

    .line 88
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 91
    move-result-object p1

    .line 92
    throw p1
.end method

.method public d(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/c2;->r()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/layer/c;->E()F

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    cmpl-float v0, v0, v1

    .line 13
    if-lez v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-boolean v0, p0, Landroidx/compose/ui/platform/c2;->v:Z

    .line 20
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->m:Landroidx/compose/ui/graphics/drawscope/a;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 29
    invoke-interface {v0, p2}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 32
    iget-object p1, p0, Landroidx/compose/ui/platform/c2;->m:Landroidx/compose/ui/graphics/drawscope/a;

    .line 34
    iget-object p2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 36
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V

    .line 39
    return-void
.end method

.method public destroy()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/compose/ui/platform/c2;->t:F

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/compose/ui/platform/c2;->u:Z

    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Landroidx/compose/ui/platform/c2;->d:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object v1, p0, Landroidx/compose/ui/platform/c2;->e:Lkotlin/jvm/functions/Function0;

    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p0, Landroidx/compose/ui/platform/c2;->g:Z

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/c2;->w(Z)V

    .line 18
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->b:Landroidx/compose/ui/graphics/f3;

    .line 20
    if-eqz v0, :cond_0

    .line 22
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 24
    invoke-interface {v0, v1}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 27
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 29
    invoke-virtual {v0, p0}, Landroidx/compose/ui/platform/AndroidComposeView;->H2(Landroidx/compose/ui/node/y1;)Z

    .line 32
    :cond_0
    return-void
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/layer/c;->u()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public f(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/platform/c2;->u:Z

    .line 3
    return-void
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/layer/c;->w()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public h(Lo0/e;Z)V
    .locals 1
    .param p1    # Lo0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->u()[F

    .line 6
    move-result-object p2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->y()V

    .line 11
    iget-object p2, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 13
    :goto_0
    iget-boolean v0, p0, Landroidx/compose/ui/platform/c2;->s:Z

    .line 15
    if-nez v0, :cond_2

    .line 17
    if-nez p2, :cond_1

    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {p1, p2, p2, p2, p2}, Lo0/e;->B(FFFF)V

    .line 23
    return-void

    .line 24
    :cond_1
    invoke-static {p2, p1}, Landroidx/compose/ui/graphics/v3;->l([FLo0/e;)V

    .line 27
    :cond_2
    return-void
.end method

.method public invalidate()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/c2;->j:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/ui/platform/c2;->g:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/c2;->w(Z)V

    .line 18
    :cond_0
    return-void
.end method

.method public j(JZ)J
    .locals 1

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->u()[F

    .line 6
    move-result-object p3

    .line 7
    if-nez p3, :cond_1

    .line 9
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->a()J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->y()V

    .line 22
    iget-object p3, p0, Landroidx/compose/ui/platform/c2;->h:[F

    .line 24
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/c2;->s:Z

    .line 26
    if-eqz v0, :cond_2

    .line 28
    return-wide p1

    .line 29
    :cond_2
    invoke-static {p3, p1, p2}, Landroidx/compose/ui/graphics/v3;->j([FJ)J

    .line 32
    move-result-wide p1

    .line 33
    return-wide p1
.end method

.method public k(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 3
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->s2()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 19
    sget-object v1, Landroidx/compose/ui/t;->b:Landroidx/compose/ui/t$a;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/t;->b()F

    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->B0(F)V

    .line 31
    :cond_0
    iput-wide p1, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 33
    invoke-virtual {p0}, Landroidx/compose/ui/platform/c2;->invalidate()V

    .line 36
    :cond_1
    return-void
.end method

.method public l(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/c2;->t:F

    .line 3
    return-void
.end method

.method public m(J)Z
    .locals 8

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p1, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v2

    .line 10
    const-wide v0, 0xffffffffL

    .line 15
    and-long/2addr p1, v0

    .line 16
    long-to-int p1, p1

    .line 17
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result v3

    .line 21
    iget-object p1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/layer/c;->p()Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 29
    iget-object p1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 31
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/layer/c;->v()Landroidx/compose/ui/graphics/y3;

    .line 34
    move-result-object v1

    .line 35
    const/16 v6, 0x18

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/platform/u4;->c(Landroidx/compose/ui/graphics/y3;FFLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;ILjava/lang/Object;)Z

    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_0
    const/4 p1, 0x1

    .line 46
    return p1
.end method

.method public n(Landroidx/compose/ui/graphics/e5;)V
    .locals 10
    .param p1    # Landroidx/compose/ui/graphics/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->w()I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/compose/ui/platform/c2;->n:I

    .line 7
    or-int/2addr v0, v1

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->o()Landroidx/compose/ui/unit/x;

    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Landroidx/compose/ui/platform/c2;->l:Landroidx/compose/ui/unit/x;

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->i()Landroidx/compose/ui/unit/e;

    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Landroidx/compose/ui/platform/c2;->k:Landroidx/compose/ui/unit/e;

    .line 20
    and-int/lit16 v1, v0, 0x1000

    .line 22
    if-eqz v1, :cond_0

    .line 24
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->b8()J

    .line 27
    move-result-wide v2

    .line 28
    iput-wide v2, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 30
    :cond_0
    and-int/lit8 v2, v0, 0x1

    .line 32
    if-eqz v2, :cond_1

    .line 34
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->C()F

    .line 39
    move-result v3

    .line 40
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->n0(F)V

    .line 43
    :cond_1
    and-int/lit8 v2, v0, 0x2

    .line 45
    if-eqz v2, :cond_2

    .line 47
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 49
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->I()F

    .line 52
    move-result v3

    .line 53
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->o0(F)V

    .line 56
    :cond_2
    and-int/lit8 v2, v0, 0x4

    .line 58
    if-eqz v2, :cond_3

    .line 60
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 62
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->getAlpha()F

    .line 65
    move-result v3

    .line 66
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->V(F)V

    .line 69
    :cond_3
    and-int/lit8 v2, v0, 0x8

    .line 71
    if-eqz v2, :cond_4

    .line 73
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->v()F

    .line 78
    move-result v3

    .line 79
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->t0(F)V

    .line 82
    :cond_4
    and-int/lit8 v2, v0, 0x10

    .line 84
    if-eqz v2, :cond_5

    .line 86
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->u()F

    .line 91
    move-result v3

    .line 92
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->u0(F)V

    .line 95
    :cond_5
    and-int/lit8 v2, v0, 0x20

    .line 97
    if-eqz v2, :cond_6

    .line 99
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 101
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->f0()F

    .line 104
    move-result v3

    .line 105
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->p0(F)V

    .line 108
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->f0()F

    .line 111
    move-result v2

    .line 112
    const/4 v3, 0x0

    .line 113
    cmpl-float v2, v2, v3

    .line 115
    if-lez v2, :cond_6

    .line 117
    iget-boolean v2, p0, Landroidx/compose/ui/platform/c2;->v:Z

    .line 119
    if-nez v2, :cond_6

    .line 121
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->e:Lkotlin/jvm/functions/Function0;

    .line 123
    if-eqz v2, :cond_6

    .line 125
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 128
    :cond_6
    and-int/lit8 v2, v0, 0x40

    .line 130
    if-eqz v2, :cond_7

    .line 132
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 134
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->k0()J

    .line 137
    move-result-wide v3

    .line 138
    invoke-virtual {v2, v3, v4}, Landroidx/compose/ui/graphics/layer/c;->W(J)V

    .line 141
    :cond_7
    and-int/lit16 v2, v0, 0x80

    .line 143
    if-eqz v2, :cond_8

    .line 145
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 147
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->N()J

    .line 150
    move-result-wide v3

    .line 151
    invoke-virtual {v2, v3, v4}, Landroidx/compose/ui/graphics/layer/c;->r0(J)V

    .line 154
    :cond_8
    and-int/lit16 v2, v0, 0x400

    .line 156
    if-eqz v2, :cond_9

    .line 158
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 160
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->y()F

    .line 163
    move-result v3

    .line 164
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->k0(F)V

    .line 167
    :cond_9
    and-int/lit16 v2, v0, 0x100

    .line 169
    if-eqz v2, :cond_a

    .line 171
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 173
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->E()F

    .line 176
    move-result v3

    .line 177
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->i0(F)V

    .line 180
    :cond_a
    and-int/lit16 v2, v0, 0x200

    .line 182
    if-eqz v2, :cond_b

    .line 184
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 186
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->x()F

    .line 189
    move-result v3

    .line 190
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->j0(F)V

    .line 193
    :cond_b
    and-int/lit16 v2, v0, 0x800

    .line 195
    if-eqz v2, :cond_c

    .line 197
    iget-object v2, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 199
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->p()F

    .line 202
    move-result v3

    .line 203
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/layer/c;->Y(F)V

    .line 206
    :cond_c
    if-eqz v1, :cond_e

    .line 208
    iget-wide v1, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 210
    sget-object v3, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 212
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 218
    move-result-wide v3

    .line 219
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/graphics/s5;->i(JJ)Z

    .line 222
    move-result v1

    .line 223
    if-eqz v1, :cond_d

    .line 225
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 227
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 229
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    invoke-static {}, Lo0/g;->b()J

    .line 235
    move-result-wide v2

    .line 236
    invoke-virtual {v1, v2, v3}, Landroidx/compose/ui/graphics/layer/c;->d0(J)V

    .line 239
    goto :goto_0

    .line 240
    :cond_d
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 242
    iget-wide v2, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 244
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/s5;->k(J)F

    .line 247
    move-result v2

    .line 248
    iget-wide v3, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 250
    const/16 v5, 0x20

    .line 252
    shr-long/2addr v3, v5

    .line 253
    long-to-int v3, v3

    .line 254
    int-to-float v3, v3

    .line 255
    mul-float/2addr v2, v3

    .line 256
    iget-wide v3, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 258
    invoke-static {v3, v4}, Landroidx/compose/ui/graphics/s5;->l(J)F

    .line 261
    move-result v3

    .line 262
    iget-wide v6, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 264
    const-wide v8, 0xffffffffL

    .line 269
    and-long/2addr v6, v8

    .line 270
    long-to-int v4, v6

    .line 271
    int-to-float v4, v4

    .line 272
    mul-float/2addr v3, v4

    .line 273
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 276
    move-result v2

    .line 277
    int-to-long v6, v2

    .line 278
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 281
    move-result v2

    .line 282
    int-to-long v2, v2

    .line 283
    shl-long v4, v6, v5

    .line 285
    and-long/2addr v2, v8

    .line 286
    or-long/2addr v2, v4

    .line 287
    invoke-virtual {v1, v2, v3}, Landroidx/compose/ui/graphics/layer/c;->d0(J)V

    .line 290
    :cond_e
    :goto_0
    and-int/lit16 v1, v0, 0x4000

    .line 292
    if-eqz v1, :cond_f

    .line 294
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 296
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->d()Z

    .line 299
    move-result v2

    .line 300
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/layer/c;->Z(Z)V

    .line 303
    :cond_f
    const/high16 v1, 0x20000

    .line 305
    and-int/2addr v1, v0

    .line 306
    if-eqz v1, :cond_10

    .line 308
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 310
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->m()Landroidx/compose/ui/graphics/x4;

    .line 313
    move-result-object v2

    .line 314
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/layer/c;->h0(Landroidx/compose/ui/graphics/x4;)V

    .line 317
    :cond_10
    const/high16 v1, 0x40000

    .line 319
    and-int/2addr v1, v0

    .line 320
    if-eqz v1, :cond_11

    .line 322
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 324
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->g()Landroidx/compose/ui/graphics/i2;

    .line 327
    move-result-object v2

    .line 328
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/layer/c;->a0(Landroidx/compose/ui/graphics/i2;)V

    .line 331
    :cond_11
    const/high16 v1, 0x80000

    .line 333
    and-int/2addr v1, v0

    .line 334
    if-eqz v1, :cond_12

    .line 336
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 338
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->h()I

    .line 341
    move-result v2

    .line 342
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/layer/c;->X(I)V

    .line 345
    :cond_12
    const v1, 0x8000

    .line 348
    and-int/2addr v1, v0

    .line 349
    if-eqz v1, :cond_16

    .line 351
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 353
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->V()I

    .line 356
    move-result v2

    .line 357
    sget-object v3, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 359
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 362
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 365
    move-result v4

    .line 366
    if-ne v2, v4, :cond_13

    .line 368
    sget-object v2, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 370
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 373
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->a()I

    .line 376
    move-result v2

    .line 377
    goto :goto_1

    .line 378
    :cond_13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->c()I

    .line 384
    move-result v4

    .line 385
    if-ne v2, v4, :cond_14

    .line 387
    sget-object v2, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 389
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 395
    move-result v2

    .line 396
    goto :goto_1

    .line 397
    :cond_14
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->b()I

    .line 403
    move-result v3

    .line 404
    if-ne v2, v3, :cond_15

    .line 406
    sget-object v2, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 408
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 411
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->b()I

    .line 414
    move-result v2

    .line 415
    :goto_1
    invoke-virtual {v1, v2}, Landroidx/compose/ui/graphics/layer/c;->b0(I)V

    .line 418
    goto :goto_2

    .line 419
    :cond_15
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 421
    const-string v0, "Not supported composition strategy"

    .line 423
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 426
    throw p1

    .line 427
    :cond_16
    :goto_2
    and-int/lit16 v1, v0, 0x1f1b

    .line 429
    const/4 v2, 0x1

    .line 430
    if-eqz v1, :cond_17

    .line 432
    iput-boolean v2, p0, Landroidx/compose/ui/platform/c2;->q:Z

    .line 434
    iput-boolean v2, p0, Landroidx/compose/ui/platform/c2;->r:Z

    .line 436
    :cond_17
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->p:Landroidx/compose/ui/graphics/y3;

    .line 438
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->z()Landroidx/compose/ui/graphics/y3;

    .line 441
    move-result-object v3

    .line 442
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 445
    move-result v1

    .line 446
    if-nez v1, :cond_18

    .line 448
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->z()Landroidx/compose/ui/graphics/y3;

    .line 451
    move-result-object v1

    .line 452
    iput-object v1, p0, Landroidx/compose/ui/platform/c2;->p:Landroidx/compose/ui/graphics/y3;

    .line 454
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->z()V

    .line 457
    goto :goto_3

    .line 458
    :cond_18
    const/4 v2, 0x0

    .line 459
    :goto_3
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/e5;->w()I

    .line 462
    move-result p1

    .line 463
    iput p1, p0, Landroidx/compose/ui/platform/c2;->n:I

    .line 465
    if-nez v0, :cond_19

    .line 467
    if-eqz v2, :cond_1a

    .line 469
    :cond_19
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->x()V

    .line 472
    iget-object p1, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 474
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->s2()Z

    .line 477
    move-result p1

    .line 478
    if-eqz p1, :cond_1a

    .line 480
    iget-object p1, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 482
    iget v0, p0, Landroidx/compose/ui/platform/c2;->t:F

    .line 484
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->B0(F)V

    .line 487
    :cond_1a
    return-void
.end method

.method public o()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/c2;->t:F

    .line 3
    return v0
.end method

.method public p([F)V
    .locals 1
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->u()[F

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/v3;->w([F[F)V

    .line 10
    :cond_0
    return-void
.end method

.method public q(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->s2()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 11
    sget-object v1, Landroidx/compose/ui/t;->b:Landroidx/compose/ui/t$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/t;->b()F

    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->B0(F)V

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 25
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/layer/c;->s0(J)V

    .line 28
    invoke-direct {p0}, Landroidx/compose/ui/platform/c2;->x()V

    .line 31
    return-void
.end method

.method public r()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->s2()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget v0, p0, Landroidx/compose/ui/platform/c2;->t:F

    .line 11
    const/4 v1, 0x0

    .line 12
    cmpg-float v1, v0, v1

    .line 14
    if-nez v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/platform/c2;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 19
    invoke-virtual {v1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->B0(F)V

    .line 22
    :cond_1
    :goto_0
    iget-boolean v0, p0, Landroidx/compose/ui/platform/c2;->j:Z

    .line 24
    if-eqz v0, :cond_3

    .line 26
    iget-wide v0, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 28
    sget-object v2, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 36
    move-result-wide v2

    .line 37
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/graphics/s5;->i(JJ)Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 43
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 45
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/layer/c;->F()J

    .line 48
    move-result-wide v0

    .line 49
    iget-wide v2, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 51
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_2

    .line 57
    iget-object v0, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 59
    iget-wide v1, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 61
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/s5;->k(J)F

    .line 64
    move-result v1

    .line 65
    iget-wide v2, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 67
    const/16 v4, 0x20

    .line 69
    shr-long/2addr v2, v4

    .line 70
    long-to-int v2, v2

    .line 71
    int-to-float v2, v2

    .line 72
    mul-float/2addr v1, v2

    .line 73
    iget-wide v2, p0, Landroidx/compose/ui/platform/c2;->o:J

    .line 75
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/s5;->l(J)F

    .line 78
    move-result v2

    .line 79
    iget-wide v5, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 81
    const-wide v7, 0xffffffffL

    .line 86
    and-long/2addr v5, v7

    .line 87
    long-to-int v3, v5

    .line 88
    int-to-float v3, v3

    .line 89
    mul-float/2addr v2, v3

    .line 90
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 93
    move-result v1

    .line 94
    int-to-long v5, v1

    .line 95
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 98
    move-result v1

    .line 99
    int-to-long v1, v1

    .line 100
    shl-long v3, v5, v4

    .line 102
    and-long/2addr v1, v7

    .line 103
    or-long/2addr v1, v3

    .line 104
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/layer/c;->d0(J)V

    .line 107
    :cond_2
    iget-object v3, p0, Landroidx/compose/ui/platform/c2;->a:Landroidx/compose/ui/graphics/layer/c;

    .line 109
    iget-object v4, p0, Landroidx/compose/ui/platform/c2;->k:Landroidx/compose/ui/unit/e;

    .line 111
    iget-object v5, p0, Landroidx/compose/ui/platform/c2;->l:Landroidx/compose/ui/unit/x;

    .line 113
    iget-wide v6, p0, Landroidx/compose/ui/platform/c2;->f:J

    .line 115
    iget-object v8, p0, Landroidx/compose/ui/platform/c2;->w:Lkotlin/jvm/functions/Function1;

    .line 117
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/ui/graphics/layer/c;->P(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;JLkotlin/jvm/functions/Function1;)V

    .line 120
    const/4 v0, 0x0

    .line 121
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/c2;->w(Z)V

    .line 124
    :cond_3
    return-void
.end method

.method public s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/c2;->u:Z

    .line 3
    return v0
.end method
