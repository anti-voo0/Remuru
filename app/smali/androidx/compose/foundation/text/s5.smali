.class public final Landroidx/compose/foundation/text/s5;
.super Ljava/lang/Object;
.source "CoreTextField.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1197:1\n118#2:1198\n85#3:1199\n117#3,2:1200\n85#3:1202\n117#3,2:1203\n85#3:1206\n117#3,2:1207\n85#3:1209\n117#3,2:1210\n85#3:1212\n117#3,2:1213\n85#3:1215\n117#3,2:1216\n85#3:1218\n117#3,2:1219\n85#3:1221\n117#3,2:1222\n85#3:1224\n117#3,2:1225\n85#3:1227\n117#3,2:1228\n85#3:1230\n117#3,2:1231\n85#3:1233\n117#3,2:1234\n1#4:1205\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n*L\n740#1:1198\n737#1:1199\n737#1:1200,2\n740#1:1202\n740#1:1203,2\n799#1:1206\n799#1:1207,2\n809#1:1209\n809#1:1210,2\n815#1:1212\n815#1:1213,2\n821#1:1215\n821#1:1216,2\n827#1:1218\n827#1:1219,2\n839#1:1221\n839#1:1222,2\n845#1:1224\n845#1:1225,2\n846#1:1227\n846#1:1228,2\n885#1:1230\n885#1:1231,2\n886#1:1233\n886#1:1234,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJi\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100R\u0017\u00106\u001a\u0002018\u0006\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00084\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00088\u00109\u001a\u0004\u0008:\u0010;\"\u0004\u0008<\u0010=R+\u0010E\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010\u000c\"\u0004\u0008C\u0010DR+\u0010L\u001a\u00020F2\u0006\u0010?\u001a\u00020F8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008G\u0010A\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010NR\u001c\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0P8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010AR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008:\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR+\u0010^\u001a\u00020Y2\u0006\u0010?\u001a\u00020Y8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008Z\u0010A\u001a\u0004\u0008G\u0010[\"\u0004\u0008\\\u0010]R+\u0010a\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008/\u0010A\u001a\u0004\u0008_\u0010\u000c\"\u0004\u0008`\u0010DR+\u0010e\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008b\u0010A\u001a\u0004\u0008c\u0010\u000c\"\u0004\u0008d\u0010DR+\u0010i\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008f\u0010A\u001a\u0004\u0008g\u0010\u000c\"\u0004\u0008h\u0010DR+\u0010l\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008H\u0010A\u001a\u0004\u0008j\u0010\u000c\"\u0004\u0008k\u0010DR$\u0010p\u001a\u00020\n2\u0006\u0010m\u001a\u00020\n8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008n\u0010\'\u001a\u0004\u0008o\u0010\u000cR+\u0010t\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008q\u0010A\u001a\u0004\u0008r\u0010\u000c\"\u0004\u0008s\u0010DR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008v\u0010wR+\u0010z\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00084\u0010A\u001a\u0004\u00088\u0010\u000c\"\u0004\u0008y\u0010DR+\u0010|\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008+\u0010A\u001a\u0004\u0008Z\u0010\u000c\"\u0004\u0008{\u0010DR\"\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008}\u0010~R%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0006\u00a2\u0006\u000e\n\u0005\u0008\u0080\u0001\u0010~\u001a\u0005\u0008v\u0010\u0081\u0001R&\u0010\u0083\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020\u00190\u00178\u0006\u00a2\u0006\r\n\u0004\u0008j\u0010~\u001a\u0005\u0008n\u0010\u0081\u0001R&\u0010\u0084\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020\n0\u00178\u0006\u00a2\u0006\r\n\u0004\u0008_\u0010~\u001a\u0005\u0008q\u0010\u0081\u0001R\u001b\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008g\u0010\u0086\u0001\u001a\u0005\u0008R\u0010\u0087\u0001R%\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\u0008c\u0010y\u001a\u0005\u0008}\u0010\u0089\u0001\"\u0006\u0008\u008a\u0001\u0010\u008b\u0001R2\u0010\u008e\u0001\u001a\u00030\u008c\u00012\u0007\u0010?\u001a\u00030\u008c\u00018F@FX\u0086\u008e\u0002\u00a2\u0006\u0016\n\u0004\u0008%\u0010A\u001a\u0006\u0008\u0080\u0001\u0010\u0089\u0001\"\u0006\u0008\u008d\u0001\u0010\u008b\u0001R1\u0010\u0090\u0001\u001a\u00030\u008c\u00012\u0007\u0010?\u001a\u00030\u008c\u00018F@FX\u0086\u008e\u0002\u00a2\u0006\u0015\n\u0004\u0008U\u0010A\u001a\u0005\u0008@\u0010\u0089\u0001\"\u0006\u0008\u008f\u0001\u0010\u008b\u0001R,\u0010\u0094\u0001\u001a\u0004\u0018\u00010M2\u0008\u0010m\u001a\u0004\u0018\u00010M8F@FX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008b\u0010\u0091\u0001\"\u0006\u0008\u0092\u0001\u0010\u0093\u0001R,\u0010\u0098\u0001\u001a\u0004\u0018\u00010Q2\u0008\u0010m\u001a\u0004\u0018\u00010Q8F@FX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008f\u0010\u0095\u0001\"\u0006\u0008\u0096\u0001\u0010\u0097\u0001\u00a8\u0006\u0099\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/text/s5;",
        "",
        "Landroidx/compose/foundation/text/p6;",
        "textDelegate",
        "Landroidx/compose/runtime/k6;",
        "recomposeScope",
        "Landroidx/compose/ui/platform/v4;",
        "keyboardController",
        "<init>",
        "(Landroidx/compose/foundation/text/p6;Landroidx/compose/runtime/k6;Landroidx/compose/ui/platform/v4;)V",
        "",
        "C",
        "()Z",
        "Landroidx/compose/ui/text/f;",
        "untransformedText",
        "visualText",
        "Landroidx/compose/ui/text/v4;",
        "textStyle",
        "softWrap",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/text/input/y0;",
        "",
        "onValueChange",
        "Landroidx/compose/foundation/text/k5;",
        "keyboardActions",
        "Landroidx/compose/ui/focus/s;",
        "focusManager",
        "Landroidx/compose/ui/graphics/h2;",
        "selectionBackgroundColor",
        "b0",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;ZLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/k5;Landroidx/compose/ui/focus/s;J)V",
        "a",
        "Landroidx/compose/foundation/text/p6;",
        "A",
        "()Landroidx/compose/foundation/text/p6;",
        "Z",
        "(Landroidx/compose/foundation/text/p6;)V",
        "b",
        "Landroidx/compose/runtime/k6;",
        "t",
        "()Landroidx/compose/runtime/k6;",
        "c",
        "Landroidx/compose/ui/platform/v4;",
        "l",
        "()Landroidx/compose/ui/platform/v4;",
        "Landroidx/compose/ui/text/input/m;",
        "d",
        "Landroidx/compose/ui/text/input/m;",
        "s",
        "()Landroidx/compose/ui/text/input/m;",
        "processor",
        "Landroidx/compose/ui/text/input/g1;",
        "e",
        "Landroidx/compose/ui/text/input/g1;",
        "j",
        "()Landroidx/compose/ui/text/input/g1;",
        "O",
        "(Landroidx/compose/ui/text/input/g1;)V",
        "inputSession",
        "<set-?>",
        "f",
        "Landroidx/compose/runtime/e5;",
        "h",
        "M",
        "(Z)V",
        "hasFocus",
        "Landroidx/compose/ui/unit/i;",
        "g",
        "o",
        "()F",
        "S",
        "(F)V",
        "minHeightForSingleLineField",
        "Landroidx/compose/ui/layout/j0;",
        "Landroidx/compose/ui/layout/j0;",
        "_layoutCoordinates",
        "Landroidx/compose/runtime/e5;",
        "Landroidx/compose/foundation/text/r8;",
        "i",
        "layoutResultState",
        "Landroidx/compose/ui/text/f;",
        "B",
        "()Landroidx/compose/ui/text/f;",
        "a0",
        "(Landroidx/compose/ui/text/f;)V",
        "Landroidx/compose/foundation/text/n4;",
        "k",
        "()Landroidx/compose/foundation/text/n4;",
        "L",
        "(Landroidx/compose/foundation/text/n4;)V",
        "handleState",
        "x",
        "W",
        "showFloatingToolbar",
        "m",
        "z",
        "Y",
        "showSelectionHandleStart",
        "n",
        "y",
        "X",
        "showSelectionHandleEnd",
        "w",
        "V",
        "showCursorHandle",
        "value",
        "p",
        "E",
        "isLayoutResultStale",
        "q",
        "D",
        "N",
        "isInTouchMode",
        "Landroidx/compose/foundation/text/i5;",
        "r",
        "Landroidx/compose/foundation/text/i5;",
        "keyboardActionRunner",
        "J",
        "autofillHighlightOn",
        "P",
        "justAutofilled",
        "u",
        "Lkotlin/jvm/functions/Function1;",
        "onValueChangeOriginal",
        "v",
        "()Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/ui/text/input/t;",
        "onImeActionPerformed",
        "onImeActionPerformedWithResult",
        "Landroidx/compose/ui/graphics/a4;",
        "Landroidx/compose/ui/graphics/a4;",
        "()Landroidx/compose/ui/graphics/a4;",
        "highlightPaint",
        "()J",
        "T",
        "(J)V",
        "Landroidx/compose/ui/text/t4;",
        "U",
        "selectionPreviewHighlightRange",
        "K",
        "deletionPreviewHighlightRange",
        "()Landroidx/compose/ui/layout/j0;",
        "Q",
        "(Landroidx/compose/ui/layout/j0;)V",
        "layoutCoordinates",
        "()Landroidx/compose/foundation/text/r8;",
        "R",
        "(Landroidx/compose/foundation/text/r8;)V",
        "layoutResult",
        "foundation"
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
        "SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1197:1\n118#2:1198\n85#3:1199\n117#3,2:1200\n85#3:1202\n117#3,2:1203\n85#3:1206\n117#3,2:1207\n85#3:1209\n117#3,2:1210\n85#3:1212\n117#3,2:1213\n85#3:1215\n117#3,2:1216\n85#3:1218\n117#3,2:1219\n85#3:1221\n117#3,2:1222\n85#3:1224\n117#3,2:1225\n85#3:1227\n117#3,2:1228\n85#3:1230\n117#3,2:1231\n85#3:1233\n117#3,2:1234\n1#4:1205\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n*L\n740#1:1198\n737#1:1199\n737#1:1200,2\n740#1:1202\n740#1:1203,2\n799#1:1206\n799#1:1207,2\n809#1:1209\n809#1:1210,2\n815#1:1212\n815#1:1213,2\n821#1:1215\n821#1:1216,2\n827#1:1218\n827#1:1219,2\n839#1:1221\n839#1:1222,2\n845#1:1224\n845#1:1225,2\n846#1:1227\n846#1:1228,2\n885#1:1230\n885#1:1231,2\n886#1:1233\n886#1:1234,2\n*E\n"
    }
.end annotation


# static fields
.field public static final C:I = 0x8


# instance fields
.field private final A:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final B:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private a:Landroidx/compose/foundation/text/p6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/k6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/platform/v4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/text/input/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/text/input/g1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/text/r8;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/text/f;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:Z

.field private final q:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/foundation/text/i5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/input/y0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/y0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/t;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private z:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/p6;Landroidx/compose/runtime/k6;Landroidx/compose/ui/platform/v4;)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/text/p6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/k6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/platform/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->a:Landroidx/compose/foundation/text/p6;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/s5;->b:Landroidx/compose/runtime/k6;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/s5;->c:Landroidx/compose/ui/platform/v4;

    .line 10
    new-instance p1, Landroidx/compose/ui/text/input/m;

    .line 12
    invoke-direct {p1}, Landroidx/compose/ui/text/input/m;-><init>()V

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->d:Landroidx/compose/ui/text/input/m;

    .line 17
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 19
    const/4 p2, 0x0

    .line 20
    const/4 v0, 0x2

    .line 21
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->f:Landroidx/compose/runtime/e5;

    .line 27
    const/4 v1, 0x0

    .line 28
    int-to-float v1, v1

    .line 29
    invoke-static {v1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->g:Landroidx/compose/runtime/e5;

    .line 39
    invoke-static {p2, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->i:Landroidx/compose/runtime/e5;

    .line 45
    sget-object v1, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 47
    invoke-static {v1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 50
    move-result-object v1

    .line 51
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->k:Landroidx/compose/runtime/e5;

    .line 53
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 56
    move-result-object v1

    .line 57
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->l:Landroidx/compose/runtime/e5;

    .line 59
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 62
    move-result-object v1

    .line 63
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->m:Landroidx/compose/runtime/e5;

    .line 65
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 68
    move-result-object v1

    .line 69
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->n:Landroidx/compose/runtime/e5;

    .line 71
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 74
    move-result-object v1

    .line 75
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->o:Landroidx/compose/runtime/e5;

    .line 77
    const/4 v1, 0x1

    .line 78
    iput-boolean v1, p0, Landroidx/compose/foundation/text/s5;->p:Z

    .line 80
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 82
    invoke-static {v1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 85
    move-result-object v1

    .line 86
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->q:Landroidx/compose/runtime/e5;

    .line 88
    new-instance v1, Landroidx/compose/foundation/text/i5;

    .line 90
    invoke-direct {v1, p3}, Landroidx/compose/foundation/text/i5;-><init>(Landroidx/compose/ui/platform/v4;)V

    .line 93
    iput-object v1, p0, Landroidx/compose/foundation/text/s5;->r:Landroidx/compose/foundation/text/i5;

    .line 95
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 98
    move-result-object p3

    .line 99
    iput-object p3, p0, Landroidx/compose/foundation/text/s5;->s:Landroidx/compose/runtime/e5;

    .line 101
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 104
    move-result-object p1

    .line 105
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->t:Landroidx/compose/runtime/e5;

    .line 107
    new-instance p1, Landroidx/compose/foundation/text/o5;

    .line 109
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 112
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->u:Lkotlin/jvm/functions/Function1;

    .line 114
    new-instance p1, Landroidx/compose/foundation/text/p5;

    .line 116
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/p5;-><init>(Landroidx/compose/foundation/text/s5;)V

    .line 119
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->v:Lkotlin/jvm/functions/Function1;

    .line 121
    new-instance p1, Landroidx/compose/foundation/text/q5;

    .line 123
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/q5;-><init>(Landroidx/compose/foundation/text/s5;)V

    .line 126
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->w:Lkotlin/jvm/functions/Function1;

    .line 128
    new-instance p1, Landroidx/compose/foundation/text/r5;

    .line 130
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/r5;-><init>(Landroidx/compose/foundation/text/s5;)V

    .line 133
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->x:Lkotlin/jvm/functions/Function1;

    .line 135
    new-instance p1, Landroidx/compose/ui/graphics/t0;

    .line 137
    invoke-direct {p1}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 140
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->y:Landroidx/compose/ui/graphics/a4;

    .line 142
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 144
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 150
    move-result-wide v1

    .line 151
    iput-wide v1, p0, Landroidx/compose/foundation/text/s5;->z:J

    .line 153
    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 155
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 161
    move-result-wide v1

    .line 162
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 165
    move-result-object p3

    .line 166
    invoke-static {p3, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 169
    move-result-object p3

    .line 170
    iput-object p3, p0, Landroidx/compose/foundation/text/s5;->A:Landroidx/compose/runtime/e5;

    .line 172
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 178
    move-result-wide v1

    .line 179
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 182
    move-result-object p1

    .line 183
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 186
    move-result-object p1

    .line 187
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->B:Landroidx/compose/runtime/e5;

    .line 189
    return-void
.end method

.method private static final F(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/s5;->r:Landroidx/compose/foundation/text/i5;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/t;->p()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/i5;->e(I)Z

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final G(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/t;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/s5;->r:Landroidx/compose/foundation/text/i5;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/t;->p()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/i5;->e(I)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final H(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/s5;->j:Landroidx/compose/ui/text/f;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 21
    sget-object v0, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 23
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/s5;->L(Landroidx/compose/foundation/text/n4;)V

    .line 26
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->k()Z

    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/s5;->P(Z)V

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {p0, v1}, Landroidx/compose/foundation/text/s5;->J(Z)V

    .line 40
    :cond_2
    :goto_1
    sget-object v0, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {p0, v1, v2}, Landroidx/compose/foundation/text/s5;->U(J)V

    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 58
    move-result-wide v0

    .line 59
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/s5;->K(J)V

    .line 62
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->u:Lkotlin/jvm/functions/Function1;

    .line 64
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    iget-object p0, p0, Landroidx/compose/foundation/text/s5;->b:Landroidx/compose/runtime/k6;

    .line 69
    invoke-interface {p0}, Landroidx/compose/runtime/k6;->invalidate()V

    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    return-object p0
.end method

.method private static final I(Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/s5;->H(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/t;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/s5;->G(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/t;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/s5;->F(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/text/input/t;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method


# virtual methods
.method public final A()Landroidx/compose/foundation/text/p6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->a:Landroidx/compose/foundation/text/p6;

    .line 3
    return-object v0
.end method

.method public final B()Landroidx/compose/ui/text/f;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->j:Landroidx/compose/ui/text/f;

    .line 3
    return-object v0
.end method

.method public final C()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->v()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->f()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method public final D()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->q:Landroidx/compose/runtime/e5;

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

.method public final E()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/s5;->p:Z

    .line 3
    return v0
.end method

.method public final J(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final K(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->B:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final L(Landroidx/compose/foundation/text/n4;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/n4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->k:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final M(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final N(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->q:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final O(Landroidx/compose/ui/text/input/g1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/g1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->e:Landroidx/compose/ui/text/input/g1;

    .line 3
    return-void
.end method

.method public final P(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->t:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final Q(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->h:Landroidx/compose/ui/layout/j0;

    .line 3
    return-void
.end method

.method public final R(Landroidx/compose/foundation/text/r8;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/r8;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Landroidx/compose/foundation/text/s5;->p:Z

    .line 9
    return-void
.end method

.method public final S(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final T(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/foundation/text/s5;->z:J

    .line 3
    return-void
.end method

.method public final U(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->A:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final V(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final W(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->l:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final X(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final Y(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final Z(Landroidx/compose/foundation/text/p6;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/p6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->a:Landroidx/compose/foundation/text/p6;

    .line 3
    return-void
.end method

.method public final a0(Landroidx/compose/ui/text/f;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->j:Landroidx/compose/ui/text/f;

    .line 3
    return-void
.end method

.method public final b0(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;ZLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/k5;Landroidx/compose/ui/focus/s;J)V
    .locals 12
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/k5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/focus/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "Z",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/input/y0;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/k5;",
            "Landroidx/compose/ui/focus/s;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p7

    .line 3
    iput-object v0, p0, Landroidx/compose/foundation/text/s5;->u:Lkotlin/jvm/functions/Function1;

    .line 5
    move-wide/from16 v0, p10

    .line 7
    iput-wide v0, p0, Landroidx/compose/foundation/text/s5;->z:J

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->r:Landroidx/compose/foundation/text/i5;

    .line 11
    move-object/from16 v1, p8

    .line 13
    iput-object v1, v0, Landroidx/compose/foundation/text/i5;->b:Landroidx/compose/foundation/text/k5;

    .line 15
    move-object/from16 v1, p9

    .line 17
    iput-object v1, v0, Landroidx/compose/foundation/text/i5;->c:Landroidx/compose/ui/focus/s;

    .line 19
    iput-object p1, p0, Landroidx/compose/foundation/text/s5;->j:Landroidx/compose/ui/text/f;

    .line 21
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->a:Landroidx/compose/foundation/text/p6;

    .line 23
    sget-object v9, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 25
    const/16 v10, 0x1c0

    .line 27
    const/4 v11, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    move-object v1, p2

    .line 32
    move-object v2, p3

    .line 33
    move/from16 v5, p4

    .line 35
    move-object/from16 v3, p5

    .line 37
    move-object/from16 v4, p6

    .line 39
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/text/q6;->c(Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZIIILjava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/p6;

    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Landroidx/compose/foundation/text/s5;->a:Landroidx/compose/foundation/text/p6;

    .line 45
    if-eq v1, v0, :cond_0

    .line 47
    const/4 v1, 0x1

    .line 48
    iput-boolean v1, p0, Landroidx/compose/foundation/text/s5;->p:Z

    .line 50
    :cond_0
    iput-object v0, p0, Landroidx/compose/foundation/text/s5;->a:Landroidx/compose/foundation/text/p6;

    .line 52
    return-void
.end method

.method public final e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->s:Landroidx/compose/runtime/e5;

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

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->B:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/t4;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final g()Landroidx/compose/foundation/text/n4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->k:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/n4;

    .line 9
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->f:Landroidx/compose/runtime/e5;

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

.method public final i()Landroidx/compose/ui/graphics/a4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->y:Landroidx/compose/ui/graphics/a4;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/ui/text/input/g1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->e:Landroidx/compose/ui/text/input/g1;

    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->t:Landroidx/compose/runtime/e5;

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

.method public final l()Landroidx/compose/ui/platform/v4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->c:Landroidx/compose/ui/platform/v4;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/ui/layout/j0;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->h:Landroidx/compose/ui/layout/j0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_0

    .line 12
    return-object v0

    .line 13
    :cond_0
    return-object v1
.end method

.method public final n()Landroidx/compose/foundation/text/r8;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/r8;

    .line 9
    return-object v0
.end method

.method public final o()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final p()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->w:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final q()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/t;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->x:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final r()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/y0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->v:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final s()Landroidx/compose/ui/text/input/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->d:Landroidx/compose/ui/text/input/m;

    .line 3
    return-object v0
.end method

.method public final t()Landroidx/compose/runtime/k6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->b:Landroidx/compose/runtime/k6;

    .line 3
    return-object v0
.end method

.method public final u()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/s5;->z:J

    .line 3
    return-wide v0
.end method

.method public final v()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->A:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/t4;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final w()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->o:Landroidx/compose/runtime/e5;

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

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->l:Landroidx/compose/runtime/e5;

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

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->n:Landroidx/compose/runtime/e5;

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

.method public final z()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s5;->m:Landroidx/compose/runtime/e5;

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
