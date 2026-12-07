.class public final Landroidx/compose/foundation/lazy/grid/p1;
.super Ljava/lang/Object;
.source "LazyGridSpanLayoutProvider.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/grid/p1$a;,
        Landroidx/compose/foundation/lazy/grid/p1$b;,
        Landroidx/compose/foundation/lazy/grid/p1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridSpanLayoutProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,258:1\n1#2:259\n51#3,4:260\n51#3,4:264\n97#3,4:268\n97#3,4:272\n*S KotlinDebug\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n*L\n122#1:260,4\n151#1:264,4\n185#1:268,4\n197#1:272,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010!\n\u0002\u0008\r\u0008\u0001\u0018\u00002\u00020\u0001:\u0003\n\u0019\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\u0008\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010!R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010!R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010!R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010!R\u001a\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00060\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u001c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010)R*\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010!\u001a\u0004\u0008(\u0010.\"\u0004\u0008/\u00100R\u0014\u00102\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010.R\u0011\u00103\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010.\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/p1;",
        "",
        "Landroidx/compose/foundation/lazy/grid/w;",
        "gridContent",
        "<init>",
        "(Landroidx/compose/foundation/lazy/grid/w;)V",
        "",
        "currentSlotsPerLine",
        "",
        "Landroidx/compose/foundation/lazy/grid/c;",
        "c",
        "(I)Ljava/util/List;",
        "",
        "i",
        "()V",
        "lineIndex",
        "Landroidx/compose/foundation/lazy/grid/p1$c;",
        "d",
        "(I)Landroidx/compose/foundation/lazy/grid/p1$c;",
        "itemIndex",
        "e",
        "(I)I",
        "maxSpan",
        "k",
        "(II)I",
        "a",
        "Landroidx/compose/foundation/lazy/grid/w;",
        "Ljava/util/ArrayList;",
        "Landroidx/compose/foundation/lazy/grid/p1$a;",
        "Lkotlin/collections/ArrayList;",
        "b",
        "Ljava/util/ArrayList;",
        "buckets",
        "I",
        "lastLineIndex",
        "lastLineStartItemIndex",
        "lastLineStartKnownSpan",
        "f",
        "cachedBucketIndex",
        "",
        "g",
        "Ljava/util/List;",
        "cachedBucket",
        "h",
        "previousDefaultSpans",
        "value",
        "()I",
        "j",
        "(I)V",
        "slotsPerLine",
        "bucketSize",
        "totalSize",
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
        "SMAP\nLazyGridSpanLayoutProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,258:1\n1#2:259\n51#3,4:260\n51#3,4:264\n97#3,4:268\n97#3,4:272\n*S KotlinDebug\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n*L\n122#1:260,4\n151#1:264,4\n185#1:268,4\n197#1:272,4\n*E\n"
    }
.end annotation


# static fields
.field public static final j:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/grid/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/compose/foundation/lazy/grid/p1$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:I

.field private d:I

.field private e:I

.field private f:I

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/grid/w;)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/lazy/grid/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->a:Landroidx/compose/foundation/lazy/grid/w;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    new-instance v0, Landroidx/compose/foundation/lazy/grid/p1$a;

    .line 13
    const/4 v1, 0x2

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v0, v3, v3, v1, v2}, Landroidx/compose/foundation/lazy/grid/p1$a;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 24
    const/4 p1, -0x1

    .line 25
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->f:I

    .line 27
    new-instance p1, Ljava/util/ArrayList;

    .line 29
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->g:Ljava/util/List;

    .line 34
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 36
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->h:Ljava/util/List;

    .line 38
    return-void
.end method

.method public static a(ILandroidx/compose/foundation/lazy/grid/p1$a;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/p1$a;->a()I

    .line 4
    move-result p1

    .line 5
    sub-int/2addr p1, p0

    .line 6
    return p1
.end method

.method private final b()I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 4
    move-result v0

    .line 5
    int-to-double v0, v0

    .line 6
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 8
    mul-double/2addr v0, v2

    .line 9
    iget v2, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 11
    int-to-double v2, v2

    .line 12
    div-double/2addr v0, v2

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 16
    move-result-wide v0

    .line 17
    double-to-int v0, v0

    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 20
    return v0
.end method

.method private final c(I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->h:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->h:Ljava/util/List;

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    if-ge v1, p1, :cond_1

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-static {v2}, Landroidx/compose/foundation/lazy/grid/n1;->a(I)J

    .line 24
    move-result-wide v2

    .line 25
    invoke-static {v2, v3}, Landroidx/compose/foundation/lazy/grid/c;->a(J)Landroidx/compose/foundation/lazy/grid/c;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->h:Ljava/util/List;

    .line 37
    return-object v0
.end method

.method private static final f(ILandroidx/compose/foundation/lazy/grid/p1$a;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/p1$a;->a()I

    .line 4
    move-result p1

    .line 5
    sub-int/2addr p1, p0

    .line 6
    return p1
.end method

.method private final i()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 8
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p1$a;

    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v1, v4, v4, v2, v3}, Landroidx/compose/foundation/lazy/grid/p1$a;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    iput v4, p0, Landroidx/compose/foundation/lazy/grid/p1;->c:I

    .line 21
    iput v4, p0, Landroidx/compose/foundation/lazy/grid/p1;->d:I

    .line 23
    iput v4, p0, Landroidx/compose/foundation/lazy/grid/p1;->e:I

    .line 25
    const/4 v0, -0x1

    .line 26
    iput v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->f:I

    .line 28
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->g:Ljava/util/List;

    .line 30
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 33
    return-void
.end method


# virtual methods
.method public final d(I)Landroidx/compose/foundation/lazy/grid/p1$c;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->a:Landroidx/compose/foundation/lazy/grid/w;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/w;->V()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_2

    .line 10
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 12
    mul-int/2addr p1, v0

    .line 13
    new-instance v2, Landroidx/compose/foundation/lazy/grid/p1$c;

    .line 15
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 18
    move-result v3

    .line 19
    sub-int/2addr v3, p1

    .line 20
    if-le v0, v3, :cond_0

    .line 22
    move v0, v3

    .line 23
    :cond_0
    if-gez v0, :cond_1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move v1, v0

    .line 27
    :goto_0
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/grid/p1;->c(I)Ljava/util/List;

    .line 30
    move-result-object v0

    .line 31
    invoke-direct {v2, p1, v0}, Landroidx/compose/foundation/lazy/grid/p1$c;-><init>(ILjava/util/List;)V

    .line 34
    return-object v2

    .line 35
    :cond_2
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 38
    move-result v0

    .line 39
    div-int v0, p1, v0

    .line 41
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 43
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 46
    move-result v2

    .line 47
    const/4 v3, 0x1

    .line 48
    sub-int/2addr v2, v3

    .line 49
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 52
    move-result v0

    .line 53
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 56
    move-result v2

    .line 57
    mul-int/2addr v2, v0

    .line 58
    iget-object v4, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 60
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Landroidx/compose/foundation/lazy/grid/p1$a;

    .line 66
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/grid/p1$a;->a()I

    .line 69
    move-result v4

    .line 70
    iget-object v5, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 72
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    move-result-object v5

    .line 76
    check-cast v5, Landroidx/compose/foundation/lazy/grid/p1$a;

    .line 78
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/grid/p1$a;->b()I

    .line 81
    move-result v5

    .line 82
    iget v6, p0, Landroidx/compose/foundation/lazy/grid/p1;->c:I

    .line 84
    if-gt v2, v6, :cond_3

    .line 86
    if-gt v6, p1, :cond_3

    .line 88
    iget v4, p0, Landroidx/compose/foundation/lazy/grid/p1;->d:I

    .line 90
    iget v5, p0, Landroidx/compose/foundation/lazy/grid/p1;->e:I

    .line 92
    move v2, v6

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    iget v6, p0, Landroidx/compose/foundation/lazy/grid/p1;->f:I

    .line 96
    if-ne v0, v6, :cond_4

    .line 98
    sub-int v6, p1, v2

    .line 100
    iget-object v7, p0, Landroidx/compose/foundation/lazy/grid/p1;->g:Ljava/util/List;

    .line 102
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 105
    move-result v7

    .line 106
    if-ge v6, v7, :cond_4

    .line 108
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/p1;->g:Ljava/util/List;

    .line 110
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    move-result-object v2

    .line 114
    check-cast v2, Ljava/lang/Number;

    .line 116
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 119
    move-result v4

    .line 120
    move v2, p1

    .line 121
    move v5, v1

    .line 122
    :cond_4
    :goto_1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 125
    move-result v6

    .line 126
    rem-int v6, v2, v6

    .line 128
    if-nez v6, :cond_5

    .line 130
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 133
    move-result v6

    .line 134
    sub-int v7, p1, v2

    .line 136
    const/4 v8, 0x2

    .line 137
    if-gt v8, v7, :cond_5

    .line 139
    if-ge v7, v6, :cond_5

    .line 141
    move v6, v3

    .line 142
    goto :goto_2

    .line 143
    :cond_5
    move v6, v1

    .line 144
    :goto_2
    if-eqz v6, :cond_6

    .line 146
    iput v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->f:I

    .line 148
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->g:Ljava/util/List;

    .line 150
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 153
    :cond_6
    if-gt v2, p1, :cond_7

    .line 155
    move v0, v3

    .line 156
    goto :goto_3

    .line 157
    :cond_7
    move v0, v1

    .line 158
    :goto_3
    if-nez v0, :cond_8

    .line 160
    new-instance v0, Ljava/lang/StringBuilder;

    .line 162
    const-string v7, "currentLine ("

    .line 164
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 167
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 170
    const-string v7, ") > lineIndex ("

    .line 172
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 178
    const/16 v7, 0x29

    .line 180
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 183
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    move-result-object v0

    .line 187
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 190
    :cond_8
    :goto_4
    if-ge v2, p1, :cond_f

    .line 192
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 195
    move-result v0

    .line 196
    if-ge v4, v0, :cond_f

    .line 198
    if-eqz v6, :cond_9

    .line 200
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->g:Ljava/util/List;

    .line 202
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    move-result-object v7

    .line 206
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 209
    :cond_9
    move v0, v1

    .line 210
    :goto_5
    iget v7, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 212
    if-ge v0, v7, :cond_c

    .line 214
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 217
    move-result v7

    .line 218
    if-ge v4, v7, :cond_c

    .line 220
    if-nez v5, :cond_a

    .line 222
    iget v7, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 224
    sub-int/2addr v7, v0

    .line 225
    invoke-virtual {p0, v4, v7}, Landroidx/compose/foundation/lazy/grid/p1;->k(II)I

    .line 228
    move-result v7

    .line 229
    move v9, v7

    .line 230
    move v7, v5

    .line 231
    move v5, v9

    .line 232
    goto :goto_6

    .line 233
    :cond_a
    move v7, v1

    .line 234
    :goto_6
    add-int/2addr v0, v5

    .line 235
    iget v8, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 237
    if-le v0, v8, :cond_b

    .line 239
    goto :goto_7

    .line 240
    :cond_b
    add-int/lit8 v4, v4, 0x1

    .line 242
    move v5, v7

    .line 243
    goto :goto_5

    .line 244
    :cond_c
    :goto_7
    add-int/lit8 v2, v2, 0x1

    .line 246
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 249
    move-result v0

    .line 250
    rem-int v0, v2, v0

    .line 252
    if-nez v0, :cond_8

    .line 254
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 257
    move-result v0

    .line 258
    if-ge v4, v0, :cond_8

    .line 260
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 263
    move-result v0

    .line 264
    div-int v0, v2, v0

    .line 266
    iget-object v7, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 268
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 271
    move-result v7

    .line 272
    if-ne v7, v0, :cond_d

    .line 274
    move v0, v3

    .line 275
    goto :goto_8

    .line 276
    :cond_d
    move v0, v1

    .line 277
    :goto_8
    if-nez v0, :cond_e

    .line 279
    const-string v0, "invalid starting point"

    .line 281
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 284
    :cond_e
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 286
    new-instance v7, Landroidx/compose/foundation/lazy/grid/p1$a;

    .line 288
    invoke-direct {v7, v4, v5}, Landroidx/compose/foundation/lazy/grid/p1$a;-><init>(II)V

    .line 291
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 294
    goto :goto_4

    .line 295
    :cond_f
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->c:I

    .line 297
    iput v4, p0, Landroidx/compose/foundation/lazy/grid/p1;->d:I

    .line 299
    iput v5, p0, Landroidx/compose/foundation/lazy/grid/p1;->e:I

    .line 301
    new-instance p1, Ljava/util/ArrayList;

    .line 303
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 306
    move v0, v1

    .line 307
    move v2, v4

    .line 308
    :goto_9
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 310
    if-ge v0, v3, :cond_11

    .line 312
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 315
    move-result v3

    .line 316
    if-ge v2, v3, :cond_11

    .line 318
    if-nez v5, :cond_10

    .line 320
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 322
    sub-int/2addr v3, v0

    .line 323
    invoke-virtual {p0, v2, v3}, Landroidx/compose/foundation/lazy/grid/p1;->k(II)I

    .line 326
    move-result v3

    .line 327
    move v9, v5

    .line 328
    move v5, v3

    .line 329
    move v3, v9

    .line 330
    goto :goto_a

    .line 331
    :cond_10
    move v3, v1

    .line 332
    :goto_a
    add-int/2addr v0, v5

    .line 333
    iget v6, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 335
    if-gt v0, v6, :cond_11

    .line 337
    add-int/lit8 v2, v2, 0x1

    .line 339
    invoke-static {v5}, Landroidx/compose/foundation/lazy/grid/n1;->a(I)J

    .line 342
    move-result-wide v5

    .line 343
    invoke-static {v5, v6}, Landroidx/compose/foundation/lazy/grid/c;->a(J)Landroidx/compose/foundation/lazy/grid/c;

    .line 346
    move-result-object v5

    .line 347
    invoke-interface {p1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 350
    move v5, v3

    .line 351
    goto :goto_9

    .line 352
    :cond_11
    new-instance v0, Landroidx/compose/foundation/lazy/grid/p1$c;

    .line 354
    invoke-direct {v0, v4, p1}, Landroidx/compose/foundation/lazy/grid/p1$c;-><init>(ILjava/util/List;)V

    .line 357
    return-object v0
.end method

.method public final e(I)I
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-gtz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/p1;->h()I

    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-ge p1, v0, :cond_1

    .line 16
    move v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    move v0, v1

    .line 19
    :goto_0
    if-nez v0, :cond_2

    .line 21
    const-string v0, "ItemIndex > total count"

    .line 23
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 26
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->a:Landroidx/compose/foundation/lazy/grid/w;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/w;->V()Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 34
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 36
    div-int/2addr p1, v0

    .line 37
    return p1

    .line 38
    :cond_3
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 40
    new-instance v6, Landroidx/compose/foundation/lazy/grid/o1;

    .line 42
    invoke-direct {v6, p1}, Landroidx/compose/foundation/lazy/grid/o1;-><init>(I)V

    .line 45
    const/4 v7, 0x3

    .line 46
    const/4 v8, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    const/4 v5, 0x0

    .line 49
    invoke-static/range {v3 .. v8}, Lkotlin/collections/CollectionsKt;->z(Ljava/util/List;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)I

    .line 52
    move-result v0

    .line 53
    const/4 v3, 0x2

    .line 54
    if-ltz v0, :cond_4

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    neg-int v0, v0

    .line 58
    sub-int/2addr v0, v3

    .line 59
    :goto_1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 62
    move-result v4

    .line 63
    mul-int/2addr v4, v0

    .line 64
    iget-object v5, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 66
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroidx/compose/foundation/lazy/grid/p1$a;

    .line 72
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/p1$a;->a()I

    .line 75
    move-result v0

    .line 76
    if-gt v0, p1, :cond_5

    .line 78
    move v5, v2

    .line 79
    goto :goto_2

    .line 80
    :cond_5
    move v5, v1

    .line 81
    :goto_2
    if-nez v5, :cond_6

    .line 83
    const-string v5, "currentItemIndex > itemIndex"

    .line 85
    invoke-static {v5}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 88
    :cond_6
    move v5, v1

    .line 89
    :goto_3
    if-ge v0, p1, :cond_b

    .line 91
    add-int/lit8 v6, v0, 0x1

    .line 93
    iget v7, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 95
    sub-int/2addr v7, v5

    .line 96
    invoke-virtual {p0, v0, v7}, Landroidx/compose/foundation/lazy/grid/p1;->k(II)I

    .line 99
    move-result v0

    .line 100
    add-int/2addr v5, v0

    .line 101
    iget v7, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 103
    if-ge v5, v7, :cond_7

    .line 105
    goto :goto_4

    .line 106
    :cond_7
    if-ne v5, v7, :cond_8

    .line 108
    add-int/lit8 v4, v4, 0x1

    .line 110
    move v5, v1

    .line 111
    goto :goto_4

    .line 112
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 114
    move v5, v0

    .line 115
    :goto_4
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 118
    move-result v0

    .line 119
    rem-int v0, v4, v0

    .line 121
    if-nez v0, :cond_a

    .line 123
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->b()I

    .line 126
    move-result v0

    .line 127
    div-int v0, v4, v0

    .line 129
    iget-object v7, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 131
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 134
    move-result v7

    .line 135
    if-lt v0, v7, :cond_a

    .line 137
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->b:Ljava/util/ArrayList;

    .line 139
    new-instance v7, Landroidx/compose/foundation/lazy/grid/p1$a;

    .line 141
    if-lez v5, :cond_9

    .line 143
    move v8, v2

    .line 144
    goto :goto_5

    .line 145
    :cond_9
    move v8, v1

    .line 146
    :goto_5
    sub-int v8, v6, v8

    .line 148
    const/4 v9, 0x0

    .line 149
    invoke-direct {v7, v8, v1, v3, v9}, Landroidx/compose/foundation/lazy/grid/p1$a;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 152
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    :cond_a
    move v0, v6

    .line 156
    goto :goto_3

    .line 157
    :cond_b
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 159
    sub-int/2addr v0, v5

    .line 160
    invoke-virtual {p0, p1, v0}, Landroidx/compose/foundation/lazy/grid/p1;->k(II)I

    .line 163
    move-result p1

    .line 164
    add-int/2addr p1, v5

    .line 165
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 167
    if-le p1, v0, :cond_c

    .line 169
    add-int/2addr v4, v2

    .line 170
    :cond_c
    return v4
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 3
    return v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->a:Landroidx/compose/foundation/lazy/grid/w;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/w;->X()Landroidx/compose/foundation/lazy/layout/w2;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/w2;->m()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final j(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 7
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/p1;->i()V

    .line 10
    :cond_0
    return-void
.end method

.method public final k(II)I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/lazy/grid/p1$b;->a:Landroidx/compose/foundation/lazy/grid/p1$b;

    .line 3
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/lazy/grid/p1$b;->c(I)V

    .line 6
    iget p2, p0, Landroidx/compose/foundation/lazy/grid/p1;->i:I

    .line 8
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/lazy/grid/p1$b;->d(I)V

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/lazy/grid/p1;->a:Landroidx/compose/foundation/lazy/grid/w;

    .line 13
    invoke-virtual {p2}, Landroidx/compose/foundation/lazy/grid/w;->X()Landroidx/compose/foundation/lazy/layout/w2;

    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/lazy/layout/w2;->get(I)Landroidx/compose/foundation/lazy/layout/p$a;

    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Landroidx/compose/foundation/lazy/layout/p$a;->b()I

    .line 24
    move-result v1

    .line 25
    sub-int/2addr p1, v1

    .line 26
    invoke-virtual {p2}, Landroidx/compose/foundation/lazy/layout/p$a;->c()Ljava/lang/Object;

    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroidx/compose/foundation/lazy/grid/q;

    .line 32
    invoke-virtual {p2}, Landroidx/compose/foundation/lazy/grid/q;->b()Lkotlin/jvm/functions/Function2;

    .line 35
    move-result-object p2

    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p2, v0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroidx/compose/foundation/lazy/grid/c;

    .line 46
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/c;->h()J

    .line 49
    move-result-wide p1

    .line 50
    long-to-int p1, p1

    .line 51
    return p1
.end method
