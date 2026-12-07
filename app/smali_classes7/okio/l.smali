.class public final Lokio/l;
.super Ljava/lang/Object;
.source "Buffer.kt"

# interfaces
.implements Lokio/n;
.implements Lokio/m;
.implements Ljava/lang/Cloneable;
.implements Ljava/nio/channels/ByteChannel;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokio/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BufferedSource.kt\nokio/internal/-BufferedSource\n*L\n1#1,643:1\n89#2:644\n86#2:677\n86#2:679\n74#2:739\n74#2:765\n83#2:804\n77#2:815\n89#2:1008\n74#2:1023\n86#2:1127\n89#2:1620\n244#3,32:645\n279#3,10:680\n292#3,18:690\n414#3,2:708\n112#3:710\n416#3:711\n114#3,18:712\n313#3,9:730\n322#3,15:740\n340#3,10:755\n350#3,3:766\n348#3,25:769\n376#3,10:794\n386#3:805\n384#3,9:806\n393#3,7:816\n391#3,20:823\n682#3,60:843\n745#3,56:903\n803#3:959\n806#3:960\n807#3,6:962\n817#3,7:968\n827#3,6:978\n835#3,5:984\n867#3,6:989\n877#3:995\n878#3,11:997\n889#3,5:1009\n898#3,9:1014\n908#3,61:1024\n633#3:1085\n636#3:1086\n637#3,5:1088\n644#3:1093\n647#3,7:1094\n656#3,20:1101\n420#3:1121\n423#3,5:1122\n428#3,10:1128\n439#3,7:1138\n444#3,2:1145\n973#3:1147\n974#3,87:1149\n1064#3,48:1236\n603#3:1284\n610#3,21:1285\n1115#3,7:1306\n1125#3,7:1313\n1135#3,4:1320\n1142#3,8:1324\n1153#3,10:1332\n1166#3,14:1342\n449#3,91:1356\n543#3,40:1447\n586#3:1487\n588#3,13:1489\n1183#3:1502\n1234#3:1503\n1235#3,39:1505\n1276#3,2:1544\n1278#3,4:1547\n1285#3,3:1551\n1289#3,4:1555\n112#3:1559\n1293#3,22:1560\n114#3,18:1582\n1319#3,2:1600\n1321#3,3:1603\n112#3:1606\n1324#3,13:1607\n1337#3,13:1621\n114#3,18:1634\n1354#3,2:1652\n1357#3:1655\n112#3:1656\n1358#3,50:1657\n114#3,18:1707\n1417#3,14:1725\n1434#3,32:1739\n1469#3,12:1771\n1484#3,18:1783\n1506#3:1801\n1507#3:1803\n1512#3,34:1804\n1#4:678\n1#4:961\n1#4:996\n1#4:1087\n1#4:1148\n1#4:1488\n1#4:1504\n1#4:1546\n1#4:1554\n1#4:1602\n1#4:1654\n1#4:1802\n26#5,3:975\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:644\n197#1:677\n235#1:679\n261#1:739\n264#1:765\n267#1:804\n267#1:815\n337#1:1008\n340#1:1023\n376#1:1127\n485#1:1620\n181#1:645,32\n252#1:680,10\n255#1:690,18\n258#1:708,2\n258#1:710\n258#1:711\n258#1:712,18\n261#1:730,9\n261#1:740,15\n264#1:755,10\n264#1:766,3\n264#1:769,25\n267#1:794,10\n267#1:805\n267#1:806,9\n267#1:816,7\n267#1:823,20\n279#1:843,60\n282#1:903,56\n284#1:959\n287#1:960\n287#1:962,6\n289#1:968,7\n294#1:978,6\n297#1:984,5\n331#1:989,6\n337#1:995\n337#1:997,11\n337#1:1009,5\n340#1:1014,9\n340#1:1024,61\n342#1:1085\n345#1:1086\n345#1:1088,5\n347#1:1093\n350#1:1094,7\n353#1:1101,20\n373#1:1121\n376#1:1122,5\n376#1:1128,10\n378#1:1138,7\n381#1:1145,2\n386#1:1147\n386#1:1149,87\n389#1:1236,48\n412#1:1284\n418#1:1285,21\n439#1:1306,7\n443#1:1313,7\n445#1:1320,4\n447#1:1324,8\n451#1:1332,10\n455#1:1342,14\n459#1:1356,91\n462#1:1447,40\n465#1:1487\n465#1:1489,13\n467#1:1502\n467#1:1503\n467#1:1505,39\n469#1:1544,2\n469#1:1547,4\n479#1:1551,3\n479#1:1555,4\n479#1:1559\n479#1:1560,22\n479#1:1582,18\n485#1:1600,2\n485#1:1603,3\n485#1:1606\n485#1:1607,13\n485#1:1621,13\n485#1:1634,18\n490#1:1652,2\n490#1:1655\n490#1:1656\n490#1:1657,50\n490#1:1707,18\n500#1:1725,14\n570#1:1739,32\n572#1:1771,12\n580#1:1783,18\n588#1:1801\n588#1:1803\n590#1:1804,34\n287#1:961\n337#1:996\n345#1:1087\n386#1:1148\n465#1:1488\n467#1:1504\n469#1:1546\n479#1:1554\n485#1:1602\n490#1:1654\n588#1:1802\n291#1:975,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0010\u0005\n\u0002\u0008\u0005\n\u0002\u0010\n\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0012\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u00de\u0001B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J+\u0010+\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u001a2\u0008\u0008\u0002\u0010*\u001a\u00020\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008+\u0010,J\'\u0010-\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u00002\u0008\u0008\u0002\u0010*\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008-\u0010.J\u001f\u0010/\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u00002\u0008\u0008\u0002\u0010*\u001a\u00020\t\u00a2\u0006\u0004\u0008/\u00100J!\u00101\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u00081\u00102J\u0015\u00103\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u00083\u00104J\u001d\u00105\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u00085\u00106J\r\u00107\u001a\u00020\t\u00a2\u0006\u0004\u00087\u00108J\u000f\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u0018\u0010=\u001a\u0002092\u0006\u0010<\u001a\u00020\tH\u0087\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008C\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008E\u00108J\u000f\u0010F\u001a\u00020?H\u0016\u00a2\u0006\u0004\u0008F\u0010AJ\u000f\u0010G\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008G\u0010DJ\u000f\u0010H\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008H\u00108J\u000f\u0010I\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008I\u00108J\u000f\u0010J\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008J\u00108J\u000f\u0010K\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008K\u0010LJ\u0017\u0010M\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010Q\u001a\u00020B2\u0006\u0010P\u001a\u00020OH\u0016\u00a2\u0006\u0004\u0008Q\u0010RJ)\u0010U\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010\u000e*\u00020S2\u000c\u0010P\u001a\u0008\u0012\u0004\u0012\u00028\u00000TH\u0016\u00a2\u0006\u0004\u0008U\u0010VJ\u001f\u0010X\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010[\u001a\u00020\t2\u0006\u0010W\u001a\u00020ZH\u0016\u00a2\u0006\u0004\u0008[\u0010\\J\u000f\u0010]\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008]\u0010^J\u0017\u0010_\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008_\u0010`J\u0017\u0010c\u001a\u00020\u00102\u0006\u0010b\u001a\u00020aH\u0016\u00a2\u0006\u0004\u0008c\u0010dJ\u001f\u0010e\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010b\u001a\u00020aH\u0016\u00a2\u0006\u0004\u0008e\u0010fJ\u0011\u0010g\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008g\u0010^J\u000f\u0010h\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008h\u0010^J\u0017\u0010j\u001a\u00020\u00102\u0006\u0010i\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008j\u0010`J\u000f\u0010k\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008k\u0010DJ\u000f\u0010m\u001a\u00020lH\u0016\u00a2\u0006\u0004\u0008m\u0010nJ\u0017\u0010o\u001a\u00020l2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008o\u0010pJ\u0017\u0010q\u001a\u00020B2\u0006\u0010W\u001a\u00020lH\u0016\u00a2\u0006\u0004\u0008q\u0010rJ\u0017\u0010s\u001a\u00020\r2\u0006\u0010W\u001a\u00020lH\u0016\u00a2\u0006\u0004\u0008s\u0010tJ\'\u0010q\u001a\u00020B2\u0006\u0010W\u001a\u00020l2\u0006\u0010*\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008q\u0010uJ\u0017\u0010q\u001a\u00020B2\u0006\u0010W\u001a\u00020vH\u0016\u00a2\u0006\u0004\u0008q\u0010wJ\r\u0010x\u001a\u00020\r\u00a2\u0006\u0004\u0008x\u0010\u0006J\u0017\u0010y\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008y\u0010\"J\u0017\u0010{\u001a\u00020\u00002\u0006\u0010z\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008{\u0010|J\'\u0010}\u001a\u00020\u00002\u0006\u0010z\u001a\u00020\u00122\u0006\u0010*\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008}\u0010~J\u001a\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u0010H\u0016\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J,\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u00102\u0007\u0010\u0082\u0001\u001a\u00020B2\u0007\u0010\u0083\u0001\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u0087\u0001\u0010\u0088\u0001J\"\u0010\u0089\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u00102\u0006\u0010b\u001a\u00020aH\u0016\u00a2\u0006\u0006\u0008\u0089\u0001\u0010\u008a\u0001J4\u0010\u008b\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u00102\u0007\u0010\u0082\u0001\u001a\u00020B2\u0007\u0010\u0083\u0001\u001a\u00020B2\u0006\u0010b\u001a\u00020aH\u0016\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00002\u0007\u0010\u008d\u0001\u001a\u00020lH\u0016\u00a2\u0006\u0006\u0008\u008e\u0001\u0010\u008f\u0001J+\u0010\u0090\u0001\u001a\u00020\u00002\u0007\u0010\u008d\u0001\u001a\u00020l2\u0006\u0010*\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0092\u0001\u001a\u00020B2\u0007\u0010\u008d\u0001\u001a\u00020vH\u0016\u00a2\u0006\u0005\u0008\u0092\u0001\u0010wJ\u001c\u0010\u0094\u0001\u001a\u00020\t2\u0008\u0010\u008d\u0001\u001a\u00030\u0093\u0001H\u0016\u00a2\u0006\u0006\u0008\u0094\u0001\u0010\u0095\u0001J$\u0010\u0096\u0001\u001a\u00020\u00002\u0008\u0010\u008d\u0001\u001a\u00030\u0093\u00012\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u0096\u0001\u0010\u0097\u0001J\u001b\u0010\u0099\u0001\u001a\u00020\u00002\u0007\u0010\u0098\u0001\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u0099\u0001\u0010\u0088\u0001J\u001b\u0010\u009b\u0001\u001a\u00020\u00002\u0007\u0010\u009a\u0001\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u0088\u0001J\u001b\u0010\u009c\u0001\u001a\u00020\u00002\u0007\u0010\u009a\u0001\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u009c\u0001\u0010\u0088\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u009d\u0001\u0010\u0088\u0001J\u001a\u0010\u009e\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u009e\u0001\u0010\u0088\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u009f\u0001\u0010\u00a0\u0001J\u001a\u0010\u00a1\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00a1\u0001\u0010\u00a0\u0001J\u001a\u0010\u00a2\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00a2\u0001\u0010\u00a0\u0001J\u001a\u0010\u00a3\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00a3\u0001\u0010\u00a0\u0001J\u001c\u0010\u00a6\u0001\u001a\u00030\u00a5\u00012\u0007\u0010\u00a4\u0001\u001a\u00020BH\u0000\u00a2\u0006\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001J\"\u0010\u00a8\u0001\u001a\u00020\r2\u0007\u0010\u008d\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0005\u0008\u00a8\u0001\u0010YJ\"\u0010\u00a9\u0001\u001a\u00020\t2\u0006\u0010W\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001J\u001b\u0010\u00ab\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u000209H\u0016\u00a2\u0006\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001J$\u0010\u00ae\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u0002092\u0007\u0010\u00ad\u0001\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00ae\u0001\u0010\u00af\u0001J-\u0010\u00b1\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u0002092\u0007\u0010\u00ad\u0001\u001a\u00020\t2\u0007\u0010\u00b0\u0001\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00b1\u0001\u0010\u00b2\u0001J\u001b\u0010\u00b4\u0001\u001a\u00020\t2\u0007\u0010\u00b3\u0001\u001a\u00020\u0012H\u0016\u00a2\u0006\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001J$\u0010\u00b6\u0001\u001a\u00020\t2\u0007\u0010\u00b3\u0001\u001a\u00020\u00122\u0007\u0010\u00ad\u0001\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001J\u001b\u0010\u00b9\u0001\u001a\u00020\t2\u0007\u0010\u00b8\u0001\u001a\u00020\u0012H\u0016\u00a2\u0006\u0006\u0008\u00b9\u0001\u0010\u00b5\u0001J$\u0010\u00ba\u0001\u001a\u00020\t2\u0007\u0010\u00b8\u0001\u001a\u00020\u00122\u0007\u0010\u00ad\u0001\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u00ba\u0001\u0010\u00b7\u0001J#\u0010\u00bb\u0001\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\t2\u0007\u0010\u00b3\u0001\u001a\u00020\u0012H\u0016\u00a2\u0006\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001J4\u0010\u00be\u0001\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\t2\u0007\u0010\u00b3\u0001\u001a\u00020\u00122\u0007\u0010\u00bd\u0001\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016\u00a2\u0006\u0006\u0008\u00be\u0001\u0010\u00bf\u0001J\u0011\u0010\u00c0\u0001\u001a\u00020\rH\u0016\u00a2\u0006\u0005\u0008\u00c0\u0001\u0010\u0006J\u0011\u0010\u00c1\u0001\u001a\u00020\u000bH\u0016\u00a2\u0006\u0005\u0008\u00c1\u0001\u0010 J\u0011\u0010\u00c2\u0001\u001a\u00020\rH\u0016\u00a2\u0006\u0005\u0008\u00c2\u0001\u0010\u0006J\u0013\u0010\u00c4\u0001\u001a\u00030\u00c3\u0001H\u0016\u00a2\u0006\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001J\u000f\u0010\u00c6\u0001\u001a\u00020\u0012\u00a2\u0006\u0005\u0008\u00c6\u0001\u0010LJ\u000f\u0010\u00c7\u0001\u001a\u00020\u0012\u00a2\u0006\u0005\u0008\u00c7\u0001\u0010LJ\u000f\u0010\u00c8\u0001\u001a\u00020\u0012\u00a2\u0006\u0005\u0008\u00c8\u0001\u0010LJ\u000f\u0010\u00c9\u0001\u001a\u00020\u0012\u00a2\u0006\u0005\u0008\u00c9\u0001\u0010LJ\u0018\u0010\u00ca\u0001\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012\u00a2\u0006\u0006\u0008\u00ca\u0001\u0010\u00cb\u0001J\u0018\u0010\u00cc\u0001\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012\u00a2\u0006\u0006\u0008\u00cc\u0001\u0010\u00cb\u0001J\u0018\u0010\u00cd\u0001\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012\u00a2\u0006\u0006\u0008\u00cd\u0001\u0010\u00cb\u0001J\u001e\u0010\u00cf\u0001\u001a\u00020\u000b2\t\u0010\u00ce\u0001\u001a\u0004\u0018\u00010SH\u0096\u0002\u00a2\u0006\u0006\u0008\u00cf\u0001\u0010\u00d0\u0001J\u0011\u0010\u00d1\u0001\u001a\u00020BH\u0016\u00a2\u0006\u0005\u0008\u00d1\u0001\u0010DJ\u0011\u0010\u00d2\u0001\u001a\u00020\u0010H\u0016\u00a2\u0006\u0005\u0008\u00d2\u0001\u0010^J\u000f\u0010\u00d3\u0001\u001a\u00020\u0000\u00a2\u0006\u0005\u0008\u00d3\u0001\u0010\u0019J\u0011\u0010\u00d4\u0001\u001a\u00020\u0000H\u0016\u00a2\u0006\u0005\u0008\u00d4\u0001\u0010\u0019J\u000f\u0010\u00d5\u0001\u001a\u00020\u0012\u00a2\u0006\u0005\u0008\u00d5\u0001\u0010LJ\u0018\u0010\u00d6\u0001\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020B\u00a2\u0006\u0006\u0008\u00d6\u0001\u0010\u00d7\u0001J\u001f\u0010\u00da\u0001\u001a\u00030\u00d8\u00012\n\u0008\u0002\u0010\u00d9\u0001\u001a\u00030\u00d8\u0001H\u0007\u00a2\u0006\u0006\u0008\u00da\u0001\u0010\u00db\u0001J\u001f\u0010\u00dc\u0001\u001a\u00030\u00d8\u00012\n\u0008\u0002\u0010\u00d9\u0001\u001a\u00030\u00d8\u0001H\u0007\u00a2\u0006\u0006\u0008\u00dc\u0001\u0010\u00db\u0001J\u001a\u0010\u00de\u0001\u001a\u0002092\u0007\u0010\u00dd\u0001\u001a\u00020\tH\u0007\u00a2\u0006\u0005\u0008\u00de\u0001\u0010>J\u0011\u0010\u0098\u0001\u001a\u00020\tH\u0007\u00a2\u0006\u0005\u0008\u0098\u0001\u00108R\u001c\u0010\u00e0\u0001\u001a\u0005\u0018\u00010\u00a5\u00018\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00de\u0001\u0010\u00df\u0001R0\u0010\u00e3\u0001\u001a\u00020\t2\u0007\u0010\u00e1\u0001\u001a\u00020\t8G@@X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0098\u0001\u0010\u00e2\u0001\u001a\u0005\u0008\u00e3\u0001\u00108\"\u0005\u0008\u00e4\u0001\u0010\"R\u0015\u0010\u0018\u001a\u00020\u00008VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00e5\u0001\u0010\u0019\u00a8\u0006\u00e6\u0001"
    }
    d2 = {
        "Lokio/l;",
        "Lokio/n;",
        "Lokio/m;",
        "",
        "Ljava/nio/channels/ByteChannel;",
        "<init>",
        "()V",
        "Ljava/io/InputStream;",
        "input",
        "",
        "byteCount",
        "",
        "forever",
        "",
        "T",
        "(Ljava/io/InputStream;JZ)V",
        "",
        "algorithm",
        "Lokio/o;",
        "u",
        "(Ljava/lang/String;)Lokio/o;",
        "key",
        "A",
        "(Ljava/lang/String;Lokio/o;)Lokio/o;",
        "buffer",
        "()Lokio/l;",
        "Ljava/io/OutputStream;",
        "M4",
        "()Ljava/io/OutputStream;",
        "x",
        "v",
        "c4",
        "()Z",
        "M3",
        "(J)V",
        "request",
        "(J)Z",
        "peek",
        "()Lokio/n;",
        "r0",
        "()Ljava/io/InputStream;",
        "out",
        "offset",
        "i",
        "(Ljava/io/OutputStream;JJ)Lokio/l;",
        "o",
        "(Lokio/l;JJ)Lokio/l;",
        "k",
        "(Lokio/l;J)Lokio/l;",
        "V0",
        "(Ljava/io/OutputStream;J)Lokio/l;",
        "Q",
        "(Ljava/io/InputStream;)Lokio/l;",
        "R",
        "(Ljava/io/InputStream;J)Lokio/l;",
        "e",
        "()J",
        "",
        "readByte",
        "()B",
        "pos",
        "y",
        "(J)B",
        "",
        "readShort",
        "()S",
        "",
        "readInt",
        "()I",
        "readLong",
        "l1",
        "z4",
        "o1",
        "h4",
        "D2",
        "j2",
        "()Lokio/o;",
        "C1",
        "(J)Lokio/o;",
        "Lokio/q0;",
        "options",
        "N4",
        "(Lokio/q0;)I",
        "",
        "Lokio/g1;",
        "h3",
        "(Lokio/g1;)Ljava/lang/Object;",
        "sink",
        "T2",
        "(Lokio/l;J)V",
        "Lokio/a1;",
        "x2",
        "(Lokio/a1;)J",
        "r2",
        "()Ljava/lang/String;",
        "v1",
        "(J)Ljava/lang/String;",
        "Ljava/nio/charset/Charset;",
        "charset",
        "c2",
        "(Ljava/nio/charset/Charset;)Ljava/lang/String;",
        "t2",
        "(JLjava/nio/charset/Charset;)Ljava/lang/String;",
        "Q0",
        "v3",
        "limit",
        "a3",
        "f2",
        "",
        "L1",
        "()[B",
        "y3",
        "(J)[B",
        "read",
        "([B)I",
        "readFully",
        "([B)V",
        "([BII)I",
        "Ljava/nio/ByteBuffer;",
        "(Ljava/nio/ByteBuffer;)I",
        "c",
        "skip",
        "byteString",
        "k0",
        "(Lokio/o;)Lokio/l;",
        "l0",
        "(Lokio/o;II)Lokio/l;",
        "string",
        "h1",
        "(Ljava/lang/String;)Lokio/l;",
        "beginIndex",
        "endIndex",
        "m1",
        "(Ljava/lang/String;II)Lokio/l;",
        "codePoint",
        "r1",
        "(I)Lokio/l;",
        "S0",
        "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/l;",
        "R0",
        "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/l;",
        "source",
        "n0",
        "([B)Lokio/l;",
        "o0",
        "([BII)Lokio/l;",
        "write",
        "Lokio/c1;",
        "o3",
        "(Lokio/c1;)J",
        "m0",
        "(Lokio/c1;J)Lokio/l;",
        "b",
        "p0",
        "s",
        "M0",
        "N0",
        "v0",
        "w0",
        "H0",
        "(J)Lokio/l;",
        "K0",
        "q0",
        "t0",
        "minimumCapacity",
        "Lokio/x0;",
        "g0",
        "(I)Lokio/x0;",
        "m3",
        "D4",
        "(Lokio/l;J)J",
        "t1",
        "(B)J",
        "fromIndex",
        "O0",
        "(BJ)J",
        "toIndex",
        "U2",
        "(BJJ)J",
        "bytes",
        "J0",
        "(Lokio/o;)J",
        "y0",
        "(Lokio/o;J)J",
        "targetBytes",
        "P0",
        "q1",
        "Y0",
        "(JLokio/o;)Z",
        "bytesOffset",
        "w3",
        "(JLokio/o;II)Z",
        "flush",
        "isOpen",
        "close",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "K",
        "b0",
        "c0",
        "d0",
        "C",
        "(Lokio/o;)Lokio/o;",
        "D",
        "H",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "toString",
        "f",
        "d",
        "e0",
        "f0",
        "(I)Lokio/o;",
        "Lokio/l$a;",
        "unsafeCursor",
        "W",
        "(Lokio/l$a;)Lokio/l$a;",
        "N",
        "index",
        "a",
        "Lokio/x0;",
        "head",
        "<set-?>",
        "J",
        "size",
        "a0",
        "getBuffer",
        "okio"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BufferedSource.kt\nokio/internal/-BufferedSource\n*L\n1#1,643:1\n89#2:644\n86#2:677\n86#2:679\n74#2:739\n74#2:765\n83#2:804\n77#2:815\n89#2:1008\n74#2:1023\n86#2:1127\n89#2:1620\n244#3,32:645\n279#3,10:680\n292#3,18:690\n414#3,2:708\n112#3:710\n416#3:711\n114#3,18:712\n313#3,9:730\n322#3,15:740\n340#3,10:755\n350#3,3:766\n348#3,25:769\n376#3,10:794\n386#3:805\n384#3,9:806\n393#3,7:816\n391#3,20:823\n682#3,60:843\n745#3,56:903\n803#3:959\n806#3:960\n807#3,6:962\n817#3,7:968\n827#3,6:978\n835#3,5:984\n867#3,6:989\n877#3:995\n878#3,11:997\n889#3,5:1009\n898#3,9:1014\n908#3,61:1024\n633#3:1085\n636#3:1086\n637#3,5:1088\n644#3:1093\n647#3,7:1094\n656#3,20:1101\n420#3:1121\n423#3,5:1122\n428#3,10:1128\n439#3,7:1138\n444#3,2:1145\n973#3:1147\n974#3,87:1149\n1064#3,48:1236\n603#3:1284\n610#3,21:1285\n1115#3,7:1306\n1125#3,7:1313\n1135#3,4:1320\n1142#3,8:1324\n1153#3,10:1332\n1166#3,14:1342\n449#3,91:1356\n543#3,40:1447\n586#3:1487\n588#3,13:1489\n1183#3:1502\n1234#3:1503\n1235#3,39:1505\n1276#3,2:1544\n1278#3,4:1547\n1285#3,3:1551\n1289#3,4:1555\n112#3:1559\n1293#3,22:1560\n114#3,18:1582\n1319#3,2:1600\n1321#3,3:1603\n112#3:1606\n1324#3,13:1607\n1337#3,13:1621\n114#3,18:1634\n1354#3,2:1652\n1357#3:1655\n112#3:1656\n1358#3,50:1657\n114#3,18:1707\n1417#3,14:1725\n1434#3,32:1739\n1469#3,12:1771\n1484#3,18:1783\n1506#3:1801\n1507#3:1803\n1512#3,34:1804\n1#4:678\n1#4:961\n1#4:996\n1#4:1087\n1#4:1148\n1#4:1488\n1#4:1504\n1#4:1546\n1#4:1554\n1#4:1602\n1#4:1654\n1#4:1802\n26#5,3:975\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:644\n197#1:677\n235#1:679\n261#1:739\n264#1:765\n267#1:804\n267#1:815\n337#1:1008\n340#1:1023\n376#1:1127\n485#1:1620\n181#1:645,32\n252#1:680,10\n255#1:690,18\n258#1:708,2\n258#1:710\n258#1:711\n258#1:712,18\n261#1:730,9\n261#1:740,15\n264#1:755,10\n264#1:766,3\n264#1:769,25\n267#1:794,10\n267#1:805\n267#1:806,9\n267#1:816,7\n267#1:823,20\n279#1:843,60\n282#1:903,56\n284#1:959\n287#1:960\n287#1:962,6\n289#1:968,7\n294#1:978,6\n297#1:984,5\n331#1:989,6\n337#1:995\n337#1:997,11\n337#1:1009,5\n340#1:1014,9\n340#1:1024,61\n342#1:1085\n345#1:1086\n345#1:1088,5\n347#1:1093\n350#1:1094,7\n353#1:1101,20\n373#1:1121\n376#1:1122,5\n376#1:1128,10\n378#1:1138,7\n381#1:1145,2\n386#1:1147\n386#1:1149,87\n389#1:1236,48\n412#1:1284\n418#1:1285,21\n439#1:1306,7\n443#1:1313,7\n445#1:1320,4\n447#1:1324,8\n451#1:1332,10\n455#1:1342,14\n459#1:1356,91\n462#1:1447,40\n465#1:1487\n465#1:1489,13\n467#1:1502\n467#1:1503\n467#1:1505,39\n469#1:1544,2\n469#1:1547,4\n479#1:1551,3\n479#1:1555,4\n479#1:1559\n479#1:1560,22\n479#1:1582,18\n485#1:1600,2\n485#1:1603,3\n485#1:1606\n485#1:1607,13\n485#1:1621,13\n485#1:1634,18\n490#1:1652,2\n490#1:1655\n490#1:1656\n490#1:1657,50\n490#1:1707,18\n500#1:1725,14\n570#1:1739,32\n572#1:1771,12\n580#1:1783,18\n588#1:1801\n588#1:1803\n590#1:1804,34\n287#1:961\n337#1:996\n345#1:1087\n386#1:1148\n465#1:1488\n467#1:1504\n469#1:1546\n479#1:1554\n485#1:1602\n490#1:1654\n588#1:1802\n291#1:975,3\n*E\n"
    }
.end annotation


# instance fields
.field public a:Lokio/x0;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private final A(Ljava/lang/String;Lokio/o;)Lokio/o;
    .locals 4

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljavax/crypto/spec/SecretKeySpec;

    .line 7
    invoke-virtual {p2}, Lokio/o;->F()[B

    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v1, p2, p1}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 14
    invoke-virtual {v0, v1}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 17
    iget-object p1, p0, Lokio/l;->a:Lokio/x0;

    .line 19
    if-eqz p1, :cond_0

    .line 21
    iget-object p2, p1, Lokio/x0;->a:[B

    .line 23
    iget v1, p1, Lokio/x0;->b:I

    .line 25
    iget v2, p1, Lokio/x0;->c:I

    .line 27
    sub-int/2addr v2, v1

    .line 28
    invoke-virtual {v0, p2, v1, v2}, Ljavax/crypto/Mac;->update([BII)V

    .line 31
    iget-object p2, p1, Lokio/x0;->f:Lokio/x0;

    .line 33
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 36
    :goto_0
    if-eq p2, p1, :cond_0

    .line 38
    iget-object v1, p2, Lokio/x0;->a:[B

    .line 40
    iget v2, p2, Lokio/x0;->b:I

    .line 42
    iget v3, p2, Lokio/x0;->c:I

    .line 44
    sub-int/2addr v3, v2

    .line 45
    invoke-virtual {v0, v1, v2, v3}, Ljavax/crypto/Mac;->update([BII)V

    .line 48
    iget-object p2, p2, Lokio/x0;->f:Lokio/x0;

    .line 50
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    new-instance p1, Lokio/o;

    .line 58
    invoke-virtual {v0}, Ljavax/crypto/Mac;->doFinal()[B

    .line 61
    move-result-object p2

    .line 62
    const-string v0, "doFinal(...)"

    .line 64
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    invoke-direct {p1, p2}, Lokio/o;-><init>([B)V
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    return-object p1

    .line 71
    :goto_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 73
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 76
    throw p2
.end method

.method public static synthetic P(Lokio/l;Lokio/l$a;ILjava/lang/Object;)Lokio/l$a;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    invoke-static {}, Lokio/i;->g()Lokio/l$a;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lokio/l;->N(Lokio/l$a;)Lokio/l$a;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private final T(Ljava/io/InputStream;JZ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p2, v0

    .line 5
    if-gtz v0, :cond_0

    .line 7
    if-eqz p4, :cond_2

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, Lokio/l;->g0(I)Lokio/x0;

    .line 13
    move-result-object v0

    .line 14
    iget v1, v0, Lokio/x0;->c:I

    .line 16
    rsub-int v1, v1, 0x2000

    .line 18
    int-to-long v1, v1

    .line 19
    invoke-static {p2, p3, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 22
    move-result-wide v1

    .line 23
    long-to-int v1, v1

    .line 24
    iget-object v2, v0, Lokio/x0;->a:[B

    .line 26
    iget v3, v0, Lokio/x0;->c:I

    .line 28
    invoke-virtual {p1, v2, v3, v1}, Ljava/io/InputStream;->read([BII)I

    .line 31
    move-result v1

    .line 32
    const/4 v2, -0x1

    .line 33
    if-ne v1, v2, :cond_4

    .line 35
    iget p1, v0, Lokio/x0;->b:I

    .line 37
    iget p2, v0, Lokio/x0;->c:I

    .line 39
    if-ne p1, p2, :cond_1

    .line 41
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lokio/l;->a:Lokio/x0;

    .line 47
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 50
    :cond_1
    if-eqz p4, :cond_3

    .line 52
    :cond_2
    return-void

    .line 53
    :cond_3
    new-instance p1, Ljava/io/EOFException;

    .line 55
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 58
    throw p1

    .line 59
    :cond_4
    iget v2, v0, Lokio/x0;->c:I

    .line 61
    add-int/2addr v2, v1

    .line 62
    iput v2, v0, Lokio/x0;->c:I

    .line 64
    iget-wide v2, p0, Lokio/l;->b:J

    .line 66
    int-to-long v0, v1

    .line 67
    add-long/2addr v2, v0

    .line 68
    iput-wide v2, p0, Lokio/l;->b:J

    .line 70
    sub-long/2addr p2, v0

    .line 71
    goto :goto_0
.end method

.method public static synthetic Z(Lokio/l;Lokio/l$a;ILjava/lang/Object;)Lokio/l$a;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    invoke-static {}, Lokio/i;->g()Lokio/l$a;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lokio/l;->W(Lokio/l$a;)Lokio/l$a;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic b1(Lokio/l;Ljava/io/OutputStream;JILjava/lang/Object;)Lokio/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-wide p2, p0, Lokio/l;->b:J

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->V0(Ljava/io/OutputStream;J)Lokio/l;

    .line 10
    return-object p0
.end method

.method public static synthetic p(Lokio/l;Ljava/io/OutputStream;JJILjava/lang/Object;)Lokio/l;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    const-wide/16 p2, 0x0

    .line 7
    :cond_0
    move-wide v2, p2

    .line 8
    and-int/lit8 p2, p6, 0x4

    .line 10
    if-eqz p2, :cond_1

    .line 12
    iget-wide p2, p0, Lokio/l;->b:J

    .line 14
    sub-long p4, p2, v2

    .line 16
    :cond_1
    move-object v0, p0

    .line 17
    move-object v1, p1

    .line 18
    move-wide v4, p4

    .line 19
    invoke-virtual/range {v0 .. v5}, Lokio/l;->i(Ljava/io/OutputStream;JJ)Lokio/l;

    .line 22
    return-object v0
.end method

.method public static synthetic r(Lokio/l;Lokio/l;JILjava/lang/Object;)Lokio/l;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const-wide/16 p2, 0x0

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->k(Lokio/l;J)Lokio/l;

    .line 10
    return-object p0
.end method

.method public static synthetic t(Lokio/l;Lokio/l;JJILjava/lang/Object;)Lokio/l;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p6, p6, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const-wide/16 p2, 0x0

    .line 7
    :cond_0
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-wide v2, p2

    .line 10
    move-wide v4, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Lokio/l;->o(Lokio/l;JJ)Lokio/l;

    .line 14
    return-object v0
.end method

.method private final u(Ljava/lang/String;)Lokio/o;
    .locals 5

    .prologue
    .line 1
    invoke-static {p1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v1, v0, Lokio/x0;->a:[B

    .line 11
    iget v2, v0, Lokio/x0;->b:I

    .line 13
    iget v3, v0, Lokio/x0;->c:I

    .line 15
    sub-int/2addr v3, v2

    .line 16
    invoke-virtual {p1, v1, v2, v3}, Ljava/security/MessageDigest;->update([BII)V

    .line 19
    iget-object v1, v0, Lokio/x0;->f:Lokio/x0;

    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    :goto_0
    if-eq v1, v0, :cond_0

    .line 26
    iget-object v2, v1, Lokio/x0;->a:[B

    .line 28
    iget v3, v1, Lokio/x0;->b:I

    .line 30
    iget v4, v1, Lokio/x0;->c:I

    .line 32
    sub-int/2addr v4, v3

    .line 33
    invoke-virtual {p1, v2, v3, v4}, Ljava/security/MessageDigest;->update([BII)V

    .line 36
    iget-object v1, v1, Lokio/x0;->f:Lokio/x0;

    .line 38
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v0, Lokio/o;

    .line 44
    invoke-virtual {p1}, Ljava/security/MessageDigest;->digest()[B

    .line 47
    move-result-object p1

    .line 48
    const-string v1, "digest(...)"

    .line 50
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    invoke-direct {v0, p1}, Lokio/o;-><init>([B)V

    .line 56
    return-object v0
.end method


# virtual methods
.method public final C(Lokio/o;)Lokio/o;
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "HmacSHA1"

    .line 8
    invoke-direct {p0, v0, p1}, Lokio/l;->A(Ljava/lang/String;Lokio/o;)Lokio/o;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public C1(J)Lokio/o;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_2

    .line 7
    const-wide/32 v0, 0x7fffffff

    .line 10
    cmp-long v0, p1, v0

    .line 12
    if-gtz v0, :cond_2

    .line 14
    iget-wide v0, p0, Lokio/l;->b:J

    .line 16
    cmp-long v0, v0, p1

    .line 18
    if-ltz v0, :cond_1

    .line 20
    const-wide/16 v0, 0x1000

    .line 22
    cmp-long v0, p1, v0

    .line 24
    if-ltz v0, :cond_0

    .line 26
    long-to-int v0, p1

    .line 27
    invoke-virtual {p0, v0}, Lokio/l;->f0(I)Lokio/o;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, p1, p2}, Lokio/l;->skip(J)V

    .line 34
    return-object v0

    .line 35
    :cond_0
    new-instance v0, Lokio/o;

    .line 37
    invoke-virtual {p0, p1, p2}, Lokio/l;->y3(J)[B

    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v0, p1}, Lokio/o;-><init>([B)V

    .line 44
    return-object v0

    .line 45
    :cond_1
    new-instance p1, Ljava/io/EOFException;

    .line 47
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 50
    throw p1

    .line 51
    :cond_2
    const-string v0, "byteCount: "

    .line 53
    invoke-static {v0, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    throw p2
.end method

.method public final D(Lokio/o;)Lokio/o;
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "HmacSHA256"

    .line 8
    invoke-direct {p0, v0, p1}, Lokio/l;->A(Ljava/lang/String;Lokio/o;)Lokio/o;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public D2()J
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-eqz v0, :cond_9

    .line 9
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    move-wide v4, v2

    .line 12
    :cond_0
    iget-object v6, p0, Lokio/l;->a:Lokio/x0;

    .line 14
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    iget-object v7, v6, Lokio/x0;->a:[B

    .line 19
    iget v8, v6, Lokio/x0;->b:I

    .line 21
    iget v9, v6, Lokio/x0;->c:I

    .line 23
    :goto_0
    if-ge v8, v9, :cond_6

    .line 25
    aget-byte v10, v7, v8

    .line 27
    const/16 v11, 0x30

    .line 29
    if-lt v10, v11, :cond_1

    .line 31
    const/16 v11, 0x39

    .line 33
    if-gt v10, v11, :cond_1

    .line 35
    add-int/lit8 v11, v10, -0x30

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v11, 0x61

    .line 40
    if-lt v10, v11, :cond_2

    .line 42
    const/16 v11, 0x66

    .line 44
    if-gt v10, v11, :cond_2

    .line 46
    add-int/lit8 v11, v10, -0x57

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/16 v11, 0x41

    .line 51
    if-lt v10, v11, :cond_4

    .line 53
    const/16 v11, 0x46

    .line 55
    if-gt v10, v11, :cond_4

    .line 57
    add-int/lit8 v11, v10, -0x37

    .line 59
    :goto_1
    const-wide/high16 v12, -0x1000000000000000L    # -3.105036184601418E231

    .line 61
    and-long/2addr v12, v4

    .line 62
    cmp-long v12, v12, v2

    .line 64
    if-nez v12, :cond_3

    .line 66
    const/4 v10, 0x4

    .line 67
    shl-long/2addr v4, v10

    .line 68
    int-to-long v10, v11

    .line 69
    or-long/2addr v4, v10

    .line 70
    add-int/lit8 v8, v8, 0x1

    .line 72
    add-int/lit8 v0, v0, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    new-instance v0, Lokio/l;

    .line 77
    invoke-direct {v0}, Lokio/l;-><init>()V

    .line 80
    invoke-virtual {v0, v4, v5}, Lokio/l;->t0(J)Lokio/l;

    .line 83
    invoke-virtual {v0, v10}, Lokio/l;->p0(I)Lokio/l;

    .line 86
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 88
    invoke-virtual {v0}, Lokio/l;->r2()Ljava/lang/String;

    .line 91
    move-result-object v0

    .line 92
    const-string v2, "Number too large: "

    .line 94
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    move-result-object v0

    .line 98
    invoke-direct {v1, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 101
    throw v1

    .line 102
    :cond_4
    if-eqz v0, :cond_5

    .line 104
    const/4 v1, 0x1

    .line 105
    goto :goto_2

    .line 106
    :cond_5
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 108
    invoke-static {v10}, Lokio/i;->u(B)Ljava/lang/String;

    .line 111
    move-result-object v1

    .line 112
    const-string v2, "Expected leading [0-9a-fA-F] character but was 0x"

    .line 114
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    move-result-object v1

    .line 118
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 121
    throw v0

    .line 122
    :cond_6
    :goto_2
    if-ne v8, v9, :cond_7

    .line 124
    invoke-virtual {v6}, Lokio/x0;->b()Lokio/x0;

    .line 127
    move-result-object v7

    .line 128
    iput-object v7, p0, Lokio/l;->a:Lokio/x0;

    .line 130
    invoke-static {v6}, Lokio/y0;->d(Lokio/x0;)V

    .line 133
    goto :goto_3

    .line 134
    :cond_7
    iput v8, v6, Lokio/x0;->b:I

    .line 136
    :goto_3
    if-nez v1, :cond_8

    .line 138
    iget-object v6, p0, Lokio/l;->a:Lokio/x0;

    .line 140
    if-nez v6, :cond_0

    .line 142
    :cond_8
    iget-wide v1, p0, Lokio/l;->b:J

    .line 144
    int-to-long v6, v0

    .line 145
    sub-long/2addr v1, v6

    .line 146
    iput-wide v1, p0, Lokio/l;->b:J

    .line 148
    return-wide v4

    .line 149
    :cond_9
    new-instance v0, Ljava/io/EOFException;

    .line 151
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 154
    throw v0
.end method

.method public D4(Lokio/l;J)J
    .locals 4
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v2, p2, v0

    .line 10
    if-ltz v2, :cond_2

    .line 12
    iget-wide v2, p0, Lokio/l;->b:J

    .line 14
    cmp-long v0, v2, v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    const-wide/16 p1, -0x1

    .line 20
    return-wide p1

    .line 21
    :cond_0
    cmp-long v0, p2, v2

    .line 23
    if-lez v0, :cond_1

    .line 25
    move-wide p2, v2

    .line 26
    :cond_1
    invoke-virtual {p1, p0, p2, p3}, Lokio/l;->m3(Lokio/l;J)V

    .line 29
    return-wide p2

    .line 30
    :cond_2
    const-string p1, "byteCount < 0: "

    .line 32
    invoke-static {p1, p2, p3}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 35
    move-result-object p1

    .line 36
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 41
    move-result-object p1

    .line 42
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    throw p2
.end method

.method public bridge synthetic G0(J)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lokio/l;->K0(J)Lokio/l;

    .line 4
    return-object p0
.end method

.method public final H(Lokio/o;)Lokio/o;
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "HmacSHA512"

    .line 8
    invoke-direct {p0, v0, p1}, Lokio/l;->A(Ljava/lang/String;Lokio/o;)Lokio/o;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public H0(J)Lokio/l;
    .locals 11
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Lokio/l;->g0(I)Lokio/x0;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v1, Lokio/x0;->a:[B

    .line 9
    iget v3, v1, Lokio/x0;->c:I

    .line 11
    add-int/lit8 v4, v3, 0x1

    .line 13
    const/16 v5, 0x38

    .line 15
    ushr-long v5, p1, v5

    .line 17
    const-wide/16 v7, 0xff

    .line 19
    and-long/2addr v5, v7

    .line 20
    long-to-int v5, v5

    .line 21
    int-to-byte v5, v5

    .line 22
    aput-byte v5, v2, v3

    .line 24
    add-int/lit8 v5, v3, 0x2

    .line 26
    const/16 v6, 0x30

    .line 28
    ushr-long v9, p1, v6

    .line 30
    and-long/2addr v9, v7

    .line 31
    long-to-int v6, v9

    .line 32
    int-to-byte v6, v6

    .line 33
    aput-byte v6, v2, v4

    .line 35
    add-int/lit8 v4, v3, 0x3

    .line 37
    const/16 v6, 0x28

    .line 39
    ushr-long v9, p1, v6

    .line 41
    and-long/2addr v9, v7

    .line 42
    long-to-int v6, v9

    .line 43
    int-to-byte v6, v6

    .line 44
    aput-byte v6, v2, v5

    .line 46
    add-int/lit8 v5, v3, 0x4

    .line 48
    const/16 v6, 0x20

    .line 50
    ushr-long v9, p1, v6

    .line 52
    and-long/2addr v9, v7

    .line 53
    long-to-int v6, v9

    .line 54
    int-to-byte v6, v6

    .line 55
    aput-byte v6, v2, v4

    .line 57
    add-int/lit8 v4, v3, 0x5

    .line 59
    const/16 v6, 0x18

    .line 61
    ushr-long v9, p1, v6

    .line 63
    and-long/2addr v9, v7

    .line 64
    long-to-int v6, v9

    .line 65
    int-to-byte v6, v6

    .line 66
    aput-byte v6, v2, v5

    .line 68
    add-int/lit8 v5, v3, 0x6

    .line 70
    const/16 v6, 0x10

    .line 72
    ushr-long v9, p1, v6

    .line 74
    and-long/2addr v9, v7

    .line 75
    long-to-int v6, v9

    .line 76
    int-to-byte v6, v6

    .line 77
    aput-byte v6, v2, v4

    .line 79
    add-int/lit8 v4, v3, 0x7

    .line 81
    ushr-long v9, p1, v0

    .line 83
    and-long/2addr v9, v7

    .line 84
    long-to-int v6, v9

    .line 85
    int-to-byte v6, v6

    .line 86
    aput-byte v6, v2, v5

    .line 88
    add-int/2addr v3, v0

    .line 89
    and-long/2addr p1, v7

    .line 90
    long-to-int p1, p1

    .line 91
    int-to-byte p1, p1

    .line 92
    aput-byte p1, v2, v4

    .line 94
    iput v3, v1, Lokio/x0;->c:I

    .line 96
    iget-wide p1, p0, Lokio/l;->b:J

    .line 98
    const-wide/16 v0, 0x8

    .line 100
    add-long/2addr p1, v0

    .line 101
    iput-wide p1, p0, Lokio/l;->b:J

    .line 103
    return-object p0
.end method

.method public bridge synthetic H1(Lokio/o;II)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->l0(Lokio/o;II)Lokio/l;

    .line 4
    return-object p0
.end method

.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/f1;->f:Lokio/f1;

    .line 3
    return-object v0
.end method

.method public J0(Lokio/o;)J
    .locals 2
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "bytes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, v0, v1}, Lokio/l;->y0(Lokio/o;J)J

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public final K()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "MD5"

    .line 3
    invoke-direct {p0, v0}, Lokio/l;->u(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public K0(J)Lokio/l;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lokio/i;->p(J)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lokio/l;->H0(J)Lokio/l;

    .line 8
    return-object p0
.end method

.method public final L()Lokio/l$a;
    .locals 2
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, v0, v1, v0}, Lokio/l;->P(Lokio/l;Lokio/l$a;ILjava/lang/Object;)Lokio/l$a;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public L1()[B
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    invoke-virtual {p0, v0, v1}, Lokio/l;->y3(J)[B

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public L2()Lokio/m;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public M0(I)Lokio/l;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lokio/l;->g0(I)Lokio/x0;

    .line 5
    move-result-object v1

    .line 6
    iget-object v2, v1, Lokio/x0;->a:[B

    .line 8
    iget v3, v1, Lokio/x0;->c:I

    .line 10
    add-int/lit8 v4, v3, 0x1

    .line 12
    ushr-int/lit8 v5, p1, 0x8

    .line 14
    and-int/lit16 v5, v5, 0xff

    .line 16
    int-to-byte v5, v5

    .line 17
    aput-byte v5, v2, v3

    .line 19
    add-int/2addr v3, v0

    .line 20
    and-int/lit16 p1, p1, 0xff

    .line 22
    int-to-byte p1, p1

    .line 23
    aput-byte p1, v2, v4

    .line 25
    iput v3, v1, Lokio/x0;->c:I

    .line 27
    iget-wide v0, p0, Lokio/l;->b:J

    .line 29
    const-wide/16 v2, 0x2

    .line 31
    add-long/2addr v0, v2

    .line 32
    iput-wide v0, p0, Lokio/l;->b:J

    .line 34
    return-object p0
.end method

.method public M3(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    cmp-long p1, v0, p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 10
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 13
    throw p1
.end method

.method public M4()Ljava/io/OutputStream;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lokio/l$c;

    .line 3
    invoke-direct {v0, p0}, Lokio/l$c;-><init>(Lokio/l;)V

    .line 6
    return-object v0
.end method

.method public final N(Lokio/l$a;)Lokio/l$a;
    .locals 1
    .param p1    # Lokio/l$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "unsafeCursor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1}, Lokio/internal/a;->s(Lokio/l;Lokio/l$a;)Lokio/l$a;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public N0(I)Lokio/l;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    int-to-short p1, p1

    .line 2
    invoke-static {p1}, Lokio/i;->q(S)S

    .line 5
    move-result p1

    .line 6
    invoke-virtual {p0, p1}, Lokio/l;->M0(I)Lokio/l;

    .line 9
    return-object p0
.end method

.method public bridge synthetic N2(I)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->r1(I)Lokio/l;

    .line 4
    return-object p0
.end method

.method public N4(Lokio/q0;)I
    .locals 3
    .param p1    # Lokio/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "options"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p0, p1, v2, v0, v1}, Lokio/internal/a;->m0(Lokio/l;Lokio/q0;ZILjava/lang/Object;)I

    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    return v1

    .line 17
    :cond_0
    invoke-virtual {p1}, Lokio/q0;->l()[Lokio/o;

    .line 20
    move-result-object p1

    .line 21
    aget-object p1, p1, v0

    .line 23
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 26
    move-result p1

    .line 27
    int-to-long v1, p1

    .line 28
    invoke-virtual {p0, v1, v2}, Lokio/l;->skip(J)V

    .line 31
    return v0
.end method

.method public O0(BJ)J
    .locals 6

    .prologue
    .line 1
    const-wide v4, 0x7fffffffffffffffL

    .line 6
    move-object v0, p0

    .line 7
    move v1, p1

    .line 8
    move-wide v2, p2

    .line 9
    invoke-virtual/range {v0 .. v5}, Lokio/l;->U2(BJJ)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public P0(Lokio/o;)J
    .locals 2
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "targetBytes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, v0, v1}, Lokio/l;->q1(Lokio/o;J)J

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public bridge synthetic P1(I)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->w0(I)Lokio/l;

    .line 4
    return-object p0
.end method

.method public final Q(Ljava/io/InputStream;)Lokio/l;
    .locals 3
    .param p1    # Ljava/io/InputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide v0, 0x7fffffffffffffffL

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {p0, p1, v0, v1, v2}, Lokio/l;->T(Ljava/io/InputStream;JZ)V

    .line 15
    return-object p0
.end method

.method public Q0()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    invoke-virtual {p0, v0}, Lokio/l;->t1(B)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, -0x1

    .line 9
    cmp-long v2, v0, v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    invoke-static {p0, v0, v1}, Lokio/internal/a;->j0(Lokio/l;J)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-wide v0, p0, Lokio/l;->b:J

    .line 20
    const-wide/16 v2, 0x0

    .line 22
    cmp-long v2, v0, v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    sget-object v2, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 28
    invoke-virtual {p0, v0, v1, v2}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    return-object v0
.end method

.method public final R(Ljava/io/InputStream;J)Lokio/l;
    .locals 2
    .param p1    # Ljava/io/InputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v0, p2, v0

    .line 10
    if-ltz v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, p1, p2, p3, v0}, Lokio/l;->T(Ljava/io/InputStream;JZ)V

    .line 16
    return-object p0

    .line 17
    :cond_0
    const-string p1, "byteCount < 0: "

    .line 19
    invoke-static {p1, p2, p3}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p2
.end method

.method public R0(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/l;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/nio/charset/Charset;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "string"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "charset"

    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    if-ltz p2, :cond_3

    .line 13
    if-lt p3, p2, :cond_2

    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 18
    move-result v0

    .line 19
    if-gt p3, v0, :cond_1

    .line 21
    sget-object v0, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 23
    invoke-virtual {p4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->m1(Ljava/lang/String;II)Lokio/l;

    .line 32
    return-object p0

    .line 33
    :cond_0
    invoke-virtual {p1, p2, p3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    const-string p2, "substring(...)"

    .line 39
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-virtual {p1, p4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 45
    move-result-object p1

    .line 46
    const-string p2, "getBytes(...)"

    .line 48
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    const/4 p2, 0x0

    .line 52
    array-length p3, p1

    .line 53
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->o0([BII)Lokio/l;

    .line 56
    return-object p0

    .line 57
    :cond_1
    const-string p2, "endIndex > string.length: "

    .line 59
    const-string p4, " > "

    .line 61
    invoke-static {p2, p3, p4}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 68
    move-result p1

    .line 69
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    move-result-object p1

    .line 76
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 81
    move-result-object p1

    .line 82
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    throw p2

    .line 86
    :cond_2
    const-string p1, "endIndex < beginIndex: "

    .line 88
    const-string p4, " < "

    .line 90
    invoke-static {p1, p3, p4, p2}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 93
    move-result-object p1

    .line 94
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 96
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    move-result-object p1

    .line 100
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 103
    throw p2

    .line 104
    :cond_3
    const-string p1, "beginIndex < 0: "

    .line 106
    invoke-static {p1, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 109
    move-result-object p1

    .line 110
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 112
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 115
    move-result-object p1

    .line 116
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    throw p2
.end method

.method public S0(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/l;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/nio/charset/Charset;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "string"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "charset"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0, p1, v0, v1, p2}, Lokio/l;->R0(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/l;

    .line 19
    return-object p0
.end method

.method public T2(Lokio/l;J)V
    .locals 3
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v0, p0, Lokio/l;->b:J

    .line 8
    cmp-long v2, v0, p2

    .line 10
    if-ltz v2, :cond_0

    .line 12
    invoke-virtual {p1, p0, p2, p3}, Lokio/l;->m3(Lokio/l;J)V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p1, p0, v0, v1}, Lokio/l;->m3(Lokio/l;J)V

    .line 19
    new-instance p1, Ljava/io/EOFException;

    .line 21
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 24
    throw p1
.end method

.method public final U0(Ljava/io/OutputStream;)Lokio/l;
    .locals 7
    .param p1    # Ljava/io/OutputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v5, 0x2

    .line 7
    const/4 v6, 0x0

    .line 8
    const-wide/16 v3, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    invoke-static/range {v1 .. v6}, Lokio/l;->b1(Lokio/l;Ljava/io/OutputStream;JILjava/lang/Object;)Lokio/l;

    .line 15
    return-object v1
.end method

.method public U2(BJJ)J
    .locals 14

    .prologue
    .line 1
    move v0, p1

    .line 2
    move-wide/from16 v1, p2

    .line 4
    move-wide/from16 v3, p4

    .line 6
    const-wide/16 v5, 0x0

    .line 8
    cmp-long v7, v5, v1

    .line 10
    if-gtz v7, :cond_c

    .line 12
    cmp-long v7, v1, v3

    .line 14
    if-gtz v7, :cond_c

    .line 16
    iget-wide v7, p0, Lokio/l;->b:J

    .line 18
    cmp-long v9, v3, v7

    .line 20
    if-lez v9, :cond_0

    .line 22
    move-wide v3, v7

    .line 23
    :cond_0
    cmp-long v9, v1, v3

    .line 25
    const-wide/16 v10, -0x1

    .line 27
    if-nez v9, :cond_1

    .line 29
    return-wide v10

    .line 30
    :cond_1
    iget-object v9, p0, Lokio/l;->a:Lokio/x0;

    .line 32
    if-nez v9, :cond_2

    .line 34
    return-wide v10

    .line 35
    :cond_2
    sub-long v12, v7, v1

    .line 37
    cmp-long v12, v12, v1

    .line 39
    if-gez v12, :cond_7

    .line 41
    :goto_0
    cmp-long v5, v7, v1

    .line 43
    if-lez v5, :cond_3

    .line 45
    iget-object v9, v9, Lokio/x0;->g:Lokio/x0;

    .line 47
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 50
    iget v5, v9, Lokio/x0;->c:I

    .line 52
    iget v6, v9, Lokio/x0;->b:I

    .line 54
    sub-int/2addr v5, v6

    .line 55
    int-to-long v5, v5

    .line 56
    sub-long/2addr v7, v5

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    :goto_1
    cmp-long v5, v7, v3

    .line 60
    if-gez v5, :cond_6

    .line 62
    iget-object v5, v9, Lokio/x0;->a:[B

    .line 64
    iget v6, v9, Lokio/x0;->c:I

    .line 66
    int-to-long v12, v6

    .line 67
    iget v6, v9, Lokio/x0;->b:I

    .line 69
    move-wide/from16 p4, v10

    .line 71
    int-to-long v10, v6

    .line 72
    add-long/2addr v10, v3

    .line 73
    sub-long/2addr v10, v7

    .line 74
    invoke-static {v12, v13, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 77
    move-result-wide v10

    .line 78
    long-to-int v6, v10

    .line 79
    iget v10, v9, Lokio/x0;->b:I

    .line 81
    int-to-long v10, v10

    .line 82
    add-long/2addr v10, v1

    .line 83
    sub-long/2addr v10, v7

    .line 84
    long-to-int v1, v10

    .line 85
    :goto_2
    if-ge v1, v6, :cond_5

    .line 87
    aget-byte v2, v5, v1

    .line 89
    if-ne v2, v0, :cond_4

    .line 91
    iget v0, v9, Lokio/x0;->b:I

    .line 93
    sub-int/2addr v1, v0

    .line 94
    int-to-long v0, v1

    .line 95
    add-long/2addr v0, v7

    .line 96
    return-wide v0

    .line 97
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 99
    goto :goto_2

    .line 100
    :cond_5
    iget v1, v9, Lokio/x0;->c:I

    .line 102
    iget v2, v9, Lokio/x0;->b:I

    .line 104
    sub-int/2addr v1, v2

    .line 105
    int-to-long v1, v1

    .line 106
    add-long/2addr v7, v1

    .line 107
    iget-object v9, v9, Lokio/x0;->f:Lokio/x0;

    .line 109
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 112
    move-wide/from16 v10, p4

    .line 114
    move-wide v1, v7

    .line 115
    goto :goto_1

    .line 116
    :cond_6
    move-wide/from16 p4, v10

    .line 118
    return-wide p4

    .line 119
    :cond_7
    move-wide/from16 p4, v10

    .line 121
    :goto_3
    iget v7, v9, Lokio/x0;->c:I

    .line 123
    iget v8, v9, Lokio/x0;->b:I

    .line 125
    sub-int/2addr v7, v8

    .line 126
    int-to-long v7, v7

    .line 127
    add-long/2addr v7, v5

    .line 128
    cmp-long v10, v7, v1

    .line 130
    if-gtz v10, :cond_8

    .line 132
    iget-object v9, v9, Lokio/x0;->f:Lokio/x0;

    .line 134
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 137
    move-wide v5, v7

    .line 138
    goto :goto_3

    .line 139
    :cond_8
    :goto_4
    cmp-long v7, v5, v3

    .line 141
    if-gez v7, :cond_b

    .line 143
    iget-object v7, v9, Lokio/x0;->a:[B

    .line 145
    iget v8, v9, Lokio/x0;->c:I

    .line 147
    int-to-long v10, v8

    .line 148
    iget v8, v9, Lokio/x0;->b:I

    .line 150
    int-to-long v12, v8

    .line 151
    add-long/2addr v12, v3

    .line 152
    sub-long/2addr v12, v5

    .line 153
    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->min(JJ)J

    .line 156
    move-result-wide v10

    .line 157
    long-to-int v8, v10

    .line 158
    iget v10, v9, Lokio/x0;->b:I

    .line 160
    int-to-long v10, v10

    .line 161
    add-long/2addr v10, v1

    .line 162
    sub-long/2addr v10, v5

    .line 163
    long-to-int v1, v10

    .line 164
    :goto_5
    if-ge v1, v8, :cond_a

    .line 166
    aget-byte v2, v7, v1

    .line 168
    if-ne v2, v0, :cond_9

    .line 170
    iget v0, v9, Lokio/x0;->b:I

    .line 172
    sub-int/2addr v1, v0

    .line 173
    int-to-long v0, v1

    .line 174
    add-long/2addr v0, v5

    .line 175
    return-wide v0

    .line 176
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 178
    goto :goto_5

    .line 179
    :cond_a
    iget v1, v9, Lokio/x0;->c:I

    .line 181
    iget v2, v9, Lokio/x0;->b:I

    .line 183
    sub-int/2addr v1, v2

    .line 184
    int-to-long v1, v1

    .line 185
    add-long/2addr v5, v1

    .line 186
    iget-object v9, v9, Lokio/x0;->f:Lokio/x0;

    .line 188
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 191
    move-wide v1, v5

    .line 192
    goto :goto_4

    .line 193
    :cond_b
    return-wide p4

    .line 194
    :cond_c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 196
    const-string v5, "size="

    .line 198
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    iget-wide v5, p0, Lokio/l;->b:J

    .line 203
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 206
    const-string v5, " fromIndex="

    .line 208
    const-string v6, " toIndex="

    .line 210
    invoke-static {v0, v5, v1, v2, v6}, Landroidx/media3/exoplayer/audio/t0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 213
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 216
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    move-result-object v0

    .line 220
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 222
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 225
    move-result-object v0

    .line 226
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 229
    throw v1
.end method

.method public final V()Lokio/l$a;
    .locals 2
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, v0, v1, v0}, Lokio/l;->Z(Lokio/l;Lokio/l$a;ILjava/lang/Object;)Lokio/l$a;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final V0(Ljava/io/OutputStream;J)Lokio/l;
    .locals 7
    .param p1    # Ljava/io/OutputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v1, p0, Lokio/l;->b:J

    .line 8
    const-wide/16 v3, 0x0

    .line 10
    move-wide v5, p2

    .line 11
    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 14
    iget-object p2, p0, Lokio/l;->a:Lokio/x0;

    .line 16
    move-object v0, p2

    .line 17
    move-wide p2, v5

    .line 18
    :cond_0
    :goto_0
    const-wide/16 v1, 0x0

    .line 20
    cmp-long v1, p2, v1

    .line 22
    if-lez v1, :cond_1

    .line 24
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    iget v1, v0, Lokio/x0;->c:I

    .line 29
    iget v2, v0, Lokio/x0;->b:I

    .line 31
    sub-int/2addr v1, v2

    .line 32
    int-to-long v1, v1

    .line 33
    invoke-static {p2, p3, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 36
    move-result-wide v1

    .line 37
    long-to-int v1, v1

    .line 38
    iget-object v2, v0, Lokio/x0;->a:[B

    .line 40
    iget v3, v0, Lokio/x0;->b:I

    .line 42
    invoke-virtual {p1, v2, v3, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 45
    iget v2, v0, Lokio/x0;->b:I

    .line 47
    add-int/2addr v2, v1

    .line 48
    iput v2, v0, Lokio/x0;->b:I

    .line 50
    iget-wide v3, p0, Lokio/l;->b:J

    .line 52
    int-to-long v5, v1

    .line 53
    sub-long/2addr v3, v5

    .line 54
    iput-wide v3, p0, Lokio/l;->b:J

    .line 56
    sub-long/2addr p2, v5

    .line 57
    iget v1, v0, Lokio/x0;->c:I

    .line 59
    if-ne v2, v1, :cond_0

    .line 61
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 64
    move-result-object v1

    .line 65
    iput-object v1, p0, Lokio/l;->a:Lokio/x0;

    .line 67
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 70
    move-object v0, v1

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    return-object p0
.end method

.method public final W(Lokio/l$a;)Lokio/l$a;
    .locals 1
    .param p1    # Lokio/l$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "unsafeCursor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1}, Lokio/internal/a;->F(Lokio/l;Lokio/l$a;)Lokio/l$a;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public W2()Lokio/m;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public Y0(JLokio/o;)Z
    .locals 7
    .param p3    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "bytes"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p3}, Lokio/o;->s()I

    .line 9
    move-result v6

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v1, p0

    .line 12
    move-wide v2, p1

    .line 13
    move-object v4, p3

    .line 14
    invoke-virtual/range {v1 .. v6}, Lokio/l;->w3(JLokio/o;II)Z

    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public bridge synthetic Z1(I)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->N0(I)Lokio/l;

    .line 4
    return-object p0
.end method

.method public final a(J)B
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to operator function"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "this[index]"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_getByte"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lokio/l;->y(J)B

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final a0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lokio/l;->b:J

    .line 3
    return-void
.end method

.method public a3(J)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_3

    .line 7
    const-wide v0, 0x7fffffffffffffffL

    .line 12
    cmp-long v2, p1, v0

    .line 14
    const-wide/16 v6, 0x1

    .line 16
    if-nez v2, :cond_0

    .line 18
    :goto_0
    move-wide v4, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    add-long v0, p1, v6

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    const/16 v1, 0xa

    .line 25
    const-wide/16 v2, 0x0

    .line 27
    move-object v0, p0

    .line 28
    invoke-virtual/range {v0 .. v5}, Lokio/l;->U2(BJJ)J

    .line 31
    move-result-wide v1

    .line 32
    const-wide/16 v8, -0x1

    .line 34
    cmp-long v3, v1, v8

    .line 36
    if-eqz v3, :cond_1

    .line 38
    invoke-static {p0, v1, v2}, Lokio/internal/a;->j0(Lokio/l;J)Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    return-object v1

    .line 43
    :cond_1
    iget-wide v1, p0, Lokio/l;->b:J

    .line 45
    cmp-long v1, v4, v1

    .line 47
    if-gez v1, :cond_2

    .line 49
    sub-long v1, v4, v6

    .line 51
    invoke-virtual {p0, v1, v2}, Lokio/l;->y(J)B

    .line 54
    move-result v1

    .line 55
    const/16 v2, 0xd

    .line 57
    if-ne v1, v2, :cond_2

    .line 59
    invoke-virtual {p0, v4, v5}, Lokio/l;->y(J)B

    .line 62
    move-result v1

    .line 63
    const/16 v2, 0xa

    .line 65
    if-ne v1, v2, :cond_2

    .line 67
    invoke-static {p0, v4, v5}, Lokio/internal/a;->j0(Lokio/l;J)Ljava/lang/String;

    .line 70
    move-result-object v1

    .line 71
    return-object v1

    .line 72
    :cond_2
    new-instance v1, Lokio/l;

    .line 74
    invoke-direct {v1}, Lokio/l;-><init>()V

    .line 77
    iget-wide v2, p0, Lokio/l;->b:J

    .line 79
    const/16 v4, 0x20

    .line 81
    int-to-long v4, v4

    .line 82
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 85
    move-result-wide v4

    .line 86
    const-wide/16 v2, 0x0

    .line 88
    move-object v0, p0

    .line 89
    invoke-virtual/range {v0 .. v5}, Lokio/l;->o(Lokio/l;JJ)Lokio/l;

    .line 92
    new-instance v2, Ljava/io/EOFException;

    .line 94
    new-instance v3, Ljava/lang/StringBuilder;

    .line 96
    const-string v4, "\\n not found: limit="

    .line 98
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    iget-wide v4, p0, Lokio/l;->b:J

    .line 103
    invoke-static {v4, v5, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 106
    move-result-wide v4

    .line 107
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 110
    const-string v4, " content="

    .line 112
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    iget-wide v4, v1, Lokio/l;->b:J

    .line 117
    invoke-virtual {v1, v4, v5}, Lokio/l;->C1(J)Lokio/o;

    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v1}, Lokio/o;->u()Ljava/lang/String;

    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    const/16 v1, 0x2026

    .line 130
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 133
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    move-result-object v1

    .line 137
    invoke-direct {v2, v1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 140
    throw v2

    .line 141
    :cond_3
    const-string v1, "limit < 0: "

    .line 143
    invoke-static {v1, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 146
    move-result-object v1

    .line 147
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 149
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 152
    move-result-object v1

    .line 153
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 156
    throw v2
.end method

.method public final b()J
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "size"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_size"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    return-wide v0
.end method

.method public final b0()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "SHA-1"

    .line 3
    invoke-direct {p0, v0}, Lokio/l;->u(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public buffer()Lokio/l;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final c()V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    invoke-virtual {p0, v0, v1}, Lokio/l;->skip(J)V

    .line 6
    return-void
.end method

.method public final c0()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "SHA-256"

    .line 3
    invoke-direct {p0, v0}, Lokio/l;->u(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic c1(Ljava/lang/String;II)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->m1(Ljava/lang/String;II)Lokio/l;

    .line 4
    return-object p0
.end method

.method public c2(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 2
    .param p1    # Ljava/nio/charset/Charset;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "charset"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v0, p0, Lokio/l;->b:J

    .line 8
    invoke-virtual {p0, v0, v1, p1}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public c4()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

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

.method public clone()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/l;->f()Lokio/l;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public close()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public d()Lokio/l;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/l;->f()Lokio/l;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final d0()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "SHA-512"

    .line 3
    invoke-direct {p0, v0}, Lokio/l;->u(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e()J
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v4, v0, v2

    .line 7
    if-nez v4, :cond_0

    .line 9
    return-wide v2

    .line 10
    :cond_0
    iget-object v2, p0, Lokio/l;->a:Lokio/x0;

    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    iget-object v2, v2, Lokio/x0;->g:Lokio/x0;

    .line 17
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    iget v3, v2, Lokio/x0;->c:I

    .line 22
    const/16 v4, 0x2000

    .line 24
    if-ge v3, v4, :cond_1

    .line 26
    iget-boolean v4, v2, Lokio/x0;->e:Z

    .line 28
    if-eqz v4, :cond_1

    .line 30
    iget v2, v2, Lokio/x0;->b:I

    .line 32
    sub-int/2addr v3, v2

    .line 33
    int-to-long v2, v3

    .line 34
    sub-long/2addr v0, v2

    .line 35
    :cond_1
    return-wide v0
.end method

.method public final e0()Lokio/o;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/32 v2, 0x7fffffff

    .line 6
    cmp-long v2, v0, v2

    .line 8
    if-gtz v2, :cond_0

    .line 10
    long-to-int v0, v0

    .line 11
    invoke-virtual {p0, v0}, Lokio/l;->f0(I)Lokio/o;

    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    const-string v1, "size > Int.MAX_VALUE: "

    .line 20
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    iget-wide v1, p0, Lokio/l;->b:J

    .line 25
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    move-result-object v0

    .line 38
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    throw v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 18
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    instance-of v3, v1, Lokio/l;

    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v3, :cond_1

    .line 14
    return v4

    .line 15
    :cond_1
    iget-wide v5, v0, Lokio/l;->b:J

    .line 17
    check-cast v1, Lokio/l;

    .line 19
    iget-wide v7, v1, Lokio/l;->b:J

    .line 21
    cmp-long v3, v5, v7

    .line 23
    if-eqz v3, :cond_2

    .line 25
    return v4

    .line 26
    :cond_2
    const-wide/16 v7, 0x0

    .line 28
    cmp-long v3, v5, v7

    .line 30
    if-nez v3, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget-object v3, v0, Lokio/l;->a:Lokio/x0;

    .line 35
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 38
    iget-object v1, v1, Lokio/l;->a:Lokio/x0;

    .line 40
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 43
    iget v5, v3, Lokio/x0;->b:I

    .line 45
    iget v6, v1, Lokio/x0;->b:I

    .line 47
    move-wide v9, v7

    .line 48
    :goto_0
    iget-wide v11, v0, Lokio/l;->b:J

    .line 50
    cmp-long v11, v9, v11

    .line 52
    if-gez v11, :cond_8

    .line 54
    iget v11, v3, Lokio/x0;->c:I

    .line 56
    sub-int/2addr v11, v5

    .line 57
    iget v12, v1, Lokio/x0;->c:I

    .line 59
    sub-int/2addr v12, v6

    .line 60
    invoke-static {v11, v12}, Ljava/lang/Math;->min(II)I

    .line 63
    move-result v11

    .line 64
    int-to-long v11, v11

    .line 65
    move-wide v13, v7

    .line 66
    :goto_1
    cmp-long v15, v13, v11

    .line 68
    if-gez v15, :cond_5

    .line 70
    iget-object v15, v3, Lokio/x0;->a:[B

    .line 72
    add-int/lit8 v16, v5, 0x1

    .line 74
    aget-byte v5, v15, v5

    .line 76
    iget-object v15, v1, Lokio/x0;->a:[B

    .line 78
    add-int/lit8 v17, v6, 0x1

    .line 80
    aget-byte v6, v15, v6

    .line 82
    if-eq v5, v6, :cond_4

    .line 84
    return v4

    .line 85
    :cond_4
    const-wide/16 v5, 0x1

    .line 87
    add-long/2addr v13, v5

    .line 88
    move/from16 v5, v16

    .line 90
    move/from16 v6, v17

    .line 92
    goto :goto_1

    .line 93
    :cond_5
    iget v13, v3, Lokio/x0;->c:I

    .line 95
    if-ne v5, v13, :cond_6

    .line 97
    iget-object v3, v3, Lokio/x0;->f:Lokio/x0;

    .line 99
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 102
    iget v5, v3, Lokio/x0;->b:I

    .line 104
    :cond_6
    iget v13, v1, Lokio/x0;->c:I

    .line 106
    if-ne v6, v13, :cond_7

    .line 108
    iget-object v1, v1, Lokio/x0;->f:Lokio/x0;

    .line 110
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 113
    iget v6, v1, Lokio/x0;->b:I

    .line 115
    :cond_7
    add-long/2addr v9, v11

    .line 116
    goto :goto_0

    .line 117
    :cond_8
    return v2
.end method

.method public final f()Lokio/l;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lokio/l;

    .line 3
    invoke-direct {v0}, Lokio/l;-><init>()V

    .line 6
    iget-wide v1, p0, Lokio/l;->b:J

    .line 8
    const-wide/16 v3, 0x0

    .line 10
    cmp-long v1, v1, v3

    .line 12
    if-nez v1, :cond_0

    .line 14
    return-object v0

    .line 15
    :cond_0
    iget-object v1, p0, Lokio/l;->a:Lokio/x0;

    .line 17
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v1}, Lokio/x0;->d()Lokio/x0;

    .line 23
    move-result-object v2

    .line 24
    iput-object v2, v0, Lokio/l;->a:Lokio/x0;

    .line 26
    iput-object v2, v2, Lokio/x0;->g:Lokio/x0;

    .line 28
    iput-object v2, v2, Lokio/x0;->f:Lokio/x0;

    .line 30
    iget-object v3, v1, Lokio/x0;->f:Lokio/x0;

    .line 32
    :goto_0
    if-eq v3, v1, :cond_1

    .line 34
    iget-object v4, v2, Lokio/x0;->g:Lokio/x0;

    .line 36
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 42
    invoke-virtual {v3}, Lokio/x0;->d()Lokio/x0;

    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {v4, v5}, Lokio/x0;->c(Lokio/x0;)Lokio/x0;

    .line 49
    iget-object v3, v3, Lokio/x0;->f:Lokio/x0;

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-wide v1, p0, Lokio/l;->b:J

    .line 54
    iput-wide v1, v0, Lokio/l;->b:J

    .line 56
    return-object v0
.end method

.method public final f0(I)Lokio/o;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Lokio/o;->f:Lokio/o;

    .line 5
    return-object p1

    .line 6
    :cond_0
    iget-wide v0, p0, Lokio/l;->b:J

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    int-to-long v4, p1

    .line 11
    invoke-static/range {v0 .. v5}, Lokio/i;->e(JJJ)V

    .line 14
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 16
    const/4 v1, 0x0

    .line 17
    move v2, v1

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v2, p1, :cond_2

    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    iget v4, v0, Lokio/x0;->c:I

    .line 26
    iget v5, v0, Lokio/x0;->b:I

    .line 28
    if-eq v4, v5, :cond_1

    .line 30
    sub-int/2addr v4, v5

    .line 31
    add-int/2addr v2, v4

    .line 32
    add-int/lit8 v3, v3, 0x1

    .line 34
    iget-object v0, v0, Lokio/x0;->f:Lokio/x0;

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 39
    const-string v0, "s.limit == s.pos"

    .line 41
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 44
    throw p1

    .line 45
    :cond_2
    new-array v0, v3, [[B

    .line 47
    mul-int/lit8 v2, v3, 0x2

    .line 49
    new-array v2, v2, [I

    .line 51
    iget-object v4, p0, Lokio/l;->a:Lokio/x0;

    .line 53
    move-object v5, v4

    .line 54
    move v4, v1

    .line 55
    :goto_1
    if-ge v1, p1, :cond_3

    .line 57
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    iget-object v6, v5, Lokio/x0;->a:[B

    .line 62
    aput-object v6, v0, v4

    .line 64
    iget v6, v5, Lokio/x0;->c:I

    .line 66
    iget v7, v5, Lokio/x0;->b:I

    .line 68
    sub-int/2addr v6, v7

    .line 69
    add-int/2addr v1, v6

    .line 70
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 73
    move-result v6

    .line 74
    aput v6, v2, v4

    .line 76
    add-int v6, v4, v3

    .line 78
    iget v7, v5, Lokio/x0;->b:I

    .line 80
    aput v7, v2, v6

    .line 82
    const/4 v6, 0x1

    .line 83
    iput-boolean v6, v5, Lokio/x0;->d:Z

    .line 85
    add-int/2addr v4, v6

    .line 86
    iget-object v5, v5, Lokio/x0;->f:Lokio/x0;

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    new-instance p1, Lokio/z0;

    .line 91
    invoke-direct {p1, v0, v2}, Lokio/z0;-><init>([[B[I)V

    .line 94
    return-object p1
.end method

.method public f2()I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-eqz v0, :cond_a

    .line 9
    invoke-virtual {p0, v2, v3}, Lokio/l;->y(J)B

    .line 12
    move-result v0

    .line 13
    and-int/lit16 v1, v0, 0x80

    .line 15
    const/4 v2, 0x1

    .line 16
    const/16 v3, 0x80

    .line 18
    const v4, 0xfffd

    .line 21
    if-nez v1, :cond_0

    .line 23
    and-int/lit8 v1, v0, 0x7f

    .line 25
    const/4 v5, 0x0

    .line 26
    move v6, v5

    .line 27
    move v5, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    and-int/lit16 v1, v0, 0xe0

    .line 31
    const/16 v5, 0xc0

    .line 33
    if-ne v1, v5, :cond_1

    .line 35
    and-int/lit8 v1, v0, 0x1f

    .line 37
    const/4 v5, 0x2

    .line 38
    move v6, v3

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    and-int/lit16 v1, v0, 0xf0

    .line 42
    const/16 v5, 0xe0

    .line 44
    if-ne v1, v5, :cond_2

    .line 46
    and-int/lit8 v1, v0, 0xf

    .line 48
    const/4 v5, 0x3

    .line 49
    const/16 v6, 0x800

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    and-int/lit16 v1, v0, 0xf8

    .line 54
    const/16 v5, 0xf0

    .line 56
    if-ne v1, v5, :cond_9

    .line 58
    and-int/lit8 v1, v0, 0x7

    .line 60
    const/4 v5, 0x4

    .line 61
    const/high16 v6, 0x10000

    .line 63
    :goto_0
    iget-wide v7, p0, Lokio/l;->b:J

    .line 65
    int-to-long v9, v5

    .line 66
    cmp-long v7, v7, v9

    .line 68
    if-ltz v7, :cond_8

    .line 70
    :goto_1
    if-ge v2, v5, :cond_4

    .line 72
    int-to-long v7, v2

    .line 73
    invoke-virtual {p0, v7, v8}, Lokio/l;->y(J)B

    .line 76
    move-result v0

    .line 77
    and-int/lit16 v11, v0, 0xc0

    .line 79
    if-ne v11, v3, :cond_3

    .line 81
    shl-int/lit8 v1, v1, 0x6

    .line 83
    and-int/lit8 v0, v0, 0x3f

    .line 85
    or-int/2addr v1, v0

    .line 86
    add-int/lit8 v2, v2, 0x1

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    invoke-virtual {p0, v7, v8}, Lokio/l;->skip(J)V

    .line 92
    return v4

    .line 93
    :cond_4
    invoke-virtual {p0, v9, v10}, Lokio/l;->skip(J)V

    .line 96
    const v0, 0x10ffff

    .line 99
    if-le v1, v0, :cond_5

    .line 101
    return v4

    .line 102
    :cond_5
    const v0, 0xd800

    .line 105
    if-gt v0, v1, :cond_6

    .line 107
    const v0, 0xe000

    .line 110
    if-ge v1, v0, :cond_6

    .line 112
    return v4

    .line 113
    :cond_6
    if-ge v1, v6, :cond_7

    .line 115
    return v4

    .line 116
    :cond_7
    return v1

    .line 117
    :cond_8
    new-instance v1, Ljava/io/EOFException;

    .line 119
    const-string v2, "size < "

    .line 121
    const-string v3, ": "

    .line 123
    invoke-static {v2, v5, v3}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    move-result-object v2

    .line 127
    iget-wide v3, p0, Lokio/l;->b:J

    .line 129
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 132
    const-string v3, " (to read code point prefixed 0x"

    .line 134
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    invoke-static {v0}, Lokio/i;->u(B)Ljava/lang/String;

    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    const/16 v0, 0x29

    .line 146
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 149
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    move-result-object v0

    .line 153
    invoke-direct {v1, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 156
    throw v1

    .line 157
    :cond_9
    const-wide/16 v0, 0x1

    .line 159
    invoke-virtual {p0, v0, v1}, Lokio/l;->skip(J)V

    .line 162
    return v4

    .line 163
    :cond_a
    new-instance v0, Ljava/io/EOFException;

    .line 165
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 168
    throw v0
.end method

.method public flush()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final g(Ljava/io/OutputStream;)Lokio/l;
    .locals 9
    .param p1    # Ljava/io/OutputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v7, 0x6

    .line 7
    const/4 v8, 0x0

    .line 8
    const-wide/16 v3, 0x0

    .line 10
    const-wide/16 v5, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    invoke-static/range {v1 .. v8}, Lokio/l;->p(Lokio/l;Ljava/io/OutputStream;JJILjava/lang/Object;)Lokio/l;

    .line 17
    return-object v1
.end method

.method public final g0(I)Lokio/x0;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_3

    .line 4
    const/16 v0, 0x2000

    .line 6
    if-gt p1, v0, :cond_3

    .line 8
    iget-object v1, p0, Lokio/l;->a:Lokio/x0;

    .line 10
    if-nez v1, :cond_0

    .line 12
    invoke-static {}, Lokio/y0;->e()Lokio/x0;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lokio/l;->a:Lokio/x0;

    .line 18
    iput-object p1, p1, Lokio/x0;->g:Lokio/x0;

    .line 20
    iput-object p1, p1, Lokio/x0;->f:Lokio/x0;

    .line 22
    return-object p1

    .line 23
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 26
    iget-object v1, v1, Lokio/x0;->g:Lokio/x0;

    .line 28
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 31
    iget v2, v1, Lokio/x0;->c:I

    .line 33
    add-int/2addr v2, p1

    .line 34
    if-gt v2, v0, :cond_2

    .line 36
    iget-boolean p1, v1, Lokio/x0;->e:Z

    .line 38
    if-nez p1, :cond_1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-object v1

    .line 42
    :cond_2
    :goto_0
    invoke-static {}, Lokio/y0;->e()Lokio/x0;

    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v1, p1}, Lokio/x0;->c(Lokio/x0;)Lokio/x0;

    .line 49
    return-object p1

    .line 50
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 52
    const-string v0, "unexpected capacity"

    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1
.end method

.method public getBuffer()Lokio/l;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final h(Ljava/io/OutputStream;J)Lokio/l;
    .locals 9
    .param p1    # Ljava/io/OutputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v7, 0x4

    .line 7
    const/4 v8, 0x0

    .line 8
    const-wide/16 v5, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-wide v3, p2

    .line 13
    invoke-static/range {v1 .. v8}, Lokio/l;->p(Lokio/l;Ljava/io/OutputStream;JJILjava/lang/Object;)Lokio/l;

    .line 16
    return-object v1
.end method

.method public h1(Ljava/lang/String;)Lokio/l;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "string"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0, p1, v0, v1}, Lokio/l;->m1(Ljava/lang/String;II)Lokio/l;

    .line 14
    return-object p0
.end method

.method public h3(Lokio/g1;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lokio/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lokio/g1<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "options"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lokio/g1;->j()Lokio/q0;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lokio/l;->N4(Lokio/q0;)I

    .line 13
    move-result v0

    .line 14
    const/4 v1, -0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-virtual {p1, v0}, Lokio/g1;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public h4()J
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, Lokio/l;->b:J

    .line 5
    const-wide/16 v3, 0x0

    .line 7
    cmp-long v1, v1, v3

    .line 9
    if-eqz v1, :cond_e

    .line 11
    const/4 v1, 0x0

    .line 12
    const-wide/16 v5, -0x7

    .line 14
    move v2, v1

    .line 15
    move-wide v8, v3

    .line 16
    move-wide v6, v5

    .line 17
    move v5, v2

    .line 18
    :goto_0
    iget-object v10, v0, Lokio/l;->a:Lokio/x0;

    .line 20
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 23
    iget-object v11, v10, Lokio/x0;->a:[B

    .line 25
    iget v12, v10, Lokio/x0;->b:I

    .line 27
    iget v13, v10, Lokio/x0;->c:I

    .line 29
    :goto_1
    if-ge v12, v13, :cond_5

    .line 31
    aget-byte v15, v11, v12

    .line 33
    const/16 v14, 0x30

    .line 35
    if-lt v15, v14, :cond_3

    .line 37
    const/16 v14, 0x39

    .line 39
    if-gt v15, v14, :cond_3

    .line 41
    rsub-int/lit8 v14, v15, 0x30

    .line 43
    const-wide v16, -0xcccccccccccccccL

    .line 48
    cmp-long v16, v8, v16

    .line 50
    if-ltz v16, :cond_1

    .line 52
    move-wide/from16 v17, v3

    .line 54
    if-nez v16, :cond_0

    .line 56
    int-to-long v3, v14

    .line 57
    cmp-long v3, v3, v6

    .line 59
    if-gez v3, :cond_0

    .line 61
    goto :goto_2

    .line 62
    :cond_0
    const-wide/16 v3, 0xa

    .line 64
    mul-long/2addr v8, v3

    .line 65
    int-to-long v3, v14

    .line 66
    add-long/2addr v8, v3

    .line 67
    goto :goto_3

    .line 68
    :cond_1
    :goto_2
    new-instance v1, Lokio/l;

    .line 70
    invoke-direct {v1}, Lokio/l;-><init>()V

    .line 73
    invoke-virtual {v1, v8, v9}, Lokio/l;->q0(J)Lokio/l;

    .line 76
    invoke-virtual {v1, v15}, Lokio/l;->p0(I)Lokio/l;

    .line 79
    if-nez v2, :cond_2

    .line 81
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 84
    :cond_2
    new-instance v2, Ljava/lang/NumberFormatException;

    .line 86
    invoke-virtual {v1}, Lokio/l;->r2()Ljava/lang/String;

    .line 89
    move-result-object v1

    .line 90
    const-string v3, "Number too large: "

    .line 92
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    move-result-object v1

    .line 96
    invoke-direct {v2, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 99
    throw v2

    .line 100
    :cond_3
    move-wide/from16 v17, v3

    .line 102
    const/16 v3, 0x2d

    .line 104
    if-ne v15, v3, :cond_4

    .line 106
    if-nez v1, :cond_4

    .line 108
    const-wide/16 v2, 0x1

    .line 110
    sub-long/2addr v6, v2

    .line 111
    const/4 v2, 0x1

    .line 112
    :goto_3
    add-int/lit8 v12, v12, 0x1

    .line 114
    add-int/lit8 v1, v1, 0x1

    .line 116
    move-wide/from16 v3, v17

    .line 118
    goto :goto_1

    .line 119
    :cond_4
    const/4 v5, 0x1

    .line 120
    goto :goto_4

    .line 121
    :cond_5
    move-wide/from16 v17, v3

    .line 123
    :goto_4
    if-ne v12, v13, :cond_6

    .line 125
    invoke-virtual {v10}, Lokio/x0;->b()Lokio/x0;

    .line 128
    move-result-object v3

    .line 129
    iput-object v3, v0, Lokio/l;->a:Lokio/x0;

    .line 131
    invoke-static {v10}, Lokio/y0;->d(Lokio/x0;)V

    .line 134
    goto :goto_5

    .line 135
    :cond_6
    iput v12, v10, Lokio/x0;->b:I

    .line 137
    :goto_5
    if-nez v5, :cond_8

    .line 139
    iget-object v3, v0, Lokio/l;->a:Lokio/x0;

    .line 141
    if-nez v3, :cond_7

    .line 143
    goto :goto_6

    .line 144
    :cond_7
    move-wide/from16 v3, v17

    .line 146
    goto/16 :goto_0

    .line 148
    :cond_8
    :goto_6
    iget-wide v3, v0, Lokio/l;->b:J

    .line 150
    int-to-long v5, v1

    .line 151
    sub-long/2addr v3, v5

    .line 152
    iput-wide v3, v0, Lokio/l;->b:J

    .line 154
    if-eqz v2, :cond_9

    .line 156
    const/4 v14, 0x2

    .line 157
    goto :goto_7

    .line 158
    :cond_9
    const/4 v14, 0x1

    .line 159
    :goto_7
    if-ge v1, v14, :cond_c

    .line 161
    cmp-long v1, v3, v17

    .line 163
    if-eqz v1, :cond_b

    .line 165
    if-eqz v2, :cond_a

    .line 167
    const-string v1, "Expected a digit"

    .line 169
    goto :goto_8

    .line 170
    :cond_a
    const-string v1, "Expected a digit or \'-\'"

    .line 172
    :goto_8
    new-instance v2, Ljava/lang/NumberFormatException;

    .line 174
    const-string v3, " but was 0x"

    .line 176
    invoke-static {v1, v3}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    move-result-object v1

    .line 180
    move-wide/from16 v3, v17

    .line 182
    invoke-virtual {v0, v3, v4}, Lokio/l;->y(J)B

    .line 185
    move-result v3

    .line 186
    invoke-static {v3}, Lokio/i;->u(B)Ljava/lang/String;

    .line 189
    move-result-object v3

    .line 190
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    move-result-object v1

    .line 197
    invoke-direct {v2, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 200
    throw v2

    .line 201
    :cond_b
    new-instance v1, Ljava/io/EOFException;

    .line 203
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 206
    throw v1

    .line 207
    :cond_c
    if-eqz v2, :cond_d

    .line 209
    return-wide v8

    .line 210
    :cond_d
    neg-long v1, v8

    .line 211
    return-wide v1

    .line 212
    :cond_e
    new-instance v1, Ljava/io/EOFException;

    .line 214
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 217
    throw v1
.end method

.method public hashCode()I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v1, 0x1

    .line 8
    :cond_1
    iget v2, v0, Lokio/x0;->b:I

    .line 10
    iget v3, v0, Lokio/x0;->c:I

    .line 12
    :goto_0
    if-ge v2, v3, :cond_2

    .line 14
    mul-int/lit8 v1, v1, 0x1f

    .line 16
    iget-object v4, v0, Lokio/x0;->a:[B

    .line 18
    aget-byte v4, v4, v2

    .line 20
    add-int/2addr v1, v4

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    iget-object v0, v0, Lokio/x0;->f:Lokio/x0;

    .line 26
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 29
    iget-object v2, p0, Lokio/l;->a:Lokio/x0;

    .line 31
    if-ne v0, v2, :cond_1

    .line 33
    return v1
.end method

.method public final i(Ljava/io/OutputStream;JJ)Lokio/l;
    .locals 7
    .param p1    # Ljava/io/OutputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v1, p0, Lokio/l;->b:J

    .line 8
    move-wide v3, p2

    .line 9
    move-wide v5, p4

    .line 10
    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 13
    const-wide/16 p2, 0x0

    .line 15
    cmp-long p4, v5, p2

    .line 17
    if-nez p4, :cond_0

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    iget-object p4, p0, Lokio/l;->a:Lokio/x0;

    .line 22
    :goto_0
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 25
    iget p5, p4, Lokio/x0;->c:I

    .line 27
    iget v0, p4, Lokio/x0;->b:I

    .line 29
    sub-int v1, p5, v0

    .line 31
    int-to-long v1, v1

    .line 32
    cmp-long v1, v3, v1

    .line 34
    if-ltz v1, :cond_1

    .line 36
    sub-int/2addr p5, v0

    .line 37
    int-to-long v0, p5

    .line 38
    sub-long/2addr v3, v0

    .line 39
    iget-object p4, p4, Lokio/x0;->f:Lokio/x0;

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v0, p4

    .line 43
    move-wide p4, v5

    .line 44
    :goto_1
    cmp-long v1, p4, p2

    .line 46
    if-lez v1, :cond_2

    .line 48
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 51
    iget v1, v0, Lokio/x0;->b:I

    .line 53
    int-to-long v1, v1

    .line 54
    add-long/2addr v1, v3

    .line 55
    long-to-int v1, v1

    .line 56
    iget v2, v0, Lokio/x0;->c:I

    .line 58
    sub-int/2addr v2, v1

    .line 59
    int-to-long v2, v2

    .line 60
    invoke-static {v2, v3, p4, p5}, Ljava/lang/Math;->min(JJ)J

    .line 63
    move-result-wide v2

    .line 64
    long-to-int v2, v2

    .line 65
    iget-object v3, v0, Lokio/x0;->a:[B

    .line 67
    invoke-virtual {p1, v3, v1, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 70
    int-to-long v1, v2

    .line 71
    sub-long/2addr p4, v1

    .line 72
    iget-object v0, v0, Lokio/x0;->f:Lokio/x0;

    .line 74
    move-wide v3, p2

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    :goto_2
    return-object p0
.end method

.method public bridge synthetic i2(J)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lokio/l;->t0(J)Lokio/l;

    .line 4
    return-object p0
.end method

.method public bridge synthetic i3(Ljava/lang/String;)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->h1(Ljava/lang/String;)Lokio/l;

    .line 4
    return-object p0
.end method

.method public isOpen()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public j2()Lokio/o;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    invoke-virtual {p0, v0, v1}, Lokio/l;->C1(J)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final k(Lokio/l;J)Lokio/l;
    .locals 8
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v0, p0, Lokio/l;->b:J

    .line 8
    sub-long v6, v0, p2

    .line 10
    move-object v2, p0

    .line 11
    move-object v3, p1

    .line 12
    move-wide v4, p2

    .line 13
    invoke-virtual/range {v2 .. v7}, Lokio/l;->o(Lokio/l;JJ)Lokio/l;

    .line 16
    return-object v2
.end method

.method public k0(Lokio/o;)Lokio/l;
    .locals 2
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "byteString"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, p0, v1, v0}, Lokio/o;->u0(Lokio/l;II)V

    .line 14
    return-object p0
.end method

.method public l0(Lokio/o;II)Lokio/l;
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "byteString"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1, p0, p2, p3}, Lokio/o;->u0(Lokio/l;II)V

    .line 9
    return-object p0
.end method

.method public l1()S
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/l;->readShort()S

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lokio/i;->q(S)S

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public m0(Lokio/c1;J)Lokio/l;
    .locals 4
    .param p1    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    :goto_0
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v0, p2, v0

    .line 10
    if-lez v0, :cond_1

    .line 12
    invoke-interface {p1, p0, p2, p3}, Lokio/c1;->D4(Lokio/l;J)J

    .line 15
    move-result-wide v0

    .line 16
    const-wide/16 v2, -0x1

    .line 18
    cmp-long v2, v0, v2

    .line 20
    if-eqz v2, :cond_0

    .line 22
    sub-long/2addr p2, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 26
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 29
    throw p1

    .line 30
    :cond_1
    return-object p0
.end method

.method public m1(Ljava/lang/String;II)Lokio/l;
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "string"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-ltz p2, :cond_a

    .line 8
    if-lt p3, p2, :cond_9

    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 13
    move-result v0

    .line 14
    if-gt p3, v0, :cond_8

    .line 16
    :goto_0
    if-ge p2, p3, :cond_7

    .line 18
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 21
    move-result v0

    .line 22
    const/16 v1, 0x80

    .line 24
    if-ge v0, v1, :cond_1

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {p0, v2}, Lokio/l;->g0(I)Lokio/x0;

    .line 30
    move-result-object v2

    .line 31
    iget-object v3, v2, Lokio/x0;->a:[B

    .line 33
    iget v4, v2, Lokio/x0;->c:I

    .line 35
    sub-int/2addr v4, p2

    .line 36
    rsub-int v5, v4, 0x2000

    .line 38
    invoke-static {p3, v5}, Ljava/lang/Math;->min(II)I

    .line 41
    move-result v5

    .line 42
    add-int/lit8 v6, p2, 0x1

    .line 44
    add-int/2addr p2, v4

    .line 45
    int-to-byte v0, v0

    .line 46
    aput-byte v0, v3, p2

    .line 48
    :goto_1
    move p2, v6

    .line 49
    if-ge p2, v5, :cond_0

    .line 51
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 54
    move-result v0

    .line 55
    if-ge v0, v1, :cond_0

    .line 57
    add-int/lit8 v6, p2, 0x1

    .line 59
    add-int/2addr p2, v4

    .line 60
    int-to-byte v0, v0

    .line 61
    aput-byte v0, v3, p2

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    add-int/2addr v4, p2

    .line 65
    iget v0, v2, Lokio/x0;->c:I

    .line 67
    sub-int/2addr v4, v0

    .line 68
    add-int/2addr v0, v4

    .line 69
    iput v0, v2, Lokio/x0;->c:I

    .line 71
    iget-wide v0, p0, Lokio/l;->b:J

    .line 73
    int-to-long v2, v4

    .line 74
    add-long/2addr v0, v2

    .line 75
    iput-wide v0, p0, Lokio/l;->b:J

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    const/16 v2, 0x800

    .line 80
    if-ge v0, v2, :cond_2

    .line 82
    const/4 v2, 0x2

    .line 83
    invoke-virtual {p0, v2}, Lokio/l;->g0(I)Lokio/x0;

    .line 86
    move-result-object v3

    .line 87
    iget-object v4, v3, Lokio/x0;->a:[B

    .line 89
    iget v5, v3, Lokio/x0;->c:I

    .line 91
    shr-int/lit8 v6, v0, 0x6

    .line 93
    or-int/lit16 v6, v6, 0xc0

    .line 95
    int-to-byte v6, v6

    .line 96
    aput-byte v6, v4, v5

    .line 98
    add-int/lit8 v6, v5, 0x1

    .line 100
    and-int/lit8 v0, v0, 0x3f

    .line 102
    or-int/2addr v0, v1

    .line 103
    int-to-byte v0, v0

    .line 104
    aput-byte v0, v4, v6

    .line 106
    add-int/2addr v5, v2

    .line 107
    iput v5, v3, Lokio/x0;->c:I

    .line 109
    iget-wide v0, p0, Lokio/l;->b:J

    .line 111
    const-wide/16 v2, 0x2

    .line 113
    add-long/2addr v0, v2

    .line 114
    iput-wide v0, p0, Lokio/l;->b:J

    .line 116
    :goto_2
    add-int/lit8 p2, p2, 0x1

    .line 118
    goto :goto_0

    .line 119
    :cond_2
    const v2, 0xd800

    .line 122
    const/16 v3, 0x3f

    .line 124
    if-lt v0, v2, :cond_6

    .line 126
    const v2, 0xdfff

    .line 129
    if-le v0, v2, :cond_3

    .line 131
    goto :goto_4

    .line 132
    :cond_3
    add-int/lit8 v2, p2, 0x1

    .line 134
    if-ge v2, p3, :cond_4

    .line 136
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 139
    move-result v4

    .line 140
    goto :goto_3

    .line 141
    :cond_4
    const/4 v4, 0x0

    .line 142
    :goto_3
    const v5, 0xdbff

    .line 145
    if-gt v0, v5, :cond_5

    .line 147
    const v5, 0xdc00

    .line 150
    if-gt v5, v4, :cond_5

    .line 152
    const v5, 0xe000

    .line 155
    if-ge v4, v5, :cond_5

    .line 157
    and-int/lit16 v0, v0, 0x3ff

    .line 159
    shl-int/lit8 v0, v0, 0xa

    .line 161
    and-int/lit16 v2, v4, 0x3ff

    .line 163
    or-int/2addr v0, v2

    .line 164
    const/high16 v2, 0x10000

    .line 166
    add-int/2addr v0, v2

    .line 167
    const/4 v2, 0x4

    .line 168
    invoke-virtual {p0, v2}, Lokio/l;->g0(I)Lokio/x0;

    .line 171
    move-result-object v4

    .line 172
    iget-object v5, v4, Lokio/x0;->a:[B

    .line 174
    iget v6, v4, Lokio/x0;->c:I

    .line 176
    shr-int/lit8 v7, v0, 0x12

    .line 178
    or-int/lit16 v7, v7, 0xf0

    .line 180
    int-to-byte v7, v7

    .line 181
    aput-byte v7, v5, v6

    .line 183
    add-int/lit8 v7, v6, 0x1

    .line 185
    shr-int/lit8 v8, v0, 0xc

    .line 187
    and-int/2addr v8, v3

    .line 188
    or-int/2addr v8, v1

    .line 189
    int-to-byte v8, v8

    .line 190
    aput-byte v8, v5, v7

    .line 192
    add-int/lit8 v7, v6, 0x2

    .line 194
    shr-int/lit8 v8, v0, 0x6

    .line 196
    and-int/2addr v8, v3

    .line 197
    or-int/2addr v8, v1

    .line 198
    int-to-byte v8, v8

    .line 199
    aput-byte v8, v5, v7

    .line 201
    add-int/lit8 v7, v6, 0x3

    .line 203
    and-int/2addr v0, v3

    .line 204
    or-int/2addr v0, v1

    .line 205
    int-to-byte v0, v0

    .line 206
    aput-byte v0, v5, v7

    .line 208
    add-int/2addr v6, v2

    .line 209
    iput v6, v4, Lokio/x0;->c:I

    .line 211
    iget-wide v0, p0, Lokio/l;->b:J

    .line 213
    const-wide/16 v2, 0x4

    .line 215
    add-long/2addr v0, v2

    .line 216
    iput-wide v0, p0, Lokio/l;->b:J

    .line 218
    add-int/lit8 p2, p2, 0x2

    .line 220
    goto/16 :goto_0

    .line 222
    :cond_5
    invoke-virtual {p0, v3}, Lokio/l;->p0(I)Lokio/l;

    .line 225
    move p2, v2

    .line 226
    goto/16 :goto_0

    .line 228
    :cond_6
    :goto_4
    const/4 v2, 0x3

    .line 229
    invoke-virtual {p0, v2}, Lokio/l;->g0(I)Lokio/x0;

    .line 232
    move-result-object v4

    .line 233
    iget-object v5, v4, Lokio/x0;->a:[B

    .line 235
    iget v6, v4, Lokio/x0;->c:I

    .line 237
    shr-int/lit8 v7, v0, 0xc

    .line 239
    or-int/lit16 v7, v7, 0xe0

    .line 241
    int-to-byte v7, v7

    .line 242
    aput-byte v7, v5, v6

    .line 244
    add-int/lit8 v7, v6, 0x1

    .line 246
    shr-int/lit8 v8, v0, 0x6

    .line 248
    and-int/2addr v3, v8

    .line 249
    or-int/2addr v3, v1

    .line 250
    int-to-byte v3, v3

    .line 251
    aput-byte v3, v5, v7

    .line 253
    add-int/lit8 v3, v6, 0x2

    .line 255
    and-int/lit8 v0, v0, 0x3f

    .line 257
    or-int/2addr v0, v1

    .line 258
    int-to-byte v0, v0

    .line 259
    aput-byte v0, v5, v3

    .line 261
    add-int/2addr v6, v2

    .line 262
    iput v6, v4, Lokio/x0;->c:I

    .line 264
    iget-wide v0, p0, Lokio/l;->b:J

    .line 266
    const-wide/16 v2, 0x3

    .line 268
    add-long/2addr v0, v2

    .line 269
    iput-wide v0, p0, Lokio/l;->b:J

    .line 271
    goto/16 :goto_2

    .line 273
    :cond_7
    return-object p0

    .line 274
    :cond_8
    const-string p2, "endIndex > string.length: "

    .line 276
    const-string v0, " > "

    .line 278
    invoke-static {p2, p3, v0}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    move-result-object p2

    .line 282
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 285
    move-result p1

    .line 286
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 289
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    move-result-object p1

    .line 293
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 295
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 298
    move-result-object p1

    .line 299
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 302
    throw p2

    .line 303
    :cond_9
    const-string p1, "endIndex < beginIndex: "

    .line 305
    const-string v0, " < "

    .line 307
    invoke-static {p1, p3, v0, p2}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 310
    move-result-object p1

    .line 311
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 313
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 316
    move-result-object p1

    .line 317
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 320
    throw p2

    .line 321
    :cond_a
    const-string p1, "beginIndex < 0: "

    .line 323
    invoke-static {p1, p2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 326
    move-result-object p1

    .line 327
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 329
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 332
    move-result-object p1

    .line 333
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 336
    throw p2
.end method

.method public bridge synthetic m2(Lokio/c1;J)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->m0(Lokio/c1;J)Lokio/l;

    .line 4
    return-object p0
.end method

.method public m3(Lokio/l;J)V
    .locals 7
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-eq p1, p0, :cond_6

    .line 8
    iget-wide v1, p1, Lokio/l;->b:J

    .line 10
    const-wide/16 v3, 0x0

    .line 12
    move-wide v5, p2

    .line 13
    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 16
    :goto_0
    const-wide/16 v0, 0x0

    .line 18
    cmp-long v0, p2, v0

    .line 20
    if-lez v0, :cond_5

    .line 22
    iget-object v0, p1, Lokio/l;->a:Lokio/x0;

    .line 24
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    iget v0, v0, Lokio/x0;->c:I

    .line 29
    iget-object v1, p1, Lokio/l;->a:Lokio/x0;

    .line 31
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 34
    iget v1, v1, Lokio/x0;->b:I

    .line 36
    sub-int/2addr v0, v1

    .line 37
    int-to-long v0, v0

    .line 38
    cmp-long v0, p2, v0

    .line 40
    if-gez v0, :cond_3

    .line 42
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 44
    if-eqz v0, :cond_0

    .line 46
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 49
    iget-object v0, v0, Lokio/x0;->g:Lokio/x0;

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    const/4 v0, 0x0

    .line 53
    :goto_1
    if-eqz v0, :cond_2

    .line 55
    iget-boolean v1, v0, Lokio/x0;->e:Z

    .line 57
    if-eqz v1, :cond_2

    .line 59
    iget v1, v0, Lokio/x0;->c:I

    .line 61
    int-to-long v1, v1

    .line 62
    add-long/2addr v1, p2

    .line 63
    iget-boolean v3, v0, Lokio/x0;->d:Z

    .line 65
    if-eqz v3, :cond_1

    .line 67
    const/4 v3, 0x0

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    iget v3, v0, Lokio/x0;->b:I

    .line 71
    :goto_2
    int-to-long v3, v3

    .line 72
    sub-long/2addr v1, v3

    .line 73
    const-wide/16 v3, 0x2000

    .line 75
    cmp-long v1, v1, v3

    .line 77
    if-gtz v1, :cond_2

    .line 79
    iget-object v1, p1, Lokio/l;->a:Lokio/x0;

    .line 81
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 84
    long-to-int v2, p2

    .line 85
    invoke-virtual {v1, v0, v2}, Lokio/x0;->g(Lokio/x0;I)V

    .line 88
    iget-wide v0, p1, Lokio/l;->b:J

    .line 90
    sub-long/2addr v0, p2

    .line 91
    iput-wide v0, p1, Lokio/l;->b:J

    .line 93
    iget-wide v0, p0, Lokio/l;->b:J

    .line 95
    add-long/2addr v0, p2

    .line 96
    iput-wide v0, p0, Lokio/l;->b:J

    .line 98
    return-void

    .line 99
    :cond_2
    iget-object v0, p1, Lokio/l;->a:Lokio/x0;

    .line 101
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 104
    long-to-int v1, p2

    .line 105
    invoke-virtual {v0, v1}, Lokio/x0;->e(I)Lokio/x0;

    .line 108
    move-result-object v0

    .line 109
    iput-object v0, p1, Lokio/l;->a:Lokio/x0;

    .line 111
    :cond_3
    iget-object v0, p1, Lokio/l;->a:Lokio/x0;

    .line 113
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 116
    iget v1, v0, Lokio/x0;->c:I

    .line 118
    iget v2, v0, Lokio/x0;->b:I

    .line 120
    sub-int/2addr v1, v2

    .line 121
    int-to-long v1, v1

    .line 122
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 125
    move-result-object v3

    .line 126
    iput-object v3, p1, Lokio/l;->a:Lokio/x0;

    .line 128
    iget-object v3, p0, Lokio/l;->a:Lokio/x0;

    .line 130
    if-nez v3, :cond_4

    .line 132
    iput-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 134
    iput-object v0, v0, Lokio/x0;->g:Lokio/x0;

    .line 136
    iput-object v0, v0, Lokio/x0;->f:Lokio/x0;

    .line 138
    goto :goto_3

    .line 139
    :cond_4
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 142
    iget-object v3, v3, Lokio/x0;->g:Lokio/x0;

    .line 144
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 147
    invoke-virtual {v3, v0}, Lokio/x0;->c(Lokio/x0;)Lokio/x0;

    .line 150
    invoke-virtual {v0}, Lokio/x0;->a()V

    .line 153
    :goto_3
    iget-wide v3, p1, Lokio/l;->b:J

    .line 155
    sub-long/2addr v3, v1

    .line 156
    iput-wide v3, p1, Lokio/l;->b:J

    .line 158
    iget-wide v3, p0, Lokio/l;->b:J

    .line 160
    add-long/2addr v3, v1

    .line 161
    iput-wide v3, p0, Lokio/l;->b:J

    .line 163
    sub-long/2addr p2, v1

    .line 164
    goto/16 :goto_0

    .line 166
    :cond_5
    return-void

    .line 167
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 169
    const-string p2, "source == this"

    .line 171
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 174
    throw p1
.end method

.method public n0([B)Lokio/l;
    .locals 2
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    array-length v1, p1

    .line 8
    invoke-virtual {p0, p1, v0, v1}, Lokio/l;->o0([BII)Lokio/l;

    .line 11
    return-object p0
.end method

.method public final o(Lokio/l;JJ)Lokio/l;
    .locals 7
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v1, p0, Lokio/l;->b:J

    .line 8
    move-wide v3, p2

    .line 9
    move-wide v5, p4

    .line 10
    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 13
    const-wide/16 p2, 0x0

    .line 15
    cmp-long p4, v5, p2

    .line 17
    if-nez p4, :cond_0

    .line 19
    goto :goto_3

    .line 20
    :cond_0
    iget-wide p4, p1, Lokio/l;->b:J

    .line 22
    add-long/2addr p4, v5

    .line 23
    iput-wide p4, p1, Lokio/l;->b:J

    .line 25
    iget-object p4, p0, Lokio/l;->a:Lokio/x0;

    .line 27
    :goto_0
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    iget p5, p4, Lokio/x0;->c:I

    .line 32
    iget v0, p4, Lokio/x0;->b:I

    .line 34
    sub-int v1, p5, v0

    .line 36
    int-to-long v1, v1

    .line 37
    cmp-long v1, v3, v1

    .line 39
    if-ltz v1, :cond_1

    .line 41
    sub-int/2addr p5, v0

    .line 42
    int-to-long v0, p5

    .line 43
    sub-long/2addr v3, v0

    .line 44
    iget-object p4, p4, Lokio/x0;->f:Lokio/x0;

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object v0, p4

    .line 48
    move-wide p4, v5

    .line 49
    :goto_1
    cmp-long v1, p4, p2

    .line 51
    if-lez v1, :cond_3

    .line 53
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 56
    invoke-virtual {v0}, Lokio/x0;->d()Lokio/x0;

    .line 59
    move-result-object v1

    .line 60
    iget v2, v1, Lokio/x0;->b:I

    .line 62
    long-to-int v3, v3

    .line 63
    add-int/2addr v2, v3

    .line 64
    iput v2, v1, Lokio/x0;->b:I

    .line 66
    long-to-int v3, p4

    .line 67
    add-int/2addr v2, v3

    .line 68
    iget v3, v1, Lokio/x0;->c:I

    .line 70
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 73
    move-result v2

    .line 74
    iput v2, v1, Lokio/x0;->c:I

    .line 76
    iget-object v2, p1, Lokio/l;->a:Lokio/x0;

    .line 78
    if-nez v2, :cond_2

    .line 80
    iput-object v1, v1, Lokio/x0;->g:Lokio/x0;

    .line 82
    iput-object v1, v1, Lokio/x0;->f:Lokio/x0;

    .line 84
    iput-object v1, p1, Lokio/l;->a:Lokio/x0;

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 90
    iget-object v2, v2, Lokio/x0;->g:Lokio/x0;

    .line 92
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 95
    invoke-virtual {v2, v1}, Lokio/x0;->c(Lokio/x0;)Lokio/x0;

    .line 98
    :goto_2
    iget v2, v1, Lokio/x0;->c:I

    .line 100
    iget v1, v1, Lokio/x0;->b:I

    .line 102
    sub-int/2addr v2, v1

    .line 103
    int-to-long v1, v2

    .line 104
    sub-long/2addr p4, v1

    .line 105
    iget-object v0, v0, Lokio/x0;->f:Lokio/x0;

    .line 107
    move-wide v3, p2

    .line 108
    goto :goto_1

    .line 109
    :cond_3
    :goto_3
    return-object p0
.end method

.method public o0([BII)Lokio/l;
    .locals 7
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length v0, p1

    .line 7
    int-to-long v1, v0

    .line 8
    int-to-long v3, p2

    .line 9
    int-to-long v5, p3

    .line 10
    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 13
    add-int/2addr p3, p2

    .line 14
    :goto_0
    if-ge p2, p3, :cond_0

    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Lokio/l;->g0(I)Lokio/x0;

    .line 20
    move-result-object v0

    .line 21
    sub-int v1, p3, p2

    .line 23
    iget v2, v0, Lokio/x0;->c:I

    .line 25
    rsub-int v2, v2, 0x2000

    .line 27
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 30
    move-result v1

    .line 31
    iget-object v2, v0, Lokio/x0;->a:[B

    .line 33
    iget v3, v0, Lokio/x0;->c:I

    .line 35
    add-int v4, p2, v1

    .line 37
    invoke-static {p1, v2, v3, p2, v4}, Lkotlin/collections/ArraysKt;->v0([B[BIII)[B

    .line 40
    iget p2, v0, Lokio/x0;->c:I

    .line 42
    add-int/2addr p2, v1

    .line 43
    iput p2, v0, Lokio/x0;->c:I

    .line 45
    move p2, v4

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-wide p1, p0, Lokio/l;->b:J

    .line 49
    add-long/2addr p1, v5

    .line 50
    iput-wide p1, p0, Lokio/l;->b:J

    .line 52
    return-object p0
.end method

.method public o1()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/l;->readLong()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lokio/i;->p(J)J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public o3(Lokio/c1;)J
    .locals 6
    .param p1    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    :goto_0
    const-wide/16 v2, 0x2000

    .line 10
    invoke-interface {p1, p0, v2, v3}, Lokio/c1;->D4(Lokio/l;J)J

    .line 13
    move-result-wide v2

    .line 14
    const-wide/16 v4, -0x1

    .line 16
    cmp-long v4, v2, v4

    .line 18
    if-eqz v4, :cond_0

    .line 20
    add-long/2addr v0, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-wide v0
.end method

.method public p0(I)Lokio/l;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lokio/l;->g0(I)Lokio/x0;

    .line 5
    move-result-object v0

    .line 6
    iget-object v1, v0, Lokio/x0;->a:[B

    .line 8
    iget v2, v0, Lokio/x0;->c:I

    .line 10
    add-int/lit8 v3, v2, 0x1

    .line 12
    iput v3, v0, Lokio/x0;->c:I

    .line 14
    int-to-byte p1, p1

    .line 15
    aput-byte p1, v1, v2

    .line 17
    iget-wide v0, p0, Lokio/l;->b:J

    .line 19
    const-wide/16 v2, 0x1

    .line 21
    add-long/2addr v0, v2

    .line 22
    iput-wide v0, p0, Lokio/l;->b:J

    .line 24
    return-object p0
.end method

.method public bridge synthetic p1(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lokio/l;->R0(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/l;

    .line 4
    return-object p0
.end method

.method public peek()Lokio/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lokio/t0;

    .line 3
    invoke-direct {v0, p0}, Lokio/t0;-><init>(Lokio/n;)V

    .line 6
    invoke-static {v0}, Lokio/o0;->c(Lokio/c1;)Lokio/n;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public q0(J)Lokio/l;
    .locals 12
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v2, p1, v0

    .line 5
    if-nez v2, :cond_0

    .line 7
    const/16 p1, 0x30

    .line 9
    invoke-virtual {p0, p1}, Lokio/l;->p0(I)Lokio/l;

    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 v3, 0x1

    .line 14
    if-gez v2, :cond_2

    .line 16
    neg-long p1, p1

    .line 17
    cmp-long v2, p1, v0

    .line 19
    if-gez v2, :cond_1

    .line 21
    const-string p1, "-9223372036854775808"

    .line 23
    invoke-virtual {p0, p1}, Lokio/l;->h1(Ljava/lang/String;)Lokio/l;

    .line 26
    return-object p0

    .line 27
    :cond_1
    move v2, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 v2, 0x0

    .line 30
    :goto_0
    const-wide/32 v4, 0x5f5e100

    .line 33
    cmp-long v4, p1, v4

    .line 35
    const/16 v5, 0xa

    .line 37
    if-gez v4, :cond_a

    .line 39
    const-wide/16 v6, 0x2710

    .line 41
    cmp-long v4, p1, v6

    .line 43
    if-gez v4, :cond_6

    .line 45
    const-wide/16 v6, 0x64

    .line 47
    cmp-long v4, p1, v6

    .line 49
    if-gez v4, :cond_4

    .line 51
    const-wide/16 v6, 0xa

    .line 53
    cmp-long v4, p1, v6

    .line 55
    if-gez v4, :cond_3

    .line 57
    goto/16 :goto_1

    .line 59
    :cond_3
    const/4 v3, 0x2

    .line 60
    goto/16 :goto_1

    .line 62
    :cond_4
    const-wide/16 v3, 0x3e8

    .line 64
    cmp-long v3, p1, v3

    .line 66
    if-gez v3, :cond_5

    .line 68
    const/4 v3, 0x3

    .line 69
    goto/16 :goto_1

    .line 71
    :cond_5
    const/4 v3, 0x4

    .line 72
    goto/16 :goto_1

    .line 74
    :cond_6
    const-wide/32 v3, 0xf4240

    .line 77
    cmp-long v3, p1, v3

    .line 79
    if-gez v3, :cond_8

    .line 81
    const-wide/32 v3, 0x186a0

    .line 84
    cmp-long v3, p1, v3

    .line 86
    if-gez v3, :cond_7

    .line 88
    const/4 v3, 0x5

    .line 89
    goto/16 :goto_1

    .line 91
    :cond_7
    const/4 v3, 0x6

    .line 92
    goto/16 :goto_1

    .line 94
    :cond_8
    const-wide/32 v3, 0x989680

    .line 97
    cmp-long v3, p1, v3

    .line 99
    if-gez v3, :cond_9

    .line 101
    const/4 v3, 0x7

    .line 102
    goto/16 :goto_1

    .line 104
    :cond_9
    const/16 v3, 0x8

    .line 106
    goto/16 :goto_1

    .line 108
    :cond_a
    const-wide v3, 0xe8d4a51000L

    .line 113
    cmp-long v3, p1, v3

    .line 115
    if-gez v3, :cond_e

    .line 117
    const-wide v3, 0x2540be400L

    .line 122
    cmp-long v3, p1, v3

    .line 124
    if-gez v3, :cond_c

    .line 126
    const-wide/32 v3, 0x3b9aca00

    .line 129
    cmp-long v3, p1, v3

    .line 131
    if-gez v3, :cond_b

    .line 133
    const/16 v3, 0x9

    .line 135
    goto :goto_1

    .line 136
    :cond_b
    move v3, v5

    .line 137
    goto :goto_1

    .line 138
    :cond_c
    const-wide v3, 0x174876e800L

    .line 143
    cmp-long v3, p1, v3

    .line 145
    if-gez v3, :cond_d

    .line 147
    const/16 v3, 0xb

    .line 149
    goto :goto_1

    .line 150
    :cond_d
    const/16 v3, 0xc

    .line 152
    goto :goto_1

    .line 153
    :cond_e
    const-wide v3, 0x38d7ea4c68000L

    .line 158
    cmp-long v3, p1, v3

    .line 160
    if-gez v3, :cond_11

    .line 162
    const-wide v3, 0x9184e72a000L

    .line 167
    cmp-long v3, p1, v3

    .line 169
    if-gez v3, :cond_f

    .line 171
    const/16 v3, 0xd

    .line 173
    goto :goto_1

    .line 174
    :cond_f
    const-wide v3, 0x5af3107a4000L

    .line 179
    cmp-long v3, p1, v3

    .line 181
    if-gez v3, :cond_10

    .line 183
    const/16 v3, 0xe

    .line 185
    goto :goto_1

    .line 186
    :cond_10
    const/16 v3, 0xf

    .line 188
    goto :goto_1

    .line 189
    :cond_11
    const-wide v3, 0x16345785d8a0000L

    .line 194
    cmp-long v3, p1, v3

    .line 196
    if-gez v3, :cond_13

    .line 198
    const-wide v3, 0x2386f26fc10000L

    .line 203
    cmp-long v3, p1, v3

    .line 205
    if-gez v3, :cond_12

    .line 207
    const/16 v3, 0x10

    .line 209
    goto :goto_1

    .line 210
    :cond_12
    const/16 v3, 0x11

    .line 212
    goto :goto_1

    .line 213
    :cond_13
    const-wide v3, 0xde0b6b3a7640000L

    .line 218
    cmp-long v3, p1, v3

    .line 220
    if-gez v3, :cond_14

    .line 222
    const/16 v3, 0x12

    .line 224
    goto :goto_1

    .line 225
    :cond_14
    const/16 v3, 0x13

    .line 227
    :goto_1
    if-eqz v2, :cond_15

    .line 229
    add-int/lit8 v3, v3, 0x1

    .line 231
    :cond_15
    invoke-virtual {p0, v3}, Lokio/l;->g0(I)Lokio/x0;

    .line 234
    move-result-object v4

    .line 235
    iget-object v6, v4, Lokio/x0;->a:[B

    .line 237
    iget v7, v4, Lokio/x0;->c:I

    .line 239
    add-int/2addr v7, v3

    .line 240
    :goto_2
    cmp-long v8, p1, v0

    .line 242
    if-eqz v8, :cond_16

    .line 244
    int-to-long v8, v5

    .line 245
    rem-long v10, p1, v8

    .line 247
    long-to-int v10, v10

    .line 248
    add-int/lit8 v7, v7, -0x1

    .line 250
    invoke-static {}, Lokio/internal/a;->g0()[B

    .line 253
    move-result-object v11

    .line 254
    aget-byte v10, v11, v10

    .line 256
    aput-byte v10, v6, v7

    .line 258
    div-long/2addr p1, v8

    .line 259
    goto :goto_2

    .line 260
    :cond_16
    if-eqz v2, :cond_17

    .line 262
    add-int/lit8 v7, v7, -0x1

    .line 264
    const/16 p1, 0x2d

    .line 266
    aput-byte p1, v6, v7

    .line 268
    :cond_17
    iget p1, v4, Lokio/x0;->c:I

    .line 270
    add-int/2addr p1, v3

    .line 271
    iput p1, v4, Lokio/x0;->c:I

    .line 273
    iget-wide p1, p0, Lokio/l;->b:J

    .line 275
    int-to-long v0, v3

    .line 276
    add-long/2addr p1, v0

    .line 277
    iput-wide p1, p0, Lokio/l;->b:J

    .line 279
    return-object p0
.end method

.method public q1(Lokio/o;J)J
    .locals 11
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "targetBytes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v2, p2, v0

    .line 10
    if-ltz v2, :cond_14

    .line 12
    iget-object v2, p0, Lokio/l;->a:Lokio/x0;

    .line 14
    const-wide/16 v3, -0x1

    .line 16
    if-nez v2, :cond_0

    .line 18
    return-wide v3

    .line 19
    :cond_0
    iget-wide v5, p0, Lokio/l;->b:J

    .line 21
    sub-long v7, v5, p2

    .line 23
    cmp-long v7, v7, p2

    .line 25
    const/4 v8, 0x2

    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v10, 0x1

    .line 28
    if-gez v7, :cond_a

    .line 30
    :goto_0
    cmp-long v0, v5, p2

    .line 32
    if-lez v0, :cond_1

    .line 34
    iget-object v2, v2, Lokio/x0;->g:Lokio/x0;

    .line 36
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    iget v0, v2, Lokio/x0;->c:I

    .line 41
    iget v1, v2, Lokio/x0;->b:I

    .line 43
    sub-int/2addr v0, v1

    .line 44
    int-to-long v0, v0

    .line 45
    sub-long/2addr v5, v0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 50
    move-result v0

    .line 51
    if-ne v0, v8, :cond_5

    .line 53
    invoke-virtual {p1, v9}, Lokio/o;->G(I)B

    .line 56
    move-result v0

    .line 57
    invoke-virtual {p1, v10}, Lokio/o;->G(I)B

    .line 60
    move-result p1

    .line 61
    :goto_1
    iget-wide v7, p0, Lokio/l;->b:J

    .line 63
    cmp-long v1, v5, v7

    .line 65
    if-gez v1, :cond_9

    .line 67
    iget-object v1, v2, Lokio/x0;->a:[B

    .line 69
    iget v7, v2, Lokio/x0;->b:I

    .line 71
    int-to-long v7, v7

    .line 72
    add-long/2addr v7, p2

    .line 73
    sub-long/2addr v7, v5

    .line 74
    long-to-int p2, v7

    .line 75
    iget p3, v2, Lokio/x0;->c:I

    .line 77
    :goto_2
    if-ge p2, p3, :cond_4

    .line 79
    aget-byte v7, v1, p2

    .line 81
    if-eq v7, v0, :cond_3

    .line 83
    if-ne v7, p1, :cond_2

    .line 85
    goto :goto_3

    .line 86
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    :goto_3
    iget p1, v2, Lokio/x0;->b:I

    .line 91
    sub-int/2addr p2, p1

    .line 92
    int-to-long p1, p2

    .line 93
    add-long/2addr p1, v5

    .line 94
    return-wide p1

    .line 95
    :cond_4
    iget p2, v2, Lokio/x0;->c:I

    .line 97
    iget p3, v2, Lokio/x0;->b:I

    .line 99
    sub-int/2addr p2, p3

    .line 100
    int-to-long p2, p2

    .line 101
    add-long/2addr v5, p2

    .line 102
    iget-object v2, v2, Lokio/x0;->f:Lokio/x0;

    .line 104
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 107
    move-wide p2, v5

    .line 108
    goto :goto_1

    .line 109
    :cond_5
    invoke-virtual {p1}, Lokio/o;->F()[B

    .line 112
    move-result-object p1

    .line 113
    :goto_4
    iget-wide v0, p0, Lokio/l;->b:J

    .line 115
    cmp-long v0, v5, v0

    .line 117
    if-gez v0, :cond_9

    .line 119
    iget-object v0, v2, Lokio/x0;->a:[B

    .line 121
    iget v1, v2, Lokio/x0;->b:I

    .line 123
    int-to-long v7, v1

    .line 124
    add-long/2addr v7, p2

    .line 125
    sub-long/2addr v7, v5

    .line 126
    long-to-int p2, v7

    .line 127
    iget p3, v2, Lokio/x0;->c:I

    .line 129
    :goto_5
    if-ge p2, p3, :cond_8

    .line 131
    aget-byte v1, v0, p2

    .line 133
    array-length v7, p1

    .line 134
    move v8, v9

    .line 135
    :goto_6
    if-ge v8, v7, :cond_7

    .line 137
    aget-byte v10, p1, v8

    .line 139
    if-ne v1, v10, :cond_6

    .line 141
    iget p1, v2, Lokio/x0;->b:I

    .line 143
    sub-int/2addr p2, p1

    .line 144
    int-to-long p1, p2

    .line 145
    add-long/2addr p1, v5

    .line 146
    return-wide p1

    .line 147
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 149
    goto :goto_6

    .line 150
    :cond_7
    add-int/lit8 p2, p2, 0x1

    .line 152
    goto :goto_5

    .line 153
    :cond_8
    iget p2, v2, Lokio/x0;->c:I

    .line 155
    iget p3, v2, Lokio/x0;->b:I

    .line 157
    sub-int/2addr p2, p3

    .line 158
    int-to-long p2, p2

    .line 159
    add-long/2addr v5, p2

    .line 160
    iget-object v2, v2, Lokio/x0;->f:Lokio/x0;

    .line 162
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 165
    move-wide p2, v5

    .line 166
    goto :goto_4

    .line 167
    :cond_9
    return-wide v3

    .line 168
    :cond_a
    :goto_7
    iget v5, v2, Lokio/x0;->c:I

    .line 170
    iget v6, v2, Lokio/x0;->b:I

    .line 172
    sub-int/2addr v5, v6

    .line 173
    int-to-long v5, v5

    .line 174
    add-long/2addr v5, v0

    .line 175
    cmp-long v7, v5, p2

    .line 177
    if-gtz v7, :cond_b

    .line 179
    iget-object v2, v2, Lokio/x0;->f:Lokio/x0;

    .line 181
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 184
    move-wide v0, v5

    .line 185
    goto :goto_7

    .line 186
    :cond_b
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 189
    move-result v5

    .line 190
    if-ne v5, v8, :cond_f

    .line 192
    invoke-virtual {p1, v9}, Lokio/o;->G(I)B

    .line 195
    move-result v5

    .line 196
    invoke-virtual {p1, v10}, Lokio/o;->G(I)B

    .line 199
    move-result p1

    .line 200
    :goto_8
    iget-wide v6, p0, Lokio/l;->b:J

    .line 202
    cmp-long v6, v0, v6

    .line 204
    if-gez v6, :cond_13

    .line 206
    iget-object v6, v2, Lokio/x0;->a:[B

    .line 208
    iget v7, v2, Lokio/x0;->b:I

    .line 210
    int-to-long v7, v7

    .line 211
    add-long/2addr v7, p2

    .line 212
    sub-long/2addr v7, v0

    .line 213
    long-to-int p2, v7

    .line 214
    iget p3, v2, Lokio/x0;->c:I

    .line 216
    :goto_9
    if-ge p2, p3, :cond_e

    .line 218
    aget-byte v7, v6, p2

    .line 220
    if-eq v7, v5, :cond_d

    .line 222
    if-ne v7, p1, :cond_c

    .line 224
    goto :goto_a

    .line 225
    :cond_c
    add-int/lit8 p2, p2, 0x1

    .line 227
    goto :goto_9

    .line 228
    :cond_d
    :goto_a
    iget p1, v2, Lokio/x0;->b:I

    .line 230
    sub-int/2addr p2, p1

    .line 231
    int-to-long p1, p2

    .line 232
    add-long/2addr p1, v0

    .line 233
    return-wide p1

    .line 234
    :cond_e
    iget p2, v2, Lokio/x0;->c:I

    .line 236
    iget p3, v2, Lokio/x0;->b:I

    .line 238
    sub-int/2addr p2, p3

    .line 239
    int-to-long p2, p2

    .line 240
    add-long/2addr v0, p2

    .line 241
    iget-object v2, v2, Lokio/x0;->f:Lokio/x0;

    .line 243
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 246
    move-wide p2, v0

    .line 247
    goto :goto_8

    .line 248
    :cond_f
    invoke-virtual {p1}, Lokio/o;->F()[B

    .line 251
    move-result-object p1

    .line 252
    :goto_b
    iget-wide v5, p0, Lokio/l;->b:J

    .line 254
    cmp-long v5, v0, v5

    .line 256
    if-gez v5, :cond_13

    .line 258
    iget-object v5, v2, Lokio/x0;->a:[B

    .line 260
    iget v6, v2, Lokio/x0;->b:I

    .line 262
    int-to-long v6, v6

    .line 263
    add-long/2addr v6, p2

    .line 264
    sub-long/2addr v6, v0

    .line 265
    long-to-int p2, v6

    .line 266
    iget p3, v2, Lokio/x0;->c:I

    .line 268
    :goto_c
    if-ge p2, p3, :cond_12

    .line 270
    aget-byte v6, v5, p2

    .line 272
    array-length v7, p1

    .line 273
    move v8, v9

    .line 274
    :goto_d
    if-ge v8, v7, :cond_11

    .line 276
    aget-byte v10, p1, v8

    .line 278
    if-ne v6, v10, :cond_10

    .line 280
    iget p1, v2, Lokio/x0;->b:I

    .line 282
    sub-int/2addr p2, p1

    .line 283
    int-to-long p1, p2

    .line 284
    add-long/2addr p1, v0

    .line 285
    return-wide p1

    .line 286
    :cond_10
    add-int/lit8 v8, v8, 0x1

    .line 288
    goto :goto_d

    .line 289
    :cond_11
    add-int/lit8 p2, p2, 0x1

    .line 291
    goto :goto_c

    .line 292
    :cond_12
    iget p2, v2, Lokio/x0;->c:I

    .line 294
    iget p3, v2, Lokio/x0;->b:I

    .line 296
    sub-int/2addr p2, p3

    .line 297
    int-to-long p2, p2

    .line 298
    add-long/2addr v0, p2

    .line 299
    iget-object v2, v2, Lokio/x0;->f:Lokio/x0;

    .line 301
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 304
    move-wide p2, v0

    .line 305
    goto :goto_b

    .line 306
    :cond_13
    return-wide v3

    .line 307
    :cond_14
    const-string p1, "fromIndex < 0: "

    .line 309
    invoke-static {p1, p2, p3}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 312
    move-result-object p1

    .line 313
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 315
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 318
    move-result-object p1

    .line 319
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 322
    throw p2
.end method

.method public r0()Ljava/io/InputStream;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lokio/l$b;

    .line 3
    invoke-direct {v0, p0}, Lokio/l$b;-><init>(Lokio/l;)V

    .line 6
    return-object v0
.end method

.method public r1(I)Lokio/l;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x80

    .line 3
    if-ge p1, v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Lokio/l;->p0(I)Lokio/l;

    .line 8
    return-object p0

    .line 9
    :cond_0
    const/16 v1, 0x800

    .line 11
    const/16 v2, 0x3f

    .line 13
    if-ge p1, v1, :cond_1

    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-virtual {p0, v1}, Lokio/l;->g0(I)Lokio/x0;

    .line 19
    move-result-object v3

    .line 20
    iget-object v4, v3, Lokio/x0;->a:[B

    .line 22
    iget v5, v3, Lokio/x0;->c:I

    .line 24
    shr-int/lit8 v6, p1, 0x6

    .line 26
    or-int/lit16 v6, v6, 0xc0

    .line 28
    int-to-byte v6, v6

    .line 29
    aput-byte v6, v4, v5

    .line 31
    add-int/lit8 v6, v5, 0x1

    .line 33
    and-int/2addr p1, v2

    .line 34
    or-int/2addr p1, v0

    .line 35
    int-to-byte p1, p1

    .line 36
    aput-byte p1, v4, v6

    .line 38
    add-int/2addr v5, v1

    .line 39
    iput v5, v3, Lokio/x0;->c:I

    .line 41
    iget-wide v0, p0, Lokio/l;->b:J

    .line 43
    const-wide/16 v2, 0x2

    .line 45
    add-long/2addr v0, v2

    .line 46
    iput-wide v0, p0, Lokio/l;->b:J

    .line 48
    return-object p0

    .line 49
    :cond_1
    const v1, 0xd800

    .line 52
    if-gt v1, p1, :cond_2

    .line 54
    const v1, 0xe000

    .line 57
    if-ge p1, v1, :cond_2

    .line 59
    invoke-virtual {p0, v2}, Lokio/l;->p0(I)Lokio/l;

    .line 62
    return-object p0

    .line 63
    :cond_2
    const/high16 v1, 0x10000

    .line 65
    if-ge p1, v1, :cond_3

    .line 67
    const/4 v1, 0x3

    .line 68
    invoke-virtual {p0, v1}, Lokio/l;->g0(I)Lokio/x0;

    .line 71
    move-result-object v3

    .line 72
    iget-object v4, v3, Lokio/x0;->a:[B

    .line 74
    iget v5, v3, Lokio/x0;->c:I

    .line 76
    shr-int/lit8 v6, p1, 0xc

    .line 78
    or-int/lit16 v6, v6, 0xe0

    .line 80
    int-to-byte v6, v6

    .line 81
    aput-byte v6, v4, v5

    .line 83
    add-int/lit8 v6, v5, 0x1

    .line 85
    shr-int/lit8 v7, p1, 0x6

    .line 87
    and-int/2addr v7, v2

    .line 88
    or-int/2addr v7, v0

    .line 89
    int-to-byte v7, v7

    .line 90
    aput-byte v7, v4, v6

    .line 92
    add-int/lit8 v6, v5, 0x2

    .line 94
    and-int/2addr p1, v2

    .line 95
    or-int/2addr p1, v0

    .line 96
    int-to-byte p1, p1

    .line 97
    aput-byte p1, v4, v6

    .line 99
    add-int/2addr v5, v1

    .line 100
    iput v5, v3, Lokio/x0;->c:I

    .line 102
    iget-wide v0, p0, Lokio/l;->b:J

    .line 104
    const-wide/16 v2, 0x3

    .line 106
    add-long/2addr v0, v2

    .line 107
    iput-wide v0, p0, Lokio/l;->b:J

    .line 109
    return-object p0

    .line 110
    :cond_3
    const v1, 0x10ffff

    .line 113
    if-gt p1, v1, :cond_4

    .line 115
    const/4 v1, 0x4

    .line 116
    invoke-virtual {p0, v1}, Lokio/l;->g0(I)Lokio/x0;

    .line 119
    move-result-object v3

    .line 120
    iget-object v4, v3, Lokio/x0;->a:[B

    .line 122
    iget v5, v3, Lokio/x0;->c:I

    .line 124
    shr-int/lit8 v6, p1, 0x12

    .line 126
    or-int/lit16 v6, v6, 0xf0

    .line 128
    int-to-byte v6, v6

    .line 129
    aput-byte v6, v4, v5

    .line 131
    add-int/lit8 v6, v5, 0x1

    .line 133
    shr-int/lit8 v7, p1, 0xc

    .line 135
    and-int/2addr v7, v2

    .line 136
    or-int/2addr v7, v0

    .line 137
    int-to-byte v7, v7

    .line 138
    aput-byte v7, v4, v6

    .line 140
    add-int/lit8 v6, v5, 0x2

    .line 142
    shr-int/lit8 v7, p1, 0x6

    .line 144
    and-int/2addr v7, v2

    .line 145
    or-int/2addr v7, v0

    .line 146
    int-to-byte v7, v7

    .line 147
    aput-byte v7, v4, v6

    .line 149
    add-int/lit8 v6, v5, 0x3

    .line 151
    and-int/2addr p1, v2

    .line 152
    or-int/2addr p1, v0

    .line 153
    int-to-byte p1, p1

    .line 154
    aput-byte p1, v4, v6

    .line 156
    add-int/2addr v5, v1

    .line 157
    iput v5, v3, Lokio/x0;->c:I

    .line 159
    iget-wide v0, p0, Lokio/l;->b:J

    .line 161
    const-wide/16 v2, 0x4

    .line 163
    add-long/2addr v0, v2

    .line 164
    iput-wide v0, p0, Lokio/l;->b:J

    .line 166
    return-object p0

    .line 167
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 169
    invoke-static {p1}, Lokio/i;->v(I)Ljava/lang/String;

    .line 172
    move-result-object p1

    .line 173
    const-string v1, "Unexpected code point: 0x"

    .line 175
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    move-result-object p1

    .line 179
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 182
    throw v0
.end method

.method public r2()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    sget-object v2, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 5
    invoke-virtual {p0, v0, v1, v2}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public read(Ljava/nio/ByteBuffer;)I
    .locals 6
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    .line 2
    :cond_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v1

    iget v2, v0, Lokio/x0;->c:I

    iget v3, v0, Lokio/x0;->b:I

    sub-int/2addr v2, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 3
    iget-object v2, v0, Lokio/x0;->a:[B

    iget v3, v0, Lokio/x0;->b:I

    invoke-virtual {p1, v2, v3, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 4
    iget p1, v0, Lokio/x0;->b:I

    add-int/2addr p1, v1

    iput p1, v0, Lokio/x0;->b:I

    .line 5
    iget-wide v2, p0, Lokio/l;->b:J

    int-to-long v4, v1

    sub-long/2addr v2, v4

    iput-wide v2, p0, Lokio/l;->b:J

    .line 6
    iget v2, v0, Lokio/x0;->c:I

    if-ne p1, v2, :cond_1

    .line 7
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    move-result-object p1

    iput-object p1, p0, Lokio/l;->a:Lokio/x0;

    .line 8
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    :cond_1
    return v1
.end method

.method public read([B)I
    .locals 2
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 9
    array-length v1, p1

    invoke-virtual {p0, p1, v0, v1}, Lokio/l;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 7
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    array-length v0, p1

    int-to-long v1, v0

    int-to-long v3, p2

    int-to-long v5, p3

    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 11
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    .line 12
    :cond_0
    iget v1, v0, Lokio/x0;->c:I

    iget v2, v0, Lokio/x0;->b:I

    sub-int/2addr v1, v2

    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result p3

    .line 13
    iget-object v1, v0, Lokio/x0;->a:[B

    .line 14
    iget v2, v0, Lokio/x0;->b:I

    add-int v3, v2, p3

    .line 15
    invoke-static {v1, p1, p2, v2, v3}, Lkotlin/collections/ArraysKt;->v0([B[BIII)[B

    .line 16
    iget p1, v0, Lokio/x0;->b:I

    add-int/2addr p1, p3

    iput p1, v0, Lokio/x0;->b:I

    .line 17
    iget-wide v1, p0, Lokio/l;->b:J

    int-to-long v3, p3

    sub-long/2addr v1, v3

    .line 18
    iput-wide v1, p0, Lokio/l;->b:J

    .line 19
    iget p2, v0, Lokio/x0;->c:I

    if-ne p1, p2, :cond_1

    .line 20
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    move-result-object p1

    iput-object p1, p0, Lokio/l;->a:Lokio/x0;

    .line 21
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    :cond_1
    return p3
.end method

.method public readByte()B
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    iget v1, v0, Lokio/x0;->b:I

    .line 16
    iget v2, v0, Lokio/x0;->c:I

    .line 18
    iget-object v3, v0, Lokio/x0;->a:[B

    .line 20
    add-int/lit8 v4, v1, 0x1

    .line 22
    aget-byte v1, v3, v1

    .line 24
    iget-wide v5, p0, Lokio/l;->b:J

    .line 26
    const-wide/16 v7, 0x1

    .line 28
    sub-long/2addr v5, v7

    .line 29
    iput-wide v5, p0, Lokio/l;->b:J

    .line 31
    if-ne v4, v2, :cond_0

    .line 33
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 36
    move-result-object v2

    .line 37
    iput-object v2, p0, Lokio/l;->a:Lokio/x0;

    .line 39
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 42
    return v1

    .line 43
    :cond_0
    iput v4, v0, Lokio/x0;->b:I

    .line 45
    return v1

    .line 46
    :cond_1
    new-instance v0, Ljava/io/EOFException;

    .line 48
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 51
    throw v0
.end method

.method public readFully([B)V
    .locals 3
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    array-length v1, p1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    array-length v1, p1

    .line 11
    sub-int/2addr v1, v0

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lokio/l;->read([BII)I

    .line 15
    move-result v1

    .line 16
    const/4 v2, -0x1

    .line 17
    if-eq v1, v2, :cond_0

    .line 19
    add-int/2addr v0, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 23
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 26
    throw p1

    .line 27
    :cond_1
    return-void
.end method

.method public readInt()I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x4

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-ltz v0, :cond_2

    .line 9
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    iget v1, v0, Lokio/x0;->b:I

    .line 16
    iget v4, v0, Lokio/x0;->c:I

    .line 18
    sub-int v5, v4, v1

    .line 20
    int-to-long v5, v5

    .line 21
    cmp-long v5, v5, v2

    .line 23
    if-gez v5, :cond_0

    .line 25
    invoke-virtual {p0}, Lokio/l;->readByte()B

    .line 28
    move-result v0

    .line 29
    and-int/lit16 v0, v0, 0xff

    .line 31
    shl-int/lit8 v0, v0, 0x18

    .line 33
    invoke-virtual {p0}, Lokio/l;->readByte()B

    .line 36
    move-result v1

    .line 37
    and-int/lit16 v1, v1, 0xff

    .line 39
    shl-int/lit8 v1, v1, 0x10

    .line 41
    or-int/2addr v0, v1

    .line 42
    invoke-virtual {p0}, Lokio/l;->readByte()B

    .line 45
    move-result v1

    .line 46
    and-int/lit16 v1, v1, 0xff

    .line 48
    shl-int/lit8 v1, v1, 0x8

    .line 50
    or-int/2addr v0, v1

    .line 51
    invoke-virtual {p0}, Lokio/l;->readByte()B

    .line 54
    move-result v1

    .line 55
    and-int/lit16 v1, v1, 0xff

    .line 57
    or-int/2addr v0, v1

    .line 58
    return v0

    .line 59
    :cond_0
    iget-object v5, v0, Lokio/x0;->a:[B

    .line 61
    add-int/lit8 v6, v1, 0x1

    .line 63
    aget-byte v7, v5, v1

    .line 65
    and-int/lit16 v7, v7, 0xff

    .line 67
    shl-int/lit8 v7, v7, 0x18

    .line 69
    add-int/lit8 v8, v1, 0x2

    .line 71
    aget-byte v6, v5, v6

    .line 73
    and-int/lit16 v6, v6, 0xff

    .line 75
    shl-int/lit8 v6, v6, 0x10

    .line 77
    or-int/2addr v6, v7

    .line 78
    add-int/lit8 v7, v1, 0x3

    .line 80
    aget-byte v8, v5, v8

    .line 82
    and-int/lit16 v8, v8, 0xff

    .line 84
    shl-int/lit8 v8, v8, 0x8

    .line 86
    or-int/2addr v6, v8

    .line 87
    add-int/lit8 v1, v1, 0x4

    .line 89
    aget-byte v5, v5, v7

    .line 91
    and-int/lit16 v5, v5, 0xff

    .line 93
    or-int/2addr v5, v6

    .line 94
    iget-wide v6, p0, Lokio/l;->b:J

    .line 96
    sub-long/2addr v6, v2

    .line 97
    iput-wide v6, p0, Lokio/l;->b:J

    .line 99
    if-ne v1, v4, :cond_1

    .line 101
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 104
    move-result-object v1

    .line 105
    iput-object v1, p0, Lokio/l;->a:Lokio/x0;

    .line 107
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 110
    return v5

    .line 111
    :cond_1
    iput v1, v0, Lokio/x0;->b:I

    .line 113
    return v5

    .line 114
    :cond_2
    new-instance v0, Ljava/io/EOFException;

    .line 116
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 119
    throw v0
.end method

.method public readLong()J
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x8

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-ltz v0, :cond_2

    .line 9
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    iget v1, v0, Lokio/x0;->b:I

    .line 16
    iget v4, v0, Lokio/x0;->c:I

    .line 18
    sub-int v5, v4, v1

    .line 20
    int-to-long v5, v5

    .line 21
    cmp-long v5, v5, v2

    .line 23
    const/16 v6, 0x20

    .line 25
    if-gez v5, :cond_0

    .line 27
    invoke-virtual {p0}, Lokio/l;->readInt()I

    .line 30
    move-result v0

    .line 31
    int-to-long v0, v0

    .line 32
    const-wide v2, 0xffffffffL

    .line 37
    and-long/2addr v0, v2

    .line 38
    shl-long/2addr v0, v6

    .line 39
    invoke-virtual {p0}, Lokio/l;->readInt()I

    .line 42
    move-result v4

    .line 43
    int-to-long v4, v4

    .line 44
    and-long/2addr v2, v4

    .line 45
    or-long/2addr v0, v2

    .line 46
    return-wide v0

    .line 47
    :cond_0
    iget-object v5, v0, Lokio/x0;->a:[B

    .line 49
    add-int/lit8 v7, v1, 0x1

    .line 51
    aget-byte v8, v5, v1

    .line 53
    int-to-long v8, v8

    .line 54
    const-wide/16 v10, 0xff

    .line 56
    and-long/2addr v8, v10

    .line 57
    const/16 v12, 0x38

    .line 59
    shl-long/2addr v8, v12

    .line 60
    add-int/lit8 v12, v1, 0x2

    .line 62
    aget-byte v7, v5, v7

    .line 64
    int-to-long v13, v7

    .line 65
    and-long/2addr v13, v10

    .line 66
    const/16 v7, 0x30

    .line 68
    shl-long/2addr v13, v7

    .line 69
    or-long v7, v8, v13

    .line 71
    add-int/lit8 v9, v1, 0x3

    .line 73
    aget-byte v12, v5, v12

    .line 75
    int-to-long v12, v12

    .line 76
    and-long/2addr v12, v10

    .line 77
    const/16 v14, 0x28

    .line 79
    shl-long/2addr v12, v14

    .line 80
    or-long/2addr v7, v12

    .line 81
    add-int/lit8 v12, v1, 0x4

    .line 83
    aget-byte v9, v5, v9

    .line 85
    int-to-long v13, v9

    .line 86
    and-long/2addr v13, v10

    .line 87
    shl-long/2addr v13, v6

    .line 88
    or-long v6, v7, v13

    .line 90
    add-int/lit8 v8, v1, 0x5

    .line 92
    aget-byte v9, v5, v12

    .line 94
    int-to-long v12, v9

    .line 95
    and-long/2addr v12, v10

    .line 96
    const/16 v9, 0x18

    .line 98
    shl-long/2addr v12, v9

    .line 99
    or-long/2addr v6, v12

    .line 100
    add-int/lit8 v9, v1, 0x6

    .line 102
    aget-byte v8, v5, v8

    .line 104
    int-to-long v12, v8

    .line 105
    and-long/2addr v12, v10

    .line 106
    const/16 v8, 0x10

    .line 108
    shl-long/2addr v12, v8

    .line 109
    or-long/2addr v6, v12

    .line 110
    add-int/lit8 v8, v1, 0x7

    .line 112
    aget-byte v9, v5, v9

    .line 114
    int-to-long v12, v9

    .line 115
    and-long/2addr v12, v10

    .line 116
    const/16 v9, 0x8

    .line 118
    shl-long/2addr v12, v9

    .line 119
    or-long/2addr v6, v12

    .line 120
    add-int/2addr v1, v9

    .line 121
    aget-byte v5, v5, v8

    .line 123
    int-to-long v8, v5

    .line 124
    and-long/2addr v8, v10

    .line 125
    or-long v5, v6, v8

    .line 127
    iget-wide v7, p0, Lokio/l;->b:J

    .line 129
    sub-long/2addr v7, v2

    .line 130
    iput-wide v7, p0, Lokio/l;->b:J

    .line 132
    if-ne v1, v4, :cond_1

    .line 134
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 137
    move-result-object v1

    .line 138
    iput-object v1, p0, Lokio/l;->a:Lokio/x0;

    .line 140
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 143
    return-wide v5

    .line 144
    :cond_1
    iput v1, v0, Lokio/x0;->b:I

    .line 146
    return-wide v5

    .line 147
    :cond_2
    new-instance v0, Ljava/io/EOFException;

    .line 149
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 152
    throw v0
.end method

.method public readShort()S
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v2, 0x2

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-ltz v0, :cond_2

    .line 9
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    iget v1, v0, Lokio/x0;->b:I

    .line 16
    iget v4, v0, Lokio/x0;->c:I

    .line 18
    sub-int v5, v4, v1

    .line 20
    const/4 v6, 0x2

    .line 21
    if-ge v5, v6, :cond_0

    .line 23
    invoke-virtual {p0}, Lokio/l;->readByte()B

    .line 26
    move-result v0

    .line 27
    and-int/lit16 v0, v0, 0xff

    .line 29
    shl-int/lit8 v0, v0, 0x8

    .line 31
    invoke-virtual {p0}, Lokio/l;->readByte()B

    .line 34
    move-result v1

    .line 35
    and-int/lit16 v1, v1, 0xff

    .line 37
    or-int/2addr v0, v1

    .line 38
    int-to-short v0, v0

    .line 39
    return v0

    .line 40
    :cond_0
    iget-object v5, v0, Lokio/x0;->a:[B

    .line 42
    add-int/lit8 v7, v1, 0x1

    .line 44
    aget-byte v8, v5, v1

    .line 46
    and-int/lit16 v8, v8, 0xff

    .line 48
    shl-int/lit8 v8, v8, 0x8

    .line 50
    add-int/2addr v1, v6

    .line 51
    aget-byte v5, v5, v7

    .line 53
    and-int/lit16 v5, v5, 0xff

    .line 55
    or-int/2addr v5, v8

    .line 56
    iget-wide v6, p0, Lokio/l;->b:J

    .line 58
    sub-long/2addr v6, v2

    .line 59
    iput-wide v6, p0, Lokio/l;->b:J

    .line 61
    if-ne v1, v4, :cond_1

    .line 63
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 66
    move-result-object v1

    .line 67
    iput-object v1, p0, Lokio/l;->a:Lokio/x0;

    .line 69
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iput v1, v0, Lokio/x0;->b:I

    .line 75
    :goto_0
    int-to-short v0, v5

    .line 76
    return v0

    .line 77
    :cond_2
    new-instance v0, Ljava/io/EOFException;

    .line 79
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 82
    throw v0
.end method

.method public request(J)Z
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    cmp-long p1, v0, p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public bridge synthetic s1(J)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lokio/l;->q0(J)Lokio/l;

    .line 4
    return-object p0
.end method

.method public bridge synthetic s4(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lokio/l;->S0(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/l;

    .line 4
    return-object p0
.end method

.method public final size()J
    .locals 2
    .annotation build Lkotlin/jvm/JvmName;
        name = "size"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    return-wide v0
.end method

.method public skip(J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-lez v0, :cond_2

    .line 7
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget v1, v0, Lokio/x0;->c:I

    .line 13
    iget v2, v0, Lokio/x0;->b:I

    .line 15
    sub-int/2addr v1, v2

    .line 16
    int-to-long v1, v1

    .line 17
    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 20
    move-result-wide v1

    .line 21
    long-to-int v1, v1

    .line 22
    iget-wide v2, p0, Lokio/l;->b:J

    .line 24
    int-to-long v4, v1

    .line 25
    sub-long/2addr v2, v4

    .line 26
    iput-wide v2, p0, Lokio/l;->b:J

    .line 28
    sub-long/2addr p1, v4

    .line 29
    iget v2, v0, Lokio/x0;->b:I

    .line 31
    add-int/2addr v2, v1

    .line 32
    iput v2, v0, Lokio/x0;->b:I

    .line 34
    iget v1, v0, Lokio/x0;->c:I

    .line 36
    if-ne v2, v1, :cond_0

    .line 38
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 41
    move-result-object v1

    .line 42
    iput-object v1, p0, Lokio/l;->a:Lokio/x0;

    .line 44
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    new-instance p1, Ljava/io/EOFException;

    .line 50
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 53
    throw p1

    .line 54
    :cond_2
    return-void
.end method

.method public t0(J)Lokio/l;
    .locals 12
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/16 p1, 0x30

    .line 9
    invoke-virtual {p0, p1}, Lokio/l;->p0(I)Lokio/l;

    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    ushr-long v1, p1, v0

    .line 16
    or-long/2addr v1, p1

    .line 17
    const/4 v3, 0x2

    .line 18
    ushr-long v4, v1, v3

    .line 20
    or-long/2addr v1, v4

    .line 21
    const/4 v4, 0x4

    .line 22
    ushr-long v5, v1, v4

    .line 24
    or-long/2addr v1, v5

    .line 25
    const/16 v5, 0x8

    .line 27
    ushr-long v6, v1, v5

    .line 29
    or-long/2addr v1, v6

    .line 30
    const/16 v6, 0x10

    .line 32
    ushr-long v7, v1, v6

    .line 34
    or-long/2addr v1, v7

    .line 35
    const/16 v7, 0x20

    .line 37
    ushr-long v8, v1, v7

    .line 39
    or-long/2addr v1, v8

    .line 40
    ushr-long v8, v1, v0

    .line 42
    const-wide v10, 0x5555555555555555L    # 1.1945305291614955E103

    .line 47
    and-long/2addr v8, v10

    .line 48
    sub-long/2addr v1, v8

    .line 49
    ushr-long v8, v1, v3

    .line 51
    const-wide v10, 0x3333333333333333L    # 4.667261458395856E-62

    .line 56
    and-long/2addr v8, v10

    .line 57
    and-long/2addr v1, v10

    .line 58
    add-long/2addr v8, v1

    .line 59
    ushr-long v1, v8, v4

    .line 61
    add-long/2addr v1, v8

    .line 62
    const-wide v8, 0xf0f0f0f0f0f0f0fL    # 3.815736827118017E-236

    .line 67
    and-long/2addr v1, v8

    .line 68
    ushr-long v8, v1, v5

    .line 70
    add-long/2addr v1, v8

    .line 71
    ushr-long v5, v1, v6

    .line 73
    add-long/2addr v1, v5

    .line 74
    const-wide/16 v5, 0x3f

    .line 76
    and-long v8, v1, v5

    .line 78
    ushr-long/2addr v1, v7

    .line 79
    and-long/2addr v1, v5

    .line 80
    add-long/2addr v8, v1

    .line 81
    const/4 v1, 0x3

    .line 82
    int-to-long v1, v1

    .line 83
    add-long/2addr v8, v1

    .line 84
    int-to-long v1, v4

    .line 85
    div-long/2addr v8, v1

    .line 86
    long-to-int v1, v8

    .line 87
    invoke-virtual {p0, v1}, Lokio/l;->g0(I)Lokio/x0;

    .line 90
    move-result-object v2

    .line 91
    iget-object v3, v2, Lokio/x0;->a:[B

    .line 93
    iget v5, v2, Lokio/x0;->c:I

    .line 95
    add-int v6, v5, v1

    .line 97
    sub-int/2addr v6, v0

    .line 98
    :goto_0
    if-lt v6, v5, :cond_1

    .line 100
    invoke-static {}, Lokio/internal/a;->g0()[B

    .line 103
    move-result-object v0

    .line 104
    const-wide/16 v7, 0xf

    .line 106
    and-long/2addr v7, p1

    .line 107
    long-to-int v7, v7

    .line 108
    aget-byte v0, v0, v7

    .line 110
    aput-byte v0, v3, v6

    .line 112
    ushr-long/2addr p1, v4

    .line 113
    add-int/lit8 v6, v6, -0x1

    .line 115
    goto :goto_0

    .line 116
    :cond_1
    iget p1, v2, Lokio/x0;->c:I

    .line 118
    add-int/2addr p1, v1

    .line 119
    iput p1, v2, Lokio/x0;->c:I

    .line 121
    iget-wide p1, p0, Lokio/l;->b:J

    .line 123
    int-to-long v0, v1

    .line 124
    add-long/2addr p1, v0

    .line 125
    iput-wide p1, p0, Lokio/l;->b:J

    .line 127
    return-object p0
.end method

.method public t1(B)J
    .locals 6

    .prologue
    .line 1
    const-wide/16 v2, 0x0

    .line 3
    const-wide v4, 0x7fffffffffffffffL

    .line 8
    move-object v0, p0

    .line 9
    move v1, p1

    .line 10
    invoke-virtual/range {v0 .. v5}, Lokio/l;->U2(BJJ)J

    .line 13
    move-result-wide v1

    .line 14
    return-wide v1
.end method

.method public t2(JLjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 6
    .param p3    # Ljava/nio/charset/Charset;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "charset"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v0, p1, v0

    .line 10
    if-ltz v0, :cond_4

    .line 12
    const-wide/32 v1, 0x7fffffff

    .line 15
    cmp-long v1, p1, v1

    .line 17
    if-gtz v1, :cond_4

    .line 19
    iget-wide v1, p0, Lokio/l;->b:J

    .line 21
    cmp-long v1, v1, p1

    .line 23
    if-ltz v1, :cond_3

    .line 25
    if-nez v0, :cond_0

    .line 27
    const-string p1, ""

    .line 29
    return-object p1

    .line 30
    :cond_0
    iget-object v0, p0, Lokio/l;->a:Lokio/x0;

    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    iget v1, v0, Lokio/x0;->b:I

    .line 37
    int-to-long v2, v1

    .line 38
    add-long/2addr v2, p1

    .line 39
    iget v4, v0, Lokio/x0;->c:I

    .line 41
    int-to-long v4, v4

    .line 42
    cmp-long v2, v2, v4

    .line 44
    if-lez v2, :cond_1

    .line 46
    new-instance v0, Ljava/lang/String;

    .line 48
    invoke-virtual {p0, p1, p2}, Lokio/l;->y3(J)[B

    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1, p3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 55
    return-object v0

    .line 56
    :cond_1
    new-instance v2, Ljava/lang/String;

    .line 58
    iget-object v3, v0, Lokio/x0;->a:[B

    .line 60
    long-to-int v4, p1

    .line 61
    invoke-direct {v2, v3, v1, v4, p3}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 64
    iget p3, v0, Lokio/x0;->b:I

    .line 66
    add-int/2addr p3, v4

    .line 67
    iput p3, v0, Lokio/x0;->b:I

    .line 69
    iget-wide v3, p0, Lokio/l;->b:J

    .line 71
    sub-long/2addr v3, p1

    .line 72
    iput-wide v3, p0, Lokio/l;->b:J

    .line 74
    iget p1, v0, Lokio/x0;->c:I

    .line 76
    if-ne p3, p1, :cond_2

    .line 78
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lokio/l;->a:Lokio/x0;

    .line 84
    invoke-static {v0}, Lokio/y0;->d(Lokio/x0;)V

    .line 87
    :cond_2
    return-object v2

    .line 88
    :cond_3
    new-instance p1, Ljava/io/EOFException;

    .line 90
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 93
    throw p1

    .line 94
    :cond_4
    const-string p3, "byteCount: "

    .line 96
    invoke-static {p3, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 99
    move-result-object p1

    .line 100
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 102
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 105
    move-result-object p1

    .line 106
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    throw p2
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/l;->e0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokio/o;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public v()Lokio/l;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public v0(I)Lokio/l;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lokio/l;->g0(I)Lokio/x0;

    .line 5
    move-result-object v1

    .line 6
    iget-object v2, v1, Lokio/x0;->a:[B

    .line 8
    iget v3, v1, Lokio/x0;->c:I

    .line 10
    add-int/lit8 v4, v3, 0x1

    .line 12
    ushr-int/lit8 v5, p1, 0x18

    .line 14
    and-int/lit16 v5, v5, 0xff

    .line 16
    int-to-byte v5, v5

    .line 17
    aput-byte v5, v2, v3

    .line 19
    add-int/lit8 v5, v3, 0x2

    .line 21
    ushr-int/lit8 v6, p1, 0x10

    .line 23
    and-int/lit16 v6, v6, 0xff

    .line 25
    int-to-byte v6, v6

    .line 26
    aput-byte v6, v2, v4

    .line 28
    add-int/lit8 v4, v3, 0x3

    .line 30
    ushr-int/lit8 v6, p1, 0x8

    .line 32
    and-int/lit16 v6, v6, 0xff

    .line 34
    int-to-byte v6, v6

    .line 35
    aput-byte v6, v2, v5

    .line 37
    add-int/2addr v3, v0

    .line 38
    and-int/lit16 p1, p1, 0xff

    .line 40
    int-to-byte p1, p1

    .line 41
    aput-byte p1, v2, v4

    .line 43
    iput v3, v1, Lokio/x0;->c:I

    .line 45
    iget-wide v0, p0, Lokio/l;->b:J

    .line 47
    const-wide/16 v2, 0x4

    .line 49
    add-long/2addr v0, v2

    .line 50
    iput-wide v0, p0, Lokio/l;->b:J

    .line 52
    return-object p0
.end method

.method public v1(J)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v2(Lokio/o;)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->k0(Lokio/o;)Lokio/l;

    .line 4
    return-object p0
.end method

.method public v3()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    invoke-virtual {p0, v0, v1}, Lokio/l;->a3(J)Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public w0(I)Lokio/l;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lokio/i;->o(I)I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lokio/l;->v0(I)Lokio/l;

    .line 8
    return-object p0
.end method

.method public w3(JLokio/o;II)Z
    .locals 6
    .param p3    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "bytes"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v0, p1, v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-ltz v0, :cond_3

    .line 13
    if-ltz p4, :cond_3

    .line 15
    if-ltz p5, :cond_3

    .line 17
    iget-wide v2, p0, Lokio/l;->b:J

    .line 19
    sub-long/2addr v2, p1

    .line 20
    int-to-long v4, p5

    .line 21
    cmp-long v0, v2, v4

    .line 23
    if-ltz v0, :cond_3

    .line 25
    invoke-virtual {p3}, Lokio/o;->s()I

    .line 28
    move-result v0

    .line 29
    sub-int/2addr v0, p4

    .line 30
    if-ge v0, p5, :cond_0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    move v0, v1

    .line 34
    :goto_0
    if-ge v0, p5, :cond_2

    .line 36
    int-to-long v2, v0

    .line 37
    add-long/2addr v2, p1

    .line 38
    invoke-virtual {p0, v2, v3}, Lokio/l;->y(J)B

    .line 41
    move-result v2

    .line 42
    add-int v3, p4, v0

    .line 44
    invoke-virtual {p3, v3}, Lokio/o;->G(I)B

    .line 47
    move-result v3

    .line 48
    if-eq v2, v3, :cond_1

    .line 50
    return v1

    .line 51
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const/4 p1, 0x1

    .line 55
    return p1

    .line 56
    :cond_3
    :goto_1
    return v1
.end method

.method public write(Ljava/nio/ByteBuffer;)I
    .locals 6
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    move v1, v0

    :goto_0
    if-lez v1, :cond_0

    const/4 v2, 0x1

    .line 4
    invoke-virtual {p0, v2}, Lokio/l;->g0(I)Lokio/x0;

    move-result-object v2

    .line 5
    iget v3, v2, Lokio/x0;->c:I

    rsub-int v3, v3, 0x2000

    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    .line 6
    iget-object v4, v2, Lokio/x0;->a:[B

    iget v5, v2, Lokio/x0;->c:I

    invoke-virtual {p1, v4, v5, v3}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    sub-int/2addr v1, v3

    .line 7
    iget v4, v2, Lokio/x0;->c:I

    add-int/2addr v4, v3

    iput v4, v2, Lokio/x0;->c:I

    goto :goto_0

    .line 8
    :cond_0
    iget-wide v1, p0, Lokio/l;->b:J

    int-to-long v3, v0

    add-long/2addr v1, v3

    iput-wide v1, p0, Lokio/l;->b:J

    return v0
.end method

.method public bridge synthetic write([B)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->n0([B)Lokio/l;

    return-object p0
.end method

.method public bridge synthetic write([BII)Lokio/m;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lokio/l;->o0([BII)Lokio/l;

    return-object p0
.end method

.method public bridge synthetic writeByte(I)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->p0(I)Lokio/l;

    .line 4
    return-object p0
.end method

.method public bridge synthetic writeInt(I)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->v0(I)Lokio/l;

    .line 4
    return-object p0
.end method

.method public bridge synthetic writeLong(J)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lokio/l;->H0(J)Lokio/l;

    .line 4
    return-object p0
.end method

.method public bridge synthetic writeShort(I)Lokio/m;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/l;->M0(I)Lokio/l;

    .line 4
    return-object p0
.end method

.method public x()Lokio/l;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public x2(Lokio/a1;)J
    .locals 4
    .param p1    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v0, p0, Lokio/l;->b:J

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    cmp-long v2, v0, v2

    .line 12
    if-lez v2, :cond_0

    .line 14
    invoke-interface {p1, p0, v0, v1}, Lokio/a1;->m3(Lokio/l;J)V

    .line 17
    :cond_0
    return-wide v0
.end method

.method public final y(J)B
    .locals 7
    .annotation build Lkotlin/jvm/JvmName;
        name = "getByte"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l;->b:J

    .line 3
    const-wide/16 v4, 0x1

    .line 5
    move-wide v2, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lokio/i;->e(JJJ)V

    .line 9
    iget-object p1, p0, Lokio/l;->a:Lokio/x0;

    .line 11
    if-eqz p1, :cond_3

    .line 13
    iget-wide v0, p0, Lokio/l;->b:J

    .line 15
    sub-long v4, v0, v2

    .line 17
    cmp-long p2, v4, v2

    .line 19
    if-gez p2, :cond_1

    .line 21
    :goto_0
    cmp-long p2, v0, v2

    .line 23
    if-lez p2, :cond_0

    .line 25
    iget-object p1, p1, Lokio/x0;->g:Lokio/x0;

    .line 27
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 30
    iget p2, p1, Lokio/x0;->c:I

    .line 32
    iget v4, p1, Lokio/x0;->b:I

    .line 34
    sub-int/2addr p2, v4

    .line 35
    int-to-long v4, p2

    .line 36
    sub-long/2addr v0, v4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p2, p1, Lokio/x0;->a:[B

    .line 40
    iget p1, p1, Lokio/x0;->b:I

    .line 42
    int-to-long v4, p1

    .line 43
    add-long/2addr v4, v2

    .line 44
    sub-long/2addr v4, v0

    .line 45
    long-to-int p1, v4

    .line 46
    aget-byte p1, p2, p1

    .line 48
    return p1

    .line 49
    :cond_1
    const-wide/16 v0, 0x0

    .line 51
    :goto_1
    iget p2, p1, Lokio/x0;->c:I

    .line 53
    iget v4, p1, Lokio/x0;->b:I

    .line 55
    sub-int/2addr p2, v4

    .line 56
    int-to-long v5, p2

    .line 57
    add-long/2addr v5, v0

    .line 58
    cmp-long p2, v5, v2

    .line 60
    if-gtz p2, :cond_2

    .line 62
    iget-object p1, p1, Lokio/x0;->f:Lokio/x0;

    .line 64
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 67
    move-wide v0, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    iget-object p1, p1, Lokio/x0;->a:[B

    .line 71
    int-to-long v4, v4

    .line 72
    add-long/2addr v4, v2

    .line 73
    sub-long/2addr v4, v0

    .line 74
    long-to-int p2, v4

    .line 75
    aget-byte p1, p1, p2

    .line 77
    return p1

    .line 78
    :cond_3
    const/4 p1, 0x0

    .line 79
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 82
    throw p1
.end method

.method public y0(Lokio/o;J)J
    .locals 20
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p2

    .line 5
    const-string v3, "bytes"

    .line 7
    move-object/from16 v4, p1

    .line 9
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-virtual {v4}, Lokio/o;->s()I

    .line 15
    move-result v3

    .line 16
    if-lez v3, :cond_b

    .line 18
    const-wide/16 v5, 0x0

    .line 20
    cmp-long v3, v1, v5

    .line 22
    if-ltz v3, :cond_a

    .line 24
    iget-object v3, v0, Lokio/l;->a:Lokio/x0;

    .line 26
    const-wide/16 v7, -0x1

    .line 28
    if-nez v3, :cond_0

    .line 30
    return-wide v7

    .line 31
    :cond_0
    iget-wide v9, v0, Lokio/l;->b:J

    .line 33
    sub-long v11, v9, v1

    .line 35
    cmp-long v11, v11, v1

    .line 37
    const/4 v14, 0x0

    .line 38
    const/4 v15, 0x1

    .line 39
    if-gez v11, :cond_5

    .line 41
    :goto_0
    cmp-long v5, v9, v1

    .line 43
    if-lez v5, :cond_1

    .line 45
    iget-object v3, v3, Lokio/x0;->g:Lokio/x0;

    .line 47
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 50
    iget v5, v3, Lokio/x0;->c:I

    .line 52
    iget v6, v3, Lokio/x0;->b:I

    .line 54
    sub-int/2addr v5, v6

    .line 55
    int-to-long v5, v5

    .line 56
    sub-long/2addr v9, v5

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {v4}, Lokio/o;->F()[B

    .line 61
    move-result-object v5

    .line 62
    aget-byte v6, v5, v14

    .line 64
    invoke-virtual {v4}, Lokio/o;->s()I

    .line 67
    move-result v4

    .line 68
    move-wide/from16 v16, v7

    .line 70
    iget-wide v7, v0, Lokio/l;->b:J

    .line 72
    const-wide/16 v18, 0x1

    .line 74
    int-to-long v12, v4

    .line 75
    sub-long/2addr v7, v12

    .line 76
    add-long v7, v7, v18

    .line 78
    :goto_1
    cmp-long v11, v9, v7

    .line 80
    if-gez v11, :cond_4

    .line 82
    iget-object v11, v3, Lokio/x0;->a:[B

    .line 84
    iget v12, v3, Lokio/x0;->c:I

    .line 86
    iget v13, v3, Lokio/x0;->b:I

    .line 88
    int-to-long v13, v13

    .line 89
    add-long/2addr v13, v7

    .line 90
    sub-long/2addr v13, v9

    .line 91
    move-wide/from16 p1, v1

    .line 93
    int-to-long v1, v12

    .line 94
    invoke-static {v1, v2, v13, v14}, Ljava/lang/Math;->min(JJ)J

    .line 97
    move-result-wide v1

    .line 98
    long-to-int v1, v1

    .line 99
    iget v2, v3, Lokio/x0;->b:I

    .line 101
    int-to-long v12, v2

    .line 102
    add-long v12, v12, p1

    .line 104
    sub-long/2addr v12, v9

    .line 105
    long-to-int v2, v12

    .line 106
    :goto_2
    if-ge v2, v1, :cond_3

    .line 108
    aget-byte v12, v11, v2

    .line 110
    if-ne v12, v6, :cond_2

    .line 112
    add-int/lit8 v12, v2, 0x1

    .line 114
    invoke-static {v3, v12, v5, v15, v4}, Lokio/internal/a;->i0(Lokio/x0;I[BII)Z

    .line 117
    move-result v12

    .line 118
    if-eqz v12, :cond_2

    .line 120
    iget v1, v3, Lokio/x0;->b:I

    .line 122
    sub-int/2addr v2, v1

    .line 123
    int-to-long v1, v2

    .line 124
    add-long/2addr v1, v9

    .line 125
    return-wide v1

    .line 126
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 128
    goto :goto_2

    .line 129
    :cond_3
    iget v1, v3, Lokio/x0;->c:I

    .line 131
    iget v2, v3, Lokio/x0;->b:I

    .line 133
    sub-int/2addr v1, v2

    .line 134
    int-to-long v1, v1

    .line 135
    add-long/2addr v9, v1

    .line 136
    iget-object v3, v3, Lokio/x0;->f:Lokio/x0;

    .line 138
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 141
    move-wide v1, v9

    .line 142
    goto :goto_1

    .line 143
    :cond_4
    return-wide v16

    .line 144
    :cond_5
    move-wide/from16 v16, v7

    .line 146
    const-wide/16 v18, 0x1

    .line 148
    :goto_3
    iget v7, v3, Lokio/x0;->c:I

    .line 150
    iget v8, v3, Lokio/x0;->b:I

    .line 152
    sub-int/2addr v7, v8

    .line 153
    int-to-long v7, v7

    .line 154
    add-long/2addr v7, v5

    .line 155
    cmp-long v9, v7, v1

    .line 157
    if-gtz v9, :cond_6

    .line 159
    iget-object v3, v3, Lokio/x0;->f:Lokio/x0;

    .line 161
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 164
    move-wide v5, v7

    .line 165
    goto :goto_3

    .line 166
    :cond_6
    invoke-virtual {v4}, Lokio/o;->F()[B

    .line 169
    move-result-object v7

    .line 170
    aget-byte v8, v7, v14

    .line 172
    invoke-virtual {v4}, Lokio/o;->s()I

    .line 175
    move-result v4

    .line 176
    iget-wide v9, v0, Lokio/l;->b:J

    .line 178
    int-to-long v11, v4

    .line 179
    sub-long/2addr v9, v11

    .line 180
    add-long v9, v9, v18

    .line 182
    :goto_4
    cmp-long v11, v5, v9

    .line 184
    if-gez v11, :cond_9

    .line 186
    iget-object v11, v3, Lokio/x0;->a:[B

    .line 188
    iget v12, v3, Lokio/x0;->c:I

    .line 190
    iget v13, v3, Lokio/x0;->b:I

    .line 192
    int-to-long v13, v13

    .line 193
    add-long/2addr v13, v9

    .line 194
    sub-long/2addr v13, v5

    .line 195
    move-wide/from16 p1, v1

    .line 197
    int-to-long v0, v12

    .line 198
    invoke-static {v0, v1, v13, v14}, Ljava/lang/Math;->min(JJ)J

    .line 201
    move-result-wide v0

    .line 202
    long-to-int v0, v0

    .line 203
    iget v1, v3, Lokio/x0;->b:I

    .line 205
    int-to-long v1, v1

    .line 206
    add-long v1, v1, p1

    .line 208
    sub-long/2addr v1, v5

    .line 209
    long-to-int v1, v1

    .line 210
    :goto_5
    if-ge v1, v0, :cond_8

    .line 212
    aget-byte v2, v11, v1

    .line 214
    if-ne v2, v8, :cond_7

    .line 216
    add-int/lit8 v2, v1, 0x1

    .line 218
    invoke-static {v3, v2, v7, v15, v4}, Lokio/internal/a;->i0(Lokio/x0;I[BII)Z

    .line 221
    move-result v2

    .line 222
    if-eqz v2, :cond_7

    .line 224
    iget v0, v3, Lokio/x0;->b:I

    .line 226
    sub-int/2addr v1, v0

    .line 227
    int-to-long v0, v1

    .line 228
    add-long/2addr v0, v5

    .line 229
    return-wide v0

    .line 230
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 232
    goto :goto_5

    .line 233
    :cond_8
    iget v0, v3, Lokio/x0;->c:I

    .line 235
    iget v1, v3, Lokio/x0;->b:I

    .line 237
    sub-int/2addr v0, v1

    .line 238
    int-to-long v0, v0

    .line 239
    add-long/2addr v5, v0

    .line 240
    iget-object v3, v3, Lokio/x0;->f:Lokio/x0;

    .line 242
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 245
    move-object/from16 v0, p0

    .line 247
    move-wide v1, v5

    .line 248
    goto :goto_4

    .line 249
    :cond_9
    return-wide v16

    .line 250
    :cond_a
    const-string v0, "fromIndex < 0: "

    .line 252
    invoke-static {v0, v1, v2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 255
    move-result-object v0

    .line 256
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 258
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 261
    move-result-object v0

    .line 262
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 265
    throw v1

    .line 266
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 268
    const-string v1, "bytes is empty"

    .line 270
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 273
    throw v0
.end method

.method public y3(J)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_1

    .line 7
    const-wide/32 v0, 0x7fffffff

    .line 10
    cmp-long v0, p1, v0

    .line 12
    if-gtz v0, :cond_1

    .line 14
    iget-wide v0, p0, Lokio/l;->b:J

    .line 16
    cmp-long v0, v0, p1

    .line 18
    if-ltz v0, :cond_0

    .line 20
    long-to-int p1, p1

    .line 21
    new-array p1, p1, [B

    .line 23
    invoke-virtual {p0, p1}, Lokio/l;->readFully([B)V

    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 29
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 32
    throw p1

    .line 33
    :cond_1
    const-string v0, "byteCount: "

    .line 35
    invoke-static {v0, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p2
.end method

.method public z4()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/l;->readInt()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lokio/i;->o(I)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method
