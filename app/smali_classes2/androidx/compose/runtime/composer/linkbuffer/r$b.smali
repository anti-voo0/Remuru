.class public final Landroidx/compose/runtime/composer/linkbuffer/r$b;
.super Ljava/lang/Object;
.source "SlotTable.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/composer/linkbuffer/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 4 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 5 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 6 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n*L\n1#1,1271:1\n946#2:1272\n958#2:1273\n961#2:1274\n955#2:1290\n955#2:1294\n949#2:1298\n961#2:1300\n529#3:1275\n529#3:1277\n529#3:1279\n529#3:1281\n529#3:1282\n529#3:1283\n529#3:1284\n529#3:1285\n529#3:1286\n529#3:1287\n529#3:1288\n529#3:1289\n169#4:1276\n178#4:1278\n162#4:1280\n324#5:1291\n518#6,2:1292\n520#6,3:1295\n524#6:1299\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup\n*L\n606#1:1272\n609#1:1273\n612#1:1274\n668#1:1290\n670#1:1294\n670#1:1298\n675#1:1300\n616#1:1275\n622#1:1277\n628#1:1279\n633#1:1281\n636#1:1282\n639#1:1283\n642#1:1284\n645#1:1285\n648#1:1286\n651#1:1287\n665#1:1288\n666#1:1289\n617#1:1276\n623#1:1278\n629#1:1280\n670#1:1291\n670#1:1292,2\n670#1:1295,3\n670#1:1299\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0010\u0008\u0080\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000cR\u001b\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u000e0\r8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u000cR\u0011\u0010\u0017\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u000cR\u0015\u0010\u001b\u001a\u00060\u0018R\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001dR\u0013\u0010 \u001a\u0004\u0018\u00010\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010\u001dR\u0013\u0010\"\u001a\u0004\u0018\u00010\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008!\u0010\u001dR\u0011\u0010&\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010%R\u0011\u0010(\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010%R\u0011\u0010*\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008)\u0010%R\u0011\u0010,\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010%R\u0011\u0010.\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010%R\u0011\u00100\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008/\u0010%R\u0011\u00102\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u00081\u0010%\u00a8\u00063"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/r$b;",
        "",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "address",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/r;I)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "I",
        "()I",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "c",
        "()Ljava/util/List;",
        "children",
        "l",
        "slots",
        "h",
        "key",
        "d",
        "flags",
        "Landroidx/compose/runtime/composer/linkbuffer/r$c;",
        "k",
        "()Landroidx/compose/runtime/composer/linkbuffer/r$c;",
        "slotRange",
        "j",
        "()Ljava/lang/Object;",
        "objectKey",
        "i",
        "node",
        "b",
        "aux",
        "",
        "n",
        "()Z",
        "isNode",
        "m",
        "isMovableContent",
        "e",
        "hasMovableContent",
        "p",
        "isSubComposition",
        "g",
        "hasSubComposition",
        "o",
        "isRecomposeRequired",
        "f",
        "hasRecomposeRequired",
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
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 4 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 5 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 6 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n*L\n1#1,1271:1\n946#2:1272\n958#2:1273\n961#2:1274\n955#2:1290\n955#2:1294\n949#2:1298\n961#2:1300\n529#3:1275\n529#3:1277\n529#3:1279\n529#3:1281\n529#3:1282\n529#3:1283\n529#3:1284\n529#3:1285\n529#3:1286\n529#3:1287\n529#3:1288\n529#3:1289\n169#4:1276\n178#4:1278\n162#4:1280\n324#5:1291\n518#6,2:1292\n520#6,3:1295\n524#6:1299\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugGroup\n*L\n606#1:1272\n609#1:1273\n612#1:1274\n668#1:1290\n670#1:1294\n670#1:1298\n675#1:1300\n616#1:1275\n622#1:1277\n628#1:1279\n633#1:1281\n636#1:1282\n639#1:1283\n642#1:1284\n645#1:1285\n648#1:1286\n651#1:1287\n665#1:1288\n666#1:1289\n617#1:1276\n623#1:1278\n629#1:1280\n670#1:1291\n670#1:1292,2\n670#1:1295,3\n670#1:1299\n*E\n"
    }
.end annotation


# instance fields
.field private final a:I

.field final synthetic b:Landroidx/compose/runtime/composer/linkbuffer/r;


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/r;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->a:I

    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->a:I

    .line 3
    return v0
.end method

.method public final b()Ljava/lang/Object;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x2000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 12
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->Y(Landroidx/compose/runtime/composer/linkbuffer/r;)[Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->k()Landroidx/compose/runtime/composer/linkbuffer/r$c;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 27
    move-result v2

    .line 28
    const/high16 v3, 0x1800000

    .line 30
    and-int/2addr v2, v3

    .line 31
    invoke-static {v2}, Ljava/lang/Integer;->bitCount(I)I

    .line 34
    move-result v2

    .line 35
    add-int/2addr v2, v1

    .line 36
    aget-object v0, v0, v2

    .line 38
    return-object v0

    .line 39
    :cond_0
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 41
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method public final c()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/composer/linkbuffer/r$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$b$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, p0, v2}, Landroidx/compose/runtime/composer/linkbuffer/r$b$a;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;Landroidx/compose/runtime/composer/linkbuffer/r$b;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->b(Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->I3(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public final d()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->X(Landroidx/compose/runtime/composer/linkbuffer/r;)[I

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->a:I

    .line 9
    add-int/lit8 v1, v1, 0x4

    .line 11
    aget v0, v0, v1

    .line 13
    return v0
.end method

.method public final e()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x20000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final f()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x8000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final g()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final h()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->X(Landroidx/compose/runtime/composer/linkbuffer/r;)[I

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->a:I

    .line 9
    aget v0, v0, v1

    .line 11
    return v0
.end method

.method public final i()Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x800000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 12
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->Y(Landroidx/compose/runtime/composer/linkbuffer/r;)[Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->k()Landroidx/compose/runtime/composer/linkbuffer/r$c;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 27
    aget-object v0, v0, v1

    .line 29
    return-object v0

    .line 30
    :cond_0
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 32
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x1000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 12
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->Y(Landroidx/compose/runtime/composer/linkbuffer/r;)[Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->k()Landroidx/compose/runtime/composer/linkbuffer/r$c;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 27
    move-result v2

    .line 28
    const/high16 v3, 0x800000

    .line 30
    and-int/2addr v2, v3

    .line 31
    invoke-static {v2}, Ljava/lang/Integer;->bitCount(I)I

    .line 34
    move-result v2

    .line 35
    add-int/2addr v2, v1

    .line 36
    aget-object v0, v0, v2

    .line 38
    return-object v0

    .line 39
    :cond_0
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 41
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method public final k()Landroidx/compose/runtime/composer/linkbuffer/r$c;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 5
    invoke-static {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->X(Landroidx/compose/runtime/composer/linkbuffer/r;)[I

    .line 8
    move-result-object v2

    .line 9
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->a:I

    .line 11
    add-int/lit8 v3, v3, 0x5

    .line 13
    aget v2, v2, v3

    .line 15
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/composer/linkbuffer/r$c;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;I)V

    .line 18
    return-object v0
.end method

.method public final l()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p0, v1, v2}, Landroidx/compose/runtime/composer/linkbuffer/r$b$b;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r$b;Landroidx/compose/runtime/composer/linkbuffer/r;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->b(Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->I3(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public final m()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x10000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final n()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x800000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final o()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x4000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public final p()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x4000000

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "Group("

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->h()I

    .line 13
    move-result v2

    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 20
    move-result v2

    .line 21
    const/high16 v3, -0x4000000

    .line 23
    and-int/2addr v2, v3

    .line 24
    if-eqz v2, :cond_5

    .line 26
    const-string v2, ", flags="

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->m()Z

    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 37
    const/16 v2, 0x43

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->e()Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 48
    const/16 v2, 0x63

    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->p()Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 59
    const/16 v2, 0x53

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 64
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->g()Z

    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_3

    .line 70
    const/16 v2, 0x73

    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->o()Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_4

    .line 81
    const/16 v2, 0x52

    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 86
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->f()Z

    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_5

    .line 92
    const/16 v2, 0x72

    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 97
    :cond_5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 100
    move-result v2

    .line 101
    const/high16 v3, 0x1000000

    .line 103
    and-int/2addr v2, v3

    .line 104
    if-ne v2, v3, :cond_6

    .line 106
    const-string v2, ", object key"

    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    :cond_6
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->d()I

    .line 114
    move-result v2

    .line 115
    const/high16 v3, 0x2000000

    .line 117
    and-int/2addr v2, v3

    .line 118
    if-ne v2, v3, :cond_7

    .line 120
    const-string v2, ", aux"

    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    :cond_7
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->n()Z

    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_8

    .line 131
    const-string v2, ", node"

    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    :cond_8
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->X(Landroidx/compose/runtime/composer/linkbuffer/r;)[I

    .line 139
    move-result-object v2

    .line 140
    iget v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->a:I

    .line 142
    add-int/lit8 v4, v3, 0x3

    .line 144
    aget v2, v2, v4

    .line 146
    const-string v4, ", "

    .line 148
    const/4 v5, -0x1

    .line 149
    if-eq v2, v5, :cond_b

    .line 151
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 158
    move-result-object v2

    .line 159
    add-int/lit8 v3, v3, 0x3

    .line 161
    aget v3, v2, v3

    .line 163
    const/4 v6, 0x0

    .line 164
    :goto_0
    if-lez v3, :cond_9

    .line 166
    add-int/lit8 v6, v6, 0x1

    .line 168
    add-int/lit8 v3, v3, 0x1

    .line 170
    aget v3, v2, v3

    .line 172
    goto :goto_0

    .line 173
    :cond_9
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 179
    const/4 v2, 0x1

    .line 180
    if-ne v6, v2, :cond_a

    .line 182
    const-string v2, " child"

    .line 184
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    goto :goto_2

    .line 188
    :cond_a
    const-string v2, " children"

    .line 190
    goto :goto_1

    .line 191
    :cond_b
    :goto_2
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->X(Landroidx/compose/runtime/composer/linkbuffer/r;)[I

    .line 194
    move-result-object v0

    .line 195
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r$b;->a:I

    .line 197
    add-int/lit8 v2, v2, 0x5

    .line 199
    aget v0, v0, v2

    .line 201
    if-eq v0, v5, :cond_c

    .line 203
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$b;->k()Landroidx/compose/runtime/composer/linkbuffer/r$c;

    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r$c;->d()I

    .line 213
    move-result v0

    .line 214
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 217
    const-string v0, " slots"

    .line 219
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    :cond_c
    const/16 v0, 0x29

    .line 224
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 227
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 230
    move-result-object v0

    .line 231
    return-object v0
.end method
