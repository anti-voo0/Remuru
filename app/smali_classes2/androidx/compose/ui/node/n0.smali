.class public final Landroidx/compose/ui/node/n0;
.super Ljava/lang/Object;
.source "LayoutNodeDrawScope.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/drawscope/f;
.implements Landroidx/compose/ui/graphics/drawscope/c;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n233#2:154\n305#2,15:264\n321#2,10:280\n78#3,5:155\n87#4:160\n87#4:211\n87#4:212\n87#4:213\n573#5:161\n586#5,12:162\n602#5,2:175\n604#5,8:180\n612#5,9:191\n621#5,8:203\n573#5:214\n586#5,12:215\n602#5,2:228\n604#5,8:233\n612#5,9:244\n621#5,8:256\n247#6:174\n247#6:227\n240#7,3:177\n243#7,3:200\n240#7,3:230\n243#7,3:253\n1107#8:188\n1085#8,2:189\n1107#8:241\n1085#8,2:242\n1#9:279\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n*L\n47#1:154\n131#1:264,15\n131#1:280,10\n49#1:155,5\n64#1:160\n71#1:211\n106#1:212\n119#1:213\n64#1:161\n64#1:162,12\n64#1:175,2\n64#1:180,8\n64#1:191,9\n64#1:203,8\n119#1:214\n119#1:215,12\n119#1:228,2\n119#1:233,8\n119#1:244,9\n119#1:256,8\n64#1:174\n119#1:227\n64#1:177,3\n64#1:200,3\n119#1:230,3\n119#1:253,3\n64#1:188\n64#1:189,2\n119#1:241\n119#1:242,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ4\u0010\u0010\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u000c\u001a\u00020\u000b2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\r\u00a2\u0006\u0002\u0008\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u0007*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0015\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J9\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ9\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0000\u00a2\u0006\u0004\u0008\u001f\u0010 J^\u00101\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0008\u0010+\u001a\u0004\u0018\u00010*2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u00081\u00102J^\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0008\u0010+\u001a\u0004\u0018\u00010*2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u00085\u00106JL\u0010:\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008:\u0010;JL\u0010<\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008<\u0010=JD\u0010@\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u00107\u001a\u00020#2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008@\u0010AJ\\\u0010G\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020B2\u0006\u0010F\u001a\u00020\u000b2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0097\u0001\u00a2\u0006\u0004\u0008G\u0010HJd\u0010K\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020B2\u0006\u0010F\u001a\u00020\u000b2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/2\u0006\u0010J\u001a\u00020IH\u0096\u0001\u00a2\u0006\u0004\u0008K\u0010LJT\u0010O\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0006\u0010N\u001a\u00020M2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008O\u0010PJT\u0010Q\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0006\u0010N\u001a\u00020M2\u0006\u00109\u001a\u0002082\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008Q\u0010RJL\u0010U\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020#2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008U\u0010VJL\u0010W\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020#2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008W\u0010XJL\u0010Y\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008Y\u0010;JL\u0010Z\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008Z\u0010=Jd\u0010_\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010[\u001a\u00020&2\u0006\u0010\\\u001a\u00020&2\u0006\u0010^\u001a\u00020]2\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008_\u0010`Jd\u0010a\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010[\u001a\u00020&2\u0006\u0010\\\u001a\u00020&2\u0006\u0010^\u001a\u00020]2\u0006\u00107\u001a\u00020#2\u0006\u0010\u000c\u001a\u00020\u00182\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008a\u0010bJD\u0010e\u001a\u00020\u00072\u0006\u0010d\u001a\u00020c2\u0006\u00104\u001a\u0002032\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008e\u0010fJD\u0010g\u001a\u00020\u00072\u0006\u0010d\u001a\u00020c2\u0006\u0010\"\u001a\u00020!2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008g\u0010hJd\u0010m\u001a\u00020\u00072\u000c\u0010j\u001a\u0008\u0012\u0004\u0012\u00020#0i2\u0006\u0010l\u001a\u00020k2\u0006\u00104\u001a\u0002032\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0008\u0010+\u001a\u0004\u0018\u00010*2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008m\u0010nJd\u0010o\u001a\u00020\u00072\u000c\u0010j\u001a\u0008\u0012\u0004\u0012\u00020#0i2\u0006\u0010l\u001a\u00020k2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0008\u0010+\u001a\u0004\u0018\u00010*2\u0008\u0008\u0001\u0010,\u001a\u00020&2\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001\u00a2\u0006\u0004\u0008o\u0010pJ\u0014\u0010r\u001a\u00020&*\u00020qH\u0097\u0001\u00a2\u0006\u0004\u0008r\u0010sJ\u0014\u0010u\u001a\u00020&*\u00020tH\u0097\u0001\u00a2\u0006\u0004\u0008u\u0010vJ\u0014\u0010x\u001a\u00020w*\u00020qH\u0097\u0001\u00a2\u0006\u0004\u0008x\u0010yJ\u0014\u0010z\u001a\u00020w*\u00020tH\u0097\u0001\u00a2\u0006\u0004\u0008z\u0010{J\u0014\u0010|\u001a\u00020q*\u00020wH\u0097\u0001\u00a2\u0006\u0004\u0008|\u0010}J\u0014\u0010~\u001a\u00020q*\u00020&H\u0097\u0001\u00a2\u0006\u0004\u0008~\u0010sJ\u0014\u0010\u007f\u001a\u00020q*\u00020tH\u0097\u0001\u00a2\u0006\u0004\u0008\u007f\u0010vJ\u0017\u0010\u0080\u0001\u001a\u00020t*\u00020wH\u0097\u0001\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u0017\u0010\u0082\u0001\u001a\u00020t*\u00020&H\u0097\u0001\u00a2\u0006\u0006\u0008\u0082\u0001\u0010\u0083\u0001J\u0017\u0010\u0084\u0001\u001a\u00020t*\u00020qH\u0097\u0001\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0083\u0001J\u0019\u0010\u0087\u0001\u001a\u00030\u0086\u0001*\u00030\u0085\u0001H\u0097\u0001\u00a2\u0006\u0006\u0008\u0087\u0001\u0010\u0088\u0001J\u0018\u0010\u008a\u0001\u001a\u00020\u0018*\u00030\u0089\u0001H\u0097\u0001\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u008b\u0001J\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u0001*\u00020\u0018H\u0097\u0001\u00a2\u0006\u0006\u0008\u008c\u0001\u0010\u008b\u0001R\u001b\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u0010\n\u0006\u0008\u008d\u0001\u0010\u008e\u0001\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0016X\u0096\u0005\u00a2\u0006\u0008\u001a\u0006\u0008\u0094\u0001\u0010\u0095\u0001R\u0016\u0010T\u001a\u00020#8VX\u0096\u0005\u00a2\u0006\u0008\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u000c\u001a\u00020\u00188VX\u0096\u0005\u00a2\u0006\u0008\u001a\u0006\u0008\u0099\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0016X\u0096\u0005\u00a2\u0006\u0008\u001a\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\u0017\u0010\u009f\u0001\u001a\u00020&8\u0016X\u0097\u0005\u00a2\u0006\u0008\u001a\u0006\u0008\u008d\u0001\u0010\u009e\u0001R\u0017\u0010\u00a1\u0001\u001a\u00020&8\u0016X\u0097\u0005\u00a2\u0006\u0008\u001a\u0006\u0008\u00a0\u0001\u0010\u009e\u0001\u00a8\u0006\u00a2\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/node/n0;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "canvasDrawScope",
        "<init>",
        "(Landroidx/compose/ui/graphics/drawscope/a;)V",
        "",
        "d6",
        "()V",
        "Landroidx/compose/ui/graphics/layer/c;",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "M4",
        "(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "layer",
        "L",
        "(Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V",
        "Lo0/n;",
        "Landroidx/compose/ui/node/m1;",
        "coordinator",
        "Landroidx/compose/ui/g0$d;",
        "drawNode",
        "w",
        "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/graphics/layer/c;)V",
        "z",
        "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/layer/c;)V",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "Lo0/g;",
        "start",
        "end",
        "",
        "strokeWidth",
        "Landroidx/compose/ui/graphics/n5;",
        "cap",
        "Landroidx/compose/ui/graphics/e4;",
        "pathEffect",
        "alpha",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "Fa",
        "(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "P3",
        "(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "topLeft",
        "Landroidx/compose/ui/graphics/drawscope/i;",
        "style",
        "J3",
        "(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "r9",
        "(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/l3;",
        "image",
        "x3",
        "(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/unit/r;",
        "srcOffset",
        "srcSize",
        "dstOffset",
        "dstSize",
        "R8",
        "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/c3;",
        "filterQuality",
        "Ua",
        "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V",
        "Lo0/a;",
        "cornerRadius",
        "fa",
        "(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "p8",
        "(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V",
        "radius",
        "center",
        "Ta",
        "(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "h4",
        "(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "ra",
        "k4",
        "startAngle",
        "sweepAngle",
        "",
        "useCenter",
        "Q3",
        "(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "u4",
        "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "T3",
        "(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "h2",
        "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "",
        "points",
        "Landroidx/compose/ui/graphics/s4;",
        "pointMode",
        "ya",
        "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "K1",
        "(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/unit/i;",
        "va",
        "(F)F",
        "Landroidx/compose/ui/unit/a0;",
        "s8",
        "(J)F",
        "",
        "f8",
        "(F)I",
        "Ha",
        "(J)I",
        "I4",
        "(I)F",
        "K4",
        "H",
        "F1",
        "(I)J",
        "I1",
        "(F)J",
        "i0",
        "Landroidx/compose/ui/unit/l;",
        "Lo0/j;",
        "U4",
        "(Landroidx/compose/ui/unit/l;)Lo0/j;",
        "Landroidx/compose/ui/unit/m;",
        "E5",
        "(J)J",
        "O0",
        "a",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "G",
        "()Landroidx/compose/ui/graphics/drawscope/a;",
        "b",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/graphics/drawscope/d;",
        "j5",
        "()Landroidx/compose/ui/graphics/drawscope/d;",
        "drawContext",
        "d0",
        "()J",
        "e",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "()F",
        "density",
        "s0",
        "fontScale",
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
        "SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n233#2:154\n305#2,15:264\n321#2,10:280\n78#3,5:155\n87#4:160\n87#4:211\n87#4:212\n87#4:213\n573#5:161\n586#5,12:162\n602#5,2:175\n604#5,8:180\n612#5,9:191\n621#5,8:203\n573#5:214\n586#5,12:215\n602#5,2:228\n604#5,8:233\n612#5,9:244\n621#5,8:256\n247#6:174\n247#6:227\n240#7,3:177\n243#7,3:200\n240#7,3:230\n243#7,3:253\n1107#8:188\n1085#8,2:189\n1107#8:241\n1085#8,2:242\n1#9:279\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n*L\n47#1:154\n131#1:264,15\n131#1:280,10\n49#1:155,5\n64#1:160\n71#1:211\n106#1:212\n119#1:213\n64#1:161\n64#1:162,12\n64#1:175,2\n64#1:180,8\n64#1:191,9\n64#1:203,8\n119#1:214\n119#1:215,12\n119#1:228,2\n119#1:233,8\n119#1:244,9\n119#1:256,8\n64#1:174\n119#1:227\n64#1:177,3\n64#1:200,3\n119#1:230,3\n119#1:253,3\n64#1:188\n64#1:189,2\n119#1:241\n119#1:242,2\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final a:Landroidx/compose/ui/graphics/drawscope/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/node/t;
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

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/ui/node/n0;-><init>(Landroidx/compose/ui/graphics/drawscope/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/drawscope/a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/drawscope/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/drawscope/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 3
    new-instance p1, Landroidx/compose/ui/graphics/drawscope/a;

    invoke-direct {p1}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/n0;-><init>(Landroidx/compose/ui/graphics/drawscope/a;)V

    return-void
.end method

.method public static final synthetic i(Landroidx/compose/ui/node/n0;)Landroidx/compose/ui/node/t;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/n0;->b:Landroidx/compose/ui/node/t;

    .line 3
    return-object p0
.end method

.method public static final synthetic o(Landroidx/compose/ui/node/n0;Landroidx/compose/ui/node/t;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/n0;->b:Landroidx/compose/ui/node/t;

    .line 3
    return-void
.end method


# virtual methods
.method public E5(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public F1(I)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public Fa(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .locals 12
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide/from16 v4, p4

    .line 7
    move/from16 v6, p6

    .line 9
    move/from16 v7, p7

    .line 11
    move-object/from16 v8, p8

    .line 13
    move/from16 v9, p9

    .line 15
    move-object/from16 v10, p10

    .line 17
    move/from16 v11, p11

    .line 19
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/ui/graphics/drawscope/a;->Fa(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 22
    return-void
.end method

.method public final G()Landroidx/compose/ui/graphics/drawscope/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    return-object v0
.end method

.method public H(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Ha(J)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public I1(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public I4(I)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J3(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 10
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    move/from16 v6, p6

    .line 8
    move-object/from16 v7, p7

    .line 10
    move-object/from16 v8, p8

    .line 12
    move/from16 v9, p9

    .line 14
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/a;->J3(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 17
    return-void
.end method

.method public K1(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .locals 10
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo0/g;",
            ">;I",
            "Landroidx/compose/ui/graphics/x1;",
            "FI",
            "Landroidx/compose/ui/graphics/e4;",
            "F",
            "Landroidx/compose/ui/graphics/i2;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move v4, p4

    .line 7
    move v5, p5

    .line 8
    move-object/from16 v6, p6

    .line 10
    move/from16 v7, p7

    .line 12
    move-object/from16 v8, p8

    .line 14
    move/from16 v9, p9

    .line 16
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/a;->K1(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 19
    return-void
.end method

.method public K4(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->a()F

    .line 6
    move-result v0

    .line 7
    div-float/2addr p1, v0

    .line 8
    return p1
.end method

.method public final L(Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/node/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {p1, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 5
    move-result-object v5

    .line 6
    invoke-virtual {v5}, Landroidx/compose/ui/node/m1;->b()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 13
    move-result-wide v3

    .line 14
    invoke-virtual {v5}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->u0()Landroidx/compose/ui/node/n0;

    .line 21
    move-result-object v1

    .line 22
    move-object v6, p1

    .line 23
    move-object v2, p2

    .line 24
    move-object v7, p3

    .line 25
    invoke-virtual/range {v1 .. v7}, Landroidx/compose/ui/node/n0;->z(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/layer/c;)V

    .line 28
    return-void
.end method

.method public M4(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/layer/c;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->b:Landroidx/compose/ui/node/t;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/drawscope/a;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object v4

    .line 9
    new-instance v7, Landroidx/compose/ui/node/n0$a;

    .line 11
    invoke-direct {v7, p0, v0, p4}, Landroidx/compose/ui/node/n0$a;-><init>(Landroidx/compose/ui/node/n0;Landroidx/compose/ui/node/t;Lkotlin/jvm/functions/Function1;)V

    .line 14
    move-object v3, p0

    .line 15
    move-object v2, p1

    .line 16
    move-wide v5, p2

    .line 17
    invoke-virtual/range {v2 .. v7}, Landroidx/compose/ui/graphics/layer/c;->P(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;JLkotlin/jvm/functions/Function1;)V

    .line 20
    return-void
.end method

.method public O0(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public P3(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .locals 13
    .param p9    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-wide v1, p1

    .line 4
    move-wide/from16 v3, p3

    .line 6
    move-wide/from16 v5, p5

    .line 8
    move/from16 v7, p7

    .line 10
    move/from16 v8, p8

    .line 12
    move-object/from16 v9, p9

    .line 14
    move/from16 v10, p10

    .line 16
    move-object/from16 v11, p11

    .line 18
    move/from16 v12, p12

    .line 20
    invoke-virtual/range {v0 .. v12}, Landroidx/compose/ui/graphics/drawscope/a;->P3(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 23
    return-void
.end method

.method public Q3(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 13
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move/from16 v3, p3

    .line 7
    move/from16 v4, p4

    .line 9
    move-wide/from16 v5, p5

    .line 11
    move-wide/from16 v7, p7

    .line 13
    move/from16 v9, p9

    .line 15
    move-object/from16 v10, p10

    .line 17
    move-object/from16 v11, p11

    .line 19
    move/from16 v12, p12

    .line 21
    invoke-virtual/range {v0 .. v12}, Landroidx/compose/ui/graphics/drawscope/a;->Q3(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 24
    return-void
.end method

.method public synthetic R8(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 14
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)"
            imports = {
                "androidx.compose.ui.graphics.drawscope",
                "androidx.compose.ui.graphics.FilterQuality"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-wide/from16 v2, p2

    .line 6
    move-wide/from16 v4, p4

    .line 8
    move-wide/from16 v6, p6

    .line 10
    move-wide/from16 v8, p8

    .line 12
    move/from16 v10, p10

    .line 14
    move-object/from16 v11, p11

    .line 16
    move-object/from16 v12, p12

    .line 18
    move/from16 v13, p13

    .line 20
    invoke-virtual/range {v0 .. v13}, Landroidx/compose/ui/graphics/drawscope/a;->R8(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 23
    return-void
.end method

.method public T3(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    move v7, p7

    .line 9
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/ui/graphics/drawscope/a;->T3(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 12
    return-void
.end method

.method public Ta(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 9
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-wide v3, p3

    .line 6
    move v5, p5

    .line 7
    move-object v6, p6

    .line 8
    move-object/from16 v7, p7

    .line 10
    move/from16 v8, p8

    .line 12
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/ui/graphics/drawscope/a;->Ta(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 15
    return-void
.end method

.method public U4(Landroidx/compose/ui/unit/l;)Lo0/j;
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Ua(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V
    .locals 16
    .param p1    # Landroidx/compose/ui/graphics/l3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 5
    move-object/from16 v2, p1

    .line 7
    move-wide/from16 v3, p2

    .line 9
    move-wide/from16 v5, p4

    .line 11
    move-wide/from16 v7, p6

    .line 13
    move-wide/from16 v9, p8

    .line 15
    move/from16 v11, p10

    .line 17
    move-object/from16 v12, p11

    .line 19
    move-object/from16 v13, p12

    .line 21
    move/from16 v14, p13

    .line 23
    move/from16 v15, p14

    .line 25
    invoke-virtual/range {v1 .. v15}, Landroidx/compose/ui/graphics/drawscope/a;->Ua(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V

    .line 28
    return-void
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public d6()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/node/n0;->b:Landroidx/compose/ui/node/t;

    .line 13
    if-eqz v1, :cond_a

    .line 15
    invoke-static {v1}, Landroidx/compose/ui/node/o0;->a(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/g0$d;

    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x4

    .line 20
    if-eqz v2, :cond_8

    .line 22
    const/4 v1, 0x0

    .line 23
    move-object v4, v1

    .line 24
    :goto_0
    if-eqz v2, :cond_7

    .line 26
    instance-of v5, v2, Landroidx/compose/ui/node/t;

    .line 28
    if-eqz v5, :cond_0

    .line 30
    check-cast v2, Landroidx/compose/ui/node/t;

    .line 32
    iget-object v5, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 34
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 37
    move-result-object v5

    .line 38
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {p0, v2, v0, v5}, Landroidx/compose/ui/node/n0;->L(Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 45
    goto :goto_3

    .line 46
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 49
    move-result v5

    .line 50
    and-int/2addr v5, v3

    .line 51
    if-eqz v5, :cond_6

    .line 53
    instance-of v5, v2, Landroidx/compose/ui/node/m;

    .line 55
    if-eqz v5, :cond_6

    .line 57
    move-object v5, v2

    .line 58
    check-cast v5, Landroidx/compose/ui/node/m;

    .line 60
    invoke-virtual {v5}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 63
    move-result-object v5

    .line 64
    const/4 v6, 0x0

    .line 65
    move v7, v6

    .line 66
    :goto_1
    const/4 v8, 0x1

    .line 67
    if-eqz v5, :cond_5

    .line 69
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 72
    move-result v9

    .line 73
    and-int/2addr v9, v3

    .line 74
    if-eqz v9, :cond_4

    .line 76
    add-int/lit8 v7, v7, 0x1

    .line 78
    if-ne v7, v8, :cond_1

    .line 80
    move-object v2, v5

    .line 81
    goto :goto_2

    .line 82
    :cond_1
    if-nez v4, :cond_2

    .line 84
    new-instance v4, Landroidx/compose/runtime/collection/d;

    .line 86
    const/16 v8, 0x10

    .line 88
    new-array v8, v8, [Landroidx/compose/ui/g0$d;

    .line 90
    invoke-direct {v4, v8, v6}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 93
    :cond_2
    if-eqz v2, :cond_3

    .line 95
    invoke-virtual {v4, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 98
    move-object v2, v1

    .line 99
    :cond_3
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 102
    :cond_4
    :goto_2
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 105
    move-result-object v5

    .line 106
    goto :goto_1

    .line 107
    :cond_5
    if-ne v7, v8, :cond_6

    .line 109
    goto :goto_0

    .line 110
    :cond_6
    :goto_3
    invoke-static {v4}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 113
    move-result-object v2

    .line 114
    goto :goto_0

    .line 115
    :cond_7
    return-void

    .line 116
    :cond_8
    invoke-static {v1, v3}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 123
    move-result-object v3

    .line 124
    invoke-interface {v1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 127
    move-result-object v1

    .line 128
    if-ne v3, v1, :cond_9

    .line 130
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 133
    move-result-object v2

    .line 134
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 137
    :cond_9
    iget-object v1, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 139
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 142
    move-result-object v1

    .line 143
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v2, v0, v1}, Landroidx/compose/ui/node/m1;->j8(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 150
    return-void

    .line 151
    :cond_a
    const-string v0, "Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer."

    .line 153
    invoke-static {v0}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 156
    move-result-object v0

    .line 157
    throw v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public f8(F)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public fa(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 12
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide/from16 v4, p4

    .line 7
    move-wide/from16 v6, p6

    .line 9
    move/from16 v8, p8

    .line 11
    move-object/from16 v9, p9

    .line 13
    move-object/from16 v10, p10

    .line 15
    move/from16 v11, p11

    .line 17
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/ui/graphics/drawscope/a;->fa(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 20
    return-void
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h2(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 7
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move v6, p6

    .line 9
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/graphics/drawscope/a;->h2(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 12
    return-void
.end method

.method public h4(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 10
    .param p6    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move-wide v4, p4

    .line 6
    move/from16 v6, p6

    .line 8
    move-object/from16 v7, p7

    .line 10
    move-object/from16 v8, p8

    .line 12
    move/from16 v9, p9

    .line 14
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/a;->h4(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 17
    return-void
.end method

.method public i0(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public j5()Landroidx/compose/ui/graphics/drawscope/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k4(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 11
    .param p7    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-wide v1, p1

    .line 4
    move-wide v3, p3

    .line 5
    move-wide/from16 v5, p5

    .line 7
    move/from16 v7, p7

    .line 9
    move-object/from16 v8, p8

    .line 11
    move-object/from16 v9, p9

    .line 13
    move/from16 v10, p10

    .line 15
    invoke-virtual/range {v0 .. v10}, Landroidx/compose/ui/graphics/drawscope/a;->k4(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 18
    return-void
.end method

.method public p8(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V
    .locals 13
    .param p9    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-wide v1, p1

    .line 4
    move-wide/from16 v3, p3

    .line 6
    move-wide/from16 v5, p5

    .line 8
    move-wide/from16 v7, p7

    .line 10
    move-object/from16 v9, p9

    .line 12
    move/from16 v10, p10

    .line 14
    move-object/from16 v11, p11

    .line 16
    move/from16 v12, p12

    .line 18
    invoke-virtual/range {v0 .. v12}, Landroidx/compose/ui/graphics/drawscope/a;->p8(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V

    .line 21
    return-void
.end method

.method public r9(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 11
    .param p7    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-wide v1, p1

    .line 4
    move-wide v3, p3

    .line 5
    move-wide/from16 v5, p5

    .line 7
    move/from16 v7, p7

    .line 9
    move-object/from16 v8, p8

    .line 11
    move-object/from16 v9, p9

    .line 13
    move/from16 v10, p10

    .line 15
    invoke-virtual/range {v0 .. v10}, Landroidx/compose/ui/graphics/drawscope/a;->r9(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 18
    return-void
.end method

.method public ra(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 10
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    move/from16 v6, p6

    .line 8
    move-object/from16 v7, p7

    .line 10
    move-object/from16 v8, p8

    .line 12
    move/from16 v9, p9

    .line 14
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/a;->ra(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 17
    return-void
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s8(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public u4(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 14
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-wide v1, p1

    .line 4
    move/from16 v3, p3

    .line 6
    move/from16 v4, p4

    .line 8
    move/from16 v5, p5

    .line 10
    move-wide/from16 v6, p6

    .line 12
    move-wide/from16 v8, p8

    .line 14
    move/from16 v10, p10

    .line 16
    move-object/from16 v11, p11

    .line 18
    move-object/from16 v12, p12

    .line 20
    move/from16 v13, p13

    .line 22
    invoke-virtual/range {v0 .. v13}, Landroidx/compose/ui/graphics/drawscope/a;->u4(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 25
    return-void
.end method

.method public va(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->a()F

    .line 6
    move-result v0

    .line 7
    mul-float/2addr v0, p1

    .line 8
    return v0
.end method

.method public final w(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 11
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move-object/from16 v1, p5

    .line 4
    move-object v2, v0

    .line 5
    :goto_0
    if-eqz v1, :cond_7

    .line 7
    instance-of v3, v1, Landroidx/compose/ui/node/t;

    .line 9
    if-eqz v3, :cond_0

    .line 11
    move-object v9, v1

    .line 12
    check-cast v9, Landroidx/compose/ui/node/t;

    .line 14
    move-object v4, p0

    .line 15
    move-object v5, p1

    .line 16
    move-wide v6, p2

    .line 17
    move-object v8, p4

    .line 18
    move-object/from16 v10, p6

    .line 20
    invoke-virtual/range {v4 .. v10}, Landroidx/compose/ui/node/n0;->z(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/layer/c;)V

    .line 23
    goto :goto_3

    .line 24
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 27
    move-result v3

    .line 28
    and-int/lit8 v3, v3, 0x4

    .line 30
    if-eqz v3, :cond_6

    .line 32
    instance-of v3, v1, Landroidx/compose/ui/node/m;

    .line 34
    if-eqz v3, :cond_6

    .line 36
    move-object v3, v1

    .line 37
    check-cast v3, Landroidx/compose/ui/node/m;

    .line 39
    invoke-virtual {v3}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 42
    move-result-object v3

    .line 43
    const/4 v4, 0x0

    .line 44
    move v5, v4

    .line 45
    :goto_1
    const/4 v6, 0x1

    .line 46
    if-eqz v3, :cond_5

    .line 48
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 51
    move-result v7

    .line 52
    and-int/lit8 v7, v7, 0x4

    .line 54
    if-eqz v7, :cond_4

    .line 56
    add-int/lit8 v5, v5, 0x1

    .line 58
    if-ne v5, v6, :cond_1

    .line 60
    move-object v1, v3

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    if-nez v2, :cond_2

    .line 64
    new-instance v2, Landroidx/compose/runtime/collection/d;

    .line 66
    const/16 v6, 0x10

    .line 68
    new-array v6, v6, [Landroidx/compose/ui/g0$d;

    .line 70
    invoke-direct {v2, v6, v4}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 73
    :cond_2
    if-eqz v1, :cond_3

    .line 75
    invoke-virtual {v2, v1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 78
    move-object v1, v0

    .line 79
    :cond_3
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 82
    :cond_4
    :goto_2
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 85
    move-result-object v3

    .line 86
    goto :goto_1

    .line 87
    :cond_5
    if-ne v5, v6, :cond_6

    .line 89
    goto :goto_0

    .line 90
    :cond_6
    :goto_3
    invoke-static {v2}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 93
    move-result-object v1

    .line 94
    goto :goto_0

    .line 95
    :cond_7
    return-void
.end method

.method public x3(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/l3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    move v7, p7

    .line 9
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/ui/graphics/drawscope/a;->x3(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 12
    return-void
.end method

.method public ya(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .locals 11
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo0/g;",
            ">;IJFI",
            "Landroidx/compose/ui/graphics/e4;",
            "F",
            "Landroidx/compose/ui/graphics/i2;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-wide v3, p3

    .line 6
    move/from16 v5, p5

    .line 8
    move/from16 v6, p6

    .line 10
    move-object/from16 v7, p7

    .line 12
    move/from16 v8, p8

    .line 14
    move-object/from16 v9, p9

    .line 16
    move/from16 v10, p10

    .line 18
    invoke-virtual/range {v0 .. v10}, Landroidx/compose/ui/graphics/drawscope/a;->ya(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 21
    return-void
.end method

.method public final z(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 13
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/node/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p5

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/node/n0;->b:Landroidx/compose/ui/node/t;

    .line 5
    iput-object v0, p0, Landroidx/compose/ui/node/n0;->b:Landroidx/compose/ui/node/t;

    .line 7
    iget-object v2, p0, Landroidx/compose/ui/node/n0;->a:Landroidx/compose/ui/graphics/drawscope/a;

    .line 9
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/node/m1;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 16
    move-result-object v4

    .line 17
    invoke-interface {v4}, Landroidx/compose/ui/graphics/drawscope/d;->a()Landroidx/compose/ui/unit/e;

    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 24
    move-result-object v5

    .line 25
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 32
    move-result-object v6

    .line 33
    invoke-interface {v6}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 36
    move-result-object v6

    .line 37
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 40
    move-result-object v7

    .line 41
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 44
    move-result-wide v7

    .line 45
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 48
    move-result-object v9

    .line 49
    invoke-interface {v9}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 52
    move-result-object v9

    .line 53
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 56
    move-result-object v10

    .line 57
    move-object/from16 v11, p4

    .line 59
    invoke-interface {v10, v11}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 62
    invoke-interface {v10, v3}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 65
    invoke-interface {v10, p1}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 68
    move-wide v11, p2

    .line 69
    invoke-interface {v10, v11, v12}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 72
    move-object/from16 v3, p6

    .line 74
    invoke-interface {v10, v3}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 77
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 80
    :try_start_0
    invoke-interface {v0, p0}, Landroidx/compose/ui/node/t;->S(Landroidx/compose/ui/graphics/drawscope/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 86
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1, v4}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 93
    invoke-interface {p1, v5}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 96
    invoke-interface {p1, v6}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 99
    invoke-interface {p1, v7, v8}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 102
    invoke-interface {p1, v9}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 105
    iput-object v1, p0, Landroidx/compose/ui/node/n0;->b:Landroidx/compose/ui/node/t;

    .line 107
    return-void

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 112
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 115
    move-result-object p1

    .line 116
    invoke-interface {p1, v4}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 119
    invoke-interface {p1, v5}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 122
    invoke-interface {p1, v6}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 125
    invoke-interface {p1, v7, v8}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 128
    invoke-interface {p1, v9}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 131
    throw v0
.end method
