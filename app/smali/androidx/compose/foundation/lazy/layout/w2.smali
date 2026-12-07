.class public final Landroidx/compose/foundation/lazy/layout/w2;
.super Ljava/lang/Object;
.source "IntervalList.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/p;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/foundation/lazy/layout/p<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n165#1,4:212\n165#1,4:216\n165#1,4:226\n1107#2:205\n1085#2,2:206\n97#3,4:208\n97#3,4:220\n472#4:224\n472#4:225\n472#4:230\n1#5:231\n*S KotlinDebug\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n*L\n133#1:212,4\n134#1:216,4\n150#1:226,4\n94#1:205\n94#1:206,2\n112#1:208,4\n135#1:220,4\n140#1:224\n142#1:225\n159#1:230\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0018\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0082\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u000f\u001a\u00020\u000e*\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J9\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u000b0\u0017H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0096\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\tR \u0010\u001f\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00070\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR$\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00058\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010 \u001a\u0004\u0008!\u0010\"R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/w2;",
        "T",
        "Landroidx/compose/foundation/lazy/layout/p;",
        "<init>",
        "()V",
        "",
        "itemIndex",
        "Landroidx/compose/foundation/lazy/layout/p$a;",
        "f",
        "(I)Landroidx/compose/foundation/lazy/layout/p$a;",
        "index",
        "",
        "d",
        "(I)V",
        "",
        "e",
        "(Landroidx/compose/foundation/lazy/layout/p$a;I)Z",
        "size",
        "value",
        "c",
        "(ILjava/lang/Object;)V",
        "fromIndex",
        "toIndex",
        "Lkotlin/Function1;",
        "block",
        "b",
        "(IILkotlin/jvm/functions/Function1;)V",
        "get",
        "Landroidx/compose/runtime/collection/d;",
        "a",
        "Landroidx/compose/runtime/collection/d;",
        "intervals",
        "I",
        "m",
        "()I",
        "Landroidx/compose/foundation/lazy/layout/p$a;",
        "lastInterval",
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
        "SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n165#1,4:212\n165#1,4:216\n165#1,4:226\n1107#2:205\n1085#2,2:206\n97#3,4:208\n97#3,4:220\n472#4:224\n472#4:225\n472#4:230\n1#5:231\n*S KotlinDebug\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n*L\n133#1:212,4\n134#1:216,4\n150#1:226,4\n94#1:205\n94#1:206,2\n112#1:208,4\n135#1:220,4\n140#1:224\n142#1:225\n159#1:230\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/foundation/lazy/layout/p$a<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private c:Landroidx/compose/foundation/lazy/layout/p$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/p$a<",
            "+TT;>;"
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
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 6
    const/16 v1, 0x10

    .line 8
    new-array v1, v1, [Landroidx/compose/foundation/lazy/layout/p$a;

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/w2;->a:Landroidx/compose/runtime/collection/d;

    .line 16
    return-void
.end method

.method private final d(I)V
    .locals 2

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 5
    if-ge p1, v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    const-string v0, "Index "

    .line 10
    const-string v1, ", size "

    .line 12
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    move-result-object p1

    .line 16
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->k(Ljava/lang/String;)V

    .line 28
    return-void
.end method

.method private final e(Landroidx/compose/foundation/lazy/layout/p$a;I)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/p$a<",
            "+TT;>;I)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/p$a;->a()I

    .line 12
    move-result p1

    .line 13
    add-int/2addr p1, v1

    .line 14
    const/4 v1, 0x0

    .line 15
    if-ge p2, p1, :cond_0

    .line 17
    if-gt v0, p2, :cond_0

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    return v1
.end method

.method private final f(I)Landroidx/compose/foundation/lazy/layout/p$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Landroidx/compose/foundation/lazy/layout/p$a<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/w2;->c:Landroidx/compose/foundation/lazy/layout/p$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, v0, p1}, Landroidx/compose/foundation/lazy/layout/w2;->e(Landroidx/compose/foundation/lazy/layout/p$a;I)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/w2;->a:Landroidx/compose/runtime/collection/d;

    .line 14
    invoke-static {v0, p1}, Landroidx/compose/foundation/lazy/layout/q;->a(Landroidx/compose/runtime/collection/d;I)I

    .line 17
    move-result p1

    .line 18
    iget-object v0, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 20
    aget-object p1, v0, p1

    .line 22
    check-cast p1, Landroidx/compose/foundation/lazy/layout/p$a;

    .line 24
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/w2;->c:Landroidx/compose/foundation/lazy/layout/p$a;

    .line 26
    return-object p1
.end method


# virtual methods
.method public b(IILkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/p$a<",
            "+TT;>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, ", size "

    .line 3
    const-string v1, "Index "

    .line 5
    if-ltz p1, :cond_0

    .line 7
    iget v2, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 9
    if-ge p1, v2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {v1, p1, v0}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    move-result-object v2

    .line 16
    iget v3, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v2

    .line 25
    invoke-static {v2}, Landroidx/compose/foundation/internal/g;->k(Ljava/lang/String;)V

    .line 28
    :goto_0
    if-ltz p2, :cond_1

    .line 30
    iget v2, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 32
    if-ge p2, v2, :cond_1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-static {v1, p2, v0}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    move-result-object v0

    .line 39
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->k(Ljava/lang/String;)V

    .line 51
    :goto_1
    const/4 v0, 0x1

    .line 52
    if-lt p2, p1, :cond_2

    .line 54
    move v1, v0

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/4 v1, 0x0

    .line 57
    :goto_2
    if-nez v1, :cond_3

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    const-string v2, "toIndex ("

    .line 63
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    const-string v2, ") should be not smaller than fromIndex ("

    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    const/16 v2, 0x29

    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    move-result-object v1

    .line 86
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 89
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/w2;->a:Landroidx/compose/runtime/collection/d;

    .line 91
    invoke-static {v1, p1}, Landroidx/compose/foundation/lazy/layout/q;->a(Landroidx/compose/runtime/collection/d;I)I

    .line 94
    move-result p1

    .line 95
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/w2;->a:Landroidx/compose/runtime/collection/d;

    .line 97
    iget-object v1, v1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 99
    aget-object v1, v1, p1

    .line 101
    check-cast v1, Landroidx/compose/foundation/lazy/layout/p$a;

    .line 103
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 106
    move-result v1

    .line 107
    :goto_3
    if-gt v1, p2, :cond_4

    .line 109
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/w2;->a:Landroidx/compose/runtime/collection/d;

    .line 111
    iget-object v2, v2, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 113
    aget-object v2, v2, p1

    .line 115
    check-cast v2, Landroidx/compose/foundation/lazy/layout/p$a;

    .line 117
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/p$a;->a()I

    .line 123
    move-result v2

    .line 124
    add-int/2addr v1, v2

    .line 125
    add-int/2addr p1, v0

    .line 126
    goto :goto_3

    .line 127
    :cond_4
    return-void
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-nez v0, :cond_1

    .line 8
    const-string v0, "size should be >=0"

    .line 10
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 13
    :cond_1
    if-nez p1, :cond_2

    .line 15
    return-void

    .line 16
    :cond_2
    new-instance v0, Landroidx/compose/foundation/lazy/layout/p$a;

    .line 18
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 20
    invoke-direct {v0, v1, p1, p2}, Landroidx/compose/foundation/lazy/layout/p$a;-><init>(IILjava/lang/Object;)V

    .line 23
    iget p2, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 25
    add-int/2addr p2, p1

    .line 26
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 28
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/w2;->a:Landroidx/compose/runtime/collection/d;

    .line 30
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 33
    return-void
.end method

.method public get(I)Landroidx/compose/foundation/lazy/layout/p$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Landroidx/compose/foundation/lazy/layout/p$a<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 5
    if-ge p1, v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "Index "

    .line 10
    const-string v1, ", size "

    .line 12
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    move-result-object v0

    .line 16
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->k(Ljava/lang/String;)V

    .line 28
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/w2;->f(I)Landroidx/compose/foundation/lazy/layout/p$a;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/layout/w2;->b:I

    .line 3
    return v0
.end method
