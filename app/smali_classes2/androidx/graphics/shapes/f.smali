.class public final Landroidx/graphics/shapes/f;
.super Ljava/lang/Object;
.source "FloatMapping.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/graphics/shapes/f$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\tB3\u0012*\u0010\u0005\u001a\u0016\u0012\u0012\u0008\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\r\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/graphics/shapes/f;",
        "",
        "",
        "Lkotlin/Pair;",
        "",
        "mappings",
        "<init>",
        "([Lkotlin/Pair;)V",
        "x",
        "a",
        "(F)F",
        "b",
        "Landroidx/collection/s1;",
        "Landroidx/collection/s1;",
        "sourceValues",
        "targetValues",
        "c",
        "graphics-shapes_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:Landroidx/graphics/shapes/f$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:Landroidx/graphics/shapes/f;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/collection/s1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/s1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Landroidx/graphics/shapes/f$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/graphics/shapes/f;->c:Landroidx/graphics/shapes/f$a;

    .line 8
    new-instance v0, Landroidx/graphics/shapes/f;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    move-result-object v2

    .line 15
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 18
    move-result-object v1

    .line 19
    new-instance v3, Lkotlin/Pair;

    .line 21
    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    const/high16 v1, 0x3f000000    # 0.5f

    .line 26
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 29
    move-result-object v2

    .line 30
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 33
    move-result-object v1

    .line 34
    new-instance v4, Lkotlin/Pair;

    .line 36
    invoke-direct {v4, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    filled-new-array {v3, v4}, [Lkotlin/Pair;

    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v0, v1}, Landroidx/graphics/shapes/f;-><init>([Lkotlin/Pair;)V

    .line 46
    sput-object v0, Landroidx/graphics/shapes/f;->d:Landroidx/graphics/shapes/f;

    .line 48
    return-void
.end method

.method public varargs constructor <init>([Lkotlin/Pair;)V
    .locals 4
    .param p1    # [Lkotlin/Pair;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lkotlin/Pair<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "mappings"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Landroidx/collection/s1;

    .line 11
    array-length v1, p1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v1, v2}, Landroidx/collection/w;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    iput-object v0, p0, Landroidx/graphics/shapes/f;->a:Landroidx/collection/s1;

    .line 18
    new-instance v0, Landroidx/collection/s1;

    .line 20
    array-length v1, p1

    .line 21
    invoke-direct {v0, v1, v2}, Landroidx/collection/w;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 24
    iput-object v0, p0, Landroidx/graphics/shapes/f;->b:Landroidx/collection/s1;

    .line 26
    array-length v0, p1

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    if-ge v1, v0, :cond_0

    .line 30
    iget-object v2, p0, Landroidx/graphics/shapes/f;->a:Landroidx/collection/s1;

    .line 32
    aget-object v3, p1, v1

    .line 34
    invoke-virtual {v3}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Ljava/lang/Number;

    .line 40
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 43
    move-result v3

    .line 44
    invoke-virtual {v2, v3}, Landroidx/collection/s1;->b0(F)Z

    .line 47
    iget-object v2, p0, Landroidx/graphics/shapes/f;->b:Landroidx/collection/s1;

    .line 49
    aget-object v3, p1, v1

    .line 51
    invoke-virtual {v3}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Ljava/lang/Number;

    .line 57
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 60
    move-result v3

    .line 61
    invoke-virtual {v2, v3}, Landroidx/collection/s1;->b0(F)Z

    .line 64
    add-int/lit8 v1, v1, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    iget-object p1, p0, Landroidx/graphics/shapes/f;->a:Landroidx/collection/s1;

    .line 69
    invoke-static {p1}, Landroidx/graphics/shapes/j;->c(Landroidx/collection/w;)V

    .line 72
    iget-object p1, p0, Landroidx/graphics/shapes/f;->b:Landroidx/collection/s1;

    .line 74
    invoke-static {p1}, Landroidx/graphics/shapes/j;->c(Landroidx/collection/w;)V

    .line 77
    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/graphics/shapes/f;->a:Landroidx/collection/s1;

    .line 3
    iget-object v1, p0, Landroidx/graphics/shapes/f;->b:Landroidx/collection/s1;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/graphics/shapes/j;->a(Landroidx/collection/w;Landroidx/collection/w;F)F

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final b(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/graphics/shapes/f;->b:Landroidx/collection/s1;

    .line 3
    iget-object v1, p0, Landroidx/graphics/shapes/f;->a:Landroidx/collection/s1;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/graphics/shapes/j;->a(Landroidx/collection/w;Landroidx/collection/w;F)F

    .line 8
    move-result p1

    .line 9
    return p1
.end method
