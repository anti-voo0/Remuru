.class public final Landroidx/compose/ui/graphics/u4;
.super Landroidx/compose/ui/graphics/f5;
.source "Brush.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/p3;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/RadialGradient\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,872:1\n139#2:873\n139#2:898\n33#3:874\n53#4,3:875\n60#4:880\n70#4:883\n60#4:886\n70#4:890\n53#4,3:894\n278#5:878\n30#5:893\n273#5:897\n65#6:879\n69#6:882\n65#6:885\n69#6:889\n23#7:881\n23#7:884\n23#7:887\n23#7:891\n57#8:888\n61#8:892\n151#9,2:899\n35#9,5:901\n153#9:906\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/RadialGradient\n*L\n576#1:873\n627#1:898\n577#1:874\n577#1:875,3\n587#1:880\n588#1:883\n590#1:886\n591#1:890\n597#1:894,3\n585#1:878\n597#1:893\n626#1:897\n587#1:879\n588#1:882\n590#1:885\n591#1:889\n587#1:881\n588#1:884\n590#1:887\n591#1:891\n590#1:888\n591#1:892\n647#1:899,2\n647#1:901,5\n647#1:906\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0015\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002BC\u0008\u0000\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\u0008\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ#\u0010!\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008!\u0010\"R \u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008#\u0010%R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008&\u0010$\u001a\u0004\u0008\'\u0010%R\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R\u001a\u0010\n\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008&\u0010-R\u001a\u0010\u000c\u001a\u00020\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u0008+\u0010\u001cR\u0014\u00101\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00080\u0010*\u00a8\u00062"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/u4;",
        "Landroidx/compose/ui/graphics/f5;",
        "Landroidx/compose/ui/graphics/p3;",
        "",
        "Landroidx/compose/ui/graphics/h2;",
        "colors",
        "",
        "stops",
        "Lo0/g;",
        "center",
        "radius",
        "Landroidx/compose/ui/graphics/q5;",
        "tileMode",
        "<init>",
        "(Ljava/util/List;Ljava/util/List;JFILkotlin/jvm/internal/DefaultConstructorMarker;)V",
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
        "()Ljava/util/List;",
        "j",
        "k",
        "J",
        "h",
        "()J",
        "l",
        "F",
        "()F",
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
        "SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/RadialGradient\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,872:1\n139#2:873\n139#2:898\n33#3:874\n53#4,3:875\n60#4:880\n70#4:883\n60#4:886\n70#4:890\n53#4,3:894\n278#5:878\n30#5:893\n273#5:897\n65#6:879\n69#6:882\n65#6:885\n69#6:889\n23#7:881\n23#7:884\n23#7:887\n23#7:891\n57#8:888\n61#8:892\n151#9,2:899\n35#9,5:901\n153#9:906\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/RadialGradient\n*L\n576#1:873\n627#1:898\n577#1:874\n577#1:875,3\n587#1:880\n588#1:883\n590#1:886\n591#1:890\n597#1:894,3\n585#1:878\n597#1:893\n626#1:897\n587#1:879\n588#1:882\n590#1:885\n591#1:889\n587#1:881\n588#1:884\n590#1:887\n591#1:891\n590#1:888\n591#1:892\n647#1:899,2\n647#1:901,5\n647#1:906\n*E\n"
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

.field private final l:F

.field private final m:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Ljava/util/List;Ljava/util/List;JFI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;JFI)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/graphics/f5;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 4
    iput-object p2, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 5
    iput-wide p3, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 6
    iput p5, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 7
    iput p6, p0, Landroidx/compose/ui/graphics/u4;->m:I

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;JFIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    .prologue
    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_0

    const/4 p2, 0x0

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p7, 0x10

    if-eqz p2, :cond_1

    .line 8
    sget-object p2, Landroidx/compose/ui/graphics/q5;->b:Landroidx/compose/ui/graphics/q5$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/ui/graphics/q5;->a()I

    move-result p6

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-wide v3, p3

    move v5, p5

    move v6, p6

    .line 10
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/graphics/u4;-><init>(Ljava/util/List;Ljava/util/List;JFI)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;JFILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/ui/graphics/u4;-><init>(Ljava/util/List;Ljava/util/List;JFI)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;F)Ljava/lang/Object;
    .locals 9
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
    iget-object v1, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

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
    iget-object v4, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 71
    iget-wide v5, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 73
    iget v7, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 75
    iget v8, p0, Landroidx/compose/ui/graphics/u4;->m:I

    .line 77
    new-instance v2, Landroidx/compose/ui/graphics/u4;

    .line 79
    invoke-direct/range {v2 .. v8}, Landroidx/compose/ui/graphics/u4;-><init>(Ljava/util/List;Ljava/util/List;JFI)V

    .line 82
    move-object p1, v2

    .line 83
    :cond_2
    instance-of v1, p1, Landroidx/compose/ui/graphics/u4;

    .line 85
    if-eqz v1, :cond_4

    .line 87
    new-instance v2, Landroidx/compose/ui/graphics/u4;

    .line 89
    iget-object v0, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 91
    check-cast p1, Landroidx/compose/ui/graphics/u4;

    .line 93
    iget-object v1, p1, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 95
    invoke-static {v0, v1, p2}, Landroidx/compose/ui/graphics/y1;->b(Ljava/util/List;Ljava/util/List;F)Ljava/util/List;

    .line 98
    move-result-object v3

    .line 99
    iget-object v0, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 101
    iget-object v1, p1, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 103
    invoke-static {v0, v1, p2}, Landroidx/compose/ui/graphics/y1;->d(Ljava/util/List;Ljava/util/List;F)Ljava/util/List;

    .line 106
    move-result-object v4

    .line 107
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 109
    iget-wide v5, p1, Landroidx/compose/ui/graphics/u4;->k:J

    .line 111
    invoke-static {v0, v1, v5, v6, p2}, Lo0/h;->h(JJF)J

    .line 114
    move-result-wide v5

    .line 115
    iget v0, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 117
    iget v1, p1, Landroidx/compose/ui/graphics/u4;->l:F

    .line 119
    invoke-static {v0, v1, p2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 122
    move-result v7

    .line 123
    const/high16 v0, 0x3f000000    # 0.5f

    .line 125
    cmpg-float p2, p2, v0

    .line 127
    if-gez p2, :cond_3

    .line 129
    iget p1, p0, Landroidx/compose/ui/graphics/u4;->m:I

    .line 131
    :goto_1
    move v8, p1

    .line 132
    goto :goto_2

    .line 133
    :cond_3
    iget p1, p1, Landroidx/compose/ui/graphics/u4;->m:I

    .line 135
    goto :goto_1

    .line 136
    :goto_2
    invoke-direct/range {v2 .. v8}, Landroidx/compose/ui/graphics/u4;-><init>(Ljava/util/List;Ljava/util/List;JFI)V

    .line 139
    return-object v2

    .line 140
    :cond_4
    return-object v0
.end method

.method public c()J
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 6
    move-result v0

    .line 7
    const v1, 0x7fffffff

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 13
    if-ge v0, v1, :cond_0

    .line 15
    iget v0, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 17
    const/4 v1, 0x2

    .line 18
    int-to-float v1, v1

    .line 19
    mul-float v2, v0, v1

    .line 21
    mul-float/2addr v0, v1

    .line 22
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 25
    move-result v1

    .line 26
    int-to-long v1, v1

    .line 27
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 30
    move-result v0

    .line 31
    int-to-long v3, v0

    .line 32
    const/16 v0, 0x20

    .line 34
    shl-long v0, v1, v0

    .line 36
    const-wide v5, 0xffffffffL

    .line 41
    and-long v2, v3, v5

    .line 43
    or-long/2addr v0, v2

    .line 44
    return-wide v0

    .line 45
    :cond_0
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Lo0/n;->a()J

    .line 53
    move-result-wide v0

    .line 54
    return-wide v0
.end method

.method public d(J)Landroid/graphics/Shader;
    .locals 13
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v2, v0

    .line 9
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v2, v2, v4

    .line 16
    const/high16 v3, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 18
    const-wide v4, 0xffffffffL

    .line 23
    const/16 v6, 0x20

    .line 25
    if-nez v2, :cond_0

    .line 27
    invoke-static {p1, p2}, Lo0/o;->b(J)J

    .line 30
    move-result-wide v0

    .line 31
    shr-long v7, v0, v6

    .line 33
    long-to-int v2, v7

    .line 34
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 37
    move-result v2

    .line 38
    and-long/2addr v0, v4

    .line 39
    long-to-int v0, v0

    .line 40
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 43
    move-result v0

    .line 44
    goto :goto_3

    .line 45
    :cond_0
    shr-long/2addr v0, v6

    .line 46
    long-to-int v0, v0

    .line 47
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    move-result v0

    .line 51
    cmpg-float v0, v0, v3

    .line 53
    if-nez v0, :cond_1

    .line 55
    shr-long v0, p1, v6

    .line 57
    :goto_0
    long-to-int v0, v0

    .line 58
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    move-result v0

    .line 62
    move v2, v0

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 66
    shr-long/2addr v0, v6

    .line 67
    goto :goto_0

    .line 68
    :goto_1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 70
    and-long/2addr v0, v4

    .line 71
    long-to-int v0, v0

    .line 72
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 75
    move-result v0

    .line 76
    cmpg-float v0, v0, v3

    .line 78
    if-nez v0, :cond_2

    .line 80
    and-long v0, p1, v4

    .line 82
    :goto_2
    long-to-int v0, v0

    .line 83
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 86
    move-result v0

    .line 87
    goto :goto_3

    .line 88
    :cond_2
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 90
    and-long/2addr v0, v4

    .line 91
    goto :goto_2

    .line 92
    :goto_3
    iget-object v10, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 94
    iget-object v11, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 96
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 99
    move-result v1

    .line 100
    int-to-long v1, v1

    .line 101
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 104
    move-result v0

    .line 105
    int-to-long v7, v0

    .line 106
    shl-long v0, v1, v6

    .line 108
    and-long/2addr v4, v7

    .line 109
    or-long v7, v0, v4

    .line 111
    iget v0, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 113
    cmpg-float v1, v0, v3

    .line 115
    if-nez v1, :cond_3

    .line 117
    invoke-static {p1, p2}, Lo0/n;->q(J)F

    .line 120
    move-result p1

    .line 121
    const/4 p2, 0x2

    .line 122
    int-to-float p2, p2

    .line 123
    div-float v0, p1, p2

    .line 125
    :cond_3
    move v9, v0

    .line 126
    iget v12, p0, Landroidx/compose/ui/graphics/u4;->m:I

    .line 128
    invoke-static/range {v7 .. v12}, Landroidx/compose/ui/graphics/h1;->d(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;

    .line 131
    move-result-object p1

    .line 132
    return-object p1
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
    instance-of v1, p1, Landroidx/compose/ui/graphics/u4;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 13
    check-cast p1, Landroidx/compose/ui/graphics/u4;

    .line 15
    iget-object v3, p1, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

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
    iget-object v1, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 26
    iget-object v3, p1, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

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
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 37
    iget-wide v5, p1, Landroidx/compose/ui/graphics/u4;->k:J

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
    iget v1, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 48
    iget v3, p1, Landroidx/compose/ui/graphics/u4;->l:F

    .line 50
    cmpg-float v1, v1, v3

    .line 52
    if-nez v1, :cond_5

    .line 54
    iget v1, p0, Landroidx/compose/ui/graphics/u4;->m:I

    .line 56
    iget p1, p1, Landroidx/compose/ui/graphics/u4;->m:I

    .line 58
    if-ne v1, p1, :cond_5

    .line 60
    return v0

    .line 61
    :cond_5
    return v2
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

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
    iget-wide v2, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 27
    move-result v0

    .line 28
    iget v2, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 33
    move-result v0

    .line 34
    iget v1, p0, Landroidx/compose/ui/graphics/u4;->m:I

    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 39
    move-result v1

    .line 40
    add-int/2addr v1, v0

    .line 41
    return v1
.end method

.method public final i()Ljava/util/List;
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
    iget-object v0, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 3
    return v0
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
    iget-object v0, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/u4;->m:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v0, v2

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v0, v0, v2

    .line 16
    const-string v1, ""

    .line 18
    const-string v2, ", "

    .line 20
    if-eqz v0, :cond_0

    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    const-string v3, "center="

    .line 26
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    iget-wide v3, p0, Landroidx/compose/ui/graphics/u4;->k:J

    .line 31
    invoke-static {v3, v4}, Lo0/g;->z(J)Ljava/lang/String;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v0, v1

    .line 47
    :goto_0
    iget v3, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 49
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 52
    move-result v3

    .line 53
    const v4, 0x7fffffff

    .line 56
    and-int/2addr v3, v4

    .line 57
    const/high16 v4, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 59
    if-ge v3, v4, :cond_1

    .line 61
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    const-string v3, "radius="

    .line 65
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    iget v3, p0, Landroidx/compose/ui/graphics/u4;->l:F

    .line 70
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    move-result-object v1

    .line 80
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 82
    const-string v4, "RadialGradient(colors="

    .line 84
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    iget-object v4, p0, Landroidx/compose/ui/graphics/u4;->i:Ljava/util/List;

    .line 89
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    const-string v4, ", stops="

    .line 94
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    iget-object v4, p0, Landroidx/compose/ui/graphics/u4;->j:Ljava/util/List;

    .line 99
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    const-string v0, "tileMode="

    .line 113
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    iget v0, p0, Landroidx/compose/ui/graphics/u4;->m:I

    .line 118
    invoke-static {v0}, Landroidx/compose/ui/graphics/q5;->j(I)Ljava/lang/String;

    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    const/16 v0, 0x29

    .line 127
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 130
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    move-result-object v0

    .line 134
    return-object v0
.end method
