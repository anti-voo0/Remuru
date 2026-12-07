.class public final Landroidx/compose/ui/node/c;
.super Landroidx/compose/ui/g0$d;
.source "BackwardsCompatNode.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/k2;
.implements Landroidx/compose/ui/node/f2;
.implements Landroidx/compose/ui/modifier/j;
.implements Landroidx/compose/ui/modifier/n;
.implements Landroidx/compose/ui/node/c2;
.implements Landroidx/compose/ui/node/f0;
.implements Landroidx/compose/ui/node/v;
.implements Landroidx/compose/ui/focus/m;
.implements Landroidx/compose/ui/focus/g0;
.implements Landroidx/compose/ui/focus/p0;
.implements Landroidx/compose/ui/node/a2;
.implements Landroidx/compose/ui/draw/h;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 7 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n57#2,4:435\n57#2,4:445\n57#2,4:478\n57#2,4:549\n57#2,4:553\n99#3:439\n91#3:441\n99#3:449\n87#3:451\n83#3:453\n107#3:455\n163#3:457\n111#3:459\n95#3:463\n91#3:465\n107#3:467\n99#3:470\n247#4:440\n247#4:442\n247#4:450\n247#4:452\n247#4:454\n247#4:456\n247#4:458\n247#4:460\n247#4:464\n247#4:466\n247#4:502\n648#5,2:443\n643#5,2:461\n138#6,2:468\n138#6,2:546\n269#7,6:471\n101#7:477\n102#7,8:482\n586#7,12:490\n602#7,2:503\n604#7,8:508\n612#7,9:519\n621#7,8:531\n111#7,7:539\n240#8,3:505\n243#8,3:528\n1107#9:516\n1085#9,2:517\n1#10:548\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n*L\n113#1:435,4\n132#1:445,4\n257#1:478,4\n400#1:549,4\n408#1:553,4\n115#1:439\n123#1:441\n134#1:449\n142#1:451\n150#1:453\n166#1:455\n174#1:457\n190#1:459\n203#1:463\n208#1:465\n222#1:467\n257#1:470\n115#1:440\n123#1:442\n134#1:450\n142#1:452\n150#1:454\n166#1:456\n174#1:458\n190#1:460\n203#1:464\n208#1:466\n257#1:502\n127#1:443,2\n201#1:461,2\n236#1:468,2\n269#1:546,2\n257#1:471,6\n257#1:477\n257#1:482,8\n257#1:490,12\n257#1:503,2\n257#1:508,8\n257#1:519,9\n257#1:531,8\n257#1:539,7\n257#1:505,3\n257#1:528,3\n257#1:516\n257#1:517,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\u00082\u00020\t2\u00020\n2\u00020\u000b2\u00020\u000c2\u00020\r2\u00020\u000e2\u00020\u000fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0016J\u001b\u0010\u001d\u001a\u00020\u00142\n\u0010\u0011\u001a\u0006\u0012\u0002\u0008\u00030\u001cH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008 \u0010\u0016J\u000f\u0010!\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\u0008\"\u0010\u0016J\r\u0010#\u001a\u00020\u0014\u00a2\u0006\u0004\u0008#\u0010\u0016J#\u0010*\u001a\u00020)*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008*\u0010+J#\u00100\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00080\u00101J#\u00103\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u00102\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00083\u00101J#\u00104\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00084\u00101J#\u00105\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u00102\u001a\u00020.H\u0016\u00a2\u0006\u0004\u00085\u00101J\u0013\u00107\u001a\u00020\u0014*\u000206H\u0016\u00a2\u0006\u0004\u00087\u00108J\u0013\u0010:\u001a\u00020\u0014*\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\'\u0010B\u001a\u00020\u00142\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@H\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u000f\u0010D\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008D\u0010\u0016J\u000f\u0010E\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008E\u0010\u0016J\u000f\u0010F\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u000f\u0010H\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008H\u0010GJ\u001f\u0010L\u001a\u0004\u0018\u00010J*\u00020I2\u0008\u0010K\u001a\u0004\u0018\u00010JH\u0016\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010P\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016\u00a2\u0006\u0004\u0008P\u0010QJ\u0017\u0010S\u001a\u00020\u00142\u0006\u0010R\u001a\u00020@H\u0016\u00a2\u0006\u0004\u0008S\u0010TJ\u0017\u0010U\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016\u00a2\u0006\u0004\u0008U\u0010QJ\u0017\u0010X\u001a\u00020\u00142\u0006\u0010W\u001a\u00020VH\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010\\\u001a\u00020\u00142\u0006\u0010[\u001a\u00020ZH\u0016\u00a2\u0006\u0004\u0008\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0016\u00a2\u0006\u0004\u0008_\u0010`R*\u0010\u0011\u001a\u00020\u00102\u0006\u0010a\u001a\u00020\u00108\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010\u0013R\u0016\u0010h\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010LR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010kR:\u0010v\u001a\u001a\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030n0mj\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030n`o8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008p\u0010q\u001a\u0004\u0008r\u0010s\"\u0004\u0008t\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010xR\u0014\u0010|\u001a\u00020I8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008z\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010\u007fR\u0017\u0010R\u001a\u00030\u0081\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001R(\u0010\u008b\u0001\u001a\u00028\u0000\"\u0005\u0008\u0000\u0010\u0088\u0001*\u0008\u0012\u0004\u0012\u00028\u00000n8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u008d\u0001\u001a\u00020\u00178VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u008c\u0001\u0010G\u00a8\u0006\u008e\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/node/c;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/node/f2;",
        "Landroidx/compose/ui/modifier/j;",
        "Landroidx/compose/ui/modifier/n;",
        "Landroidx/compose/ui/node/c2;",
        "Landroidx/compose/ui/node/f0;",
        "Landroidx/compose/ui/node/v;",
        "Landroidx/compose/ui/focus/m;",
        "Landroidx/compose/ui/focus/g0;",
        "Landroidx/compose/ui/focus/p0;",
        "Landroidx/compose/ui/node/a2;",
        "Landroidx/compose/ui/draw/h;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/g0$c;",
        "element",
        "<init>",
        "(Landroidx/compose/ui/g0$c;)V",
        "",
        "nc",
        "()V",
        "",
        "duringAttach",
        "jc",
        "(Z)V",
        "oc",
        "Landroidx/compose/ui/modifier/l;",
        "qc",
        "(Landroidx/compose/ui/modifier/l;)V",
        "Pb",
        "Qb",
        "C4",
        "kc",
        "pc",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "",
        "height",
        "Y",
        "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "width",
        "q0",
        "b0",
        "j0",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "r0",
        "s4",
        "Ra",
        "()Z",
        "L1",
        "Landroidx/compose/ui/unit/e;",
        "",
        "parentData",
        "Z",
        "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "t0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "size",
        "w",
        "(J)V",
        "G",
        "Landroidx/compose/ui/focus/v0;",
        "focusState",
        "e0",
        "(Landroidx/compose/ui/focus/v0;)V",
        "Landroidx/compose/ui/focus/c0;",
        "focusProperties",
        "u9",
        "(Landroidx/compose/ui/focus/c0;)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "value",
        "p",
        "Landroidx/compose/ui/g0$c;",
        "hc",
        "()Landroidx/compose/ui/g0$c;",
        "lc",
        "q",
        "invalidateCache",
        "Landroidx/compose/ui/modifier/a;",
        "r",
        "Landroidx/compose/ui/modifier/a;",
        "_providedValues",
        "Ljava/util/HashSet;",
        "Landroidx/compose/ui/modifier/c;",
        "Lkotlin/collections/HashSet;",
        "s",
        "Ljava/util/HashSet;",
        "ic",
        "()Ljava/util/HashSet;",
        "mc",
        "(Ljava/util/HashSet;)V",
        "readValues",
        "t",
        "Landroidx/compose/ui/layout/j0;",
        "lastOnPlacedCoordinates",
        "a",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Lo0/n;",
        "e",
        "()J",
        "Landroidx/compose/ui/modifier/i;",
        "V1",
        "()Landroidx/compose/ui/modifier/i;",
        "providedValues",
        "T",
        "L",
        "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;",
        "current",
        "E3",
        "isValidOwnerScope",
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
        "SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 7 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n57#2,4:435\n57#2,4:445\n57#2,4:478\n57#2,4:549\n57#2,4:553\n99#3:439\n91#3:441\n99#3:449\n87#3:451\n83#3:453\n107#3:455\n163#3:457\n111#3:459\n95#3:463\n91#3:465\n107#3:467\n99#3:470\n247#4:440\n247#4:442\n247#4:450\n247#4:452\n247#4:454\n247#4:456\n247#4:458\n247#4:460\n247#4:464\n247#4:466\n247#4:502\n648#5,2:443\n643#5,2:461\n138#6,2:468\n138#6,2:546\n269#7,6:471\n101#7:477\n102#7,8:482\n586#7,12:490\n602#7,2:503\n604#7,8:508\n612#7,9:519\n621#7,8:531\n111#7,7:539\n240#8,3:505\n243#8,3:528\n1107#9:516\n1085#9,2:517\n1#10:548\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n*L\n113#1:435,4\n132#1:445,4\n257#1:478,4\n400#1:549,4\n408#1:553,4\n115#1:439\n123#1:441\n134#1:449\n142#1:451\n150#1:453\n166#1:455\n174#1:457\n190#1:459\n203#1:463\n208#1:465\n222#1:467\n257#1:470\n115#1:440\n123#1:442\n134#1:450\n142#1:452\n150#1:454\n166#1:456\n174#1:458\n190#1:460\n203#1:464\n208#1:466\n257#1:502\n127#1:443,2\n201#1:461,2\n236#1:468,2\n269#1:546,2\n257#1:471,6\n257#1:477\n257#1:482,8\n257#1:490,12\n257#1:503,2\n257#1:508,8\n257#1:519,9\n257#1:531,8\n257#1:539,7\n257#1:505,3\n257#1:528,3\n257#1:516\n257#1:517,2\n*E\n"
    }
.end annotation


# static fields
.field public static final u:I = 0x8


# instance fields
.field private p:Landroidx/compose/ui/g0$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Z

.field private r:Landroidx/compose/ui/modifier/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private s:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Landroidx/compose/ui/modifier/c<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/layout/j0;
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

.method public constructor <init>(Landroidx/compose/ui/g0$c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/g0$c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/node/p1;->f(Landroidx/compose/ui/g0$c;)I

    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0, v0}, Landroidx/compose/ui/g0$d;->ac(I)V

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Landroidx/compose/ui/node/c;->q:Z

    .line 16
    new-instance p1, Ljava/util/HashSet;

    .line 18
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 21
    iput-object p1, p0, Landroidx/compose/ui/node/c;->s:Ljava/util/HashSet;

    .line 23
    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/ui/node/c;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/c;->t:Landroidx/compose/ui/layout/j0;

    .line 3
    return-object p0
.end method

.method private final jc(Z)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "initializeModifier called on unattached node"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 17
    move-result v1

    .line 18
    and-int/lit8 v1, v1, 0x20

    .line 20
    if-eqz v1, :cond_2

    .line 22
    instance-of v1, v0, Landroidx/compose/ui/modifier/d;

    .line 24
    if-eqz v1, :cond_1

    .line 26
    new-instance v1, Landroidx/compose/ui/node/c$a;

    .line 28
    invoke-direct {v1, p0}, Landroidx/compose/ui/node/c$a;-><init>(Landroidx/compose/ui/node/c;)V

    .line 31
    invoke-virtual {p0, v1}, Landroidx/compose/ui/g0$d;->ec(Lkotlin/jvm/functions/Function0;)V

    .line 34
    :cond_1
    instance-of v1, v0, Landroidx/compose/ui/modifier/l;

    .line 36
    if-eqz v1, :cond_2

    .line 38
    move-object v1, v0

    .line 39
    check-cast v1, Landroidx/compose/ui/modifier/l;

    .line 41
    invoke-direct {p0, v1}, Landroidx/compose/ui/node/c;->qc(Landroidx/compose/ui/modifier/l;)V

    .line 44
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 47
    move-result v1

    .line 48
    and-int/lit8 v1, v1, 0x4

    .line 50
    const/4 v2, 0x2

    .line 51
    if-eqz v1, :cond_4

    .line 53
    instance-of v1, v0, Landroidx/compose/ui/draw/o;

    .line 55
    if-eqz v1, :cond_3

    .line 57
    const/4 v1, 0x1

    .line 58
    iput-boolean v1, p0, Landroidx/compose/ui/node/c;->q:Z

    .line 60
    :cond_3
    if-nez p1, :cond_4

    .line 62
    invoke-static {p0, v2}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->f7()V

    .line 69
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 72
    move-result v1

    .line 73
    and-int/2addr v1, v2

    .line 74
    if-eqz v1, :cond_6

    .line 76
    invoke-static {p0}, Landroidx/compose/ui/node/d;->d(Landroidx/compose/ui/node/c;)Z

    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_5

    .line 82
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Ab()Landroidx/compose/ui/node/m1;

    .line 85
    move-result-object v1

    .line 86
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 89
    move-object v3, v1

    .line 90
    check-cast v3, Landroidx/compose/ui/node/h0;

    .line 92
    invoke-virtual {v3, p0}, Landroidx/compose/ui/node/h0;->za(Landroidx/compose/ui/node/g0;)V

    .line 95
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->t7()V

    .line 98
    :cond_5
    if-nez p1, :cond_6

    .line 100
    invoke-static {p0, v2}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->f7()V

    .line 107
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->f1()V

    .line 114
    :cond_6
    instance-of p1, v0, Landroidx/compose/ui/layout/b3;

    .line 116
    if-eqz p1, :cond_7

    .line 118
    move-object p1, v0

    .line 119
    check-cast p1, Landroidx/compose/ui/layout/b3;

    .line 121
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 124
    move-result-object v1

    .line 125
    invoke-interface {p1, v1}, Landroidx/compose/ui/layout/b3;->t8(Landroidx/compose/ui/layout/a3;)V

    .line 128
    :cond_7
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 131
    move-result p1

    .line 132
    and-int/lit16 p1, p1, 0x80

    .line 134
    if-eqz p1, :cond_8

    .line 136
    instance-of p1, v0, Landroidx/compose/ui/layout/g2;

    .line 138
    if-eqz p1, :cond_8

    .line 140
    invoke-static {p0}, Landroidx/compose/ui/node/d;->d(Landroidx/compose/ui/node/c;)Z

    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_8

    .line 146
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->f1()V

    .line 153
    :cond_8
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 156
    move-result p1

    .line 157
    const/high16 v1, 0x400000

    .line 159
    and-int/2addr p1, v1

    .line 160
    if-eqz p1, :cond_9

    .line 162
    instance-of p1, v0, Landroidx/compose/ui/layout/d2;

    .line 164
    if-eqz p1, :cond_9

    .line 166
    const/4 p1, 0x0

    .line 167
    iput-object p1, p0, Landroidx/compose/ui/node/c;->t:Landroidx/compose/ui/layout/j0;

    .line 169
    invoke-static {p0}, Landroidx/compose/ui/node/d;->d(Landroidx/compose/ui/node/c;)Z

    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_9

    .line 175
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 178
    move-result-object p1

    .line 179
    new-instance v1, Landroidx/compose/ui/node/c$b;

    .line 181
    invoke-direct {v1, p0}, Landroidx/compose/ui/node/c$b;-><init>(Landroidx/compose/ui/node/c;)V

    .line 184
    invoke-interface {p1, v1}, Landroidx/compose/ui/node/z1;->v(Landroidx/compose/ui/node/z1$b;)V

    .line 187
    :cond_9
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 190
    move-result p1

    .line 191
    and-int/lit16 p1, p1, 0x100

    .line 193
    if-eqz p1, :cond_a

    .line 195
    instance-of p1, v0, Landroidx/compose/ui/layout/w1;

    .line 197
    if-eqz p1, :cond_a

    .line 199
    invoke-static {p0}, Landroidx/compose/ui/node/d;->d(Landroidx/compose/ui/node/c;)Z

    .line 202
    move-result p1

    .line 203
    if-eqz p1, :cond_a

    .line 205
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 208
    move-result-object p1

    .line 209
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->f1()V

    .line 212
    :cond_a
    instance-of p1, v0, Landroidx/compose/ui/focus/n0;

    .line 214
    if-eqz p1, :cond_b

    .line 216
    move-object p1, v0

    .line 217
    check-cast p1, Landroidx/compose/ui/focus/n0;

    .line 219
    invoke-interface {p1}, Landroidx/compose/ui/focus/n0;->J1()Landroidx/compose/ui/focus/k0;

    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {p1}, Landroidx/compose/ui/focus/k0;->g()Landroidx/compose/runtime/collection/d;

    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {p1, p0}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 230
    :cond_b
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 233
    move-result p1

    .line 234
    and-int/lit8 p1, p1, 0x10

    .line 236
    if-eqz p1, :cond_c

    .line 238
    instance-of p1, v0, Landroidx/compose/ui/input/pointer/m0;

    .line 240
    if-eqz p1, :cond_c

    .line 242
    check-cast v0, Landroidx/compose/ui/input/pointer/m0;

    .line 244
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/m0;->ca()Landroidx/compose/ui/input/pointer/l0;

    .line 247
    move-result-object p1

    .line 248
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Ab()Landroidx/compose/ui/node/m1;

    .line 251
    move-result-object v0

    .line 252
    invoke-virtual {p1, v0}, Landroidx/compose/ui/input/pointer/l0;->i(Landroidx/compose/ui/layout/j0;)V

    .line 255
    :cond_c
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 258
    move-result p1

    .line 259
    and-int/lit8 p1, p1, 0x8

    .line 261
    if-eqz p1, :cond_d

    .line 263
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 266
    move-result-object p1

    .line 267
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->M0()V

    .line 270
    :cond_d
    return-void
.end method

.method private final nc()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "unInitializeModifier called on unattached node"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 17
    move-result v1

    .line 18
    and-int/lit8 v1, v1, 0x20

    .line 20
    if-eqz v1, :cond_2

    .line 22
    instance-of v1, v0, Landroidx/compose/ui/modifier/l;

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->D()Landroidx/compose/ui/modifier/h;

    .line 33
    move-result-object v1

    .line 34
    move-object v2, v0

    .line 35
    check-cast v2, Landroidx/compose/ui/modifier/l;

    .line 37
    invoke-interface {v2}, Landroidx/compose/ui/modifier/l;->getKey()Landroidx/compose/ui/modifier/p;

    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, p0, v2}, Landroidx/compose/ui/modifier/h;->e(Landroidx/compose/ui/node/c;Landroidx/compose/ui/modifier/c;)V

    .line 44
    :cond_1
    instance-of v1, v0, Landroidx/compose/ui/modifier/d;

    .line 46
    if-eqz v1, :cond_2

    .line 48
    move-object v1, v0

    .line 49
    check-cast v1, Landroidx/compose/ui/modifier/d;

    .line 51
    invoke-static {}, Landroidx/compose/ui/node/d;->a()Landroidx/compose/ui/node/d$a;

    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v1, v2}, Landroidx/compose/ui/modifier/d;->x9(Landroidx/compose/ui/modifier/n;)V

    .line 58
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 61
    move-result v1

    .line 62
    and-int/lit8 v1, v1, 0x8

    .line 64
    if-eqz v1, :cond_3

    .line 66
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->M0()V

    .line 73
    :cond_3
    instance-of v1, v0, Landroidx/compose/ui/focus/n0;

    .line 75
    if-eqz v1, :cond_4

    .line 77
    check-cast v0, Landroidx/compose/ui/focus/n0;

    .line 79
    invoke-interface {v0}, Landroidx/compose/ui/focus/n0;->J1()Landroidx/compose/ui/focus/k0;

    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Landroidx/compose/ui/focus/k0;->g()Landroidx/compose/runtime/collection/d;

    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 90
    :cond_4
    return-void
.end method

.method private final oc()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    instance-of v1, v0, Landroidx/compose/ui/draw/o;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->B()Landroidx/compose/ui/node/b2;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {}, Landroidx/compose/ui/node/d;->b()Lkotlin/jvm/functions/Function1;

    .line 18
    move-result-object v2

    .line 19
    new-instance v3, Landroidx/compose/ui/node/c$c;

    .line 21
    invoke-direct {v3, v0, p0}, Landroidx/compose/ui/node/c$c;-><init>(Landroidx/compose/ui/g0$c;Landroidx/compose/ui/node/c;)V

    .line 24
    invoke-static {v1}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p0, v2, v3}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Landroidx/compose/ui/node/c;->q:Z

    .line 34
    return-void
.end method

.method private final qc(Landroidx/compose/ui/modifier/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/modifier/l<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->r:Landroidx/compose/ui/modifier/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/modifier/l;->getKey()Landroidx/compose/ui/modifier/p;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroidx/compose/ui/modifier/a;->a(Landroidx/compose/ui/modifier/c;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v0, p1}, Landroidx/compose/ui/modifier/a;->e(Landroidx/compose/ui/modifier/l;)V

    .line 18
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->D()Landroidx/compose/ui/modifier/h;

    .line 25
    move-result-object v0

    .line 26
    invoke-interface {p1}, Landroidx/compose/ui/modifier/l;->getKey()Landroidx/compose/ui/modifier/p;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p0, p1}, Landroidx/compose/ui/modifier/h;->g(Landroidx/compose/ui/node/c;Landroidx/compose/ui/modifier/c;)V

    .line 33
    return-void

    .line 34
    :cond_0
    new-instance v0, Landroidx/compose/ui/modifier/a;

    .line 36
    invoke-direct {v0, p1}, Landroidx/compose/ui/modifier/a;-><init>(Landroidx/compose/ui/modifier/l;)V

    .line 39
    iput-object v0, p0, Landroidx/compose/ui/node/c;->r:Landroidx/compose/ui/modifier/a;

    .line 41
    invoke-static {p0}, Landroidx/compose/ui/node/d;->d(Landroidx/compose/ui/node/c;)Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 47
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 50
    move-result-object v0

    .line 51
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->D()Landroidx/compose/ui/modifier/h;

    .line 54
    move-result-object v0

    .line 55
    invoke-interface {p1}, Landroidx/compose/ui/modifier/l;->getKey()Landroidx/compose/ui/modifier/p;

    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v0, p0, p1}, Landroidx/compose/ui/modifier/h;->b(Landroidx/compose/ui/node/c;Landroidx/compose/ui/modifier/c;)V

    .line 62
    :cond_1
    return-void
.end method


# virtual methods
.method public C4()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/c;->q:Z

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 7
    return-void
.end method

.method public E3()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public G(Landroidx/compose/ui/layout/j0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/c;->t:Landroidx/compose/ui/layout/j0;

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 5
    instance-of v1, v0, Landroidx/compose/ui/layout/d2;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Landroidx/compose/ui/layout/d2;

    .line 11
    invoke-interface {v0, p1}, Landroidx/compose/ui/layout/d2;->G(Landroidx/compose/ui/layout/j0;)V

    .line 14
    :cond_0
    return-void
.end method

.method public L(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;
    .locals 10
    .param p1    # Landroidx/compose/ui/modifier/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/modifier/c<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->s:Ljava/util/HashSet;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    const-string v0, "visitAncestors called on an unattached node"

    .line 18
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 32
    move-result-object v1

    .line 33
    :goto_0
    if-eqz v1, :cond_b

    .line 35
    invoke-static {v1}, Landroidx/compose/ui/focus/a;->a(Landroidx/compose/ui/node/l0;)I

    .line 38
    move-result v2

    .line 39
    and-int/lit8 v2, v2, 0x20

    .line 41
    const/4 v3, 0x0

    .line 42
    if-eqz v2, :cond_9

    .line 44
    :goto_1
    if-eqz v0, :cond_9

    .line 46
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 49
    move-result v2

    .line 50
    and-int/lit8 v2, v2, 0x20

    .line 52
    if-eqz v2, :cond_8

    .line 54
    move-object v2, v0

    .line 55
    move-object v4, v3

    .line 56
    :goto_2
    if-eqz v2, :cond_8

    .line 58
    instance-of v5, v2, Landroidx/compose/ui/modifier/j;

    .line 60
    if-eqz v5, :cond_1

    .line 62
    check-cast v2, Landroidx/compose/ui/modifier/j;

    .line 64
    invoke-interface {v2}, Landroidx/compose/ui/modifier/j;->V1()Landroidx/compose/ui/modifier/i;

    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v5, p1}, Landroidx/compose/ui/modifier/i;->a(Landroidx/compose/ui/modifier/c;)Z

    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_7

    .line 74
    invoke-interface {v2}, Landroidx/compose/ui/modifier/j;->V1()Landroidx/compose/ui/modifier/i;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0, p1}, Landroidx/compose/ui/modifier/i;->b(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;

    .line 81
    move-result-object p1

    .line 82
    return-object p1

    .line 83
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 86
    move-result v5

    .line 87
    and-int/lit8 v5, v5, 0x20

    .line 89
    if-eqz v5, :cond_7

    .line 91
    instance-of v5, v2, Landroidx/compose/ui/node/m;

    .line 93
    if-eqz v5, :cond_7

    .line 95
    move-object v5, v2

    .line 96
    check-cast v5, Landroidx/compose/ui/node/m;

    .line 98
    invoke-virtual {v5}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 101
    move-result-object v5

    .line 102
    const/4 v6, 0x0

    .line 103
    move v7, v6

    .line 104
    :goto_3
    const/4 v8, 0x1

    .line 105
    if-eqz v5, :cond_6

    .line 107
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 110
    move-result v9

    .line 111
    and-int/lit8 v9, v9, 0x20

    .line 113
    if-eqz v9, :cond_5

    .line 115
    add-int/lit8 v7, v7, 0x1

    .line 117
    if-ne v7, v8, :cond_2

    .line 119
    move-object v2, v5

    .line 120
    goto :goto_4

    .line 121
    :cond_2
    if-nez v4, :cond_3

    .line 123
    new-instance v4, Landroidx/compose/runtime/collection/d;

    .line 125
    const/16 v8, 0x10

    .line 127
    new-array v8, v8, [Landroidx/compose/ui/g0$d;

    .line 129
    invoke-direct {v4, v8, v6}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 132
    :cond_3
    if-eqz v2, :cond_4

    .line 134
    invoke-virtual {v4, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 137
    move-object v2, v3

    .line 138
    :cond_4
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 141
    :cond_5
    :goto_4
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 144
    move-result-object v5

    .line 145
    goto :goto_3

    .line 146
    :cond_6
    if-ne v7, v8, :cond_7

    .line 148
    goto :goto_2

    .line 149
    :cond_7
    invoke-static {v4}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 152
    move-result-object v2

    .line 153
    goto :goto_2

    .line 154
    :cond_8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 157
    move-result-object v0

    .line 158
    goto :goto_1

    .line 159
    :cond_9
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 162
    move-result-object v1

    .line 163
    if-eqz v1, :cond_a

    .line 165
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 168
    move-result-object v0

    .line 169
    if-eqz v0, :cond_a

    .line 171
    invoke-virtual {v0}, Landroidx/compose/ui/node/k1;->q()Landroidx/compose/ui/g0$d;

    .line 174
    move-result-object v0

    .line 175
    goto/16 :goto_0

    .line 177
    :cond_a
    move-object v0, v3

    .line 178
    goto/16 :goto_0

    .line 180
    :cond_b
    invoke-virtual {p1}, Landroidx/compose/ui/modifier/c;->a()Lkotlin/jvm/functions/Function0;

    .line 183
    move-result-object p1

    .line 184
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 187
    move-result-object p1

    .line 188
    return-object p1
.end method

.method public L1()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/input/pointer/m0;

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/m0;->ca()Landroidx/compose/ui/input/pointer/l0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public Pb()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/c;->jc(Z)V

    .line 5
    return-void
.end method

.method public Qb()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/c;->nc()V

    .line 4
    return-void
.end method

.method public Ra()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/input/pointer/m0;

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/m0;->ca()Landroidx/compose/ui/input/pointer/l0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/l0;->c()Z

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Landroidx/compose/ui/draw/p;

    .line 11
    iget-boolean v2, p0, Landroidx/compose/ui/node/c;->q:Z

    .line 13
    if-eqz v2, :cond_0

    .line 15
    instance-of v0, v0, Landroidx/compose/ui/draw/o;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/compose/ui/node/c;->oc()V

    .line 22
    :cond_0
    invoke-interface {v1, p1}, Landroidx/compose/ui/draw/p;->S(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 25
    return-void
.end method

.method public V1()Landroidx/compose/ui/modifier/i;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->r:Landroidx/compose/ui/modifier/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v0, Landroidx/compose/ui/modifier/b;->b:Landroidx/compose/ui/modifier/b;

    .line 8
    return-object v0
.end method

.method public Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/t0;

    .line 10
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/ui/layout/t0;->Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public Z(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/p2;

    .line 10
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/layout/p2;->Z(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public a()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/t0;

    .line 10
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/ui/layout/t0;->b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x80

    .line 3
    invoke-static {p0, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->b()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public e0(Landroidx/compose/ui/focus/v0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/focus/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    instance-of v1, v0, Landroidx/compose/ui/focus/k;

    .line 5
    if-nez v1, :cond_0

    .line 7
    const-string v1, "onFocusEvent called on wrong node"

    .line 9
    invoke-static {v1}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    check-cast v0, Landroidx/compose/ui/focus/k;

    .line 14
    invoke-interface {v0, p1}, Landroidx/compose/ui/focus/k;->e0(Landroidx/compose/ui/focus/v0;)V

    .line 17
    return-void
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 2
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/input/pointer/m0;

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/m0;->ca()Landroidx/compose/ui/input/pointer/l0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/l0;->g(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 17
    return-void
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final hc()Landroidx/compose/ui/g0$c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    return-object v0
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/t0;

    .line 10
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/layout/t0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final ic()Ljava/util/HashSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashSet<",
            "Landroidx/compose/ui/modifier/c<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->s:Ljava/util/HashSet;

    .line 3
    return-object v0
.end method

.method public j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/t0;

    .line 10
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/ui/layout/t0;->j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final kc()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/c;->q:Z

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 7
    return-void
.end method

.method public final lc(Landroidx/compose/ui/g0$c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/g0$c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0}, Landroidx/compose/ui/node/c;->nc()V

    .line 10
    :cond_0
    iput-object p1, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 12
    invoke-static {p1}, Landroidx/compose/ui/node/p1;->f(Landroidx/compose/ui/g0$c;)I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Landroidx/compose/ui/g0$d;->ac(I)V

    .line 19
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/c;->jc(Z)V

    .line 29
    :cond_1
    return-void
.end method

.method public final mc(Ljava/util/HashSet;)V
    .locals 0
    .param p1    # Ljava/util/HashSet;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Landroidx/compose/ui/modifier/c<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/c;->s:Ljava/util/HashSet;

    .line 3
    return-void
.end method

.method public final pc()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/node/c;->s:Ljava/util/HashSet;

    .line 9
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 12
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->B()Landroidx/compose/ui/node/b2;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {}, Landroidx/compose/ui/node/d;->c()Lkotlin/jvm/functions/Function1;

    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Landroidx/compose/ui/node/c$d;

    .line 26
    invoke-direct {v2, p0}, Landroidx/compose/ui/node/c$d;-><init>(Landroidx/compose/ui/node/c;)V

    .line 29
    invoke-static {v0}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p0, v1, v2}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 36
    :cond_0
    return-void
.end method

.method public q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/t0;

    .line 10
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/ui/layout/t0;->q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public r0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    instance-of v0, v0, Landroidx/compose/ui/input/pointer/m0;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/node/c;->s4()V

    .line 10
    :cond_0
    return-void
.end method

.method public s4()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/input/pointer/m0;

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/m0;->ca()Landroidx/compose/ui/input/pointer/l0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/l0;->f()V

    .line 17
    return-void
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/layout/w1;

    .line 10
    invoke-interface {v0, p1}, Landroidx/compose/ui/layout/w1;->t0(Landroidx/compose/ui/layout/j0;)V

    .line 13
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public u9(Landroidx/compose/ui/focus/c0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/focus/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    instance-of v1, v0, Landroidx/compose/ui/focus/v;

    .line 5
    if-nez v1, :cond_0

    .line 7
    const-string v1, "applyFocusProperties called on wrong node"

    .line 9
    invoke-static {v1}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    check-cast v0, Landroidx/compose/ui/focus/v;

    .line 14
    new-instance v1, Landroidx/compose/ui/focus/u;

    .line 16
    invoke-direct {v1, p1}, Landroidx/compose/ui/focus/u;-><init>(Landroidx/compose/ui/focus/c0;)V

    .line 19
    invoke-interface {v0, v1}, Landroidx/compose/ui/focus/v;->E4(Landroidx/compose/ui/focus/u;)V

    .line 22
    return-void
.end method

.method public w(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    instance-of v1, v0, Landroidx/compose/ui/layout/g2;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/g2;

    .line 9
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/layout/g2;->w(J)V

    .line 12
    :cond_0
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/c;->p:Landroidx/compose/ui/g0$c;

    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Landroidx/compose/ui/semantics/x;

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/semantics/x;->x0()Landroidx/compose/ui/semantics/s;

    .line 13
    move-result-object v0

    .line 14
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"

    .line 16
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    check-cast p1, Landroidx/compose/ui/semantics/s;

    .line 21
    invoke-virtual {p1, v0}, Landroidx/compose/ui/semantics/s;->c(Landroidx/compose/ui/semantics/s;)V

    .line 24
    return-void
.end method
