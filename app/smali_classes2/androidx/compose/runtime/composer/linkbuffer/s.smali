.class public final Landroidx/compose/runtime/composer/linkbuffer/s;
.super Ljava/lang/Object;
.source "SlotTableAddresSpace.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTableAddresSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 2 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 3 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1132:1\n958#1:1133\n958#1:1137\n958#1:1139\n980#1,2:1141\n968#1,2:1143\n968#1,2:1145\n976#1,2:1147\n955#1:1150\n949#1:1151\n949#1:1152\n968#1,2:1153\n976#1,2:1155\n964#1,2:1157\n972#1,2:1159\n968#1,2:1161\n976#1,2:1163\n980#1,2:1165\n996#1,2:1167\n949#1:1169\n949#1:1170\n952#1:1178\n958#1:1181\n961#1:1183\n1077#1:1184\n946#1:1186\n952#1:1188\n114#2:1134\n124#2:1136\n124#2:1138\n133#2:1140\n169#2:1185\n529#3:1135\n529#3:1182\n1#4:1149\n530#5,7:1171\n537#5,2:1179\n539#5:1187\n541#5:1189\n542#5:1194\n1395#6,4:1190\n*S KotlinDebug\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n984#1:1133\n987#1:1137\n990#1:1139\n991#1:1141,2\n1006#1:1143,2\n1015#1:1145,2\n1016#1:1147,2\n1042#1:1150\n1044#1:1151\n1046#1:1152\n1046#1:1153,2\n1049#1:1155,2\n1053#1:1157,2\n1054#1:1159,2\n1055#1:1161,2\n1056#1:1163,2\n1057#1:1165,2\n1058#1:1167,2\n1063#1:1169\n1068#1:1170\n1098#1:1178\n1099#1:1181\n1103#1:1183\n1103#1:1184\n1107#1:1186\n1098#1:1188\n984#1:1134\n984#1:1136\n987#1:1138\n990#1:1140\n1103#1:1185\n984#1:1135\n1101#1:1182\n1098#1:1171,7\n1098#1:1179,2\n1098#1:1187\n1098#1:1189\n1098#1:1194\n1098#1:1190,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0010\u0015\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008#\u001a \u0010\u0004\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a \u0010\u0006\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a \u0010\u0007\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0007\u0010\u0005\u001a \u0010\u0008\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0008\u0010\u0005\u001a \u0010\t\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\t\u0010\u0005\u001a \u0010\n\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\n\u0010\u0005\u001a(\u0010\r\u001a\u00020\u000c*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a(\u0010\u000f\u001a\u00020\u000c*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u000e\u001a(\u0010\u0010\u001a\u00020\u000c*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u000e\u001a(\u0010\u0011\u001a\u00020\u000c*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u000e\u001a(\u0010\u0012\u001a\u00020\u000c*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u000e\u001a \u0010\u0013\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0005\u001a \u0010\u0014\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0080\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0005\u001a(\u0010\u0015\u001a\u00020\u0001*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a(\u0010\u0017\u001a\u00020\u000c*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u000e\u001a4\u0010\u001d\u001a\u00020\u000c*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\n\u0010\u001b\u001a\u00060\u0001j\u0002`\u001a2\n\u0010\u001c\u001a\u00060\u0001j\u0002`\u001aH\u0082\u0008\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008 \u0010!\u001a\u001d\u0010#\u001a\u00020\u000c*\u0004\u0018\u00010\u00002\u0006\u0010\"\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008#\u0010$\u001a\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u001f\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008%\u0010&\u001a9\u0010+\u001a\u00060\u0001j\u0002`\u0002*\u0004\u0018\u00010\u00002\u0006\u0010\'\u001a\u00020\u00012\n\u0010(\u001a\u00060\u0001j\u0002`\u00022\n\u0010*\u001a\u00060\u0001j\u0002`)H\u0002\u00a2\u0006\u0004\u0008+\u0010,\u001a\u0013\u0010-\u001a\u00020\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008-\u0010.\u001a\u001c\u00101\u001a\u00020\u00012\n\u00100\u001a\u00060\u0001j\u0002`/H\u0080\u0008\u00a2\u0006\u0004\u00081\u00102\u001a\u001c\u00103\u001a\u00020\u00012\n\u00100\u001a\u00060\u0001j\u0002`/H\u0080\u0008\u00a2\u0006\u0004\u00083\u00102\u001a\u0018\u00106\u001a\u0002052\u0006\u00104\u001a\u00020\u0001H\u0080\u0008\u00a2\u0006\u0004\u00086\u00107\u001a#\u00108\u001a\u00020\u00012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u001a2\u0006\u00104\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u00088\u00109\u001a7\u0010A\u001a\u0008\u0012\u0004\u0012\u00020@0?*\u00020:2\n\u0010;\u001a\u00060\u0001j\u0002`\u00022\u0008\u0010<\u001a\u0004\u0018\u00010\u00192\u0006\u0010>\u001a\u00020=H\u0000\u00a2\u0006\u0004\u0008A\u0010B\u001a,\u0010C\u001a\u000205*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u0001H\u0082\u0008\u00a2\u0006\u0004\u0008C\u0010D\u001a\u0019\u0010E\u001a\u0002052\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0019H\u0000\u00a2\u0006\u0004\u0008E\u0010F\"\u0014\u0010I\u001a\u00020\u00018\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008G\u0010H\"\u0014\u0010K\u001a\u00020\u00018\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008J\u0010H\"\u0014\u0010M\u001a\u00020\u00018\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008L\u0010H\"\u0014\u0010O\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008N\u0010H\"\u0014\u0010Q\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008P\u0010H\"\u0014\u0010S\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008R\u0010H\"\u0014\u0010T\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008C\u0010H\"\u0014\u0010U\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008A\u0010H\"\u0014\u0010V\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010H\"\u0014\u0010W\u001a\u00020\u00018\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008+\u0010H\"\u0014\u0010X\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010H\"\u0014\u0010Y\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010H\"\u0014\u0010Z\u001a\u00020\u00018\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010H\"\u0014\u0010[\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010H\"\u0014\u0010\\\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\t\u0010H\"\u0014\u0010]\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010H\"\u0014\u0010_\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010^*\u000c\u0008\u0000\u0010`\"\u00020\u00012\u00020\u0001*\u000c\u0008\u0000\u0010a\"\u00020\u00012\u00020\u0001*\u000c\u0008\u0000\u0010b\"\u00020\u00012\u00020\u0001\u00a8\u0006c"
    }
    d2 = {
        "",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "address",
        "q",
        "([II)I",
        "s",
        "v",
        "k",
        "o",
        "x",
        "value",
        "",
        "r",
        "([III)V",
        "t",
        "w",
        "l",
        "p",
        "u",
        "m",
        "n",
        "([III)I",
        "y",
        "",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/SlotAddress;",
        "start",
        "end",
        "i",
        "([Ljava/lang/Object;II)V",
        "capacity",
        "C",
        "(I)[I",
        "offset",
        "z",
        "([II)V",
        "D",
        "(I)[Ljava/lang/Object;",
        "key",
        "parent",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;",
        "flags",
        "j",
        "([IIII)I",
        "H",
        "([I)I",
        "Landroidx/compose/runtime/composer/linkbuffer/SlotRange;",
        "slotRange",
        "E",
        "(I)I",
        "G",
        "size",
        "",
        "A",
        "(I)Z",
        "F",
        "(II)I",
        "Landroidx/compose/runtime/composer/linkbuffer/t;",
        "group",
        "child",
        "Landroidx/compose/runtime/tooling/b;",
        "traceBuilder",
        "",
        "Landroidx/compose/runtime/tooling/d;",
        "h",
        "(Landroidx/compose/runtime/composer/linkbuffer/t;ILjava/lang/Object;Landroidx/compose/runtime/tooling/b;)Ljava/util/List;",
        "g",
        "([Ljava/lang/Object;II)Z",
        "B",
        "(Ljava/lang/Object;)Z",
        "a",
        "I",
        "NULL_ADDRESS",
        "b",
        "LAZY_ADDRESS",
        "c",
        "SLOT_TABLE_GROUP_SIZE",
        "d",
        "SLOT_TABLE_GROUP_KEY_OFFSET",
        "e",
        "SLOT_TABLE_GROUP_NEXT_OFFSET",
        "f",
        "SLOT_TABLE_GROUP_PARENT_OFFSET",
        "SLOT_TABLE_GROUP_CHILD_OFFSET",
        "SLOT_TABLE_GROUP_FLAGS_OFFSET",
        "SLOT_TABLE_GROUP_SLOTS_OFFSET",
        "SLOT_TABLE_SLOT_SHIFT",
        "SLOT_TABLE_SLOT_SMALL_SIZE_MASK",
        "SLOT_TABLE_SLOT_LARGE_SENTINEL",
        "SLOT_TABLE_SLOT_MAX_SMALL_SIZE",
        "SLOT_TABLE_SLOT_MOVE_BUFFER_SIZE",
        "SLOT_TABLE_INITIAL_GROUPS_SIZE",
        "SLOT_TABLE_INITIAL_SLOTS_SIZE",
        "Ljava/lang/Object;",
        "Unallocated",
        "GroupAddress",
        "SlotAddress",
        "SlotRange",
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
        "SMAP\nSlotTableAddresSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 2 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 3 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1132:1\n958#1:1133\n958#1:1137\n958#1:1139\n980#1,2:1141\n968#1,2:1143\n968#1,2:1145\n976#1,2:1147\n955#1:1150\n949#1:1151\n949#1:1152\n968#1,2:1153\n976#1,2:1155\n964#1,2:1157\n972#1,2:1159\n968#1,2:1161\n976#1,2:1163\n980#1,2:1165\n996#1,2:1167\n949#1:1169\n949#1:1170\n952#1:1178\n958#1:1181\n961#1:1183\n1077#1:1184\n946#1:1186\n952#1:1188\n114#2:1134\n124#2:1136\n124#2:1138\n133#2:1140\n169#2:1185\n529#3:1135\n529#3:1182\n1#4:1149\n530#5,7:1171\n537#5,2:1179\n539#5:1187\n541#5:1189\n542#5:1194\n1395#6,4:1190\n*S KotlinDebug\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n984#1:1133\n987#1:1137\n990#1:1139\n991#1:1141,2\n1006#1:1143,2\n1015#1:1145,2\n1016#1:1147,2\n1042#1:1150\n1044#1:1151\n1046#1:1152\n1046#1:1153,2\n1049#1:1155,2\n1053#1:1157,2\n1054#1:1159,2\n1055#1:1161,2\n1056#1:1163,2\n1057#1:1165,2\n1058#1:1167,2\n1063#1:1169\n1068#1:1170\n1098#1:1178\n1099#1:1181\n1103#1:1183\n1103#1:1184\n1107#1:1186\n1098#1:1188\n984#1:1134\n984#1:1136\n987#1:1138\n990#1:1140\n1103#1:1185\n984#1:1135\n1101#1:1182\n1098#1:1171,7\n1098#1:1179,2\n1098#1:1187\n1098#1:1189\n1098#1:1194\n1098#1:1190,4\n*E\n"
    }
.end annotation


# static fields
.field public static final a:I = -0x1

.field public static final b:I = 0x0

.field public static final c:I = 0x6

.field private static final d:I = 0x0

.field private static final e:I = 0x1

.field private static final f:I = 0x2

.field private static final g:I = 0x3

.field private static final h:I = 0x4

.field private static final i:I = 0x5

.field public static final j:I = 0x4

.field private static final k:I = 0xf

.field private static final l:I = 0xf

.field public static final m:I = 0xf

.field private static final n:I = 0x8

.field private static final o:I = 0x300

.field private static final p:I = 0x100

.field private static final q:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/s$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/composer/linkbuffer/s;->q:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public static final A(I)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xf

    .line 3
    if-le p0, v0, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public static final B(Ljava/lang/Object;)Z
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/s;->q:Ljava/lang/Object;

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final C(I)[I
    .locals 2

    .prologue
    .line 1
    new-array p0, p0, [I

    .line 3
    const/4 v0, -0x1

    .line 4
    const/4 v1, 0x1

    .line 5
    aput v0, p0, v1

    .line 7
    const/4 v0, 0x6

    .line 8
    invoke-static {p0, v0}, Landroidx/compose/runtime/composer/linkbuffer/s;->z([II)V

    .line 11
    return-object p0
.end method

.method private static final D(I)[Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    new-array v0, p0, [Ljava/lang/Object;

    .line 3
    sget-object v1, Landroidx/compose/runtime/composer/linkbuffer/s;->q:Ljava/lang/Object;

    .line 5
    const/4 v4, 0x6

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static/range {v0 .. v5}, Lkotlin/collections/ArraysKt;->V1([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 12
    return-object v0
.end method

.method public static final E(I)I
    .locals 0

    .prologue
    .line 1
    shr-int/lit8 p0, p0, 0x4

    .line 3
    return p0
.end method

.method public static final F(II)I
    .locals 1

    .prologue
    .line 1
    shl-int/lit8 p0, p0, 0x4

    .line 3
    const/16 v0, 0xf

    .line 5
    if-le p1, v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int/lit8 v0, p1, -0x1

    .line 10
    :goto_0
    or-int/2addr p0, v0

    .line 11
    return p0
.end method

.method public static final G(I)I
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0xf

    .line 3
    add-int/lit8 p0, p0, 0x1

    .line 5
    return p0
.end method

.method private static final H([I)I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    aget v1, p0, v0

    .line 4
    invoke-static {}, Landroidx/collection/t0;->k()Landroidx/collection/b2;

    .line 7
    move-result-object v2

    .line 8
    :goto_0
    if-lt v1, v0, :cond_2

    .line 10
    invoke-virtual {v2, v1}, Landroidx/collection/s0;->d(I)Z

    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_1

    .line 16
    invoke-virtual {v2, v1}, Landroidx/collection/b2;->G(I)Z

    .line 19
    add-int/lit8 v3, v1, 0x1

    .line 21
    aget v3, p0, v3

    .line 23
    const/4 v4, -0x1

    .line 24
    if-eq v3, v4, :cond_2

    .line 26
    rem-int/lit8 v4, v3, 0x6

    .line 28
    if-nez v4, :cond_0

    .line 30
    if-ltz v3, :cond_0

    .line 32
    move v1, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    const-string v2, "Invalid free link at "

    .line 40
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p0

    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    const-string v2, "Loop at "

    .line 64
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 77
    move-result-object v0

    .line 78
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    throw p0

    .line 82
    :cond_2
    iget p0, v2, Landroidx/collection/s0;->d:I

    .line 84
    return p0
.end method

.method public static final synthetic a()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/s;->q:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public static final synthetic b([IIII)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/s;->j([IIII)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c([II)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/s;->z([II)V

    .line 4
    return-void
.end method

.method public static final synthetic d(I)[I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/composer/linkbuffer/s;->C(I)[I

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(I)[Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/composer/linkbuffer/s;->D(I)[Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f([I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/runtime/composer/linkbuffer/s;->H([I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final g([Ljava/lang/Object;II)Z
    .locals 3

    .prologue
    .line 1
    add-int/2addr p2, p1

    .line 2
    array-length v0, p0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-lt p2, v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    :goto_0
    if-ge p1, p2, :cond_2

    .line 9
    aget-object v0, p0, p1

    .line 11
    sget-object v2, Landroidx/compose/runtime/composer/linkbuffer/s;->q:Ljava/lang/Object;

    .line 13
    if-eq v0, v2, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_2
    const/4 p0, 0x1

    .line 20
    return p0
.end method

.method public static final h(Landroidx/compose/runtime/composer/linkbuffer/t;ILjava/lang/Object;Landroidx/compose/runtime/tooling/b;)Ljava/util/List;
    .locals 6
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/tooling/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/t;",
            "I",
            "Ljava/lang/Object;",
            "Landroidx/compose/runtime/tooling/b;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/tooling/d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 4
    move-result-object v0

    .line 5
    move v1, p1

    .line 6
    :goto_0
    if-lez v1, :cond_1

    .line 8
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v3, v1, 0x4

    .line 14
    aget v2, v2, v3

    .line 16
    const/high16 v3, 0x1000000

    .line 18
    and-int v4, v2, v3

    .line 20
    if-ne v4, v3, :cond_0

    .line 22
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 29
    move-result-object v4

    .line 30
    add-int/lit8 v5, v1, 0x5

    .line 32
    aget v4, v4, v5

    .line 34
    shr-int/lit8 v4, v4, 0x4

    .line 36
    const/high16 v5, 0x800000

    .line 38
    and-int/2addr v2, v5

    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->bitCount(I)I

    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v4

    .line 44
    aget-object v2, v3, v2

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const/4 v2, 0x0

    .line 48
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 51
    move-result-object v3

    .line 52
    aget v3, v3, v1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->R(I)Landroidx/compose/runtime/composer/linkbuffer/m;

    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {p3, v3, v2, v4, p2}, Landroidx/compose/runtime/tooling/b;->f(ILjava/lang/Object;Le0/d;Ljava/lang/Object;)V

    .line 61
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->e(I)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 64
    move-result-object p2

    .line 65
    add-int/lit8 v1, v1, 0x2

    .line 67
    aget v1, v0, v1

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    if-eqz v1, :cond_2

    .line 72
    const/4 p0, 0x1

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    const/4 p0, 0x0

    .line 75
    :goto_2
    if-nez p0, :cond_3

    .line 77
    const-string p0, "Traversing parent of group not in the slot table: "

    .line 79
    invoke-static {p0, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 82
    :cond_3
    invoke-virtual {p3}, Landroidx/compose/runtime/tooling/b;->i()Ljava/util/List;

    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method

.method private static final i([Ljava/lang/Object;II)V
    .locals 1

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/runtime/composer/linkbuffer/s;->q:Ljava/lang/Object;

    .line 7
    aput-object p2, p0, p1

    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/s;->q:Ljava/lang/Object;

    .line 12
    invoke-static {p0, v0, p1, p2}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 15
    return-void
.end method

.method private static final j([IIII)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p0, :cond_3

    .line 4
    array-length v1, p0

    .line 5
    const/4 v2, 0x6

    .line 6
    if-ge v1, v2, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v1, 0x3

    .line 10
    aget v2, p0, v1

    .line 12
    array-length v3, p0

    .line 13
    if-lt v2, v3, :cond_2

    .line 15
    const/4 v1, 0x1

    .line 16
    aget v2, p0, v1

    .line 18
    if-gez v2, :cond_1

    .line 20
    return v0

    .line 21
    :cond_1
    add-int/lit8 v3, v2, 0x1

    .line 23
    aget v3, p0, v3

    .line 25
    aput v3, p0, v1

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    add-int/lit8 v3, v2, 0x6

    .line 30
    aput v3, p0, v1

    .line 32
    :goto_0
    aput p1, p0, v2

    .line 34
    add-int/lit8 p1, v2, 0x2

    .line 36
    aput p2, p0, p1

    .line 38
    add-int/lit8 p1, v2, 0x1

    .line 40
    aput v0, p0, p1

    .line 42
    add-int/lit8 p1, v2, 0x3

    .line 44
    aput v0, p0, p1

    .line 46
    add-int/lit8 p1, v2, 0x4

    .line 48
    aput p3, p0, p1

    .line 50
    add-int/lit8 p1, v2, 0x5

    .line 52
    aput v0, p0, p1

    .line 54
    return v2

    .line 55
    :cond_3
    :goto_1
    return v0
.end method

.method public static final k([II)I
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x3

    .line 3
    aget p0, p0, p1

    .line 5
    return p0
.end method

.method public static final l([III)V
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x3

    .line 3
    aput p2, p0, p1

    .line 5
    return-void
.end method

.method public static final m([II)I
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x4

    .line 3
    aget p0, p0, p1

    .line 5
    const p1, 0x7fffff

    .line 8
    and-int/2addr p0, p1

    .line 9
    return p0
.end method

.method public static final n([III)I
    .locals 2
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x4

    .line 3
    aget v0, p0, p1

    .line 5
    const/high16 v1, -0x800000    # Float.NEGATIVE_INFINITY

    .line 7
    and-int/2addr v0, v1

    .line 8
    or-int/2addr p2, v0

    .line 9
    aput p2, p0, p1

    .line 11
    return p2
.end method

.method public static final o([II)I
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x4

    .line 3
    aget p0, p0, p1

    .line 5
    return p0
.end method

.method public static final p([III)V
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x4

    .line 3
    aput p2, p0, p1

    .line 5
    return-void
.end method

.method public static final q([II)I
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    aget p0, p0, p1

    .line 3
    return p0
.end method

.method public static final r([III)V
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    aput p2, p0, p1

    .line 3
    return-void
.end method

.method public static final s([II)I
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 3
    aget p0, p0, p1

    .line 5
    return p0
.end method

.method public static final t([III)V
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 3
    aput p2, p0, p1

    .line 5
    return-void
.end method

.method public static final u([II)I
    .locals 1
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x4

    .line 3
    aget p0, p0, p1

    .line 5
    const/high16 p1, 0x800000

    .line 7
    and-int v0, p0, p1

    .line 9
    if-ne v0, p1, :cond_0

    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const p1, 0x7fffff

    .line 16
    and-int/2addr p0, p1

    .line 17
    return p0
.end method

.method public static final v([II)I
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 3
    aget p0, p0, p1

    .line 5
    return p0
.end method

.method public static final w([III)V
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 3
    aput p2, p0, p1

    .line 5
    return-void
.end method

.method public static final x([II)I
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x5

    .line 3
    aget p0, p0, p1

    .line 5
    return p0
.end method

.method public static final y([III)V
    .locals 0
    .param p0    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x5

    .line 3
    aput p2, p0, p1

    .line 5
    return-void
.end method

.method private static final z([II)V
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, -0x1

    .line 5
    const/4 v1, 0x1

    .line 6
    aput v0, p0, v1

    .line 8
    const/4 v0, 0x3

    .line 9
    aput p1, p0, v0

    .line 11
    return-void
.end method
