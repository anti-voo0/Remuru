.class public final Lg0/i;
.super Lkotlin/collections/AbstractMutableList;
.source "PersistentVectorBuilder.kt"

# interfaces
.implements Landroidx/compose/runtime/external/kotlinx/collections/immutable/g$a;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlin/collections/AbstractMutableList<",
        "TE;>;",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g$a<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPersistentVectorBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,995:1\n34#2,4:996\n34#2,4:1000\n34#2,4:1005\n34#2,4:1009\n34#2,4:1013\n1#3:1004\n*S KotlinDebug\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n*L\n242#1:996,4\n243#1:1000,4\n480#1:1005,4\n746#1:1009,4\n769#1:1013,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010(\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u001e\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010!\n\u0002\u0008\u0006\n\u0002\u0010*\n\u0002\u0008\u0012\n\u0002\u0010)\n\u0002\u0008\u0002\n\u0002\u0010+\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0008\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\u0008\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J)\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0014\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J/\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ!\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\u0001\u0010 JA\u0010%\u001a\u00020$2\u0010\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008%\u0010&JA\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008)\u0010*J?\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010+\u001a\u00020\n2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070,H\u0002\u00a2\u0006\u0004\u0008.\u0010/JG\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0014\u00101\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0006H\u0002\u00a2\u0006\u0004\u00082\u00103JO\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0014\u00104\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060,H\u0002\u00a2\u0006\u0004\u00085\u00106J1\u00108\u001a\u00020$2\u0010\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u00088\u00109JI\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020:H\u0002\u00a2\u0006\u0004\u0008<\u0010=J]\u0010C\u001a\u00020$2\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00028\u00000>2\u0006\u00107\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008C\u0010DJW\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010E\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008F\u0010GJm\u0010J\u001a\u00020$2\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00028\u00000>2\u0006\u00107\u001a\u00020\n2\u000e\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010I\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008J\u0010KJ\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00107\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008L\u0010MJ;\u0010N\u001a\u0004\u0018\u00010\u00072\u0010\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008N\u0010OJ?\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0006\u0010P\u001a\u00020:H\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ1\u0010S\u001a\u00020$2\u0010\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008S\u0010TJA\u0010U\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010P\u001a\u00020:H\u0002\u00a2\u0006\u0004\u0008U\u0010RJ#\u0010X\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150VH\u0002\u00a2\u0006\u0004\u0008X\u0010YJ1\u0010Z\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008Z\u0010\u001cJ7\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00107\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008[\u0010\\J3\u0010_\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u0006\u0010]\u001a\u00020\n2\u0006\u0010^\u001a\u00020:H\u0002\u00a2\u0006\u0004\u0008_\u0010`JC\u0010b\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010^\u001a\u00020:H\u0002\u00a2\u0006\u0004\u0008b\u0010cJw\u0010g\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010d\u001a\u00020\n2\u0006\u0010^\u001a\u00020:2\u0014\u0010f\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060e2\u0014\u00101\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060eH\u0002\u00a2\u0006\u0004\u0008g\u0010hJG\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0006\u0010i\u001a\u00028\u00002\u0006\u0010j\u001a\u00020:H\u0002\u00a2\u0006\u0004\u0008k\u0010=J%\u0010m\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060l2\u0006\u00107\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008m\u0010nJ\u000f\u0010o\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008o\u0010\u000fJ\u0015\u0010p\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004H\u0016\u00a2\u0006\u0004\u0008p\u0010qJ\u0017\u0010r\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008r\u0010sJ\u001d\u0010t\u001a\u00020\u00152\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00028\u00000>H\u0016\u00a2\u0006\u0004\u0008t\u0010uJ\u001f\u0010r\u001a\u00020$2\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008r\u0010vJ%\u0010t\u001a\u00020\u00152\u0006\u00107\u001a\u00020\n2\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00028\u00000>H\u0016\u00a2\u0006\u0004\u0008t\u0010wJ\u0018\u0010x\u001a\u00028\u00002\u0006\u00107\u001a\u00020\nH\u0096\u0002\u00a2\u0006\u0004\u0008x\u0010yJ\u0017\u0010z\u001a\u00028\u00002\u0006\u00107\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008z\u0010yJ\u001d\u0010{\u001a\u00020\u00152\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00028\u00000>H\u0016\u00a2\u0006\u0004\u0008{\u0010uJ!\u0010|\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V\u00a2\u0006\u0004\u0008|\u0010YJ \u0010}\u001a\u00028\u00002\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008}\u0010~J\u0019\u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u007fH\u0096\u0002\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0016\u00a2\u0006\u0006\u0008\u0083\u0001\u0010\u0084\u0001J \u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u00012\u0006\u00107\u001a\u00020\nH\u0016\u00a2\u0006\u0005\u0008\u0083\u0001\u0010nR\u001e\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001R\"\u0010\u0008\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008z\u0010\u0088\u0001R&\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0005\u0008\u0089\u0001\u0010U\u001a\u0005\u0008\u008a\u0001\u0010\u000f\"\u0006\u0008\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008f\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008i\u0010\u008e\u0001R<\u0010!\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0011\u0010\u0090\u0001\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0000@BX\u0080\u000e\u00a2\u0006\u000f\n\u0006\u0008\u0091\u0001\u0010\u0088\u0001\u001a\u0005\u0008\u0092\u0001\u0010 R8\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000f\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0000@BX\u0080\u000e\u00a2\u0006\u000f\n\u0006\u0008\u0093\u0001\u0010\u0088\u0001\u001a\u0005\u0008\u0094\u0001\u0010 R\'\u0010\u0010\u001a\u00020\n2\u0007\u0010\u0090\u0001\u001a\u00020\n8\u0016@RX\u0096\u000e\u00a2\u0006\u000e\n\u0005\u0008\u0095\u0001\u0010U\u001a\u0005\u0008\u0087\u0001\u0010\u000f\u00a8\u0006\u0096\u0001"
    }
    d2 = {
        "Lg0/i;",
        "E",
        "Lkotlin/collections/AbstractMutableList;",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g$a;",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;",
        "vector",
        "",
        "",
        "vectorRoot",
        "vectorTail",
        "",
        "rootShift",
        "<init>",
        "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;[Ljava/lang/Object;[Ljava/lang/Object;I)V",
        "l0",
        "()I",
        "size",
        "r0",
        "(I)I",
        "q0",
        "buffer",
        "",
        "w",
        "([Ljava/lang/Object;)Z",
        "z",
        "([Ljava/lang/Object;)[Ljava/lang/Object;",
        "distance",
        "B",
        "([Ljava/lang/Object;I)[Ljava/lang/Object;",
        "element",
        "F",
        "(Ljava/lang/Object;)[Ljava/lang/Object;",
        "()[Ljava/lang/Object;",
        "root",
        "filledTail",
        "newTail",
        "",
        "Q",
        "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V",
        "tail",
        "shift",
        "S",
        "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;",
        "bufferIndex",
        "",
        "sourceIterator",
        "j",
        "([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;",
        "rootSize",
        "buffers",
        "O",
        "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;",
        "buffersIterator",
        "M",
        "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;",
        "index",
        "t",
        "([Ljava/lang/Object;ILjava/lang/Object;)V",
        "Lg0/f;",
        "elementCarry",
        "s",
        "([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;",
        "",
        "elements",
        "rightShift",
        "nullBuffers",
        "nextBuffer",
        "q",
        "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V",
        "startLeafIndex",
        "o0",
        "(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;",
        "startBuffer",
        "startBufferSize",
        "p0",
        "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V",
        "i",
        "(I)[Ljava/lang/Object;",
        "i0",
        "([Ljava/lang/Object;III)Ljava/lang/Object;",
        "tailCarry",
        "h0",
        "([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;",
        "J",
        "([Ljava/lang/Object;II)V",
        "I",
        "Lkotlin/Function1;",
        "predicate",
        "Y",
        "(Lkotlin/jvm/functions/Function1;)Z",
        "j0",
        "G",
        "([Ljava/lang/Object;II)[Ljava/lang/Object;",
        "tailSize",
        "bufferRef",
        "c0",
        "(Lkotlin/jvm/functions/Function1;ILg0/f;)I",
        "bufferSize",
        "X",
        "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILg0/f;)I",
        "toBufferSize",
        "",
        "recyclableBuffers",
        "U",
        "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILg0/f;Ljava/util/List;Ljava/util/List;)I",
        "e",
        "oldElementCarry",
        "m0",
        "",
        "x",
        "(I)Ljava/util/ListIterator;",
        "l",
        "build",
        "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;",
        "add",
        "(Ljava/lang/Object;)Z",
        "addAll",
        "(Ljava/util/Collection;)Z",
        "(ILjava/lang/Object;)V",
        "(ILjava/util/Collection;)Z",
        "get",
        "(I)Ljava/lang/Object;",
        "c",
        "removeAll",
        "e0",
        "set",
        "(ILjava/lang/Object;)Ljava/lang/Object;",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "",
        "listIterator",
        "()Ljava/util/ListIterator;",
        "a",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;",
        "b",
        "[Ljava/lang/Object;",
        "d",
        "n",
        "n0",
        "(I)V",
        "Li0/f;",
        "Li0/f;",
        "ownership",
        "value",
        "f",
        "m",
        "g",
        "o",
        "h",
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
        "SMAP\nPersistentVectorBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,995:1\n34#2,4:996\n34#2,4:1000\n34#2,4:1005\n34#2,4:1009\n34#2,4:1013\n1#3:1004\n*S KotlinDebug\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n*L\n242#1:996,4\n243#1:1000,4\n480#1:1005,4\n746#1:1009,4\n769#1:1013,4\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g<",
            "+TE;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:[Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:[Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:I

.field private e:Li0/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:[Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:[Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;[Ljava/lang/Object;[Ljava/lang/Object;I)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g<",
            "+TE;>;[",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Object;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/collections/AbstractMutableList;-><init>()V

    .line 4
    iput-object p1, p0, Lg0/i;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 6
    iput-object p2, p0, Lg0/i;->b:[Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Lg0/i;->c:[Ljava/lang/Object;

    .line 10
    iput p4, p0, Lg0/i;->d:I

    .line 12
    new-instance p4, Li0/f;

    .line 14
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p4, p0, Lg0/i;->e:Li0/f;

    .line 19
    iput-object p2, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 21
    iput-object p3, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 23
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    move-result p1

    .line 27
    iput p1, p0, Lg0/i;->h:I

    .line 29
    return-void
.end method

.method private final B([Ljava/lang/Object;I)[Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lg0/i;->w([Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    rsub-int/lit8 v0, p2, 0x20

    .line 10
    invoke-static {p1, p1, p2, v1, v0}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    rsub-int/lit8 v2, p2, 0x20

    .line 20
    invoke-static {p1, v0, p2, v1, v2}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 23
    return-object v0
.end method

.method private final E()[Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x21

    .line 3
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    const/16 v1, 0x20

    .line 7
    iget-object v2, p0, Lg0/i;->e:Li0/f;

    .line 9
    aput-object v2, v0, v1

    .line 11
    return-object v0
.end method

.method private final F(Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x21

    .line 3
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    const/4 v1, 0x0

    .line 6
    aput-object p1, v0, v1

    .line 8
    const/16 p1, 0x20

    .line 10
    iget-object v1, p0, Lg0/i;->e:Li0/f;

    .line 12
    aput-object v1, v0, p1

    .line 14
    return-object v0
.end method

.method private final G([Ljava/lang/Object;II)[Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p3, :cond_0

    .line 4
    const/4 v1, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move v1, v0

    .line 7
    :goto_0
    if-nez v1, :cond_1

    .line 9
    const-string v1, "shift should be positive"

    .line 11
    invoke-static {v1}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 14
    :cond_1
    if-nez p3, :cond_2

    .line 16
    return-object p1

    .line 17
    :cond_2
    invoke-static {p2, p3}, Lg0/o;->a(II)I

    .line 20
    move-result v1

    .line 21
    aget-object v2, p1, v1

    .line 23
    const-string v3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 25
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    check-cast v2, [Ljava/lang/Object;

    .line 30
    add-int/lit8 p3, p3, -0x5

    .line 32
    invoke-direct {p0, v2, p2, p3}, Lg0/i;->G([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 35
    move-result-object p2

    .line 36
    const/16 p3, 0x1f

    .line 38
    if-ge v1, p3, :cond_4

    .line 40
    add-int/lit8 p3, v1, 0x1

    .line 42
    aget-object v2, p1, p3

    .line 44
    if-eqz v2, :cond_4

    .line 46
    invoke-direct {p0, p1}, Lg0/i;->w([Ljava/lang/Object;)Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_3

    .line 52
    const/4 v2, 0x0

    .line 53
    const/16 v3, 0x20

    .line 55
    invoke-static {p1, v2, p3, v3}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 58
    :cond_3
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    invoke-static {p1, v2, v0, v0, p3}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 65
    move-object p1, v2

    .line 66
    :cond_4
    aget-object p3, p1, v1

    .line 68
    if-eq p2, p3, :cond_5

    .line 70
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 73
    move-result-object p1

    .line 74
    aput-object p2, p1, v1

    .line 76
    :cond_5
    return-object p1
.end method

.method private final I([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    add-int/lit8 v0, p3, -0x1

    .line 3
    invoke-static {v0, p2}, Lg0/o;->a(II)I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x5

    .line 9
    if-ne p2, v2, :cond_0

    .line 11
    aget-object p2, p1, v0

    .line 13
    invoke-virtual {p4, p2}, Lg0/f;->b(Ljava/lang/Object;)V

    .line 16
    move-object p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    aget-object v3, p1, v0

    .line 20
    const-string v4, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 22
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    check-cast v3, [Ljava/lang/Object;

    .line 27
    sub-int/2addr p2, v2

    .line 28
    invoke-direct {p0, v3, p2, p3, p4}, Lg0/i;->I([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;

    .line 31
    move-result-object p2

    .line 32
    :goto_0
    if-nez p2, :cond_1

    .line 34
    if-nez v0, :cond_1

    .line 36
    return-object v1

    .line 37
    :cond_1
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    aput-object p2, p1, v0

    .line 43
    return-object p1
.end method

.method private final J([Ljava/lang/Object;II)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p3, :cond_1

    .line 5
    iput-object v1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 7
    if-nez p1, :cond_0

    .line 9
    new-array p1, v0, [Ljava/lang/Object;

    .line 11
    :cond_0
    iput-object p1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 13
    iput p2, p0, Lg0/i;->h:I

    .line 15
    iput p3, p0, Lg0/i;->d:I

    .line 17
    return-void

    .line 18
    :cond_1
    new-instance v2, Lg0/f;

    .line 20
    invoke-direct {v2, v1}, Lg0/f;-><init>(Ljava/lang/Object;)V

    .line 23
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 26
    invoke-direct {p0, p1, p3, p2, v2}, Lg0/i;->I([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 33
    invoke-virtual {v2}, Lg0/f;->a()Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    const-string v2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 39
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    check-cast v1, [Ljava/lang/Object;

    .line 44
    iput-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 46
    iput p2, p0, Lg0/i;->h:I

    .line 48
    const/4 p2, 0x1

    .line 49
    aget-object p2, p1, p2

    .line 51
    if-nez p2, :cond_2

    .line 53
    aget-object p1, p1, v0

    .line 55
    check-cast p1, [Ljava/lang/Object;

    .line 57
    iput-object p1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 59
    add-int/lit8 p3, p3, -0x5

    .line 61
    iput p3, p0, Lg0/i;->d:I

    .line 63
    return-void

    .line 64
    :cond_2
    iput-object p1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 66
    iput p3, p0, Lg0/i;->d:I

    .line 68
    return-void
.end method

.method private final M([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "II",
            "Ljava/util/Iterator<",
            "[",
            "Ljava/lang/Object;",
            ">;)[",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "invalid buffersIterator"

    .line 9
    invoke-static {v0}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ltz p3, :cond_1

    .line 16
    move v2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    move v2, v0

    .line 19
    :goto_0
    if-nez v2, :cond_2

    .line 21
    const-string v2, "negative shift"

    .line 23
    invoke-static {v2}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 26
    :cond_2
    if-nez p3, :cond_3

    .line 28
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, [Ljava/lang/Object;

    .line 34
    return-object p1

    .line 35
    :cond_3
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    invoke-static {p2, p3}, Lg0/o;->a(II)I

    .line 42
    move-result v2

    .line 43
    aget-object v3, p1, v2

    .line 45
    check-cast v3, [Ljava/lang/Object;

    .line 47
    add-int/lit8 p3, p3, -0x5

    .line 49
    invoke-direct {p0, v3, p2, p3, p4}, Lg0/i;->M([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;

    .line 52
    move-result-object p2

    .line 53
    aput-object p2, p1, v2

    .line 55
    :goto_1
    add-int/2addr v2, v1

    .line 56
    const/16 p2, 0x20

    .line 58
    if-ge v2, p2, :cond_4

    .line 60
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_4

    .line 66
    aget-object p2, p1, v2

    .line 68
    check-cast p2, [Ljava/lang/Object;

    .line 70
    invoke-direct {p0, p2, v0, p3, p4}, Lg0/i;->M([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;

    .line 73
    move-result-object p2

    .line 74
    aput-object p2, p1, v2

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    return-object p1
.end method

.method private final O([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    invoke-static {p3}, Lkotlin/jvm/internal/ArrayIteratorKt;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    .line 4
    move-result-object p3

    .line 5
    shr-int/lit8 v0, p2, 0x5

    .line 7
    iget v1, p0, Lg0/i;->d:I

    .line 9
    const/4 v2, 0x1

    .line 10
    shl-int v3, v2, v1

    .line 12
    if-ge v0, v3, :cond_0

    .line 14
    invoke-direct {p0, p1, p2, v1, p3}, Lg0/i;->M([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_1

    .line 29
    iget p2, p0, Lg0/i;->d:I

    .line 31
    add-int/lit8 p2, p2, 0x5

    .line 33
    iput p2, p0, Lg0/i;->d:I

    .line 35
    invoke-direct {p0, p1}, Lg0/i;->F(Ljava/lang/Object;)[Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    iget p2, p0, Lg0/i;->d:I

    .line 41
    shl-int v0, v2, p2

    .line 43
    invoke-direct {p0, p1, v0, p2, p3}, Lg0/i;->M([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-object p1
.end method

.method private final Q([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    shr-int/lit8 v0, v0, 0x5

    .line 7
    iget v1, p0, Lg0/i;->d:I

    .line 9
    const/4 v2, 0x1

    .line 10
    shl-int v3, v2, v1

    .line 12
    if-le v0, v3, :cond_0

    .line 14
    invoke-direct {p0, p1}, Lg0/i;->F(Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    iget v0, p0, Lg0/i;->d:I

    .line 20
    add-int/lit8 v0, v0, 0x5

    .line 22
    invoke-direct {p0, p1, p2, v0}, Lg0/i;->S([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 28
    iput-object p3, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 30
    iget p1, p0, Lg0/i;->d:I

    .line 32
    add-int/lit8 p1, p1, 0x5

    .line 34
    iput p1, p0, Lg0/i;->d:I

    .line 36
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 39
    move-result p1

    .line 40
    add-int/2addr p1, v2

    .line 41
    iput p1, p0, Lg0/i;->h:I

    .line 43
    return-void

    .line 44
    :cond_0
    if-nez p1, :cond_1

    .line 46
    iput-object p2, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 48
    iput-object p3, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 50
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 53
    move-result p1

    .line 54
    add-int/2addr p1, v2

    .line 55
    iput p1, p0, Lg0/i;->h:I

    .line 57
    return-void

    .line 58
    :cond_1
    invoke-direct {p0, p1, p2, v1}, Lg0/i;->S([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 64
    iput-object p3, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 66
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 69
    move-result p1

    .line 70
    add-int/2addr p1, v2

    .line 71
    iput p1, p0, Lg0/i;->h:I

    .line 73
    return-void
.end method

.method private final S([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    invoke-static {v0, p3}, Lg0/o;->a(II)I

    .line 10
    move-result v0

    .line 11
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    const/4 v1, 0x5

    .line 16
    if-ne p3, v1, :cond_0

    .line 18
    aput-object p2, p1, v0

    .line 20
    return-object p1

    .line 21
    :cond_0
    aget-object v2, p1, v0

    .line 23
    check-cast v2, [Ljava/lang/Object;

    .line 25
    sub-int/2addr p3, v1

    .line 26
    invoke-direct {p0, v2, p2, p3}, Lg0/i;->S([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 29
    move-result-object p2

    .line 30
    aput-object p2, p1, v0

    .line 32
    return-object p1
.end method

.method private final U(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILg0/f;Ljava/util/List;Ljava/util/List;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TE;",
            "Ljava/lang/Boolean;",
            ">;[",
            "Ljava/lang/Object;",
            "II",
            "Lg0/f;",
            "Ljava/util/List<",
            "[",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "[",
            "Ljava/lang/Object;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lg0/i;->w([Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p6, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_0
    invoke-virtual {p5}, Lg0/f;->a()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    const-string v1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    check-cast v0, [Ljava/lang/Object;

    .line 21
    const/4 v1, 0x0

    .line 22
    move-object v3, v0

    .line 23
    move v2, v1

    .line 24
    :goto_0
    if-ge v2, p3, :cond_4

    .line 26
    aget-object v4, p2, v2

    .line 28
    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v5

    .line 32
    check-cast v5, Ljava/lang/Boolean;

    .line 34
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    move-result v5

    .line 38
    if-nez v5, :cond_3

    .line 40
    const/16 v5, 0x20

    .line 42
    if-ne p4, v5, :cond_2

    .line 44
    move-object p4, p6

    .line 45
    check-cast p4, Ljava/util/Collection;

    .line 47
    invoke-interface {p4}, Ljava/util/Collection;->isEmpty()Z

    .line 50
    move-result p4

    .line 51
    if-nez p4, :cond_1

    .line 53
    invoke-interface {p6}, Ljava/util/List;->size()I

    .line 56
    move-result p4

    .line 57
    add-int/lit8 p4, p4, -0x1

    .line 59
    invoke-interface {p6, p4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 62
    move-result-object p4

    .line 63
    check-cast p4, [Ljava/lang/Object;

    .line 65
    :goto_1
    move-object v3, p4

    .line 66
    goto :goto_2

    .line 67
    :cond_1
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    .line 70
    move-result-object p4

    .line 71
    goto :goto_1

    .line 72
    :goto_2
    move p4, v1

    .line 73
    :cond_2
    add-int/lit8 v5, p4, 0x1

    .line 75
    aput-object v4, v3, p4

    .line 77
    move p4, v5

    .line 78
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_4
    invoke-virtual {p5, v3}, Lg0/f;->b(Ljava/lang/Object;)V

    .line 84
    invoke-virtual {p5}, Lg0/f;->a()Ljava/lang/Object;

    .line 87
    move-result-object p1

    .line 88
    if-eq v0, p1, :cond_5

    .line 90
    invoke-interface {p7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    :cond_5
    return p4
.end method

.method private final X(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILg0/f;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TE;",
            "Ljava/lang/Boolean;",
            ">;[",
            "Ljava/lang/Object;",
            "I",
            "Lg0/f;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v2, p2

    .line 3
    move v3, p3

    .line 4
    move v1, v0

    .line 5
    :goto_0
    if-ge v0, p3, :cond_2

    .line 7
    aget-object v4, p2, v0

    .line 9
    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v5

    .line 13
    check-cast v5, Ljava/lang/Boolean;

    .line 15
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    move-result v5

    .line 19
    if-eqz v5, :cond_0

    .line 21
    if-nez v1, :cond_1

    .line 23
    invoke-direct {p0, p2}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    const/4 v1, 0x1

    .line 28
    move v3, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    if-eqz v1, :cond_1

    .line 32
    add-int/lit8 v5, v3, 0x1

    .line 34
    aput-object v4, v2, v3

    .line 36
    move v3, v5

    .line 37
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {p4, v2}, Lg0/f;->b(Ljava/lang/Object;)V

    .line 43
    return v3
.end method

.method private final Y(Lkotlin/jvm/functions/Function1;)Z
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TE;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lg0/i;->q0()I

    .line 4
    move-result v8

    .line 5
    new-instance v5, Lg0/f;

    .line 7
    const/4 v9, 0x0

    .line 8
    invoke-direct {v5, v9}, Lg0/f;-><init>(Ljava/lang/Object;)V

    .line 11
    iget-object v2, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v10, 0x1

    .line 15
    if-nez v2, :cond_1

    .line 17
    invoke-direct {p0, p1, v8, v5}, Lg0/i;->c0(Lkotlin/jvm/functions/Function1;ILg0/f;)I

    .line 20
    move-result v1

    .line 21
    if-eq v1, v8, :cond_0

    .line 23
    return v10

    .line 24
    :cond_0
    return v3

    .line 25
    :cond_1
    invoke-direct {p0, v3}, Lg0/i;->x(I)Ljava/util/ListIterator;

    .line 28
    move-result-object v11

    .line 29
    const/16 v12, 0x20

    .line 31
    move v2, v12

    .line 32
    :goto_0
    if-ne v2, v12, :cond_2

    .line 34
    invoke-interface {v11}, Ljava/util/ListIterator;->hasNext()Z

    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 40
    invoke-interface {v11}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 43
    move-result-object v2

    .line 44
    check-cast v2, [Ljava/lang/Object;

    .line 46
    invoke-direct {p0, p1, v2, v12, v5}, Lg0/i;->X(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILg0/f;)I

    .line 49
    move-result v2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    if-ne v2, v12, :cond_5

    .line 53
    invoke-interface {v11}, Ljava/util/ListIterator;->hasNext()Z

    .line 56
    invoke-direct {p0, p1, v8, v5}, Lg0/i;->c0(Lkotlin/jvm/functions/Function1;ILg0/f;)I

    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_3

    .line 62
    iget-object v2, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 64
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 67
    move-result v4

    .line 68
    iget v5, p0, Lg0/i;->d:I

    .line 70
    invoke-direct {p0, v2, v4, v5}, Lg0/i;->J([Ljava/lang/Object;II)V

    .line 73
    :cond_3
    if-eq v1, v8, :cond_4

    .line 75
    return v10

    .line 76
    :cond_4
    return v3

    .line 77
    :cond_5
    invoke-interface {v11}, Ljava/util/ListIterator;->previousIndex()I

    .line 80
    move-result v3

    .line 81
    shl-int/lit8 v13, v3, 0x5

    .line 83
    new-instance v7, Ljava/util/ArrayList;

    .line 85
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 88
    new-instance v6, Ljava/util/ArrayList;

    .line 90
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 93
    move v4, v2

    .line 94
    :goto_1
    invoke-interface {v11}, Ljava/util/ListIterator;->hasNext()Z

    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_6

    .line 100
    invoke-interface {v11}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 103
    move-result-object v2

    .line 104
    check-cast v2, [Ljava/lang/Object;

    .line 106
    const/16 v3, 0x20

    .line 108
    move-object v0, p0

    .line 109
    move-object v1, p1

    .line 110
    invoke-direct/range {v0 .. v7}, Lg0/i;->U(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILg0/f;Ljava/util/List;Ljava/util/List;)I

    .line 113
    move-result v4

    .line 114
    goto :goto_1

    .line 115
    :cond_6
    iget-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 117
    move-object v0, p0

    .line 118
    move-object v1, p1

    .line 119
    move v3, v8

    .line 120
    invoke-direct/range {v0 .. v7}, Lg0/i;->U(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILg0/f;Ljava/util/List;Ljava/util/List;)I

    .line 123
    move-result v1

    .line 124
    invoke-virtual {v5}, Lg0/f;->a()Ljava/lang/Object;

    .line 127
    move-result-object v2

    .line 128
    const-string v3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 130
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    check-cast v2, [Ljava/lang/Object;

    .line 135
    invoke-static {v2, v9, v1, v12}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 138
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_7

    .line 144
    iget-object v3, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 146
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 149
    goto :goto_2

    .line 150
    :cond_7
    iget-object v3, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 152
    iget v4, p0, Lg0/i;->d:I

    .line 154
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 157
    move-result-object v5

    .line 158
    invoke-direct {p0, v3, v13, v4, v5}, Lg0/i;->M([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;

    .line 161
    move-result-object v3

    .line 162
    :goto_2
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 165
    move-result v4

    .line 166
    shl-int/lit8 v4, v4, 0x5

    .line 168
    add-int/2addr v13, v4

    .line 169
    invoke-direct {p0, v3, v13}, Lg0/i;->j0([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 172
    move-result-object v3

    .line 173
    iput-object v3, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 175
    iput-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 177
    add-int/2addr v13, v1

    .line 178
    iput v13, p0, Lg0/i;->h:I

    .line 180
    return v10
.end method

.method private static final a0(Ljava/util/Collection;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final c0(Lkotlin/jvm/functions/Function1;ILg0/f;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TE;",
            "Ljava/lang/Boolean;",
            ">;I",
            "Lg0/f;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 3
    invoke-direct {p0, p1, v0, p2, p3}, Lg0/i;->X(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILg0/f;)I

    .line 6
    move-result p1

    .line 7
    if-ne p1, p2, :cond_0

    .line 9
    return p2

    .line 10
    :cond_0
    invoke-virtual {p3}, Lg0/f;->a()Ljava/lang/Object;

    .line 13
    move-result-object p3

    .line 14
    const-string v0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 16
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    check-cast p3, [Ljava/lang/Object;

    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-static {p3, v0, p1, p2}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 25
    iput-object p3, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 27
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 30
    move-result p3

    .line 31
    sub-int/2addr p2, p1

    .line 32
    sub-int/2addr p3, p2

    .line 33
    iput p3, p0, Lg0/i;->h:I

    .line 35
    return p1
.end method

.method public static e(Ljava/util/Collection;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final h0([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    invoke-static {p3, p2}, Lg0/o;->a(II)I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x1f

    .line 7
    if-nez p2, :cond_0

    .line 9
    aget-object p2, p1, v0

    .line 11
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 14
    move-result-object p3

    .line 15
    add-int/lit8 v2, v0, 0x1

    .line 17
    const/16 v3, 0x20

    .line 19
    invoke-static {p1, p3, v0, v2, v3}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 22
    invoke-virtual {p4}, Lg0/f;->a()Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    aput-object p1, p3, v1

    .line 28
    invoke-virtual {p4, p2}, Lg0/f;->b(Ljava/lang/Object;)V

    .line 31
    return-object p3

    .line 32
    :cond_0
    aget-object v2, p1, v1

    .line 34
    if-nez v2, :cond_1

    .line 36
    invoke-direct {p0}, Lg0/i;->l0()I

    .line 39
    move-result v1

    .line 40
    add-int/lit8 v1, v1, -0x1

    .line 42
    invoke-static {v1, p2}, Lg0/o;->a(II)I

    .line 45
    move-result v1

    .line 46
    :cond_1
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 49
    move-result-object p1

    .line 50
    add-int/lit8 p2, p2, -0x5

    .line 52
    add-int/lit8 v2, v0, 0x1

    .line 54
    const-string v3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 56
    if-gt v2, v1, :cond_2

    .line 58
    :goto_0
    aget-object v4, p1, v1

    .line 60
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    check-cast v4, [Ljava/lang/Object;

    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-direct {p0, v4, p2, v5, p4}, Lg0/i;->h0([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;

    .line 69
    move-result-object v4

    .line 70
    aput-object v4, p1, v1

    .line 72
    if-eq v1, v2, :cond_2

    .line 74
    add-int/lit8 v1, v1, -0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    aget-object v1, p1, v0

    .line 79
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    check-cast v1, [Ljava/lang/Object;

    .line 84
    invoke-direct {p0, v1, p2, p3, p4}, Lg0/i;->h0([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;

    .line 87
    move-result-object p2

    .line 88
    aput-object p2, p1, v0

    .line 90
    return-object p1
.end method

.method private final i(I)[Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lg0/i;->l0()I

    .line 4
    move-result v0

    .line 5
    if-gt v0, p1, :cond_0

    .line 7
    iget-object p1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    iget v1, p0, Lg0/i;->d:I

    .line 17
    :goto_0
    if-lez v1, :cond_1

    .line 19
    invoke-static {p1, v1}, Lg0/o;->a(II)I

    .line 22
    move-result v2

    .line 23
    aget-object v0, v0, v2

    .line 25
    const-string v2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 27
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    check-cast v0, [Ljava/lang/Object;

    .line 32
    add-int/lit8 v1, v1, -0x5

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-object v0
.end method

.method private final i0([Ljava/lang/Object;III)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    sub-int/2addr v0, p2

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    iget-object p4, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 11
    const/4 v0, 0x0

    .line 12
    aget-object p4, p4, v0

    .line 14
    invoke-direct {p0, p1, p2, p3}, Lg0/i;->J([Ljava/lang/Object;II)V

    .line 17
    return-object p4

    .line 18
    :cond_0
    iget-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 20
    aget-object v3, v2, p4

    .line 22
    invoke-direct {p0, v2}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 25
    move-result-object v4

    .line 26
    add-int/lit8 v5, p4, 0x1

    .line 28
    invoke-static {v2, v4, p4, v5, v0}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 31
    add-int/lit8 p4, v0, -0x1

    .line 33
    const/4 v2, 0x0

    .line 34
    aput-object v2, v4, p4

    .line 36
    iput-object p1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 38
    iput-object v4, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 40
    add-int/2addr p2, v0

    .line 41
    sub-int/2addr p2, v1

    .line 42
    iput p2, p0, Lg0/i;->h:I

    .line 44
    iput p3, p0, Lg0/i;->d:I

    .line 46
    return-object v3
.end method

.method private final j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "I",
            "Ljava/util/Iterator<",
            "+",
            "Ljava/lang/Object;",
            ">;)[",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    const/16 v0, 0x20

    .line 3
    if-ge p2, v0, :cond_0

    .line 5
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    add-int/lit8 v0, p2, 0x1

    .line 13
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    aput-object v1, p1, p2

    .line 19
    move p2, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-object p1
.end method

.method private final j0([Ljava/lang/Object;I)[Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x1f

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 7
    move v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 12
    const-string v0, "invalid size"

    .line 14
    invoke-static {v0}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 17
    :cond_1
    if-nez p2, :cond_2

    .line 19
    iput v2, p0, Lg0/i;->d:I

    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_2
    sub-int/2addr p2, v1

    .line 24
    :goto_1
    iget v0, p0, Lg0/i;->d:I

    .line 26
    shr-int v1, p2, v0

    .line 28
    if-nez v1, :cond_3

    .line 30
    add-int/lit8 v0, v0, -0x5

    .line 32
    iput v0, p0, Lg0/i;->d:I

    .line 34
    aget-object p1, p1, v2

    .line 36
    const-string v0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 38
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    check-cast p1, [Ljava/lang/Object;

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-direct {p0, p1, p2, v0}, Lg0/i;->G([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method private final l0()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x20

    .line 7
    if-gt v0, v1, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Lg0/o;->d(I)I

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method private final m0([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "IITE;",
            "Lg0/f;",
            ")[",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p3, p2}, Lg0/o;->a(II)I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    if-nez p2, :cond_1

    .line 11
    if-eq v1, p1, :cond_0

    .line 13
    iget p1, p0, Ljava/util/AbstractList;->modCount:I

    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 17
    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    .line 19
    :cond_0
    aget-object p1, v1, v0

    .line 21
    invoke-virtual {p5, p1}, Lg0/f;->b(Ljava/lang/Object;)V

    .line 24
    aput-object p4, v1, v0

    .line 26
    return-object v1

    .line 27
    :cond_1
    aget-object p1, v1, v0

    .line 29
    const-string v2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 31
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    move-object v4, p1

    .line 35
    check-cast v4, [Ljava/lang/Object;

    .line 37
    add-int/lit8 v5, p2, -0x5

    .line 39
    move-object v3, p0

    .line 40
    move v6, p3

    .line 41
    move-object v7, p4

    .line 42
    move-object v8, p5

    .line 43
    invoke-direct/range {v3 .. v8}, Lg0/i;->m0([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    aput-object p1, v1, v0

    .line 49
    return-object v1
.end method

.method private final o0(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-direct {p0}, Lg0/i;->l0()I

    .line 8
    move-result v0

    .line 9
    shr-int/lit8 v0, v0, 0x5

    .line 11
    invoke-direct {p0, v0}, Lg0/i;->x(I)Ljava/util/ListIterator;

    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/ListIterator;->previousIndex()I

    .line 18
    move-result v1

    .line 19
    if-eq v1, p1, :cond_0

    .line 21
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, [Ljava/lang/Object;

    .line 27
    rsub-int/lit8 v2, p2, 0x20

    .line 29
    const/4 v3, 0x0

    .line 30
    const/16 v4, 0x20

    .line 32
    invoke-static {v1, p5, v3, v2, v4}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 35
    invoke-direct {p0, v1, p2}, Lg0/i;->B([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 38
    move-result-object p5

    .line 39
    add-int/lit8 p4, p4, -0x1

    .line 41
    aput-object p5, p3, p4

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, [Ljava/lang/Object;

    .line 50
    return-object p1

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 53
    const-string p2, "root is null"

    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    throw p1
.end method

.method private final p0(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;I[",
            "Ljava/lang/Object;",
            "I[[",
            "Ljava/lang/Object;",
            "I[",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-lt p6, v1, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    if-nez v2, :cond_1

    .line 10
    const-string v2, "requires at least one nullBuffer"

    .line 12
    invoke-static {v2}, Landroidx/compose/runtime/z5;->d(Ljava/lang/String;)V

    .line 15
    :cond_1
    invoke-direct {p0, p3}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 18
    move-result-object p3

    .line 19
    aput-object p3, p5, v0

    .line 21
    and-int/lit8 v2, p2, 0x1f

    .line 23
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 26
    move-result v3

    .line 27
    add-int/2addr v3, p2

    .line 28
    sub-int/2addr v3, v1

    .line 29
    and-int/lit8 p2, v3, 0x1f

    .line 31
    sub-int v3, p4, v2

    .line 33
    add-int/2addr v3, p2

    .line 34
    const/16 v4, 0x20

    .line 36
    if-ge v3, v4, :cond_2

    .line 38
    add-int/2addr p2, v1

    .line 39
    invoke-static {p3, p7, p2, v2, p4}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    add-int/lit8 v3, v3, -0x1f

    .line 45
    if-ne p6, v1, :cond_3

    .line 47
    move-object v4, p3

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    .line 52
    move-result-object v4

    .line 53
    add-int/lit8 p6, p6, -0x1

    .line 55
    aput-object v4, p5, p6

    .line 57
    :goto_1
    sub-int v3, p4, v3

    .line 59
    invoke-static {p3, p7, v0, v3, p4}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 62
    add-int/2addr p2, v1

    .line 63
    invoke-static {p3, v4, p2, v2, v3}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 66
    move-object p7, v4

    .line 67
    :goto_2
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p0, p3, v2, p1}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    .line 74
    :goto_3
    if-ge v1, p6, :cond_4

    .line 76
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    .line 79
    move-result-object p2

    .line 80
    invoke-direct {p0, p2, v0, p1}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    .line 83
    aput-object p2, p5, v1

    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    invoke-direct {p0, p7, v0, p1}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    .line 91
    return-void
.end method

.method private final q(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;II[[",
            "Ljava/lang/Object;",
            "I[",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 3
    if-eqz v1, :cond_1

    .line 5
    shr-int/lit8 v1, p2, 0x5

    .line 7
    move-object v0, p0

    .line 8
    move v2, p3

    .line 9
    move-object v3, p4

    .line 10
    move v4, p5

    .line 11
    move-object v5, p6

    .line 12
    invoke-direct/range {v0 .. v5}, Lg0/i;->o0(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    invoke-direct {p0}, Lg0/i;->l0()I

    .line 19
    move-result v0

    .line 20
    shr-int/lit8 v0, v0, 0x5

    .line 22
    add-int/lit8 v0, v0, -0x1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    sub-int v6, p5, v0

    .line 27
    if-ge v6, p5, :cond_0

    .line 29
    aget-object v0, p4, v6

    .line 31
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 34
    move-object v7, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v7, p6

    .line 37
    :goto_0
    const/16 v4, 0x20

    .line 39
    move-object v0, p0

    .line 40
    move-object v1, p1

    .line 41
    move-object v5, p4

    .line 42
    move-object v3, v2

    .line 43
    move v2, p2

    .line 44
    invoke-direct/range {v0 .. v7}, Lg0/i;->p0(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V

    .line 47
    return-void

    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    const-string v1, "root is null"

    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw v0
.end method

.method private final q0()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lg0/i;->r0(I)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private final r0(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    if-gt p1, v0, :cond_0

    .line 5
    return p1

    .line 6
    :cond_0
    invoke-static {p1}, Lg0/o;->d(I)I

    .line 9
    move-result v0

    .line 10
    sub-int/2addr p1, v0

    .line 11
    return p1
.end method

.method private final s([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    invoke-static {p3, p2}, Lg0/o;->a(II)I

    .line 4
    move-result v0

    .line 5
    if-nez p2, :cond_0

    .line 7
    const/16 p2, 0x1f

    .line 9
    aget-object p3, p1, p2

    .line 11
    invoke-virtual {p5, p3}, Lg0/f;->b(Ljava/lang/Object;)V

    .line 14
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    move-result-object p3

    .line 18
    add-int/lit8 p5, v0, 0x1

    .line 20
    invoke-static {p1, p3, p5, v0, p2}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 23
    aput-object p4, p3, v0

    .line 25
    return-object p3

    .line 26
    :cond_0
    invoke-direct {p0, p1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    add-int/lit8 v3, p2, -0x5

    .line 32
    aget-object p2, p1, v0

    .line 34
    const-string v7, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    .line 36
    invoke-static {p2, v7}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    move-object v2, p2

    .line 40
    check-cast v2, [Ljava/lang/Object;

    .line 42
    move-object v1, p0

    .line 43
    move v4, p3

    .line 44
    move-object v5, p4

    .line 45
    move-object v6, p5

    .line 46
    invoke-direct/range {v1 .. v6}, Lg0/i;->s([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;

    .line 49
    move-result-object p2

    .line 50
    aput-object p2, p1, v0

    .line 52
    :goto_0
    add-int/lit8 v0, v0, 0x1

    .line 54
    const/16 p2, 0x20

    .line 56
    if-ge v0, p2, :cond_1

    .line 58
    aget-object p2, p1, v0

    .line 60
    if-eqz p2, :cond_1

    .line 62
    invoke-static {p2, v7}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    move-object v2, p2

    .line 66
    check-cast v2, [Ljava/lang/Object;

    .line 68
    invoke-virtual {v6}, Lg0/f;->a()Ljava/lang/Object;

    .line 71
    move-result-object v5

    .line 72
    const/4 v4, 0x0

    .line 73
    move-object v1, p0

    .line 74
    invoke-direct/range {v1 .. v6}, Lg0/i;->s([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;

    .line 77
    move-result-object p2

    .line 78
    aput-object p2, p1, v0

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    return-object p1
.end method

.method private final t([Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "ITE;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lg0/i;->q0()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 7
    invoke-direct {p0, v1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    const/16 v2, 0x20

    .line 13
    if-ge v0, v2, :cond_0

    .line 15
    iget-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 17
    add-int/lit8 v3, p2, 0x1

    .line 19
    invoke-static {v2, v1, v3, p2, v0}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 22
    aput-object p3, v1, p2

    .line 24
    iput-object p1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 26
    iput-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 28
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 31
    move-result p1

    .line 32
    add-int/lit8 p1, p1, 0x1

    .line 34
    iput p1, p0, Lg0/i;->h:I

    .line 36
    return-void

    .line 37
    :cond_0
    iget-object v0, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 39
    const/16 v2, 0x1f

    .line 41
    aget-object v3, v0, v2

    .line 43
    add-int/lit8 v4, p2, 0x1

    .line 45
    invoke-static {v0, v1, v4, p2, v2}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 48
    aput-object p3, v1, p2

    .line 50
    invoke-direct {p0, v3}, Lg0/i;->F(Ljava/lang/Object;)[Ljava/lang/Object;

    .line 53
    move-result-object p2

    .line 54
    invoke-direct {p0, p1, v1, p2}, Lg0/i;->Q([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 57
    return-void
.end method

.method private final w([Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/16 v1, 0x21

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/16 v0, 0x20

    .line 8
    aget-object p1, p1, v0

    .line 10
    iget-object v0, p0, Lg0/i;->e:Li0/f;

    .line 12
    if-ne p1, v0, :cond_0

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private final x(I)Ljava/util/ListIterator;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "[",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-direct {p0}, Lg0/i;->l0()I

    .line 8
    move-result v1

    .line 9
    shr-int/lit8 v1, v1, 0x5

    .line 11
    invoke-static {p1, v1}, Li0/e;->b(II)V

    .line 14
    iget v2, p0, Lg0/i;->d:I

    .line 16
    if-nez v2, :cond_0

    .line 18
    new-instance v1, Lg0/l;

    .line 20
    invoke-direct {v1, v0, p1}, Lg0/l;-><init>(Ljava/lang/Object;I)V

    .line 23
    return-object v1

    .line 24
    :cond_0
    div-int/lit8 v2, v2, 0x5

    .line 26
    new-instance v3, Lg0/n;

    .line 28
    invoke-direct {v3, v0, p1, v1, v2}, Lg0/n;-><init>([Ljava/lang/Object;III)V

    .line 31
    return-object v3

    .line 32
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    const-string v0, "Invalid root"

    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    throw p1
.end method

.method private final z([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Lg0/i;->w([Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    return-object p1

    .line 15
    :cond_1
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    array-length v0, p1

    .line 20
    const/16 v1, 0x20

    .line 22
    if-le v0, v1, :cond_2

    .line 24
    move v5, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    move v5, v0

    .line 27
    :goto_0
    const/4 v6, 0x6

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    move-object v1, p1

    .line 32
    invoke-static/range {v1 .. v7}, Lkotlin/collections/ArraysKt;->K0([Ljava/lang/Object;[Ljava/lang/Object;IIIILjava/lang/Object;)[Ljava/lang/Object;

    .line 35
    return-object v2
.end method


# virtual methods
.method public add(ILjava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v0

    .line 2
    invoke-static {p1, v0}, Li0/e;->b(II)V

    .line 3
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v0

    if-ne p1, v0, :cond_0

    .line 4
    invoke-virtual {p0, p2}, Lg0/i;->add(Ljava/lang/Object;)Z

    return-void

    .line 5
    :cond_0
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 6
    invoke-direct {p0}, Lg0/i;->l0()I

    move-result v0

    if-lt p1, v0, :cond_1

    .line 7
    iget-object v1, p0, Lg0/i;->f:[Ljava/lang/Object;

    sub-int/2addr p1, v0

    invoke-direct {p0, v1, p1, p2}, Lg0/i;->t([Ljava/lang/Object;ILjava/lang/Object;)V

    return-void

    .line 8
    :cond_1
    new-instance v7, Lg0/f;

    const/4 v0, 0x0

    invoke-direct {v7, v0}, Lg0/f;-><init>(Ljava/lang/Object;)V

    .line 9
    iget-object v3, p0, Lg0/i;->f:[Ljava/lang/Object;

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget v4, p0, Lg0/i;->d:I

    move-object v2, p0

    move v5, p1

    move-object v6, p2

    invoke-direct/range {v2 .. v7}, Lg0/i;->s([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x0

    .line 10
    invoke-virtual {v7}, Lg0/f;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lg0/i;->t([Ljava/lang/Object;ILjava/lang/Object;)V

    return-void
.end method

.method public add(Ljava/lang/Object;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .prologue
    .line 11
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 12
    invoke-direct {p0}, Lg0/i;->q0()I

    move-result v0

    const/16 v2, 0x20

    if-ge v0, v2, :cond_0

    .line 13
    iget-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0, v2}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    .line 14
    aput-object p1, v2, v0

    .line 15
    iput-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 16
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result p1

    add-int/2addr p1, v1

    .line 17
    iput p1, p0, Lg0/i;->h:I

    goto :goto_0

    .line 18
    :cond_0
    invoke-direct {p0, p1}, Lg0/i;->F(Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    .line 19
    iget-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    iget-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0, v0, v2, p1}, Lg0/i;->Q([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V

    :goto_0
    return v1
.end method

.method public addAll(ILjava/util/Collection;)Z
    .locals 13
    .param p2    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+TE;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v0

    .line 2
    invoke-static {p1, v0}, Li0/e;->b(II)V

    .line 3
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v0

    if-ne p1, v0, :cond_0

    .line 4
    invoke-virtual {p0, p2}, Lg0/i;->addAll(Ljava/util/Collection;)Z

    move-result p1

    return p1

    .line 5
    :cond_0
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    return v1

    .line 6
    :cond_1
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    const/4 v2, 0x1

    add-int/2addr v0, v2

    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    shr-int/lit8 v0, p1, 0x5

    shl-int/lit8 v0, v0, 0x5

    .line 7
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v3

    sub-int/2addr v3, v0

    .line 8
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result v4

    add-int/2addr v4, v3

    sub-int/2addr v4, v2

    div-int/lit8 v10, v4, 0x20

    if-nez v10, :cond_2

    and-int/lit8 v0, p1, 0x1f

    .line 9
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result v1

    add-int/2addr v1, p1

    sub-int/2addr v1, v2

    and-int/lit8 p1, v1, 0x1f

    .line 10
    iget-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0, v1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    add-int/2addr p1, v2

    invoke-direct {p0}, Lg0/i;->q0()I

    move-result v4

    invoke-static {v1, v3, p1, v0, v4}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 11
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-direct {p0, v3, v0, p1}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    .line 12
    iput-object v3, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 13
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result p1

    .line 14
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    add-int/2addr p2, p1

    iput p2, p0, Lg0/i;->h:I

    return v2

    .line 15
    :cond_2
    new-array v7, v10, [[Ljava/lang/Object;

    .line 16
    invoke-direct {p0}, Lg0/i;->q0()I

    move-result v9

    .line 17
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v3

    .line 18
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result v4

    add-int/2addr v4, v3

    invoke-direct {p0, v4}, Lg0/i;->r0(I)I

    move-result v3

    .line 19
    invoke-direct {p0}, Lg0/i;->l0()I

    move-result v4

    if-lt p1, v4, :cond_3

    .line 20
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    move-result-object v12

    .line 21
    iget-object v8, p0, Lg0/i;->g:[Ljava/lang/Object;

    move-object v5, p0

    move-object v6, p2

    move v11, v10

    move-object v10, v7

    move v7, p1

    invoke-direct/range {v5 .. v12}, Lg0/i;->p0(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V

    move-object v7, v10

    goto :goto_0

    :cond_3
    move-object v5, p0

    move-object v6, p2

    if-le v3, v9, :cond_4

    sub-int v8, v3, v9

    .line 22
    iget-object p2, v5, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0, p2, v8}, Lg0/i;->B([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v11

    move-object v9, v7

    move v7, p1

    .line 23
    invoke-direct/range {v5 .. v11}, Lg0/i;->q(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V

    move-object v7, v9

    move-object v12, v11

    goto :goto_0

    .line 24
    :cond_4
    iget-object p2, v5, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    move-result-object v12

    sub-int v3, v9, v3

    invoke-static {p2, v12, v1, v3, v9}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    rsub-int/lit8 p2, v3, 0x20

    .line 25
    iget-object v1, v5, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0, v1, p2}, Lg0/i;->B([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v9

    add-int/lit8 v8, v10, -0x1

    .line 26
    aput-object v9, v7, v8

    move-object v3, v5

    move-object v4, v6

    move v5, p1

    move v6, p2

    .line 27
    invoke-direct/range {v3 .. v9}, Lg0/i;->q(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V

    move-object v5, v3

    move-object v6, v4

    .line 28
    :goto_0
    iget-object p1, v5, Lg0/i;->f:[Ljava/lang/Object;

    invoke-direct {p0, p1, v0, v7}, Lg0/i;->O([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    iput-object p1, v5, Lg0/i;->f:[Ljava/lang/Object;

    .line 29
    iput-object v12, v5, Lg0/i;->g:[Ljava/lang/Object;

    .line 30
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result p1

    .line 31
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result p2

    add-int/2addr p2, p1

    iput p2, v5, Lg0/i;->h:I

    return v2
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 7
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;)Z"
        }
    .end annotation

    .prologue
    .line 32
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    .line 33
    :cond_0
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    const/4 v2, 0x1

    add-int/2addr v0, v2

    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 34
    invoke-direct {p0}, Lg0/i;->q0()I

    move-result v0

    .line 35
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    rsub-int/lit8 v4, v0, 0x20

    .line 36
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v5

    if-lt v4, v5, :cond_1

    .line 37
    iget-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0, v1}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    invoke-direct {p0, v1, v0, v3}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    iput-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 38
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v0

    .line 39
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    add-int/2addr p1, v0

    iput p1, p0, Lg0/i;->h:I

    goto :goto_1

    .line 40
    :cond_1
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v4

    add-int/2addr v4, v0

    sub-int/2addr v4, v2

    div-int/lit8 v4, v4, 0x20

    .line 41
    new-array v5, v4, [[Ljava/lang/Object;

    .line 42
    iget-object v6, p0, Lg0/i;->g:[Ljava/lang/Object;

    invoke-direct {p0, v6}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v6

    invoke-direct {p0, v6, v0, v3}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    aput-object v6, v5, v1

    move v0, v2

    :goto_0
    if-ge v0, v4, :cond_2

    .line 43
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    move-result-object v6

    invoke-direct {p0, v6, v1, v3}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    aput-object v6, v5, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 44
    :cond_2
    iget-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    invoke-direct {p0}, Lg0/i;->l0()I

    move-result v4

    invoke-direct {p0, v0, v4, v5}, Lg0/i;->O([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 45
    invoke-direct {p0}, Lg0/i;->E()[Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, v0, v1, v3}, Lg0/i;->j([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;

    iput-object v0, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 46
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v0

    .line 47
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    add-int/2addr p1, v0

    iput p1, p0, Lg0/i;->h:I

    :goto_1
    return v2
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lg0/i;->h:I

    .line 3
    return v0
.end method

.method public bridge synthetic build()Landroidx/compose/runtime/external/kotlinx/collections/immutable/f;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->build()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    move-result-object v0

    return-object v0
.end method

.method public build()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    iget-object v1, p0, Lg0/i;->b:[Ljava/lang/Object;

    if-ne v0, v1, :cond_0

    iget-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    iget-object v2, p0, Lg0/i;->c:[Ljava/lang/Object;

    if-ne v1, v2, :cond_0

    .line 3
    iget-object v0, p0, Lg0/i;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    goto :goto_0

    .line 4
    :cond_0
    new-instance v1, Li0/f;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v1, p0, Lg0/i;->e:Li0/f;

    .line 7
    iput-object v0, p0, Lg0/i;->b:[Ljava/lang/Object;

    .line 8
    iget-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    iput-object v1, p0, Lg0/i;->c:[Ljava/lang/Object;

    if-nez v0, :cond_2

    .line 9
    array-length v0, v1

    if-nez v0, :cond_1

    .line 10
    invoke-static {}, Lg0/o;->b()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    move-result-object v0

    goto :goto_0

    .line 11
    :cond_1
    new-instance v0, Lg0/m;

    iget-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 12
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v2

    .line 13
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v2, "copyOf(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lg0/m;-><init>([Ljava/lang/Object;)V

    goto :goto_0

    .line 14
    :cond_2
    new-instance v0, Lg0/g;

    iget-object v1, p0, Lg0/i;->f:[Ljava/lang/Object;

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    iget-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 15
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v3

    .line 16
    iget v4, p0, Lg0/i;->d:I

    invoke-direct {v0, v1, v2, v3, v4}, Lg0/g;-><init>([Ljava/lang/Object;[Ljava/lang/Object;II)V

    .line 17
    :goto_0
    iput-object v0, p0, Lg0/i;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    return-object v0
.end method

.method public c(I)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1, v0}, Li0/e;->a(II)V

    .line 8
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 12
    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 14
    invoke-direct {p0}, Lg0/i;->l0()I

    .line 17
    move-result v0

    .line 18
    if-lt p1, v0, :cond_0

    .line 20
    iget-object v1, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 22
    iget v2, p0, Lg0/i;->d:I

    .line 24
    sub-int/2addr p1, v0

    .line 25
    invoke-direct {p0, v1, v0, v2, p1}, Lg0/i;->i0([Ljava/lang/Object;III)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    new-instance v1, Lg0/f;

    .line 32
    iget-object v2, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 34
    const/4 v3, 0x0

    .line 35
    aget-object v2, v2, v3

    .line 37
    invoke-direct {v1, v2}, Lg0/f;-><init>(Ljava/lang/Object;)V

    .line 40
    iget-object v2, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 42
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 45
    iget v4, p0, Lg0/i;->d:I

    .line 47
    invoke-direct {p0, v2, v4, p1, v1}, Lg0/i;->h0([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    iget v2, p0, Lg0/i;->d:I

    .line 53
    invoke-direct {p0, p1, v0, v2, v3}, Lg0/i;->i0([Ljava/lang/Object;III)Ljava/lang/Object;

    .line 56
    invoke-virtual {v1}, Lg0/f;->a()Ljava/lang/Object;

    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public final e0(Lkotlin/jvm/functions/Function1;)Z
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TE;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lg0/i;->Y(Lkotlin/jvm/functions/Function1;)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 11
    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 13
    :cond_0
    return p1
.end method

.method public get(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1, v0}, Li0/e;->a(II)V

    .line 8
    invoke-direct {p0, p1}, Lg0/i;->i(I)[Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    and-int/lit8 p1, p1, 0x1f

    .line 14
    aget-object p1, v0, p1

    .line 16
    return-object p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lg0/i;->listIterator(I)Ljava/util/ListIterator;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 3
    return v0
.end method

.method public listIterator()Ljava/util/ListIterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ListIterator<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lg0/i;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    return-object v0
.end method

.method public listIterator(I)Ljava/util/ListIterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    move-result v0

    .line 2
    invoke-static {p1, v0}, Li0/e;->b(II)V

    .line 3
    new-instance v0, Lg0/k;

    invoke-direct {v0, p0, p1}, Lg0/k;-><init>(Lg0/i;I)V

    return-object v0
.end method

.method public final m()[Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lg0/i;->d:I

    .line 3
    return v0
.end method

.method public final n0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lg0/i;->d:I

    .line 3
    return-void
.end method

.method public final o()[Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lg0/h;

    .line 3
    invoke-direct {v0, p1}, Lg0/h;-><init>(Ljava/util/Collection;)V

    .line 6
    invoke-virtual {p0, v0}, Lg0/i;->e0(Lkotlin/jvm/functions/Function1;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/i;->b()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1, v0}, Li0/e;->a(II)V

    .line 8
    invoke-direct {p0}, Lg0/i;->l0()I

    .line 11
    move-result v0

    .line 12
    if-gt v0, p1, :cond_1

    .line 14
    iget-object v0, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 16
    invoke-direct {p0, v0}, Lg0/i;->z([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 22
    if-eq v0, v1, :cond_0

    .line 24
    iget v1, p0, Ljava/util/AbstractList;->modCount:I

    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 28
    iput v1, p0, Ljava/util/AbstractList;->modCount:I

    .line 30
    :cond_0
    and-int/lit8 p1, p1, 0x1f

    .line 32
    aget-object v1, v0, p1

    .line 34
    aput-object p2, v0, p1

    .line 36
    iput-object v0, p0, Lg0/i;->g:[Ljava/lang/Object;

    .line 38
    return-object v1

    .line 39
    :cond_1
    new-instance v7, Lg0/f;

    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-direct {v7, v0}, Lg0/f;-><init>(Ljava/lang/Object;)V

    .line 45
    iget-object v3, p0, Lg0/i;->f:[Ljava/lang/Object;

    .line 47
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 50
    iget v4, p0, Lg0/i;->d:I

    .line 52
    move-object v2, p0

    .line 53
    move v5, p1

    .line 54
    move-object v6, p2

    .line 55
    invoke-direct/range {v2 .. v7}, Lg0/i;->m0([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    iput-object p1, v2, Lg0/i;->f:[Ljava/lang/Object;

    .line 61
    invoke-virtual {v7}, Lg0/f;->a()Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method
