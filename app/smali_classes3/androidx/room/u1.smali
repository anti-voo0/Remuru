.class public abstract Landroidx/room/u1;
.super Ljava/lang/Object;
.source "RoomDatabase.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/u1$a;,
        Landroidx/room/u1$b;,
        Landroidx/room/u1$c;,
        Landroidx/room/u1$d;,
        Landroidx/room/u1$e;,
        Landroidx/room/u1$f;,
        Landroidx/room/u1$g;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2191:1\n379#1,15:2193\n379#1,15:2208\n1#2:2192\n480#3:2223\n426#3:2224\n1252#4,4:2225\n1193#4,2:2229\n1267#4,2:2231\n1563#4:2233\n1634#4,3:2234\n1270#4:2237\n1563#4:2238\n1634#4,3:2239\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n*L\n287#1:2193,15\n291#1:2208,15\n364#1:2223\n364#1:2224\n364#1:2225,4\n474#1:2229,2\n474#1:2231,2\n475#1:2233\n475#1:2234,3\n474#1:2237\n502#1:2238\n502#1:2239,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\"\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010%\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008&\u0018\u0000  2\u00020\u0001:\t~u\u0082\u0001y\u0085\u0001\u0019{B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J(\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\n\u0008\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0082\u0008\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u0003J#\u0010\u000e\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00052\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ)\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010\u0005*\u00020\u00012\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0010H\u0017\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\'\u0010\u0015\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0005*\u00020\u00012\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0014H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\t2\n\u0010\u0017\u001a\u0006\u0012\u0002\u0008\u00030\u00142\u0006\u0010\u0018\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0000\u00a2\u0006\u0004\u0008 \u0010!J1\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u001a\u0010$\u001a\u0016\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020#0\u0010\u0012\u0004\u0012\u00020#0\"H\u0017\u00a2\u0006\u0004\u0008\'\u0010(J1\u0010)\u001a\u0008\u0012\u0004\u0012\u00020&0%2\u001a\u0010$\u001a\u0016\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020#0\u0014\u0012\u0004\u0012\u00020#0\"H\u0017\u00a2\u0006\u0004\u0008)\u0010(J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u001bH\u0015\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010.\u001a\u00020-H\u0015\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00101\u001a\u000200H$\u00a2\u0006\u0004\u00081\u00102J\u000f\u00104\u001a\u000203H\u0007\u00a2\u0006\u0004\u00084\u00105J\u000f\u00107\u001a\u000206H\u0007\u00a2\u0006\u0004\u00087\u00108J\u000f\u00109\u001a\u000206H\u0000\u00a2\u0006\u0004\u00089\u00108J)\u0010:\u001a\u001c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0010\u0012\u000e\u0012\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100%0\"H\u0015\u00a2\u0006\u0004\u0008:\u0010;J)\u0010<\u001a\u001c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0014\u0012\u000e\u0012\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00140%0\"H\u0015\u00a2\u0006\u0004\u0008<\u0010;J\u001d\u0010>\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020#0\u00100=H\u0017\u00a2\u0006\u0004\u0008>\u0010?J\u001d\u0010@\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020#0\u00140=H\u0017\u00a2\u0006\u0004\u0008@\u0010?J\u000f\u0010A\u001a\u00020\tH\'\u00a2\u0006\u0004\u0008A\u0010\u0003J+\u0010G\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\u0012\u0010F\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020E0D\"\u00020EH\u0005\u00a2\u0006\u0004\u0008G\u0010HJ\u000f\u0010I\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008I\u0010\u0003J\u000f\u0010J\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008J\u0010\u0003J\u000f\u0010K\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008K\u0010\u0003JB\u0010R\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010L2\u0006\u0010M\u001a\u00020B2\"\u0010Q\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020O\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000P\u0012\u0006\u0012\u0004\u0018\u00010\u00010NH\u0087@\u00a2\u0006\u0004\u0008R\u0010SJ\u000f\u0010T\u001a\u00020BH\u0007\u00a2\u0006\u0004\u0008T\u0010UJ+\u0010Y\u001a\u00020X2\u0006\u0010V\u001a\u00020E2\u0012\u0010W\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010DH\u0016\u00a2\u0006\u0004\u0008Y\u0010ZJ#\u0010^\u001a\u00020X2\u0006\u0010V\u001a\u00020[2\n\u0008\u0002\u0010]\u001a\u0004\u0018\u00010\\H\u0017\u00a2\u0006\u0004\u0008^\u0010_J\u0017\u0010b\u001a\u00020a2\u0006\u0010`\u001a\u00020EH\u0016\u00a2\u0006\u0004\u0008b\u0010cJ\u000f\u0010d\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008d\u0010\u0003J\u000f\u0010e\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008e\u0010\u0003J\u000f\u0010f\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008f\u0010\u0003J\u0017\u0010h\u001a\u00020\t2\u0006\u0010\r\u001a\u00020gH\u0016\u00a2\u0006\u0004\u0008h\u0010iJ#\u0010l\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010j2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000kH\u0016\u00a2\u0006\u0004\u0008l\u0010mJ\u0017\u0010p\u001a\u00020\t2\u0006\u0010o\u001a\u00020nH\u0015\u00a2\u0006\u0004\u0008p\u0010qJ\u0017\u0010j\u001a\u00020\t2\u0006\u0010s\u001a\u00020rH\u0005\u00a2\u0006\u0004\u0008j\u0010tJ\u000f\u0010L\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008L\u0010UR\u001e\u0010x\u001a\u0004\u0018\u00010n8\u0004@\u0004X\u0085\u000e\u00a2\u0006\u000c\n\u0004\u0008u\u0010v\u0012\u0004\u0008w\u0010\u0003R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008y\u0010zR\u0016\u0010}\u001a\u0002038\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008{\u0010|R\u0017\u0010\u0080\u0001\u001a\u0002068\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008~\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082.\u00a2\u0006\u0007\n\u0005\u0008\u0019\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u0002008\u0002@\u0002X\u0082.\u00a2\u0006\u0007\n\u0005\u0008J\u0010\u0089\u0001R\u001f\u0010\u008f\u0001\u001a\u00030\u008b\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008K\u0010\u008c\u0001\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0091\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008d\u0010\u0090\u0001R(\u0010\u0095\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0092\u0001\u0018\u00010%8\u0004@\u0004X\u0085\u000e\u00a2\u0006\u000e\n\u0005\u0008A\u0010\u0093\u0001\u0012\u0005\u0008\u0094\u0001\u0010\u0003R\u001b\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008I\u0010\u0097\u0001R\"\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u0002060\u0099\u00018G\u00a2\u0006\u000f\n\u0005\u0008b\u0010\u009a\u0001\u001a\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\'\u0010\u00a0\u0001\u001a\u0013\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0014\u0012\u0004\u0012\u00020\u00010\u009e\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008)\u0010\u009f\u0001R(\u0010\u00a5\u0001\u001a\u00020B8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00a1\u0001\u0010\u0090\u0001\u001a\u0005\u0008\u00a2\u0001\u0010U\"\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R\u0016\u0010\u00a7\u0001\u001a\u00020B8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00a6\u0001\u0010UR\u0016\u0010\u00aa\u0001\u001a\u0004\u0018\u00010E8G\u00a2\u0006\u0008\u001a\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030\u0081\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001R\u0018\u0010\u00af\u0001\u001a\u00030\u0081\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ae\u0001\u0010\u00ac\u0001R\u0016\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001R\u0015\u0010\u00b5\u0001\u001a\u00030\u00b2\u00018G\u00a2\u0006\u0008\u001a\u0006\u0008\u00b3\u0001\u0010\u00b4\u0001R\u0016\u0010\u00b7\u0001\u001a\u0002008VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00b6\u0001\u00102R0\u0010\u00b9\u0001\u001a\u001c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0014\u0012\u000e\u0012\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00140%0\"8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00b8\u0001\u0010;R\u0016\u0010\u00bb\u0001\u001a\u00020B8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ba\u0001\u0010UR\u0016\u0010\u00bc\u0001\u001a\u00020B8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0090\u0001\u0010UR\u0016\u0010\u00be\u0001\u001a\u00020B8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00bd\u0001\u0010U\u00a8\u0006\u00bf\u0001"
    }
    d2 = {
        "Landroidx/room/u1;",
        "",
        "<init>",
        "()V",
        "Lv3/e;",
        "T",
        "openHelper",
        "p0",
        "(Lv3/e;)Lv3/e;",
        "",
        "b0",
        "U",
        "Lkotlin/Function0;",
        "body",
        "i0",
        "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "Ljava/lang/Class;",
        "klass",
        "N",
        "(Ljava/lang/Class;)Ljava/lang/Object;",
        "Lkotlin/reflect/KClass;",
        "O",
        "(Lkotlin/reflect/KClass;)Ljava/lang/Object;",
        "kclass",
        "converter",
        "g",
        "(Lkotlin/reflect/KClass;Ljava/lang/Object;)V",
        "Landroidx/room/p;",
        "configuration",
        "S",
        "(Landroidx/room/p;)V",
        "Landroidx/room/p1;",
        "p",
        "(Landroidx/room/p;)Landroidx/room/p1;",
        "",
        "Landroidx/room/migration/a;",
        "autoMigrationSpecs",
        "",
        "Landroidx/room/migration/b;",
        "u",
        "(Ljava/util/Map;)Ljava/util/List;",
        "n",
        "config",
        "s",
        "(Landroidx/room/p;)Lv3/e;",
        "Landroidx/room/d2;",
        "r",
        "()Landroidx/room/d2;",
        "Landroidx/room/s0;",
        "q",
        "()Landroidx/room/s0;",
        "Lkotlinx/coroutines/r0;",
        "w",
        "()Lkotlinx/coroutines/r0;",
        "Lkotlin/coroutines/CoroutineContext;",
        "D",
        "()Lkotlin/coroutines/CoroutineContext;",
        "L",
        "J",
        "()Ljava/util/Map;",
        "H",
        "",
        "G",
        "()Ljava/util/Set;",
        "F",
        "k",
        "",
        "hasForeignKeys",
        "",
        "",
        "tableNames",
        "c0",
        "(Z[Ljava/lang/String;)V",
        "l",
        "h",
        "i",
        "R",
        "isReadOnly",
        "Lkotlin/Function2;",
        "Landroidx/room/v2;",
        "Lkotlin/coroutines/Continuation;",
        "block",
        "q0",
        "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Q",
        "()Z",
        "query",
        "args",
        "Landroid/database/Cursor;",
        "d0",
        "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;",
        "Lv3/g;",
        "Landroid/os/CancellationSignal;",
        "signal",
        "f0",
        "(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;",
        "sql",
        "Lv3/i;",
        "m",
        "(Ljava/lang/String;)Lv3/i;",
        "j",
        "t",
        "n0",
        "Ljava/lang/Runnable;",
        "j0",
        "(Ljava/lang/Runnable;)V",
        "V",
        "Ljava/util/concurrent/Callable;",
        "h0",
        "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;",
        "Lv3/d;",
        "db",
        "W",
        "(Lv3/d;)V",
        "Lu3/c;",
        "connection",
        "(Lu3/c;)V",
        "a",
        "Lv3/d;",
        "A",
        "mDatabase",
        "b",
        "Landroidx/room/p;",
        "c",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "d",
        "Lkotlin/coroutines/CoroutineContext;",
        "transactionContext",
        "Ljava/util/concurrent/Executor;",
        "e",
        "Ljava/util/concurrent/Executor;",
        "internalQueryExecutor",
        "f",
        "internalTransactionExecutor",
        "Landroidx/room/p1;",
        "connectionManager",
        "Landroidx/room/s0;",
        "internalTracker",
        "Lo3/c;",
        "Lo3/c;",
        "v",
        "()Lo3/c;",
        "closeBarrier",
        "Z",
        "allowMainThreadQueries",
        "Landroidx/room/u1$b;",
        "Ljava/util/List;",
        "z",
        "mCallbacks",
        "Landroidx/room/support/b;",
        "Landroidx/room/support/b;",
        "autoCloser",
        "Ljava/lang/ThreadLocal;",
        "Ljava/lang/ThreadLocal;",
        "K",
        "()Ljava/lang/ThreadLocal;",
        "suspendingTransactionContext",
        "",
        "Ljava/util/Map;",
        "typeConverters",
        "o",
        "P",
        "o0",
        "(Z)V",
        "useTempTrackingTable",
        "a0",
        "isThreadInSuspendingTransaction",
        "C",
        "()Ljava/lang/String;",
        "path",
        "E",
        "()Ljava/util/concurrent/Executor;",
        "queryExecutor",
        "M",
        "transactionExecutor",
        "B",
        "()Lv3/e;",
        "Lu3/d;",
        "x",
        "()Lu3/d;",
        "driver",
        "y",
        "invalidationTracker",
        "I",
        "requiredTypeConverterClassesMap",
        "Y",
        "isOpen",
        "isOpenInternal",
        "X",
        "isMainThread",
        "room-runtime"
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
        "SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2191:1\n379#1,15:2193\n379#1,15:2208\n1#2:2192\n480#3:2223\n426#3:2224\n1252#4,4:2225\n1193#4,2:2229\n1267#4,2:2231\n1563#4:2233\n1634#4,3:2234\n1270#4:2237\n1563#4:2238\n1634#4,3:2239\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n*L\n287#1:2193,15\n291#1:2208,15\n364#1:2223\n364#1:2224\n364#1:2225,4\n474#1:2229,2\n474#1:2231,2\n475#1:2233\n475#1:2234,3\n474#1:2237\n502#1:2238\n502#1:2239,3\n*E\n"
    }
.end annotation


# static fields
.field public static final p:Landroidx/room/u1$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final q:I = 0x3e7
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field


# instance fields
.field protected volatile a:Lv3/d;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroidx/room/p;

.field private c:Lkotlinx/coroutines/r0;

.field private d:Lkotlin/coroutines/CoroutineContext;

.field private e:Ljava/util/concurrent/Executor;

.field private f:Ljava/util/concurrent/Executor;

.field private g:Landroidx/room/p1;

.field private h:Landroidx/room/s0;

.field private final i:Lo3/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Z

.field protected k:Ljava/util/List;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Landroidx/room/u1$b;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Landroidx/room/support/b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final m:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Lkotlin/coroutines/CoroutineContext;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/room/u1$c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/room/u1;->p:Landroidx/room/u1$c;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lo3/c;

    .line 6
    new-instance v1, Landroidx/room/u1$h;

    .line 8
    invoke-direct {v1, p0}, Landroidx/room/u1$h;-><init>(Ljava/lang/Object;)V

    .line 11
    invoke-direct {v0, v1}, Lo3/c;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 14
    iput-object v0, p0, Landroidx/room/u1;->i:Lo3/c;

    .line 16
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 18
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 21
    iput-object v0, p0, Landroidx/room/u1;->m:Ljava/lang/ThreadLocal;

    .line 23
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 25
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 28
    iput-object v0, p0, Landroidx/room/u1;->n:Ljava/util/Map;

    .line 30
    const/4 v0, 0x1

    .line 31
    iput-boolean v0, p0, Landroidx/room/u1;->o:Z

    .line 33
    return-void
.end method

.method protected static synthetic A()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "This property is always null and will be removed in a future version."
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final T()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 4
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lv3/d;->h0()Z

    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 18
    invoke-virtual {p0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Landroidx/room/s0;->M()V

    .line 25
    :cond_0
    invoke-interface {v0}, Lv3/d;->E4()Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 31
    invoke-interface {v0}, Lv3/d;->T0()V

    .line 34
    return-void

    .line 35
    :cond_1
    invoke-interface {v0}, Lv3/d;->u0()V

    .line 38
    return-void
.end method

.method private final U()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lv3/d;->l3()V

    .line 12
    invoke-virtual {p0}, Landroidx/room/u1;->R()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    invoke-virtual {p0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroidx/room/s0;->F()V

    .line 25
    :cond_0
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function0;Lu3/c;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/room/u1;->m0(Lkotlin/jvm/functions/Function0;Lu3/c;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final a0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->m:Ljava/lang/ThreadLocal;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object v1, Landroidx/room/r2;->b:Landroidx/room/r2$a;

    .line 13
    invoke-interface {v0, v1}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/room/r2;

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public static b(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final b0()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/s0;->f(Lkotlinx/coroutines/r0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    invoke-virtual {p0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/room/s0;->K()V

    .line 17
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-virtual {v0}, Landroidx/room/p1;->G()V

    .line 24
    return-void

    .line 25
    :cond_0
    const-string v0, "connectionManager"

    .line 27
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 30
    throw v1

    .line 31
    :cond_1
    const-string v0, "coroutineScope"

    .line 33
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 36
    throw v1
.end method

.method public static synthetic c(Landroidx/room/u1;Landroidx/room/p;)Lv3/e;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/room/u1;->o(Landroidx/room/u1;Landroidx/room/p;)Lv3/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Ljava/lang/Runnable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic e(Landroidx/room/u1;)Landroidx/room/p1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/room/u1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/room/u1;->b0()V

    .line 4
    return-void
.end method

.method public static synthetic g0(Landroidx/room/u1;Lv3/g;Landroid/os/CancellationSignal;ILjava/lang/Object;)Landroid/database/Cursor;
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
    invoke-virtual {p0, p1, p2}, Landroidx/room/u1;->f0(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: query"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method private final i0(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/room/u1;->j()V

    .line 10
    :try_start_0
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0}, Landroidx/room/u1;->t()V

    .line 20
    return-object p1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    invoke-virtual {p0}, Landroidx/room/u1;->t()V

    .line 25
    throw p1

    .line 26
    :cond_0
    new-instance v0, Landroidx/room/t1;

    .line 28
    invoke-direct {v0, p1}, Landroidx/room/t1;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 31
    const/4 p1, 0x0

    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-static {p0, p1, v1, v0}, Landroidx/room/util/c;->h(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method private static final k0(Ljava/lang/Runnable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final l0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final m0(Lkotlin/jvm/functions/Function0;Lu3/c;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final o(Landroidx/room/u1;Landroidx/room/p;)Lv3/e;
    .locals 1

    .prologue
    .line 1
    const-string v0, "config"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/room/u1;->s(Landroidx/room/p;)Lv3/e;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final p0(Lv3/e;)Lv3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lv3/e;",
            ">(",
            "Lv3/e;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 8
    throw v0
.end method

.method protected static synthetic z()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "This property is always null and will be removed in a future version."
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public B()Lv3/e;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/room/p1;->I()Lv3/e;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    const-string v1, "Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room."

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    throw v0

    .line 20
    :cond_1
    const-string v0, "connectionManager"

    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 25
    const/4 v0, 0x0

    .line 26
    throw v0
.end method

.method public final C()Ljava/lang/String;
    .locals 4
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->b:Landroidx/room/p;

    .line 3
    const-string v1, "configuration"

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 8
    iget-object v3, v0, Landroidx/room/p;->b:Ljava/lang/String;

    .line 10
    if-eqz v3, :cond_1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, v0, Landroidx/room/p;->a:Landroid/content/Context;

    .line 16
    invoke-virtual {v0, v3}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 28
    throw v2

    .line 29
    :cond_1
    return-object v2

    .line 30
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 33
    throw v2
.end method

.method public final D()Lkotlin/coroutines/CoroutineContext;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "coroutineScope"

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 15
    const/4 v0, 0x0

    .line 16
    throw v0
.end method

.method public E()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->e:Ljava/util/concurrent/Executor;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "internalQueryExecutor"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public F()Ljava/util/Set;
    .locals 3
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lkotlin/reflect/KClass<",
            "+",
            "Landroidx/room/migration/a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->G()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Iterable;

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    const/16 v2, 0xa

    .line 11
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 14
    move-result v2

    .line 15
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/Class;

    .line 34
    invoke-static {v2}, Lkotlin/jvm/JvmClassMappingKt;->i(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->f6(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method public G()Ljava/util/Set;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/room/migration/a;",
            ">;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "No longer implemented by generated"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/collections/EmptySet;->a:Lkotlin/collections/EmptySet;

    .line 3
    return-object v0
.end method

.method protected H()Ljava/util/Map;
    .locals 7
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/util/List<",
            "Lkotlin/reflect/KClass<",
            "*>;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->J()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Iterable;

    .line 11
    const/16 v1, 0xa

    .line 13
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 16
    move-result v2

    .line 17
    invoke-static {v2}, Lkotlin/collections/MapsKt;->j(I)I

    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x10

    .line 23
    if-ge v2, v3, :cond_0

    .line 25
    move v2, v3

    .line 26
    :cond_0
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 28
    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 31
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    move-result-object v0

    .line 35
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Ljava/util/Map$Entry;

    .line 47
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/lang/Class;

    .line 53
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Ljava/util/List;

    .line 59
    invoke-static {v4}, Lkotlin/jvm/JvmClassMappingKt;->i(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 62
    move-result-object v4

    .line 63
    check-cast v2, Ljava/lang/Iterable;

    .line 65
    new-instance v5, Ljava/util/ArrayList;

    .line 67
    invoke-static {v2, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 70
    move-result v6

    .line 71
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 74
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    move-result-object v2

    .line 78
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    move-result v6

    .line 82
    if-eqz v6, :cond_1

    .line 84
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    move-result-object v6

    .line 88
    check-cast v6, Ljava/lang/Class;

    .line 90
    invoke-static {v6}, Lkotlin/jvm/JvmClassMappingKt;->i(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    new-instance v2, Lkotlin/Pair;

    .line 100
    invoke-direct {v2, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    invoke-virtual {v2}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 106
    move-result-object v4

    .line 107
    invoke-virtual {v2}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 110
    move-result-object v2

    .line 111
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    goto :goto_0

    .line 115
    :cond_2
    return-object v3
.end method

.method public final I()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/util/List<",
            "Lkotlin/reflect/KClass<",
            "*>;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->H()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected J()Ljava/util/Map;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final K()Ljava/lang/ThreadLocal;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ThreadLocal<",
            "Lkotlin/coroutines/CoroutineContext;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->m:Ljava/lang/ThreadLocal;

    .line 3
    return-object v0
.end method

.method public final L()Lkotlin/coroutines/CoroutineContext;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->d:Lkotlin/coroutines/CoroutineContext;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "transactionContext"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public M()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->f:Ljava/util/concurrent/Executor;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "internalTransactionExecutor"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public N(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Class;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "No longer called by generated implementation"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "klass"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/u1;->n:Ljava/util/Map;

    .line 8
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final O(Lkotlin/reflect/KClass;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/reflect/KClass<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "klass"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/u1;->n:Ljava/util/Map;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    const-string v0, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter"

    .line 14
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    return-object p1
.end method

.method public final P()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/room/u1;->o:Z

    .line 3
    return v0
.end method

.method public final Q()Z
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/room/p1;->I()Lv3/e;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_1
    const-string v0, "connectionManager"

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 20
    const/4 v0, 0x0

    .line 21
    throw v0
.end method

.method public R()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->Z()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lv3/d;->h0()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public S(Landroidx/room/p;)V
    .locals 6
    .param p1    # Landroidx/room/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    const-string v0, "configuration"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/room/u1;->b:Landroidx/room/p;

    .line 8
    invoke-virtual {p1}, Landroidx/room/p;->e()Z

    .line 11
    move-result v0

    .line 12
    iput-boolean v0, p0, Landroidx/room/u1;->o:Z

    .line 14
    invoke-virtual {p0, p1}, Landroidx/room/u1;->p(Landroidx/room/p;)Landroidx/room/p1;

    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 20
    invoke-virtual {p0}, Landroidx/room/u1;->q()Landroidx/room/s0;

    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Landroidx/room/u1;->h:Landroidx/room/s0;

    .line 26
    invoke-static {p0, p1}, Landroidx/room/x1;->c(Landroidx/room/u1;Landroidx/room/p;)V

    .line 29
    invoke-static {p0, p1}, Landroidx/room/x1;->e(Landroidx/room/u1;Landroidx/room/p;)V

    .line 32
    iget-object v0, p1, Landroidx/room/p;->v:Lkotlin/coroutines/CoroutineContext;

    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v2, 0x1

    .line 36
    const-string v3, "coroutineScope"

    .line 38
    if-eqz v0, :cond_3

    .line 40
    sget-object v4, Lkotlin/coroutines/ContinuationInterceptor;->X1:Lkotlin/coroutines/ContinuationInterceptor$Key;

    .line 42
    invoke-interface {v0, v4}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 45
    move-result-object v0

    .line 46
    const-string v4, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher"

    .line 48
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    check-cast v0, Lkotlinx/coroutines/m0;

    .line 53
    invoke-static {v0}, Lkotlinx/coroutines/z1;->b(Lkotlinx/coroutines/m0;)Ljava/util/concurrent/Executor;

    .line 56
    move-result-object v4

    .line 57
    iput-object v4, p0, Landroidx/room/u1;->e:Ljava/util/concurrent/Executor;

    .line 59
    new-instance v5, Landroidx/room/t2;

    .line 61
    invoke-direct {v5, v4}, Landroidx/room/t2;-><init>(Ljava/util/concurrent/Executor;)V

    .line 64
    iput-object v5, p0, Landroidx/room/u1;->f:Ljava/util/concurrent/Executor;

    .line 66
    iget-object v4, p1, Landroidx/room/p;->v:Lkotlin/coroutines/CoroutineContext;

    .line 68
    sget-object v5, Lkotlinx/coroutines/m2;->Z1:Lkotlinx/coroutines/m2$b;

    .line 70
    invoke-interface {v4, v5}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 73
    move-result-object v4

    .line 74
    check-cast v4, Lkotlinx/coroutines/m2;

    .line 76
    iget-object v5, p1, Landroidx/room/p;->v:Lkotlin/coroutines/CoroutineContext;

    .line 78
    invoke-static {v4}, Lkotlinx/coroutines/m3;->a(Lkotlinx/coroutines/m2;)Lkotlinx/coroutines/a0;

    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v5, v4}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 85
    move-result-object v4

    .line 86
    invoke-static {v4}, Lkotlinx/coroutines/s0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 89
    move-result-object v4

    .line 90
    iput-object v4, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 92
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_1

    .line 98
    iget-object v4, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 100
    if-eqz v4, :cond_0

    .line 102
    invoke-interface {v4}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v0, v2}, Lkotlinx/coroutines/m0;->K0(I)Lkotlinx/coroutines/m0;

    .line 109
    move-result-object v0

    .line 110
    invoke-interface {v4, v0}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 113
    move-result-object v0

    .line 114
    goto :goto_0

    .line 115
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 118
    throw v1

    .line 119
    :cond_1
    iget-object v0, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 121
    if-eqz v0, :cond_2

    .line 123
    invoke-interface {v0}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 126
    move-result-object v0

    .line 127
    :goto_0
    iput-object v0, p0, Landroidx/room/u1;->d:Lkotlin/coroutines/CoroutineContext;

    .line 129
    goto :goto_1

    .line 130
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 133
    throw v1

    .line 134
    :cond_3
    iget-object v0, p1, Landroidx/room/p;->h:Ljava/util/concurrent/Executor;

    .line 136
    iput-object v0, p0, Landroidx/room/u1;->e:Ljava/util/concurrent/Executor;

    .line 138
    new-instance v0, Landroidx/room/t2;

    .line 140
    iget-object v4, p1, Landroidx/room/p;->i:Ljava/util/concurrent/Executor;

    .line 142
    invoke-direct {v0, v4}, Landroidx/room/t2;-><init>(Ljava/util/concurrent/Executor;)V

    .line 145
    iput-object v0, p0, Landroidx/room/u1;->f:Ljava/util/concurrent/Executor;

    .line 147
    iget-object v0, p0, Landroidx/room/u1;->e:Ljava/util/concurrent/Executor;

    .line 149
    if-eqz v0, :cond_12

    .line 151
    invoke-static {v0}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 154
    move-result-object v0

    .line 155
    invoke-static {v1, v2, v1}, Lkotlinx/coroutines/m3;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {v0, v2}, Lkotlin/coroutines/AbstractCoroutineContextElement;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 162
    move-result-object v0

    .line 163
    invoke-static {v0}, Lkotlinx/coroutines/s0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;

    .line 166
    move-result-object v0

    .line 167
    iput-object v0, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 169
    check-cast v0, Lkotlinx/coroutines/internal/h;

    .line 171
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/h;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 174
    move-result-object v0

    .line 175
    iget-object v2, p0, Landroidx/room/u1;->f:Ljava/util/concurrent/Executor;

    .line 177
    if-eqz v2, :cond_11

    .line 179
    invoke-static {v2}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 182
    move-result-object v2

    .line 183
    invoke-interface {v0, v2}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 186
    move-result-object v0

    .line 187
    iput-object v0, p0, Landroidx/room/u1;->d:Lkotlin/coroutines/CoroutineContext;

    .line 189
    :goto_1
    iget-boolean v0, p1, Landroidx/room/p;->f:Z

    .line 191
    iput-boolean v0, p0, Landroidx/room/u1;->j:Z

    .line 193
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 195
    const-string v2, "connectionManager"

    .line 197
    if-eqz v0, :cond_10

    .line 199
    invoke-virtual {v0}, Landroidx/room/p1;->I()Lv3/e;

    .line 202
    move-result-object v0

    .line 203
    if-nez v0, :cond_5

    .line 205
    :cond_4
    move-object v0, v1

    .line 206
    goto :goto_3

    .line 207
    :cond_5
    :goto_2
    instance-of v4, v0, Landroidx/room/support/x;

    .line 209
    if-eqz v4, :cond_6

    .line 211
    goto :goto_3

    .line 212
    :cond_6
    instance-of v4, v0, Landroidx/room/r;

    .line 214
    if-eqz v4, :cond_4

    .line 216
    check-cast v0, Landroidx/room/r;

    .line 218
    invoke-interface {v0}, Landroidx/room/r;->c()Lv3/e;

    .line 221
    move-result-object v0

    .line 222
    goto :goto_2

    .line 223
    :goto_3
    check-cast v0, Landroidx/room/support/x;

    .line 225
    if-eqz v0, :cond_7

    .line 227
    invoke-virtual {v0, p1}, Landroidx/room/support/x;->e(Landroidx/room/p;)V

    .line 230
    :cond_7
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 232
    if-eqz v0, :cond_f

    .line 234
    invoke-virtual {v0}, Landroidx/room/p1;->I()Lv3/e;

    .line 237
    move-result-object v0

    .line 238
    if-nez v0, :cond_9

    .line 240
    :cond_8
    move-object v0, v1

    .line 241
    goto :goto_5

    .line 242
    :cond_9
    :goto_4
    instance-of v2, v0, Landroidx/room/support/p;

    .line 244
    if-eqz v2, :cond_a

    .line 246
    goto :goto_5

    .line 247
    :cond_a
    instance-of v2, v0, Landroidx/room/r;

    .line 249
    if-eqz v2, :cond_8

    .line 251
    check-cast v0, Landroidx/room/r;

    .line 253
    invoke-interface {v0}, Landroidx/room/r;->c()Lv3/e;

    .line 256
    move-result-object v0

    .line 257
    goto :goto_4

    .line 258
    :goto_5
    check-cast v0, Landroidx/room/support/p;

    .line 260
    if-eqz v0, :cond_c

    .line 262
    invoke-virtual {v0}, Landroidx/room/support/p;->a()Landroidx/room/support/b;

    .line 265
    move-result-object v2

    .line 266
    iput-object v2, p0, Landroidx/room/u1;->l:Landroidx/room/support/b;

    .line 268
    invoke-virtual {v0}, Landroidx/room/support/p;->a()Landroidx/room/support/b;

    .line 271
    move-result-object v2

    .line 272
    iget-object v4, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 274
    if-eqz v4, :cond_b

    .line 276
    invoke-virtual {v2, v4}, Landroidx/room/support/b;->m(Lkotlinx/coroutines/r0;)V

    .line 279
    invoke-virtual {p0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 282
    move-result-object v1

    .line 283
    invoke-virtual {v0}, Landroidx/room/support/p;->a()Landroidx/room/support/b;

    .line 286
    move-result-object v0

    .line 287
    invoke-virtual {v1, v0}, Landroidx/room/s0;->J(Landroidx/room/support/b;)V

    .line 290
    goto :goto_6

    .line 291
    :cond_b
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 294
    throw v1

    .line 295
    :cond_c
    :goto_6
    iget-object v0, p1, Landroidx/room/p;->j:Landroid/content/Intent;

    .line 297
    if-eqz v0, :cond_e

    .line 299
    iget-object v0, p1, Landroidx/room/p;->b:Ljava/lang/String;

    .line 301
    if-eqz v0, :cond_d

    .line 303
    invoke-virtual {p0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 306
    move-result-object v0

    .line 307
    iget-object v1, p1, Landroidx/room/p;->a:Landroid/content/Context;

    .line 309
    iget-object v2, p1, Landroidx/room/p;->b:Ljava/lang/String;

    .line 311
    iget-object p1, p1, Landroidx/room/p;->j:Landroid/content/Intent;

    .line 313
    invoke-virtual {v0, v1, v2, p1}, Landroidx/room/s0;->w(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V

    .line 316
    return-void

    .line 317
    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 319
    const-string v0, "Required value was null."

    .line 321
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 324
    throw p1

    .line 325
    :cond_e
    return-void

    .line 326
    :cond_f
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 329
    throw v1

    .line 330
    :cond_10
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 333
    throw v1

    .line 334
    :cond_11
    const-string p1, "internalTransactionExecutor"

    .line 336
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 339
    throw v1

    .line 340
    :cond_12
    const-string p1, "internalQueryExecutor"

    .line 342
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 345
    throw v1
.end method

.method protected final V(Lu3/c;)V
    .locals 1
    .param p1    # Lu3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "connection"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Landroidx/room/s0;->x(Lu3/c;)V

    .line 13
    return-void
.end method

.method protected W(Lv3/d;)V
    .locals 1
    .param p1    # Lv3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "No longer called by generated"
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/sqlite/driver/d;

    .line 8
    invoke-direct {v0, p1}, Landroidx/sqlite/driver/d;-><init>(Lv3/d;)V

    .line 11
    invoke-virtual {p0, v0}, Landroidx/room/u1;->V(Lu3/c;)V

    .line 14
    return-void
.end method

.method public final X()Z
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public Y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->l:Landroidx/room/support/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/room/support/b;->o()Z

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-virtual {v0}, Landroidx/room/p1;->L()Z

    .line 17
    move-result v0

    .line 18
    return v0

    .line 19
    :cond_1
    const-string v0, "connectionManager"

    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 24
    const/4 v0, 0x0

    .line 25
    throw v0
.end method

.method public final Z()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->l:Landroidx/room/support/b;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/room/support/b;->j()Lv3/d;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0}, Lv3/d;->isOpen()Z

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 20
    if-eqz v0, :cond_2

    .line 22
    invoke-virtual {v0}, Landroidx/room/p1;->L()Z

    .line 25
    move-result v0

    .line 26
    return v0

    .line 27
    :cond_2
    const-string v0, "connectionManager"

    .line 29
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 32
    const/4 v0, 0x0

    .line 33
    throw v0
.end method

.method protected final varargs c0(Z[Ljava/lang/String;)V
    .locals 2
    .param p2    # [Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "tableNames"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 9
    invoke-virtual {p0}, Landroidx/room/u1;->i()V

    .line 12
    new-instance v0, Landroidx/room/u1$k;

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, p1, p2, v1}, Landroidx/room/u1$k;-><init>(Landroidx/room/u1;Z[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 18
    invoke-static {v0}, Landroidx/room/coroutines/t;->a(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 21
    return-void
.end method

.method public d0(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "query"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 9
    invoke-virtual {p0}, Landroidx/room/u1;->i()V

    .line 12
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lv3/b;

    .line 22
    invoke-direct {v1, p1, p2}, Lv3/b;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 25
    invoke-interface {v0, v1}, Lv3/d;->S3(Lv3/g;)Landroid/database/Cursor;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final e0(Lv3/g;)Landroid/database/Cursor;
    .locals 2
    .param p1    # Lv3/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "query"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-static {p0, p1, v0, v1, v0}, Landroidx/room/u1;->g0(Landroidx/room/u1;Lv3/g;Landroid/os/CancellationSignal;ILjava/lang/Object;)Landroid/database/Cursor;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public f0(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 1
    .param p1    # Lv3/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/CancellationSignal;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "query"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 9
    invoke-virtual {p0}, Landroidx/room/u1;->i()V

    .line 12
    if-eqz p2, :cond_0

    .line 14
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p1, p2}, Lv3/d;->S1(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p2, p1}, Lv3/d;->S3(Lv3/g;)Landroid/database/Cursor;

    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public final g(Lkotlin/reflect/KClass;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "kclass"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "converter"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/room/u1;->n:Ljava/util/Map;

    .line 13
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public h()V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/room/u1;->j:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/room/u1;->X()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 15
    const-string v1, "Cannot access database on the main thread since it may potentially lock the UI for a long period of time."

    .line 17
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    throw v0
.end method

.method public h0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/util/concurrent/Callable;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TV;>;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "body"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/room/s1;

    .line 8
    invoke-direct {v0, p1}, Landroidx/room/s1;-><init>(Ljava/util/concurrent/Callable;)V

    .line 11
    invoke-direct {p0, v0}, Landroidx/room/u1;->i0(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public i()V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Landroidx/room/u1;->R()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-direct {p0}, Landroidx/room/u1;->a0()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    const-string v1, "Cannot access database on a different coroutine context inherited from a suspending transaction."

    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw v0

    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public j()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "beginTransaction() is deprecated"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "runInTransaction(Runnable)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 4
    invoke-direct {p0}, Landroidx/room/u1;->T()V

    .line 7
    return-void
.end method

.method public j0(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "body"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/room/q1;

    .line 8
    invoke-direct {v0, p1}, Landroidx/room/q1;-><init>(Ljava/lang/Runnable;)V

    .line 11
    invoke-direct {p0, v0}, Landroidx/room/u1;->i0(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 14
    return-void
.end method

.method public abstract k()V
    .annotation build Landroidx/annotation/n1;
    .end annotation
.end method

.method public l()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->i:Lo3/c;

    .line 3
    invoke-virtual {v0}, Lo3/c;->b()V

    .line 6
    return-void
.end method

.method public m(Ljava/lang/String;)Lv3/i;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "sql"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 9
    invoke-virtual {p0}, Landroidx/room/u1;->i()V

    .line 12
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, p1}, Lv3/d;->W3(Ljava/lang/String;)Lv3/i;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public n(Ljava/util/Map;)Ljava/util/List;
    .locals 3
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KClass<",
            "+",
            "Landroidx/room/migration/a;",
            ">;+",
            "Landroidx/room/migration/a;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/room/migration/b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "autoMigrationSpecs"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 8
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Lkotlin/collections/MapsKt;->j(I)I

    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 19
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/lang/Iterable;

    .line 25
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    move-result-object p1

    .line 29
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Ljava/util/Map$Entry;

    .line 41
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Lkotlin/reflect/KClass;

    .line 47
    invoke-static {v2}, Lkotlin/jvm/JvmClassMappingKt;->e(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 50
    move-result-object v2

    .line 51
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/room/u1;->u(Ljava/util/Map;)Ljava/util/List;

    .line 62
    move-result-object p1

    .line 63
    return-object p1
.end method

.method public n0()V
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        message = "setTransactionSuccessful() is deprecated"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "runInTransaction(Runnable)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->B()Lv3/e;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lv3/e;->getWritableDatabase()Lv3/d;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lv3/d;->d3()V

    .line 12
    return-void
.end method

.method public final o0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/room/u1;->o:Z

    .line 3
    return-void
.end method

.method public final p(Landroidx/room/p;)Landroidx/room/p1;
    .locals 3
    .param p1    # Landroidx/room/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "configuration"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/room/u1;->r()Landroidx/room/d2;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate"

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    check-cast v0, Landroidx/room/c2;
    :try_end_0
    .catch Lkotlin/NotImplementedError; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-nez v0, :cond_0

    .line 21
    new-instance v0, Landroidx/room/p1;

    .line 23
    new-instance v1, Landroidx/room/r1;

    .line 25
    invoke-direct {v1, p0}, Landroidx/room/r1;-><init>(Landroidx/room/u1;)V

    .line 28
    new-instance v2, Landroidx/room/u1$i;

    .line 30
    invoke-direct {v2, p0}, Landroidx/room/u1$i;-><init>(Ljava/lang/Object;)V

    .line 33
    invoke-direct {v0, p1, v1, v2}, Landroidx/room/p1;-><init>(Landroidx/room/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    new-instance v1, Landroidx/room/p1;

    .line 39
    new-instance v2, Landroidx/room/u1$j;

    .line 41
    invoke-direct {v2, p0}, Landroidx/room/u1$j;-><init>(Ljava/lang/Object;)V

    .line 44
    invoke-direct {v1, p1, v0, v2}, Landroidx/room/p1;-><init>(Landroidx/room/p;Landroidx/room/c2;Lkotlin/jvm/functions/Function2;)V

    .line 47
    move-object v0, v1

    .line 48
    :goto_1
    return-object v0
.end method

.method protected abstract q()Landroidx/room/s0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public final q0(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/room/v2;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->g:Landroidx/room/p1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Landroidx/room/p1;->C(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const-string p1, "connectionManager"

    .line 12
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 15
    const/4 p1, 0x0

    .line 16
    throw p1
.end method

.method protected r()Landroidx/room/d2;
    .locals 3
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/NotImplementedError;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lkotlin/NotImplementedError;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    throw v0
.end method

.method protected s(Landroidx/room/p;)Lv3/e;
    .locals 2
    .param p1    # Landroidx/room/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "No longer implemented by generated"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "config"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p1, Lkotlin/NotImplementedError;

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {p1, v0, v1, v0}, Lkotlin/NotImplementedError;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    throw p1
.end method

.method public t()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "endTransaction() is deprecated"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "runInTransaction(Runnable)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/room/u1;->U()V

    .line 4
    return-void
.end method

.method public u(Ljava/util/Map;)Ljava/util/List;
    .locals 1
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/room/migration/a;",
            ">;",
            "Landroidx/room/migration/a;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/room/migration/b;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "No longer implemented by generated"
    .end annotation

    .annotation build Lkotlin/jvm/JvmSuppressWildcards;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "autoMigrationSpecs"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 8
    return-object p1
.end method

.method public final v()Lo3/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->i:Lo3/c;

    .line 3
    return-object v0
.end method

.method public final w()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->c:Lkotlinx/coroutines/r0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "coroutineScope"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final x()Lu3/d;
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->b:Landroidx/room/p;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, v0, Landroidx/room/p;->u:Lu3/d;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    const-string v1, "No SQLiteDriver was configured with Room."

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    throw v0

    .line 18
    :cond_1
    const-string v0, "configuration"

    .line 20
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 23
    const/4 v0, 0x0

    .line 24
    throw v0
.end method

.method public y()Landroidx/room/s0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/u1;->h:Landroidx/room/s0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "internalTracker"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method
