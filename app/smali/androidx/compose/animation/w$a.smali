.class final Landroidx/compose/animation/w$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimateBoundsModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/w;->b3(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/t2$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode$approachMeasure$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,555:1\n1#2:556\n71#3:557\n65#3:558\n73#3:561\n69#3:562\n60#4:559\n70#4:563\n22#5:560\n26#5:564\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode$approachMeasure$1\n*L\n313#1:557\n313#1:558\n313#1:561\n313#1:562\n313#1:559\n313#1:563\n313#1:560\n314#1:564\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "d",
        "(Landroidx/compose/ui/layout/t2$a;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode$approachMeasure$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,555:1\n1#2:556\n71#3:557\n65#3:558\n73#3:561\n69#3:562\n60#4:559\n70#4:563\n22#5:560\n26#5:564\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode$approachMeasure$1\n*L\n313#1:557\n313#1:558\n313#1:561\n313#1:562\n313#1:559\n313#1:563\n313#1:560\n314#1:564\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/w;

.field final synthetic c:Landroidx/compose/ui/layout/t2;


# direct methods
.method constructor <init>(Landroidx/compose/animation/w;Landroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w$a;->b:Landroidx/compose/animation/w;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/w$a;->c:Landroidx/compose/ui/layout/t2;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w$a;->b:Landroidx/compose/animation/w;

    .line 3
    invoke-static {v0}, Landroidx/compose/animation/w;->gc(Landroidx/compose/animation/w;)Landroidx/compose/animation/z;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/z;->h()Lo0/j;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/compose/animation/w$a;->b:Landroidx/compose/animation/w;

    .line 13
    invoke-virtual {v1}, Landroidx/compose/animation/w;->mc()Landroidx/compose/ui/layout/b1;

    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Landroidx/compose/animation/w$a;->b:Landroidx/compose/animation/w;

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    invoke-interface {v1, p1}, Landroidx/compose/ui/layout/b1;->T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;

    .line 28
    move-result-object v1

    .line 29
    sget-object v4, Lo0/g;->b:Lo0/g$a;

    .line 31
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Lo0/g;->c()J

    .line 37
    move-result-wide v4

    .line 38
    invoke-virtual {v2}, Landroidx/compose/animation/w;->hc()Z

    .line 41
    move-result v2

    .line 42
    invoke-interface {v1, v3, v4, v5, v2}, Landroidx/compose/ui/layout/j0;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 45
    move-result-wide v1

    .line 46
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 49
    move-result-object v1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 v1, 0x0

    .line 52
    :goto_0
    if-eqz v0, :cond_1

    .line 54
    iget-object v2, p0, Landroidx/compose/animation/w$a;->b:Landroidx/compose/animation/w;

    .line 56
    invoke-static {v2}, Landroidx/compose/animation/w;->gc(Landroidx/compose/animation/w;)Landroidx/compose/animation/z;

    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v0}, Lo0/j;->E()J

    .line 63
    move-result-wide v3

    .line 64
    invoke-virtual {v0}, Lo0/j;->z()J

    .line 67
    move-result-wide v5

    .line 68
    invoke-virtual {v2, v3, v4, v5, v6}, Landroidx/compose/animation/z;->m(JJ)V

    .line 71
    invoke-virtual {v0}, Lo0/j;->E()J

    .line 74
    move-result-wide v2

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    iget-object v0, p0, Landroidx/compose/animation/w$a;->b:Landroidx/compose/animation/w;

    .line 78
    invoke-static {v0}, Landroidx/compose/animation/w;->gc(Landroidx/compose/animation/w;)Landroidx/compose/animation/z;

    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Landroidx/compose/animation/z;->c()Lo0/j;

    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_2

    .line 88
    invoke-virtual {v0}, Lo0/j;->E()J

    .line 91
    move-result-wide v2

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 95
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-static {}, Lo0/g;->c()J

    .line 101
    move-result-wide v2

    .line 102
    :goto_1
    if-eqz v1, :cond_3

    .line 104
    invoke-virtual {v1}, Lo0/g;->B()J

    .line 107
    move-result-wide v0

    .line 108
    invoke-static {v2, v3, v0, v1}, Lo0/g;->v(JJ)J

    .line 111
    move-result-wide v0

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 115
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    invoke-static {}, Lo0/g;->c()J

    .line 121
    move-result-wide v0

    .line 122
    :goto_2
    const/16 v2, 0x20

    .line 124
    shr-long v2, v0, v2

    .line 126
    long-to-int v2, v2

    .line 127
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 130
    move-result v2

    .line 131
    const-wide v3, 0xffffffffL

    .line 136
    and-long/2addr v0, v3

    .line 137
    long-to-int v0, v0

    .line 138
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 141
    move-result v0

    .line 142
    iget-object v4, p0, Landroidx/compose/animation/w$a;->c:Landroidx/compose/ui/layout/t2;

    .line 144
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 147
    move-result v5

    .line 148
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 151
    move-result v6

    .line 152
    const/4 v8, 0x4

    .line 153
    const/4 v9, 0x0

    .line 154
    const/4 v7, 0x0

    .line 155
    move-object v3, p1

    .line 156
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 159
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/w$a;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
