.class final Landroidx/compose/material/nc$b;
.super Ljava/lang/Object;
.source "ListItem.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/nc;->l(FLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$OffsetToBaselineOrCenter$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,444:1\n30#2:445\n80#3:446\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$OffsetToBaselineOrCenter$1$1\n*L\n418#1:445\n418#1:446\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$OffsetToBaselineOrCenter$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,444:1\n30#2:445\n80#3:446\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$OffsetToBaselineOrCenter$1$1\n*L\n418#1:445\n418#1:446\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:F


# direct methods
.method constructor <init>(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material/nc$b;->a:F

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/nc$b;->g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    move-object v1, p0

    .line 6
    move v3, p1

    .line 7
    move-object v0, p2

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    move-result-object p2

    .line 6
    check-cast p2, Landroidx/compose/ui/layout/e1;

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/16 v7, 0xb

    .line 14
    const/4 v8, 0x0

    .line 15
    move-wide v1, p3

    .line 16
    invoke-static/range {v1 .. v8}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 19
    move-result-wide p3

    .line 20
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 23
    move-result-object p2

    .line 24
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 31
    move-result p3

    .line 32
    const/high16 p4, -0x80000000

    .line 34
    if-eq p3, p4, :cond_0

    .line 36
    iget p4, p0, Landroidx/compose/material/nc$b;->a:F

    .line 38
    invoke-interface {p1, p4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 41
    move-result p4

    .line 42
    sub-int/2addr p4, p3

    .line 43
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 46
    move-result p3

    .line 47
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 50
    move-result v0

    .line 51
    add-int/2addr v0, p4

    .line 52
    invoke-static {p3, v0}, Ljava/lang/Math;->max(II)I

    .line 55
    move-result p3

    .line 56
    :goto_0
    move v2, p3

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 61
    move-result p3

    .line 62
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 65
    move-result p4

    .line 66
    invoke-static {p3, p4}, Ljava/lang/Math;->max(II)I

    .line 69
    move-result p3

    .line 70
    sget-object p4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 72
    invoke-virtual {p4}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 75
    move-result-object v1

    .line 76
    sget-object p4, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 78
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 84
    move-result-wide v2

    .line 85
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 88
    move-result p4

    .line 89
    sub-int p4, p3, p4

    .line 91
    int-to-long v4, v0

    .line 92
    const/16 v0, 0x20

    .line 94
    shl-long/2addr v4, v0

    .line 95
    int-to-long v6, p4

    .line 96
    const-wide v8, 0xffffffffL

    .line 101
    and-long/2addr v6, v8

    .line 102
    or-long/2addr v4, v6

    .line 103
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 106
    move-result-object v6

    .line 107
    invoke-interface/range {v1 .. v6}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 110
    move-result-wide v0

    .line 111
    and-long/2addr v0, v8

    .line 112
    long-to-int p4, v0

    .line 113
    goto :goto_0

    .line 114
    :goto_1
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 117
    move-result v1

    .line 118
    new-instance v4, Landroidx/compose/material/oc;

    .line 120
    invoke-direct {v4, p2, p4}, Landroidx/compose/material/oc;-><init>(Landroidx/compose/ui/layout/t2;I)V

    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v3, 0x0

    .line 125
    const/4 v5, 0x4

    .line 126
    move-object v0, p1

    .line 127
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 130
    move-result-object p1

    .line 131
    return-object p1
.end method
