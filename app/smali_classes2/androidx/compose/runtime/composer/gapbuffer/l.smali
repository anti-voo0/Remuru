.class public final Landroidx/compose/runtime/composer/gapbuffer/l;
.super Ljava/lang/Object;
.source "SlotTable.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotReader\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,4244:1\n4024#2:4245\n3944#2:4246\n3944#2:4247\n4010#2:4248\n4010#2:4249\n3944#2:4250\n4055#2:4251\n4004#2:4252\n4004#2:4253\n3950#2:4254\n3950#2:4255\n4004#2:4256\n3967#2:4257\n3976#2:4258\n4010#2:4259\n4024#2:4264\n4055#2:4265\n4055#2:4266\n4024#2:4271\n4055#2:4276\n3944#2:4277\n3944#2:4286\n4010#2:4287\n4024#2:4296\n4024#2:4305\n4055#2:4306\n4004#2:4307\n3944#2:4308\n4010#2:4309\n4100#2,6:4310\n3944#2:4316\n3947#2:4317\n3959#2:4318\n3950#2:4319\n34#3,4:4260\n34#3,4:4267\n34#3,4:4272\n34#3,4:4278\n1395#4,4:4282\n1395#4,4:4288\n1395#4,4:4292\n1395#4,4:4297\n1395#4,4:4301\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotReader\n*L\n999#1:4245\n1003#1:4246\n1006#1:4247\n1013#1:4248\n1016#1:4249\n1019#1:4250\n1043#1:4251\n1058#1:4252\n1062#1:4253\n1072#1:4254\n1075#1:4255\n1096#1:4256\n1099#1:4257\n1105#1:4258\n1109#1:4259\n1119#1:4264\n1128#1:4265\n1145#1:4266\n1197#1:4271\n1215#1:4276\n1222#1:4277\n1230#1:4286\n1230#1:4287\n1247#1:4296\n1277#1:4305\n1288#1:4306\n1305#1:4307\n1308#1:4308\n1308#1:4309\n1322#1:4310,6\n1325#1:4316\n1326#1:4317\n1330#1:4318\n1335#1:4319\n1118#1:4260,4\n1178#1:4267,4\n1197#1:4272,4\n1222#1:4278,4\n1229#1:4282,4\n1237#1:4288,4\n1245#1:4292,4\n1262#1:4297,4\n1274#1:4301,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0010\u0011\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008*\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u001d\u0010\u000c\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u000eJ\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u000eJ\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u000eJ\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u0011J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u0014J\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008!\u0010\u0011J\u0015\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\"\u0010\u0011J\u0015\u0010#\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008#\u0010\u000eJ\u0017\u0010$\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008$\u0010\u0014J\u0017\u0010%\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008%\u0010\u0014J\u001f\u0010&\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008(\u0010)J\r\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008+\u0010,J\r\u0010-\u001a\u00020*\u00a2\u0006\u0004\u0008-\u0010,J\r\u0010.\u001a\u00020*\u00a2\u0006\u0004\u0008.\u0010,J\r\u0010/\u001a\u00020*\u00a2\u0006\u0004\u0008/\u0010,J\r\u00100\u001a\u00020*\u00a2\u0006\u0004\u00080\u0010,J\r\u00101\u001a\u00020\u0007\u00a2\u0006\u0004\u00081\u00102J\r\u00103\u001a\u00020*\u00a2\u0006\u0004\u00083\u0010,J\u0015\u00104\u001a\u00020*2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u00084\u00105J\u0015\u00106\u001a\u00020*2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u00086\u00105J\r\u00107\u001a\u00020*\u00a2\u0006\u0004\u00087\u0010,J\u0013\u0010:\u001a\u0008\u0012\u0004\u0012\u00020908\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u0017\u0010?\u001a\u00020\u001d2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008?\u0010@R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008?\u0010A\u001a\u0004\u0008B\u0010CR\u0014\u0010F\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0014\u0010G\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010&R\u001e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010IR\u0014\u0010K\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010&R6\u0010P\u001a\"\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020M\u0018\u00010Lj\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020M\u0018\u0001`N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010OR$\u0010T\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008-\u00104\u001a\u0004\u0008R\u0010SR\"\u0010W\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00087\u0010&\u001a\u0004\u0008U\u00102\"\u0004\u0008V\u00105R$\u0010Y\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u00078\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008:\u0010&\u001a\u0004\u0008X\u00102R$\u0010[\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u00078\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008$\u0010&\u001a\u0004\u0008Z\u00102R\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010]R\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010&R\u0016\u0010`\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010&R\u0016\u0010b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010&R$\u0010e\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008c\u00104\u001a\u0004\u0008d\u0010SR\u0011\u0010g\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008f\u00102R\u0011\u0010i\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008h\u00102R\u0011\u0010k\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010SR\u0011\u0010m\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008l\u00102R\u0011\u0010o\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010SR\u0011\u0010q\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008p\u0010SR\u0011\u0010s\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008r\u00102R\u0011\u0010t\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008c\u00102R\u0011\u0010v\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008u\u00102R\u0011\u0010x\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008w\u00102R\u0011\u0010z\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008y\u0010SR\u0013\u0010|\u001a\u0004\u0018\u00010\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008{\u0010)R\u0013\u0010}\u001a\u0004\u0018\u00010\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008a\u0010)R\u0013\u0010\u007f\u001a\u0004\u0018\u00010\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010)R\u0013\u0010\u0081\u0001\u001a\u00020\u00078F\u00a2\u0006\u0007\u001a\u0005\u0008\u0080\u0001\u00102R\u0013\u0010\u0083\u0001\u001a\u00020\u00078F\u00a2\u0006\u0007\u001a\u0005\u0008\u0082\u0001\u00102R\u0013\u0010\u0085\u0001\u001a\u00020\u00078F\u00a2\u0006\u0007\u001a\u0005\u0008\u0084\u0001\u00102\u00a8\u0006\u0086\u0001"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/l;",
        "",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "table",
        "<init>",
        "(Landroidx/compose/runtime/composer/gapbuffer/n;)V",
        "",
        "",
        "index",
        "U",
        "([II)Ljava/lang/Object;",
        "c",
        "W",
        "X",
        "(I)I",
        "",
        "R",
        "(I)Z",
        "V",
        "T",
        "(I)Ljava/lang/Object;",
        "M",
        "group",
        "e0",
        "G",
        "J",
        "O",
        "L",
        "F",
        "Landroidx/compose/runtime/composer/gapbuffer/e;",
        "anchor",
        "K",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;)I",
        "N",
        "f",
        "Y",
        "j",
        "H",
        "I",
        "(II)Ljava/lang/Object;",
        "S",
        "()Ljava/lang/Object;",
        "",
        "d",
        "()V",
        "g",
        "e",
        "f0",
        "g0",
        "c0",
        "()I",
        "d0",
        "Z",
        "(I)V",
        "a0",
        "h",
        "",
        "Landroidx/compose/runtime/composer/gapbuffer/i;",
        "i",
        "()Ljava/util/List;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "(I)Landroidx/compose/runtime/composer/gapbuffer/e;",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "E",
        "()Landroidx/compose/runtime/composer/gapbuffer/n;",
        "b",
        "[I",
        "groups",
        "groupsSize",
        "",
        "[Ljava/lang/Object;",
        "slots",
        "slotsSize",
        "Ljava/util/HashMap;",
        "Landroidx/compose/runtime/composer/gapbuffer/g;",
        "Lkotlin/collections/HashMap;",
        "Ljava/util/HashMap;",
        "sourceInformationMap",
        "value",
        "k",
        "()Z",
        "closed",
        "m",
        "b0",
        "currentGroup",
        "l",
        "currentEnd",
        "z",
        "parent",
        "Landroidx/compose/runtime/a3;",
        "Landroidx/compose/runtime/a3;",
        "currentSlotStack",
        "emptyCount",
        "currentSlot",
        "n",
        "currentSlotEnd",
        "o",
        "v",
        "hadNext",
        "C",
        "size",
        "D",
        "slot",
        "Q",
        "isNode",
        "y",
        "nodeCount",
        "P",
        "isGroupEnd",
        "x",
        "inEmpty",
        "s",
        "groupSize",
        "groupEnd",
        "p",
        "groupKey",
        "u",
        "groupSlotIndex",
        "w",
        "hasObjectKey",
        "r",
        "groupObjectKey",
        "groupAux",
        "q",
        "groupNode",
        "A",
        "parentNodes",
        "B",
        "remainingSlots",
        "t",
        "groupSlotCount",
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
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotReader\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,4244:1\n4024#2:4245\n3944#2:4246\n3944#2:4247\n4010#2:4248\n4010#2:4249\n3944#2:4250\n4055#2:4251\n4004#2:4252\n4004#2:4253\n3950#2:4254\n3950#2:4255\n4004#2:4256\n3967#2:4257\n3976#2:4258\n4010#2:4259\n4024#2:4264\n4055#2:4265\n4055#2:4266\n4024#2:4271\n4055#2:4276\n3944#2:4277\n3944#2:4286\n4010#2:4287\n4024#2:4296\n4024#2:4305\n4055#2:4306\n4004#2:4307\n3944#2:4308\n4010#2:4309\n4100#2,6:4310\n3944#2:4316\n3947#2:4317\n3959#2:4318\n3950#2:4319\n34#3,4:4260\n34#3,4:4267\n34#3,4:4272\n34#3,4:4278\n1395#4,4:4282\n1395#4,4:4288\n1395#4,4:4292\n1395#4,4:4297\n1395#4,4:4301\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotReader\n*L\n999#1:4245\n1003#1:4246\n1006#1:4247\n1013#1:4248\n1016#1:4249\n1019#1:4250\n1043#1:4251\n1058#1:4252\n1062#1:4253\n1072#1:4254\n1075#1:4255\n1096#1:4256\n1099#1:4257\n1105#1:4258\n1109#1:4259\n1119#1:4264\n1128#1:4265\n1145#1:4266\n1197#1:4271\n1215#1:4276\n1222#1:4277\n1230#1:4286\n1230#1:4287\n1247#1:4296\n1277#1:4305\n1288#1:4306\n1305#1:4307\n1308#1:4308\n1308#1:4309\n1322#1:4310,6\n1325#1:4316\n1326#1:4317\n1330#1:4318\n1335#1:4319\n1118#1:4260,4\n1178#1:4267,4\n1197#1:4272,4\n1222#1:4278,4\n1229#1:4282,4\n1237#1:4288,4\n1245#1:4292,4\n1262#1:4297,4\n1274#1:4301,4\n*E\n"
    }
.end annotation


# static fields
.field public static final p:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/composer/gapbuffer/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I

.field private d:[Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:I

.field private f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Z

.field private h:I

.field private i:I

.field private j:I

.field private final k:Landroidx/compose/runtime/a3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:I

.field private m:I

.field private n:I

.field private o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/n;)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 6
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 12
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->u0()I

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 18
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->v0()[Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    iput-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 24
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->q()I

    .line 27
    move-result p1

    .line 28
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->e:I

    .line 30
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 32
    const/4 p1, -0x1

    .line 33
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 35
    new-instance p1, Landroidx/compose/runtime/a3;

    .line 37
    invoke-direct {p1}, Landroidx/compose/runtime/a3;-><init>()V

    .line 40
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->k:Landroidx/compose/runtime/a3;

    .line 42
    return-void
.end method

.method private final U([II)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    mul-int/lit8 p2, p2, 0x5

    .line 3
    add-int/lit8 v0, p2, 0x1

    .line 5
    aget v0, p1, v0

    .line 7
    const/high16 v1, 0x40000000    # 2.0f

    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 14
    add-int/lit8 p2, p2, 0x4

    .line 16
    aget p1, p1, p2

    .line 18
    aget-object p1, v0, p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 23
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method private final W([II)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    mul-int/lit8 v0, p2, 0x5

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    aget v0, p1, v0

    .line 7
    const/high16 v1, 0x20000000

    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 14
    invoke-static {p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->n([II)I

    .line 17
    move-result p1

    .line 18
    aget-object p1, v0, p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public static synthetic b(Landroidx/compose/runtime/composer/gapbuffer/l;IILjava/lang/Object;)Landroidx/compose/runtime/composer/gapbuffer/e;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->a(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final c([II)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    mul-int/lit8 v0, p2, 0x5

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    aget v0, p1, v0

    .line 7
    const/high16 v1, 0x10000000

    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 14
    invoke-static {p1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->c([II)I

    .line 17
    move-result p1

    .line 18
    aget-object p1, v0, p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 23
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method


# virtual methods
.method public final A()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 3
    if-ltz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 7
    mul-int/lit8 v0, v0, 0x5

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 11
    aget v0, v1, v0

    .line 13
    const v1, 0x3ffffff

    .line 16
    and-int/2addr v0, v1

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public final B()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final C()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 3
    return v0
.end method

.method public final D()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 7
    invoke-static {v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 10
    move-result v1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public final E()Landroidx/compose/runtime/composer/gapbuffer/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    return-object v0
.end method

.method public final F(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    invoke-direct {p0, v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->c([II)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final G(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p1

    .line 8
    return v0
.end method

.method public final H(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    invoke-virtual {p0, v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->I(II)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final I(II)Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 11
    if-ge p1, v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 15
    mul-int/lit8 p1, p1, 0x5

    .line 17
    add-int/lit8 p1, p1, 0x4

    .line 19
    aget p1, v1, p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->e:I

    .line 24
    :goto_0
    add-int/2addr v0, p2

    .line 25
    if-ge v0, p1, :cond_1

    .line 27
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 29
    aget-object p1, p1, v0

    .line 31
    return-object p1

    .line 32
    :cond_1
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 34
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public final J(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 p1, p1, 0x5

    .line 5
    aget p1, v0, p1

    .line 7
    return p1
.end method

.method public final K(Landroidx/compose/runtime/composer/gapbuffer/e;)I
    .locals 2
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/e;->a()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 9
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 11
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 14
    move-result p1

    .line 15
    mul-int/lit8 p1, p1, 0x5

    .line 17
    aget p1, v0, p1

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final L(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    invoke-direct {p0, v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->W([II)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final M(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final N(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 p1, p1, 0x5

    .line 5
    const/4 v1, 0x1

    .line 6
    add-int/2addr p1, v1

    .line 7
    aget p1, v0, p1

    .line 9
    const/high16 v0, 0x8000000

    .line 11
    and-int/2addr p1, v0

    .line 12
    if-eqz p1, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final O(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 p1, p1, 0x5

    .line 5
    const/4 v1, 0x1

    .line 6
    add-int/2addr p1, v1

    .line 7
    aget p1, v0, p1

    .line 9
    const/high16 v0, 0x20000000

    .line 11
    and-int/2addr p1, v0

    .line 12
    if-eqz p1, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final P()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->x()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 9
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 11
    if-ne v0, v1, :cond_0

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

.method public final Q()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 5
    mul-int/lit8 v1, v1, 0x5

    .line 7
    const/4 v2, 0x1

    .line 8
    add-int/2addr v1, v2

    .line 9
    aget v0, v0, v1

    .line 11
    const/high16 v1, 0x40000000    # 2.0f

    .line 13
    and-int/2addr v0, v1

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return v2

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final R(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 p1, p1, 0x5

    .line 5
    const/4 v1, 0x1

    .line 6
    add-int/2addr p1, v1

    .line 7
    aget p1, v0, p1

    .line 9
    const/high16 v0, 0x40000000    # 2.0f

    .line 11
    and-int/2addr p1, v0

    .line 12
    if-eqz p1, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final S()Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    if-gtz v0, :cond_1

    .line 5
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 9
    if-lt v0, v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->o:Z

    .line 15
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 17
    add-int/lit8 v2, v0, 0x1

    .line 19
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 21
    aget-object v0, v1, v0

    .line 23
    return-object v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->o:Z

    .line 27
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public final T(I)Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 v1, p1, 0x5

    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 7
    aget v1, v0, v1

    .line 9
    const/high16 v2, 0x40000000    # 2.0f

    .line 11
    and-int/2addr v1, v2

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-direct {p0, v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->U([II)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public final V(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 p1, p1, 0x5

    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 7
    aget p1, v0, p1

    .line 9
    const v0, 0x3ffffff

    .line 12
    and-int/2addr p1, v0

    .line 13
    return p1
.end method

.method public final X(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 p1, p1, 0x5

    .line 5
    add-int/lit8 p1, p1, 0x2

    .line 7
    aget p1, v0, p1

    .line 9
    return p1
.end method

.method public final Y(I)I
    .locals 2

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 5
    if-ge p1, v0, :cond_0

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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    const-string v1, "Invalid group index "

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 31
    mul-int/lit8 p1, p1, 0x5

    .line 33
    add-int/lit8 p1, p1, 0x2

    .line 35
    aget p1, v0, p1

    .line 37
    return p1
.end method

.method public final Z(I)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v0, v1

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    const-string v0, "Cannot reposition while in an empty region"

    .line 13
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 16
    :cond_1
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 18
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 20
    if-ge p1, v0, :cond_2

    .line 22
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 24
    mul-int/lit8 p1, p1, 0x5

    .line 26
    add-int/lit8 p1, p1, 0x2

    .line 28
    aget p1, v2, p1

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 p1, -0x1

    .line 32
    :goto_1
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 34
    if-eq p1, v2, :cond_4

    .line 36
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 38
    if-gez p1, :cond_3

    .line 40
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 42
    goto :goto_2

    .line 43
    :cond_3
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 45
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 48
    move-result v0

    .line 49
    add-int/2addr v0, p1

    .line 50
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 52
    :goto_2
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 54
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 56
    :cond_4
    return-void
.end method

.method public final a(I)Landroidx/compose/runtime/composer/gapbuffer/e;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->q0()Ljava/util/ArrayList;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 9
    invoke-static {v0, p1, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->p(Ljava/util/ArrayList;II)I

    .line 12
    move-result v1

    .line 13
    if-gez v1, :cond_0

    .line 15
    new-instance v2, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 17
    invoke-direct {v2, p1}, Landroidx/compose/runtime/composer/gapbuffer/e;-><init>(I)V

    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 22
    neg-int p1, v1

    .line 23
    invoke-virtual {v0, p1, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 26
    return-object v2

    .line 27
    :cond_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 33
    return-object p1
.end method

.method public final a0(I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p1

    .line 8
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 10
    const/4 v2, 0x0

    .line 11
    if-lt v1, p1, :cond_0

    .line 13
    if-gt v1, v0, :cond_0

    .line 15
    const/4 v3, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v3, v2

    .line 18
    :goto_0
    if-nez v3, :cond_1

    .line 20
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    const-string v4, "Index "

    .line 24
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    const-string v4, " is not a parent of "

    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 45
    :cond_1
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 47
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 49
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 51
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 53
    return-void
.end method

.method public final b0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    return-void
.end method

.method public final c0()I
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    const-string v0, "Cannot skip while in an empty region"

    .line 13
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 16
    :cond_1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 18
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 20
    mul-int/lit8 v3, v2, 0x5

    .line 22
    add-int/2addr v3, v1

    .line 23
    aget v3, v0, v3

    .line 25
    const/high16 v4, 0x40000000    # 2.0f

    .line 27
    and-int/2addr v3, v4

    .line 28
    if-eqz v3, :cond_2

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    mul-int/lit8 v3, v2, 0x5

    .line 33
    add-int/2addr v3, v1

    .line 34
    aget v1, v0, v3

    .line 36
    const v3, 0x3ffffff

    .line 39
    and-int/2addr v1, v3

    .line 40
    :goto_1
    invoke-static {v0, v2}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 43
    move-result v0

    .line 44
    add-int/2addr v0, v2

    .line 45
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 47
    return v1
.end method

.method public final d()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 7
    return-void
.end method

.method public final d0()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v0, v1

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 11
    const-string v0, "Cannot skip the enclosing group while in an empty region"

    .line 13
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 16
    :cond_1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 18
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 20
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 22
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 24
    return-void
.end method

.method public final e()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->g:Z

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 6
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->f:Ljava/util/HashMap;

    .line 8
    invoke-virtual {v0, p0, v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->c0(Landroidx/compose/runtime/composer/gapbuffer/l;Ljava/util/HashMap;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    new-array v0, v0, [Ljava/lang/Object;

    .line 14
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public final e0(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 11
    if-ge p1, v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 15
    mul-int/lit8 p1, p1, 0x5

    .line 17
    add-int/lit8 p1, p1, 0x4

    .line 19
    aget p1, v1, p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->e:I

    .line 24
    :goto_0
    sub-int/2addr p1, v0

    .line 25
    return p1
.end method

.method public final f(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    mul-int/lit8 p1, p1, 0x5

    .line 5
    const/4 v1, 0x1

    .line 6
    add-int/2addr p1, v1

    .line 7
    aget p1, v0, p1

    .line 9
    const/high16 v0, 0x4000000

    .line 11
    and-int/2addr p1, v0

    .line 12
    if-eqz p1, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final f0()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    if-gtz v0, :cond_5

    .line 5
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 9
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 11
    mul-int/lit8 v3, v1, 0x5

    .line 13
    add-int/lit8 v3, v3, 0x2

    .line 15
    aget v2, v2, v3

    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v2, v0, :cond_0

    .line 20
    move v2, v3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-nez v2, :cond_1

    .line 25
    const-string v2, "Invalid slot table detected"

    .line 27
    invoke-static {v2}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 30
    :cond_1
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->f:Ljava/util/HashMap;

    .line 32
    if-eqz v2, :cond_2

    .line 34
    invoke-virtual {p0, v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->a(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 44
    if-eqz v0, :cond_2

    .line 46
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 48
    invoke-virtual {v0, v2, v1}, Landroidx/compose/runtime/composer/gapbuffer/g;->m(Landroidx/compose/runtime/composer/gapbuffer/n;I)V

    .line 51
    :cond_2
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->k:Landroidx/compose/runtime/a3;

    .line 53
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 55
    iget v4, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 57
    if-nez v2, :cond_3

    .line 59
    if-nez v4, :cond_3

    .line 61
    const/4 v2, -0x1

    .line 62
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/a3;->l(I)V

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/a3;->l(I)V

    .line 69
    :goto_1
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 71
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 73
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 76
    move-result v0

    .line 77
    add-int/2addr v0, v1

    .line 78
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 80
    add-int/lit8 v0, v1, 0x1

    .line 82
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 84
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 86
    invoke-static {v2, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 89
    move-result v2

    .line 90
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 92
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 94
    sub-int/2addr v2, v3

    .line 95
    if-lt v1, v2, :cond_4

    .line 97
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->e:I

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 102
    mul-int/lit8 v0, v0, 0x5

    .line 104
    add-int/lit8 v0, v0, 0x4

    .line 106
    aget v0, v1, v0

    .line 108
    :goto_2
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 110
    :cond_5
    return-void
.end method

.method public final g()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    if-lez v0, :cond_0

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
    const-string v0, "Unbalanced begin/end empty"

    .line 12
    invoke-static {v0}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 15
    :cond_1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 19
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 21
    return-void
.end method

.method public final g0()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    if-gtz v0, :cond_2

    .line 5
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 9
    mul-int/lit8 v1, v1, 0x5

    .line 11
    const/4 v2, 0x1

    .line 12
    add-int/2addr v1, v2

    .line 13
    aget v0, v0, v1

    .line 15
    const/high16 v1, 0x40000000    # 2.0f

    .line 17
    and-int/2addr v0, v1

    .line 18
    if-eqz v0, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-nez v2, :cond_1

    .line 24
    const-string v0, "Expected a node group"

    .line 26
    invoke-static {v0}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->f0()V

    .line 32
    :cond_2
    return-void
.end method

.method public final h()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    if-nez v0, :cond_5

    .line 5
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    move v0, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v2

    .line 16
    :goto_0
    if-nez v0, :cond_1

    .line 18
    const-string v0, "endGroup() not called at the end of a group"

    .line 20
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 25
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 27
    mul-int/lit8 v1, v1, 0x5

    .line 29
    add-int/lit8 v1, v1, 0x2

    .line 31
    aget v1, v0, v1

    .line 33
    iput v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 35
    if-gez v1, :cond_2

    .line 37
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 43
    move-result v0

    .line 44
    add-int/2addr v0, v1

    .line 45
    :goto_1
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 47
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->k:Landroidx/compose/runtime/a3;

    .line 49
    invoke-virtual {v0}, Landroidx/compose/runtime/a3;->j()I

    .line 52
    move-result v0

    .line 53
    if-gez v0, :cond_3

    .line 55
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 57
    iput v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 59
    return-void

    .line 60
    :cond_3
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 62
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 64
    sub-int/2addr v0, v3

    .line 65
    if-lt v1, v0, :cond_4

    .line 67
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->e:I

    .line 69
    goto :goto_2

    .line 70
    :cond_4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 72
    add-int/2addr v1, v3

    .line 73
    mul-int/lit8 v1, v1, 0x5

    .line 75
    add-int/lit8 v1, v1, 0x4

    .line 77
    aget v0, v0, v1

    .line 79
    :goto_2
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 81
    :cond_5
    return-void
.end method

.method public final i()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/composer/gapbuffer/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 8
    if-lez v1, :cond_0

    .line 10
    goto :goto_2

    .line 11
    :cond_0
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 13
    const/4 v2, 0x0

    .line 14
    move v6, v1

    .line 15
    :goto_0
    move v8, v2

    .line 16
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 18
    if-ge v6, v1, :cond_2

    .line 20
    new-instance v3, Landroidx/compose/runtime/composer/gapbuffer/i;

    .line 22
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 24
    mul-int/lit8 v2, v6, 0x5

    .line 26
    aget v4, v1, v2

    .line 28
    invoke-direct {p0, v1, v6}, Landroidx/compose/runtime/composer/gapbuffer/l;->W([II)Ljava/lang/Object;

    .line 31
    move-result-object v5

    .line 32
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 34
    const/4 v7, 0x1

    .line 35
    add-int/2addr v2, v7

    .line 36
    aget v1, v1, v2

    .line 38
    const/high16 v2, 0x40000000    # 2.0f

    .line 40
    and-int/2addr v2, v1

    .line 41
    if-eqz v2, :cond_1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const v2, 0x3ffffff

    .line 47
    and-int v7, v1, v2

    .line 49
    :goto_1
    add-int/lit8 v2, v8, 0x1

    .line 51
    invoke-direct/range {v3 .. v8}, Landroidx/compose/runtime/composer/gapbuffer/i;-><init>(ILjava/lang/Object;III)V

    .line 54
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 59
    invoke-static {v1, v6}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 62
    move-result v1

    .line 63
    add-int/2addr v6, v1

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    :goto_2
    return-object v0
.end method

.method public final j(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iget p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->n:I

    .line 6
    if-ge v0, p1, :cond_0

    .line 8
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->d:[Ljava/lang/Object;

    .line 10
    aget-object p1, p1, v0

    .line 12
    return-object p1

    .line 13
    :cond_0
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 15
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->g:Z

    .line 3
    return v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 3
    return v0
.end method

.method public final m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    return v0
.end method

.method public final n()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 9
    invoke-direct {p0, v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->c([II)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 3
    return v0
.end method

.method public final p()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 9
    mul-int/lit8 v0, v0, 0x5

    .line 11
    aget v0, v1, v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public final q()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 9
    invoke-direct {p0, v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->U([II)Ljava/lang/Object;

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

.method public final r()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 9
    invoke-direct {p0, v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->W([II)Ljava/lang/Object;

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

.method public final s()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final t()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 5
    invoke-static {v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 8
    move-result v1

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 11
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->c:I

    .line 13
    if-ge v0, v2, :cond_0

    .line 15
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 17
    mul-int/lit8 v0, v0, 0x5

    .line 19
    add-int/lit8 v0, v0, 0x4

    .line 21
    aget v0, v2, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->e:I

    .line 26
    :goto_0
    sub-int/2addr v0, v1

    .line 27
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "SlotReader(current="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", key="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->p()I

    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, ", parent="

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    const-string v1, ", end="

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 42
    const/16 v2, 0x29

    .line 44
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method

.method public final u()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->m:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 7
    invoke-static {v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 10
    move-result v1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public final v()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->o:Z

    .line 3
    return v0
.end method

.method public final w()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->i:I

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 9
    mul-int/lit8 v0, v0, 0x5

    .line 11
    const/4 v2, 0x1

    .line 12
    add-int/2addr v0, v2

    .line 13
    aget v0, v1, v0

    .line 15
    const/high16 v1, 0x20000000

    .line 17
    and-int/2addr v0, v1

    .line 18
    if-eqz v0, :cond_0

    .line 20
    return v2

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->l:I

    .line 3
    if-lez v0, :cond_0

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

.method public final y()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->h:I

    .line 5
    mul-int/lit8 v1, v1, 0x5

    .line 7
    add-int/lit8 v1, v1, 0x1

    .line 9
    aget v0, v0, v1

    .line 11
    const v1, 0x3ffffff

    .line 14
    and-int/2addr v0, v1

    .line 15
    return v0
.end method

.method public final z()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/l;->j:I

    .line 3
    return v0
.end method
