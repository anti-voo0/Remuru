.class public interface abstract Landroidx/compose/ui/node/z1;
.super Ljava/lang/Object;
.source "Owner.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/u0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/z1$a;,
        Landroidx/compose/ui/node/z1$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a2\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008`\u0018\u0000 \u00ea\u00012\u00020\u0001:\u0004\u0097\u0001\u00a7\u0001J5\u0010\t\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\t\u0010\nJ+\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H&\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0019\u0010\u000eJ\u0019\u0010\u001b\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH&\u00a2\u0006\u0004\u0008\u001f\u0010 J!\u0010!\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008!\u0010\"Jc\u0010/\u001a\u00020.28\u0010*\u001a4\u0012\u0013\u0012\u00110$\u00a2\u0006\u000c\u0008%\u0012\u0008\u0008&\u0012\u0004\u0008\u0008(\'\u0012\u0015\u0012\u0013\u0018\u00010(\u00a2\u0006\u000c\u0008%\u0012\u0008\u0008&\u0012\u0004\u0008\u0008()\u0012\u0004\u0012\u00020\u00080#2\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\u00080+2\n\u0008\u0002\u0010-\u001a\u0004\u0018\u00010(H&\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020\u0008H&\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u00083\u0010\u000eJ\u0017\u00104\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u00084\u0010\u000eJ\u001f\u00107\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00087\u00108J\u001f\u00109\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00089\u00108J\u001b\u0010=\u001a\u00020\u00082\n\u0010<\u001a\u00060:j\u0002`;H\'\u00a2\u0006\u0004\u0008=\u0010>J\u001d\u0010@\u001a\u00020\u00082\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u00080+H&\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008B\u00102J\u0017\u0010D\u001a\u00020\u00082\u0006\u0010?\u001a\u00020CH&\u00a2\u0006\u0004\u0008D\u0010EJ9\u0010L\u001a\u00020H2\'\u0010K\u001a#\u0008\u0001\u0012\u0004\u0012\u00020F\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020H0G\u0012\u0006\u0012\u0004\u0018\u00010I0#\u00a2\u0006\u0002\u0008JH\u00a6@\u00a2\u0006\u0004\u0008L\u0010MJ\u000f\u0010N\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008N\u00102J\u000f\u0010O\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008O\u00102J\u000f\u0010P\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008P\u00102J\u000f\u0010Q\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008Q\u00102J\u0017\u0010T\u001a\u00020\u00082\u0006\u0010S\u001a\u00020RH\u0016\u00a2\u0006\u0004\u0008T\u0010UJ\u0017\u0010W\u001a\u00020\u00082\u0006\u0010V\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008W\u0010XJ\u000f\u0010Y\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008Y\u00102R\u001a\u0010^\u001a\u00020Z8&X\u00a7\u0004\u00a2\u0006\u000c\u0012\u0004\u0008]\u00102\u001a\u0004\u0008[\u0010\\R\u0014\u0010a\u001a\u00020\u00028&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008_\u0010`R\u001a\u0010e\u001a\u0008\u0012\u0004\u0012\u00020\u00020b8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\u0014\u0010i\u001a\u00020f8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010hR\u0014\u0010m\u001a\u00020j8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010lR\u0014\u0010q\u001a\u00020n8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008o\u0010pR\u0014\u0010u\u001a\u00020r8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010tR\u0014\u0010y\u001a\u00020v8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010xR\u0014\u0010}\u001a\u00020z8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8&X\u00a6\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u00a1\u0001\u001a\u00030\u009e\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u009f\u0001\u0010\u00a0\u0001R\u0018\u0010\u00a5\u0001\u001a\u00030\u00a2\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R\u0018\u0010\u00a9\u0001\u001a\u00030\u00a6\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030\u00aa\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001R\u0018\u0010\u00b1\u0001\u001a\u00030\u00ae\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00af\u0001\u0010\u00b0\u0001R\u0018\u0010\u00b5\u0001\u001a\u00030\u00b2\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b3\u0001\u0010\u00b4\u0001R\u0018\u0010\u00b9\u0001\u001a\u00030\u00b6\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001R\u0018\u0010\u00bd\u0001\u001a\u00030\u00ba\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001R\u0018\u0010\u00c1\u0001\u001a\u00030\u00be\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001R\u0018\u0010\u00c5\u0001\u001a\u00030\u00c2\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c3\u0001\u0010\u00c4\u0001R \u0010\u00c9\u0001\u001a\u00020\u00048&@\'X\u00a6\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001\"\u0005\u0008\u00c8\u0001\u0010\u001cR\u0018\u0010\u00cd\u0001\u001a\u00030\u00ca\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001R\u0018\u0010\u00d1\u0001\u001a\u00030\u00ce\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cf\u0001\u0010\u00d0\u0001R\u0018\u0010\u00d5\u0001\u001a\u00030\u00d2\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001R\u0018\u0010\u00d9\u0001\u001a\u00030\u00d6\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001R\u0018\u0010\u00dd\u0001\u001a\u00030\u00da\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00db\u0001\u0010\u00dc\u0001R\u0018\u0010\u00e1\u0001\u001a\u00030\u00de\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00df\u0001\u0010\u00e0\u0001R\u0018\u0010\u00e5\u0001\u001a\u00030\u00e2\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00e3\u0001\u0010\u00e4\u0001R\u001a\u0010\u00e9\u0001\u001a\u0005\u0018\u00010\u00e6\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00e7\u0001\u0010\u00e8\u0001\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u00eb\u0001\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/node/z1;",
        "Landroidx/compose/ui/input/pointer/u0;",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "",
        "affectsLookahead",
        "forceRequest",
        "scheduleMeasureAndLayout",
        "",
        "N",
        "(Landroidx/compose/ui/node/l0;ZZZ)V",
        "a0",
        "(Landroidx/compose/ui/node/l0;ZZ)V",
        "l",
        "(Landroidx/compose/ui/node/l0;)V",
        "node",
        "r0",
        "o0",
        "C0",
        "Lo0/g;",
        "localPosition",
        "d0",
        "(J)J",
        "positionInWindow",
        "M",
        "u",
        "sendPointerUpdate",
        "i",
        "(Z)V",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "J",
        "(Landroidx/compose/ui/node/l0;J)V",
        "l0",
        "(Landroidx/compose/ui/node/l0;Z)V",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/graphics/z1;",
        "Lkotlin/ParameterName;",
        "name",
        "canvas",
        "Landroidx/compose/ui/graphics/layer/c;",
        "parentLayer",
        "drawBlock",
        "Lkotlin/Function0;",
        "invalidateParentLayer",
        "explicitLayer",
        "Landroidx/compose/ui/node/y1;",
        "I",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/c;)Landroidx/compose/ui/node/y1;",
        "M0",
        "()V",
        "h0",
        "O0",
        "",
        "oldSemanticsId",
        "e0",
        "(Landroidx/compose/ui/node/l0;I)V",
        "m",
        "Landroid/view/View;",
        "Landroidx/compose/ui/viewinterop/InteropView;",
        "view",
        "q",
        "(Landroid/view/View;)V",
        "listener",
        "K0",
        "(Lkotlin/jvm/functions/Function0;)V",
        "R",
        "Landroidx/compose/ui/node/z1$b;",
        "v",
        "(Landroidx/compose/ui/node/z1$b;)V",
        "Landroidx/compose/ui/platform/i3;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "session",
        "w0",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "P",
        "U",
        "b0",
        "g0",
        "",
        "frameRate",
        "B0",
        "(F)V",
        "delta",
        "n0",
        "(J)V",
        "r",
        "Landroidx/compose/ui/text/font/x$b;",
        "x0",
        "()Landroidx/compose/ui/text/font/x$b;",
        "v0",
        "fontLoader",
        "getRoot",
        "()Landroidx/compose/ui/node/l0;",
        "root",
        "Landroidx/collection/q0;",
        "J0",
        "()Landroidx/collection/q0;",
        "layoutNodes",
        "Landroidx/compose/ui/node/n0;",
        "D0",
        "()Landroidx/compose/ui/node/n0;",
        "sharedDrawScope",
        "Landroidx/compose/ui/node/i2;",
        "F",
        "()Landroidx/compose/ui/node/i2;",
        "rootForTest",
        "Lq0/a;",
        "L0",
        "()Lq0/a;",
        "hapticFeedBack",
        "Lr0/c;",
        "z",
        "()Lr0/c;",
        "inputModeManager",
        "Landroidx/compose/ui/platform/j1;",
        "E0",
        "()Landroidx/compose/ui/platform/j1;",
        "clipboardManager",
        "Landroidx/compose/ui/platform/h1;",
        "A",
        "()Landroidx/compose/ui/platform/h1;",
        "clipboard",
        "Landroidx/compose/ui/platform/c;",
        "p",
        "()Landroidx/compose/ui/platform/c;",
        "accessibilityManager",
        "Landroidx/compose/ui/graphics/f3;",
        "q0",
        "()Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "Landroidx/compose/ui/platform/b5;",
        "E",
        "()Landroidx/compose/ui/platform/b5;",
        "textToolbar",
        "Landroidx/compose/ui/autofill/u;",
        "S",
        "()Landroidx/compose/ui/autofill/u;",
        "autofillTree",
        "Landroidx/compose/ui/autofill/j;",
        "w",
        "()Landroidx/compose/ui/autofill/j;",
        "autofill",
        "Landroidx/compose/ui/autofill/q;",
        "Q",
        "()Landroidx/compose/ui/autofill/q;",
        "autofillManager",
        "Landroidx/compose/ui/unit/e;",
        "a",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/input/a1;",
        "h",
        "()Landroidx/compose/ui/text/input/a1;",
        "textInputService",
        "Landroidx/compose/ui/platform/v4;",
        "W",
        "()Landroidx/compose/ui/platform/v4;",
        "softwareKeyboardController",
        "Landroidx/compose/ui/input/pointer/c0;",
        "f0",
        "()Landroidx/compose/ui/input/pointer/c0;",
        "pointerIconService",
        "Landroidx/compose/ui/semantics/d0;",
        "b",
        "()Landroidx/compose/ui/semantics/d0;",
        "semanticsOwner",
        "Landroidx/compose/ui/focus/y;",
        "Y",
        "()Landroidx/compose/ui/focus/y;",
        "focusOwner",
        "Landroidx/compose/ui/platform/s5;",
        "F0",
        "()Landroidx/compose/ui/platform/s5;",
        "windowInfo",
        "Landroidx/compose/runtime/retain/z;",
        "y0",
        "()Landroidx/compose/runtime/retain/z;",
        "retainedValuesStore",
        "Landroidx/compose/ui/spatial/j;",
        "m0",
        "()Landroidx/compose/ui/spatial/j;",
        "rectManager",
        "Landroidx/compose/ui/text/font/y$b;",
        "s0",
        "()Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "La1/e;",
        "e",
        "()La1/e;",
        "localeList",
        "V",
        "()Z",
        "i0",
        "showLayoutBounds",
        "",
        "t0",
        "()J",
        "measureIteration",
        "Landroidx/compose/ui/platform/l5;",
        "c",
        "()Landroidx/compose/ui/platform/l5;",
        "viewConfiguration",
        "Landroidx/compose/ui/node/b2;",
        "B",
        "()Landroidx/compose/ui/node/b2;",
        "snapshotObserver",
        "Landroidx/compose/ui/modifier/h;",
        "D",
        "()Landroidx/compose/ui/modifier/h;",
        "modifierLocalManager",
        "Lkotlin/coroutines/CoroutineContext;",
        "getCoroutineContext",
        "()Lkotlin/coroutines/CoroutineContext;",
        "coroutineContext",
        "Landroidx/compose/ui/layout/t2$a;",
        "k0",
        "()Landroidx/compose/ui/layout/t2$a;",
        "placementScope",
        "Landroidx/compose/ui/draganddrop/d;",
        "z0",
        "()Landroidx/compose/ui/draganddrop/d;",
        "dragAndDropManager",
        "Landroidx/compose/ui/node/x1;",
        "y",
        "()Landroidx/compose/ui/node/x1;",
        "outOfFrameExecutor",
        "T",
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


# static fields
.field public static final T:Landroidx/compose/ui/node/z1$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/z1$a;->a:Landroidx/compose/ui/node/z1$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/node/z1;->T:Landroidx/compose/ui/node/z1$a;

    .line 5
    return-void
.end method

.method public static synthetic P0(Landroidx/compose/ui/node/z1;Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    if-nez p6, :cond_3

    .line 3
    and-int/lit8 p6, p5, 0x2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p6, :cond_0

    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 11
    if-eqz p6, :cond_1

    .line 13
    move p3, v0

    .line 14
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 16
    if-eqz p5, :cond_2

    .line 18
    const/4 p4, 0x1

    .line 19
    :cond_2
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/node/z1;->N(Landroidx/compose/ui/node/l0;ZZZ)V

    .line 22
    return-void

    .line 23
    :cond_3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 25
    const-string p1, "Super calls with default arguments not supported in this target, function: onRequestMeasure"

    .line 27
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p0
.end method

.method public static synthetic c0(Landroidx/compose/ui/node/z1;Landroidx/compose/ui/node/l0;ZZILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    if-nez p5, :cond_2

    .line 3
    and-int/lit8 p5, p4, 0x2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p5, :cond_0

    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 11
    if-eqz p4, :cond_1

    .line 13
    move p3, v0

    .line 14
    :cond_1
    invoke-interface {p0, p1, p2, p3}, Landroidx/compose/ui/node/z1;->a0(Landroidx/compose/ui/node/l0;ZZ)V

    .line 17
    return-void

    .line 18
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: onRequestRelayout"

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p0
.end method

.method public static synthetic j(Landroidx/compose/ui/node/z1;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p3, :cond_1

    .line 3
    const/4 p3, 0x1

    .line 4
    and-int/2addr p2, p3

    .line 5
    if-eqz p2, :cond_0

    .line 7
    move p1, p3

    .line 8
    :cond_0
    invoke-interface {p0, p1}, Landroidx/compose/ui/node/z1;->i(Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: measureAndLayout"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic p0(Landroidx/compose/ui/node/z1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/c;ILjava/lang/Object;)Landroidx/compose/ui/node/y1;
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2, p3}, Landroidx/compose/ui/node/z1;->I(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/c;)Landroidx/compose/ui/node/y1;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: createLayer"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static synthetic s(Landroidx/compose/ui/node/z1;Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/node/z1;->l0(Landroidx/compose/ui/node/l0;Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic v0()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "fontLoader is deprecated, use fontFamilyResolver"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "fontFamilyResolver"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public abstract A()Landroidx/compose/ui/platform/h1;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract B()Landroidx/compose/ui/node/b2;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public B0(F)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract C0(Landroidx/compose/ui/node/l0;)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract D()Landroidx/compose/ui/modifier/h;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract D0()Landroidx/compose/ui/node/n0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract E()Landroidx/compose/ui/platform/b5;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract E0()Landroidx/compose/ui/platform/j1;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract F()Landroidx/compose/ui/node/i2;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract F0()Landroidx/compose/ui/platform/s5;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract I(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/c;)Landroidx/compose/ui/node/y1;
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/layer/c;",
            ")",
            "Landroidx/compose/ui/node/y1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract J(Landroidx/compose/ui/node/l0;J)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract J0()Landroidx/collection/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/node/l0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract K0(Lkotlin/jvm/functions/Function0;)V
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
.end method

.method public abstract L0()Lq0/a;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract M(J)J
.end method

.method public abstract M0()V
.end method

.method public abstract N(Landroidx/compose/ui/node/l0;ZZZ)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract O0(Landroidx/compose/ui/node/l0;)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public P()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract Q()Landroidx/compose/ui/autofill/q;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract R()V
.end method

.method public abstract S()Landroidx/compose/ui/autofill/u;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public U()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract V()Z
.end method

.method public abstract W()Landroidx/compose/ui/platform/v4;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract Y()Landroidx/compose/ui/focus/y;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract a()Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract a0(Landroidx/compose/ui/node/l0;ZZ)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract b()Landroidx/compose/ui/semantics/d0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public b0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract c()Landroidx/compose/ui/platform/l5;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract d0(J)J
.end method

.method public abstract e()La1/e;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public e0(Landroidx/compose/ui/node/l0;I)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract f0()Landroidx/compose/ui/input/pointer/c0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public g0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract getCoroutineContext()Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract getLayoutDirection()Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract getRoot()Landroidx/compose/ui/node/l0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract h()Landroidx/compose/ui/text/input/a1;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract h0(Landroidx/compose/ui/node/l0;)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract i(Z)V
.end method

.method public abstract i0(Z)V
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/compose/ui/node/a0;
    .end annotation
.end method

.method public k0()Landroidx/compose/ui/layout/t2$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/layout/u2;->b(Landroidx/compose/ui/node/z1;)Landroidx/compose/ui/layout/t2$a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract l(Landroidx/compose/ui/node/l0;)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract l0(Landroidx/compose/ui/node/l0;Z)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public m(Landroidx/compose/ui/node/l0;I)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract m0()Landroidx/compose/ui/spatial/j;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public n0(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract o0(Landroidx/compose/ui/node/l0;)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract p()Landroidx/compose/ui/platform/c;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract q(Landroid/view/View;)V
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/x;
    .end annotation
.end method

.method public abstract q0()Landroidx/compose/ui/graphics/f3;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public r()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract r0(Landroidx/compose/ui/node/l0;)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract s0()Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract t0()J
.end method

.method public abstract u(Landroidx/compose/ui/node/l0;)V
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract v(Landroidx/compose/ui/node/z1$b;)V
    .param p1    # Landroidx/compose/ui/node/z1$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract w()Landroidx/compose/ui/autofill/j;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract w0(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/platform/i3;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "*>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract x0()Landroidx/compose/ui/text/font/x$b;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public y()Landroidx/compose/ui/node/x1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract y0()Landroidx/compose/runtime/retain/z;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract z()Lr0/c;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract z0()Landroidx/compose/ui/draganddrop/d;
    .annotation build Lqd/l;
    .end annotation
.end method
