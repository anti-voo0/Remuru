.class public final Landroidx/compose/ui/contentcapture/b;
.super Ljava/lang/Object;
.source "AndroidContentCaptureManager.android.kt"

# interfaces
.implements Landroidx/lifecycle/p;
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/contentcapture/b$a;,
        Landroidx/compose/ui/contentcapture/b$b;,
        Landroidx/compose/ui/contentcapture/b$c;,
        Landroidx/compose/ui/contentcapture/b$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,684:1\n425#1,4:832\n429#1,5:837\n390#2,3:685\n354#2,6:688\n364#2,3:695\n367#2,2:699\n425#2:701\n370#2,6:702\n393#2:708\n425#2:712\n425#2:713\n390#2,3:720\n354#2,6:723\n364#2,3:730\n367#2,2:734\n370#2,6:789\n393#2:795\n382#2,4:801\n354#2,6:805\n364#2,3:812\n367#2,9:816\n386#2:825\n425#2:836\n397#2,3:852\n354#2,6:855\n364#2,3:862\n367#2,9:866\n400#2:875\n397#2,3:876\n354#2,6:879\n364#2,3:886\n367#2,9:890\n400#2:899\n397#2,3:900\n354#2,6:903\n364#2,3:910\n367#2,9:914\n400#2:923\n1399#3:694\n1270#3:698\n1399#3:729\n1270#3:733\n1399#3:750\n1270#3:754\n1399#3:774\n1270#3:778\n1399#3:811\n1270#3:815\n1399#3:861\n1270#3:865\n1399#3:885\n1270#3:889\n1399#3:909\n1270#3:913\n35#4,3:709\n39#4:719\n35#4,5:842\n35#4,5:847\n78#5,5:714\n78#5,5:736\n78#5,5:796\n365#6,3:741\n329#6,6:744\n339#6,3:751\n342#6,9:755\n368#6:764\n365#6,3:765\n329#6,6:768\n339#6,3:775\n342#6,9:779\n368#6:788\n57#7,6:826\n27#8,3:924\n27#8,5:927\n31#8:932\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n*L\n417#1:832,4\n417#1:837,5\n245#1:685,3\n245#1:688,6\n245#1:695,3\n245#1:699,2\n246#1:701\n245#1:702,6\n245#1:708\n264#1:712\n265#1:713\n280#1:720,3\n280#1:723,6\n280#1:730,3\n280#1:734,2\n280#1:789,6\n280#1:795\n335#1:801,4\n335#1:805,6\n335#1:812,3\n335#1:816,9\n335#1:825\n418#1:836\n542#1:852,3\n542#1:855,6\n542#1:862,3\n542#1:866,9\n542#1:875\n551#1:876,3\n551#1:879,6\n551#1:886,3\n551#1:890,9\n551#1:899\n560#1:900,3\n560#1:903,6\n560#1:910,3\n560#1:914,9\n560#1:923\n245#1:694\n245#1:698\n280#1:729\n280#1:733\n291#1:750\n291#1:754\n301#1:774\n301#1:778\n335#1:811\n335#1:815\n542#1:861\n542#1:865\n551#1:885\n551#1:889\n560#1:909\n560#1:913\n262#1:709,3\n262#1:719\n471#1:842,5\n506#1:847,5\n268#1:714,5\n285#1:736,5\n328#1:796,5\n291#1:741,3\n291#1:744,6\n291#1:751,3\n291#1:755,9\n291#1:764\n301#1:765,3\n301#1:768,6\n301#1:775,3\n301#1:779,9\n301#1:788\n409#1:826,6\n152#1:924,3\n161#1:927,5\n152#1:932\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00dc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u0002:\u0003bh^B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\n2\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0013H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u000cJ\u000f\u0010\u001f\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u000cJ\u001d\u0010\"\u001a\u0004\u0018\u00010!*\u00020\r2\u0006\u0010 \u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J-\u0010&\u001a\u00020\n*\u00020\r2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0$H\u0002\u00a2\u0006\u0004\u0008&\u0010\'JN\u0010-\u001a\u00020\n\"\u0004\u0008\u0000\u0010(*\u0008\u0012\u0004\u0012\u00028\u00000)2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0$2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020+0*H\u0082\u0008\u00a2\u0006\u0004\u0008-\u0010.J!\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00182\u0008\u00100\u001a\u0004\u0018\u00010!H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00085\u0010\u000cJ\u001f\u00107\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00182\u0006\u00106\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u00087\u00108J\u0017\u00109\u001a\u00020\n2\u0006\u00106\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010;\u001a\u00020\n2\u0006\u00106\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008;\u0010:J\u000f\u0010<\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008<\u0010\u000cJ\u000f\u0010=\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008=\u0010\u000cJ\u000f\u0010>\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008>\u0010\u000cJ\u0017\u0010@\u001a\u00020\n2\u0006\u00105\u001a\u00020?H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u0017\u0010B\u001a\u00020\n2\u0006\u00105\u001a\u00020?H\u0016\u00a2\u0006\u0004\u0008B\u0010AJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0016\u00a2\u0006\u0004\u0008G\u0010FJ\u0010\u0010H\u001a\u00020\nH\u0080@\u00a2\u0006\u0004\u0008H\u0010IJ\u000f\u0010J\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008J\u0010\u000cJ\u000f\u0010K\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008K\u0010\u000cJ\u000f\u0010L\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008L\u0010\u000cJ\u000f\u0010M\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008M\u0010\u000cJ\u000f\u0010N\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008N\u0010\u000cJ/\u0010V\u001a\u00020\n2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u000e\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010T0SH\u0001\u00a2\u0006\u0004\u0008V\u0010WJ\'\u0010\\\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00002\u000e\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Z0YH\u0001\u00a2\u0006\u0004\u0008\\\u0010]R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008^\u0010_\u001a\u0004\u0008`\u0010aR*\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010gR*\u0010o\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0018\n\u0004\u0008h\u0010i\u0012\u0004\u0008n\u0010\u000c\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010mR\u001a\u0010s\u001a\u0008\u0012\u0004\u0012\u00020q0p8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010rR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010fR\u0016\u0010x\u001a\u00020v8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010wR\u0016\u0010z\u001a\u00020+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010yR\u001a\u0010}\u001a\u0008\u0012\u0004\u0012\u00020\n0{8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u007f\u0010\u0080\u0001R-\u0010\u0086\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00138@@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0005\u0008-\u0010\u0082\u0001\u001a\u0006\u0008\u0083\u0001\u0010\u0084\u0001\"\u0005\u0008\u0085\u0001\u0010\u0017R\u0018\u0010\u0088\u0001\u001a\u00020t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0087\u0001\u0010fR\u001f\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u0089\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008&\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008j\u0010\u008c\u0001R\u0017\u0010\u008e\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010yR\u0018\u0010\u0091\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0083\u0001\u0010\u0090\u0001R \u0010\u0095\u0001\u001a\u0004\u0018\u00010~8@X\u0080\u0004\u00a2\u0006\u000f\u0012\u0005\u0008\u0094\u0001\u0010\u000c\u001a\u0006\u0008\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0098\u0001\u001a\u00020+8@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0096\u0001\u0010\u0097\u0001\u00a8\u0006\u0099\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/contentcapture/b;",
        "Landroidx/lifecycle/p;",
        "Landroid/view/View$OnAttachStateChangeListener;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "view",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/contentcapture/o;",
        "onContentCaptureSession",
        "<init>",
        "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function0;)V",
        "",
        "F",
        "()V",
        "Landroidx/compose/ui/semantics/z;",
        "newNode",
        "Landroidx/compose/ui/platform/s4;",
        "oldNode",
        "E",
        "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V",
        "Landroidx/collection/q0;",
        "Landroidx/compose/ui/semantics/b0;",
        "newSemanticsNodes",
        "g",
        "(Landroidx/collection/q0;)V",
        "",
        "id",
        "",
        "newText",
        "G",
        "(ILjava/lang/String;)V",
        "O",
        "w",
        "index",
        "Landroidx/compose/ui/platform/coreshims/e;",
        "L",
        "(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/coreshims/e;",
        "Lkotlin/Function2;",
        "action",
        "l",
        "(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function2;)V",
        "T",
        "",
        "Lkotlin/Function1;",
        "",
        "predicate",
        "j",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V",
        "virtualId",
        "viewStructure",
        "e",
        "(ILandroidx/compose/ui/platform/coreshims/e;)V",
        "f",
        "(I)V",
        "v",
        "node",
        "M",
        "(ILandroidx/compose/ui/semantics/z;)V",
        "N",
        "(Landroidx/compose/ui/semantics/z;)V",
        "P",
        "K",
        "t",
        "h",
        "Landroid/view/View;",
        "onViewAttachedToWindow",
        "(Landroid/view/View;)V",
        "onViewDetachedFromWindow",
        "Landroidx/lifecycle/o0;",
        "owner",
        "onStart",
        "(Landroidx/lifecycle/o0;)V",
        "onStop",
        "d",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "B",
        "A",
        "C",
        "z",
        "x",
        "",
        "virtualIds",
        "",
        "supportedFormats",
        "Ljava/util/function/Consumer;",
        "Landroid/view/translation/ViewTranslationRequest;",
        "requestsCollector",
        "y",
        "([J[ILjava/util/function/Consumer;)V",
        "contentCaptureManager",
        "Landroid/util/LongSparseArray;",
        "Landroid/view/translation/ViewTranslationResponse;",
        "response",
        "D",
        "(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V",
        "a",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "s",
        "()Landroidx/compose/ui/platform/AndroidComposeView;",
        "b",
        "Lkotlin/jvm/functions/Function0;",
        "r",
        "()Lkotlin/jvm/functions/Function0;",
        "J",
        "(Lkotlin/jvm/functions/Function0;)V",
        "c",
        "Landroidx/compose/ui/contentcapture/o;",
        "m",
        "()Landroidx/compose/ui/contentcapture/o;",
        "H",
        "(Landroidx/compose/ui/contentcapture/o;)V",
        "n",
        "contentCaptureSession",
        "",
        "Landroidx/compose/ui/contentcapture/l;",
        "Ljava/util/List;",
        "bufferedEvents",
        "",
        "SendRecurringContentCaptureEventsIntervalMillis",
        "Landroidx/compose/ui/contentcapture/b$b;",
        "Landroidx/compose/ui/contentcapture/b$b;",
        "translateStatus",
        "Z",
        "currentSemanticsNodesInvalidated",
        "Lkotlinx/coroutines/channels/p;",
        "Lkotlinx/coroutines/channels/p;",
        "boundsUpdateChannel",
        "Landroid/os/Handler;",
        "i",
        "Landroid/os/Handler;",
        "legacyMainHandler",
        "Landroidx/collection/q0;",
        "o",
        "()Landroidx/collection/q0;",
        "I",
        "currentSemanticsNodes",
        "k",
        "currentSemanticsNodesSnapshotTimestampMillis",
        "Landroidx/collection/a2;",
        "Landroidx/collection/a2;",
        "previousSemanticsNodes",
        "Landroidx/compose/ui/platform/s4;",
        "previousSemanticsRoot",
        "checkingForSemanticsChanges",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Runnable;",
        "contentCaptureChangeChecker",
        "p",
        "()Landroid/os/Handler;",
        "q",
        "handler",
        "u",
        "()Z",
        "isEnabled",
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
        "SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,684:1\n425#1,4:832\n429#1,5:837\n390#2,3:685\n354#2,6:688\n364#2,3:695\n367#2,2:699\n425#2:701\n370#2,6:702\n393#2:708\n425#2:712\n425#2:713\n390#2,3:720\n354#2,6:723\n364#2,3:730\n367#2,2:734\n370#2,6:789\n393#2:795\n382#2,4:801\n354#2,6:805\n364#2,3:812\n367#2,9:816\n386#2:825\n425#2:836\n397#2,3:852\n354#2,6:855\n364#2,3:862\n367#2,9:866\n400#2:875\n397#2,3:876\n354#2,6:879\n364#2,3:886\n367#2,9:890\n400#2:899\n397#2,3:900\n354#2,6:903\n364#2,3:910\n367#2,9:914\n400#2:923\n1399#3:694\n1270#3:698\n1399#3:729\n1270#3:733\n1399#3:750\n1270#3:754\n1399#3:774\n1270#3:778\n1399#3:811\n1270#3:815\n1399#3:861\n1270#3:865\n1399#3:885\n1270#3:889\n1399#3:909\n1270#3:913\n35#4,3:709\n39#4:719\n35#4,5:842\n35#4,5:847\n78#5,5:714\n78#5,5:736\n78#5,5:796\n365#6,3:741\n329#6,6:744\n339#6,3:751\n342#6,9:755\n368#6:764\n365#6,3:765\n329#6,6:768\n339#6,3:775\n342#6,9:779\n368#6:788\n57#7,6:826\n27#8,3:924\n27#8,5:927\n31#8:932\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n*L\n417#1:832,4\n417#1:837,5\n245#1:685,3\n245#1:688,6\n245#1:695,3\n245#1:699,2\n246#1:701\n245#1:702,6\n245#1:708\n264#1:712\n265#1:713\n280#1:720,3\n280#1:723,6\n280#1:730,3\n280#1:734,2\n280#1:789,6\n280#1:795\n335#1:801,4\n335#1:805,6\n335#1:812,3\n335#1:816,9\n335#1:825\n418#1:836\n542#1:852,3\n542#1:855,6\n542#1:862,3\n542#1:866,9\n542#1:875\n551#1:876,3\n551#1:879,6\n551#1:886,3\n551#1:890,9\n551#1:899\n560#1:900,3\n560#1:903,6\n560#1:910,3\n560#1:914,9\n560#1:923\n245#1:694\n245#1:698\n280#1:729\n280#1:733\n291#1:750\n291#1:754\n301#1:774\n301#1:778\n335#1:811\n335#1:815\n542#1:861\n542#1:865\n551#1:885\n551#1:889\n560#1:909\n560#1:913\n262#1:709,3\n262#1:719\n471#1:842,5\n506#1:847,5\n268#1:714,5\n285#1:736,5\n328#1:796,5\n291#1:741,3\n291#1:744,6\n291#1:751,3\n291#1:755,9\n291#1:764\n301#1:765,3\n301#1:768,6\n301#1:775,3\n301#1:779,9\n301#1:788\n409#1:826,6\n152#1:924,3\n161#1:927,5\n152#1:932\n*E\n"
    }
.end annotation


# static fields
.field public static final p:Landroidx/compose/ui/contentcapture/b$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final q:I = 0x8

.field public static final r:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final s:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/ui/platform/AndroidComposeView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/contentcapture/o;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/contentcapture/o;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/contentcapture/l;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:J

.field private f:Landroidx/compose/ui/contentcapture/b$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Z

.field private final h:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroid/os/Handler;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/collection/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:J

.field private l:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/platform/s4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Landroidx/compose/ui/platform/s4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:Z

.field private final o:Ljava/lang/Runnable;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "android.view.contentcapture.EventTimestamp"

    sput-object v0, Landroidx/compose/ui/contentcapture/b;->r:Ljava/lang/String;

    const-string v0, "android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX"

    sput-object v0, Landroidx/compose/ui/contentcapture/b;->s:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/compose/ui/contentcapture/b$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/contentcapture/b;->p:Landroidx/compose/ui/contentcapture/b$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/platform/AndroidComposeView;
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
            "Landroidx/compose/ui/platform/AndroidComposeView;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/contentcapture/o;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    new-instance p2, Ljava/util/ArrayList;

    .line 10
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->d:Ljava/util/List;

    .line 15
    const-wide/16 v0, 0x64

    .line 17
    iput-wide v0, p0, Landroidx/compose/ui/contentcapture/b;->e:J

    .line 19
    sget-object p2, Landroidx/compose/ui/contentcapture/b$b;->SHOW_ORIGINAL:Landroidx/compose/ui/contentcapture/b$b;

    .line 21
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->f:Landroidx/compose/ui/contentcapture/b$b;

    .line 23
    const/4 p2, 0x1

    .line 24
    iput-boolean p2, p0, Landroidx/compose/ui/contentcapture/b;->g:Z

    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x6

    .line 28
    invoke-static {p2, v0, v0, v1, v0}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 31
    move-result-object p2

    .line 32
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->h:Lkotlinx/coroutines/channels/p;

    .line 34
    new-instance p2, Landroid/os/Handler;

    .line 36
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 39
    move-result-object v0

    .line 40
    invoke-direct {p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 43
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->i:Landroid/os/Handler;

    .line 45
    invoke-static {}, Landroidx/collection/r0;->d()Landroidx/collection/q0;

    .line 48
    move-result-object p2

    .line 49
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->j:Landroidx/collection/q0;

    .line 51
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    .line 54
    move-result-object p2

    .line 55
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->l:Landroidx/collection/a2;

    .line 57
    new-instance p2, Landroidx/compose/ui/platform/s4;

    .line 59
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 66
    move-result-object p1

    .line 67
    invoke-static {}, Landroidx/collection/r0;->d()Landroidx/collection/q0;

    .line 70
    move-result-object v0

    .line 71
    invoke-direct {p2, p1, v0}, Landroidx/compose/ui/platform/s4;-><init>(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V

    .line 74
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b;->m:Landroidx/compose/ui/platform/s4;

    .line 76
    new-instance p1, Landroidx/compose/ui/contentcapture/a;

    .line 78
    invoke-direct {p1, p0}, Landroidx/compose/ui/contentcapture/a;-><init>(Landroidx/compose/ui/contentcapture/b;)V

    .line 81
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->o:Ljava/lang/Runnable;

    .line 83
    return-void
.end method

.method private final E(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/contentcapture/b$g;

    .line 3
    invoke-direct {v0, p2, p0}, Landroidx/compose/ui/contentcapture/b$g;-><init>(Landroidx/compose/ui/platform/s4;Landroidx/compose/ui/contentcapture/b;)V

    .line 6
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/contentcapture/b;->l(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function2;)V

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    .line 12
    move-result-object p1

    .line 13
    move-object p2, p1

    .line 14
    check-cast p2, Ljava/util/Collection;

    .line 16
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 19
    move-result p2

    .line 20
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-ge v0, p2, :cond_2

    .line 23
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroidx/compose/ui/semantics/z;

    .line 29
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 36
    move-result v3

    .line 37
    invoke-virtual {v2, v3}, Landroidx/collection/q0;->e(I)Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 43
    iget-object v2, p0, Landroidx/compose/ui/contentcapture/b;->l:Landroidx/collection/a2;

    .line 45
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 48
    move-result v3

    .line 49
    invoke-virtual {v2, v3}, Landroidx/collection/q0;->e(I)Z

    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_1

    .line 55
    iget-object v2, p0, Landroidx/compose/ui/contentcapture/b;->l:Landroidx/collection/a2;

    .line 57
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 60
    move-result v3

    .line 61
    invoke-virtual {v2, v3}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_0

    .line 67
    check-cast v2, Landroidx/compose/ui/platform/s4;

    .line 69
    invoke-direct {p0, v1, v2}, Landroidx/compose/ui/contentcapture/b;->E(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V

    .line 72
    goto :goto_1

    .line 73
    :cond_0
    const-string p1, "node not present in pruned tree before this change"

    .line 75
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 78
    move-result-object p1

    .line 79
    throw p1

    .line 80
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    return-void
.end method

.method private final F()V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->l:Landroidx/collection/a2;

    .line 3
    iget-object v1, v0, Landroidx/collection/q0;->b:[I

    .line 5
    iget-object v0, v0, Landroidx/collection/q0;->a:[J

    .line 7
    array-length v2, v0

    .line 8
    add-int/lit8 v2, v2, -0x2

    .line 10
    if-ltz v2, :cond_3

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    aget-wide v5, v0, v4

    .line 16
    not-long v7, v5

    .line 17
    const/4 v9, 0x7

    .line 18
    shl-long/2addr v7, v9

    .line 19
    and-long/2addr v7, v5

    .line 20
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 25
    and-long/2addr v7, v9

    .line 26
    cmp-long v7, v7, v9

    .line 28
    if-eqz v7, :cond_2

    .line 30
    sub-int v7, v4, v2

    .line 32
    not-int v7, v7

    .line 33
    ushr-int/lit8 v7, v7, 0x1f

    .line 35
    const/16 v8, 0x8

    .line 37
    rsub-int/lit8 v7, v7, 0x8

    .line 39
    move v9, v3

    .line 40
    :goto_1
    if-ge v9, v7, :cond_1

    .line 42
    const-wide/16 v10, 0xff

    .line 44
    and-long/2addr v10, v5

    .line 45
    const-wide/16 v12, 0x80

    .line 47
    cmp-long v10, v10, v12

    .line 49
    if-gez v10, :cond_0

    .line 51
    shl-int/lit8 v10, v4, 0x3

    .line 53
    add-int/2addr v10, v9

    .line 54
    aget v10, v1, v10

    .line 56
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 59
    move-result-object v11

    .line 60
    invoke-virtual {v11, v10}, Landroidx/collection/q0;->e(I)Z

    .line 63
    move-result v11

    .line 64
    if-nez v11, :cond_0

    .line 66
    invoke-direct {p0, v10}, Landroidx/compose/ui/contentcapture/b;->f(I)V

    .line 69
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->w()V

    .line 72
    :cond_0
    shr-long/2addr v5, v8

    .line 73
    add-int/lit8 v9, v9, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    if-ne v7, v8, :cond_3

    .line 78
    :cond_2
    if-eq v4, v2, :cond_3

    .line 80
    add-int/lit8 v4, v4, 0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    return-void
.end method

.method private final G(ILjava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 10
    if-nez v0, :cond_1

    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    int-to-long v1, p1

    .line 14
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/contentcapture/o;->a(J)Landroid/view/autofill/AutofillId;

    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_2

    .line 20
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/contentcapture/o;->b(Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V

    .line 23
    return-void

    .line 24
    :cond_2
    const-string p1, "Invalid content capture ID"

    .line 26
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 29
    move-result-object p1

    .line 30
    throw p1
.end method

.method private final K()V
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 7
    iget-object v0, v0, Landroidx/collection/q0;->a:[J

    .line 9
    array-length v2, v0

    .line 10
    add-int/lit8 v2, v2, -0x2

    .line 12
    if-ltz v2, :cond_3

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    :goto_0
    aget-wide v5, v0, v4

    .line 18
    not-long v7, v5

    .line 19
    const/4 v9, 0x7

    .line 20
    shl-long/2addr v7, v9

    .line 21
    and-long/2addr v7, v5

    .line 22
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 27
    and-long/2addr v7, v9

    .line 28
    cmp-long v7, v7, v9

    .line 30
    if-eqz v7, :cond_2

    .line 32
    sub-int v7, v4, v2

    .line 34
    not-int v7, v7

    .line 35
    ushr-int/lit8 v7, v7, 0x1f

    .line 37
    const/16 v8, 0x8

    .line 39
    rsub-int/lit8 v7, v7, 0x8

    .line 41
    move v9, v3

    .line 42
    :goto_1
    if-ge v9, v7, :cond_1

    .line 44
    const-wide/16 v10, 0xff

    .line 46
    and-long/2addr v10, v5

    .line 47
    const-wide/16 v12, 0x80

    .line 49
    cmp-long v10, v10, v12

    .line 51
    if-gez v10, :cond_0

    .line 53
    shl-int/lit8 v10, v4, 0x3

    .line 55
    add-int/2addr v10, v9

    .line 56
    aget-object v10, v1, v10

    .line 58
    check-cast v10, Landroidx/compose/ui/semantics/b0;

    .line 60
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 63
    move-result-object v10

    .line 64
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 67
    move-result-object v10

    .line 68
    sget-object v11, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 70
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/f0;->z()Landroidx/compose/ui/semantics/j0;

    .line 73
    move-result-object v11

    .line 74
    invoke-static {v10, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 77
    move-result-object v11

    .line 78
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 80
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_0

    .line 86
    sget-object v11, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 88
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/r;->F()Landroidx/compose/ui/semantics/j0;

    .line 91
    move-result-object v11

    .line 92
    invoke-static {v10, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 95
    move-result-object v10

    .line 96
    check-cast v10, Landroidx/compose/ui/semantics/a;

    .line 98
    if-eqz v10, :cond_0

    .line 100
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 103
    move-result-object v10

    .line 104
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 106
    if-eqz v10, :cond_0

    .line 108
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 110
    invoke-interface {v10, v11}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    move-result-object v10

    .line 114
    check-cast v10, Ljava/lang/Boolean;

    .line 116
    :cond_0
    shr-long/2addr v5, v8

    .line 117
    add-int/lit8 v9, v9, 0x1

    .line 119
    goto :goto_1

    .line 120
    :cond_1
    if-ne v7, v8, :cond_3

    .line 122
    :cond_2
    if-eq v4, v2, :cond_3

    .line 124
    add-int/lit8 v4, v4, 0x1

    .line 126
    goto :goto_0

    .line 127
    :cond_3
    return-void
.end method

.method private final L(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/coreshims/e;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    const/16 v4, 0x1d

    .line 13
    if-ge v3, v4, :cond_1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object v3, v0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 18
    invoke-static {v3}, Landroidx/compose/ui/platform/coreshims/d;->a(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/a;

    .line 21
    move-result-object v3

    .line 22
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 25
    move-result-object v4

    .line 26
    if-eqz v4, :cond_2

    .line 28
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->s()I

    .line 31
    move-result v3

    .line 32
    int-to-long v3, v3

    .line 33
    invoke-interface {v1, v3, v4}, Landroidx/compose/ui/contentcapture/o;->a(J)Landroid/view/autofill/AutofillId;

    .line 36
    move-result-object v3

    .line 37
    if-nez v3, :cond_3

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {v3}, Landroidx/compose/ui/platform/coreshims/a;->a()Landroid/view/autofill/AutofillId;

    .line 43
    move-result-object v3

    .line 44
    :cond_3
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 47
    move-result v4

    .line 48
    int-to-long v4, v4

    .line 49
    invoke-interface {v1, v3, v4, v5}, Landroidx/compose/ui/contentcapture/o;->d(Landroid/view/autofill/AutofillId;J)Landroidx/compose/ui/platform/coreshims/e;

    .line 52
    move-result-object v6

    .line 53
    if-nez v6, :cond_4

    .line 55
    goto :goto_0

    .line 56
    :cond_4
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 59
    move-result-object v1

    .line 60
    sget-object v3, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 62
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->F()Landroidx/compose/ui/semantics/j0;

    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v1, v4}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_5

    .line 72
    :goto_0
    return-object v2

    .line 73
    :cond_5
    invoke-virtual {v6}, Landroidx/compose/ui/platform/coreshims/e;->a()Landroid/os/Bundle;

    .line 76
    move-result-object v4

    .line 77
    if-eqz v4, :cond_6

    .line 79
    const-string v5, "android.view.contentcapture.EventTimestamp"

    .line 81
    iget-wide v7, v0, Landroidx/compose/ui/contentcapture/b;->k:J

    .line 83
    invoke-virtual {v4, v5, v7, v8}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 86
    const-string v5, "android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX"

    .line 88
    move/from16 v7, p2

    .line 90
    invoke-virtual {v4, v5, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 93
    :cond_6
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->M()Landroidx/compose/ui/semantics/j0;

    .line 96
    move-result-object v4

    .line 97
    invoke-static {v1, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 100
    move-result-object v4

    .line 101
    check-cast v4, Ljava/lang/String;

    .line 103
    if-eqz v4, :cond_7

    .line 105
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 108
    move-result v5

    .line 109
    invoke-virtual {v6, v5, v2, v2, v4}, Landroidx/compose/ui/platform/coreshims/e;->e(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    :cond_7
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->A()Landroidx/compose/ui/semantics/j0;

    .line 115
    move-result-object v2

    .line 116
    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Ljava/lang/Boolean;

    .line 122
    if-eqz v2, :cond_8

    .line 124
    const-string v2, "android.widget.ViewGroup"

    .line 126
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/coreshims/e;->b(Ljava/lang/String;)V

    .line 129
    :cond_8
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 132
    move-result-object v2

    .line 133
    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 136
    move-result-object v2

    .line 137
    move-object v7, v2

    .line 138
    check-cast v7, Ljava/util/List;

    .line 140
    if-eqz v7, :cond_9

    .line 142
    const-string v2, "android.widget.TextView"

    .line 144
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/coreshims/e;->b(Ljava/lang/String;)V

    .line 147
    const/4 v12, 0x0

    .line 148
    const/4 v13, 0x0

    .line 149
    const-string v8, "\n"

    .line 151
    const/4 v9, 0x0

    .line 152
    const/4 v10, 0x0

    .line 153
    const/4 v11, 0x0

    .line 154
    const/16 v14, 0x3e

    .line 156
    const/4 v15, 0x0

    .line 157
    invoke-static/range {v7 .. v15}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/coreshims/e;->f(Ljava/lang/CharSequence;)V

    .line 164
    :cond_9
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 167
    move-result-object v2

    .line 168
    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 171
    move-result-object v2

    .line 172
    check-cast v2, Landroidx/compose/ui/text/f;

    .line 174
    if-eqz v2, :cond_a

    .line 176
    const-string v4, "android.widget.EditText"

    .line 178
    invoke-virtual {v6, v4}, Landroidx/compose/ui/platform/coreshims/e;->b(Ljava/lang/String;)V

    .line 181
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/coreshims/e;->f(Ljava/lang/CharSequence;)V

    .line 184
    :cond_a
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 187
    move-result-object v2

    .line 188
    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 191
    move-result-object v2

    .line 192
    move-object v7, v2

    .line 193
    check-cast v7, Ljava/util/List;

    .line 195
    if-eqz v7, :cond_b

    .line 197
    const/4 v12, 0x0

    .line 198
    const/4 v13, 0x0

    .line 199
    const-string v8, "\n"

    .line 201
    const/4 v9, 0x0

    .line 202
    const/4 v10, 0x0

    .line 203
    const/4 v11, 0x0

    .line 204
    const/16 v14, 0x3e

    .line 206
    const/4 v15, 0x0

    .line 207
    invoke-static/range {v7 .. v15}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/coreshims/e;->c(Ljava/lang/CharSequence;)V

    .line 214
    :cond_b
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->H()Landroidx/compose/ui/semantics/j0;

    .line 217
    move-result-object v2

    .line 218
    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 221
    move-result-object v2

    .line 222
    check-cast v2, Landroidx/compose/ui/semantics/n;

    .line 224
    if-eqz v2, :cond_c

    .line 226
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/n;->p()I

    .line 229
    move-result v2

    .line 230
    invoke-static {v2}, Landroidx/compose/ui/platform/t4;->e(I)Ljava/lang/String;

    .line 233
    move-result-object v2

    .line 234
    if-eqz v2, :cond_c

    .line 236
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/coreshims/e;->b(Ljava/lang/String;)V

    .line 239
    :cond_c
    invoke-static {v1}, Landroidx/compose/ui/platform/t4;->c(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/m4;

    .line 242
    move-result-object v1

    .line 243
    if-eqz v1, :cond_d

    .line 245
    invoke-virtual {v1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {v2}, Landroidx/compose/ui/text/v4;->x()J

    .line 256
    move-result-wide v2

    .line 257
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 260
    move-result v2

    .line 261
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->d()Landroidx/compose/ui/unit/e;

    .line 264
    move-result-object v3

    .line 265
    invoke-interface {v3}, Landroidx/compose/ui/unit/e;->a()F

    .line 268
    move-result v3

    .line 269
    mul-float/2addr v3, v2

    .line 270
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->d()Landroidx/compose/ui/unit/e;

    .line 273
    move-result-object v1

    .line 274
    invoke-interface {v1}, Landroidx/compose/ui/unit/o;->s0()F

    .line 277
    move-result v1

    .line 278
    mul-float/2addr v1, v3

    .line 279
    const/4 v2, 0x0

    .line 280
    invoke-virtual {v6, v1, v2, v2, v2}, Landroidx/compose/ui/platform/coreshims/e;->g(FIII)V

    .line 283
    :cond_d
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->l()Lo0/j;

    .line 286
    move-result-object v1

    .line 287
    invoke-virtual {v1}, Lo0/j;->t()F

    .line 290
    move-result v2

    .line 291
    float-to-int v7, v2

    .line 292
    invoke-virtual {v1}, Lo0/j;->B()F

    .line 295
    move-result v2

    .line 296
    float-to-int v8, v2

    .line 297
    invoke-virtual {v1}, Lo0/j;->x()F

    .line 300
    move-result v2

    .line 301
    invoke-virtual {v1}, Lo0/j;->t()F

    .line 304
    move-result v3

    .line 305
    sub-float/2addr v2, v3

    .line 306
    float-to-int v11, v2

    .line 307
    invoke-virtual {v1}, Lo0/j;->j()F

    .line 310
    move-result v2

    .line 311
    invoke-virtual {v1}, Lo0/j;->B()F

    .line 314
    move-result v1

    .line 315
    sub-float/2addr v2, v1

    .line 316
    float-to-int v12, v2

    .line 317
    const/4 v9, 0x0

    .line 318
    const/4 v10, 0x0

    .line 319
    invoke-virtual/range {v6 .. v12}, Landroidx/compose/ui/platform/coreshims/e;->d(IIIIII)V

    .line 322
    return-object v6
.end method

.method private final M(ILandroidx/compose/ui/semantics/z;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->u()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, p2}, Landroidx/compose/ui/contentcapture/b;->P(Landroidx/compose/ui/semantics/z;)V

    .line 11
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->s()I

    .line 14
    move-result v0

    .line 15
    invoke-direct {p0, p2, p1}, Landroidx/compose/ui/contentcapture/b;->L(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/coreshims/e;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, p1}, Landroidx/compose/ui/contentcapture/b;->e(ILandroidx/compose/ui/platform/coreshims/e;)V

    .line 22
    new-instance p1, Landroidx/compose/ui/contentcapture/b$h;

    .line 24
    invoke-direct {p1, p0}, Landroidx/compose/ui/contentcapture/b$h;-><init>(Landroidx/compose/ui/contentcapture/b;)V

    .line 27
    invoke-direct {p0, p2, p1}, Landroidx/compose/ui/contentcapture/b;->l(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function2;)V

    .line 30
    return-void
.end method

.method private final N(Landroidx/compose/ui/semantics/z;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->u()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 11
    move-result v0

    .line 12
    invoke-direct {p0, v0}, Landroidx/compose/ui/contentcapture/b;->f(I)V

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    .line 18
    move-result-object p1

    .line 19
    move-object v0, p1

    .line 20
    check-cast v0, Ljava/util/Collection;

    .line 22
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    if-ge v1, v0, :cond_1

    .line 29
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroidx/compose/ui/semantics/z;

    .line 35
    invoke-direct {p0, v2}, Landroidx/compose/ui/contentcapture/b;->N(Landroidx/compose/ui/semantics/z;)V

    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    :goto_1
    return-void
.end method

.method private final O()V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/contentcapture/b;->l:Landroidx/collection/a2;

    .line 5
    invoke-virtual {v1}, Landroidx/collection/a2;->P()V

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 11
    move-result-object v1

    .line 12
    iget-object v2, v1, Landroidx/collection/q0;->b:[I

    .line 14
    iget-object v3, v1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 16
    iget-object v1, v1, Landroidx/collection/q0;->a:[J

    .line 18
    array-length v4, v1

    .line 19
    add-int/lit8 v4, v4, -0x2

    .line 21
    if-ltz v4, :cond_3

    .line 23
    const/4 v6, 0x0

    .line 24
    :goto_0
    aget-wide v7, v1, v6

    .line 26
    not-long v9, v7

    .line 27
    const/4 v11, 0x7

    .line 28
    shl-long/2addr v9, v11

    .line 29
    and-long/2addr v9, v7

    .line 30
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 35
    and-long/2addr v9, v11

    .line 36
    cmp-long v9, v9, v11

    .line 38
    if-eqz v9, :cond_2

    .line 40
    sub-int v9, v6, v4

    .line 42
    not-int v9, v9

    .line 43
    ushr-int/lit8 v9, v9, 0x1f

    .line 45
    const/16 v10, 0x8

    .line 47
    rsub-int/lit8 v9, v9, 0x8

    .line 49
    const/4 v11, 0x0

    .line 50
    :goto_1
    if-ge v11, v9, :cond_1

    .line 52
    const-wide/16 v12, 0xff

    .line 54
    and-long/2addr v12, v7

    .line 55
    const-wide/16 v14, 0x80

    .line 57
    cmp-long v12, v12, v14

    .line 59
    if-gez v12, :cond_0

    .line 61
    shl-int/lit8 v12, v6, 0x3

    .line 63
    add-int/2addr v12, v11

    .line 64
    aget v13, v2, v12

    .line 66
    aget-object v12, v3, v12

    .line 68
    check-cast v12, Landroidx/compose/ui/semantics/b0;

    .line 70
    iget-object v14, v0, Landroidx/compose/ui/contentcapture/b;->l:Landroidx/collection/a2;

    .line 72
    new-instance v15, Landroidx/compose/ui/platform/s4;

    .line 74
    invoke-virtual {v12}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 77
    move-result-object v12

    .line 78
    invoke-virtual {v0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 81
    move-result-object v5

    .line 82
    invoke-direct {v15, v12, v5}, Landroidx/compose/ui/platform/s4;-><init>(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V

    .line 85
    invoke-virtual {v14, v13, v15}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 88
    :cond_0
    shr-long/2addr v7, v10

    .line 89
    add-int/lit8 v11, v11, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    if-ne v9, v10, :cond_3

    .line 94
    :cond_2
    if-eq v6, v4, :cond_3

    .line 96
    add-int/lit8 v6, v6, 0x1

    .line 98
    goto :goto_0

    .line 99
    :cond_3
    new-instance v1, Landroidx/compose/ui/platform/s4;

    .line 101
    iget-object v2, v0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 103
    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 114
    move-result-object v3

    .line 115
    invoke-direct {v1, v2, v3}, Landroidx/compose/ui/platform/s4;-><init>(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V

    .line 118
    iput-object v1, v0, Landroidx/compose/ui/contentcapture/b;->m:Landroidx/compose/ui/platform/s4;

    .line 120
    return-void
.end method

.method private final P(Landroidx/compose/ui/semantics/z;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->z()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/contentcapture/b;->f:Landroidx/compose/ui/contentcapture/b$b;

    .line 19
    sget-object v2, Landroidx/compose/ui/contentcapture/b$b;->SHOW_ORIGINAL:Landroidx/compose/ui/contentcapture/b$b;

    .line 21
    if-ne v1, v2, :cond_0

    .line 23
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 31
    sget-object v0, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/r;->F()Landroidx/compose/ui/semantics/j0;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroidx/compose/ui/semantics/a;

    .line 43
    if-eqz p1, :cond_1

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 51
    if-eqz p1, :cond_1

    .line 53
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Ljava/lang/Boolean;

    .line 61
    return-void

    .line 62
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/contentcapture/b;->f:Landroidx/compose/ui/contentcapture/b$b;

    .line 64
    sget-object v2, Landroidx/compose/ui/contentcapture/b$b;->SHOW_TRANSLATED:Landroidx/compose/ui/contentcapture/b$b;

    .line 66
    if-ne v1, v2, :cond_1

    .line 68
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 70
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_1

    .line 76
    sget-object v0, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 78
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/r;->F()Landroidx/compose/ui/semantics/j0;

    .line 81
    move-result-object v0

    .line 82
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Landroidx/compose/ui/semantics/a;

    .line 88
    if-eqz p1, :cond_1

    .line 90
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 96
    if-eqz p1, :cond_1

    .line 98
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 100
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Ljava/lang/Boolean;

    .line 106
    :cond_1
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/contentcapture/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/contentcapture/b;->i(Landroidx/compose/ui/contentcapture/b;)V

    .line 4
    return-void
.end method

.method public static final synthetic b(Landroidx/compose/ui/contentcapture/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->w()V

    .line 4
    return-void
.end method

.method public static final synthetic c(Landroidx/compose/ui/contentcapture/b;ILandroidx/compose/ui/semantics/z;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/contentcapture/b;->M(ILandroidx/compose/ui/semantics/z;)V

    .line 4
    return-void
.end method

.method private final e(ILandroidx/compose/ui/platform/coreshims/e;)V
    .locals 7

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->d:Ljava/util/List;

    .line 6
    new-instance v1, Landroidx/compose/ui/contentcapture/l;

    .line 8
    iget-wide v3, p0, Landroidx/compose/ui/contentcapture/b;->k:J

    .line 10
    sget-object v5, Landroidx/compose/ui/contentcapture/m;->VIEW_APPEAR:Landroidx/compose/ui/contentcapture/m;

    .line 12
    move v2, p1

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v1 .. v6}, Landroidx/compose/ui/contentcapture/l;-><init>(IJLandroidx/compose/ui/contentcapture/m;Landroidx/compose/ui/platform/coreshims/e;)V

    .line 17
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    return-void
.end method

.method private final f(I)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->d:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/contentcapture/l;

    .line 5
    iget-wide v3, p0, Landroidx/compose/ui/contentcapture/b;->k:J

    .line 7
    sget-object v5, Landroidx/compose/ui/contentcapture/m;->VIEW_DISAPPEAR:Landroidx/compose/ui/contentcapture/m;

    .line 9
    const/4 v6, 0x0

    .line 10
    move v2, p1

    .line 11
    invoke-direct/range {v1 .. v6}, Landroidx/compose/ui/contentcapture/l;-><init>(IJLandroidx/compose/ui/contentcapture/m;Landroidx/compose/ui/platform/coreshims/e;)V

    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method private final g(Landroidx/collection/q0;)V
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-object v2, v1, Landroidx/collection/q0;->b:[I

    .line 7
    iget-object v3, v1, Landroidx/collection/q0;->a:[J

    .line 9
    array-length v4, v3

    .line 10
    add-int/lit8 v4, v4, -0x2

    .line 12
    if-ltz v4, :cond_15

    .line 14
    const/4 v6, 0x0

    .line 15
    :goto_0
    aget-wide v7, v3, v6

    .line 17
    not-long v9, v7

    .line 18
    const/4 v11, 0x7

    .line 19
    shl-long/2addr v9, v11

    .line 20
    and-long/2addr v9, v7

    .line 21
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 26
    and-long/2addr v9, v12

    .line 27
    cmp-long v9, v9, v12

    .line 29
    if-eqz v9, :cond_14

    .line 31
    sub-int v9, v6, v4

    .line 33
    not-int v9, v9

    .line 34
    ushr-int/lit8 v9, v9, 0x1f

    .line 36
    const/16 v10, 0x8

    .line 38
    rsub-int/lit8 v9, v9, 0x8

    .line 40
    const/4 v14, 0x0

    .line 41
    :goto_1
    if-ge v14, v9, :cond_13

    .line 43
    const-wide/16 v15, 0xff

    .line 45
    and-long v17, v7, v15

    .line 47
    const-wide/16 v19, 0x80

    .line 49
    cmp-long v17, v17, v19

    .line 51
    if-gez v17, :cond_12

    .line 53
    shl-int/lit8 v17, v6, 0x3

    .line 55
    add-int v17, v17, v14

    .line 57
    aget v5, v2, v17

    .line 59
    move/from16 v17, v11

    .line 61
    iget-object v11, v0, Landroidx/compose/ui/contentcapture/b;->l:Landroidx/collection/a2;

    .line 63
    invoke-virtual {v11, v5}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 66
    move-result-object v11

    .line 67
    check-cast v11, Landroidx/compose/ui/platform/s4;

    .line 69
    invoke-virtual {v1, v5}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 72
    move-result-object v5

    .line 73
    check-cast v5, Landroidx/compose/ui/semantics/b0;

    .line 75
    const/16 v21, 0x0

    .line 77
    if-eqz v5, :cond_0

    .line 79
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 82
    move-result-object v5

    .line 83
    goto :goto_2

    .line 84
    :cond_0
    move-object/from16 v5, v21

    .line 86
    :goto_2
    if-eqz v5, :cond_11

    .line 88
    if-nez v11, :cond_8

    .line 90
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 93
    move-result-object v11

    .line 94
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 97
    move-result-object v11

    .line 98
    move-wide/from16 v22, v12

    .line 100
    iget-object v12, v11, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 102
    iget-object v11, v11, Landroidx/collection/h3;->a:[J

    .line 104
    array-length v13, v11

    .line 105
    add-int/lit8 v13, v13, -0x2

    .line 107
    if-ltz v13, :cond_6

    .line 109
    move-object/from16 v26, v11

    .line 111
    move-wide/from16 v24, v15

    .line 113
    const/4 v15, 0x0

    .line 114
    move/from16 v16, v10

    .line 116
    :goto_3
    aget-wide v10, v26, v15

    .line 118
    move-object/from16 v27, v2

    .line 120
    not-long v1, v10

    .line 121
    shl-long v1, v1, v17

    .line 123
    and-long/2addr v1, v10

    .line 124
    and-long v1, v1, v22

    .line 126
    cmp-long v1, v1, v22

    .line 128
    if-eqz v1, :cond_5

    .line 130
    sub-int v1, v15, v13

    .line 132
    not-int v1, v1

    .line 133
    ushr-int/lit8 v1, v1, 0x1f

    .line 135
    rsub-int/lit8 v1, v1, 0x8

    .line 137
    const/4 v2, 0x0

    .line 138
    :goto_4
    if-ge v2, v1, :cond_4

    .line 140
    and-long v28, v10, v24

    .line 142
    cmp-long v28, v28, v19

    .line 144
    if-gez v28, :cond_2

    .line 146
    shl-int/lit8 v28, v15, 0x3

    .line 148
    add-int v28, v28, v2

    .line 150
    aget-object v28, v12, v28

    .line 152
    move/from16 v29, v2

    .line 154
    move-object/from16 v2, v28

    .line 156
    check-cast v2, Landroidx/compose/ui/semantics/j0;

    .line 158
    sget-object v28, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 160
    move-object/from16 v30, v3

    .line 162
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 165
    move-result-object v3

    .line 166
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_3

    .line 172
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 175
    move-result-object v2

    .line 176
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 179
    move-result-object v3

    .line 180
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 183
    move-result-object v2

    .line 184
    check-cast v2, Ljava/util/List;

    .line 186
    if-eqz v2, :cond_1

    .line 188
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Landroidx/compose/ui/text/f;

    .line 194
    goto :goto_5

    .line 195
    :cond_1
    move-object/from16 v2, v21

    .line 197
    :goto_5
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->s()I

    .line 200
    move-result v3

    .line 201
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 204
    move-result-object v2

    .line 205
    invoke-direct {v0, v3, v2}, Landroidx/compose/ui/contentcapture/b;->G(ILjava/lang/String;)V

    .line 208
    goto :goto_6

    .line 209
    :cond_2
    move/from16 v29, v2

    .line 211
    move-object/from16 v30, v3

    .line 213
    :cond_3
    :goto_6
    shr-long v10, v10, v16

    .line 215
    add-int/lit8 v2, v29, 0x1

    .line 217
    move-object/from16 v3, v30

    .line 219
    goto :goto_4

    .line 220
    :cond_4
    move-object/from16 v30, v3

    .line 222
    move/from16 v2, v16

    .line 224
    if-ne v1, v2, :cond_7

    .line 226
    goto :goto_7

    .line 227
    :cond_5
    move-object/from16 v30, v3

    .line 229
    :goto_7
    if-eq v15, v13, :cond_7

    .line 231
    add-int/lit8 v15, v15, 0x1

    .line 233
    move-object/from16 v1, p1

    .line 235
    move-object/from16 v2, v27

    .line 237
    move-object/from16 v3, v30

    .line 239
    const/16 v16, 0x8

    .line 241
    goto :goto_3

    .line 242
    :cond_6
    move-object/from16 v27, v2

    .line 244
    move-object/from16 v30, v3

    .line 246
    :cond_7
    move-wide/from16 v32, v7

    .line 248
    goto/16 :goto_f

    .line 250
    :cond_8
    move-object/from16 v27, v2

    .line 252
    move-object/from16 v30, v3

    .line 254
    move-wide/from16 v22, v12

    .line 256
    move-wide/from16 v24, v15

    .line 258
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 265
    move-result-object v1

    .line 266
    iget-object v2, v1, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 268
    iget-object v1, v1, Landroidx/collection/h3;->a:[J

    .line 270
    array-length v3, v1

    .line 271
    add-int/lit8 v3, v3, -0x2

    .line 273
    if-ltz v3, :cond_7

    .line 275
    const/4 v10, 0x0

    .line 276
    :goto_8
    aget-wide v12, v1, v10

    .line 278
    move-object/from16 v26, v1

    .line 280
    move-object v15, v2

    .line 281
    not-long v1, v12

    .line 282
    shl-long v1, v1, v17

    .line 284
    and-long/2addr v1, v12

    .line 285
    and-long v1, v1, v22

    .line 287
    cmp-long v1, v1, v22

    .line 289
    if-eqz v1, :cond_f

    .line 291
    sub-int v1, v10, v3

    .line 293
    not-int v1, v1

    .line 294
    ushr-int/lit8 v1, v1, 0x1f

    .line 296
    const/16 v16, 0x8

    .line 298
    rsub-int/lit8 v1, v1, 0x8

    .line 300
    const/4 v2, 0x0

    .line 301
    :goto_9
    if-ge v2, v1, :cond_e

    .line 303
    and-long v28, v12, v24

    .line 305
    cmp-long v28, v28, v19

    .line 307
    if-gez v28, :cond_c

    .line 309
    shl-int/lit8 v28, v10, 0x3

    .line 311
    add-int v28, v28, v2

    .line 313
    aget-object v28, v15, v28

    .line 315
    move/from16 v29, v2

    .line 317
    move-object/from16 v2, v28

    .line 319
    check-cast v2, Landroidx/compose/ui/semantics/j0;

    .line 321
    sget-object v28, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 323
    move-object/from16 v31, v5

    .line 325
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 328
    move-result-object v5

    .line 329
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 332
    move-result v2

    .line 333
    if-eqz v2, :cond_d

    .line 335
    invoke-virtual {v11}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 338
    move-result-object v2

    .line 339
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 342
    move-result-object v5

    .line 343
    invoke-static {v2, v5}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 346
    move-result-object v2

    .line 347
    check-cast v2, Ljava/util/List;

    .line 349
    if-eqz v2, :cond_9

    .line 351
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 354
    move-result-object v2

    .line 355
    check-cast v2, Landroidx/compose/ui/text/f;

    .line 357
    goto :goto_a

    .line 358
    :cond_9
    move-object/from16 v2, v21

    .line 360
    :goto_a
    invoke-virtual/range {v31 .. v31}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 363
    move-result-object v5

    .line 364
    move-wide/from16 v32, v7

    .line 366
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 369
    move-result-object v7

    .line 370
    invoke-static {v5, v7}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 373
    move-result-object v5

    .line 374
    check-cast v5, Ljava/util/List;

    .line 376
    if-eqz v5, :cond_a

    .line 378
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 381
    move-result-object v5

    .line 382
    check-cast v5, Landroidx/compose/ui/text/f;

    .line 384
    goto :goto_b

    .line 385
    :cond_a
    move-object/from16 v5, v21

    .line 387
    :goto_b
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 390
    move-result v2

    .line 391
    if-nez v2, :cond_b

    .line 393
    invoke-virtual/range {v31 .. v31}, Landroidx/compose/ui/semantics/z;->s()I

    .line 396
    move-result v2

    .line 397
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 400
    move-result-object v5

    .line 401
    invoke-direct {v0, v2, v5}, Landroidx/compose/ui/contentcapture/b;->G(ILjava/lang/String;)V

    .line 404
    :cond_b
    :goto_c
    const/16 v2, 0x8

    .line 406
    goto :goto_d

    .line 407
    :cond_c
    move/from16 v29, v2

    .line 409
    move-object/from16 v31, v5

    .line 411
    :cond_d
    move-wide/from16 v32, v7

    .line 413
    goto :goto_c

    .line 414
    :goto_d
    shr-long/2addr v12, v2

    .line 415
    add-int/lit8 v5, v29, 0x1

    .line 417
    move v2, v5

    .line 418
    move-object/from16 v5, v31

    .line 420
    move-wide/from16 v7, v32

    .line 422
    goto :goto_9

    .line 423
    :cond_e
    move-object/from16 v31, v5

    .line 425
    move-wide/from16 v32, v7

    .line 427
    const/16 v2, 0x8

    .line 429
    if-ne v1, v2, :cond_10

    .line 431
    goto :goto_e

    .line 432
    :cond_f
    move-object/from16 v31, v5

    .line 434
    move-wide/from16 v32, v7

    .line 436
    :goto_e
    if-eq v10, v3, :cond_10

    .line 438
    add-int/lit8 v10, v10, 0x1

    .line 440
    move-object v2, v15

    .line 441
    move-object/from16 v1, v26

    .line 443
    move-object/from16 v5, v31

    .line 445
    move-wide/from16 v7, v32

    .line 447
    goto/16 :goto_8

    .line 449
    :cond_10
    :goto_f
    const/16 v2, 0x8

    .line 451
    goto :goto_10

    .line 452
    :cond_11
    const-string v1, "no value for specified key"

    .line 454
    invoke-static {v1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 457
    move-result-object v1

    .line 458
    throw v1

    .line 459
    :cond_12
    move-object/from16 v27, v2

    .line 461
    move-object/from16 v30, v3

    .line 463
    move-wide/from16 v32, v7

    .line 465
    move/from16 v17, v11

    .line 467
    move-wide/from16 v22, v12

    .line 469
    move v2, v10

    .line 470
    :goto_10
    shr-long v7, v32, v2

    .line 472
    add-int/lit8 v14, v14, 0x1

    .line 474
    move-object/from16 v1, p1

    .line 476
    move v10, v2

    .line 477
    move/from16 v11, v17

    .line 479
    move-wide/from16 v12, v22

    .line 481
    move-object/from16 v2, v27

    .line 483
    move-object/from16 v3, v30

    .line 485
    goto/16 :goto_1

    .line 487
    :cond_13
    move-object/from16 v27, v2

    .line 489
    move-object/from16 v30, v3

    .line 491
    move v2, v10

    .line 492
    if-ne v9, v2, :cond_15

    .line 494
    goto :goto_11

    .line 495
    :cond_14
    move-object/from16 v27, v2

    .line 497
    move-object/from16 v30, v3

    .line 499
    :goto_11
    if-eq v6, v4, :cond_15

    .line 501
    add-int/lit8 v6, v6, 0x1

    .line 503
    move-object/from16 v1, p1

    .line 505
    move-object/from16 v2, v27

    .line 507
    move-object/from16 v3, v30

    .line 509
    goto/16 :goto_0

    .line 511
    :cond_15
    return-void
.end method

.method private final h()V
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 7
    iget-object v0, v0, Landroidx/collection/q0;->a:[J

    .line 9
    array-length v2, v0

    .line 10
    add-int/lit8 v2, v2, -0x2

    .line 12
    if-ltz v2, :cond_3

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    :goto_0
    aget-wide v5, v0, v4

    .line 18
    not-long v7, v5

    .line 19
    const/4 v9, 0x7

    .line 20
    shl-long/2addr v7, v9

    .line 21
    and-long/2addr v7, v5

    .line 22
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 27
    and-long/2addr v7, v9

    .line 28
    cmp-long v7, v7, v9

    .line 30
    if-eqz v7, :cond_2

    .line 32
    sub-int v7, v4, v2

    .line 34
    not-int v7, v7

    .line 35
    ushr-int/lit8 v7, v7, 0x1f

    .line 37
    const/16 v8, 0x8

    .line 39
    rsub-int/lit8 v7, v7, 0x8

    .line 41
    move v9, v3

    .line 42
    :goto_1
    if-ge v9, v7, :cond_1

    .line 44
    const-wide/16 v10, 0xff

    .line 46
    and-long/2addr v10, v5

    .line 47
    const-wide/16 v12, 0x80

    .line 49
    cmp-long v10, v10, v12

    .line 51
    if-gez v10, :cond_0

    .line 53
    shl-int/lit8 v10, v4, 0x3

    .line 55
    add-int/2addr v10, v9

    .line 56
    aget-object v10, v1, v10

    .line 58
    check-cast v10, Landroidx/compose/ui/semantics/b0;

    .line 60
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 63
    move-result-object v10

    .line 64
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 67
    move-result-object v10

    .line 68
    sget-object v11, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 70
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/f0;->z()Landroidx/compose/ui/semantics/j0;

    .line 73
    move-result-object v11

    .line 74
    invoke-static {v10, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 77
    move-result-object v11

    .line 78
    if-eqz v11, :cond_0

    .line 80
    sget-object v11, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 82
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/r;->a()Landroidx/compose/ui/semantics/j0;

    .line 85
    move-result-object v11

    .line 86
    invoke-static {v10, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 89
    move-result-object v10

    .line 90
    check-cast v10, Landroidx/compose/ui/semantics/a;

    .line 92
    if-eqz v10, :cond_0

    .line 94
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 97
    move-result-object v10

    .line 98
    check-cast v10, Lkotlin/jvm/functions/Function0;

    .line 100
    if-eqz v10, :cond_0

    .line 102
    invoke-interface {v10}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 105
    move-result-object v10

    .line 106
    check-cast v10, Ljava/lang/Boolean;

    .line 108
    :cond_0
    shr-long/2addr v5, v8

    .line 109
    add-int/lit8 v9, v9, 0x1

    .line 111
    goto :goto_1

    .line 112
    :cond_1
    if-ne v7, v8, :cond_3

    .line 114
    :cond_2
    if-eq v4, v2, :cond_3

    .line 116
    add-int/lit8 v4, v4, 0x1

    .line 118
    goto :goto_0

    .line 119
    :cond_3
    return-void
.end method

.method private static final i(Landroidx/compose/ui/contentcapture/b;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->u()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    const-string v0, "ContentCapture:changeChecker"

    .line 10
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 13
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/node/z1;->j(Landroidx/compose/ui/node/z1;ZILjava/lang/Object;)V

    .line 21
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->F()V

    .line 24
    const-string v0, "ContentCapture:sendAppearEvents"

    .line 26
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 29
    :try_start_1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, Landroidx/compose/ui/contentcapture/b;->m:Landroidx/compose/ui/platform/s4;

    .line 41
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/contentcapture/b;->E(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V

    .line 44
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 49
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 52
    move-result-object v0

    .line 53
    invoke-direct {p0, v0}, Landroidx/compose/ui/contentcapture/b;->g(Landroidx/collection/q0;)V

    .line 56
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->O()V

    .line 59
    iput-boolean v3, p0, Landroidx/compose/ui/contentcapture/b;->n:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 61
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 64
    return-void

    .line 65
    :catchall_0
    move-exception p0

    .line 66
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 69
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 70
    :catchall_1
    move-exception p0

    .line 71
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 74
    throw p0
.end method

.method private final j(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    if-ge v1, v0, :cond_1

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v3

    .line 16
    invoke-interface {p3, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Ljava/lang/Boolean;

    .line 22
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 28
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v4

    .line 32
    invoke-interface {p2, v4, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-void
.end method

.method private final l(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function2;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/semantics/z;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/ui/semantics/z;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    .line 4
    move-result-object p1

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ljava/util/Collection;

    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_0
    if-ge v1, v0, :cond_1

    .line 16
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    move-object v4, v3

    .line 21
    check-cast v4, Landroidx/compose/ui/semantics/z;

    .line 23
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->s()I

    .line 30
    move-result v4

    .line 31
    invoke-virtual {v5, v4}, Landroidx/collection/q0;->e(I)Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    move-result-object v4

    .line 41
    invoke-interface {p2, v4, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 46
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-void
.end method

.method public static synthetic n()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic q()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final t()V
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->o()Landroidx/collection/q0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 7
    iget-object v0, v0, Landroidx/collection/q0;->a:[J

    .line 9
    array-length v2, v0

    .line 10
    add-int/lit8 v2, v2, -0x2

    .line 12
    if-ltz v2, :cond_3

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    :goto_0
    aget-wide v5, v0, v4

    .line 18
    not-long v7, v5

    .line 19
    const/4 v9, 0x7

    .line 20
    shl-long/2addr v7, v9

    .line 21
    and-long/2addr v7, v5

    .line 22
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 27
    and-long/2addr v7, v9

    .line 28
    cmp-long v7, v7, v9

    .line 30
    if-eqz v7, :cond_2

    .line 32
    sub-int v7, v4, v2

    .line 34
    not-int v7, v7

    .line 35
    ushr-int/lit8 v7, v7, 0x1f

    .line 37
    const/16 v8, 0x8

    .line 39
    rsub-int/lit8 v7, v7, 0x8

    .line 41
    move v9, v3

    .line 42
    :goto_1
    if-ge v9, v7, :cond_1

    .line 44
    const-wide/16 v10, 0xff

    .line 46
    and-long/2addr v10, v5

    .line 47
    const-wide/16 v12, 0x80

    .line 49
    cmp-long v10, v10, v12

    .line 51
    if-gez v10, :cond_0

    .line 53
    shl-int/lit8 v10, v4, 0x3

    .line 55
    add-int/2addr v10, v9

    .line 56
    aget-object v10, v1, v10

    .line 58
    check-cast v10, Landroidx/compose/ui/semantics/b0;

    .line 60
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 63
    move-result-object v10

    .line 64
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 67
    move-result-object v10

    .line 68
    sget-object v11, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 70
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/f0;->z()Landroidx/compose/ui/semantics/j0;

    .line 73
    move-result-object v11

    .line 74
    invoke-static {v10, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 77
    move-result-object v11

    .line 78
    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 80
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_0

    .line 86
    sget-object v11, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 88
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/r;->F()Landroidx/compose/ui/semantics/j0;

    .line 91
    move-result-object v11

    .line 92
    invoke-static {v10, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 95
    move-result-object v10

    .line 96
    check-cast v10, Landroidx/compose/ui/semantics/a;

    .line 98
    if-eqz v10, :cond_0

    .line 100
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 103
    move-result-object v10

    .line 104
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 106
    if-eqz v10, :cond_0

    .line 108
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 110
    invoke-interface {v10, v11}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    move-result-object v10

    .line 114
    check-cast v10, Ljava/lang/Boolean;

    .line 116
    :cond_0
    shr-long/2addr v5, v8

    .line 117
    add-int/lit8 v9, v9, 0x1

    .line 119
    goto :goto_1

    .line 120
    :cond_1
    if-ne v7, v8, :cond_3

    .line 122
    :cond_2
    if-eq v4, v2, :cond_3

    .line 124
    add-int/lit8 v4, v4, 0x1

    .line 126
    goto :goto_0

    .line 127
    :cond_3
    return-void
.end method

.method private final v()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    const/16 v2, 0x1d

    .line 10
    if-ge v1, v2, :cond_1

    .line 12
    goto :goto_2

    .line 13
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/contentcapture/b;->d:Ljava/util/List;

    .line 15
    check-cast v1, Ljava/util/Collection;

    .line 17
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_6

    .line 23
    iget-object v1, p0, Landroidx/compose/ui/contentcapture/b;->d:Ljava/util/List;

    .line 25
    move-object v2, v1

    .line 26
    check-cast v2, Ljava/util/Collection;

    .line 28
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 31
    move-result v2

    .line 32
    const/4 v3, 0x0

    .line 33
    :goto_0
    if-ge v3, v2, :cond_5

    .line 35
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Landroidx/compose/ui/contentcapture/l;

    .line 41
    invoke-virtual {v4}, Landroidx/compose/ui/contentcapture/l;->j()Landroidx/compose/ui/contentcapture/m;

    .line 44
    move-result-object v5

    .line 45
    sget-object v6, Landroidx/compose/ui/contentcapture/b$d;->a:[I

    .line 47
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 50
    move-result v5

    .line 51
    aget v5, v6, v5

    .line 53
    const/4 v6, 0x1

    .line 54
    if-eq v5, v6, :cond_3

    .line 56
    const/4 v6, 0x2

    .line 57
    if-ne v5, v6, :cond_2

    .line 59
    invoke-virtual {v4}, Landroidx/compose/ui/contentcapture/l;->g()I

    .line 62
    move-result v4

    .line 63
    int-to-long v4, v4

    .line 64
    invoke-interface {v0, v4, v5}, Landroidx/compose/ui/contentcapture/o;->a(J)Landroid/view/autofill/AutofillId;

    .line 67
    move-result-object v4

    .line 68
    if-eqz v4, :cond_4

    .line 70
    invoke-interface {v0, v4}, Landroidx/compose/ui/contentcapture/o;->e(Landroid/view/autofill/AutofillId;)V

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 76
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 79
    throw v0

    .line 80
    :cond_3
    invoke-virtual {v4}, Landroidx/compose/ui/contentcapture/l;->h()Landroidx/compose/ui/platform/coreshims/e;

    .line 83
    move-result-object v4

    .line 84
    if-eqz v4, :cond_4

    .line 86
    invoke-virtual {v4}, Landroidx/compose/ui/platform/coreshims/e;->h()Landroid/view/ViewStructure;

    .line 89
    move-result-object v4

    .line 90
    invoke-interface {v0, v4}, Landroidx/compose/ui/contentcapture/o;->f(Landroid/view/ViewStructure;)V

    .line 93
    :cond_4
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_5
    invoke-interface {v0}, Landroidx/compose/ui/contentcapture/o;->flush()V

    .line 99
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->d:Ljava/util/List;

    .line 101
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 104
    :cond_6
    :goto_2
    return-void
.end method

.method private final w()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->h:Lkotlinx/coroutines/channels/p;

    .line 3
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    invoke-interface {v0, v1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/contentcapture/b;->g:Z

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->u()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->w()V

    .line 13
    :cond_0
    return-void
.end method

.method public final B()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/contentcapture/b;->g:Z

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->p()Landroid/os/Handler;

    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->u()Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    iget-boolean v2, p0, Landroidx/compose/ui/contentcapture/b;->n:Z

    .line 16
    if-nez v2, :cond_0

    .line 18
    if-eqz v1, :cond_0

    .line 20
    iput-boolean v0, p0, Landroidx/compose/ui/contentcapture/b;->n:Z

    .line 22
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->o:Ljava/lang/Runnable;

    .line 24
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    :cond_0
    return-void
.end method

.method public final C()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/b$b;->SHOW_TRANSLATED:Landroidx/compose/ui/contentcapture/b$b;

    .line 3
    iput-object v0, p0, Landroidx/compose/ui/contentcapture/b;->f:Landroidx/compose/ui/contentcapture/b$b;

    .line 5
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->K()V

    .line 8
    return-void
.end method

.method public final D(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/contentcapture/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/LongSparseArray;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/contentcapture/b;",
            "Landroid/util/LongSparseArray<",
            "Landroid/view/translation/ViewTranslationResponse;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/b$c;->a:Landroidx/compose/ui/contentcapture/b$c;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/contentcapture/b$c;->d(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V

    .line 6
    return-void
.end method

.method public final H(Landroidx/compose/ui/contentcapture/o;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/contentcapture/o;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 3
    return-void
.end method

.method public final I(Landroidx/collection/q0;)V
    .locals 0
    .param p1    # Landroidx/collection/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->j:Landroidx/collection/q0;

    .line 3
    return-void
.end method

.method public final J(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/contentcapture/o;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    instance-of v0, p1, Landroidx/compose/ui/contentcapture/b$e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/ui/contentcapture/b$e;

    .line 8
    iget v1, v0, Landroidx/compose/ui/contentcapture/b$e;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/ui/contentcapture/b$e;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/ui/contentcapture/b$e;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/contentcapture/b$e;-><init>(Landroidx/compose/ui/contentcapture/b;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/ui/contentcapture/b$e;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/ui/contentcapture/b$e;->d:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_4

    .line 35
    if-eq v2, v4, :cond_3

    .line 37
    if-ne v2, v3, :cond_2

    .line 39
    iget-object v2, v0, Landroidx/compose/ui/contentcapture/b$e;->a:Ljava/lang/Object;

    .line 41
    check-cast v2, Lkotlinx/coroutines/channels/r;

    .line 43
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    :cond_1
    move-object p1, v2

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_3
    iget-object v2, v0, Landroidx/compose/ui/contentcapture/b$e;->a:Ljava/lang/Object;

    .line 58
    check-cast v2, Lkotlinx/coroutines/channels/r;

    .line 60
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    iget-object p1, p0, Landroidx/compose/ui/contentcapture/b;->h:Lkotlinx/coroutines/channels/p;

    .line 69
    invoke-interface {p1}, Lkotlinx/coroutines/channels/l0;->iterator()Lkotlinx/coroutines/channels/r;

    .line 72
    move-result-object p1

    .line 73
    :goto_1
    iput-object p1, v0, Landroidx/compose/ui/contentcapture/b$e;->a:Ljava/lang/Object;

    .line 75
    iput v4, v0, Landroidx/compose/ui/contentcapture/b$e;->d:I

    .line 77
    invoke-interface {p1, v0}, Lkotlinx/coroutines/channels/r;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    move-result-object v2

    .line 81
    if-ne v2, v1, :cond_5

    .line 83
    goto :goto_3

    .line 84
    :cond_5
    move-object v7, v2

    .line 85
    move-object v2, p1

    .line 86
    move-object p1, v7

    .line 87
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 89
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_8

    .line 95
    invoke-interface {v2}, Lkotlinx/coroutines/channels/r;->next()Ljava/lang/Object;

    .line 98
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->u()Z

    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_6

    .line 104
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->v()V

    .line 107
    :cond_6
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->p()Landroid/os/Handler;

    .line 110
    move-result-object p1

    .line 111
    iget-boolean v5, p0, Landroidx/compose/ui/contentcapture/b;->n:Z

    .line 113
    if-nez v5, :cond_7

    .line 115
    if-eqz p1, :cond_7

    .line 117
    iput-boolean v4, p0, Landroidx/compose/ui/contentcapture/b;->n:Z

    .line 119
    iget-object v5, p0, Landroidx/compose/ui/contentcapture/b;->o:Ljava/lang/Runnable;

    .line 121
    invoke-virtual {p1, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 124
    :cond_7
    iget-wide v5, p0, Landroidx/compose/ui/contentcapture/b;->e:J

    .line 126
    iput-object v2, v0, Landroidx/compose/ui/contentcapture/b$e;->a:Ljava/lang/Object;

    .line 128
    iput v3, v0, Landroidx/compose/ui/contentcapture/b$e;->d:I

    .line 130
    invoke-static {v5, v6, v0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 133
    move-result-object p1

    .line 134
    if-ne p1, v1, :cond_1

    .line 136
    :goto_3
    return-object v1

    .line 137
    :cond_8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    return-object p1
.end method

.method public final m()Landroidx/compose/ui/contentcapture/o;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/collection/q0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/contentcapture/b;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/contentcapture/b;->g:Z

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 13
    move-result-object v0

    .line 14
    const/4 v1, -0x1

    .line 15
    sget-object v2, Landroidx/compose/ui/contentcapture/b$f;->b:Landroidx/compose/ui/contentcapture/b$f;

    .line 17
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/semantics/e0;->g(Landroidx/compose/ui/semantics/d0;ILkotlin/jvm/functions/Function1;)Landroidx/collection/q0;

    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Landroidx/compose/ui/contentcapture/b;->j:Landroidx/collection/q0;

    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    move-result-wide v0

    .line 27
    iput-wide v0, p0, Landroidx/compose/ui/contentcapture/b;->k:J

    .line 29
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->j:Landroidx/collection/q0;

    .line 31
    return-object v0
.end method

.method public onStart(Landroidx/lifecycle/o0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/contentcapture/b;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/ui/contentcapture/o;

    .line 9
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 11
    iget-object p1, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 20
    move-result-object p1

    .line 21
    const/4 v0, -0x1

    .line 22
    invoke-direct {p0, v0, p1}, Landroidx/compose/ui/contentcapture/b;->M(ILandroidx/compose/ui/semantics/z;)V

    .line 25
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->v()V

    .line 28
    return-void
.end method

.method public onStop(Landroidx/lifecycle/o0;)V
    .locals 0
    .param p1    # Landroidx/lifecycle/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, Landroidx/compose/ui/contentcapture/b;->N(Landroidx/compose/ui/semantics/z;)V

    .line 14
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->v()V

    .line 17
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 20
    return-void
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/contentcapture/b;->p()Landroid/os/Handler;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->o:Ljava/lang/Runnable;

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 16
    return-void
.end method

.method public final p()Landroid/os/Handler;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/f;->j:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->i:Landroid/os/Handler;

    .line 14
    return-object v0
.end method

.method public final r()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/contentcapture/o;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final s()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    return-object v0
.end method

.method public final u()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/n;->a:Landroidx/compose/ui/contentcapture/n$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/contentcapture/n$a;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b;->c:Landroidx/compose/ui/contentcapture/o;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public final x()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/b$b;->SHOW_ORIGINAL:Landroidx/compose/ui/contentcapture/b$b;

    .line 3
    iput-object v0, p0, Landroidx/compose/ui/contentcapture/b;->f:Landroidx/compose/ui/contentcapture/b$b;

    .line 5
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->h()V

    .line 8
    return-void
.end method

.method public final y([J[ILjava/util/function/Consumer;)V
    .locals 1
    .param p1    # [J
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/function/Consumer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([J[I",
            "Ljava/util/function/Consumer<",
            "Landroid/view/translation/ViewTranslationRequest;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/b$c;->a:Landroidx/compose/ui/contentcapture/b$c;

    .line 3
    invoke-virtual {v0, p0, p1, p2, p3}, Landroidx/compose/ui/contentcapture/b$c;->c(Landroidx/compose/ui/contentcapture/b;[J[ILjava/util/function/Consumer;)V

    .line 6
    return-void
.end method

.method public final z()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/contentcapture/b$b;->SHOW_ORIGINAL:Landroidx/compose/ui/contentcapture/b$b;

    .line 3
    iput-object v0, p0, Landroidx/compose/ui/contentcapture/b;->f:Landroidx/compose/ui/contentcapture/b$b;

    .line 5
    invoke-direct {p0}, Landroidx/compose/ui/contentcapture/b;->t()V

    .line 8
    return-void
.end method
