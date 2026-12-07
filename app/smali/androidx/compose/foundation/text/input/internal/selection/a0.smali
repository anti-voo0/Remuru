.class public final Landroidx/compose/foundation/text/input/internal/selection/a0;
.super Ljava/lang/Object;
.source "TextFieldSelectionState.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/selection/a0$a;,
        Landroidx/compose/foundation/text/input/internal/selection/a0$b;,
        Landroidx/compose/foundation/text/input/internal/selection/a0$c;,
        Landroidx/compose/foundation/text/input/internal/selection/a0$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n+ 9 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1977:1\n1469#1:2070\n1469#1:2071\n1510#1:2072\n1510#1:2073\n1566#1:2074\n1566#1:2075\n85#2:1978\n117#2,2:1979\n85#2:1981\n117#2,2:1982\n85#2:1984\n117#2,2:1985\n85#2:1989\n117#2,2:1990\n85#2:1992\n117#2,2:1993\n85#2:1995\n117#2,2:1996\n85#2:1998\n117#2,2:1999\n85#2:2001\n117#2,2:2002\n85#2:2041\n278#3:1987\n278#3:1988\n30#3:2047\n30#3:2054\n273#3:2076\n273#3:2077\n1#4:2004\n614#5,7:2005\n54#6:2012\n85#7:2013\n53#7,3:2048\n70#7:2052\n53#7,3:2055\n70#7:2059\n60#7:2062\n60#7:2065\n70#7:2068\n744#8,23:2014\n1918#9,4:2037\n72#10,5:2042\n69#11:2051\n69#11:2058\n65#11:2061\n65#11:2064\n69#11:2067\n23#12:2053\n23#12:2060\n23#12:2063\n23#12:2066\n23#12:2069\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1456#1:2070\n1490#1:2071\n1499#1:2072\n1533#1:2073\n1554#1:2074\n1621#1:2075\n162#1:1978\n162#1:1979,2\n180#1:1981\n180#1:1982,2\n198#1:1984\n198#1:1985,2\n230#1:1989\n230#1:1990,2\n243#1:1992\n243#1:1993,2\n246#1:1995\n246#1:1996,2\n252#1:1998\n252#1:1999,2\n255#1:2001\n255#1:2002,2\n1278#1:2041\n213#1:1987\n218#1:1988\n1339#1:2047\n1343#1:2054\n667#1:2076\n1152#1:2077\n336#1:2005,7\n414#1:2012\n414#1:2013\n1339#1:2048,3\n1340#1:2052\n1343#1:2055,3\n1344#1:2059\n1346#1:2062\n1347#1:2065\n1349#1:2068\n609#1:2014,23\n1217#1:2037,4\n1321#1:2042,5\n1340#1:2051\n1344#1:2058\n1346#1:2061\n1347#1:2064\n1349#1:2067\n1340#1:2053\n1344#1:2060\n1346#1:2063\n1347#1:2066\n1349#1:2069\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ee\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u00087\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001:\u0006\u008c\u0001\u0090\u0001\u0094\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u0008\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0014\u0010#\u001a\u00020\"*\u00020!H\u0082@\u00a2\u0006\u0004\u0008#\u0010$J\u001c\u0010&\u001a\u00020\"*\u00020!2\u0006\u0010%\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008&\u0010\'J\u0010\u0010(\u001a\u00020\"H\u0082@\u00a2\u0006\u0004\u0008(\u0010)J\u0010\u0010*\u001a\u00020\"H\u0082@\u00a2\u0006\u0004\u0008*\u0010)J\u000f\u0010+\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u00080\u00101J\u0010\u00102\u001a\u00020\"H\u0082@\u00a2\u0006\u0004\u00082\u0010)J\u0018\u00104\u001a\u00020\"2\u0006\u00103\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u00086\u00101J9\u0010>\u001a\u00020:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0008\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010%\u001a\u00020\u00082\u0006\u0010=\u001a\u00020<H\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008B\u0010CJ\r\u0010D\u001a\u00020\u001d\u00a2\u0006\u0004\u0008D\u0010,J\r\u0010E\u001a\u00020\u001d\u00a2\u0006\u0004\u0008E\u0010,JE\u0010J\u001a\u00020\"2\u0006\u0010G\u001a\u00020F2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010I\u001a\u00020H2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u0008\u00a2\u0006\u0004\u0008J\u0010KJ\u0014\u0010L\u001a\u00020\"*\u00020!H\u0086@\u00a2\u0006\u0004\u0008L\u0010$J\u001c\u0010M\u001a\u00020\"*\u00020!2\u0006\u0010%\u001a\u00020\u0008H\u0086@\u00a2\u0006\u0004\u0008M\u0010\'J\u0010\u0010N\u001a\u00020\"H\u0086@\u00a2\u0006\u0004\u0008N\u0010)J\u0015\u0010Q\u001a\u00020\"2\u0006\u0010P\u001a\u00020O\u00a2\u0006\u0004\u0008Q\u0010RJ\r\u0010S\u001a\u00020\"\u00a2\u0006\u0004\u0008S\u00101J\u0014\u0010T\u001a\u00020\"*\u00020!H\u0086@\u00a2\u0006\u0004\u0008T\u0010$J:\u0010Z\u001a\u00020\"*\u00020!2\u0008\u0010V\u001a\u0004\u0018\u00010U2\u000c\u0010X\u001a\u0008\u0012\u0004\u0012\u00020\"0W2\u000c\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020\"0WH\u0086@\u00a2\u0006\u0004\u0008Z\u0010[J\u0015\u0010]\u001a\u00020\u00082\u0006\u0010\\\u001a\u00020-\u00a2\u0006\u0004\u0008]\u0010^J\"\u0010_\u001a\u00020\"*\u00020!2\u000c\u0010X\u001a\u0008\u0012\u0004\u0012\u00020\"0WH\u0086@\u00a2\u0006\u0004\u0008_\u0010`J\r\u0010a\u001a\u00020\"\u00a2\u0006\u0004\u0008a\u00101J\u001f\u0010b\u001a\u00020A2\u0006\u0010%\u001a\u00020\u00082\u0006\u0010@\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008b\u0010cJ\u001d\u0010g\u001a\u00020\"2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020-\u00a2\u0006\u0004\u0008g\u0010hJ\r\u0010i\u001a\u00020\"\u00a2\u0006\u0004\u0008i\u00101J\r\u0010j\u001a\u00020\u0008\u00a2\u0006\u0004\u0008j\u0010\u0018J\u0010\u0010k\u001a\u00020\u0008H\u0086\u0008\u00a2\u0006\u0004\u0008k\u0010\u0018J\u0010\u0010l\u001a\u00020\"H\u0086@\u00a2\u0006\u0004\u0008l\u0010)J\u000f\u0010n\u001a\u0004\u0018\u00010m\u00a2\u0006\u0004\u0008n\u0010oJ\r\u0010p\u001a\u00020\u0008\u00a2\u0006\u0004\u0008p\u0010\u0018J\u0010\u0010q\u001a\u00020\u0008H\u0086\u0008\u00a2\u0006\u0004\u0008q\u0010\u0018J\u001a\u0010s\u001a\u00020\"2\u0008\u0008\u0002\u0010r\u001a\u00020\u0008H\u0086@\u00a2\u0006\u0004\u0008s\u0010tJ\u001b\u0010u\u001a\u0004\u0018\u00010m2\u0008\u0008\u0002\u0010r\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008u\u0010vJ\u0010\u0010w\u001a\u00020\"H\u0086@\u00a2\u0006\u0004\u0008w\u0010)J\r\u0010x\u001a\u00020\u0008\u00a2\u0006\u0004\u0008x\u0010\u0018J\u0010\u0010y\u001a\u00020\u0008H\u0086\u0008\u00a2\u0006\u0004\u0008y\u0010\u0018J\u0010\u0010z\u001a\u00020\"H\u0086@\u00a2\u0006\u0004\u0008z\u0010)J\u0017\u0010|\u001a\u00020\"2\u0006\u0010{\u001a\u00020mH\u0000\u00a2\u0006\u0004\u0008|\u0010}J\r\u0010~\u001a\u00020\u0008\u00a2\u0006\u0004\u0008~\u0010\u0018J\r\u0010\u007f\u001a\u00020\"\u00a2\u0006\u0004\u0008\u007f\u00101J\u000f\u0010\u0080\u0001\u001a\u00020\u0008\u00a2\u0006\u0005\u0008\u0080\u0001\u0010\u0018J\u000f\u0010\u0081\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u0081\u0001\u00101J\u000f\u0010\u0082\u0001\u001a\u00020\"\u00a2\u0006\u0005\u0008\u0082\u0001\u00101J_\u0010\u008a\u0001\u001a\u00020:2\u0007\u0010\u0083\u0001\u001a\u00020\u001b2\u0007\u0010\u0084\u0001\u001a\u0002072\u0007\u0010\u0085\u0001\u001a\u0002072\u0006\u0010%\u001a\u00020\u00082\u0006\u0010=\u001a\u00020<2\t\u0008\u0002\u0010\u0086\u0001\u001a\u00020\u00082\t\u0008\u0002\u0010\u0087\u0001\u001a\u00020\u00082\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0000\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u008c\u0001\u0010\u008d\u0001\u001a\u0006\u0008\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001\u001a\u0006\u0008\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001R\'\u0010\u000b\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0096\u0001\u0010\u0097\u0001\u001a\u0005\u0008\u0098\u0001\u0010\u0018\"\u0006\u0008\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u000c\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009b\u0001\u0010\u0097\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009e\u0001\u0010\u009f\u0001R \u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\u001a\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R\u0018\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001R\'\u0010\t\u001a\u00020\u00082\u0006\u0010{\u001a\u00020\u00088\u0006@BX\u0086\u000e\u00a2\u0006\u000f\n\u0006\u0008\u00a6\u0001\u0010\u0097\u0001\u001a\u0005\u0008\u00a7\u0001\u0010\u0018R\'\u0010\n\u001a\u00020\u00082\u0006\u0010{\u001a\u00020\u00088\u0006@BX\u0086\u000e\u00a2\u0006\u000f\n\u0006\u0008\u00a8\u0001\u0010\u0097\u0001\u001a\u0005\u0008\u00a9\u0001\u0010\u0018R*\u0010G\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001\u001a\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001\"\u0006\u0008\u00ae\u0001\u0010\u00af\u0001R\u001b\u0010\u00b2\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001R2\u0010\u00b8\u0001\u001a\u00020\u00082\u0007\u0010\u00b3\u0001\u001a\u00020\u00088F@FX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001\u001a\u0005\u0008\u00b6\u0001\u0010\u0018\"\u0006\u0008\u00b7\u0001\u0010\u009a\u0001R1\u0010\u00bf\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010W8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001\u001a\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001\"\u0006\u0008\u00bd\u0001\u0010\u00be\u0001R4\u0010\u00c4\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u00c0\u0001\u0018\u00010W8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00c1\u0001\u0010\u00ba\u0001\u001a\u0006\u0008\u00c2\u0001\u0010\u00bc\u0001\"\u0006\u0008\u00c3\u0001\u0010\u00be\u0001R3\u0010\u00ca\u0001\u001a\u00020-2\u0007\u0010\u00b3\u0001\u001a\u00020-8B@BX\u0082\u008e\u0002\u00a2\u0006\u0018\n\u0006\u0008\u00c5\u0001\u0010\u00b5\u0001\u001a\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001\"\u0006\u0008\u00c8\u0001\u0010\u00c9\u0001R3\u0010\u00ce\u0001\u001a\u00020-2\u0007\u0010\u00b3\u0001\u001a\u00020-8B@BX\u0082\u008e\u0002\u00a2\u0006\u0018\n\u0006\u0008\u00cb\u0001\u0010\u00b5\u0001\u001a\u0006\u0008\u00cc\u0001\u0010\u00c7\u0001\"\u0006\u0008\u00cd\u0001\u0010\u00c9\u0001R7\u0010\u00d4\u0001\u001a\u0004\u0018\u00010d2\t\u0010\u00b3\u0001\u001a\u0004\u0018\u00010d8F@FX\u0086\u008e\u0002\u00a2\u0006\u0018\n\u0006\u0008\u00cf\u0001\u0010\u00b5\u0001\u001a\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001\"\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001R5\u0010\u00db\u0001\u001a\u00030\u00d5\u00012\u0008\u0010\u00b3\u0001\u001a\u00030\u00d5\u00018F@FX\u0086\u008e\u0002\u00a2\u0006\u0018\n\u0006\u0008\u00d6\u0001\u0010\u00b5\u0001\u001a\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001\"\u0006\u0008\u00d9\u0001\u0010\u00da\u0001R2\u0010\u00df\u0001\u001a\u00020\u00082\u0007\u0010\u00b3\u0001\u001a\u00020\u00088F@FX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u00dc\u0001\u0010\u00b5\u0001\u001a\u0005\u0008\u00dd\u0001\u0010\u0018\"\u0006\u0008\u00de\u0001\u0010\u009a\u0001R1\u0010P\u001a\u00020O2\u0007\u0010\u00b3\u0001\u001a\u00020O8B@BX\u0082\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u00e0\u0001\u0010\u00b5\u0001\u001a\u0006\u0008\u00e1\u0001\u0010\u00e2\u0001\"\u0005\u0008\u00e3\u0001\u0010RR2\u0010\u00e7\u0001\u001a\u00020\u00082\u0007\u0010\u00b3\u0001\u001a\u00020\u00088F@@X\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0006\u0008\u00e4\u0001\u0010\u00b5\u0001\u001a\u0005\u0008\u00e5\u0001\u0010\u0018\"\u0006\u0008\u00e6\u0001\u0010\u009a\u0001R\u001c\u0010\u00eb\u0001\u001a\u0005\u0018\u00010\u00e8\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e9\u0001\u0010\u00ea\u0001R\u0018\u0010\u00ed\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00ec\u0001\u0010sR,\u0010\u00f4\u0001\u001a\u0005\u0018\u00010\u00ee\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0081\u0001\u0010\u00ef\u0001\u001a\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001\"\u0006\u0008\u00f2\u0001\u0010\u00f3\u0001R \u0010\u00f7\u0001\u001a\u0004\u0018\u00010\u001d8@X\u0080\u0084\u0002\u00a2\u0006\u000e\n\u0005\u0008\u001e\u0010\u00f5\u0001\u001a\u0005\u0008\u00f6\u0001\u0010,R\u0019\u0010\u00fa\u0001\u001a\u00030\u00f8\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008 \u0010\u00f9\u0001R\u0017\u0010\u00fc\u0001\u001a\u00020-8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00fb\u0001\u0010\u00c7\u0001R\u001a\u0010\u0080\u0002\u001a\u0005\u0018\u00010\u00fd\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00fe\u0001\u0010\u00ff\u0001R\u0014\u0010\u0082\u0002\u001a\u00020-8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0081\u0002\u0010\u00c7\u0001R\u0016\u0010\u0084\u0002\u001a\u00020\u00088@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0083\u0002\u0010\u0018\u00a8\u0006\u0085\u0002"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "enabled",
        "readOnly",
        "isFocused",
        "isPassword",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "toolbarRequester",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/foundation/text/selection/b0;",
        "platformSelectionBehaviors",
        "Landroidx/compose/ui/platform/h1;",
        "clipboard",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/unit/e;ZZZZLandroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/text/selection/b0;Landroidx/compose/ui/platform/h1;)V",
        "K0",
        "()Z",
        "Landroidx/compose/ui/text/m4;",
        "layoutResult",
        "Landroidx/compose/foundation/text/input/m;",
        "visualText",
        "Lo0/j;",
        "A",
        "(Landroidx/compose/ui/text/m4;Landroidx/compose/foundation/text/input/m;)Lo0/j;",
        "B",
        "Landroidx/compose/ui/input/pointer/n0;",
        "",
        "R",
        "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isStartHandle",
        "X",
        "(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "R0",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "T0",
        "g0",
        "()Lo0/j;",
        "Lo0/g;",
        "r0",
        "(Z)J",
        "P0",
        "()V",
        "Y0",
        "contentRect",
        "p1",
        "(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "I0",
        "",
        "rawStartOffset",
        "rawEndOffset",
        "Landroidx/compose/ui/text/t4;",
        "previousSelection",
        "Landroidx/compose/foundation/text/selection/c1;",
        "adjustment",
        "C0",
        "(IILandroidx/compose/ui/text/t4;ZLandroidx/compose/foundation/text/selection/c1;)J",
        "includePosition",
        "Landroidx/compose/foundation/text/input/internal/selection/g;",
        "i0",
        "(Z)Landroidx/compose/foundation/text/input/internal/selection/g;",
        "j0",
        "p0",
        "Lq0/a;",
        "hapticFeedBack",
        "Landroidx/compose/foundation/text/input/internal/selection/q0;",
        "showTextToolbar",
        "s1",
        "(Lq0/a;Landroidx/compose/ui/platform/h1;Landroidx/compose/foundation/text/input/internal/selection/q0;Landroidx/compose/ui/unit/e;ZZZ)V",
        "M",
        "b1",
        "q1",
        "Landroidx/compose/foundation/text/input/internal/selection/r0;",
        "textToolbarState",
        "x1",
        "(Landroidx/compose/foundation/text/input/internal/selection/r0;)V",
        "f0",
        "e0",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Lkotlin/Function0;",
        "requestFocus",
        "showKeyboard",
        "d0",
        "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "offset",
        "Z0",
        "(J)Z",
        "r1",
        "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Q0",
        "z0",
        "(ZZ)Landroidx/compose/foundation/text/input/internal/selection/g;",
        "Landroidx/compose/foundation/text/m4;",
        "handle",
        "position",
        "u1",
        "(Landroidx/compose/foundation/text/m4;J)V",
        "H",
        "E",
        "L0",
        "N",
        "Landroidx/compose/ui/text/f;",
        "O",
        "()Landroidx/compose/ui/text/f;",
        "D",
        "J0",
        "cancelSelection",
        "I",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "K",
        "(Z)Landroidx/compose/ui/text/f;",
        "t1",
        "F",
        "O0",
        "X0",
        "value",
        "W0",
        "(Landroidx/compose/ui/text/f;)V",
        "G",
        "a1",
        "C",
        "z",
        "Q",
        "textFieldCharSequence",
        "startOffset",
        "endOffset",
        "allowPreviousSelectionCollapsed",
        "isStartOfSelection",
        "Lq0/b;",
        "hapticFeedbackType",
        "v1",
        "(Landroidx/compose/foundation/text/input/m;IIZLandroidx/compose/foundation/text/selection/c1;ZZLq0/b;)J",
        "a",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "D0",
        "()Landroidx/compose/foundation/text/input/internal/n7;",
        "b",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "F0",
        "()Landroidx/compose/foundation/text/input/internal/d7;",
        "c",
        "Landroidx/compose/ui/unit/e;",
        "d",
        "Z",
        "M0",
        "e1",
        "(Z)V",
        "e",
        "f",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "g",
        "Lkotlinx/coroutines/r0;",
        "h",
        "Landroidx/compose/foundation/text/selection/b0;",
        "t0",
        "()Landroidx/compose/foundation/text/selection/b0;",
        "i",
        "Landroidx/compose/ui/platform/h1;",
        "j",
        "o0",
        "k",
        "w0",
        "l",
        "Lq0/a;",
        "s0",
        "()Lq0/a;",
        "f1",
        "(Lq0/a;)V",
        "m",
        "Landroidx/compose/foundation/text/input/internal/selection/q0;",
        "textToolbarHandler",
        "<set-?>",
        "n",
        "Landroidx/compose/runtime/e5;",
        "N0",
        "g1",
        "isInTouchMode",
        "o",
        "Lkotlin/jvm/functions/Function0;",
        "y0",
        "()Lkotlin/jvm/functions/Function0;",
        "k1",
        "(Lkotlin/jvm/functions/Function0;)V",
        "requestAutofillAction",
        "Landroidx/compose/foundation/content/internal/c;",
        "p",
        "x0",
        "j1",
        "receiveContentConfiguration",
        "q",
        "B0",
        "()J",
        "m1",
        "(J)V",
        "startTextLayoutPositionInWindow",
        "r",
        "v0",
        "i1",
        "rawHandleDragPosition",
        "s",
        "m0",
        "()Landroidx/compose/foundation/text/m4;",
        "d1",
        "(Landroidx/compose/foundation/text/m4;)V",
        "draggingHandle",
        "Landroidx/compose/foundation/text/input/internal/selection/a0$a;",
        "t",
        "l0",
        "()Landroidx/compose/foundation/text/input/internal/selection/a0$a;",
        "c1",
        "(Landroidx/compose/foundation/text/input/internal/selection/a0$a;)V",
        "directDragGestureInitiator",
        "u",
        "A0",
        "l1",
        "showCursorHandle",
        "v",
        "H0",
        "()Landroidx/compose/foundation/text/input/internal/selection/r0;",
        "o1",
        "w",
        "G0",
        "n1",
        "textToolbarShown",
        "Landroidx/compose/foundation/text/selection/f2;",
        "x",
        "Landroidx/compose/foundation/text/selection/f2;",
        "previousSelectionLayout",
        "y",
        "previousRawDragOffset",
        "Landroidx/compose/foundation/interaction/l$b;",
        "Landroidx/compose/foundation/interaction/l$b;",
        "u0",
        "()Landroidx/compose/foundation/interaction/l$b;",
        "h1",
        "(Landroidx/compose/foundation/interaction/l$b;)V",
        "pressInteraction",
        "Landroidx/compose/runtime/d9;",
        "k0",
        "derivedVisibleContentBounds",
        "Landroidx/compose/foundation/text/input/internal/selection/b;",
        "Landroidx/compose/foundation/text/input/internal/selection/b;",
        "clipboardPasteState",
        "h0",
        "currentTextLayoutPositionInWindow",
        "Landroidx/compose/ui/layout/j0;",
        "E0",
        "()Landroidx/compose/ui/layout/j0;",
        "textLayoutCoordinates",
        "q0",
        "handleDragPosition",
        "n0",
        "editable",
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
        "SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n+ 9 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1977:1\n1469#1:2070\n1469#1:2071\n1510#1:2072\n1510#1:2073\n1566#1:2074\n1566#1:2075\n85#2:1978\n117#2,2:1979\n85#2:1981\n117#2,2:1982\n85#2:1984\n117#2,2:1985\n85#2:1989\n117#2,2:1990\n85#2:1992\n117#2,2:1993\n85#2:1995\n117#2,2:1996\n85#2:1998\n117#2,2:1999\n85#2:2001\n117#2,2:2002\n85#2:2041\n278#3:1987\n278#3:1988\n30#3:2047\n30#3:2054\n273#3:2076\n273#3:2077\n1#4:2004\n614#5,7:2005\n54#6:2012\n85#7:2013\n53#7,3:2048\n70#7:2052\n53#7,3:2055\n70#7:2059\n60#7:2062\n60#7:2065\n70#7:2068\n744#8,23:2014\n1918#9,4:2037\n72#10,5:2042\n69#11:2051\n69#11:2058\n65#11:2061\n65#11:2064\n69#11:2067\n23#12:2053\n23#12:2060\n23#12:2063\n23#12:2066\n23#12:2069\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState\n*L\n1456#1:2070\n1490#1:2071\n1499#1:2072\n1533#1:2073\n1554#1:2074\n1621#1:2075\n162#1:1978\n162#1:1979,2\n180#1:1981\n180#1:1982,2\n198#1:1984\n198#1:1985,2\n230#1:1989\n230#1:1990,2\n243#1:1992\n243#1:1993,2\n246#1:1995\n246#1:1996,2\n252#1:1998\n252#1:1999,2\n255#1:2001\n255#1:2002,2\n1278#1:2041\n213#1:1987\n218#1:1988\n1339#1:2047\n1343#1:2054\n667#1:2076\n1152#1:2077\n336#1:2005,7\n414#1:2012\n414#1:2013\n1339#1:2048,3\n1340#1:2052\n1343#1:2055,3\n1344#1:2059\n1346#1:2062\n1347#1:2065\n1349#1:2068\n609#1:2014,23\n1217#1:2037,4\n1321#1:2042,5\n1340#1:2051\n1344#1:2058\n1346#1:2061\n1347#1:2064\n1349#1:2067\n1340#1:2053\n1344#1:2060\n1346#1:2063\n1347#1:2066\n1349#1:2069\n*E\n"
    }
.end annotation


# static fields
.field public static final C:I = 0x8


# instance fields
.field private final A:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Landroidx/compose/foundation/text/input/internal/selection/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final a:Landroidx/compose/foundation/text/input/internal/n7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/text/input/internal/d7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Z

.field private e:Z

.field private final f:Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/foundation/text/selection/b0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Landroidx/compose/ui/platform/h1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Z

.field private k:Z

.field private l:Lq0/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:Landroidx/compose/foundation/text/input/internal/selection/q0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private o:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private p:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/foundation/content/internal/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final q:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private x:Landroidx/compose/foundation/text/selection/f2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:I

.field private z:Landroidx/compose/foundation/interaction/l$b;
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

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/unit/e;ZZZZLandroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/text/selection/b0;Landroidx/compose/ui/platform/h1;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/text/selection/b0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/platform/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->c:Landroidx/compose/ui/unit/e;

    .line 10
    iput-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->d:Z

    .line 12
    iput-boolean p7, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 14
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->f:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 16
    iput-object p9, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->g:Lkotlinx/coroutines/r0;

    .line 18
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->h:Landroidx/compose/foundation/text/selection/b0;

    .line 20
    iput-object p11, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->i:Landroidx/compose/ui/platform/h1;

    .line 22
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->j:Z

    .line 24
    iput-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->k:Z

    .line 26
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    const/4 p2, 0x0

    .line 29
    const/4 p3, 0x2

    .line 30
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->n:Landroidx/compose/runtime/e5;

    .line 36
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Lo0/g;->b()J

    .line 44
    move-result-wide p4

    .line 45
    invoke-static {p4, p5}, Lo0/g;->d(J)Lo0/g;

    .line 48
    move-result-object p4

    .line 49
    invoke-static {p4, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 52
    move-result-object p4

    .line 53
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->q:Landroidx/compose/runtime/e5;

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Lo0/g;->b()J

    .line 61
    move-result-wide p4

    .line 62
    invoke-static {p4, p5}, Lo0/g;->d(J)Lo0/g;

    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->r:Landroidx/compose/runtime/e5;

    .line 72
    invoke-static {p2, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->s:Landroidx/compose/runtime/e5;

    .line 78
    sget-object p1, Landroidx/compose/foundation/text/input/internal/selection/a0$a;->None:Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 80
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 83
    move-result-object p1

    .line 84
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->t:Landroidx/compose/runtime/e5;

    .line 86
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 88
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 91
    move-result-object p4

    .line 92
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->u:Landroidx/compose/runtime/e5;

    .line 94
    sget-object p4, Landroidx/compose/foundation/text/input/internal/selection/r0;->None:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 96
    invoke-static {p4, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 99
    move-result-object p4

    .line 100
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->v:Landroidx/compose/runtime/e5;

    .line 102
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 105
    move-result-object p1

    .line 106
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->w:Landroidx/compose/runtime/e5;

    .line 108
    const/4 p1, -0x1

    .line 109
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->y:I

    .line 111
    new-instance p1, Landroidx/compose/foundation/text/input/internal/selection/s;

    .line 113
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/s;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 116
    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 119
    move-result-object p1

    .line 120
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->A:Landroidx/compose/runtime/d9;

    .line 122
    new-instance p1, Landroidx/compose/foundation/text/input/internal/selection/b;

    .line 124
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->i:Landroidx/compose/ui/platform/h1;

    .line 126
    invoke-direct {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/b;-><init>(Landroidx/compose/ui/platform/h1;)V

    .line 129
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->B:Landroidx/compose/foundation/text/input/internal/selection/b;

    .line 131
    return-void
.end method

.method private final A(Landroidx/compose/ui/text/m4;Landroidx/compose/foundation/text/input/m;)Lo0/j;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 24
    move-result-wide v0

    .line 25
    const/16 p2, 0x20

    .line 27
    shr-long/2addr v0, p2

    .line 28
    long-to-int v0, v0

    .line 29
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->c:Landroidx/compose/ui/unit/e;

    .line 35
    invoke-static {}, Landroidx/compose/foundation/text/v6;->a()F

    .line 38
    move-result v2

    .line 39
    invoke-interface {v1, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 42
    move-result v1

    .line 43
    float-to-double v1, v1

    .line 44
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 47
    move-result-wide v1

    .line 48
    double-to-float v1, v1

    .line 49
    const/high16 v2, 0x3f800000    # 1.0f

    .line 51
    cmpg-float v3, v1, v2

    .line 53
    if-gez v3, :cond_1

    .line 55
    move v1, v2

    .line 56
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2}, Landroidx/compose/ui/text/l4;->f()Landroidx/compose/ui/unit/x;

    .line 63
    move-result-object v2

    .line 64
    sget-object v3, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 66
    const/4 v4, 0x2

    .line 67
    if-ne v2, v3, :cond_2

    .line 69
    invoke-virtual {v0}, Lo0/j;->t()F

    .line 72
    move-result v2

    .line 73
    int-to-float v3, v4

    .line 74
    div-float v3, v1, v3

    .line 76
    add-float/2addr v3, v2

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-virtual {v0}, Lo0/j;->x()F

    .line 81
    move-result v2

    .line 82
    int-to-float v3, v4

    .line 83
    div-float v3, v1, v3

    .line 85
    sub-float v3, v2, v3

    .line 87
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 90
    move-result-wide v5

    .line 91
    shr-long p1, v5, p2

    .line 93
    long-to-int p1, p1

    .line 94
    int-to-float p1, p1

    .line 95
    int-to-float p2, v4

    .line 96
    div-float p2, v1, p2

    .line 98
    sub-float/2addr p1, p2

    .line 99
    cmpl-float v2, v3, p1

    .line 101
    if-lez v2, :cond_3

    .line 103
    move v3, p1

    .line 104
    :cond_3
    cmpg-float p1, v3, p2

    .line 106
    if-gez p1, :cond_4

    .line 108
    move v3, p2

    .line 109
    :cond_4
    float-to-int p1, v1

    .line 110
    rem-int/2addr p1, v4

    .line 111
    const/4 v1, 0x1

    .line 112
    if-ne p1, v1, :cond_5

    .line 114
    float-to-double v1, v3

    .line 115
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 118
    move-result-wide v1

    .line 119
    double-to-float p1, v1

    .line 120
    const/high16 v1, 0x3f000000    # 0.5f

    .line 122
    add-float/2addr p1, v1

    .line 123
    goto :goto_1

    .line 124
    :cond_5
    float-to-double v1, v3

    .line 125
    invoke-static {v1, v2}, Ljava/lang/Math;->rint(D)D

    .line 128
    move-result-wide v1

    .line 129
    double-to-float p1, v1

    .line 130
    :goto_1
    sub-float v1, p1, p2

    .line 132
    add-float/2addr p1, p2

    .line 133
    invoke-virtual {v0}, Lo0/j;->B()F

    .line 136
    move-result p2

    .line 137
    invoke-virtual {v0}, Lo0/j;->j()F

    .line 140
    move-result v0

    .line 141
    new-instance v2, Lo0/j;

    .line 143
    invoke-direct {v2, v1, p2, p1, v0}, Lo0/j;-><init>(FFFF)V

    .line 146
    return-object v2
.end method

.method private final B(Landroidx/compose/ui/text/m4;Landroidx/compose/foundation/text/input/m;)Lo0/j;
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 24
    move-result-wide v0

    .line 25
    const/16 v2, 0x20

    .line 27
    shr-long/2addr v0, v2

    .line 28
    long-to-int v0, v0

    .line 29
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 32
    move-result v0

    .line 33
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 36
    move-result-wide v3

    .line 37
    const-wide v5, 0xffffffffL

    .line 42
    and-long/2addr v3, v5

    .line 43
    long-to-int v1, v3

    .line 44
    invoke-virtual {p1, v1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 47
    move-result v1

    .line 48
    if-ne v0, v1, :cond_1

    .line 50
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 53
    move-result-wide v3

    .line 54
    shr-long v2, v3, v2

    .line 56
    long-to-int v2, v2

    .line 57
    const/4 v3, 0x1

    .line 58
    invoke-virtual {p1, v2, v3}, Landroidx/compose/ui/text/m4;->j(IZ)F

    .line 61
    move-result v2

    .line 62
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 65
    move-result-wide v7

    .line 66
    and-long v4, v7, v5

    .line 68
    long-to-int p2, v4

    .line 69
    invoke-virtual {p1, p2, v3}, Landroidx/compose/ui/text/m4;->j(IZ)F

    .line 72
    move-result p2

    .line 73
    new-instance v3, Lo0/j;

    .line 75
    invoke-static {v2, p2}, Ljava/lang/Math;->min(FF)F

    .line 78
    move-result v4

    .line 79
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->w(I)F

    .line 82
    move-result v0

    .line 83
    invoke-static {v2, p2}, Ljava/lang/Math;->max(FF)F

    .line 86
    move-result p2

    .line 87
    invoke-virtual {p1, v1}, Landroidx/compose/ui/text/m4;->n(I)F

    .line 90
    move-result p1

    .line 91
    invoke-direct {v3, v4, v0, p2, p1}, Lo0/j;-><init>(FFFF)V

    .line 94
    return-object v3

    .line 95
    :cond_1
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 98
    move-result-wide v0

    .line 99
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 102
    move-result v0

    .line 103
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 106
    move-result-wide v1

    .line 107
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 110
    move-result p2

    .line 111
    invoke-virtual {p1, v0, p2}, Landroidx/compose/ui/text/m4;->A(II)Landroidx/compose/ui/graphics/d4;

    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Landroidx/compose/ui/graphics/v0;

    .line 117
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/v0;->getBounds()Lo0/j;

    .line 120
    move-result-object p1

    .line 121
    return-object p1
.end method

.method private final B0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->q:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method private final C0(IILandroidx/compose/ui/text/t4;ZLandroidx/compose/foundation/text/selection/c1;)J
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1

    .line 19
    :cond_0
    if-nez p3, :cond_1

    .line 21
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->k()Landroidx/compose/foundation/text/selection/c1;

    .line 26
    move-result-object v0

    .line 27
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {p1, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 36
    move-result-wide p1

    .line 37
    return-wide p1

    .line 38
    :cond_1
    iget v4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->y:I

    .line 40
    if-eqz p3, :cond_2

    .line 42
    invoke-virtual {p3}, Landroidx/compose/ui/text/t4;->r()J

    .line 45
    move-result-wide v2

    .line 46
    :goto_0
    move-wide v5, v2

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    sget-object v0, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 56
    move-result-wide v2

    .line 57
    goto :goto_0

    .line 58
    :goto_1
    if-nez p3, :cond_3

    .line 60
    const/4 v0, 0x1

    .line 61
    :goto_2
    move v2, p1

    .line 62
    move v3, p2

    .line 63
    move v8, p4

    .line 64
    move v7, v0

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    const/4 v0, 0x0

    .line 67
    goto :goto_2

    .line 68
    :goto_3
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/text/selection/i2;->b(Landroidx/compose/ui/text/m4;IIIJZZ)Landroidx/compose/foundation/text/selection/f2;

    .line 71
    move-result-object p1

    .line 72
    if-eqz p3, :cond_4

    .line 74
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->x:Landroidx/compose/foundation/text/selection/f2;

    .line 76
    invoke-interface {p1, p2}, Landroidx/compose/foundation/text/selection/f2;->f(Landroidx/compose/foundation/text/selection/f2;)Z

    .line 79
    move-result p2

    .line 80
    if-nez p2, :cond_4

    .line 82
    invoke-virtual {p3}, Landroidx/compose/ui/text/t4;->r()J

    .line 85
    move-result-wide p1

    .line 86
    return-wide p1

    .line 87
    :cond_4
    invoke-interface {p5, p1}, Landroidx/compose/foundation/text/selection/c1;->a(Landroidx/compose/foundation/text/selection/f2;)Landroidx/compose/foundation/text/selection/w0;

    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2}, Landroidx/compose/foundation/text/selection/w0;->j()J

    .line 94
    move-result-wide p2

    .line 95
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->x:Landroidx/compose/foundation/text/selection/f2;

    .line 97
    if-eqz v8, :cond_5

    .line 99
    move p1, v2

    .line 100
    goto :goto_4

    .line 101
    :cond_5
    move p1, v3

    .line 102
    :goto_4
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->y:I

    .line 104
    return-wide p2
.end method

.method private final E0()Landroidx/compose/ui/layout/j0;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/d7;->k()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 16
    return-object v0

    .line 17
    :cond_0
    return-object v1
.end method

.method private final H0()Landroidx/compose/foundation/text/input/internal/selection/r0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->v:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 9
    return-object v0
.end method

.method private final I0()V
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->f:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->c()V

    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->m:Landroidx/compose/foundation/text/input/internal/selection/q0;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/selection/q0;->b()V

    .line 18
    :cond_1
    return-void
.end method

.method public static synthetic J(Landroidx/compose/foundation/text/input/internal/selection/a0;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    const/4 p4, 0x1

    .line 2
    and-int/2addr p3, p4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    move p1, p4

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final K0()Z
    .locals 6

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 12
    move-result-object v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 18
    move-result-object v3

    .line 19
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->j0()Lo0/j;

    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4}, Lo0/j;->l()J

    .line 26
    move-result-wide v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 30
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->E0()Landroidx/compose/ui/layout/j0;

    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/i3;->q(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0, v4, v5}, Landroidx/compose/foundation/text/selection/i3;->g(Lo0/j;J)Z

    .line 43
    move-result v0

    .line 44
    return v0

    .line 45
    :cond_1
    const/4 v0, 0x0

    .line 46
    return v0

    .line 47
    :catchall_0
    move-exception v4

    .line 48
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 51
    throw v4
.end method

.method public static synthetic L(Landroidx/compose/foundation/text/input/internal/selection/a0;ZILjava/lang/Object;)Landroidx/compose/ui/text/f;
    .locals 0

    .prologue
    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->K(Z)Landroidx/compose/ui/text/f;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final P(Landroidx/compose/foundation/text/input/internal/selection/a0;)Lo0/j;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H0()Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 21
    move-result-object v2

    .line 22
    sget-object v3, Landroidx/compose/foundation/text/input/internal/selection/r0;->Cursor:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 24
    if-eq v2, v3, :cond_1

    .line 26
    :cond_0
    if-nez v0, :cond_4

    .line 28
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H0()Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 31
    move-result-object v0

    .line 32
    sget-object v2, Landroidx/compose/foundation/text/input/internal/selection/r0;->Selection:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 34
    if-ne v0, v2, :cond_4

    .line 36
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m0()Landroidx/compose/foundation/text/m4;

    .line 39
    move-result-object v0

    .line 40
    if-nez v0, :cond_4

    .line 42
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->N0()Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_4

    .line 48
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->E0()Landroidx/compose/ui/layout/j0;

    .line 51
    move-result-object v0

    .line 52
    if-nez v0, :cond_2

    .line 54
    return-object v1

    .line 55
    :cond_2
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/i3;->q(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Lo0/j;->E()J

    .line 62
    move-result-wide v3

    .line 63
    invoke-interface {v0, v3, v4}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 66
    move-result-wide v3

    .line 67
    invoke-virtual {v2}, Lo0/j;->z()J

    .line 70
    move-result-wide v5

    .line 71
    invoke-static {v3, v4, v5, v6}, Lo0/k;->c(JJ)Lo0/j;

    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->g0()Lo0/j;

    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0, v0}, Lo0/j;->R(Lo0/j;)Z

    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_3

    .line 85
    return-object v1

    .line 86
    :cond_3
    invoke-virtual {p0, v0}, Lo0/j;->K(Lo0/j;)Lo0/j;

    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_4
    return-object v1
.end method

.method private final P0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->h0()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m1(J)V

    .line 8
    return-void
.end method

.method private final R(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/text/input/internal/selection/a0$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/input/internal/selection/a0$f;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->e:I

    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$f;

    .line 23
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$f;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v6, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->c:Ljava/lang/Object;

    .line 29
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v1, v6, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->e:I

    .line 33
    const/4 v2, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 36
    if-ne v1, v2, :cond_1

    .line 38
    iget-object p1, v6, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->b:Ljava/lang/Object;

    .line 40
    check-cast p1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 42
    iget-object v0, v6, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->a:Ljava/lang/Object;

    .line 44
    move-object v1, v0

    .line 45
    check-cast v1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 47
    :try_start_0
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    goto :goto_2

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p2, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 56
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p1

    .line 62
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    new-instance p2, Lkotlin/jvm/internal/Ref$LongRef;

    .line 67
    invoke-direct {p2}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 70
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 72
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    invoke-static {}, Lo0/g;->b()J

    .line 78
    move-result-wide v3

    .line 79
    iput-wide v3, p2, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 81
    new-instance v7, Lkotlin/jvm/internal/Ref$LongRef;

    .line 83
    invoke-direct {v7}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 86
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    invoke-static {}, Lo0/g;->b()J

    .line 92
    move-result-wide v3

    .line 93
    iput-wide v3, v7, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 95
    move v1, v2

    .line 96
    :try_start_1
    new-instance v2, Landroidx/compose/foundation/text/input/internal/selection/u;

    .line 98
    invoke-direct {v2, p2, p0, v7}, Landroidx/compose/foundation/text/input/internal/selection/u;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 101
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/v;

    .line 103
    invoke-direct {v3, p2, v7, p0}, Landroidx/compose/foundation/text/input/internal/selection/v;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 106
    new-instance v4, Landroidx/compose/foundation/text/input/internal/selection/w;

    .line 108
    invoke-direct {v4, p2, v7, p0}, Landroidx/compose/foundation/text/input/internal/selection/w;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 111
    new-instance v5, Landroidx/compose/foundation/text/input/internal/selection/x;

    .line 113
    invoke-direct {v5, v7, p0, p2}, Landroidx/compose/foundation/text/input/internal/selection/x;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 116
    iput-object p2, v6, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->a:Ljava/lang/Object;

    .line 118
    iput-object v7, v6, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->b:Ljava/lang/Object;

    .line 120
    iput v1, v6, Landroidx/compose/foundation/text/input/internal/selection/a0$f;->e:I

    .line 122
    move-object v1, p1

    .line 123
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/x1;->K(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 127
    if-ne p1, v0, :cond_3

    .line 129
    return-object v0

    .line 130
    :cond_3
    move-object v1, p2

    .line 131
    move-object p1, v7

    .line 132
    :goto_2
    invoke-static {v1, p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->W(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 135
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    return-object p1

    .line 138
    :catchall_1
    move-exception v0

    .line 139
    move-object p1, v0

    .line 140
    move-object v1, p2

    .line 141
    move-object p2, p1

    .line 142
    move-object p1, v7

    .line 143
    :goto_3
    invoke-static {v1, p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->W(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 146
    throw p2
.end method

.method private final R0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/t;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/selection/t;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 6
    invoke-static {v0}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/a0$j;->a:Landroidx/compose/foundation/text/input/internal/selection/a0$j;

    .line 12
    invoke-static {v0, v1}, Lkotlinx/coroutines/flow/k;->h0(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;

    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-static {v0, v1}, Lkotlinx/coroutines/flow/k;->j0(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;

    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Landroidx/compose/foundation/text/input/internal/selection/a0$k;

    .line 23
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0$k;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 26
    check-cast v0, Lkotlinx/coroutines/flow/y$c;

    .line 28
    invoke-virtual {v0, v1, p1}, Lkotlinx/coroutines/flow/y$c;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 34
    if-ne p1, v0, :cond_0

    .line 36
    return-object p1

    .line 37
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    return-object p1
.end method

.method private static final S(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->j0()Lo0/j;

    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3}, Lo0/j;->l()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/d2;->a(J)J

    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 15
    sget-object p3, Lo0/g;->b:Lo0/g$a;

    .line 17
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Lo0/g;->c()J

    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p2, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 26
    const/4 p2, 0x1

    .line 27
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->g1(Z)V

    .line 30
    invoke-direct {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->P0()V

    .line 33
    sget-object p2, Landroidx/compose/foundation/text/m4;->Cursor:Landroidx/compose/foundation/text/m4;

    .line 35
    iget-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 37
    invoke-virtual {p1, p2, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u1(Landroidx/compose/foundation/text/m4;J)V

    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object p0
.end method

.method private static final S0(Landroidx/compose/foundation/text/input/internal/selection/a0;)Landroidx/compose/foundation/text/input/m;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final T(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->W(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final T0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/o;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/selection/o;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 6
    invoke-static {v0}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 9
    move-result-object v0

    .line 10
    sget-boolean v1, Landroidx/compose/foundation/k2;->b:Z

    .line 12
    if-eqz v1, :cond_0

    .line 14
    new-instance v1, Landroidx/compose/foundation/text/input/internal/selection/r;

    .line 16
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 19
    invoke-static {v0, v1}, Lkotlinx/coroutines/flow/k;->i0(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/i;

    .line 22
    move-result-object v0

    .line 23
    :cond_0
    new-instance v1, Landroidx/compose/foundation/text/input/internal/selection/a0$l;

    .line 25
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0$l;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 28
    invoke-interface {v0, v1, p1}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 34
    if-ne p1, v0, :cond_1

    .line 36
    return-object p1

    .line 37
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    return-object p1
.end method

.method private static final U(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->W(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final U0(Landroidx/compose/foundation/text/input/internal/selection/a0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->k0()Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final V(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 3
    invoke-virtual {p4}, Lo0/g;->B()J

    .line 6
    move-result-wide v2

    .line 7
    invoke-static {v0, v1, v2, v3}, Lo0/g;->w(JJ)J

    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 13
    sget-object p0, Landroidx/compose/foundation/text/m4;->Cursor:Landroidx/compose/foundation/text/m4;

    .line 15
    iget-wide v2, p2, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 17
    invoke-static {v2, v3, v0, v1}, Lo0/g;->w(JJ)J

    .line 20
    move-result-wide v0

    .line 21
    invoke-virtual {p1, p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u1(Landroidx/compose/foundation/text/m4;J)V

    .line 24
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->q0()J

    .line 27
    move-result-wide v0

    .line 28
    invoke-virtual {p1, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->Z0(J)Z

    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_0

    .line 34
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 37
    iget-object p0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->l:Lq0/a;

    .line 39
    if-eqz p0, :cond_0

    .line 41
    sget-object p1, Lq0/b;->b:Lq0/b$a;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    sget-object p1, Lq0/d;->a:Lq0/d;

    .line 48
    invoke-virtual {p1}, Lq0/d;->j()I

    .line 51
    move-result p1

    .line 52
    invoke-interface {p0, p1}, Lq0/a;->a(I)V

    .line 55
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    return-object p0
.end method

.method private static final V0(Lo0/j;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method private static final W(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v0, v2

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v0, v0, v2

    .line 16
    if-eqz v0, :cond_0

    .line 18
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Lo0/g;->b()J

    .line 26
    move-result-wide v1

    .line 27
    iput-wide v1, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Lo0/g;->b()J

    .line 35
    move-result-wide v0

    .line 36
    iput-wide v0, p1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 38
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H()V

    .line 41
    :cond_0
    return-void
.end method

.method private final X(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    instance-of v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$g;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Landroidx/compose/foundation/text/input/internal/selection/a0$g;

    .line 10
    iget v2, v1, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->f:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->f:I

    .line 21
    :goto_0
    move-object v7, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Landroidx/compose/foundation/text/input/internal/selection/a0$g;

    .line 25
    invoke-direct {v1, p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0$g;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->d:Ljava/lang/Object;

    .line 31
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v2, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->f:I

    .line 35
    const/4 v3, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 38
    if-ne v2, v3, :cond_1

    .line 40
    iget-object p1, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->c:Ljava/lang/Object;

    .line 42
    check-cast p1, Landroidx/compose/foundation/text/m4;

    .line 44
    iget-object v1, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->b:Ljava/lang/Object;

    .line 46
    check-cast v1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 48
    iget-object v2, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->a:Ljava/lang/Object;

    .line 50
    check-cast v2, Lkotlin/jvm/internal/Ref$LongRef;

    .line 52
    :try_start_0
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    goto/16 :goto_4

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto/16 :goto_6

    .line 60
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 62
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    throw p1

    .line 68
    :cond_2
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 71
    new-instance v12, Lkotlin/jvm/internal/Ref$LongRef;

    .line 73
    invoke-direct {v12}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 76
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Lo0/g;->b()J

    .line 84
    move-result-wide v4

    .line 85
    iput-wide v4, v12, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 87
    new-instance v13, Lkotlin/jvm/internal/Ref$LongRef;

    .line 89
    invoke-direct {v13}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 92
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    invoke-static {}, Lo0/g;->c()J

    .line 98
    move-result-wide v4

    .line 99
    iput-wide v4, v13, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 101
    if-eqz p2, :cond_3

    .line 103
    sget-object v0, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 105
    :goto_2
    move-object v11, v0

    .line 106
    goto :goto_3

    .line 107
    :cond_3
    sget-object v0, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 109
    goto :goto_2

    .line 110
    :goto_3
    :try_start_1
    new-instance v8, Landroidx/compose/foundation/text/input/internal/selection/y;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 112
    move-object v10, p0

    .line 113
    move-object v9, v12

    .line 114
    move-object v12, v11

    .line 115
    move/from16 v11, p2

    .line 117
    :try_start_2
    invoke-direct/range {v8 .. v13}, Landroidx/compose/foundation/text/input/internal/selection/y;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;ZLandroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 120
    move-object v0, v8

    .line 121
    move-object v11, v12

    .line 122
    move-object v12, v9

    .line 123
    :try_start_3
    new-instance v4, Landroidx/compose/foundation/text/input/internal/selection/z;

    .line 125
    invoke-direct {v4, v12, p0, v13}, Landroidx/compose/foundation/text/input/internal/selection/z;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 128
    new-instance v5, Landroidx/compose/foundation/text/input/internal/selection/p;

    .line 130
    invoke-direct {v5, v12, p0, v13}, Landroidx/compose/foundation/text/input/internal/selection/p;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 133
    new-instance v6, Landroidx/compose/foundation/text/input/internal/selection/q;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 135
    move-object v10, p0

    .line 136
    move-object v8, v6

    .line 137
    move-object v9, v13

    .line 138
    move/from16 v13, p2

    .line 140
    :try_start_4
    invoke-direct/range {v8 .. v13}, Landroidx/compose/foundation/text/input/internal/selection/q;-><init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 143
    move-object v6, v8

    .line 144
    move-object v13, v9

    .line 145
    :try_start_5
    iput-object v12, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->a:Ljava/lang/Object;

    .line 147
    iput-object v13, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->b:Ljava/lang/Object;

    .line 149
    iput-object v11, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->c:Ljava/lang/Object;

    .line 151
    iput v3, v7, Landroidx/compose/foundation/text/input/internal/selection/a0$g;->f:I

    .line 153
    move-object v2, p1

    .line 154
    move-object v3, v0

    .line 155
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/gestures/x1;->K(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 158
    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 159
    if-ne p1, v1, :cond_4

    .line 161
    return-object v1

    .line 162
    :cond_4
    move-object p1, v11

    .line 163
    move-object v2, v12

    .line 164
    move-object v1, v13

    .line 165
    :goto_4
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m0()Landroidx/compose/foundation/text/m4;

    .line 168
    move-result-object v0

    .line 169
    if-ne v0, p1, :cond_5

    .line 171
    invoke-static {v2, p0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->c0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 174
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    return-object p1

    .line 177
    :catchall_1
    move-exception v0

    .line 178
    :goto_5
    move-object p1, v11

    .line 179
    move-object v2, v12

    .line 180
    move-object v1, v13

    .line 181
    goto :goto_6

    .line 182
    :catchall_2
    move-exception v0

    .line 183
    move-object v13, v9

    .line 184
    goto :goto_5

    .line 185
    :catchall_3
    move-exception v0

    .line 186
    move-object v11, v12

    .line 187
    move-object v12, v9

    .line 188
    goto :goto_5

    .line 189
    :goto_6
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m0()Landroidx/compose/foundation/text/m4;

    .line 192
    move-result-object v3

    .line 193
    if-ne v3, p1, :cond_6

    .line 195
    invoke-static {v2, p0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->c0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 198
    :cond_6
    throw v0
.end method

.method private static final Y(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;ZLandroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->r0(Z)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/d2;->a(J)J

    .line 8
    move-result-wide v0

    .line 9
    iput-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 11
    invoke-virtual {p1, p3, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u1(Landroidx/compose/foundation/text/m4;J)V

    .line 14
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Lo0/g;->c()J

    .line 22
    move-result-wide p2

    .line 23
    iput-wide p2, p4, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 25
    const/4 p0, -0x1

    .line 26
    iput p0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->y:I

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method private final Y0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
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
    instance-of v0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0$n;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0$n;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;->c:I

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
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 58
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->i:Landroidx/compose/ui/platform/h1;

    .line 60
    iput v4, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;->c:I

    .line 62
    invoke-interface {p1, v0}, Landroidx/compose/ui/platform/h1;->b(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v1, :cond_4

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    :goto_1
    check-cast p1, Landroidx/compose/ui/platform/f1;

    .line 71
    if-eqz p1, :cond_7

    .line 73
    iput v3, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$n;->c:I

    .line 75
    invoke-static {p1}, Landroidx/compose/foundation/internal/a;->d(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;

    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v1, :cond_5

    .line 81
    :goto_2
    return-object v1

    .line 82
    :cond_5
    :goto_3
    move-object v1, p1

    .line 83
    check-cast v1, Ljava/lang/String;

    .line 85
    if-nez v1, :cond_6

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 90
    sget-object v3, Landroidx/compose/foundation/text/input/internal/undo/c;->NeverMerge:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 92
    const/4 v2, 0x0

    .line 93
    const/4 v4, 0x0

    .line 94
    const/16 v5, 0xa

    .line 96
    const/4 v6, 0x0

    .line 97
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 100
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    return-object p1

    .line 103
    :cond_7
    :goto_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    return-object p1
.end method

.method private static final Z(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->c0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static a(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->W(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final a0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->c0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static b(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->W(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final b0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;ZLandroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    iget-wide v2, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 3
    invoke-virtual/range {p6 .. p6}, Lo0/g;->B()J

    .line 6
    move-result-wide v4

    .line 7
    invoke-static {v2, v3, v4, v5}, Lo0/g;->w(JJ)J

    .line 10
    move-result-wide v2

    .line 11
    iput-wide v2, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 13
    iget-object v2, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 15
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 18
    move-result-object v2

    .line 19
    if-nez v2, :cond_0

    .line 21
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object v0

    .line 24
    :cond_0
    move-object/from16 v3, p3

    .line 26
    iget-wide v3, v3, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 28
    iget-wide v5, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 30
    invoke-static {v3, v4, v5, v6}, Lo0/g;->w(JJ)J

    .line 33
    move-result-wide v3

    .line 34
    invoke-virtual {p1, p2, v3, v4}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u1(Landroidx/compose/foundation/text/m4;J)V

    .line 37
    if-eqz p4, :cond_1

    .line 39
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->q0()J

    .line 42
    move-result-wide v3

    .line 43
    invoke-virtual {v2, v3, v4}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 46
    move-result v0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 50
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 57
    move-result-wide v3

    .line 58
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 61
    move-result v0

    .line 62
    :goto_0
    if-eqz p4, :cond_2

    .line 64
    iget-object v2, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 66
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 73
    move-result-wide v2

    .line 74
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 77
    move-result v2

    .line 78
    :goto_1
    move v3, v2

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->q0()J

    .line 83
    move-result-wide v3

    .line 84
    invoke-virtual {v2, v3, v4}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 87
    move-result v2

    .line 88
    goto :goto_1

    .line 89
    :goto_2
    iget-object v2, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 91
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 98
    move-result-wide v11

    .line 99
    iget-object v2, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 101
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 104
    move-result-object v2

    .line 105
    sget-object v4, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 107
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/c1$a;->l()Landroidx/compose/foundation/text/selection/c1;

    .line 110
    move-result-object v5

    .line 111
    sget-object v4, Lq0/b;->b:Lq0/b$a;

    .line 113
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    sget-object v4, Lq0/d;->a:Lq0/d;

    .line 118
    invoke-virtual {v4}, Lq0/d;->j()I

    .line 121
    move-result v4

    .line 122
    invoke-static {v4}, Lq0/b;->a(I)Lq0/b;

    .line 125
    move-result-object v8

    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v7, 0x0

    .line 128
    const/16 v9, 0x60

    .line 130
    const/4 v10, 0x0

    .line 131
    move/from16 v4, p4

    .line 133
    move-object v1, v2

    .line 134
    move v2, v0

    .line 135
    move-object v0, p1

    .line 136
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/text/input/internal/selection/a0;->w1(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/m;IIZLandroidx/compose/foundation/text/selection/c1;ZZLq0/b;ILjava/lang/Object;)J

    .line 139
    move-result-wide v1

    .line 140
    invoke-static {v11, v12}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 143
    move-result v3

    .line 144
    if-nez v3, :cond_3

    .line 146
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 149
    move-result v3

    .line 150
    if-nez v3, :cond_4

    .line 152
    :cond_3
    iget-object v0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 154
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/n7;->O(J)V

    .line 157
    :cond_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    return-object v0
.end method

.method public static c(Landroidx/compose/foundation/text/input/internal/selection/a0;)Landroidx/compose/foundation/text/input/m;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final c0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v0, v2

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v0, v0, v2

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H()V

    .line 21
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->b()J

    .line 29
    move-result-wide v1

    .line 30
    iput-wide v1, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Lo0/g;->c()J

    .line 38
    move-result-wide v0

    .line 39
    iput-wide v0, p2, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 41
    const/4 p0, -0x1

    .line 42
    iput p0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0;->y:I

    .line 44
    :cond_0
    return-void
.end method

.method public static d(Lo0/j;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public static synthetic e(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/input/internal/selection/a0;->V(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Landroidx/compose/foundation/text/input/internal/selection/a0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->k0()Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;ZLandroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/text/input/internal/selection/a0;->b0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;ZLandroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final g0()Lo0/j;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->E0()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    iget-object v2, v0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 11
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 18
    move-result-wide v3

    .line 19
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->j0()Lo0/j;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lo0/j;->E()J

    .line 32
    move-result-wide v3

    .line 33
    invoke-interface {v1, v3, v4}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 36
    move-result-wide v3

    .line 37
    invoke-virtual {v2}, Lo0/j;->z()J

    .line 40
    move-result-wide v1

    .line 41
    invoke-static {v3, v4, v1, v2}, Lo0/k;->c(JJ)Lo0/j;

    .line 44
    move-result-object v1

    .line 45
    return-object v1

    .line 46
    :cond_0
    const/4 v3, 0x1

    .line 47
    invoke-direct {v0, v3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->r0(Z)J

    .line 50
    move-result-wide v3

    .line 51
    invoke-interface {v1, v3, v4}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 54
    move-result-wide v3

    .line 55
    const/4 v5, 0x0

    .line 56
    invoke-direct {v0, v5}, Landroidx/compose/foundation/text/input/internal/selection/a0;->r0(Z)J

    .line 59
    move-result-wide v5

    .line 60
    invoke-interface {v1, v5, v6}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 63
    move-result-wide v5

    .line 64
    iget-object v7, v0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 66
    invoke-virtual {v7}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 69
    move-result-object v7

    .line 70
    if-nez v7, :cond_1

    .line 72
    sget-object v1, Lo0/j;->e:Lo0/j$a;

    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 80
    move-result-object v1

    .line 81
    return-object v1

    .line 82
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 85
    move-result-wide v8

    .line 86
    const/16 v10, 0x20

    .line 88
    shr-long/2addr v8, v10

    .line 89
    long-to-int v8, v8

    .line 90
    invoke-virtual {v7, v8}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {v8}, Lo0/j;->B()F

    .line 97
    move-result v8

    .line 98
    const/4 v9, 0x0

    .line 99
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 102
    move-result v11

    .line 103
    int-to-long v11, v11

    .line 104
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 107
    move-result v8

    .line 108
    int-to-long v13, v8

    .line 109
    shl-long/2addr v11, v10

    .line 110
    const-wide v15, 0xffffffffL

    .line 115
    and-long/2addr v13, v15

    .line 116
    or-long/2addr v11, v13

    .line 117
    invoke-interface {v1, v11, v12}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 120
    move-result-wide v11

    .line 121
    and-long/2addr v11, v15

    .line 122
    long-to-int v8, v11

    .line 123
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 126
    move-result v8

    .line 127
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 130
    move-result-wide v11

    .line 131
    and-long/2addr v11, v15

    .line 132
    long-to-int v2, v11

    .line 133
    invoke-virtual {v7, v2}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v2}, Lo0/j;->B()F

    .line 140
    move-result v2

    .line 141
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 144
    move-result v7

    .line 145
    int-to-long v11, v7

    .line 146
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 149
    move-result v2

    .line 150
    int-to-long v13, v2

    .line 151
    shl-long/2addr v11, v10

    .line 152
    and-long/2addr v13, v15

    .line 153
    or-long/2addr v11, v13

    .line 154
    invoke-interface {v1, v11, v12}, Landroidx/compose/ui/layout/j0;->j0(J)J

    .line 157
    move-result-wide v1

    .line 158
    and-long/2addr v1, v15

    .line 159
    long-to-int v1, v1

    .line 160
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 163
    move-result v1

    .line 164
    shr-long v11, v3, v10

    .line 166
    long-to-int v2, v11

    .line 167
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 170
    move-result v7

    .line 171
    shr-long v9, v5, v10

    .line 173
    long-to-int v9, v9

    .line 174
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 177
    move-result v10

    .line 178
    invoke-static {v7, v10}, Ljava/lang/Math;->min(FF)F

    .line 181
    move-result v7

    .line 182
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 185
    move-result v2

    .line 186
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 189
    move-result v9

    .line 190
    invoke-static {v2, v9}, Ljava/lang/Math;->max(FF)F

    .line 193
    move-result v2

    .line 194
    invoke-static {v8, v1}, Ljava/lang/Math;->min(FF)F

    .line 197
    move-result v1

    .line 198
    and-long/2addr v3, v15

    .line 199
    long-to-int v3, v3

    .line 200
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 203
    move-result v3

    .line 204
    and-long v4, v5, v15

    .line 206
    long-to-int v4, v4

    .line 207
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 210
    move-result v4

    .line 211
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 214
    move-result v3

    .line 215
    new-instance v4, Lo0/j;

    .line 217
    invoke-direct {v4, v7, v1, v2, v3}, Lo0/j;-><init>(FFFF)V

    .line 220
    return-object v4

    .line 221
    :cond_2
    const-string v1, "textLayoutCoordinates should not be null."

    .line 223
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 226
    new-instance v1, Lkotlin/KotlinNothingValueException;

    .line 228
    invoke-direct {v1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 231
    throw v1
.end method

.method public static h(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->c0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final h0()J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->E0()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->i(Landroidx/compose/ui/layout/j0;)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Lo0/g;->b()J

    .line 20
    move-result-wide v0

    .line 21
    return-wide v0
.end method

.method public static synthetic i(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;ZLandroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/text/input/internal/selection/a0;->Y(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;ZLandroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final i1(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/input/internal/selection/a0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->P(Landroidx/compose/foundation/text/input/internal/selection/a0;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->S(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->c0(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->R(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final m1(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->q:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static final synthetic n(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->X(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Landroidx/compose/foundation/text/input/internal/selection/a0;Z)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->r0(Z)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private final o1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->v:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public static final synthetic p(Landroidx/compose/foundation/text/input/internal/selection/a0;)Landroidx/compose/foundation/text/input/internal/selection/r0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H0()Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final p1(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo0/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->f:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->g()V

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->m:Landroidx/compose/foundation/text/input/internal/selection/q0;

    .line 13
    if-eqz v0, :cond_2

    .line 15
    invoke-interface {v0, p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/q0;->a(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 21
    if-ne p1, p2, :cond_1

    .line 23
    return-object p1

    .line 24
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p1

    .line 27
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    return-object p1
.end method

.method public static final synthetic q(Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I0()V

    .line 4
    return-void
.end method

.method public static final synthetic r(Landroidx/compose/foundation/text/input/internal/selection/a0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 3
    return p0
.end method

.method private final r0(Z)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide v0

    .line 18
    return-wide v0

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 28
    move-result-wide v1

    .line 29
    if-eqz p1, :cond_1

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 34
    move-result v3

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->i(J)I

    .line 39
    move-result v3

    .line 40
    :goto_0
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->m(J)Z

    .line 43
    move-result v1

    .line 44
    invoke-static {v0, v3, p1, v1}, Landroidx/compose/foundation/text/selection/y5;->b(Landroidx/compose/ui/text/m4;IZZ)J

    .line 47
    move-result-wide v0

    .line 48
    return-wide v0
.end method

.method public static final synthetic s(Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->P0()V

    .line 4
    return-void
.end method

.method public static final synthetic t(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->R0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic u(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->T0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic v(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->Y0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final v0()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public static final synthetic w(Landroidx/compose/foundation/text/input/internal/selection/a0;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->y:I

    .line 3
    return-void
.end method

.method public static synthetic w1(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/m;IIZLandroidx/compose/foundation/text/selection/c1;ZZLq0/b;ILjava/lang/Object;)J
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p10, p9, 0x20

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p10, :cond_0

    .line 6
    move p6, v0

    .line 7
    :cond_0
    and-int/lit8 p9, p9, 0x40

    .line 9
    if-eqz p9, :cond_1

    .line 11
    move p7, v0

    .line 12
    :cond_1
    invoke-virtual/range {p0 .. p8}, Landroidx/compose/foundation/text/input/internal/selection/a0;->v1(Landroidx/compose/foundation/text/input/m;IIZLandroidx/compose/foundation/text/selection/c1;ZZLq0/b;)J

    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final synthetic x(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/selection/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->o1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 4
    return-void
.end method

.method public static final synthetic y(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->p1(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final A0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->u:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final C()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 16
    move-result-wide v0

    .line 17
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public final D()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 19
    if-nez v0, :cond_0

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

.method public final D0()Landroidx/compose/foundation/text/input/internal/n7;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    return-object v0
.end method

.method public final E()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n0()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 25
    if-nez v0, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public final F()Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->B:Landroidx/compose/foundation/text/input/internal/selection/b;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/b;->b()Z

    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v0, :cond_0

    .line 17
    return v2

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->p:Lkotlin/jvm/functions/Function0;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroidx/compose/foundation/content/internal/c;

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    if-eqz v0, :cond_2

    .line 32
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->B:Landroidx/compose/foundation/text/input/internal/selection/b;

    .line 34
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/b;->a()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 40
    return v2

    .line 41
    :cond_2
    return v1
.end method

.method public final F0()Landroidx/compose/foundation/text/input/internal/d7;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    return-object v0
.end method

.method public final G()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->j(J)I

    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 17
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 24
    move-result v1

    .line 25
    if-eq v0, v1, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public final G0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->w:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final H()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->d1(Landroidx/compose/foundation/text/m4;)V

    .line 5
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/g;->b()J

    .line 13
    move-result-wide v1

    .line 14
    invoke-direct {p0, v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->i1(J)V

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Lo0/g;->b()J

    .line 23
    move-result-wide v0

    .line 24
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m1(J)V

    .line 27
    return-void
.end method

.method public final I(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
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
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->K(Z)Landroidx/compose/ui/text/f;

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->i:Landroidx/compose/ui/platform/h1;

    .line 12
    invoke-static {p1}, Landroidx/compose/foundation/internal/a;->e(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/platform/f1;

    .line 15
    move-result-object p1

    .line 16
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/platform/h1;->c(Landroidx/compose/ui/platform/f1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    if-ne p1, p2, :cond_1

    .line 24
    return-object p1

    .line 25
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p1
.end method

.method public final J0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 19
    if-nez v0, :cond_0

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

.method public final K(Z)Landroidx/compose/ui/text/f;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-nez v0, :cond_1

    .line 18
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 20
    if-nez v0, :cond_1

    .line 22
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroidx/compose/foundation/text/input/n;->a(Landroidx/compose/foundation/text/input/m;)Ljava/lang/CharSequence;

    .line 31
    move-result-object v0

    .line 32
    new-instance v2, Landroidx/compose/ui/text/f;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    move-result-object v0

    .line 38
    const/4 v3, 0x2

    .line 39
    invoke-direct {v2, v0, v1, v3, v1}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    if-eqz p1, :cond_0

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 46
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/n7;->l()V

    .line 49
    :cond_0
    return-object v2

    .line 50
    :cond_1
    return-object v1
.end method

.method public final L0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n0()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 25
    if-nez v0, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public final M(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/ui/input/pointer/n0;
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
            "Landroidx/compose/ui/input/pointer/n0;",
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$e;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0$e;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0, p2}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p1, p2, :cond_0

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method public final M0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->d:Z

    .line 3
    return v0
.end method

.method public final N(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->O()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->i:Landroidx/compose/ui/platform/h1;

    .line 12
    invoke-static {v0}, Landroidx/compose/foundation/internal/a;->e(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/platform/f1;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v1, v0, p1}, Landroidx/compose/ui/platform/h1;->c(Landroidx/compose/ui/platform/f1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 22
    if-ne p1, v0, :cond_1

    .line 24
    return-object p1

    .line 25
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p1
.end method

.method public final N0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final O()Landroidx/compose/ui/text/f;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-nez v0, :cond_0

    .line 18
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n0()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 26
    if-nez v0, :cond_0

    .line 28
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 30
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Landroidx/compose/foundation/text/input/n;->a(Landroidx/compose/foundation/text/input/m;)Ljava/lang/CharSequence;

    .line 37
    move-result-object v0

    .line 38
    new-instance v2, Landroidx/compose/ui/text/f;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-direct {v2, v0, v1, v3, v1}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 48
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 50
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->o()V

    .line 53
    return-object v2

    .line 54
    :cond_0
    return-object v1
.end method

.method public final O0()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final Q()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->k()V

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->l1(Z)V

    .line 26
    sget-object v0, Landroidx/compose/foundation/text/input/internal/selection/r0;->None:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 28
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->o1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 31
    return-void
.end method

.method public final Q0()V
    .locals 11

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->h:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    if-nez v1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->i()Ljava/lang/CharSequence;

    .line 15
    move-result-object v2

    .line 16
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 25
    move-result-wide v3

    .line 26
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 29
    move-result v0

    .line 30
    if-lez v0, :cond_1

    .line 32
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 38
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->g:Lkotlinx/coroutines/r0;

    .line 40
    move-object v8, v7

    .line 41
    sget-object v7, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 43
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$i;

    .line 45
    const/4 v6, 0x0

    .line 46
    move-object v5, p0

    .line 47
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/selection/a0$i;-><init>(Landroidx/compose/foundation/text/selection/b0;Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 50
    const/4 v9, 0x1

    .line 51
    const/4 v10, 0x0

    .line 52
    move-object v5, v8

    .line 53
    move-object v8, v0

    .line 54
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public final W0(Landroidx/compose/ui/text/f;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 13
    move-result-object v2

    .line 14
    sget-object v4, Landroidx/compose/foundation/text/input/internal/undo/c;->NeverMerge:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 16
    const/16 v6, 0xa

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    invoke-static/range {v1 .. v7}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 24
    return-void
.end method

.method public final X0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0$m;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0$m;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->d:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 36
    if-eq v2, v5, :cond_3

    .line 38
    if-eq v2, v4, :cond_2

    .line 40
    if-ne v2, v3, :cond_1

    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_2
    iget-object v2, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->a:Ljava/lang/Object;

    .line 56
    check-cast v2, Landroidx/compose/foundation/content/internal/c;

    .line 58
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    goto/16 :goto_5

    .line 67
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 70
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->p:Lkotlin/jvm/functions/Function0;

    .line 72
    if-eqz p1, :cond_a

    .line 74
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    move-object v2, p1

    .line 79
    check-cast v2, Landroidx/compose/foundation/content/internal/c;

    .line 81
    if-nez v2, :cond_5

    .line 83
    goto :goto_3

    .line 84
    :cond_5
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->i:Landroidx/compose/ui/platform/h1;

    .line 86
    iput-object v2, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->a:Ljava/lang/Object;

    .line 88
    iput v4, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->d:I

    .line 90
    invoke-interface {p1, v0}, Landroidx/compose/ui/platform/h1;->b(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v1, :cond_6

    .line 96
    goto :goto_4

    .line 97
    :cond_6
    :goto_1
    move-object v5, p1

    .line 98
    check-cast v5, Landroidx/compose/ui/platform/f1;

    .line 100
    if-nez v5, :cond_8

    .line 102
    const/4 p1, 0x0

    .line 103
    iput-object p1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->a:Ljava/lang/Object;

    .line 105
    iput v3, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->d:I

    .line 107
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->Y0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    move-result-object p1

    .line 111
    if-ne p1, v1, :cond_7

    .line 113
    goto :goto_4

    .line 114
    :cond_7
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    return-object p1

    .line 117
    :cond_8
    invoke-virtual {v5}, Landroidx/compose/ui/platform/f1;->b()Landroidx/compose/ui/platform/g1;

    .line 120
    move-result-object v6

    .line 121
    invoke-virtual {v2}, Landroidx/compose/foundation/content/internal/c;->a()Lv/e;

    .line 124
    move-result-object p1

    .line 125
    sget-object v0, Lv/h$a;->b:Lv/h$a$a;

    .line 127
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    invoke-static {}, Lv/h$a;->a()I

    .line 133
    move-result v7

    .line 134
    new-instance v4, Lv/h;

    .line 136
    const/4 v10, 0x0

    .line 137
    const/4 v8, 0x0

    .line 138
    const/16 v9, 0x8

    .line 140
    invoke-direct/range {v4 .. v10}, Lv/h;-><init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 143
    invoke-interface {p1, v4}, Lv/e;->c(Lv/h;)Lv/h;

    .line 146
    move-result-object p1

    .line 147
    if-eqz p1, :cond_9

    .line 149
    invoke-virtual {p1}, Lv/h;->a()Landroidx/compose/ui/platform/f1;

    .line 152
    move-result-object p1

    .line 153
    if-eqz p1, :cond_9

    .line 155
    invoke-static {p1}, Lv/i;->c(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;

    .line 158
    move-result-object v1

    .line 159
    if-eqz v1, :cond_9

    .line 161
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 163
    sget-object v3, Landroidx/compose/foundation/text/input/internal/undo/c;->NeverMerge:Landroidx/compose/foundation/text/input/internal/undo/c;

    .line 165
    const/4 v2, 0x0

    .line 166
    const/4 v4, 0x0

    .line 167
    const/16 v5, 0xa

    .line 169
    const/4 v6, 0x0

    .line 170
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 173
    :cond_9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    return-object p1

    .line 176
    :cond_a
    :goto_3
    iput v5, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$m;->d:I

    .line 178
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->Y0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 181
    move-result-object p1

    .line 182
    if-ne p1, v1, :cond_b

    .line 184
    :goto_4
    return-object v1

    .line 185
    :cond_b
    :goto_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    return-object p1
.end method

.method public final Z0(J)Z
    .locals 14

    .prologue
    .line 1
    move-wide v0, p1

    .line 2
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 4
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 7
    move-result-object v2

    .line 8
    if-nez v2, :cond_0

    .line 10
    goto/16 :goto_5

    .line 12
    :cond_0
    invoke-virtual {v2, v0, v1}, Landroidx/compose/ui/text/m4;->y(J)I

    .line 15
    move-result v3

    .line 16
    const/4 v4, -0x1

    .line 17
    if-ne v3, v4, :cond_1

    .line 19
    goto/16 :goto_5

    .line 21
    :cond_1
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 23
    invoke-virtual {v4, v3}, Landroidx/compose/foundation/text/input/internal/n7;->z(I)J

    .line 26
    move-result-wide v5

    .line 27
    invoke-virtual {v4, v5, v6}, Landroidx/compose/foundation/text/input/internal/n7;->D(J)J

    .line 30
    move-result-wide v3

    .line 31
    invoke-static {v5, v6}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 34
    move-result v7

    .line 35
    if-eqz v7, :cond_2

    .line 37
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_2

    .line 43
    sget-object v7, Landroidx/compose/foundation/text/input/internal/r3;->Untransformed:Landroidx/compose/foundation/text/input/internal/r3;

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-static {v5, v6}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 49
    move-result v7

    .line 50
    if-nez v7, :cond_3

    .line 52
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 55
    move-result v7

    .line 56
    if-nez v7, :cond_3

    .line 58
    sget-object v7, Landroidx/compose/foundation/text/input/internal/r3;->Replacement:Landroidx/compose/foundation/text/input/internal/r3;

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {v5, v6}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 64
    move-result v7

    .line 65
    if-eqz v7, :cond_4

    .line 67
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 70
    move-result v7

    .line 71
    if-nez v7, :cond_4

    .line 73
    sget-object v7, Landroidx/compose/foundation/text/input/internal/r3;->Insertion:Landroidx/compose/foundation/text/input/internal/r3;

    .line 75
    goto :goto_0

    .line 76
    :cond_4
    sget-object v7, Landroidx/compose/foundation/text/input/internal/r3;->Deletion:Landroidx/compose/foundation/text/input/internal/r3;

    .line 78
    :goto_0
    sget-object v8, Landroidx/compose/foundation/text/input/internal/selection/a0$d;->a:[I

    .line 80
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 83
    move-result v7

    .line 84
    aget v7, v8, v7

    .line 86
    const/4 v8, 0x1

    .line 87
    const/4 v10, 0x0

    .line 88
    if-eq v7, v8, :cond_9

    .line 90
    const/4 v11, 0x2

    .line 91
    if-eq v7, v11, :cond_9

    .line 93
    const/4 v11, 0x3

    .line 94
    const-wide v12, 0xffffffffL

    .line 99
    if-eq v7, v11, :cond_7

    .line 101
    const/4 v11, 0x4

    .line 102
    if-ne v7, v11, :cond_6

    .line 104
    move v7, v8

    .line 105
    const/16 v11, 0x20

    .line 107
    shr-long v8, v3, v11

    .line 109
    long-to-int v8, v8

    .line 110
    invoke-virtual {v2, v8}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 113
    move-result-object v8

    .line 114
    and-long/2addr v3, v12

    .line 115
    long-to-int v3, v3

    .line 116
    invoke-virtual {v2, v3}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 119
    move-result-object v2

    .line 120
    invoke-static {v0, v1, v8, v2}, Landroidx/compose/foundation/text/input/internal/l4;->c(JLo0/j;Lo0/j;)I

    .line 123
    move-result v0

    .line 124
    if-gez v0, :cond_5

    .line 126
    :goto_1
    shr-long v0, v5, v11

    .line 128
    :goto_2
    long-to-int v0, v0

    .line 129
    goto :goto_4

    .line 130
    :cond_5
    and-long v0, v5, v12

    .line 132
    goto :goto_2

    .line 133
    :cond_6
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 135
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 138
    throw v0

    .line 139
    :cond_7
    move v7, v8

    .line 140
    const/16 v11, 0x20

    .line 142
    shr-long v8, v3, v11

    .line 144
    long-to-int v8, v8

    .line 145
    invoke-virtual {v2, v8}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 148
    move-result-object v8

    .line 149
    and-long/2addr v3, v12

    .line 150
    long-to-int v3, v3

    .line 151
    invoke-virtual {v2, v3}, Landroidx/compose/ui/text/m4;->e(I)Lo0/j;

    .line 154
    move-result-object v2

    .line 155
    invoke-static {v0, v1, v8, v2}, Landroidx/compose/foundation/text/input/internal/l4;->c(JLo0/j;Lo0/j;)I

    .line 158
    move-result v0

    .line 159
    if-gez v0, :cond_8

    .line 161
    new-instance v0, Landroidx/compose/foundation/text/input/internal/u4;

    .line 163
    sget-object v1, Landroidx/compose/foundation/text/input/internal/p7;->Start:Landroidx/compose/foundation/text/input/internal/p7;

    .line 165
    invoke-direct {v0, v1, v1}, Landroidx/compose/foundation/text/input/internal/u4;-><init>(Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;)V

    .line 168
    :goto_3
    move-object v10, v0

    .line 169
    goto :goto_1

    .line 170
    :cond_8
    new-instance v0, Landroidx/compose/foundation/text/input/internal/u4;

    .line 172
    sget-object v1, Landroidx/compose/foundation/text/input/internal/p7;->End:Landroidx/compose/foundation/text/input/internal/p7;

    .line 174
    invoke-direct {v0, v1, v1}, Landroidx/compose/foundation/text/input/internal/u4;-><init>(Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;)V

    .line 177
    goto :goto_3

    .line 178
    :cond_9
    move v7, v8

    .line 179
    const/16 v11, 0x20

    .line 181
    goto :goto_1

    .line 182
    :goto_4
    invoke-static {v0, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 185
    move-result-wide v0

    .line 186
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 188
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7;->u()Landroidx/compose/foundation/text/input/m;

    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 195
    move-result-wide v2

    .line 196
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_b

    .line 202
    if-eqz v10, :cond_a

    .line 204
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 206
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/n7;->s()Landroidx/compose/foundation/text/input/internal/u4;

    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v10, v2}, Landroidx/compose/foundation/text/input/internal/u4;->equals(Ljava/lang/Object;)Z

    .line 213
    move-result v2

    .line 214
    if-eqz v2, :cond_b

    .line 216
    :cond_a
    :goto_5
    const/4 v0, 0x0

    .line 217
    return v0

    .line 218
    :cond_b
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 220
    invoke-virtual {v2, v0, v1}, Landroidx/compose/foundation/text/input/internal/n7;->P(J)V

    .line 223
    if-eqz v10, :cond_c

    .line 225
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 227
    invoke-virtual {v0, v10}, Landroidx/compose/foundation/text/input/internal/n7;->Q(Landroidx/compose/foundation/text/input/internal/u4;)V

    .line 230
    :cond_c
    return v7
.end method

.method public final a1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->N()V

    .line 6
    return-void
.end method

.method public final b1(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Z",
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0$o;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0, p3}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p1, p2, :cond_0

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method public final c1(Landroidx/compose/foundation/text/input/internal/selection/a0$a;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/input/internal/selection/a0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->t:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final d0(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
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

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/text/input/internal/selection/o0;->s(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 7
    if-ne p1, p2, :cond_0

    .line 9
    return-object p1

    .line 10
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p1
.end method

.method public final d1(Landroidx/compose/foundation/text/m4;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/m4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final e0(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/ui/input/pointer/n0;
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
            "Landroidx/compose/ui/input/pointer/n0;",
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$h;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0$h;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-interface {p1, v0, p2}, Landroidx/compose/ui/input/pointer/n0;->T6(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p1, p2, :cond_0

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method public final e1(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->d:Z

    .line 3
    return-void
.end method

.method public final f0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I0()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->l:Lq0/a;

    .line 7
    return-void
.end method

.method public final f1(Lq0/a;)V
    .locals 0
    .param p1    # Lq0/a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->l:Lq0/a;

    .line 3
    return-void
.end method

.method public final g1(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final h1(Landroidx/compose/foundation/interaction/l$b;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/interaction/l$b;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->z:Landroidx/compose/foundation/interaction/l$b;

    .line 3
    return-void
.end method

.method public final i0(Z)Landroidx/compose/foundation/text/input/internal/selection/g;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->A0()Z

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->l0()Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Landroidx/compose/foundation/text/input/internal/selection/a0$a;->None:Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 17
    if-ne v2, v3, :cond_0

    .line 19
    const/4 v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m0()Landroidx/compose/foundation/text/m4;

    .line 25
    move-result-object v3

    .line 26
    if-eqz v1, :cond_3

    .line 28
    if-eqz v2, :cond_3

    .line 30
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 33
    move-result-wide v1

    .line 34
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_3

    .line 40
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/m;->j()Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 46
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 49
    move-result v0

    .line 50
    if-lez v0, :cond_3

    .line 52
    sget-object v0, Landroidx/compose/foundation/text/m4;->Cursor:Landroidx/compose/foundation/text/m4;

    .line 54
    if-eq v3, v0, :cond_1

    .line 56
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->K0()Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_3

    .line 62
    :cond_1
    new-instance v1, Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 64
    if-eqz p1, :cond_2

    .line 66
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->j0()Lo0/j;

    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Lo0/j;->l()J

    .line 73
    move-result-wide v2

    .line 74
    :goto_1
    move-wide v3, v2

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Lo0/g;->b()J

    .line 84
    move-result-wide v2

    .line 85
    goto :goto_1

    .line 86
    :goto_2
    sget-object v6, Landroidx/compose/ui/text/style/k;->Ltr:Landroidx/compose/ui/text/style/k;

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v8, 0x0

    .line 90
    const/4 v2, 0x1

    .line 91
    const/4 v5, 0x0

    .line 92
    invoke-direct/range {v1 .. v8}, Landroidx/compose/foundation/text/input/internal/selection/g;-><init>(ZJFLandroidx/compose/ui/text/style/k;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 95
    return-object v1

    .line 96
    :cond_3
    sget-object p1, Landroidx/compose/foundation/text/input/internal/selection/g;->f:Landroidx/compose/foundation/text/input/internal/selection/g$a;

    .line 98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/selection/g;->a()Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method

.method public final j0()Lo0/j;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 24
    move-result-object v1

    .line 25
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->A(Landroidx/compose/ui/text/m4;Landroidx/compose/foundation/text/input/m;)Lo0/j;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public final j1(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/foundation/content/internal/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->p:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final k0()Lo0/j;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->A:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/j;

    .line 9
    return-object v0
.end method

.method public final k1(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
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

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->o:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final l0()Landroidx/compose/foundation/text/input/internal/selection/a0$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->t:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 9
    return-object v0
.end method

.method public final l1(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->u:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final m0()Landroidx/compose/foundation/text/m4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/m4;

    .line 9
    return-object v0
.end method

.method public final n0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->j:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->k:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final n1(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->w:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final o0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->j:Z

    .line 3
    return v0
.end method

.method public final p0()Lo0/j;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->d:Z

    .line 21
    if-nez v1, :cond_1

    .line 23
    sget-object v0, Landroidx/compose/ui/focus/c0;->a:Landroidx/compose/ui/focus/c0$a;

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/focus/c0$a;->a()Lo0/j;

    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 32
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 39
    move-result-wide v2

    .line 40
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_2

    .line 46
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->A(Landroidx/compose/ui/text/m4;Landroidx/compose/foundation/text/input/m;)Lo0/j;

    .line 49
    move-result-object v0

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->B(Landroidx/compose/ui/text/m4;Landroidx/compose/foundation/text/input/m;)Lo0/j;

    .line 54
    move-result-object v0

    .line 55
    :goto_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 57
    invoke-static {v1, v0}, Landroidx/compose/foundation/text/input/internal/e7;->d(Landroidx/compose/foundation/text/input/internal/d7;Lo0/j;)Lo0/j;

    .line 60
    move-result-object v0

    .line 61
    return-object v0
.end method

.method public final q0()J
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->v0()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffff7fffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    cmp-long v0, v0, v4

    .line 18
    if-nez v0, :cond_0

    .line 20
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Lo0/g;->b()J

    .line 28
    move-result-wide v0

    .line 29
    return-wide v0

    .line 30
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->B0()J

    .line 33
    move-result-wide v0

    .line 34
    and-long/2addr v0, v2

    .line 35
    cmp-long v0, v0, v4

    .line 37
    if-nez v0, :cond_1

    .line 39
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 41
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->v0()J

    .line 44
    move-result-wide v1

    .line 45
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/e7;->b(Landroidx/compose/foundation/text/input/internal/d7;J)J

    .line 48
    move-result-wide v0

    .line 49
    return-wide v0

    .line 50
    :cond_1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->v0()J

    .line 53
    move-result-wide v0

    .line 54
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->B0()J

    .line 57
    move-result-wide v2

    .line 58
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->h0()J

    .line 61
    move-result-wide v4

    .line 62
    invoke-static {v2, v3, v4, v5}, Lo0/g;->v(JJ)J

    .line 65
    move-result-wide v2

    .line 66
    invoke-static {v0, v1, v2, v3}, Lo0/g;->w(JJ)J

    .line 69
    move-result-wide v0

    .line 70
    return-wide v0
.end method

.method public final q1(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/text/input/internal/selection/a0$p;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/input/internal/selection/a0$p;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$p;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$p;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$p;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0$p;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$p;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$p;->c:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 35
    if-ne v2, v4, :cond_1

    .line 37
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    :try_start_1
    new-instance p1, Landroidx/compose/foundation/text/input/internal/selection/a0$q;

    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-direct {p1, p0, v2}, Landroidx/compose/foundation/text/input/internal/selection/a0$q;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/coroutines/Continuation;)V

    .line 60
    iput v4, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$p;->c:I

    .line 62
    invoke-static {p1, v0}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v1, :cond_3

    .line 68
    return-object v1

    .line 69
    :cond_3
    :goto_1
    check-cast p1, Lkotlinx/coroutines/m2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    invoke-virtual {p0, v3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->l1(Z)V

    .line 74
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H0()Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 77
    move-result-object p1

    .line 78
    sget-object v0, Landroidx/compose/foundation/text/input/internal/selection/r0;->None:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 80
    if-eq p1, v0, :cond_4

    .line 82
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I0()V

    .line 85
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    return-object p1

    .line 88
    :goto_2
    invoke-virtual {p0, v3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->l1(Z)V

    .line 91
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H0()Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 94
    move-result-object v0

    .line 95
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/r0;->None:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 97
    if-eq v0, v1, :cond_5

    .line 99
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I0()V

    .line 102
    :cond_5
    throw p1
.end method

.method public final r1(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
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

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$b;

    .line 3
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$b;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function0;)V

    .line 6
    new-instance v1, Landroidx/compose/foundation/text/input/internal/selection/a0$c;

    .line 8
    invoke-direct {v1, p0, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$c;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function0;)V

    .line 11
    invoke-static {p0, p1, v0, v1, p3}, Landroidx/compose/foundation/text/input/internal/selection/o0;->t(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 17
    if-ne p1, p2, :cond_0

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p1
.end method

.method public final s0()Lq0/a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->l:Lq0/a;

    .line 3
    return-object v0
.end method

.method public final s1(Lq0/a;Landroidx/compose/ui/platform/h1;Landroidx/compose/foundation/text/input/internal/selection/q0;Landroidx/compose/ui/unit/e;ZZZ)V
    .locals 0
    .param p1    # Lq0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/platform/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/selection/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p5, :cond_0

    .line 3
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I0()V

    .line 6
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->l:Lq0/a;

    .line 8
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->i:Landroidx/compose/ui/platform/h1;

    .line 10
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->m:Landroidx/compose/foundation/text/input/internal/selection/q0;

    .line 12
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->c:Landroidx/compose/ui/unit/e;

    .line 14
    iput-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->j:Z

    .line 16
    iput-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->k:Z

    .line 18
    iput-boolean p7, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->e:Z

    .line 20
    return-void
.end method

.method public final t0()Landroidx/compose/foundation/text/selection/b0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->h:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    return-object v0
.end method

.method public final t1(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->B:Landroidx/compose/foundation/text/input/internal/selection/b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/selection/b;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.method public final u0()Landroidx/compose/foundation/interaction/l$b;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->z:Landroidx/compose/foundation/interaction/l$b;

    .line 3
    return-object v0
.end method

.method public final u1(Landroidx/compose/foundation/text/m4;J)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->d1(Landroidx/compose/foundation/text/m4;)V

    .line 4
    invoke-direct {p0, p2, p3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->i1(J)V

    .line 7
    return-void
.end method

.method public final v1(Landroidx/compose/foundation/text/input/m;IIZLandroidx/compose/foundation/text/selection/c1;ZZLq0/b;)J
    .locals 3
    .param p1    # Landroidx/compose/foundation/text/input/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/selection/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Lq0/b;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 12
    move-result-wide v1

    .line 13
    if-nez p7, :cond_1

    .line 15
    if-nez p6, :cond_0

    .line 17
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 20
    move-result p6

    .line 21
    if-nez p6, :cond_1

    .line 23
    :cond_0
    :goto_0
    move p6, p4

    .line 24
    move-object p7, p5

    .line 25
    move-object p5, v0

    .line 26
    move p4, p3

    .line 27
    move p3, p2

    .line 28
    move-object p2, p0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-direct/range {p2 .. p7}, Landroidx/compose/foundation/text/input/internal/selection/a0;->C0(IILandroidx/compose/ui/text/t4;ZLandroidx/compose/foundation/text/selection/c1;)J

    .line 35
    move-result-wide p3

    .line 36
    if-eqz p8, :cond_3

    .line 38
    invoke-static {p3, p4}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 41
    move-result p5

    .line 42
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 45
    move-result-wide p6

    .line 46
    invoke-static {p6, p7}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 49
    move-result p6

    .line 50
    if-ne p5, p6, :cond_2

    .line 52
    invoke-static {p3, p4}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 55
    move-result p5

    .line 56
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 59
    move-result-wide p6

    .line 60
    invoke-static {p6, p7}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 63
    move-result p1

    .line 64
    if-eq p5, p1, :cond_3

    .line 66
    :cond_2
    iget-object p1, p2, Landroidx/compose/foundation/text/input/internal/selection/a0;->l:Lq0/a;

    .line 68
    if-eqz p1, :cond_3

    .line 70
    invoke-virtual {p8}, Lq0/b;->g()I

    .line 73
    move-result p5

    .line 74
    invoke-interface {p1, p5}, Lq0/a;->a(I)V

    .line 77
    :cond_3
    return-wide p3
.end method

.method public final w0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->k:Z

    .line 3
    return v0
.end method

.method public final x0()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/foundation/content/internal/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->p:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final x1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/selection/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->o1(Landroidx/compose/foundation/text/input/internal/selection/r0;)V

    .line 4
    return-void
.end method

.method public final y0()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->o:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final z()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0;->o:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    :cond_0
    return-void
.end method

.method public final z0(ZZ)Landroidx/compose/foundation/text/input/internal/selection/g;
    .locals 18
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    if-eqz p1, :cond_0

    .line 5
    sget-object v1, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 10
    :goto_0
    iget-object v2, v0, Landroidx/compose/foundation/text/input/internal/selection/a0;->b:Landroidx/compose/foundation/text/input/internal/d7;

    .line 12
    invoke-virtual {v2}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_1

    .line 18
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/g;->f:Landroidx/compose/foundation/text/input/internal/selection/g$a;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/selection/g;->a()Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 26
    move-result-object v1

    .line 27
    return-object v1

    .line 28
    :cond_1
    iget-object v3, v0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 30
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 37
    move-result-wide v3

    .line 38
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_2

    .line 44
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/g;->f:Landroidx/compose/foundation/text/input/internal/selection/g$a;

    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/selection/g;->a()Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 52
    move-result-object v1

    .line 53
    return-object v1

    .line 54
    :cond_2
    invoke-direct/range {p0 .. p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->r0(Z)J

    .line 57
    move-result-wide v5

    .line 58
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->l0()Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 61
    move-result-object v7

    .line 62
    sget-object v8, Landroidx/compose/foundation/text/input/internal/selection/a0$a;->None:Landroidx/compose/foundation/text/input/internal/selection/a0$a;

    .line 64
    const/4 v9, 0x1

    .line 65
    const/4 v10, 0x0

    .line 66
    if-ne v7, v8, :cond_5

    .line 68
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->m0()Landroidx/compose/foundation/text/m4;

    .line 71
    move-result-object v7

    .line 72
    if-eq v7, v1, :cond_4

    .line 74
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->E0()Landroidx/compose/ui/layout/j0;

    .line 77
    move-result-object v1

    .line 78
    if-eqz v1, :cond_3

    .line 80
    invoke-static {v1}, Landroidx/compose/foundation/text/selection/i3;->q(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 83
    move-result-object v1

    .line 84
    invoke-static {v1, v5, v6}, Landroidx/compose/foundation/text/selection/i3;->g(Lo0/j;J)Z

    .line 87
    move-result v1

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    move v1, v10

    .line 90
    :goto_1
    if-eqz v1, :cond_5

    .line 92
    :cond_4
    move v1, v9

    .line 93
    goto :goto_2

    .line 94
    :cond_5
    move v1, v10

    .line 95
    :goto_2
    if-nez v1, :cond_6

    .line 97
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/g;->f:Landroidx/compose/foundation/text/input/internal/selection/g$a;

    .line 99
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/selection/g;->a()Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 105
    move-result-object v1

    .line 106
    return-object v1

    .line 107
    :cond_6
    iget-object v1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0;->a:Landroidx/compose/foundation/text/input/internal/n7;

    .line 109
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->j()Z

    .line 116
    move-result v1

    .line 117
    if-nez v1, :cond_7

    .line 119
    sget-object v1, Landroidx/compose/foundation/text/input/internal/selection/g;->f:Landroidx/compose/foundation/text/input/internal/selection/g$a;

    .line 121
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    invoke-static {}, Landroidx/compose/foundation/text/input/internal/selection/g;->a()Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 127
    move-result-object v1

    .line 128
    return-object v1

    .line 129
    :cond_7
    const-wide v7, 0xffffffffL

    .line 134
    const/16 v1, 0x20

    .line 136
    if-eqz p1, :cond_8

    .line 138
    shr-long v9, v3, v1

    .line 140
    long-to-int v9, v9

    .line 141
    goto :goto_3

    .line 142
    :cond_8
    and-long v11, v3, v7

    .line 144
    long-to-int v11, v11

    .line 145
    sub-int/2addr v11, v9

    .line 146
    invoke-static {v11, v10}, Ljava/lang/Math;->max(II)I

    .line 149
    move-result v9

    .line 150
    :goto_3
    invoke-virtual {v2, v9}, Landroidx/compose/ui/text/m4;->c(I)Landroidx/compose/ui/text/style/k;

    .line 153
    move-result-object v15

    .line 154
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->m(J)Z

    .line 157
    move-result v16

    .line 158
    if-eqz p2, :cond_a

    .line 160
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->E0()Landroidx/compose/ui/layout/j0;

    .line 163
    move-result-object v9

    .line 164
    if-eqz v9, :cond_9

    .line 166
    invoke-static {v9}, Landroidx/compose/foundation/text/selection/i3;->q(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 169
    move-result-object v9

    .line 170
    invoke-static {v5, v6, v9}, Landroidx/compose/foundation/text/input/internal/e7;->a(JLo0/j;)J

    .line 173
    move-result-wide v5

    .line 174
    :cond_9
    :goto_4
    move-wide v12, v5

    .line 175
    goto :goto_5

    .line 176
    :cond_a
    sget-object v5, Lo0/g;->b:Lo0/g$a;

    .line 178
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    invoke-static {}, Lo0/g;->b()J

    .line 184
    move-result-wide v5

    .line 185
    goto :goto_4

    .line 186
    :goto_5
    if-eqz p1, :cond_b

    .line 188
    shr-long/2addr v3, v1

    .line 189
    :goto_6
    long-to-int v1, v3

    .line 190
    goto :goto_7

    .line 191
    :cond_b
    and-long/2addr v3, v7

    .line 192
    goto :goto_6

    .line 193
    :goto_7
    new-instance v10, Landroidx/compose/foundation/text/input/internal/selection/g;

    .line 195
    invoke-static {v2, v1}, Landroidx/compose/foundation/text/q8;->b(Landroidx/compose/ui/text/m4;I)F

    .line 198
    move-result v14

    .line 199
    const/16 v17, 0x0

    .line 201
    const/4 v11, 0x1

    .line 202
    invoke-direct/range {v10 .. v17}, Landroidx/compose/foundation/text/input/internal/selection/g;-><init>(ZJFLandroidx/compose/ui/text/style/k;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 205
    return-object v10
.end method
