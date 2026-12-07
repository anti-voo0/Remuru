.class public final Landroidx/compose/runtime/composer/gapbuffer/changelist/c;
.super Ljava/lang/Object;
.source "ComposerChangeListWriter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/composer/gapbuffer/changelist/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Stack.kt\nandroidx/compose/runtime/IntStack\n*L\n1#1,477:1\n1395#2,4:478\n1395#2,4:482\n1395#2,4:486\n1395#2,4:491\n84#3:490\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ComposerChangeListWriter\n*L\n162#1:478,4\n251#1:482,4\n309#1:486,4\n449#1:491,4\n449#1:490\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ba\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001>B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\'\u0010 \u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\"\u0010\nJ\u0015\u0010$\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u0018\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010&\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u0018\u00a2\u0006\u0004\u0008&\u0010%J\r\u0010\'\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\'\u0010\nJ&\u0010+\u001a\u00020\u00082\u0006\u0010(\u001a\u00020\u00042\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00080)H\u0086\u0008\u00a2\u0006\u0004\u0008+\u0010,J\u001e\u0010-\u001a\u00020\u00082\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00080)H\u0086\u0008\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u00101\u001a\u00020\u00082\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\u00081\u00102J\u0015\u00105\u001a\u00020\u00082\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00085\u00106J\u0015\u00107\u001a\u00020\u00082\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00087\u00106J\u0015\u00108\u001a\u00020\u00082\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00088\u00106J\u001f\u0010:\u001a\u00020\u00082\u0008\u00100\u001a\u0004\u0018\u00010\u00012\u0006\u00109\u001a\u00020\u0018\u00a2\u0006\u0004\u0008:\u0010;J\'\u0010<\u001a\u00020\u00082\u0008\u00100\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0018\u00a2\u0006\u0004\u0008<\u0010=J\u001f\u0010>\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u00100\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008>\u0010?J\u0015\u0010@\u001a\u00020\u00082\u0006\u0010\u001f\u001a\u00020\u0018\u00a2\u0006\u0004\u0008@\u0010%J\r\u0010A\u001a\u00020\u0008\u00a2\u0006\u0004\u0008A\u0010\nJ\u0017\u0010C\u001a\u00020\u00082\u0008\u0010B\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008C\u0010DJ\r\u0010E\u001a\u00020\u0008\u00a2\u0006\u0004\u0008E\u0010\nJ\r\u0010F\u001a\u00020\u0008\u00a2\u0006\u0004\u0008F\u0010\nJ\r\u0010G\u001a\u00020\u0008\u00a2\u0006\u0004\u0008G\u0010\nJ\r\u0010H\u001a\u00020\u0008\u00a2\u0006\u0004\u0008H\u0010\nJ\u001d\u0010J\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020I\u00a2\u0006\u0004\u0008J\u0010KJ%\u0010N\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020I2\u0006\u0010M\u001a\u00020L\u00a2\u0006\u0004\u0008N\u0010OJ\u0015\u0010Q\u001a\u00020\u00082\u0006\u0010P\u001a\u00020\u0018\u00a2\u0006\u0004\u0008Q\u0010%J)\u0010V\u001a\u00020\u00082\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u00080R2\u0006\u0010U\u001a\u00020S\u00a2\u0006\u0004\u0008V\u0010WJ\u0017\u0010Y\u001a\u00020\u00082\u0008\u0010X\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008Y\u0010DJ@\u0010^\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010Z\"\u0004\u0008\u0001\u0010[2\u0006\u00100\u001a\u00028\u00012\u001d\u0010*\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00080\\\u00a2\u0006\u0002\u0008]\u00a2\u0006\u0004\u0008^\u0010_J\u001d\u0010Z\u001a\u00020\u00082\u0006\u0010`\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018\u00a2\u0006\u0004\u0008Z\u0010\u001cJ%\u0010a\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018\u00a2\u0006\u0004\u0008a\u0010!J\r\u0010b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008b\u0010\nJ\r\u0010c\u001a\u00020\u0008\u00a2\u0006\u0004\u0008c\u0010\nJ\u001d\u0010e\u001a\u00020\u00082\u0006\u0010`\u001a\u00020\u00182\u0006\u0010d\u001a\u00020\u0018\u00a2\u0006\u0004\u0008e\u0010\u001cJ\r\u0010f\u001a\u00020\u0008\u00a2\u0006\u0004\u0008f\u0010\nJ\u0017\u0010g\u001a\u00020\u00082\u0008\u0010X\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008g\u0010DJ\u001b\u0010i\u001a\u00020\u00082\u000c\u0010h\u001a\u0008\u0012\u0004\u0012\u00020\u00080)\u00a2\u0006\u0004\u0008i\u0010.J\u001d\u0010l\u001a\u00020\u00082\u0006\u0010k\u001a\u00020j2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008l\u0010mJ%\u0010q\u001a\u00020\u00082\u000e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010n2\u0006\u0010p\u001a\u00020j\u00a2\u0006\u0004\u0008q\u0010rJ/\u0010x\u001a\u00020\u00082\u0008\u0010t\u001a\u0004\u0018\u00010s2\u0006\u0010v\u001a\u00020u2\u0006\u0010\u001e\u001a\u00020w2\u0006\u0010\u001d\u001a\u00020w\u00a2\u0006\u0004\u0008x\u0010yJ%\u0010|\u001a\u00020\u00082\u0006\u0010U\u001a\u00020z2\u0006\u0010v\u001a\u00020u2\u0006\u0010{\u001a\u00020w\u00a2\u0006\u0004\u0008|\u0010}J\r\u0010~\u001a\u00020\u0008\u00a2\u0006\u0004\u0008~\u0010\nJ$\u0010\u0080\u0001\u001a\u00020\u00082\u0006\u0010\u007f\u001a\u00020\u00042\n\u0008\u0002\u0010p\u001a\u0004\u0018\u00010j\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\u0008\u00a2\u0006\u0005\u0008\u0082\u0001\u0010\nJ\r\u0010[\u001a\u00020\u0008\u00a2\u0006\u0004\u0008[\u0010\nJ\u000f\u0010\u0083\u0001\u001a\u00020\u0008\u00a2\u0006\u0005\u0008\u0083\u0001\u0010\nR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008>\u0010\u0084\u0001R\'\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008q\u0010\u0085\u0001\u001a\u0006\u0008\u0086\u0001\u0010\u0087\u0001\"\u0006\u0008\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008x\u0010GR\u0018\u0010\u008d\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0083\u0001\u0010\u008c\u0001R&\u0010\u0091\u0001\u001a\u00020\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\u0008l\u0010G\u001a\u0006\u0008\u008e\u0001\u0010\u008f\u0001\"\u0005\u0008\u0090\u0001\u0010\u000fR\u0017\u0010\u0092\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010 R\u0017\u0010\u0093\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010 R\u001f\u0010\u0096\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0094\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008~\u0010\u0095\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010 R\u0017\u0010\u0097\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010 R\u0017\u0010\u0098\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010 R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010 R\u0018\u0010\u009c\u0001\u001a\u00030\u0099\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u009a\u0001\u0010\u009b\u0001R\u0014\u0010\u009e\u0001\u001a\u00020\u000c8F\u00a2\u0006\u0008\u001a\u0006\u0008\u009d\u0001\u0010\u008f\u0001\u00a8\u0006\u009f\u0001"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/c;",
        "",
        "Landroidx/compose/runtime/m2;",
        "composer",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;",
        "changeList",
        "<init>",
        "(Landroidx/compose/runtime/m2;Landroidx/compose/runtime/composer/gapbuffer/changelist/a;)V",
        "",
        "D",
        "()V",
        "F",
        "",
        "useParentSlot",
        "G",
        "(Z)V",
        "n",
        "Landroidx/compose/runtime/composer/gapbuffer/e;",
        "anchor",
        "m",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;)V",
        "forParent",
        "K",
        "J",
        "",
        "removeFrom",
        "moveCount",
        "M",
        "(II)V",
        "to",
        "from",
        "count",
        "I",
        "(III)V",
        "E",
        "location",
        "A",
        "(I)V",
        "B",
        "N",
        "newChangeList",
        "Lkotlin/Function0;",
        "block",
        "h0",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Lkotlin/jvm/functions/Function0;)V",
        "i0",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/runtime/g7;",
        "value",
        "Q",
        "(Landroidx/compose/runtime/g7;)V",
        "Landroidx/compose/runtime/m6;",
        "scope",
        "R",
        "(Landroidx/compose/runtime/m6;)V",
        "a0",
        "k",
        "groupSlotIndex",
        "f0",
        "(Ljava/lang/Object;I)V",
        "c0",
        "(Ljava/lang/Object;Landroidx/compose/runtime/composer/gapbuffer/e;I)V",
        "a",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;Ljava/lang/Object;)V",
        "b0",
        "U",
        "data",
        "d0",
        "(Ljava/lang/Object;)V",
        "l",
        "g",
        "Z",
        "S",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "v",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;)V",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/d;",
        "fixups",
        "w",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/changelist/d;)V",
        "offset",
        "x",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/l0;",
        "action",
        "composition",
        "f",
        "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V",
        "node",
        "g0",
        "T",
        "V",
        "Lkotlin/Function2;",
        "Lkotlin/ExtensionFunctionType;",
        "e0",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V",
        "nodeIndex",
        "z",
        "O",
        "i",
        "group",
        "j",
        "C",
        "y",
        "effect",
        "Y",
        "Landroidx/compose/runtime/internal/m0;",
        "effectiveNodeIndexOut",
        "e",
        "(Landroidx/compose/runtime/internal/m0;Landroidx/compose/runtime/composer/gapbuffer/e;)V",
        "",
        "nodes",
        "effectiveNodeIndex",
        "b",
        "(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V",
        "Landroidx/compose/runtime/u4;",
        "resolvedState",
        "Landroidx/compose/runtime/m0;",
        "parentContext",
        "Landroidx/compose/runtime/v4;",
        "c",
        "(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V",
        "Landroidx/compose/runtime/j1;",
        "reference",
        "P",
        "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V",
        "h",
        "other",
        "t",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V",
        "o",
        "d",
        "Landroidx/compose/runtime/m2;",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;",
        "p",
        "()Landroidx/compose/runtime/composer/gapbuffer/changelist/a;",
        "W",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;)V",
        "startedGroup",
        "Landroidx/compose/runtime/a3;",
        "Landroidx/compose/runtime/a3;",
        "startedGroups",
        "q",
        "()Z",
        "X",
        "implicitRootStart",
        "writersReaderDelta",
        "pendingUps",
        "Landroidx/compose/runtime/c9;",
        "Ljava/util/ArrayList;",
        "pendingDownNodes",
        "moveFrom",
        "moveTo",
        "Landroidx/compose/runtime/composer/gapbuffer/l;",
        "s",
        "()Landroidx/compose/runtime/composer/gapbuffer/l;",
        "reader",
        "r",
        "pastParent",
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
        "SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Stack.kt\nandroidx/compose/runtime/IntStack\n*L\n1#1,477:1\n1395#2,4:478\n1395#2,4:482\n1395#2,4:486\n1395#2,4:491\n84#3:490\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ComposerChangeListWriter\n*L\n162#1:478,4\n251#1:482,4\n309#1:486,4\n449#1:491,4\n449#1:490\n*E\n"
    }
.end annotation


# static fields
.field public static final m:Landroidx/compose/runtime/composer/gapbuffer/changelist/c$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final n:I = 0x8

.field private static final o:I = -0x2


# instance fields
.field private final a:Landroidx/compose/runtime/m2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z

.field private final d:Landroidx/compose/runtime/a3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z

.field private f:I

.field private g:I

.field private final h:Ljava/util/ArrayList;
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

.field private i:I

.field private j:I

.field private k:I

.field private l:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->m:Landroidx/compose/runtime/composer/gapbuffer/changelist/c$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/m2;Landroidx/compose/runtime/composer/gapbuffer/changelist/a;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/m2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/gapbuffer/changelist/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 8
    new-instance p1, Landroidx/compose/runtime/a3;

    .line 10
    invoke-direct {p1}, Landroidx/compose/runtime/a3;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 18
    const/4 p2, 0x0

    .line 19
    invoke-static {p2, p1, p2}, Landroidx/compose/runtime/c9;->d(Ljava/util/ArrayList;ILkotlin/jvm/internal/DefaultConstructorMarker;)Ljava/util/ArrayList;

    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 25
    const/4 p1, -0x1

    .line 26
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->i:I

    .line 28
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->j:I

    .line 30
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->k:I

    .line 32
    return-void
.end method

.method private final D()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    return-void
.end method

.method private final E()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->g:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->P(I)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->g:I

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 15
    invoke-static {v0}, Landroidx/compose/runtime/c9;->j(Ljava/util/ArrayList;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 23
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 25
    invoke-static {v1}, Landroidx/compose/runtime/c9;->o(Ljava/util/ArrayList;)[Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->o([Ljava/lang/Object;)V

    .line 32
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 37
    :cond_1
    return-void
.end method

.method private final F()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->L(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 7
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->N()V

    .line 10
    return-void
.end method

.method private final G(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->K(Z)V

    .line 4
    return-void
.end method

.method static H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->K(Z)V

    .line 9
    return-void
.end method

.method private final I(III)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->A(III)V

    .line 9
    return-void
.end method

.method private final J()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 3
    if-lez v0, :cond_1

    .line 5
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->i:I

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ltz v1, :cond_0

    .line 10
    invoke-direct {p0, v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->M(II)V

    .line 13
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->i:I

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->k:I

    .line 18
    iget v3, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->j:I

    .line 20
    invoke-direct {p0, v1, v3, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->I(III)V

    .line 23
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->j:I

    .line 25
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->k:I

    .line 27
    :goto_0
    const/4 v0, 0x0

    .line 28
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 30
    :cond_1
    return-void
.end method

.method private final K(Z)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->z()I

    .line 12
    move-result p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 16
    invoke-virtual {p1}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->m()I

    .line 23
    move-result p1

    .line 24
    :goto_0
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 26
    sub-int v0, p1, v0

    .line 28
    if-ltz v0, :cond_1

    .line 30
    const/4 v1, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/4 v1, 0x0

    .line 33
    :goto_1
    if-nez v1, :cond_2

    .line 35
    const-string v1, "Tried to seek backward"

    .line 37
    invoke-static {v1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 40
    :cond_2
    if-lez v0, :cond_3

    .line 42
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 44
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->i(I)V

    .line 47
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 49
    :cond_3
    return-void
.end method

.method static synthetic L(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->K(Z)V

    .line 9
    return-void
.end method

.method private final M(II)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->F(II)V

    .line 9
    return-void
.end method

.method private final m(Landroidx/compose/runtime/composer/gapbuffer/e;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    invoke-static {p0, v1, v2, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->t(Landroidx/compose/runtime/composer/gapbuffer/e;)V

    .line 12
    iput-boolean v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->c:Z

    .line 14
    return-void
.end method

.method private final n()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-static {p0, v0, v2, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 15
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->u()V

    .line 20
    iput-boolean v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->c:Z

    .line 22
    :cond_0
    return-void
.end method

.method private final s()Landroidx/compose/runtime/composer/gapbuffer/l;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static synthetic u(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;ILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->t(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/l;->m()I

    .line 12
    move-result v1

    .line 13
    sub-int/2addr p1, v1

    .line 14
    add-int/2addr p1, v0

    .line 15
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 17
    return-void
.end method

.method public final B(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 3
    return-void
.end method

.method public final C()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 6
    invoke-static {v0}, Landroidx/compose/runtime/c9;->j(Ljava/util/ArrayList;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 14
    invoke-static {v0}, Landroidx/compose/runtime/c9;->m(Ljava/util/ArrayList;)Ljava/lang/Object;

    .line 17
    return-void

    .line 18
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->g:I

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 22
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->g:I

    .line 24
    return-void
.end method

.method public final N()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->C()I

    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->z()I

    .line 22
    move-result v1

    .line 23
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 25
    const/4 v3, -0x2

    .line 26
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/a3;->i(I)I

    .line 29
    move-result v2

    .line 30
    if-eq v2, v1, :cond_0

    .line 32
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->n()V

    .line 35
    if-lez v1, :cond_0

    .line 37
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/l;->a(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 40
    move-result-object v0

    .line 41
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 43
    invoke-virtual {v2, v1}, Landroidx/compose/runtime/a3;->l(I)V

    .line 46
    invoke-direct {p0, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->m(Landroidx/compose/runtime/composer/gapbuffer/e;)V

    .line 49
    :cond_0
    return-void
.end method

.method public final O()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->c:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->Z()V

    .line 11
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l()V

    .line 14
    :cond_0
    return-void
.end method

.method public final P(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V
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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->B(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V

    .line 6
    return-void
.end method

.method public final Q(Landroidx/compose/runtime/g7;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/g7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->C(Landroidx/compose/runtime/g7;)V

    .line 6
    return-void
.end method

.method public final R(Landroidx/compose/runtime/m6;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->D(Landroidx/compose/runtime/m6;)V

    .line 6
    return-void
.end method

.method public final S()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->E()V

    .line 9
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 11
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/l;->s()I

    .line 20
    move-result v1

    .line 21
    add-int/2addr v1, v0

    .line 22
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 24
    return-void
.end method

.method public final T(II)V
    .locals 1

    .prologue
    .line 1
    if-lez p2, :cond_3

    .line 3
    if-ltz p1, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 10
    const-string v0, "Invalid remove index "

    .line 12
    invoke-static {v0, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 15
    :cond_1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->i:I

    .line 17
    if-ne v0, p1, :cond_2

    .line 19
    iget p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 21
    add-int/2addr p1, p2

    .line 22
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 24
    return-void

    .line 25
    :cond_2
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 28
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->i:I

    .line 30
    iput p2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 32
    :cond_3
    return-void
.end method

.method public final U()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->G()V

    .line 6
    return-void
.end method

.method public final V()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->c:Z

    .line 4
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 6
    iput v0, v1, Landroidx/compose/runtime/a3;->b:I

    .line 8
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 13
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->g:I

    .line 15
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 20
    const/4 v1, -0x1

    .line 21
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->i:I

    .line 23
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->j:I

    .line 25
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->k:I

    .line 27
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 29
    return-void
.end method

.method public final W(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/changelist/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    return-void
.end method

.method public final X(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->H(Lkotlin/jvm/functions/Function0;)V

    .line 6
    return-void
.end method

.method public final Z()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->I()V

    .line 6
    return-void
.end method

.method public final a(Landroidx/compose/runtime/composer/gapbuffer/e;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->j(Landroidx/compose/runtime/composer/gapbuffer/e;Ljava/lang/Object;)V

    .line 6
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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->J(Landroidx/compose/runtime/m6;)V

    .line 6
    return-void
.end method

.method public final b(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V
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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->k(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V

    .line 6
    return-void
.end method

.method public final b0(I)V
    .locals 1

    .prologue
    .line 1
    if-lez p1, :cond_0

    .line 3
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->F()V

    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->K(I)V

    .line 11
    :cond_0
    return-void
.end method

.method public final c(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V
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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->l(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V

    .line 6
    return-void
.end method

.method public final c0(Ljava/lang/Object;Landroidx/compose/runtime/composer/gapbuffer/e;I)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->L(Ljava/lang/Object;Landroidx/compose/runtime/composer/gapbuffer/e;I)V

    .line 6
    return-void
.end method

.method public final d()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->m()V

    .line 12
    return-void
.end method

.method public final d0(Ljava/lang/Object;)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->M(Ljava/lang/Object;)V

    .line 12
    return-void
.end method

.method public final e(Landroidx/compose/runtime/internal/m0;Landroidx/compose/runtime/composer/gapbuffer/e;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/internal/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->n(Landroidx/compose/runtime/internal/m0;Landroidx/compose/runtime/composer/gapbuffer/e;)V

    .line 9
    return-void
.end method

.method public final e0(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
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
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->N(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 9
    return-void
.end method

.method public final f(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V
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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->p(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V

    .line 6
    return-void
.end method

.method public final f0(Ljava/lang/Object;I)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->K(Z)V

    .line 5
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->O(Ljava/lang/Object;I)V

    .line 10
    return-void
.end method

.method public final g()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->z()I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 13
    const/4 v2, -0x1

    .line 14
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/a3;->i(I)I

    .line 17
    move-result v1

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x1

    .line 20
    if-gt v1, v0, :cond_0

    .line 22
    move v1, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v1, v3

    .line 25
    :goto_0
    if-nez v1, :cond_1

    .line 27
    const-string v1, "Missed recording an endGroup"

    .line 29
    invoke-static {v1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 32
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 34
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/a3;->i(I)I

    .line 37
    move-result v1

    .line 38
    if-ne v1, v0, :cond_2

    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-static {p0, v3, v4, v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 44
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 46
    invoke-virtual {v0}, Landroidx/compose/runtime/a3;->j()I

    .line 49
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 51
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->q()V

    .line 54
    :cond_2
    return-void
.end method

.method public final g0(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->Q(Ljava/lang/Object;)V

    .line 9
    return-void
.end method

.method public final h()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->r()V

    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 12
    return-void
.end method

.method public final h0(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/changelist/a;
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
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    :try_start_0
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 5
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 14
    throw p1
.end method

.method public final i()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 4
    return-void
.end method

.method public final i0(Lkotlin/jvm/functions/Function0;)V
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
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    iput-boolean v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 6
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 15
    throw p1
.end method

.method public final j(II)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 4
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/composer/gapbuffer/l;->R(I)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    const/4 p2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/composer/gapbuffer/l;->V(I)I

    .line 30
    move-result p2

    .line 31
    :goto_0
    if-lez p2, :cond_1

    .line 33
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->T(II)V

    .line 36
    :cond_1
    return-void
.end method

.method public final k(Landroidx/compose/runtime/m6;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->s(Landroidx/compose/runtime/m6;)V

    .line 6
    return-void
.end method

.method public final l()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p0, v0, v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 11
    invoke-static {p0, v0, v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->H(Landroidx/compose/runtime/composer/gapbuffer/changelist/c;ZILjava/lang/Object;)V

    .line 14
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 16
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->q()V

    .line 19
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->c:Z

    .line 21
    :cond_0
    return-void
.end method

.method public final o()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->d:Landroidx/compose/runtime/a3;

    .line 6
    iget v0, v0, Landroidx/compose/runtime/a3;->b:I

    .line 8
    if-nez v0, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 15
    const-string v0, "Missed recording an endGroup()"

    .line 17
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 20
    :cond_1
    return-void
.end method

.method public final p()Landroidx/compose/runtime/composer/gapbuffer/changelist/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    return-object v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->e:Z

    .line 3
    return v0
.end method

.method public final r()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->a:Landroidx/compose/runtime/m2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/m2;->H1()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->z()I

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->f:I

    .line 13
    sub-int/2addr v0, v1

    .line 14
    if-gez v0, :cond_0

    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public final t(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/changelist/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/internal/m0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->v(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V

    .line 6
    return-void
.end method

.method public final v(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->F()V

    .line 7
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 10
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 12
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->x(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;)V

    .line 15
    return-void
.end method

.method public final w(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/changelist/d;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/composer/gapbuffer/changelist/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->E()V

    .line 4
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->F()V

    .line 7
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 10
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 12
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->y(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/changelist/d;)V

    .line 15
    return-void
.end method

.method public final x(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->F()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->b:Landroidx/compose/runtime/composer/gapbuffer/changelist/a;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/a;->z(I)V

    .line 9
    return-void
.end method

.method public final y(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->h:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method public final z(III)V
    .locals 3

    .prologue
    .line 1
    if-lez p3, :cond_1

    .line 3
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 5
    if-lez v0, :cond_0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->j:I

    .line 9
    sub-int v2, p1, v0

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->k:I

    .line 15
    sub-int v2, p2, v0

    .line 17
    if-ne v1, v2, :cond_0

    .line 19
    add-int/2addr v0, p3

    .line 20
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 22
    return-void

    .line 23
    :cond_0
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->J()V

    .line 26
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->j:I

    .line 28
    iput p2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->k:I

    .line 30
    iput p3, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/c;->l:I

    .line 32
    :cond_1
    return-void
.end method
