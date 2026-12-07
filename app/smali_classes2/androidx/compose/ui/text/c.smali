.class public final Landroidx/compose/ui/text/c;
.super Ljava/lang/Object;
.source "AndroidParagraph.android.kt"

# interfaces
.implements Landroidx/compose/ui/text/o0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidParagraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,725:1\n118#2,4:726\n118#2,4:730\n118#2,4:752\n118#2,4:757\n118#2,4:761\n33#3:734\n33#3:738\n33#3:765\n53#4,3:735\n53#4,3:739\n70#4:747\n60#4:750\n53#4,3:766\n11228#5:742\n11563#5,3:743\n69#6:746\n65#6:749\n23#7:748\n23#7:751\n1#8:756\n*S KotlinDebug\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n*L\n140#1:726,4\n144#1:730,4\n404#1:752,4\n445#1:757,4\n455#1:761,4\n256#1:734\n260#1:738\n584#1:765\n256#1:735,3\n260#1:739,3\n376#1:747\n377#1:750\n584#1:766,3\n300#1:742\n300#1:743,3\n376#1:746\n377#1:749\n376#1:748\n377#1:751\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\r\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0014\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0001\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bBk\u0008\u0016\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00120\u00110\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00110\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\n\u0010\u001aJ\u001b\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c*\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020#*\u00020 2\n\u0010\"\u001a\u0006\u0012\u0002\u0008\u00030!H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008)\u0010*J[\u00105\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0008\u0008\u0002\u00104\u001a\u000203H\u0002\u00a2\u0006\u0004\u00085\u00106J\u0017\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\'\u0010F\u001a\u00020E2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u0017\u0010I\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008I\u0010JJ)\u0010O\u001a\u00020(2\u0006\u0010K\u001a\u00020E2\u0006\u0010M\u001a\u00020L2\u0008\u0008\u0001\u0010N\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008O\u0010PJ\u001f\u0010T\u001a\u00020S2\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008T\u0010UJ\u0017\u0010V\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008V\u0010JJ\u0017\u0010W\u001a\u00020E2\u0006\u0010H\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008W\u0010XJ\u0017\u0010Z\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008Z\u0010[J\u0017\u0010\\\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\\\u0010[J\u0017\u0010]\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008]\u0010[J\u0017\u0010^\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008^\u0010[J\u0017\u0010_\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008_\u0010[J\u0017\u0010`\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008`\u0010[J\u0017\u0010a\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008a\u0010[J\u0017\u0010b\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008b\u0010[J\u0017\u0010c\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008c\u0010[J\u0017\u0010d\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008d\u0010eJ\u001f\u0010g\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u00042\u0006\u0010f\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008g\u0010hJ\u0017\u0010i\u001a\u00020#2\u0006\u0010Y\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008i\u0010jJ\u0017\u0010k\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008k\u0010eJ\u0017\u0010l\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008l\u0010eJ\u0017\u0010m\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008m\u0010eJ\u001f\u0010o\u001a\u0002072\u0006\u0010H\u001a\u00020\u00042\u0006\u0010n\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008o\u0010pJ\u0017\u0010r\u001a\u00020q2\u0006\u0010H\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008r\u0010sJ\u0017\u0010t\u001a\u00020q2\u0006\u0010H\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008t\u0010sJ3\u0010{\u001a\u00020(2\u0006\u0010\'\u001a\u00020&2\u0006\u0010v\u001a\u00020u2\u0008\u0010x\u001a\u0004\u0018\u00010w2\u0008\u0010z\u001a\u0004\u0018\u00010yH\u0016\u00a2\u0006\u0004\u0008{\u0010|JI\u0010\u0081\u0001\u001a\u00020(2\u0006\u0010\'\u001a\u00020&2\u0006\u0010v\u001a\u00020u2\u0008\u0010x\u001a\u0004\u0018\u00010w2\u0008\u0010z\u001a\u0004\u0018\u00010y2\u0008\u0010~\u001a\u0004\u0018\u00010}2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0016\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001JT\u0010\u0086\u0001\u001a\u00020(2\u0006\u0010\'\u001a\u00020&2\u0008\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0085\u0001\u001a\u0002072\u0008\u0010x\u001a\u0004\u0018\u00010w2\u0008\u0010z\u001a\u0004\u0018\u00010y2\u0008\u0010~\u001a\u0004\u0018\u00010}2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0016\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000f\n\u0005\u0008b\u0010\u0088\u0001\u001a\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000f\n\u0005\u0008\u008b\u0001\u0010c\u001a\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000e\n\u0004\u0008Z\u0010c\u001a\u0006\u0008\u008e\u0001\u0010\u008d\u0001R\u0019\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000e\n\u0004\u0008\\\u0010{\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u0017\u0010\u0093\u0001\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001R%\u00104\u001a\u0002038\u0000X\u0081\u0004\u00a2\u0006\u0017\n\u0005\u0008I\u0010\u0094\u0001\u0012\u0006\u0008\u0097\u0001\u0010\u0098\u0001\u001a\u0006\u0008\u0095\u0001\u0010\u0096\u0001R&\u0010\u009c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00108\u0016X\u0096\u0004\u00a2\u0006\u000f\n\u0005\u0008r\u0010\u0099\u0001\u001a\u0006\u0008\u009a\u0001\u0010\u009b\u0001R \u0010\u00a1\u0001\u001a\u00030\u009d\u00018@X\u0081\u0004\u00a2\u0006\u0010\u0012\u0006\u0008\u00a0\u0001\u0010\u0098\u0001\u001a\u0006\u0008\u009e\u0001\u0010\u009f\u0001R \u0010\u00a6\u0001\u001a\u00030\u00a2\u00018@X\u0081\u0004\u00a2\u0006\u0010\u0012\u0006\u0008\u00a5\u0001\u0010\u0098\u0001\u001a\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R\u0017\u0010\u00a9\u0001\u001a\u0002078VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001R\u0017\u0010\u00ab\u0001\u001a\u0002078VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00aa\u0001\u0010\u00a8\u0001R\u0017\u0010\u00ac\u0001\u001a\u0002078VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0091\u0001\u0010\u00a8\u0001R\u0017\u0010\u00ad\u0001\u001a\u0002078VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u008b\u0001\u0010\u00a8\u0001R\u0017\u0010\u00af\u0001\u001a\u0002078VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ae\u0001\u0010\u00a8\u0001R\u0017\u0010\u00b1\u0001\u001a\u0002078VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b0\u0001\u0010\u00a8\u0001R\u0017\u0010\u00b4\u0001\u001a\u00020#8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R\u0017\u0010\u00b6\u0001\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b5\u0001\u0010\u008d\u0001\u00a8\u0006\u00b7\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/text/c;",
        "Landroidx/compose/ui/text/o0;",
        "Landroidx/compose/ui/text/platform/h;",
        "paragraphIntrinsics",
        "",
        "maxLines",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "<init>",
        "(Landroidx/compose/ui/text/platform/h;IIJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "annotations",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/text/android/n1;",
        "",
        "Lc1/g;",
        "Y",
        "(Landroidx/compose/ui/text/android/n1;)[Lc1/g;",
        "Landroid/text/Spanned;",
        "Ljava/lang/Class;",
        "clazz",
        "",
        "d0",
        "(Landroid/text/Spanned;Ljava/lang/Class;)Z",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "",
        "e0",
        "(Landroidx/compose/ui/graphics/z1;)V",
        "alignment",
        "justificationMode",
        "Landroid/text/TextUtils$TruncateAt;",
        "ellipsize",
        "hyphens",
        "breakStrategy",
        "lineBreakStyle",
        "lineBreakWordStyle",
        "",
        "charSequence",
        "L",
        "(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)Landroidx/compose/ui/text/android/n1;",
        "",
        "vertical",
        "o",
        "(F)I",
        "Lo0/g;",
        "position",
        "k",
        "(J)I",
        "Lo0/j;",
        "rect",
        "Landroidx/compose/ui/text/f4;",
        "granularity",
        "Landroidx/compose/ui/text/j4;",
        "inclusionStrategy",
        "Landroidx/compose/ui/text/t4;",
        "u",
        "(Lo0/j;ILandroidx/compose/ui/text/j4;)J",
        "offset",
        "f",
        "(I)Lo0/j;",
        "range",
        "",
        "array",
        "arrayStart",
        "p",
        "(J[FI)V",
        "start",
        "end",
        "Landroidx/compose/ui/graphics/d4;",
        "A",
        "(II)Landroidx/compose/ui/graphics/d4;",
        "v",
        "i",
        "(I)J",
        "lineIndex",
        "c",
        "(I)F",
        "d",
        "h",
        "Q",
        "n",
        "R",
        "q",
        "a",
        "I",
        "l",
        "(I)I",
        "visibleEnd",
        "m",
        "(IZ)I",
        "x",
        "(I)Z",
        "T",
        "S",
        "F",
        "usePrimaryDirection",
        "B",
        "(IZ)F",
        "Landroidx/compose/ui/text/style/k;",
        "g",
        "(I)Landroidx/compose/ui/text/style/k;",
        "G",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/graphics/h5;",
        "shadow",
        "Landroidx/compose/ui/text/style/n;",
        "textDecoration",
        "J",
        "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V",
        "Landroidx/compose/ui/graphics/drawscope/i;",
        "drawStyle",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "w",
        "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "alpha",
        "D",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V",
        "Landroidx/compose/ui/text/platform/h;",
        "W",
        "()Landroidx/compose/ui/text/platform/h;",
        "b",
        "U",
        "()I",
        "V",
        "P",
        "()J",
        "e",
        "Landroidx/compose/ui/text/android/n1;",
        "layout",
        "Ljava/lang/CharSequence;",
        "N",
        "()Ljava/lang/CharSequence;",
        "O",
        "()V",
        "Ljava/util/List;",
        "H",
        "()Ljava/util/List;",
        "placeholderRects",
        "Ljava/util/Locale;",
        "Z",
        "()Ljava/util/Locale;",
        "a0",
        "textLocale",
        "Landroidx/compose/ui/text/platform/o;",
        "b0",
        "()Landroidx/compose/ui/text/platform/o;",
        "c0",
        "textPaint",
        "getWidth",
        "()F",
        "width",
        "getHeight",
        "height",
        "maxIntrinsicWidth",
        "minIntrinsicWidth",
        "j",
        "firstBaseline",
        "E",
        "lastBaseline",
        "z",
        "()Z",
        "didExceedMaxLines",
        "y",
        "lineCount",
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
        "SMAP\nAndroidParagraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,725:1\n118#2,4:726\n118#2,4:730\n118#2,4:752\n118#2,4:757\n118#2,4:761\n33#3:734\n33#3:738\n33#3:765\n53#4,3:735\n53#4,3:739\n70#4:747\n60#4:750\n53#4,3:766\n11228#5:742\n11563#5,3:743\n69#6:746\n65#6:749\n23#7:748\n23#7:751\n1#8:756\n*S KotlinDebug\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n*L\n140#1:726,4\n144#1:730,4\n404#1:752,4\n445#1:757,4\n455#1:761,4\n256#1:734\n260#1:738\n584#1:765\n256#1:735,3\n260#1:739,3\n376#1:747\n377#1:750\n584#1:766,3\n300#1:742\n300#1:743,3\n376#1:746\n377#1:749\n376#1:748\n377#1:751\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/text/platform/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:I

.field private final d:J

.field private final e:Landroidx/compose/ui/text/android/n1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Ljava/lang/CharSequence;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lo0/j;",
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

.method private constructor <init>(Landroidx/compose/ui/text/platform/h;IIJ)V
    .locals 19

    .prologue
    move-object/from16 v0, p0

    move/from16 v4, p2

    move/from16 v12, p3

    const/4 v14, 0x0

    const/4 v15, 0x1

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v1, p1

    .line 4
    iput-object v1, v0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 5
    iput v4, v0, Landroidx/compose/ui/text/c;->b:I

    .line 6
    iput v12, v0, Landroidx/compose/ui/text/c;->c:I

    move-wide/from16 v2, p4

    .line 7
    iput-wide v2, v0, Landroidx/compose/ui/text/c;->d:J

    .line 8
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/c;->q(J)I

    move-result v5

    if-nez v5, :cond_0

    invoke-static {v2, v3}, Landroidx/compose/ui/unit/c;->r(J)I

    move-result v5

    if-nez v5, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    const-string v5, "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."

    .line 10
    invoke-static {v5}, Lz0/a;->e(Ljava/lang/String;)V

    :goto_0
    if-lt v4, v15, :cond_1

    goto :goto_1

    .line 11
    :cond_1
    const-string v5, "maxLines should be greater than 0"

    .line 12
    invoke-static {v5}, Lz0/a;->e(Ljava/lang/String;)V

    .line 13
    :goto_1
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->l()Landroidx/compose/ui/text/v4;

    move-result-object v5

    .line 14
    sget-object v6, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result v6

    if-ne v12, v6, :cond_2

    move v6, v15

    goto :goto_2

    :cond_2
    move v6, v14

    .line 16
    :goto_2
    invoke-static {v5, v6}, Landroidx/compose/ui/text/d;->c(Landroidx/compose/ui/text/v4;Z)Z

    move-result v6

    if-eqz v6, :cond_3

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->g()Ljava/lang/CharSequence;

    move-result-object v6

    invoke-static {v6}, Landroidx/compose/ui/text/d;->a(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v6

    goto :goto_3

    .line 18
    :cond_3
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->g()Ljava/lang/CharSequence;

    move-result-object v6

    .line 19
    :goto_3
    iput-object v6, v0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 20
    invoke-virtual {v5}, Landroidx/compose/ui/text/v4;->R()I

    move-result v7

    invoke-static {v7}, Landroidx/compose/ui/text/d;->d(I)I

    move-result v7

    .line 21
    invoke-virtual {v5}, Landroidx/compose/ui/text/v4;->R()I

    move-result v8

    .line 22
    sget-object v9, Landroidx/compose/ui/text/style/l;->b:Landroidx/compose/ui/text/style/l$a;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/text/style/l;->c()I

    move-result v9

    if-ne v8, v9, :cond_4

    move v2, v15

    goto :goto_4

    :cond_4
    move v2, v14

    .line 24
    :goto_4
    invoke-virtual {v5}, Landroidx/compose/ui/text/v4;->L()Landroidx/compose/ui/text/u0;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/compose/ui/text/u0;->m()I

    move-result v3

    invoke-static {v3}, Landroidx/compose/ui/text/d;->f(I)I

    move-result v3

    .line 25
    invoke-virtual {v5}, Landroidx/compose/ui/text/v4;->H()I

    move-result v8

    invoke-static {v8}, Landroidx/compose/ui/text/style/g;->l(I)I

    move-result v8

    invoke-static {v8}, Landroidx/compose/ui/text/d;->e(I)I

    move-result v8

    .line 26
    invoke-virtual {v5}, Landroidx/compose/ui/text/v4;->H()I

    move-result v9

    .line 27
    invoke-static {v9}, Landroidx/compose/ui/text/style/i;->c(I)I

    move-result v9

    .line 28
    invoke-static {v9}, Landroidx/compose/ui/text/d;->g(I)I

    move-result v9

    .line 29
    invoke-virtual {v5}, Landroidx/compose/ui/text/v4;->H()I

    move-result v10

    .line 30
    invoke-static {v10}, Landroidx/compose/ui/text/style/i;->d(I)I

    move-result v10

    .line 31
    invoke-static {v10}, Landroidx/compose/ui/text/d;->h(I)I

    move-result v10

    .line 32
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result v11

    const/16 v16, 0x0

    if-ne v12, v11, :cond_5

    .line 33
    sget-object v11, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    goto :goto_5

    .line 34
    :cond_5
    invoke-static {}, Landroidx/compose/ui/text/style/z;->c()I

    move-result v11

    if-ne v12, v11, :cond_6

    .line 35
    sget-object v11, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    goto :goto_5

    .line 36
    :cond_6
    invoke-static {}, Landroidx/compose/ui/text/style/z;->d()I

    move-result v11

    if-ne v12, v11, :cond_7

    .line 37
    sget-object v11, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    goto :goto_5

    :cond_7
    move-object/from16 v11, v16

    :goto_5
    const/16 v17, 0x0

    move v1, v7

    move v7, v9

    const/4 v9, 0x0

    move-object/from16 v18, v6

    move v6, v8

    move v8, v10

    const/16 v10, 0x100

    move-object v13, v5

    move v5, v3

    move-object v3, v11

    move-object/from16 v11, v17

    move-object/from16 v17, v13

    move-object/from16 v13, v18

    const/16 v18, 0x2

    .line 38
    invoke-static/range {v0 .. v11}, Landroidx/compose/ui/text/c;->M(Landroidx/compose/ui/text/c;IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;ILjava/lang/Object;)Landroidx/compose/ui/text/android/n1;

    move-result-object v9

    .line 39
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x23

    if-ge v0, v4, :cond_8

    .line 40
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/graphics/Paint;->getLetterSpacing()F

    move-result v0

    const/4 v4, 0x0

    cmpg-float v0, v0, v4

    if-nez v0, :cond_9

    :cond_8
    move/from16 v4, p2

    goto :goto_7

    .line 42
    :cond_9
    invoke-static {}, Landroidx/compose/ui/text/style/z;->d()I

    move-result v0

    if-ne v12, v0, :cond_a

    goto :goto_6

    .line 43
    :cond_a
    invoke-static {}, Landroidx/compose/ui/text/style/z;->c()I

    move-result v0

    if-ne v12, v0, :cond_8

    .line 44
    :goto_6
    invoke-virtual {v9, v14}, Landroidx/compose/ui/text/android/n1;->t(I)I

    move-result v0

    if-lez v0, :cond_8

    .line 45
    invoke-virtual {v9, v14}, Landroidx/compose/ui/text/android/n1;->u(I)I

    move-result v0

    .line 46
    invoke-virtual {v9, v14}, Landroidx/compose/ui/text/android/n1;->t(I)I

    move-result v4

    add-int/2addr v4, v0

    .line 47
    invoke-interface {v13, v14, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    .line 48
    invoke-interface {v13}, Ljava/lang/CharSequence;->length()I

    move-result v9

    invoke-interface {v13, v4, v9}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v4

    const/4 v9, 0x3

    new-array v9, v9, [Ljava/lang/CharSequence;

    aput-object v0, v9, v14

    const-string v0, "\u2026"

    aput-object v0, v9, v15

    aput-object v4, v9, v18

    .line 49
    invoke-static {v9}, Landroid/text/TextUtils;->concat([Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    move-object/from16 v0, p0

    move/from16 v4, p2

    .line 50
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/text/c;->L(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)Landroidx/compose/ui/text/android/n1;

    move-result-object v9

    .line 51
    :goto_7
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result v0

    if-ne v12, v0, :cond_d

    .line 52
    invoke-virtual {v9}, Landroidx/compose/ui/text/android/n1;->h()I

    move-result v0

    invoke-static/range {p4 .. p5}, Landroidx/compose/ui/unit/c;->o(J)I

    move-result v10

    if-le v0, v10, :cond_d

    if-le v4, v15, :cond_d

    .line 53
    invoke-static/range {p4 .. p5}, Landroidx/compose/ui/unit/c;->o(J)I

    move-result v0

    invoke-static {v9, v0}, Landroidx/compose/ui/text/d;->b(Landroidx/compose/ui/text/android/n1;I)I

    move-result v0

    if-ltz v0, :cond_c

    if-eq v0, v4, :cond_c

    if-ge v0, v15, :cond_b

    move v4, v15

    goto :goto_8

    :cond_b
    move v4, v0

    :goto_8
    const/4 v11, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x100

    move-object/from16 v0, p0

    .line 54
    invoke-static/range {v0 .. v11}, Landroidx/compose/ui/text/c;->M(Landroidx/compose/ui/text/c;IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;ILjava/lang/Object;)Landroidx/compose/ui/text/android/n1;

    move-result-object v9

    goto :goto_9

    :cond_c
    move-object/from16 v0, p0

    .line 55
    :goto_9
    iput-object v9, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    goto :goto_a

    :cond_d
    move-object/from16 v0, p0

    .line 56
    iput-object v9, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 57
    :goto_a
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    move-result-object v1

    .line 58
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/text/v4;->s()Landroidx/compose/ui/graphics/x1;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/text/c;->getWidth()F

    move-result v3

    invoke-virtual {v0}, Landroidx/compose/ui/text/c;->getHeight()F

    move-result v4

    .line 59
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v5, v3

    .line 60
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v3, v3

    const/16 v7, 0x20

    shl-long/2addr v5, v7

    const-wide v8, 0xffffffffL

    and-long/2addr v3, v8

    or-long/2addr v3, v5

    .line 61
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/text/v4;->p()F

    move-result v5

    invoke-virtual {v1, v2, v3, v4, v5}, Landroidx/compose/ui/text/platform/o;->n(Landroidx/compose/ui/graphics/x1;JF)V

    .line 62
    iget-object v1, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-direct {v0, v1}, Landroidx/compose/ui/text/c;->Y(Landroidx/compose/ui/text/android/n1;)[Lc1/g;

    move-result-object v1

    if-eqz v1, :cond_e

    .line 63
    array-length v2, v1

    move v3, v14

    :goto_b
    if-ge v3, v2, :cond_e

    aget-object v4, v1, v3

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/text/c;->getWidth()F

    move-result v5

    invoke-virtual {v0}, Landroidx/compose/ui/text/c;->getHeight()F

    move-result v6

    .line 65
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v10, v5

    .line 66
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v5, v5

    shl-long/2addr v10, v7

    and-long/2addr v5, v8

    or-long/2addr v5, v10

    .line 67
    invoke-virtual {v4, v5, v6}, Lc1/g;->e(J)V

    add-int/2addr v3, v15

    goto :goto_b

    .line 68
    :cond_e
    iget-object v1, v0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 69
    instance-of v2, v1, Landroid/text/Spanned;

    if-nez v2, :cond_f

    .line 70
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    goto/16 :goto_1a

    .line 71
    :cond_f
    move-object v2, v1

    check-cast v2, Landroid/text/Spanned;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const-class v3, Ly0/j;

    invoke-interface {v2, v14, v1, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v1

    .line 72
    new-instance v3, Ljava/util/ArrayList;

    array-length v4, v1

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 73
    array-length v4, v1

    move v5, v14

    :goto_c
    if-ge v5, v4, :cond_19

    aget-object v6, v1, v5

    .line 74
    check-cast v6, Ly0/j;

    .line 75
    invoke-interface {v2, v6}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v7

    .line 76
    invoke-interface {v2, v6}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v8

    .line 77
    iget-object v9, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v9, v7}, Landroidx/compose/ui/text/android/n1;->w(I)I

    move-result v9

    .line 78
    iget v10, v0, Landroidx/compose/ui/text/c;->b:I

    if-lt v9, v10, :cond_10

    move v10, v15

    goto :goto_d

    :cond_10
    move v10, v14

    .line 79
    :goto_d
    iget-object v11, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v11, v9}, Landroidx/compose/ui/text/android/n1;->t(I)I

    move-result v11

    if-lez v11, :cond_11

    .line 80
    iget-object v11, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v11, v9}, Landroidx/compose/ui/text/android/n1;->B(I)I

    move-result v11

    iget-object v12, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v12, v9}, Landroidx/compose/ui/text/android/n1;->u(I)I

    move-result v12

    add-int/2addr v12, v11

    if-le v8, v12, :cond_11

    move v11, v15

    goto :goto_e

    :cond_11
    move v11, v14

    .line 81
    :goto_e
    iget-object v12, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v12, v9}, Landroidx/compose/ui/text/android/n1;->v(I)I

    move-result v12

    if-le v8, v12, :cond_12

    move v8, v15

    goto :goto_f

    :cond_12
    move v8, v14

    :goto_f
    if-nez v11, :cond_13

    if-nez v8, :cond_13

    if-eqz v10, :cond_14

    :cond_13
    move/from16 v11, v18

    goto/16 :goto_18

    .line 82
    :cond_14
    iget-object v8, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v8, v9}, Landroidx/compose/ui/text/android/n1;->I(I)I

    move-result v8

    if-ne v8, v15, :cond_15

    move v8, v15

    goto :goto_10

    :cond_15
    move v8, v14

    .line 83
    :goto_10
    iget-object v10, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v10, v7}, Landroidx/compose/ui/text/android/n1;->W(I)Z

    move-result v10

    if-eqz v8, :cond_16

    if-nez v10, :cond_16

    .line 84
    iget-object v8, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v8, v7, v14}, Landroidx/compose/ui/text/android/n1;->J(IZ)F

    move-result v7

    .line 85
    invoke-virtual {v6}, Ly0/j;->d()I

    move-result v8

    :goto_11
    int-to-float v8, v8

    add-float/2addr v8, v7

    goto :goto_13

    :cond_16
    if-eqz v8, :cond_17

    if-eqz v10, :cond_17

    .line 86
    iget-object v8, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v8, v7, v14}, Landroidx/compose/ui/text/android/n1;->M(IZ)F

    move-result v8

    .line 87
    invoke-virtual {v6}, Ly0/j;->d()I

    move-result v7

    :goto_12
    int-to-float v7, v7

    sub-float v7, v8, v7

    goto :goto_13

    :cond_17
    if-eqz v10, :cond_18

    .line 88
    iget-object v8, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v8, v7, v14}, Landroidx/compose/ui/text/android/n1;->J(IZ)F

    move-result v8

    .line 89
    invoke-virtual {v6}, Ly0/j;->d()I

    move-result v7

    goto :goto_12

    .line 90
    :cond_18
    iget-object v8, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    invoke-virtual {v8, v7, v14}, Landroidx/compose/ui/text/android/n1;->M(IZ)F

    move-result v7

    .line 91
    invoke-virtual {v6}, Ly0/j;->d()I

    move-result v8

    goto :goto_11

    .line 92
    :goto_13
    iget-object v10, v0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 93
    invoke-virtual {v6}, Ly0/j;->c()I

    move-result v11

    packed-switch v11, :pswitch_data_0

    .line 94
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "unexpected verticalAlignment"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 95
    :pswitch_0
    invoke-virtual {v6}, Ly0/j;->a()Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v11

    .line 96
    iget v12, v11, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    iget v11, v11, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    add-int/2addr v12, v11

    invoke-virtual {v6}, Ly0/j;->b()I

    move-result v11

    sub-int/2addr v12, v11

    div-int/lit8 v12, v12, 0x2

    int-to-float v11, v12

    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->p(I)F

    move-result v9

    :goto_14
    add-float/2addr v9, v11

    :goto_15
    move/from16 v11, v18

    goto :goto_17

    .line 97
    :pswitch_1
    invoke-virtual {v6}, Ly0/j;->a()Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v11

    iget v11, v11, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    int-to-float v11, v11

    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->p(I)F

    move-result v9

    add-float/2addr v9, v11

    invoke-virtual {v6}, Ly0/j;->b()I

    move-result v10

    int-to-float v10, v10

    sub-float/2addr v9, v10

    goto :goto_15

    .line 98
    :pswitch_2
    invoke-virtual {v6}, Ly0/j;->a()Landroid/graphics/Paint$FontMetricsInt;

    move-result-object v11

    iget v11, v11, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    int-to-float v11, v11

    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->p(I)F

    move-result v9

    goto :goto_14

    .line 99
    :pswitch_3
    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->C(I)F

    move-result v11

    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->q(I)F

    move-result v9

    add-float/2addr v9, v11

    invoke-virtual {v6}, Ly0/j;->b()I

    move-result v10

    int-to-float v10, v10

    sub-float/2addr v9, v10

    move/from16 v11, v18

    int-to-float v10, v11

    div-float/2addr v9, v10

    goto :goto_17

    :pswitch_4
    move/from16 v11, v18

    .line 100
    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->q(I)F

    move-result v9

    invoke-virtual {v6}, Ly0/j;->b()I

    move-result v10

    :goto_16
    int-to-float v10, v10

    sub-float/2addr v9, v10

    goto :goto_17

    :pswitch_5
    move/from16 v11, v18

    .line 101
    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->C(I)F

    move-result v9

    goto :goto_17

    :pswitch_6
    move/from16 v11, v18

    .line 102
    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/android/n1;->p(I)F

    move-result v9

    invoke-virtual {v6}, Ly0/j;->b()I

    move-result v10

    goto :goto_16

    .line 103
    :goto_17
    invoke-virtual {v6}, Ly0/j;->b()I

    move-result v6

    int-to-float v6, v6

    add-float/2addr v6, v9

    .line 104
    new-instance v10, Lo0/j;

    invoke-direct {v10, v7, v9, v8, v6}, Lo0/j;-><init>(FFFF)V

    goto :goto_19

    :goto_18
    move-object/from16 v10, v16

    .line 105
    :goto_19
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/2addr v5, v15

    move/from16 v18, v11

    goto/16 :goto_c

    :cond_19
    move-object v1, v3

    .line 106
    :goto_1a
    iput-object v1, v0, Landroidx/compose/ui/text/c;->g:Ljava/util/List;

    return-void

    .line 93
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/platform/h;IIJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/ui/text/c;-><init>(Landroidx/compose/ui/text/platform/h;IIJ)V

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;IIJ",
            "Landroidx/compose/ui/text/font/y$b;",
            "Landroidx/compose/ui/unit/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 107
    new-instance v0, Landroidx/compose/ui/text/platform/h;

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v5, p9

    move-object/from16 v6, p10

    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/platform/h;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V

    move v2, p5

    move v3, p6

    move-wide v4, p7

    move-object v1, v0

    move-object v0, p0

    .line 108
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/c;-><init>(Landroidx/compose/ui/text/platform/h;IIJ)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct/range {p0 .. p10}, Landroidx/compose/ui/text/c;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;)V

    return-void
.end method

.method public static synthetic K(Landroidx/compose/ui/text/j4;Landroid/graphics/RectF;Landroid/graphics/RectF;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/text/c;->X(Landroidx/compose/ui/text/j4;Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final L(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)Landroidx/compose/ui/text/android/n1;
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/c;->getWidth()F

    .line 6
    move-result v3

    .line 7
    iget-object v1, v0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 12
    move-result-object v4

    .line 13
    iget-object v1, v0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 15
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->n()I

    .line 18
    move-result v7

    .line 19
    iget-object v1, v0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->j()Landroidx/compose/ui/text/android/l0;

    .line 24
    move-result-object v20

    .line 25
    iget-object v1, v0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 27
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->l()Landroidx/compose/ui/text/v4;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Landroidx/compose/ui/text/platform/f;->b(Landroidx/compose/ui/text/v4;)Z

    .line 34
    move-result v10

    .line 35
    new-instance v1, Landroidx/compose/ui/text/android/n1;

    .line 37
    const v21, 0x30080

    .line 40
    const/16 v22, 0x0

    .line 42
    const/high16 v8, 0x3f800000    # 1.0f

    .line 44
    const/4 v9, 0x0

    .line 45
    const/4 v11, 0x1

    .line 46
    const/16 v18, 0x0

    .line 48
    const/16 v19, 0x0

    .line 50
    move/from16 v5, p1

    .line 52
    move/from16 v17, p2

    .line 54
    move-object/from16 v6, p3

    .line 56
    move/from16 v12, p4

    .line 58
    move/from16 v16, p5

    .line 60
    move/from16 v13, p6

    .line 62
    move/from16 v14, p7

    .line 64
    move/from16 v15, p8

    .line 66
    move-object/from16 v2, p9

    .line 68
    invoke-direct/range {v1 .. v22}, Landroidx/compose/ui/text/android/n1;-><init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 71
    return-object v1
.end method

.method static synthetic M(Landroidx/compose/ui/text/c;IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;ILjava/lang/Object;)Landroidx/compose/ui/text/android/n1;
    .locals 11

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit16 v0, v0, 0x100

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 9
    move-object v10, v0

    .line 10
    :goto_0
    move-object v1, p0

    .line 11
    move v2, p1

    .line 12
    move v3, p2

    .line 13
    move-object v4, p3

    .line 14
    move v5, p4

    .line 15
    move/from16 v6, p5

    .line 17
    move/from16 v7, p6

    .line 19
    move/from16 v8, p7

    .line 21
    move/from16 v9, p8

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move-object/from16 v10, p9

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    invoke-direct/range {v1 .. v10}, Landroidx/compose/ui/text/c;->L(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)Landroidx/compose/ui/text/android/n1;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static synthetic O()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final X(Landroidx/compose/ui/text/j4;Landroid/graphics/RectF;Landroid/graphics/RectF;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/graphics/v4;->f(Landroid/graphics/RectF;)Lo0/j;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Landroidx/compose/ui/graphics/v4;->f(Landroid/graphics/RectF;)Lo0/j;

    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/text/j4;->a(Lo0/j;Lo0/j;)Z

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final Y(Landroidx/compose/ui/text/android/n1;)[Lc1/g;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/n1;->P()Ljava/lang/CharSequence;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/text/Spanned;

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return-object v1

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/n1;->P()Ljava/lang/CharSequence;

    .line 14
    move-result-object v0

    .line 15
    const-string v2, "null cannot be cast to non-null type android.text.Spanned"

    .line 17
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    check-cast v0, Landroid/text/Spanned;

    .line 22
    const-class v3, Lc1/g;

    .line 24
    invoke-direct {p0, v0, v3}, Landroidx/compose/ui/text/c;->d0(Landroid/text/Spanned;Ljava/lang/Class;)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 30
    return-object v1

    .line 31
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/n1;->P()Ljava/lang/CharSequence;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    check-cast v0, Landroid/text/Spanned;

    .line 40
    invoke-virtual {p1}, Landroidx/compose/ui/text/android/n1;->P()Ljava/lang/CharSequence;

    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 47
    move-result p1

    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-interface {v0, v1, p1, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    check-cast p1, [Lc1/g;

    .line 55
    return-object p1
.end method

.method public static synthetic a0()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic c0()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final d0(Landroid/text/Spanned;Ljava/lang/Class;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/text/Spanned;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-interface {p1, v1, v0, p2}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    .line 9
    move-result p2

    .line 10
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 13
    move-result p1

    .line 14
    if-eq p2, p1, :cond_0

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method private final e0(Landroidx/compose/ui/graphics/z1;)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/n1;->f()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 16
    invoke-virtual {p0}, Landroidx/compose/ui/text/c;->getWidth()F

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/text/c;->getHeight()F

    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p1, v2, v2, v0, v1}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 28
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->X(Landroid/graphics/Canvas;)V

    .line 33
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/n1;->f()Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 41
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 44
    :cond_1
    return-void
.end method


# virtual methods
.method public A(II)Landroidx/compose/ui/graphics/d4;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    if-gt p1, p2, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 10
    move-result v0

    .line 11
    if-gt p2, v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-nez v0, :cond_1

    .line 18
    const-string v0, "start("

    .line 20
    const-string v1, ") or end("

    .line 22
    const-string v2, ") is out of range [0.."

    .line 24
    invoke-static {v0, p1, v1, p2, v2}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 30
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    const-string v1, "], or start > end!"

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lz0/a;->e(Ljava/lang/String;)V

    .line 49
    :cond_1
    new-instance v0, Landroid/graphics/Path;

    .line 51
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 54
    iget-object v1, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 56
    invoke-virtual {v1, p1, p2, v0}, Landroidx/compose/ui/text/android/n1;->O(IILandroid/graphics/Path;)V

    .line 59
    new-instance p1, Landroidx/compose/ui/graphics/v0;

    .line 61
    invoke-direct {p1, v0}, Landroidx/compose/ui/graphics/v0;-><init>(Landroid/graphics/Path;)V

    .line 64
    return-object p1
.end method

.method public B(IZ)F
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 6
    iget-object p2, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 8
    invoke-static {p2, p1, v2, v1, v0}, Landroidx/compose/ui/text/android/n1;->K(Landroidx/compose/ui/text/android/n1;IZILjava/lang/Object;)F

    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object p2, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 15
    invoke-static {p2, p1, v2, v1, v0}, Landroidx/compose/ui/text/android/n1;->N(Landroidx/compose/ui/text/android/n1;IZILjava/lang/Object;)F

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public D(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/o;->c()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/text/c;->getWidth()F

    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/text/c;->getHeight()F

    .line 24
    move-result v3

    .line 25
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    move-result v2

    .line 29
    int-to-long v4, v2

    .line 30
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    move-result v2

    .line 34
    int-to-long v2, v2

    .line 35
    const/16 v6, 0x20

    .line 37
    shl-long/2addr v4, v6

    .line 38
    const-wide v6, 0xffffffffL

    .line 43
    and-long/2addr v2, v6

    .line 44
    or-long/2addr v2, v4

    .line 45
    invoke-virtual {v1, p2, v2, v3, p3}, Landroidx/compose/ui/text/platform/o;->n(Landroidx/compose/ui/graphics/x1;JF)V

    .line 48
    invoke-virtual {v1, p4}, Landroidx/compose/ui/text/platform/o;->u(Landroidx/compose/ui/graphics/h5;)V

    .line 51
    invoke-virtual {v1, p5}, Landroidx/compose/ui/text/platform/o;->w(Landroidx/compose/ui/text/style/n;)V

    .line 54
    invoke-virtual {v1, p6}, Landroidx/compose/ui/text/platform/o;->s(Landroidx/compose/ui/graphics/drawscope/i;)V

    .line 57
    invoke-virtual {v1, p7}, Landroidx/compose/ui/text/platform/o;->l(I)V

    .line 60
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/c;->e0(Landroidx/compose/ui/graphics/z1;)V

    .line 63
    iget-object p1, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 65
    invoke-virtual {p1}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/platform/o;->l(I)V

    .line 72
    return-void
.end method

.method public E()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/n1;->r()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 11
    invoke-virtual {v1, v0}, Landroidx/compose/ui/text/android/n1;->p(I)F

    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public F(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->w(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public G(I)Landroidx/compose/ui/text/style/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->W(I)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    sget-object p1, Landroidx/compose/ui/text/style/k;->Rtl:Landroidx/compose/ui/text/style/k;

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Landroidx/compose/ui/text/style/k;->Ltr:Landroidx/compose/ui/text/style/k;

    .line 14
    return-object p1
.end method

.method public H()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->g:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public I(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->E(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p2, p3}, Landroidx/compose/ui/text/platform/o;->r(J)V

    .line 10
    invoke-virtual {v0, p4}, Landroidx/compose/ui/text/platform/o;->u(Landroidx/compose/ui/graphics/h5;)V

    .line 13
    invoke-virtual {v0, p5}, Landroidx/compose/ui/text/platform/o;->w(Landroidx/compose/ui/text/style/n;)V

    .line 16
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/c;->e0(Landroidx/compose/ui/graphics/z1;)V

    .line 19
    return-void
.end method

.method public final N()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 3
    return-object v0
.end method

.method public final P()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/text/c;->d:J

    .line 3
    return-wide v0
.end method

.method public final Q(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->o(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final R(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->s(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final S(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->t(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final T(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->u(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final U()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/c;->b:I

    .line 3
    return v0
.end method

.method public final V()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/c;->c:I

    .line 3
    return v0
.end method

.method public final W()Landroidx/compose/ui/text/platform/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    return-object v0
.end method

.method public final Z()Ljava/util/Locale;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/graphics/Paint;->getTextLocale()Ljava/util/Locale;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public a(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->y(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/h;->b()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final b0()Landroidx/compose/ui/text/platform/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->z(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->A(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/h;->e()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f(I)Lo0/j;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget-object v1, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 6
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 9
    move-result v1

    .line 10
    if-ge p1, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    :cond_0
    if-nez v0, :cond_1

    .line 15
    const-string v0, "offset("

    .line 17
    const-string v1, ") is out of bounds [0,"

    .line 19
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 25
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    const/16 v1, 0x29

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lz0/a;->e(Ljava/lang/String;)V

    .line 44
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 46
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->e(I)Landroid/graphics/RectF;

    .line 49
    move-result-object p1

    .line 50
    new-instance v0, Lo0/j;

    .line 52
    iget v1, p1, Landroid/graphics/RectF;->left:F

    .line 54
    iget v2, p1, Landroid/graphics/RectF;->top:F

    .line 56
    iget v3, p1, Landroid/graphics/RectF;->right:F

    .line 58
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 60
    invoke-direct {v0, v1, v2, v3, p1}, Lo0/j;-><init>(FFFF)V

    .line 63
    return-object v0
.end method

.method public g(I)Landroidx/compose/ui/text/style/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->w(I)I

    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->I(I)I

    .line 12
    move-result p1

    .line 13
    const/4 v0, 0x1

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    sget-object p1, Landroidx/compose/ui/text/style/k;->Ltr:Landroidx/compose/ui/text/style/k;

    .line 18
    return-object p1

    .line 19
    :cond_0
    sget-object p1, Landroidx/compose/ui/text/style/k;->Rtl:Landroidx/compose/ui/text/style/k;

    .line 21
    return-object p1
.end method

.method public getHeight()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/n1;->h()I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    return v0
.end method

.method public getWidth()F
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/text/c;->d:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    return v0
.end method

.method public h(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->C(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public i(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/n1;->T()Landroidx/compose/ui/text/android/selection/i;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Landroidx/compose/ui/text/android/selection/h;->b(Landroidx/compose/ui/text/android/selection/i;I)I

    .line 10
    move-result v1

    .line 11
    invoke-static {v0, p1}, Landroidx/compose/ui/text/android/selection/h;->a(Landroidx/compose/ui/text/android/selection/i;I)I

    .line 14
    move-result p1

    .line 15
    invoke-static {v1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method

.method public j()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/android/n1;->p(I)F

    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public k(J)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    const-wide v1, 0xffffffffL

    .line 8
    and-long/2addr v1, p1

    .line 9
    long-to-int v1, v1

    .line 10
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    move-result v1

    .line 14
    float-to-int v1, v1

    .line 15
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/android/n1;->x(I)I

    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 21
    const/16 v2, 0x20

    .line 23
    shr-long/2addr p1, v2

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    move-result p1

    .line 29
    invoke-virtual {v1, v0, p1}, Landroidx/compose/ui/text/android/n1;->H(IF)I

    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public l(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->B(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m(IZ)I
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-object p2, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 5
    invoke-virtual {p2, p1}, Landroidx/compose/ui/text/android/n1;->D(I)I

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object p2, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 12
    invoke-virtual {p2, p1}, Landroidx/compose/ui/text/android/n1;->v(I)I

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public n(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->p(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public o(F)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    float-to-int p1, p1

    .line 4
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->x(I)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public p(J[FI)V
    .locals 2
    .param p3    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 6
    move-result v1

    .line 7
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, v1, p1, p3, p4}, Landroidx/compose/ui/text/android/n1;->a(II[FI)V

    .line 14
    return-void
.end method

.method public q(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->q(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public u(Lo0/j;ILandroidx/compose/ui/text/j4;)J
    .locals 2
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/text/j4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/graphics/v4;->c(Lo0/j;)Landroid/graphics/RectF;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p2}, Landroidx/compose/ui/text/d;->i(I)I

    .line 10
    move-result p2

    .line 11
    new-instance v1, Landroidx/compose/ui/text/b;

    .line 13
    invoke-direct {v1, p3}, Landroidx/compose/ui/text/b;-><init>(Landroidx/compose/ui/text/j4;)V

    .line 16
    invoke-virtual {v0, p1, p2, v1}, Landroidx/compose/ui/text/android/n1;->L(Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I

    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 22
    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 30
    move-result-wide p1

    .line 31
    return-wide p1

    .line 32
    :cond_0
    const/4 p2, 0x0

    .line 33
    aget p2, p1, p2

    .line 35
    const/4 p3, 0x1

    .line 36
    aget p1, p1, p3

    .line 38
    invoke-static {p2, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 41
    move-result-wide p1

    .line 42
    return-wide p1
.end method

.method public v(I)Lo0/j;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget-object v1, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 6
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 9
    move-result v1

    .line 10
    if-gt p1, v1, :cond_0

    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v0

    .line 15
    :goto_0
    if-nez v1, :cond_1

    .line 17
    const-string v1, "offset("

    .line 19
    const-string v2, ") is out of bounds [0,"

    .line 21
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Landroidx/compose/ui/text/c;->f:Ljava/lang/CharSequence;

    .line 27
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 30
    move-result v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    const/16 v2, 0x5d

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lz0/a;->e(Ljava/lang/String;)V

    .line 46
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 48
    const/4 v2, 0x2

    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-static {v1, p1, v0, v2, v3}, Landroidx/compose/ui/text/android/n1;->K(Landroidx/compose/ui/text/android/n1;IZILjava/lang/Object;)F

    .line 53
    move-result v0

    .line 54
    iget-object v1, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 56
    invoke-virtual {v1, p1}, Landroidx/compose/ui/text/android/n1;->w(I)I

    .line 59
    move-result p1

    .line 60
    new-instance v1, Lo0/j;

    .line 62
    iget-object v2, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 64
    invoke-virtual {v2, p1}, Landroidx/compose/ui/text/android/n1;->C(I)F

    .line 67
    move-result v2

    .line 68
    iget-object v3, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 70
    invoke-virtual {v3, p1}, Landroidx/compose/ui/text/android/n1;->q(I)F

    .line 73
    move-result p1

    .line 74
    invoke-direct {v1, v0, v2, v0, p1}, Lo0/j;-><init>(FFFF)V

    .line 77
    return-object v1
.end method

.method public w(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/platform/o;->c()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, p2, p3}, Landroidx/compose/ui/text/platform/o;->r(J)V

    .line 20
    invoke-virtual {v1, p4}, Landroidx/compose/ui/text/platform/o;->u(Landroidx/compose/ui/graphics/h5;)V

    .line 23
    invoke-virtual {v1, p5}, Landroidx/compose/ui/text/platform/o;->w(Landroidx/compose/ui/text/style/n;)V

    .line 26
    invoke-virtual {v1, p6}, Landroidx/compose/ui/text/platform/o;->s(Landroidx/compose/ui/graphics/drawscope/i;)V

    .line 29
    invoke-virtual {v1, p7}, Landroidx/compose/ui/text/platform/o;->l(I)V

    .line 32
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/c;->e0(Landroidx/compose/ui/graphics/z1;)V

    .line 35
    iget-object p1, p0, Landroidx/compose/ui/text/c;->a:Landroidx/compose/ui/text/platform/h;

    .line 37
    invoke-virtual {p1}, Landroidx/compose/ui/text/platform/h;->o()Landroidx/compose/ui/text/platform/o;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/platform/o;->l(I)V

    .line 44
    return-void
.end method

.method public x(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/android/n1;->V(I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public y()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/n1;->r()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/c;->e:Landroidx/compose/ui/text/android/n1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/android/n1;->f()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method
