.class public final Landroidx/compose/foundation/lazy/layout/y2;
.super Ljava/lang/Object;
.source "LazyLayoutKeyIndexMap.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/w0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutKeyIndexMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n51#2,4:97\n354#3,5:101\n1#4:106\n*S KotlinDebug\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n*L\n65#1:97,4\n92#1:101,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\u0008\u00030\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00082\u0006\u0010\r\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/y2;",
        "Landroidx/compose/foundation/lazy/layout/w0;",
        "Lkotlin/ranges/IntRange;",
        "nearestRange",
        "Landroidx/compose/foundation/lazy/layout/d0;",
        "intervalContent",
        "<init>",
        "(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/d0;)V",
        "",
        "key",
        "",
        "h0",
        "(Ljava/lang/Object;)I",
        "index",
        "g0",
        "(I)Ljava/lang/Object;",
        "Landroidx/collection/x2;",
        "a",
        "Landroidx/collection/x2;",
        "map",
        "",
        "b",
        "[Ljava/lang/Object;",
        "keys",
        "c",
        "I",
        "keysStartIndex",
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
        "SMAP\nLazyLayoutKeyIndexMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n51#2,4:97\n354#3,5:101\n1#4:106\n*S KotlinDebug\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n*L\n65#1:97,4\n92#1:101,5\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/collection/x2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/x2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:[Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/d0;)V
    .locals 3
    .param p1    # Lkotlin/ranges/IntRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/layout/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/ranges/IntRange;",
            "Landroidx/compose/foundation/lazy/layout/d0<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p2}, Landroidx/compose/foundation/lazy/layout/d0;->I()Landroidx/compose/foundation/lazy/layout/p;

    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->j()I

    .line 11
    move-result v0

    .line 12
    if-ltz v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v1, "negative nearestRange.first"

    .line 17
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 20
    :goto_0
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->l()I

    .line 23
    move-result p1

    .line 24
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/layout/p;->m()I

    .line 27
    move-result v1

    .line 28
    add-int/lit8 v1, v1, -0x1

    .line 30
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 33
    move-result p1

    .line 34
    if-ge p1, v0, :cond_1

    .line 36
    invoke-static {}, Landroidx/collection/y2;->c()Landroidx/collection/x2;

    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/y2;->a:Landroidx/collection/x2;

    .line 42
    const/4 p1, 0x0

    .line 43
    new-array p2, p1, [Ljava/lang/Object;

    .line 45
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/y2;->b:[Ljava/lang/Object;

    .line 47
    iput p1, p0, Landroidx/compose/foundation/lazy/layout/y2;->c:I

    .line 49
    return-void

    .line 50
    :cond_1
    sub-int v1, p1, v0

    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 54
    new-array v2, v1, [Ljava/lang/Object;

    .line 56
    iput-object v2, p0, Landroidx/compose/foundation/lazy/layout/y2;->b:[Ljava/lang/Object;

    .line 58
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/y2;->c:I

    .line 60
    new-instance v2, Landroidx/collection/m2;

    .line 62
    invoke-direct {v2, v1}, Landroidx/collection/m2;-><init>(I)V

    .line 65
    new-instance v1, Landroidx/compose/foundation/lazy/layout/x2;

    .line 67
    invoke-direct {v1, v0, p1, v2, p0}, Landroidx/compose/foundation/lazy/layout/x2;-><init>(IILandroidx/collection/m2;Landroidx/compose/foundation/lazy/layout/y2;)V

    .line 70
    invoke-interface {p2, v0, p1, v1}, Landroidx/compose/foundation/lazy/layout/p;->b(IILkotlin/jvm/functions/Function1;)V

    .line 73
    iput-object v2, p0, Landroidx/compose/foundation/lazy/layout/y2;->a:Landroidx/collection/x2;

    .line 75
    return-void
.end method

.method public static a(IILandroidx/collection/m2;Landroidx/compose/foundation/lazy/layout/y2;Landroidx/compose/foundation/lazy/layout/p$a;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/foundation/lazy/layout/p$a;->c()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/compose/foundation/lazy/layout/d0$a;

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/d0$a;->getKey()Lkotlin/jvm/functions/Function1;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p4}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 14
    move-result v1

    .line 15
    invoke-static {p0, v1}, Ljava/lang/Math;->max(II)I

    .line 18
    move-result p0

    .line 19
    invoke-virtual {p4}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 22
    move-result v1

    .line 23
    invoke-virtual {p4}, Landroidx/compose/foundation/lazy/layout/p$a;->a()I

    .line 26
    move-result v2

    .line 27
    add-int/2addr v2, v1

    .line 28
    add-int/lit8 v2, v2, -0x1

    .line 30
    invoke-static {p1, v2}, Ljava/lang/Math;->min(II)I

    .line 33
    move-result p1

    .line 34
    if-gt p0, p1, :cond_2

    .line 36
    :goto_0
    if-eqz v0, :cond_0

    .line 38
    invoke-virtual {p4}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 41
    move-result v1

    .line 42
    sub-int v1, p0, v1

    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object v1

    .line 52
    if-nez v1, :cond_1

    .line 54
    :cond_0
    new-instance v1, Landroidx/compose/foundation/lazy/layout/DefaultLazyKey;

    .line 56
    invoke-direct {v1, p0}, Landroidx/compose/foundation/lazy/layout/DefaultLazyKey;-><init>(I)V

    .line 59
    :cond_1
    invoke-virtual {p2, v1, p0}, Landroidx/collection/m2;->l0(Ljava/lang/Object;I)V

    .line 62
    iget-object v2, p3, Landroidx/compose/foundation/lazy/layout/y2;->b:[Ljava/lang/Object;

    .line 64
    iget v3, p3, Landroidx/compose/foundation/lazy/layout/y2;->c:I

    .line 66
    sub-int v3, p0, v3

    .line 68
    aput-object v1, v2, v3

    .line 70
    if-eq p0, p1, :cond_2

    .line 72
    add-int/lit8 p0, p0, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    return-object p0
.end method


# virtual methods
.method public g0(I)Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/y2;->b:[Ljava/lang/Object;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/y2;->c:I

    .line 5
    sub-int/2addr p1, v1

    .line 6
    if-ltz p1, :cond_0

    .line 8
    array-length v1, v0

    .line 9
    if-ge p1, v1, :cond_0

    .line 11
    aget-object p1, v0, p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public h0(Ljava/lang/Object;)I
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/y2;->a:Landroidx/collection/x2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/x2;->i(Ljava/lang/Object;)I

    .line 6
    move-result p1

    .line 7
    if-ltz p1, :cond_0

    .line 9
    iget-object v0, v0, Landroidx/collection/x2;->c:[I

    .line 11
    aget p1, v0, p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    return p1
.end method
