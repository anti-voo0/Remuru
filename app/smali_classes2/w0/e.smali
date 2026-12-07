.class public final Lw0/e;
.super Ljava/lang/Object;
.source "PainterResources.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPainterResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,122:1\n75#2:123\n75#2:124\n75#2:125\n75#2:132\n1047#3,6:126\n*S KotlinDebug\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n*L\n58#1:123\n60#1:124\n61#1:125\n89#1:132\n72#1:126,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0001\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a3\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "",
        "id",
        "Landroidx/compose/ui/graphics/painter/e;",
        "c",
        "(ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/painter/e;",
        "Landroid/content/res/Resources$Theme;",
        "Landroid/content/res/Resources;",
        "theme",
        "res",
        "changingConfigurations",
        "Landroidx/compose/ui/graphics/vector/d;",
        "b",
        "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/d;",
        "",
        "path",
        "Landroidx/compose/ui/graphics/l3;",
        "a",
        "(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/l3;",
        "",
        "Ljava/lang/String;",
        "errorMessage",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPainterResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,122:1\n75#2:123\n75#2:124\n75#2:125\n75#2:132\n1047#3,6:126\n*S KotlinDebug\n*F\n+ 1 PainterResources.android.kt\nandroidx/compose/ui/res/PainterResources_androidKt\n*L\n58#1:123\n60#1:124\n61#1:125\n89#1:132\n72#1:126,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP"

    sput-object v0, Lw0/e;->a:Ljava/lang/String;

    return-void
.end method

.method private static final a(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/l3;
    .locals 2

    .prologue
    .line 1
    :try_start_0
    sget-object v0, Landroidx/compose/ui/graphics/l3;->a:Landroidx/compose/ui/graphics/l3$a;

    .line 3
    invoke-static {v0, p1, p2}, Lw0/c;->b(Landroidx/compose/ui/graphics/l3$a;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/l3;

    .line 6
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p0

    .line 8
    :catch_0
    move-exception p1

    .line 9
    new-instance p2, Landroidx/compose/ui/res/ResourceResolutionException;

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "Error attempting to load resource: "

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object p0

    .line 25
    invoke-direct {p2, p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    throw p2
.end method

.method private static final b(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/d;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1009
        key = 0x14d7d89
        startOffset = 0xd4e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:87)"

    .line 10
    const v2, 0x14d7d89

    .line 13
    invoke-static {v2, p5, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p5

    .line 20
    invoke-interface {p4, p5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p4

    .line 24
    check-cast p4, Lw0/d;

    .line 26
    new-instance p5, Lw0/d$b;

    .line 28
    invoke-direct {p5, p0, p2}, Lw0/d$b;-><init>(Landroid/content/res/Resources$Theme;I)V

    .line 31
    invoke-virtual {p4, p5}, Lw0/d;->b(Lw0/d$b;)Lw0/d$a;

    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_2

    .line 37
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 40
    move-result-object p2

    .line 41
    invoke-static {p2}, Landroidx/compose/ui/graphics/vector/compat/c;->m(Lorg/xmlpull/v1/XmlPullParser;)Lorg/xmlpull/v1/XmlPullParser;

    .line 44
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    const-string v1, "vector"

    .line 50
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 56
    invoke-static {p0, p1, p2, p3}, Lw0/i;->a(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Lw0/d$a;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p4, p5, v0}, Lw0/d;->d(Lw0/d$b;Lw0/d$a;)V

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 66
    const-string p1, "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP"

    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p0

    .line 72
    :cond_2
    :goto_0
    invoke-virtual {v0}, Lw0/d$a;->f()Landroidx/compose/ui/graphics/vector/d;

    .line 75
    move-result-object p0

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_3

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 85
    :cond_3
    return-object p0
.end method

.method public static final c(ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/painter/e;
    .locals 13
    .param p0    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xc4a
        key = 0x1c403a8f
        startOffset = 0x95c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move v0, p2

    .line 2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    const-string v1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:56)"

    .line 10
    const v3, 0x1c403a8f

    .line 13
    const/4 v5, -0x1

    .line 14
    invoke-static {v3, p2, v5, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 17
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroid/content/Context;

    .line 27
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->g()Landroidx/compose/runtime/g6;

    .line 30
    move-result-object v3

    .line 31
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/content/res/Resources;

    .line 37
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f()Landroidx/compose/runtime/g6;

    .line 40
    move-result-object v5

    .line 41
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Lw0/g;

    .line 47
    invoke-virtual {v5, v3, p0}, Lw0/g;->b(Landroid/content/res/Resources;I)Landroid/util/TypedValue;

    .line 50
    move-result-object v5

    .line 51
    iget-object v6, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 53
    const/4 v7, 0x1

    .line 54
    const/4 v8, 0x0

    .line 55
    if-eqz v6, :cond_1

    .line 57
    const/4 v9, 0x0

    .line 58
    const-string v10, ".xml"

    .line 60
    const/4 v11, 0x2

    .line 61
    invoke-static {v6, v10, v8, v11, v9}, Lkotlin/text/StringsKt;->t3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 64
    move-result v9

    .line 65
    if-ne v9, v7, :cond_1

    .line 67
    const v6, -0x699b7fa2

    .line 70
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 73
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 76
    move-result-object v0

    .line 77
    iget v1, v5, Landroid/util/TypedValue;->changingConfigurations:I

    .line 79
    shl-int/lit8 v5, p2, 0x6

    .line 81
    and-int/lit16 v5, v5, 0x380

    .line 83
    move-object v2, v3

    .line 84
    move v3, v1

    .line 85
    move-object v1, v2

    .line 86
    move v2, p0

    .line 87
    move-object v4, p1

    .line 88
    invoke-static/range {v0 .. v5}, Lw0/e;->b(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/d;

    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0, p1, v8}, Landroidx/compose/ui/graphics/vector/v;->j(Landroidx/compose/ui/graphics/vector/d;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/vector/u;

    .line 95
    move-result-object v0

    .line 96
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    const v0, -0x69992078

    .line 103
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 106
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 109
    move-result-object v0

    .line 110
    invoke-interface {p1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 113
    move-result v1

    .line 114
    and-int/lit8 v5, p2, 0xe

    .line 116
    xor-int/lit8 v5, v5, 0x6

    .line 118
    const/4 v9, 0x4

    .line 119
    if-le v5, v9, :cond_2

    .line 121
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 124
    move-result v5

    .line 125
    if-nez v5, :cond_4

    .line 127
    :cond_2
    and-int/lit8 v5, p2, 0x6

    .line 129
    if-ne v5, v9, :cond_3

    .line 131
    goto :goto_0

    .line 132
    :cond_3
    move v7, v8

    .line 133
    :cond_4
    :goto_0
    or-int/2addr v1, v7

    .line 134
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 137
    move-result v0

    .line 138
    or-int/2addr v0, v1

    .line 139
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 142
    move-result-object v1

    .line 143
    if-nez v0, :cond_5

    .line 145
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 147
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 150
    move-result-object v0

    .line 151
    if-ne v1, v0, :cond_6

    .line 153
    :cond_5
    invoke-static {v6, v3, p0}, Lw0/e;->a(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/l3;

    .line 156
    move-result-object v1

    .line 157
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 160
    :cond_6
    move-object v6, v1

    .line 161
    check-cast v6, Landroidx/compose/ui/graphics/l3;

    .line 163
    new-instance v5, Landroidx/compose/ui/graphics/painter/a;

    .line 165
    const-wide/16 v7, 0x0

    .line 167
    const-wide/16 v9, 0x0

    .line 169
    const/4 v11, 0x6

    .line 170
    const/4 v12, 0x0

    .line 171
    invoke-direct/range {v5 .. v12}, Landroidx/compose/ui/graphics/painter/a;-><init>(Landroidx/compose/ui/graphics/l3;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 174
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 177
    move-object v0, v5

    .line 178
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_7

    .line 184
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 187
    :cond_7
    return-object v0
.end method
