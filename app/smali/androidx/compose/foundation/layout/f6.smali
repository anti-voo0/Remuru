.class public final Landroidx/compose/foundation/layout/f6;
.super Ljava/lang/Object;
.source "Grid.kt"

# interfaces
.implements Landroidx/compose/foundation/layout/e6;


# annotations
.annotation build Landroidx/compose/foundation/layout/n2;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridScopeInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2182:1\n1#2:2183\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J;\u0010\u000c\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ+\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/f6;",
        "Landroidx/compose/foundation/layout/e6;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/g0;",
        "",
        "row",
        "column",
        "rowSpan",
        "columnSpan",
        "Landroidx/compose/ui/e;",
        "alignment",
        "d",
        "(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;",
        "Lkotlin/ranges/IntRange;",
        "rows",
        "columns",
        "c",
        "(Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/PublishedApi;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridScopeInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2182:1\n1#2:2183\n*E\n"
    }
.end annotation


# static fields
.field public static final d:Landroidx/compose/foundation/layout/f6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/f6;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/layout/f6;->d:Landroidx/compose/foundation/layout/f6;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public c(Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;
    .locals 9
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/ranges/IntRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/ranges/IntRange;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lkotlin/ranges/IntRange;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const-string v1, ") cannot be empty"

    .line 7
    if-nez v0, :cond_1

    .line 9
    invoke-virtual {p3}, Lkotlin/ranges/IntRange;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->j()I

    .line 18
    move-result v4

    .line 19
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->l()I

    .line 22
    move-result v0

    .line 23
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->j()I

    .line 26
    move-result p2

    .line 27
    sub-int/2addr v0, p2

    .line 28
    add-int/lit8 v6, v0, 0x1

    .line 30
    invoke-virtual {p3}, Lkotlin/ranges/IntProgression;->j()I

    .line 33
    move-result v5

    .line 34
    invoke-virtual {p3}, Lkotlin/ranges/IntProgression;->l()I

    .line 37
    move-result p2

    .line 38
    invoke-virtual {p3}, Lkotlin/ranges/IntProgression;->j()I

    .line 41
    move-result p3

    .line 42
    sub-int/2addr p2, p3

    .line 43
    add-int/lit8 v7, p2, 0x1

    .line 45
    move-object v2, p0

    .line 46
    move-object v3, p1

    .line 47
    move-object v8, p4

    .line 48
    invoke-virtual/range {v2 .. v8}, Landroidx/compose/foundation/layout/f6;->d(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 55
    const-string p2, "Column range ("

    .line 57
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    move-result-object p1

    .line 70
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    move-result-object p1

    .line 76
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    throw p2

    .line 80
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 82
    const-string p3, "Row range ("

    .line 84
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 90
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    move-result-object p1

    .line 97
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 99
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 102
    move-result-object p1

    .line 103
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    throw p2
.end method

.method public d(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;
    .locals 6
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x3e9

    .line 3
    const/16 v1, -0x3e8

    .line 5
    if-eqz p2, :cond_1

    .line 7
    if-gt v1, p2, :cond_0

    .line 9
    if-ge p2, v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string p2, "row must be between -1000 and 1000"

    .line 16
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    if-eqz p3, :cond_3

    .line 22
    if-gt v1, p3, :cond_2

    .line 24
    if-ge p3, v0, :cond_2

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 29
    const-string p2, "column must be between -1000 and 1000"

    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1

    .line 35
    :cond_3
    :goto_1
    if-lez p4, :cond_5

    .line 37
    if-lez p5, :cond_4

    .line 39
    new-instance v0, Landroidx/compose/foundation/layout/z5;

    .line 41
    move v1, p2

    .line 42
    move v2, p3

    .line 43
    move v3, p4

    .line 44
    move v4, p5

    .line 45
    move-object v5, p6

    .line 46
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/z5;-><init>(IIIILandroidx/compose/ui/e;)V

    .line 49
    invoke-interface {p1, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    const-string p2, "columnSpan must be > 0"

    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p1

    .line 62
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 64
    const-string p2, "rowSpan must be > 0"

    .line 66
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    throw p1
.end method
