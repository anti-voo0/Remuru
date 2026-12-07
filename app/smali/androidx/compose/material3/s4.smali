.class public final Landroidx/compose/material3/s4;
.super Ljava/lang/Object;
.source "Checkbox.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/s4$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,739:1\n646#2:740\n635#2:741\n646#2:742\n635#2:743\n646#2:744\n635#2:745\n646#2:746\n635#2:747\n646#2:748\n635#2:749\n646#2:750\n635#2:751\n646#2:752\n635#2:753\n646#2:754\n635#2:755\n646#2:756\n635#2:757\n646#2:758\n635#2:759\n646#2:760\n635#2:761\n646#2:762\n635#2:763\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n*L\n587#1:740\n587#1:741\n588#1:742\n588#1:743\n589#1:744\n589#1:745\n590#1:746\n590#1:747\n591#1:748\n591#1:749\n592#1:750\n592#1:751\n593#1:752\n593#1:753\n594#1:754\n594#1:755\n595#1:756\n595#1:757\n596#1:758\n596#1:759\n597#1:760\n597#1:761\n598#1:762\n598#1:763\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0012\u0008\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0085\u0001\u0010\u0016\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00022\u0008\u0008\u0002\u0010\t\u001a\u00020\u00022\u0008\u0008\u0002\u0010\n\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00022\u0008\u0008\u0002\u0010\r\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ%\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ%\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u001a\u0010!\u001a\u00020\u001b2\u0008\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010&\u001a\u0004\u0008\'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010&\u001a\u0004\u0008)\u0010(R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010&\u001a\u0004\u0008*\u0010(R\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010&\u001a\u0004\u0008+\u0010(R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010&\u001a\u0004\u0008,\u0010(R\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010&\u001a\u0004\u0008.\u0010(R\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010&\u001a\u0004\u00080\u0010(R\u0017\u0010\n\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010&\u001a\u0004\u0008/\u0010(R\u0017\u0010\u000b\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010&\u001a\u0004\u00081\u0010(R\u0017\u0010\u000c\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00082\u0010&\u001a\u0004\u00082\u0010(R\u0017\u0010\r\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010&\u001a\u0004\u00083\u0010(R\u0017\u0010\u000e\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00084\u0010&\u001a\u0004\u00084\u0010(\u00a8\u00065"
    }
    d2 = {
        "Landroidx/compose/material3/s4;",
        "",
        "Landroidx/compose/ui/graphics/h2;",
        "checkedCheckmarkColor",
        "uncheckedCheckmarkColor",
        "checkedBoxColor",
        "uncheckedBoxColor",
        "disabledCheckedBoxColor",
        "disabledUncheckedBoxColor",
        "disabledIndeterminateBoxColor",
        "checkedBorderColor",
        "uncheckedBorderColor",
        "disabledBorderColor",
        "disabledUncheckedBorderColor",
        "disabledIndeterminateBorderColor",
        "<init>",
        "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lx0/a;",
        "state",
        "Landroidx/compose/animation/core/n;",
        "d",
        "(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n;",
        "e",
        "(JJJJJJJJJJJJ)Landroidx/compose/material3/s4;",
        "Landroidx/compose/runtime/d9;",
        "c",
        "(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "",
        "enabled",
        "b",
        "(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "a",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "J",
        "i",
        "()J",
        "r",
        "h",
        "q",
        "k",
        "f",
        "o",
        "g",
        "m",
        "p",
        "j",
        "n",
        "l",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,739:1\n646#2:740\n635#2:741\n646#2:742\n635#2:743\n646#2:744\n635#2:745\n646#2:746\n635#2:747\n646#2:748\n635#2:749\n646#2:750\n635#2:751\n646#2:752\n635#2:753\n646#2:754\n635#2:755\n646#2:756\n635#2:757\n646#2:758\n635#2:759\n646#2:760\n635#2:761\n646#2:762\n635#2:763\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n*L\n587#1:740\n587#1:741\n588#1:742\n588#1:743\n589#1:744\n589#1:745\n590#1:746\n590#1:747\n591#1:748\n591#1:749\n592#1:750\n592#1:751\n593#1:752\n593#1:753\n594#1:754\n594#1:755\n595#1:756\n595#1:757\n596#1:758\n596#1:759\n597#1:760\n597#1:761\n598#1:762\n598#1:763\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:J

.field private final e:J

.field private final f:J

.field private final g:J

.field private final h:J

.field private final i:J

.field private final j:J

.field private final k:J

.field private final l:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JJJJJJJJJJJJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/material3/s4;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/material3/s4;->b:J

    .line 5
    iput-wide p5, p0, Landroidx/compose/material3/s4;->c:J

    .line 6
    iput-wide p7, p0, Landroidx/compose/material3/s4;->d:J

    .line 7
    iput-wide p9, p0, Landroidx/compose/material3/s4;->e:J

    .line 8
    iput-wide p11, p0, Landroidx/compose/material3/s4;->f:J

    .line 9
    iput-wide p13, p0, Landroidx/compose/material3/s4;->g:J

    move-wide p1, p15

    .line 10
    iput-wide p1, p0, Landroidx/compose/material3/s4;->h:J

    move-wide/from16 p1, p17

    .line 11
    iput-wide p1, p0, Landroidx/compose/material3/s4;->i:J

    move-wide/from16 p1, p19

    .line 12
    iput-wide p1, p0, Landroidx/compose/material3/s4;->j:J

    move-wide/from16 p1, p21

    .line 13
    iput-wide p1, p0, Landroidx/compose/material3/s4;->k:J

    move-wide/from16 p1, p23

    .line 14
    iput-wide p1, p0, Landroidx/compose/material3/s4;->l:J

    return-void
.end method

.method public synthetic constructor <init>(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p24}, Landroidx/compose/material3/s4;-><init>(JJJJJJJJJJJJ)V

    return-void
.end method

.method private final d(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n;
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/a;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/core/n<",
            "Landroidx/compose/ui/graphics/h2;",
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
    const-string v0, "androidx.compose.material3.CheckboxColors.colorAnimationSpecForState (Checkbox.kt:684)"

    .line 9
    const v1, -0x401a28f5

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p3, Lx0/a;->Off:Lx0/a;

    .line 18
    const/4 v0, 0x6

    .line 19
    if-ne p1, p3, :cond_1

    .line 21
    const p1, 0x5bbf473f

    .line 24
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 27
    sget-object p1, Lc0/h1;->FastEffects:Lc0/h1;

    .line 29
    invoke-static {p1, p2, v0}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const p1, 0x5bc0b3bd

    .line 40
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 43
    sget-object p1, Lc0/h1;->DefaultEffects:Lc0/h1;

    .line 45
    invoke-static {p1, p2, v0}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 52
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_2

    .line 58
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 61
    :cond_2
    return-object p1
.end method

.method public static synthetic f(Landroidx/compose/material3/s4;JJJJJJJJJJJJILjava/lang/Object;)Landroidx/compose/material3/s4;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p25

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/material3/s4;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v0, Landroidx/compose/material3/s4;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v0, Landroidx/compose/material3/s4;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-wide v8, v0, Landroidx/compose/material3/s4;->d:J

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-wide/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v10, v1, 0x10

    .line 43
    if-eqz v10, :cond_4

    .line 45
    iget-wide v10, v0, Landroidx/compose/material3/s4;->e:J

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-wide/from16 v10, p9

    .line 50
    :goto_4
    and-int/lit8 v12, v1, 0x20

    .line 52
    if-eqz v12, :cond_5

    .line 54
    iget-wide v12, v0, Landroidx/compose/material3/s4;->f:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v12, p11

    .line 59
    :goto_5
    and-int/lit8 v14, v1, 0x40

    .line 61
    if-eqz v14, :cond_6

    .line 63
    iget-wide v14, v0, Landroidx/compose/material3/s4;->g:J

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v14, p13

    .line 68
    :goto_6
    move-wide/from16 v16, v2

    .line 70
    and-int/lit16 v2, v1, 0x80

    .line 72
    if-eqz v2, :cond_7

    .line 74
    iget-wide v2, v0, Landroidx/compose/material3/s4;->h:J

    .line 76
    goto :goto_7

    .line 77
    :cond_7
    move-wide/from16 v2, p15

    .line 79
    :goto_7
    move-wide/from16 p1, v2

    .line 81
    and-int/lit16 v2, v1, 0x100

    .line 83
    if-eqz v2, :cond_8

    .line 85
    iget-wide v2, v0, Landroidx/compose/material3/s4;->i:J

    .line 87
    goto :goto_8

    .line 88
    :cond_8
    move-wide/from16 v2, p17

    .line 90
    :goto_8
    move-wide/from16 p3, v2

    .line 92
    and-int/lit16 v2, v1, 0x200

    .line 94
    if-eqz v2, :cond_9

    .line 96
    iget-wide v2, v0, Landroidx/compose/material3/s4;->j:J

    .line 98
    goto :goto_9

    .line 99
    :cond_9
    move-wide/from16 v2, p19

    .line 101
    :goto_9
    move-wide/from16 p5, v2

    .line 103
    and-int/lit16 v2, v1, 0x400

    .line 105
    if-eqz v2, :cond_a

    .line 107
    iget-wide v2, v0, Landroidx/compose/material3/s4;->k:J

    .line 109
    goto :goto_a

    .line 110
    :cond_a
    move-wide/from16 v2, p21

    .line 112
    :goto_a
    and-int/lit16 v1, v1, 0x800

    .line 114
    if-eqz v1, :cond_b

    .line 116
    move-wide/from16 p7, v2

    .line 118
    iget-wide v1, v0, Landroidx/compose/material3/s4;->l:J

    .line 120
    move-wide/from16 p22, p7

    .line 122
    move-wide/from16 p24, v1

    .line 124
    :goto_b
    move-wide/from16 p16, p1

    .line 126
    move-wide/from16 p18, p3

    .line 128
    move-wide/from16 p20, p5

    .line 130
    move-object/from16 p1, v0

    .line 132
    move-wide/from16 p4, v4

    .line 134
    move-wide/from16 p6, v6

    .line 136
    move-wide/from16 p8, v8

    .line 138
    move-wide/from16 p10, v10

    .line 140
    move-wide/from16 p12, v12

    .line 142
    move-wide/from16 p14, v14

    .line 144
    move-wide/from16 p2, v16

    .line 146
    goto :goto_c

    .line 147
    :cond_b
    move-wide/from16 p24, p23

    .line 149
    move-wide/from16 p22, v2

    .line 151
    goto :goto_b

    .line 152
    :goto_c
    invoke-virtual/range {p1 .. p25}, Landroidx/compose/material3/s4;->e(JJJJJJJJJJJJ)Landroidx/compose/material3/s4;

    .line 155
    move-result-object v0

    .line 156
    return-object v0
.end method


# virtual methods
.method public final a(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 11
    .param p2    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lx0/a;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.CheckboxColors.borderColor (Checkbox.kt:657)"

    .line 9
    const v1, 0x3c2defc6

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p4, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x3

    .line 19
    if-eqz p1, :cond_3

    .line 21
    sget-object v3, Landroidx/compose/material3/s4$a;->a:[I

    .line 23
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v4

    .line 27
    aget v3, v3, v4

    .line 29
    if-eq v3, v1, :cond_2

    .line 31
    if-eq v3, v0, :cond_2

    .line 33
    if-ne v3, v2, :cond_1

    .line 35
    iget-wide v0, p0, Landroidx/compose/material3/s4;->i:J

    .line 37
    :goto_0
    move-wide v3, v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 41
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 44
    throw p1

    .line 45
    :cond_2
    iget-wide v0, p0, Landroidx/compose/material3/s4;->h:J

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    sget-object v3, Landroidx/compose/material3/s4$a;->a:[I

    .line 50
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 53
    move-result v4

    .line 54
    aget v3, v3, v4

    .line 56
    if-eq v3, v1, :cond_6

    .line 58
    if-eq v3, v0, :cond_5

    .line 60
    if-ne v3, v2, :cond_4

    .line 62
    iget-wide v0, p0, Landroidx/compose/material3/s4;->k:J

    .line 64
    goto :goto_0

    .line 65
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 67
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 70
    throw p1

    .line 71
    :cond_5
    iget-wide v0, p0, Landroidx/compose/material3/s4;->l:J

    .line 73
    goto :goto_0

    .line 74
    :cond_6
    iget-wide v0, p0, Landroidx/compose/material3/s4;->j:J

    .line 76
    goto :goto_0

    .line 77
    :goto_1
    if-eqz p1, :cond_7

    .line 79
    const p1, 0x25be58c6

    .line 82
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 85
    shr-int/lit8 p1, p4, 0x3

    .line 87
    and-int/lit8 p1, p1, 0x7e

    .line 89
    invoke-direct {p0, p2, p3, p1}, Landroidx/compose/material3/s4;->d(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n;

    .line 92
    move-result-object v5

    .line 93
    const/4 v6, 0x0

    .line 94
    const/4 v7, 0x0

    .line 95
    const/4 v9, 0x0

    .line 96
    const/16 v10, 0xc

    .line 98
    move-object v8, p3

    .line 99
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/i2;->c(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 102
    move-result-object p1

    .line 103
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 106
    goto :goto_2

    .line 107
    :cond_7
    move-object v8, p3

    .line 108
    const p1, 0x25bfb928

    .line 111
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 114
    invoke-static {v3, v4}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 117
    move-result-object p1

    .line 118
    const/4 p2, 0x0

    .line 119
    invoke-static {p1, v8, p2}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 122
    move-result-object p1

    .line 123
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 126
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 129
    move-result p2

    .line 130
    if-eqz p2, :cond_8

    .line 132
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 135
    :cond_8
    return-object p1
.end method

.method public final b(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 11
    .param p2    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lx0/a;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.CheckboxColors.boxColor (Checkbox.kt:625)"

    .line 9
    const v1, 0x15804d09

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p4, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x3

    .line 19
    if-eqz p1, :cond_3

    .line 21
    sget-object v3, Landroidx/compose/material3/s4$a;->a:[I

    .line 23
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v4

    .line 27
    aget v3, v3, v4

    .line 29
    if-eq v3, v1, :cond_2

    .line 31
    if-eq v3, v0, :cond_2

    .line 33
    if-ne v3, v2, :cond_1

    .line 35
    iget-wide v0, p0, Landroidx/compose/material3/s4;->d:J

    .line 37
    :goto_0
    move-wide v3, v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 41
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 44
    throw p1

    .line 45
    :cond_2
    iget-wide v0, p0, Landroidx/compose/material3/s4;->c:J

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    sget-object v3, Landroidx/compose/material3/s4$a;->a:[I

    .line 50
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 53
    move-result v4

    .line 54
    aget v3, v3, v4

    .line 56
    if-eq v3, v1, :cond_6

    .line 58
    if-eq v3, v0, :cond_5

    .line 60
    if-ne v3, v2, :cond_4

    .line 62
    iget-wide v0, p0, Landroidx/compose/material3/s4;->f:J

    .line 64
    goto :goto_0

    .line 65
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 67
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 70
    throw p1

    .line 71
    :cond_5
    iget-wide v0, p0, Landroidx/compose/material3/s4;->g:J

    .line 73
    goto :goto_0

    .line 74
    :cond_6
    iget-wide v0, p0, Landroidx/compose/material3/s4;->e:J

    .line 76
    goto :goto_0

    .line 77
    :goto_1
    if-eqz p1, :cond_7

    .line 79
    const p1, 0x1d912603

    .line 82
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 85
    shr-int/lit8 p1, p4, 0x3

    .line 87
    and-int/lit8 p1, p1, 0x7e

    .line 89
    invoke-direct {p0, p2, p3, p1}, Landroidx/compose/material3/s4;->d(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n;

    .line 92
    move-result-object v5

    .line 93
    const/4 v6, 0x0

    .line 94
    const/4 v7, 0x0

    .line 95
    const/4 v9, 0x0

    .line 96
    const/16 v10, 0xc

    .line 98
    move-object v8, p3

    .line 99
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/i2;->c(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 102
    move-result-object p1

    .line 103
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 106
    goto :goto_2

    .line 107
    :cond_7
    move-object v8, p3

    .line 108
    const p1, 0x1d928665

    .line 111
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 114
    invoke-static {v3, v4}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 117
    move-result-object p1

    .line 118
    const/4 p2, 0x0

    .line 119
    invoke-static {p1, v8, p2}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 122
    move-result-object p1

    .line 123
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 126
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 129
    move-result p2

    .line 130
    if-eqz p2, :cond_8

    .line 132
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 135
    :cond_8
    return-object p1
.end method

.method public final c(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 10
    .param p1    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/a;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.CheckboxColors.checkmarkColor (Checkbox.kt:606)"

    .line 9
    const v1, -0x1e412491

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object v0, Lx0/a;->Off:Lx0/a;

    .line 18
    if-ne p1, v0, :cond_1

    .line 20
    iget-wide v0, p0, Landroidx/compose/material3/s4;->b:J

    .line 22
    :goto_0
    move-wide v2, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->a:J

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    and-int/lit8 p3, p3, 0x7e

    .line 29
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/material3/s4;->d(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n;

    .line 32
    move-result-object v4

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    const/16 v9, 0xc

    .line 38
    move-object v7, p2

    .line 39
    invoke-static/range {v2 .. v9}, Landroidx/compose/animation/i2;->c(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 42
    move-result-object p1

    .line 43
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_2

    .line 49
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 52
    :cond_2
    return-object p1
.end method

.method public final e(JJJJJJJJJJJJ)Landroidx/compose/material3/s4;
    .locals 30
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const-wide/16 v1, 0x10

    .line 5
    cmp-long v3, p1, v1

    .line 7
    if-eqz v3, :cond_0

    .line 9
    move-wide/from16 v6, p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v3, v0, Landroidx/compose/material3/s4;->a:J

    .line 14
    move-wide v6, v3

    .line 15
    :goto_0
    cmp-long v3, p3, v1

    .line 17
    if-eqz v3, :cond_1

    .line 19
    move-wide/from16 v8, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget-wide v3, v0, Landroidx/compose/material3/s4;->b:J

    .line 24
    move-wide v8, v3

    .line 25
    :goto_1
    cmp-long v3, p5, v1

    .line 27
    if-eqz v3, :cond_2

    .line 29
    move-wide/from16 v10, p5

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iget-wide v3, v0, Landroidx/compose/material3/s4;->c:J

    .line 34
    move-wide v10, v3

    .line 35
    :goto_2
    cmp-long v3, p7, v1

    .line 37
    if-eqz v3, :cond_3

    .line 39
    move-wide/from16 v12, p7

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    iget-wide v3, v0, Landroidx/compose/material3/s4;->d:J

    .line 44
    move-wide v12, v3

    .line 45
    :goto_3
    cmp-long v3, p9, v1

    .line 47
    if-eqz v3, :cond_4

    .line 49
    move-wide/from16 v14, p9

    .line 51
    goto :goto_4

    .line 52
    :cond_4
    iget-wide v3, v0, Landroidx/compose/material3/s4;->e:J

    .line 54
    move-wide v14, v3

    .line 55
    :goto_4
    cmp-long v3, p11, v1

    .line 57
    if-eqz v3, :cond_5

    .line 59
    move-wide/from16 v16, p11

    .line 61
    goto :goto_5

    .line 62
    :cond_5
    iget-wide v3, v0, Landroidx/compose/material3/s4;->f:J

    .line 64
    move-wide/from16 v16, v3

    .line 66
    :goto_5
    cmp-long v3, p13, v1

    .line 68
    if-eqz v3, :cond_6

    .line 70
    move-wide/from16 v18, p13

    .line 72
    goto :goto_6

    .line 73
    :cond_6
    iget-wide v3, v0, Landroidx/compose/material3/s4;->g:J

    .line 75
    move-wide/from16 v18, v3

    .line 77
    :goto_6
    cmp-long v3, p15, v1

    .line 79
    if-eqz v3, :cond_7

    .line 81
    move-wide/from16 v20, p15

    .line 83
    goto :goto_7

    .line 84
    :cond_7
    iget-wide v3, v0, Landroidx/compose/material3/s4;->h:J

    .line 86
    move-wide/from16 v20, v3

    .line 88
    :goto_7
    cmp-long v3, p17, v1

    .line 90
    if-eqz v3, :cond_8

    .line 92
    move-wide/from16 v22, p17

    .line 94
    goto :goto_8

    .line 95
    :cond_8
    iget-wide v3, v0, Landroidx/compose/material3/s4;->i:J

    .line 97
    move-wide/from16 v22, v3

    .line 99
    :goto_8
    cmp-long v3, p19, v1

    .line 101
    if-eqz v3, :cond_9

    .line 103
    move-wide/from16 v24, p19

    .line 105
    goto :goto_9

    .line 106
    :cond_9
    iget-wide v3, v0, Landroidx/compose/material3/s4;->j:J

    .line 108
    move-wide/from16 v24, v3

    .line 110
    :goto_9
    cmp-long v3, p21, v1

    .line 112
    if-eqz v3, :cond_a

    .line 114
    move-wide/from16 v26, p21

    .line 116
    goto :goto_a

    .line 117
    :cond_a
    iget-wide v3, v0, Landroidx/compose/material3/s4;->k:J

    .line 119
    move-wide/from16 v26, v3

    .line 121
    :goto_a
    cmp-long v1, p23, v1

    .line 123
    if-eqz v1, :cond_b

    .line 125
    move-wide/from16 v28, p23

    .line 127
    goto :goto_b

    .line 128
    :cond_b
    iget-wide v1, v0, Landroidx/compose/material3/s4;->l:J

    .line 130
    move-wide/from16 v28, v1

    .line 132
    :goto_b
    new-instance v5, Landroidx/compose/material3/s4;

    .line 134
    invoke-direct/range {v5 .. v29}, Landroidx/compose/material3/s4;-><init>(JJJJJJJJJJJJ)V

    .line 137
    return-object v5
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6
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
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_e

    .line 8
    instance-of v2, p1, Landroidx/compose/material3/s4;

    .line 10
    if-nez v2, :cond_1

    .line 12
    goto/16 :goto_0

    .line 14
    :cond_1
    iget-wide v2, p0, Landroidx/compose/material3/s4;->a:J

    .line 16
    check-cast p1, Landroidx/compose/material3/s4;

    .line 18
    iget-wide v4, p1, Landroidx/compose/material3/s4;->a:J

    .line 20
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_2

    .line 26
    return v1

    .line 27
    :cond_2
    iget-wide v2, p0, Landroidx/compose/material3/s4;->b:J

    .line 29
    iget-wide v4, p1, Landroidx/compose/material3/s4;->b:J

    .line 31
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_3

    .line 37
    return v1

    .line 38
    :cond_3
    iget-wide v2, p0, Landroidx/compose/material3/s4;->c:J

    .line 40
    iget-wide v4, p1, Landroidx/compose/material3/s4;->c:J

    .line 42
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_4

    .line 48
    return v1

    .line 49
    :cond_4
    iget-wide v2, p0, Landroidx/compose/material3/s4;->d:J

    .line 51
    iget-wide v4, p1, Landroidx/compose/material3/s4;->d:J

    .line 53
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_5

    .line 59
    return v1

    .line 60
    :cond_5
    iget-wide v2, p0, Landroidx/compose/material3/s4;->e:J

    .line 62
    iget-wide v4, p1, Landroidx/compose/material3/s4;->e:J

    .line 64
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_6

    .line 70
    return v1

    .line 71
    :cond_6
    iget-wide v2, p0, Landroidx/compose/material3/s4;->f:J

    .line 73
    iget-wide v4, p1, Landroidx/compose/material3/s4;->f:J

    .line 75
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_7

    .line 81
    return v1

    .line 82
    :cond_7
    iget-wide v2, p0, Landroidx/compose/material3/s4;->g:J

    .line 84
    iget-wide v4, p1, Landroidx/compose/material3/s4;->g:J

    .line 86
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 89
    move-result v2

    .line 90
    if-nez v2, :cond_8

    .line 92
    return v1

    .line 93
    :cond_8
    iget-wide v2, p0, Landroidx/compose/material3/s4;->h:J

    .line 95
    iget-wide v4, p1, Landroidx/compose/material3/s4;->h:J

    .line 97
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 100
    move-result v2

    .line 101
    if-nez v2, :cond_9

    .line 103
    return v1

    .line 104
    :cond_9
    iget-wide v2, p0, Landroidx/compose/material3/s4;->i:J

    .line 106
    iget-wide v4, p1, Landroidx/compose/material3/s4;->i:J

    .line 108
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_a

    .line 114
    return v1

    .line 115
    :cond_a
    iget-wide v2, p0, Landroidx/compose/material3/s4;->j:J

    .line 117
    iget-wide v4, p1, Landroidx/compose/material3/s4;->j:J

    .line 119
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 122
    move-result v2

    .line 123
    if-nez v2, :cond_b

    .line 125
    return v1

    .line 126
    :cond_b
    iget-wide v2, p0, Landroidx/compose/material3/s4;->k:J

    .line 128
    iget-wide v4, p1, Landroidx/compose/material3/s4;->k:J

    .line 130
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 133
    move-result v2

    .line 134
    if-nez v2, :cond_c

    .line 136
    return v1

    .line 137
    :cond_c
    iget-wide v2, p0, Landroidx/compose/material3/s4;->l:J

    .line 139
    iget-wide v4, p1, Landroidx/compose/material3/s4;->l:J

    .line 141
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 144
    move-result p1

    .line 145
    if-nez p1, :cond_d

    .line 147
    return v1

    .line 148
    :cond_d
    return v0

    .line 149
    :cond_e
    :goto_0
    return v1
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->h:J

    .line 3
    return-wide v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->c:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->a:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/material3/s4;->b:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Landroidx/compose/material3/s4;->c:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Landroidx/compose/material3/s4;->d:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Landroidx/compose/material3/s4;->e:J

    .line 30
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 33
    move-result v0

    .line 34
    iget-wide v2, p0, Landroidx/compose/material3/s4;->f:J

    .line 36
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 39
    move-result v0

    .line 40
    iget-wide v2, p0, Landroidx/compose/material3/s4;->g:J

    .line 42
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 45
    move-result v0

    .line 46
    iget-wide v2, p0, Landroidx/compose/material3/s4;->h:J

    .line 48
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 51
    move-result v0

    .line 52
    iget-wide v2, p0, Landroidx/compose/material3/s4;->i:J

    .line 54
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 57
    move-result v0

    .line 58
    iget-wide v2, p0, Landroidx/compose/material3/s4;->j:J

    .line 60
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 63
    move-result v0

    .line 64
    iget-wide v2, p0, Landroidx/compose/material3/s4;->k:J

    .line 66
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 69
    move-result v0

    .line 70
    iget-wide v1, p0, Landroidx/compose/material3/s4;->l:J

    .line 72
    invoke-static {v1, v2}, Lkotlin/ULong;->u(J)I

    .line 75
    move-result v1

    .line 76
    add-int/2addr v1, v0

    .line 77
    return v1
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->a:J

    .line 3
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->j:J

    .line 3
    return-wide v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->e:J

    .line 3
    return-wide v0
.end method

.method public final l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->l:J

    .line 3
    return-wide v0
.end method

.method public final m()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->g:J

    .line 3
    return-wide v0
.end method

.method public final n()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->k:J

    .line 3
    return-wide v0
.end method

.method public final o()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->f:J

    .line 3
    return-wide v0
.end method

.method public final p()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->i:J

    .line 3
    return-wide v0
.end method

.method public final q()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->d:J

    .line 3
    return-wide v0
.end method

.method public final r()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/s4;->b:J

    .line 3
    return-wide v0
.end method
