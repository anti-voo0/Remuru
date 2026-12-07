.class public abstract Landroidx/compose/foundation/d;
.super Landroidx/compose/ui/node/m;
.source "Clickable.kt"

# interfaces
.implements Landroidx/compose/ui/node/f2;
.implements Landroidx/compose/ui/input/key/h;
.implements Landroidx/compose/ui/node/k2;
.implements Landroidx/compose/ui/node/r2;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/s1;
.implements Ls0/g;
.implements Landroidx/compose/foundation/i3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,2354:1\n1#2:2355\n57#3:2356\n61#3:2361\n60#4:2357\n85#4:2360\n70#4:2362\n90#4:2365\n53#4,3:2367\n53#4,3:2420\n23#5:2358\n23#5:2363\n54#6:2359\n59#6:2364\n33#7:2366\n397#8,3:2370\n354#8,6:2373\n364#8,3:2380\n367#8,9:2384\n400#8:2393\n397#8,3:2394\n354#8,6:2397\n364#8,3:2404\n367#8,9:2408\n400#8:2417\n1399#9:2379\n1270#9:2383\n1399#9:2403\n1270#9:2407\n159#10:2418\n30#11:2419\n97#12,4:2423\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n*L\n1811#1:2356\n1812#1:2361\n1811#1:2357\n1811#1:2360\n1812#1:2362\n1812#1:2365\n1813#1:2367,3\n1950#1:2420,3\n1811#1:2358\n1812#1:2363\n1811#1:2359\n1812#1:2364\n1813#1:2366\n1881#1:2370,3\n1881#1:2373,6\n1881#1:2380,3\n1881#1:2384,9\n1881#1:2393\n1899#1:2394,3\n1899#1:2397,6\n1899#1:2404,3\n1899#1:2408,9\n1899#1:2417\n1881#1:2379\n1881#1:2383\n1899#1:2403\n1899#1:2407\n1950#1:2418\n1950#1:2419\n1837#1:2423,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\t\u0008!\u0018\u0000 \u00a7\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\u00082\u00020\t:\u0002\u00a8\u0001BM\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008!\u0010 J\u000f\u0010\"\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\"\u0010 J\u000f\u0010#\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008#\u0010\u001bJ\u0019\u0010&\u001a\u00020\u000e2\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008+\u0010 J\u000f\u0010,\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008,\u0010 J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u0013\u00101\u001a\u00020\u0016*\u000200H\u0016\u00a2\u0006\u0004\u00081\u00102JU\u00103\u001a\u00020\u00162\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015H\u0004\u00a2\u0006\u0004\u00083\u00104J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u000205H\u0004\u00a2\u0006\u0004\u00088\u00109J\u001f\u0010=\u001a\u00020\u00162\u0006\u0010%\u001a\u00020:2\u0006\u0010<\u001a\u00020;H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\r\u0010?\u001a\u00020\u0016\u00a2\u0006\u0004\u0008?\u0010 J\u000f\u0010@\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008@\u0010 J\r\u0010A\u001a\u00020\u0016\u00a2\u0006\u0004\u0008A\u0010 J\u000f\u0010B\u001a\u00020\u0016H\u0004\u00a2\u0006\u0004\u0008B\u0010 J\'\u0010F\u001a\u00020\u00162\u0006\u0010D\u001a\u00020C2\u0006\u0010<\u001a\u00020;2\u0006\u0010E\u001a\u000205H\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u000f\u0010H\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008H\u0010 J\u0015\u0010J\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020I\u00a2\u0006\u0004\u0008J\u0010KJ\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020IH$\u00a2\u0006\u0004\u0008L\u0010KJ\u0017\u0010M\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020IH$\u00a2\u0006\u0004\u0008M\u0010KJ\u000f\u0010N\u001a\u00020\u0016H\u0014\u00a2\u0006\u0004\u0008N\u0010 J\u0015\u0010O\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020I\u00a2\u0006\u0004\u0008O\u0010KJ\u0011\u0010P\u001a\u00020\u0016*\u000200\u00a2\u0006\u0004\u0008P\u00102J\u0011\u0010Q\u001a\u0004\u0018\u00010\u0016H\u0004\u00a2\u0006\u0004\u0008Q\u0010RJ\u0017\u0010S\u001a\u00020\u00162\u0006\u0010%\u001a\u00020(H\u0004\u00a2\u0006\u0004\u0008S\u0010TJ\u0017\u0010U\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$H\u0004\u00a2\u0006\u0004\u0008U\u0010VJ\u001f\u0010Z\u001a\u00020\u00162\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u000eH\u0004\u00a2\u0006\u0004\u0008Z\u0010[J\u001f\u0010\\\u001a\u00020\u00162\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u000eH\u0004\u00a2\u0006\u0004\u0008\\\u0010[J\u0017\u0010]\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020\u000eH\u0004\u00a2\u0006\u0004\u0008]\u0010\u001eJ\u001c\u0010_\u001a\u00020\u0016*\u00020^2\u0006\u0010X\u001a\u00020WH\u0084@\u00a2\u0006\u0004\u0008_\u0010`R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008i\u0010jR$\u0010\u0010\u001a\u00020\u000e2\u0006\u0010k\u001a\u00020\u000e8\u0004@BX\u0084\u000e\u00a2\u0006\u000c\n\u0004\u0008l\u0010f\u001a\u0004\u0008m\u0010\u001bR0\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00152\u000c\u0010k\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00158\u0004@BX\u0084\u000e\u00a2\u0006\u000c\n\u0004\u0008n\u0010o\u001a\u0004\u0008p\u0010qR\u001a\u0010t\u001a\u00020\u000e8\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008r\u0010f\u001a\u0004\u0008s\u0010\u001bR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008v\u0010wR\u0018\u0010z\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008y\u0010dR\u0018\u0010}\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u007f\u0010\u0080\u0001R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0080\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001f\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u008c\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u0092\u0001\u001a\u00020W8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0001\u0010\u0086\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u001a\u0010\u0099\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0098\u0001\u0010bR\u0018\u0010\u009b\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u009a\u0001\u0010fR\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009d\u0001\u0010\u009e\u0001R\u001f\u0010\u00a4\u0001\u001a\u00030\u00a0\u00018\u0016X\u0096\u0004\u00a2\u0006\u000f\n\u0005\u0008f\u0010\u00a1\u0001\u001a\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R\u0013\u0010\u00a6\u0001\u001a\u00020\u000e8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00a5\u0001\u0010\u001b\u00a8\u0006\u00a9\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/d;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/f2;",
        "Landroidx/compose/ui/input/key/h;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/node/r2;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/s1;",
        "Ls0/g;",
        "Landroidx/compose/foundation/i3;",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/e4;",
        "indicationNodeFactory",
        "",
        "useLocalIndication",
        "enabled",
        "",
        "onClickLabel",
        "Landroidx/compose/ui/semantics/n;",
        "role",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "<init>",
        "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "fd",
        "()Z",
        "isFocused",
        "bd",
        "(Z)V",
        "dd",
        "()V",
        "Xc",
        "Wc",
        "Gc",
        "Landroidx/compose/ui/input/pointer/f0;",
        "event",
        "Hc",
        "(Landroidx/compose/ui/input/pointer/f0;)Z",
        "Ls0/f;",
        "Ic",
        "(Ls0/f;)Z",
        "Kc",
        "Lc",
        "Landroidx/compose/ui/input/pointer/c1;",
        "Fc",
        "()Landroidx/compose/ui/input/pointer/c1;",
        "Landroidx/compose/ui/semantics/k0;",
        "Dc",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "gd",
        "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "Lo0/n;",
        "Nc",
        "(J)J",
        "Ls0/c;",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "v8",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V",
        "Pb",
        "X7",
        "Qb",
        "Jc",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "s4",
        "Landroidx/compose/ui/input/key/c;",
        "G9",
        "(Landroid/view/KeyEvent;)Z",
        "Zc",
        "ad",
        "Yc",
        "p3",
        "w0",
        "ed",
        "()Lkotlin/Unit;",
        "Uc",
        "(Ls0/f;)V",
        "Tc",
        "(Landroidx/compose/ui/input/pointer/f0;)V",
        "Lo0/g;",
        "offset",
        "indirectPointer",
        "Vc",
        "(JZ)V",
        "Sc",
        "Qc",
        "Landroidx/compose/foundation/gestures/v3;",
        "Pc",
        "(Landroidx/compose/foundation/gestures/v3;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "s",
        "Landroidx/compose/foundation/interaction/j;",
        "t",
        "Landroidx/compose/foundation/e4;",
        "u",
        "Z",
        "v",
        "Ljava/lang/String;",
        "w",
        "Landroidx/compose/ui/semantics/n;",
        "value",
        "x",
        "Mc",
        "y",
        "Lkotlin/jvm/functions/Function0;",
        "Oc",
        "()Lkotlin/jvm/functions/Function0;",
        "z",
        "Ib",
        "shouldAutoInvalidate",
        "Landroidx/compose/foundation/e3;",
        "A",
        "Landroidx/compose/foundation/e3;",
        "focusableNode",
        "B",
        "localIndicationNodeFactory",
        "C",
        "Landroidx/compose/ui/input/pointer/c1;",
        "pointerInputNode",
        "Landroidx/compose/ui/node/j;",
        "D",
        "Landroidx/compose/ui/node/j;",
        "gestureNode",
        "E",
        "indicationNode",
        "Landroidx/compose/foundation/interaction/l$b;",
        "F",
        "Landroidx/compose/foundation/interaction/l$b;",
        "pressInteraction",
        "Landroidx/compose/foundation/interaction/e$a;",
        "G",
        "Landroidx/compose/foundation/interaction/e$a;",
        "hoverInteraction",
        "Landroidx/collection/h2;",
        "H",
        "Landroidx/collection/h2;",
        "currentKeyPressInteractions",
        "I",
        "J",
        "centerOffset",
        "L",
        "indirectPointerPressInteraction",
        "M",
        "Lo0/g;",
        "indirectPointerEventPressPosition",
        "Q",
        "userProvidedInteractionSource",
        "X",
        "lazilyCreateIndication",
        "Lkotlinx/coroutines/m2;",
        "Y",
        "Lkotlinx/coroutines/m2;",
        "delayJob",
        "",
        "Ljava/lang/Object;",
        "v6",
        "()Ljava/lang/Object;",
        "traverseKey",
        "W5",
        "shouldMergeDescendantSemantics",
        "p0",
        "a",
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
        "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,2354:1\n1#2:2355\n57#3:2356\n61#3:2361\n60#4:2357\n85#4:2360\n70#4:2362\n90#4:2365\n53#4,3:2367\n53#4,3:2420\n23#5:2358\n23#5:2363\n54#6:2359\n59#6:2364\n33#7:2366\n397#8,3:2370\n354#8,6:2373\n364#8,3:2380\n367#8,9:2384\n400#8:2393\n397#8,3:2394\n354#8,6:2397\n364#8,3:2404\n367#8,9:2408\n400#8:2417\n1399#9:2379\n1270#9:2383\n1399#9:2403\n1270#9:2407\n159#10:2418\n30#11:2419\n97#12,4:2423\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n*L\n1811#1:2356\n1812#1:2361\n1811#1:2357\n1811#1:2360\n1812#1:2362\n1812#1:2365\n1813#1:2367,3\n1950#1:2420,3\n1811#1:2358\n1812#1:2363\n1811#1:2359\n1812#1:2364\n1813#1:2366\n1881#1:2370,3\n1881#1:2373,6\n1881#1:2380,3\n1881#1:2384,9\n1881#1:2393\n1899#1:2394,3\n1899#1:2397,6\n1899#1:2404,3\n1899#1:2408,9\n1899#1:2417\n1881#1:2379\n1881#1:2383\n1899#1:2403\n1899#1:2407\n1950#1:2418\n1950#1:2419\n1837#1:2423,4\n*E\n"
    }
.end annotation


# static fields
.field public static final p0:Landroidx/compose/foundation/d$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final p1:I = 0x8


# instance fields
.field private final A:Landroidx/compose/foundation/e3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Landroidx/compose/foundation/e4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private C:Landroidx/compose/ui/input/pointer/c1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private D:Landroidx/compose/ui/node/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private E:Landroidx/compose/ui/node/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private F:Landroidx/compose/foundation/interaction/l$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private G:Landroidx/compose/foundation/interaction/e$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final H:Landroidx/collection/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/h2<",
            "Landroidx/compose/foundation/interaction/l$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private I:J

.field private L:Landroidx/compose/foundation/interaction/l$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private M:Lo0/g;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Q:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private X:Z

.field private Y:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final Z:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Landroidx/compose/foundation/e4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private u:Z

.field private v:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/semantics/n;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Z

.field private y:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/d$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/d;->p0:Landroidx/compose/foundation/d$a;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/e4;",
            "ZZ",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/d;->t:Landroidx/compose/foundation/e4;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/d;->u:Z

    .line 6
    iput-object p5, p0, Landroidx/compose/foundation/d;->v:Ljava/lang/String;

    .line 7
    iput-object p6, p0, Landroidx/compose/foundation/d;->w:Landroidx/compose/ui/semantics/n;

    .line 8
    iput-boolean p4, p0, Landroidx/compose/foundation/d;->x:Z

    .line 9
    iput-object p7, p0, Landroidx/compose/foundation/d;->y:Lkotlin/jvm/functions/Function0;

    .line 10
    new-instance p2, Landroidx/compose/foundation/e3;

    .line 11
    sget-object p3, Landroidx/compose/ui/focus/d1;->b:Landroidx/compose/ui/focus/d1$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/focus/d1;->c()I

    move-result p3

    .line 13
    new-instance p4, Landroidx/compose/foundation/d$d;

    invoke-direct {p4, p0}, Landroidx/compose/foundation/d$d;-><init>(Ljava/lang/Object;)V

    const/4 p5, 0x0

    .line 14
    invoke-direct {p2, p1, p3, p4, p5}, Landroidx/compose/foundation/e3;-><init>(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p2, p0, Landroidx/compose/foundation/d;->A:Landroidx/compose/foundation/e3;

    .line 15
    invoke-static {}, Landroidx/collection/f1;->j()Landroidx/collection/h2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 16
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Lo0/g;->c()J

    move-result-wide p1

    .line 18
    iput-wide p1, p0, Landroidx/compose/foundation/d;->I:J

    .line 19
    iget-object p1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    iput-object p1, p0, Landroidx/compose/foundation/d;->Q:Landroidx/compose/foundation/interaction/j;

    .line 20
    invoke-direct {p0}, Landroidx/compose/foundation/d;->fd()Z

    move-result p1

    iput-boolean p1, p0, Landroidx/compose/foundation/d;->X:Z

    .line 21
    sget-object p1, Landroidx/compose/foundation/d;->p0:Landroidx/compose/foundation/d$a;

    iput-object p1, p0, Landroidx/compose/foundation/d;->Z:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/d;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public static final synthetic Ac(Landroidx/compose/foundation/d;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/d;->bd(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic Bc(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 3
    return-void
.end method

.method public static final synthetic Cc(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 3
    return-void
.end method

.method private static final Ec(Landroidx/compose/foundation/d;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/d;->y:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method private final Gc()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/a2;->L(Landroidx/compose/ui/node/r2;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-static {p0}, Landroidx/compose/foundation/c2;->b(Landroidx/compose/ui/node/j;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method private final Hc(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_1

    .line 5
    invoke-static {p0}, Landroidx/compose/foundation/l3;->c(Landroidx/compose/ui/node/j;)Landroidx/compose/foundation/i3;

    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    move p1, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p1, v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/foundation/a2;->H(Landroidx/compose/ui/node/m;Landroidx/compose/ui/input/pointer/f0;)Z

    .line 18
    move-result p1

    .line 19
    :goto_0
    if-nez p1, :cond_3

    .line 21
    invoke-static {p0}, Landroidx/compose/foundation/c2;->b(Landroidx/compose/ui/node/j;)Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_2

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    return v0

    .line 29
    :cond_3
    :goto_1
    return v1
.end method

.method private final Ic(Ls0/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/a2;->I(Landroidx/compose/ui/node/m;Ls0/f;)Z

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_1

    .line 7
    invoke-static {p0}, Landroidx/compose/foundation/c2;->b(Landroidx/compose/ui/node/j;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method private final Kc()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 3
    if-nez v0, :cond_1

    .line 5
    new-instance v0, Landroidx/compose/foundation/interaction/e$a;

    .line 7
    invoke-direct {v0}, Landroidx/compose/foundation/interaction/e$a;-><init>()V

    .line 10
    iget-object v1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 17
    move-result-object v2

    .line 18
    new-instance v5, Landroidx/compose/foundation/d$b;

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v5, v1, v0, v3}, Landroidx/compose/foundation/d$b;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/e$a;Lkotlin/coroutines/Continuation;)V

    .line 24
    const/4 v6, 0x3

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 30
    :cond_0
    iput-object v0, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 32
    :cond_1
    return-void
.end method

.method private final Lc()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v1, Landroidx/compose/foundation/interaction/e$b;

    .line 7
    invoke-direct {v1, v0}, Landroidx/compose/foundation/interaction/e$b;-><init>(Landroidx/compose/foundation/interaction/e$a;)V

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 18
    move-result-object v3

    .line 19
    new-instance v6, Landroidx/compose/foundation/d$c;

    .line 21
    invoke-direct {v6, v0, v1, v2}, Landroidx/compose/foundation/d$c;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/e$b;Lkotlin/coroutines/Continuation;)V

    .line 24
    const/4 v7, 0x3

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 31
    :cond_0
    iput-object v2, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 33
    :cond_1
    return-void
.end method

.method private static final Rc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final Wc()V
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
    iget-object v0, p0, Landroidx/compose/foundation/d;->D:Landroidx/compose/ui/node/j;

    .line 8
    if-nez v0, :cond_1

    .line 10
    new-instance v0, Landroidx/compose/foundation/j3;

    .line 12
    invoke-direct {v0, p0}, Landroidx/compose/foundation/j3;-><init>(Landroidx/compose/foundation/i3;)V

    .line 15
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/d;->D:Landroidx/compose/ui/node/j;

    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method private final Xc()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->E:Landroidx/compose/ui/node/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->u:Z

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/d;->B:Landroidx/compose/foundation/e4;

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/d;->t:Landroidx/compose/foundation/e4;

    .line 15
    :goto_0
    if-eqz v0, :cond_3

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 19
    if-nez v1, :cond_2

    .line 21
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 27
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/d;->A:Landroidx/compose/foundation/e3;

    .line 29
    iget-object v2, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 31
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/e3;->Dc(Landroidx/compose/foundation/interaction/j;)V

    .line 34
    iget-object v1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 36
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    invoke-interface {v0, v1}, Landroidx/compose/foundation/e4;->a(Landroidx/compose/foundation/interaction/h;)Landroidx/compose/ui/node/j;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 46
    iput-object v0, p0, Landroidx/compose/foundation/d;->E:Landroidx/compose/ui/node/j;

    .line 48
    :cond_3
    :goto_1
    return-void
.end method

.method private final bd(Z)V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-direct {v0}, Landroidx/compose/foundation/d;->Xc()V

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v1, v0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_5

    .line 14
    iget-object v1, v0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 16
    iget-object v3, v1, Landroidx/collection/e1;->c:[Ljava/lang/Object;

    .line 18
    iget-object v1, v1, Landroidx/collection/e1;->a:[J

    .line 20
    array-length v4, v1

    .line 21
    add-int/lit8 v4, v4, -0x2

    .line 23
    if-ltz v4, :cond_4

    .line 25
    const/4 v5, 0x0

    .line 26
    move v6, v5

    .line 27
    :goto_0
    aget-wide v7, v1, v6

    .line 29
    not-long v9, v7

    .line 30
    const/4 v11, 0x7

    .line 31
    shl-long/2addr v9, v11

    .line 32
    and-long/2addr v9, v7

    .line 33
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 38
    and-long/2addr v9, v11

    .line 39
    cmp-long v9, v9, v11

    .line 41
    if-eqz v9, :cond_3

    .line 43
    sub-int v9, v6, v4

    .line 45
    not-int v9, v9

    .line 46
    ushr-int/lit8 v9, v9, 0x1f

    .line 48
    const/16 v10, 0x8

    .line 50
    rsub-int/lit8 v9, v9, 0x8

    .line 52
    move v11, v5

    .line 53
    :goto_1
    if-ge v11, v9, :cond_2

    .line 55
    const-wide/16 v12, 0xff

    .line 57
    and-long/2addr v12, v7

    .line 58
    const-wide/16 v14, 0x80

    .line 60
    cmp-long v12, v12, v14

    .line 62
    if-gez v12, :cond_1

    .line 64
    shl-int/lit8 v12, v6, 0x3

    .line 66
    add-int/2addr v12, v11

    .line 67
    aget-object v12, v3, v12

    .line 69
    check-cast v12, Landroidx/compose/foundation/interaction/l$b;

    .line 71
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 74
    move-result-object v13

    .line 75
    new-instance v14, Landroidx/compose/foundation/d$o;

    .line 77
    invoke-direct {v14, v0, v12, v2}, Landroidx/compose/foundation/d$o;-><init>(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 80
    move-object/from16 v16, v14

    .line 82
    const/4 v14, 0x0

    .line 83
    const/4 v15, 0x0

    .line 84
    const/16 v17, 0x3

    .line 86
    const/16 v18, 0x0

    .line 88
    invoke-static/range {v13 .. v18}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 91
    :cond_1
    shr-long/2addr v7, v10

    .line 92
    add-int/lit8 v11, v11, 0x1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    if-ne v9, v10, :cond_4

    .line 97
    :cond_3
    if-eq v6, v4, :cond_4

    .line 99
    add-int/lit8 v6, v6, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_4
    iget-object v1, v0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 104
    if-eqz v1, :cond_5

    .line 106
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 109
    move-result-object v3

    .line 110
    new-instance v6, Landroidx/compose/foundation/d$p;

    .line 112
    invoke-direct {v6, v0, v1, v2}, Landroidx/compose/foundation/d$p;-><init>(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 115
    const/4 v4, 0x0

    .line 116
    const/4 v5, 0x0

    .line 117
    const/4 v7, 0x3

    .line 118
    const/4 v8, 0x0

    .line 119
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 122
    :cond_5
    iget-object v1, v0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 124
    invoke-virtual {v1}, Landroidx/collection/h2;->P()V

    .line 127
    iput-object v2, v0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 129
    invoke-virtual {v0}, Landroidx/compose/foundation/d;->Yc()V

    .line 132
    return-void
.end method

.method private static final cd(Landroidx/compose/foundation/d;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/a4;->d()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/foundation/w3;

    .line 11
    instance-of v1, v0, Landroidx/compose/foundation/e4;

    .line 13
    if-nez v1, :cond_0

    .line 15
    invoke-static {v0}, Landroidx/compose/foundation/a2;->k(Landroidx/compose/foundation/w3;)Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 22
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/d;->B:Landroidx/compose/foundation/e4;

    .line 24
    check-cast v0, Landroidx/compose/foundation/e4;

    .line 26
    iput-object v0, p0, Landroidx/compose/foundation/d;->B:Landroidx/compose/foundation/e4;

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 36
    invoke-direct {p0}, Landroidx/compose/foundation/d;->dd()V

    .line 39
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    return-object p0
.end method

.method private final dd()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->E:Landroidx/compose/ui/node/j;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-boolean v1, p0, Landroidx/compose/foundation/d;->X:Z

    .line 7
    if-nez v1, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 13
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->nc(Landroidx/compose/ui/node/j;)V

    .line 16
    :cond_2
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Landroidx/compose/foundation/d;->E:Landroidx/compose/ui/node/j;

    .line 19
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Xc()V

    .line 22
    return-void
.end method

.method private final fd()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->Q:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-nez v0, :cond_0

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

.method public static synthetic rc(Landroidx/compose/foundation/d;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/d;->cd(Landroidx/compose/foundation/d;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic sc(Landroidx/compose/foundation/d;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/d;->Ec(Landroidx/compose/foundation/d;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static tc(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic uc(Landroidx/compose/foundation/d;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Gc()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic vc(Landroidx/compose/foundation/d;Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/d;->Hc(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic wc(Landroidx/compose/foundation/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Kc()V

    .line 4
    return-void
.end method

.method public static final synthetic xc(Landroidx/compose/foundation/d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Lc()V

    .line 4
    return-void
.end method

.method public static final synthetic yc(Landroidx/compose/foundation/d;)Landroidx/compose/foundation/interaction/j;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object p0
.end method

.method public static final synthetic zc(Landroidx/compose/foundation/d;)Landroidx/compose/foundation/interaction/l$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 3
    return-object p0
.end method


# virtual methods
.method public Dc(Landroidx/compose/ui/semantics/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public Fc()Landroidx/compose/ui/input/pointer/c1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final G9(Landroid/view/KeyEvent;)Z
    .locals 12
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Xc()V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 7
    move-result-wide v0

    .line 8
    iget-boolean v2, p0, Landroidx/compose/foundation/d;->x:Z

    .line 10
    const/4 v3, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    if-eqz v2, :cond_2

    .line 15
    invoke-static {p1}, Landroidx/compose/foundation/a2;->j(Landroid/view/KeyEvent;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_2

    .line 21
    iget-object v2, p0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 23
    invoke-virtual {v2, v0, v1}, Landroidx/collection/e1;->e(J)Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 29
    new-instance v2, Landroidx/compose/foundation/interaction/l$b;

    .line 31
    iget-wide v6, p0, Landroidx/compose/foundation/d;->I:J

    .line 33
    invoke-direct {v2, v6, v7, v4}, Landroidx/compose/foundation/interaction/l$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 36
    iget-object v6, p0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 38
    invoke-virtual {v6, v0, v1, v2}, Landroidx/collection/h2;->j0(JLjava/lang/Object;)V

    .line 41
    iget-object v0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 43
    if-eqz v0, :cond_0

    .line 45
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 48
    move-result-object v6

    .line 49
    new-instance v9, Landroidx/compose/foundation/d$q;

    .line 51
    invoke-direct {v9, p0, v2, v4}, Landroidx/compose/foundation/d$q;-><init>(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v8, 0x0

    .line 56
    const/4 v10, 0x3

    .line 57
    const/4 v11, 0x0

    .line 58
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 61
    :cond_0
    move v0, v3

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    move v0, v5

    .line 64
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/d;->Zc(Landroid/view/KeyEvent;)Z

    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_5

    .line 70
    if-eqz v0, :cond_6

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    iget-boolean v2, p0, Landroidx/compose/foundation/d;->x:Z

    .line 75
    if-eqz v2, :cond_6

    .line 77
    invoke-static {p1}, Landroidx/compose/foundation/a2;->i(Landroid/view/KeyEvent;)Z

    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_6

    .line 83
    iget-object v2, p0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 85
    invoke-virtual {v2, v0, v1}, Landroidx/collection/h2;->e0(J)Ljava/lang/Object;

    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Landroidx/compose/foundation/interaction/l$b;

    .line 91
    if-eqz v0, :cond_4

    .line 93
    iget-object v1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 95
    if-eqz v1, :cond_3

    .line 97
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 100
    move-result-object v6

    .line 101
    new-instance v9, Landroidx/compose/foundation/d$r;

    .line 103
    invoke-direct {v9, p0, v0, v4}, Landroidx/compose/foundation/d$r;-><init>(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 106
    const/4 v7, 0x0

    .line 107
    const/4 v8, 0x0

    .line 108
    const/4 v10, 0x3

    .line 109
    const/4 v11, 0x0

    .line 110
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 113
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/d;->ad(Landroid/view/KeyEvent;)Z

    .line 116
    :cond_4
    if-eqz v0, :cond_6

    .line 118
    :cond_5
    :goto_1
    return v3

    .line 119
    :cond_6
    return v5
.end method

.method public final Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->z:Z

    .line 3
    return v0
.end method

.method protected final Jc()V
    .locals 15

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_6

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/foundation/interaction/l$a;

    .line 11
    invoke-direct {v2, v1}, Landroidx/compose/foundation/interaction/l$a;-><init>(Landroidx/compose/foundation/interaction/l$b;)V

    .line 14
    invoke-interface {v0, v2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 17
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    new-instance v2, Landroidx/compose/foundation/interaction/l$a;

    .line 23
    invoke-direct {v2, v1}, Landroidx/compose/foundation/interaction/l$a;-><init>(Landroidx/compose/foundation/interaction/l$b;)V

    .line 26
    invoke-interface {v0, v2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 29
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 31
    if-eqz v1, :cond_2

    .line 33
    new-instance v2, Landroidx/compose/foundation/interaction/e$b;

    .line 35
    invoke-direct {v2, v1}, Landroidx/compose/foundation/interaction/e$b;-><init>(Landroidx/compose/foundation/interaction/e$a;)V

    .line 38
    invoke-interface {v0, v2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 41
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 43
    iget-object v2, v1, Landroidx/collection/e1;->c:[Ljava/lang/Object;

    .line 45
    iget-object v1, v1, Landroidx/collection/e1;->a:[J

    .line 47
    array-length v3, v1

    .line 48
    add-int/lit8 v3, v3, -0x2

    .line 50
    if-ltz v3, :cond_6

    .line 52
    const/4 v4, 0x0

    .line 53
    move v5, v4

    .line 54
    :goto_0
    aget-wide v6, v1, v5

    .line 56
    not-long v8, v6

    .line 57
    const/4 v10, 0x7

    .line 58
    shl-long/2addr v8, v10

    .line 59
    and-long/2addr v8, v6

    .line 60
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 65
    and-long/2addr v8, v10

    .line 66
    cmp-long v8, v8, v10

    .line 68
    if-eqz v8, :cond_5

    .line 70
    sub-int v8, v5, v3

    .line 72
    not-int v8, v8

    .line 73
    ushr-int/lit8 v8, v8, 0x1f

    .line 75
    const/16 v9, 0x8

    .line 77
    rsub-int/lit8 v8, v8, 0x8

    .line 79
    move v10, v4

    .line 80
    :goto_1
    if-ge v10, v8, :cond_4

    .line 82
    const-wide/16 v11, 0xff

    .line 84
    and-long/2addr v11, v6

    .line 85
    const-wide/16 v13, 0x80

    .line 87
    cmp-long v11, v11, v13

    .line 89
    if-gez v11, :cond_3

    .line 91
    shl-int/lit8 v11, v5, 0x3

    .line 93
    add-int/2addr v11, v10

    .line 94
    aget-object v11, v2, v11

    .line 96
    check-cast v11, Landroidx/compose/foundation/interaction/l$b;

    .line 98
    new-instance v12, Landroidx/compose/foundation/interaction/l$a;

    .line 100
    invoke-direct {v12, v11}, Landroidx/compose/foundation/interaction/l$a;-><init>(Landroidx/compose/foundation/interaction/l$b;)V

    .line 103
    invoke-interface {v0, v12}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 106
    :cond_3
    shr-long/2addr v6, v9

    .line 107
    add-int/lit8 v10, v10, 0x1

    .line 109
    goto :goto_1

    .line 110
    :cond_4
    if-ne v8, v9, :cond_6

    .line 112
    :cond_5
    if-eq v5, v3, :cond_6

    .line 114
    add-int/lit8 v5, v5, 0x1

    .line 116
    goto :goto_0

    .line 117
    :cond_6
    const/4 v0, 0x0

    .line 118
    iput-object v0, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 120
    iput-object v0, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 122
    iput-object v0, p0, Landroidx/compose/foundation/d;->M:Lo0/g;

    .line 124
    iput-object v0, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 126
    iget-object v0, p0, Landroidx/compose/foundation/d;->H:Landroidx/collection/h2;

    .line 128
    invoke-virtual {v0}, Landroidx/collection/h2;->P()V

    .line 131
    return-void
.end method

.method protected final Mc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->x:Z

    .line 3
    return v0
.end method

.method protected final Nc(J)J
    .locals 8

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/platform/l5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/ui/platform/l5;->l()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2, v0, v1}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 26
    move-result-wide v0

    .line 27
    const/16 v2, 0x20

    .line 29
    shr-long v3, v0, v2

    .line 31
    long-to-int v3, v3

    .line 32
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    move-result v3

    .line 36
    shr-long v4, p1, v2

    .line 38
    long-to-int v4, v4

    .line 39
    int-to-float v4, v4

    .line 40
    sub-float/2addr v3, v4

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 45
    move-result v3

    .line 46
    const/high16 v5, 0x40000000    # 2.0f

    .line 48
    div-float/2addr v3, v5

    .line 49
    const-wide v6, 0xffffffffL

    .line 54
    and-long/2addr v0, v6

    .line 55
    long-to-int v0, v0

    .line 56
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    move-result v0

    .line 60
    and-long/2addr p1, v6

    .line 61
    long-to-int p1, p1

    .line 62
    int-to-float p1, p1

    .line 63
    sub-float/2addr v0, p1

    .line 64
    invoke-static {v4, v0}, Ljava/lang/Math;->max(FF)F

    .line 67
    move-result p1

    .line 68
    div-float/2addr p1, v5

    .line 69
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 72
    move-result p2

    .line 73
    int-to-long v0, p2

    .line 74
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 77
    move-result p1

    .line 78
    int-to-long p1, p1

    .line 79
    shl-long/2addr v0, v2

    .line 80
    and-long/2addr p1, v6

    .line 81
    or-long/2addr p1, v0

    .line 82
    return-wide p1
.end method

.method protected final Oc()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->y:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final Pb()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->X7()V

    .line 4
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->X:Z

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Xc()V

    .line 11
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->x:Z

    .line 13
    if-eqz v0, :cond_1

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/d;->A:Landroidx/compose/foundation/e3;

    .line 17
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 20
    :cond_1
    return-void
.end method

.method protected final Pc(Landroidx/compose/foundation/gestures/v3;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p1    # Landroidx/compose/foundation/gestures/v3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/v3;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v4, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v4, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/d$e;

    .line 7
    const/4 v6, 0x0

    .line 8
    move-object v5, p0

    .line 9
    move-object v1, p1

    .line 10
    move-wide v2, p2

    .line 11
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/d$e;-><init>(Landroidx/compose/foundation/gestures/v3;JLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V

    .line 14
    invoke-static {v0, p4}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p1, p2, :cond_0

    .line 22
    return-object p1

    .line 23
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p1
.end method

.method public final Qb()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Jc()V

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/d;->Q:Landroidx/compose/foundation/interaction/j;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object v1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/d;->E:Landroidx/compose/ui/node/j;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->nc(Landroidx/compose/ui/node/j;)V

    .line 18
    :cond_1
    iput-object v1, p0, Landroidx/compose/foundation/d;->E:Landroidx/compose/ui/node/j;

    .line 20
    iget-object v0, p0, Landroidx/compose/foundation/d;->D:Landroidx/compose/ui/node/j;

    .line 22
    if-eqz v0, :cond_2

    .line 24
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->nc(Landroidx/compose/ui/node/j;)V

    .line 27
    :cond_2
    iput-object v1, p0, Landroidx/compose/foundation/d;->D:Landroidx/compose/ui/node/j;

    .line 29
    return-void
.end method

.method protected final Qc(Z)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_5

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/d;->Y:Lkotlinx/coroutines/m2;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-interface {v1}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 13
    move-result v1

    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v1, v3, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/d;->Y:Lkotlinx/coroutines/m2;

    .line 19
    if-eqz v0, :cond_3

    .line 21
    invoke-static {v0, v2, v3, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 24
    goto :goto_2

    .line 25
    :cond_0
    if-eqz p1, :cond_1

    .line 27
    iget-object v1, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 32
    :goto_0
    if-eqz v1, :cond_3

    .line 34
    new-instance v3, Landroidx/compose/foundation/interaction/l$a;

    .line 36
    invoke-direct {v3, v1}, Landroidx/compose/foundation/interaction/l$a;-><init>(Landroidx/compose/foundation/interaction/l$b;)V

    .line 39
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 46
    move-result-object v1

    .line 47
    sget-object v4, Lkotlinx/coroutines/m2;->Z1:Lkotlinx/coroutines/m2$b;

    .line 49
    invoke-interface {v1, v4}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lkotlinx/coroutines/m2;

    .line 55
    if-eqz v1, :cond_2

    .line 57
    new-instance v4, Landroidx/compose/foundation/b;

    .line 59
    invoke-direct {v4, v0, v3}, Landroidx/compose/foundation/b;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$a;)V

    .line 62
    invoke-interface {v1, v4}, Lkotlinx/coroutines/m2;->A(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;

    .line 65
    move-result-object v1

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object v1, v2

    .line 68
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 71
    move-result-object v4

    .line 72
    new-instance v7, Landroidx/compose/foundation/d$f;

    .line 74
    invoke-direct {v7, v0, v3, v1, v2}, Landroidx/compose/foundation/d$f;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$a;Lkotlinx/coroutines/m1;Lkotlin/coroutines/Continuation;)V

    .line 77
    const/4 v8, 0x3

    .line 78
    const/4 v9, 0x0

    .line 79
    const/4 v5, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 84
    :cond_3
    :goto_2
    if-eqz p1, :cond_4

    .line 86
    iput-object v2, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 88
    return-void

    .line 89
    :cond_4
    iput-object v2, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 91
    :cond_5
    return-void
.end method

.method protected final Sc(JZ)V
    .locals 13

    .prologue
    .line 1
    iget-object v4, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v4, :cond_4

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/d;->Y:Lkotlinx/coroutines/m2;

    .line 7
    const/4 v6, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-interface {v1}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-ne v0, v2, :cond_0

    .line 17
    invoke-static {v1, v6, v2, v6}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 23
    move-result-object v7

    .line 24
    new-instance v0, Landroidx/compose/foundation/d$g;

    .line 26
    const/4 v5, 0x0

    .line 27
    move-wide v2, p1

    .line 28
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/d$g;-><init>(Lkotlinx/coroutines/m2;JLandroidx/compose/foundation/interaction/j;Lkotlin/coroutines/Continuation;)V

    .line 31
    const/4 v11, 0x3

    .line 32
    const/4 v12, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    move-object v10, v0

    .line 36
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    if-eqz p3, :cond_1

    .line 42
    iget-object p1, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 47
    :goto_0
    if-eqz p1, :cond_2

    .line 49
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 52
    move-result-object v7

    .line 53
    new-instance v10, Landroidx/compose/foundation/d$h;

    .line 55
    invoke-direct {v10, p1, v4, v6}, Landroidx/compose/foundation/d$h;-><init>(Landroidx/compose/foundation/interaction/l$b;Landroidx/compose/foundation/interaction/j;Lkotlin/coroutines/Continuation;)V

    .line 58
    const/4 v11, 0x3

    .line 59
    const/4 v12, 0x0

    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v9, 0x0

    .line 62
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 65
    :cond_2
    :goto_1
    if-eqz p3, :cond_3

    .line 67
    iput-object v6, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 69
    return-void

    .line 70
    :cond_3
    iput-object v6, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 72
    :cond_4
    return-void
.end method

.method protected final Tc(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 11
    .param p1    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v1, Landroidx/compose/foundation/interaction/l$b;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 10
    move-result-wide v2

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v1, v2, v3, v4}, Landroidx/compose/foundation/interaction/l$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-direct {p0, p1}, Landroidx/compose/foundation/d;->Hc(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 24
    move-result-object v5

    .line 25
    new-instance v8, Landroidx/compose/foundation/d$k;

    .line 27
    invoke-direct {v8, v0, v1, p0, v4}, Landroidx/compose/foundation/d$k;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;Landroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V

    .line 30
    const/4 v9, 0x3

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Landroidx/compose/foundation/d;->Y:Lkotlinx/coroutines/m2;

    .line 40
    return-void

    .line 41
    :cond_0
    iput-object v1, p0, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 43
    move-object p1, v0

    .line 44
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 47
    move-result-object v0

    .line 48
    new-instance v3, Landroidx/compose/foundation/d$l;

    .line 50
    invoke-direct {v3, p1, v1, v4}, Landroidx/compose/foundation/d$l;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 53
    const/4 v4, 0x3

    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v1, 0x0

    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 60
    :cond_1
    return-void
.end method

.method protected final Uc(Ls0/f;)V
    .locals 11
    .param p1    # Ls0/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v1, Landroidx/compose/foundation/interaction/l$b;

    .line 7
    invoke-virtual {p1}, Ls0/f;->c()J

    .line 10
    move-result-wide v2

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v1, v2, v3, v4}, Landroidx/compose/foundation/interaction/l$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-direct {p0, p1}, Landroidx/compose/foundation/d;->Ic(Ls0/f;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 24
    move-result-object v5

    .line 25
    new-instance v8, Landroidx/compose/foundation/d$i;

    .line 27
    invoke-direct {v8, v0, v1, p0, v4}, Landroidx/compose/foundation/d$i;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;Landroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V

    .line 30
    const/4 v9, 0x3

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Landroidx/compose/foundation/d;->Y:Lkotlinx/coroutines/m2;

    .line 40
    return-void

    .line 41
    :cond_0
    iput-object v1, p0, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 43
    move-object p1, v0

    .line 44
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 47
    move-result-object v0

    .line 48
    new-instance v3, Landroidx/compose/foundation/d$j;

    .line 50
    invoke-direct {v3, p1, v1, v4}, Landroidx/compose/foundation/d$j;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 53
    const/4 v4, 0x3

    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v1, 0x0

    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 60
    :cond_1
    return-void
.end method

.method protected final Vc(JZ)V
    .locals 9

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v1, :cond_3

    .line 5
    new-instance v2, Landroidx/compose/foundation/interaction/l$b;

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {v2, p1, p2, v0}, Landroidx/compose/foundation/interaction/l$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    sget-boolean p1, Landroidx/compose/foundation/k2;->j:Z

    .line 13
    if-eqz p1, :cond_0

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/foundation/d;->Hc(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Gc()Z

    .line 23
    move-result p1

    .line 24
    :goto_0
    if-eqz p1, :cond_1

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Landroidx/compose/foundation/d$m;

    .line 32
    const/4 v5, 0x0

    .line 33
    move-object v4, p0

    .line 34
    move v3, p3

    .line 35
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/d$m;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;ZLandroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V

    .line 38
    move-object p2, v4

    .line 39
    const/4 v7, 0x3

    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    move-object v3, p1

    .line 43
    move-object v6, v0

    .line 44
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p2, Landroidx/compose/foundation/d;->Y:Lkotlinx/coroutines/m2;

    .line 50
    return-void

    .line 51
    :cond_1
    move-object p2, p0

    .line 52
    move v3, p3

    .line 53
    if-eqz v3, :cond_2

    .line 55
    iput-object v2, p2, Landroidx/compose/foundation/d;->L:Landroidx/compose/foundation/interaction/l$b;

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    iput-object v2, p2, Landroidx/compose/foundation/d;->F:Landroidx/compose/foundation/interaction/l$b;

    .line 60
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 63
    move-result-object v3

    .line 64
    new-instance v6, Landroidx/compose/foundation/d$n;

    .line 66
    invoke-direct {v6, v1, v2, v0}, Landroidx/compose/foundation/d$n;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 69
    const/4 v7, 0x3

    .line 70
    const/4 v8, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 76
    return-void

    .line 77
    :cond_3
    move-object p2, p0

    .line 78
    return-void
.end method

.method public final W5()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public X7()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->u:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/a;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/a;-><init>(Landroidx/compose/foundation/d;)V

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 13
    :cond_0
    return-void
.end method

.method protected Yc()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected abstract Zc(Landroid/view/KeyEvent;)Z
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method protected abstract ad(Landroid/view/KeyEvent;)Z
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method protected final ed()Lkotlin/Unit;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->C:Landroidx/compose/ui/input/pointer/c1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/c1;->L8()V

    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return-object v0
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 9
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
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/w;->b(J)J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long v3, v0, v2

    .line 9
    long-to-int v3, v3

    .line 10
    int-to-float v3, v3

    .line 11
    const-wide v4, 0xffffffffL

    .line 16
    and-long/2addr v0, v4

    .line 17
    long-to-int v0, v0

    .line 18
    int-to-float v0, v0

    .line 19
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 22
    move-result v1

    .line 23
    int-to-long v6, v1

    .line 24
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 27
    move-result v0

    .line 28
    int-to-long v0, v0

    .line 29
    shl-long v2, v6, v2

    .line 31
    and-long/2addr v0, v4

    .line 32
    or-long/2addr v0, v2

    .line 33
    iput-wide v0, p0, Landroidx/compose/foundation/d;->I:J

    .line 35
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Xc()V

    .line 38
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->x:Z

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Wc()V

    .line 45
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 47
    if-ne p2, v0, :cond_1

    .line 49
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 52
    move-result v0

    .line 53
    sget-object v1, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 55
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->a()I

    .line 61
    move-result v1

    .line 62
    const/4 v2, 0x0

    .line 63
    if-ne v0, v1, :cond_0

    .line 65
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 68
    move-result-object v3

    .line 69
    new-instance v6, Landroidx/compose/foundation/d$s;

    .line 71
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/d$s;-><init>(Landroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V

    .line 74
    const/4 v4, 0x0

    .line 75
    const/4 v5, 0x0

    .line 76
    const/4 v7, 0x3

    .line 77
    const/4 v8, 0x0

    .line 78
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->b()I

    .line 85
    move-result v1

    .line 86
    if-ne v0, v1, :cond_1

    .line 88
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 91
    move-result-object v3

    .line 92
    new-instance v6, Landroidx/compose/foundation/d$t;

    .line 94
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/d$t;-><init>(Landroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V

    .line 97
    const/4 v4, 0x0

    .line 98
    const/4 v5, 0x0

    .line 99
    const/4 v7, 0x3

    .line 100
    const/4 v8, 0x0

    .line 101
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 104
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/d;->C:Landroidx/compose/ui/input/pointer/c1;

    .line 106
    if-nez v0, :cond_2

    .line 108
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Fc()Landroidx/compose/ui/input/pointer/c1;

    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_2

    .line 114
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 117
    iput-object v0, p0, Landroidx/compose/foundation/d;->C:Landroidx/compose/ui/input/pointer/c1;

    .line 119
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/d;->C:Landroidx/compose/ui/input/pointer/c1;

    .line 121
    if-eqz v0, :cond_3

    .line 123
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/node/f2;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 126
    :cond_3
    return-void
.end method

.method protected final gd(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/semantics/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/e4;",
            "ZZ",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/semantics/n;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->Q:Landroidx/compose/foundation/interaction/j;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Jc()V

    .line 13
    iput-object p1, p0, Landroidx/compose/foundation/d;->Q:Landroidx/compose/foundation/interaction/j;

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 17
    move p1, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/d;->t:Landroidx/compose/foundation/e4;

    .line 22
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 28
    iput-object p2, p0, Landroidx/compose/foundation/d;->t:Landroidx/compose/foundation/e4;

    .line 30
    move p1, v1

    .line 31
    :cond_1
    iget-boolean p2, p0, Landroidx/compose/foundation/d;->u:Z

    .line 33
    if-eq p2, p3, :cond_3

    .line 35
    iput-boolean p3, p0, Landroidx/compose/foundation/d;->u:Z

    .line 37
    if-eqz p3, :cond_2

    .line 39
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->X7()V

    .line 42
    :cond_2
    move p1, v1

    .line 43
    :cond_3
    iget-boolean p2, p0, Landroidx/compose/foundation/d;->x:Z

    .line 45
    if-eq p2, p4, :cond_5

    .line 47
    if-eqz p4, :cond_4

    .line 49
    iget-object p2, p0, Landroidx/compose/foundation/d;->A:Landroidx/compose/foundation/e3;

    .line 51
    invoke-virtual {p0, p2}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 54
    goto :goto_1

    .line 55
    :cond_4
    iget-object p2, p0, Landroidx/compose/foundation/d;->A:Landroidx/compose/foundation/e3;

    .line 57
    invoke-virtual {p0, p2}, Landroidx/compose/ui/node/m;->nc(Landroidx/compose/ui/node/j;)V

    .line 60
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Jc()V

    .line 63
    :goto_1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->i1()V

    .line 70
    iput-boolean p4, p0, Landroidx/compose/foundation/d;->x:Z

    .line 72
    :cond_5
    iget-object p2, p0, Landroidx/compose/foundation/d;->v:Ljava/lang/String;

    .line 74
    invoke-static {p2, p5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    move-result p2

    .line 78
    if-nez p2, :cond_6

    .line 80
    iput-object p5, p0, Landroidx/compose/foundation/d;->v:Ljava/lang/String;

    .line 82
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->i1()V

    .line 89
    :cond_6
    iget-object p2, p0, Landroidx/compose/foundation/d;->w:Landroidx/compose/ui/semantics/n;

    .line 91
    invoke-static {p2, p6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    move-result p2

    .line 95
    if-nez p2, :cond_7

    .line 97
    iput-object p6, p0, Landroidx/compose/foundation/d;->w:Landroidx/compose/ui/semantics/n;

    .line 99
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->i1()V

    .line 106
    :cond_7
    iput-object p7, p0, Landroidx/compose/foundation/d;->y:Lkotlin/jvm/functions/Function0;

    .line 108
    iget-boolean p2, p0, Landroidx/compose/foundation/d;->X:Z

    .line 110
    invoke-direct {p0}, Landroidx/compose/foundation/d;->fd()Z

    .line 113
    move-result p3

    .line 114
    if-eq p2, p3, :cond_8

    .line 116
    invoke-direct {p0}, Landroidx/compose/foundation/d;->fd()Z

    .line 119
    move-result p2

    .line 120
    iput-boolean p2, p0, Landroidx/compose/foundation/d;->X:Z

    .line 122
    if-nez p2, :cond_8

    .line 124
    iget-object p2, p0, Landroidx/compose/foundation/d;->E:Landroidx/compose/ui/node/j;

    .line 126
    if-nez p2, :cond_8

    .line 128
    goto :goto_2

    .line 129
    :cond_8
    move v1, p1

    .line 130
    :goto_2
    if-eqz v1, :cond_9

    .line 132
    invoke-direct {p0}, Landroidx/compose/foundation/d;->dd()V

    .line 135
    :cond_9
    iget-object p1, p0, Landroidx/compose/foundation/d;->A:Landroidx/compose/foundation/e3;

    .line 137
    iget-object p2, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 139
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/e3;->Dc(Landroidx/compose/foundation/interaction/j;)V

    .line 142
    return-void
.end method

.method public final p3(Landroid/view/KeyEvent;)Z
    .locals 0
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public s4()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->s:Landroidx/compose/foundation/interaction/j;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/foundation/interaction/e$b;

    .line 11
    invoke-direct {v2, v1}, Landroidx/compose/foundation/interaction/e$b;-><init>(Landroidx/compose/foundation/interaction/e$a;)V

    .line 14
    invoke-interface {v0, v2}, Landroidx/compose/foundation/interaction/j;->a(Landroidx/compose/foundation/interaction/g;)Z

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/d;->G:Landroidx/compose/foundation/interaction/e$a;

    .line 20
    iget-object v0, p0, Landroidx/compose/foundation/d;->C:Landroidx/compose/ui/input/pointer/c1;

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-interface {v0}, Landroidx/compose/ui/node/f2;->s4()V

    .line 27
    :cond_1
    return-void
.end method

.method public v6()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->Z:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public v8(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V
    .locals 0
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
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Xc()V

    .line 4
    iget-boolean p1, p0, Landroidx/compose/foundation/d;->x:Z

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/d;->Wc()V

    .line 11
    :cond_0
    return-void
.end method

.method public final w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/d;->w:Landroidx/compose/ui/semantics/n;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/n;->p()I

    .line 11
    move-result v0

    .line 12
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/d;->v:Ljava/lang/String;

    .line 17
    new-instance v1, Landroidx/compose/foundation/c;

    .line 19
    invoke-direct {v1, p0}, Landroidx/compose/foundation/c;-><init>(Landroidx/compose/foundation/d;)V

    .line 22
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/semantics/h0;->V0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 25
    iget-boolean v0, p0, Landroidx/compose/foundation/d;->x:Z

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Landroidx/compose/foundation/d;->A:Landroidx/compose/foundation/e3;

    .line 31
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/e3;->w0(Landroidx/compose/ui/semantics/k0;)V

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {p1}, Landroidx/compose/ui/semantics/h0;->n(Landroidx/compose/ui/semantics/k0;)V

    .line 38
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/d;->Dc(Landroidx/compose/ui/semantics/k0;)V

    .line 41
    return-void
.end method
