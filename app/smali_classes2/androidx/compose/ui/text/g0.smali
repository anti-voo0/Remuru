.class public final Landroidx/compose/ui/text/g0;
.super Ljava/lang/Object;
.source "MultiParagraph.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1227:1\n118#2,4:1228\n118#2,4:1261\n118#2,4:1268\n118#2,4:1272\n118#2,4:1276\n530#3,2:1232\n35#3,3:1234\n532#3:1237\n151#3,2:1239\n35#3,5:1241\n153#3:1246\n533#3,2:1247\n39#3:1249\n535#3:1250\n35#3,5:1251\n35#3,5:1256\n1#4:1238\n69#5:1265\n70#6:1266\n23#7:1267\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n*L\n389#1:1228,4\n522#1:1261,4\n988#1:1268,4\n994#1:1272,4\n1000#1:1276,4\n455#1:1232,2\n455#1:1234,3\n455#1:1237\n456#1:1239,2\n456#1:1241,5\n456#1:1246\n455#1:1247,2\n455#1:1249\n455#1:1250\n483#1:1251,5\n500#1:1256,5\n564#1:1265\n564#1:1266\n564#1:1267\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00da\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0014\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008.\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u00002\u00020\u0001B-\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bB[\u0008\u0017\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0014\u0008\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0018B[\u0008\u0017\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0014\u0008\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u001bB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008\n\u0010 B-\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010!B[\u0008\u0017\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0014\u0008\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\"B[\u0008\u0016\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0014\u0008\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008\n\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008(\u0010\'J\u0017\u0010*\u001a\u00020%2\u0006\u0010)\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008*\u0010\'J9\u00103\u001a\u00020%2\u0006\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010.\u001a\u00020-2\n\u0008\u0002\u00100\u001a\u0004\u0018\u00010/2\n\u0008\u0002\u00102\u001a\u0004\u0018\u000101H\u0007\u00a2\u0006\u0004\u00083\u00104JM\u00109\u001a\u00020%2\u0006\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010.\u001a\u00020-2\n\u0008\u0002\u00100\u001a\u0004\u0018\u00010/2\n\u0008\u0002\u00102\u001a\u0004\u0018\u0001012\n\u0008\u0002\u00106\u001a\u0004\u0018\u0001052\u0008\u0008\u0002\u00108\u001a\u000207\u00a2\u0006\u0004\u00089\u0010:JU\u0010>\u001a\u00020%2\u0006\u0010,\u001a\u00020+2\u0006\u0010<\u001a\u00020;2\u0008\u0008\u0002\u0010=\u001a\u00020\u00082\n\u0008\u0002\u00100\u001a\u0004\u0018\u00010/2\n\u0008\u0002\u00102\u001a\u0004\u0018\u0001012\n\u0008\u0002\u00106\u001a\u0004\u0018\u0001052\u0008\u0008\u0002\u00108\u001a\u000207\u00a2\u0006\u0004\u0008>\u0010?J\u001d\u0010C\u001a\u00020B2\u0006\u0010@\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\u0004\u00a2\u0006\u0004\u0008C\u0010DJ\u0015\u0010F\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0008\u00a2\u0006\u0004\u0008F\u0010GJ\u0015\u0010J\u001a\u00020\u00042\u0006\u0010I\u001a\u00020H\u00a2\u0006\u0004\u0008J\u0010KJ%\u0010S\u001a\u00020R2\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P\u00a2\u0006\u0004\u0008S\u0010TJ\u0015\u0010U\u001a\u00020L2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008U\u0010VJ\'\u0010[\u001a\u00020X2\u0006\u0010W\u001a\u00020R2\u0006\u0010Y\u001a\u00020X2\u0008\u0008\u0001\u0010Z\u001a\u00020\u0004\u00a2\u0006\u0004\u0008[\u0010\\J\u001d\u0010^\u001a\u00020\u00082\u0006\u0010$\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u0006\u00a2\u0006\u0004\u0008^\u0010_J\u0015\u0010a\u001a\u00020`2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008a\u0010bJ\u0015\u0010c\u001a\u00020`2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008c\u0010bJ\u0015\u0010d\u001a\u00020R2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008d\u0010eJ\u0015\u0010f\u001a\u00020L2\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008f\u0010VJ\u0015\u0010g\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008g\u0010hJ\u0015\u0010i\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008i\u0010jJ\u0015\u0010k\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008k\u0010jJ\u0015\u0010l\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008l\u0010jJ\u0015\u0010m\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008m\u0010jJ\u0015\u0010n\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008n\u0010jJ\u0015\u0010o\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008o\u0010jJ\u0015\u0010p\u001a\u00020\u00082\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008p\u0010jJ\u0015\u0010q\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008q\u0010hJ\u001f\u0010s\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0008\u0008\u0002\u0010r\u001a\u00020\u0006\u00a2\u0006\u0004\u0008s\u0010tJ\u0015\u0010u\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008u\u0010vR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008w\u0010x\u001a\u0004\u0008y\u0010zR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008{\u0010|\u001a\u0004\u0008}\u0010~R\u001a\u0010\u0082\u0001\u001a\u00020\u00068\u0006\u00a2\u0006\u000e\n\u0004\u0008[\u0010\u007f\u001a\u0006\u0008\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000f\n\u0005\u0008\u0083\u0001\u0010a\u001a\u0006\u0008\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0088\u0001\u001a\u00020\u00088\u0006\u00a2\u0006\u000f\n\u0005\u0008\u0086\u0001\u0010a\u001a\u0006\u0008\u0087\u0001\u0010\u0085\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u00048\u0006\u00a2\u0006\r\n\u0004\u0008c\u0010|\u001a\u0005\u0008\u0089\u0001\u0010~R#\u0010\u008e\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u00108\u0006\u00a2\u0006\u000f\n\u0005\u0008U\u0010\u008b\u0001\u001a\u0006\u0008\u008c\u0001\u0010\u008d\u0001R%\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\u00108\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008f\u0010\u008b\u0001\u001a\u0006\u0008\u0090\u0001\u0010\u008d\u0001R\u0016\u0010\r\u001a\u00020\u000c8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0086\u0001\u0010\u0092\u0001R\u0014\u0010\u0094\u0001\u001a\u00020\u00088F\u00a2\u0006\u0008\u001a\u0006\u0008\u0093\u0001\u0010\u0085\u0001R\u0014\u0010\u0096\u0001\u001a\u00020\u00088F\u00a2\u0006\u0008\u001a\u0006\u0008\u0095\u0001\u0010\u0085\u0001R\u0014\u0010\u0098\u0001\u001a\u00020\u00088F\u00a2\u0006\u0008\u001a\u0006\u0008\u0097\u0001\u0010\u0085\u0001R\u0014\u0010\u009a\u0001\u001a\u00020\u00088F\u00a2\u0006\u0008\u001a\u0006\u0008\u0099\u0001\u0010\u0085\u0001\u00a8\u0006\u009b\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/text/g0;",
        "",
        "Landroidx/compose/ui/text/j0;",
        "intrinsics",
        "",
        "maxLines",
        "",
        "ellipsis",
        "",
        "width",
        "<init>",
        "(Landroidx/compose/ui/text/j0;IZF)V",
        "Landroidx/compose/ui/text/f;",
        "annotatedString",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/x$b;",
        "resourceLoader",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)V",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZ)V",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "(Landroidx/compose/ui/text/j0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(Landroidx/compose/ui/text/j0;JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "offset",
        "",
        "U",
        "(I)V",
        "V",
        "lineIndex",
        "W",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/graphics/h5;",
        "shadow",
        "Landroidx/compose/ui/text/style/n;",
        "decoration",
        "Q",
        "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V",
        "Landroidx/compose/ui/graphics/drawscope/i;",
        "drawStyle",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "O",
        "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "alpha",
        "S",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V",
        "start",
        "end",
        "Landroidx/compose/ui/graphics/d4;",
        "H",
        "(II)Landroidx/compose/ui/graphics/d4;",
        "vertical",
        "u",
        "(F)I",
        "Lo0/g;",
        "position",
        "E",
        "(J)I",
        "Lo0/j;",
        "rect",
        "Landroidx/compose/ui/text/f4;",
        "granularity",
        "Landroidx/compose/ui/text/j4;",
        "inclusionStrategy",
        "Landroidx/compose/ui/text/t4;",
        "K",
        "(Lo0/j;ILandroidx/compose/ui/text/j4;)J",
        "g",
        "(I)Lo0/j;",
        "range",
        "",
        "array",
        "arrayStart",
        "c",
        "(J[FI)[F",
        "usePrimaryDirection",
        "l",
        "(IZ)F",
        "Landroidx/compose/ui/text/style/k;",
        "F",
        "(I)Landroidx/compose/ui/text/style/k;",
        "f",
        "M",
        "(I)J",
        "h",
        "t",
        "(I)I",
        "w",
        "(I)F",
        "x",
        "z",
        "o",
        "p",
        "v",
        "A",
        "y",
        "visibleEnd",
        "r",
        "(IZ)I",
        "N",
        "(I)Z",
        "a",
        "Landroidx/compose/ui/text/j0;",
        "m",
        "()Landroidx/compose/ui/text/j0;",
        "b",
        "I",
        "C",
        "()I",
        "Z",
        "i",
        "()Z",
        "didExceedMaxLines",
        "d",
        "L",
        "()F",
        "e",
        "k",
        "height",
        "q",
        "lineCount",
        "Ljava/util/List;",
        "J",
        "()Ljava/util/List;",
        "placeholderRects",
        "Landroidx/compose/ui/text/p0;",
        "G",
        "paragraphInfoList",
        "()Landroidx/compose/ui/text/f;",
        "D",
        "minIntrinsicWidth",
        "B",
        "maxIntrinsicWidth",
        "j",
        "firstBaseline",
        "n",
        "lastBaseline",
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
        "SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1227:1\n118#2,4:1228\n118#2,4:1261\n118#2,4:1268\n118#2,4:1272\n118#2,4:1276\n530#3,2:1232\n35#3,3:1234\n532#3:1237\n151#3,2:1239\n35#3,5:1241\n153#3:1246\n533#3,2:1247\n39#3:1249\n535#3:1250\n35#3,5:1251\n35#3,5:1256\n1#4:1238\n69#5:1265\n70#6:1266\n23#7:1267\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n*L\n389#1:1228,4\n522#1:1261,4\n988#1:1268,4\n994#1:1272,4\n1000#1:1276,4\n455#1:1232,2\n455#1:1234,3\n455#1:1237\n456#1:1239,2\n456#1:1241,5\n456#1:1246\n455#1:1247,2\n455#1:1249\n455#1:1250\n483#1:1251,5\n500#1:1256,5\n564#1:1265\n564#1:1266\n564#1:1267\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/text/j0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:Z

.field private final d:F

.field private final e:F

.field private final f:I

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

.field private final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/p0;",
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

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZ)V
    .locals 6
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "F",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;IZ)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "MultiParagraph(annotatedString, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, placeholders, maxLines, ellipsis)"
            imports = {
                "kotlin.math.ceil",
                "androidx.compose.ui.unit.Constraints"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 86
    new-instance v0, Landroidx/compose/ui/text/j0;

    move-object v1, p1

    move-object v2, p2

    move-object v4, p4

    move-object v5, p5

    move-object v3, p6

    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    move-object p2, v0

    .line 87
    sget-object p1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p8, :cond_0

    .line 88
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result p1

    :goto_0
    move p6, p1

    goto :goto_1

    .line 89
    :cond_0
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p1

    goto :goto_0

    .line 90
    :goto_1
    invoke-static {p3}, Landroidx/compose/ui/text/t0;->o(F)I

    move-result v1

    const/16 v4, 0xd

    const/4 v5, 0x0

    const/4 v0, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    move-result-wide p3

    move-object p1, p0

    move p5, p7

    .line 91
    invoke-direct/range {p1 .. p6}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 11

    .prologue
    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_0

    .line 56
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    move-object v8, v1

    goto :goto_0

    :cond_0
    move-object/from16 v8, p6

    :goto_0
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_1

    const v1, 0x7fffffff

    move v9, v1

    goto :goto_1

    :cond_1
    move/from16 v9, p7

    :goto_1
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    move v10, v0

    :goto_2
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    move-object v6, p4

    move-object/from16 v7, p5

    goto :goto_3

    :cond_2
    move/from16 v10, p8

    goto :goto_2

    .line 57
    :goto_3
    invoke-direct/range {v2 .. v10}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZ)V

    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;II)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "J",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;II)V"
        }
    .end annotation

    .prologue
    .line 97
    new-instance v0, Landroidx/compose/ui/text/j0;

    move-object v1, p1

    move-object v2, p2

    move-object v4, p5

    move-object v5, p6

    move-object v3, p7

    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    move-object p1, p0

    move p5, p8

    move p6, p9

    move-object p2, v0

    .line 98
    invoke-direct/range {p1 .. p6}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 12

    .prologue
    move/from16 v0, p10

    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_0

    .line 58
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    move-object v9, v1

    goto :goto_0

    :cond_0
    move-object/from16 v9, p7

    :goto_0
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_1

    const v1, 0x7fffffff

    move v10, v1

    goto :goto_1

    :cond_1
    move/from16 v10, p8

    :goto_1
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_2

    .line 59
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result v0

    move v11, v0

    :goto_2
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-wide v5, p3

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    goto :goto_3

    :cond_2
    move/from16 v11, p9

    goto :goto_2

    .line 61
    :goto_3
    invoke-direct/range {v2 .. v11}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;II)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p9}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;II)V

    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZ)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "J",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 92
    new-instance v0, Landroidx/compose/ui/text/j0;

    move-object v1, p1

    move-object v2, p2

    move-object v4, p5

    move-object v5, p6

    move-object v3, p7

    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    move-object p2, v0

    .line 93
    sget-object p1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p9, :cond_0

    .line 94
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result p1

    :goto_0
    move p6, p1

    move p5, p8

    move-object p1, p0

    goto :goto_1

    .line 95
    :cond_0
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p1

    goto :goto_0

    .line 96
    :goto_1
    invoke-direct/range {p1 .. p6}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 12

    .prologue
    move/from16 v0, p10

    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_0

    .line 62
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    move-object v9, v1

    goto :goto_0

    :cond_0
    move-object/from16 v9, p7

    :goto_0
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_1

    const v1, 0x7fffffff

    move v10, v1

    goto :goto_1

    :cond_1
    move/from16 v10, p8

    :goto_1
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    move v11, v0

    :goto_2
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-wide v5, p3

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    goto :goto_3

    :cond_2
    move/from16 v11, p9

    goto :goto_2

    .line 63
    :goto_3
    invoke-direct/range {v2 .. v11}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZ)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Constructor with `ellipsis: Boolean` is deprecated, pass TextOverflow instead"
    .end annotation

    .prologue
    .line 2
    invoke-direct/range {p0 .. p9}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)V
    .locals 12
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/text/font/x$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;IZF",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/x$b;",
            ")V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Font.ResourceLoader is deprecated, use fontFamilyResolver instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "MultiParagraph(annotatedString, style, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 78
    new-instance v0, Landroidx/compose/ui/text/j0;

    .line 79
    invoke-static/range {p8 .. p8}, Landroidx/compose/ui/text/font/s;->a(Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/font/y$b;

    move-result-object v5

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v4, p7

    .line 80
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/j0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V

    .line 81
    sget-object p1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p5, :cond_0

    .line 82
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result p1

    :goto_0
    move v5, p1

    goto :goto_1

    .line 83
    :cond_0
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p1

    goto :goto_0

    .line 84
    :goto_1
    invoke-static/range {p6 .. p6}, Landroidx/compose/ui/text/t0;->o(F)I

    move-result v7

    const/16 v10, 0xd

    const/4 v11, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v6 .. v11}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    move-result-wide v2

    move/from16 v4, p4

    move-object v1, v0

    move-object v0, p0

    .line 85
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 9

    .prologue
    and-int/lit8 v0, p9, 0x4

    if-eqz v0, :cond_0

    .line 64
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p9, 0x8

    if-eqz p3, :cond_1

    const p4, 0x7fffffff

    :cond_1
    move v4, p4

    and-int/lit8 p3, p9, 0x10

    if-eqz p3, :cond_2

    const/4 p5, 0x0

    :cond_2
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v5, p5

    move v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    .line 65
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/j0;IZF)V
    .locals 12
    .param p1    # Landroidx/compose/ui/text/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "MultiParagraph(intrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)"
            imports = {
                "kotlin.math.ceil",
                "androidx.compose.ui.unit.Constraints"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 72
    invoke-static/range {p4 .. p4}, Landroidx/compose/ui/text/t0;->o(F)I

    move-result v1

    const/16 v4, 0xd

    const/4 v5, 0x0

    const/4 v0, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    move-result-wide v8

    if-eqz p3, :cond_0

    .line 73
    sget-object p3, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result p3

    :goto_0
    move-object v6, p0

    move-object v7, p1

    move v10, p2

    move v11, p3

    goto :goto_1

    .line 75
    :cond_0
    sget-object p3, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p3

    goto :goto_0

    .line 77
    :goto_1
    invoke-direct/range {v6 .. v11}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/j0;IZFILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const p2, 0x7fffffff

    :cond_0
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_1

    const/4 p3, 0x0

    .line 71
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;IZF)V

    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/text/j0;JII)V
    .locals 19

    .prologue
    move-object/from16 v0, p0

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v1, p1

    .line 7
    iput-object v1, v0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    move/from16 v2, p4

    .line 8
    iput v2, v0, Landroidx/compose/ui/text/g0;->b:I

    .line 9
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->r(J)I

    move-result v2

    if-nez v2, :cond_0

    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->q(J)I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 10
    :cond_0
    const-string v2, "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."

    .line 11
    invoke-static {v2}, Lz0/a;->e(Ljava/lang/String;)V

    .line 12
    :goto_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/text/j0;->h()Ljava/util/List;

    move-result-object v1

    .line 14
    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    move v10, v4

    move v12, v5

    move v5, v10

    :goto_1
    if-ge v5, v3, :cond_5

    .line 15
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/compose/ui/text/q0;

    .line 16
    invoke-virtual {v6}, Landroidx/compose/ui/text/q0;->g()Landroidx/compose/ui/text/r0;

    move-result-object v7

    .line 17
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->p(J)I

    move-result v14

    .line 18
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->i(J)Z

    move-result v8

    if-eqz v8, :cond_2

    .line 19
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->o(J)I

    move-result v8

    invoke-static {v12}, Landroidx/compose/ui/text/t0;->o(F)I

    move-result v9

    sub-int/2addr v8, v9

    if-gez v8, :cond_1

    move v8, v4

    :cond_1
    :goto_2
    move/from16 v16, v8

    goto :goto_3

    .line 20
    :cond_2
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->o(J)I

    move-result v8

    goto :goto_2

    :goto_3
    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x5

    const/16 v18, 0x0

    .line 21
    invoke-static/range {v13 .. v18}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    move-result-wide v8

    .line 22
    iget v11, v0, Landroidx/compose/ui/text/g0;->b:I

    sub-int/2addr v11, v10

    move/from16 v14, p5

    .line 23
    invoke-static {v7, v11, v14, v8, v9}, Landroidx/compose/ui/text/platform/j;->b(Landroidx/compose/ui/text/r0;IIJ)Landroidx/compose/ui/text/o0;

    move-result-object v7

    .line 24
    move-object v15, v7

    check-cast v15, Landroidx/compose/ui/text/c;

    invoke-virtual {v15}, Landroidx/compose/ui/text/c;->getHeight()F

    move-result v8

    add-float v13, v8, v12

    .line 25
    invoke-virtual {v15}, Landroidx/compose/ui/text/c;->y()I

    move-result v8

    add-int v11, v8, v10

    move-object v8, v6

    .line 26
    new-instance v6, Landroidx/compose/ui/text/p0;

    move-object v9, v8

    .line 27
    invoke-virtual {v9}, Landroidx/compose/ui/text/q0;->h()I

    move-result v8

    .line 28
    invoke-virtual {v9}, Landroidx/compose/ui/text/q0;->f()I

    move-result v9

    .line 29
    invoke-direct/range {v6 .. v13}, Landroidx/compose/ui/text/p0;-><init>(Landroidx/compose/ui/text/o0;IIIIFF)V

    .line 30
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    invoke-virtual {v15}, Landroidx/compose/ui/text/c;->z()Z

    move-result v6

    if-nez v6, :cond_4

    .line 32
    iget v6, v0, Landroidx/compose/ui/text/g0;->b:I

    if-ne v11, v6, :cond_3

    iget-object v6, v0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    invoke-virtual {v6}, Landroidx/compose/ui/text/j0;->h()Ljava/util/List;

    move-result-object v6

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v6

    if-eq v5, v6, :cond_3

    goto :goto_4

    :cond_3
    add-int/lit8 v5, v5, 0x1

    move v10, v11

    move v12, v13

    goto :goto_1

    :cond_4
    :goto_4
    const/4 v1, 0x1

    move v10, v11

    move v12, v13

    goto :goto_5

    :cond_5
    move v1, v4

    .line 33
    :goto_5
    iput v12, v0, Landroidx/compose/ui/text/g0;->e:F

    .line 34
    iput v10, v0, Landroidx/compose/ui/text/g0;->f:I

    .line 35
    iput-boolean v1, v0, Landroidx/compose/ui/text/g0;->c:Z

    .line 36
    iput-object v2, v0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 37
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/c;->p(J)I

    move-result v1

    int-to-float v1, v1

    iput v1, v0, Landroidx/compose/ui/text/g0;->d:F

    .line 38
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v5, v4

    :goto_6
    const/4 v6, 0x0

    if-ge v5, v3, :cond_8

    .line 40
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    .line 41
    check-cast v7, Landroidx/compose/ui/text/p0;

    .line 42
    invoke-virtual {v7}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    move-result-object v8

    invoke-interface {v8}, Landroidx/compose/ui/text/o0;->H()Ljava/util/List;

    move-result-object v8

    .line 43
    new-instance v9, Ljava/util/ArrayList;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    move-object v10, v8

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v10

    move v11, v4

    :goto_7
    if-ge v11, v10, :cond_7

    .line 45
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    .line 46
    check-cast v12, Lo0/j;

    if-eqz v12, :cond_6

    .line 47
    invoke-virtual {v7, v12}, Landroidx/compose/ui/text/p0;->w(Lo0/j;)Lo0/j;

    move-result-object v12

    goto :goto_8

    :cond_6
    move-object v12, v6

    .line 48
    :goto_8
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v11, v11, 0x1

    goto :goto_7

    .line 49
    :cond_7
    invoke-static {v1, v9}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_6

    .line 50
    :cond_8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    iget-object v3, v0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    invoke-virtual {v3}, Landroidx/compose/ui/text/j0;->i()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_a

    .line 51
    iget-object v2, v0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    invoke-virtual {v2}, Landroidx/compose/ui/text/j0;->i()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    sub-int/2addr v2, v3

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    :goto_9
    if-ge v4, v2, :cond_9

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_9

    :cond_9
    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    .line 52
    :cond_a
    iput-object v1, v0, Landroidx/compose/ui/text/g0;->g:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/j0;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    const p4, 0x7fffffff

    :cond_0
    move v4, p4

    and-int/lit8 p4, p6, 0x8

    if-eqz p4, :cond_1

    .line 53
    sget-object p4, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p5

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move v5, p5

    .line 55
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/j0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct/range {p0 .. p5}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/text/j0;JIZ)V
    .locals 6

    .prologue
    if-eqz p5, :cond_0

    .line 66
    sget-object p5, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    move-result p5

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move v4, p4

    move v5, p5

    goto :goto_1

    .line 68
    :cond_0
    sget-object p5, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result p5

    goto :goto_0

    .line 70
    :goto_1
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JII)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/j0;JIZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    const p4, 0x7fffffff

    :cond_0
    move v4, p4

    and-int/lit8 p4, p6, 0x8

    if-eqz p4, :cond_1

    const/4 p5, 0x0

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move v5, p5

    .line 4
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JIZ)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/j0;JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Constructor with `ellipsis: Boolean` is deprecated, pass TextOverflow instead"
    .end annotation

    .prologue
    .line 5
    invoke-direct/range {p0 .. p5}, Landroidx/compose/ui/text/g0;-><init>(Landroidx/compose/ui/text/j0;JIZ)V

    return-void
.end method

.method private static final I(Landroidx/compose/ui/graphics/d4;IILandroidx/compose/ui/text/p0;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p3, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {p3, p2}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 12
    move-result p2

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/text/o0;->A(II)Landroidx/compose/ui/graphics/d4;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p3, v2}, Landroidx/compose/ui/text/p0;->v(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 20
    const/4 v6, 0x0

    .line 21
    const-wide/16 v3, 0x0

    .line 23
    const/4 v5, 0x2

    .line 24
    move-object v1, p0

    .line 25
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/graphics/d4;->z(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;JILjava/lang/Object;)V

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method public static P(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x2

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-wide v0, p2

    .line 16
    :goto_0
    and-int/lit8 v2, p8, 0x4

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_1

    .line 21
    move-object v2, v3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v2, p4

    .line 24
    :goto_1
    and-int/lit8 v4, p8, 0x8

    .line 26
    if-eqz v4, :cond_2

    .line 28
    move-object v4, v3

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-object v4, p5

    .line 31
    :goto_2
    and-int/lit8 v5, p8, 0x10

    .line 33
    if-eqz v5, :cond_3

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    move-object v3, p6

    .line 37
    :goto_3
    and-int/lit8 v5, p8, 0x20

    .line 39
    if-eqz v5, :cond_4

    .line 41
    sget-object v5, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 43
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 46
    move-result v5

    .line 47
    move p9, v5

    .line 48
    :goto_4
    move-object p2, p0

    .line 49
    move-object p3, p1

    .line 50
    move-wide p4, v0

    .line 51
    move-object p6, v2

    .line 52
    move-object p8, v3

    .line 53
    move-object p7, v4

    .line 54
    goto :goto_5

    .line 55
    :cond_4
    move p9, p7

    .line 56
    goto :goto_4

    .line 57
    :goto_5
    invoke-virtual/range {p2 .. p9}, Landroidx/compose/ui/text/g0;->O(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 60
    return-void
.end method

.method public static R(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide p2

    .line 14
    :cond_0
    move-wide v2, p2

    .line 15
    and-int/lit8 p2, p6, 0x4

    .line 17
    const/4 p3, 0x0

    .line 18
    if-eqz p2, :cond_1

    .line 20
    move-object v4, p3

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v4, p4

    .line 23
    :goto_0
    and-int/lit8 p2, p6, 0x8

    .line 25
    if-eqz p2, :cond_2

    .line 27
    move-object v5, p3

    .line 28
    :goto_1
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-object v5, p5

    .line 32
    goto :goto_1

    .line 33
    :goto_2
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/text/g0;->Q(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V

    .line 36
    return-void
.end method

.method public static T(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    .locals 8

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/high16 p3, 0x7fc00000    # Float.NaN

    .line 7
    :cond_0
    move v3, p3

    .line 8
    and-int/lit8 p3, p8, 0x8

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p3, :cond_1

    .line 13
    move-object v4, v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move-object v4, p4

    .line 16
    :goto_0
    and-int/lit8 p3, p8, 0x10

    .line 18
    if-eqz p3, :cond_2

    .line 20
    move-object v5, v0

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move-object v5, p5

    .line 23
    :goto_1
    and-int/lit8 p3, p8, 0x20

    .line 25
    if-eqz p3, :cond_3

    .line 27
    move-object v6, v0

    .line 28
    goto :goto_2

    .line 29
    :cond_3
    move-object v6, p6

    .line 30
    :goto_2
    and-int/lit8 p3, p8, 0x40

    .line 32
    if-eqz p3, :cond_4

    .line 34
    sget-object p3, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 36
    invoke-virtual {p3}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 39
    move-result p3

    .line 40
    move v7, p3

    .line 41
    goto :goto_3

    .line 42
    :cond_4
    move v7, p7

    .line 43
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    move-object v0, p0

    .line 47
    move-object v1, p1

    .line 48
    move-object v2, p2

    .line 49
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/text/platform/e;->a(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 52
    return-void
.end method

.method private final U(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 6
    invoke-virtual {v1}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 17
    move-result v1

    .line 18
    if-ge p1, v1, :cond_0

    .line 20
    const/4 v0, 0x1

    .line 21
    :cond_0
    if-nez v0, :cond_1

    .line 23
    const-string v0, "offset("

    .line 25
    const-string v1, ") is out of bounds [0, "

    .line 27
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 40
    move-result v0

    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    const/16 v0, 0x29

    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Lz0/a;->e(Ljava/lang/String;)V

    .line 56
    :cond_1
    return-void
.end method

.method private final V(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 6
    invoke-virtual {v1}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 17
    move-result v1

    .line 18
    if-gt p1, v1, :cond_0

    .line 20
    const/4 v0, 0x1

    .line 21
    :cond_0
    if-nez v0, :cond_1

    .line 23
    const-string v0, "offset("

    .line 25
    const-string v1, ") is out of bounds [0, "

    .line 27
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 40
    move-result v0

    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    const/16 v0, 0x5d

    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Lz0/a;->e(Ljava/lang/String;)V

    .line 56
    :cond_1
    return-void
.end method

.method private final W(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget v1, p0, Landroidx/compose/ui/text/g0;->f:I

    .line 6
    if-ge p1, v1, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    :cond_0
    if-nez v0, :cond_1

    .line 11
    const-string v0, "lineIndex("

    .line 13
    const-string v1, ") is out of bounds [0, "

    .line 15
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    move-result-object p1

    .line 19
    iget v0, p0, Landroidx/compose/ui/text/g0;->f:I

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    const/16 v0, 0x29

    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, Lz0/a;->e(Ljava/lang/String;)V

    .line 36
    :cond_1
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/graphics/d4;IILandroidx/compose/ui/text/p0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/text/g0;->I(Landroidx/compose/ui/graphics/d4;IILandroidx/compose/ui/text/p0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(J[FLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/ui/text/p0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/ui/text/g0;->d(J[FLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/ui/text/p0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(J[FLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/ui/text/p0;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p5}, Landroidx/compose/ui/text/p0;->o()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 8
    move-result v1

    .line 9
    if-le v0, v1, :cond_0

    .line 11
    invoke-virtual {p5}, Landroidx/compose/ui/text/p0;->o()I

    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 19
    move-result v0

    .line 20
    :goto_0
    invoke-virtual {p5}, Landroidx/compose/ui/text/p0;->k()I

    .line 23
    move-result v1

    .line 24
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 27
    move-result v2

    .line 28
    if-ge v1, v2, :cond_1

    .line 30
    invoke-virtual {p5}, Landroidx/compose/ui/text/p0;->k()I

    .line 33
    move-result p0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 38
    move-result p0

    .line 39
    :goto_1
    invoke-virtual {p5, v0}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 42
    move-result p1

    .line 43
    invoke-virtual {p5, p0}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 46
    move-result p0

    .line 47
    invoke-static {p1, p0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 50
    move-result-wide p0

    .line 51
    invoke-virtual {p5}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 54
    move-result-object v0

    .line 55
    iget v1, p3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 57
    invoke-interface {v0, p0, p1, p2, v1}, Landroidx/compose/ui/text/o0;->p(J[FI)V

    .line 60
    iget v0, p3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 62
    invoke-static {p0, p1}, Landroidx/compose/ui/text/t4;->j(J)I

    .line 65
    move-result p0

    .line 66
    mul-int/lit8 p0, p0, 0x4

    .line 68
    add-int/2addr p0, v0

    .line 69
    iget p1, p3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 71
    :goto_2
    if-ge p1, p0, :cond_2

    .line 73
    add-int/lit8 v0, p1, 0x1

    .line 75
    aget v1, p2, v0

    .line 77
    iget v2, p4, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 79
    add-float/2addr v1, v2

    .line 80
    aput v1, p2, v0

    .line 82
    add-int/lit8 v0, p1, 0x3

    .line 84
    aget v1, p2, v0

    .line 86
    add-float/2addr v1, v2

    .line 87
    aput v1, p2, v0

    .line 89
    add-int/lit8 p1, p1, 0x4

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    iput p0, p3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 94
    iget p0, p4, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 96
    invoke-virtual {p5}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 99
    move-result-object p1

    .line 100
    invoke-interface {p1}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 103
    move-result p1

    .line 104
    add-float/2addr p1, p0

    .line 105
    iput p1, p4, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    return-object p0
.end method

.method private final e()Landroidx/compose/ui/text/f;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static synthetic s(Landroidx/compose/ui/text/g0;IZILjava/lang/Object;)I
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/g0;->r(IZ)I

    .line 9
    move-result p0

    .line 10
    return p0
.end method


# virtual methods
.method public final A(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->I(I)F

    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public final B()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->e()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final C()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/g0;->b:I

    .line 3
    return v0
.end method

.method public final D()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->b()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final E(J)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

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
    invoke-static {v0, v1}, Landroidx/compose/ui/text/m0;->f(Ljava/util/List;F)I

    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 20
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->m()I

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->o()I

    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/text/p0;->D(J)J

    .line 44
    move-result-wide p1

    .line 45
    invoke-interface {v1, p1, p2}, Landroidx/compose/ui/text/o0;->k(J)I

    .line 48
    move-result p1

    .line 49
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->z(I)I

    .line 52
    move-result p1

    .line 53
    return p1
.end method

.method public final F(I)Landroidx/compose/ui/text/style/k;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->V(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 13
    move-result v0

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 18
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 25
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->c(Ljava/util/List;I)I

    .line 28
    move-result v0

    .line 29
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 44
    move-result p1

    .line 45
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->g(I)Landroidx/compose/ui/text/style/k;

    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public final G()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/p0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final H(II)Landroidx/compose/ui/graphics/d4;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    if-gt p1, p2, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    move-result v0

    .line 19
    if-gt p2, v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-nez v0, :cond_1

    .line 26
    const-string v0, "Start("

    .line 28
    const-string v1, ") or End("

    .line 30
    const-string v2, ") is out of range [0.."

    .line 32
    invoke-static {v0, p1, v1, p2, v2}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 38
    invoke-virtual {v1}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 49
    move-result v1

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, "), or start > end!"

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lz0/a;->e(Ljava/lang/String;)V

    .line 65
    :cond_1
    if-ne p1, p2, :cond_2

    .line 67
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_2
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 75
    move-result-object v0

    .line 76
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 78
    invoke-static {p1, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 81
    move-result-wide v2

    .line 82
    new-instance v4, Landroidx/compose/ui/text/f0;

    .line 84
    invoke-direct {v4, v0, p1, p2}, Landroidx/compose/ui/text/f0;-><init>(Landroidx/compose/ui/graphics/d4;II)V

    .line 87
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/text/m0;->g(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V

    .line 90
    return-object v0
.end method

.method public final J()Ljava/util/List;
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
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->g:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final K(Lo0/j;ILandroidx/compose/ui/text/j4;)J
    .locals 11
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
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 3
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 6
    move-result v1

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/ui/text/m0;->f(Ljava/util/List;F)I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 13
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/compose/ui/text/p0;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/text/p0;->j()F

    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 26
    move-result v2

    .line 27
    cmpl-float v1, v1, v2

    .line 29
    if-gez v1, :cond_5

    .line 31
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 33
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 36
    move-result v1

    .line 37
    if-ne v0, v1, :cond_0

    .line 39
    goto/16 :goto_2

    .line 41
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 43
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 46
    move-result v2

    .line 47
    invoke-static {v1, v2}, Landroidx/compose/ui/text/m0;->f(Ljava/util/List;F)I

    .line 50
    move-result v1

    .line 51
    sget-object v2, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 53
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 59
    move-result-wide v2

    .line 60
    :goto_0
    sget-object v4, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 62
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 68
    move-result-wide v5

    .line 69
    invoke-static {v2, v3, v5, v6}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_1

    .line 75
    if-gt v0, v1, :cond_1

    .line 77
    iget-object v2, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 79
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v2

    .line 83
    move-object v3, v2

    .line 84
    check-cast v3, Landroidx/compose/ui/text/p0;

    .line 86
    invoke-virtual {v3}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v3, p1}, Landroidx/compose/ui/text/p0;->C(Lo0/j;)Lo0/j;

    .line 93
    move-result-object v4

    .line 94
    invoke-interface {v2, v4, p2, p3}, Landroidx/compose/ui/text/o0;->u(Lo0/j;ILandroidx/compose/ui/text/j4;)J

    .line 97
    move-result-wide v4

    .line 98
    const/4 v7, 0x1

    .line 99
    const/4 v8, 0x0

    .line 100
    const/4 v6, 0x0

    .line 101
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/text/p0;->y(Landroidx/compose/ui/text/p0;JZILjava/lang/Object;)J

    .line 104
    move-result-wide v2

    .line 105
    add-int/lit8 v0, v0, 0x1

    .line 107
    goto :goto_0

    .line 108
    :cond_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 114
    move-result-wide v5

    .line 115
    invoke-static {v2, v3, v5, v6}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_2

    .line 121
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 127
    move-result-wide p1

    .line 128
    return-wide p1

    .line 129
    :cond_2
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 135
    move-result-wide v4

    .line 136
    :goto_1
    sget-object v6, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 138
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 144
    move-result-wide v7

    .line 145
    invoke-static {v4, v5, v7, v8}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_3

    .line 151
    if-gt v0, v1, :cond_3

    .line 153
    iget-object v4, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 155
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    move-result-object v4

    .line 159
    move-object v5, v4

    .line 160
    check-cast v5, Landroidx/compose/ui/text/p0;

    .line 162
    invoke-virtual {v5}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v5, p1}, Landroidx/compose/ui/text/p0;->C(Lo0/j;)Lo0/j;

    .line 169
    move-result-object v6

    .line 170
    invoke-interface {v4, v6, p2, p3}, Landroidx/compose/ui/text/o0;->u(Lo0/j;ILandroidx/compose/ui/text/j4;)J

    .line 173
    move-result-wide v6

    .line 174
    const/4 v9, 0x1

    .line 175
    const/4 v10, 0x0

    .line 176
    const/4 v8, 0x0

    .line 177
    invoke-static/range {v5 .. v10}, Landroidx/compose/ui/text/p0;->y(Landroidx/compose/ui/text/p0;JZILjava/lang/Object;)J

    .line 180
    move-result-wide v4

    .line 181
    add-int/lit8 v1, v1, -0x1

    .line 183
    goto :goto_1

    .line 184
    :cond_3
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 190
    move-result-wide p1

    .line 191
    invoke-static {v4, v5, p1, p2}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 194
    move-result p1

    .line 195
    if-eqz p1, :cond_4

    .line 197
    return-wide v2

    .line 198
    :cond_4
    const/16 p1, 0x20

    .line 200
    shr-long p1, v2, p1

    .line 202
    long-to-int p1, p1

    .line 203
    const-wide p2, 0xffffffffL

    .line 208
    and-long/2addr p2, v4

    .line 209
    long-to-int p2, p2

    .line 210
    invoke-static {p1, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 213
    move-result-wide p1

    .line 214
    return-wide p1

    .line 215
    :cond_5
    :goto_2
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 217
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 220
    move-result-object v0

    .line 221
    move-object v1, v0

    .line 222
    check-cast v1, Landroidx/compose/ui/text/p0;

    .line 224
    invoke-virtual {v1}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v1, p1}, Landroidx/compose/ui/text/p0;->C(Lo0/j;)Lo0/j;

    .line 231
    move-result-object p1

    .line 232
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/ui/text/o0;->u(Lo0/j;ILandroidx/compose/ui/text/j4;)J

    .line 235
    move-result-wide v2

    .line 236
    const/4 v5, 0x1

    .line 237
    const/4 v6, 0x0

    .line 238
    const/4 v4, 0x0

    .line 239
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/text/p0;->y(Landroidx/compose/ui/text/p0;JZILjava/lang/Object;)J

    .line 242
    move-result-wide p1

    .line 243
    return-wide p1
.end method

.method public final L()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/g0;->d:F

    .line 3
    return v0
.end method

.method public final M(I)J
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->V(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 13
    move-result v0

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 18
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 25
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->c(Ljava/util/List;I)I

    .line 28
    move-result v0

    .line 29
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 44
    move-result p1

    .line 45
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->i(I)J

    .line 48
    move-result-wide v1

    .line 49
    const/4 p1, 0x0

    .line 50
    invoke-virtual {v0, v1, v2, p1}, Landroidx/compose/ui/text/p0;->x(JZ)J

    .line 53
    move-result-wide v0

    .line 54
    return-wide v0
.end method

.method public final N(I)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p1}, Landroidx/compose/ui/text/o0;->x(I)Z

    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public final O(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 12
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
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    move-object v1, v0

    .line 7
    check-cast v1, Ljava/util/Collection;

    .line 9
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_0

    .line 16
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Landroidx/compose/ui/text/p0;

    .line 22
    invoke-virtual {v3}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 25
    move-result-object v4

    .line 26
    move-object v5, p1

    .line 27
    move-wide v6, p2

    .line 28
    move-object/from16 v8, p4

    .line 30
    move-object/from16 v9, p5

    .line 32
    move-object/from16 v10, p6

    .line 34
    move/from16 v11, p7

    .line 36
    invoke-interface/range {v4 .. v11}, Landroidx/compose/ui/text/o0;->w(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 39
    invoke-virtual {v3}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v3}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 46
    move-result v3

    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-interface {p1, v4, v3}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 57
    return-void
.end method

.method public final synthetic Q(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V
    .locals 14
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the new paint function that takes canvas as the only required parameter."
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    move-object v1, v0

    .line 7
    check-cast v1, Ljava/util/Collection;

    .line 9
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_0

    .line 16
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Landroidx/compose/ui/text/p0;

    .line 22
    invoke-virtual {v3}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 25
    move-result-object v4

    .line 26
    const/16 v12, 0x30

    .line 28
    const/4 v13, 0x0

    .line 29
    const/4 v10, 0x0

    .line 30
    const/4 v11, 0x0

    .line 31
    move-object v5, p1

    .line 32
    move-wide/from16 v6, p2

    .line 34
    move-object/from16 v8, p4

    .line 36
    move-object/from16 v9, p5

    .line 38
    invoke-static/range {v4 .. v13}, Landroidx/compose/ui/text/o0;->C(Landroidx/compose/ui/text/o0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V

    .line 41
    invoke-virtual {v3}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 44
    move-result-object v3

    .line 45
    invoke-interface {v3}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 48
    move-result v3

    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-interface {p1, v4, v3}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 53
    add-int/lit8 v2, v2, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 59
    return-void
.end method

.method public final S(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 0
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
    invoke-static/range {p0 .. p7}, Landroidx/compose/ui/text/platform/e;->a(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 4
    return-void
.end method

.method public final c(J[FI)[F
    .locals 7
    .param p3    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/g0;->U(I)V

    .line 8
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 11
    move-result v0

    .line 12
    invoke-direct {p0, v0}, Landroidx/compose/ui/text/g0;->V(I)V

    .line 15
    new-instance v5, Lkotlin/jvm/internal/Ref$IntRef;

    .line 17
    invoke-direct {v5}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 20
    iput p4, v5, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 22
    new-instance v6, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 24
    invoke-direct {v6}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 27
    iget-object p4, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 29
    new-instance v1, Landroidx/compose/ui/text/e0;

    .line 31
    move-wide v2, p1

    .line 32
    move-object v4, p3

    .line 33
    invoke-direct/range {v1 .. v6}, Landroidx/compose/ui/text/e0;-><init>(J[FLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 36
    invoke-static {p4, v2, v3, v1}, Landroidx/compose/ui/text/m0;->g(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V

    .line 39
    return-object v4
.end method

.method public final f(I)Landroidx/compose/ui/text/style/k;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->V(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 13
    move-result v0

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 18
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 25
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->c(Ljava/util/List;I)I

    .line 28
    move-result v0

    .line 29
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 44
    move-result p1

    .line 45
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->G(I)Landroidx/compose/ui/text/style/k;

    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public final g(I)Lo0/j;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->U(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->c(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->f(I)Lo0/j;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->w(Lo0/j;)Lo0/j;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final h(I)Lo0/j;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->V(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 13
    move-result v0

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 18
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 25
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->c(Ljava/util/List;I)I

    .line 28
    move-result v0

    .line 29
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 44
    move-result p1

    .line 45
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->v(I)Lo0/j;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->w(Lo0/j;)Lo0/j;

    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public final i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/g0;->c:Z

    .line 3
    return v0
.end method

.method public final j()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Landroidx/compose/ui/text/o0;->j()F

    .line 27
    move-result v0

    .line 28
    return v0
.end method

.method public final k()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/g0;->e:F

    .line 3
    return v0
.end method

.method public final l(IZ)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->V(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 13
    move-result v0

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 18
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 25
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->c(Ljava/util/List;I)I

    .line 28
    move-result v0

    .line 29
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 44
    move-result p1

    .line 45
    invoke-interface {v1, p1, p2}, Landroidx/compose/ui/text/o0;->B(IZ)F

    .line 48
    move-result p1

    .line 49
    return p1
.end method

.method public final m()Landroidx/compose/ui/text/j0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 3
    return-object v0
.end method

.method public final n()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 13
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Landroidx/compose/ui/text/o0;->E()F

    .line 26
    move-result v1

    .line 27
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/p0;->B(F)F

    .line 30
    move-result v0

    .line 31
    return v0
.end method

.method public final o(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->n(I)F

    .line 29
    move-result p1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->B(F)F

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final p(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->q(I)F

    .line 29
    move-result p1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->B(F)F

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/g0;->f:I

    .line 3
    return v0
.end method

.method public final r(IZ)I
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1, p2}, Landroidx/compose/ui/text/o0;->m(IZ)I

    .line 29
    move-result p1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->z(I)I

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final t(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->a:Landroidx/compose/ui/text/j0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->g()Landroidx/compose/ui/text/f;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 10
    move-result v0

    .line 11
    if-lt p1, v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 15
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-gez p1, :cond_1

    .line 22
    const/4 v0, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 26
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->c(Ljava/util/List;I)I

    .line 29
    move-result v0

    .line 30
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 32
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->E(I)I

    .line 45
    move-result p1

    .line 46
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->F(I)I

    .line 49
    move-result p1

    .line 50
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->A(I)I

    .line 53
    move-result p1

    .line 54
    return p1
.end method

.method public final u(F)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->f(Ljava/util/List;F)I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 9
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->m()I

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->p()I

    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->G(F)F

    .line 33
    move-result p1

    .line 34
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->o(F)I

    .line 37
    move-result p1

    .line 38
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->A(I)I

    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public final v(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->a(I)F

    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public final w(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->c(I)F

    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public final x(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->d(I)F

    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public final y(I)I
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->l(I)I

    .line 29
    move-result p1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->z(I)I

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final z(I)F
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/g0;->W(I)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 6
    invoke-static {v0, p1}, Landroidx/compose/ui/text/m0;->e(Ljava/util/List;I)I

    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/text/g0;->h:Ljava/util/List;

    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/compose/ui/text/p0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->F(I)I

    .line 25
    move-result p1

    .line 26
    invoke-interface {v1, p1}, Landroidx/compose/ui/text/o0;->h(I)F

    .line 29
    move-result p1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/p0;->B(F)F

    .line 33
    move-result p1

    .line 34
    return p1
.end method
