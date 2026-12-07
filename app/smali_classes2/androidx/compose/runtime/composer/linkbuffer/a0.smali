.class final Landroidx/compose/runtime/composer/linkbuffer/a0;
.super Ljava/lang/Object;
.source "SlotTable.kt"

# interfaces
.implements Landroidx/compose/runtime/tooling/q;
.implements Ljava/lang/Iterable;
.implements Lkotlin/jvm/internal/markers/KMappedMarker;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/tooling/q;",
        "Ljava/lang/Iterable<",
        "Landroidx/compose/runtime/tooling/q;",
        ">;",
        "Lkotlin/jvm/internal/markers/KMappedMarker;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableGroup\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 4 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1271:1\n544#2,13:1272\n557#2,3:1286\n560#2,4:1290\n564#2,4:1295\n544#2,11:1299\n702#2,2:1311\n704#2:1314\n705#2:1317\n555#2,2:1318\n557#2,3:1321\n560#2,4:1325\n564#2,4:1330\n527#2,10:1334\n537#2,5:1345\n542#2:1354\n528#2:1355\n949#3:1285\n955#3:1289\n961#3:1310\n1080#3:1313\n1082#3:1315\n1077#3:1316\n949#3:1320\n955#3:1324\n952#3:1344\n84#4:1294\n84#4:1329\n1395#5,4:1350\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableGroup\n*L\n853#1:1272,13\n853#1:1286,3\n853#1:1290,4\n853#1:1295,4\n860#1:1299,11\n863#1:1311,2\n863#1:1314\n863#1:1317\n860#1:1318,2\n860#1:1321,3\n860#1:1325,4\n860#1:1330,4\n880#1:1334,10\n880#1:1345,5\n880#1:1354\n880#1:1355\n853#1:1285\n853#1:1289\n861#1:1310\n863#1:1313\n863#1:1315\n863#1:1316\n860#1:1320\n860#1:1324\n880#1:1344\n853#1:1294\n860#1:1329\n880#1:1350,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010(\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0012\n\u0002\u0010\u000e\n\u0002\u0008\u000f\u0008\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00010\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0016\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u000eH\u0096\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0096\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\u001aR\u0017\u0010\u0008\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010 \u001a\u0004\u0008#\u0010\u001aR\u0014\u0010$\u001a\u00020\u00168VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010%R\u0014\u0010(\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010\'R\u0016\u0010+\u001a\u0004\u0018\u00010)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010\'R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010/R\u0014\u00101\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010\'R\u001a\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u0010/R\u0014\u00105\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u0010\u001aR\u0014\u00107\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00086\u0010\u001a\u00a8\u00068"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/a0;",
        "Landroidx/compose/runtime/tooling/q;",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "table",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "group",
        "version",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/r;II)V",
        "",
        "E",
        "()V",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "",
        "identityToFind",
        "l",
        "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "a",
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "x",
        "()Landroidx/compose/runtime/composer/linkbuffer/r;",
        "b",
        "I",
        "w",
        "c",
        "B",
        "isEmpty",
        "()Z",
        "getKey",
        "()Ljava/lang/Object;",
        "key",
        "",
        "()Ljava/lang/String;",
        "sourceInfo",
        "z",
        "node",
        "getData",
        "()Ljava/lang/Iterable;",
        "data",
        "identity",
        "n",
        "compositionGroups",
        "e",
        "groupSize",
        "q",
        "slotsSize",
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
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableGroup\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 4 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1271:1\n544#2,13:1272\n557#2,3:1286\n560#2,4:1290\n564#2,4:1295\n544#2,11:1299\n702#2,2:1311\n704#2:1314\n705#2:1317\n555#2,2:1318\n557#2,3:1321\n560#2,4:1325\n564#2,4:1330\n527#2,10:1334\n537#2,5:1345\n542#2:1354\n528#2:1355\n949#3:1285\n955#3:1289\n961#3:1310\n1080#3:1313\n1082#3:1315\n1077#3:1316\n949#3:1320\n955#3:1324\n952#3:1344\n84#4:1294\n84#4:1329\n1395#5,4:1350\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableGroup\n*L\n853#1:1272,13\n853#1:1286,3\n853#1:1290,4\n853#1:1295,4\n860#1:1299,11\n863#1:1311,2\n863#1:1314\n863#1:1317\n860#1:1318,2\n860#1:1321,3\n860#1:1325,4\n860#1:1330,4\n880#1:1334,10\n880#1:1345,5\n880#1:1354\n880#1:1355\n853#1:1285\n853#1:1289\n861#1:1310\n863#1:1313\n863#1:1315\n863#1:1316\n860#1:1320\n860#1:1324\n880#1:1344\n853#1:1294\n860#1:1329\n880#1:1350,4\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/composer/linkbuffer/r;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:I


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/r;II)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/r;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 4
    iput p3, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/r;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/r;->z0()I

    move-result p3

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/a0;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;II)V

    return-void
.end method

.method private final E()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->z0()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->c:I

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    invoke-static {}, Landroidx/compose/runtime/composer/linkbuffer/d0;->t()V

    .line 14
    :cond_0
    return-void
.end method

.method private static final s(Landroidx/compose/runtime/composer/linkbuffer/a0;Landroidx/compose/runtime/composer/linkbuffer/k;)Landroidx/compose/runtime/tooling/q;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->y(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_4

    .line 13
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 16
    move-result p1

    .line 17
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 19
    if-ne p1, v1, :cond_0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 25
    move-result-object v0

    .line 26
    add-int/lit8 v1, p1, 0x2

    .line 28
    aget v1, v0, v1

    .line 30
    :goto_0
    if-lez v1, :cond_2

    .line 32
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 34
    if-ne v1, v2, :cond_1

    .line 36
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/a0;

    .line 38
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 40
    iget p0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->c:I

    .line 42
    invoke-direct {v0, v1, p1, p0}, Landroidx/compose/runtime/composer/linkbuffer/a0;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;II)V

    .line 45
    return-object v0

    .line 46
    :cond_1
    add-int/lit8 v1, v1, 0x2

    .line 48
    aget v1, v0, v1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    if-eqz v1, :cond_3

    .line 53
    const/4 p0, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 p0, 0x0

    .line 56
    :goto_1
    if-nez p0, :cond_4

    .line 58
    const-string p0, "Traversing parent of group not in the slot table: "

    .line 60
    invoke-static {p0, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 63
    :cond_4
    const/4 p0, 0x0

    .line 64
    return-object p0
.end method

.method private static final t(Landroidx/compose/runtime/tooling/q;I)Landroidx/compose/runtime/tooling/q;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/tooling/j;->n()Ljava/lang/Iterable;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, Lkotlin/collections/CollectionsKt;->g2(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroidx/compose/runtime/tooling/q;

    .line 15
    return-object p0
.end method


# virtual methods
.method public final B()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->c:I

    .line 3
    return v0
.end method

.method public b()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/a0;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->e(I)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->C0(I)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 14
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 16
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/composer/linkbuffer/r;->A0(I)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    instance-of v2, v0, Ljava/lang/String;

    .line 22
    if-eqz v2, :cond_0

    .line 24
    check-cast v0, Ljava/lang/String;

    .line 26
    return-object v0

    .line 27
    :cond_0
    return-object v1

    .line 28
    :cond_1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 30
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 33
    move-result-object v0

    .line 34
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 36
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/composer/linkbuffer/t;->R(I)Landroidx/compose/runtime/composer/linkbuffer/m;

    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 42
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/m;->e()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_2
    return-object v1
.end method

.method public e()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ltz v1, :cond_3

    .line 12
    new-instance v3, Landroidx/compose/runtime/a3;

    .line 14
    invoke-direct {v3}, Landroidx/compose/runtime/a3;-><init>()V

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 20
    move-result-object v0

    .line 21
    move v4, v1

    .line 22
    :goto_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    if-eq v4, v1, :cond_0

    .line 26
    add-int/lit8 v5, v4, 0x1

    .line 28
    aget v5, v0, v5

    .line 30
    if-ltz v5, :cond_0

    .line 32
    invoke-virtual {v3, v5}, Landroidx/compose/runtime/a3;->l(I)V

    .line 35
    :cond_0
    add-int/lit8 v4, v4, 0x3

    .line 37
    aget v4, v0, v4

    .line 39
    if-ltz v4, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget v4, v3, Landroidx/compose/runtime/a3;->b:I

    .line 44
    if-nez v4, :cond_2

    .line 46
    return v2

    .line 47
    :cond_2
    invoke-virtual {v3}, Landroidx/compose/runtime/a3;->j()I

    .line 50
    move-result v4

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    return v2
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/composer/linkbuffer/a0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/runtime/composer/linkbuffer/a0;

    .line 7
    iget v0, p1, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 9
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    iget v0, p1, Landroidx/compose/runtime/composer/linkbuffer/a0;->c:I

    .line 15
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->c:I

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    iget-object p1, p1, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 21
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method public getData()Ljava/lang/Iterable;
    .locals 4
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
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 9
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->R(I)Landroidx/compose/runtime/composer/linkbuffer/m;

    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/g0;

    .line 17
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 19
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 21
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/composer/linkbuffer/g0;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;ILandroidx/compose/runtime/composer/linkbuffer/m;)V

    .line 24
    return-object v1

    .line 25
    :cond_0
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/d;

    .line 27
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 29
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 31
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/composer/linkbuffer/d;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;I)V

    .line 34
    return-object v0
.end method

.method public getKey()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->F0(I)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 13
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 15
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->D0(I)I

    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object v0

    .line 23
    :cond_0
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 8
    move-result v1

    .line 9
    mul-int/lit8 v1, v1, 0x1f

    .line 11
    add-int/2addr v1, v0

    .line 12
    return v1
.end method

.method public isEmpty()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->n0(I)I

    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 5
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
    invoke-direct {p0}, Landroidx/compose/runtime/composer/linkbuffer/a0;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->R(I)Landroidx/compose/runtime/composer/linkbuffer/m;

    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/h0;

    .line 20
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 22
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 24
    new-instance v4, Landroidx/compose/runtime/composer/linkbuffer/b;

    .line 26
    invoke-direct {v4, v3}, Landroidx/compose/runtime/composer/linkbuffer/b;-><init>(I)V

    .line 29
    invoke-direct {v1, v2, v3, v0, v4}, Landroidx/compose/runtime/composer/linkbuffer/h0;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;ILandroidx/compose/runtime/composer/linkbuffer/m;Landroidx/compose/runtime/composer/linkbuffer/i0;)V

    .line 32
    return-object v1

    .line 33
    :cond_0
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/i;

    .line 35
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 37
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 39
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/composer/linkbuffer/r;->n0(I)I

    .line 42
    move-result v2

    .line 43
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/composer/linkbuffer/i;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;I)V

    .line 46
    return-object v0
.end method

.method public l(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 7
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/a0;->s(Landroidx/compose/runtime/composer/linkbuffer/a0;Landroidx/compose/runtime/composer/linkbuffer/k;)Landroidx/compose/runtime/tooling/q;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    instance-of v0, p1, Landroidx/compose/runtime/composer/linkbuffer/k0;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    check-cast p1, Landroidx/compose/runtime/composer/linkbuffer/k0;

    .line 19
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k0;->f()Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Landroidx/compose/runtime/composer/linkbuffer/a0;->l(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;

    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k0;->e()I

    .line 32
    move-result p1

    .line 33
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/a0;->t(Landroidx/compose/runtime/tooling/q;I)Landroidx/compose/runtime/tooling/q;

    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_1
    return-object v1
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

.method public q()I
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ltz v1, :cond_6

    .line 12
    new-instance v3, Landroidx/compose/runtime/a3;

    .line 14
    invoke-direct {v3}, Landroidx/compose/runtime/a3;-><init>()V

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 20
    move-result-object v0

    .line 21
    move v4, v1

    .line 22
    move v5, v2

    .line 23
    :goto_0
    iget-object v6, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 25
    invoke-virtual {v6}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 28
    move-result-object v6

    .line 29
    invoke-virtual {v6}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 32
    move-result-object v6

    .line 33
    add-int/lit8 v7, v4, 0x5

    .line 35
    aget v6, v6, v7

    .line 37
    const/4 v7, -0x1

    .line 38
    if-eq v6, v7, :cond_2

    .line 40
    iget-object v8, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 42
    invoke-virtual {v8}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 45
    move-result-object v8

    .line 46
    if-ne v6, v7, :cond_0

    .line 48
    move v7, v2

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    and-int/lit8 v7, v6, 0xf

    .line 52
    add-int/lit8 v7, v7, 0x1

    .line 54
    const/16 v9, 0xf

    .line 56
    if-le v7, v9, :cond_1

    .line 58
    invoke-static {v8}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 61
    move-result-object v7

    .line 62
    shr-int/lit8 v6, v6, 0x4

    .line 64
    invoke-virtual {v7, v6}, Landroidx/collection/h0;->n(I)I

    .line 67
    move-result v7

    .line 68
    :cond_1
    :goto_1
    add-int/2addr v5, v7

    .line 69
    :cond_2
    if-eq v4, v1, :cond_3

    .line 71
    add-int/lit8 v6, v4, 0x1

    .line 73
    aget v6, v0, v6

    .line 75
    if-ltz v6, :cond_3

    .line 77
    invoke-virtual {v3, v6}, Landroidx/compose/runtime/a3;->l(I)V

    .line 80
    :cond_3
    add-int/lit8 v4, v4, 0x3

    .line 82
    aget v4, v0, v4

    .line 84
    if-ltz v4, :cond_4

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    iget v4, v3, Landroidx/compose/runtime/a3;->b:I

    .line 89
    if-nez v4, :cond_5

    .line 91
    return v5

    .line 92
    :cond_5
    invoke-virtual {v3}, Landroidx/compose/runtime/a3;->j()I

    .line 95
    move-result v4

    .line 96
    goto :goto_0

    .line 97
    :cond_6
    return v2
.end method

.method public final w()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 3
    return v0
.end method

.method public final x()Landroidx/compose/runtime/composer/linkbuffer/r;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    return-object v0
.end method

.method public z()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->a:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a0;->b:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->E0(I)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
