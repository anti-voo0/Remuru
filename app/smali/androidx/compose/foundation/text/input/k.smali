.class public final Landroidx/compose/foundation/text/input/k;
.super Ljava/lang/Object;
.source "TextFieldBuffer.kt"

# interfaces
.implements Ljava/lang/Appendable;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,776:1\n1#2:777\n1102#3,2:778\n1107#3:780\n1085#3,2:781\n35#4,5:783\n97#5,4:788\n97#5,4:792\n97#5,4:841\n97#5,4:845\n51#5,4:849\n721#6,45:796\n*S KotlinDebug\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n*L\n170#1:778,2\n222#1:780\n222#1:781,2\n224#1:783,5\n308#1:788,4\n309#1:792,4\n475#1:841,4\n480#1:845,4\n491#1:849,4\n330#1:796,45\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\r\n\u0002\u0010\u000c\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010!\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u0008\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\\B3\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\u0008!\u0010\u0014J;\u0010)\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000c2\u001a\u0008\u0002\u0010(\u001a\u0014\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00020&0%j\u0002`\'\u0018\u00010$H\u0000\u00a2\u0006\u0004\u0008)\u0010*J\'\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008-\u0010\u0012J\u000f\u0010.\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\u0008.\u0010\u0014J%\u00101\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000c2\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\u00081\u00102J;\u00105\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000c2\u0006\u00100\u001a\u00020/2\u0008\u0008\u0002\u00103\u001a\u00020\u000c2\u0008\u0008\u0002\u00104\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u00085\u00106J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u00020/H\u0000\u00a2\u0006\u0004\u00088\u00109J\u001d\u0010:\u001a\u00060\u0001j\u0002`\u00022\u0008\u00100\u001a\u0004\u0018\u00010/H\u0016\u00a2\u0006\u0004\u0008:\u0010;J-\u0010:\u001a\u00060\u0001j\u0002`\u00022\u0008\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008:\u0010<J\u001b\u0010:\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010>\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008:\u0010?J\u0015\u0010@\u001a\u00020=2\u0006\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008C\u0010DJ\r\u0010E\u001a\u00020/\u00a2\u0006\u0004\u0008E\u0010FJ\r\u0010G\u001a\u00020\u0010\u00a2\u0006\u0004\u0008G\u0010\u0014J\u0015\u0010H\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008H\u0010IJ\u0015\u0010J\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008J\u0010IJ]\u0010O\u001a\u00020\u00032\u0008\u0008\u0002\u0010K\u001a\u00020\u001b2\n\u0008\u0002\u0010L\u001a\u0004\u0018\u00010\u001b2\u001a\u0008\u0002\u0010M\u001a\u0014\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00020&0%j\u0002`\'\u0018\u00010$2\u001a\u0008\u0002\u0010N\u001a\u0014\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00020&0%j\u0002`\'\u0018\u00010$H\u0000\u00a2\u0006\u0004\u0008O\u0010PJ\'\u0010R\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008R\u0010SJ%\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020T2\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000c\u00a2\u0006\u0004\u0008V\u0010WJ%\u0010Z\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020X2\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\u000c\u00a2\u0006\u0004\u0008Z\u0010[R\u001a\u0010\u0007\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\\\u0010]\u001a\u0004\u0008^\u0010_R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010`R\u0014\u0010c\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010dR\u0016\u0010f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010)R.\u0010L\u001a\u0004\u0018\u00010\u001b2\u0008\u0010g\u001a\u0004\u0018\u00010\u001b8\u0000@BX\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010h\u001a\u0004\u0008i\u0010j\"\u0004\u0008k\u0010lR@\u0010M\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020&0%\u0018\u00010m2\u0014\u0010g\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020&0%\u0018\u00010m8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010n\u001a\u0004\u0008o\u0010pR@\u0010u\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b\u0018\u00010q2\u0014\u0010g\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b\u0018\u00010q8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008.\u0010r\u001a\u0004\u0008s\u0010tR\"\u0010z\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010v\u001a\u0004\u0008w\u0010 \"\u0004\u0008x\u0010yR7\u0010\u0082\u0001\u001a\u0014\u0012\u000e\u0012\u000c\u0012\u0004\u0012\u00020&0%j\u0002`\'\u0018\u00010{8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0014\n\u0004\u0008|\u0010}\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0087\u0001\u001a\u00030\u0083\u00018FX\u0087\u0004\u00a2\u0006\u000f\u0012\u0005\u0008\u0086\u0001\u0010\u0014\u001a\u0006\u0008\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\u00058@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001R\u0014\u0010\u008d\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0008\u001a\u0006\u0008\u008b\u0001\u0010\u008c\u0001R\u0013\u0010\u008f\u0001\u001a\u00020/8F\u00a2\u0006\u0007\u001a\u0005\u0008\u008e\u0001\u0010FR\u0014\u0010\u0092\u0001\u001a\u00020\u001b8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0090\u0001\u0010\u0091\u0001R\u0013\u0010\u0094\u0001\u001a\u00020\u00168G\u00a2\u0006\u0007\u001a\u0005\u0008\u0093\u0001\u0010 R\'\u0010K\u001a\u00020\u001b2\u0006\u0010g\u001a\u00020\u001b8F@FX\u0086\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u0095\u0001\u0010\u0091\u0001\"\u0005\u0008\u0096\u0001\u0010\u001e\u00a8\u0006\u0097\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/k;",
        "Ljava/lang/Appendable;",
        "Lkotlin/text/Appendable;",
        "Landroidx/compose/foundation/text/input/m;",
        "initialValue",
        "Landroidx/compose/foundation/text/input/internal/p;",
        "initialChanges",
        "originalValue",
        "Landroidx/compose/foundation/text/input/internal/n4;",
        "offsetMappingCalculator",
        "<init>",
        "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;)V",
        "",
        "replaceStart",
        "replaceEnd",
        "newLength",
        "",
        "z",
        "(III)V",
        "g",
        "()V",
        "index",
        "",
        "startExclusive",
        "endExclusive",
        "F",
        "(IZZ)V",
        "Landroidx/compose/ui/text/t4;",
        "range",
        "G",
        "(J)V",
        "x",
        "()Z",
        "i",
        "start",
        "end",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "Landroidx/compose/foundation/text/input/PlacedAnnotation;",
        "annotations",
        "J",
        "(IILjava/util/List;)V",
        "Landroidx/compose/foundation/text/input/t;",
        "type",
        "M",
        "h",
        "",
        "text",
        "C",
        "(IILjava/lang/CharSequence;)V",
        "textStart",
        "textEnd",
        "D",
        "(IILjava/lang/CharSequence;II)V",
        "newText",
        "P",
        "(Ljava/lang/CharSequence;)V",
        "append",
        "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;",
        "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;",
        "",
        "char",
        "(C)Ljava/lang/Appendable;",
        "f",
        "(I)C",
        "",
        "toString",
        "()Ljava/lang/String;",
        "e",
        "()Ljava/lang/CharSequence;",
        "H",
        "B",
        "(I)V",
        "A",
        "selection",
        "composition",
        "composingAnnotations",
        "outputAnnotations",
        "Q",
        "(JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;)Landroidx/compose/foundation/text/input/m;",
        "annotation",
        "b",
        "(Landroidx/compose/ui/text/f$a;II)V",
        "Landroidx/compose/ui/text/z3;",
        "spanStyle",
        "d",
        "(Landroidx/compose/ui/text/z3;II)V",
        "Landroidx/compose/ui/text/u0;",
        "paragraphStyle",
        "c",
        "(Landroidx/compose/ui/text/u0;II)V",
        "a",
        "Landroidx/compose/foundation/text/input/m;",
        "u",
        "()Landroidx/compose/foundation/text/input/m;",
        "Landroidx/compose/foundation/text/input/internal/n4;",
        "Landroidx/compose/foundation/text/input/internal/q4;",
        "Landroidx/compose/foundation/text/input/internal/q4;",
        "buffer",
        "Landroidx/compose/foundation/text/input/internal/p;",
        "backingChangeTracker",
        "selectionInChars",
        "value",
        "Landroidx/compose/ui/text/t4;",
        "p",
        "()Landroidx/compose/ui/text/t4;",
        "L",
        "(Landroidx/compose/ui/text/t4;)V",
        "Landroidx/compose/runtime/collection/d;",
        "Landroidx/compose/runtime/collection/d;",
        "o",
        "()Landroidx/compose/runtime/collection/d;",
        "Lkotlin/Pair;",
        "Lkotlin/Pair;",
        "q",
        "()Lkotlin/Pair;",
        "highlight",
        "Z",
        "k",
        "I",
        "(Z)V",
        "canCallAddStyle",
        "",
        "j",
        "Ljava/util/List;",
        "v",
        "()Ljava/util/List;",
        "N",
        "(Ljava/util/List;)V",
        "outputTransformationAnnotations",
        "Landroidx/compose/foundation/text/input/k$a;",
        "m",
        "()Landroidx/compose/foundation/text/input/k$a;",
        "n",
        "changes",
        "l",
        "()Landroidx/compose/foundation/text/input/internal/p;",
        "changeTracker",
        "r",
        "()I",
        "length",
        "t",
        "originalText",
        "s",
        "()J",
        "originalSelection",
        "y",
        "hasSelection",
        "w",
        "O",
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
        "SMAP\nTextFieldBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,776:1\n1#2:777\n1102#3,2:778\n1107#3:780\n1085#3,2:781\n35#4,5:783\n97#5,4:788\n97#5,4:792\n97#5,4:841\n97#5,4:845\n51#5,4:849\n721#6,45:796\n*S KotlinDebug\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n*L\n170#1:778,2\n222#1:780\n222#1:781,2\n224#1:783,5\n308#1:788,4\n309#1:792,4\n475#1:841,4\n480#1:845,4\n491#1:849,4\n330#1:796,45\n*E\n"
    }
.end annotation


# static fields
.field public static final k:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/text/input/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/text/input/internal/n4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/text/input/internal/q4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/compose/foundation/text/input/internal/p;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:J

.field private f:Landroidx/compose/ui/text/t4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Landroidx/compose/foundation/text/input/t;",
            "Landroidx/compose/ui/text/t4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Z

.field private j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/text/input/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/p;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/internal/n4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p3, p0, Landroidx/compose/foundation/text/input/k;->a:Landroidx/compose/foundation/text/input/m;

    .line 3
    iput-object p4, p0, Landroidx/compose/foundation/text/input/k;->b:Landroidx/compose/foundation/text/input/internal/n4;

    .line 4
    new-instance p3, Landroidx/compose/foundation/text/input/internal/q4;

    invoke-direct {p3, p1}, Landroidx/compose/foundation/text/input/internal/q4;-><init>(Ljava/lang/CharSequence;)V

    iput-object p3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    const/4 p3, 0x0

    if-eqz p2, :cond_0

    .line 5
    new-instance p4, Landroidx/compose/foundation/text/input/internal/p;

    invoke-direct {p4, p2}, Landroidx/compose/foundation/text/input/internal/p;-><init>(Landroidx/compose/foundation/text/input/internal/p;)V

    goto :goto_0

    :cond_0
    move-object p4, p3

    :goto_0
    iput-object p4, p0, Landroidx/compose/foundation/text/input/k;->d:Landroidx/compose/foundation/text/input/internal/p;

    .line 6
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->d()Landroidx/compose/ui/text/t4;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/text/input/k;->f:Landroidx/compose/ui/text/t4;

    .line 8
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->c()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/util/Collection;

    const/4 p4, 0x0

    if-eqz p2, :cond_3

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_2

    .line 9
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->c()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    new-instance p3, Landroidx/compose/foundation/text/input/i;

    invoke-direct {p3, p1}, Landroidx/compose/foundation/text/input/i;-><init>(Landroidx/compose/foundation/text/input/m;)V

    .line 10
    new-array p1, p2, [Landroidx/compose/ui/text/f$e;

    move v0, p4

    :goto_1
    if-ge v0, p2, :cond_2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p3, v1}, Landroidx/compose/foundation/text/input/i;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    aput-object v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 11
    :cond_2
    new-instance p3, Landroidx/compose/runtime/collection/d;

    invoke-direct {p3, p1, p2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 12
    :cond_3
    :goto_2
    iput-object p3, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 13
    iget-object p1, p0, Landroidx/compose/foundation/text/input/k;->b:Landroidx/compose/foundation/text/input/internal/n4;

    if-eqz p1, :cond_4

    const/4 p4, 0x1

    :cond_4
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/k;->i:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move-object p3, p1

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    move-object p4, v0

    .line 14
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/k;-><init>(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;)V

    return-void
.end method

.method public static synthetic E(Landroidx/compose/foundation/text/input/k;IILjava/lang/CharSequence;IIILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x8

    .line 3
    if-eqz p7, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move v4, p4

    .line 7
    and-int/lit8 p4, p6, 0x10

    .line 9
    if-eqz p4, :cond_1

    .line 11
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 14
    move-result p5

    .line 15
    :cond_1
    move-object v0, p0

    .line 16
    move v1, p1

    .line 17
    move v2, p2

    .line 18
    move-object v3, p3

    .line 19
    move v5, p5

    .line 20
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/k;->D(IILjava/lang/CharSequence;II)V

    .line 23
    return-void
.end method

.method private final F(IZZ)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 4
    move p2, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p2, -0x1

    .line 7
    :goto_0
    const/4 v1, 0x1

    .line 8
    if-eqz p3, :cond_1

    .line 10
    iget-object p3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 12
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 15
    move-result p3

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget-object p3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 19
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 22
    move-result p3

    .line 23
    add-int/2addr p3, v1

    .line 24
    :goto_1
    if-gt p2, p1, :cond_2

    .line 26
    if-ge p1, p3, :cond_2

    .line 28
    move v0, v1

    .line 29
    :cond_2
    if-nez v0, :cond_3

    .line 31
    const-string v0, "Expected "

    .line 33
    const-string v1, " to be in ["

    .line 35
    const-string v2, ", "

    .line 37
    invoke-static {v0, p1, v1, p2, v2}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    const/16 p2, 0x29

    .line 46
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 56
    :cond_3
    return-void
.end method

.method private final G(J)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/text/t4;->d(JJ)Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    const-string v3, "Expected "

    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->q(J)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    const-string p1, " to be in "

    .line 34
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->q(J)Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 51
    :cond_0
    return-void
.end method

.method public static synthetic K(Landroidx/compose/foundation/text/input/k;IILjava/util/List;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/k;->J(IILjava/util/List;)V

    .line 9
    return-void
.end method

.method private final L(Landroidx/compose/ui/text/t4;)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/text/input/k;->f:Landroidx/compose/ui/text/t4;

    .line 16
    return-void

    .line 17
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Landroidx/compose/foundation/text/input/k;->f:Landroidx/compose/ui/text/t4;

    .line 20
    iget-object p1, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 22
    if-eqz p1, :cond_2

    .line 24
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 27
    :cond_2
    return-void
.end method

.method public static R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 7
    :cond_0
    move-wide v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 10
    if-eqz p1, :cond_1

    .line 12
    iget-object p3, p0, Landroidx/compose/foundation/text/input/k;->f:Landroidx/compose/ui/text/t4;

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p1, p6, 0x4

    .line 17
    const/4 p2, 0x0

    .line 18
    if-eqz p1, :cond_3

    .line 20
    iget-object p1, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 22
    if-eqz p1, :cond_2

    .line 24
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->i()Ljava/util/List;

    .line 27
    move-result-object p1

    .line 28
    move-object p3, p1

    .line 29
    check-cast p3, Ljava/util/Collection;

    .line 31
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 34
    move-result p3

    .line 35
    if-nez p3, :cond_2

    .line 37
    move-object p4, p1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-object p4, p2

    .line 40
    :cond_3
    :goto_0
    move-object v4, p4

    .line 41
    and-int/lit8 p1, p6, 0x8

    .line 43
    if-eqz p1, :cond_4

    .line 45
    move-object v5, p2

    .line 46
    :goto_1
    move-object v0, p0

    .line 47
    goto :goto_2

    .line 48
    :cond_4
    move-object v5, p5

    .line 49
    goto :goto_1

    .line 50
    :goto_2
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/k;->Q(JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;)Landroidx/compose/foundation/text/input/m;

    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/foundation/text/input/m;I)Landroidx/compose/ui/text/f$e;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/k;->j(Landroidx/compose/foundation/text/input/m;I)Landroidx/compose/ui/text/f$e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final g()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 8
    return-void
.end method

.method private static final j(Landroidx/compose/foundation/text/input/m;I)Landroidx/compose/ui/text/f$e;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/m;->c()Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/compose/ui/text/f$e;

    .line 11
    return-object p0
.end method

.method public static synthetic n()V
    .locals 0
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final z(III)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/p;->f(III)V

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->b:Landroidx/compose/foundation/text/input/internal/n4;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/n4;->e(III)V

    .line 15
    :cond_0
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 17
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/foundation/text/input/l;->a(JIII)J

    .line 20
    move-result-wide p1

    .line 21
    iput-wide p1, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 23
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-direct {p0, p1, v0, v1}, Landroidx/compose/foundation/text/input/k;->F(IZZ)V

    .line 6
    add-int/2addr p1, v1

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 12
    move-result v0

    .line 13
    if-le p1, v0, :cond_0

    .line 15
    move p1, v0

    .line 16
    :cond_0
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 22
    return-void
.end method

.method public final B(I)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v1}, Landroidx/compose/foundation/text/input/k;->F(IZZ)V

    .line 6
    invoke-static {p1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 12
    return-void
.end method

.method public final C(IILjava/lang/CharSequence;)V
    .locals 6
    .param p3    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v5

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move-object v3, p3

    .line 10
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/input/k;->D(IILjava/lang/CharSequence;II)V

    .line 13
    return-void
.end method

.method public final D(IILjava/lang/CharSequence;II)V
    .locals 8
    .param p3    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-gt p1, p2, :cond_0

    .line 5
    move v2, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v1

    .line 8
    :goto_0
    if-nez v2, :cond_1

    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    const-string v3, "Expected start="

    .line 14
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    const-string v3, " <= end="

    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 35
    :cond_1
    if-gt p4, p5, :cond_2

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v0, v1

    .line 39
    :goto_1
    if-nez v0, :cond_3

    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    const-string v2, "Expected textStart="

    .line 45
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    const-string v2, " <= textEnd="

    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 66
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 68
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 71
    move-result v0

    .line 72
    invoke-static {p1, v1, v0}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 75
    move-result v3

    .line 76
    iget-object p1, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 78
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 81
    move-result p1

    .line 82
    invoke-static {p2, v1, p1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 85
    move-result v4

    .line 86
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 89
    move-result p1

    .line 90
    invoke-static {p4, v1, p1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 93
    move-result v6

    .line 94
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 97
    move-result p1

    .line 98
    invoke-static {p5, v1, p1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 101
    move-result v7

    .line 102
    sub-int p1, v7, v6

    .line 104
    invoke-direct {p0, v3, v4, p1}, Landroidx/compose/foundation/text/input/k;->z(III)V

    .line 107
    iget-object v2, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 109
    move-object v5, p3

    .line 110
    invoke-virtual/range {v2 .. v7}, Landroidx/compose/foundation/text/input/internal/q4;->d(IILjava/lang/CharSequence;II)V

    .line 113
    const/4 p1, 0x0

    .line 114
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/k;->L(Landroidx/compose/ui/text/t4;)V

    .line 117
    iput-object p1, p0, Landroidx/compose/foundation/text/input/k;->h:Lkotlin/Pair;

    .line 119
    return-void
.end method

.method public final H()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/text/input/k;->a:Landroidx/compose/foundation/text/input/m;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->toString()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {p0, v2, v0, v1}, Landroidx/compose/foundation/text/input/k;->C(IILjava/lang/CharSequence;)V

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->a:Landroidx/compose/foundation/text/input/m;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 22
    move-result-wide v0

    .line 23
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/input/k;->O(J)V

    .line 26
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/k;->g()V

    .line 29
    return-void
.end method

.method public final I(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/k;->i:Z

    .line 3
    return-void
.end method

.method public final J(IILjava/util/List;)V
    .locals 9
    .param p3    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, ") offset is outside of text region "

    .line 3
    if-ltz p1, :cond_7

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 10
    move-result v1

    .line 11
    if-gt p1, v1, :cond_7

    .line 13
    if-ltz p2, :cond_6

    .line 15
    iget-object v1, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 17
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 20
    move-result v1

    .line 21
    if-gt p2, v1, :cond_6

    .line 23
    if-ge p1, p2, :cond_5

    .line 25
    invoke-static {p1, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 28
    move-result-wide v0

    .line 29
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p0, p2}, Landroidx/compose/foundation/text/input/k;->L(Landroidx/compose/ui/text/t4;)V

    .line 36
    iget-object p2, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 38
    if-eqz p2, :cond_0

    .line 40
    invoke-virtual {p2}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 43
    :cond_0
    move-object p2, p3

    .line 44
    check-cast p2, Ljava/util/Collection;

    .line 46
    if-eqz p2, :cond_4

    .line 48
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 57
    const/4 v1, 0x0

    .line 58
    if-nez v0, :cond_2

    .line 60
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 62
    const/16 v2, 0x10

    .line 64
    new-array v2, v2, [Landroidx/compose/ui/text/f$e;

    .line 66
    invoke-direct {v0, v2, v1}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 69
    iput-object v0, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 71
    :cond_2
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 74
    move-result p2

    .line 75
    :goto_0
    if-ge v1, p2, :cond_4

    .line 77
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    move-result-object v0

    .line 81
    move-object v2, v0

    .line 82
    check-cast v2, Landroidx/compose/ui/text/f$e;

    .line 84
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 86
    if-eqz v0, :cond_3

    .line 88
    invoke-virtual {v2}, Landroidx/compose/ui/text/f$e;->i()I

    .line 91
    move-result v3

    .line 92
    add-int v4, v3, p1

    .line 94
    invoke-virtual {v2}, Landroidx/compose/ui/text/f$e;->g()I

    .line 97
    move-result v3

    .line 98
    add-int v5, v3, p1

    .line 100
    const/16 v7, 0x9

    .line 102
    const/4 v8, 0x0

    .line 103
    const/4 v3, 0x0

    .line 104
    const/4 v6, 0x0

    .line 105
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/text/f$e;->f(Landroidx/compose/ui/text/f$e;Ljava/lang/Object;IILjava/lang/String;ILjava/lang/Object;)Landroidx/compose/ui/text/f$e;

    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 112
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_4
    :goto_1
    return-void

    .line 116
    :cond_5
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 118
    const-string v0, "Do not set reversed or empty range: "

    .line 120
    const-string v1, " > "

    .line 122
    invoke-static {v0, p1, v1, p2}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 125
    move-result-object p1

    .line 126
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 129
    throw p3

    .line 130
    :cond_6
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 132
    const-string p3, "end ("

    .line 134
    invoke-static {p3, p2, v0}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    move-result-object p2

    .line 138
    iget-object p3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 140
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 143
    move-result p3

    .line 144
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 147
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    move-result-object p2

    .line 151
    invoke-direct {p1, p2}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 154
    throw p1

    .line 155
    :cond_7
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 157
    const-string p3, "start ("

    .line 159
    invoke-static {p3, p1, v0}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    move-result-object p1

    .line 163
    iget-object p3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 165
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 168
    move-result p3

    .line 169
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 172
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    move-result-object p1

    .line 176
    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 179
    throw p2
.end method

.method public final M(III)V
    .locals 2

    .prologue
    .line 1
    if-ge p2, p3, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p2, v1, v0}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 13
    move-result p2

    .line 14
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 19
    move-result v0

    .line 20
    invoke-static {p3, v1, v0}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 23
    move-result p3

    .line 24
    new-instance v0, Lkotlin/Pair;

    .line 26
    invoke-static {p1}, Landroidx/compose/foundation/text/input/t;->c(I)Landroidx/compose/foundation/text/input/t;

    .line 29
    move-result-object p1

    .line 30
    invoke-static {p2, p3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 33
    move-result-wide p2

    .line 34
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 37
    move-result-object p2

    .line 38
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    iput-object v0, p0, Landroidx/compose/foundation/text/input/k;->h:Lkotlin/Pair;

    .line 43
    return-void

    .line 44
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    const-string v0, "Do not set reversed or empty range: "

    .line 48
    const-string v1, " > "

    .line 50
    invoke-static {v0, p2, v1, p3}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 53
    move-result-object p2

    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1
.end method

.method public final N(Ljava/util/List;)V
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/k;->j:Ljava/util/List;

    .line 3
    return-void
.end method

.method public final O(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/k;->G(J)V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/text/input/k;->h:Lkotlin/Pair;

    .line 9
    return-void
.end method

.method public final P(Ljava/lang/CharSequence;)V
    .locals 13
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 3
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    move-result v1

    .line 7
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 10
    move-result v2

    .line 11
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x0

    .line 16
    if-lez v3, :cond_6

    .line 18
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 21
    move-result v3

    .line 22
    if-lez v3, :cond_6

    .line 24
    move v3, v4

    .line 25
    move v5, v3

    .line 26
    move v6, v5

    .line 27
    :cond_0
    const/4 v7, 0x1

    .line 28
    if-nez v4, :cond_2

    .line 30
    invoke-interface {v0, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 33
    move-result v8

    .line 34
    invoke-interface {p1, v5}, Ljava/lang/CharSequence;->charAt(I)C

    .line 37
    move-result v9

    .line 38
    if-ne v8, v9, :cond_1

    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 42
    add-int/lit8 v5, v5, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move v4, v7

    .line 46
    :cond_2
    :goto_0
    if-nez v6, :cond_4

    .line 48
    add-int/lit8 v8, v1, -0x1

    .line 50
    invoke-interface {v0, v8}, Ljava/lang/CharSequence;->charAt(I)C

    .line 53
    move-result v8

    .line 54
    add-int/lit8 v9, v2, -0x1

    .line 56
    invoke-interface {p1, v9}, Ljava/lang/CharSequence;->charAt(I)C

    .line 59
    move-result v9

    .line 60
    if-ne v8, v9, :cond_3

    .line 62
    add-int/lit8 v1, v1, -0x1

    .line 64
    add-int/lit8 v2, v2, -0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    move v6, v7

    .line 68
    :cond_4
    :goto_1
    if-ge v3, v1, :cond_5

    .line 70
    if-ge v5, v2, :cond_5

    .line 72
    if-eqz v4, :cond_0

    .line 74
    if-eqz v6, :cond_0

    .line 76
    :cond_5
    move v8, v3

    .line 77
    move v11, v5

    .line 78
    :goto_2
    move v9, v1

    .line 79
    move v12, v2

    .line 80
    goto :goto_3

    .line 81
    :cond_6
    move v8, v4

    .line 82
    move v11, v8

    .line 83
    goto :goto_2

    .line 84
    :goto_3
    if-lt v8, v9, :cond_7

    .line 86
    if-lt v11, v12, :cond_7

    .line 88
    return-void

    .line 89
    :cond_7
    move-object v7, p0

    .line 90
    move-object v10, p1

    .line 91
    invoke-virtual/range {v7 .. v12}, Landroidx/compose/foundation/text/input/k;->D(IILjava/lang/CharSequence;II)V

    .line 94
    return-void
.end method

.method public final Q(JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;)Landroidx/compose/foundation/text/input/m;
    .locals 10
    .param p3    # Landroidx/compose/ui/text/t4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/text/t4;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;)",
            "Landroidx/compose/foundation/text/input/m;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/m;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/q4;->toString()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    const/16 v8, 0x8

    .line 11
    const/4 v9, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    move-wide v2, p1

    .line 14
    move-object v4, p3

    .line 15
    move-object v6, p4

    .line 16
    move-object v7, p5

    .line 17
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/input/m;-><init>(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    return-object v0
.end method

.method public append(C)Ljava/lang/Appendable;
    .locals 11
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 2
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v0

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 4
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v1

    const/4 v2, 0x1

    .line 5
    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/foundation/text/input/k;->z(III)V

    .line 6
    iget-object v3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 7
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v4

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v5

    .line 10
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v6

    const/16 v9, 0x18

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v3 .. v10}, Landroidx/compose/foundation/text/input/internal/q4;->e(Landroidx/compose/foundation/text/input/internal/q4;IILjava/lang/CharSequence;IIILjava/lang/Object;)V

    return-object p0
.end method

.method public append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;
    .locals 11
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    if-eqz p1, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v0

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 14
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v1

    .line 15
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/foundation/text/input/k;->z(III)V

    .line 16
    iget-object v3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 17
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v4

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v5

    const/16 v9, 0x18

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v6, p1

    .line 20
    invoke-static/range {v3 .. v10}, Landroidx/compose/foundation/text/input/internal/q4;->e(Landroidx/compose/foundation/text/input/internal/q4;IILjava/lang/CharSequence;IIILjava/lang/Object;)V

    :cond_0
    return-object p0
.end method

.method public append(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;
    .locals 11
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    if-eqz p1, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v0

    .line 23
    iget-object v1, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 24
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v1

    sub-int v2, p3, p2

    .line 25
    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/foundation/text/input/k;->z(III)V

    .line 26
    iget-object v3, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 27
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v4

    .line 28
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    move-result v5

    .line 30
    invoke-interface {p1, p2, p3}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v6

    const/16 v9, 0x18

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v3 .. v10}, Landroidx/compose/foundation/text/input/internal/q4;->e(Landroidx/compose/foundation/text/input/internal/q4;IILjava/lang/CharSequence;IIILjava/lang/Object;)V

    :cond_0
    return-object p0
.end method

.method public final b(Landroidx/compose/ui/text/f$a;II)V
    .locals 2
    .param p1    # Landroidx/compose/ui/text/f$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/k;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-string v0, "You can add styling to a [TextFieldBuffer] only from an [OutputTransformation]."

    .line 7
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->j:Ljava/util/List;

    .line 12
    if-nez v0, :cond_1

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    iput-object v0, p0, Landroidx/compose/foundation/text/input/k;->j:Ljava/util/List;

    .line 21
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->j:Ljava/util/List;

    .line 23
    if-eqz v0, :cond_2

    .line 25
    new-instance v1, Landroidx/compose/ui/text/f$e;

    .line 27
    invoke-direct {v1, p1, p2, p3}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    :cond_2
    return-void
.end method

.method public final c(Landroidx/compose/ui/text/u0;II)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/k;->b(Landroidx/compose/ui/text/f$a;II)V

    .line 4
    return-void
.end method

.method public final d(Landroidx/compose/ui/text/z3;II)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/k;->b(Landroidx/compose/ui/text/f$a;II)V

    .line 4
    return-void
.end method

.method public final e()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 3
    return-object v0
.end method

.method public final f(I)C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/q4;->b(I)C

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final h()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/input/k;->h:Lkotlin/Pair;

    .line 4
    return-void
.end method

.method public final i()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/k;->L(Landroidx/compose/ui/text/t4;)V

    .line 5
    return-void
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/k;->i:Z

    .line 3
    return v0
.end method

.method public final l()Landroidx/compose/foundation/text/input/internal/p;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->d:Landroidx/compose/foundation/text/input/internal/p;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/text/input/internal/p;

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v2, v1, v2}, Landroidx/compose/foundation/text/input/internal/p;-><init>(Landroidx/compose/foundation/text/input/internal/p;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/text/input/k;->d:Landroidx/compose/foundation/text/input/internal/p;

    .line 14
    :cond_0
    return-object v0
.end method

.method public final m()Landroidx/compose/foundation/text/input/k$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final o()Landroidx/compose/runtime/collection/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->g:Landroidx/compose/runtime/collection/d;

    .line 3
    return-object v0
.end method

.method public final p()Landroidx/compose/ui/text/t4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->f:Landroidx/compose/ui/text/t4;

    .line 3
    return-object v0
.end method

.method public final q()Lkotlin/Pair;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "Landroidx/compose/foundation/text/input/t;",
            "Landroidx/compose/ui/text/t4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->h:Lkotlin/Pair;

    .line 3
    return-object v0
.end method

.method public final r()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->c()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final s()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->a:Landroidx/compose/foundation/text/input/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final t()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->a:Landroidx/compose/foundation/text/input/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->i()Ljava/lang/CharSequence;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->c:Landroidx/compose/foundation/text/input/internal/q4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/q4;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u()Landroidx/compose/foundation/text/input/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->a:Landroidx/compose/foundation/text/input/m;

    .line 3
    return-object v0
.end method

.method public final v()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->j:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final w()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 3
    return-wide v0
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/k;->f:Landroidx/compose/ui/text/t4;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final y()Z
    .locals 2
    .annotation build Lkotlin/jvm/JvmName;
        name = "hasSelection"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/input/k;->e:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method
