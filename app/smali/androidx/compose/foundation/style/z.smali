.class public final Landroidx/compose/foundation/style/z;
.super Landroidx/compose/ui/node/m;
.source "StyleModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/r2;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/runtime/s0;
.implements Landroidx/compose/foundation/text/modifiers/m0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStyleModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleOuterNode\n+ 2 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,994:1\n934#2:995\n934#2:996\n934#2:997\n934#2:998\n940#2,4:1002\n940#2,4:1008\n937#2:1013\n937#2:1015\n937#2:1017\n937#2:1019\n929#2:1021\n929#2:1023\n929#2:1035\n929#2:1036\n929#2:1038\n929#2:1050\n929#2,4:1051\n929#2,4:1055\n27#3:999\n27#3:1000\n27#3:1014\n27#3:1016\n27#3:1018\n27#3:1020\n27#3:1022\n27#3:1024\n27#3:1037\n27#3:1039\n27#3:1069\n27#3:1070\n27#3:1071\n27#3:1072\n105#4:1001\n105#4:1006\n105#4:1007\n105#4:1012\n101#4,10:1025\n101#4,10:1040\n635#5:1059\n635#5:1060\n1#6:1061\n1516#7:1062\n1516#7:1073\n301#8,6:1063\n*S KotlinDebug\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleOuterNode\n*L\n321#1:995\n322#1:996\n323#1:997\n324#1:998\n330#1:1002,4\n332#1:1008,4\n334#1:1013\n335#1:1015\n336#1:1017\n337#1:1019\n339#1:1021\n343#1:1023\n350#1:1035\n354#1:1036\n358#1:1038\n365#1:1050\n394#1:1051,4\n398#1:1055,4\n326#1:999\n327#1:1000\n334#1:1014\n335#1:1016\n336#1:1018\n337#1:1020\n340#1:1022\n346#1:1024\n355#1:1037\n361#1:1039\n374#1:1069\n376#1:1070\n380#1:1071\n382#1:1072\n329#1:1001\n330#1:1006\n331#1:1007\n332#1:1012\n347#1:1025,10\n362#1:1040,10\n458#1:1059\n459#1:1060\n750#1:1062\n766#1:1073\n780#1:1063,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ac\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0000\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0011\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\u0008B\u0019\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0013*\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ#\u0010!\u001a\u00020 *\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J+\u0010\'\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J+\u0010)\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008)\u0010(J\u000f\u0010*\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008,\u0010+J!\u0010/\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020#2\u0008\u0008\u0002\u0010.\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008/\u00100J#\u00107\u001a\u000206*\u0002012\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00087\u00108J\u0013\u00109\u001a\u00020\u0018*\u00020\u001bH\u0016\u00a2\u0006\u0004\u00089\u0010:J\u001d\u0010=\u001a\u00020\u00182\u0006\u0010<\u001a\u00020;2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008=\u0010>J\u0019\u0010@\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010?\u001a\u00020\u000f\u00a2\u0006\u0004\u0008@\u0010AJ\u001d\u0010B\u001a\u00020\u00182\u0006\u0010<\u001a\u00020;2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008B\u0010>J\u0019\u0010C\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010?\u001a\u00020\u000f\u00a2\u0006\u0004\u0008C\u0010AJo\u0010Q\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u00132\u0006\u0010H\u001a\u00020G2\u0008\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010K\u001a\u00020G2\u0008\u0010L\u001a\u0004\u0018\u00010I2\u0006\u0010M\u001a\u00020G2\u0008\u0010N\u001a\u0004\u0018\u00010I2\u0006\u0010P\u001a\u00020O\u00a2\u0006\u0004\u0008Q\u0010RJ\u0017\u0010T\u001a\u00020\u00182\u0008\u0008\u0002\u0010S\u001a\u00020\u0013\u00a2\u0006\u0004\u0008T\u0010UJ\u000f\u0010V\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008V\u0010+J\r\u0010W\u001a\u00020\u0018\u00a2\u0006\u0004\u0008W\u0010+J\u001f\u0010\\\u001a\u00020Z2\u0006\u0010Y\u001a\u00020X2\u0006\u0010[\u001a\u00020ZH\u0016\u00a2\u0006\u0004\u0008\\\u0010]J\u0019\u0010^\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020#H\u0000\u00a2\u0006\u0004\u0008^\u0010_J\u0011\u0010`\u001a\u0004\u0018\u00010\u000fH\u0000\u00a2\u0006\u0004\u0008`\u0010\u0011J\u0017\u0010a\u001a\u00020\u00182\u0006\u0010\u000c\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008a\u0010bJ\u000f\u0010c\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008c\u0010+R$\u0010k\u001a\u0004\u0018\u00010d8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR*\u0010\u000c\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\u000b8\u0000@@X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008m\u0010n\u001a\u0004\u0008o\u0010p\"\u0004\u0008q\u0010rR\u0016\u0010u\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008s\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008v\u0010tR$\u0010\u007f\u001a\u0004\u0018\u00010x8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008y\u0010z\u001a\u0004\u0008{\u0010|\"\u0004\u0008}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0081\u0001\u0010\u0082\u0001R#\u0010\u0087\u0001\u001a\u000c\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001R>\u0010\u009b\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0093\u0001\u00a2\u0006\u0003\u0008\u0094\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001\"\u0006\u0008\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001R\u001c\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001R\u001b\u0010\u00a5\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R\u001b\u0010\u00a8\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001R$\u0010\u00ac\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010\u00a9\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R%\u0010\u00b0\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010\u00ad\u0001\u0018\u00010\u00a9\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ae\u0001\u0010\u00af\u0001R$\u0010\u00b2\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010\u00a9\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b1\u0001\u0010\u00ab\u0001R%\u0010\u00b6\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010\u00b3\u0001\u0018\u00010\u00a9\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001R,\u0010\u00be\u0001\u001a\u0005\u0018\u00010\u00b7\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001\u001a\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001\"\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001R2\u0010\u00c6\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00bf\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001\u001a\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001\"\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001R\u001a\u0010\u00c8\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00c7\u0001\u0010tR\u0019\u0010\u00ca\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c9\u0001\u0010\u00c9\u0001R\u0016\u0010\u00cc\u0001\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00cb\u0001\u0010\u0011R\u0017\u0010\u00cf\u0001\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cd\u0001\u0010\u00ce\u0001R\'\u0010\u00d2\u0001\u001a\u00020d2\u0006\u0010l\u001a\u00020d8@@@X\u0080\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00d0\u0001\u0010h\"\u0005\u0008\u00d1\u0001\u0010jR)\u0010\u00d7\u0001\u001a\u00020\t2\u0006\u0010l\u001a\u00020\t8@@@X\u0080\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R*\u0010\u00d9\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0093\u0001\u00a2\u0006\u0003\u0008\u0094\u00018@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d8\u0001\u0010\u0098\u0001R\u0017\u0010\u00dc\u0001\u001a\u00020;8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00da\u0001\u0010\u00db\u0001R)\u0010\u00e0\u0001\u001a\u00028\u0000\"\u0005\u0008\u0000\u0010\u00dd\u0001*\t\u0012\u0004\u0012\u00028\u00000\u00de\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00dd\u0001\u0010\u00df\u0001\u00a8\u0006\u00e1\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/style/z;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/r2;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/runtime/s0;",
        "Landroidx/compose/foundation/text/modifiers/m0;",
        "Landroidx/compose/foundation/style/c0;",
        "styleState",
        "Landroidx/compose/foundation/style/k;",
        "style",
        "<init>",
        "(Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)V",
        "Landroidx/compose/foundation/style/h;",
        "zc",
        "()Landroidx/compose/foundation/style/h;",
        "Ac",
        "",
        "qd",
        "(Landroidx/compose/foundation/style/h;)Z",
        "pd",
        "Landroidx/compose/ui/graphics/j3;",
        "",
        "sd",
        "(Landroidx/compose/ui/graphics/j3;)V",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/y3;",
        "Qc",
        "(Landroidx/compose/ui/graphics/drawscope/c;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/graphics/y3;",
        "",
        "index",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "shadow",
        "Gc",
        "(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V",
        "Bc",
        "Vc",
        "()V",
        "Uc",
        "flags",
        "base",
        "Zc",
        "(ILandroidx/compose/foundation/style/h;)Landroidx/compose/foundation/style/h;",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "",
        "shadowOrArray",
        "Yc",
        "(Ljava/lang/Object;Landroidx/compose/ui/graphics/j5;)V",
        "resolved",
        "Hc",
        "(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/foundation/style/h;)V",
        "Xc",
        "Cc",
        "hasBackground",
        "hasBorder",
        "hasForeground",
        "Landroidx/compose/ui/graphics/h2;",
        "bgColor",
        "Landroidx/compose/ui/graphics/x1;",
        "bgBrush",
        "borderColor",
        "borderBrush",
        "foregroundColor",
        "foregroundBrush",
        "",
        "borderWidth",
        "Dc",
        "(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/j5;ZZZJLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;F)V",
        "initial",
        "dd",
        "(Z)V",
        "X7",
        "rd",
        "Landroidx/compose/foundation/text/modifiers/u;",
        "phase",
        "Landroidx/compose/ui/text/v4;",
        "fallback",
        "j6",
        "(ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;",
        "bd",
        "(I)Landroidx/compose/foundation/style/h;",
        "Lc",
        "gd",
        "(Landroidx/compose/foundation/style/h;)V",
        "Qb",
        "Landroidx/compose/foundation/style/q;",
        "s",
        "Landroidx/compose/foundation/style/q;",
        "Nc",
        "()Landroidx/compose/foundation/style/q;",
        "kd",
        "(Landroidx/compose/foundation/style/q;)V",
        "innerNodeField",
        "value",
        "t",
        "Landroidx/compose/foundation/style/k;",
        "Tc",
        "()Landroidx/compose/foundation/style/k;",
        "od",
        "(Landroidx/compose/foundation/style/k;)V",
        "u",
        "Landroidx/compose/foundation/style/h;",
        "_resolved",
        "v",
        "_bufferOrNull",
        "Landroidx/compose/foundation/style/l;",
        "w",
        "Landroidx/compose/foundation/style/l;",
        "Jc",
        "()Landroidx/compose/foundation/style/l;",
        "id",
        "(Landroidx/compose/foundation/style/l;)V",
        "animations",
        "Landroidx/compose/ui/graphics/layer/c;",
        "x",
        "Landroidx/compose/ui/graphics/layer/c;",
        "borderLayer",
        "Lkotlin/Function0;",
        "y",
        "Lkotlin/jvm/functions/Function0;",
        "borderLayerProvider",
        "Lu/f;",
        "z",
        "Lu/f;",
        "borderLogic",
        "A",
        "Landroidx/compose/foundation/style/c0;",
        "_state",
        "Landroidx/compose/foundation/interaction/h;",
        "B",
        "Landroidx/compose/foundation/interaction/h;",
        "currentInteractionSource",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "C",
        "Lkotlin/jvm/functions/Function1;",
        "Oc",
        "()Lkotlin/jvm/functions/Function1;",
        "ld",
        "(Lkotlin/jvm/functions/Function1;)V",
        "layerBlock",
        "D",
        "J",
        "lastSize",
        "Landroidx/compose/ui/unit/x;",
        "E",
        "Landroidx/compose/ui/unit/x;",
        "lastLayoutDirection",
        "F",
        "Landroidx/compose/ui/graphics/j5;",
        "lastShape",
        "G",
        "Landroidx/compose/ui/graphics/y3;",
        "lastOutline",
        "",
        "H",
        "[Landroidx/compose/ui/graphics/shadow/l;",
        "lastInnerShadow",
        "Landroidx/compose/ui/graphics/shadow/h;",
        "I",
        "[Landroidx/compose/ui/graphics/shadow/h;",
        "cachedInnerShadowPainters",
        "L",
        "lastDropShadow",
        "Landroidx/compose/ui/graphics/shadow/e;",
        "M",
        "[Landroidx/compose/ui/graphics/shadow/e;",
        "cachedDropShadowPainters",
        "Lkotlinx/coroutines/m2;",
        "Q",
        "Lkotlinx/coroutines/m2;",
        "Rc",
        "()Lkotlinx/coroutines/m2;",
        "md",
        "(Lkotlinx/coroutines/m2;)V",
        "sourceJob",
        "Landroidx/collection/n2;",
        "X",
        "Landroidx/collection/n2;",
        "Ic",
        "()Landroidx/collection/n2;",
        "hd",
        "(Landroidx/collection/n2;)V",
        "ancestorNodes",
        "Y",
        "cachedInheritedStyle",
        "Z",
        "inheritedStyleDirty",
        "Kc",
        "bufferNonNull",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
        "Mc",
        "jd",
        "innerNode",
        "Sc",
        "()Landroidx/compose/foundation/style/c0;",
        "nd",
        "(Landroidx/compose/foundation/style/c0;)V",
        "state",
        "Pc",
        "layerBlockNonNull",
        "v6",
        "()Ljava/lang/Object;",
        "traverseKey",
        "T",
        "Landroidx/compose/runtime/r0;",
        "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;",
        "currentValue",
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
        "SMAP\nStyleModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleOuterNode\n+ 2 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,994:1\n934#2:995\n934#2:996\n934#2:997\n934#2:998\n940#2,4:1002\n940#2,4:1008\n937#2:1013\n937#2:1015\n937#2:1017\n937#2:1019\n929#2:1021\n929#2:1023\n929#2:1035\n929#2:1036\n929#2:1038\n929#2:1050\n929#2,4:1051\n929#2,4:1055\n27#3:999\n27#3:1000\n27#3:1014\n27#3:1016\n27#3:1018\n27#3:1020\n27#3:1022\n27#3:1024\n27#3:1037\n27#3:1039\n27#3:1069\n27#3:1070\n27#3:1071\n27#3:1072\n105#4:1001\n105#4:1006\n105#4:1007\n105#4:1012\n101#4,10:1025\n101#4,10:1040\n635#5:1059\n635#5:1060\n1#6:1061\n1516#7:1062\n1516#7:1073\n301#8,6:1063\n*S KotlinDebug\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleOuterNode\n*L\n321#1:995\n322#1:996\n323#1:997\n324#1:998\n330#1:1002,4\n332#1:1008,4\n334#1:1013\n335#1:1015\n336#1:1017\n337#1:1019\n339#1:1021\n343#1:1023\n350#1:1035\n354#1:1036\n358#1:1038\n365#1:1050\n394#1:1051,4\n398#1:1055,4\n326#1:999\n327#1:1000\n334#1:1014\n335#1:1016\n336#1:1018\n337#1:1020\n340#1:1022\n346#1:1024\n355#1:1037\n361#1:1039\n374#1:1069\n376#1:1070\n380#1:1071\n382#1:1072\n329#1:1001\n330#1:1006\n331#1:1007\n332#1:1012\n347#1:1025,10\n362#1:1040,10\n458#1:1059\n459#1:1060\n750#1:1062\n766#1:1073\n780#1:1063,6\n*E\n"
    }
.end annotation


# static fields
.field public static final p0:I = 0x8


# instance fields
.field private A:Landroidx/compose/foundation/style/c0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Landroidx/compose/foundation/interaction/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private C:Lkotlin/jvm/functions/Function1;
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

.field private D:J

.field private E:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private F:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private G:Landroidx/compose/ui/graphics/y3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private H:[Landroidx/compose/ui/graphics/shadow/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private I:[Landroidx/compose/ui/graphics/shadow/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private L:[Landroidx/compose/ui/graphics/shadow/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private M:[Landroidx/compose/ui/graphics/shadow/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Q:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private X:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/style/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private Y:Landroidx/compose/foundation/style/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Z:Z

.field private s:Landroidx/compose/foundation/style/q;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Landroidx/compose/foundation/style/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Landroidx/compose/foundation/style/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Landroidx/compose/foundation/style/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/foundation/style/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/graphics/layer/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final z:Lu/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/style/c0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/style/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->t:Landroidx/compose/foundation/style/k;

    .line 6
    new-instance p2, Landroidx/compose/foundation/style/h;

    .line 8
    invoke-direct {p2}, Landroidx/compose/foundation/style/h;-><init>()V

    .line 11
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 13
    new-instance p2, Lu/f;

    .line 15
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->z:Lu/f;

    .line 20
    if-nez p1, :cond_0

    .line 22
    new-instance p1, Landroidx/compose/foundation/style/e;

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {p1, p2}, Landroidx/compose/foundation/style/e;-><init>(Landroidx/compose/foundation/interaction/h;)V

    .line 28
    :cond_0
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->A:Landroidx/compose/foundation/style/c0;

    .line 30
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Lo0/n;->a()J

    .line 38
    move-result-wide p1

    .line 39
    iput-wide p1, p0, Landroidx/compose/foundation/style/z;->D:J

    .line 41
    return-void
.end method

.method private final Ac()Landroidx/compose/foundation/style/h;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/16 v2, 0x8

    .line 5
    invoke-static {p0, v2, v0, v1, v0}, Landroidx/compose/foundation/style/z;->ad(Landroidx/compose/foundation/style/z;ILandroidx/compose/foundation/style/h;ILjava/lang/Object;)Landroidx/compose/foundation/style/h;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private final Bc(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->L:[Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-static {v0, p2}, Lkotlin/collections/ArraysKt;->hf([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/style/z;->M:[Landroidx/compose/ui/graphics/shadow/e;

    .line 16
    if-eqz v2, :cond_1

    .line 18
    invoke-static {v2, p2}, Lkotlin/collections/ArraysKt;->hf([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroidx/compose/ui/graphics/shadow/e;

    .line 24
    :cond_1
    invoke-static {v0, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 30
    if-eqz v1, :cond_2

    .line 32
    :goto_1
    move-object v2, v1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Landroidx/compose/ui/graphics/f3;->a()Landroidx/compose/ui/graphics/shadow/m;

    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0, p3, p4}, Landroidx/compose/ui/graphics/shadow/m;->c(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/e;

    .line 49
    move-result-object v1

    .line 50
    goto :goto_1

    .line 51
    :goto_2
    iget-object p3, p0, Landroidx/compose/foundation/style/z;->L:[Landroidx/compose/ui/graphics/shadow/l;

    .line 53
    if-eqz p3, :cond_3

    .line 55
    aput-object p4, p3, p2

    .line 57
    :cond_3
    iget-object p3, p0, Landroidx/compose/foundation/style/z;->M:[Landroidx/compose/ui/graphics/shadow/e;

    .line 59
    if-eqz p3, :cond_4

    .line 61
    aput-object v2, p3, p2

    .line 63
    :cond_4
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 66
    move-result-wide v4

    .line 67
    const/4 v6, 0x0

    .line 68
    const/4 v7, 0x0

    .line 69
    const/4 v8, 0x6

    .line 70
    const/4 v9, 0x0

    .line 71
    move-object v3, p1

    .line 72
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/painter/e;->h(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)V

    .line 75
    return-void
.end method

.method private static final Ec(F)F
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method private static final Fc(Landroidx/compose/foundation/style/z;)Landroidx/compose/ui/graphics/layer/c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Landroidx/compose/ui/graphics/f3;->b()Landroidx/compose/ui/graphics/layer/c;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/compose/foundation/style/z;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 19
    :cond_0
    return-object v0
.end method

.method private final Gc(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->H:[Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-static {v0, p2}, Lkotlin/collections/ArraysKt;->hf([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/style/z;->I:[Landroidx/compose/ui/graphics/shadow/h;

    .line 16
    if-eqz v2, :cond_1

    .line 18
    invoke-static {v2, p2}, Lkotlin/collections/ArraysKt;->hf([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroidx/compose/ui/graphics/shadow/h;

    .line 24
    :cond_1
    invoke-static {v0, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 30
    if-eqz v1, :cond_2

    .line 32
    :goto_1
    move-object v2, v1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Landroidx/compose/ui/graphics/f3;->a()Landroidx/compose/ui/graphics/shadow/m;

    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0, p3, p4}, Landroidx/compose/ui/graphics/shadow/m;->e(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/h;

    .line 49
    move-result-object v1

    .line 50
    goto :goto_1

    .line 51
    :goto_2
    iget-object p3, p0, Landroidx/compose/foundation/style/z;->H:[Landroidx/compose/ui/graphics/shadow/l;

    .line 53
    if-eqz p3, :cond_3

    .line 55
    aput-object p4, p3, p2

    .line 57
    :cond_3
    iget-object p3, p0, Landroidx/compose/foundation/style/z;->I:[Landroidx/compose/ui/graphics/shadow/h;

    .line 59
    if-eqz p3, :cond_4

    .line 61
    aput-object v2, p3, p2

    .line 63
    :cond_4
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 66
    move-result-wide v4

    .line 67
    const/4 v6, 0x0

    .line 68
    const/4 v7, 0x0

    .line 69
    const/4 v8, 0x6

    .line 70
    const/4 v9, 0x0

    .line 71
    move-object v3, p1

    .line 72
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/painter/e;->h(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)V

    .line 75
    return-void
.end method

.method private final Kc()Landroidx/compose/foundation/style/h;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->v:Landroidx/compose/foundation/style/h;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/style/h;

    .line 7
    invoke-direct {v0}, Landroidx/compose/foundation/style/h;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/style/z;->v:Landroidx/compose/foundation/style/h;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->v:Landroidx/compose/foundation/style/h;

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    return-object v0
.end method

.method private final Qc(Landroidx/compose/ui/graphics/drawscope/c;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/graphics/y3;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/style/z;->D:J

    .line 3
    invoke-static {v0, v1, p2, p3}, Lo0/n;->k(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->E:Landroidx/compose/ui/unit/x;

    .line 11
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 14
    move-result-object v1

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->F:Landroidx/compose/ui/graphics/j5;

    .line 19
    invoke-static {v0, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    iget-object p4, p0, Landroidx/compose/foundation/style/z;->G:Landroidx/compose/ui/graphics/y3;

    .line 27
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 34
    move-result-object v0

    .line 35
    invoke-interface {p4, p2, p3, v0, p1}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 38
    move-result-object p4

    .line 39
    :goto_0
    iput-object p4, p0, Landroidx/compose/foundation/style/z;->G:Landroidx/compose/ui/graphics/y3;

    .line 41
    iput-wide p2, p0, Landroidx/compose/foundation/style/z;->D:J

    .line 43
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->E:Landroidx/compose/ui/unit/x;

    .line 49
    return-object p4
.end method

.method private final Uc()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/style/z;->Z:Z

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/k;->m(Landroidx/compose/ui/node/j;)V

    .line 7
    return-void
.end method

.method private final Vc()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/style/z;->Z:Z

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/k;->n(Landroidx/compose/ui/node/j;)V

    .line 7
    return-void
.end method

.method private static final Wc(Landroidx/compose/foundation/style/z;JLandroidx/compose/ui/layout/t2;FFFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/style/z;->Ac()Landroidx/compose/foundation/style/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Landroidx/compose/foundation/style/z;->qd(Landroidx/compose/foundation/style/h;)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 18
    move-result v2

    .line 19
    sub-int/2addr v1, v2

    .line 20
    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    .line 23
    move-result p4

    .line 24
    sub-int/2addr v1, p4

    .line 25
    :goto_0
    move v4, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-static {p5}, Ljava/lang/Math;->round(F)I

    .line 30
    move-result v1

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-direct {p0, v0}, Landroidx/compose/foundation/style/z;->pd(Landroidx/compose/foundation/style/h;)Z

    .line 35
    move-result p4

    .line 36
    if-eqz p4, :cond_1

    .line 38
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 41
    move-result p1

    .line 42
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 45
    move-result p2

    .line 46
    sub-int/2addr p1, p2

    .line 47
    invoke-static/range {p6 .. p6}, Ljava/lang/Math;->round(F)I

    .line 50
    move-result p2

    .line 51
    sub-int/2addr p1, p2

    .line 52
    :goto_2
    move v5, p1

    .line 53
    goto :goto_3

    .line 54
    :cond_1
    invoke-static/range {p7 .. p7}, Ljava/lang/Math;->round(F)I

    .line 57
    move-result p1

    .line 58
    goto :goto_2

    .line 59
    :goto_3
    iget p1, v0, Landroidx/compose/foundation/style/h;->d:I

    .line 61
    and-int/lit8 p1, p1, 0x4

    .line 63
    if-eqz p1, :cond_2

    .line 65
    invoke-virtual {p0}, Landroidx/compose/foundation/style/z;->Pc()Lkotlin/jvm/functions/Function1;

    .line 68
    move-result-object v7

    .line 69
    const/4 v8, 0x4

    .line 70
    const/4 v9, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    move-object v3, p3

    .line 73
    move-object/from16 v2, p8

    .line 75
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/layout/t2$a;->F0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 78
    goto :goto_4

    .line 79
    :cond_2
    const/4 v7, 0x4

    .line 80
    const/4 v8, 0x0

    .line 81
    const/4 v6, 0x0

    .line 82
    move-object v3, p3

    .line 83
    move-object/from16 v2, p8

    .line 85
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 88
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    return-object p0
.end method

.method public static synthetic ad(Landroidx/compose/foundation/style/z;ILandroidx/compose/foundation/style/h;ILjava/lang/Object;)Landroidx/compose/foundation/style/h;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/style/z;->Zc(ILandroidx/compose/foundation/style/h;)Landroidx/compose/foundation/style/h;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final cd(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/node/r2;)Z
    .locals 4

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/style/z;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    move-object v0, p2

    .line 8
    check-cast v0, Landroidx/compose/foundation/style/z;

    .line 10
    iget-object v2, v0, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 12
    iget v2, v2, Landroidx/compose/foundation/style/h;->d:I

    .line 14
    and-int/lit8 v2, v2, 0x60

    .line 16
    if-nez v2, :cond_1

    .line 18
    iget-object v0, v0, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 20
    if-eqz v0, :cond_3

    .line 22
    invoke-virtual {v0}, Landroidx/compose/foundation/style/l;->h()Z

    .line 25
    move-result v0

    .line 26
    if-ne v0, v1, :cond_3

    .line 28
    :cond_1
    iget-object v0, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 30
    check-cast v0, Landroidx/collection/n2;

    .line 32
    if-nez v0, :cond_2

    .line 34
    new-instance v0, Landroidx/collection/n2;

    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-direct {v0, v2, v1, v3}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 41
    iput-object v0, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 43
    iput-object v0, p1, Landroidx/compose/foundation/style/z;->X:Landroidx/collection/n2;

    .line 45
    :cond_2
    invoke-virtual {v0, p2}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 48
    :cond_3
    return v1
.end method

.method public static synthetic ed(Landroidx/compose/foundation/style/z;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/style/z;->dd(Z)V

    .line 9
    return-void
.end method

.method private static final fd(Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/h;Lkotlin/jvm/internal/Ref$IntRef;Z)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/compose/foundation/style/z;->t:Landroidx/compose/foundation/style/k;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, p2, v1}, Landroidx/compose/foundation/style/h;->C3(Landroidx/compose/foundation/style/k;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Z)V

    .line 7
    iput-object p0, p1, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 9
    iput-object p3, p1, Landroidx/compose/foundation/style/z;->v:Landroidx/compose/foundation/style/h;

    .line 11
    iget-object p0, p1, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 13
    if-eqz p0, :cond_0

    .line 15
    xor-int/lit8 p3, p5, 0x1

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/style/l;->i(Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Z)I

    .line 20
    move-result v1

    .line 21
    :cond_0
    iput v1, p4, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private final pd(Landroidx/compose/foundation/style/h;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/style/h;->w0()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/style/h;->F2()F

    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method private final qd(Landroidx/compose/foundation/style/h;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/style/h;->R1()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/style/h;->A1()F

    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public static synthetic rc(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/node/r2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/style/z;->cd(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/node/r2;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static sc(Landroidx/compose/foundation/style/z;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/style/z;->sd(Landroidx/compose/ui/graphics/j3;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final sd(Landroidx/compose/ui/graphics/j3;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/style/z;->zc()Landroidx/compose/foundation/style/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->c0()F

    .line 8
    move-result v1

    .line 9
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->setAlpha(F)V

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->g2()F

    .line 15
    move-result v1

    .line 16
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->A(F)V

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->j2()F

    .line 22
    move-result v1

    .line 23
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->D(F)V

    .line 26
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->b3()F

    .line 29
    move-result v1

    .line 30
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->F(F)V

    .line 33
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->g3()F

    .line 36
    move-result v1

    .line 37
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->n(F)V

    .line 40
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->S1()F

    .line 43
    move-result v1

    .line 44
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->r(F)V

    .line 47
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->V1()F

    .line 50
    move-result v1

    .line 51
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->s(F)V

    .line 54
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->c2()F

    .line 57
    move-result v1

    .line 58
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->t(F)V

    .line 61
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->L2()J

    .line 64
    move-result-wide v1

    .line 65
    invoke-interface {p1, v1, v2}, Landroidx/compose/ui/graphics/j3;->D2(J)V

    .line 68
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->y0()Z

    .line 71
    move-result v1

    .line 72
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/j3;->Q(Z)V

    .line 75
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->k2()Landroidx/compose/ui/graphics/j5;

    .line 78
    move-result-object v0

    .line 79
    invoke-interface {p1, v0}, Landroidx/compose/ui/graphics/j3;->Y4(Landroidx/compose/ui/graphics/j5;)V

    .line 82
    return-void
.end method

.method public static synthetic tc(Landroidx/compose/foundation/style/z;)Landroidx/compose/ui/graphics/layer/c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/style/z;->Fc(Landroidx/compose/foundation/style/z;)Landroidx/compose/ui/graphics/layer/c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic uc(Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/h;Lkotlin/jvm/internal/Ref$IntRef;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/style/z;->fd(Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/h;Lkotlin/jvm/internal/Ref$IntRef;Z)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic vc(Landroidx/compose/foundation/style/z;JLandroidx/compose/ui/layout/t2;FFFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/foundation/style/z;->Wc(Landroidx/compose/foundation/style/z;JLandroidx/compose/ui/layout/t2;FFFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static wc(F)F
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method private static final xc(Landroidx/compose/foundation/style/z;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/style/z;->sd(Landroidx/compose/ui/graphics/j3;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic yc(Landroidx/compose/foundation/style/z;)Landroidx/compose/foundation/style/c0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/style/z;->A:Landroidx/compose/foundation/style/c0;

    .line 3
    return-object p0
.end method

.method private final zc()Landroidx/compose/foundation/style/h;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x4

    .line 4
    invoke-static {p0, v2, v0, v1, v0}, Landroidx/compose/foundation/style/z;->ad(Landroidx/compose/foundation/style/z;ILandroidx/compose/foundation/style/h;ILjava/lang/Object;)Landroidx/compose/foundation/style/h;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method


# virtual methods
.method public final Cc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/foundation/style/h;)V
    .locals 5
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/style/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/style/h;->P0()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/foundation/style/h;->k2()Landroidx/compose/ui/graphics/j5;

    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p0, v0, p2}, Landroidx/compose/foundation/style/z;->Xc(Ljava/lang/Object;Landroidx/compose/ui/graphics/j5;)V

    .line 15
    instance-of v1, v0, [Ljava/lang/Object;

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_2

    .line 20
    check-cast v0, [Ljava/lang/Object;

    .line 22
    array-length v1, v0

    .line 23
    :goto_0
    if-ge v2, v1, :cond_3

    .line 25
    aget-object v3, v0, v2

    .line 27
    instance-of v4, v3, Landroidx/compose/ui/graphics/shadow/l;

    .line 29
    if-eqz v4, :cond_1

    .line 31
    check-cast v3, Landroidx/compose/ui/graphics/shadow/l;

    .line 33
    invoke-direct {p0, p1, v2, p2, v3}, Landroidx/compose/foundation/style/z;->Bc(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    instance-of v1, v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 41
    if-eqz v1, :cond_3

    .line 43
    check-cast v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 45
    invoke-direct {p0, p1, v2, p2, v0}, Landroidx/compose/foundation/style/z;->Bc(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V

    .line 48
    :cond_3
    :goto_1
    return-void
.end method

.method public final Dc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/j5;ZZZJLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;F)V
    .locals 12
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, p1, v0, v1, p2}, Landroidx/compose/foundation/style/z;->Qc(Landroidx/compose/ui/graphics/drawscope/c;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/graphics/y3;

    .line 8
    move-result-object v3

    .line 9
    if-eqz p3, :cond_1

    .line 11
    if-eqz p8, :cond_0

    .line 13
    const/16 v9, 0x3c

    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    move-object v2, p1

    .line 21
    move-object/from16 v4, p8

    .line 23
    invoke-static/range {v2 .. v10}, Landroidx/compose/ui/graphics/z3;->d(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/y3;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v10, 0x3c

    .line 29
    const/4 v11, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v9, 0x0

    .line 34
    move-object v2, p1

    .line 35
    move-wide/from16 v4, p6

    .line 37
    invoke-static/range {v2 .. v11}, Landroidx/compose/ui/graphics/z3;->f(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/y3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 40
    :cond_1
    :goto_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 43
    if-eqz p5, :cond_3

    .line 45
    if-eqz p14, :cond_2

    .line 47
    const/16 v9, 0x3c

    .line 49
    const/4 v10, 0x0

    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    move-object v2, p1

    .line 55
    move-object/from16 v4, p14

    .line 57
    invoke-static/range {v2 .. v10}, Landroidx/compose/ui/graphics/z3;->d(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/y3;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const/16 v10, 0x3c

    .line 63
    const/4 v11, 0x0

    .line 64
    const/4 v6, 0x0

    .line 65
    const/4 v7, 0x0

    .line 66
    const/4 v8, 0x0

    .line 67
    const/4 v9, 0x0

    .line 68
    move-object v2, p1

    .line 69
    move-wide/from16 v4, p12

    .line 71
    invoke-static/range {v2 .. v11}, Landroidx/compose/ui/graphics/z3;->f(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/y3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 74
    :cond_3
    :goto_1
    if-eqz p4, :cond_6

    .line 76
    if-nez p11, :cond_4

    .line 78
    new-instance p2, Landroidx/compose/ui/graphics/l5;

    .line 80
    const/4 p3, 0x0

    .line 81
    move-wide/from16 v0, p9

    .line 83
    invoke-direct {p2, v0, v1, p3}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    move-object/from16 p2, p11

    .line 89
    :goto_2
    iget-object p3, p0, Landroidx/compose/foundation/style/z;->z:Lu/f;

    .line 91
    new-instance v0, Landroidx/compose/foundation/style/t;

    .line 93
    move/from16 v1, p15

    .line 95
    invoke-direct {v0, v1}, Landroidx/compose/foundation/style/t;-><init>(F)V

    .line 98
    iget-object v1, p0, Landroidx/compose/foundation/style/z;->y:Lkotlin/jvm/functions/Function0;

    .line 100
    if-nez v1, :cond_5

    .line 102
    new-instance v1, Landroidx/compose/foundation/style/u;

    .line 104
    invoke-direct {v1, p0}, Landroidx/compose/foundation/style/u;-><init>(Landroidx/compose/foundation/style/z;)V

    .line 107
    iput-object v1, p0, Landroidx/compose/foundation/style/z;->y:Lkotlin/jvm/functions/Function0;

    .line 109
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    :cond_5
    const/16 v2, 0x20

    .line 113
    const/4 v4, 0x0

    .line 114
    const-wide/16 v5, 0x0

    .line 116
    move-object/from16 p5, p2

    .line 118
    move-object p2, p3

    .line 119
    move-object/from16 p4, v0

    .line 121
    move-object/from16 p6, v1

    .line 123
    move/from16 p10, v2

    .line 125
    move-object/from16 p7, v3

    .line 127
    move-object/from16 p11, v4

    .line 129
    move-wide/from16 p8, v5

    .line 131
    move-object p3, p1

    .line 132
    invoke-static/range {p2 .. p11}, Lu/f;->o(Lu/f;Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/y3;JILjava/lang/Object;)V

    .line 135
    :cond_6
    return-void
.end method

.method public final Hc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/foundation/style/h;)V
    .locals 5
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/style/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/style/h;->w1()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/foundation/style/h;->k2()Landroidx/compose/ui/graphics/j5;

    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p0, v0, p2}, Landroidx/compose/foundation/style/z;->Yc(Ljava/lang/Object;Landroidx/compose/ui/graphics/j5;)V

    .line 15
    instance-of v1, v0, [Ljava/lang/Object;

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_2

    .line 20
    check-cast v0, [Ljava/lang/Object;

    .line 22
    array-length v1, v0

    .line 23
    :goto_0
    if-ge v2, v1, :cond_3

    .line 25
    aget-object v3, v0, v2

    .line 27
    instance-of v4, v3, Landroidx/compose/ui/graphics/shadow/l;

    .line 29
    if-eqz v4, :cond_1

    .line 31
    check-cast v3, Landroidx/compose/ui/graphics/shadow/l;

    .line 33
    invoke-direct {p0, p1, v2, p2, v3}, Landroidx/compose/foundation/style/z;->Gc(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    instance-of v1, v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 41
    if-eqz v1, :cond_3

    .line 43
    check-cast v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 45
    invoke-direct {p0, p1, v2, p2, v0}, Landroidx/compose/foundation/style/z;->Gc(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V

    .line 48
    :cond_3
    :goto_1
    return-void
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Ic()Landroidx/collection/n2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/style/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->X:Landroidx/collection/n2;

    .line 3
    return-object v0
.end method

.method public final Jc()Landroidx/compose/foundation/style/l;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 3
    return-object v0
.end method

.method public final Lc()Landroidx/compose/foundation/style/h;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/style/z;->Z:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->Y:Landroidx/compose/foundation/style/h;

    .line 9
    return-object v0
.end method

.method public final Mc()Landroidx/compose/foundation/style/q;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->s:Landroidx/compose/foundation/style/q;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "StyleOuterNode with no corresponding StyleInnerNode"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public final Nc()Landroidx/compose/foundation/style/q;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->s:Landroidx/compose/foundation/style/q;

    .line 3
    return-object v0
.end method

.method public final Oc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->C:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final Pc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->C:Lkotlin/jvm/functions/Function1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/style/x;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/style/x;-><init>(Landroidx/compose/foundation/style/z;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/style/z;->C:Lkotlin/jvm/functions/Function1;

    .line 12
    :cond_0
    return-object v0
.end method

.method public Qb()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 9
    move-result-object v2

    .line 10
    invoke-interface {v2}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 13
    move-result-object v2

    .line 14
    invoke-interface {v2, v0}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 17
    iput-object v1, p0, Landroidx/compose/foundation/style/z;->x:Landroidx/compose/ui/graphics/layer/c;

    .line 19
    :cond_0
    iput-object v1, p0, Landroidx/compose/foundation/style/z;->y:Lkotlin/jvm/functions/Function0;

    .line 21
    return-void
.end method

.method public final Rc()Lkotlinx/coroutines/m2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->Q:Lkotlinx/coroutines/m2;

    .line 3
    return-object v0
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 21
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {v0, v2, v3, v2, v3}, Landroidx/compose/foundation/style/z;->ad(Landroidx/compose/foundation/style/z;ILandroidx/compose/foundation/style/h;ILjava/lang/Object;)Landroidx/compose/foundation/style/h;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->h0()J

    .line 14
    move-result-wide v6

    .line 15
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->e0()Landroidx/compose/ui/graphics/x1;

    .line 18
    move-result-object v8

    .line 19
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->q1()J

    .line 22
    move-result-wide v12

    .line 23
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->p1()Landroidx/compose/ui/graphics/x1;

    .line 26
    move-result-object v14

    .line 27
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->r0()J

    .line 30
    move-result-wide v9

    .line 31
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->q0()Landroidx/compose/ui/graphics/x1;

    .line 34
    move-result-object v11

    .line 35
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->t0()F

    .line 38
    move-result v15

    .line 39
    const/high16 v3, 0x40000000    # 2.0f

    .line 41
    div-float v3, v15, v3

    .line 43
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->k2()Landroidx/compose/ui/graphics/j5;

    .line 46
    move-result-object v4

    .line 47
    const/4 v5, 0x0

    .line 48
    cmpl-float v3, v3, v5

    .line 50
    const/4 v5, 0x0

    .line 51
    const/16 v16, 0x1

    .line 53
    if-lez v3, :cond_0

    .line 55
    move-object v3, v4

    .line 56
    move/from16 v4, v16

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move-object v3, v4

    .line 60
    move v4, v5

    .line 61
    :goto_0
    const-wide/16 v17, 0x10

    .line 63
    cmp-long v19, v6, v17

    .line 65
    if-eqz v19, :cond_1

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    if-eqz v8, :cond_2

    .line 70
    :goto_1
    move-object/from16 v19, v3

    .line 72
    move/from16 v3, v16

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    move-object/from16 v19, v3

    .line 77
    move v3, v5

    .line 78
    :goto_2
    cmp-long v17, v12, v17

    .line 80
    if-eqz v17, :cond_3

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    if-eqz v14, :cond_4

    .line 85
    :goto_3
    move/from16 v5, v16

    .line 87
    :cond_4
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/style/z;->Cc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/foundation/style/h;)V

    .line 90
    move-object/from16 v20, v2

    .line 92
    move-object/from16 v2, v19

    .line 94
    invoke-virtual/range {v0 .. v15}, Landroidx/compose/foundation/style/z;->Dc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/j5;ZZZJLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;F)V

    .line 97
    move-object v3, v2

    .line 98
    move-object/from16 v2, v20

    .line 100
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/style/z;->Hc(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/foundation/style/h;)V

    .line 103
    iput-object v3, v0, Landroidx/compose/foundation/style/z;->F:Landroidx/compose/ui/graphics/j5;

    .line 105
    return-void
.end method

.method public final Sc()Landroidx/compose/foundation/style/c0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->A:Landroidx/compose/foundation/style/c0;

    .line 3
    return-object v0
.end method

.method public T(Landroidx/compose/runtime/r0;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroidx/compose/runtime/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/r0<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Tc()Landroidx/compose/foundation/style/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->t:Landroidx/compose/foundation/style/k;

    .line 3
    return-object v0
.end method

.method public X7()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v0, v1}, Landroidx/compose/foundation/style/z;->ed(Landroidx/compose/foundation/style/z;ZILjava/lang/Object;)V

    .line 7
    return-void
.end method

.method public final Xc(Ljava/lang/Object;Landroidx/compose/ui/graphics/j5;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->L:[Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/style/z;->M:[Landroidx/compose/ui/graphics/shadow/e;

    .line 5
    instance-of v2, p1, [Ljava/lang/Object;

    .line 7
    if-eqz v2, :cond_0

    .line 9
    check-cast p1, [Ljava/lang/Object;

    .line 11
    array-length p1, p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    :goto_0
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v0, :cond_5

    .line 18
    iget-object v4, p0, Landroidx/compose/foundation/style/z;->F:Landroidx/compose/ui/graphics/j5;

    .line 20
    invoke-static {v4, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_1

    .line 26
    goto :goto_3

    .line 27
    :cond_1
    array-length p2, v0

    .line 28
    if-eq p2, p1, :cond_4

    .line 30
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    const-string v0, "copyOf(...)"

    .line 36
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    check-cast p2, [Landroidx/compose/ui/graphics/shadow/l;

    .line 41
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->L:[Landroidx/compose/ui/graphics/shadow/l;

    .line 43
    if-eqz v1, :cond_2

    .line 45
    invoke-static {v1, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    check-cast p1, [Landroidx/compose/ui/graphics/shadow/e;

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    new-array p2, p1, [Landroidx/compose/ui/graphics/shadow/e;

    .line 57
    :goto_1
    if-ge v3, p1, :cond_3

    .line 59
    aput-object v2, p2, v3

    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move-object p1, p2

    .line 65
    :goto_2
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->M:[Landroidx/compose/ui/graphics/shadow/e;

    .line 67
    :cond_4
    return-void

    .line 68
    :cond_5
    :goto_3
    new-array p2, p1, [Landroidx/compose/ui/graphics/shadow/l;

    .line 70
    move v0, v3

    .line 71
    :goto_4
    if-ge v0, p1, :cond_6

    .line 73
    aput-object v2, p2, v0

    .line 75
    add-int/lit8 v0, v0, 0x1

    .line 77
    goto :goto_4

    .line 78
    :cond_6
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->L:[Landroidx/compose/ui/graphics/shadow/l;

    .line 80
    new-array p2, p1, [Landroidx/compose/ui/graphics/shadow/e;

    .line 82
    :goto_5
    if-ge v3, p1, :cond_7

    .line 84
    aput-object v2, p2, v3

    .line 86
    add-int/lit8 v3, v3, 0x1

    .line 88
    goto :goto_5

    .line 89
    :cond_7
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->M:[Landroidx/compose/ui/graphics/shadow/e;

    .line 91
    return-void
.end method

.method public final Yc(Ljava/lang/Object;Landroidx/compose/ui/graphics/j5;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->H:[Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/style/z;->I:[Landroidx/compose/ui/graphics/shadow/h;

    .line 5
    instance-of v2, p1, [Ljava/lang/Object;

    .line 7
    if-eqz v2, :cond_0

    .line 9
    check-cast p1, [Ljava/lang/Object;

    .line 11
    array-length p1, p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    :goto_0
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v0, :cond_5

    .line 18
    iget-object v4, p0, Landroidx/compose/foundation/style/z;->F:Landroidx/compose/ui/graphics/j5;

    .line 20
    invoke-static {v4, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_1

    .line 26
    goto :goto_3

    .line 27
    :cond_1
    array-length p2, v0

    .line 28
    if-eq p2, p1, :cond_4

    .line 30
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    const-string v0, "copyOf(...)"

    .line 36
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    check-cast p2, [Landroidx/compose/ui/graphics/shadow/l;

    .line 41
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->H:[Landroidx/compose/ui/graphics/shadow/l;

    .line 43
    if-eqz v1, :cond_2

    .line 45
    invoke-static {v1, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    check-cast p1, [Landroidx/compose/ui/graphics/shadow/h;

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    new-array p2, p1, [Landroidx/compose/ui/graphics/shadow/h;

    .line 57
    :goto_1
    if-ge v3, p1, :cond_3

    .line 59
    aput-object v2, p2, v3

    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    move-object p1, p2

    .line 65
    :goto_2
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->I:[Landroidx/compose/ui/graphics/shadow/h;

    .line 67
    :cond_4
    return-void

    .line 68
    :cond_5
    :goto_3
    new-array p2, p1, [Landroidx/compose/ui/graphics/shadow/l;

    .line 70
    move v0, v3

    .line 71
    :goto_4
    if-ge v0, p1, :cond_6

    .line 73
    aput-object v2, p2, v0

    .line 75
    add-int/lit8 v0, v0, 0x1

    .line 77
    goto :goto_4

    .line 78
    :cond_6
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->H:[Landroidx/compose/ui/graphics/shadow/l;

    .line 80
    new-array p2, p1, [Landroidx/compose/ui/graphics/shadow/h;

    .line 82
    :goto_5
    if-ge v3, p1, :cond_7

    .line 84
    aput-object v2, p2, v3

    .line 86
    add-int/lit8 v3, v3, 0x1

    .line 88
    goto :goto_5

    .line 89
    :cond_7
    iput-object p2, p0, Landroidx/compose/foundation/style/z;->I:[Landroidx/compose/ui/graphics/shadow/h;

    .line 91
    return-void
.end method

.method public final Zc(ILandroidx/compose/foundation/style/h;)Landroidx/compose/foundation/style/h;
    .locals 2
    .param p2    # Landroidx/compose/foundation/style/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/style/l;->h()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1, p2, p0, p1}, Landroidx/compose/foundation/style/l;->m(Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/z;I)Landroidx/compose/foundation/style/h;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    return-object p2
.end method

.method public final bd(I)Landroidx/compose/foundation/style/h;
    .locals 16
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 8
    iget-object v2, v0, Landroidx/compose/foundation/style/z;->X:Landroidx/collection/n2;

    .line 10
    iput-object v2, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 12
    iget-object v2, v0, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 14
    iget v2, v2, Landroidx/compose/foundation/style/h;->d:I

    .line 16
    and-int/lit8 v2, v2, 0x60

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x1

    .line 21
    if-nez v2, :cond_0

    .line 23
    iget-object v2, v0, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 25
    if-eqz v2, :cond_2

    .line 27
    invoke-virtual {v2}, Landroidx/compose/foundation/style/l;->h()Z

    .line 30
    move-result v2

    .line 31
    if-ne v2, v5, :cond_2

    .line 33
    :cond_0
    iget-object v2, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 35
    check-cast v2, Landroidx/collection/n2;

    .line 37
    if-nez v2, :cond_1

    .line 39
    new-instance v2, Landroidx/collection/n2;

    .line 41
    invoke-direct {v2, v4, v5, v3}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 44
    iput-object v2, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 46
    iput-object v2, v0, Landroidx/compose/foundation/style/z;->X:Landroidx/collection/n2;

    .line 48
    :cond_1
    invoke-virtual {v2, v0}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 51
    :cond_2
    new-instance v2, Landroidx/compose/foundation/style/y;

    .line 53
    invoke-direct {v2, v1, v0}, Landroidx/compose/foundation/style/y;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/style/z;)V

    .line 56
    const-string v6, "StyleOuterNode"

    .line 58
    invoke-static {v0, v6, v2}, Landroidx/compose/ui/node/s2;->c(Landroidx/compose/ui/node/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 61
    invoke-virtual {v0}, Landroidx/compose/foundation/style/z;->Lc()Landroidx/compose/foundation/style/h;

    .line 64
    move-result-object v2

    .line 65
    const/4 v6, -0x2

    .line 66
    const/4 v7, -0x1

    .line 67
    if-eqz v2, :cond_3

    .line 69
    move v8, v7

    .line 70
    goto :goto_0

    .line 71
    :cond_3
    move v8, v6

    .line 72
    :goto_0
    iget-object v9, v0, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 74
    if-eqz v9, :cond_4

    .line 76
    invoke-virtual {v9}, Landroidx/compose/foundation/style/l;->h()Z

    .line 79
    move-result v9

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    move v9, v4

    .line 82
    :goto_1
    iget-object v10, v0, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 84
    iget v10, v10, Landroidx/compose/foundation/style/h;->d:I

    .line 86
    and-int/lit8 v10, v10, 0x60

    .line 88
    iget-object v11, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 90
    check-cast v11, Landroidx/collection/n2;

    .line 92
    if-eqz v11, :cond_a

    .line 94
    iget-object v12, v11, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 96
    iget v11, v11, Landroidx/collection/z2;->b:I

    .line 98
    move v13, v4

    .line 99
    :goto_2
    if-ge v13, v11, :cond_a

    .line 101
    aget-object v14, v12, v13

    .line 103
    check-cast v14, Landroidx/compose/foundation/style/z;

    .line 105
    invoke-virtual {v14}, Landroidx/compose/foundation/style/z;->Lc()Landroidx/compose/foundation/style/h;

    .line 108
    move-result-object v15

    .line 109
    if-nez v9, :cond_7

    .line 111
    iget-object v9, v14, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 113
    if-eqz v9, :cond_5

    .line 115
    invoke-virtual {v9}, Landroidx/compose/foundation/style/l;->h()Z

    .line 118
    move-result v9

    .line 119
    goto :goto_3

    .line 120
    :cond_5
    move v9, v4

    .line 121
    :goto_3
    if-eqz v9, :cond_6

    .line 123
    goto :goto_4

    .line 124
    :cond_6
    move v9, v4

    .line 125
    goto :goto_5

    .line 126
    :cond_7
    :goto_4
    move v9, v5

    .line 127
    :goto_5
    iget-object v14, v14, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 129
    iget v14, v14, Landroidx/compose/foundation/style/h;->d:I

    .line 131
    and-int/lit8 v14, v14, 0x60

    .line 133
    or-int/2addr v10, v14

    .line 134
    if-nez v15, :cond_8

    .line 136
    move-object v2, v3

    .line 137
    move v8, v6

    .line 138
    goto :goto_6

    .line 139
    :cond_8
    if-nez v2, :cond_9

    .line 141
    move v8, v13

    .line 142
    move-object v2, v15

    .line 143
    :cond_9
    :goto_6
    add-int/lit8 v13, v13, 0x1

    .line 145
    goto :goto_2

    .line 146
    :cond_a
    if-nez v10, :cond_b

    .line 148
    return-object v3

    .line 149
    :cond_b
    if-eqz v2, :cond_c

    .line 151
    if-gez v8, :cond_c

    .line 153
    if-nez v9, :cond_c

    .line 155
    return-object v2

    .line 156
    :cond_c
    iget-object v3, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 158
    if-eqz v3, :cond_d

    .line 160
    if-ge v8, v7, :cond_d

    .line 162
    check-cast v3, Landroidx/collection/n2;

    .line 164
    iget v3, v3, Landroidx/collection/z2;->b:I

    .line 166
    add-int/lit8 v8, v3, -0x1

    .line 168
    :cond_d
    :goto_7
    if-ge v6, v8, :cond_12

    .line 170
    if-gez v8, :cond_e

    .line 172
    move-object v3, v0

    .line 173
    goto :goto_8

    .line 174
    :cond_e
    iget-object v3, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 176
    check-cast v3, Landroidx/collection/n2;

    .line 178
    if-nez v3, :cond_f

    .line 180
    goto :goto_9

    .line 181
    :cond_f
    invoke-virtual {v3, v8}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 184
    move-result-object v3

    .line 185
    check-cast v3, Landroidx/compose/foundation/style/z;

    .line 187
    :goto_8
    iget-object v7, v3, Landroidx/compose/foundation/style/z;->Y:Landroidx/compose/foundation/style/h;

    .line 189
    if-nez v7, :cond_10

    .line 191
    new-instance v7, Landroidx/compose/foundation/style/h;

    .line 193
    invoke-direct {v7}, Landroidx/compose/foundation/style/h;-><init>()V

    .line 196
    :cond_10
    if-eqz v2, :cond_11

    .line 198
    invoke-virtual {v2, v7}, Landroidx/compose/foundation/style/h;->P(Landroidx/compose/foundation/style/h;)V

    .line 201
    :cond_11
    iget-object v2, v3, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 203
    invoke-virtual {v7, v2}, Landroidx/compose/foundation/style/h;->i(Landroidx/compose/foundation/style/h;)V

    .line 206
    invoke-virtual {v3, v7}, Landroidx/compose/foundation/style/z;->gd(Landroidx/compose/foundation/style/h;)V

    .line 209
    move-object v2, v7

    .line 210
    :goto_9
    add-int/lit8 v8, v8, -0x1

    .line 212
    goto :goto_7

    .line 213
    :cond_12
    if-eqz v9, :cond_19

    .line 215
    new-instance v3, Landroidx/compose/foundation/style/h;

    .line 217
    invoke-direct {v3}, Landroidx/compose/foundation/style/h;-><init>()V

    .line 220
    if-eqz v2, :cond_13

    .line 222
    invoke-virtual {v2, v3}, Landroidx/compose/foundation/style/h;->P(Landroidx/compose/foundation/style/h;)V

    .line 225
    :cond_13
    iget-object v2, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 227
    check-cast v2, Landroidx/collection/n2;

    .line 229
    if-eqz v2, :cond_14

    .line 231
    iget v4, v2, Landroidx/collection/z2;->b:I

    .line 233
    :cond_14
    invoke-static {v0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 240
    move-result-object v2

    .line 241
    sub-int/2addr v4, v5

    .line 242
    :goto_a
    if-ge v6, v4, :cond_18

    .line 244
    if-gez v4, :cond_15

    .line 246
    move-object v5, v0

    .line 247
    goto :goto_b

    .line 248
    :cond_15
    iget-object v5, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 250
    check-cast v5, Landroidx/collection/n2;

    .line 252
    if-nez v5, :cond_17

    .line 254
    :cond_16
    move/from16 v8, p1

    .line 256
    goto :goto_c

    .line 257
    :cond_17
    invoke-virtual {v5, v4}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 260
    move-result-object v5

    .line 261
    check-cast v5, Landroidx/compose/foundation/style/z;

    .line 263
    :goto_b
    iget-object v7, v5, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 265
    if-eqz v7, :cond_16

    .line 267
    move/from16 v8, p1

    .line 269
    invoke-virtual {v7, v3, v2, v5, v8}, Landroidx/compose/foundation/style/l;->b(Landroidx/compose/foundation/style/h;Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/z;I)V

    .line 272
    :goto_c
    add-int/lit8 v4, v4, -0x1

    .line 274
    goto :goto_a

    .line 275
    :cond_18
    return-object v3

    .line 276
    :cond_19
    return-object v2
.end method

.method public final dd(Z)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    move-object v3, p0

    .line 8
    goto/16 :goto_5

    .line 10
    :cond_0
    if-eqz p1, :cond_1

    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    move-object v5, v0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 17
    goto :goto_0

    .line 18
    :goto_1
    if-eqz p1, :cond_2

    .line 20
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->u:Landroidx/compose/foundation/style/h;

    .line 22
    :goto_2
    move-object v2, v0

    .line 23
    goto :goto_3

    .line 24
    :cond_2
    invoke-direct {p0}, Landroidx/compose/foundation/style/z;->Kc()Landroidx/compose/foundation/style/h;

    .line 27
    move-result-object v0

    .line 28
    goto :goto_2

    .line 29
    :goto_3
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v2}, Landroidx/compose/foundation/style/h;->w()V

    .line 40
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 42
    if-eqz v0, :cond_3

    .line 44
    invoke-virtual {v0}, Landroidx/compose/foundation/style/l;->j()V

    .line 47
    :cond_3
    new-instance v6, Lkotlin/jvm/internal/Ref$IntRef;

    .line 49
    invoke-direct {v6}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 52
    new-instance v1, Landroidx/compose/foundation/style/w;

    .line 54
    move-object v3, p0

    .line 55
    move v7, p1

    .line 56
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/style/w;-><init>(Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/h;Lkotlin/jvm/internal/Ref$IntRef;Z)V

    .line 59
    invoke-static {p0, v1}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 62
    iget p1, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 64
    if-eqz v5, :cond_4

    .line 66
    const/4 v0, -0x1

    .line 67
    invoke-virtual {v5, v2, v0}, Landroidx/compose/foundation/style/h;->Y(Landroidx/compose/foundation/style/h;I)I

    .line 70
    move-result v0

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    iget v0, v2, Landroidx/compose/foundation/style/h;->d:I

    .line 74
    :goto_4
    or-int/2addr p1, v0

    .line 75
    iget-object v0, v3, Landroidx/compose/foundation/style/z;->A:Landroidx/compose/foundation/style/c0;

    .line 77
    invoke-virtual {v0}, Landroidx/compose/foundation/style/c0;->b()Landroidx/compose/foundation/interaction/h;

    .line 80
    move-result-object v0

    .line 81
    iget-object v1, v3, Landroidx/compose/foundation/style/z;->B:Landroidx/compose/foundation/interaction/h;

    .line 83
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_5

    .line 89
    invoke-virtual {p0}, Landroidx/compose/foundation/style/z;->rd()V

    .line 92
    :cond_5
    if-eqz v7, :cond_6

    .line 94
    goto :goto_5

    .line 95
    :cond_6
    and-int/lit8 v0, p1, 0x1

    .line 97
    if-eqz v0, :cond_7

    .line 99
    invoke-virtual {p0}, Landroidx/compose/foundation/style/z;->Mc()Landroidx/compose/foundation/style/q;

    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 110
    :cond_7
    and-int/lit8 v0, p1, 0x8

    .line 112
    if-eqz v0, :cond_8

    .line 114
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 121
    :cond_8
    and-int/lit8 v0, p1, 0x2

    .line 123
    if-eqz v0, :cond_9

    .line 125
    invoke-virtual {p0}, Landroidx/compose/foundation/style/z;->Mc()Landroidx/compose/foundation/style/q;

    .line 128
    move-result-object v0

    .line 129
    const/4 v1, 0x2

    .line 130
    invoke-static {v0, v1}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->f7()V

    .line 137
    :cond_9
    and-int/lit8 v0, p1, 0x4

    .line 139
    if-eqz v0, :cond_a

    .line 141
    invoke-virtual {p0}, Landroidx/compose/foundation/style/z;->Pc()Lkotlin/jvm/functions/Function1;

    .line 144
    move-result-object v0

    .line 145
    invoke-static {p0, v0}, Landroidx/compose/ui/node/j0;->f(Landroidx/compose/ui/node/g0;Lkotlin/jvm/functions/Function1;)V

    .line 148
    :cond_a
    and-int/lit8 v0, p1, 0x20

    .line 150
    if-eqz v0, :cond_b

    .line 152
    invoke-direct {p0}, Landroidx/compose/foundation/style/z;->Vc()V

    .line 155
    :cond_b
    and-int/lit8 p1, p1, 0x40

    .line 157
    if-eqz p1, :cond_c

    .line 159
    invoke-direct {p0}, Landroidx/compose/foundation/style/z;->Uc()V

    .line 162
    :cond_c
    :goto_5
    return-void
.end method

.method public final gd(Landroidx/compose/foundation/style/h;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/style/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/style/z;->Z:Z

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->Y:Landroidx/compose/foundation/style/h;

    .line 6
    return-void
.end method

.method public final hd(Landroidx/collection/n2;)V
    .locals 0
    .param p1    # Landroidx/collection/n2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/style/z;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->X:Landroidx/collection/n2;

    .line 3
    return-void
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 18
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct/range {p0 .. p0}, Landroidx/compose/foundation/style/z;->Ac()Landroidx/compose/foundation/style/h;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->Y0()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->A1()F

    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_0

    .line 19
    :goto_0
    move v8, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    add-float/2addr v1, v2

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->U0()F

    .line 26
    move-result v1

    .line 27
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->R1()F

    .line 30
    move-result v2

    .line 31
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 37
    :goto_2
    move v7, v1

    .line 38
    goto :goto_3

    .line 39
    :cond_1
    add-float/2addr v1, v2

    .line 40
    goto :goto_2

    .line 41
    :goto_3
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->Z0()F

    .line 44
    move-result v1

    .line 45
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->F2()F

    .line 48
    move-result v2

    .line 49
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_2

    .line 55
    :goto_4
    move v10, v1

    .line 56
    goto :goto_5

    .line 57
    :cond_2
    add-float/2addr v1, v2

    .line 58
    goto :goto_4

    .line 59
    :goto_5
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->Q0()F

    .line 62
    move-result v1

    .line 63
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->w0()F

    .line 66
    move-result v2

    .line 67
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_3

    .line 73
    :goto_6
    move v9, v1

    .line 74
    goto :goto_7

    .line 75
    :cond_3
    add-float/2addr v1, v2

    .line 76
    goto :goto_6

    .line 77
    :goto_7
    add-float v1, v8, v7

    .line 79
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 82
    move-result v1

    .line 83
    add-float v2, v10, v9

    .line 85
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 88
    move-result v2

    .line 89
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 92
    move-result v3

    .line 93
    sub-int/2addr v3, v1

    .line 94
    const/4 v4, 0x0

    .line 95
    if-gez v3, :cond_4

    .line 97
    move v3, v4

    .line 98
    :cond_4
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 101
    move-result v5

    .line 102
    const v6, 0x7fffffff

    .line 105
    if-ne v5, v6, :cond_5

    .line 107
    goto :goto_8

    .line 108
    :cond_5
    add-int/2addr v5, v1

    .line 109
    if-gez v5, :cond_6

    .line 111
    move v5, v4

    .line 112
    :cond_6
    :goto_8
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 115
    move-result v11

    .line 116
    sub-int/2addr v11, v2

    .line 117
    if-gez v11, :cond_7

    .line 119
    move v11, v4

    .line 120
    :cond_7
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 123
    move-result v12

    .line 124
    if-ne v12, v6, :cond_9

    .line 126
    :cond_8
    move v4, v12

    .line 127
    goto :goto_9

    .line 128
    :cond_9
    add-int/2addr v12, v2

    .line 129
    if-gez v12, :cond_8

    .line 131
    :goto_9
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->P1()F

    .line 134
    move-result v6

    .line 135
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 138
    move-result v12

    .line 139
    if-eqz v12, :cond_a

    .line 141
    goto :goto_a

    .line 142
    :cond_a
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 145
    move-result v3

    .line 146
    :goto_a
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->L1()F

    .line 149
    move-result v6

    .line 150
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 153
    move-result v12

    .line 154
    if-eqz v12, :cond_b

    .line 156
    goto :goto_b

    .line 157
    :cond_b
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 160
    move-result v5

    .line 161
    :goto_b
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->N1()F

    .line 164
    move-result v6

    .line 165
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 168
    move-result v12

    .line 169
    if-eqz v12, :cond_c

    .line 171
    goto :goto_c

    .line 172
    :cond_c
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 175
    move-result v11

    .line 176
    :goto_c
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->J1()F

    .line 179
    move-result v6

    .line 180
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 183
    move-result v12

    .line 184
    if-eqz v12, :cond_d

    .line 186
    goto :goto_d

    .line 187
    :cond_d
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 190
    move-result v4

    .line 191
    :goto_d
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->k3()F

    .line 194
    move-result v6

    .line 195
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 198
    move-result v6

    .line 199
    if-nez v6, :cond_f

    .line 201
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->k3()F

    .line 204
    move-result v3

    .line 205
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 208
    move-result v3

    .line 209
    :cond_e
    :goto_e
    move v5, v3

    .line 210
    goto :goto_10

    .line 211
    :cond_f
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->m3()F

    .line 214
    move-result v6

    .line 215
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 218
    move-result v6

    .line 219
    if-nez v6, :cond_11

    .line 221
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 224
    move-result v6

    .line 225
    if-eqz v6, :cond_11

    .line 227
    int-to-float v6, v5

    .line 228
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->m3()F

    .line 231
    move-result v12

    .line 232
    mul-float/2addr v12, v6

    .line 233
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 236
    move-result v6

    .line 237
    if-ge v6, v3, :cond_10

    .line 239
    goto :goto_f

    .line 240
    :cond_10
    move v3, v6

    .line 241
    :goto_f
    if-le v3, v5, :cond_e

    .line 243
    move v3, v5

    .line 244
    goto :goto_e

    .line 245
    :cond_11
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->A1()F

    .line 248
    move-result v6

    .line 249
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 252
    move-result v6

    .line 253
    if-nez v6, :cond_12

    .line 255
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->R1()F

    .line 258
    move-result v6

    .line 259
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 262
    move-result v6

    .line 263
    if-nez v6, :cond_12

    .line 265
    move v3, v5

    .line 266
    :cond_12
    :goto_10
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->t1()F

    .line 269
    move-result v6

    .line 270
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 273
    move-result v6

    .line 274
    if-nez v6, :cond_14

    .line 276
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->t1()F

    .line 279
    move-result v0

    .line 280
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 283
    move-result v11

    .line 284
    :cond_13
    :goto_11
    move v4, v11

    .line 285
    goto :goto_13

    .line 286
    :cond_14
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->u1()F

    .line 289
    move-result v6

    .line 290
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 293
    move-result v6

    .line 294
    if-nez v6, :cond_16

    .line 296
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->i(J)Z

    .line 299
    move-result v6

    .line 300
    if-eqz v6, :cond_16

    .line 302
    int-to-float v6, v4

    .line 303
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->u1()F

    .line 306
    move-result v0

    .line 307
    mul-float/2addr v0, v6

    .line 308
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 311
    move-result v0

    .line 312
    if-ge v0, v11, :cond_15

    .line 314
    goto :goto_12

    .line 315
    :cond_15
    move v11, v0

    .line 316
    :goto_12
    if-le v11, v4, :cond_13

    .line 318
    move v11, v4

    .line 319
    goto :goto_11

    .line 320
    :cond_16
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->F2()F

    .line 323
    move-result v6

    .line 324
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 327
    move-result v6

    .line 328
    if-nez v6, :cond_17

    .line 330
    invoke-virtual {v0}, Landroidx/compose/foundation/style/h;->w0()F

    .line 333
    move-result v0

    .line 334
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 337
    move-result v0

    .line 338
    if-nez v0, :cond_17

    .line 340
    move v11, v4

    .line 341
    :cond_17
    :goto_13
    invoke-static {v3, v5, v11, v4}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 344
    move-result-wide v3

    .line 345
    move-object/from16 v0, p2

    .line 347
    invoke-interface {v0, v3, v4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 350
    move-result-object v6

    .line 351
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 354
    move-result v0

    .line 355
    add-int v12, v0, v1

    .line 357
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 360
    move-result v0

    .line 361
    add-int v13, v0, v2

    .line 363
    new-instance v15, Landroidx/compose/foundation/style/v;

    .line 365
    move-object/from16 v3, p0

    .line 367
    move-wide/from16 v4, p3

    .line 369
    move-object v2, v15

    .line 370
    invoke-direct/range {v2 .. v10}, Landroidx/compose/foundation/style/v;-><init>(Landroidx/compose/foundation/style/z;JLandroidx/compose/ui/layout/t2;FFFF)V

    .line 373
    const/16 v17, 0x0

    .line 375
    const/4 v14, 0x0

    .line 376
    const/16 v16, 0x4

    .line 378
    move-object/from16 v11, p1

    .line 380
    invoke-static/range {v11 .. v17}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 383
    move-result-object v0

    .line 384
    return-object v0
.end method

.method public final id(Landroidx/compose/foundation/style/l;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/style/l;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->w:Landroidx/compose/foundation/style/l;

    .line 3
    return-void
.end method

.method public j6(ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;
    .locals 0
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/style/s;->a(I)I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/style/z;->bd(I)Landroidx/compose/foundation/style/h;

    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/style/h;->f7(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    return-object p2
.end method

.method public final jd(Landroidx/compose/foundation/style/q;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/style/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->s:Landroidx/compose/foundation/style/q;

    .line 3
    return-void
.end method

.method public final kd(Landroidx/compose/foundation/style/q;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/style/q;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->s:Landroidx/compose/foundation/style/q;

    .line 3
    return-void
.end method

.method public final ld(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->C:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final md(Lkotlinx/coroutines/m2;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/m2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->Q:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public final nd(Landroidx/compose/foundation/style/c0;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/style/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->A:Landroidx/compose/foundation/style/c0;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->A:Landroidx/compose/foundation/style/c0;

    .line 11
    const/4 p1, 0x1

    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p0, v1, p1, v0}, Landroidx/compose/foundation/style/z;->ed(Landroidx/compose/foundation/style/z;ZILjava/lang/Object;)V

    .line 17
    invoke-virtual {p0}, Landroidx/compose/foundation/style/z;->Mc()Landroidx/compose/foundation/style/q;

    .line 20
    move-result-object p1

    .line 21
    const/4 v0, 0x2

    .line 22
    invoke-static {p1, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->f7()V

    .line 29
    :cond_0
    return-void
.end method

.method public final od(Landroidx/compose/foundation/style/k;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/style/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/style/z;->t:Landroidx/compose/foundation/style/k;

    .line 3
    const/4 p1, 0x1

    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p0, v1, p1, v0}, Landroidx/compose/foundation/style/z;->ed(Landroidx/compose/foundation/style/z;ZILjava/lang/Object;)V

    .line 9
    return-void
.end method

.method public final rd()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->Q:Lkotlinx/coroutines/m2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/style/z;->A:Landroidx/compose/foundation/style/c0;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/style/c0;->b()Landroidx/compose/foundation/interaction/h;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Landroidx/compose/foundation/style/z;->B:Landroidx/compose/foundation/interaction/h;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 23
    move-result-object v2

    .line 24
    new-instance v5, Landroidx/compose/foundation/style/z$a;

    .line 26
    invoke-direct {v5, p0, v0, v1}, Landroidx/compose/foundation/style/z$a;-><init>(Landroidx/compose/foundation/style/z;Landroidx/compose/foundation/interaction/h;Lkotlin/coroutines/Continuation;)V

    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v6, 0x3

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Landroidx/compose/foundation/style/z;->Q:Lkotlinx/coroutines/m2;

    .line 39
    :cond_1
    return-void
.end method

.method public v6()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "StyleOuterNode"

    .line 3
    return-object v0
.end method
