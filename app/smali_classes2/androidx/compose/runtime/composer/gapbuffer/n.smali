.class public final Landroidx/compose/runtime/composer/gapbuffer/n;
.super Landroidx/compose/runtime/u7;
.source "SlotTable.kt"

# interfaces
.implements Landroidx/compose/runtime/tooling/j;
.implements Ljava/lang/Iterable;
.implements Lkotlin/jvm/internal/markers/KMappedMarker;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/runtime/u7;",
        "Landroidx/compose/runtime/tooling/j;",
        "Ljava/lang/Iterable<",
        "Landroidx/compose/runtime/tooling/q;",
        ">;",
        "Lkotlin/jvm/internal/markers/KMappedMarker;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 10 ObjectList.kt\nandroidx/collection/ObjectList\n+ 11 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,4244:1\n207#1,4:4249\n212#1,3:4254\n191#1,7:4309\n207#1,4:4316\n212#1,3:4326\n207#1,4:4381\n212#1,3:4386\n207#1,4:4406\n212#1,3:4417\n207#1,4:4420\n212#1,3:4425\n26#2,4:4245\n33#2:4304\n1#3:4253\n1#3:4257\n1#3:4325\n1#3:4329\n1#3:4370\n1#3:4385\n1#3:4416\n1#3:4424\n1#3:4430\n1395#4,4:4258\n1395#4,4:4262\n1395#4,4:4266\n1395#4,4:4280\n1395#4,4:4284\n1395#4,4:4292\n1395#4,4:4296\n1395#4,4:4300\n1395#4,4:4509\n34#5,4:4270\n34#5,4:4288\n34#5,4:4305\n49#5,4:4332\n49#5,4:4336\n34#5,4:4343\n34#5,4:4347\n34#5,4:4352\n34#5,4:4356\n49#5,4:4376\n49#5,4:4443\n49#5,4:4447\n49#5,4:4451\n49#5,4:4457\n49#5,4:4461\n49#5,4:4465\n49#5,4:4472\n49#5,4:4478\n49#5,4:4483\n49#5,4:4487\n49#5,4:4493\n34#5,4:4500\n34#5,4:4504\n4100#6,6:4274\n3976#6:4330\n4024#6:4331\n826#6,2:4428\n4004#6:4431\n4010#6:4432\n3967#6:4433\n3976#6:4434\n3950#6:4435\n3944#6:4436\n3947#6:4437\n3959#6:4438\n4055#6:4439\n4055#6:4440\n4055#6:4441\n4024#6:4442\n4055#6:4455\n4055#6:4456\n3944#6:4469\n3950#6:4470\n3959#6:4471\n3944#6:4476\n3947#6:4477\n4010#6:4482\n3986#6:4491\n3976#6:4492\n4055#6:4513\n35#7,5:4320\n35#7,3:4340\n39#7:4351\n35#7,3:4373\n39#7:4380\n35#7,3:4497\n39#7:4508\n11546#8,9:4360\n13472#8:4369\n13473#8:4371\n11555#8:4372\n29#9,8:4389\n37#9:4403\n287#10,6:4397\n287#10,6:4410\n919#11,2:4404\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n181#1:4249,4\n181#1:4254,3\n387#1:4309,7\n425#1:4316,4\n425#1:4326,3\n625#1:4381,4\n625#1:4386,3\n643#1:4406,4\n643#1:4417,3\n687#1:4420,4\n687#1:4425,3\n152#1:4245,4\n309#1:4304\n181#1:4253\n425#1:4325\n595#1:4370\n625#1:4385\n643#1:4416\n687#1:4424\n235#1:4258,4\n236#1:4262,4\n253#1:4266,4\n260#1:4280,4\n271#1:4284,4\n288#1:4292,4\n289#1:4296,4\n306#1:4300,4\n659#1:4509,4\n254#1:4270,4\n272#1:4288,4\n335#1:4305,4\n539#1:4332,4\n546#1:4336,4\n555#1:4343,4\n558#1:4347,4\n579#1:4352,4\n580#1:4356,4\n598#1:4376,4\n480#1:4443,4\n485#1:4447,4\n488#1:4451,4\n494#1:4457,4\n497#1:4461,4\n499#1:4465,4\n504#1:4472,4\n508#1:4478,4\n517#1:4483,4\n522#1:4487,4\n527#1:4493,4\n567#1:4500,4\n568#1:4504,4\n255#1:4274,6\n445#1:4330\n464#1:4331\n691#1:4428,2\n732#1:4431\n737#1:4432\n740#1:4433\n743#1:4434\n749#1:4435\n756#1:4436\n757#1:4437\n759#1:4438\n804#1:4439\n805#1:4440\n811#1:4441\n479#1:4442\n492#1:4455\n493#1:4456\n501#1:4469\n502#1:4470\n503#1:4471\n507#1:4476\n508#1:4477\n515#1:4482\n526#1:4491\n527#1:4492\n733#1:4513\n427#1:4320,5\n553#1:4340,3\n553#1:4351\n596#1:4373,3\n596#1:4380\n564#1:4497,3\n564#1:4508\n595#1:4360,9\n595#1:4369\n595#1:4371\n595#1:4372\n639#1:4389,8\n639#1:4403\n639#1:4397,6\n662#1:4410,6\n639#1:4404,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010(\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008 \u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u0008\u0012\u0004\u0012\u00020\u00040\u0003B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000c\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0006J\'\u0010\u0015\u001a\u00020\u0007*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0017H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0017H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u0015\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0017H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0019J\u0015\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0017H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u0019J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008 \u0010!J9\u0010)\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\"2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110$\u00a2\u0006\u000c\u0008%\u0012\u0008\u0008&\u0012\u0004\u0008\u0008(\'\u0012\u0004\u0012\u00028\u00000#H\u0086\u0008\u00a2\u0006\u0004\u0008)\u0010*J9\u0010-\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\"2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110+\u00a2\u0006\u000c\u0008%\u0012\u0008\u0008&\u0012\u0004\u0008\u0008(,\u0012\u0004\u0012\u00028\u00000#H\u0086\u0008\u00a2\u0006\u0004\u0008-\u0010*J\r\u0010.\u001a\u00020$\u00a2\u0006\u0004\u0008.\u0010/J\r\u00100\u001a\u00020+\u00a2\u0006\u0004\u00080\u00101J\u0015\u00102\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u00082\u0010\u000bJ\u0015\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020\t\u00a2\u0006\u0004\u00084\u00105J\u0015\u00107\u001a\u0002062\u0006\u00103\u001a\u00020\t\u00a2\u0006\u0004\u00087\u00108J\u001f\u0010:\u001a\u0002062\u0006\u0010\u000c\u001a\u00020\u00072\u0006\u00103\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u001f\u0010>\u001a\u0002062\u0006\u0010<\u001a\u0002092\u0006\u0010=\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008>\u0010?J?\u0010D\u001a\u00020\u00102\u0006\u0010\'\u001a\u00020$2&\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`BH\u0000\u00a2\u0006\u0004\u0008D\u0010EJ\u008f\u0001\u0010S\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00072\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I2\u0006\u0010L\u001a\u00020\u00072\u0016\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\t0Mj\u0008\u0012\u0004\u0012\u00020\t`N2&\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`B2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010PH\u0000\u00a2\u0006\u0004\u0008S\u0010TJ\u0087\u0001\u0010U\u001a\u00020\u00102\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00072\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I2\u0006\u0010L\u001a\u00020\u00072\u0016\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\t0Mj\u0008\u0012\u0004\u0012\u00020\t`N2&\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`B2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010PH\u0000\u00a2\u0006\u0004\u0008U\u0010VJ\u001f\u0010X\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00172\u0006\u0010W\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010[\u001a\u0002062\u0006\u0010Z\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008[\u0010\\J\r\u0010]\u001a\u000206\u00a2\u0006\u0004\u0008]\u0010^J\u0017\u0010_\u001a\u0004\u0018\u00010A2\u0006\u0010\u000c\u001a\u00020\u0007\u00a2\u0006\u0004\u0008_\u0010`J\u000f\u0010a\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008a\u0010\u0006J\u0017\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0\u0003H\u0016\u00a2\u0006\u0004\u0008b\u0010cJ\u000f\u0010d\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008d\u0010\u0006J\u000f\u0010e\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008e\u0010\u0006J\u0017\u0010f\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008f\u0010!J\u000f\u0010g\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008g\u0010\u0006J5\u0010o\u001a\u000e\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020n0m2\n\u0010i\u001a\u0006\u0012\u0002\u0008\u00030h2\u000c\u0010l\u001a\u0008\u0012\u0004\u0012\u00020k0jH\u0016\u00a2\u0006\u0004\u0008o\u0010pJ\u001f\u0010r\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010q\u001a\u00020nH\u0016\u00a2\u0006\u0004\u0008r\u0010sJ\u000f\u0010t\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008t\u0010\u0006J\u000f\u0010v\u001a\u00020uH\u0016\u00a2\u0006\u0004\u0008v\u0010wJ\u001f\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0\u00172\u0006\u0010\u000c\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008x\u0010YJ!\u0010z\u001a\u0004\u0018\u00010J2\u0006\u0010\u000c\u001a\u00020\u00072\u0006\u0010y\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008z\u0010{J\u0016\u0010}\u001a\u0008\u0012\u0004\u0012\u00020\u00040|H\u0096\u0002\u00a2\u0006\u0004\u0008}\u0010~J\u001c\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u007f\u001a\u00020JH\u0016\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001R)\u0010G\u001a\u00020F2\u0007\u0010\u0082\u0001\u001a\u00020F8\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u0083\u0001\u0010\u0084\u0001\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001R(\u0010H\u001a\u00020\u00072\u0007\u0010\u0082\u0001\u001a\u00020\u00078\u0006@BX\u0086\u000e\u00a2\u0006\u000f\n\u0005\u0008\u0087\u0001\u0010:\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001R9\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I2\u000f\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I8\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u008a\u0001\u0010\u008b\u0001\u001a\u0006\u0008\u008c\u0001\u0010\u008d\u0001R(\u0010L\u001a\u00020\u00072\u0007\u0010\u0082\u0001\u001a\u00020\u00078\u0006@BX\u0086\u000e\u00a2\u0006\u000f\n\u0005\u0008\u008e\u0001\u0010:\u001a\u0006\u0008\u008f\u0001\u0010\u0089\u0001R\u0018\u0010\u0091\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0090\u0001\u0010:R\u001c\u0010\u0095\u0001\u001a\u00070Jj\u0003`\u0092\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0001\u0010\u0094\u0001R(\u0010,\u001a\u0002062\u0007\u0010\u0082\u0001\u001a\u0002068\u0000@BX\u0080\u000e\u00a2\u0006\u000f\n\u0006\u0008\u0096\u0001\u0010\u0097\u0001\u001a\u0005\u0008\u0098\u0001\u0010^R(\u0010\u009d\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0005\u0008\u0099\u0001\u0010:\u001a\u0006\u0008\u009a\u0001\u0010\u0089\u0001\"\u0006\u0008\u009b\u0001\u0010\u009c\u0001R8\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\t0Mj\u0008\u0012\u0004\u0012\u00020\t`N8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u009e\u0001\u0010\u009f\u0001\u001a\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\"\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001RH\u0010C\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u00010@j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020A\u0018\u0001`B8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001\u001a\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001\"\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001R0\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0080\u0001\u0010\u00aa\u0001\u001a\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001\"\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001R\u0016\u0010\u00af\u0001\u001a\u0002068VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00af\u0001\u0010^R\u001c\u0010\u00b1\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00b0\u0001\u0010c\u00a8\u0006\u00b2\u0001"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "Landroidx/compose/runtime/u7;",
        "Landroidx/compose/runtime/tooling/j;",
        "",
        "Landroidx/compose/runtime/tooling/q;",
        "<init>",
        "()V",
        "",
        "index",
        "Landroidx/compose/runtime/composer/gapbuffer/e;",
        "T0",
        "(I)Landroidx/compose/runtime/composer/gapbuffer/e;",
        "group",
        "Landroidx/compose/runtime/m6;",
        "p0",
        "(I)Landroidx/compose/runtime/m6;",
        "",
        "U0",
        "Ljava/lang/StringBuilder;",
        "Lkotlin/text/StringBuilder;",
        "level",
        "j0",
        "(Ljava/lang/StringBuilder;II)I",
        "",
        "B0",
        "()Ljava/util/List;",
        "C0",
        "G0",
        "i0",
        "z0",
        "Le0/e;",
        "rememberManager",
        "s",
        "(Le0/e;)V",
        "T",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/composer/gapbuffer/l;",
        "Lkotlin/ParameterName;",
        "name",
        "reader",
        "block",
        "I0",
        "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Landroidx/compose/runtime/composer/gapbuffer/q;",
        "writer",
        "Y0",
        "D0",
        "()Landroidx/compose/runtime/composer/gapbuffer/l;",
        "E0",
        "()Landroidx/compose/runtime/composer/gapbuffer/q;",
        "Y",
        "anchor",
        "a0",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;)I",
        "",
        "F0",
        "(Landroidx/compose/runtime/composer/gapbuffer/e;)Z",
        "Landroidx/compose/runtime/g;",
        "I",
        "(ILandroidx/compose/runtime/g;)Z",
        "parent",
        "child",
        "J",
        "(Landroidx/compose/runtime/g;Landroidx/compose/runtime/g;)Z",
        "Ljava/util/HashMap;",
        "Landroidx/compose/runtime/composer/gapbuffer/g;",
        "Lkotlin/collections/HashMap;",
        "sourceInformationMap",
        "c0",
        "(Landroidx/compose/runtime/composer/gapbuffer/l;Ljava/util/HashMap;)V",
        "",
        "groups",
        "groupsSize",
        "",
        "",
        "slots",
        "slotsSize",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "anchors",
        "Landroidx/collection/a2;",
        "Landroidx/collection/b2;",
        "calledByMap",
        "e0",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/a2;)V",
        "N0",
        "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/a2;)V",
        "target",
        "O",
        "(I)Ljava/util/List;",
        "scope",
        "Q",
        "(Landroidx/compose/runtime/m6;)Z",
        "h0",
        "()Z",
        "S0",
        "(I)Landroidx/compose/runtime/composer/gapbuffer/g;",
        "U",
        "G",
        "()Ljava/lang/Iterable;",
        "t",
        "w",
        "x",
        "B",
        "Landroidx/compose/runtime/h;",
        "applier",
        "Landroidx/collection/z2;",
        "Landroidx/compose/runtime/v4;",
        "references",
        "Landroidx/collection/h3;",
        "Landroidx/compose/runtime/u4;",
        "F",
        "(Landroidx/compose/runtime/h;Landroidx/collection/z2;)Landroidx/collection/h3;",
        "state",
        "E",
        "(Le0/e;Landroidx/compose/runtime/u4;)V",
        "M",
        "",
        "S",
        "()Ljava/lang/String;",
        "Q0",
        "slotIndex",
        "P0",
        "(II)Ljava/lang/Object;",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "identityToFind",
        "l",
        "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;",
        "value",
        "b",
        "[I",
        "s0",
        "()[I",
        "c",
        "u0",
        "()I",
        "d",
        "[Ljava/lang/Object;",
        "v0",
        "()[Ljava/lang/Object;",
        "e",
        "q",
        "f",
        "readers",
        "Landroidx/compose/runtime/platform/SynchronizedObject;",
        "g",
        "Ljava/lang/Object;",
        "lock",
        "h",
        "Z",
        "y0",
        "i",
        "x0",
        "O0",
        "(I)V",
        "version",
        "j",
        "Ljava/util/ArrayList;",
        "q0",
        "()Ljava/util/ArrayList;",
        "J0",
        "(Ljava/util/ArrayList;)V",
        "k",
        "Ljava/util/HashMap;",
        "w0",
        "()Ljava/util/HashMap;",
        "M0",
        "(Ljava/util/HashMap;)V",
        "Landroidx/collection/a2;",
        "r0",
        "()Landroidx/collection/a2;",
        "L0",
        "(Landroidx/collection/a2;)V",
        "isEmpty",
        "n",
        "compositionGroups",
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
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 10 ObjectList.kt\nandroidx/collection/ObjectList\n+ 11 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,4244:1\n207#1,4:4249\n212#1,3:4254\n191#1,7:4309\n207#1,4:4316\n212#1,3:4326\n207#1,4:4381\n212#1,3:4386\n207#1,4:4406\n212#1,3:4417\n207#1,4:4420\n212#1,3:4425\n26#2,4:4245\n33#2:4304\n1#3:4253\n1#3:4257\n1#3:4325\n1#3:4329\n1#3:4370\n1#3:4385\n1#3:4416\n1#3:4424\n1#3:4430\n1395#4,4:4258\n1395#4,4:4262\n1395#4,4:4266\n1395#4,4:4280\n1395#4,4:4284\n1395#4,4:4292\n1395#4,4:4296\n1395#4,4:4300\n1395#4,4:4509\n34#5,4:4270\n34#5,4:4288\n34#5,4:4305\n49#5,4:4332\n49#5,4:4336\n34#5,4:4343\n34#5,4:4347\n34#5,4:4352\n34#5,4:4356\n49#5,4:4376\n49#5,4:4443\n49#5,4:4447\n49#5,4:4451\n49#5,4:4457\n49#5,4:4461\n49#5,4:4465\n49#5,4:4472\n49#5,4:4478\n49#5,4:4483\n49#5,4:4487\n49#5,4:4493\n34#5,4:4500\n34#5,4:4504\n4100#6,6:4274\n3976#6:4330\n4024#6:4331\n826#6,2:4428\n4004#6:4431\n4010#6:4432\n3967#6:4433\n3976#6:4434\n3950#6:4435\n3944#6:4436\n3947#6:4437\n3959#6:4438\n4055#6:4439\n4055#6:4440\n4055#6:4441\n4024#6:4442\n4055#6:4455\n4055#6:4456\n3944#6:4469\n3950#6:4470\n3959#6:4471\n3944#6:4476\n3947#6:4477\n4010#6:4482\n3986#6:4491\n3976#6:4492\n4055#6:4513\n35#7,5:4320\n35#7,3:4340\n39#7:4351\n35#7,3:4373\n39#7:4380\n35#7,3:4497\n39#7:4508\n11546#8,9:4360\n13472#8:4369\n13473#8:4371\n11555#8:4372\n29#9,8:4389\n37#9:4403\n287#10,6:4397\n287#10,6:4410\n919#11,2:4404\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n181#1:4249,4\n181#1:4254,3\n387#1:4309,7\n425#1:4316,4\n425#1:4326,3\n625#1:4381,4\n625#1:4386,3\n643#1:4406,4\n643#1:4417,3\n687#1:4420,4\n687#1:4425,3\n152#1:4245,4\n309#1:4304\n181#1:4253\n425#1:4325\n595#1:4370\n625#1:4385\n643#1:4416\n687#1:4424\n235#1:4258,4\n236#1:4262,4\n253#1:4266,4\n260#1:4280,4\n271#1:4284,4\n288#1:4292,4\n289#1:4296,4\n306#1:4300,4\n659#1:4509,4\n254#1:4270,4\n272#1:4288,4\n335#1:4305,4\n539#1:4332,4\n546#1:4336,4\n555#1:4343,4\n558#1:4347,4\n579#1:4352,4\n580#1:4356,4\n598#1:4376,4\n480#1:4443,4\n485#1:4447,4\n488#1:4451,4\n494#1:4457,4\n497#1:4461,4\n499#1:4465,4\n504#1:4472,4\n508#1:4478,4\n517#1:4483,4\n522#1:4487,4\n527#1:4493,4\n567#1:4500,4\n568#1:4504,4\n255#1:4274,6\n445#1:4330\n464#1:4331\n691#1:4428,2\n732#1:4431\n737#1:4432\n740#1:4433\n743#1:4434\n749#1:4435\n756#1:4436\n757#1:4437\n759#1:4438\n804#1:4439\n805#1:4440\n811#1:4441\n479#1:4442\n492#1:4455\n493#1:4456\n501#1:4469\n502#1:4470\n503#1:4471\n507#1:4476\n508#1:4477\n515#1:4482\n526#1:4491\n527#1:4492\n733#1:4513\n427#1:4320,5\n553#1:4340,3\n553#1:4351\n596#1:4373,3\n596#1:4380\n564#1:4497,3\n564#1:4508\n595#1:4360,9\n595#1:4369\n595#1:4371\n595#1:4372\n639#1:4389,8\n639#1:4403\n639#1:4397,6\n662#1:4410,6\n639#1:4404,2\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I = 0x8


# instance fields
.field private b:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:I

.field private d:[Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:I

.field private f:I

.field private final g:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Z

.field private i:I

.field private j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Ljava/util/HashMap;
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

.field private l:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/collection/b2;",
            ">;"
        }
    .end annotation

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
    invoke-direct {p0}, Landroidx/compose/runtime/u7;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v1, v0, [I

    .line 7
    iput-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 9
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 13
    new-instance v0, Ljava/lang/Object;

    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->g:Ljava/lang/Object;

    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 27
    return-void
.end method

.method private static final A0(Landroidx/compose/runtime/composer/gapbuffer/l;Landroidx/collection/b2;Ljava/util/List;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/gapbuffer/l;",
            "Landroidx/collection/b2;",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;",
            "Lkotlin/jvm/internal/Ref$BooleanRef;",
            "Landroidx/compose/runtime/composer/gapbuffer/n;",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/m6;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->p()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroidx/collection/s0;->d(I)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_3

    .line 11
    const/4 p1, -0x3

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eq v0, p1, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p0, v1, p1, v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->b(Landroidx/compose/runtime/composer/gapbuffer/l;IILjava/lang/Object;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    :cond_0
    iget-boolean p1, p3, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 26
    if-eqz p1, :cond_2

    .line 28
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->m()I

    .line 31
    move-result p1

    .line 32
    invoke-direct {p4, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->p0(I)Landroidx/compose/runtime/m6;

    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_1

    .line 38
    invoke-interface {p5, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    invoke-virtual {p1}, Landroidx/compose/runtime/m6;->i()Landroidx/compose/runtime/g;

    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_2

    .line 47
    invoke-static {p1}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/e;->b()I

    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->m()I

    .line 58
    move-result p2

    .line 59
    if-ne p1, p2, :cond_2

    .line 61
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->z()I

    .line 64
    move-result p1

    .line 65
    invoke-direct {p4, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->p0(I)Landroidx/compose/runtime/m6;

    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_2

    .line 71
    invoke-interface {p5, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    iput-boolean v1, p3, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 77
    invoke-interface {p5}, Ljava/util/List;->clear()V

    .line 80
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->c0()I

    .line 83
    return-void

    .line 84
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->f0()V

    .line 87
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->P()Z

    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_4

    .line 93
    invoke-static/range {p0 .. p5}, Landroidx/compose/runtime/composer/gapbuffer/n;->A0(Landroidx/compose/runtime/composer/gapbuffer/l;Landroidx/collection/b2;Ljava/util/List;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/List;)V

    .line 96
    goto :goto_1

    .line 97
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/l;->h()V

    .line 100
    return-void
.end method

.method private final B0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 5
    mul-int/lit8 v1, v1, 0x5

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->k([II)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private final C0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 5
    mul-int/lit8 v1, v1, 0x5

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->m([II)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private final G0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 5
    mul-int/lit8 v1, v1, 0x5

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->o([II)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private final T0(I)Landroidx/compose/runtime/composer/gapbuffer/e;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "use active SlotWriter to crate an anchor for location instead"

    .line 7
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 10
    :cond_0
    if-ltz p1, :cond_1

    .line 12
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 14
    if-ge p1, v0, :cond_1

    .line 16
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 18
    invoke-static {v1, p1, v0}, Landroidx/compose/runtime/composer/gapbuffer/p;->e(Ljava/util/ArrayList;II)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method private final U0()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    array-length v2, v0

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v4, v2, :cond_2

    .line 13
    aget-object v5, v0, v4

    .line 15
    instance-of v6, v5, Landroidx/compose/runtime/m6;

    .line 17
    if-eqz v6, :cond_0

    .line 19
    check-cast v5, Landroidx/compose/runtime/m6;

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v5, 0x0

    .line 23
    :goto_1
    if-eqz v5, :cond_1

    .line 25
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 28
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 34
    move-result v0

    .line 35
    :goto_2
    if-ge v3, v0, :cond_4

    .line 37
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroidx/compose/runtime/m6;

    .line 43
    invoke-virtual {v2}, Landroidx/compose/runtime/m6;->i()Landroidx/compose/runtime/g;

    .line 46
    move-result-object v4

    .line 47
    if-eqz v4, :cond_3

    .line 49
    invoke-static {v4}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {p0, v4}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 56
    move-result v5

    .line 57
    invoke-virtual {p0, v5}, Landroidx/compose/runtime/composer/gapbuffer/n;->Q0(I)Ljava/util/List;

    .line 60
    move-result-object v5

    .line 61
    invoke-interface {v5, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_3

    .line 67
    iget-object v5, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 69
    invoke-static {v5, v2}, Lkotlin/collections/ArraysKt;->ag([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 72
    move-result v5

    .line 73
    new-instance v6, Ljava/lang/StringBuilder;

    .line 75
    const-string v7, "Misaligned anchor "

    .line 77
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    const-string v4, " in scope "

    .line 85
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    const-string v2, " encountered, scope found at "

    .line 93
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    move-result-object v2

    .line 103
    invoke-static {v2}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 106
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_4
    return-void
.end method

.method private static final W0(Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/runtime/composer/gapbuffer/n;II)I
    .locals 11

    .prologue
    .line 1
    iget v0, p0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 5
    iput v1, p0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 7
    iget-object v2, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 9
    mul-int/lit8 v3, v0, 0x5

    .line 11
    add-int/lit8 v4, v3, 0x2

    .line 13
    aget v2, v2, v4

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x1

    .line 17
    if-ne v2, p2, :cond_0

    .line 19
    move v6, v5

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v6, v4

    .line 22
    :goto_0
    if-nez v6, :cond_1

    .line 24
    const-string v6, "Invalid parent index detected at "

    .line 26
    const-string v7, ", expected parent index to be "

    .line 28
    const-string v8, " found "

    .line 30
    invoke-static {v6, v0, v7, p2, v8}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object v2

    .line 41
    invoke-static {v2}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 44
    :cond_1
    iget-object v2, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 46
    invoke-static {v2, v0}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 49
    move-result v2

    .line 50
    add-int/2addr v2, v0

    .line 51
    iget v6, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 53
    if-gt v2, v6, :cond_2

    .line 55
    move v6, v5

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move v6, v4

    .line 58
    :goto_1
    if-nez v6, :cond_3

    .line 60
    new-instance v6, Ljava/lang/StringBuilder;

    .line 62
    const-string v7, "A group extends past the end of the table at "

    .line 64
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object v6

    .line 74
    invoke-static {v6}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 77
    :cond_3
    if-gt v2, p3, :cond_4

    .line 79
    move p3, v5

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move p3, v4

    .line 82
    :goto_2
    if-nez p3, :cond_5

    .line 84
    new-instance p3, Ljava/lang/StringBuilder;

    .line 86
    const-string v6, "A group extends past its parent group at "

    .line 88
    invoke-direct {p3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    move-result-object p3

    .line 98
    invoke-static {p3}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 101
    :cond_5
    iget-object p3, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 103
    add-int/lit8 v6, v3, 0x4

    .line 105
    aget v7, p3, v6

    .line 107
    iget v8, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 109
    sub-int/2addr v8, v5

    .line 110
    if-lt v0, v8, :cond_6

    .line 112
    iget p3, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->e:I

    .line 114
    goto :goto_3

    .line 115
    :cond_6
    mul-int/lit8 v1, v1, 0x5

    .line 117
    add-int/lit8 v1, v1, 0x4

    .line 119
    aget p3, p3, v1

    .line 121
    :goto_3
    iget-object v1, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 123
    array-length v1, v1

    .line 124
    if-gt p3, v1, :cond_7

    .line 126
    move v1, v5

    .line 127
    goto :goto_4

    .line 128
    :cond_7
    move v1, v4

    .line 129
    :goto_4
    if-nez v1, :cond_8

    .line 131
    new-instance v1, Ljava/lang/StringBuilder;

    .line 133
    const-string v8, "Slots for "

    .line 135
    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    const-string v8, " extend past the end of the slot table"

    .line 143
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    move-result-object v1

    .line 150
    invoke-static {v1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 153
    :cond_8
    if-gt v7, p3, :cond_9

    .line 155
    move v1, v5

    .line 156
    goto :goto_5

    .line 157
    :cond_9
    move v1, v4

    .line 158
    :goto_5
    if-nez v1, :cond_a

    .line 160
    new-instance v1, Ljava/lang/StringBuilder;

    .line 162
    const-string v8, "Invalid data anchor at "

    .line 164
    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 167
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 170
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    move-result-object v1

    .line 174
    invoke-static {v1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 177
    :cond_a
    iget-object v1, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 179
    invoke-static {v1, v0}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 182
    move-result v1

    .line 183
    if-gt v1, p3, :cond_b

    .line 185
    move v1, v5

    .line 186
    goto :goto_6

    .line 187
    :cond_b
    move v1, v4

    .line 188
    :goto_6
    if-nez v1, :cond_c

    .line 190
    new-instance v1, Ljava/lang/StringBuilder;

    .line 192
    const-string v8, "Slots start out of range at "

    .line 194
    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 200
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    move-result-object v1

    .line 204
    invoke-static {v1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 207
    :cond_c
    iget-object v1, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 209
    add-int/2addr v3, v5

    .line 210
    aget v1, v1, v3

    .line 212
    const/high16 v8, 0x40000000    # 2.0f

    .line 214
    and-int v9, v1, v8

    .line 216
    if-eqz v9, :cond_d

    .line 218
    move v9, v5

    .line 219
    goto :goto_7

    .line 220
    :cond_d
    move v9, v4

    .line 221
    :goto_7
    const/high16 v10, 0x20000000

    .line 223
    and-int/2addr v10, v1

    .line 224
    if-eqz v10, :cond_e

    .line 226
    move v10, v5

    .line 227
    goto :goto_8

    .line 228
    :cond_e
    move v10, v4

    .line 229
    :goto_8
    add-int/2addr v9, v10

    .line 230
    const/high16 v10, 0x10000000

    .line 232
    and-int/2addr v1, v10

    .line 233
    if-eqz v1, :cond_f

    .line 235
    move v1, v5

    .line 236
    goto :goto_9

    .line 237
    :cond_f
    move v1, v4

    .line 238
    :goto_9
    add-int/2addr v9, v1

    .line 239
    sub-int/2addr p3, v7

    .line 240
    if-lt p3, v9, :cond_10

    .line 242
    move p3, v5

    .line 243
    goto :goto_a

    .line 244
    :cond_10
    move p3, v4

    .line 245
    :goto_a
    if-nez p3, :cond_11

    .line 247
    new-instance p3, Ljava/lang/StringBuilder;

    .line 249
    const-string v1, "Not enough slots added for group "

    .line 251
    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 254
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 257
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    move-result-object p3

    .line 261
    invoke-static {p3}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 264
    :cond_11
    iget-object p3, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 266
    aget v1, p3, v3

    .line 268
    and-int/2addr v1, v8

    .line 269
    if-eqz v1, :cond_12

    .line 271
    move v1, v5

    .line 272
    goto :goto_b

    .line 273
    :cond_12
    move v1, v4

    .line 274
    :goto_b
    if-eqz v1, :cond_14

    .line 276
    iget-object v7, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 278
    aget p3, p3, v6

    .line 280
    aget-object p3, v7, p3

    .line 282
    if-eqz p3, :cond_13

    .line 284
    goto :goto_c

    .line 285
    :cond_13
    move p3, v4

    .line 286
    goto :goto_d

    .line 287
    :cond_14
    :goto_c
    move p3, v5

    .line 288
    :goto_d
    if-nez p3, :cond_15

    .line 290
    new-instance p3, Ljava/lang/StringBuilder;

    .line 292
    const-string v6, "No node recorded for a node group at "

    .line 294
    invoke-direct {p3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 297
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 300
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    move-result-object p3

    .line 304
    invoke-static {p3}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 307
    :cond_15
    move p3, v4

    .line 308
    :goto_e
    iget v6, p0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 310
    if-ge v6, v2, :cond_16

    .line 312
    invoke-static {p0, p1, v0, v2}, Landroidx/compose/runtime/composer/gapbuffer/n;->W0(Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/runtime/composer/gapbuffer/n;II)I

    .line 315
    move-result v6

    .line 316
    add-int/2addr p3, v6

    .line 317
    goto :goto_e

    .line 318
    :cond_16
    iget-object v2, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 320
    aget v6, v2, v3

    .line 322
    const v7, 0x3ffffff

    .line 325
    and-int/2addr v6, v7

    .line 326
    invoke-static {v2, v0}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 329
    move-result v2

    .line 330
    if-ne v6, p3, :cond_17

    .line 332
    move v7, v5

    .line 333
    goto :goto_f

    .line 334
    :cond_17
    move v7, v4

    .line 335
    :goto_f
    const-string v8, ", received "

    .line 337
    const-string v9, ", expected "

    .line 339
    if-nez v7, :cond_18

    .line 341
    const-string v7, "Incorrect node count detected at "

    .line 343
    invoke-static {v7, v0, v9, v6, v8}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    move-result-object v6

    .line 347
    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 350
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    move-result-object v6

    .line 354
    invoke-static {v6}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 357
    :cond_18
    iget p0, p0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 359
    sub-int/2addr p0, v0

    .line 360
    if-ne v2, p0, :cond_19

    .line 362
    move v6, v5

    .line 363
    goto :goto_10

    .line 364
    :cond_19
    move v6, v4

    .line 365
    :goto_10
    if-nez v6, :cond_1a

    .line 367
    const-string v6, "Incorrect slot count detected at "

    .line 369
    invoke-static {v6, v0, v9, v2, v8}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    move-result-object v2

    .line 373
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 376
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 379
    move-result-object p0

    .line 380
    invoke-static {p0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 383
    :cond_1a
    iget-object p0, p1, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 385
    aget p1, p0, v3

    .line 387
    const/high16 v2, 0xc000000

    .line 389
    and-int/2addr p1, v2

    .line 390
    if-eqz p1, :cond_1d

    .line 392
    if-lez v0, :cond_1b

    .line 394
    mul-int/lit8 p1, p2, 0x5

    .line 396
    add-int/2addr p1, v5

    .line 397
    aget p0, p0, p1

    .line 399
    const/high16 p1, 0x4000000

    .line 401
    and-int/2addr p0, p1

    .line 402
    if-eqz p0, :cond_1c

    .line 404
    :cond_1b
    move v4, v5

    .line 405
    :cond_1c
    if-nez v4, :cond_1d

    .line 407
    new-instance p0, Ljava/lang/StringBuilder;

    .line 409
    const-string p1, "Expected group "

    .line 411
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 414
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 417
    const-string p1, " to record it contains a mark because "

    .line 419
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 422
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 425
    const-string p1, " does"

    .line 427
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 433
    move-result-object p0

    .line 434
    invoke-static {p0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 437
    :cond_1d
    if-eqz v1, :cond_1e

    .line 439
    return v5

    .line 440
    :cond_1e
    return p3
.end method

.method public static synthetic X(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/v4;)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->m0(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/v4;)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final X0(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/g;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/g;->a()Ljava/util/ArrayList;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_3

    .line 7
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_3

    .line 14
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    instance-of v3, v2, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 20
    if-eqz v3, :cond_1

    .line 22
    check-cast v2, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 24
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/gapbuffer/e;->a()Z

    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 30
    const-string v3, "Source map contains invalid anchor"

    .line 32
    invoke-static {v3}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 35
    :cond_0
    invoke-virtual {p0, v2}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_2

    .line 41
    const-string v2, "Source map anchor is not owned by the slot table"

    .line 43
    invoke-static {v2}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    instance-of v3, v2, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 49
    if-eqz v3, :cond_2

    .line 51
    check-cast v2, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 53
    invoke-static {p0, v2}, Landroidx/compose/runtime/composer/gapbuffer/n;->X0(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/g;)V

    .line 56
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    return-void
.end method

.method private final i0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 5
    mul-int/lit8 v1, v1, 0x5

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->d([II)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private final j0(Ljava/lang/StringBuilder;II)I
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    if-ge v1, p3, :cond_0

    .line 5
    const/16 v2, 0x20

    .line 7
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v1, "Group("

    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    const-string v1, ")"

    .line 23
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {p0, p2}, Landroidx/compose/runtime/composer/gapbuffer/n;->S0(I)Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_2

    .line 32
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/g;->e()Ljava/lang/String;

    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_2

    .line 38
    const-string v1, "C("

    .line 40
    const/4 v3, 0x2

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-static {v2, v1, v0, v3, v4}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_1

    .line 48
    const-string v1, "CC("

    .line 50
    invoke-static {v2, v1, v0, v3, v4}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_2

    .line 56
    :cond_1
    const/4 v6, 0x6

    .line 57
    const/4 v7, 0x0

    .line 58
    const-string v3, "("

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-static/range {v2 .. v7}, Lkotlin/text/StringsKt;->J3(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I

    .line 65
    move-result v0

    .line 66
    add-int/lit8 v0, v0, 0x1

    .line 68
    const/16 v3, 0x29

    .line 70
    invoke-static/range {v2 .. v7}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 73
    move-result v1

    .line 74
    const-string v3, " "

    .line 76
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 82
    move-result-object v0

    .line 83
    const-string v1, "substring(...)"

    .line 85
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    const-string v0, "()"

    .line 93
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    :cond_2
    const-string v0, " key="

    .line 98
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 103
    mul-int/lit8 v1, p2, 0x5

    .line 105
    aget v0, v0, v1

    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 112
    invoke-static {v0, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 115
    move-result v0

    .line 116
    const-string v2, ", nodes="

    .line 118
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 123
    add-int/lit8 v3, v1, 0x1

    .line 125
    aget v2, v2, v3

    .line 127
    const v4, 0x3ffffff

    .line 130
    and-int/2addr v2, v4

    .line 131
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    const-string v2, ", size="

    .line 136
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 144
    aget v2, v2, v3

    .line 146
    const/high16 v4, 0x8000000

    .line 148
    and-int/2addr v2, v4

    .line 149
    if-eqz v2, :cond_3

    .line 151
    const-string v2, ", mark"

    .line 153
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    :cond_3
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 158
    aget v2, v2, v3

    .line 160
    const/high16 v4, 0x4000000

    .line 162
    and-int/2addr v2, v4

    .line 163
    if-eqz v2, :cond_4

    .line 165
    const-string v2, ", contains mark"

    .line 167
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    :cond_4
    invoke-static {p0, p2}, Landroidx/compose/runtime/composer/gapbuffer/n;->l0(Landroidx/compose/runtime/composer/gapbuffer/n;I)I

    .line 173
    move-result v2

    .line 174
    add-int/lit8 v4, p2, 0x1

    .line 176
    invoke-static {p0, v4}, Landroidx/compose/runtime/composer/gapbuffer/n;->l0(Landroidx/compose/runtime/composer/gapbuffer/n;I)I

    .line 179
    move-result v5

    .line 180
    const/16 v6, 0xa

    .line 182
    if-ltz v2, :cond_a

    .line 184
    if-gt v2, v5, :cond_a

    .line 186
    iget v7, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->e:I

    .line 188
    if-gt v5, v7, :cond_a

    .line 190
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 192
    aget v7, v2, v3

    .line 194
    const/high16 v8, 0x20000000

    .line 196
    and-int/2addr v7, v8

    .line 197
    if-eqz v7, :cond_5

    .line 199
    iget-object v7, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 201
    invoke-static {v2, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->n([II)I

    .line 204
    move-result v2

    .line 205
    aget-object v2, v7, v2

    .line 207
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 210
    move-result-object v2

    .line 211
    invoke-static {v2, v6}, Landroidx/compose/runtime/composer/gapbuffer/p;->r(Ljava/lang/String;I)Ljava/lang/String;

    .line 214
    move-result-object v2

    .line 215
    const-string v7, " objectKey="

    .line 217
    invoke-virtual {v7, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    :cond_5
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 226
    aget v7, v2, v3

    .line 228
    const/high16 v8, 0x40000000    # 2.0f

    .line 230
    and-int/2addr v7, v8

    .line 231
    if-eqz v7, :cond_6

    .line 233
    iget-object v7, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 235
    add-int/lit8 v1, v1, 0x4

    .line 237
    aget v1, v2, v1

    .line 239
    aget-object v1, v7, v1

    .line 241
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 244
    move-result-object v1

    .line 245
    invoke-static {v1, v6}, Landroidx/compose/runtime/composer/gapbuffer/p;->r(Ljava/lang/String;I)Ljava/lang/String;

    .line 248
    move-result-object v1

    .line 249
    const-string v2, " node="

    .line 251
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    :cond_6
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 260
    aget v2, v1, v3

    .line 262
    const/high16 v3, 0x10000000

    .line 264
    and-int/2addr v2, v3

    .line 265
    if-eqz v2, :cond_7

    .line 267
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 269
    invoke-static {v1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->c([II)I

    .line 272
    move-result v1

    .line 273
    aget-object v1, v2, v1

    .line 275
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 278
    move-result-object v1

    .line 279
    invoke-static {v1, v6}, Landroidx/compose/runtime/composer/gapbuffer/p;->r(Ljava/lang/String;I)Ljava/lang/String;

    .line 282
    move-result-object v1

    .line 283
    const-string v2, " aux="

    .line 285
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 288
    move-result-object v1

    .line 289
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    :cond_7
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 294
    invoke-static {v1, p2}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 297
    move-result v1

    .line 298
    if-ge v1, v5, :cond_b

    .line 300
    const-string v2, ", slots=["

    .line 302
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 308
    const-string v2, ": "

    .line 310
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    move v2, v1

    .line 314
    :goto_1
    if-ge v2, v5, :cond_9

    .line 316
    if-eq v2, v1, :cond_8

    .line 318
    const-string v3, ", "

    .line 320
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    :cond_8
    iget-object v3, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 325
    aget-object v3, v3, v2

    .line 327
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 330
    move-result-object v3

    .line 331
    invoke-static {v3, v6}, Landroidx/compose/runtime/composer/gapbuffer/p;->r(Ljava/lang/String;I)Ljava/lang/String;

    .line 334
    move-result-object v3

    .line 335
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    add-int/lit8 v2, v2, 0x1

    .line 340
    goto :goto_1

    .line 341
    :cond_9
    const-string v1, "]"

    .line 343
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    goto :goto_2

    .line 347
    :cond_a
    new-instance v1, Ljava/lang/StringBuilder;

    .line 349
    const-string v3, ", *invalid data offsets "

    .line 351
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 357
    const/16 v2, 0x2d

    .line 359
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 362
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 365
    const/16 v2, 0x2a

    .line 367
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 370
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 373
    move-result-object v1

    .line 374
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 377
    :cond_b
    :goto_2
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 380
    add-int/2addr p2, v0

    .line 381
    :goto_3
    if-ge v4, p2, :cond_c

    .line 383
    add-int/lit8 v1, p3, 0x1

    .line 385
    invoke-direct {p0, p1, v4, v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->j0(Ljava/lang/StringBuilder;II)I

    .line 388
    move-result v1

    .line 389
    add-int/2addr v4, v1

    .line 390
    goto :goto_3

    .line 391
    :cond_c
    return v0
.end method

.method private static final l0(Landroidx/compose/runtime/composer/gapbuffer/n;I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    iget p0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->e:I

    .line 7
    return p0

    .line 8
    :cond_0
    iget-object p0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 10
    mul-int/lit8 p1, p1, 0x5

    .line 12
    add-int/lit8 p1, p1, 0x4

    .line 14
    aget p0, p0, p1

    .line 16
    return p0
.end method

.method private static final m0(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/v4;)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static final n0(Landroidx/compose/runtime/composer/gapbuffer/q;I)V
    .locals 1

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->l0()I

    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->j0()I

    .line 10
    move-result v0

    .line 11
    if-gt v0, p1, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->w1()V

    .line 16
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->W()I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void
.end method

.method private static final o0(Landroidx/compose/runtime/composer/gapbuffer/q;I)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->n0(Landroidx/compose/runtime/composer/gapbuffer/q;I)V

    .line 4
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 7
    move-result v0

    .line 8
    if-eq v0, p1, :cond_1

    .line 10
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->G0()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    invoke-static {p0}, Landroidx/compose/runtime/composer/gapbuffer/p;->g(Landroidx/compose/runtime/composer/gapbuffer/q;)I

    .line 19
    move-result v0

    .line 20
    if-ge p1, v0, :cond_0

    .line 22
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->H1()V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->v1()I

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 33
    move-result v0

    .line 34
    if-ne v0, p1, :cond_2

    .line 36
    const/4 p1, 0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 p1, 0x0

    .line 39
    :goto_1
    if-nez p1, :cond_3

    .line 41
    const-string p1, "Unexpected slot table structure"

    .line 43
    invoke-static {p1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 46
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/q;->H1()V

    .line 49
    return-void
.end method

.method private final p0(I)Landroidx/compose/runtime/m6;
    .locals 4

    .prologue
    .line 1
    move v0, p1

    .line 2
    :goto_0
    if-lez v0, :cond_3

    .line 4
    new-instance v1, Landroidx/compose/runtime/composer/gapbuffer/d;

    .line 6
    invoke-direct {v1, p0, v0}, Landroidx/compose/runtime/composer/gapbuffer/d;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;I)V

    .line 9
    :cond_0
    :goto_1
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/d;->hasNext()Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_2

    .line 15
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/d;->next()Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    instance-of v3, v2, Landroidx/compose/runtime/m6;

    .line 21
    if-eqz v3, :cond_0

    .line 23
    check-cast v2, Landroidx/compose/runtime/m6;

    .line 25
    invoke-virtual {v2}, Landroidx/compose/runtime/m6;->x()Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    if-eq v0, p1, :cond_1

    .line 33
    return-object v2

    .line 34
    :cond_1
    const/4 v3, 0x1

    .line 35
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/m6;->L(Z)V

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 41
    mul-int/lit8 v0, v0, 0x5

    .line 43
    add-int/lit8 v0, v0, 0x2

    .line 45
    aget v0, v1, v0

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    const/4 p1, 0x0

    .line 49
    return-object p1
.end method

.method private final z0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 5
    mul-int/lit8 v1, v1, 0x5

    .line 7
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->i([II)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method


# virtual methods
.method public B()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final D0()Landroidx/compose/runtime/composer/gapbuffer/l;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->f:I

    .line 7
    add-int/lit8 v0, v0, 0x1

    .line 9
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->f:I

    .line 11
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 13
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/gapbuffer/l;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;)V

    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    const-string v1, "Cannot read while a writer is pending"

    .line 21
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw v0
.end method

.method public E(Le0/e;Landroidx/compose/runtime/u4;)V
    .locals 1
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/u4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 4
    move-result-object p2

    .line 5
    :try_start_0
    invoke-static {p2, p1}, Landroidx/compose/runtime/j0;->H(Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {p2, p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 20
    throw p1
.end method

.method public final E0()Landroidx/compose/runtime/composer/gapbuffer/q;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "Cannot start a writer when another writer is pending"

    .line 7
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 10
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->f:I

    .line 12
    const/4 v1, 0x1

    .line 13
    if-gtz v0, :cond_1

    .line 15
    move v0, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-nez v0, :cond_2

    .line 20
    const-string v0, "Cannot start a writer when a reader is pending"

    .line 22
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 25
    :cond_2
    iput-boolean v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 27
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->i:I

    .line 29
    add-int/2addr v0, v1

    .line 30
    iput v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->i:I

    .line 32
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 34
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/gapbuffer/q;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;)V

    .line 37
    return-object v0
.end method

.method public F(Landroidx/compose/runtime/h;Landroidx/collection/z2;)Landroidx/collection/h3;
    .locals 9
    .param p1    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/collection/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Landroidx/collection/z2<",
            "Landroidx/compose/runtime/v4;",
            ">;)",
            "Landroidx/collection/h3<",
            "Landroidx/compose/runtime/v4;",
            "Landroidx/compose/runtime/u4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p2, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 3
    iget v1, p2, Landroidx/collection/z2;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    const/4 v4, 0x1

    .line 8
    if-ge v3, v1, :cond_3

    .line 10
    aget-object v5, v0, v3

    .line 12
    check-cast v5, Landroidx/compose/runtime/v4;

    .line 14
    invoke-virtual {v5}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 17
    move-result-object v5

    .line 18
    invoke-static {v5}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {p0, v5}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_2

    .line 28
    new-instance v0, Landroidx/collection/n2;

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, v2, v4, v1}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 34
    iget-object v1, p2, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 36
    iget p2, p2, Landroidx/collection/z2;->b:I

    .line 38
    move v3, v2

    .line 39
    :goto_1
    if-ge v3, p2, :cond_1

    .line 41
    aget-object v5, v1, v3

    .line 43
    move-object v6, v5

    .line 44
    check-cast v6, Landroidx/compose/runtime/v4;

    .line 46
    invoke-virtual {v6}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 49
    move-result-object v6

    .line 50
    invoke-static {v6}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {p0, v6}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 57
    move-result v6

    .line 58
    if-eqz v6, :cond_0

    .line 60
    invoke-virtual {v0, v5}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 63
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move-object p2, v0

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_3
    :goto_2
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/m;

    .line 73
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/gapbuffer/m;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;)V

    .line 76
    invoke-static {p2, v0}, Landroidx/compose/runtime/collection/b;->g(Landroidx/collection/z2;Lkotlin/jvm/functions/Function1;)Landroidx/collection/z2;

    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p2}, Landroidx/collection/z2;->H()Z

    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 86
    invoke-static {}, Landroidx/collection/i3;->b()Landroidx/collection/h3;

    .line 89
    move-result-object p1

    .line 90
    return-object p1

    .line 91
    :cond_4
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 98
    move-result-object v1

    .line 99
    :try_start_0
    iget-object v3, p2, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 101
    iget p2, p2, Landroidx/collection/z2;->b:I

    .line 103
    move v5, v2

    .line 104
    :goto_3
    if-ge v5, p2, :cond_5

    .line 106
    aget-object v6, v3, v5

    .line 108
    check-cast v6, Landroidx/compose/runtime/v4;

    .line 110
    invoke-virtual {v6}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 113
    move-result-object v7

    .line 114
    invoke-static {v7}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 117
    move-result-object v7

    .line 118
    invoke-virtual {v1, v7}, Landroidx/compose/runtime/composer/gapbuffer/q;->E(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 121
    move-result v7

    .line 122
    invoke-virtual {v1, v7}, Landroidx/compose/runtime/composer/gapbuffer/q;->Z0(I)I

    .line 125
    move-result v8

    .line 126
    invoke-static {v1, v8}, Landroidx/compose/runtime/composer/gapbuffer/n;->n0(Landroidx/compose/runtime/composer/gapbuffer/q;I)V

    .line 129
    invoke-static {v1, v8}, Landroidx/compose/runtime/composer/gapbuffer/n;->o0(Landroidx/compose/runtime/composer/gapbuffer/q;I)V

    .line 132
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 135
    move-result v8

    .line 136
    sub-int/2addr v7, v8

    .line 137
    invoke-virtual {v1, v7}, Landroidx/compose/runtime/composer/gapbuffer/q;->B(I)V

    .line 140
    invoke-virtual {v6}, Landroidx/compose/runtime/v4;->b()Landroidx/compose/runtime/j1;

    .line 143
    move-result-object v7

    .line 144
    invoke-static {v7, v6, v1, p1}, Landroidx/compose/runtime/j0;->h(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/h;)Landroidx/compose/runtime/u4;

    .line 147
    move-result-object v7

    .line 148
    invoke-virtual {v0, v6, v7}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    add-int/lit8 v5, v5, 0x1

    .line 153
    goto :goto_3

    .line 154
    :catchall_0
    move-exception p1

    .line 155
    goto :goto_4

    .line 156
    :cond_5
    const p1, 0x7fffffff

    .line 159
    invoke-static {v1, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->n0(Landroidx/compose/runtime/composer/gapbuffer/q;I)V

    .line 162
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 164
    invoke-virtual {v1, v4}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 167
    return-object v0

    .line 168
    :goto_4
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 171
    throw p1
.end method

.method public final F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z
    .locals 3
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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/e;->b()I

    .line 12
    move-result v1

    .line 13
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 15
    invoke-static {v0, v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/p;->p(Ljava/util/ArrayList;II)I

    .line 18
    move-result v0

    .line 19
    if-ltz v0, :cond_0

    .line 21
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public G()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/n$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/gapbuffer/n$a;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;)V

    .line 6
    return-object v0
.end method

.method public I(ILandroidx/compose/runtime/g;)Z
    .locals 3
    .param p2    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "Writer is active"

    .line 7
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    const/4 v1, 0x0

    .line 12
    if-ltz p1, :cond_1

    .line 14
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 16
    if-ge p1, v2, :cond_1

    .line 18
    move v2, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move v2, v1

    .line 21
    :goto_0
    if-nez v2, :cond_2

    .line 23
    const-string v2, "Invalid group index"

    .line 25
    invoke-static {v2}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 28
    :cond_2
    invoke-static {p2}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p0, p2}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 38
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 40
    invoke-static {v2, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 43
    move-result v2

    .line 44
    add-int/2addr v2, p1

    .line 45
    invoke-virtual {p2}, Landroidx/compose/runtime/composer/gapbuffer/e;->b()I

    .line 48
    move-result p2

    .line 49
    if-gt p1, p2, :cond_3

    .line 51
    if-ge p2, v2, :cond_3

    .line 53
    return v0

    .line 54
    :cond_3
    return v1
.end method

.method public final I0(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/gapbuffer/l;",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->D0()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->e()V

    .line 12
    return-object p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->e()V

    .line 17
    throw p1
.end method

.method public J(Landroidx/compose/runtime/g;Landroidx/compose/runtime/g;)Z
    .locals 2
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/e;->b()I

    .line 8
    move-result p1

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 11
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 14
    move-result v0

    .line 15
    add-int/2addr v0, p1

    .line 16
    invoke-static {p2}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Landroidx/compose/runtime/composer/gapbuffer/e;->b()I

    .line 23
    move-result p2

    .line 24
    const/4 v1, 0x0

    .line 25
    if-gt p1, p2, :cond_0

    .line 27
    if-ge p2, v0, :cond_0

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_0
    return v1
.end method

.method public final J0(Ljava/util/ArrayList;)V
    .locals 0
    .param p1    # Ljava/util/ArrayList;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 3
    return-void
.end method

.method public final L0(Landroidx/collection/a2;)V
    .locals 0
    .param p1    # Landroidx/collection/a2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/a2<",
            "Landroidx/collection/b2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->l:Landroidx/collection/a2;

    .line 3
    return-void
.end method

.method public M()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_2

    .line 7
    aget-object v3, v0, v2

    .line 9
    instance-of v4, v3, Landroidx/compose/runtime/k6;

    .line 11
    if-eqz v4, :cond_0

    .line 13
    check-cast v3, Landroidx/compose/runtime/k6;

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v3, 0x0

    .line 17
    :goto_1
    if-eqz v3, :cond_1

    .line 19
    invoke-interface {v3}, Landroidx/compose/runtime/k6;->invalidate()V

    .line 22
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    return-void
.end method

.method public final M0(Ljava/util/HashMap;)V
    .locals 0
    .param p1    # Ljava/util/HashMap;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 3
    return-void
.end method

.method public final N0([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/a2;)V
    .locals 0
    .param p1    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/util/ArrayList;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/HashMap;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/collection/a2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II[",
            "Ljava/lang/Object;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;",
            "Ljava/util/HashMap<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/g;",
            ">;",
            "Landroidx/collection/a2<",
            "Landroidx/collection/b2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    iput p2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 5
    iput-object p3, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 7
    iput p4, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->e:I

    .line 9
    iput-object p5, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 11
    iput-object p6, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 13
    iput-object p7, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->l:Landroidx/collection/a2;

    .line 15
    return-void
.end method

.method public O(I)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/m6;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v3, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 6
    new-instance v6, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 11
    new-instance v4, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 13
    invoke-direct {v4}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 19
    new-instance v2, Landroidx/collection/b2;

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, 0x0

    .line 23
    invoke-direct {v2, v7, v0, v8}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    invoke-virtual {v2, p1}, Landroidx/collection/b2;->G(I)Z

    .line 29
    const/4 v1, -0x3

    .line 30
    invoke-virtual {v2, v1}, Landroidx/collection/b2;->G(I)Z

    .line 33
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->l:Landroidx/collection/a2;

    .line 35
    if-eqz v1, :cond_0

    .line 37
    invoke-virtual {v1, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroidx/collection/b2;

    .line 43
    if-eqz p1, :cond_0

    .line 45
    invoke-virtual {v2, p1}, Landroidx/collection/b2;->H(Landroidx/collection/s0;)Z

    .line 48
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->D0()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 51
    move-result-object v1

    .line 52
    move-object v5, p0

    .line 53
    :try_start_0
    invoke-static/range {v1 .. v6}, Landroidx/compose/runtime/composer/gapbuffer/n;->A0(Landroidx/compose/runtime/composer/gapbuffer/l;Landroidx/collection/b2;Ljava/util/List;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/List;)V

    .line 56
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 58
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/l;->e()V

    .line 61
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 64
    move-result-object p1

    .line 65
    :try_start_1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->H1()V

    .line 68
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 71
    move-result v1

    .line 72
    move v2, v7

    .line 73
    :goto_0
    if-ge v2, v1, :cond_2

    .line 75
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 81
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-virtual {p1, v5}, Landroidx/compose/runtime/composer/gapbuffer/q;->E(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 87
    move-result v9

    .line 88
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->i0()I

    .line 91
    move-result v10

    .line 92
    if-lt v9, v10, :cond_1

    .line 94
    invoke-virtual {p1, v5}, Landroidx/compose/runtime/composer/gapbuffer/q;->q1(Landroidx/compose/runtime/composer/gapbuffer/e;)V

    .line 97
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->H()V

    .line 100
    goto :goto_1

    .line 101
    :catchall_0
    move-exception v0

    .line 102
    goto :goto_2

    .line 103
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 105
    goto :goto_0

    .line 106
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->w1()V

    .line 109
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->W()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 115
    iget-boolean p1, v4, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 117
    if-eqz p1, :cond_3

    .line 119
    return-object v6

    .line 120
    :cond_3
    return-object v8

    .line 121
    :goto_2
    invoke-virtual {p1, v7}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 124
    throw v0

    .line 125
    :catchall_1
    move-exception v0

    .line 126
    move-object p1, v0

    .line 127
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/l;->e()V

    .line 130
    throw p1
.end method

.method public final O0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->i:I

    .line 3
    return-void
.end method

.method public final P0(II)Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/p;->q([II)I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 11
    if-ge p1, v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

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
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 24
    array-length p1, p1

    .line 25
    :goto_0
    sub-int/2addr p1, v0

    .line 26
    if-ltz p2, :cond_1

    .line 28
    if-ge p2, p1, :cond_1

    .line 30
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 32
    add-int/2addr v0, p2

    .line 33
    aget-object p1, p1, v0

    .line 35
    return-object p1

    .line 36
    :cond_1
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 38
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public Q(Landroidx/compose/runtime/m6;)Z
    .locals 2
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/m6;->i()Landroidx/compose/runtime/g;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-static {p1}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 15
    move-result p1

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne p1, v1, :cond_0

    .line 19
    return v1

    .line 20
    :cond_0
    return v0
.end method

.method public final Q0(I)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    mul-int/lit8 v1, p1, 0x5

    .line 5
    add-int/lit8 v1, v1, 0x4

    .line 7
    aget v1, v0, v1

    .line 9
    add-int/lit8 p1, p1, 0x1

    .line 11
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 13
    if-ge p1, v2, :cond_0

    .line 15
    mul-int/lit8 p1, p1, 0x5

    .line 17
    add-int/lit8 p1, p1, 0x4

    .line 19
    aget p1, v0, p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 24
    array-length p1, p1

    .line 25
    :goto_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 27
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->cz([Ljava/lang/Object;)Ljava/util/List;

    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0, v1, p1}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public S()Ljava/lang/String;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    const/16 v1, 0xa

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 29
    if-lez v1, :cond_1

    .line 31
    const/4 v2, 0x0

    .line 32
    move v3, v2

    .line 33
    :goto_0
    if-ge v3, v1, :cond_2

    .line 35
    invoke-direct {p0, v0, v3, v2}, Landroidx/compose/runtime/composer/gapbuffer/n;->j0(Ljava/lang/StringBuilder;II)I

    .line 38
    move-result v4

    .line 39
    add-int/2addr v3, v4

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const-string v1, "<EMPTY>"

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method

.method public final S0(I)Landroidx/compose/runtime/composer/gapbuffer/g;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-direct {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->T0(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 18
    return-object p1

    .line 19
    :cond_0
    return-object v1
.end method

.method public U()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$IntRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 6
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 8
    const/4 v2, -0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-lez v1, :cond_2

    .line 13
    :goto_0
    iget v1, v0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 15
    iget v5, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 17
    if-ge v1, v5, :cond_0

    .line 19
    iget-object v5, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 21
    invoke-static {v5, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 24
    move-result v5

    .line 25
    add-int/2addr v5, v1

    .line 26
    invoke-static {v0, p0, v2, v5}, Landroidx/compose/runtime/composer/gapbuffer/n;->W0(Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/runtime/composer/gapbuffer/n;II)I

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    if-ne v1, v5, :cond_1

    .line 32
    move v1, v4

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v1, v3

    .line 35
    :goto_1
    if-nez v1, :cond_2

    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    const-string v5, "Incomplete group at root "

    .line 41
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    iget v0, v0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    const-string v0, " expected to be "

    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 66
    :cond_2
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->e:I

    .line 68
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 70
    array-length v1, v1

    .line 71
    :goto_2
    if-ge v0, v1, :cond_5

    .line 73
    iget-object v5, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 75
    aget-object v5, v5, v0

    .line 77
    if-nez v5, :cond_3

    .line 79
    move v5, v4

    .line 80
    goto :goto_3

    .line 81
    :cond_3
    move v5, v3

    .line 82
    :goto_3
    if-nez v5, :cond_4

    .line 84
    new-instance v5, Ljava/lang/StringBuilder;

    .line 86
    const-string v6, "Non null value in the slot gap at index "

    .line 88
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    move-result-object v5

    .line 98
    invoke-static {v5}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 101
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 103
    goto :goto_2

    .line 104
    :cond_5
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 106
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 109
    move-result v1

    .line 110
    move v5, v3

    .line 111
    :goto_4
    if-ge v5, v1, :cond_a

    .line 113
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object v6

    .line 117
    check-cast v6, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 119
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    invoke-virtual {p0, v6}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 125
    move-result v6

    .line 126
    if-ltz v6, :cond_6

    .line 128
    iget v7, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 130
    if-gt v6, v7, :cond_6

    .line 132
    move v7, v4

    .line 133
    goto :goto_5

    .line 134
    :cond_6
    move v7, v3

    .line 135
    :goto_5
    if-nez v7, :cond_7

    .line 137
    const-string v7, "Invalid anchor, location out of bound"

    .line 139
    invoke-static {v7}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 142
    :cond_7
    if-ge v2, v6, :cond_8

    .line 144
    move v2, v4

    .line 145
    goto :goto_6

    .line 146
    :cond_8
    move v2, v3

    .line 147
    :goto_6
    if-nez v2, :cond_9

    .line 149
    const-string v2, "Anchor is out of order"

    .line 151
    invoke-static {v2}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 154
    :cond_9
    add-int/lit8 v5, v5, 0x1

    .line 156
    move v2, v6

    .line 157
    goto :goto_4

    .line 158
    :cond_a
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 160
    if-eqz v0, :cond_d

    .line 162
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 165
    move-result-object v0

    .line 166
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 169
    move-result-object v0

    .line 170
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_d

    .line 176
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    move-result-object v1

    .line 180
    check-cast v1, Ljava/util/Map$Entry;

    .line 182
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 188
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 191
    move-result-object v1

    .line 192
    check-cast v1, Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 194
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/gapbuffer/e;->a()Z

    .line 197
    move-result v3

    .line 198
    if-nez v3, :cond_b

    .line 200
    const-string v3, "Source map contains invalid anchor"

    .line 202
    invoke-static {v3}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 205
    :cond_b
    invoke-virtual {p0, v2}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 208
    move-result v2

    .line 209
    if-nez v2, :cond_c

    .line 211
    const-string v2, "Source map anchor is not owned by the slot table"

    .line 213
    invoke-static {v2}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 216
    :cond_c
    invoke-static {p0, v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->X0(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/g;)V

    .line 219
    goto :goto_7

    .line 220
    :cond_d
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->U0()V

    .line 223
    return-void
.end method

.method public final Y(I)Landroidx/compose/runtime/composer/gapbuffer/e;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "use active SlotWriter to create an anchor location instead"

    .line 7
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ltz p1, :cond_1

    .line 14
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 16
    if-ge p1, v2, :cond_1

    .line 18
    move v0, v1

    .line 19
    :cond_1
    if-nez v0, :cond_2

    .line 21
    const-string v0, "Parameter index is out of range"

    .line 23
    invoke-static {v0}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 26
    :cond_2
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 28
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 30
    invoke-static {v0, p1, v2}, Landroidx/compose/runtime/composer/gapbuffer/p;->p(Ljava/util/ArrayList;II)I

    .line 33
    move-result v2

    .line 34
    if-gez v2, :cond_3

    .line 36
    new-instance v3, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 38
    invoke-direct {v3, p1}, Landroidx/compose/runtime/composer/gapbuffer/e;-><init>(I)V

    .line 41
    add-int/2addr v2, v1

    .line 42
    neg-int p1, v2

    .line 43
    invoke-virtual {v0, p1, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 46
    return-object v3

    .line 47
    :cond_3
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 53
    return-object p1
.end method

.method public final Y0(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/gapbuffer/q;",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 19
    throw p1
.end method

.method public final a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "Use active SlotWriter to determine anchor location instead"

    .line 7
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/e;->a()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    const-string v0, "Anchor refers to a group that was removed"

    .line 18
    invoke-static {v0}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 21
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/e;->b()I

    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public final c0(Landroidx/compose/runtime/composer/gapbuffer/l;Ljava/util/HashMap;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/HashMap;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/gapbuffer/l;",
            "Ljava/util/HashMap<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->E()Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 4
    move-result-object p1

    .line 5
    if-ne p1, p0, :cond_0

    .line 7
    iget p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->f:I

    .line 9
    if-lez p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    if-nez p1, :cond_1

    .line 16
    const-string p1, "Unexpected reader close()"

    .line 18
    invoke-static {p1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 21
    :cond_1
    iget p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->f:I

    .line 23
    add-int/lit8 p1, p1, -0x1

    .line 25
    iput p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->f:I

    .line 27
    if-eqz p2, :cond_3

    .line 29
    iget-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->g:Ljava/lang/Object;

    .line 31
    monitor-enter p1

    .line 32
    :try_start_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 34
    if-eqz v0, :cond_2

    .line 36
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception p2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    iput-object p2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 44
    :goto_1
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    monitor-exit p1

    .line 47
    return-void

    .line 48
    :goto_2
    monitor-exit p1

    .line 49
    throw p2

    .line 50
    :cond_3
    return-void
.end method

.method public final e0(Landroidx/compose/runtime/composer/gapbuffer/q;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/a2;)V
    .locals 8
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/ArrayList;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/util/HashMap;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/collection/a2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/gapbuffer/q;",
            "[II[",
            "Ljava/lang/Object;",
            "I",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;",
            "Ljava/util/HashMap<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/g;",
            ">;",
            "Landroidx/collection/a2<",
            "Landroidx/collection/b2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->o0()Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 4
    move-result-object v1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v1, p0, :cond_0

    .line 8
    iget-boolean v1, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 10
    if-eqz v1, :cond_0

    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v2

    .line 15
    :goto_0
    if-nez v1, :cond_1

    .line 17
    const-string v1, "Unexpected writer close()"

    .line 19
    invoke-static {v1}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 22
    :cond_1
    iput-boolean v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 24
    move-object v0, p0

    .line 25
    move-object v1, p2

    .line 26
    move v2, p3

    .line 27
    move-object v3, p4

    .line 28
    move v4, p5

    .line 29
    move-object v5, p6

    .line 30
    move-object v6, p7

    .line 31
    move-object/from16 v7, p8

    .line 33
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/runtime/composer/gapbuffer/n;->N0([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/a2;)V

    .line 36
    return-void
.end method

.method public final h0()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 7
    const/4 v1, 0x1

    .line 8
    aget v0, v0, v1

    .line 10
    const/high16 v2, 0x4000000

    .line 12
    and-int/2addr v0, v2

    .line 13
    if-eqz v0, :cond_0

    .line 15
    return v1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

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

.method public iterator()Ljava/util/Iterator;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroidx/compose/runtime/tooling/q;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/h;

    .line 3
    const/4 v1, 0x0

    .line 4
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 6
    invoke-direct {v0, p0, v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/h;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V

    .line 9
    return-object v0
.end method

.method public l(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/o;

    .line 3
    const/4 v4, 0x4

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move-object v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/runtime/composer/gapbuffer/o;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/o;->l(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public n()Ljava/lang/Iterable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "Landroidx/compose/runtime/tooling/q;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->e:I

    .line 3
    return v0
.end method

.method public final q0()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->j:Ljava/util/ArrayList;

    .line 3
    return-object v0
.end method

.method public final r0()Landroidx/collection/a2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/a2<",
            "Landroidx/collection/b2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->l:Landroidx/collection/a2;

    .line 3
    return-object v0
.end method

.method public s(Le0/e;)V
    .locals 2
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-static {v0, p1}, Landroidx/compose/runtime/j0;->H(Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 20
    throw p1
.end method

.method public final s0()[I
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->b:[I

    .line 3
    return-object v0
.end method

.method public t()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/collection/a2;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/a2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->l:Landroidx/collection/a2;

    .line 11
    return-void
.end method

.method public final u0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->c:I

    .line 3
    return v0
.end method

.method public final v0()[Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->d:[Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public w()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    iput-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 8
    return-void
.end method

.method public final w0()Ljava/util/HashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->k:Ljava/util/HashMap;

    .line 3
    return-object v0
.end method

.method public x(Le0/e;)V
    .locals 2
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/n;->E0()Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-static {v0, p1}, Landroidx/compose/runtime/p2;->w(Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->N(Z)V

    .line 20
    throw p1
.end method

.method public final x0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->i:I

    .line 3
    return v0
.end method

.method public final y0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/gapbuffer/n;->h:Z

    .line 3
    return v0
.end method
