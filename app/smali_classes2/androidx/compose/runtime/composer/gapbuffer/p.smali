.class public final Landroidx/compose/runtime/composer/gapbuffer/p;
.super Ljava/lang/Object;
.source "SlotTable.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n4001#1:4246\n4088#1:4247\n4088#1:4248\n4001#1:4249\n4001#1:4250\n4088#1:4269\n4088#1:4270\n4088#1:4271\n1#2:4245\n1414#3:4251\n1409#3,4:4252\n1414#3:4264\n1409#3,4:4265\n97#4,2:4256\n35#4,5:4258\n99#4:4263\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n*L\n3955#1:4246\n3972#1:4247\n3982#1:4248\n3993#1:4249\n3998#1:4250\n4080#1:4269\n4081#1:4270\n4082#1:4271\n4014#1:4251\n4014#1:4252,4\n4037#1:4264\n4037#1:4265,4\n4020#1:4256,2\n4020#1:4258,5\n4020#1:4263\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0017\n\u0002\u0010 \n\u0002\u0008\u000b\n\u0002\u0010\u001c\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0016\n\u0002\u0008/\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a4\u0010\u0005\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0082\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a@\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0007j\u0008\u0012\u0004\u0012\u00028\u0000`\u00082\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0002H\u0082\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a>\u0010\u000e\u001a\u00020\r\"\u0004\u0008\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0007j\u0008\u0012\u0004\u0012\u00028\u0000`\u00082\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0002H\u0082\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u001c\u0010\u001b\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u001c\u0010\u001d\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u001c\u0010\u001f\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008\u001f\u0010\u001c\u001a\u001c\u0010 \u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008 \u0010\u001e\u001a\u001b\u0010!\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008!\u0010\u001c\u001a\u001c\u0010\u0000\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008\u0000\u0010\u001e\u001a\u001b\u0010\"\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u001c\u0010$\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008$\u0010\u001e\u001a#\u0010&\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008&\u0010\'\u001a\u001c\u0010(\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008(\u0010\u001e\u001a#\u0010)\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008)\u0010\'\u001a\u001c\u0010*\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008*\u0010\u001e\u001a\u001b\u0010+\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008+\u0010\u001c\u001a\u001b\u0010,\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008,\u0010\u001c\u001a\u0018\u0010-\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008-\u0010.\u001a\u001c\u0010/\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008/\u0010\u001c\u001a#\u00102\u001a\u0008\u0012\u0004\u0012\u00020\r01*\u00020\u00192\u0008\u0008\u0002\u00100\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u00082\u00103\u001a\u001c\u00104\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u00084\u0010\u001c\u001a#\u00105\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u00085\u00106\u001a#\u00107\u001a\u0008\u0012\u0004\u0012\u00020\r01*\u00020\u00192\u0008\u0008\u0002\u00100\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u00087\u00103\u001a\u001c\u00108\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u00088\u0010\u001c\u001a$\u00109\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u00089\u00106\u001a#\u0010:\u001a\u0008\u0012\u0004\u0012\u00020\r01*\u00020\u00192\u0008\u0008\u0002\u00100\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008:\u00103\u001a\u001b\u0010;\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008;\u0010\u001c\u001a#\u0010<\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008<\u00106\u001a\'\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\r01*\u00020\u00192\u000c\u0010>\u001a\u0008\u0012\u0004\u0012\u00020\r0=H\u0002\u00a2\u0006\u0004\u0008?\u0010@\u001a#\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\r01*\u00020\u00192\u0008\u0008\u0002\u00100\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008A\u00103\u001a\u001c\u0010B\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008B\u0010\u001c\u001a$\u0010D\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010C\u001a\u00020\rH\u0082\u0008\u00a2\u0006\u0004\u0008D\u00106\u001a#\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\r01*\u00020\u00192\u0008\u0008\u0002\u00100\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008E\u00103\u001aK\u0010L\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008L\u0010M\u001a\u0014\u0010N\u001a\u00020\r*\u00020\tH\u0082\u0008\u00a2\u0006\u0004\u0008N\u0010O\u001a#\u0010P\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010F\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008P\u00106\u001aB\u0010V\u001a\u00020Q*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\u0008\u0012\u0004\u0012\u00020Q`\u00082\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\r2\u000c\u0010U\u001a\u0008\u0012\u0004\u0012\u00020Q0TH\u0082\u0008\u00a2\u0006\u0004\u0008V\u0010W\u001a5\u0010X\u001a\u0004\u0018\u00010Q*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\u0008\u0012\u0004\u0012\u00020Q`\u00082\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008X\u0010Y\u001a3\u0010[\u001a\u00020\r*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\u0008\u0012\u0004\u0012\u00020Q`\u00082\u0006\u0010Z\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008[\u0010\\\u001a3\u0010]\u001a\u00020\r*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\u0008\u0012\u0004\u0012\u00020Q`\u00082\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008]\u0010\\\u001a)\u0010`\u001a\u00020\u0003*\u0008\u0012\u0004\u0012\u00020_0^2\u0006\u0010F\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008`\u0010a\u001a\u000f\u0010b\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008b\u0010c\u001a\u0013\u0010e\u001a\u00020\u0014*\u00020dH\u0000\u00a2\u0006\u0004\u0008e\u0010f\"\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008h\u0010i\"\u0014\u0010l\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008k\u0010\u0005\"\u0014\u0010n\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008m\u0010\u0005\"\u0014\u0010p\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008o\u0010\u0005\"\u0014\u0010r\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008q\u0010\u0005\"\u0014\u0010t\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008s\u0010\u0005\"\u0014\u0010v\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008u\u0010\u0005\"\u0014\u0010x\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008w\u0010\u0005\"\u0014\u0010z\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008y\u0010\u0005\"\u0014\u0010|\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008{\u0010\u0005\"\u0014\u0010~\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008}\u0010\u0005\"\u0015\u0010\u0080\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u007f\u0010\u0005\"\u0016\u0010\u0082\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0081\u0001\u0010\u0005\"\u0016\u0010\u0084\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0083\u0001\u0010\u0005\"\u0016\u0010\u0086\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0085\u0001\u0010\u0005\"\u0016\u0010\u0088\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0087\u0001\u0010\u0005\"\u0016\u0010\u008a\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0089\u0001\u0010\u0005\"\u0016\u0010\u008c\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u008b\u0001\u0010\u0005\"\u0016\u0010\u008e\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u008d\u0001\u0010\u0005\"\u0016\u0010\u0090\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u008f\u0001\u0010\u0005\"\u0016\u0010\u0092\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0091\u0001\u0010\u0005\"\u0016\u0010\u0094\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0093\u0001\u0010\u0005\"\u0016\u0010\u0096\u0001\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0007\n\u0005\u0008\u0095\u0001\u0010\u0005\"\u001d\u0010\u009a\u0001\u001a\u00020\r*\u00030\u0097\u00018\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0098\u0001\u0010\u0099\u0001\"\u001c\u0010\u009e\u0001\u001a\u00020\r*\u00030\u009b\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u009c\u0001\u0010\u009d\u0001\u00a8\u0006\u009f\u0001"
    }
    d2 = {
        "T",
        "",
        "Lkotlin/Function1;",
        "",
        "action",
        "I",
        "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "",
        "predicate",
        "K",
        "(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "",
        "J",
        "(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)I",
        "",
        "size",
        "n0",
        "(Ljava/lang/String;I)Ljava/lang/String;",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "group",
        "Landroidx/compose/runtime/tooling/q;",
        "B",
        "(Landroidx/compose/runtime/composer/gapbuffer/n;I)Landroidx/compose/runtime/tooling/q;",
        "",
        "address",
        "P",
        "([II)I",
        "X",
        "([II)Z",
        "f0",
        "V",
        "g0",
        "y",
        "([II)V",
        "U",
        "value",
        "u0",
        "([IIZ)V",
        "D",
        "q0",
        "C",
        "A",
        "m0",
        "E",
        "(I)I",
        "Y",
        "len",
        "",
        "Z",
        "([II)Ljava/util/List;",
        "c0",
        "v0",
        "([III)V",
        "d0",
        "h0",
        "w0",
        "i0",
        "Q",
        "t0",
        "",
        "indices",
        "l0",
        "([ILjava/lang/Iterable;)Ljava/util/List;",
        "R",
        "F",
        "anchor",
        "r0",
        "G",
        "key",
        "isNode",
        "hasDataKey",
        "hasData",
        "parentAnchor",
        "dataAnchor",
        "W",
        "([IIIZZZII)V",
        "p0",
        "(Z)I",
        "s0",
        "Landroidx/compose/runtime/composer/gapbuffer/e;",
        "index",
        "effectiveSize",
        "Lkotlin/Function0;",
        "block",
        "O",
        "(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/composer/gapbuffer/e;",
        "L",
        "(Ljava/util/ArrayList;II)Landroidx/compose/runtime/composer/gapbuffer/e;",
        "location",
        "k0",
        "(Ljava/util/ArrayList;II)I",
        "b0",
        "Landroidx/collection/a2;",
        "Landroidx/collection/b2;",
        "x",
        "(Landroidx/collection/a2;II)V",
        "o0",
        "()V",
        "Landroidx/compose/runtime/u7;",
        "z",
        "(Landroidx/compose/runtime/u7;)Landroidx/compose/runtime/composer/gapbuffer/n;",
        "",
        "a",
        "[J",
        "EmptyLongArray",
        "b",
        "parentAnchorPivot",
        "c",
        "Key_Offset",
        "d",
        "GroupInfo_Offset",
        "e",
        "ParentAnchor_Offset",
        "f",
        "Size_Offset",
        "g",
        "DataAnchor_Offset",
        "h",
        "Group_Fields_Size",
        "i",
        "NodeBit_Mask",
        "j",
        "NodeBit_Shift",
        "k",
        "ObjectKey_Mask",
        "l",
        "ObjectKey_Shift",
        "m",
        "Aux_Mask",
        "n",
        "Aux_Shift",
        "o",
        "Mark_Mask",
        "p",
        "Mark_Shift",
        "q",
        "ContainsMark_Mask",
        "r",
        "ContainsMark_Shift",
        "s",
        "Slots_Shift",
        "t",
        "NodeCount_Mask",
        "u",
        "MinGroupGrowthSize",
        "v",
        "MinSlotsGrowthSize",
        "w",
        "LIVE_EDIT_INVALID_KEY",
        "",
        "M",
        "(J)I",
        "firstBitSet",
        "Landroidx/compose/runtime/composer/gapbuffer/q;",
        "N",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;)I",
        "nextGroup",
        "runtime"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n4001#1:4246\n4088#1:4247\n4088#1:4248\n4001#1:4249\n4001#1:4250\n4088#1:4269\n4088#1:4270\n4088#1:4271\n1#2:4245\n1414#3:4251\n1409#3,4:4252\n1414#3:4264\n1409#3,4:4265\n97#4,2:4256\n35#4,5:4258\n99#4:4263\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n*L\n3955#1:4246\n3972#1:4247\n3982#1:4248\n3993#1:4249\n3998#1:4250\n4080#1:4269\n4081#1:4270\n4082#1:4271\n4014#1:4251\n4014#1:4252,4\n4037#1:4264\n4037#1:4265,4\n4020#1:4256,2\n4020#1:4258,5\n4020#1:4263\n*E\n"
    }
.end annotation


# static fields
.field private static final a:[J
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:I = -0x2

.field private static final c:I = 0x0

.field private static final d:I = 0x1

.field private static final e:I = 0x2

.field private static final f:I = 0x3

.field private static final g:I = 0x4

.field private static final h:I = 0x5

.field private static final i:I = 0x40000000

.field private static final j:I = 0x1e

.field private static final k:I = 0x20000000

.field private static final l:I = 0x1d

.field private static final m:I = 0x10000000

.field private static final n:I = 0x1c

.field private static final o:I = 0x8000000

.field private static final p:I = 0x1b

.field private static final q:I = 0x4000000

.field private static final r:I = 0x1a

.field private static final s:I = 0x1c

.field private static final t:I = 0x3ffffff

.field private static final u:I = 0x20

.field private static final v:I = 0x20

.field private static final w:I = -0x3


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [J

    .line 4
    sput-object v0, Landroidx/compose/runtime/composer/gapbuffer/p;->a:[J

    .line 6
    return-void
.end method

.method private static final A([II)I
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    array-length v0, p0

    .line 4
    if-lt p1, v0, :cond_0

    .line 6
    array-length p0, p0

    .line 7
    return p0

    .line 8
    :cond_0
    add-int/lit8 v0, p1, 0x4

    .line 10
    aget v0, p0, v0

    .line 12
    add-int/lit8 p1, p1, 0x1

    .line 14
    aget p0, p0, p1

    .line 16
    shr-int/lit8 p0, p0, 0x1d

    .line 18
    invoke-static {p0}, Ljava/lang/Integer;->bitCount(I)I

    .line 21
    move-result p0

    .line 22
    add-int/2addr p0, v0

    .line 23
    return p0
.end method

.method public static final B(Landroidx/compose/runtime/composer/gapbuffer/n;I)Landroidx/compose/runtime/tooling/q;
    .locals 2
    .param p0    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/o;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->x0()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, p0, p1, v1}, Landroidx/compose/runtime/composer/gapbuffer/o;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V

    .line 10
    return-object v0
.end method

.method private static final C([II)Z
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    const/4 v0, 0x1

    .line 4
    add-int/2addr p1, v0

    .line 5
    aget p0, p0, p1

    .line 7
    const/high16 p1, 0xc000000

    .line 9
    and-int/2addr p0, p1

    .line 10
    if-eqz p0, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private static final D([II)Z
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    const/4 v0, 0x1

    .line 4
    add-int/2addr p1, v0

    .line 5
    aget p0, p0, p1

    .line 7
    const/high16 p1, 0x4000000

    .line 9
    and-int/2addr p0, p1

    .line 10
    if-eqz p0, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private static final E(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->bitCount(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final F([II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x4

    .line 5
    aget p0, p0, p1

    .line 7
    return p0
.end method

.method private static final G([II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0, p1}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 5
    move-result-object p1

    .line 6
    const/4 v0, 0x5

    .line 7
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->B1(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->l0([ILjava/lang/Iterable;)Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method static synthetic H([IIILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    array-length p1, p0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->G([II)Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final I([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    aget-object v2, p0, v1

    .line 7
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method private static final J(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/ArrayList<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ljava/lang/Boolean;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    return v1

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, -0x1

    .line 29
    return p0
.end method

.method private static final K(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/ArrayList<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    :goto_0
    if-ltz v0, :cond_1

    .line 9
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/Boolean;

    .line 19
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 25
    return-object v1

    .line 26
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method private static final L(Ljava/util/ArrayList;II)Landroidx/compose/runtime/composer/gapbuffer/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;II)",
            "Landroidx/compose/runtime/composer/gapbuffer/e;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->k0(Ljava/util/ArrayList;II)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method private static final M(J)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final N(Landroidx/compose/runtime/composer/gapbuffer/q;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->u0(I)I

    .line 12
    move-result p0

    .line 13
    add-int/2addr p0, v0

    .line 14
    return p0
.end method

.method private static final O(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/composer/gapbuffer/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;II",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;)",
            "Landroidx/compose/runtime/composer/gapbuffer/e;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->k0(Ljava/util/ArrayList;II)I

    .line 4
    move-result p1

    .line 5
    if-gez p1, :cond_0

    .line 7
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 13
    add-int/lit8 p1, p1, 0x1

    .line 15
    neg-int p1, p1

    .line 16
    invoke-virtual {p0, p1, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 19
    return-object p2

    .line 20
    :cond_0
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 26
    return-object p0
.end method

.method private static final P([II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget p0, p0, p1

    .line 7
    return p0
.end method

.method private static final Q([II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x3

    .line 5
    aget p0, p0, p1

    .line 7
    return p0
.end method

.method private static final R([II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0, p1}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 5
    move-result-object p1

    .line 6
    const/4 v0, 0x5

    .line 7
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->B1(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->l0([ILjava/lang/Iterable;)Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method static synthetic S([IIILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    array-length p1, p0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->R([II)Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final T([II)Z
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    const/4 v0, 0x1

    .line 4
    add-int/2addr p1, v0

    .line 5
    aget p0, p0, p1

    .line 7
    const/high16 p1, 0x10000000

    .line 9
    and-int/2addr p0, p1

    .line 10
    if-eqz p0, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private static final U([II)Z
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    const/4 v0, 0x1

    .line 4
    add-int/2addr p1, v0

    .line 5
    aget p0, p0, p1

    .line 7
    const/high16 p1, 0x8000000

    .line 9
    and-int/2addr p0, p1

    .line 10
    if-eqz p0, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private static final V([II)Z
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    const/4 v0, 0x1

    .line 4
    add-int/2addr p1, v0

    .line 5
    aget p0, p0, p1

    .line 7
    const/high16 p1, 0x20000000

    .line 9
    and-int/2addr p0, p1

    .line 10
    if-eqz p0, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private static final W([IIIZZZII)V
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    aput p2, p0, p1

    .line 5
    add-int/lit8 p2, p1, 0x1

    .line 7
    shl-int/lit8 p3, p3, 0x1e

    .line 9
    shl-int/lit8 p4, p4, 0x1d

    .line 11
    or-int/2addr p3, p4

    .line 12
    shl-int/lit8 p4, p5, 0x1c

    .line 14
    or-int/2addr p3, p4

    .line 15
    aput p3, p0, p2

    .line 17
    add-int/lit8 p2, p1, 0x2

    .line 19
    aput p6, p0, p2

    .line 21
    add-int/lit8 p2, p1, 0x3

    .line 23
    const/4 p3, 0x0

    .line 24
    aput p3, p0, p2

    .line 26
    add-int/lit8 p1, p1, 0x4

    .line 28
    aput p7, p0, p1

    .line 30
    return-void
.end method

.method private static final X([II)Z
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    const/4 v0, 0x1

    .line 4
    add-int/2addr p1, v0

    .line 5
    aget p0, p0, p1

    .line 7
    const/high16 p1, 0x40000000    # 2.0f

    .line 9
    and-int/2addr p0, p1

    .line 10
    if-eqz p0, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method private static final Y([II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    aget p0, p0, p1

    .line 5
    return p0
.end method

.method private static final Z([II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 5
    move-result-object p1

    .line 6
    const/4 v0, 0x5

    .line 7
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->B1(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->l0([ILjava/lang/Iterable;)Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic a(Landroidx/collection/a2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->x(Landroidx/collection/a2;II)V

    .line 4
    return-void
.end method

.method static synthetic a0([IIILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    array-length p1, p0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->Z([II)Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic b([II)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->y([II)V

    .line 4
    return-void
.end method

.method private static final b0(Ljava/util/ArrayList;II)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->k0(Ljava/util/ArrayList;II)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return p0

    .line 8
    :cond_0
    add-int/lit8 p0, p0, 0x1

    .line 10
    neg-int p0, p0

    .line 11
    return p0
.end method

.method public static final synthetic c([II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->A([II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final c0([II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget p0, p0, p1

    .line 7
    const p1, 0x3ffffff

    .line 10
    and-int/2addr p0, p1

    .line 11
    return p0
.end method

.method public static final synthetic d([II)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->G([II)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d0([II)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 5
    move-result-object p1

    .line 6
    const/4 v0, 0x5

    .line 7
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->B1(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->l0([ILjava/lang/Iterable;)Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    new-instance p1, Ljava/util/ArrayList;

    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 23
    move-result v1

    .line 24
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 30
    move-result p0

    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    if-ge v1, p0, :cond_0

    .line 34
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/Number;

    .line 40
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 43
    move-result v2

    .line 44
    const v3, 0x3ffffff

    .line 47
    and-int/2addr v2, v3

    .line 48
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    move-result-object v2

    .line 52
    invoke-interface {p1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    return-object p1
.end method

.method public static final synthetic e(Ljava/util/ArrayList;II)Landroidx/compose/runtime/composer/gapbuffer/e;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->L(Ljava/util/ArrayList;II)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic e0([IIILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    array-length p1, p0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->d0([II)Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic f()[J
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/composer/gapbuffer/p;->a:[J

    .line 3
    return-object v0
.end method

.method private static final f0([II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x4

    .line 5
    aget p0, p0, p1

    .line 7
    return p0
.end method

.method public static final synthetic g(Landroidx/compose/runtime/composer/gapbuffer/q;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/composer/gapbuffer/p;->N(Landroidx/compose/runtime/composer/gapbuffer/q;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final g0([II)I
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 v0, p1, 0x4

    .line 5
    aget v0, p0, v0

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    aget p0, p0, p1

    .line 11
    shr-int/lit8 p0, p0, 0x1e

    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->bitCount(I)I

    .line 16
    move-result p0

    .line 17
    add-int/2addr p0, v0

    .line 18
    return p0
.end method

.method public static final synthetic h([II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->Q([II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final h0([II)I
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    aget p0, p0, p1

    .line 7
    return p0
.end method

.method public static final synthetic i([II)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->R([II)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final i0([II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0, p1}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 5
    move-result-object p1

    .line 6
    const/4 v0, 0x5

    .line 7
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->B1(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->l0([ILjava/lang/Iterable;)Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic j([IIIZZZII)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/runtime/composer/gapbuffer/p;->W([IIIZZZII)V

    .line 4
    return-void
.end method

.method static synthetic j0([IIILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    array-length p1, p0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->i0([II)Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic k([II)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->Z([II)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final k0(Ljava/util/ArrayList;II)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-gt v1, v0, :cond_3

    .line 10
    add-int v2, v1, v0

    .line 12
    ushr-int/lit8 v2, v2, 0x1

    .line 14
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 20
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/gapbuffer/e;->b()I

    .line 23
    move-result v3

    .line 24
    if-gez v3, :cond_0

    .line 26
    add-int/2addr v3, p2

    .line 27
    :cond_0
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 30
    move-result v3

    .line 31
    if-gez v3, :cond_1

    .line 33
    add-int/lit8 v1, v2, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    if-lez v3, :cond_2

    .line 38
    add-int/lit8 v0, v2, -0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return v2

    .line 42
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 44
    neg-int p0, v1

    .line 45
    return p0
.end method

.method public static final synthetic l(Ljava/util/ArrayList;II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->b0(Ljava/util/ArrayList;II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final l0([ILjava/lang/Iterable;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/Number;

    .line 22
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 25
    move-result v1

    .line 26
    aget v1, p0, v1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object v0
.end method

.method public static final synthetic m([II)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->d0([II)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final m0([II)I
    .locals 1

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 v0, p1, 0x4

    .line 5
    aget v0, p0, v0

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    aget p0, p0, p1

    .line 11
    shr-int/lit8 p0, p0, 0x1c

    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->bitCount(I)I

    .line 16
    move-result p0

    .line 17
    add-int/2addr p0, v0

    .line 18
    return p0
.end method

.method public static final synthetic n([II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->g0([II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final n0(Ljava/lang/String;I)Ljava/lang/String;
    .locals 12

    .prologue
    .line 1
    const/4 v4, 0x4

    .line 2
    const/4 v5, 0x0

    .line 3
    const-string v1, "androidx."

    .line 5
    const-string v2, "a."

    .line 7
    const/4 v3, 0x0

    .line 8
    move-object v0, p0

    .line 9
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 12
    move-result-object v6

    .line 13
    const/4 v10, 0x4

    .line 14
    const/4 v11, 0x0

    .line 15
    const-string v7, "compose."

    .line 17
    const-string v8, "c."

    .line 19
    const/4 v9, 0x0

    .line 20
    invoke-static/range {v6 .. v11}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    const-string v1, "runtime."

    .line 26
    const-string v2, "r."

    .line 28
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 31
    move-result-object v6

    .line 32
    const-string v7, "internal."

    .line 34
    const-string v8, "\u03b9."

    .line 36
    invoke-static/range {v6 .. v11}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    const-string v1, "ui."

    .line 42
    const-string v2, "u."

    .line 44
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 47
    move-result-object v6

    .line 48
    const-string v7, "Modifier"

    .line 50
    const-string v8, "\u03bc"

    .line 52
    invoke-static/range {v6 .. v11}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    const-string v1, "material."

    .line 58
    const-string v2, "m."

    .line 60
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 63
    move-result-object v6

    .line 64
    const-string v7, "Function"

    .line 66
    const-string v8, "\u03bb"

    .line 68
    invoke-static/range {v6 .. v11}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 71
    move-result-object v0

    .line 72
    const-string v1, "OpaqueKey"

    .line 74
    const-string v2, "\u03ba"

    .line 76
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 79
    move-result-object v6

    .line 80
    const-string v7, "MutableState"

    .line 82
    const-string v8, "\u03c3"

    .line 84
    invoke-static/range {v6 .. v11}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 87
    move-result-object p0

    .line 88
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 91
    move-result v0

    .line 92
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 95
    move-result p1

    .line 96
    const/4 v0, 0x0

    .line 97
    invoke-virtual {p0, v0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 100
    move-result-object p0

    .line 101
    const-string p1, "substring(...)"

    .line 103
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    return-object p0
.end method

.method public static final synthetic o([II)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->i0([II)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final o0()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 3
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 6
    throw v0
.end method

.method public static final synthetic p(Ljava/util/ArrayList;II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->k0(Ljava/util/ArrayList;II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final p0(Z)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method public static final synthetic q([II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->m0([II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final q0([IIZ)V
    .locals 2

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget v0, p0, p1

    .line 7
    const v1, -0x4000001

    .line 10
    and-int/2addr v0, v1

    .line 11
    shl-int/lit8 p2, p2, 0x1a

    .line 13
    or-int/2addr p2, v0

    .line 14
    aput p2, p0, p1

    .line 16
    return-void
.end method

.method public static final synthetic r(Ljava/lang/String;I)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->n0(Ljava/lang/String;I)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final r0([III)V
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x4

    .line 5
    aput p2, p0, p1

    .line 7
    return-void
.end method

.method public static final synthetic s([IIZ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->q0([IIZ)V

    .line 4
    return-void
.end method

.method private static final s0([III)V
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    aput p2, p0, p1

    .line 5
    return-void
.end method

.method public static final synthetic t([III)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->s0([III)V

    .line 4
    return-void
.end method

.method private static final t0([III)V
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x3

    .line 5
    aput p2, p0, p1

    .line 7
    return-void
.end method

.method public static final synthetic u([III)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->t0([III)V

    .line 4
    return-void
.end method

.method private static final u0([IIZ)V
    .locals 2

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget v0, p0, p1

    .line 7
    const v1, -0x8000001

    .line 10
    and-int/2addr v0, v1

    .line 11
    shl-int/lit8 p2, p2, 0x1b

    .line 13
    or-int/2addr p2, v0

    .line 14
    aput p2, p0, p1

    .line 16
    return-void
.end method

.method public static final synthetic v([IIZ)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->u0([IIZ)V

    .line 4
    return-void
.end method

.method private static final v0([III)V
    .locals 2

    .prologue
    .line 1
    if-ltz p2, :cond_0

    .line 3
    const v0, 0x3ffffff

    .line 6
    :cond_0
    mul-int/lit8 p1, p1, 0x5

    .line 8
    add-int/lit8 p1, p1, 0x1

    .line 10
    aget v0, p0, p1

    .line 12
    const/high16 v1, -0x4000000

    .line 14
    and-int/2addr v0, v1

    .line 15
    or-int/2addr p2, v0

    .line 16
    aput p2, p0, p1

    .line 18
    return-void
.end method

.method public static final synthetic w([III)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->v0([III)V

    .line 4
    return-void
.end method

.method private static final w0([III)V
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 5
    aput p2, p0, p1

    .line 7
    return-void
.end method

.method private static final x(Landroidx/collection/a2;II)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/a2<",
            "Landroidx/collection/b2;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/collection/b2;

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance v0, Landroidx/collection/b2;

    .line 11
    const/4 v1, 0x1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 17
    invoke-virtual {p0, p1, v0}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 20
    :cond_0
    invoke-virtual {v0, p2}, Landroidx/collection/b2;->G(I)Z

    .line 23
    return-void
.end method

.method private static final y([II)V
    .locals 2

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 5
    aget v0, p0, p1

    .line 7
    const/high16 v1, 0x10000000

    .line 9
    or-int/2addr v0, v1

    .line 10
    aput v0, p0, p1

    .line 12
    return-void
.end method

.method public static final z(Landroidx/compose/runtime/u7;)Landroidx/compose/runtime/composer/gapbuffer/n;
    .locals 1
    .param p0    # Landroidx/compose/runtime/u7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    if-eqz p0, :cond_1

    .line 11
    return-object p0

    .line 12
    :cond_1
    const-string p0, "Inconsistent composition"

    .line 14
    invoke-static {p0}, Landroidx/compose/runtime/o0;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 17
    move-result-object p0

    .line 18
    throw p0
.end method
