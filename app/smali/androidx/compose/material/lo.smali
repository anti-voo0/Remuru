.class public final Landroidx/compose/material/lo;
.super Ljava/lang/Object;
.source "TextFieldDefaults.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,970:1\n85#2:971\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n*L\n957#1:971\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aE\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f\u00b2\u0006\u000c\u0010\u000e\u001a\u00020\u00008\nX\u008a\u0084\u0002"
    }
    d2 = {
        "",
        "enabled",
        "isError",
        "Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Landroidx/compose/material/zn;",
        "colors",
        "Landroidx/compose/ui/unit/i;",
        "focusedBorderThickness",
        "unfocusedBorderThickness",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/compose/foundation/l1;",
        "b",
        "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FFLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "focused",
        "material"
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
        "SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,970:1\n85#2:971\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/TextFieldDefaultsKt\n*L\n957#1:971\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FFLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/lo;->b(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FFLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material/zn;FFLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xaaa6
        key = 0x41709f90
        startOffset = 0xa76f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Landroidx/compose/foundation/interaction/h;",
            "Landroidx/compose/material/zn;",
            "FF",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/foundation/l1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material.animateBorderStrokeAsState (TextFieldDefaults.kt:955)"

    .line 9
    const v1, 0x41709f90

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p7, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    shr-int/lit8 v0, p7, 0x6

    .line 18
    and-int/lit8 v0, v0, 0xe

    .line 20
    invoke-static {p2, p6, v0}, Landroidx/compose/foundation/interaction/d;->a(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 23
    move-result-object v0

    .line 24
    and-int/lit16 v6, p7, 0x1ffe

    .line 26
    move v2, p0

    .line 27
    move v3, p1

    .line 28
    move-object v4, p2

    .line 29
    move-object v1, p3

    .line 30
    move-object v5, p6

    .line 31
    invoke-interface/range {v1 .. v6}, Landroidx/compose/material/zn;->e(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 34
    move-result-object p0

    .line 35
    invoke-static {v0}, Landroidx/compose/material/lo;->c(Landroidx/compose/runtime/d9;)Z

    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 41
    move p1, p4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move p1, p5

    .line 44
    :goto_0
    const/4 v0, 0x0

    .line 45
    const/4 v1, 0x0

    .line 46
    if-eqz v2, :cond_2

    .line 48
    const p2, 0x512078ce

    .line 51
    invoke-interface {v5, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 54
    const/16 p2, 0x96

    .line 56
    const/4 p3, 0x6

    .line 57
    invoke-static {p2, v0, v1, p3, v1}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 60
    move-result-object p2

    .line 61
    const/4 p3, 0x0

    .line 62
    const/4 p4, 0x0

    .line 63
    const/16 p6, 0x30

    .line 65
    const/16 p7, 0xc

    .line 67
    move-object p5, v5

    .line 68
    invoke-static/range {p1 .. p7}, Landroidx/compose/animation/core/f;->d(FLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 71
    move-result-object p1

    .line 72
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const p1, 0x51220fec

    .line 79
    invoke-interface {v5, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 82
    invoke-static {p5}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 85
    move-result-object p1

    .line 86
    shr-int/lit8 p2, p7, 0xf

    .line 88
    and-int/lit8 p2, p2, 0xe

    .line 90
    invoke-static {p1, v5, p2}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 93
    move-result-object p1

    .line 94
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 97
    :goto_1
    new-instance p2, Landroidx/compose/foundation/l1;

    .line 99
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Landroidx/compose/ui/unit/i;

    .line 105
    invoke-virtual {p1}, Landroidx/compose/ui/unit/i;->u()F

    .line 108
    move-result p1

    .line 109
    new-instance p3, Landroidx/compose/ui/graphics/l5;

    .line 111
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 117
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 120
    move-result-wide p4

    .line 121
    invoke-direct {p3, p4, p5, v1}, Landroidx/compose/ui/graphics/l5;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 124
    invoke-direct {p2, p1, p3, v1}, Landroidx/compose/foundation/l1;-><init>(FLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 127
    invoke-static {p2, v5, v0}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 130
    move-result-object p0

    .line 131
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_3

    .line 137
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 140
    :cond_3
    return-object p0
.end method

.method private static final c(Landroidx/compose/runtime/d9;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method
