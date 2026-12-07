.class final Lcoil3/compose/g0$c;
.super Ljava/lang/Object;
.source "SubcomposeAsyncImage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcoil3/compose/g0;->i(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;)Lkotlin/jvm/functions/Function3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Lcoil3/compose/i0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSubcomposeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeAsyncImage.kt\ncoil3/compose/SubcomposeAsyncImageKt$contentOf$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n1#2:330\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSubcomposeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeAsyncImage.kt\ncoil3/compose/SubcomposeAsyncImageKt$contentOf$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,329:1\n1#2:330\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "Lcoil3/compose/i0;",
            "Lcoil3/compose/g$c$c;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "Lcoil3/compose/i0;",
            "Lcoil3/compose/g$c$d;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "Lcoil3/compose/i0;",
            "Lcoil3/compose/g$c$b;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Lcoil3/compose/i0;",
            "-",
            "Lcoil3/compose/g$c$c;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Lcoil3/compose/i0;",
            "-",
            "Lcoil3/compose/g$c$d;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Lcoil3/compose/i0;",
            "-",
            "Lcoil3/compose/g$c$b;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcoil3/compose/g0$c;->a:Lkotlin/jvm/functions/Function4;

    .line 3
    iput-object p2, p0, Lcoil3/compose/g0$c;->b:Lkotlin/jvm/functions/Function4;

    .line 5
    iput-object p3, p0, Lcoil3/compose/g0$c;->c:Lkotlin/jvm/functions/Function4;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Lcoil3/compose/i0;Landroidx/compose/runtime/h0;I)V
    .locals 12
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v1, p3, 0x6

    .line 3
    if-nez v1, :cond_1

    .line 5
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v1, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x2

    .line 14
    :goto_0
    or-int/2addr v1, p3

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v1, p3

    .line 17
    :goto_1
    and-int/lit8 v2, v1, 0x13

    .line 19
    const/16 v3, 0x12

    .line 21
    if-ne v2, v3, :cond_3

    .line 23
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->n()Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_2

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 33
    return-void

    .line 34
    :cond_3
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_4

    .line 40
    const-string v2, "coil3.compose.contentOf.<anonymous> (SubcomposeAsyncImage.kt:303)"

    .line 42
    const v3, -0x41f77c73

    .line 45
    const/4 v4, -0x1

    .line 46
    invoke-static {v3, v1, v4, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 49
    :cond_4
    invoke-interface {p1}, Lcoil3/compose/i0;->a()Lcoil3/compose/g;

    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Lcoil3/compose/g;->E()Lkotlinx/coroutines/flow/x0;

    .line 56
    move-result-object v2

    .line 57
    const/4 v3, 0x1

    .line 58
    const/4 v4, 0x0

    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-static {v2, v4, p2, v5, v3}, Landroidx/compose/runtime/t8;->b(Lkotlinx/coroutines/flow/x0;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 63
    move-result-object v2

    .line 64
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Lcoil3/compose/g$c;

    .line 70
    instance-of v3, v2, Lcoil3/compose/g$c$c;

    .line 72
    if-eqz v3, :cond_6

    .line 74
    iget-object v3, p0, Lcoil3/compose/g0$c;->a:Lkotlin/jvm/functions/Function4;

    .line 76
    if-eqz v3, :cond_5

    .line 78
    const v3, 0x51340bfe

    .line 81
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 84
    iget-object v3, p0, Lcoil3/compose/g0$c;->a:Lkotlin/jvm/functions/Function4;

    .line 86
    and-int/lit8 v1, v1, 0xe

    .line 88
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v3, p1, v2, p2, v1}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 100
    goto :goto_3

    .line 101
    :cond_5
    const v2, -0x2ab23d67

    .line 104
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 107
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 110
    goto :goto_5

    .line 111
    :cond_6
    instance-of v3, v2, Lcoil3/compose/g$c$d;

    .line 113
    if-eqz v3, :cond_8

    .line 115
    iget-object v3, p0, Lcoil3/compose/g0$c;->b:Lkotlin/jvm/functions/Function4;

    .line 117
    if-eqz v3, :cond_7

    .line 119
    const v3, 0x513417be

    .line 122
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 125
    iget-object v3, p0, Lcoil3/compose/g0$c;->b:Lkotlin/jvm/functions/Function4;

    .line 127
    and-int/lit8 v1, v1, 0xe

    .line 129
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    move-result-object v1

    .line 133
    invoke-interface {v3, p1, v2, p2, v1}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 141
    goto :goto_3

    .line 142
    :cond_7
    const v2, -0x2ab0d127

    .line 145
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 148
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 151
    goto :goto_5

    .line 152
    :cond_8
    instance-of v3, v2, Lcoil3/compose/g$c$b;

    .line 154
    if-eqz v3, :cond_a

    .line 156
    iget-object v3, p0, Lcoil3/compose/g0$c;->c:Lkotlin/jvm/functions/Function4;

    .line 158
    if-eqz v3, :cond_9

    .line 160
    const v3, 0x513422be

    .line 163
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 166
    iget-object v3, p0, Lcoil3/compose/g0$c;->c:Lkotlin/jvm/functions/Function4;

    .line 168
    and-int/lit8 v1, v1, 0xe

    .line 170
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    move-result-object v1

    .line 174
    invoke-interface {v3, p1, v2, p2, v1}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 182
    :goto_3
    const v0, -0x2aad4287

    .line 185
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 188
    :goto_4
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 191
    goto :goto_6

    .line 192
    :cond_9
    const v2, -0x2aaf7c27

    .line 195
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 198
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 201
    goto :goto_5

    .line 202
    :cond_a
    instance-of v2, v2, Lcoil3/compose/g$c$a;

    .line 204
    if-eqz v2, :cond_c

    .line 206
    :goto_5
    const v2, 0x51343426

    .line 209
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 212
    and-int/lit8 v10, v1, 0xe

    .line 214
    const/4 v7, 0x0

    .line 215
    const/4 v8, 0x0

    .line 216
    const/4 v1, 0x0

    .line 217
    const/4 v2, 0x0

    .line 218
    const/4 v3, 0x0

    .line 219
    const/4 v4, 0x0

    .line 220
    const/4 v5, 0x0

    .line 221
    const/4 v6, 0x0

    .line 222
    const/16 v11, 0xff

    .line 224
    move-object v0, p1

    .line 225
    move-object v9, p2

    .line 226
    invoke-static/range {v0 .. v11}, Lcoil3/compose/g0;->f(Lcoil3/compose/i0;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ZLandroidx/compose/runtime/h0;II)V

    .line 229
    goto :goto_4

    .line 230
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_b

    .line 236
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 239
    :cond_b
    return-void

    .line 240
    :cond_c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 242
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 245
    throw v0
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcoil3/compose/i0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcoil3/compose/g0$c;->d(Lcoil3/compose/i0;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
