.class final Landroidx/compose/runtime/composer/gapbuffer/o;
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
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableGroup\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,4244:1\n3950#2:4245\n4004#2:4246\n3944#2,4:4247\n4055#2:4258\n4055#2:4259\n191#3,7:4251\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableGroup\n*L\n3489#1:4245\n3490#1:4246\n3496#1:4247,4\n3527#1:4258\n3529#1:4259\n3507#1:4251,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010(\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0012\n\u0002\u0010\u000e\n\u0002\u0008\u000f\u0008\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00010\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0016\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0096\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\u001f\u001a\u0004\u0008\"\u0010\u0019R\u0014\u0010#\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010$R\u0014\u0010\'\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010(8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008!\u0010)R\u0016\u0010,\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010&R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010.R\u0014\u00100\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010&R\u001a\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00081\u0010.R\u0014\u00104\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u0010\u0019R\u0014\u00106\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00085\u0010\u0019\u00a8\u00067"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/o;",
        "Landroidx/compose/runtime/tooling/q;",
        "",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "table",
        "",
        "group",
        "version",
        "<init>",
        "(Landroidx/compose/runtime/composer/gapbuffer/n;II)V",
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
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "x",
        "()Landroidx/compose/runtime/composer/gapbuffer/n;",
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
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableGroup\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,4244:1\n3950#2:4245\n4004#2:4246\n3944#2,4:4247\n4055#2:4258\n4055#2:4259\n191#3,7:4251\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableGroup\n*L\n3489#1:4245\n3490#1:4246\n3496#1:4247,4\n3527#1:4258\n3529#1:4259\n3507#1:4251,7\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/composer/gapbuffer/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:I


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    iput p2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 4
    iput p3, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/n;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->x0()I

    move-result p3

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/runtime/composer/gapbuffer/o;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V

    return-void
.end method

.method private final E()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->x0()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->c:I

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    invoke-static {}, Landroidx/compose/runtime/composer/gapbuffer/p;->o0()V

    .line 14
    :cond_0
    return-void
.end method

.method private static final s(Landroidx/compose/runtime/composer/gapbuffer/o;Landroidx/compose/runtime/composer/gapbuffer/e;)Landroidx/compose/runtime/tooling/q;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 14
    move-result p1

    .line 15
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 17
    if-lt p1, v0, :cond_0

    .line 19
    sub-int v0, p1, v0

    .line 21
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 23
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 26
    move-result-object v1

    .line 27
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 29
    invoke-static {v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 32
    move-result v1

    .line 33
    if-ge v0, v1, :cond_0

    .line 35
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/o;

    .line 37
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 39
    iget p0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->c:I

    .line 41
    invoke-direct {v0, v1, p1, p0}, Landroidx/compose/runtime/composer/gapbuffer/o;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V

    .line 44
    return-object v0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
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
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->c:I

    .line 3
    return v0
.end method

.method public b()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/o;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->D0()Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 9
    move-result-object v0

    .line 10
    :try_start_0
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/l;->a(I)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 15
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->e()V

    .line 19
    return-object v1

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->e()V

    .line 24
    throw v1
.end method

.method public c()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->S0(I)Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/g;->e()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method

.method public e()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/composer/gapbuffer/o;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/runtime/composer/gapbuffer/o;

    .line 7
    iget v0, p1, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 9
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    iget v0, p1, Landroidx/compose/runtime/composer/gapbuffer/o;->c:I

    .line 15
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->c:I

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    iget-object p1, p1, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 21
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->S0(I)Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    new-instance v1, Landroidx/compose/runtime/composer/gapbuffer/r;

    .line 13
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 15
    iget v3, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 17
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/composer/gapbuffer/r;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;ILandroidx/compose/runtime/composer/gapbuffer/g;)V

    .line 20
    return-object v1

    .line 21
    :cond_0
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/d;

    .line 23
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 25
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 27
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/d;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;I)V

    .line 30
    return-object v0
.end method

.method public getKey()Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 9
    mul-int/lit8 v1, v1, 0x5

    .line 11
    add-int/lit8 v1, v1, 0x1

    .line 13
    aget v0, v0, v1

    .line 15
    const/high16 v1, 0x20000000

    .line 17
    and-int/2addr v0, v1

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->v0()[Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 28
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 31
    move-result-object v1

    .line 32
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 34
    invoke-static {v1, v2}, Landroidx/compose/runtime/composer/gapbuffer/p;->n([II)I

    .line 37
    move-result v1

    .line 38
    aget-object v0, v0, v1

    .line 40
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 43
    return-object v0

    .line 44
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 46
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 49
    move-result-object v0

    .line 50
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 52
    mul-int/lit8 v1, v1, 0x5

    .line 54
    aget v0, v0, v1

    .line 56
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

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
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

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

.method public iterator()Ljava/util/Iterator;
    .locals 6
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
    invoke-direct {p0}, Landroidx/compose/runtime/composer/gapbuffer/o;->E()V

    .line 4
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 6
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 8
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->S0(I)Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    new-instance v1, Landroidx/compose/runtime/composer/gapbuffer/s;

    .line 16
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 18
    iget v3, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 20
    new-instance v4, Landroidx/compose/runtime/composer/gapbuffer/a;

    .line 22
    invoke-direct {v4, v3}, Landroidx/compose/runtime/composer/gapbuffer/a;-><init>(I)V

    .line 25
    invoke-direct {v1, v2, v3, v0, v4}, Landroidx/compose/runtime/composer/gapbuffer/s;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;ILandroidx/compose/runtime/composer/gapbuffer/g;Landroidx/compose/runtime/composer/gapbuffer/t;)V

    .line 28
    return-object v1

    .line 29
    :cond_0
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/h;

    .line 31
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 33
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 35
    add-int/lit8 v3, v2, 0x1

    .line 37
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 40
    move-result-object v4

    .line 41
    iget v5, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 43
    invoke-static {v4, v5}, Landroidx/compose/runtime/composer/gapbuffer/p;->h([II)I

    .line 46
    move-result v4

    .line 47
    add-int/2addr v4, v2

    .line 48
    invoke-direct {v0, v1, v3, v4}, Landroidx/compose/runtime/composer/gapbuffer/h;-><init>(Landroidx/compose/runtime/composer/gapbuffer/n;II)V

    .line 51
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
    instance-of v0, p1, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 7
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/gapbuffer/o;->s(Landroidx/compose/runtime/composer/gapbuffer/o;Landroidx/compose/runtime/composer/gapbuffer/e;)Landroidx/compose/runtime/tooling/q;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    instance-of v0, p1, Landroidx/compose/runtime/composer/gapbuffer/v;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    check-cast p1, Landroidx/compose/runtime/composer/gapbuffer/v;

    .line 19
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/v;->f()Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Landroidx/compose/runtime/composer/gapbuffer/o;->l(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;

    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/gapbuffer/v;->e()I

    .line 32
    move-result p1

    .line 33
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/o;->t(Landroidx/compose/runtime/tooling/q;I)Landroidx/compose/runtime/tooling/q;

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
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/o;->e()I

    .line 6
    move-result v1

    .line 7
    add-int/2addr v0, v1

    .line 8
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 10
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->u0()I

    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 18
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 21
    move-result-object v1

    .line 22
    mul-int/lit8 v0, v0, 0x5

    .line 24
    add-int/lit8 v0, v0, 0x4

    .line 26
    aget v0, v1, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->q()I

    .line 34
    move-result v0

    .line 35
    :goto_0
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 37
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 40
    move-result-object v1

    .line 41
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 43
    mul-int/lit8 v2, v2, 0x5

    .line 45
    add-int/lit8 v2, v2, 0x4

    .line 47
    aget v1, v1, v2

    .line 49
    sub-int/2addr v0, v1

    .line 50
    return v0
.end method

.method public final w()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 3
    return v0
.end method

.method public final x()Landroidx/compose/runtime/composer/gapbuffer/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    return-object v0
.end method

.method public z()Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 9
    mul-int/lit8 v1, v1, 0x5

    .line 11
    add-int/lit8 v1, v1, 0x1

    .line 13
    aget v0, v0, v1

    .line 15
    const/high16 v1, 0x40000000    # 2.0f

    .line 17
    and-int/2addr v0, v1

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/n;->v0()[Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->a:Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 28
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/n;->s0()[I

    .line 31
    move-result-object v1

    .line 32
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/o;->b:I

    .line 34
    mul-int/lit8 v2, v2, 0x5

    .line 36
    add-int/lit8 v2, v2, 0x4

    .line 38
    aget v1, v1, v2

    .line 40
    aget-object v0, v0, v1

    .line 42
    return-object v0

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    return-object v0
.end method
