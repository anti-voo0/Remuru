.class public final Landroidx/compose/runtime/composer/linkbuffer/changelist/c;
.super Ljava/lang/Object;
.source "ComposerChangeListWriter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/composer/linkbuffer/changelist/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 4 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n*L\n1#1,474:1\n176#1,16:479\n176#1,16:495\n1395#2,4:475\n1395#2,4:511\n1395#2,4:515\n1395#2,4:519\n114#3:523\n124#3:525\n529#4:524\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriter\n*L\n167#1:479,16\n172#1:495,16\n143#1:475,4\n272#1:511,4\n280#1:515,4\n288#1:519,4\n344#1:523\n344#1:525\n344#1:524\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\nJ&\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\r2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0082\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\nJ\u001f\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\'\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\nJ\r\u0010\u001f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001f\u0010\nJ#\u0010%\u001a\u00020\u00082\n\u0010\"\u001a\u00060 j\u0002`!2\u0008\u0008\u0002\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008%\u0010&J\u001e\u0010\'\u001a\u00020\u00082\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0086\u0008\u00a2\u0006\u0004\u0008\'\u0010(J*\u0010*\u001a\u00020\u00082\n\u0010)\u001a\u00060 j\u0002`!2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0086\u0008\u00a2\u0006\u0004\u0008*\u0010+J&\u0010-\u001a\u00020\u00082\u0006\u0010,\u001a\u00020\u00042\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0086\u0008\u00a2\u0006\u0004\u0008-\u0010.J\u001e\u0010/\u001a\u00020\u00082\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0086\u0008\u00a2\u0006\u0004\u0008/\u0010(J\u0015\u00102\u001a\u00020\u00082\u0006\u00101\u001a\u000200\u00a2\u0006\u0004\u00082\u00103J\u0015\u00106\u001a\u00020\u00082\u0006\u00105\u001a\u000204\u00a2\u0006\u0004\u00086\u00107J\u0015\u00108\u001a\u00020\u00082\u0006\u00105\u001a\u000204\u00a2\u0006\u0004\u00088\u00107J\u0015\u00109\u001a\u00020\u00082\u0006\u00105\u001a\u000204\u00a2\u0006\u0004\u00089\u00107J\u001d\u0010>\u001a\u00020\u00082\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<\u00a2\u0006\u0004\u0008>\u0010?J\u001f\u0010A\u001a\u00020\u00082\u0006\u0010@\u001a\u00020\u00142\u0008\u00101\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008A\u0010BJ\u0017\u0010C\u001a\u00020\u00082\u0008\u00101\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008C\u0010DJ!\u0010G\u001a\u00020\u00082\n\u0010F\u001a\u00060\u0014j\u0002`E2\u0006\u0010\u001b\u001a\u00020\u0014\u00a2\u0006\u0004\u0008G\u0010\u0018J\r\u0010H\u001a\u00020\u0008\u00a2\u0006\u0004\u0008H\u0010\nJ\u0017\u0010J\u001a\u00020\u00082\u0008\u0010I\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008J\u0010DJ\r\u0010K\u001a\u00020\u0008\u00a2\u0006\u0004\u0008K\u0010\nJ!\u0010O\u001a\u00020\u00082\u0006\u0010M\u001a\u00020L2\n\u0010N\u001a\u00060 j\u0002`!\u00a2\u0006\u0004\u0008O\u0010PJ)\u0010S\u001a\u00020\u00082\u0006\u0010M\u001a\u00020L2\n\u0010N\u001a\u00060 j\u0002`!2\u0006\u0010R\u001a\u00020Q\u00a2\u0006\u0004\u0008S\u0010TJ\u0015\u0010V\u001a\u00020\u00082\u0006\u0010U\u001a\u00020\u0014\u00a2\u0006\u0004\u0008V\u0010WJ)\u0010\\\u001a\u00020\u00082\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u00080X2\u0006\u0010[\u001a\u00020Y\u00a2\u0006\u0004\u0008\\\u0010]J\u0017\u0010_\u001a\u00020\u00082\u0008\u0010^\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008_\u0010DJ@\u0010c\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010%\"\u0004\u0008\u0001\u0010`2\u0006\u00101\u001a\u00028\u00012\u001d\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00080a\u00a2\u0006\u0002\u0008b\u00a2\u0006\u0004\u0008c\u0010dJ\u001d\u0010e\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014\u00a2\u0006\u0004\u0008e\u0010\u0018J%\u0010h\u001a\u00020\u00082\u0006\u0010f\u001a\u00020\u00142\u0006\u0010g\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014\u00a2\u0006\u0004\u0008h\u0010\u001dJ\r\u0010i\u001a\u00020\u0008\u00a2\u0006\u0004\u0008i\u0010\nJ!\u0010k\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010j\u001a\u00060\u0014j\u0002`E\u00a2\u0006\u0004\u0008k\u0010\u0018J\r\u0010l\u001a\u00020\u0008\u00a2\u0006\u0004\u0008l\u0010\nJ\u0017\u0010m\u001a\u00020\u00082\u0008\u0010^\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008m\u0010DJ\u001b\u0010o\u001a\u00020\u00082\u000c\u0010n\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000f\u00a2\u0006\u0004\u0008o\u0010(J!\u0010r\u001a\u00020\u00082\u0006\u0010q\u001a\u00020p2\n\u0010\"\u001a\u00060 j\u0002`!\u00a2\u0006\u0004\u0008r\u0010sJ%\u0010w\u001a\u00020\u00082\u000e\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010t2\u0006\u0010v\u001a\u00020p\u00a2\u0006\u0004\u0008w\u0010xJ/\u0010~\u001a\u00020\u00082\u0008\u0010z\u001a\u0004\u0018\u00010y2\u0006\u0010|\u001a\u00020{2\u0006\u0010\u001a\u001a\u00020}2\u0006\u0010\u0019\u001a\u00020}\u00a2\u0006\u0004\u0008~\u0010\u007fJ*\u0010\u0082\u0001\u001a\u00020\u00082\u0007\u0010[\u001a\u00030\u0080\u00012\u0006\u0010|\u001a\u00020{2\u0007\u0010\u0081\u0001\u001a\u00020}\u00a2\u0006\u0006\u0008\u0082\u0001\u0010\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\u0008\u00a2\u0006\u0005\u0008\u0084\u0001\u0010\nJ\u001a\u0010\u0085\u0001\u001a\u00020\u00082\u0008\u0010z\u001a\u0004\u0018\u00010y\u00a2\u0006\u0006\u0008\u0085\u0001\u0010\u0086\u0001J%\u0010\u0088\u0001\u001a\u00020\u00082\u0007\u0010\u0087\u0001\u001a\u00020\u00042\n\u0008\u0002\u0010v\u001a\u0004\u0018\u00010p\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0089\u0001J\u000f\u0010\u008a\u0001\u001a\u00020\u0008\u00a2\u0006\u0005\u0008\u008a\u0001\u0010\nJ\u000f\u0010\u008b\u0001\u001a\u00020\u0008\u00a2\u0006\u0005\u0008\u008b\u0001\u0010\nJ\u000f\u0010\u008c\u0001\u001a\u00020\u0008\u00a2\u0006\u0005\u0008\u008c\u0001\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008d\u0001\u0010\u008e\u0001R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008f\u0001\u0010\u0090\u0001\u001a\u0006\u0008\u0091\u0001\u0010\u0092\u0001\"\u0006\u0008\u0093\u0001\u0010\u0094\u0001R\'\u0010\u0099\u0001\u001a\u00020#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0004\u0008C\u0010\u001f\u001a\u0006\u0008\u0095\u0001\u0010\u0096\u0001\"\u0006\u0008\u0097\u0001\u0010\u0098\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010\u001cR\u001f\u0010\u009d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u009b\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008~\u0010\u009c\u0001R\u0018\u0010\u009e\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u008c\u0001\u0010\u001cR\u0017\u0010\u009f\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010\u001cR\u0018\u0010\u00a0\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0085\u0001\u0010\u001cR\u0017\u0010\u00a1\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010\u001cR(\u0010\u00a6\u0001\u001a\u00020\r8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0084\u0001\u0010\u00a2\u0001\u001a\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001\"\u0005\u0008`\u0010\u00a5\u0001R\u001b\u0010\u00a7\u0001\u001a\u00060 j\u0002`!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008i\u0010\u0013R\u0018\u0010\u00ab\u0001\u001a\u00030\u00a8\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001R\u0014\u0010\u00ad\u0001\u001a\u00020#8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00ac\u0001\u0010\u0096\u0001\u00a8\u0006\u00ae\u0001"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/c;",
        "",
        "Landroidx/compose/runtime/u3;",
        "composer",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/a;",
        "changeList",
        "<init>",
        "(Landroidx/compose/runtime/u3;Landroidx/compose/runtime/composer/linkbuffer/changelist/a;)V",
        "",
        "E",
        "()V",
        "G",
        "H",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/d;",
        "newMode",
        "Lkotlin/Function0;",
        "block",
        "t",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/d;Lkotlin/jvm/functions/Function0;)V",
        "J",
        "",
        "nodeIndex",
        "removeCount",
        "K",
        "(II)V",
        "to",
        "from",
        "count",
        "I",
        "(III)V",
        "F",
        "Z",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;",
        "handle",
        "",
        "resetRelativeAddressing",
        "T",
        "(JZ)V",
        "s",
        "(Lkotlin/jvm/functions/Function0;)V",
        "relativeStart",
        "u",
        "(JLkotlin/jvm/functions/Function0;)V",
        "newChangeList",
        "g0",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Lkotlin/jvm/functions/Function0;)V",
        "h0",
        "Landroidx/compose/runtime/g7;",
        "value",
        "M",
        "(Landroidx/compose/runtime/g7;)V",
        "Landroidx/compose/runtime/m6;",
        "scope",
        "N",
        "(Landroidx/compose/runtime/m6;)V",
        "a0",
        "m",
        "Landroidx/compose/runtime/y3;",
        "holder",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "after",
        "d0",
        "(Landroidx/compose/runtime/y3;Landroidx/compose/runtime/composer/linkbuffer/k;)V",
        "slotIndex",
        "e0",
        "(ILjava/lang/Object;)V",
        "c",
        "(Ljava/lang/Object;)V",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "firstTailGroupToRemove",
        "Q",
        "R",
        "data",
        "b0",
        "O",
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "sourceTable",
        "source",
        "x",
        "(Landroidx/compose/runtime/composer/linkbuffer/r;J)V",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/e;",
        "fixups",
        "y",
        "(Landroidx/compose/runtime/composer/linkbuffer/r;JLandroidx/compose/runtime/composer/linkbuffer/changelist/e;)V",
        "offset",
        "B",
        "(I)V",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/l0;",
        "action",
        "composition",
        "i",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V",
        "node",
        "f0",
        "V",
        "Lkotlin/Function2;",
        "Lkotlin/ExtensionFunctionType;",
        "c0",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V",
        "P",
        "fromNodeIndex",
        "toNodeIndex",
        "C",
        "k",
        "group",
        "l",
        "D",
        "A",
        "effect",
        "Y",
        "Landroidx/compose/runtime/internal/m0;",
        "effectiveNodeIndexOut",
        "g",
        "(Landroidx/compose/runtime/internal/m0;J)V",
        "",
        "nodes",
        "effectiveNodeIndex",
        "d",
        "(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V",
        "Landroidx/compose/runtime/u4;",
        "resolvedState",
        "Landroidx/compose/runtime/m0;",
        "parentContext",
        "Landroidx/compose/runtime/v4;",
        "e",
        "(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V",
        "Landroidx/compose/runtime/j1;",
        "reference",
        "L",
        "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V",
        "j",
        "h",
        "(Landroidx/compose/runtime/u4;)V",
        "other",
        "v",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V",
        "n",
        "S",
        "f",
        "a",
        "Landroidx/compose/runtime/u3;",
        "b",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/a;",
        "p",
        "()Landroidx/compose/runtime/composer/linkbuffer/changelist/a;",
        "W",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;)V",
        "q",
        "()Z",
        "X",
        "(Z)V",
        "implicitRootStart",
        "pendingUps",
        "Landroidx/compose/runtime/c9;",
        "Ljava/util/ArrayList;",
        "pendingDownNodes",
        "removeFromNodeIndex",
        "moveFromNodeIndex",
        "moveToNodeIndex",
        "moveCount",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/d;",
        "o",
        "()Landroidx/compose/runtime/composer/linkbuffer/changelist/d;",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/d;)V",
        "addressMode",
        "editorCurrentPosition",
        "Landroidx/compose/runtime/composer/linkbuffer/e0;",
        "r",
        "()Landroidx/compose/runtime/composer/linkbuffer/e0;",
        "reader",
        "z",
        "isInAnchorMode",
        "runtime"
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
        "SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 4 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n*L\n1#1,474:1\n176#1,16:479\n176#1,16:495\n1395#2,4:475\n1395#2,4:511\n1395#2,4:515\n1395#2,4:519\n114#3:523\n124#3:525\n529#4:524\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriter\n*L\n167#1:479,16\n172#1:495,16\n143#1:475,4\n272#1:511,4\n280#1:515,4\n288#1:519,4\n344#1:523\n344#1:525\n344#1:524\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z

.field private d:I

.field private final e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/u3;Landroidx/compose/runtime/composer/linkbuffer/changelist/a;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/linkbuffer/changelist/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-static {p2, p1, p2}, Landroidx/compose/runtime/c9;->d(Ljava/util/ArrayList;ILkotlin/jvm/internal/DefaultConstructorMarker;)Ljava/util/ArrayList;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 18
    const/4 p1, -0x1

    .line 19
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->f:I

    .line 21
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->g:I

    .line 23
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->h:I

    .line 25
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 27
    sget-object p1, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->AbsoluteAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 29
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 31
    const-wide/16 p1, -0x1

    .line 33
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 35
    return-void
.end method

.method private final E()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 4
    return-void
.end method

.method private final F()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->d:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->S(I)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->d:I

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 15
    invoke-static {v0}, Landroidx/compose/runtime/c9;->j(Ljava/util/ArrayList;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 23
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 25
    invoke-static {v1}, Landroidx/compose/runtime/c9;->o(Ljava/util/ArrayList;)[Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->q([Ljava/lang/Object;)V

    .line 32
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 37
    :cond_1
    return-void
.end method

.method private final G()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->Q()J

    .line 10
    move-result-wide v2

    .line 11
    iget-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 13
    cmp-long v0, v0, v2

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v5, 0x2

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v1, p0

    .line 21
    invoke-static/range {v1 .. v6}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->U(Landroidx/compose/runtime/composer/linkbuffer/changelist/c;JZILjava/lang/Object;)V

    .line 24
    :cond_0
    return-void
.end method

.method private final H()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->Q()J

    .line 10
    move-result-wide v2

    .line 11
    const/4 v5, 0x2

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    invoke-static/range {v1 .. v6}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->U(Landroidx/compose/runtime/composer/linkbuffer/changelist/c;JZILjava/lang/Object;)V

    .line 18
    return-void
.end method

.method private final I(III)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->z(III)V

    .line 9
    return-void
.end method

.method private final J()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 3
    if-lez v0, :cond_1

    .line 5
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->f:I

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ltz v1, :cond_0

    .line 10
    invoke-direct {p0, v1, v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->K(II)V

    .line 13
    iput v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->f:I

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->h:I

    .line 18
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->g:I

    .line 20
    invoke-direct {p0, v1, v3, v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->I(III)V

    .line 23
    iput v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->h:I

    .line 25
    iput v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->g:I

    .line 27
    :goto_0
    const/4 v0, 0x0

    .line 28
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 30
    :cond_1
    return-void
.end method

.method private final K(II)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->E(II)V

    .line 9
    return-void
.end method

.method public static synthetic U(Landroidx/compose/runtime/composer/linkbuffer/changelist/c;JZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->T(JZ)V

    .line 9
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/runtime/composer/linkbuffer/changelist/c;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic b(Landroidx/compose/runtime/composer/linkbuffer/changelist/c;J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 3
    return-void
.end method

.method private final r()Landroidx/compose/runtime/composer/linkbuffer/e0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final t(Landroidx/compose/runtime/composer/linkbuffer/changelist/d;Lkotlin/jvm/functions/Function0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/changelist/d;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 3
    iget-wide v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 5
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 7
    const-wide/16 v3, -0x1

    .line 9
    :try_start_0
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 14
    sget-object p1, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->RelativeAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 16
    if-ne v0, p1, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide v1, v3

    .line 20
    :goto_0
    iput-wide v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 26
    sget-object p2, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->RelativeAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 28
    if-ne v0, p2, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-wide v1, v3

    .line 32
    :goto_1
    iput-wide v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 34
    throw p1
.end method

.method public static synthetic w(Landroidx/compose/runtime/composer/linkbuffer/changelist/c;Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;ILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->v(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method public final B(I)V
    .locals 2

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-nez v0, :cond_1

    .line 8
    const-string v0, "Offset must not be negative"

    .line 10
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 13
    :cond_1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->H()V

    .line 16
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->y(I)V

    .line 21
    const-wide/16 v0, -0x1

    .line 23
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 25
    return-void
.end method

.method public final C(III)V
    .locals 2

    .prologue
    .line 1
    if-lez p3, :cond_1

    .line 3
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 5
    if-lez v0, :cond_0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->g:I

    .line 9
    if-ne v1, p1, :cond_0

    .line 11
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->h:I

    .line 13
    if-ne v1, p2, :cond_0

    .line 15
    add-int/2addr v0, p3

    .line 16
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 22
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->h:I

    .line 24
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->g:I

    .line 26
    iput p3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 28
    :cond_1
    return-void
.end method

.method public final D()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 6
    invoke-static {v0}, Landroidx/compose/runtime/c9;->j(Ljava/util/ArrayList;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 14
    invoke-static {v0}, Landroidx/compose/runtime/c9;->m(Ljava/util/ArrayList;)Ljava/lang/Object;

    .line 17
    return-void

    .line 18
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->d:I

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 22
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->d:I

    .line 24
    return-void
.end method

.method public final L(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/j1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->A(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V

    .line 6
    const-wide/16 p1, -0x1

    .line 8
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 10
    return-void
.end method

.method public final M(Landroidx/compose/runtime/g7;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/g7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->B(Landroidx/compose/runtime/g7;)V

    .line 9
    return-void
.end method

.method public final N(Landroidx/compose/runtime/m6;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->C(Landroidx/compose/runtime/m6;)V

    .line 6
    return-void
.end method

.method public final O()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->D()V

    .line 9
    return-void
.end method

.method public final P(II)V
    .locals 1

    .prologue
    .line 1
    if-lez p2, :cond_1

    .line 3
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->f:I

    .line 5
    if-ne v0, p1, :cond_0

    .line 7
    iget p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 9
    add-int/2addr p1, p2

    .line 10
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 16
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->f:I

    .line 18
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 20
    :cond_1
    return-void
.end method

.method public final Q(II)V
    .locals 1

    .prologue
    .line 1
    if-gez p1, :cond_1

    .line 3
    if-lez p2, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    return-void

    .line 7
    :cond_1
    :goto_0
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 10
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 12
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->F(II)V

    .line 15
    return-void
.end method

.method public final R()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->G()V

    .line 6
    const-wide/16 v0, -0x1

    .line 8
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 10
    return-void
.end method

.method public final S()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->d:I

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->f:I

    .line 15
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->g:I

    .line 17
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->h:I

    .line 19
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->i:I

    .line 21
    const-wide/16 v0, -0x1

    .line 23
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 25
    return-void
.end method

.method public final T(JZ)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 3
    sget-object v1, Landroidx/compose/runtime/composer/linkbuffer/changelist/c$a;->a:[I

    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_6

    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v0, v2, :cond_5

    .line 17
    const/4 v2, 0x3

    .line 18
    if-ne v0, v2, :cond_4

    .line 20
    long-to-int v0, p1

    .line 21
    const/4 v2, -0x1

    .line 22
    if-ne v0, v2, :cond_0

    .line 24
    const/16 v2, 0x20

    .line 26
    ushr-long v2, p1, v2

    .line 28
    long-to-int v2, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 32
    invoke-virtual {v2}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2, v0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->e0(I)I

    .line 39
    move-result v2

    .line 40
    :goto_0
    iget-wide v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 42
    long-to-int v3, v3

    .line 43
    if-ne v2, v3, :cond_1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v1, 0x0

    .line 47
    :goto_1
    if-nez v1, :cond_2

    .line 49
    const-string v1, "Relative addressing only supports navigating to a child of the current group"

    .line 51
    invoke-static {v1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 54
    :cond_2
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 56
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->L()V

    .line 59
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 61
    invoke-virtual {v1}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/composer/linkbuffer/e0;->j(I)I

    .line 68
    move-result v1

    .line 69
    :goto_2
    if-eq v1, v0, :cond_3

    .line 71
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 73
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->K()V

    .line 76
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 78
    invoke-virtual {v2}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2, v1}, Landroidx/compose/runtime/composer/linkbuffer/e0;->a0(I)I

    .line 85
    move-result v1

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    if-eqz p3, :cond_7

    .line 89
    sget-object p3, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->AbsoluteAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 91
    iput-object p3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 93
    goto :goto_3

    .line 94
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 96
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 99
    throw p1

    .line 100
    :cond_5
    iget-object p3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 102
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 104
    invoke-virtual {v0}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->L()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p3, v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->H(Landroidx/compose/runtime/composer/linkbuffer/t;J)V

    .line 119
    goto :goto_3

    .line 120
    :cond_6
    iget-object p3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 122
    invoke-virtual {p3, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->I(J)V

    .line 125
    :cond_7
    :goto_3
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 127
    return-void
.end method

.method public final V(Landroidx/compose/runtime/composer/linkbuffer/changelist/d;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 3
    return-void
.end method

.method public final W(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    return-void
.end method

.method public final X(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 3
    return-void
.end method

.method public final Y(Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->J(Lkotlin/jvm/functions/Function0;)V

    .line 6
    return-void
.end method

.method public final Z()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->e:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->d:I

    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->f:I

    .line 12
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->g:I

    .line 14
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->h:I

    .line 16
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->AbsoluteAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 18
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 20
    const-wide/16 v0, -0x1

    .line 22
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 24
    return-void
.end method

.method public final a0(Landroidx/compose/runtime/m6;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->M(Landroidx/compose/runtime/m6;)V

    .line 6
    return-void
.end method

.method public final b0(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->N(Ljava/lang/Object;)V

    .line 9
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->j(Ljava/lang/Object;)V

    .line 9
    return-void
.end method

.method public final c0(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(TV;",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-TV;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->O(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 9
    return-void
.end method

.method public final d(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/internal/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/runtime/internal/m0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->l(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V

    .line 6
    return-void
.end method

.method public final d0(Landroidx/compose/runtime/y3;Landroidx/compose/runtime/composer/linkbuffer/k;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/y3;->c()Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 13
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->Q(Landroidx/compose/runtime/y3;Landroidx/compose/runtime/composer/linkbuffer/k;)V

    .line 16
    :cond_0
    return-void
.end method

.method public final e(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/u4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->m(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V

    .line 6
    return-void
.end method

.method public final e0(ILjava/lang/Object;)V
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->P(ILjava/lang/Object;)V

    .line 9
    return-void
.end method

.method public final f()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->n()V

    .line 9
    return-void
.end method

.method public final f0(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->T(Ljava/lang/Object;)V

    .line 9
    return-void
.end method

.method public final g(Landroidx/compose/runtime/internal/m0;J)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/internal/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->o(Landroidx/compose/runtime/internal/m0;J)V

    .line 9
    iput-wide p2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 11
    return-void
.end method

.method public final g0(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/a;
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
            "Landroidx/compose/runtime/composer/linkbuffer/changelist/a;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    :try_start_0
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 5
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 14
    throw p1
.end method

.method public final h(Landroidx/compose/runtime/u4;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/u4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->p(Landroidx/compose/runtime/u4;)V

    .line 8
    :cond_0
    return-void
.end method

.method public final h0(Lkotlin/jvm/functions/Function0;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    iput-boolean v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 6
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 15
    throw p1
.end method

.method public final i(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/l0;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/l0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->r(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V

    .line 6
    return-void
.end method

.method public final j()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->s()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->d:I

    .line 9
    return-void
.end method

.method public final k()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 4
    return-void
.end method

.method public final l(II)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 4
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->a:Landroidx/compose/runtime/u3;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/runtime/u3;->A1()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/composer/linkbuffer/e0;->k(I)I

    .line 16
    move-result p2

    .line 17
    const/high16 v0, 0x800000

    .line 19
    and-int v1, p2, v0

    .line 21
    if-ne v1, v0, :cond_0

    .line 23
    const/4 p2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const v0, 0x7fffff

    .line 28
    and-int/2addr p2, v0

    .line 29
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->P(II)V

    .line 32
    return-void
.end method

.method public final m(Landroidx/compose/runtime/m6;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->t(Landroidx/compose/runtime/m6;)V

    .line 6
    return-void
.end method

.method public final n()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->k()V

    .line 9
    const-wide/16 v0, -0x1

    .line 11
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 13
    return-void
.end method

.method public final o()Landroidx/compose/runtime/composer/linkbuffer/changelist/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 3
    return-object v0
.end method

.method public final p()Landroidx/compose/runtime/composer/linkbuffer/changelist/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    return-object v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->c:Z

    .line 3
    return v0
.end method

.method public final s(Lkotlin/jvm/functions/Function0;)V
    .locals 4
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, -0x1

    .line 3
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 5
    sget-object v2, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->AnchorAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 7
    iget-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 9
    iput-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 11
    :try_start_0
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iput-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 16
    sget-object p1, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->RelativeAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 18
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    iput-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 24
    sget-object v2, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->RelativeAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 26
    iput-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 28
    throw p1
.end method

.method public final u(JLkotlin/jvm/functions/Function0;)V
    .locals 4
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 3
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->RelativeAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 5
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 7
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 9
    const-wide/16 v2, -0x1

    .line 11
    :try_start_0
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iput-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 16
    if-ne v1, v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide p1, v2

    .line 20
    :goto_0
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p3

    .line 24
    iput-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 26
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->RelativeAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 28
    if-ne v1, v0, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-wide p1, v2

    .line 32
    :goto_1
    iput-wide p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->k:J

    .line 34
    throw p3
.end method

.method public final v(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/internal/m0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->u(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V

    .line 6
    return-void
.end method

.method public final x(Landroidx/compose/runtime/composer/linkbuffer/r;J)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/r;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide/16 v0, -0x1

    .line 3
    cmp-long v0, p2, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 12
    const-string v0, "Tried moving from an unspecified position"

    .line 14
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 17
    :cond_1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 20
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 23
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 26
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 28
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->w(Landroidx/compose/runtime/composer/linkbuffer/r;J)V

    .line 31
    return-void
.end method

.method public final y(Landroidx/compose/runtime/composer/linkbuffer/r;JLandroidx/compose/runtime/composer/linkbuffer/changelist/e;)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/composer/linkbuffer/changelist/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide/16 v0, -0x1

    .line 3
    cmp-long v0, p2, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 12
    const-string v0, "Tried moving from an unspecified position"

    .line 14
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 17
    :cond_1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->F()V

    .line 20
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->G()V

    .line 23
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->J()V

    .line 26
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/linkbuffer/changelist/a;

    .line 28
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/linkbuffer/changelist/a;->x(Landroidx/compose/runtime/composer/linkbuffer/r;JLandroidx/compose/runtime/composer/linkbuffer/changelist/e;)V

    .line 31
    return-void
.end method

.method public final z()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/c;->j:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 3
    sget-object v1, Landroidx/compose/runtime/composer/linkbuffer/changelist/d;->AnchorAddressing:Landroidx/compose/runtime/composer/linkbuffer/changelist/d;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method
