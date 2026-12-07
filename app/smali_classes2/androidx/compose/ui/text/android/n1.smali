.class public final Landroidx/compose/ui/text/android/n1;
.super Ljava/lang/Object;
.source "TextLayout.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 4 TextAndroidCanvas.android.kt\nandroidx/compose/ui/text/android/TextAndroidCanvas\n*L\n1#1,1158:1\n1#2:1159\n118#3,4:1160\n118#3,4:1164\n118#3,4:1168\n118#3,4:1172\n118#3,4:1176\n118#3,4:1180\n55#4,7:1184\n*S KotlinDebug\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n*L\n630#1:1160,4\n697#1:1164,4\n698#1:1168,4\n701#1:1172,4\n704#1:1176,4\n711#1:1180,4\n819#1:1184,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0014\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0001\u0018\u00002\u00020\u0001B\u00c5\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u0004\u0012\u0008\u0008\u0003\u0010\u000e\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008#\u0010!J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008$\u0010!J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008%\u0010!J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008&\u0010!J\u0015\u0010\'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\'\u0010!J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008(\u0010!J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008)\u0010!J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008*\u0010!J\u0015\u0010+\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008+\u0010!J\u0015\u0010,\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010.\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008.\u0010-J\u0015\u0010/\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008/\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u00080\u00101J\u0015\u00102\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u00082\u0010-J\u0015\u00103\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u00083\u0010-J\u0015\u00105\u001a\u00020\u00082\u0006\u00104\u001a\u00020\u0008\u00a2\u0006\u0004\u00085\u0010-J\u001d\u00107\u001a\u00020\u00082\u0006\u0010\u001f\u001a\u00020\u00082\u0006\u00106\u001a\u00020\u0004\u00a2\u0006\u0004\u00087\u00108J\u001f\u0010;\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00082\u0008\u0008\u0002\u0010:\u001a\u00020\u000f\u00a2\u0006\u0004\u0008;\u0010<J\u001f\u0010=\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00082\u0008\u0008\u0002\u0010:\u001a\u00020\u000f\u00a2\u0006\u0004\u0008=\u0010<J\u0015\u0010>\u001a\u00020\u00082\u0006\u00109\u001a\u00020\u0008\u00a2\u0006\u0004\u0008>\u0010-J\u0015\u0010?\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u0008\u00a2\u0006\u0004\u0008?\u00101J\u0015\u0010@\u001a\u00020\u00082\u0006\u0010\u001f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008@\u0010-J%\u0010F\u001a\u00020E2\u0006\u0010A\u001a\u00020\u00082\u0006\u0010B\u001a\u00020\u00082\u0006\u0010D\u001a\u00020C\u00a2\u0006\u0004\u0008F\u0010GJ9\u0010M\u001a\u0004\u0018\u00010\u00182\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020\u00082\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u000f0K\u00a2\u0006\u0004\u0008M\u0010NJ\u001f\u0010Q\u001a\u00020E2\u0006\u0010\"\u001a\u00020\u00082\u0006\u0010P\u001a\u00020OH\u0000\u00a2\u0006\u0004\u0008Q\u0010RJ-\u0010V\u001a\u00020E2\u0006\u0010S\u001a\u00020\u00082\u0006\u0010T\u001a\u00020\u00082\u0006\u0010P\u001a\u00020O2\u0006\u0010U\u001a\u00020\u0008\u00a2\u0006\u0004\u0008V\u0010WJ\u0015\u0010X\u001a\u00020H2\u0006\u00109\u001a\u00020\u0008\u00a2\u0006\u0004\u0008X\u0010YJ\u0015\u0010\\\u001a\u00020E2\u0006\u0010[\u001a\u00020Z\u00a2\u0006\u0004\u0008\\\u0010]J\u000f\u0010^\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008^\u0010_R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008V\u0010`\u001a\u0004\u0008a\u0010bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010cR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008d\u0010e\u001a\u0004\u0008f\u0010_R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008g\u0010e\u001a\u0004\u0008h\u0010_R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006\u00a2\u0006\u000c\n\u0004\u0008X\u0010i\u001a\u0004\u0008j\u0010kR\u0017\u0010m\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008l\u0010e\u001a\u0004\u0008l\u0010_R\u0018\u0010p\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010oR \u0010x\u001a\u00020q8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008r\u0010s\u0012\u0004\u0008v\u0010w\u001a\u0004\u0008t\u0010uR\u0017\u0010{\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010@\u001a\u0004\u0008y\u0010zR \u0010~\u001a\u00020\u00088\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008f\u0010@\u0012\u0004\u0008}\u0010w\u001a\u0004\u0008|\u0010zR \u0010\u007f\u001a\u00020\u00088\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008t\u0010@\u0012\u0004\u0008g\u0010w\u001a\u0004\u0008d\u0010zR\u0016\u0010\u0081\u0001\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008v\u0010\u0080\u0001R\u0017\u0010\u0083\u0001\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0080\u0001R\u0015\u0010\u0084\u0001\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008j\u0010eR\u0019\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\'\u0010\u0086\u0001R\u0015\u0010\u0088\u0001\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010@R \u0010\u008c\u0001\u001a\u000c\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008&\u0010\u008b\u0001R\u0016\u0010I\u001a\u00030\u008d\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008y\u0010\u008e\u0001R\u001b\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008)\u0010\u0090\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u008f\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0082\u0001\u0010\u0092\u0001R\u0014\u0010\u0095\u0001\u001a\u00020\u00048F\u00a2\u0006\u0008\u001a\u0006\u0008\u0080\u0001\u0010\u0094\u0001R\u0014\u0010\u0097\u0001\u001a\u00020\u00048F\u00a2\u0006\u0008\u001a\u0006\u0008\u0096\u0001\u0010\u0094\u0001R\u0014\u0010\u009a\u0001\u001a\u00020n8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u0014\u0010\u009d\u0001\u001a\u00020\u00028F\u00a2\u0006\u0008\u001a\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\u0012\u0010\u009e\u0001\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010z\u00a8\u0006\u009f\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/text/android/n1;",
        "",
        "",
        "charSequence",
        "",
        "width",
        "Landroid/text/TextPaint;",
        "textPaint",
        "",
        "alignment",
        "Landroid/text/TextUtils$TruncateAt;",
        "ellipsize",
        "textDirectionHeuristic",
        "lineSpacingMultiplier",
        "lineSpacingExtra",
        "",
        "includePadding",
        "fallbackLineSpacing",
        "maxLines",
        "breakStrategy",
        "lineBreakStyle",
        "lineBreakWordStyle",
        "hyphenationFrequency",
        "justificationMode",
        "",
        "leftIndents",
        "rightIndents",
        "Landroidx/compose/ui/text/android/l0;",
        "layoutIntrinsics",
        "<init>",
        "(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/l0;)V",
        "line",
        "i",
        "(I)F",
        "lineIndex",
        "z",
        "A",
        "C",
        "q",
        "o",
        "p",
        "s",
        "y",
        "E",
        "B",
        "(I)I",
        "v",
        "D",
        "V",
        "(I)Z",
        "u",
        "t",
        "vertical",
        "x",
        "horizontal",
        "H",
        "(IF)I",
        "offset",
        "upstream",
        "J",
        "(IZ)F",
        "M",
        "w",
        "W",
        "I",
        "start",
        "end",
        "Landroid/graphics/Path;",
        "dest",
        "",
        "O",
        "(IILandroid/graphics/Path;)V",
        "Landroid/graphics/RectF;",
        "rect",
        "granularity",
        "Lkotlin/Function2;",
        "inclusionStrategy",
        "L",
        "(Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I",
        "",
        "array",
        "b",
        "(I[F)V",
        "startOffset",
        "endOffset",
        "arrayStart",
        "a",
        "(II[FI)V",
        "e",
        "(I)Landroid/graphics/RectF;",
        "Landroid/graphics/Canvas;",
        "canvas",
        "X",
        "(Landroid/graphics/Canvas;)V",
        "U",
        "()Z",
        "Landroid/text/TextPaint;",
        "Q",
        "()Landroid/text/TextPaint;",
        "Landroid/text/TextUtils$TruncateAt;",
        "c",
        "Z",
        "j",
        "d",
        "g",
        "Landroidx/compose/ui/text/android/l0;",
        "n",
        "()Landroidx/compose/ui/text/android/l0;",
        "f",
        "didExceedMaxLines",
        "Landroidx/compose/ui/text/android/selection/i;",
        "Landroidx/compose/ui/text/android/selection/i;",
        "backingWordIterator",
        "Landroid/text/Layout;",
        "h",
        "Landroid/text/Layout;",
        "k",
        "()Landroid/text/Layout;",
        "l",
        "()V",
        "layout",
        "r",
        "()I",
        "lineCount",
        "R",
        "S",
        "topPadding",
        "bottomPadding",
        "F",
        "leftPadding",
        "m",
        "rightPadding",
        "isBoringLayout",
        "Landroid/graphics/Paint$FontMetricsInt;",
        "Landroid/graphics/Paint$FontMetricsInt;",
        "lastLineFontMetrics",
        "lastLineExtra",
        "",
        "Ly0/h;",
        "[Ly0/h;",
        "lineHeightSpans",
        "Landroid/graphics/Rect;",
        "Landroid/graphics/Rect;",
        "Landroidx/compose/ui/text/android/j0;",
        "Landroidx/compose/ui/text/android/j0;",
        "backingLayoutHelper",
        "()Landroidx/compose/ui/text/android/j0;",
        "layoutHelper",
        "()F",
        "maxIntrinsicWidth",
        "G",
        "minIntrinsicWidth",
        "T",
        "()Landroidx/compose/ui/text/android/selection/i;",
        "wordIterator",
        "P",
        "()Ljava/lang/CharSequence;",
        "text",
        "height",
        "ui-text"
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
        "SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 4 TextAndroidCanvas.android.kt\nandroidx/compose/ui/text/android/TextAndroidCanvas\n*L\n1#1,1158:1\n1#2:1159\n118#3,4:1160\n118#3,4:1164\n118#3,4:1168\n118#3,4:1172\n118#3,4:1176\n118#3,4:1180\n55#4,7:1184\n*S KotlinDebug\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n*L\n630#1:1160,4\n697#1:1164,4\n698#1:1168,4\n701#1:1172,4\n704#1:1176,4\n711#1:1180,4\n819#1:1184,7\n*E\n"
    }
.end annotation


# static fields
.field public static final t:I = 0x8


# instance fields
.field private final a:Landroid/text/TextPaint;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroid/text/TextUtils$TruncateAt;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Z

.field private final d:Z

.field private final e:Landroidx/compose/ui/text/android/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Z

.field private g:Landroidx/compose/ui/text/android/selection/i;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Landroid/text/Layout;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:I

.field private final j:I

.field private final k:I

.field private final l:F

.field private final m:F

.field private final n:Z

.field private final o:Landroid/graphics/Paint$FontMetricsInt;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final p:I

.field private final q:[Ly0/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final r:Landroid/graphics/Rect;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/text/android/j0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/l0;)V
    .locals 25
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/text/TextPaint;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroid/text/TextUtils$TruncateAt;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # F
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param
    .param p17    # [I
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p18    # [I
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p19    # Landroidx/compose/ui/text/android/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move/from16 v0, p2

    move-object/from16 v4, p3

    .line 1
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v4, v1, Landroidx/compose/ui/text/android/n1;->a:Landroid/text/TextPaint;

    move-object/from16 v10, p5

    .line 3
    iput-object v10, v1, Landroidx/compose/ui/text/android/n1;->b:Landroid/text/TextUtils$TruncateAt;

    move/from16 v8, p9

    .line 4
    iput-boolean v8, v1, Landroidx/compose/ui/text/android/n1;->c:Z

    move/from16 v9, p10

    .line 5
    iput-boolean v9, v1, Landroidx/compose/ui/text/android/n1;->d:Z

    move-object/from16 v2, p19

    .line 6
    iput-object v2, v1, Landroidx/compose/ui/text/android/n1;->e:Landroidx/compose/ui/text/android/l0;

    .line 7
    new-instance v5, Landroid/graphics/Rect;

    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    iput-object v5, v1, Landroidx/compose/ui/text/android/n1;->r:Landroid/graphics/Rect;

    .line 8
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v5

    .line 9
    invoke-static/range {p6 .. p6}, Landroidx/compose/ui/text/android/p1;->l(I)Landroid/text/TextDirectionHeuristic;

    move-result-object v12

    .line 10
    sget-object v6, Landroidx/compose/ui/text/android/l1;->a:Landroidx/compose/ui/text/android/l1;

    move/from16 v7, p4

    invoke-virtual {v6, v7}, Landroidx/compose/ui/text/android/l1;->a(I)Landroid/text/Layout$Alignment;

    move-result-object v7

    .line 11
    instance-of v6, v3, Landroid/text/Spanned;

    if-eqz v6, :cond_0

    .line 12
    move-object v6, v3

    check-cast v6, Landroid/text/Spanned;

    const/4 v11, -0x1

    const-class v15, Ly0/a;

    invoke-interface {v6, v11, v5, v15}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    move-result v6

    if-ge v6, v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    .line 13
    :goto_0
    const-string v6, "TextLayout:initLayout"

    invoke-static {v6}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 14
    :try_start_0
    invoke-virtual {v2}, Landroidx/compose/ui/text/android/l0;->c()Landroid/text/BoringLayout$Metrics;

    move-result-object v6

    float-to-double v14, v0

    move-wide/from16 v16, v14

    .line 15
    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v13

    double-to-float v11, v13

    float-to-int v11, v11

    if-eqz v6, :cond_1

    .line 16
    invoke-virtual {v2}, Landroidx/compose/ui/text/android/l0;->g()F

    move-result v2

    cmpg-float v0, v2, v0

    if-gtz v0, :cond_1

    if-nez v5, :cond_1

    const/4 v0, 0x1

    .line 17
    iput-boolean v0, v1, Landroidx/compose/ui/text/android/n1;->n:Z

    .line 18
    sget-object v2, Landroidx/compose/ui/text/android/k;->a:Landroidx/compose/ui/text/android/k;

    move v5, v11

    move v11, v5

    invoke-virtual/range {v2 .. v11}, Landroidx/compose/ui/text/android/k;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/BoringLayout$Metrics;Landroid/text/Layout$Alignment;ZZLandroid/text/TextUtils$TruncateAt;I)Landroid/text/BoringLayout;

    move-result-object v2

    move-object/from16 v4, p3

    move/from16 v10, p11

    move-object v8, v12

    const/16 v24, 0x0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :cond_1
    move v5, v11

    const/4 v0, 0x1

    const/4 v2, 0x0

    .line 19
    iput-boolean v2, v1, Landroidx/compose/ui/text/android/n1;->n:Z

    move v3, v2

    .line 20
    sget-object v2, Landroidx/compose/ui/text/android/g1;->a:Landroidx/compose/ui/text/android/g1;

    move-object v9, v7

    .line 21
    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    .line 22
    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    double-to-float v4, v10

    float-to-int v4, v4

    const/4 v6, 0x0

    move-object/from16 v11, p5

    move/from16 v13, p7

    move/from16 v14, p8

    move/from16 v16, p9

    move/from16 v17, p10

    move/from16 v10, p11

    move/from16 v18, p12

    move/from16 v19, p13

    move/from16 v20, p14

    move/from16 v21, p15

    move/from16 v15, p16

    move-object/from16 v22, p17

    move-object/from16 v23, p18

    move/from16 v24, v3

    move-object v8, v12

    move-object/from16 v3, p1

    move v12, v4

    move-object/from16 v4, p3

    .line 23
    invoke-virtual/range {v2 .. v23}, Landroidx/compose/ui/text/android/g1;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IFFIZZIIII[I[I)Landroid/text/StaticLayout;

    move-result-object v2

    .line 24
    :goto_1
    iput-object v2, v1, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 26
    invoke-virtual {v2}, Landroid/text/Layout;->getLineCount()I

    move-result v3

    invoke-static {v3, v10}, Ljava/lang/Math;->min(II)I

    move-result v3

    iput v3, v1, Landroidx/compose/ui/text/android/n1;->i:I

    add-int/lit8 v5, v3, -0x1

    if-ge v3, v10, :cond_3

    :cond_2
    move/from16 v13, v24

    goto :goto_2

    .line 27
    :cond_3
    invoke-virtual {v2, v5}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v3

    if-gtz v3, :cond_4

    .line 28
    invoke-virtual {v2, v5}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v3

    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-eq v3, v6, :cond_2

    :cond_4
    move v13, v0

    .line 29
    :goto_2
    iput-boolean v13, v1, Landroidx/compose/ui/text/android/n1;->f:Z

    .line 30
    invoke-static {v1}, Landroidx/compose/ui/text/android/p1;->d(Landroidx/compose/ui/text/android/n1;)[Ly0/h;

    move-result-object v3

    iput-object v3, v1, Landroidx/compose/ui/text/android/n1;->q:[Ly0/h;

    if-eqz v3, :cond_6

    .line 31
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->Fc([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ly0/h;

    if-eqz v6, :cond_6

    .line 32
    invoke-virtual {v6}, Ly0/h;->h()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-virtual {v6}, Ly0/h;->g()I

    move-result v6

    sget-object v7, Landroidx/compose/ui/text/style/j$c;->b:Landroidx/compose/ui/text/style/j$c$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/style/j$c;->c()I

    move-result v7

    if-ne v6, v7, :cond_5

    move v13, v0

    goto :goto_3

    :cond_5
    move/from16 v13, v24

    :goto_3
    move v14, v13

    goto :goto_4

    :cond_6
    move/from16 v14, v24

    :goto_4
    if-eqz v3, :cond_7

    .line 34
    invoke-static {v3}, Lkotlin/collections/ArraysKt;->Fc([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ly0/h;

    if-eqz v6, :cond_7

    .line 35
    invoke-virtual {v6}, Ly0/h;->i()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-virtual {v6}, Ly0/h;->g()I

    move-result v6

    sget-object v7, Landroidx/compose/ui/text/style/j$c;->b:Landroidx/compose/ui/text/style/j$c$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Landroidx/compose/ui/text/style/j$c;->c()I

    move-result v7

    if-ne v6, v7, :cond_7

    move v13, v0

    goto :goto_5

    :cond_7
    move/from16 v13, v24

    :goto_5
    const-wide v6, 0xffffffffL

    const/16 v0, 0x20

    if-eqz v14, :cond_8

    if-eqz v13, :cond_8

    .line 37
    invoke-static {}, Landroidx/compose/ui/text/android/p1;->f()J

    move-result-wide v9

    goto :goto_8

    .line 38
    :cond_8
    invoke-static {v1}, Landroidx/compose/ui/text/android/p1;->e(Landroidx/compose/ui/text/android/n1;)J

    move-result-wide v9

    if-eqz v14, :cond_9

    move/from16 v14, v24

    goto :goto_6

    :cond_9
    shr-long v11, v9, v0

    long-to-int v14, v11

    :goto_6
    if-eqz v13, :cond_a

    move/from16 v9, v24

    goto :goto_7

    :cond_a
    and-long/2addr v9, v6

    long-to-int v9, v9

    .line 39
    :goto_7
    invoke-static {v14, v9}, Landroidx/compose/ui/text/android/p1;->a(II)J

    move-result-wide v9

    :goto_8
    if-eqz v3, :cond_b

    .line 40
    invoke-static {v3}, Landroidx/compose/ui/text/android/p1;->c([Ly0/h;)J

    move-result-wide v11

    goto :goto_9

    :cond_b
    invoke-static {}, Landroidx/compose/ui/text/android/p1;->f()J

    move-result-wide v11

    :goto_9
    shr-long v13, v9, v0

    long-to-int v13, v13

    shr-long v14, v11, v0

    long-to-int v0, v14

    .line 41
    invoke-static {v13, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Landroidx/compose/ui/text/android/n1;->j:I

    and-long/2addr v9, v6

    long-to-int v0, v9

    and-long/2addr v6, v11

    long-to-int v6, v6

    .line 42
    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v1, Landroidx/compose/ui/text/android/n1;->k:I

    .line 43
    invoke-static {v1, v4, v8, v3}, Landroidx/compose/ui/text/android/p1;->b(Landroidx/compose/ui/text/android/n1;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;[Ly0/h;)Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 44
    iget v3, v0, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    invoke-virtual {v1, v5}, Landroidx/compose/ui/text/android/n1;->y(I)F

    move-result v4

    float-to-int v4, v4

    sub-int v14, v3, v4

    goto :goto_a

    :cond_c
    move/from16 v14, v24

    .line 45
    :goto_a
    iput v14, v1, Landroidx/compose/ui/text/android/n1;->p:I

    .line 46
    iput-object v0, v1, Landroidx/compose/ui/text/android/n1;->o:Landroid/graphics/Paint$FontMetricsInt;

    const/4 v0, 0x0

    const/4 v3, 0x2

    .line 47
    invoke-static {v2, v5, v0, v3, v0}, Ly0/d;->b(Landroid/text/Layout;ILandroid/graphics/Paint;ILjava/lang/Object;)F

    move-result v4

    iput v4, v1, Landroidx/compose/ui/text/android/n1;->l:F

    .line 48
    invoke-static {v2, v5, v0, v3, v0}, Ly0/d;->d(Landroid/text/Layout;ILandroid/graphics/Paint;ILjava/lang/Object;)F

    move-result v0

    iput v0, v1, Landroidx/compose/ui/text/android/n1;->m:F

    return-void

    .line 49
    :goto_b
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public synthetic constructor <init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 23

    .prologue
    move/from16 v0, p20

    and-int/lit8 v1, v0, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move v7, v2

    goto :goto_0

    :cond_0
    move/from16 v7, p4

    :goto_0
    and-int/lit8 v1, v0, 0x10

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    move-object v8, v3

    goto :goto_1

    :cond_1
    move-object/from16 v8, p5

    :goto_1
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_2

    const/4 v1, 0x2

    move v9, v1

    goto :goto_2

    :cond_2
    move/from16 v9, p6

    :goto_2
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_3

    const/high16 v1, 0x3f800000    # 1.0f

    move v10, v1

    goto :goto_3

    :cond_3
    move/from16 v10, p7

    :goto_3
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_4

    const/4 v1, 0x0

    move v11, v1

    goto :goto_4

    :cond_4
    move/from16 v11, p8

    :goto_4
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_5

    move v12, v2

    goto :goto_5

    :cond_5
    move/from16 v12, p9

    :goto_5
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_6

    const/4 v1, 0x1

    move v13, v1

    goto :goto_6

    :cond_6
    move/from16 v13, p10

    :goto_6
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_7

    const v1, 0x7fffffff

    move v14, v1

    goto :goto_7

    :cond_7
    move/from16 v14, p11

    :goto_7
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_8

    move v15, v2

    goto :goto_8

    :cond_8
    move/from16 v15, p12

    :goto_8
    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_9

    move/from16 v16, v2

    goto :goto_9

    :cond_9
    move/from16 v16, p13

    :goto_9
    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_a

    move/from16 v17, v2

    goto :goto_a

    :cond_a
    move/from16 v17, p14

    :goto_a
    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_b

    move/from16 v18, v2

    goto :goto_b

    :cond_b
    move/from16 v18, p15

    :goto_b
    const v1, 0x8000

    and-int/2addr v1, v0

    if-eqz v1, :cond_c

    move/from16 v19, v2

    goto :goto_c

    :cond_c
    move/from16 v19, p16

    :goto_c
    const/high16 v1, 0x10000

    and-int/2addr v1, v0

    if-eqz v1, :cond_d

    move-object/from16 v20, v3

    goto :goto_d

    :cond_d
    move-object/from16 v20, p17

    :goto_d
    const/high16 v1, 0x20000

    and-int/2addr v1, v0

    if-eqz v1, :cond_e

    move-object/from16 v21, v3

    goto :goto_e

    :cond_e
    move-object/from16 v21, p18

    :goto_e
    const/high16 v1, 0x40000

    and-int/2addr v0, v1

    if-eqz v0, :cond_f

    .line 50
    new-instance v0, Landroidx/compose/ui/text/android/l0;

    move-object/from16 v4, p1

    move-object/from16 v6, p3

    invoke-direct {v0, v4, v6, v9}, Landroidx/compose/ui/text/android/l0;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    move-object/from16 v22, v0

    :goto_f
    move-object/from16 v3, p0

    move/from16 v5, p2

    goto :goto_10

    :cond_f
    move-object/from16 v4, p1

    move-object/from16 v6, p3

    move-object/from16 v22, p19

    goto :goto_f

    .line 51
    :goto_10
    invoke-direct/range {v3 .. v22}, Landroidx/compose/ui/text/android/n1;-><init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/l0;)V

    return-void
.end method

.method public static synthetic K(Landroidx/compose/ui/text/android/n1;IZILjava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/android/n1;->J(IZ)F

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static synthetic N(Landroidx/compose/ui/text/android/n1;IZILjava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/android/n1;->M(IZ)F

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static synthetic S()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic d()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final i(I)F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    iget p1, p0, Landroidx/compose/ui/text/android/n1;->l:F

    .line 9
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->m:F

    .line 11
    add-float/2addr p1, v0

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public static synthetic l()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final m()Landroidx/compose/ui/text/android/j0;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->s:Landroidx/compose/ui/text/android/j0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/text/android/j0;

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 9
    invoke-direct {v0, v1}, Landroidx/compose/ui/text/android/j0;-><init>(Landroid/text/Layout;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/ui/text/android/n1;->s:Landroidx/compose/ui/text/android/j0;

    .line 14
    return-object v0

    .line 15
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    return-object v0
.end method


# virtual methods
.method public final A(I)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineRight(I)F

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    iget p1, p0, Landroidx/compose/ui/text/android/n1;->m:F

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    add-float/2addr v0, p1

    .line 18
    return v0
.end method

.method public final B(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineStart(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final C(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineTop(I)I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    if-nez p1, :cond_0

    .line 10
    const/4 p1, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget p1, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 14
    :goto_0
    int-to-float p1, p1

    .line 15
    add-float/2addr v0, p1

    .line 16
    return v0
.end method

.method public final D(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/text/android/p1;->n(Landroid/text/Layout;I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->b:Landroid/text/TextUtils$TruncateAt;

    .line 11
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 17
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineStart(I)I

    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 23
    invoke-virtual {v1, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 26
    move-result p1

    .line 27
    add-int/2addr p1, v0

    .line 28
    return p1

    .line 29
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/text/android/n1;->m()Landroidx/compose/ui/text/android/j0;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/j0;->f(I)I

    .line 36
    move-result p1

    .line 37
    return p1
.end method

.method public final E(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineWidth(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final F()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->e:Landroidx/compose/ui/text/android/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/l0;->g()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final G()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->e:Landroidx/compose/ui/text/android/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/l0;->h()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final H(IF)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    const/4 v1, -0x1

    .line 4
    int-to-float v1, v1

    .line 5
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/n1;->i(I)F

    .line 8
    move-result v2

    .line 9
    mul-float/2addr v1, v2

    .line 10
    add-float/2addr v1, p2

    .line 11
    invoke-virtual {v0, p1, v1}, Landroid/text/Layout;->getOffsetForHorizontal(IF)I

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final I(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final J(IZ)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/text/android/n1;->m()Landroidx/compose/ui/text/android/j0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, v1, p2}, Landroidx/compose/ui/text/android/j0;->c(IZZ)F

    .line 9
    move-result p2

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 12
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 15
    move-result p1

    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/n1;->i(I)F

    .line 19
    move-result p1

    .line 20
    add-float/2addr p2, p1

    .line 21
    return p2
.end method

.method public final L(Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I
    .locals 6
    .param p1    # Landroid/graphics/RectF;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/RectF;",
            "I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroid/graphics/RectF;",
            "-",
            "Landroid/graphics/RectF;",
            "Ljava/lang/Boolean;",
            ">;)[I"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/text/android/f;->a:Landroidx/compose/ui/text/android/f;

    .line 9
    invoke-virtual {v0, p0, p1, p2, p3}, Landroidx/compose/ui/text/android/f;->c(Landroidx/compose/ui/text/android/n1;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 16
    invoke-direct {p0}, Landroidx/compose/ui/text/android/n1;->m()Landroidx/compose/ui/text/android/j0;

    .line 19
    move-result-object v2

    .line 20
    move-object v0, p0

    .line 21
    move-object v3, p1

    .line 22
    move v4, p2

    .line 23
    move-object v5, p3

    .line 24
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/text/android/o1;->d(Landroidx/compose/ui/text/android/n1;Landroid/text/Layout;Landroidx/compose/ui/text/android/j0;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final M(IZ)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/text/android/n1;->m()Landroidx/compose/ui/text/android/j0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1, p2}, Landroidx/compose/ui/text/android/j0;->c(IZZ)F

    .line 9
    move-result p2

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 12
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 15
    move-result p1

    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/android/n1;->i(I)F

    .line 19
    move-result p1

    .line 20
    add-float/2addr p2, p1

    .line 21
    return p2
.end method

.method public final O(IILandroid/graphics/Path;)V
    .locals 1
    .param p3    # Landroid/graphics/Path;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroid/text/Layout;->getSelectionPath(IILandroid/graphics/Path;)V

    .line 6
    iget p1, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p3}, Landroid/graphics/Path;->isEmpty()Z

    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 16
    iget p1, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 18
    int-to-float p1, p1

    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {p3, p2, p1}, Landroid/graphics/Path;->offset(FF)V

    .line 23
    :cond_0
    return-void
.end method

.method public final P()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final Q()Landroid/text/TextPaint;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->a:Landroid/text/TextPaint;

    .line 3
    return-object v0
.end method

.method public final R()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 3
    return v0
.end method

.method public final T()Landroidx/compose/ui/text/android/selection/i;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->g:Landroidx/compose/ui/text/android/selection/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Landroidx/compose/ui/text/android/selection/i;

    .line 8
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 10
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 16
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 23
    move-result v2

    .line 24
    iget-object v3, p0, Landroidx/compose/ui/text/android/n1;->a:Landroid/text/TextPaint;

    .line 26
    invoke-virtual {v3}, Landroid/graphics/Paint;->getTextLocale()Ljava/util/Locale;

    .line 29
    move-result-object v3

    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-direct {v0, v1, v4, v2, v3}, Landroidx/compose/ui/text/android/selection/i;-><init>(Ljava/lang/CharSequence;IILjava/util/Locale;)V

    .line 34
    iput-object v0, p0, Landroidx/compose/ui/text/android/n1;->g:Landroidx/compose/ui/text/android/selection/i;

    .line 36
    return-object v0
.end method

.method public final U()Z
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/android/n1;->n:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/ui/text/android/k;->a:Landroidx/compose/ui/text/android/k;

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 9
    const-string v2, "null cannot be cast to non-null type android.text.BoringLayout"

    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    check-cast v1, Landroid/text/BoringLayout;

    .line 16
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/android/k;->c(Landroid/text/BoringLayout;)Z

    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_0
    sget-object v0, Landroidx/compose/ui/text/android/g1;->a:Landroidx/compose/ui/text/android/g1;

    .line 23
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 25
    const-string v2, "null cannot be cast to non-null type android.text.StaticLayout"

    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    check-cast v1, Landroid/text/StaticLayout;

    .line 32
    iget-boolean v2, p0, Landroidx/compose/ui/text/android/n1;->d:Z

    .line 34
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/text/android/g1;->c(Landroid/text/StaticLayout;Z)Z

    .line 37
    move-result v0

    .line 38
    return v0
.end method

.method public final V(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/text/android/p1;->n(Landroid/text/Layout;I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final W(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final X(Landroid/graphics/Canvas;)V
    .locals 4
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->r:Landroid/graphics/Rect;

    .line 3
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    int-to-float v0, v0

    .line 16
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 19
    :cond_1
    invoke-static {}, Landroidx/compose/ui/text/android/p1;->j()Ljava/lang/ThreadLocal;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    if-nez v2, :cond_2

    .line 29
    new-instance v2, Landroidx/compose/ui/text/android/m1;

    .line 31
    invoke-direct {v2}, Landroidx/compose/ui/text/android/m1;-><init>()V

    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 37
    :cond_2
    check-cast v2, Landroidx/compose/ui/text/android/m1;

    .line 39
    invoke-virtual {v2, p1}, Landroidx/compose/ui/text/android/m1;->d(Landroid/graphics/Canvas;)V

    .line 42
    const/4 v0, 0x0

    .line 43
    :try_start_0
    iget-object v3, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 45
    invoke-virtual {v3, v2}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    invoke-virtual {v2, v0}, Landroidx/compose/ui/text/android/m1;->d(Landroid/graphics/Canvas;)V

    .line 51
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 53
    if-eqz v0, :cond_3

    .line 55
    const/4 v2, -0x1

    .line 56
    int-to-float v2, v2

    .line 57
    int-to-float v0, v0

    .line 58
    mul-float/2addr v2, v0

    .line 59
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 62
    :cond_3
    :goto_0
    return-void

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    invoke-virtual {v2, v0}, Landroidx/compose/ui/text/android/m1;->d(Landroid/graphics/Canvas;)V

    .line 67
    throw p1
.end method

.method public final a(II[FI)V
    .locals 16
    .param p3    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    iget-object v4, v0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 11
    invoke-virtual {v4}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 14
    move-result-object v4

    .line 15
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 18
    move-result v4

    .line 19
    const/4 v6, 0x1

    .line 20
    if-ltz v1, :cond_0

    .line 22
    move v7, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v7, 0x0

    .line 25
    :goto_0
    if-nez v7, :cond_1

    .line 27
    const-string v7, "startOffset must be > 0"

    .line 29
    invoke-static {v7}, Lz0/a;->e(Ljava/lang/String;)V

    .line 32
    :cond_1
    if-ge v1, v4, :cond_2

    .line 34
    move v7, v6

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    const/4 v7, 0x0

    .line 37
    :goto_1
    if-nez v7, :cond_3

    .line 39
    const-string v7, "startOffset must be less than text length"

    .line 41
    invoke-static {v7}, Lz0/a;->e(Ljava/lang/String;)V

    .line 44
    :cond_3
    if-le v2, v1, :cond_4

    .line 46
    move v7, v6

    .line 47
    goto :goto_2

    .line 48
    :cond_4
    const/4 v7, 0x0

    .line 49
    :goto_2
    if-nez v7, :cond_5

    .line 51
    const-string v7, "endOffset must be greater than startOffset"

    .line 53
    invoke-static {v7}, Lz0/a;->e(Ljava/lang/String;)V

    .line 56
    :cond_5
    if-gt v2, v4, :cond_6

    .line 58
    move v4, v6

    .line 59
    goto :goto_3

    .line 60
    :cond_6
    const/4 v4, 0x0

    .line 61
    :goto_3
    if-nez v4, :cond_7

    .line 63
    const-string v4, "endOffset must be smaller or equal to text length"

    .line 65
    invoke-static {v4}, Lz0/a;->e(Ljava/lang/String;)V

    .line 68
    :cond_7
    sub-int v4, v2, v1

    .line 70
    mul-int/lit8 v4, v4, 0x4

    .line 72
    array-length v7, v3

    .line 73
    sub-int v7, v7, p4

    .line 75
    if-lt v7, v4, :cond_8

    .line 77
    move v4, v6

    .line 78
    goto :goto_4

    .line 79
    :cond_8
    const/4 v4, 0x0

    .line 80
    :goto_4
    if-nez v4, :cond_9

    .line 82
    const-string v4, "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4"

    .line 84
    invoke-static {v4}, Lz0/a;->e(Ljava/lang/String;)V

    .line 87
    :cond_9
    iget-object v4, v0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 89
    invoke-virtual {v4, v1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 92
    move-result v4

    .line 93
    add-int/lit8 v7, v2, -0x1

    .line 95
    iget-object v8, v0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 97
    invoke-virtual {v8, v7}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 100
    move-result v7

    .line 101
    new-instance v8, Landroidx/compose/ui/text/android/e0;

    .line 103
    invoke-direct {v8, v0}, Landroidx/compose/ui/text/android/e0;-><init>(Landroidx/compose/ui/text/android/n1;)V

    .line 106
    if-gt v4, v7, :cond_f

    .line 108
    move v9, v4

    .line 109
    move/from16 v4, p4

    .line 111
    :goto_5
    iget-object v10, v0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 113
    invoke-virtual {v10, v9}, Landroid/text/Layout;->getLineStart(I)I

    .line 116
    move-result v10

    .line 117
    invoke-virtual {v0, v9}, Landroidx/compose/ui/text/android/n1;->v(I)I

    .line 120
    move-result v11

    .line 121
    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    .line 124
    move-result v10

    .line 125
    invoke-static {v2, v11}, Ljava/lang/Math;->min(II)I

    .line 128
    move-result v11

    .line 129
    invoke-virtual {v0, v9}, Landroidx/compose/ui/text/android/n1;->C(I)F

    .line 132
    move-result v12

    .line 133
    invoke-virtual {v0, v9}, Landroidx/compose/ui/text/android/n1;->q(I)F

    .line 136
    move-result v13

    .line 137
    iget-object v14, v0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 139
    invoke-virtual {v14, v9}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 142
    move-result v14

    .line 143
    if-ne v14, v6, :cond_a

    .line 145
    move v14, v6

    .line 146
    goto :goto_6

    .line 147
    :cond_a
    const/4 v14, 0x0

    .line 148
    :goto_6
    if-ge v10, v11, :cond_e

    .line 150
    iget-object v15, v0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 152
    invoke-virtual {v15, v10}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 155
    move-result v15

    .line 156
    if-eqz v14, :cond_b

    .line 158
    if-nez v15, :cond_b

    .line 160
    invoke-virtual {v8, v10}, Landroidx/compose/ui/text/android/e0;->c(I)F

    .line 163
    move-result v15

    .line 164
    add-int/lit8 v5, v10, 0x1

    .line 166
    invoke-virtual {v8, v5}, Landroidx/compose/ui/text/android/e0;->d(I)F

    .line 169
    move-result v5

    .line 170
    goto :goto_7

    .line 171
    :cond_b
    if-eqz v14, :cond_c

    .line 173
    if-eqz v15, :cond_c

    .line 175
    invoke-virtual {v8, v10}, Landroidx/compose/ui/text/android/e0;->e(I)F

    .line 178
    move-result v5

    .line 179
    add-int/lit8 v15, v10, 0x1

    .line 181
    invoke-virtual {v8, v15}, Landroidx/compose/ui/text/android/e0;->f(I)F

    .line 184
    move-result v15

    .line 185
    goto :goto_7

    .line 186
    :cond_c
    if-nez v14, :cond_d

    .line 188
    if-eqz v15, :cond_d

    .line 190
    invoke-virtual {v8, v10}, Landroidx/compose/ui/text/android/e0;->c(I)F

    .line 193
    move-result v5

    .line 194
    add-int/lit8 v15, v10, 0x1

    .line 196
    invoke-virtual {v8, v15}, Landroidx/compose/ui/text/android/e0;->d(I)F

    .line 199
    move-result v15

    .line 200
    goto :goto_7

    .line 201
    :cond_d
    invoke-virtual {v8, v10}, Landroidx/compose/ui/text/android/e0;->e(I)F

    .line 204
    move-result v15

    .line 205
    add-int/lit8 v5, v10, 0x1

    .line 207
    invoke-virtual {v8, v5}, Landroidx/compose/ui/text/android/e0;->f(I)F

    .line 210
    move-result v5

    .line 211
    :goto_7
    aput v15, v3, v4

    .line 213
    add-int/lit8 v15, v4, 0x1

    .line 215
    aput v12, v3, v15

    .line 217
    add-int/lit8 v15, v4, 0x2

    .line 219
    aput v5, v3, v15

    .line 221
    add-int/lit8 v5, v4, 0x3

    .line 223
    aput v13, v3, v5

    .line 225
    add-int/lit8 v4, v4, 0x4

    .line 227
    add-int/lit8 v10, v10, 0x1

    .line 229
    goto :goto_6

    .line 230
    :cond_e
    if-eq v9, v7, :cond_f

    .line 232
    add-int/lit8 v9, v9, 0x1

    .line 234
    goto :goto_5

    .line 235
    :cond_f
    return-void
.end method

.method public final b(I[F)V
    .locals 6
    .param p2    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineStart(I)I

    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/n1;->v(I)I

    .line 10
    move-result v1

    .line 11
    sub-int v2, v1, v0

    .line 13
    mul-int/lit8 v2, v2, 0x2

    .line 15
    array-length v3, p2

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x1

    .line 18
    if-lt v3, v2, :cond_0

    .line 20
    move v2, v5

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v2, v4

    .line 23
    :goto_0
    if-nez v2, :cond_1

    .line 25
    const-string v2, "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2"

    .line 27
    invoke-static {v2}, Lz0/a;->e(Ljava/lang/String;)V

    .line 30
    :cond_1
    new-instance v2, Landroidx/compose/ui/text/android/e0;

    .line 32
    invoke-direct {v2, p0}, Landroidx/compose/ui/text/android/e0;-><init>(Landroidx/compose/ui/text/android/n1;)V

    .line 35
    iget-object v3, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 37
    invoke-virtual {v3, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 40
    move-result p1

    .line 41
    if-ne p1, v5, :cond_2

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v5, v4

    .line 45
    :goto_1
    if-ge v0, v1, :cond_6

    .line 47
    iget-object p1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 49
    invoke-virtual {p1, v0}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 52
    move-result p1

    .line 53
    if-eqz v5, :cond_3

    .line 55
    if-nez p1, :cond_3

    .line 57
    invoke-virtual {v2, v0}, Landroidx/compose/ui/text/android/e0;->c(I)F

    .line 60
    move-result p1

    .line 61
    add-int/lit8 v3, v0, 0x1

    .line 63
    invoke-virtual {v2, v3}, Landroidx/compose/ui/text/android/e0;->d(I)F

    .line 66
    move-result v3

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    if-eqz v5, :cond_4

    .line 70
    if-eqz p1, :cond_4

    .line 72
    invoke-virtual {v2, v0}, Landroidx/compose/ui/text/android/e0;->e(I)F

    .line 75
    move-result v3

    .line 76
    add-int/lit8 p1, v0, 0x1

    .line 78
    invoke-virtual {v2, p1}, Landroidx/compose/ui/text/android/e0;->f(I)F

    .line 81
    move-result p1

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    if-eqz p1, :cond_5

    .line 85
    invoke-virtual {v2, v0}, Landroidx/compose/ui/text/android/e0;->c(I)F

    .line 88
    move-result v3

    .line 89
    add-int/lit8 p1, v0, 0x1

    .line 91
    invoke-virtual {v2, p1}, Landroidx/compose/ui/text/android/e0;->d(I)F

    .line 94
    move-result p1

    .line 95
    goto :goto_2

    .line 96
    :cond_5
    invoke-virtual {v2, v0}, Landroidx/compose/ui/text/android/e0;->e(I)F

    .line 99
    move-result p1

    .line 100
    add-int/lit8 v3, v0, 0x1

    .line 102
    invoke-virtual {v2, v3}, Landroidx/compose/ui/text/android/e0;->f(I)F

    .line 105
    move-result v3

    .line 106
    :goto_2
    aput p1, p2, v4

    .line 108
    add-int/lit8 p1, v4, 0x1

    .line 110
    aput v3, p2, p1

    .line 112
    add-int/lit8 v4, v4, 0x2

    .line 114
    add-int/lit8 v0, v0, 0x1

    .line 116
    goto :goto_1

    .line 117
    :cond_6
    return-void
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->k:I

    .line 3
    return v0
.end method

.method public final e(I)Landroid/graphics/RectF;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Landroidx/compose/ui/text/android/n1;->C(I)F

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0, v0}, Landroidx/compose/ui/text/android/n1;->q(I)F

    .line 14
    move-result v2

    .line 15
    iget-object v3, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 17
    invoke-virtual {v3, v0}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 20
    move-result v0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x1

    .line 23
    if-ne v0, v4, :cond_0

    .line 25
    move v0, v4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v0, v3

    .line 28
    :goto_0
    iget-object v5, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 30
    invoke-virtual {v5, p1}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 33
    move-result v5

    .line 34
    if-eqz v0, :cond_1

    .line 36
    if-nez v5, :cond_1

    .line 38
    invoke-virtual {p0, p1, v3}, Landroidx/compose/ui/text/android/n1;->J(IZ)F

    .line 41
    move-result v0

    .line 42
    add-int/2addr p1, v4

    .line 43
    invoke-virtual {p0, p1, v4}, Landroidx/compose/ui/text/android/n1;->J(IZ)F

    .line 46
    move-result p1

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    if-eqz v0, :cond_2

    .line 50
    if-eqz v5, :cond_2

    .line 52
    invoke-virtual {p0, p1, v3}, Landroidx/compose/ui/text/android/n1;->M(IZ)F

    .line 55
    move-result v0

    .line 56
    add-int/2addr p1, v4

    .line 57
    invoke-virtual {p0, p1, v4}, Landroidx/compose/ui/text/android/n1;->M(IZ)F

    .line 60
    move-result p1

    .line 61
    :goto_1
    move v6, v0

    .line 62
    move v0, p1

    .line 63
    move p1, v6

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    if-eqz v5, :cond_3

    .line 67
    invoke-virtual {p0, p1, v3}, Landroidx/compose/ui/text/android/n1;->J(IZ)F

    .line 70
    move-result v0

    .line 71
    add-int/2addr p1, v4

    .line 72
    invoke-virtual {p0, p1, v4}, Landroidx/compose/ui/text/android/n1;->J(IZ)F

    .line 75
    move-result p1

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-virtual {p0, p1, v3}, Landroidx/compose/ui/text/android/n1;->M(IZ)F

    .line 80
    move-result v0

    .line 81
    add-int/2addr p1, v4

    .line 82
    invoke-virtual {p0, p1, v4}, Landroidx/compose/ui/text/android/n1;->M(IZ)F

    .line 85
    move-result p1

    .line 86
    :goto_2
    new-instance v3, Landroid/graphics/RectF;

    .line 88
    invoke-direct {v3, v0, v1, p1, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 91
    return-object v3
.end method

.method public final f()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/android/n1;->f:Z

    .line 3
    return v0
.end method

.method public final g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/android/n1;->d:Z

    .line 3
    return v0
.end method

.method public final h()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/android/n1;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 7
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    invoke-virtual {v0, v1}, Landroid/text/Layout;->getLineBottom(I)I

    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 18
    invoke-virtual {v0}, Landroid/text/Layout;->getHeight()I

    .line 21
    move-result v0

    .line 22
    :goto_0
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 24
    add-int/2addr v0, v1

    .line 25
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->k:I

    .line 27
    add-int/2addr v0, v1

    .line 28
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->p:I

    .line 30
    add-int/2addr v0, v1

    .line 31
    return v0
.end method

.method public final j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/android/n1;->c:Z

    .line 3
    return v0
.end method

.method public final k()Landroid/text/Layout;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/ui/text/android/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->e:Landroidx/compose/ui/text/android/l0;

    .line 3
    return-object v0
.end method

.method public final o(I)F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->o:Landroid/graphics/Paint$FontMetricsInt;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget p1, v0, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 13
    :goto_0
    int-to-float p1, p1

    .line 14
    return p1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 17
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineAscent(I)I

    .line 20
    move-result p1

    .line 21
    goto :goto_0
.end method

.method public final p(I)F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 8
    if-ne p1, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->o:Landroid/graphics/Paint$FontMetricsInt;

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/n1;->C(I)F

    .line 17
    move-result p1

    .line 18
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->o:Landroid/graphics/Paint$FontMetricsInt;

    .line 20
    iget v1, v1, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 22
    int-to-float v1, v1

    .line 23
    sub-float/2addr p1, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 27
    invoke-virtual {v1, p1}, Landroid/text/Layout;->getLineBaseline(I)I

    .line 30
    move-result p1

    .line 31
    int-to-float p1, p1

    .line 32
    :goto_0
    add-float/2addr v0, p1

    .line 33
    return v0
.end method

.method public final q(I)F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->o:Landroid/graphics/Paint$FontMetricsInt;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 13
    add-int/lit8 p1, p1, -0x1

    .line 15
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineBottom(I)I

    .line 18
    move-result p1

    .line 19
    int-to-float p1, p1

    .line 20
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->o:Landroid/graphics/Paint$FontMetricsInt;

    .line 22
    iget v0, v0, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 24
    int-to-float v0, v0

    .line 25
    add-float/2addr p1, v0

    .line 26
    return p1

    .line 27
    :cond_0
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 29
    int-to-float v0, v0

    .line 30
    iget-object v1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 32
    invoke-virtual {v1, p1}, Landroid/text/Layout;->getLineBottom(I)I

    .line 35
    move-result v1

    .line 36
    int-to-float v1, v1

    .line 37
    add-float/2addr v0, v1

    .line 38
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 40
    add-int/lit8 v1, v1, -0x1

    .line 42
    if-ne p1, v1, :cond_1

    .line 44
    iget p1, p0, Landroidx/compose/ui/text/android/n1;->k:I

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p1, 0x0

    .line 48
    :goto_0
    int-to-float p1, p1

    .line 49
    add-float/2addr v0, p1

    .line 50
    return v0
.end method

.method public final r()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 3
    return v0
.end method

.method public final s(I)F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->o:Landroid/graphics/Paint$FontMetricsInt;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget p1, v0, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 13
    :goto_0
    int-to-float p1, p1

    .line 14
    return p1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 17
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineDescent(I)I

    .line 20
    move-result p1

    .line 21
    goto :goto_0
.end method

.method public final t(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final u(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final v(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/text/android/p1;->n(Landroid/text/Layout;I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->b:Landroid/text/TextUtils$TruncateAt;

    .line 11
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    iget-object p1, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 17
    invoke-virtual {p1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 28
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineEnd(I)I

    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method public final w(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final x(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->j:I

    .line 5
    sub-int/2addr p1, v1

    .line 6
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineForVertical(I)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public final y(I)F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/n1;->q(I)F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/android/n1;->C(I)F

    .line 8
    move-result p1

    .line 9
    sub-float/2addr v0, p1

    .line 10
    return v0
.end method

.method public final z(I)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/android/n1;->h:Landroid/text/Layout;

    .line 3
    invoke-virtual {v0, p1}, Landroid/text/Layout;->getLineLeft(I)F

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/ui/text/android/n1;->i:I

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    iget p1, p0, Landroidx/compose/ui/text/android/n1;->l:F

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    add-float/2addr v0, p1

    .line 18
    return v0
.end method
