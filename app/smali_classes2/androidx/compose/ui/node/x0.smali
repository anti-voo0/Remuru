.class public final Landroidx/compose/ui/node/x0;
.super Landroidx/compose/ui/layout/t2;
.source "LookaheadPassDelegate.kt"

# interfaces
.implements Landroidx/compose/ui/layout/e1;
.implements Landroidx/compose/ui/node/b;
.implements Landroidx/compose/ui/node/h1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/x0$a;,
        Landroidx/compose/ui/node/x0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,874:1\n212#1:908\n212#1:918\n212#1:992\n1085#2,2:875\n391#3:877\n392#3,6:884\n398#3,2:893\n216#4:878\n213#4:895\n213#4:909\n213#4:919\n213#4:928\n213#4:937\n213#4:993\n213#4:1002\n213#4:1011\n436#5,5:879\n441#5,3:890\n424#5,8:896\n424#5,8:910\n424#5,8:920\n424#5,8:929\n424#5,8:938\n424#5,8:994\n424#5,8:1003\n424#5,8:1012\n87#6:904\n138#6,2:905\n88#6:907\n120#6:950\n138#6,2:951\n121#6:953\n105#6:981\n138#6,2:982\n106#6:984\n57#7,4:946\n103#7,4:956\n57#7,4:962\n103#7,4:977\n57#7,4:988\n57#7,4:1020\n1591#8,2:954\n1593#8,3:972\n1591#8,2:975\n1593#8,3:985\n30#9:960\n30#9:966\n80#10:961\n80#10:967\n85#10:969\n90#10:971\n54#11:968\n59#11:970\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n*L\n281#1:908\n320#1:918\n760#1:992\n161#1:875,2\n201#1:877\n201#1:884,6\n201#1:893,2\n201#1:878\n212#1:895\n281#1:909\n320#1:919\n347#1:928\n371#1:937\n760#1:993\n793#1:1002\n828#1:1011\n201#1:879,5\n201#1:890,3\n212#1:896,8\n281#1:910,8\n320#1:920,8\n347#1:929,8\n371#1:938,8\n760#1:994,8\n793#1:1003,8\n828#1:1012,8\n259#1:904\n259#1:905,2\n259#1:907\n450#1:950\n450#1:951,2\n450#1:953\n589#1:981\n589#1:982,2\n589#1:984\n411#1:946,4\n467#1:956,4\n488#1:962,4\n565#1:977,4\n741#1:988,4\n847#1:1020,4\n466#1:954,2\n466#1:972,3\n560#1:975,2\n560#1:985,3\n485#1:960\n493#1:966\n485#1:961\n493#1:967\n495#1:969\n496#1:971\n495#1:968\n496#1:970\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00be\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008/\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010 \n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u00de\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J$\u0010\u000c\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0082\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013JD\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\u0002\u0008\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008 \u0010\u000fJ\u000f\u0010!\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008!\u0010\u000fJ\u000f\u0010\"\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\"\u0010\u000fJ\u000f\u0010#\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008#\u0010\u000fJ\u000f\u0010$\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008$\u0010\u000fJ\u000f\u0010%\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008%\u0010\u000fJ\u000f\u0010&\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008&\u0010\u000fJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\'H\u0000\u00a2\u0006\u0004\u0008)\u0010*J\u001b\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+H\u0016\u00a2\u0006\u0004\u0008.\u0010/J#\u00100\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016\u00a2\u0006\u0004\u00080\u0010\rJ\u000f\u00101\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00081\u0010\u000fJ\u000f\u00102\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00082\u0010\u000fJ\r\u00103\u001a\u00020\n\u00a2\u0006\u0004\u00083\u0010\u000fJ\u0017\u00106\u001a\u00020\u00012\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0017\u00108\u001a\u00020\n2\u0006\u00105\u001a\u000204H\u0000\u00a2\u0006\u0004\u00088\u00109J\u0015\u0010:\u001a\u00020\'2\u0006\u00105\u001a\u000204\u00a2\u0006\u0004\u0008:\u0010;J:\u0010<\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\u0002\u0008\u0019H\u0014\u00a2\u0006\u0004\u0008<\u0010=J\'\u0010>\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0014\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008A\u0010*J\u0018\u0010C\u001a\u00020-2\u0006\u0010B\u001a\u00020,H\u0096\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010F\u001a\u00020-2\u0006\u0010E\u001a\u00020-H\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u0017\u0010H\u001a\u00020-2\u0006\u0010E\u001a\u00020-H\u0016\u00a2\u0006\u0004\u0008H\u0010GJ\u0017\u0010J\u001a\u00020-2\u0006\u0010I\u001a\u00020-H\u0016\u00a2\u0006\u0004\u0008J\u0010GJ\u0017\u0010K\u001a\u00020-2\u0006\u0010I\u001a\u00020-H\u0016\u00a2\u0006\u0004\u0008K\u0010GJ\u0015\u0010M\u001a\u00020\n2\u0006\u0010L\u001a\u00020\'\u00a2\u0006\u0004\u0008M\u0010*J\r\u0010N\u001a\u00020\n\u00a2\u0006\u0004\u0008N\u0010\u000fJ\r\u0010O\u001a\u00020\'\u00a2\u0006\u0004\u0008O\u0010PJ\u000f\u0010Q\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008Q\u0010\u000fJ\r\u0010R\u001a\u00020\n\u00a2\u0006\u0004\u0008R\u0010\u000fJ\r\u0010S\u001a\u00020\n\u00a2\u0006\u0004\u0008S\u0010\u000fJ\r\u0010T\u001a\u00020\n\u00a2\u0006\u0004\u0008T\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0016\u0010Y\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0016\u0010\\\u001a\u00020-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R*\u0010c\u001a\u00020-2\u0006\u0010]\u001a\u00020-8\u0016@PX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010[\u001a\u0004\u0008_\u0010`\"\u0004\u0008a\u0010bR\"\u0010k\u001a\u00020d8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR\u0016\u0010m\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008l\u0010XR\"\u0010q\u001a\u00020\'8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008n\u0010X\u001a\u0004\u0008o\u0010P\"\u0004\u0008p\u0010*R\u0016\u0010s\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010XR\u0018\u0010v\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008t\u0010uR\u0016\u0010y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010xR\u0016\u0010|\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008z\u0010{R)\u0010\u007f\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\u0002\u0008\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008}\u0010~R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0084\u0001\u0010\u0085\u0001R \u0010\u008c\u0001\u001a\u00030\u0087\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0088\u0001\u0010\u0089\u0001\u001a\u0006\u0008\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u008d\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008e\u0001\u0010\u008f\u0001R&\u0010\u0093\u0001\u001a\u00020\'8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0015\n\u0005\u0008\u008a\u0001\u0010X\u001a\u0005\u0008\u0091\u0001\u0010P\"\u0005\u0008\u0092\u0001\u0010*R\'\u0010\u0096\u0001\u001a\u00020\'2\u0006\u0010]\u001a\u00020\'8\u0006@BX\u0086\u000e\u00a2\u0006\u000e\n\u0005\u0008\u0094\u0001\u0010X\u001a\u0005\u0008\u0095\u0001\u0010PR\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0097\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009c\u0001\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u009b\u0001\u0010XR.\u0010\u00a1\u0001\u001a\u0005\u0018\u00010\u009d\u00012\t\u0010]\u001a\u0005\u0018\u00010\u009d\u00018\u0016@RX\u0096\u000e\u00a2\u0006\u000f\n\u0006\u0008\u009e\u0001\u0010\u009f\u0001\u001a\u0005\u0008Z\u0010\u00a0\u0001R\u0018\u0010\u00a3\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00a2\u0001\u0010xR&\u0010\u00a7\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0097\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00a4\u0001\u0010\u0099\u0001\u001a\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001R&\u0010\u00ab\u0001\u001a\u00020\'8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00a8\u0001\u0010X\u001a\u0005\u0008\u00a9\u0001\u0010P\"\u0005\u0008\u00aa\u0001\u0010*R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0097\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ac\u0001\u0010\u0099\u0001R\u0017\u0010\u00ae\u0001\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008{\u0010XR\'\u0010\u00b1\u0001\u001a\u00020\'2\u0006\u0010]\u001a\u00020\'8B@BX\u0082\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00af\u0001\u0010P\"\u0005\u0008\u00b0\u0001\u0010*R\'\u0010\u00b4\u0001\u001a\u00020\'2\u0006\u0010]\u001a\u00020\'8B@BX\u0082\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00b2\u0001\u0010P\"\u0005\u0008\u00b3\u0001\u0010*R\'\u0010\u00b7\u0001\u001a\u00020\'2\u0006\u0010]\u001a\u00020\'8B@BX\u0082\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00b5\u0001\u0010P\"\u0005\u0008\u00b6\u0001\u0010*R\u0017\u0010\u00ba\u0001\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R\u0018\u0010\u00be\u0001\u001a\u00030\u00bb\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001R+\u0010\u00c4\u0001\u001a\u00030\u00bf\u00012\u0007\u0010]\u001a\u00030\u00bf\u00018B@BX\u0082\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001\"\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001R\u0016\u0010\u00c6\u0001\u001a\u00020\'8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00c5\u0001\u0010PR\u0018\u0010\u00ca\u0001\u001a\u00030\u00c7\u00018@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c8\u0001\u0010\u00c9\u0001R\u0016\u0010\u00cd\u0001\u001a\u0004\u0018\u0001048F\u00a2\u0006\u0008\u001a\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001R\u0016\u0010\u00cf\u0001\u001a\u00020\'8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ce\u0001\u0010PR\u0018\u0010\u00d1\u0001\u001a\u00030\u00bb\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d0\u0001\u0010\u00bd\u0001R\u0013\u0010\u00d3\u0001\u001a\u00020\'8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00d2\u0001\u0010PR\u001e\u0010\u00d7\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u00d4\u00018@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R\u0019\u0010\u00da\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d8\u0001\u0010\u00d9\u0001R\u0015\u0010\u00db\u0001\u001a\u00020-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010`R\u0016\u0010\u00dd\u0001\u001a\u00020-8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00dc\u0001\u0010`\u00a8\u0006\u00df\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/node/x0;",
        "Landroidx/compose/ui/layout/t2;",
        "Landroidx/compose/ui/layout/e1;",
        "Landroidx/compose/ui/node/b;",
        "Landroidx/compose/ui/node/h1;",
        "Landroidx/compose/ui/node/q0;",
        "layoutNodeLayoutDelegate",
        "<init>",
        "(Landroidx/compose/ui/node/q0;)V",
        "Lkotlin/Function1;",
        "",
        "block",
        "k2",
        "(Lkotlin/jvm/functions/Function1;)V",
        "g2",
        "()V",
        "Landroidx/compose/ui/node/l0;",
        "node",
        "c5",
        "(Landroidx/compose/ui/node/l0;)V",
        "Landroidx/compose/ui/unit/r;",
        "position",
        "",
        "zIndex",
        "Landroidx/compose/ui/graphics/j3;",
        "Lkotlin/ExtensionFunctionType;",
        "layerBlock",
        "Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "s4",
        "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V",
        "n4",
        "j2",
        "Z3",
        "l4",
        "L3",
        "W3",
        "b4",
        "H0",
        "",
        "inLookahead",
        "X3",
        "(Z)V",
        "",
        "Landroidx/compose/ui/layout/a;",
        "",
        "O",
        "()Ljava/util/Map;",
        "b1",
        "requestLayout",
        "q0",
        "a4",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Z0",
        "(J)Landroidx/compose/ui/layout/t2;",
        "r4",
        "(J)V",
        "v4",
        "(J)Z",
        "C1",
        "(JFLkotlin/jvm/functions/Function1;)V",
        "B1",
        "(JFLandroidx/compose/ui/graphics/layer/c;)V",
        "newMFR",
        "Y",
        "alignmentLine",
        "L",
        "(Landroidx/compose/ui/layout/a;)I",
        "height",
        "U0",
        "(I)I",
        "Y0",
        "width",
        "K0",
        "r0",
        "forceRequest",
        "w3",
        "C3",
        "g5",
        "()Z",
        "q4",
        "y4",
        "p4",
        "e4",
        "g",
        "Landroidx/compose/ui/node/q0;",
        "h",
        "Z",
        "relayoutWithoutParentInProgress",
        "i",
        "I",
        "previousPlaceOrder",
        "value",
        "j",
        "e0",
        "()I",
        "N4",
        "(I)V",
        "placeOrder",
        "Landroidx/compose/ui/node/l0$g;",
        "k",
        "Landroidx/compose/ui/node/l0$g;",
        "m3",
        "()Landroidx/compose/ui/node/l0$g;",
        "L4",
        "(Landroidx/compose/ui/node/l0$g;)V",
        "measuredByParent",
        "l",
        "duringAlignmentLinesQuery",
        "m",
        "v3",
        "Z4",
        "placedOnce",
        "n",
        "measuredOnce",
        "o",
        "Landroidx/compose/ui/unit/c;",
        "lookaheadConstraints",
        "p",
        "J",
        "lastPosition",
        "q",
        "F",
        "lastZIndex",
        "r",
        "Lkotlin/jvm/functions/Function1;",
        "lastLayerBlock",
        "s",
        "Landroidx/compose/ui/graphics/layer/c;",
        "lastExplicitLayer",
        "Landroidx/compose/ui/node/x0$a;",
        "t",
        "Landroidx/compose/ui/node/x0$a;",
        "_placedState",
        "Landroidx/compose/ui/node/a;",
        "u",
        "Landroidx/compose/ui/node/a;",
        "w",
        "()Landroidx/compose/ui/node/a;",
        "alignmentLines",
        "Landroidx/compose/runtime/collection/d;",
        "v",
        "Landroidx/compose/runtime/collection/d;",
        "_childDelegates",
        "q2",
        "C4",
        "childDelegatesDirty",
        "x",
        "A2",
        "layingOutChildren",
        "Lkotlin/Function0;",
        "y",
        "Lkotlin/jvm/functions/Function0;",
        "layoutChildrenBlock",
        "z",
        "parentDataDirty",
        "",
        "A",
        "Ljava/lang/Object;",
        "()Ljava/lang/Object;",
        "parentData",
        "B",
        "performMeasureConstraints",
        "C",
        "u3",
        "()Lkotlin/jvm/functions/Function0;",
        "performMeasureBlock",
        "D",
        "M0",
        "b5",
        "isPlacedUnderMotionFrameOfReference",
        "E",
        "layoutModifierBlock",
        "onNodePlacedCalled",
        "k3",
        "J4",
        "measurePending",
        "F2",
        "E4",
        "layoutPending",
        "L2",
        "F4",
        "layoutPendingForAlignment",
        "C5",
        "()Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "Landroidx/compose/ui/node/m1;",
        "p3",
        "()Landroidx/compose/ui/node/m1;",
        "outerCoordinator",
        "Landroidx/compose/ui/node/l0$e;",
        "b3",
        "()Landroidx/compose/ui/node/l0$e;",
        "G4",
        "(Landroidx/compose/ui/node/l0$e;)V",
        "layoutState",
        "y2",
        "detachedFromParentLookaheadPlacement",
        "Landroidx/compose/ui/node/b1;",
        "g3",
        "()Landroidx/compose/ui/node/b1;",
        "measurePassDelegate",
        "z2",
        "()Landroidx/compose/ui/unit/c;",
        "lastConstraints",
        "H3",
        "isPlaced",
        "P0",
        "innerCoordinator",
        "n3",
        "needsToBePlacedInApproach",
        "",
        "l2",
        "()Ljava/util/List;",
        "childDelegates",
        "y0",
        "()Landroidx/compose/ui/node/b;",
        "parentAlignmentLinesOwner",
        "measuredWidth",
        "t0",
        "measuredHeight",
        "a",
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
        "SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,874:1\n212#1:908\n212#1:918\n212#1:992\n1085#2,2:875\n391#3:877\n392#3,6:884\n398#3,2:893\n216#4:878\n213#4:895\n213#4:909\n213#4:919\n213#4:928\n213#4:937\n213#4:993\n213#4:1002\n213#4:1011\n436#5,5:879\n441#5,3:890\n424#5,8:896\n424#5,8:910\n424#5,8:920\n424#5,8:929\n424#5,8:938\n424#5,8:994\n424#5,8:1003\n424#5,8:1012\n87#6:904\n138#6,2:905\n88#6:907\n120#6:950\n138#6,2:951\n121#6:953\n105#6:981\n138#6,2:982\n106#6:984\n57#7,4:946\n103#7,4:956\n57#7,4:962\n103#7,4:977\n57#7,4:988\n57#7,4:1020\n1591#8,2:954\n1593#8,3:972\n1591#8,2:975\n1593#8,3:985\n30#9:960\n30#9:966\n80#10:961\n80#10:967\n85#10:969\n90#10:971\n54#11:968\n59#11:970\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n*L\n281#1:908\n320#1:918\n760#1:992\n161#1:875,2\n201#1:877\n201#1:884,6\n201#1:893,2\n201#1:878\n212#1:895\n281#1:909\n320#1:919\n347#1:928\n371#1:937\n760#1:993\n793#1:1002\n828#1:1011\n201#1:879,5\n201#1:890,3\n212#1:896,8\n281#1:910,8\n320#1:920,8\n347#1:929,8\n371#1:938,8\n760#1:994,8\n793#1:1003,8\n828#1:1012,8\n259#1:904\n259#1:905,2\n259#1:907\n450#1:950\n450#1:951,2\n450#1:953\n589#1:981\n589#1:982,2\n589#1:984\n411#1:946,4\n467#1:956,4\n488#1:962,4\n565#1:977,4\n741#1:988,4\n847#1:1020,4\n466#1:954,2\n466#1:972,3\n560#1:975,2\n560#1:985,3\n485#1:960\n493#1:966\n485#1:961\n493#1:967\n495#1:969\n496#1:971\n495#1:968\n496#1:970\n*E\n"
    }
.end annotation


# static fields
.field public static final G:I = 0x8


# instance fields
.field private A:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private B:J

.field private final C:Lkotlin/jvm/functions/Function0;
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

.field private D:Z

.field private final E:Lkotlin/jvm/functions/Function0;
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

.field private F:Z

.field private final g:Landroidx/compose/ui/node/q0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Z

.field private i:I

.field private j:I

.field private k:Landroidx/compose/ui/node/l0$g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:Z

.field private m:Z

.field private n:Z

.field private o:Landroidx/compose/ui/unit/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private p:J

.field private q:F

.field private r:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/node/x0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/ui/node/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/node/x0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Z

.field private x:Z

.field private final y:Lkotlin/jvm/functions/Function0;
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

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/q0;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/node/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/t2;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 6
    const v0, 0x7fffffff

    .line 9
    iput v0, p0, Landroidx/compose/ui/node/x0;->i:I

    .line 11
    iput v0, p0, Landroidx/compose/ui/node/x0;->j:I

    .line 13
    sget-object v0, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 15
    iput-object v0, p0, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 17
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Landroidx/compose/ui/node/x0;->p:J

    .line 28
    sget-object v0, Landroidx/compose/ui/node/x0$a;->IsNotPlaced:Landroidx/compose/ui/node/x0$a;

    .line 30
    iput-object v0, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 32
    new-instance v0, Landroidx/compose/ui/node/t0;

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v0, p0, v1}, Landroidx/compose/ui/node/a;-><init>(Landroidx/compose/ui/node/b;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 38
    iput-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 40
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 42
    const/16 v1, 0x10

    .line 44
    new-array v1, v1, [Landroidx/compose/ui/node/x0;

    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 50
    iput-object v0, p0, Landroidx/compose/ui/node/x0;->v:Landroidx/compose/runtime/collection/d;

    .line 52
    const/4 v0, 0x1

    .line 53
    iput-boolean v0, p0, Landroidx/compose/ui/node/x0;->w:Z

    .line 55
    new-instance v1, Landroidx/compose/ui/node/x0$c;

    .line 57
    invoke-direct {v1, p0}, Landroidx/compose/ui/node/x0$c;-><init>(Landroidx/compose/ui/node/x0;)V

    .line 60
    iput-object v1, p0, Landroidx/compose/ui/node/x0;->y:Lkotlin/jvm/functions/Function0;

    .line 62
    iput-boolean v0, p0, Landroidx/compose/ui/node/x0;->z:Z

    .line 64
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->v()Landroidx/compose/ui/node/b1;

    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->i()Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->A:Ljava/lang/Object;

    .line 74
    const/16 v4, 0xf

    .line 76
    const/4 v5, 0x0

    .line 77
    const/4 v0, 0x0

    .line 78
    const/4 v1, 0x0

    .line 79
    const/4 v2, 0x0

    .line 80
    const/4 v3, 0x0

    .line 81
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 84
    move-result-wide v0

    .line 85
    iput-wide v0, p0, Landroidx/compose/ui/node/x0;->B:J

    .line 87
    new-instance p1, Landroidx/compose/ui/node/x0$e;

    .line 89
    invoke-direct {p1, p0}, Landroidx/compose/ui/node/x0$e;-><init>(Landroidx/compose/ui/node/x0;)V

    .line 92
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->C:Lkotlin/jvm/functions/Function0;

    .line 94
    new-instance p1, Landroidx/compose/ui/node/x0$d;

    .line 96
    invoke-direct {p1, p0}, Landroidx/compose/ui/node/x0$d;-><init>(Landroidx/compose/ui/node/x0;)V

    .line 99
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->E:Lkotlin/jvm/functions/Function0;

    .line 101
    return-void
.end method

.method private final C5()Landroidx/compose/ui/node/l0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final E4(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->U(Z)V

    .line 6
    return-void
.end method

.method private final F2()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->r()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final F4(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->V(Z)V

    .line 6
    return-void
.end method

.method private final G4(Landroidx/compose/ui/node/l0$e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->R(Landroidx/compose/ui/node/l0$e;)V

    .line 6
    return-void
.end method

.method private final J4(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/q0;->W(Z)V

    .line 6
    return-void
.end method

.method public static final synthetic L1(Landroidx/compose/ui/node/x0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->g2()V

    .line 4
    return-void
.end method

.method private final L2()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->s()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public static final synthetic N1(Landroidx/compose/ui/node/x0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->j2()V

    .line 4
    return-void
.end method

.method public static final synthetic P1(Landroidx/compose/ui/node/x0;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/x0;->p:J

    .line 3
    return-wide v0
.end method

.method public static final R1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/l0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final synthetic S1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/q0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    return-object p0
.end method

.method public static final V1(Landroidx/compose/ui/node/x0;)Landroidx/compose/ui/node/m1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final Z3()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->h()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    sget-object v1, Landroidx/compose/ui/node/x0$a;->IsPlacedInApproach:Landroidx/compose/ui/node/x0$a;

    .line 13
    iput-object v1, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Landroidx/compose/ui/node/x0$a;->IsPlacedInLookahead:Landroidx/compose/ui/node/x0$a;

    .line 18
    iput-object v1, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 20
    :goto_0
    sget-object v1, Landroidx/compose/ui/node/x0$a;->IsPlacedInLookahead:Landroidx/compose/ui/node/x0$a;

    .line 22
    if-eq v0, v1, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->t()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 34
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 37
    move-result-object v1

    .line 38
    const/4 v5, 0x6

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v2, 0x1

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 46
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 48
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 55
    move-result-object v0

    .line 56
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 61
    move-result v0

    .line 62
    const/4 v2, 0x0

    .line 63
    :goto_1
    if-ge v2, v0, :cond_4

    .line 65
    aget-object v3, v1, v2

    .line 67
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 69
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->s0()Landroidx/compose/ui/node/x0;

    .line 72
    move-result-object v4

    .line 73
    if-eqz v4, :cond_3

    .line 75
    iget v5, v4, Landroidx/compose/ui/node/x0;->j:I

    .line 77
    const v6, 0x7fffffff

    .line 80
    if-eq v5, v6, :cond_2

    .line 82
    invoke-direct {v4}, Landroidx/compose/ui/node/x0;->Z3()V

    .line 85
    invoke-virtual {v3, v3}, Landroidx/compose/ui/node/l0;->a2(Landroidx/compose/ui/node/l0;)V

    .line 88
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 93
    const-string v1, "Error: Child node\'s lookahead pass delegate cannot be null when in a lookahead scope."

    .line 95
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    throw v0

    .line 99
    :cond_4
    return-void
.end method

.method private final b3()Landroidx/compose/ui/node/l0$e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->n()Landroidx/compose/ui/node/l0$e;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static final synthetic c2(Landroidx/compose/ui/node/x0;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/x0;->B:J

    .line 3
    return-wide v0
.end method

.method private final c5(Landroidx/compose/ui/node/l0;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_6

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 9
    sget-object v2, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 11
    const/4 v3, 0x1

    .line 12
    if-eq v1, v2, :cond_1

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->S()Z

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    move p1, v3

    .line 24
    :goto_1
    if-nez p1, :cond_2

    .line 26
    const-string p1, "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"

    .line 28
    invoke-static {p1}, Lu0/a;->i(Ljava/lang/String;)V

    .line 31
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 34
    move-result-object p1

    .line 35
    sget-object v1, Landroidx/compose/ui/node/x0$b;->a:[I

    .line 37
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 40
    move-result p1

    .line 41
    aget p1, v1, p1

    .line 43
    if-eq p1, v3, :cond_5

    .line 45
    const/4 v1, 0x2

    .line 46
    if-eq p1, v1, :cond_5

    .line 48
    const/4 v1, 0x3

    .line 49
    if-eq p1, v1, :cond_4

    .line 51
    const/4 v1, 0x4

    .line 52
    if-ne p1, v1, :cond_3

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    const-string v2, "Measurable could be only measured from the parent\'s measure or layout block. Parents state is "

    .line 61
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 78
    throw p1

    .line 79
    :cond_4
    :goto_2
    sget-object p1, Landroidx/compose/ui/node/l0$g;->InLayoutBlock:Landroidx/compose/ui/node/l0$g;

    .line 81
    goto :goto_3

    .line 82
    :cond_5
    sget-object p1, Landroidx/compose/ui/node/l0$g;->InMeasureBlock:Landroidx/compose/ui/node/l0$g;

    .line 84
    :goto_3
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 86
    return-void

    .line 87
    :cond_6
    sget-object p1, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 89
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 91
    return-void
.end method

.method private final g2()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    if-ge v2, v0, :cond_1

    .line 20
    aget-object v3, v1, v2

    .line 22
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 24
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    iget v4, v3, Landroidx/compose/ui/node/x0;->i:I

    .line 37
    iget v5, v3, Landroidx/compose/ui/node/x0;->j:I

    .line 39
    if-eq v4, v5, :cond_0

    .line 41
    const v4, 0x7fffffff

    .line 44
    if-ne v5, v4, :cond_0

    .line 46
    const/4 v4, 0x1

    .line 47
    invoke-virtual {v3, v4}, Landroidx/compose/ui/node/x0;->X3(Z)V

    .line 50
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    return-void
.end method

.method private final j2()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/q0;->X(I)V

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 16
    move-result-object v0

    .line 17
    iget-object v2, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 22
    move-result v0

    .line 23
    :goto_0
    if-ge v1, v0, :cond_1

    .line 25
    aget-object v3, v2, v1

    .line 27
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 29
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 40
    iget v4, v3, Landroidx/compose/ui/node/x0;->j:I

    .line 42
    iput v4, v3, Landroidx/compose/ui/node/x0;->i:I

    .line 44
    const v4, 0x7fffffff

    .line 47
    iput v4, v3, Landroidx/compose/ui/node/x0;->j:I

    .line 49
    iget-object v4, v3, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 51
    sget-object v5, Landroidx/compose/ui/node/l0$g;->InLayoutBlock:Landroidx/compose/ui/node/l0$g;

    .line 53
    if-ne v4, v5, :cond_0

    .line 55
    sget-object v4, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 57
    iput-object v4, v3, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 59
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return-void
.end method

.method private final k2(Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/node/x0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    if-ge v2, v0, :cond_0

    .line 20
    aget-object v3, v1, v2

    .line 22
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 24
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method private final k3()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->t()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final l4()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    if-ge v2, v0, :cond_1

    .line 20
    aget-object v3, v1, v2

    .line 22
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 24
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 30
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->B0()Landroidx/compose/ui/node/l0$g;

    .line 33
    move-result-object v4

    .line 34
    sget-object v5, Landroidx/compose/ui/node/l0$g;->InMeasureBlock:Landroidx/compose/ui/node/l0$g;

    .line 36
    if-ne v4, v5, :cond_0

    .line 38
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 45
    move-result-object v4

    .line 46
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 49
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->k()Landroidx/compose/ui/unit/c;

    .line 56
    move-result-object v3

    .line 57
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    invoke-virtual {v3}, Landroidx/compose/ui/unit/c;->x()J

    .line 63
    move-result-wide v5

    .line 64
    invoke-virtual {v4, v5, v6}, Landroidx/compose/ui/node/x0;->v4(J)Z

    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_0

    .line 70
    iget-object v3, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 72
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 75
    move-result-object v4

    .line 76
    const/4 v8, 0x7

    .line 77
    const/4 v9, 0x0

    .line 78
    const/4 v5, 0x0

    .line 79
    const/4 v6, 0x0

    .line 80
    const/4 v7, 0x0

    .line 81
    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 84
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    return-void
.end method

.method private final n4()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v1

    .line 7
    const/4 v5, 0x7

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 27
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 29
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->m0()Landroidx/compose/ui/node/l0$g;

    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 39
    if-ne v1, v2, :cond_2

    .line 41
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 43
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 50
    move-result-object v2

    .line 51
    sget-object v3, Landroidx/compose/ui/node/x0$b;->a:[I

    .line 53
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 56
    move-result v2

    .line 57
    aget v2, v3, v2

    .line 59
    const/4 v3, 0x2

    .line 60
    if-eq v2, v3, :cond_1

    .line 62
    const/4 v3, 0x3

    .line 63
    if-eq v2, v3, :cond_0

    .line 65
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->m0()Landroidx/compose/ui/node/l0$g;

    .line 68
    move-result-object v0

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    sget-object v0, Landroidx/compose/ui/node/l0$g;->InLayoutBlock:Landroidx/compose/ui/node/l0$g;

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    sget-object v0, Landroidx/compose/ui/node/l0$g;->InMeasureBlock:Landroidx/compose/ui/node/l0$g;

    .line 75
    :goto_0
    invoke-virtual {v1, v0}, Landroidx/compose/ui/node/l0;->l2(Landroidx/compose/ui/node/l0$g;)V

    .line 78
    :cond_2
    return-void
.end method

.method private final p3()Landroidx/compose/ui/node/m1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final s4(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/layer/c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :try_start_0
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 10
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_0

    .line 20
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 23
    move-result-object v2

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto/16 :goto_2

    .line 28
    :cond_0
    move-object v2, v1

    .line 29
    :goto_0
    sget-object v3, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 31
    const/4 v4, 0x0

    .line 32
    if-ne v2, v3, :cond_1

    .line 34
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 36
    invoke-virtual {v2, v4}, Landroidx/compose/ui/node/q0;->Q(Z)V

    .line 39
    :cond_1
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 41
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 51
    const-string v2, "place is called on a deactivated node"

    .line 53
    invoke-static {v2}, Lu0/a;->g(Ljava/lang/String;)V

    .line 56
    :cond_2
    invoke-direct {p0, v3}, Landroidx/compose/ui/node/x0;->G4(Landroidx/compose/ui/node/l0$e;)V

    .line 59
    const/4 v2, 0x1

    .line 60
    iput-boolean v2, p0, Landroidx/compose/ui/node/x0;->m:Z

    .line 62
    iput-boolean v4, p0, Landroidx/compose/ui/node/x0;->F:Z

    .line 64
    iget-wide v5, p0, Landroidx/compose/ui/node/x0;->p:J

    .line 66
    invoke-static {p1, p2, v5, v6}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_5

    .line 72
    iget-object v3, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 74
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->p()Z

    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_3

    .line 80
    iget-object v3, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 82
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->q()Z

    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_4

    .line 88
    :cond_3
    invoke-direct {p0, v2}, Landroidx/compose/ui/node/x0;->E4(Z)V

    .line 91
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->a4()V

    .line 94
    :cond_5
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 96
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 99
    move-result-object v2

    .line 100
    invoke-static {v2}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 103
    move-result-object v2

    .line 104
    iput-wide p1, p0, Landroidx/compose/ui/node/x0;->p:J

    .line 106
    iget-object v3, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 108
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->r()Z

    .line 111
    move-result v3

    .line 112
    if-nez v3, :cond_6

    .line 114
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->H3()Z

    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_6

    .line 120
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 122
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 129
    move-result-object v2

    .line 130
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 133
    invoke-virtual {v2, p1, p2}, Landroidx/compose/ui/node/v0;->v4(J)V

    .line 136
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->q4()V

    .line 139
    goto :goto_1

    .line 140
    :cond_6
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 142
    invoke-virtual {p1, v4}, Landroidx/compose/ui/node/q0;->S(Z)V

    .line 145
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 147
    invoke-virtual {p1, v4}, Landroidx/compose/ui/node/a;->w(Z)V

    .line 150
    invoke-interface {v2}, Landroidx/compose/ui/node/z1;->B()Landroidx/compose/ui/node/b2;

    .line 153
    move-result-object p1

    .line 154
    iget-object p2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 156
    invoke-virtual {p2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 159
    move-result-object p2

    .line 160
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->E:Lkotlin/jvm/functions/Function0;

    .line 162
    invoke-static {p1}, Landroidx/compose/ui/node/b2;->d(Landroidx/compose/ui/node/b2;)Lkotlin/jvm/functions/Function1;

    .line 165
    move-result-object v3

    .line 166
    invoke-static {p1}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1, p2, v3, v2}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 173
    :goto_1
    iput p3, p0, Landroidx/compose/ui/node/x0;->q:F

    .line 175
    iput-object p4, p0, Landroidx/compose/ui/node/x0;->r:Lkotlin/jvm/functions/Function1;

    .line 177
    iput-object p5, p0, Landroidx/compose/ui/node/x0;->s:Landroidx/compose/ui/graphics/layer/c;

    .line 179
    sget-object p1, Landroidx/compose/ui/node/l0$e;->Idle:Landroidx/compose/ui/node/l0$e;

    .line 181
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/x0;->G4(Landroidx/compose/ui/node/l0$e;)V

    .line 184
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 186
    return-void

    .line 187
    :goto_2
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/l0;->d2(Ljava/lang/Throwable;)Ljava/lang/Void;

    .line 190
    throw v1
.end method

.method private final y2()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method


# virtual methods
.method public final A2()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/x0;->x:Z

    .line 3
    return v0
.end method

.method protected B1(JFLandroidx/compose/ui/graphics/layer/c;)V
    .locals 6
    .param p4    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move-object v5, p4

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/node/x0;->s4(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 9
    return-void
.end method

.method protected C1(JFLkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/node/x0;->s4(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 9
    return-void
.end method

.method public final C3()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/x0;->z:Z

    .line 4
    return-void
.end method

.method public final C4(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/x0;->w:Z

    .line 3
    return-void
.end method

.method public H0()V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/x0;->x:Z

    .line 4
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 6
    invoke-virtual {v1}, Landroidx/compose/ui/node/a;->s()V

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->r()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->l4()V

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->P0()Landroidx/compose/ui/node/m1;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 31
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 33
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->s()Z

    .line 36
    move-result v2

    .line 37
    const/4 v3, 0x0

    .line 38
    if-nez v2, :cond_1

    .line 40
    iget-boolean v2, p0, Landroidx/compose/ui/node/x0;->l:Z

    .line 42
    if-nez v2, :cond_3

    .line 44
    invoke-virtual {v1}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_3

    .line 50
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 52
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->r()Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_3

    .line 58
    :cond_1
    invoke-direct {p0, v3}, Landroidx/compose/ui/node/x0;->E4(Z)V

    .line 61
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 63
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->n()Landroidx/compose/ui/node/l0$e;

    .line 66
    move-result-object v2

    .line 67
    sget-object v4, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 69
    invoke-direct {p0, v4}, Landroidx/compose/ui/node/x0;->G4(Landroidx/compose/ui/node/l0$e;)V

    .line 72
    iget-object v4, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 74
    invoke-virtual {v4, v3}, Landroidx/compose/ui/node/q0;->T(Z)V

    .line 77
    iget-object v4, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 79
    invoke-virtual {v4}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 82
    move-result-object v4

    .line 83
    invoke-static {v4}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 86
    move-result-object v4

    .line 87
    invoke-interface {v4}, Landroidx/compose/ui/node/z1;->B()Landroidx/compose/ui/node/b2;

    .line 90
    move-result-object v4

    .line 91
    iget-object v5, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 93
    invoke-virtual {v5}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 96
    move-result-object v5

    .line 97
    iget-object v6, p0, Landroidx/compose/ui/node/x0;->y:Lkotlin/jvm/functions/Function0;

    .line 99
    invoke-static {v4}, Landroidx/compose/ui/node/b2;->e(Landroidx/compose/ui/node/b2;)Lkotlin/jvm/functions/Function1;

    .line 102
    move-result-object v7

    .line 103
    invoke-static {v4}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 106
    move-result-object v4

    .line 107
    invoke-virtual {v4, v5, v7, v6}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 110
    invoke-direct {p0, v2}, Landroidx/compose/ui/node/x0;->G4(Landroidx/compose/ui/node/l0$e;)V

    .line 113
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 115
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->q()Z

    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_2

    .line 121
    invoke-virtual {v1}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_2

    .line 127
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->requestLayout()V

    .line 130
    :cond_2
    invoke-direct {p0, v3}, Landroidx/compose/ui/node/x0;->F4(Z)V

    .line 133
    :cond_3
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 135
    invoke-virtual {v1}, Landroidx/compose/ui/node/a;->o()Z

    .line 138
    move-result v1

    .line 139
    if-eqz v1, :cond_4

    .line 141
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 143
    invoke-virtual {v1, v0}, Landroidx/compose/ui/node/a;->v(Z)V

    .line 146
    :cond_4
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 148
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->g()Z

    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_5

    .line 154
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 156
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->l()Z

    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_5

    .line 162
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 164
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->r()V

    .line 167
    :cond_5
    iput-boolean v3, p0, Landroidx/compose/ui/node/x0;->x:Z

    .line 169
    return-void
.end method

.method public final H3()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 3
    sget-object v1, Landroidx/compose/ui/node/x0$a;->IsNotPlaced:Landroidx/compose/ui/node/x0$a;

    .line 5
    if-eq v0, v1, :cond_0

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

.method public K0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->n4()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->K0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public L(Landroidx/compose/ui/layout/a;)I
    .locals 4
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    sget-object v2, Landroidx/compose/ui/node/l0$e;->LookaheadMeasuring:Landroidx/compose/ui/node/l0$e;

    .line 22
    const/4 v3, 0x1

    .line 23
    if-ne v0, v2, :cond_1

    .line 25
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 27
    invoke-virtual {v0, v3}, Landroidx/compose/ui/node/a;->z(Z)V

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_2

    .line 43
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 46
    move-result-object v1

    .line 47
    :cond_2
    sget-object v0, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 49
    if-ne v1, v0, :cond_3

    .line 51
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 53
    invoke-virtual {v0, v3}, Landroidx/compose/ui/node/a;->y(Z)V

    .line 56
    :cond_3
    :goto_1
    iput-boolean v3, p0, Landroidx/compose/ui/node/x0;->l:Z

    .line 58
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 60
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 71
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/u0;->L(Landroidx/compose/ui/layout/a;)I

    .line 74
    move-result p1

    .line 75
    const/4 v0, 0x0

    .line 76
    iput-boolean v0, p0, Landroidx/compose/ui/node/x0;->l:Z

    .line 78
    return p1
.end method

.method public final L3()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/x0;->E4(Z)V

    .line 5
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/x0;->F4(Z)V

    .line 8
    return-void
.end method

.method public final L4(Landroidx/compose/ui/node/l0$g;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/l0$g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 3
    return-void
.end method

.method public M0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/x0;->D:Z

    .line 3
    return v0
.end method

.method public N4(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/node/x0;->j:I

    .line 3
    return-void
.end method

.method public O()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/x0;->l:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_1

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->n()Landroidx/compose/ui/node/l0$e;

    .line 11
    move-result-object v0

    .line 12
    sget-object v2, Landroidx/compose/ui/node/l0$e;->LookaheadMeasuring:Landroidx/compose/ui/node/l0$e;

    .line 14
    if-ne v0, v2, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 18
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/a;->x(Z)V

    .line 21
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->g()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->E()V

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 37
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/a;->w(Z)V

    .line 40
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->P0()Landroidx/compose/ui/node/m1;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_2

    .line 50
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 53
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->H0()V

    .line 56
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->P0()Landroidx/compose/ui/node/m1;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_3

    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 70
    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 72
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->h()Ljava/util/Map;

    .line 75
    move-result-object v0

    .line 76
    return-object v0
.end method

.method public P0()Landroidx/compose/ui/node/m1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i0()Landroidx/compose/ui/node/m1;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public U0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->n4()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->U0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final W3()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/x0;->J4(Z)V

    .line 5
    return-void
.end method

.method public final X3(Z)V
    .locals 4

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->n3()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 9
    :cond_0
    if-nez p1, :cond_1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->n3()Z

    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    sget-object p1, Landroidx/compose/ui/node/x0$a;->IsNotPlaced:Landroidx/compose/ui/node/x0$a;

    .line 20
    iput-object p1, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 22
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 24
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 34
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 37
    move-result p1

    .line 38
    const/4 v1, 0x0

    .line 39
    :goto_0
    if-ge v1, p1, :cond_2

    .line 41
    aget-object v2, v0, v1

    .line 43
    check-cast v2, Landroidx/compose/ui/node/l0;

    .line 45
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 56
    const/4 v3, 0x1

    .line 57
    invoke-virtual {v2, v3}, Landroidx/compose/ui/node/x0;->X3(Z)V

    .line 60
    add-int/lit8 v1, v1, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    :goto_1
    return-void
.end method

.method public Y(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->M0()Z

    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 33
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_1

    .line 45
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/u0;->H3(Z)V

    .line 48
    :cond_1
    iput-boolean p1, p0, Landroidx/compose/ui/node/x0;->D:Z

    .line 50
    return-void
.end method

.method public Y0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->n4()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->Y0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public Z()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public Z0(J)Landroidx/compose/ui/layout/t2;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    sget-object v2, Landroidx/compose/ui/node/l0$e;->LookaheadMeasuring:Landroidx/compose/ui/node/l0$e;

    .line 22
    if-eq v0, v2, :cond_2

    .line 24
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 39
    move-result-object v1

    .line 40
    :cond_1
    sget-object v0, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 42
    if-ne v1, v0, :cond_3

    .line 44
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/q0;->P(Z)V

    .line 50
    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 52
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 55
    move-result-object v0

    .line 56
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/x0;->c5(Landroidx/compose/ui/node/l0;)V

    .line 59
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 61
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->m0()Landroidx/compose/ui/node/l0$g;

    .line 68
    move-result-object v0

    .line 69
    sget-object v1, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 71
    if-ne v0, v1, :cond_4

    .line 73
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 75
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->D()V

    .line 82
    :cond_4
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/x0;->v4(J)Z

    .line 85
    return-object p0
.end method

.method public final Z4(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/x0;->m:Z

    .line 3
    return-void
.end method

.method public final a4()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->d()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_3

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 18
    move-result-object v0

    .line 19
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 24
    move-result v0

    .line 25
    const/4 v2, 0x0

    .line 26
    move v3, v2

    .line 27
    :goto_0
    if-ge v3, v0, :cond_3

    .line 29
    aget-object v4, v1, v3

    .line 31
    check-cast v4, Landroidx/compose/ui/node/l0;

    .line 33
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v5}, Landroidx/compose/ui/node/q0;->q()Z

    .line 40
    move-result v6

    .line 41
    if-nez v6, :cond_0

    .line 43
    invoke-virtual {v5}, Landroidx/compose/ui/node/q0;->p()Z

    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_1

    .line 49
    :cond_0
    invoke-virtual {v5}, Landroidx/compose/ui/node/q0;->r()Z

    .line 52
    move-result v6

    .line 53
    if-nez v6, :cond_1

    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x1

    .line 57
    invoke-static {v4, v2, v7, v6}, Landroidx/compose/ui/node/l0;->T1(Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V

    .line 60
    :cond_1
    invoke-virtual {v5}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 63
    move-result-object v4

    .line 64
    if-eqz v4, :cond_2

    .line 66
    invoke-virtual {v4}, Landroidx/compose/ui/node/x0;->a4()V

    .line 69
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    return-void
.end method

.method public b1(Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/node/b;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    if-ge v2, v0, :cond_0

    .line 20
    aget-object v3, v1, v2

    .line 22
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 24
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->o()Landroidx/compose/ui/node/b;

    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public final b4()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 3
    sget-object v1, Landroidx/compose/ui/node/x0$a;->IsNotPlaced:Landroidx/compose/ui/node/x0$a;

    .line 5
    if-ne v0, v1, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroidx/compose/ui/node/r0;->a(Landroidx/compose/ui/node/l0;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/q0;->Q(Z)V

    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public b5(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/x0;->D:Z

    .line 3
    return-void
.end method

.method public e0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/x0;->j:I

    .line 3
    return v0
.end method

.method public final e4()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/x0$a;->IsPlacedInLookahead:Landroidx/compose/ui/node/x0$a;

    .line 3
    iput-object v0, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 5
    return-void
.end method

.method public final g3()Landroidx/compose/ui/node/b1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->v()Landroidx/compose/ui/node/b1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final g5()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->A:Ljava/lang/Object;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->i()Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/node/x0;->z:Z

    .line 28
    if-nez v0, :cond_1

    .line 30
    :goto_0
    return v1

    .line 31
    :cond_1
    iput-boolean v1, p0, Landroidx/compose/ui/node/x0;->z:Z

    .line 33
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 46
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->i()Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Landroidx/compose/ui/node/x0;->A:Ljava/lang/Object;

    .line 52
    const/4 v0, 0x1

    .line 53
    return v0
.end method

.method public i()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->A:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final l2()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/node/x0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->W()Ljava/util/List;

    .line 10
    iget-boolean v0, p0, Landroidx/compose/ui/node/x0;->w:Z

    .line 12
    if-nez v0, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->v:Landroidx/compose/runtime/collection/d;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->i()Ljava/util/List;

    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->v:Landroidx/compose/runtime/collection/d;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 32
    move-result-object v2

    .line 33
    iget-object v3, v2, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 35
    invoke-virtual {v2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 38
    move-result v2

    .line 39
    const/4 v4, 0x0

    .line 40
    move v5, v4

    .line 41
    :goto_0
    if-ge v5, v2, :cond_2

    .line 43
    aget-object v6, v3, v5

    .line 45
    check-cast v6, Landroidx/compose/ui/node/l0;

    .line 47
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 50
    move-result v7

    .line 51
    if-gt v7, v5, :cond_1

    .line 53
    invoke-virtual {v6}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 56
    move-result-object v6

    .line 57
    invoke-virtual {v6}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 60
    move-result-object v6

    .line 61
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 64
    invoke-virtual {v1, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    invoke-virtual {v6}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 71
    move-result-object v6

    .line 72
    invoke-virtual {v6}, Landroidx/compose/ui/node/q0;->u()Landroidx/compose/ui/node/x0;

    .line 75
    move-result-object v6

    .line 76
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 79
    invoke-virtual {v1, v5, v6}, Landroidx/compose/runtime/collection/d;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 82
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->W()Ljava/util/List;

    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 92
    move-result v0

    .line 93
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 96
    move-result v2

    .line 97
    invoke-virtual {v1, v0, v2}, Landroidx/compose/runtime/collection/d;->i0(II)V

    .line 100
    iput-boolean v4, p0, Landroidx/compose/ui/node/x0;->w:Z

    .line 102
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->v:Landroidx/compose/runtime/collection/d;

    .line 104
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->i()Ljava/util/List;

    .line 107
    move-result-object v0

    .line 108
    return-object v0
.end method

.method public final m3()Landroidx/compose/ui/node/l0$g;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->k:Landroidx/compose/ui/node/l0$g;

    .line 3
    return-object v0
.end method

.method public final n3()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/compose/ui/node/r0;->a(Landroidx/compose/ui/node/l0;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->h()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method public final p4()V
    .locals 1

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    iput v0, p0, Landroidx/compose/ui/node/x0;->j:I

    .line 6
    iput v0, p0, Landroidx/compose/ui/node/x0;->i:I

    .line 8
    sget-object v0, Landroidx/compose/ui/node/x0$a;->IsNotPlaced:Landroidx/compose/ui/node/x0$a;

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 12
    return-void
.end method

.method public q0()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v1

    .line 7
    const/4 v5, 0x7

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 15
    return-void
.end method

.method public final q2()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/x0;->w:Z

    .line 3
    return v0
.end method

.method public final q4()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/x0;->F:Z

    .line 4
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 6
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 16
    sget-object v3, Landroidx/compose/ui/node/x0$a;->IsPlacedInLookahead:Landroidx/compose/ui/node/x0$a;

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eq v2, v3, :cond_0

    .line 21
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 23
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->h()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    :cond_0
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->t:Landroidx/compose/ui/node/x0$a;

    .line 31
    sget-object v3, Landroidx/compose/ui/node/x0$a;->IsPlacedInApproach:Landroidx/compose/ui/node/x0$a;

    .line 33
    if-eq v2, v3, :cond_2

    .line 35
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 37
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->h()Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 43
    :cond_1
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->Z3()V

    .line 46
    iget-boolean v2, p0, Landroidx/compose/ui/node/x0;->h:Z

    .line 48
    if-eqz v2, :cond_2

    .line 50
    if-eqz v1, :cond_2

    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-static {v1, v4, v0, v2}, Landroidx/compose/ui/node/l0;->T1(Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V

    .line 56
    :cond_2
    if-eqz v1, :cond_6

    .line 58
    iget-boolean v2, p0, Landroidx/compose/ui/node/x0;->h:Z

    .line 60
    if-nez v2, :cond_7

    .line 62
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 65
    move-result-object v2

    .line 66
    sget-object v3, Landroidx/compose/ui/node/l0$e;->LayingOut:Landroidx/compose/ui/node/l0$e;

    .line 68
    if-eq v2, v3, :cond_3

    .line 70
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 73
    move-result-object v2

    .line 74
    sget-object v3, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 76
    if-ne v2, v3, :cond_7

    .line 78
    :cond_3
    iget v2, p0, Landroidx/compose/ui/node/x0;->j:I

    .line 80
    const v3, 0x7fffffff

    .line 83
    if-ne v2, v3, :cond_4

    .line 85
    move v4, v0

    .line 86
    :cond_4
    if-nez v4, :cond_5

    .line 88
    const-string v2, "Place was called on a node which was placed already"

    .line 90
    invoke-static {v2}, Lu0/a;->i(Ljava/lang/String;)V

    .line 93
    :cond_5
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->x()I

    .line 100
    move-result v2

    .line 101
    iput v2, p0, Landroidx/compose/ui/node/x0;->j:I

    .line 103
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->x()I

    .line 110
    move-result v2

    .line 111
    add-int/2addr v2, v0

    .line 112
    invoke-virtual {v1, v2}, Landroidx/compose/ui/node/q0;->X(I)V

    .line 115
    goto :goto_0

    .line 116
    :cond_6
    iput v4, p0, Landroidx/compose/ui/node/x0;->j:I

    .line 118
    :cond_7
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->H0()V

    .line 121
    return-void
.end method

.method public r0(I)I
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/x0;->n4()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v0;->r0(I)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final r4(J)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/l0$e;->LookaheadMeasuring:Landroidx/compose/ui/node/l0$e;

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/x0;->G4(Landroidx/compose/ui/node/l0$e;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/x0;->J4(Z)V

    .line 10
    iput-wide p1, p0, Landroidx/compose/ui/node/x0;->B:J

    .line 12
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->B()Landroidx/compose/ui/node/b2;

    .line 25
    move-result-object p1

    .line 26
    iget-object p2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 28
    invoke-virtual {p2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 31
    move-result-object p2

    .line 32
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->C:Lkotlin/jvm/functions/Function0;

    .line 34
    invoke-static {p1}, Landroidx/compose/ui/node/b2;->f(Landroidx/compose/ui/node/b2;)Lkotlin/jvm/functions/Function1;

    .line 37
    move-result-object v1

    .line 38
    invoke-static {p1}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p2, v1, v0}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 45
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->L3()V

    .line 48
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 50
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Landroidx/compose/ui/node/r0;->a(Landroidx/compose/ui/node/l0;)Z

    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_0

    .line 60
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 62
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->v()Landroidx/compose/ui/node/b1;

    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->b4()V

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 72
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->v()Landroidx/compose/ui/node/b1;

    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->e4()V

    .line 79
    :goto_0
    sget-object p1, Landroidx/compose/ui/node/l0$e;->Idle:Landroidx/compose/ui/node/l0$e;

    .line 81
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/x0;->G4(Landroidx/compose/ui/node/l0$e;)V

    .line 84
    return-void
.end method

.method public requestLayout()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/node/l0;->T1(Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V

    .line 13
    return-void
.end method

.method public t0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->t0()I

    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final u3()Lkotlin/jvm/functions/Function0;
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
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->C:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final v3()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/x0;->m:Z

    .line 3
    return v0
.end method

.method public final v4(J)Z
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    const-string v1, "measure is called on a deactivated node"

    .line 21
    invoke-static {v1}, Lu0/a;->g(Ljava/lang/String;)V

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto/16 :goto_8

    .line 28
    :cond_0
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 30
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 40
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 43
    move-result-object v2

    .line 44
    iget-object v3, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 46
    invoke-virtual {v3}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->S()Z

    .line 53
    move-result v3

    .line 54
    const/4 v4, 0x1

    .line 55
    const/4 v5, 0x0

    .line 56
    if-nez v3, :cond_2

    .line 58
    if-eqz v1, :cond_1

    .line 60
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->S()Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_1

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move v1, v5

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    :goto_1
    move v1, v4

    .line 70
    :goto_2
    invoke-virtual {v2, v1}, Landroidx/compose/ui/node/l0;->f2(Z)V

    .line 73
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 75
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_6

    .line 85
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->o:Landroidx/compose/ui/unit/c;

    .line 87
    if-nez v1, :cond_3

    .line 89
    move v1, v5

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-virtual {v1}, Landroidx/compose/ui/unit/c;->x()J

    .line 94
    move-result-wide v1

    .line 95
    invoke-static {v1, v2, p1, p2}, Landroidx/compose/ui/unit/c;->g(JJ)Z

    .line 98
    move-result v1

    .line 99
    :goto_3
    if-nez v1, :cond_4

    .line 101
    goto :goto_4

    .line 102
    :cond_4
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 104
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_5

    .line 114
    iget-object p2, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 116
    invoke-virtual {p2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 119
    move-result-object p2

    .line 120
    invoke-interface {p1, p2, v4}, Landroidx/compose/ui/node/z1;->l0(Landroidx/compose/ui/node/l0;Z)V

    .line 123
    :cond_5
    iget-object p1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 125
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c2()V

    .line 132
    return v5

    .line 133
    :cond_6
    :goto_4
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 136
    move-result-object v1

    .line 137
    iput-object v1, p0, Landroidx/compose/ui/node/x0;->o:Landroidx/compose/ui/unit/c;

    .line 139
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->J1(J)V

    .line 142
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 144
    invoke-virtual {v1, v5}, Landroidx/compose/ui/node/a;->x(Z)V

    .line 147
    sget-object v1, Landroidx/compose/ui/node/x0$f;->b:Landroidx/compose/ui/node/x0$f;

    .line 149
    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/x0;->b1(Lkotlin/jvm/functions/Function1;)V

    .line 152
    iget-boolean v1, p0, Landroidx/compose/ui/node/x0;->n:Z

    .line 154
    const-wide v2, 0xffffffffL

    .line 159
    const/16 v6, 0x20

    .line 161
    if-eqz v1, :cond_7

    .line 163
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 166
    move-result-wide v7

    .line 167
    goto :goto_5

    .line 168
    :cond_7
    const/high16 v1, -0x80000000

    .line 170
    int-to-long v7, v1

    .line 171
    shl-long v9, v7, v6

    .line 173
    and-long/2addr v7, v2

    .line 174
    or-long/2addr v7, v9

    .line 175
    :goto_5
    iput-boolean v4, p0, Landroidx/compose/ui/node/x0;->n:Z

    .line 177
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 179
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->z()Landroidx/compose/ui/node/m1;

    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 186
    move-result-object v1

    .line 187
    if-eqz v1, :cond_8

    .line 189
    move v9, v4

    .line 190
    goto :goto_6

    .line 191
    :cond_8
    move v9, v5

    .line 192
    :goto_6
    if-nez v9, :cond_9

    .line 194
    const-string v9, "Lookahead result from lookaheadRemeasure cannot be null"

    .line 196
    invoke-static {v9}, Lu0/a;->i(Ljava/lang/String;)V

    .line 199
    :cond_9
    iget-object v9, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 201
    invoke-virtual {v9, p1, p2}, Landroidx/compose/ui/node/q0;->J(J)V

    .line 204
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 207
    move-result p1

    .line 208
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 211
    move-result p2

    .line 212
    int-to-long v9, p1

    .line 213
    shl-long/2addr v9, v6

    .line 214
    int-to-long p1, p2

    .line 215
    and-long/2addr p1, v2

    .line 216
    or-long/2addr p1, v9

    .line 217
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->H1(J)V

    .line 220
    shr-long p1, v7, v6

    .line 222
    long-to-int p1, p1

    .line 223
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 226
    move-result p2

    .line 227
    if-ne p1, p2, :cond_b

    .line 229
    and-long p1, v7, v2

    .line 231
    long-to-int p1, p1

    .line 232
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 235
    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 236
    if-eq p1, p2, :cond_a

    .line 238
    goto :goto_7

    .line 239
    :cond_a
    return v5

    .line 240
    :cond_b
    :goto_7
    return v4

    .line 241
    :goto_8
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/l0;->d2(Ljava/lang/Throwable;)Ljava/lang/Void;

    .line 244
    const/4 p1, 0x0

    .line 245
    throw p1
.end method

.method public w()Landroidx/compose/ui/node/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->u:Landroidx/compose/ui/node/a;

    .line 3
    return-object v0
.end method

.method public final w3(Z)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->m0()Landroidx/compose/ui/node/l0$g;

    .line 20
    move-result-object v1

    .line 21
    if-eqz v0, :cond_6

    .line 23
    sget-object v2, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 25
    if-eq v1, v2, :cond_6

    .line 27
    :cond_0
    move-object v3, v0

    .line 28
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->m0()Landroidx/compose/ui/node/l0$g;

    .line 31
    move-result-object v0

    .line 32
    if-ne v0, v1, :cond_1

    .line 34
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_0

    .line 40
    :cond_1
    sget-object v0, Landroidx/compose/ui/node/x0$b;->b:[I

    .line 42
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 45
    move-result v1

    .line 46
    aget v0, v0, v1

    .line 48
    const/4 v1, 0x1

    .line 49
    if-eq v0, v1, :cond_4

    .line 51
    const/4 v1, 0x2

    .line 52
    if-ne v0, v1, :cond_3

    .line 54
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_2

    .line 60
    invoke-virtual {v3, p1}, Landroidx/compose/ui/node/l0;->S1(Z)V

    .line 63
    return-void

    .line 64
    :cond_2
    invoke-virtual {v3, p1}, Landroidx/compose/ui/node/l0;->W1(Z)V

    .line 67
    return-void

    .line 68
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 70
    const-string v0, "Intrinsics isn\'t used by the parent"

    .line 72
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    throw p1

    .line 76
    :cond_4
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_5

    .line 82
    const/4 v7, 0x6

    .line 83
    const/4 v8, 0x0

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v6, 0x0

    .line 86
    move v4, p1

    .line 87
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 90
    return-void

    .line 91
    :cond_5
    move v4, p1

    .line 92
    const/4 v7, 0x6

    .line 93
    const/4 v8, 0x0

    .line 94
    const/4 v5, 0x0

    .line 95
    const/4 v6, 0x0

    .line 96
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/node/l0;->Z1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 99
    :cond_6
    return-void
.end method

.method public y0()Landroidx/compose/ui/node/b;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->o()Landroidx/compose/ui/node/b;

    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return-object v0
.end method

.method public final y4()V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Landroidx/compose/ui/node/x0;->h:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/ui/node/x0;->m:Z

    .line 7
    if-nez v2, :cond_0

    .line 9
    const-string v2, "replace() called on item that was not placed"

    .line 11
    invoke-static {v2}, Lu0/a;->i(Ljava/lang/String;)V

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object v3, p0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    :goto_0
    iput-boolean v1, p0, Landroidx/compose/ui/node/x0;->F:Z

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/node/x0;->H3()Z

    .line 23
    move-result v2

    .line 24
    iget-wide v4, p0, Landroidx/compose/ui/node/x0;->p:J

    .line 26
    iget-object v7, p0, Landroidx/compose/ui/node/x0;->r:Lkotlin/jvm/functions/Function1;

    .line 28
    iget-object v8, p0, Landroidx/compose/ui/node/x0;->s:Landroidx/compose/ui/graphics/layer/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    const/4 v6, 0x0

    .line 31
    move-object v3, p0

    .line 32
    :try_start_1
    invoke-direct/range {v3 .. v8}, Landroidx/compose/ui/node/x0;->s4(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 35
    if-eqz v2, :cond_1

    .line 37
    iget-boolean v2, v3, Landroidx/compose/ui/node/x0;->F:Z

    .line 39
    if-nez v2, :cond_1

    .line 41
    iget-object v2, v3, Landroidx/compose/ui/node/x0;->g:Landroidx/compose/ui/node/q0;

    .line 43
    invoke-virtual {v2}, Landroidx/compose/ui/node/q0;->l()Landroidx/compose/ui/node/l0;

    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_1

    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-static {v2, v1, v0, v4}, Landroidx/compose/ui/node/l0;->T1(Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 57
    goto :goto_1

    .line 58
    :catchall_1
    move-exception v0

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    :goto_1
    iput-boolean v1, v3, Landroidx/compose/ui/node/x0;->h:Z

    .line 62
    return-void

    .line 63
    :goto_2
    iput-boolean v1, v3, Landroidx/compose/ui/node/x0;->h:Z

    .line 65
    throw v0
.end method

.method public final z2()Landroidx/compose/ui/unit/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/x0;->o:Landroidx/compose/ui/unit/c;

    .line 3
    return-object v0
.end method
