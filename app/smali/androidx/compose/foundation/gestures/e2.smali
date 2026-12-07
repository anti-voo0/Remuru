.class public abstract Landroidx/compose/foundation/gestures/e2;
.super Landroidx/compose/ui/node/m;
.source "Draggable.kt"

# interfaces
.implements Landroidx/compose/ui/node/f2;
.implements Ls0/g;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/foundation/i3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/e2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1162:1\n1#2:1163\n118#3:1164\n35#3,5:1165\n119#3:1170\n118#3:1171\n35#3,5:1172\n119#3:1177\n118#3:1178\n35#3,5:1179\n119#3:1184\n88#3:1187\n35#3,5:1188\n89#3:1193\n103#3:1194\n35#3,5:1195\n104#3:1200\n118#3:1201\n35#3,5:1202\n119#3:1207\n118#3:1208\n35#3,5:1209\n119#3:1214\n273#4:1185\n273#4:1186\n*S KotlinDebug\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n*L\n805#1:1164\n805#1:1165,5\n805#1:1170\n814#1:1171\n814#1:1172,5\n814#1:1177\n836#1:1178\n836#1:1179,5\n836#1:1184\n948#1:1187\n948#1:1188,5\n948#1:1193\n949#1:1194\n949#1:1195,5\n949#1:1200\n980#1:1201\n980#1:1202,5\n980#1:1207\n982#1:1208\n982#1:1209,5\n982#1:1214\n866#1:1185\n882#1:1186\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B7\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0004\u0008 \u0010!J\u0018\u0010#\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\"H\u0082@\u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010%\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0004\u0008%\u0010&J\u001f\u0010+\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008-\u0010\u001dJ3\u00105\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0008\u0008\u0002\u00103\u001a\u0002022\u0008\u0008\u0002\u00104\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00085\u00106J\u0017\u00107\u001a\u00020\u001b2\u0006\u00101\u001a\u000200H\u0002\u00a2\u0006\u0004\u00087\u00108J\u000f\u00109\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u00089\u0010\u001dJ\'\u0010;\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u0010:\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\'\u0010?\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020=H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\'\u0010B\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020AH\u0002\u00a2\u0006\u0004\u0008B\u0010CJ\'\u0010E\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020DH\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\'\u0010H\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020GH\u0002\u00a2\u0006\u0004\u0008H\u0010IJ\'\u0010M\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020.2\u0006\u0010L\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u001f\u0010Q\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020.2\u0006\u0010P\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\u0017\u0010S\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020.H\u0002\u00a2\u0006\u0004\u0008S\u0010TJ\u000f\u0010U\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008U\u0010\u001dJO\u0010^\u001a\u00020\u001b2=\u0010]\u001a9\u0008\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110W\u00a2\u0006\u000c\u0008X\u0012\u0008\u0008Y\u0012\u0004\u0008\u0008(Z\u0012\u0004\u0012\u00020\u001b0\u0006\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001b0[\u0012\u0006\u0012\u0004\u0018\u00010\\0VH\u00a6@\u00a2\u0006\u0004\u0008^\u0010_J\u0017\u0010a\u001a\u00020\u001b2\u0006\u0010`\u001a\u000202H&\u00a2\u0006\u0004\u0008a\u00108J\u0017\u0010b\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\"H&\u00a2\u0006\u0004\u0008b\u0010cJ\u000f\u0010d\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008d\u0010eJ\u000f\u0010f\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008f\u0010\u001dJ\u000f\u0010g\u001a\u00020\u001bH\u0004\u00a2\u0006\u0004\u0008g\u0010\u001dJ\u0017\u0010i\u001a\u00020\u00082\u0006\u0010\u001f\u001a\u00020hH\u0016\u00a2\u0006\u0004\u0008i\u0010jJ\'\u0010m\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010l\u001a\u00020kH\u0016\u00a2\u0006\u0004\u0008m\u0010nJ\u001f\u0010p\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020o2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008p\u0010qJ\u000f\u0010r\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008r\u0010\u001dJ\u0017\u0010s\u001a\u00020\u00082\u0006\u0010\u001f\u001a\u00020.H\u0016\u00a2\u0006\u0004\u0008s\u0010tJ\u000f\u0010u\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008u\u0010\u001dJ\r\u0010v\u001a\u00020\u001b\u00a2\u0006\u0004\u0008v\u0010\u001dJO\u0010x\u001a\u00020\u001b2\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00062\u0008\u0008\u0002\u0010\n\u001a\u00020\u00082\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0008\u0002\u0010w\u001a\u00020\u0008\u00a2\u0006\u0004\u0008x\u0010yJ\u0015\u0010z\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0015\u00a2\u0006\u0004\u0008z\u0010{R&\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008|\u0010}\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001RA\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00062\u0013\u0010\u0082\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00068\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u0083\u0001\u0010\u0084\u0001\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001R(\u0010\n\u001a\u00020\u00082\u0007\u0010\u0082\u0001\u001a\u00020\u00088\u0004@BX\u0084\u000e\u00a2\u0006\u000f\n\u0006\u0008\u0087\u0001\u0010\u0088\u0001\u001a\u0005\u0008\u0089\u0001\u0010eR-\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000b8\u0004@BX\u0084\u000e\u00a2\u0006\u0010\n\u0006\u0008\u008a\u0001\u0010\u008b\u0001\u001a\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008f\u0001\u0010\u0090\u0001R#\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00068\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0092\u0001\u0010\u0084\u0001R!\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R(\u0010\u009f\u0001\u001a\u00020\u00088\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u009b\u0001\u0010\u0088\u0001\u001a\u0005\u0008\u009c\u0001\u0010e\"\u0006\u0008\u009d\u0001\u0010\u009e\u0001R(\u0010\u00a3\u0001\u001a\u00020\u00088\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00a0\u0001\u0010\u0088\u0001\u001a\u0005\u0008\u00a1\u0001\u0010e\"\u0006\u0008\u00a2\u0001\u0010\u009e\u0001R\u001b\u0010\u00a6\u0001\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001R\u001b\u0010\u00a9\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001R\u001b\u0010\u00ac\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R\u001b\u0010\u00af\u0001\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001R\u001c\u0010\u00b3\u0001\u001a\u0005\u0018\u00010\u00b0\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b1\u0001\u0010\u00b2\u0001R\u001b\u0010\u00b6\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001R\u0019\u0010\u00b9\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001R\u001a\u0010:\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001R\u001c\u0010\u00bf\u0001\u001a\u0005\u0018\u00010\u00bc\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00bd\u0001\u0010\u00be\u0001R\u0019\u0010\u00c1\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c0\u0001\u0010\u00b8\u0001R\u0017\u0010\u00c4\u0001\u001a\u00020=8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001R\u0017\u0010\u00c7\u0001\u001a\u00020G8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c5\u0001\u0010\u00c6\u0001R\u0017\u0010\u00ca\u0001\u001a\u00020A8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c8\u0001\u0010\u00c9\u0001R\u0017\u0010\u00cd\u0001\u001a\u00020D8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001\u00a8\u0006\u00ce\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/e2;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/f2;",
        "Ls0/g;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/foundation/i3;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/input/pointer/t0;",
        "",
        "canDrag",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientationLock",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;)V",
        "Lt0/h;",
        "cd",
        "()Lt0/h;",
        "Lkotlinx/coroutines/channels/p;",
        "Landroidx/compose/foundation/gestures/d1;",
        "ad",
        "()Lkotlinx/coroutines/channels/p;",
        "Landroidx/compose/foundation/gestures/o5;",
        "bd",
        "()Landroidx/compose/foundation/gestures/o5;",
        "",
        "md",
        "()V",
        "Landroidx/compose/foundation/gestures/d1$c;",
        "event",
        "Vc",
        "(Landroidx/compose/foundation/gestures/d1$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/d1$d;",
        "Wc",
        "(Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Uc",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Zc",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V",
        "dd",
        "Landroidx/compose/ui/input/pointer/f0;",
        "initialDown",
        "Landroidx/compose/ui/input/pointer/e0;",
        "pointerId",
        "Lo0/g;",
        "initialTouchSlopPositionChange",
        "verifyConsumptionInFinalPass",
        "Mc",
        "(Landroidx/compose/ui/input/pointer/f0;JJZ)V",
        "Oc",
        "(J)V",
        "Kc",
        "touchSlopDetector",
        "Lc",
        "(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V",
        "Landroidx/compose/foundation/gestures/c1$a;",
        "state",
        "Yc",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$a;)V",
        "Landroidx/compose/foundation/gestures/c1$c;",
        "Tc",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$c;)V",
        "Landroidx/compose/foundation/gestures/c1$b;",
        "Sc",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$b;)V",
        "Landroidx/compose/foundation/gestures/c1$d;",
        "Xc",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$d;)V",
        "down",
        "slopTriggerChange",
        "overSlopOffset",
        "gd",
        "(Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;J)V",
        "change",
        "dragAmount",
        "fd",
        "(Landroidx/compose/ui/input/pointer/f0;J)V",
        "hd",
        "(Landroidx/compose/ui/input/pointer/f0;)V",
        "ed",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/gestures/d1$b;",
        "Lkotlin/ParameterName;",
        "name",
        "dragDelta",
        "Lkotlin/coroutines/Continuation;",
        "",
        "forEachDelta",
        "yc",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "startedPosition",
        "Qc",
        "Rc",
        "(Landroidx/compose/foundation/gestures/d1$d;)V",
        "ld",
        "()Z",
        "Qb",
        "Hc",
        "Ls0/f;",
        "Y5",
        "(Ls0/f;)Z",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "Ls0/c;",
        "v8",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V",
        "Ba",
        "t7",
        "(Landroidx/compose/ui/input/pointer/f0;)Z",
        "s4",
        "xc",
        "shouldResetPointerInputHandling",
        "nd",
        "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;Z)V",
        "Pc",
        "(Landroidx/compose/foundation/gestures/d1;)V",
        "s",
        "Landroidx/compose/foundation/gestures/u3;",
        "Gc",
        "()Landroidx/compose/foundation/gestures/u3;",
        "kd",
        "(Landroidx/compose/foundation/gestures/u3;)V",
        "value",
        "t",
        "Lkotlin/jvm/functions/Function1;",
        "Cc",
        "()Lkotlin/jvm/functions/Function1;",
        "u",
        "Z",
        "Ec",
        "v",
        "Landroidx/compose/foundation/interaction/j;",
        "Fc",
        "()Landroidx/compose/foundation/interaction/j;",
        "Landroidx/compose/ui/node/j;",
        "w",
        "Landroidx/compose/ui/node/j;",
        "gestureNode",
        "x",
        "_canDrag",
        "y",
        "Lkotlinx/coroutines/channels/p;",
        "channel",
        "Landroidx/compose/foundation/interaction/a$b;",
        "z",
        "Landroidx/compose/foundation/interaction/a$b;",
        "dragInteraction",
        "A",
        "Ic",
        "id",
        "(Z)V",
        "isListeningForEvents",
        "B",
        "Jc",
        "jd",
        "isListeningForPointerInputEvents",
        "C",
        "Landroidx/compose/foundation/gestures/c1$a;",
        "_awaitDownState",
        "D",
        "Landroidx/compose/foundation/gestures/c1$d;",
        "_draggingState",
        "E",
        "Landroidx/compose/foundation/gestures/c1$c;",
        "_awaitTouchSlopState",
        "F",
        "Landroidx/compose/foundation/gestures/c1$b;",
        "_awaitGesturePickupState",
        "Landroidx/compose/foundation/gestures/c1;",
        "G",
        "Landroidx/compose/foundation/gestures/c1;",
        "currentDragState",
        "H",
        "Lt0/h;",
        "velocityTracker",
        "I",
        "J",
        "previousPositionOnScreen",
        "L",
        "Landroidx/compose/foundation/gestures/o5;",
        "Landroidx/compose/foundation/gestures/a3;",
        "M",
        "Landroidx/compose/foundation/gestures/a3;",
        "indirectPointerInputDragCycleDetector",
        "Q",
        "nodeOffset",
        "zc",
        "()Landroidx/compose/foundation/gestures/c1$a;",
        "awaitDownState",
        "Dc",
        "()Landroidx/compose/foundation/gestures/c1$d;",
        "draggingState",
        "Bc",
        "()Landroidx/compose/foundation/gestures/c1$c;",
        "awaitTouchSlopState",
        "Ac",
        "()Landroidx/compose/foundation/gestures/c1$b;",
        "awaitGesturePickupState",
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
        "SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1162:1\n1#2:1163\n118#3:1164\n35#3,5:1165\n119#3:1170\n118#3:1171\n35#3,5:1172\n119#3:1177\n118#3:1178\n35#3,5:1179\n119#3:1184\n88#3:1187\n35#3,5:1188\n89#3:1193\n103#3:1194\n35#3,5:1195\n104#3:1200\n118#3:1201\n35#3,5:1202\n119#3:1207\n118#3:1208\n35#3,5:1209\n119#3:1214\n273#4:1185\n273#4:1186\n*S KotlinDebug\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n*L\n805#1:1164\n805#1:1165,5\n805#1:1170\n814#1:1171\n814#1:1172,5\n814#1:1177\n836#1:1178\n836#1:1179,5\n836#1:1184\n948#1:1187\n948#1:1188,5\n948#1:1193\n949#1:1194\n949#1:1195,5\n949#1:1200\n980#1:1201\n980#1:1202,5\n980#1:1207\n982#1:1208\n982#1:1209,5\n982#1:1214\n866#1:1185\n882#1:1186\n*E\n"
    }
.end annotation


# static fields
.field public static final X:I = 0x8


# instance fields
.field private A:Z

.field private B:Z

.field private C:Landroidx/compose/foundation/gestures/c1$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private D:Landroidx/compose/foundation/gestures/c1$d;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private E:Landroidx/compose/foundation/gestures/c1$c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private F:Landroidx/compose/foundation/gestures/c1$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private G:Landroidx/compose/foundation/gestures/c1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private H:Lt0/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private I:J

.field private L:Landroidx/compose/foundation/gestures/o5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private M:Landroidx/compose/foundation/gestures/a3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Q:J

.field private s:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/input/pointer/t0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Z

.field private v:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/node/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final x:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/input/pointer/t0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private y:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/d1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private z:Landroidx/compose/foundation/interaction/a$b;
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

.method public constructor <init>(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/input/pointer/t0;",
            "Ljava/lang/Boolean;",
            ">;Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/gestures/u3;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p4, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/gestures/e2;->t:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-boolean p2, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 10
    iput-object p3, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 12
    new-instance p1, Landroidx/compose/foundation/gestures/d2;

    .line 14
    invoke-direct {p1, p0}, Landroidx/compose/foundation/gestures/d2;-><init>(Landroidx/compose/foundation/gestures/e2;)V

    .line 17
    iput-object p1, p0, Landroidx/compose/foundation/gestures/e2;->x:Lkotlin/jvm/functions/Function1;

    .line 19
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Lo0/g;->b()J

    .line 27
    move-result-wide p2

    .line 28
    iput-wide p2, p0, Landroidx/compose/foundation/gestures/e2;->I:J

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Lo0/g;->c()J

    .line 36
    move-result-wide p1

    .line 37
    iput-wide p1, p0, Landroidx/compose/foundation/gestures/e2;->Q:J

    .line 39
    return-void
.end method

.method private final Ac()Landroidx/compose/foundation/gestures/c1$b;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->F:Landroidx/compose/foundation/gestures/c1$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/gestures/c1$b;

    .line 7
    const/4 v6, 0x7

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/gestures/c1$b;-><init>(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    iput-object v1, p0, Landroidx/compose/foundation/gestures/e2;->F:Landroidx/compose/foundation/gestures/c1$b;

    .line 18
    return-object v1

    .line 19
    :cond_0
    return-object v0
.end method

.method private final Bc()Landroidx/compose/foundation/gestures/c1$c;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->E:Landroidx/compose/foundation/gestures/c1$c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/gestures/c1$c;

    .line 7
    const/4 v6, 0x7

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/gestures/c1$c;-><init>(Landroidx/compose/ui/input/pointer/f0;JZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    iput-object v1, p0, Landroidx/compose/foundation/gestures/e2;->E:Landroidx/compose/foundation/gestures/c1$c;

    .line 18
    return-object v1

    .line 19
    :cond_0
    return-object v0
.end method

.method private final Dc()Landroidx/compose/foundation/gestures/c1$d;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->D:Landroidx/compose/foundation/gestures/c1$d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/gestures/c1$d;

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    const-wide/16 v3, 0x0

    .line 11
    invoke-direct {v0, v3, v4, v1, v2}, Landroidx/compose/foundation/gestures/c1$d;-><init>(JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->D:Landroidx/compose/foundation/gestures/c1$d;

    .line 16
    :cond_0
    return-object v0
.end method

.method private final Kc()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->zc()Landroidx/compose/foundation/gestures/c1$a;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/c1$a$a;->NotInitialized:Landroidx/compose/foundation/gestures/c1$a$a;

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/c1$a;->c(Landroidx/compose/foundation/gestures/c1$a$a;)V

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/c1$a;->d(Z)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->G:Landroidx/compose/foundation/gestures/c1;

    .line 16
    return-void
.end method

.method private final Lc(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->Ac()Landroidx/compose/foundation/gestures/c1$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/c1$b;->d(Landroidx/compose/ui/input/pointer/f0;)V

    .line 8
    invoke-virtual {v0, p2, p3}, Landroidx/compose/foundation/gestures/c1$b;->e(J)V

    .line 11
    const/4 p1, 0x1

    .line 12
    const/4 p2, 0x0

    .line 13
    const-wide/16 v1, 0x0

    .line 15
    invoke-static {p4, v1, v2, p1, p2}, Landroidx/compose/foundation/gestures/o5;->i(Landroidx/compose/foundation/gestures/o5;JILjava/lang/Object;)V

    .line 18
    invoke-virtual {v0, p4}, Landroidx/compose/foundation/gestures/c1$b;->f(Landroidx/compose/foundation/gestures/o5;)V

    .line 21
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->G:Landroidx/compose/foundation/gestures/c1;

    .line 23
    return-void
.end method

.method private final Mc(Landroidx/compose/ui/input/pointer/f0;JJZ)V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->Bc()Landroidx/compose/foundation/gestures/c1$c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/gestures/c1$c;->d(Landroidx/compose/ui/input/pointer/f0;)V

    .line 8
    invoke-virtual {v0, p2, p3}, Landroidx/compose/foundation/gestures/c1$c;->e(J)V

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 13
    if-nez p1, :cond_0

    .line 15
    new-instance v1, Landroidx/compose/foundation/gestures/o5;

    .line 17
    iget-object v2, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 19
    const/4 v5, 0x2

    .line 20
    const/4 v6, 0x0

    .line 21
    const-wide/16 v3, 0x0

    .line 23
    invoke-direct/range {v1 .. v6}, Landroidx/compose/foundation/gestures/o5;-><init>(Landroidx/compose/foundation/gestures/u3;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    iput-object v1, p0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    if-eqz p1, :cond_1

    .line 31
    iget-object p2, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 33
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/o5;->j(Landroidx/compose/foundation/gestures/u3;)V

    .line 36
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 38
    if-eqz p1, :cond_2

    .line 40
    invoke-virtual {p1, p4, p5}, Landroidx/compose/foundation/gestures/o5;->h(J)V

    .line 43
    :cond_2
    :goto_0
    invoke-virtual {v0, p6}, Landroidx/compose/foundation/gestures/c1$c;->f(Z)V

    .line 46
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->G:Landroidx/compose/foundation/gestures/c1;

    .line 48
    return-void
.end method

.method static Nc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/ui/input/pointer/f0;JJZILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    if-nez p8, :cond_2

    .line 3
    and-int/lit8 p8, p7, 0x4

    .line 5
    if-eqz p8, :cond_0

    .line 7
    sget-object p4, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide p4

    .line 16
    :cond_0
    move-wide v4, p4

    .line 17
    and-int/lit8 p4, p7, 0x8

    .line 19
    if-eqz p4, :cond_1

    .line 21
    const/4 p6, 0x0

    .line 22
    :cond_1
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-wide v2, p2

    .line 25
    move v6, p6

    .line 26
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/e2;->Mc(Landroidx/compose/ui/input/pointer/f0;JJZ)V

    .line 29
    return-void

    .line 30
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 32
    const-string p1, "Super calls with default arguments not supported in this target, function: moveToAwaitTouchSlopState-aWI9W7U"

    .line 34
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 37
    throw p0
.end method

.method private final Oc(J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->Dc()Landroidx/compose/foundation/gestures/c1$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/gestures/c1$d;->b(J)V

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->G:Landroidx/compose/foundation/gestures/c1;

    .line 10
    return-void
.end method

.method private final Sc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$b;)V
    .locals 11

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 3
    if-eq p2, v0, :cond_0

    .line 5
    goto/16 :goto_3

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 10
    move-result-object p2

    .line 11
    move-object v0, p2

    .line 12
    check-cast v0, Ljava/util/Collection;

    .line 14
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    move v2, v1

    .line 20
    :goto_0
    if-ge v2, v0, :cond_2

    .line 22
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 28
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    move p2, v1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/4 p2, 0x1

    .line 40
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 43
    move-result-object v0

    .line 44
    move-object v2, v0

    .line 45
    check-cast v2, Ljava/util/Collection;

    .line 47
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 50
    move-result v2

    .line 51
    :goto_2
    if-ge v1, v2, :cond_7

    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 59
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_6

    .line 65
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_3

    .line 75
    goto :goto_4

    .line 76
    :cond_3
    if-eqz p2, :cond_5

    .line 78
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 81
    move-result-object p1

    .line 82
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 91
    move-result-wide p1

    .line 92
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c1$b;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 95
    move-result-object v0

    .line 96
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 99
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 102
    move-result-wide v0

    .line 103
    invoke-static {p1, p2, v0, v1}, Lo0/g;->v(JJ)J

    .line 106
    move-result-wide v6

    .line 107
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c1$b;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 110
    move-result-object v3

    .line 111
    if-eqz v3, :cond_4

    .line 113
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c1$b;->b()J

    .line 116
    move-result-wide v4

    .line 117
    const/16 v9, 0x8

    .line 119
    const/4 v10, 0x0

    .line 120
    const/4 v8, 0x0

    .line 121
    move-object v2, p0

    .line 122
    invoke-static/range {v2 .. v10}, Landroidx/compose/foundation/gestures/e2;->Nc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/ui/input/pointer/f0;JJZILjava/lang/Object;)V

    .line 125
    return-void

    .line 126
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 128
    const-string p2, "AwaitGesturePickup.initialDown was not initialized."

    .line 130
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 133
    throw p1

    .line 134
    :cond_5
    :goto_3
    return-void

    .line 135
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 137
    goto :goto_2

    .line 138
    :cond_7
    :goto_4
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->Kc()V

    .line 141
    return-void
.end method

.method private final Tc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$c;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    sget-object v3, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    goto/16 :goto_8

    .line 13
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 16
    move-result-object v3

    .line 17
    move-object v4, v3

    .line 18
    check-cast v4, Ljava/util/Collection;

    .line 20
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 23
    move-result v4

    .line 24
    const/4 v5, 0x0

    .line 25
    move v6, v5

    .line 26
    :goto_0
    const/4 v7, 0x0

    .line 27
    if-ge v6, v4, :cond_2

    .line 29
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v8

    .line 33
    move-object v9, v8

    .line 34
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 36
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 39
    move-result-wide v9

    .line 40
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->b()J

    .line 43
    move-result-wide v11

    .line 44
    invoke-static {v9, v10, v11, v12}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 47
    move-result v9

    .line 48
    if-eqz v9, :cond_1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    move-object v8, v7

    .line 55
    :goto_1
    check-cast v8, Landroidx/compose/ui/input/pointer/f0;

    .line 57
    if-nez v8, :cond_6

    .line 59
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 62
    move-result-object v3

    .line 63
    move-object v4, v3

    .line 64
    check-cast v4, Ljava/util/Collection;

    .line 66
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 69
    move-result v4

    .line 70
    move v6, v5

    .line 71
    :goto_2
    if-ge v6, v4, :cond_4

    .line 73
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    move-result-object v8

    .line 77
    move-object v9, v8

    .line 78
    check-cast v9, Landroidx/compose/ui/input/pointer/f0;

    .line 80
    invoke-virtual {v9}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 83
    move-result v9

    .line 84
    if-eqz v9, :cond_3

    .line 86
    goto :goto_3

    .line 87
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object v8, v7

    .line 91
    :goto_3
    check-cast v8, Landroidx/compose/ui/input/pointer/f0;

    .line 93
    if-nez v8, :cond_5

    .line 95
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/e2;->Kc()V

    .line 98
    return-void

    .line 99
    :cond_5
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 102
    move-result-wide v3

    .line 103
    invoke-virtual {v2, v3, v4}, Landroidx/compose/foundation/gestures/c1$c;->e(J)V

    .line 106
    :cond_6
    sget-object v3, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 108
    const-string v4, "AwaitTouchSlop.touchSlopDetector was not initialized"

    .line 110
    const-string v6, "AwaitTouchSlop.initialDown was not initialized"

    .line 112
    if-ne v1, v3, :cond_13

    .line 114
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_10

    .line 120
    invoke-static {v8}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_a

    .line 126
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 129
    move-result-object v3

    .line 130
    move-object v9, v3

    .line 131
    check-cast v9, Ljava/util/Collection;

    .line 133
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 136
    move-result v9

    .line 137
    move v10, v5

    .line 138
    :goto_4
    if-ge v10, v9, :cond_8

    .line 140
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    move-result-object v11

    .line 144
    move-object v12, v11

    .line 145
    check-cast v12, Landroidx/compose/ui/input/pointer/f0;

    .line 147
    invoke-virtual {v12}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 150
    move-result v12

    .line 151
    if-eqz v12, :cond_7

    .line 153
    move-object v7, v11

    .line 154
    goto :goto_5

    .line 155
    :cond_7
    add-int/lit8 v10, v10, 0x1

    .line 157
    goto :goto_4

    .line 158
    :cond_8
    :goto_5
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 160
    if-nez v7, :cond_9

    .line 162
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/e2;->Kc()V

    .line 165
    goto/16 :goto_7

    .line 167
    :cond_9
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 170
    move-result-wide v9

    .line 171
    invoke-virtual {v2, v9, v10}, Landroidx/compose/foundation/gestures/c1$c;->e(J)V

    .line 174
    goto/16 :goto_7

    .line 176
    :cond_a
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 179
    move-result-object v3

    .line 180
    invoke-static {v0, v3}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 183
    move-result-object v3

    .line 184
    check-cast v3, Landroidx/compose/ui/platform/l5;

    .line 186
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 189
    move-result v7

    .line 190
    invoke-static {v3, v7}, Landroidx/compose/foundation/gestures/x1;->r0(Landroidx/compose/ui/platform/l5;I)F

    .line 193
    move-result v12

    .line 194
    invoke-direct {v0}, Landroidx/compose/foundation/gestures/e2;->bd()Landroidx/compose/foundation/gestures/o5;

    .line 197
    move-result-object v9

    .line 198
    invoke-static {v8}, Landroidx/compose/ui/input/pointer/t;->m(Landroidx/compose/ui/input/pointer/f0;)J

    .line 201
    move-result-wide v10

    .line 202
    const/4 v15, 0x0

    .line 203
    const/4 v13, 0x0

    .line 204
    const/4 v14, 0x4

    .line 205
    invoke-static/range {v9 .. v15}, Landroidx/compose/foundation/gestures/o5;->e(Landroidx/compose/foundation/gestures/o5;JFZILjava/lang/Object;)J

    .line 208
    move-result-wide v9

    .line 209
    sget-boolean v3, Landroidx/compose/foundation/k2;->l:Z

    .line 211
    const/4 v7, 0x1

    .line 212
    const-wide v11, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 217
    const-wide v13, 0x7fffffff7fffffffL

    .line 222
    if-eqz v3, :cond_e

    .line 224
    and-long/2addr v13, v9

    .line 225
    cmp-long v3, v13, v11

    .line 227
    if-eqz v3, :cond_d

    .line 229
    invoke-virtual {v0, v8}, Landroidx/compose/foundation/gestures/e2;->t7(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 232
    move-result v3

    .line 233
    invoke-static {v0}, Landroidx/compose/foundation/l3;->c(Landroidx/compose/ui/node/j;)Landroidx/compose/foundation/i3;

    .line 236
    move-result-object v11

    .line 237
    if-eqz v11, :cond_b

    .line 239
    invoke-interface {v11, v8}, Landroidx/compose/foundation/i3;->t7(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 242
    move-result v11

    .line 243
    if-ne v11, v7, :cond_b

    .line 245
    move v11, v7

    .line 246
    goto :goto_6

    .line 247
    :cond_b
    move v11, v5

    .line 248
    :goto_6
    if-nez v3, :cond_c

    .line 250
    if-eqz v11, :cond_c

    .line 252
    invoke-virtual {v2, v7}, Landroidx/compose/foundation/gestures/c1$c;->f(Z)V

    .line 255
    goto :goto_7

    .line 256
    :cond_c
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 259
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 262
    move-result-object v3

    .line 263
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 266
    invoke-direct {v0, v3, v8, v9, v10}, Landroidx/compose/foundation/gestures/e2;->gd(Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;J)V

    .line 269
    invoke-direct {v0, v8, v9, v10}, Landroidx/compose/foundation/gestures/e2;->fd(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 272
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 275
    move-result-wide v9

    .line 276
    invoke-direct {v0, v9, v10}, Landroidx/compose/foundation/gestures/e2;->Oc(J)V

    .line 279
    goto :goto_7

    .line 280
    :cond_d
    invoke-virtual {v2, v7}, Landroidx/compose/foundation/gestures/c1$c;->f(Z)V

    .line 283
    goto :goto_7

    .line 284
    :cond_e
    and-long/2addr v13, v9

    .line 285
    cmp-long v3, v13, v11

    .line 287
    if-eqz v3, :cond_f

    .line 289
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 292
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 295
    move-result-object v3

    .line 296
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 299
    invoke-direct {v0, v3, v8, v9, v10}, Landroidx/compose/foundation/gestures/e2;->gd(Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;J)V

    .line 302
    invoke-direct {v0, v8, v9, v10}, Landroidx/compose/foundation/gestures/e2;->fd(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 305
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 308
    move-result-wide v9

    .line 309
    invoke-direct {v0, v9, v10}, Landroidx/compose/foundation/gestures/e2;->Oc(J)V

    .line 312
    goto :goto_7

    .line 313
    :cond_f
    invoke-virtual {v2, v7}, Landroidx/compose/foundation/gestures/c1$c;->f(Z)V

    .line 316
    goto :goto_7

    .line 317
    :cond_10
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 320
    move-result-object v3

    .line 321
    if-eqz v3, :cond_12

    .line 323
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->b()J

    .line 326
    move-result-wide v9

    .line 327
    iget-object v7, v0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 329
    if-eqz v7, :cond_11

    .line 331
    invoke-direct {v0, v3, v9, v10, v7}, Landroidx/compose/foundation/gestures/e2;->Lc(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V

    .line 334
    goto :goto_7

    .line 335
    :cond_11
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 337
    invoke-direct {v1, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 340
    throw v1

    .line 341
    :cond_12
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 343
    invoke-direct {v1, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 346
    throw v1

    .line 347
    :cond_13
    :goto_7
    sget-object v3, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 349
    if-ne v1, v3, :cond_17

    .line 351
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->c()Z

    .line 354
    move-result v1

    .line 355
    if-eqz v1, :cond_17

    .line 357
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 360
    move-result v1

    .line 361
    if-eqz v1, :cond_16

    .line 363
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->a()Landroidx/compose/ui/input/pointer/f0;

    .line 366
    move-result-object v1

    .line 367
    if-eqz v1, :cond_15

    .line 369
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/c1$c;->b()J

    .line 372
    move-result-wide v2

    .line 373
    iget-object v5, v0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 375
    if-eqz v5, :cond_14

    .line 377
    invoke-direct {v0, v1, v2, v3, v5}, Landroidx/compose/foundation/gestures/e2;->Lc(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V

    .line 380
    return-void

    .line 381
    :cond_14
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 383
    invoke-direct {v1, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 386
    throw v1

    .line 387
    :cond_15
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 389
    invoke-direct {v1, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 392
    throw v1

    .line 393
    :cond_16
    invoke-virtual {v2, v5}, Landroidx/compose/foundation/gestures/c1$c;->f(Z)V

    .line 396
    :cond_17
    :goto_8
    return-void
.end method

.method private final Uc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/gestures/e2$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/e2$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/e2$b;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/e2$b;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/e2$b;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/gestures/e2$b;-><init>(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/gestures/e2$b;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/e2$b;->c:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v4, :cond_1

    .line 37
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1

    .line 49
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 54
    if-eqz p1, :cond_4

    .line 56
    iget-object v2, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 58
    if-eqz v2, :cond_3

    .line 60
    new-instance v5, Landroidx/compose/foundation/interaction/a$a;

    .line 62
    invoke-direct {v5, p1}, Landroidx/compose/foundation/interaction/a$a;-><init>(Landroidx/compose/foundation/interaction/a$b;)V

    .line 65
    iput v4, v0, Landroidx/compose/foundation/gestures/e2$b;->c:I

    .line 67
    invoke-interface {v2, v5, v0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    iput-object v3, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 76
    :cond_4
    new-instance p1, Landroidx/compose/foundation/gestures/d1$d;

    .line 78
    sget-object v0, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 86
    move-result-wide v0

    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-direct {p1, v0, v1, v2, v3}, Landroidx/compose/foundation/gestures/d1$d;-><init>(JZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 91
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/e2;->Rc(Landroidx/compose/foundation/gestures/d1$d;)V

    .line 94
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    return-object p1
.end method

.method private final Vc(Landroidx/compose/foundation/gestures/d1$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/d1$c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/gestures/e2$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/e2$c;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/e2$c;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/e2$c;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/e2$c;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/gestures/e2$c;-><init>(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/gestures/e2$c;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/e2$c;->e:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    if-eq v2, v4, :cond_2

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    iget-object p1, v0, Landroidx/compose/foundation/gestures/e2$c;->b:Ljava/lang/Object;

    .line 41
    check-cast p1, Landroidx/compose/foundation/interaction/a$b;

    .line 43
    iget-object v0, v0, Landroidx/compose/foundation/gestures/e2$c;->a:Ljava/lang/Object;

    .line 45
    check-cast v0, Landroidx/compose/foundation/gestures/d1$c;

    .line 47
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    goto :goto_3

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 53
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    throw p1

    .line 59
    :cond_2
    iget-object p1, v0, Landroidx/compose/foundation/gestures/e2$c;->a:Ljava/lang/Object;

    .line 61
    check-cast p1, Landroidx/compose/foundation/gestures/d1$c;

    .line 63
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 70
    iget-object p2, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 72
    if-eqz p2, :cond_4

    .line 74
    iget-object v2, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 76
    if-eqz v2, :cond_4

    .line 78
    new-instance v5, Landroidx/compose/foundation/interaction/a$a;

    .line 80
    invoke-direct {v5, p2}, Landroidx/compose/foundation/interaction/a$a;-><init>(Landroidx/compose/foundation/interaction/a$b;)V

    .line 83
    iput-object p1, v0, Landroidx/compose/foundation/gestures/e2$c;->a:Ljava/lang/Object;

    .line 85
    iput v4, v0, Landroidx/compose/foundation/gestures/e2$c;->e:I

    .line 87
    invoke-interface {v2, v5, v0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    move-result-object p2

    .line 91
    if-ne p2, v1, :cond_4

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    :goto_1
    new-instance p2, Landroidx/compose/foundation/interaction/a$b;

    .line 96
    invoke-direct {p2}, Landroidx/compose/foundation/interaction/a$b;-><init>()V

    .line 99
    iget-object v2, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 101
    if-eqz v2, :cond_6

    .line 103
    iput-object p1, v0, Landroidx/compose/foundation/gestures/e2$c;->a:Ljava/lang/Object;

    .line 105
    iput-object p2, v0, Landroidx/compose/foundation/gestures/e2$c;->b:Ljava/lang/Object;

    .line 107
    iput v3, v0, Landroidx/compose/foundation/gestures/e2$c;->e:I

    .line 109
    invoke-interface {v2, p2, v0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 112
    move-result-object v0

    .line 113
    if-ne v0, v1, :cond_5

    .line 115
    :goto_2
    return-object v1

    .line 116
    :cond_5
    move-object v0, p1

    .line 117
    move-object p1, p2

    .line 118
    :goto_3
    move-object p2, p1

    .line 119
    move-object p1, v0

    .line 120
    :cond_6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 122
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/d1$c;->a()J

    .line 125
    move-result-wide p1

    .line 126
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/e2;->Qc(J)V

    .line 129
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    return-object p1
.end method

.method private final Wc(Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/d1$d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/gestures/e2$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/e2$d;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/e2$d;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/e2$d;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/e2$d;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/gestures/e2$d;-><init>(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/gestures/e2$d;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/e2$d;->d:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/compose/foundation/gestures/e2$d;->a:Ljava/lang/Object;

    .line 38
    check-cast p1, Landroidx/compose/foundation/gestures/d1$d;

    .line 40
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    iget-object p2, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 57
    if-eqz p2, :cond_4

    .line 59
    iget-object v2, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 61
    if-eqz v2, :cond_3

    .line 63
    new-instance v4, Landroidx/compose/foundation/interaction/a$c;

    .line 65
    invoke-direct {v4, p2}, Landroidx/compose/foundation/interaction/a$c;-><init>(Landroidx/compose/foundation/interaction/a$b;)V

    .line 68
    iput-object p1, v0, Landroidx/compose/foundation/gestures/e2$d;->a:Ljava/lang/Object;

    .line 70
    iput v3, v0, Landroidx/compose/foundation/gestures/e2$d;->d:I

    .line 72
    invoke-interface {v2, v4, v0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    move-result-object p2

    .line 76
    if-ne p2, v1, :cond_3

    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    const/4 p2, 0x0

    .line 80
    iput-object p2, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 82
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/e2;->Rc(Landroidx/compose/foundation/gestures/d1$d;)V

    .line 85
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    return-object p1
.end method

.method private final Xc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$d;)V
    .locals 9

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 3
    if-eq p2, v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c1$d;->a()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 13
    move-result-object p2

    .line 14
    move-object v2, p2

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    move v4, v3

    .line 23
    :goto_0
    const/4 v5, 0x0

    .line 24
    if-ge v4, v2, :cond_2

    .line 26
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v6

    .line 30
    move-object v7, v6

    .line 31
    check-cast v7, Landroidx/compose/ui/input/pointer/f0;

    .line 33
    invoke-virtual {v7}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 36
    move-result-wide v7

    .line 37
    invoke-static {v7, v8, v0, v1}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move-object v6, v5

    .line 48
    :goto_1
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 50
    if-nez v6, :cond_3

    .line 52
    :goto_2
    return-void

    .line 53
    :cond_3
    invoke-static {v6}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_8

    .line 59
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 62
    move-result-object p1

    .line 63
    move-object p2, p1

    .line 64
    check-cast p2, Ljava/util/Collection;

    .line 66
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 69
    move-result p2

    .line 70
    :goto_3
    if-ge v3, p2, :cond_5

    .line 72
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    move-result-object v0

    .line 76
    move-object v1, v0

    .line 77
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 79
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_4

    .line 85
    move-object v5, v0

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 89
    goto :goto_3

    .line 90
    :cond_5
    :goto_4
    check-cast v5, Landroidx/compose/ui/input/pointer/f0;

    .line 92
    if-nez v5, :cond_7

    .line 94
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_6

    .line 100
    invoke-static {v6}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_6

    .line 106
    invoke-direct {p0, v6}, Landroidx/compose/foundation/gestures/e2;->hd(Landroidx/compose/ui/input/pointer/f0;)V

    .line 109
    goto :goto_5

    .line 110
    :cond_6
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ed()V

    .line 113
    :goto_5
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->Kc()V

    .line 116
    return-void

    .line 117
    :cond_7
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 120
    move-result-wide p1

    .line 121
    invoke-virtual {p3, p1, p2}, Landroidx/compose/foundation/gestures/c1$d;->b(J)V

    .line 124
    return-void

    .line 125
    :cond_8
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_9

    .line 131
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ed()V

    .line 134
    return-void

    .line 135
    :cond_9
    invoke-static {v6}, Landroidx/compose/ui/input/pointer/t;->m(Landroidx/compose/ui/input/pointer/f0;)J

    .line 138
    move-result-wide p1

    .line 139
    invoke-static {p1, p2}, Lo0/g;->m(J)F

    .line 142
    move-result p1

    .line 143
    const/4 p2, 0x0

    .line 144
    cmpg-float p1, p1, p2

    .line 146
    if-nez p1, :cond_a

    .line 148
    return-void

    .line 149
    :cond_a
    invoke-static {v6}, Landroidx/compose/ui/input/pointer/t;->k(Landroidx/compose/ui/input/pointer/f0;)J

    .line 152
    move-result-wide p1

    .line 153
    invoke-direct {p0, v6, p1, p2}, Landroidx/compose/foundation/gestures/e2;->fd(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 156
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 159
    return-void
.end method

.method private final Yc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$a;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    :cond_0
    :goto_0
    move-object v0, p0

    .line 12
    goto/16 :goto_2

    .line 14
    :cond_1
    const/4 v0, 0x2

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {p1, v2, v2, v0, v1}, Landroidx/compose/foundation/gestures/j5;->q(Landroidx/compose/ui/input/pointer/s;ZZILjava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    move-object v1, p1

    .line 33
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 35
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c1$a;->a()Landroidx/compose/foundation/gestures/c1$a$a;

    .line 38
    move-result-object p1

    .line 39
    sget-object v0, Landroidx/compose/foundation/gestures/e2$a;->a:[I

    .line 41
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 44
    move-result p1

    .line 45
    aget p1, v0, p1

    .line 47
    const/4 v0, 0x1

    .line 48
    if-ne p1, v0, :cond_4

    .line 50
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->ld()Z

    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_3

    .line 56
    sget-object p1, Landroidx/compose/foundation/gestures/c1$a$a;->Yes:Landroidx/compose/foundation/gestures/c1$a$a;

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    sget-object p1, Landroidx/compose/foundation/gestures/c1$a$a;->No:Landroidx/compose/foundation/gestures/c1$a$a;

    .line 61
    goto :goto_1

    .line 62
    :cond_4
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c1$a;->a()Landroidx/compose/foundation/gestures/c1$a$a;

    .line 65
    move-result-object p1

    .line 66
    :goto_1
    invoke-virtual {p3, p1}, Landroidx/compose/foundation/gestures/c1$a;->c(Landroidx/compose/foundation/gestures/c1$a$a;)V

    .line 69
    sget-object v2, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 71
    if-ne p2, v2, :cond_5

    .line 73
    sget-object v2, Landroidx/compose/foundation/gestures/c1$a$a;->No:Landroidx/compose/foundation/gestures/c1$a$a;

    .line 75
    if-ne p1, v2, :cond_5

    .line 77
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 80
    invoke-virtual {p3, v0}, Landroidx/compose/foundation/gestures/c1$a;->d(Z)V

    .line 83
    :cond_5
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 85
    if-ne p2, v0, :cond_0

    .line 87
    sget-object p2, Landroidx/compose/foundation/gestures/c1$a$a;->Yes:Landroidx/compose/foundation/gestures/c1$a$a;

    .line 89
    if-ne p1, p2, :cond_6

    .line 91
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 94
    move-result-wide v2

    .line 95
    const/16 v7, 0xc

    .line 97
    const/4 v8, 0x0

    .line 98
    const-wide/16 v4, 0x0

    .line 100
    const/4 v6, 0x0

    .line 101
    move-object v0, p0

    .line 102
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/gestures/e2;->Nc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/ui/input/pointer/f0;JJZILjava/lang/Object;)V

    .line 105
    return-void

    .line 106
    :cond_6
    move-object v0, p0

    .line 107
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/c1$a;->b()Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_7

    .line 113
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 115
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    invoke-static {}, Lo0/g;->c()J

    .line 121
    move-result-wide p2

    .line 122
    invoke-direct {p0, v1, v1, p2, p3}, Landroidx/compose/foundation/gestures/e2;->gd(Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;J)V

    .line 125
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    invoke-static {}, Lo0/g;->c()J

    .line 131
    move-result-wide p1

    .line 132
    invoke-direct {p0, v1, p1, p2}, Landroidx/compose/foundation/gestures/e2;->fd(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 135
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 138
    move-result-wide p1

    .line 139
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/e2;->Oc(J)V

    .line 142
    :cond_7
    :goto_2
    return-void
.end method

.method private final Zc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->G:Landroidx/compose/foundation/gestures/c1;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    instance-of v1, v0, Landroidx/compose/foundation/gestures/c1$a;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Landroidx/compose/foundation/gestures/c1$a;

    .line 11
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/e2;->Yc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$a;)V

    .line 14
    return-void

    .line 15
    :cond_0
    instance-of v1, v0, Landroidx/compose/foundation/gestures/c1$c;

    .line 17
    if-eqz v1, :cond_1

    .line 19
    check-cast v0, Landroidx/compose/foundation/gestures/c1$c;

    .line 21
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/e2;->Tc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$c;)V

    .line 24
    return-void

    .line 25
    :cond_1
    instance-of v1, v0, Landroidx/compose/foundation/gestures/c1$b;

    .line 27
    if-eqz v1, :cond_2

    .line 29
    check-cast v0, Landroidx/compose/foundation/gestures/c1$b;

    .line 31
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/e2;->Sc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$b;)V

    .line 34
    return-void

    .line 35
    :cond_2
    instance-of v1, v0, Landroidx/compose/foundation/gestures/c1$d;

    .line 37
    if-eqz v1, :cond_3

    .line 39
    check-cast v0, Landroidx/compose/foundation/gestures/c1$d;

    .line 41
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/gestures/e2;->Xc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$d;)V

    .line 44
    return-void

    .line 45
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 47
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 50
    throw p1

    .line 51
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 53
    const-string p2, "currentDragState should not be null"

    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    throw p1
.end method

.method private final ad()Lkotlinx/coroutines/channels/p;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/d1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->y:Lkotlinx/coroutines/channels/p;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "Events channel not initialized."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private final bd()Landroidx/compose/foundation/gestures/o5;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "Touch slop detector not initialized."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private final cd()Lt0/h;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->H:Lt0/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "Velocity Tracker not initialized."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private final dd()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->Kc()V

    .line 4
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ed()V

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->H:Lt0/h;

    .line 14
    return-void
.end method

.method private final ed()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ad()Lkotlinx/coroutines/channels/p;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/d1$a;->b:Landroidx/compose/foundation/gestures/d1$a;

    .line 7
    invoke-interface {v0, v1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    return-void
.end method

.method private final fd(Landroidx/compose/ui/input/pointer/f0;J)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/e2;->I:J

    .line 15
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 17
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Lo0/g;->b()J

    .line 23
    move-result-wide v4

    .line 24
    invoke-static {v2, v3, v4, v5}, Lo0/g;->l(JJ)Z

    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 30
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/e2;->I:J

    .line 32
    invoke-static {v0, v1, v2, v3}, Lo0/g;->l(JJ)Z

    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_0

    .line 38
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/e2;->I:J

    .line 40
    invoke-static {v0, v1, v2, v3}, Lo0/g;->v(JJ)J

    .line 43
    move-result-wide v2

    .line 44
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/e2;->Q:J

    .line 46
    invoke-static {v4, v5, v2, v3}, Lo0/g;->w(JJ)J

    .line 49
    move-result-wide v2

    .line 50
    iput-wide v2, p0, Landroidx/compose/foundation/gestures/e2;->Q:J

    .line 52
    :cond_0
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/e2;->I:J

    .line 54
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->cd()Lt0/h;

    .line 57
    move-result-object v0

    .line 58
    iget-wide v1, p0, Landroidx/compose/foundation/gestures/e2;->Q:J

    .line 60
    invoke-virtual {v0}, Lt0/h;->d()Lt0/d;

    .line 63
    move-result-object v0

    .line 64
    invoke-interface {v0, p1, v1, v2}, Lt0/d;->c(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 67
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ad()Lkotlinx/coroutines/channels/p;

    .line 70
    move-result-object p1

    .line 71
    new-instance v0, Landroidx/compose/foundation/gestures/d1$b;

    .line 73
    const/4 v1, 0x0

    .line 74
    const/4 v2, 0x0

    .line 75
    invoke-direct {v0, p2, p3, v1, v2}, Landroidx/compose/foundation/gestures/d1$b;-><init>(JZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 78
    invoke-interface {p1, v0}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    return-void
.end method

.method private final gd(Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->H:Lt0/h;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lt0/h;

    .line 7
    invoke-direct {v0}, Lt0/h;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->H:Lt0/h;

    .line 12
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->cd()Lt0/h;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0, p1}, Lt0/i;->d(Lt0/h;Landroidx/compose/ui/input/pointer/f0;)V

    .line 19
    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 22
    move-result-wide v0

    .line 23
    invoke-static {v0, v1, p3, p4}, Lo0/g;->v(JJ)J

    .line 26
    move-result-wide p2

    .line 27
    sget-object p4, Lo0/g;->b:Lo0/g$a;

    .line 29
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Lo0/g;->c()J

    .line 35
    move-result-wide v0

    .line 36
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/e2;->Q:J

    .line 38
    iget-object p4, p0, Landroidx/compose/foundation/gestures/e2;->t:Lkotlin/jvm/functions/Function1;

    .line 40
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 43
    move-result p1

    .line 44
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t0;->f(I)Landroidx/compose/ui/input/pointer/t0;

    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Ljava/lang/Boolean;

    .line 54
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_3

    .line 60
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 62
    const/4 p4, 0x0

    .line 63
    if-nez p1, :cond_2

    .line 65
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->y:Lkotlinx/coroutines/channels/p;

    .line 67
    if-nez p1, :cond_1

    .line 69
    const p1, 0x7fffffff

    .line 72
    const/4 v0, 0x6

    .line 73
    invoke-static {p1, p4, p4, v0, p4}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 76
    move-result-object p1

    .line 77
    iput-object p1, p0, Landroidx/compose/foundation/gestures/e2;->y:Lkotlinx/coroutines/channels/p;

    .line 79
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->md()V

    .line 82
    :cond_2
    invoke-static {p0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 85
    move-result-object p1

    .line 86
    invoke-static {p1}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 89
    move-result-wide v0

    .line 90
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/e2;->I:J

    .line 92
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ad()Lkotlinx/coroutines/channels/p;

    .line 95
    move-result-object p1

    .line 96
    new-instance v0, Landroidx/compose/foundation/gestures/d1$c;

    .line 98
    invoke-direct {v0, p2, p3, p4}, Landroidx/compose/foundation/gestures/d1$c;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 101
    invoke-interface {p1, v0}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    :cond_3
    return-void
.end method

.method private final hd(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->cd()Lt0/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lt0/i;->d(Lt0/h;Landroidx/compose/ui/input/pointer/f0;)V

    .line 8
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroidx/compose/ui/platform/l5;

    .line 18
    invoke-interface {p1}, Landroidx/compose/ui/platform/l5;->m()F

    .line 21
    move-result p1

    .line 22
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->cd()Lt0/h;

    .line 25
    move-result-object v0

    .line 26
    invoke-static {p1, p1}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 29
    move-result-wide v1

    .line 30
    invoke-virtual {v0, v1, v2}, Lt0/h;->c(J)J

    .line 33
    move-result-wide v0

    .line 34
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->cd()Lt0/h;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lt0/h;->e()V

    .line 41
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ad()Lkotlinx/coroutines/channels/p;

    .line 44
    move-result-object p1

    .line 45
    new-instance v2, Landroidx/compose/foundation/gestures/d1$d;

    .line 47
    invoke-static {v0, v1}, Landroidx/compose/foundation/gestures/u2;->l(J)J

    .line 50
    move-result-wide v0

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v4, 0x0

    .line 53
    invoke-direct {v2, v0, v1, v4, v3}, Landroidx/compose/foundation/gestures/d1$d;-><init>(JZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 56
    invoke-interface {p1, v2}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    iput-boolean v4, p0, Landroidx/compose/foundation/gestures/e2;->B:Z

    .line 61
    return-void
.end method

.method private final md()V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->y:Lkotlinx/coroutines/channels/p;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const v0, 0x7fffffff

    .line 12
    const/4 v2, 0x6

    .line 13
    invoke-static {v0, v1, v1, v2, v1}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->y:Lkotlinx/coroutines/channels/p;

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 22
    move-result-object v2

    .line 23
    new-instance v5, Landroidx/compose/foundation/gestures/e2$e;

    .line 25
    invoke-direct {v5, p0, v1}, Landroidx/compose/foundation/gestures/e2$e;-><init>(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)V

    .line 28
    const/4 v6, 0x3

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 35
    return-void
.end method

.method public static synthetic od(Landroidx/compose/foundation/gestures/e2;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p7, :cond_5

    .line 3
    and-int/lit8 p7, p6, 0x1

    .line 5
    if-eqz p7, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->t:Lkotlin/jvm/functions/Function1;

    .line 9
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 11
    if-eqz p7, :cond_1

    .line 13
    iget-boolean p2, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 15
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 17
    if-eqz p7, :cond_2

    .line 19
    iget-object p3, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 21
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 23
    if-eqz p7, :cond_3

    .line 25
    iget-object p4, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 27
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 29
    if-eqz p6, :cond_4

    .line 31
    const/4 p5, 0x0

    .line 32
    :cond_4
    move-object p6, p4

    .line 33
    move p7, p5

    .line 34
    move p4, p2

    .line 35
    move-object p5, p3

    .line 36
    move-object p2, p0

    .line 37
    move-object p3, p1

    .line 38
    invoke-virtual/range {p2 .. p7}, Landroidx/compose/foundation/gestures/e2;->nd(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;Z)V

    .line 41
    return-void

    .line 42
    :cond_5
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 44
    const-string p1, "Super calls with default arguments not supported in this target, function: update"

    .line 46
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p0
.end method

.method public static synthetic rc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/ui/input/pointer/t0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/e2;->sc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/ui/input/pointer/t0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final sc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/ui/input/pointer/t0;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/e2;->t:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final synthetic tc(Landroidx/compose/foundation/gestures/e2;)Lkotlinx/coroutines/channels/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/e2;->y:Lkotlinx/coroutines/channels/p;

    .line 3
    return-object p0
.end method

.method public static final synthetic uc(Landroidx/compose/foundation/gestures/e2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/e2;->Uc(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic vc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/foundation/gestures/d1$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/e2;->Vc(Landroidx/compose/foundation/gestures/d1$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic wc(Landroidx/compose/foundation/gestures/e2;Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/e2;->Wc(Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final zc()Landroidx/compose/foundation/gestures/c1$a;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->C:Landroidx/compose/foundation/gestures/c1$a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/gestures/c1$a;

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x3

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v3, v1, v2, v3}, Landroidx/compose/foundation/gestures/c1$a;-><init>(Landroidx/compose/foundation/gestures/c1$a$a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->C:Landroidx/compose/foundation/gestures/c1$a;

    .line 15
    :cond_0
    return-object v0
.end method


# virtual methods
.method public Ba()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->M:Landroidx/compose/foundation/gestures/a3;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/a3;->r()V

    .line 8
    :cond_0
    return-void
.end method

.method public final Cc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/input/pointer/t0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->t:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method protected final Ec()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 3
    return v0
.end method

.method protected final Fc()Landroidx/compose/foundation/interaction/j;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final Gc()Landroidx/compose/foundation/gestures/u3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-object v0
.end method

.method protected final Hc()V
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->j:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->w:Landroidx/compose/ui/node/j;

    .line 8
    if-nez v0, :cond_1

    .line 10
    invoke-static {p0}, Landroidx/compose/foundation/l3;->b(Landroidx/compose/foundation/i3;)Landroidx/compose/ui/node/j;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 17
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->w:Landroidx/compose/ui/node/j;

    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public final Ic()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 3
    return v0
.end method

.method public final Jc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->B:Z

    .line 3
    return v0
.end method

.method public final Pc(Landroidx/compose/foundation/gestures/d1;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/gestures/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/gestures/d1$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 12
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->md()V

    .line 15
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->ad()Lkotlinx/coroutines/channels/p;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 4
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->xc()V

    .line 7
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v0

    .line 16
    iput-wide v0, p0, Landroidx/compose/foundation/gestures/e2;->Q:J

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->w:Landroidx/compose/ui/node/j;

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->nc(Landroidx/compose/ui/node/j;)V

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->w:Landroidx/compose/ui/node/j;

    .line 28
    return-void
.end method

.method public abstract Qc(J)V
.end method

.method public abstract Rc(Landroidx/compose/foundation/gestures/d1$d;)V
    .param p1    # Landroidx/compose/foundation/gestures/d1$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public Y5(Ls0/f;)Z
    .locals 0
    .param p1    # Ls0/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/gestures/b3;->h(Ls0/f;)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 0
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
    const/4 p3, 0x1

    .line 2
    iput-boolean p3, p0, Landroidx/compose/foundation/gestures/e2;->B:Z

    .line 4
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Hc()V

    .line 7
    iget-boolean p3, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 9
    if-eqz p3, :cond_1

    .line 11
    iget-object p3, p0, Landroidx/compose/foundation/gestures/e2;->G:Landroidx/compose/foundation/gestures/c1;

    .line 13
    if-nez p3, :cond_0

    .line 15
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->zc()Landroidx/compose/foundation/gestures/c1$a;

    .line 18
    move-result-object p3

    .line 19
    iput-object p3, p0, Landroidx/compose/foundation/gestures/e2;->G:Landroidx/compose/foundation/gestures/c1;

    .line 21
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/e2;->Zc(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V

    .line 24
    :cond_1
    return-void
.end method

.method public final id(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/e2;->A:Z

    .line 3
    return-void
.end method

.method public final jd(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/gestures/e2;->B:Z

    .line 3
    return-void
.end method

.method public final kd(Landroidx/compose/foundation/gestures/u3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-void
.end method

.method public abstract ld()Z
.end method

.method public final nd(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;Z)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/input/pointer/t0;",
            "Ljava/lang/Boolean;",
            ">;Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/e2;->t:Lkotlin/jvm/functions/Function1;

    .line 3
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, p2, :cond_1

    .line 8
    iput-boolean p2, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 10
    if-nez p2, :cond_0

    .line 12
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->xc()V

    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Landroidx/compose/foundation/gestures/e2;->M:Landroidx/compose/foundation/gestures/a3;

    .line 18
    :cond_0
    move p5, v0

    .line 19
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 21
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_2

    .line 27
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->xc()V

    .line 30
    iput-object p3, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 32
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 34
    if-eq p1, p4, :cond_3

    .line 36
    iput-object p4, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    move v0, p5

    .line 40
    :goto_0
    if-eqz v0, :cond_5

    .line 42
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/e2;->B:Z

    .line 44
    if-eqz p1, :cond_4

    .line 46
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->dd()V

    .line 49
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/gestures/e2;->M:Landroidx/compose/foundation/gestures/a3;

    .line 51
    if-eqz p1, :cond_5

    .line 53
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/a3;->r()V

    .line 56
    :cond_5
    return-void
.end method

.method public s4()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->B:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->dd()V

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->B:Z

    .line 11
    return-void
.end method

.method public t7(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 8
    .param p1    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->c(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-boolean p1, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 9
    return p1

    .line 10
    :cond_0
    sget-boolean v0, Landroidx/compose/foundation/k2;->l:Z

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 22
    return v1

    .line 23
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 25
    if-nez v0, :cond_3

    .line 27
    new-instance v2, Landroidx/compose/foundation/gestures/o5;

    .line 29
    iget-object v3, p0, Landroidx/compose/foundation/gestures/e2;->s:Landroidx/compose/foundation/gestures/u3;

    .line 31
    const/4 v6, 0x2

    .line 32
    const/4 v7, 0x0

    .line 33
    const-wide/16 v4, 0x0

    .line 35
    invoke-direct/range {v2 .. v7}, Landroidx/compose/foundation/gestures/o5;-><init>(Landroidx/compose/foundation/gestures/u3;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 38
    iput-object v2, p0, Landroidx/compose/foundation/gestures/e2;->L:Landroidx/compose/foundation/gestures/o5;

    .line 40
    :cond_3
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 43
    move-result-object v0

    .line 44
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroidx/compose/ui/platform/l5;

    .line 50
    invoke-interface {v0}, Landroidx/compose/ui/platform/l5;->g()F

    .line 53
    move-result v0

    .line 54
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->k(Landroidx/compose/ui/input/pointer/f0;)J

    .line 57
    move-result-wide v2

    .line 58
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/e2;->bd()Landroidx/compose/foundation/gestures/o5;

    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1, v2, v3, v0, v1}, Landroidx/compose/foundation/gestures/o5;->d(JFZ)J

    .line 65
    move-result-wide v4

    .line 66
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-static {}, Lo0/g;->b()J

    .line 74
    move-result-wide v6

    .line 75
    invoke-static {v4, v5, v6, v7}, Lo0/g;->l(JJ)Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 81
    invoke-virtual {p1, v2, v3}, Landroidx/compose/foundation/gestures/o5;->f(J)Z

    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_4

    .line 87
    const/4 p1, 0x1

    .line 88
    return p1

    .line 89
    :cond_4
    return v1
.end method

.method public v8(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V
    .locals 1
    .param p1    # Ls0/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/e2;->Hc()V

    .line 4
    iget-boolean v0, p0, Landroidx/compose/foundation/gestures/e2;->u:Z

    .line 6
    if-eqz v0, :cond_1

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->M:Landroidx/compose/foundation/gestures/a3;

    .line 10
    if-nez v0, :cond_0

    .line 12
    new-instance v0, Landroidx/compose/foundation/gestures/a3;

    .line 14
    invoke-direct {v0, p0}, Landroidx/compose/foundation/gestures/a3;-><init>(Landroidx/compose/foundation/gestures/e2;)V

    .line 17
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->M:Landroidx/compose/foundation/gestures/a3;

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->M:Landroidx/compose/foundation/gestures/a3;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/gestures/a3;->n(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V

    .line 26
    :cond_1
    return-void
.end method

.method public final xc()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/e2;->v:Landroidx/compose/foundation/interaction/j;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/foundation/interaction/a$a;

    .line 11
    invoke-direct {v2, v0}, Landroidx/compose/foundation/interaction/a$a;-><init>(Landroidx/compose/foundation/interaction/a$b;)V

    .line 14
    invoke-interface {v1, v2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/gestures/e2;->z:Landroidx/compose/foundation/interaction/a$b;

    .line 20
    :cond_1
    return-void
.end method

.method public abstract yc(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/gestures/d1$b;",
            "Lkotlin/Unit;",
            ">;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method
