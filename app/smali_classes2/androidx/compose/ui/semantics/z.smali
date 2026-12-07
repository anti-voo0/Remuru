.class public final Landroidx/compose/ui/semantics/z;
.super Ljava/lang/Object;
.source "SemanticsNode.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n+ 2 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,555:1\n424#1,7:641\n424#1,7:678\n537#2,10:556\n537#2,10:657\n537#2,3:667\n540#2,7:671\n1#3:566\n91#4:567\n91#4:640\n91#4:653\n91#4:670\n91#4:685\n91#4:686\n91#4:755\n628#5,11:568\n654#5,3:579\n639#5,2:582\n642#5,2:634\n657#5,3:636\n644#5:639\n633#5,6:687\n654#5,3:693\n639#5,2:696\n642#5,2:748\n657#5,3:750\n644#5:753\n634#5:754\n628#5,11:756\n654#5,3:767\n639#5,2:770\n642#5,2:822\n657#5,3:824\n644#5:827\n634#5:828\n629#5:829\n573#6:584\n586#6,12:585\n602#6,2:598\n604#6,8:603\n612#6,9:614\n621#6,8:626\n573#6:698\n586#6,12:699\n602#6,2:712\n604#6,8:717\n612#6,9:728\n621#6,8:740\n573#6:772\n586#6,12:773\n602#6,2:786\n604#6,8:791\n612#6,9:802\n621#6,8:814\n247#7:597\n247#7:711\n247#7:785\n240#8,3:600\n243#8,3:623\n240#8,3:714\n243#8,3:737\n240#8,3:788\n243#8,3:811\n1107#9:611\n1085#9,2:612\n1107#9:725\n1085#9,2:726\n1107#9:799\n1085#9,2:800\n424#10,5:648\n429#10,3:654\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n*L\n270#1:641,7\n404#1:678,7\n104#1:556,10\n386#1:657,10\n392#1:667,3\n392#1:671,7\n217#1:567\n218#1:640\n312#1:653\n392#1:670\n441#1:685\n453#1:686\n461#1:755\n217#1:568,11\n217#1:579,3\n217#1:582,2\n217#1:634,2\n217#1:636,3\n217#1:639\n453#1:687,6\n453#1:693,3\n453#1:696,2\n453#1:748,2\n453#1:750,3\n453#1:753\n453#1:754\n461#1:756,11\n461#1:767,3\n461#1:770,2\n461#1:822,2\n461#1:824,3\n461#1:827\n461#1:828\n461#1:829\n217#1:584\n217#1:585,12\n217#1:598,2\n217#1:603,8\n217#1:614,9\n217#1:626,8\n453#1:698\n453#1:699,12\n453#1:712,2\n453#1:717,8\n453#1:728,9\n453#1:740,8\n461#1:772\n461#1:773,12\n461#1:786,2\n461#1:791,8\n461#1:802,9\n461#1:814,8\n217#1:597\n453#1:711\n461#1:785\n217#1:600,3\n217#1:623,3\n453#1:714,3\n453#1:737,3\n461#1:788,3\n461#1:811,3\n217#1:611\n217#1:612,2\n453#1:725\n453#1:726,2\n461#1:799\n461#1:800,2\n307#1:648,5\n307#1:654,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0018\u0008\u0007\u0018\u00002\u00020\u0001B)\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0013\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u0014*\u00020\u00062\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0018\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ3\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001b2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00112\u000e\u0008\u0002\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0011H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ9\u0010 \u001a\u00020\u0014*\u0008\u0012\u0004\u0012\u00020\u00000\u00112\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00140\u001eH\u0082\u0008\u0082\u0002\u0008\n\u0006\u0008\u0001\u0012\u0002\u0010\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u001d\u0010%\u001a\u00020\u00142\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0011H\u0002\u00a2\u0006\u0004\u0008%\u0010&J2\u0010,\u001a\u00020\u00002\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00140\u001e\u00a2\u0006\u0002\u0008*H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.\u00a2\u0006\u0004\u00081\u00102J9\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001b2\u000e\u0008\u0002\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00112\u0008\u0008\u0002\u00103\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u00084\u00105J3\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001b2\u0008\u0008\u0002\u00106\u001a\u00020\u00042\u0008\u0008\u0002\u00103\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u00087\u00108J\u0011\u0010:\u001a\u0004\u0018\u000109H\u0000\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008<\u0010=R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010>\u001a\u0004\u0008?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u0010A\u001a\u0004\u0008B\u0010CR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008%\u0010D\u001a\u0004\u0008E\u0010FR\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010G\u001a\u0004\u0008H\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010JR\u0017\u0010O\u001a\u0002008\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u0010L\u001a\u0004\u0008M\u0010NR\u0014\u0010P\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010CR\u0014\u0010R\u001a\u00020\u00048@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010CR\u0014\u0010T\u001a\u00020\u00048@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010CR\u0011\u0010X\u001a\u00020U8F\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010WR\u0013\u0010\\\u001a\u0004\u0018\u00010Y8F\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010[R\u0011\u0010_\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008]\u0010^R\u0014\u0010a\u001a\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010^R\u0011\u0010e\u001a\u00020b8F\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\u0011\u0010g\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010^R\u0011\u0010j\u001a\u00020h8F\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010dR\u0011\u0010l\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010^R\u0011\u0010n\u001a\u00020h8F\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010dR\u0011\u0010p\u001a\u00020h8F\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010dR\u0014\u0010r\u001a\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008q\u0010^R\u0014\u0010t\u001a\u00020\u00048@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010CR\u0011\u0010v\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008u\u0010IR\u0017\u0010y\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001b8F\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010xR\u001a\u0010{\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001b8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008z\u0010xR\u0011\u0010}\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008|\u0010CR\u0013\u0010\u007f\u001a\u0004\u0018\u00010\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010=\u00a8\u0006\u0080\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/z;",
        "",
        "Landroidx/compose/ui/g0$d;",
        "outerSemanticsNode",
        "",
        "mergingEnabled",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "Landroidx/compose/ui/semantics/s;",
        "unmergedConfig",
        "<init>",
        "(Landroidx/compose/ui/g0$d;ZLandroidx/compose/ui/node/l0;Landroidx/compose/ui/semantics/s;)V",
        "Landroidx/compose/ui/layout/j0;",
        "nodeCoordinates",
        "Lo0/j;",
        "a",
        "(Landroidx/compose/ui/layout/j0;)Lo0/j;",
        "",
        "unmergedChildren",
        "mergedConfig",
        "",
        "M",
        "(Ljava/util/List;Landroidx/compose/ui/semantics/s;)V",
        "list",
        "includeDeactivatedNodes",
        "e",
        "(Landroidx/compose/ui/node/l0;Ljava/util/List;Z)V",
        "",
        "g",
        "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;",
        "Lkotlin/Function1;",
        "block",
        "j",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/node/k2;",
        "i",
        "()Landroidx/compose/ui/node/k2;",
        "c",
        "(Ljava/util/List;)V",
        "Landroidx/compose/ui/semantics/n;",
        "role",
        "Landroidx/compose/ui/semantics/k0;",
        "Lkotlin/ExtensionFunctionType;",
        "properties",
        "d",
        "(Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/semantics/z;",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "",
        "k",
        "(Landroidx/compose/ui/layout/a;)I",
        "includeFakeNodes",
        "N",
        "(Ljava/util/List;ZZ)Ljava/util/List;",
        "includeReplacedSemantics",
        "p",
        "(ZZZ)Ljava/util/List;",
        "Landroidx/compose/ui/node/m1;",
        "f",
        "()Landroidx/compose/ui/node/m1;",
        "b",
        "()Landroidx/compose/ui/semantics/z;",
        "Landroidx/compose/ui/g0$d;",
        "w",
        "()Landroidx/compose/ui/g0$d;",
        "Z",
        "v",
        "()Z",
        "Landroidx/compose/ui/node/l0;",
        "u",
        "()Landroidx/compose/ui/node/l0;",
        "Landroidx/compose/ui/semantics/s;",
        "G",
        "()Landroidx/compose/ui/semantics/s;",
        "Landroidx/compose/ui/semantics/z;",
        "fakeNodeParent",
        "I",
        "s",
        "()I",
        "id",
        "isMergingSemanticsOfDescendants",
        "H",
        "isFake",
        "L",
        "isUnmergedLeafNode",
        "Landroidx/compose/ui/layout/q0;",
        "t",
        "()Landroidx/compose/ui/layout/q0;",
        "layoutInfo",
        "Landroidx/compose/ui/node/i2;",
        "C",
        "()Landroidx/compose/ui/node/i2;",
        "root",
        "E",
        "()Lo0/j;",
        "touchBoundsInRoot",
        "F",
        "unclippedBoundsInRoot",
        "Landroidx/compose/ui/unit/v;",
        "D",
        "()J",
        "size",
        "m",
        "boundsInRoot",
        "Lo0/g;",
        "y",
        "positionInRoot",
        "n",
        "boundsInWindow",
        "z",
        "positionInWindow",
        "A",
        "positionOnScreen",
        "l",
        "boundsInParent",
        "K",
        "isTransparent",
        "r",
        "config",
        "o",
        "()Ljava/util/List;",
        "children",
        "B",
        "replacedChildren",
        "J",
        "isRoot",
        "x",
        "parent",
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
        "SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n+ 2 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,555:1\n424#1,7:641\n424#1,7:678\n537#2,10:556\n537#2,10:657\n537#2,3:667\n540#2,7:671\n1#3:566\n91#4:567\n91#4:640\n91#4:653\n91#4:670\n91#4:685\n91#4:686\n91#4:755\n628#5,11:568\n654#5,3:579\n639#5,2:582\n642#5,2:634\n657#5,3:636\n644#5:639\n633#5,6:687\n654#5,3:693\n639#5,2:696\n642#5,2:748\n657#5,3:750\n644#5:753\n634#5:754\n628#5,11:756\n654#5,3:767\n639#5,2:770\n642#5,2:822\n657#5,3:824\n644#5:827\n634#5:828\n629#5:829\n573#6:584\n586#6,12:585\n602#6,2:598\n604#6,8:603\n612#6,9:614\n621#6,8:626\n573#6:698\n586#6,12:699\n602#6,2:712\n604#6,8:717\n612#6,9:728\n621#6,8:740\n573#6:772\n586#6,12:773\n602#6,2:786\n604#6,8:791\n612#6,9:802\n621#6,8:814\n247#7:597\n247#7:711\n247#7:785\n240#8,3:600\n243#8,3:623\n240#8,3:714\n243#8,3:737\n240#8,3:788\n243#8,3:811\n1107#9:611\n1085#9,2:612\n1107#9:725\n1085#9,2:726\n1107#9:799\n1085#9,2:800\n424#10,5:648\n429#10,3:654\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n*L\n270#1:641,7\n404#1:678,7\n104#1:556,10\n386#1:657,10\n392#1:667,3\n392#1:671,7\n217#1:567\n218#1:640\n312#1:653\n392#1:670\n441#1:685\n453#1:686\n461#1:755\n217#1:568,11\n217#1:579,3\n217#1:582,2\n217#1:634,2\n217#1:636,3\n217#1:639\n453#1:687,6\n453#1:693,3\n453#1:696,2\n453#1:748,2\n453#1:750,3\n453#1:753\n453#1:754\n461#1:756,11\n461#1:767,3\n461#1:770,2\n461#1:822,2\n461#1:824,3\n461#1:827\n461#1:828\n461#1:829\n217#1:584\n217#1:585,12\n217#1:598,2\n217#1:603,8\n217#1:614,9\n217#1:626,8\n453#1:698\n453#1:699,12\n453#1:712,2\n453#1:717,8\n453#1:728,9\n453#1:740,8\n461#1:772\n461#1:773,12\n461#1:786,2\n461#1:791,8\n461#1:802,9\n461#1:814,8\n217#1:597\n453#1:711\n461#1:785\n217#1:600,3\n217#1:623,3\n453#1:714,3\n453#1:737,3\n461#1:788,3\n461#1:811,3\n217#1:611\n217#1:612,2\n453#1:725\n453#1:726,2\n461#1:799\n461#1:800,2\n307#1:648,5\n307#1:654,3\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/g0$d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Z

.field private final c:Landroidx/compose/ui/node/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/semantics/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/semantics/z;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/g0$d;ZLandroidx/compose/ui/node/l0;Landroidx/compose/ui/semantics/s;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/semantics/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/semantics/z;->a:Landroidx/compose/ui/g0$d;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/ui/semantics/z;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 10
    iput-object p4, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 12
    invoke-virtual {p3}, Landroidx/compose/ui/node/l0;->Z()I

    .line 15
    move-result p1

    .line 16
    iput p1, p0, Landroidx/compose/ui/semantics/z;->f:I

    .line 18
    return-void
.end method

.method private final I()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/semantics/z;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 10
    move-result v0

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

.method private final M(Ljava/util/List;Landroidx/compose/ui/semantics/s;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;",
            "Landroidx/compose/ui/semantics/s;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->s()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    const/4 v5, 0x6

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v1, p0

    .line 18
    move-object v2, p1

    .line 19
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/semantics/z;->O(Landroidx/compose/ui/semantics/z;Ljava/util/List;ZZILjava/lang/Object;)Ljava/util/List;

    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 25
    move-result p1

    .line 26
    :goto_0
    if-ge v0, p1, :cond_1

    .line 28
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroidx/compose/ui/semantics/z;

    .line 34
    invoke-direct {v1}, Landroidx/compose/ui/semantics/z;->I()Z

    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_0

    .line 40
    iget-object v3, v1, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 42
    invoke-virtual {p2, v3}, Landroidx/compose/ui/semantics/s;->w(Landroidx/compose/ui/semantics/s;)V

    .line 45
    invoke-direct {v1, v2, p2}, Landroidx/compose/ui/semantics/z;->M(Ljava/util/List;Landroidx/compose/ui/semantics/s;)V

    .line 48
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method public static synthetic O(Landroidx/compose/ui/semantics/z;Ljava/util/List;ZZILjava/lang/Object;)Ljava/util/List;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p5, :cond_1

    .line 15
    move p2, v0

    .line 16
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 18
    if-eqz p4, :cond_2

    .line 20
    move p3, v0

    .line 21
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/semantics/z;->N(Ljava/util/List;ZZ)Ljava/util/List;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private final a(Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 11

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v1, v0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Landroidx/compose/ui/node/k1;->c(Landroidx/compose/ui/node/k1;)I

    .line 26
    move-result v2

    .line 27
    const/16 v3, 0x8

    .line 29
    and-int/2addr v2, v3

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    if-eqz v2, :cond_9

    .line 34
    invoke-virtual {v1}, Landroidx/compose/ui/node/k1;->l()Landroidx/compose/ui/g0$d;

    .line 37
    move-result-object v1

    .line 38
    :goto_0
    if-eqz v1, :cond_9

    .line 40
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 43
    move-result v2

    .line 44
    and-int/2addr v2, v3

    .line 45
    if-eqz v2, :cond_8

    .line 47
    move-object v2, v1

    .line 48
    move-object v6, v5

    .line 49
    :goto_1
    if-eqz v2, :cond_8

    .line 51
    instance-of v7, v2, Landroidx/compose/ui/node/k2;

    .line 53
    if-eqz v7, :cond_1

    .line 55
    move-object v7, v2

    .line 56
    check-cast v7, Landroidx/compose/ui/node/k2;

    .line 58
    invoke-interface {v7}, Landroidx/compose/ui/node/k2;->q6()Z

    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_7

    .line 64
    goto :goto_4

    .line 65
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 68
    move-result v7

    .line 69
    and-int/2addr v7, v3

    .line 70
    if-eqz v7, :cond_7

    .line 72
    instance-of v7, v2, Landroidx/compose/ui/node/m;

    .line 74
    if-eqz v7, :cond_7

    .line 76
    move-object v7, v2

    .line 77
    check-cast v7, Landroidx/compose/ui/node/m;

    .line 79
    invoke-virtual {v7}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 82
    move-result-object v7

    .line 83
    move v8, v4

    .line 84
    :goto_2
    const/4 v9, 0x1

    .line 85
    if-eqz v7, :cond_6

    .line 87
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 90
    move-result v10

    .line 91
    and-int/2addr v10, v3

    .line 92
    if-eqz v10, :cond_5

    .line 94
    add-int/lit8 v8, v8, 0x1

    .line 96
    if-ne v8, v9, :cond_2

    .line 98
    move-object v2, v7

    .line 99
    goto :goto_3

    .line 100
    :cond_2
    if-nez v6, :cond_3

    .line 102
    new-instance v6, Landroidx/compose/runtime/collection/d;

    .line 104
    const/16 v9, 0x10

    .line 106
    new-array v9, v9, [Landroidx/compose/ui/g0$d;

    .line 108
    invoke-direct {v6, v9, v4}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 111
    :cond_3
    if-eqz v2, :cond_4

    .line 113
    invoke-virtual {v6, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 116
    move-object v2, v5

    .line 117
    :cond_4
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 120
    :cond_5
    :goto_3
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 123
    move-result-object v7

    .line 124
    goto :goto_2

    .line 125
    :cond_6
    if-ne v8, v9, :cond_7

    .line 127
    goto :goto_1

    .line 128
    :cond_7
    invoke-static {v6}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 131
    move-result-object v2

    .line 132
    goto :goto_1

    .line 133
    :cond_8
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->yb()I

    .line 136
    move-result v2

    .line 137
    and-int/2addr v2, v3

    .line 138
    if-eqz v2, :cond_9

    .line 140
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 143
    move-result-object v1

    .line 144
    goto :goto_0

    .line 145
    :cond_9
    move-object v2, v5

    .line 146
    :goto_4
    check-cast v2, Landroidx/compose/ui/node/k2;

    .line 148
    if-eqz v2, :cond_a

    .line 150
    invoke-static {v2, v3}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 153
    move-result-object v1

    .line 154
    goto :goto_5

    .line 155
    :cond_a
    move-object v1, v5

    .line 156
    :goto_5
    if-nez v1, :cond_b

    .line 158
    invoke-direct {v0, p1}, Landroidx/compose/ui/semantics/z;->a(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 161
    move-result-object p1

    .line 162
    return-object p1

    .line 163
    :cond_b
    const/4 v0, 0x2

    .line 164
    invoke-static {v1, p1, v4, v0, v5}, Landroidx/compose/ui/layout/j0;->T(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;ZILjava/lang/Object;)Lo0/j;

    .line 167
    move-result-object p1

    .line 168
    return-object p1
.end method

.method private final c(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/semantics/a0;->e(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/semantics/n;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    move-object v1, p1

    .line 16
    check-cast v1, Ljava/util/Collection;

    .line 18
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 24
    new-instance v1, Landroidx/compose/ui/semantics/z$a;

    .line 26
    invoke-direct {v1, v0}, Landroidx/compose/ui/semantics/z$a;-><init>(Landroidx/compose/ui/semantics/n;)V

    .line 29
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/semantics/z;->d(Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/semantics/z;

    .line 32
    move-result-object v0

    .line 33
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 38
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 40
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 50
    move-object v0, p1

    .line 51
    check-cast v0, Ljava/util/Collection;

    .line 53
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_2

    .line 59
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 61
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 67
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 69
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 72
    move-result-object v1

    .line 73
    sget-object v2, Landroidx/compose/ui/semantics/t$a;->b:Landroidx/compose/ui/semantics/t$a;

    .line 75
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/semantics/s;->o(Landroidx/compose/ui/semantics/j0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/util/List;

    .line 81
    const/4 v1, 0x0

    .line 82
    if-eqz v0, :cond_1

    .line 84
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/lang/String;

    .line 90
    goto :goto_0

    .line 91
    :cond_1
    move-object v0, v1

    .line 92
    :goto_0
    if-eqz v0, :cond_2

    .line 94
    new-instance v2, Landroidx/compose/ui/semantics/z$b;

    .line 96
    invoke-direct {v2, v0}, Landroidx/compose/ui/semantics/z$b;-><init>(Ljava/lang/String;)V

    .line 99
    invoke-direct {p0, v1, v2}, Landroidx/compose/ui/semantics/z;->d(Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/semantics/z;

    .line 102
    move-result-object v0

    .line 103
    const/4 v1, 0x0

    .line 104
    invoke-interface {p1, v1, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 107
    :cond_2
    return-void
.end method

.method private final d(Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/semantics/z;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/semantics/k0;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/semantics/z;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/semantics/s;

    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/semantics/s;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/ui/semantics/s;->z(Z)V

    .line 10
    invoke-virtual {v0, v1}, Landroidx/compose/ui/semantics/s;->x(Z)V

    .line 13
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    new-instance v2, Landroidx/compose/ui/semantics/z;

    .line 18
    new-instance v3, Landroidx/compose/ui/semantics/z$c;

    .line 20
    invoke-direct {v3, p2}, Landroidx/compose/ui/semantics/z$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 23
    new-instance p2, Landroidx/compose/ui/node/l0;

    .line 25
    if-eqz p1, :cond_0

    .line 27
    invoke-static {p0}, Landroidx/compose/ui/semantics/a0;->f(Landroidx/compose/ui/semantics/z;)I

    .line 30
    move-result p1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/semantics/a0;->d(Landroidx/compose/ui/semantics/z;)I

    .line 35
    move-result p1

    .line 36
    :goto_0
    const/4 v4, 0x1

    .line 37
    invoke-direct {p2, v4, p1}, Landroidx/compose/ui/node/l0;-><init>(ZI)V

    .line 40
    invoke-direct {v2, v3, v1, p2, v0}, Landroidx/compose/ui/semantics/z;-><init>(Landroidx/compose/ui/g0$d;ZLandroidx/compose/ui/node/l0;Landroidx/compose/ui/semantics/s;)V

    .line 43
    iput-object p0, v2, Landroidx/compose/ui/semantics/z;->e:Landroidx/compose/ui/semantics/z;

    .line 45
    return-object v2
.end method

.method private final e(Landroidx/compose/ui/node/l0;Ljava/util/List;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/l0;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->R0()Landroidx/compose/runtime/collection/d;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 10
    move-result p1

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, p1, :cond_3

    .line 14
    aget-object v2, v0, v1

    .line 16
    check-cast v2, Landroidx/compose/ui/node/l0;

    .line 18
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->z()Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_2

    .line 24
    if-nez p3, :cond_0

    .line 26
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_2

    .line 32
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 35
    move-result-object v3

    .line 36
    const/16 v4, 0x8

    .line 38
    invoke-virtual {v3, v4}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 44
    iget-boolean v3, p0, Landroidx/compose/ui/semantics/z;->b:Z

    .line 46
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/a0;->a(Landroidx/compose/ui/node/l0;Z)Landroidx/compose/ui/semantics/z;

    .line 49
    move-result-object v2

    .line 50
    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-direct {p0, v2, p2, p3}, Landroidx/compose/ui/semantics/z;->e(Landroidx/compose/ui/node/l0;Ljava/util/List;Z)V

    .line 57
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    return-void
.end method

.method private final g(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v5, 0x6

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/semantics/z;->O(Landroidx/compose/ui/semantics/z;Ljava/util/List;ZZILjava/lang/Object;)Ljava/util/List;

    .line 14
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 17
    move-result p1

    .line 18
    :goto_0
    if-ge v0, p1, :cond_2

    .line 20
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/compose/ui/semantics/z;

    .line 26
    invoke-direct {v1}, Landroidx/compose/ui/semantics/z;->I()Z

    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 32
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-object v3, v1, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 38
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/s;->s()Z

    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_1

    .line 44
    invoke-direct {v1, v2, p2}, Landroidx/compose/ui/semantics/z;->g(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 47
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-object p2
.end method

.method static synthetic h(Landroidx/compose/ui/semantics/z;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    new-instance p2, Ljava/util/ArrayList;

    .line 7
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/semantics/z;->g(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 13
    return-object p2
.end method

.method private final i()Landroidx/compose/ui/node/k2;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x10

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v0, :cond_b

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Landroidx/compose/ui/node/k1;->c(Landroidx/compose/ui/node/k1;)I

    .line 23
    move-result v5

    .line 24
    and-int/lit8 v5, v5, 0x8

    .line 26
    if-eqz v5, :cond_14

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/node/k1;->l()Landroidx/compose/ui/g0$d;

    .line 31
    move-result-object v0

    .line 32
    move-object v5, v4

    .line 33
    :goto_0
    if-eqz v0, :cond_a

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 38
    move-result v6

    .line 39
    and-int/lit8 v6, v6, 0x8

    .line 41
    if-eqz v6, :cond_9

    .line 43
    move-object v6, v0

    .line 44
    move-object v7, v4

    .line 45
    :goto_1
    if-eqz v6, :cond_9

    .line 47
    instance-of v8, v6, Landroidx/compose/ui/node/k2;

    .line 49
    if-eqz v8, :cond_2

    .line 51
    move-object v8, v6

    .line 52
    check-cast v8, Landroidx/compose/ui/node/k2;

    .line 54
    invoke-interface {v8}, Landroidx/compose/ui/node/k2;->q6()Z

    .line 57
    move-result v9

    .line 58
    if-eqz v9, :cond_1

    .line 60
    invoke-interface {v8}, Landroidx/compose/ui/node/k2;->W5()Z

    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_0

    .line 66
    return-object v8

    .line 67
    :cond_0
    if-nez v5, :cond_1

    .line 69
    move-object v5, v8

    .line 70
    :cond_1
    move v8, v2

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move v8, v3

    .line 73
    :goto_2
    if-eqz v8, :cond_8

    .line 75
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 78
    move-result v8

    .line 79
    and-int/lit8 v8, v8, 0x8

    .line 81
    if-eqz v8, :cond_8

    .line 83
    instance-of v8, v6, Landroidx/compose/ui/node/m;

    .line 85
    if-eqz v8, :cond_8

    .line 87
    move-object v8, v6

    .line 88
    check-cast v8, Landroidx/compose/ui/node/m;

    .line 90
    invoke-virtual {v8}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 93
    move-result-object v8

    .line 94
    move v9, v2

    .line 95
    :goto_3
    if-eqz v8, :cond_7

    .line 97
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 100
    move-result v10

    .line 101
    and-int/lit8 v10, v10, 0x8

    .line 103
    if-eqz v10, :cond_6

    .line 105
    add-int/lit8 v9, v9, 0x1

    .line 107
    if-ne v9, v3, :cond_3

    .line 109
    move-object v6, v8

    .line 110
    goto :goto_4

    .line 111
    :cond_3
    if-nez v7, :cond_4

    .line 113
    new-instance v7, Landroidx/compose/runtime/collection/d;

    .line 115
    new-array v10, v1, [Landroidx/compose/ui/g0$d;

    .line 117
    invoke-direct {v7, v10, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 120
    :cond_4
    if-eqz v6, :cond_5

    .line 122
    invoke-virtual {v7, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 125
    move-object v6, v4

    .line 126
    :cond_5
    invoke-virtual {v7, v8}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 129
    :cond_6
    :goto_4
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 132
    move-result-object v8

    .line 133
    goto :goto_3

    .line 134
    :cond_7
    if-ne v9, v3, :cond_8

    .line 136
    goto :goto_1

    .line 137
    :cond_8
    invoke-static {v7}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 140
    move-result-object v6

    .line 141
    goto :goto_1

    .line 142
    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->yb()I

    .line 145
    move-result v6

    .line 146
    and-int/lit8 v6, v6, 0x8

    .line 148
    if-eqz v6, :cond_a

    .line 150
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 153
    move-result-object v0

    .line 154
    goto :goto_0

    .line 155
    :cond_a
    :goto_5
    move-object v4, v5

    .line 156
    goto/16 :goto_a

    .line 158
    :cond_b
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 160
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0}, Landroidx/compose/ui/node/k1;->c(Landroidx/compose/ui/node/k1;)I

    .line 167
    move-result v5

    .line 168
    and-int/lit8 v5, v5, 0x8

    .line 170
    if-eqz v5, :cond_14

    .line 172
    invoke-virtual {v0}, Landroidx/compose/ui/node/k1;->l()Landroidx/compose/ui/g0$d;

    .line 175
    move-result-object v0

    .line 176
    :goto_6
    if-eqz v0, :cond_14

    .line 178
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 181
    move-result v5

    .line 182
    and-int/lit8 v5, v5, 0x8

    .line 184
    if-eqz v5, :cond_13

    .line 186
    move-object v5, v0

    .line 187
    move-object v6, v4

    .line 188
    :goto_7
    if-eqz v5, :cond_13

    .line 190
    instance-of v7, v5, Landroidx/compose/ui/node/k2;

    .line 192
    if-eqz v7, :cond_c

    .line 194
    move-object v7, v5

    .line 195
    check-cast v7, Landroidx/compose/ui/node/k2;

    .line 197
    invoke-interface {v7}, Landroidx/compose/ui/node/k2;->q6()Z

    .line 200
    move-result v7

    .line 201
    if-eqz v7, :cond_12

    .line 203
    goto :goto_5

    .line 204
    :cond_c
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 207
    move-result v7

    .line 208
    and-int/lit8 v7, v7, 0x8

    .line 210
    if-eqz v7, :cond_12

    .line 212
    instance-of v7, v5, Landroidx/compose/ui/node/m;

    .line 214
    if-eqz v7, :cond_12

    .line 216
    move-object v7, v5

    .line 217
    check-cast v7, Landroidx/compose/ui/node/m;

    .line 219
    invoke-virtual {v7}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 222
    move-result-object v7

    .line 223
    move v8, v2

    .line 224
    :goto_8
    if-eqz v7, :cond_11

    .line 226
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 229
    move-result v9

    .line 230
    and-int/lit8 v9, v9, 0x8

    .line 232
    if-eqz v9, :cond_10

    .line 234
    add-int/lit8 v8, v8, 0x1

    .line 236
    if-ne v8, v3, :cond_d

    .line 238
    move-object v5, v7

    .line 239
    goto :goto_9

    .line 240
    :cond_d
    if-nez v6, :cond_e

    .line 242
    new-instance v6, Landroidx/compose/runtime/collection/d;

    .line 244
    new-array v9, v1, [Landroidx/compose/ui/g0$d;

    .line 246
    invoke-direct {v6, v9, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 249
    :cond_e
    if-eqz v5, :cond_f

    .line 251
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 254
    move-object v5, v4

    .line 255
    :cond_f
    invoke-virtual {v6, v7}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 258
    :cond_10
    :goto_9
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 261
    move-result-object v7

    .line 262
    goto :goto_8

    .line 263
    :cond_11
    if-ne v8, v3, :cond_12

    .line 265
    goto :goto_7

    .line 266
    :cond_12
    invoke-static {v6}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 269
    move-result-object v5

    .line 270
    goto :goto_7

    .line 271
    :cond_13
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->yb()I

    .line 274
    move-result v5

    .line 275
    and-int/lit8 v5, v5, 0x8

    .line 277
    if-eqz v5, :cond_14

    .line 279
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 282
    move-result-object v0

    .line 283
    goto :goto_6

    .line 284
    :cond_14
    :goto_a
    check-cast v4, Landroidx/compose/ui/node/k2;

    .line 286
    return-object v4
.end method

.method private final j(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/semantics/z;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v5, 0x6

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/semantics/z;->O(Landroidx/compose/ui/semantics/z;Ljava/util/List;ZZILjava/lang/Object;)Ljava/util/List;

    .line 14
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 17
    move-result p1

    .line 18
    :goto_0
    if-ge v0, p1, :cond_0

    .line 20
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public static synthetic q(Landroidx/compose/ui/semantics/z;ZZZILjava/lang/Object;)Ljava/util/List;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/compose/ui/semantics/z;->b:Z

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 9
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p5, :cond_1

    .line 14
    move p2, v0

    .line 15
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 17
    if-eqz p4, :cond_2

    .line 19
    move p3, v0

    .line 20
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/semantics/z;->p(ZZZ)Ljava/util/List;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method


# virtual methods
.method public final A()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0

    .line 22
    :cond_1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Lo0/g;->c()J

    .line 30
    move-result-wide v0

    .line 31
    return-wide v0
.end method

.method public final B()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x4

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v0, p0

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/semantics/z;->q(Landroidx/compose/ui/semantics/z;ZZZILjava/lang/Object;)Ljava/util/List;

    .line 10
    move-result-object v1

    .line 11
    return-object v1
.end method

.method public final C()Landroidx/compose/ui/node/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->F()Landroidx/compose/ui/node/i2;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public final D()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->b()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method

.method public final E()Lo0/j;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/semantics/z;->i()Landroidx/compose/ui/node/k2;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i0()Landroidx/compose/ui/node/m1;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->u9()Lo0/j;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    invoke-interface {v0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 24
    invoke-static {v1}, Landroidx/compose/ui/node/l2;->c(Landroidx/compose/ui/semantics/s;)Z

    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/node/l2;->b(Landroidx/compose/ui/g0$d;ZZ)Lo0/j;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public final F()Lo0/j;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/semantics/z;->i()Landroidx/compose/ui/node/k2;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i0()Landroidx/compose/ui/node/m1;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0, v1}, Landroidx/compose/ui/node/l2;->a(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_0
    invoke-interface {v0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 22
    move-result-object v0

    .line 23
    iget-object v2, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 25
    invoke-static {v2}, Landroidx/compose/ui/node/l2;->c(Landroidx/compose/ui/semantics/s;)Z

    .line 28
    move-result v2

    .line 29
    invoke-static {v0, v2, v1}, Landroidx/compose/ui/node/l2;->b(Landroidx/compose/ui/g0$d;ZZ)Lo0/j;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public final G()Landroidx/compose/ui/semantics/s;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 3
    return-object v0
.end method

.method public final H()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->e:Landroidx/compose/ui/semantics/z;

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

.method public final J()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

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

.method public final K()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->m7()Z

    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final L()Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->H()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 22
    move-result-object v0

    .line 23
    :goto_0
    const/4 v1, 0x1

    .line 24
    if-eqz v0, :cond_1

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_0

    .line 32
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 35
    move-result v2

    .line 36
    if-ne v2, v1, :cond_0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    :goto_1
    if-nez v0, :cond_2

    .line 47
    return v1

    .line 48
    :cond_2
    const/4 v0, 0x0

    .line 49
    return v0
.end method

.method public final N(Ljava/util/List;ZZ)Ljava/util/List;
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;ZZ)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->H()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 12
    invoke-direct {p0, v0, p1, p3}, Landroidx/compose/ui/semantics/z;->e(Landroidx/compose/ui/node/l0;Ljava/util/List;Z)V

    .line 15
    if-eqz p2, :cond_1

    .line 17
    invoke-direct {p0, p1}, Landroidx/compose/ui/semantics/z;->c(Ljava/util/List;)V

    .line 20
    :cond_1
    return-object p1
.end method

.method public final b()Landroidx/compose/ui/semantics/z;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/semantics/z;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/semantics/z;->a:Landroidx/compose/ui/g0$d;

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 7
    iget-object v3, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-direct {v0, v1, v4, v2, v3}, Landroidx/compose/ui/semantics/z;-><init>(Landroidx/compose/ui/g0$d;ZLandroidx/compose/ui/node/l0;Landroidx/compose/ui/semantics/s;)V

    .line 13
    return-object v0
.end method

.method public final f()Landroidx/compose/ui/node/m1;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->H()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return-object v0

    .line 20
    :cond_1
    invoke-direct {p0}, Landroidx/compose/ui/semantics/z;->i()Landroidx/compose/ui/node/k2;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_2

    .line 26
    const/16 v1, 0x8

    .line 28
    invoke-static {v0, v1}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i0()Landroidx/compose/ui/node/m1;

    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method

.method public final k(Landroidx/compose/ui/layout/a;)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/u0;->L(Landroidx/compose/ui/layout/a;)I

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/high16 p1, -0x80000000

    .line 14
    return p1
.end method

.method public final l()Lo0/j;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->X()Landroidx/compose/ui/layout/j0;

    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p0, v0}, Landroidx/compose/ui/semantics/z;->a(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_1
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public final m()Lo0/j;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_2

    .line 18
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 21
    move-result-object v1

    .line 22
    const/4 v3, 0x2

    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-static {v1, v0, v4, v3, v2}, Landroidx/compose/ui/layout/j0;->T(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;ZILjava/lang/Object;)Lo0/j;

    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    return-object v0

    .line 32
    :cond_2
    :goto_1
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method

.method public final n()Lo0/j;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_2

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-static {v0, v1, v3, v2}, Landroidx/compose/ui/layout/k0;->e(Landroidx/compose/ui/layout/j0;ZILjava/lang/Object;)Lo0/j;

    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    return-object v0

    .line 28
    :cond_2
    :goto_1
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public final o()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x7

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v0, p0

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/semantics/z;->q(Landroidx/compose/ui/semantics/z;ZZZILjava/lang/Object;)Ljava/util/List;

    .line 10
    move-result-object v1

    .line 11
    return-object v1
.end method

.method public final p(ZZZ)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZZ)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/s;->s()Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    invoke-direct {p0}, Landroidx/compose/ui/semantics/z;->I()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const/4 p2, 0x2

    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-static {p0, p1, p3, p2, p3}, Landroidx/compose/ui/semantics/z;->h(Landroidx/compose/ui/semantics/z;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Ljava/util/List;

    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/semantics/z;->N(Ljava/util/List;ZZ)Ljava/util/List;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final r()Landroidx/compose/ui/semantics/s;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/semantics/z;->I()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->j()Landroidx/compose/ui/semantics/s;

    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-direct {p0, v1, v0}, Landroidx/compose/ui/semantics/z;->M(Ljava/util/List;Landroidx/compose/ui/semantics/s;)V

    .line 21
    return-object v0

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->d:Landroidx/compose/ui/semantics/s;

    .line 24
    return-object v0
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/semantics/z;->f:I

    .line 3
    return v0
.end method

.method public final t()Landroidx/compose/ui/layout/q0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 3
    return-object v0
.end method

.method public final u()Landroidx/compose/ui/node/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 3
    return-object v0
.end method

.method public final v()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/semantics/z;->b:Z

    .line 3
    return v0
.end method

.method public final w()Landroidx/compose/ui/g0$d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->a:Landroidx/compose/ui/g0$d;

    .line 3
    return-object v0
.end method

.method public final x()Landroidx/compose/ui/semantics/z;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->e:Landroidx/compose/ui/semantics/z;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/semantics/z;->b:Z

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_2

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 16
    move-result-object v0

    .line 17
    :goto_0
    if-eqz v0, :cond_2

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x1

    .line 30
    if-ne v2, v3, :cond_1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move-object v0, v1

    .line 39
    :goto_1
    if-nez v0, :cond_5

    .line 41
    iget-object v0, p0, Landroidx/compose/ui/semantics/z;->c:Landroidx/compose/ui/node/l0;

    .line 43
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 46
    move-result-object v0

    .line 47
    :goto_2
    if-eqz v0, :cond_4

    .line 49
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 52
    move-result-object v2

    .line 53
    const/16 v3, 0x8

    .line 55
    invoke-virtual {v2, v3}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_3

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 65
    move-result-object v0

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    move-object v0, v1

    .line 68
    :cond_5
    :goto_3
    if-nez v0, :cond_6

    .line 70
    return-object v1

    .line 71
    :cond_6
    iget-boolean v1, p0, Landroidx/compose/ui/semantics/z;->b:Z

    .line 73
    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/a0;->a(Landroidx/compose/ui/node/l0;Z)Landroidx/compose/ui/semantics/z;

    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public final y()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0

    .line 22
    :cond_1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Lo0/g;->c()J

    .line 30
    move-result-wide v0

    .line 31
    return-wide v0
.end method

.method public final z()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/z;->f()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->i(Landroidx/compose/ui/layout/j0;)J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0

    .line 22
    :cond_1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Lo0/g;->c()J

    .line 30
    move-result-wide v0

    .line 31
    return-wide v0
.end method
