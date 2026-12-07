.class public final Landroidx/compose/runtime/composer/linkbuffer/r$c;
.super Ljava/lang/Object;
.source "SlotTable.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/composer/linkbuffer/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugSlotRange\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n*L\n1#1,1271:1\n1077#2:1272\n1080#2:1275\n1082#2:1277\n1077#2:1278\n702#3,2:1273\n704#3:1276\n705#3:1279\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugSlotRange\n*L\n687#1:1272\n690#1:1275\n690#1:1277\n690#1:1278\n690#1:1273,2\n690#1:1276\n690#1:1279\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0080\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\nR\u0011\u0010\r\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\n\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/r$c;",
        "",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/SlotRange;",
        "range",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/r;I)V",
        "a",
        "I",
        "c",
        "()I",
        "address",
        "d",
        "size",
        "b",
        "end",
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
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugSlotRange\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n*L\n1#1,1271:1\n1077#2:1272\n1080#2:1275\n1082#2:1277\n1077#2:1278\n702#3,2:1273\n704#3:1276\n705#3:1279\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$DebugSlotRange\n*L\n687#1:1272\n690#1:1275\n690#1:1277\n690#1:1278\n690#1:1273,2\n690#1:1276\n690#1:1279\n*E\n"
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
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$c;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a:I

    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a:I

    .line 3
    shr-int/lit8 v0, v0, 0x4

    .line 5
    return v0
.end method

.method public final b()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a:I

    .line 3
    shr-int/lit8 v0, v0, 0x4

    .line 5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r$c;->d()I

    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    return v1
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r$c;->b:Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r$c;->a:I

    .line 9
    const/4 v2, -0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    and-int/lit8 v2, v1, 0xf

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 18
    const/16 v3, 0xf

    .line 20
    if-le v2, v3, :cond_1

    .line 22
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 25
    move-result-object v0

    .line 26
    shr-int/lit8 v1, v1, 0x4

    .line 28
    invoke-virtual {v0, v1}, Landroidx/collection/h0;->n(I)I

    .line 31
    move-result v0

    .line 32
    return v0

    .line 33
    :cond_1
    return v2
.end method
