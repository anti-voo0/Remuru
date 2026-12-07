.class public final Landroidx/compose/ui/graphics/u3;
.super Landroidx/compose/ui/graphics/f5;
.source "Brush.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/p3;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/LinearGradient\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,872:1\n65#2:873\n69#2:876\n65#2:883\n69#2:887\n65#2:891\n69#2:895\n60#3:874\n70#3:877\n53#3,3:880\n60#3:884\n70#3:888\n60#3:892\n70#3:896\n53#3,3:900\n53#3,3:904\n23#4:875\n23#4:878\n23#4:885\n23#4:889\n23#4:893\n23#4:897\n33#5:879\n57#6:886\n61#6:890\n57#6:894\n61#6:898\n30#7:899\n30#7:903\n266#7,2:907\n266#7,2:909\n151#8,2:911\n35#8,5:913\n153#8:918\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/LinearGradient\n*L\n482#1:873\n483#1:876\n487#1:883\n488#1:887\n489#1:891\n490#1:895\n482#1:874\n483#1:877\n481#1:880,3\n487#1:884\n488#1:888\n489#1:892\n490#1:896\n494#1:900,3\n495#1:904,3\n482#1:875\n483#1:878\n487#1:885\n488#1:889\n489#1:893\n490#1:897\n481#1:879\n487#1:886\n488#1:890\n489#1:894\n490#1:898\n494#1:899\n495#1:903\n523#1:907,2\n524#1:909,2\n543#1:911,2\n543#1:913,5\n543#1:918\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0013\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002BC\u0008\u0000\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\u0008\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ#\u0010!\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008!\u0010\"R \u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\'\u0010$\u001a\u0004\u0008(\u0010&R\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008\'\u0010*R\u001a\u0010\n\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010)\u001a\u0004\u0008#\u0010*R\u001a\u0010\u000c\u001a\u00020\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008+\u0010\u001cR\u0014\u0010/\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010*\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/u3;",
        "Landroidx/compose/ui/graphics/f5;",
        "Landroidx/compose/ui/graphics/p3;",
        "",
        "Landroidx/compose/ui/graphics/h2;",
        "colors",
        "",
        "stops",
        "Lo0/g;",
        "start",
        "end",
        "Landroidx/compose/ui/graphics/q5;",
        "tileMode",
        "<init>",
        "(Ljava/util/List;Ljava/util/List;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lo0/n;",
        "size",
        "Landroid/graphics/Shader;",
        "Landroidx/compose/ui/graphics/Shader;",
        "d",
        "(J)Landroid/graphics/Shader;",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "t",
        "b",
        "(Ljava/lang/Object;F)Ljava/lang/Object;",
        "i",
        "Ljava/util/List;",
        "h",
        "()Ljava/util/List;",
        "j",
        "k",
        "J",
        "()J",
        "l",
        "m",
        "I",
        "c",
        "intrinsicSize",
        "ui-graphics"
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
        "SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/LinearGradient\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,872:1\n65#2:873\n69#2:876\n65#2:883\n69#2:887\n65#2:891\n69#2:895\n60#3:874\n70#3:877\n53#3,3:880\n60#3:884\n70#3:888\n60#3:892\n70#3:896\n53#3,3:900\n53#3,3:904\n23#4:875\n23#4:878\n23#4:885\n23#4:889\n23#4:893\n23#4:897\n33#5:879\n57#6:886\n61#6:890\n57#6:894\n61#6:898\n30#7:899\n30#7:903\n266#7,2:907\n266#7,2:909\n151#8,2:911\n35#8,5:913\n153#8:918\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/LinearGradient\n*L\n482#1:873\n483#1:876\n487#1:883\n488#1:887\n489#1:891\n490#1:895\n482#1:874\n483#1:877\n481#1:880,3\n487#1:884\n488#1:888\n489#1:892\n490#1:896\n494#1:900,3\n495#1:904,3\n482#1:875\n483#1:878\n487#1:885\n488#1:889\n489#1:893\n490#1:897\n481#1:879\n487#1:886\n488#1:890\n489#1:894\n490#1:898\n494#1:899\n495#1:903\n523#1:907,2\n524#1:909,2\n543#1:911,2\n543#1:913,5\n543#1:918\n*E\n"
    }
.end annotation


# static fields
.field public static final n:I


# instance fields
.field private final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:J

.field private final l:J

.field private final m:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Ljava/util/List;Ljava/util/List;JJI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;JJI)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/graphics/f5;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 4
    iput-object p2, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 5
    iput-wide p3, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 6
    iput-wide p5, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 7
    iput p7, p0, Landroidx/compose/ui/graphics/u3;->m:I

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;JJIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    .prologue
    and-int/lit8 v0, p8, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_1

    .line 8
    sget-object p2, Landroidx/compose/ui/graphics/q5;->b:Landroidx/compose/ui/graphics/q5$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/ui/graphics/q5;->a()I

    move-result p2

    move v7, p2

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-wide v3, p3

    move-wide v5, p5

    goto :goto_1

    :cond_1
    move v7, p7

    goto :goto_0

    .line 10
    :goto_1
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/graphics/u3;-><init>(Ljava/util/List;Ljava/util/List;JJI)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/ui/graphics/u3;-><init>(Ljava/util/List;Ljava/util/List;JJI)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;F)Ljava/lang/Object;
    .locals 10
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    new-instance p1, Landroidx/compose/ui/graphics/l5;

    .line 6
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 14
    move-result-wide v1

    .line 15
    invoke-direct {p1, v1, v2, v0}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/graphics/l5;

    .line 20
    if-eqz v1, :cond_2

    .line 22
    iget-object v1, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 24
    new-instance v3, Ljava/util/ArrayList;

    .line 26
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 29
    move-result v2

    .line 30
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    move-object v2, v1

    .line 34
    check-cast v2, Ljava/util/Collection;

    .line 36
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 39
    move-result v2

    .line 40
    const/4 v4, 0x0

    .line 41
    :goto_0
    if-ge v4, v2, :cond_1

    .line 43
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v5

    .line 47
    check-cast v5, Landroidx/compose/ui/graphics/h2;

    .line 49
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    move-object v5, p1

    .line 53
    check-cast v5, Landroidx/compose/ui/graphics/l5;

    .line 55
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/l5;->d()J

    .line 58
    move-result-wide v5

    .line 59
    invoke-static {v5, v6}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 62
    move-result-object v5

    .line 63
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 66
    add-int/lit8 v4, v4, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    iget-object v4, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 71
    iget-wide v5, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 73
    iget-wide v7, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 75
    iget v9, p0, Landroidx/compose/ui/graphics/u3;->m:I

    .line 77
    new-instance v2, Landroidx/compose/ui/graphics/u3;

    .line 79
    invoke-direct/range {v2 .. v9}, Landroidx/compose/ui/graphics/u3;-><init>(Ljava/util/List;Ljava/util/List;JJI)V

    .line 82
    move-object p1, v2

    .line 83
    :cond_2
    instance-of v1, p1, Landroidx/compose/ui/graphics/u3;

    .line 85
    if-eqz v1, :cond_4

    .line 87
    new-instance v2, Landroidx/compose/ui/graphics/u3;

    .line 89
    iget-object v0, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 91
    check-cast p1, Landroidx/compose/ui/graphics/u3;

    .line 93
    iget-object v1, p1, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 95
    invoke-static {v0, v1, p2}, Landroidx/compose/ui/graphics/y1;->b(Ljava/util/List;Ljava/util/List;F)Ljava/util/List;

    .line 98
    move-result-object v3

    .line 99
    iget-object v0, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 101
    iget-object v1, p1, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 103
    invoke-static {v0, v1, p2}, Landroidx/compose/ui/graphics/y1;->d(Ljava/util/List;Ljava/util/List;F)Ljava/util/List;

    .line 106
    move-result-object v4

    .line 107
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 109
    iget-wide v5, p1, Landroidx/compose/ui/graphics/u3;->k:J

    .line 111
    invoke-static {v0, v1, v5, v6, p2}, Landroidx/compose/ui/graphics/y1;->e(JJF)J

    .line 114
    move-result-wide v5

    .line 115
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 117
    iget-wide v7, p1, Landroidx/compose/ui/graphics/u3;->l:J

    .line 119
    invoke-static {v0, v1, v7, v8, p2}, Landroidx/compose/ui/graphics/y1;->e(JJF)J

    .line 122
    move-result-wide v7

    .line 123
    const/high16 v0, 0x3f000000    # 0.5f

    .line 125
    cmpg-float p2, p2, v0

    .line 127
    if-gez p2, :cond_3

    .line 129
    iget p1, p0, Landroidx/compose/ui/graphics/u3;->m:I

    .line 131
    :goto_1
    move v9, p1

    .line 132
    goto :goto_2

    .line 133
    :cond_3
    iget p1, p1, Landroidx/compose/ui/graphics/u3;->m:I

    .line 135
    goto :goto_1

    .line 136
    :goto_2
    invoke-direct/range {v2 .. v9}, Landroidx/compose/ui/graphics/u3;-><init>(Ljava/util/List;Ljava/util/List;JJI)V

    .line 139
    return-object v2

    .line 140
    :cond_4
    return-object v0
.end method

.method public c()J
    .locals 8

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long/2addr v0, v2

    .line 6
    long-to-int v0, v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 14
    move-result v0

    .line 15
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 18
    cmpg-float v0, v0, v1

    .line 20
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 22
    if-gtz v0, :cond_0

    .line 24
    iget-wide v4, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 26
    shr-long/2addr v4, v2

    .line 27
    long-to-int v0, v4

    .line 28
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 35
    move-result v0

    .line 36
    cmpg-float v0, v0, v1

    .line 38
    if-gtz v0, :cond_0

    .line 40
    iget-wide v4, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 42
    shr-long/2addr v4, v2

    .line 43
    long-to-int v0, v4

    .line 44
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result v0

    .line 48
    iget-wide v4, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 50
    shr-long/2addr v4, v2

    .line 51
    long-to-int v4, v4

    .line 52
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    move-result v4

    .line 56
    sub-float/2addr v0, v4

    .line 57
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 60
    move-result v0

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    move v0, v3

    .line 63
    :goto_0
    iget-wide v4, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 65
    const-wide v6, 0xffffffffL

    .line 70
    and-long/2addr v4, v6

    .line 71
    long-to-int v4, v4

    .line 72
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 75
    move-result v4

    .line 76
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 79
    move-result v4

    .line 80
    cmpg-float v4, v4, v1

    .line 82
    if-gtz v4, :cond_1

    .line 84
    iget-wide v4, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 86
    and-long/2addr v4, v6

    .line 87
    long-to-int v4, v4

    .line 88
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 91
    move-result v4

    .line 92
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 95
    move-result v4

    .line 96
    cmpg-float v1, v4, v1

    .line 98
    if-gtz v1, :cond_1

    .line 100
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 102
    and-long/2addr v3, v6

    .line 103
    long-to-int v1, v3

    .line 104
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    move-result v1

    .line 108
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 110
    and-long/2addr v3, v6

    .line 111
    long-to-int v3, v3

    .line 112
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 115
    move-result v3

    .line 116
    sub-float/2addr v1, v3

    .line 117
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 120
    move-result v3

    .line 121
    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 124
    move-result v0

    .line 125
    int-to-long v0, v0

    .line 126
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 129
    move-result v3

    .line 130
    int-to-long v3, v3

    .line 131
    shl-long/2addr v0, v2

    .line 132
    and-long v2, v3, v6

    .line 134
    or-long/2addr v0, v2

    .line 135
    return-wide v0
.end method

.method public d(J)Landroid/graphics/Shader;
    .locals 14
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 3
    const/16 v2, 0x20

    .line 5
    shr-long/2addr v0, v2

    .line 6
    long-to-int v0, v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 10
    move-result v0

    .line 11
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 13
    cmpg-float v0, v0, v1

    .line 15
    if-nez v0, :cond_0

    .line 17
    shr-long v3, p1, v2

    .line 19
    :goto_0
    long-to-int v0, v3

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 27
    shr-long/2addr v3, v2

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 31
    const-wide v5, 0xffffffffL

    .line 36
    and-long/2addr v3, v5

    .line 37
    long-to-int v3, v3

    .line 38
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result v3

    .line 42
    cmpg-float v3, v3, v1

    .line 44
    if-nez v3, :cond_1

    .line 46
    and-long v3, p1, v5

    .line 48
    :goto_2
    long-to-int v3, v3

    .line 49
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 52
    move-result v3

    .line 53
    goto :goto_3

    .line 54
    :cond_1
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 56
    and-long/2addr v3, v5

    .line 57
    goto :goto_2

    .line 58
    :goto_3
    iget-wide v7, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 60
    shr-long/2addr v7, v2

    .line 61
    long-to-int v4, v7

    .line 62
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    move-result v4

    .line 66
    cmpg-float v4, v4, v1

    .line 68
    if-nez v4, :cond_2

    .line 70
    shr-long v7, p1, v2

    .line 72
    :goto_4
    long-to-int v4, v7

    .line 73
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    move-result v4

    .line 77
    goto :goto_5

    .line 78
    :cond_2
    iget-wide v7, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 80
    shr-long/2addr v7, v2

    .line 81
    goto :goto_4

    .line 82
    :goto_5
    iget-wide v7, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 84
    and-long/2addr v7, v5

    .line 85
    long-to-int v7, v7

    .line 86
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 89
    move-result v7

    .line 90
    cmpg-float v1, v7, v1

    .line 92
    if-nez v1, :cond_3

    .line 94
    and-long v7, p1, v5

    .line 96
    :goto_6
    long-to-int v1, v7

    .line 97
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 100
    move-result v1

    .line 101
    goto :goto_7

    .line 102
    :cond_3
    iget-wide v7, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 104
    and-long/2addr v7, v5

    .line 105
    goto :goto_6

    .line 106
    :goto_7
    iget-object v11, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 108
    iget-object v12, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 110
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 113
    move-result v0

    .line 114
    int-to-long v7, v0

    .line 115
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 118
    move-result v0

    .line 119
    int-to-long v9, v0

    .line 120
    shl-long/2addr v7, v2

    .line 121
    and-long/2addr v9, v5

    .line 122
    or-long/2addr v7, v9

    .line 123
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 126
    move-result v0

    .line 127
    int-to-long v3, v0

    .line 128
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 131
    move-result v0

    .line 132
    int-to-long v0, v0

    .line 133
    shl-long v2, v3, v2

    .line 135
    and-long/2addr v0, v5

    .line 136
    or-long v9, v2, v0

    .line 138
    iget v13, p0, Landroidx/compose/ui/graphics/u3;->m:I

    .line 140
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/graphics/h1;->c(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;

    .line 143
    move-result-object v0

    .line 144
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/graphics/u3;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 13
    check-cast p1, Landroidx/compose/ui/graphics/u3;

    .line 15
    iget-object v3, p1, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 26
    iget-object v3, p1, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 37
    iget-wide v5, p1, Landroidx/compose/ui/graphics/u3;->k:J

    .line 39
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 48
    iget-wide v5, p1, Landroidx/compose/ui/graphics/u3;->l:J

    .line 50
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 56
    return v2

    .line 57
    :cond_5
    iget v1, p0, Landroidx/compose/ui/graphics/u3;->m:I

    .line 59
    iget p1, p1, Landroidx/compose/ui/graphics/u3;->m:I

    .line 61
    if-ne v1, p1, :cond_6

    .line 63
    return v0

    .line 64
    :cond_6
    return v2
.end method

.method public final h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 12
    if-eqz v2, :cond_0

    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    add-int/2addr v0, v2

    .line 21
    mul-int/2addr v0, v1

    .line 22
    iget-wide v2, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 30
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 33
    move-result v0

    .line 34
    iget v1, p0, Landroidx/compose/ui/graphics/u3;->m:I

    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 39
    move-result v1

    .line 40
    add-int/2addr v1, v0

    .line 41
    return v1
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 3
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 3
    return-wide v0
.end method

.method public final k()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/u3;->m:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 13
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 3
    const-wide v2, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 8
    and-long/2addr v0, v2

    .line 9
    xor-long/2addr v0, v2

    .line 10
    const-wide v4, 0x100000001L

    .line 15
    sub-long/2addr v0, v4

    .line 16
    const-wide v6, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 21
    and-long/2addr v0, v6

    .line 22
    const-wide/16 v8, 0x0

    .line 24
    cmp-long v0, v0, v8

    .line 26
    const-string v1, ""

    .line 28
    const-string v10, ", "

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    const-string v11, "start="

    .line 36
    invoke-direct {v0, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    iget-wide v11, p0, Landroidx/compose/ui/graphics/u3;->k:J

    .line 41
    invoke-static {v11, v12}, Lo0/g;->z(J)Ljava/lang/String;

    .line 44
    move-result-object v11

    .line 45
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v0, v1

    .line 57
    :goto_0
    iget-wide v11, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 59
    and-long/2addr v11, v2

    .line 60
    xor-long/2addr v2, v11

    .line 61
    sub-long/2addr v2, v4

    .line 62
    and-long/2addr v2, v6

    .line 63
    cmp-long v2, v2, v8

    .line 65
    if-nez v2, :cond_1

    .line 67
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    const-string v2, "end="

    .line 71
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    iget-wide v2, p0, Landroidx/compose/ui/graphics/u3;->l:J

    .line 76
    invoke-static {v2, v3}, Lo0/g;->z(J)Ljava/lang/String;

    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    move-result-object v1

    .line 90
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 92
    const-string v3, "LinearGradient(colors="

    .line 94
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    iget-object v3, p0, Landroidx/compose/ui/graphics/u3;->i:Ljava/util/List;

    .line 99
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    const-string v3, ", stops="

    .line 104
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    iget-object v3, p0, Landroidx/compose/ui/graphics/u3;->j:Ljava/util/List;

    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    const-string v0, "tileMode="

    .line 123
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    iget v0, p0, Landroidx/compose/ui/graphics/u3;->m:I

    .line 128
    invoke-static {v0}, Landroidx/compose/ui/graphics/q5;->j(I)Ljava/lang/String;

    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    const/16 v0, 0x29

    .line 137
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 140
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    move-result-object v0

    .line 144
    return-object v0
.end method
